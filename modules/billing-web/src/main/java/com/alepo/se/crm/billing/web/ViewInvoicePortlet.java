package com.alepo.se.crm.billing.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.crm.billing.invoice.InvoicePathUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;


public class ViewInvoicePortlet extends GenericPortlet
{

    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        try
        {
            String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
            if (cmd.equals("downloadFile"))
            {
                long billIndex = ParamUtil.getLong(actionRequest, "billIndex");
                String designFile = "invoice.rptdesign";
                Bills bill = BillsLocalServiceUtil.getBills(billIndex);
                // Following code is not required by STC
                /*
                 * Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((long)
                 * bill.getUserIndex()); if
                 * (StringUtils.isNotEmpty(subscriber.fetchBillingPolicy().
                 * getInvoiceTemplate( )) &&
                 * subscriber.fetchBillingPolicy().getInvoiceTemplate().endsWith(
                 * ".rptdesign") ) { designFile =
                 * subscriber.fetchBillingPolicy().getInvoiceTemplate(); }
                 */
                String invoice = InvoicePathUtil.getInvoicePath(bill.getCreateDate(), billIndex + "");
                File file = new File(invoice);
                if (file.exists())
                {
                    super.downloadFile(actionResponse, file.getAbsolutePath());
                }
                else
                {
                    String outputfilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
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
