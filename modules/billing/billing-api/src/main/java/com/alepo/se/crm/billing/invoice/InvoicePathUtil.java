package com.alepo.se.crm.billing.invoice;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;


/**
 * Provides utility methods for generating standardized file paths for invoices. This
 * class includes static methods that create paths for regular and proforma invoices,
 * potentially incorporating additional identifiers like subscriber ID or custom folder
 * names.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class InvoicePathUtil
{

    private static Log logger = LogFactoryUtil.getLog(InvoicePathUtil.class);


    /**
     * Generates a custom path for storing an invoice, incorporating the provided folder
     * name. This method allows for the specification of a custom folder within the
     * directory structure, using the invoice creation date, invoice number, and a custom
     * folder name to create the path.
     *
     * @param createDate The date of invoice creation.
     * @param invoiceNumber The unique number of the invoice.
     * @param folderName The name of the custom folder to include in the path.
     * @return The custom path for the invoice within the specified folder.
     *
     * @AIGeneratedComment.
     */
    public static String getInvoicePath(Date createDate, String invoiceNumber, String folderName)
    {
        Calendar cal = Calendar.getInstance(Locale.getDefault());
        cal.setTime(createDate);
        String invoicePath = "";
        try
        {
            String webInvoicePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator + "templates"
                    + File.separator;
            String mainquery = SqlQueriesUtil.getInstance().getQuery("BILLING.BILLS.GET_STATUS");
            mainquery = mainquery.replace("${BILLINDEX}", invoiceNumber);
            List<Object> status = CustomQueryLocalServiceUtil.queryResultSet(mainquery, 1000);
            String fileName = "";
            if (status.contains(0))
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
     * Constructs the path for an invoice using the creation date and invoice number. The
     * path is formed by integrating the date and invoice number into a directory
     * structure that facilitates organized storage and retrieval of invoices.
     *
     * @param createDate The date the invoice was created.
     * @param invoiceNumber The invoice's unique identifier.
     * @return The constructed path for the invoice.
     *
     * @AIGeneratedComment.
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
     * Generates the path for a proforma invoice based on the creation date, invoice
     * number, and subscriber ID. The path is constructed using a predefined directory
     * structure that includes the creation date, invoice number, and subscriber ID to
     * ensure unique identification of proforma invoices.
     *
     * @param createDate The date when the invoice was created.
     * @param invoiceNumber The unique number of the invoice.
     * @param subscriberId The subscriber's unique identifier.
     * @return The generated path for the proforma invoice.
     *
     * @AIGeneratedComment.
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
