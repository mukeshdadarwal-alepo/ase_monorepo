package com.alepo.se.crm.subscriber.invoice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.crm.billing.invoice.InvoicePathUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The ViewInvoiceAction class extends GenericPortlet to provide specific functionality
 * for viewing invoices. It includes methods to handle rendering and serving resources
 * related to invoice actions within a portlet environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ViewInvoiceAction extends GenericPortlet
{

    /**
     * Handles AJAX requests sent to this portlet. This method processes the request,
     * generates a response, and sends it back to the client.
     *
     * @param actionRequest The resource request object containing the client's request
     *            information.
     * @param actionResponse The resource response object used to send a response back to
     *            the client.
     * @throws IOException if an I/O error occurs during request processing.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        try
        {
            HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
            String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
            if (cmd.equals("sendInvoice") || cmd.equals("downloadFile"))
            {
                JSONObject json = JSONFactoryUtil.createJSONObject();
                long billIndex = ParamUtil.getLong(actionRequest, "billIndex");
                String designFile = GetterUtil.getString(actionRequest.getParameter("templateName"));
                logger.info("designFile " + designFile);
                long userIndex;
                Date createDate;
                String invoicePath = "";
                String outputfileName = "";
                if (GetterUtil.getBoolean(actionRequest.getParameter("testInvoice"), false))
                {
                    userIndex = ParamUtil.getLong(actionRequest, "userIndex");
                    logger.info("userIndex " + userIndex);
                    String dateFormat1 = "yyyy-MM-dd";
                    createDate = AjaxHelper.getTenantDateTimeAsDate(GetterUtil.getString(actionRequest.getParameter("createDate")), dateFormat1);
                    
                    //createDate = dateFormat1.parse(GetterUtil.getString(actionRequest.getParameter("createDate")));
                    logger.info("createDate " + createDate);
                    invoicePath = GetterUtil.getString(actionRequest.getParameter("invoicePath"));
                }
                else
                {
                    Bills bill = BillsLocalServiceUtil.getBills(billIndex);
                    userIndex = (long) bill.getUserIndex();
                    createDate = bill.getCreateDate();
                    invoicePath = bill.getInvoicePath();
                }
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
                if (StringUtils.isNotEmpty(subscriber.fetchBillingPolicy().getInvoiceTemplate())
                        && subscriber.fetchBillingPolicy().getInvoiceTemplate().endsWith(".rptdesign"))
                {
                    designFile = subscriber.fetchBillingPolicy().getInvoiceTemplate();
                }
                String invoice = "";
                if (GetterUtil.getBoolean(actionRequest.getParameter("proformaInvoice"), false))
                {
                    invoice = InvoicePathUtil.getProformaInvoicePath(createDate, billIndex + "", subscriber.getSubscriberId());
                }
                else
                {
                    invoice = InvoicePathUtil.getInvoicePath(createDate, billIndex + "");
                }
                File file = new File(invoice);
                outputfileName = file.getName();
                if (cmd.equals("sendInvoice"))
                {
                    PrintWriter out = response.getWriter();
                    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                    if (!StringUtils.isEmpty(subscriberDetail.getEmail()))
                    {
                        DelegateContext context = new DelegateContext();
                        DelegateResponse delegateResponse = new DelegateResponse();
                        String outputfilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator
                                + "templates" + File.separator;
                        String vatPercentage = ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties");
                        String templateFileName = outputfilePath + File.separator + designFile;
                        outputfilePath = file.getParent() + File.separator;
                        context.setValue("vatPercentage", vatPercentage);
                        context.setValue("billIndex", billIndex);
                        context.setValue("design-file", templateFileName);
                        context.setValue("outputfilePath", outputfilePath);
                        context.setValue("outputfileName", outputfileName);
                        context.setValue("billIndex", billIndex);
                        context.setValue("outputfileName", outputfileName);
                        context.setValue("language", subscriberDetail.getLanguage());
                        delegateResponse = DelegateHandler.getInstance().process(context, "emailInvoice");
                        String downloadFilePath = outputfilePath + outputfileName;
                        if (delegateResponse.getStatusCode() != 0)
                        {
                            downloadFilePath = null;
                        }
                        json.put("downloadFilePath", downloadFilePath);
                        out.print(json.toString());
                    }
                    else
                    {
                        json.put("code", "100");
                        out.print(json.toString());
                        return;
                    }
                }
                else
                {
                    if (file.exists())
                    {
                        super.downloadFile(actionResponse, file.getAbsolutePath());
                    }
                    else
                    {
                        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                        String outputfilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator
                                + "templates" + File.separator;
                        String vatPercentage = ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties");
                        /**
                         * Initializes a HashMap to store changes as key-value pairs. This
                         * map is intended to capture modifications that need to be
                         * persisted or processed.
                         *
                         * @AIGeneratedComment.
                         */
                        Map<String, Object> changes = new HashMap<String, Object>();
                        String templateFileName = outputfilePath + File.separator + designFile;
                        outputfilePath = file.getParent() + File.separator;
                        outputfileName = outputfilePath + outputfileName;
                        changes.put("operationString", "generateReport");
                        changes.put("vatPercentage", vatPercentage);
                        changes.put("billIndex", billIndex);
                        changes.put("design-file", templateFileName);
                        changes.put("fileName", file.getAbsolutePath());
                        changes.put("isPathAvailable", "true");
                        changes.put("language", subscriberDetail.getLanguage());
                        super.generateAndDownloadFile(actionRequest, actionResponse, changes);
                    }
                }
            }
            else
            {
                super.serveResource(actionRequest, actionResponse);
            }
        }
        catch (PortalException | AlepoCustomException | PortletException e)
        {
            throw new PortletException(e.getMessage());
        }
    }
}