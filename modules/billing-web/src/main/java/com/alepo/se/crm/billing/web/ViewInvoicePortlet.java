package com.alepo.se.crm.billing.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.crm.billing.invoice.InvoicePathUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.*;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;


public class ViewInvoicePortlet extends GenericPortlet
{

    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        try
        {
            HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
            String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
            JSONObject json = JSONFactoryUtil.createJSONObject();
            if (cmd.equals("downloadHistoryInvoice"))
            {
                SimpleDateFormat dateTimeFormat = new SimpleDateFormat("MMMM dd, yyyy HH:mm:ss");
                String invoiceNumber = GetterUtil.getString(actionRequest.getParameter("invoiceNumber"));
                Date createDate = ParamUtil.getDate(actionRequest, "createDate", dateTimeFormat, new Date());
                String invoicePath = InvoicePathUtil.getInvoicePath(createDate, invoiceNumber);
                File file = new File(invoicePath);
                if (file.exists())
                {
                    json.put("downloadFilePath", file.getAbsolutePath());
                    logger.info("Successfully located the invoice file. Path: " + file.getAbsolutePath());
                }
                else
                {
                    json.put("downloadFilePath", " ");
                    logger.debug("Failed to locate the invoice file for Invoice Number " + invoiceNumber + ", Creation Date " + createDate);
                }
                response.getWriter().print(json.toString());
                return;
            }
            if (cmd.equals("sendInvoice") || cmd.equals("downloadFile"))
            {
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
                    SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MM-dd");
                    createDate = dateFormat1.parse(GetterUtil.getString(actionRequest.getParameter("createDate")));
                    logger.info("createDate " + createDate);
                    invoicePath = GetterUtil.getString(actionRequest.getParameter("invoicePath"));
                }
                else
                {
                    Bills bill = BillsLocalServiceUtil.getBills(billIndex);
                    userIndex = bill.getUserIndex();
                    createDate = bill.getCreateDate();
                    invoicePath = bill.getInvoicePath();
                }
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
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
                        String outputfilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator
                                + "templates" + File.separator;
                        String vatPercentage = ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties");
                        Map<String, Object> changes = new HashMap<String, Object>();
                        String templateFileName = outputfilePath + File.separator + designFile;
                        outputfilePath = file.getParent() + File.separator;
                        changes.put("operationString", "generateReport");
                        changes.put("vatPercentage", vatPercentage);
                        changes.put("billIndex", billIndex);
                        changes.put("design-file", templateFileName);
                        changes.put("fileName", file.getAbsolutePath());
                        changes.put("isPathAvailable", "true");
                        super.generateAndDownloadFile(actionRequest, actionResponse, changes);
                    }
                }
            }
            else
            {
                super.serveResource(actionRequest, actionResponse);
            }
        }
        catch (Exception e)
        {
            throw new PortletException(e.getMessage());
        }
    }
}
