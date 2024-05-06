/*
 * Alepo Copyright
 */
package com.alepo.se.crm.billing.invoice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;


/**
 * The class InvoicePathUtil provides information such as the invoice number, invoice path
 * and invoice create date for an user.
 */
public final class InvoicePathUtil
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(InvoicePathUtil.class);


    /**
     * Returns the invoice path based on invoice creation date and invoice number.
     *
     * @param createDate the create date
     * @param invoiceNumber the invoice number
     * @param temp the temp
     * @return the invoice path
     */
    public static String getInvoicePath(Date createDate, String invoiceNumber, String folderName)
    {
        Calendar cal = Calendar.getInstance(Locale.getDefault());
        cal.setTime(createDate);
        String invoicePath = "";
        try
        {
            Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
            String webInvoicePath = configMap.get("GlobalFileBasePath");
            String mainquery = "select bills.IsActive from bills where billIndex=" + invoiceNumber;
            List<Object> IsActive = CustomQueryLocalServiceUtil.queryResultSet(mainquery, 1000);
            String fileName = "";
            if (IsActive.contains(false))
            {
                fileName = (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH) + "-" + "cancelledinvoice-" + invoiceNumber + ".pdf";
            }
            else
            {
                fileName = (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH) + "-" + "invoice-" + invoiceNumber + ".pdf";
            }
            invoicePath = webInvoicePath;
            String lastChar = invoicePath.substring(invoicePath.length() - 1);
            if (lastChar.equals(File.separator))
            {
                invoicePath = invoicePath.substring(0, invoicePath.length() - 1);
            }
            invoicePath += File.separator + folderName + File.separator + cal.get(Calendar.YEAR);
            invoicePath = invoicePath + File.separator + fileName;
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return invoicePath;
    }


    /**
     * Returns the invoice path based on invoice creation date and invoice number.
     *
     * @param createDate the create date
     * @param invoiceNumber the invoice number
     * @return the invoice path
     */
    public static String getInvoicePath(Date createDate, String invoiceNumber)
    {
        String invoicePath = getInvoicePath(createDate, invoiceNumber, "invoices");
        try
        {
            File f = new File(invoicePath);
            File folder = new File(f.getParent());
            if (!folder.exists())
            {
                boolean mkdirs = folder.mkdirs();
                if (!mkdirs)
                {
                    logger.error("Failed to create directory " + folder.getAbsolutePath());
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Error " + e);
        }
        return invoicePath;
    }


    /**
     * Returns the proforma invoice path based on invoice creation date , invoice number
     * and subscriberId.
     *
     * @param createDate the create date
     * @param invoiceNumber the invoice number
     * @param subscriberId the subscriberId
     * @return the invoice path
     */
    public static String getProformaInvoicePath(Date createDate, String invoiceNumber, String subscriberId)
    {
        String invoicePath = getInvoicePath(createDate, invoiceNumber, "proformaInvoices");
        try
        {
            File tmpFile = new File(invoicePath);
            invoicePath = tmpFile.getParent() + File.separator + subscriberId;
            File subscriberfolder = new File(invoicePath);
            if (subscriberfolder.exists())
            {
                if (!FileUtils.deleteDirectory(subscriberfolder))
                {
                    logger.error("Failed to delete directory " + subscriberfolder.getAbsolutePath());
                }
            }
            boolean mkdirs = subscriberfolder.mkdirs();
            if (!mkdirs)
            {
                logger.error("Failed to create directory " + subscriberfolder.getAbsolutePath());
            }
            invoicePath = invoicePath + File.separator + tmpFile.getName();
        }
        catch (Exception e)
        {
            logger.error("Error " + e);
        }
        return invoicePath;
    }
}
