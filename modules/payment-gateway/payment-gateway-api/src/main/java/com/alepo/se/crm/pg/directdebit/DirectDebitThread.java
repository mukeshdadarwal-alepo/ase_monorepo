package com.alepo.se.crm.pg.directdebit;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang.StringUtils;


public class DirectDebitThread extends Thread
{

    private long startIndex;
    private long endIndex;
    private static final Log logger = LogFactoryUtil.getLog(DirectDebitThread.class);
    private AtomicInteger filesGenerated = new AtomicInteger(0);
    private static final PaymentGatewayUtil paymentGatewayUtil = PaymentGatewayUtil.getInstance();
    private Date date;
    private long companyId;


    public DirectDebitThread(long startIndex, long endIndex, Date date, long companyId)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.date = date;
        this.companyId = companyId;
    }


    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            long startTime = System.currentTimeMillis();
            List<Object> directDebitInvoiceList = getRecordsToProcessDirectDebit();
            for (Object directDebitInvoice : directDebitInvoiceList)
            {
                Object[] debitInvoice = (Object[]) directDebitInvoice;
                process(debitInvoice);
            }
            logger.info("Total Files Generated  " + filesGenerated.get());
            long processTime = System.currentTimeMillis() - startTime;
            logger.info("Direct Debit Process Finished in " + processTime + " ms.");
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        finally
        {
            this.startIndex = 0;
            this.endIndex = 0;
            this.date = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    @SuppressWarnings("unchecked")
    private List<Object> getRecordsToProcessDirectDebit() throws SystemException
    {
        logger.info("Getting Records To Process Direct Debit ");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        String endDate = AjaxHelper.getDbDateFormat(calendar.getTime());
        calendar.add(Calendar.MONTH, -1);
        String startDate = AjaxHelper.getDbDateFormat(calendar.getTime());
        logger.info("DirectDebitThread ---- startDate : " + startDate + " endDate: " + endDate);
        String queryId = "DIRECTDEBITINVOICES.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        queryStr = queryStr.replace("[startIndex]", Long.toString(this.startIndex));
        queryStr = queryStr.replace("[endIndex]", Long.toString(this.endIndex));
        queryStr = queryStr.replace("[startDate]", startDate);
        queryStr = queryStr.replace("[endDate]", endDate);
        logger.fatal("Executing Query  : " + queryStr);
        List<Object> billList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, 1000);
        return billList;
    }


    private void process(Object[] debitInvoice)
    {
        try
        {
            TransactionVo transactionVo = new TransactionVo(debitInvoice);
            logDebitTransaction(transactionVo);
            processDebitTransaction(transactionVo);
            filesGenerated.incrementAndGet();
        }
        catch (Exception ex)
        {
            logger.error("Transaction failed for : " + debitInvoice);
            logger.error(ex);
        }
    }


    private void logDebitTransaction(TransactionVo transactionVo) throws Exception
    {
        logger.debug("debitInvoice" + transactionVo);
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("createWebPaymentLogs");
        ctx.setValue("subscriberId", transactionVo.getSubscriberId());
        ctx.setValue("subscriberIndex", transactionVo.getSubscriberIndex());
        ctx.setValue("paymentStatus", "pending");
        ctx.setValue("gatewayIndex", transactionVo.getGatewayIndex());
        ctx.setValue("version", transactionVo.getVersion());
        ctx.setValue("amount", transactionVo.getBills().getTotal());
        ctx.setValue("invoiceNumber", transactionVo.getBills().getBillIndex());
        ctx.setValue("paymentDate", transactionVo.getTransactionDate());
        ctx.setValue("lastProcessingDate", transactionVo.getTransactionDate());
        ctx.setValue("txn_ref", transactionVo.getTransactionId());
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger.debug("Response of createWebPaymentLogs");
        if (response.getStatusCode() != 0)
        {
            logger.error("DirectDebit payment Failed for subscriber :" + transactionVo.getSubscriberId() + " transaction id  "
                    + transactionVo.getTransactionId() + " with reason :" + response.getStatusMessage() + " for bill index :"
                    + transactionVo.getBills().getBillIndex());
        }
        WebPaymentLogs logs = (WebPaymentLogs) response.getKeyparamMap().get("entity");
        transactionVo.setWebPaymentLongIndex(logs.getPaymentLogIndex());
    }


    private void processDebitTransaction(TransactionVo transactionVo) throws Exception
    {
        logger.debug("debitInvoice" + transactionVo);
        Map<String, Object> transactionMap = new HashMap<>();
        // Putting required transaction parameter in map
        putTransactionParameter(transactionVo, transactionMap);
        // Putting subscriber properties in map
        putSubsciberAsMap(transactionVo, transactionMap);
        // Encrypting parameter entries for s2s payment processor
        encryptTransactionMap(transactionMap);
        // Processing S2SPayment
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("processS2SPayment");
        ctx.getKeyparamMap().putAll(transactionMap);
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        logger.debug("Response of processS2SPayment");
        if (response.getStatusCode() != 0)
        {
            throw new AlepoCustomException("DirectDebit", BasicErrorCodes.KEY_DIRECT_DEBIT_FAILED, response.getStatusMessage());
        }
    }


    private void encryptTransactionMap(Map<String, Object> transactionMap)
    {
        for (Entry<String, Object> entry : transactionMap.entrySet())
        {
            if (StringUtils.isNotEmpty(String.valueOf(entry.getValue())))
            {
                transactionMap.put(entry.getKey(), paymentGatewayUtil.encryptValue(String.valueOf(entry.getValue())));
            }
            else
            {
                transactionMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
    }


    private void putSubsciberAsMap(TransactionVo transactionVo, Map<String, Object> transactionMap) throws Exception
    {
        transactionMap.putAll(UIHelper.getObjectPropertiesAsMap(transactionVo.getSubscriber()));
        transactionMap.putAll(UIHelper.getObjectPropertiesAsMap(transactionVo.getSubscriberDetail()));
    }


    private void putTransactionParameter(TransactionVo transactionVo, Map<String, Object> transactionMap)
    {
        transactionMap.put("subscriberId", transactionVo.getSubscriberId());
        transactionMap.put("subscriberIndex", String.valueOf(transactionVo.getSubscriberIndex()));
        transactionMap.put("paymentLogIndex", String.valueOf(transactionVo.getWebPaymentLongIndex()));
        transactionMap.put("gatewayIndex", String.valueOf(transactionVo.getGatewayIndex()));
        transactionMap.put("amount", String.valueOf(transactionVo.getBills().getUnpaidAmount()));
        transactionMap.put("invoiceNumber", String.valueOf(transactionVo.getBills().getBillIndex()));
        transactionMap.put("paymentDate", transactionVo.getTransactionDate());
        transactionMap.put("lastProcessingDate", transactionVo.getTransactionDate());
        transactionMap.put("txn_ref", transactionVo.getTransactionId());
        // Putting Subscriber Account Values in Map
        transactionMap.put("AccountHolderName", transactionVo.getSubscriberAccount().getAccountHoldersName());
        transactionMap.put("BankName", transactionVo.getSubscriberAccount().getBankName());
        transactionMap.put("AccountNumber", transactionVo.getSubscriberAccount().getAccountNumber());
        transactionMap.put("BranchAddress", transactionVo.getSubscriberAccount().getBranchAddress());
        transactionMap.put("BranchCode", transactionVo.getSubscriberAccount().getBranchCode());
        transactionMap.put("AccountType", transactionVo.getSubscriberAccount().getAccountType());
    }


    @Override
    public String toString()
    {
        return "[startIndex=" + startIndex + ", endIndex=" + endIndex + "]";
    }
}