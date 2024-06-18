package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class DispatchOrderProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(DispatchOrderProcessor.class);
    private final String SUBSCRIBER_QUERY_ID = "airtimereversal.userindex";


    public DispatchOrderProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processDispatchOrder(ctx);
    }


    private DelegateResponse processDispatchOrder(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        Long salesOrderIndex = GetterUtil.getLong(ctx.getValue("orderIndex").toString());
        try
        {
            SalesOrder salesOrder = SalesOrderLocalServiceUtil.getSalesOrder(salesOrderIndex);
            DispatchOrder dispatchOrder = addDispatchOrder(salesOrder, ctx);
            String downloadFilePath = setParametersForPdfGeneration(ctx, dispatchOrder);
            addDispatchOrderDetails(ctx, dispatchOrder, downloadFilePath);
            markSalesOrderAsDispatched(salesOrder);
            setParametersForCashRegisterTransaction(ctx, dispatchOrder);
            response.setValue("dispatchOrderIndex", dispatchOrder.getDispatchOrderIndex());
            response.setValue("downloadFilePath", downloadFilePath);
            response.setValue("dispatchOrderDetailIndex", ctx.getStringValue("dispatchOrderDetailIndex"));
            logger_.debug("DispatchOrder processed successfully. SalesOrderIndex: " + salesOrderIndex + ", DispatchOrderIndex: "
                    + dispatchOrder.getDispatchOrderIndex());
        }
        catch (NoSuchSalesOrderException e)
        {
            logger_.error("No such sales order found. SalesOrderIndex: " + salesOrderIndex, e);
            response.setStatusKey(operation, InventoryErrorKeys.KEY_NO_SUCH_SALES_ORDER, e.getMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Failed to add item to cart. SalesOrderIndex: " + salesOrderIndex, e);
            response.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_ADD_ITEM_TO_CART, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Alepo rollback exception occurred. SalesOrderIndex: " + salesOrderIndex, e);
            response.setStatus(operation, e);
        }
        return response;
    }


    private void setParametersForCashRegisterTransaction(DelegateContext ctx, DispatchOrder dispatchOrder) throws AlepoRollBackException
    {
        Double totalAmount = dispatchOrder.getTotalPayable();
        try
        {
            JSONArray paymethodArray = JSONFactoryUtil.createJSONArray(ctx.getValue("paymentMethod").toString());
            double totalPaidAmount = 0;
            Double returnAmount = 0d;
            for (int i = 0; i < paymethodArray.length(); i++)
            {
                JSONObject jsonObjects = paymethodArray.getJSONObject(i);
                totalPaidAmount = totalPaidAmount + GetterUtil.getDouble(jsonObjects.getString("Amount"));
                int PaymentMethod = GetterUtil.getInteger(jsonObjects.getString("PaymentMethod"));
                if (PaymentMethod == 0)
                {
                    returnAmount = GetterUtil.getDouble(jsonObjects.getString("CashReturn"), 0d);
                }
                logger_.info(totalPaidAmount + " " + GetterUtil.getDouble(jsonObjects.getString("Amount")));
            }
            logger_.info("returnAmount " + returnAmount);
            totalPaidAmount = totalPaidAmount - returnAmount;
            logger_.info(totalAmount + " " + totalPaidAmount);
            if (totalAmount > totalPaidAmount)
            {
                // throw new
                // AlepoRollBackException(InventoryErrorKeys.KEY_DISPATCH_SALE_INSUFFICIENT_AMOUNT);
            }
            ctx.setValue("transactionType", "Credit");
            ctx.setValue("operationComment",
                    "This payment is done against inventory sale with dispatch order index : " + dispatchOrder.getDispatchOrderIndex());
            ctx.setValue("DispatchOrderIndex", dispatchOrder.getDispatchOrderIndex());
            ctx.setValue("subscriberId", "");
        }
        catch (JSONException e)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
    }


    private String setParametersForPdfGeneration(DelegateContext ctx, DispatchOrder dispatchOrder)
    {
        String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
        String outputFilePath = globalFilePath + File.separator + "dispatch" + File.separator;
        String templateFileName = globalFilePath + File.separator + "dispatchorder.rptdesign";
        String fileName = getDispatchOrderPath(dispatchOrder.getDispatchDate(), dispatchOrder.getDispatchOrderIndex());
        ctx.setValue("index", dispatchOrder.getDispatchOrderIndex());
        ctx.setValue("design-file", templateFileName);
        ctx.setValue("outputfilePath", outputFilePath);
        ctx.setValue("outputfileName", fileName);
        return outputFilePath + File.separator + fileName;
    }


    private String getDispatchOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "dispatchorder_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    private DispatchOrder addDispatchOrder(SalesOrder salesOrder, DelegateContext ctx) throws SystemException, AlepoRollBackException
    {
        String mandatoryInventories = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                "InventorySaleMandatoryMSISDN");
        List<String> mandatoryInventoryList = Arrays.asList(mandatoryInventories.split(","));
        Long orderIndex = 0L;
        boolean isMandatory = false;
        List<SalesOrderDetail> orderDetailList = new ArrayList<SalesOrderDetail>();
        try
        {
            orderIndex = SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(LiferayExtensionHelper.getLoggedInAffiliateIndex(),
                    LiferayExtensionHelper.getLoggedInUserId()).getSalesOrderIndex();
            orderDetailList = SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(orderIndex);
        }
        catch (NoSuchSalesOrderException e)
        {
            logger.error(e, null);
        }
        for (SalesOrderDetail salesOrderDetail : orderDetailList)
        {
            String inventoriesType = salesOrderDetail.getInventoryTypeName();
            isMandatory = mandatoryInventoryList.contains(inventoriesType);
            if (isMandatory)
            {
                break;
            }
        }
        DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil
                .createDispatchOrder(CounterLocalServiceUtil.increment(DispatchOrder.class.getName()));
        dispatchOrder.setSalesOrderIndex(salesOrder.getSalesOrderIndex());
        dispatchOrder.setAffiliateIndex(salesOrder.getAffiliateIndex());
        dispatchOrder.setSystemUserIndex(salesOrder.getSystemUserIndex());
        dispatchOrder.setCustomerMobile(GetterUtil.getString((String) ctx.getValue("mobileNo"), ""));
        dispatchOrder.setCustomerName(GetterUtil.getString((String) ctx.getValue("customerName"), ""));
        dispatchOrder.setDispatchDate(ContextHelperUtil.getContextDate());
        Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("[paymentmethods]", "admin.conf");
        JSONArray paymentMethodArray = JSONFactoryUtil.createJSONArray();
        try
        {
            paymentMethodArray = JSONFactoryUtil.createJSONArray(ctx.getValue("paymentMethod").toString());
        }
        catch (JSONException e)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        JSONArray modifiedPaymentMethodArray = JSONFactoryUtil.createJSONArray();
        for (int i = 0; i < paymentMethodArray.length(); i++)
        {
            JSONObject jsonObject = paymentMethodArray.getJSONObject(i);
            String paymentMethodValue = jsonObject.getString("PaymentMethod");
            if (paymentMethodMap.containsKey(paymentMethodValue))
            {
                String replacementValue = paymentMethodMap.get(paymentMethodValue);
                if (!replacementValue.isEmpty())
                {
                    jsonObject.put("PaymentMethod", replacementValue);
                    logger.info("replace " + paymentMethodValue + "with" + replacementValue);
                }
            }
            modifiedPaymentMethodArray.put(jsonObject);
        }
        dispatchOrder.setPaymentMethodsDetails(GetterUtil.getString((String) modifiedPaymentMethodArray.toString()));
        ctx.setValue("dispatchOrderIndex", dispatchOrder.getDispatchOrderIndex());
        try
        {
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            String query = SqlQueriesUtil.getInstance().getQuery(SUBSCRIBER_QUERY_ID);
            query = query.replace("WHERE_CLAUSE", "IDENTIFIERVALUE=" + dispatchOrder.getCustomerMobile());
            logger.info("Executing query:" + query);
            Long userIndex = 0L;
            List<Object> balanceData = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            if (!balanceData.isEmpty())
            {
                Object data = balanceData.get(0);
                userIndex = Long.valueOf(data.toString());
            }
            if (isMandatory && balanceData.isEmpty())
            {
                throw new AlepoRollBackException(InventoryErrorKeys.KEY_MSISDN_ISSUE, dispatchOrder.getCustomerMobile());
            }
            dispatchOrder.setDebitedFrom(affiliates.getUserIndex());
            dispatchOrder.setCreditedTo(userIndex);
            dispatchOrder.setGlCode(534);
            ctx.setValue("subscriberIndex", userIndex);
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
        return DispatchOrderLocalServiceUtil.addDispatchOrder(dispatchOrder);
    }


    private void markSalesOrderAsDispatched(SalesOrder salesOrder) throws SystemException
    {
        salesOrder.setDispatched(true);
        SalesOrderLocalServiceUtil.updateSalesOrder(salesOrder);
    }


    private void addDispatchOrderDetails(DelegateContext ctx, DispatchOrder dispatchOrder, String downloadFilePath)
            throws SystemException, PortalException, AlepoRollBackException
    {
        String[] salesOrderDetailIndexArray = ctx.getHTTPParameterMap().get("salesOrderDetailIndexArray[]");
        logger_.info("salesOrderDetailIndexArray.." + salesOrderDetailIndexArray.length);
        String[] serialNumberArray = new String[salesOrderDetailIndexArray.length];
        if (ctx.containsKey("serialNumberArray[]"))
        {
            serialNumberArray = ctx.getHTTPParameterMap().get("serialNumberArray[]");
        }
        double orderCostTotal = 0L;
        double orderTaxTotal = 0L;
        double orderDiscountTotal = 0L;
        double totalPayable = 0L;
        for (int i = 0; i < salesOrderDetailIndexArray.length; i++)
        {
            logger_.info("salesOrderDetailIndexArray[i].." + salesOrderDetailIndexArray[i]);
            SalesOrderDetail salesOrderDetail = SalesOrderDetailLocalServiceUtil
                    .getSalesOrderDetail(GetterUtil.getLong(salesOrderDetailIndexArray[i], 0));
            InventoryRepository inventoryRepository = getAndMarkSerialNumberAsSold(Long.valueOf(salesOrderDetail.getInventoryTypeIndex()).intValue(),
                    serialNumberArray, i, dispatchOrder.getAffiliateIndex(), ctx);
            logger_.info("inventoryRepository..." + inventoryRepository.getInventoryItem() + " " + inventoryRepository.getCost());
            // Calculate line item cost
            ctx.setValue("serialNumberArray[]", serialNumberArray);
            long quantity = salesOrderDetail.getQuantity();
            double itemCost = inventoryRepository.getCost();
            double itemCostTotal = (itemCost * quantity);
            ctx.setValue("itemCostTotal", itemCostTotal);
            double discountPercent = itemCost > 0 ? salesOrderDetail.getDiscountPercent() : 0;
            double discountFlat = itemCost > 0 ? salesOrderDetail.getDiscountFlat() : 0;
            double taxPercent = salesOrderDetail.getTaxPercent();
            double totalExclusiveAmount = InventorySalesHelper.calculateTaxExcusiveTotal(taxPercent, itemCost, quantity,
                    salesOrderDetail.getInventoryTypeIndex());
            double discountTotal = InventorySalesHelper.calculateDiscountTotal(salesOrderDetail, totalExclusiveAmount);
            double itemTotal = totalExclusiveAmount - discountTotal;
            itemTotal = itemTotal > 0 ? itemTotal : 0;
            double taxTotal = InventorySalesHelper.calculateTaxTotal(taxPercent, itemTotal);
            itemTotal += taxTotal;
            // Calculate orderCostTotal
            orderCostTotal += totalExclusiveAmount;
            orderTaxTotal += taxTotal;
            orderDiscountTotal += discountTotal;
            // Adding DispatchOrderDetail
            DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                    .createDispatchOrderDetail(CounterLocalServiceUtil.increment(DispatchOrderDetail.class.getName()));
            dispatchOrderDetail.setCost(itemCost);
            dispatchOrderDetail.setDeviceType(salesOrderDetail.getDeviceType());
            dispatchOrderDetail.setDispatchOrderIndex(dispatchOrder.getDispatchOrderIndex());
            dispatchOrderDetail.setDiscountPercent(discountPercent);
            dispatchOrderDetail.setDiscountTotal(discountTotal);
            dispatchOrderDetail.setDiscountFlat(discountFlat);
            dispatchOrderDetail.setTaxExclusiveAmount(totalExclusiveAmount);
            dispatchOrderDetail.setInventoryTypeIndex(salesOrderDetail.getInventoryTypeIndex());
            dispatchOrderDetail.setTaxPercent(taxPercent);
            dispatchOrderDetail.setTaxTotal(taxTotal);
            dispatchOrderDetail.setItemTotal(itemTotal);
            dispatchOrderDetail.setQuantity(salesOrderDetail.getQuantity());
            dispatchOrderDetail.setTaxTypeIndex(salesOrderDetail.getTaxTypeIndex());
            dispatchOrderDetail.setIsReturned(false);
            dispatchOrderDetail.setSerialNumber(inventoryRepository.getSerialNumber());
            DispatchOrderDetail detail = DispatchOrderDetailLocalServiceUtil.addDispatchOrderDetail(dispatchOrderDetail);
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(salesOrderDetail.getInventoryTypeIndex());
            if (inventoryType.getSubcategory() == 5)
            {
                ctx.setValue("dispatchOrderDetailIndex", String.valueOf(detail.getDispatchOrderDetailIndex()));
            }
        }
        totalPayable = orderCostTotal - orderDiscountTotal + orderTaxTotal;
        logger_.info("totalPayable..." + totalPayable + " orderDiscountTotal " + orderDiscountTotal + "orderTaxTotal " + orderTaxTotal
                + " orderCostTotal" + orderCostTotal + (orderCostTotal - orderDiscountTotal + orderTaxTotal));
        dispatchOrder.setDiscountTotal(orderDiscountTotal);
        dispatchOrder.setTaxTotal(orderTaxTotal);
        dispatchOrder.setCostTotal(orderCostTotal);
        dispatchOrder.setTotalPayable(totalPayable);
        dispatchOrder.setDownloadFilePath(downloadFilePath);
        DispatchOrderLocalServiceUtil.updateDispatchOrder(dispatchOrder);
    }


    private InventoryRepository getAndMarkSerialNumberAsSold(int typeIndex, String serialNumberInput[], int index, long affiliateIndex,
            DelegateContext ctx) throws AlepoRollBackException, PortalException
    {
        String serialNumber = GetterUtil.getString(serialNumberInput[index], StringPool.BLANK);
        String affiliateName = StringPool.BLANK;
        InventoryType inventoryType = null;
        String inventoryTypeName = "";
        InventoryRepository inventoryRepository = null;
        try
        {
            inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(typeIndex));
            inventoryTypeName = inventoryType.getInventoryTypeName();
            if (affiliateIndex > 0)
            {
                Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
                affiliateName = affiliates.getAffiliateName();
            }
            if (StringUtils.isNotBlank(serialNumber))
            {
                inventoryRepository = InventoryRepositoryLocalServiceUtil.getByInventoryTypeAndSerialNumber(typeIndex, serialNumber, affiliateName);
            }
            else
            {
                inventoryRepository = InventoryRepositoryLocalServiceUtil.getRandomAvailableInventory(typeIndex, affiliateName);
                // serialNumber = inventoryRepository.getSerialNumber();
                serialNumberInput[index] = inventoryRepository.getSerialNumber();
            }
            // For NextTel the AirTime Sale do not change the inventory status
            if (inventoryType.getSubcategory() != 5)
            {
                inventoryRepository.setStatus(8);
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
            }
        }
        catch (SystemException | NoSuchInventoryRepositoryException e)
        {
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, " for type - " + inventoryTypeName);
        }
        return inventoryRepository;
    }
}