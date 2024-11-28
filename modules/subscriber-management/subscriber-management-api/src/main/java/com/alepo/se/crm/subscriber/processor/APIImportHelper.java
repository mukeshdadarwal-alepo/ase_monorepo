package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportFiles;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportFilesLocalServiceUtil;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.utils.CompressionUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import javax.xml.bind.DatatypeConverter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The APIImportHelper class is designed to assist with the import of API data into the
 * system. It implements the Runnable interface, allowing instances of this class to be
 * executed by a thread. The class is responsible for managing the import process,
 * including parsing input data, validating it, and storing it in the system, all while
 * running potentially as part of a multi-threaded operation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class APIImportHelper implements Runnable
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    //
    DelegateContext ctx;
    long companyId;
    long batchImportLogIndex;


    /**
     * Constructs an APIImportHelper object with the specified delegate context and
     * company identifier. This constructor initializes the helper with the necessary
     * context for performing API import operations for a specific company within the
     * system.
     *
     * @param ctx The delegate context that provides access to system resources and
     *            services needed during the import.
     * @param companyId The unique identifier of the company for which the import is being
     *            performed.
     * @throws AlepoCustomException If the initialization of the APIImportHelper
     *             encounters an issue.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * The entry point for the thread when the APIImportHelper is executed as part of a
     * threading framework. This method contains the core logic for initiating the import
     * process, handling the import tasks, and managing the lifecycle of the import
     * operation.
     *
     * @throws AlepoCustomException If the import process encounters an unrecoverable
     *             error that necessitates aborting the operation.
     *
     * @AIGeneratedComment.
     */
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
     * Logs the current status of the batch import operation. This method is used to
     * record the progress or any errors that occur during the import process by updating
     * the importDataObject with the new status.
     *
     * @param status The current status code of the import operation, typically indicating
     *            success or a specific type of failure.
     * @param importDataObject The BatchImportData object that holds the details of the
     *            import operation to be logged.
     * @throws AlepoCustomException If logging the status encounters any issues that
     *             require the operation to be halted.
     *
     * @AIGeneratedComment.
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


    /**
     * Constructs a BatchImportData object using the information contained in the provided
     * BatchImportLogs instance. This method extracts necessary details from the import
     * logs to create an import data object that will be used further in the import
     * process.
     *
     * @param importObj The BatchImportLogs instance containing the data to be used for
     *            creating the import data object.
     * @return A BatchImportData object populated with the information extracted from the
     *         provided BatchImportLogs.
     *
     * @AIGeneratedComment.
     */
    private BatchImportData createImportDataObject(BatchImportLogs importObj)
    {
        BatchImportData importData = new BatchImportData();
        importData.setFileName(StringPool.DASH);
        importData.setNumberOfThreads(importObj.getNumOfThreads());
        importData.setImportedByUserId(importObj.getImportedBy());
        importData.setBatchImportLogObj(importObj);
        return importData;
    }


    /**
     * Creates a new BatchImportLogs object populated with the provided context, thread
     * count, and JSON string. This method is responsible for initializing the
     * BatchImportLogs with the relevant data needed for tracking the progress of a batch
     * import operation.
     *
     * @param ctx The delegate context associated with the current operation.
     * @param threadCountFromCtx The number of threads being used for the batch import,
     *            obtained from the context.
     * @param jsonString The JSON string containing the data to be imported.
     * @return A new instance of BatchImportLogs, initialized with the context, thread
     *         count, and JSON data.
     *
     * @AIGeneratedComment.
     */
    private BatchImportLogs createBatchImportLogs(DelegateContext ctx, String threadCountFromCtx, String jsonString)
            throws AlepoCustomException, SystemException
    {
        try
        {
            logger_.info("Starting bulk import by API");
            BatchImportLogs importObj = BatchImportLogsLocalServiceUtil.createBatchImportLogs(batchImportLogIndex);
            importObj.setIdentifier(StringPool.SPACE);
            importObj.setImportDate(new Date());
            importObj.setImportedBy(ctx.getUser().getScreenName());
            importObj.setStatus(1);
            importObj.setImportInfo("Import Started by API");
            importObj.setNumOfThreads(GetterUtil.getInteger(threadCountFromCtx));
            importObj.setImportFileName("ImportedByAPI.txt");
            logger_.info("importObj.."+importObj);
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