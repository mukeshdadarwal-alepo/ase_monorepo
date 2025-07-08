package com.alepo.se.batchjob.bulkprocess.util;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.rmi.dgc.VMID;
import java.util.Arrays;
import java.util.Date;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.portlet.ActionRequest;

import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.batchjob.bulkprocess.ParallelProcessThread;
import com.alepo.se.batchjob.bulkprocess.vo.ParallelProcessData;
import com.alepo.se.batchjob.importutil.StatusReporter;
import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.service.BatchImportLogsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The ConcurrentProcessorUtil class provides a utility for managing parallel processing
 * threads.
 *
 * It implements the Runnable interface, allowing instances of this class to be executed
 * by a thread. The class is responsible for orchestrating the execution and management of
 * jobs that are processed in parallel.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ConcurrentProcessorUtil implements Runnable
{

    /**
     * A thread-safe collection that holds the running jobs with their job IDs as keys and
     * the ParallelProcessThread instances as values.
     *
     * @AIGeneratedComment.
     */
    private static ConcurrentSkipListMap<Long, ParallelProcessThread> runningJobs = new ConcurrentSkipListMap<Long, ParallelProcessThread>();


    /**
     * Retrieves a thread-safe snapshot of the currently running jobs.
     *
     * @return A ConcurrentSkipListMap where the keys are job IDs and the values are the
     *         corresponding running ParallelProcessThread instances.
     *
     * @AIGeneratedComment.
     */
    public static ConcurrentSkipListMap<Long, ParallelProcessThread> getRunningJobs()
    {
        return runningJobs;
    }


    /**
     * Sets the map of currently running jobs. This static method updates the reference to
     * the map that tracks all running job threads, allowing for management and monitoring
     * of concurrent processes.
     *
     * @param runningJobs A ConcurrentSkipListMap with job identifiers as keys and
     *            corresponding thread objects as values.
     *
     * @AIGeneratedComment.
     */
    public static void setRunningJobs(ConcurrentSkipListMap<Long, ParallelProcessThread> runningJobs)
    {
        ConcurrentProcessorUtil.runningJobs = runningJobs;
    }

    private static Log logger = LogFactoryUtil.getLog(ConcurrentProcessorUtil.class);
    private StatusReporter statusReporter_;
    private BatchImportData importData;
    private long batchLogIndex;
    private long companyId;



    /**
     * Retrieves the index of the batch log. This method is used to obtain the index that
     * uniquely identifies the batch process in the logging system, which can be used for
     * tracking and correlation purposes.
     *
     * @return The index of the batch log as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getBatchLogIndex()
    {
        return batchLogIndex;
    }

    ExecutorService parallelExecutor;
    ScheduledExecutorService statusExecutor = Executors.newSingleThreadScheduledExecutor();
    private ActionRequest actionRequest;
    private GenericPortlet genericPortlet;
    private String[] pKeys;


    /**
     * Initializes a new instance of ConcurrentProcessorUtil with the specified
     * parameters. This constructor sets up the processor utility with the necessary
     * context for handling portlet actions and processing keys.
     *
     * @param genericPortlet The GenericPortlet instance associated with this processor.
     * @param actionRequest The ActionRequest object containing request data.
     * @param pKeys An array of processing keys.
     * @throws SystemException If there is a system-level error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ConcurrentProcessorUtil(GenericPortlet genericPortlet, ActionRequest actionRequest, String[] pKeys) throws SystemException
    {
        this.companyId = CompanyThreadLocal.getCompanyId();
        int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("BulkOperation", "BulkOperationThreadCount", ""), 5);
        BatchImportLogs importObj = BatchImportLogsLocalServiceUtil
                .createBatchImportLogs(CounterLocalServiceUtil.increment(BatchImportLogs.class.getName()));
        String networkUUID = StringPool.BLANK;
        importObj.setCompanyId(CompanyThreadLocal.getCompanyId());
        importObj.setIdentifier(getNetworkUUID());
        importObj.setImportDate(new Date());
        importObj.setImportedBy(UserObjectThreadLocal.getObject().getUser().getScreenName());
        importObj.setStatus(0);
        importObj.setNumOfThreads(threadCount);
        importObj.setImportFileName("Generic Action API");
        importObj.setImportInfo("<table class='statusTable'><tr><td></td>Queued for Parallel processing</td></table>");
        importObj.setCompanyId(this.companyId);
        importObj = BatchImportLogsLocalServiceUtil.addBatchImportLogs(importObj);
        batchLogIndex = importObj.getBatchImportLogIndex();
        this.importData = new BatchImportData();
        this.importData.setBatchImportLogObj(importObj);
        this.importData.setCommandName(actionRequest.getParameter(StringPoolExt.CMD));
        this.importData.setFileName("Generic API");
        this.importData.setImportedByUserId(UserObjectThreadLocal.getObject().getUser().getScreenName());
        this.importData.setNumberOfThreads(threadCount);
        parallelExecutor = Executors.newFixedThreadPool(importData.getNumberOfThreads());
        this.actionRequest = actionRequest;
        this.pKeys = pKeys;
        this.genericPortlet = genericPortlet;
    }


    /**
     * The main execution method for the thread. This method is called when the thread is
     * started and contains the logic for the concurrent processing of import operations.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        statusReporter_ = new StatusReporter(importData);
        statusExecutor.scheduleAtFixedRate(statusReporter_, 10, 5, TimeUnit.SECONDS);
        logger.info("Import Executor Initialized with [" + importData.getNumberOfThreads() + "] threads. Also statusExecutor Initialized");
        try
        {
            BatchImportLogs importObj = importData.getBatchImportLogObj();
            importObj.setStatus(1);
            importObj.setImportInfo("Import Started");
            logger.info("Added log with index " + batchLogIndex);
            int processPerThread = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("BulkOperation", "NumberOfProcessPerThreads", ""), 50);
            ParallelProcessThread thread;
            ParallelProcessData parallelProcessData = new ParallelProcessData();
            parallelProcessData.setActionRequest(actionRequest);
            parallelProcessData.setBatchImportLogIndex(batchLogIndex);
            parallelProcessData.setConcurrentProcessorUtil(this);
            parallelProcessData.setGenericAction(genericPortlet);
            parallelProcessData.setpKeys(pKeys);
            parallelProcessData.setCompanyId(this.companyId);
            for (int i = 0; i < pKeys.length; i += processPerThread)
            {
                logger.info("Thread created " + i);
                thread = new ParallelProcessThread(i, ((i - 1) + processPerThread), parallelProcessData);
                parallelExecutor.execute(thread);
                getRunningJobs().put(Long.valueOf(i), thread);
            }
            statusReporter_.run();
            while (getRunningJobs().size() != 0)
            {
                Thread.sleep(200);
            }
            statusExecutor.shutdownNow();
            parallelExecutor.shutdown();
            parallelExecutor.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
            logger.info("Import Process Finished. Shutting down the Service Executors");
            statusReporter_.logStatus();
            logImportStatus(2, "Finished");
            logger.info("Job Completed");
        }
        catch (Exception e)
        {
            logger.error(e);
            // log failure here...
            logImportStatus(5, e.getMessage());
        }
    }


    /**
     * Logs the status of the import operation with additional information. This private
     * method is used internally to log various status updates along with descriptive
     * information, which can be used for detailed monitoring and logging.
     *
     * @param status The status code of the import operation.
     * @param importInfo Descriptive information about the import status.
     *
     * @AIGeneratedComment.
     */
    private void logImportStatus(int status, String importInfo)
    {
        try
        {
            BatchImportLogs batchImportLogObj = importData.getBatchImportLogObj();
            batchImportLogObj.setStatus(status);
            BatchImportLogsLocalServiceUtil.updateBatchImportLogs(batchImportLogObj);
        }
        catch (Exception ex)
        {
            logger.error(ex);
        }
    }


    /**
     * Logs a successful processing of a dataset during an import operation. This method
     * records the details of the dataset that was successfully processed, which can be
     * used for confirmation and success rate tracking.
     *
     * @param dataset The dataset that was successfully processed.
     *
     * @AIGeneratedComment.
     */
    public void logSuccess(String[] dataset)
    {
        statusReporter_.logSuccess(0, "Procesed Successfully", dataset);
    }


    /**
     * Logs a single record during an import operation. This method is intended to log
     * details of each record as it is processed, which can be useful for audit trails and
     * detailed monitoring.
     *
     * @AIGeneratedComment.
     */
    public void logRecord()
    {
        statusReporter_.logRecord();
    }


    /**
     * Logs a failure occurrence during an import operation. This method captures the
     * error code, a descriptive error message, and the dataset related to the failure,
     * which can be used for debugging and error tracking.
     *
     * @param errorCode The error code associated with the failure.
     * @param errorMsg The descriptive error message.
     * @param dataset The dataset associated with the failure.
     *
     * @AIGeneratedComment.
     */
    public void logFailure(long errorCode, String errorMsg, String[] dataset)
    {
        logger.error("Import Failed: " + errorCode + "," + errorMsg + "," + Arrays.toString(dataset));
        statusReporter_.logFailure(errorCode, errorMsg, dataset);
    }


    /**
     * Logs the current status of the import operation. This method is used to record the
     * status at the current point in time, which may be helpful for monitoring and
     * debugging purposes.
     *
     * @AIGeneratedComment.
     */
    public void logCurrentImportStatus()
    {
        statusReporter_.logStatus();
    }


    /**
     * Retrieves the UUID (Universally Unique Identifier) of the network. This method is
     * private and final, indicating it cannot be overridden. It is used internally to
     * uniquely identify the network within the system.
     *
     * @return The UUID of the network as a String.
     *
     * @AIGeneratedComment.
     */
    final private String getNetworkUUID()
    {
        VMID vmid = new VMID();
        logger.info("Java virtual machine id " + vmid.toString());
        if (vmid != null && !StringUtils.isEmpty(vmid.toString()))
        {
            return vmid.toString().split(":")[0];
        }
        try
        {
            return InetAddress.getLocalHost().toString();
        }
        catch (UnknownHostException e)
        {
            logger.trace(e.getMessage());
        }
        return "";
    }
}
