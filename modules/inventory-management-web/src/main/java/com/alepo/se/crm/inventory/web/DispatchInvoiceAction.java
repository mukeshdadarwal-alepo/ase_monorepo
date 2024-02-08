package com.alepo.se.crm.inventory.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.model.SalesReturn;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;


public class DispatchInvoiceAction extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest,
     * PortletURL, Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = actionRequest.getParameter("CMD");
        if (cmd != null && cmd.equals("createDispatchOrder"))
        {
            SalesOrderDetail salesOrderDetail = isRechargeCall(actionRequest);
            if (salesOrderDetail != null)
            {
                String offerId = StringPool.BLANK;
                String affiliateId = getAffiliateId(actionRequest);
                DelegateContext ctx = createContext(actionRequest);
                DelegateContext ctxFetchOffer = new DelegateContext();
                DelegateContext ctxRecharge = new DelegateContext();
                DelegateContext ctxRechargeValidation = new DelegateContext();
                String mobileNo = ctx.getStringValue("mobileNo");
                double balance = salesOrderDetail.getCost();
                // ctxRechargeValidation.setValue("subscriberId",
                // ctx.getStringValue("customerName"));
                ctxRechargeValidation.setValue("identifierName", "msisdn");
                ctxRechargeValidation.setValue("identifierVal", mobileNo);
                ctxRechargeValidation.setValue("transactionValue", balance);
                ctxRechargeValidation.setValue("affiliateId", affiliateId);
                logger.info("Calling Operation validateRecharge");
                ctxRechargeValidation.setOperationCode("validateRecharge");
                String subscriberId = StringPool.BLANK;
                ActionResponseClass actionResponseClass = processOperation(ctxRechargeValidation);
                if (actionResponseClass.getStatusCode() != 0)
                {
                    return actionResponseClass;
                }
                JSONObject additionalAttributes = actionResponseClass.getAdditionalAttributes();
                subscriberId = additionalAttributes.getString("subscriberId");
                ctxFetchOffer.setValue("features", "money");
                ctxFetchOffer.setValue("subscriberId", affiliateId);
                ctxFetchOffer.setValue("price", String.valueOf(balance));
                logger.info("Calling Operation getPCOfferList");
                ctxFetchOffer.setOperationCode("getPCOfferList");
                actionResponseClass = processOperation(ctxFetchOffer);
                if (actionResponseClass.getStatusCode() != 0)
                {
                    return actionResponseClass;
                }
                additionalAttributes = actionResponseClass.getAdditionalAttributes();
                if (additionalAttributes != null)
                {
                    JSONObject json = additionalAttributes.getJSONArray("rowMap").getJSONObject(0);
                    offerId = json.getString("id");
                    ctxRecharge.setValue("pcOfferJSON", json);
                }
                String subscriptionIdentifier = mobileNo + "-msisdn";
                ctxRecharge.setValue("subscriptionIdentifier", subscriptionIdentifier);
                ActionResponseClass dispatchOrderResponseClass = processOperation(ctx);
                if (dispatchOrderResponseClass.getStatusCode() != 0)
                {
                    return dispatchOrderResponseClass;
                }
                ctxRecharge.setValue("subscriberId", subscriberId);
                ctxRecharge.setValue("offerPriceUsedForRecharge", String.valueOf(balance));
                ctxRecharge.setValue("offerId", offerId);
                ctxRecharge.setValue("msisdn", mobileNo);
                ctxRecharge.setValue("affiliateId", affiliateId);
                ctxRecharge.setValue("isDebitAffiliateWallet", "true");
                ctxRecharge.setValue("itemCostTotal", balance);
                ctxRecharge.setValue("dispatchOrderDetailIndex", ctx.getStringValue("dispatchOrderDetailIndex"));
                logger.info("Calling Operation refillAccountByOffer");
                ctxRecharge.setOperationCode("refillAccountByOffer");
                actionResponseClass = processOperation(ctxRecharge);
                if (actionResponseClass.getStatusCode() != 0)
                {
                    return actionResponseClass;
                }
                additionalAttributes = dispatchOrderResponseClass.getAdditionalAttributes();
                additionalAttributes.put("refillCall", "refillCall");
                actionResponseClass.setAdditionalAttributes(additionalAttributes);
                String currencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
                actionResponseClass.setStatusText("Congratulations! Refill of airtime " + currencyName + " " + balance + " successfully done.");
                return actionResponseClass;
            }
        }
        return super.processSpecific(actionRequest, url, entity);
    }


    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        Map<String, Object> overriderRequest = new HashMap<String, Object>();
        overriderRequest.put("isPathAvailable", "true");
        overriderRequest.put("operationString", "generateReport");
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if (cmd.equals("downloadFile"))
        {
            try
            {
                String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
                String outputFilePath = globalFilePath + File.separator + "dispatch" + File.separator;
                String templateFileName = globalFilePath + File.separator + "dispatchorder.rptdesign";
                long dispatchOrderIndex = ParamUtil.getLong(actionRequest, "dispatchOrderIndex");
                DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(dispatchOrderIndex);
                String fileName = getDispatchOrderPath(dispatchOrder.getDispatchDate(), dispatchOrder.getDispatchOrderIndex());
                File file = new File(outputFilePath + File.separator + fileName);
                overriderRequest.put("operationString", "generateReport");
                overriderRequest.put("index", dispatchOrderIndex);
                overriderRequest.put("design-file", templateFileName);
                overriderRequest.put("fileName", file.getAbsolutePath());
                super.generateAndDownloadFile(actionRequest, actionResponse, overriderRequest);
            }
            catch (PortalException e)
            {
                throw new PortletException(e.getMessage());
            }
        }
        else if (cmd.equals("downloadRefundFile"))
        {
            try
            {
                String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
                String outputFilePath = globalFilePath + File.separator + "salereturn" + File.separator;
                String templateFileName = globalFilePath + File.separator + "salereturn.rptdesign";
                long returnIndex = ParamUtil.getLong(actionRequest, "returnIndex");
                SalesReturn salesReturn = SalesReturnLocalServiceUtil.getSalesReturn(returnIndex);
                String fileName = getSaleReturnOrderPath(salesReturn.getDateOfReturn(), salesReturn.getReturnIndex());
                File file = new File(outputFilePath + File.separator + fileName);
                overriderRequest.put("index", returnIndex);
                overriderRequest.put("design-file", templateFileName);
                overriderRequest.put("fileName", file.getAbsolutePath());
                super.generateAndDownloadFile(actionRequest, actionResponse, overriderRequest);
            }
            catch (PortalException e)
            {
                throw new PortletException(e.getMessage());
            }
        }
        else
        {
            super.serveResource(actionRequest, actionResponse);
        }
    }


    /**
     * * Returns a JSON Object for the inventory type.
     *
     * @param req the req
     * @return the inventory type
     * @throws Exception the exception
     */
    private SalesOrderDetail isRechargeCall(ActionRequest req) throws Exception
    {
        logger.info("Fetching record from Inventory Type entity");
        InventoryType inventoryTypeObj = null;
        String[] salesOrderDetailArray = String.valueOf(req.getParameter("salesOrderDetailIndexArray[]")).split(",");
        for (String salesOrderDetailIndex : salesOrderDetailArray)
        {
            SalesOrderDetail salesOrderDetail = SalesOrderDetailLocalServiceUtil.getSalesOrderDetail(GetterUtil.getLong(salesOrderDetailIndex, 0));
            logger.debug("Fetching record from Inventory Type entity for : " + salesOrderDetail.getInventoryTypeIndex());
            inventoryTypeObj = InventoryTypeLocalServiceUtil.getInventoryType(salesOrderDetail.getInventoryTypeIndex());
            if (inventoryTypeObj.getSubcategory() == 5)
            {
                return salesOrderDetail;
            }
        }
        return null;
    }


    /**
     * * Returns affiliates.
     *
     * @param req the req
     * @return the inventory type
     * @throws Exception the exception
     */
    private String getAffiliateId(ActionRequest req) throws Exception
    {
        logger.info("Fetching record from Affiliate Id");
        InventoryType inventoryTypeObj = null;
        String salesOrderDetailIndex = String.valueOf(req.getParameter("salesOrderDetailIndexArray[]")).split(",")[0];
        SalesOrderDetail salesOrderDetail = SalesOrderDetailLocalServiceUtil.getSalesOrderDetail(GetterUtil.getLong(salesOrderDetailIndex, 0));
        SalesOrder sales = SalesOrderLocalServiceUtil.getSalesOrder(salesOrderDetail.getSalesOrderIndex());
        return AffiliatesLocalServiceUtil.getAffiliates(sales.getAffiliateIndex()).getAffiliateName();
    }


    private String getDispatchOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "dispatchorder_" + date + "_" + dispatchIndex + ".pdf";
    }


    private String getSaleReturnOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "salereturn_" + date + "_" + dispatchIndex + ".pdf";
    }
}