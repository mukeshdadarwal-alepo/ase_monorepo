package com.alepo.se.crm.subscriber.processor;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import javax.xml.bind.DatatypeConverter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.processor.base.BasicErrorCodes;
import com.alepo.se.batchjob.model.BatchImportFiles;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportFilesLocalServiceUtil;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.product.importutil.vo.BatchImportData;
import com.alepo.util.CompressionUtils;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


public class APIImportHelper implements Runnable
{

    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    //
    DelegateContext ctx;
    long companyId;
    long batchImportLogIndex;

    public APIImportHelper(DelegateContext ctx, long companyId) throws AlepoCustomException
    {
        this.ctx = ctx;
        this.companyId = companyId;
        try
        {
            batchImportLogIndex = CounterLocalServiceUtil.increment(BatchImportLogs.class.getName());
            ctx.setValue("batchImportLogsIndex", batchImportLogIndex);
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), e.getMessage());
        }
    }


    @Override
    public void run()
    {
        try
        {
            String operation = ctx.getStringValue("operationName");
            String threadCountFromCtx = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "ThreadCountForImportAPI");
            ExecutorService executorService = Executors.newFixedThreadPool(Integer.parseInt(threadCountFromCtx));
            String jsonString = ctx.getStringValue("jsonArray");
            JSONArray jsonArr = new JSONArray(jsonString);
            BatchImportLogs batchImportLogs = createBatchImportLogs(ctx, threadCountFromCtx, jsonString);
            BatchImportData importDataObject = createImportDataObject(batchImportLogs);
            for (int i = 0; i < jsonArr.length(); i++)
            {
                JSONObject jsonObj = jsonArr.getJSONObject(i);
                Runnable execturorThread = new ImportExecutorAPI(jsonObj, operation, companyId, importDataObject);
                executorService.execute(execturorThread);
            }
            executorService.shutdown();
            executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
            logImportStatus(2, importDataObject);
        }
        catch (AlepoCustomException | SystemException | JSONException | InterruptedException e)
        {
            logger_.error(e.getMessage());
        }
    }


    /**
     * Logs the import status.
     *
     * @param status the status
     * @param importInfo the import info
     */
    private void logImportStatus(int status, BatchImportData importDataObject)
    {
        try
        {
            BatchImportLogs batchImportLogObj = importDataObject.getBatchImportLogObj();
            batchImportLogObj.setStatus(status);
            BatchImportLogsLocalServiceUtil.updateBatchImportLogs(batchImportLogObj);
        }
        catch (Exception ex)
        {
            logger_.error(ex);
        }
    }


    private BatchImportData createImportDataObject(BatchImportLogs importObj)
    {
        BatchImportData importData = new BatchImportData();
        importData.setFileName(StringPool.DASH);
        importData.setNumberOfThreads(importObj.getNumOfThreads());
        importData.setImportedByUserId(importObj.getImportedBy());
        importData.setBatchImportLogObj(importObj);
        return importData;
    }


    private BatchImportLogs createBatchImportLogs(DelegateContext ctx, String threadCountFromCtx, String jsonString)
            throws AlepoCustomException, SystemException
    {
        try
        {
            logger_.info("Starting bulk import by API");
            BatchImportLogs importObj = BatchImportLogsLocalServiceUtil.createBatchImportLogs(batchImportLogIndex);
            importObj.setIdentifier("");
            importObj.setImportDate(new Date());
            importObj.setImportedBy(ctx.getUser().getScreenName());
            importObj.setStatus(1);
            importObj.setImportInfo("Import Started by API");
            importObj.setNumOfThreads(GetterUtil.getInteger(threadCountFromCtx));
            importObj.setImportFileName("ImportedByAPI.txt");
            importObj = BatchImportLogsLocalServiceUtil.addBatchImportLogs(importObj);
            byte[] contents = CompressionUtils.compress(jsonString.getBytes());
            BatchImportFiles file = BatchImportFilesLocalServiceUtil.createBatchImportFiles(importObj.getBatchImportLogIndex());
            file.setImportFileContents(DatatypeConverter.printHexBinary(contents));
            BatchImportFilesLocalServiceUtil.addBatchImportFiles(file);
            return importObj;
        }
        catch (IOException ex)
        {
            throw new AlepoCustomException("BatchImport", BasicErrorCodes.KEY_FAILED_TO_IMPORT, ex);
        }
    }
}