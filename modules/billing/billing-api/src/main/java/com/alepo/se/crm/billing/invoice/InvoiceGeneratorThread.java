package com.alepo.se.crm.billing.invoice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;


public class InvoiceGeneratorThread extends Thread
{

    private long startIndex;
    private long endIndex;
    private static final Log logger = LogFactoryUtil.getLog(InvoiceGeneratorThread.class);
    private AtomicInteger filesGenerated = new AtomicInteger(0);


    public InvoiceGeneratorThread(long startIndex, long endIndex)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }


    @Override
    public void run()
    {
        try
        {
            long startTime = System.currentTimeMillis();
            List<Bills> bills = getBillsToGeneratePDF();
            for (Bills bill : bills)
            {
                logger.debug("BillIndex :" + bill.getBillIndex());
                generatePDF(bill);
            }
            logger.info("Total Files Generated  " + filesGenerated.get());
            long processTime = System.currentTimeMillis() - startTime;
            logger.info("Invoice Generation Finished in " + processTime + " ms.");
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
    }


    private void generatePDF(Bills bill)
    {
        try
        {
            generateInvoicePDF(bill);
            filesGenerated.incrementAndGet();
        }
        catch (Exception ex)
        {
            logger.error("Failed to generate invoice for " + bill);
            logger.error(ex);
        }
    }


    private String generateInvoicePDF(Bills bills) throws Exception
    {
        DelegateContext reportContext = new DelegateContext();
        reportContext.setOperationCode("generateBatchInvoice");
        reportContext.setValue("billIndex", bills.getBillIndex());
        reportContext.setValue("design-file", getDesignFile(bills));
        reportContext.setValue("vatPercentage", ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties"));
        // SER-5198:startInvoiceGenerations path for generating invoices is different
        String invoicePath = InvoicePathUtil.getInvoicePath(bills.getCreateDate(), bills.getBillIndex() + "", "invoices");
        File invoiceFilePath = new File(invoicePath);
        reportContext.setValue("outputfileName", invoiceFilePath.getName());
        reportContext.setValue("batchContext", this.toString());
        reportContext.setValue("outputfilePath", invoiceFilePath.getParent() + File.separator);
        // ReportUtil.getInstance().generateReport(reportContext);
        DelegateResponse response = DelegateHandler.getInstance().process(reportContext);
        if (response.getStatusCode() == 0)
        {
            bills.setInvoicePath(invoicePath);
            BillsLocalServiceUtil.updateBills(bills);
            return invoicePath;
        }
        else
        {
            logger.error("Failed to generate invoice pdf because ::" + response.getStatusMessage() + "[" + response.getStatusCode() + "]");
        }
        return null;
    }


    private String getDesignFile(Bills bills) throws PortalException, SystemException, AlepoCustomException
    {
        String designFile = "";
        try
        {
            Class<?> c = Class.forName("com.alepo.se.crm.subscriber.invoice.InvoiceTemplate");
            Constructor<?> constructor = c.getConstructor();
            InvoiceTemplateInf invoiceTemplateObj = (InvoiceTemplateInf) constructor.newInstance();
            designFile = invoiceTemplateObj.getDesignFile(bills);
        }
        catch (InstantiationException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        catch (IllegalAccessException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException | IllegalArgumentException | InvocationTargetException e)
        {
            throw new AlepoCustomException("invoiceGeneration", "FAILED", e.getMessage());
        }
        return designFile;
    }


    private List<Bills> getBillsToGeneratePDF() throws SystemException
    {
        logger.info("Invoice Generation getBillsToGeneratePDF " + this.toString());
        String queryId = "BATCHINVOICESGENERATION.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        queryStr = queryStr.replace("[startIndex]", Long.toString(this.startIndex));
        queryStr = queryStr.replace("[endIndex]", Long.toString(this.endIndex));
        Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
        // TODO:CRM Fixed compilation Issue To be checked.
        classMap.put("bills", Bills.class);
        String[] billsFilter = new String[]{};
        logger.fatal("Executing Query  : " + queryStr);
        List<Bills> billList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, billsFilter, classMap, null);
        return billList;
    }


    @Override
    public String toString()
    {
        return "[startIndex=" + startIndex + ", endIndex=" + endIndex + "]";
    }
}