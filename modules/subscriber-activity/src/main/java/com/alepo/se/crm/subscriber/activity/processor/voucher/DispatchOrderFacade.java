package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.json.JSONException;


/**
 * @author hussain.rana
 * 
 *         creates dispatch order if the affiliate identifiers are present in the context
 */
public class DispatchOrderFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public static DispatchOrderFacade getInstance()
    {
        return new DispatchOrderFacade();
    }


    /**
     * @param ctx
     * @throws AlepoCustomException
     */
    public void checkAndCreateDispatchOrder(DelegateContext ctx, Affiliates affiliate) throws AlepoCustomException
    {
        try
        {
            validateContext(ctx);
            DispatchOrder dispatchOrder = addDispatchOrder(affiliate, ctx);
            addDispatchOrderDetails(ctx, dispatchOrder, affiliate.getAffiliateName());
            ctx.setValue("affiliateId", affiliate.getAffiliateName());
        }
        catch (AlepoRollBackException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), e);
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), e.getMessage());
        }
    }


    /**
     * @param ctx
     * @throws AlepoCustomException
     * @throws SystemException
     * @throws PortalException
     */
    private void validateContext(DelegateContext ctx) throws AlepoCustomException, PortalException, SystemException
    {
        String mandatoryParameters = "destinationMSISDN,transferAmount";
        ContextHelperUtil.checkMandatoryParam(ctx, mandatoryParameters);
        SubscriptionIdentifier identifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierValue(ctx.getStringValue("destinationMSISDN"));
        if (identifier == null)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_SERVICEIDENTIFIER);
        }
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(identifier.getSubscriberIndex());
        ctx.setValue("subscriberId", subscriber.getSubscriberId());
        ctx.setValue("msisdn", ctx.getValue("destinationMSISDN"));
        ctx.setValue("offerPriceUsedForRecharge", ctx.getValue("transferAmount"));
        ctx.setValue("isDebitAffiliateWallet", "true");
    }


    /**
     * @param affiliate
     * @param ctx
     * @return
     * @throws SystemException
     */
    private DispatchOrder addDispatchOrder(Affiliates affiliate, DelegateContext ctx) throws SystemException
    {
        logger_.debug("Affiliate present in the context creating Dispatch order...");
        DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil
                .createDispatchOrder(CounterLocalServiceUtil.increment(DispatchOrder.class.getName()));
        dispatchOrder.setAffiliateIndex(affiliate.getAffiliateIndex());
        dispatchOrder.setSystemUserIndex(ctx.getUser().getPrimaryKey());
        dispatchOrder.setCustomerMobile(ctx.getStringValue("msisdn"));
        dispatchOrder.setCustomerName(GetterUtil.getString((String) ctx.getValue("customerName"), ctx.getStringValue("subscriberId")));
        dispatchOrder.setDispatchDate(ContextHelperUtil.getContextDate());
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("airtimereversal.userindex");
            query = query.replace("WHERE_CLAUSE", "IDENTIFIERVALUE=" + ctx.getStringValue("msisdn"));
            logger_.info("Executing query:" + query);
            List<Object> balanceData = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            Object data = balanceData.get(0);
            Long userIndex = Long.valueOf(data.toString());
            dispatchOrder.setDebitedFrom(affiliate.getUserIndex());
            dispatchOrder.setCreditedTo(userIndex);
            dispatchOrder
                    .setRemark("Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " transferred to user " + userIndex);
            dispatchOrder.setGlCode(534);
            dispatchOrder.setRewardPoints(getRewardPoint(userIndex + ""));
            ctx.setValue("subscriberIndex", userIndex);
        }
        catch (SystemException e)
        {
            logger_.error(e);
        }
        return DispatchOrderLocalServiceUtil.addDispatchOrder(dispatchOrder);
    }


    /**
     * @param ctx
     * @param dispatchOrder
     * @param affiliateName
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    private void addDispatchOrderDetails(DelegateContext ctx, DispatchOrder dispatchOrder, String affiliateName)
            throws SystemException, PortalException, AlepoRollBackException
    {
        double orderTaxTotal = 0L;
        double orderDiscountTotal = 0L;
        InventoryType invType = InventoryTypeLocalServiceUtil.getByCategoryAndSubcategory(7, 5).get(0);
        InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil
                .getRandomAvailableInventory(Integer.parseInt(String.valueOf(invType.getInventoryTypeIndex())), affiliateName);
        logger_.debug("creating Dispatch order details ...");
        logger_.info("inventoryRepository..." + inventoryRepository.getInventoryItem() + " " + inventoryRepository.getCost() + " serialNumber:"
                + inventoryRepository.getSerialNumber());
        logger_.info("inventoryRepository..." + inventoryRepository.toString());
        ctx.setValue("serialNumber", inventoryRepository.getSerialNumber());
        double itemCost = inventoryRepository.getCost();
        double itemCostTotal = GetterUtil.getDouble((ctx.getStringValue("transferAmount")));
        ctx.setValue("itemCostTotal", itemCostTotal);
        long quantity = (long) (itemCostTotal / itemCost);
        double discountPercent = 0;
        double discountFlat = 0;
        double taxPercent = 0;
        double discountTotal = 0;
        double taxTotal = 0;
        // Adding DispatchOrderDetail
        DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                .createDispatchOrderDetail(CounterLocalServiceUtil.increment(DispatchOrderDetail.class.getName()));
        dispatchOrderDetail.setCost(itemCost);
        logger_.info("dispatchOrderDetail..." + dispatchOrderDetail.toString());
        dispatchOrderDetail.setDeviceType(invType.getSaleableTag());
        logger_.info("dispatchOrderDetail..." + dispatchOrderDetail.toString());
        dispatchOrderDetail.setDispatchOrderIndex(dispatchOrder.getDispatchOrderIndex());
        dispatchOrderDetail.setDiscountPercent(discountPercent);
        dispatchOrderDetail.setDiscountTotal(discountTotal);
        dispatchOrderDetail.setDiscountFlat(discountFlat);
        dispatchOrderDetail.setTaxExclusiveAmount(itemCostTotal);
        dispatchOrderDetail.setInventoryTypeIndex(invType.getInventoryTypeIndex());
        dispatchOrderDetail.setTaxPercent(taxPercent);
        dispatchOrderDetail.setTaxTotal(taxTotal);
        dispatchOrderDetail.setItemTotal(itemCostTotal);
        dispatchOrderDetail.setQuantity(quantity);
        dispatchOrderDetail.setIsReturned(false);
        dispatchOrderDetail.setSerialNumber(inventoryRepository.getSerialNumber());
        logger_.info("dispatchOrderDetail..." + dispatchOrderDetail.toString());
        DispatchOrderDetailLocalServiceUtil.addDispatchOrderDetail(dispatchOrderDetail);
        logger_.info("dispatchOrderDetail..." + dispatchOrderDetail.toString());
        ctx.setValue("dispatchOrderDetailIndex", String.valueOf(dispatchOrderDetail.getDispatchOrderDetailIndex()));
        logger_.info("totalPayable..." + itemCostTotal + " orderDiscountTotal " + orderDiscountTotal + "orderTaxTotal " + orderTaxTotal
                + " orderCostTotal" + itemCostTotal);
        dispatchOrder.setDiscountTotal(orderDiscountTotal);
        dispatchOrder.setTaxTotal(orderTaxTotal);
        dispatchOrder.setCostTotal(itemCostTotal);
        dispatchOrder.setTotalPayable(itemCostTotal);
        dispatchOrder.setDownloadFilePath(getDownloadFilePath(dispatchOrder));
        DispatchOrderLocalServiceUtil.updateDispatchOrder(dispatchOrder);
    }


    /**
     * @param dispatchOrder
     * @return
     */
    private String getDownloadFilePath(DispatchOrder dispatchOrder)
    {
        String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
        String outputFilePath = globalFilePath + File.separator + "dispatch" + File.separator;
        String fileName = getDispatchOrderPath(dispatchOrder.getDispatchDate(), dispatchOrder.getDispatchOrderIndex());
        return outputFilePath + File.separator + fileName;
    }


    /**
     * @param dispatchDate
     * @param dispatchIndex
     * @return
     */
    private String getDispatchOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "dispatchorder_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    /**
     * @param ctx
     * @return
     * @throws SystemException
     */
    public Affiliates fetchAffiliateFromContext(DelegateContext ctx) throws SystemException
    {
        boolean isAPIUser = true;
        try
        {
            isAPIUser = RoleBasedAccessUtility.getInstance().hasRole("API", ctx.getUser().getUserId());
        }
        catch (Exception e)
        {
            logger_.debug(e.getCause());
            throw new SystemException(e.getMessage());
        }
        if (ctx.containsKey("sourceMSISDN") && isAPIUser)
        {
            return AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(ctx.getStringValue("sourceMSISDN"));
        }
        else if (ctx.containsKey("affiliateId") && isAPIUser)
        {
            return AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("affiliateId"));
        }
        return null;
    }


    /**
     * @param configurationParamName
     * @param ctx
     * @throws JSONException
     * @throws AlepoCustomException
     */
    public void setPCOfferIdinContext(String configurationParamName, DelegateContext ctx) throws JSONException, AlepoCustomException
    {
        if (!"true".equals(configurationParamName))
        {
            return;
        }
        DelegateContext ctxFetchOffer = new DelegateContext();
        ctxFetchOffer.setValue("features", "money");
        ctxFetchOffer.setValue("subscriberId", ctx.getStringValue("affiliateId"));
        ctxFetchOffer.setValue("price", ctx.getStringValue("transferAmount"));
        ctxFetchOffer.setOperationCode("getPCOfferList");
        DelegateResponse response = DelegateHandler.getInstance().process(ctxFetchOffer);
        Map<String, Object> responseMap = response.getKeyparamMap();
        if (response.getStatusCode() != 0 || Arrays.asList(responseMap.get("rowMap")).size() == 0)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
        Map<String, String> offerMap = ((Map<String, String>[]) responseMap.get("rowMap"))[0];
        ctx.setValue("offerId", offerMap.get("id"));
    }


    private String getRewardPoint(String subscribeIndex) throws SystemException
    {
        StringBuffer str = new StringBuffer("");
        List<SubscriberRewardPoint> rewardPoints = SubscriberRewardPointLocalServiceUtil.getActiveRewardPoints(Long.valueOf(subscribeIndex));
        logger_.info("REWARD POINTS:" + rewardPoints);
        if (!rewardPoints.isEmpty())
        {
            for (SubscriberRewardPoint rewardPoint : rewardPoints)
            {
                str.append(rewardPoint.getRewardPoint());
                str.append(" valid up to ");
                str.append(rewardPoint.getExpiryDateString());
                str.append(",");
            }
        }
        else
        {
            str.append("0");
        }
        return str.toString();
    }
}
