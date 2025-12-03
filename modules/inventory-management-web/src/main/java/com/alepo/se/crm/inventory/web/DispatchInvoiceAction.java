package com.alepo.se.crm.inventory.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.model.*;
import com.alepo.se.crm.inventory.service.*;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.portlet.*;


public class DispatchInvoiceAction extends GenericPortlet
{

    private static final Log log = LogFactoryUtil.getLog(DispatchInvoiceAction.class);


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
                String subscriberId = StringPool.BLANK;
                String affiliateId = getAffiliateId(actionRequest);
                DelegateContext context = createContext(actionRequest);
                String mobileNumber = context.getStringValue("mobileNo");
                subscriberId = context.getStringValue("customerName");
                double rechargeAmount = salesOrderDetail.getCost();
                // Validate recharge operation
                DelegateContext rechargeValidationContext = new DelegateContext();
                rechargeValidationContext.setValue("identifierName", "msisdn");
                rechargeValidationContext.setValue("identifierVal", mobileNumber);
                rechargeValidationContext.setValue("transactionValue", rechargeAmount);
                rechargeValidationContext.setValue("affiliateId", affiliateId);
                rechargeValidationContext.setValue("subscriberId", subscriberId);
                rechargeValidationContext.setOperationCode("validateRecharge");
                logger.info("Calling Operation validateRecharge for mobileNumber: " + mobileNumber + ", rechargeAmount: " + rechargeAmount);
                ActionResponseClass validationResponse = processOperation(rechargeValidationContext);
                if (validationResponse.getStatusCode() != 0)
                {
                    return validationResponse;
                }
                // Get subscriber ID from validation response
                JSONObject validationAttributes = validationResponse.getAdditionalAttributes();
                if (validationAttributes != null)
                {
                    subscriberId = validationAttributes.getString("subscriberId");
                }
                // Get offer details
                DelegateContext offerContext = new DelegateContext();
                offerContext.setValue("features", "money");
                offerContext.setValue("subscriberId", affiliateId);
                offerContext.setValue("price", String.valueOf(rechargeAmount));
                offerContext.setOperationCode("getPCOfferList");
                logger.info("Calling Operation getPCOfferList for rechargeAmount: " + rechargeAmount);
                ActionResponseClass offerResponse = processOperation(offerContext);
                if (offerResponse.getStatusCode() != 0)
                {
                    logger.error("Offer retrieval failed with status code: " + offerResponse.getStatusCode());
                    return offerResponse;
                }
                JSONObject offerAttributes = offerResponse.getAdditionalAttributes();
                String offerId = StringPool.BLANK;
                JSONObject offerJson = JSONFactoryUtil.createJSONObject();
                if (offerAttributes != null)
                {
                    offerJson = offerAttributes.getJSONArray("rowMap").getJSONObject(0);
                    offerId = offerJson.getString("id");
                }
                ActionResponseClass dispatchOrderResponse = processOperation(context);
                if (dispatchOrderResponse.getStatusCode() != 0)
                {
                    logger.error("Order dispatch failed with status code: " + dispatchOrderResponse.getStatusCode());
                    return dispatchOrderResponse;
                }
                JSONObject dispatchOrderResponseAttributes = dispatchOrderResponse.getAdditionalAttributes();
                long dispatchOrderDetailIndex = dispatchOrderResponseAttributes.getLong("dispatchOrderDetailIndex");
                DelegateContext rechargeContext = new DelegateContext();
                rechargeContext.setValue("subscriptionIdentifier", mobileNumber + "-msisdn");
                rechargeContext.setValue("pcOfferJSON", offerJson);
                rechargeContext.setValue("subscriberId", subscriberId);
                rechargeContext.setValue("offerPriceUsedForRecharge", String.valueOf(rechargeAmount));
                rechargeContext.setValue("offerId", offerId);
                rechargeContext.setValue("msisdn", mobileNumber);
                rechargeContext.setValue("affiliateId", affiliateId);
                rechargeContext.setValue("isDebitAffiliateWallet", "true");
                rechargeContext.setValue("itemCostTotal", String.valueOf(rechargeAmount));
                rechargeContext.setValue("dispatchOrderDetailIndex", String.valueOf(dispatchOrderDetailIndex));
                rechargeContext.setOperationCode("refillAccountByOffer");
                logger.info("Calling Operation refillAccountByOffer for mobileNumber: " + mobileNumber + ", rechargeAmount: " + rechargeAmount);
                ActionResponseClass rechargeResponse = processOperation(rechargeContext);
                if (rechargeResponse.getStatusCode() != 0)
                {
                    logger.error("Account refill failed with status code: " + rechargeResponse.getStatusCode());
                    return rechargeResponse;
                }
                // Update response with refill call and success message
                dispatchOrderResponseAttributes.put("refillCall", "refillCall");
                rechargeResponse.setAdditionalAttributes(dispatchOrderResponseAttributes);
                String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
                rechargeResponse.setStatusText("Congratulations! Refill of airtime " + currencySymbol + " " + rechargeAmount + " successfully done.");
                logger.info("Account refill successful for mobileNumber: " + mobileNumber + ", rechargeAmount: " + rechargeAmount);
                return rechargeResponse;
            }
        }
        return super.processSpecific(actionRequest, url, entity);
    }


    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException, IOException
    {
        log.trace("Opration name :" + renderRequest.getParameter(StringPoolExt.CMD));
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        if ("return".equals(cmd))
        {
            getReturnOrderDetails(renderRequest);
            renderRequest.setAttribute("mvcPath", "/returninventory/return.jsp");
        }
        else
        {
            renderRequest.setAttribute("mvcPath", "/returninventory/returninventory_list.jsp");
        }
        super.renderSpecific(renderRequest, renderResponse);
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
        return "dispatchorder_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    private String getSaleReturnOrderPath(Date dispatchDate, long dispatchIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(dispatchDate);
        return "salereturn_" + date + "_" + dispatchIndex + "." + CommonUtils.getRPTFileExtension();
    }


    public void getReturnOrderDetails(RenderRequest renderRequest)
    {
        try
        {
            List<ReturnDetail> returnDetailList = new ArrayList<ReturnDetail>();
            List<DispatchOrderDetail> dispatchList = new ArrayList<DispatchOrderDetail>();
            String[] dispatchOrderItems = renderRequest.getParameter("dispatchOrderItems").split(",");
            for (String dispatchOrderItem : dispatchOrderItems)
            {
                log.info("dispatchOrderItem " + dispatchOrderItem);
                dispatchList.add(DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(Long.parseLong(dispatchOrderItem)));
            }
            double total = 0;
            for (DispatchOrderDetail dispatchDetail : dispatchList)
            {
                total = total + dispatchDetail.getCost();
                ReturnDetail returnDetail = new ReturnDetail(dispatchDetail,
                        InventoryTypeLocalServiceUtil.getInventoryType(dispatchDetail.getInventoryTypeIndex()),
                        SalesReturnDetailLocalServiceUtil.getByDispatchOrderItemIndex(dispatchDetail.getDispatchOrderDetailIndex()));
                returnDetailList.add(returnDetail);
            }
            renderRequest.setAttribute("screenName", "");
            renderRequest.setAttribute("total", total);
            renderRequest.setAttribute("returnDetailList", returnDetailList);
        }
        catch (PortalException e)
        {
            log.error(e);
        }
        catch (SystemException e)
        {
            log.error(e);
        }
        catch (Throwable e)
        {
            log.debug("error in fetch::" + e.getMessage());
            log.error(e);
        }
    }
}