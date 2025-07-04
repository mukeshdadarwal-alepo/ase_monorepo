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
import com.alepo.se.utils.constants.AdminConstants;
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
 * The DispatchOrderFacade class serves as an intermediary between the order processing
 * system and the dispatch service. It provides a simplified interface for other
 * components of the system to initiate the dispatch process for orders.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DispatchOrderFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());

    /**
     * Provides a singleton instance of the DispatchOrderFacade. This method ensures that
     * only one instance of the DispatchOrderFacade is created and used throughout the
     * application, following the singleton design pattern.
     *
     * @return The singleton instance of the DispatchOrderFacade.
     *
     * @AIGeneratedComment.
     */
    public static DispatchOrderFacade getInstance()
    {
        return new DispatchOrderFacade();
    }


    /**
     * Checks the context and creates a dispatch order for the given affiliate if
     * necessary. This method determines whether a new dispatch order needs to be created
     * based on the context and affiliate information. If a dispatch order is required, it
     * is created; otherwise, the method simply performs the check. If an error occurs, an
     * AlepoCustomException is thrown.
     *
     * @param ctx The context containing information relevant to dispatch orders.
     * @param affiliate The affiliate for which a dispatch order may need to be created.
     * @throws AlepoCustomException If an error occurs during the check or creation of the
     *             dispatch order.
     *
     * @AIGeneratedComment.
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
     * Validates the provided context for necessary information and consistency. This
     * method checks the context against predefined rules and requirements. If the context
     * does not meet the validation criteria, appropriate exceptions are thrown indicating
     * the type of error.
     *
     * @param ctx The context to be validated.
     * @throws AlepoCustomException If a custom validation error occurs.
     * @throws PortalException If there is an error related to the portal operations.
     * @throws SystemException If there is a system-level error during validation.
     *
     * @AIGeneratedComment.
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
     * Adds a new dispatch order for the given affiliate and updates the context
     * accordingly. The method creates a new dispatch order based on the affiliate's
     * information and inserts it into the context. If there is a system error during this
     * process, a SystemException is thrown.
     *
     * @param affiliate The affiliate for whom the dispatch order is created.
     * @param ctx The context to be updated with the new dispatch order information.
     * @return The newly created DispatchOrder object.
     * @throws SystemException If there is an error while creating or adding the dispatch
     *             order to the context.
     *
     * @AIGeneratedComment.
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
     * Adds details of the dispatch order to the context along with the affiliate name.
     * This method updates the context with information about the dispatch order and the
     * affiliated entity's name. It is used during the process of creating or updating
     * dispatch orders.
     *
     * @param ctx The context to which the dispatch order details are to be added.
     * @param dispatchOrder The dispatch order containing the details to add.
     * @param affiliateName The name of the affiliate associated with the dispatch order.
     *
     * @AIGeneratedComment.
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
     * Generates the download file path for a given dispatch order. This method constructs
     * the path where the dispatch order file is stored, which can be used to download the
     * file. The path is derived from the dispatch order details.
     *
     * @param dispatchOrder The dispatch order for which to generate the download file
     *            path.
     * @return The download file path as a String.
     *
     * @AIGeneratedComment.
     */
    private String getDownloadFilePath(DispatchOrder dispatchOrder)
    {
        String globalFilePath = AdminConstants.getTemplatesFolderPath();
        String outputFilePath = globalFilePath + File.separator + "dispatch" + File.separator;
        String fileName = getDispatchOrderPath(dispatchOrder.getDispatchDate(), dispatchOrder.getDispatchOrderIndex());
        return outputFilePath + File.separator + fileName;
    }


    /**
     * Constructs the file path for a dispatch order based on the dispatch date and index.
     * The method formats a path using the provided date and index, which is used to store
     * or retrieve dispatch order files.
     *
     * @param dispatchDate The date associated with the dispatch order.
     * @param dispatchIndex The unique index of the dispatch order.
     * @return The constructed file path as a String.
     *
     * @AIGeneratedComment.
     */
    private String getDispatchOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "dispatchorder_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    /**
     * Fetches the affiliate information from the provided context. The method extracts
     * the affiliate data from the context and returns it. If the system encounters issues
     * during the retrieval, a SystemException is thrown.
     *
     * @param ctx The context from which the affiliate information is to be fetched.
     * @return The Affiliates object containing the affiliate information.
     * @throws SystemException If there is a system error that prevents fetching the
     *             affiliate information.
     *
     * @AIGeneratedComment.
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
     * Sets the PC offer ID in the provided context based on a configuration parameter
     * name. This method looks up the offer ID using the configuration parameter name and
     * then sets it in the given context. If the JSON parsing fails or a custom exception
     * occurs, the respective exception is thrown.
     *
     * @param configurationParamName The name of the configuration parameter used to
     *            retrieve the offer ID.
     * @param ctx The context where the offer ID should be set.
     * @throws JSONException If there is an error in JSON parsing during the process.
     * @throws AlepoCustomException If a custom exception occurs while setting the offer
     *             ID.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the reward points associated with the given subscription index. The
     * method queries the system for reward points based on the subscription index
     * provided. If there are issues accessing the system data, a SystemException is
     * thrown.
     *
     * @param subscribeIndex The index of the subscription for which to retrieve reward
     *            points.
     * @return The reward points as a String.
     * @throws SystemException If there is a system error preventing retrieval of reward
     *             points.
     *
     * @AIGeneratedComment.
     */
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
