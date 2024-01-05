package com.alepo.product.invoice;

import java.io.File;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.PortletConfig;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.alepo.action.GenericAction;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.BillsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.util.PortalUtil;


public class ViewInvoiceAction extends GenericAction
{

    @Override
    public void serveResource(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, ResourceRequest actionRequest,
            ResourceResponse actionResponse) throws Exception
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
                SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MM-dd");
                createDate = dateFormat1.parse(GetterUtil.getString(actionRequest.getParameter("createDate")));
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
                    String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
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
                        downloadFilePath  = null;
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
                    String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
                    String vatPercentage = ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties");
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
            super.serveResource(mapping, form, portletConfig, actionRequest, actionResponse);
        }
    }
}
