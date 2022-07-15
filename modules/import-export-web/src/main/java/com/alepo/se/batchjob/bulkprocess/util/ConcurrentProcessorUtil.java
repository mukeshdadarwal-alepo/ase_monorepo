/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ImportFileProcessor contains methods to import the data file and access the
 * data.
 */
public class ConcurrentProcessorUtil implements Runnable
{

    private static ConcurrentSkipListMap<Long, ParallelProcessThread> runningJobs = new ConcurrentSkipListMap<Long, ParallelProcessThread>();
    private static int threadCount = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("BulkOperation", "BulkOperationThreadCount", ""), 5);


    public static ConcurrentSkipListMap<Long, ParallelProcessThread> getRunningJobs()
    {
        return runningJobs;
    }


    public static void setRunningJobs(ConcurrentSkipListMap<Long, ParallelProcessThread> runningJobs)
    {
        ConcurrentProcessorUtil.runningJobs = runningJobs;
    }

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(ConcurrentProcessorUtil.class);
    /** The status reporter_. */
    private StatusReporter statusReporter_;
    /** The import data. */
    private BatchImportData importData;
    private long batchLogIndex;


    public long getBatchLogIndex()
    {
        return batchLogIndex;
    }

    /** The import executor. */
    ExecutorService parallelExecutor;
    /** The status executor. */
    ScheduledExecutorService statusExecutor = Executors.newSingleThreadScheduledExecutor();
    /** The company id. */
    private ActionRequest actionRequest;
    private GenericPortlet genericPortlet;
    private String[] pKeys;


    /**
     * Instantiates a new import file processor.
     * 
     * @param genericAction
     *
     * @param data the data
     * @param companyId the company id
     * @throws SystemException
     */
    public ConcurrentProcessorUtil(GenericPortlet genericAction, ActionRequest actionRequest, String[] pKeys) throws SystemException
    {
        BatchImportLogs importObj = BatchImportLogsLocalServiceUtil
                .createBatchImportLogs(CounterLocalServiceUtil.increment(BatchImportLogs.class.getName()));
        String networkUUID = StringPool.BLANK;
        importObj.setIdentifier(getNetworkUUID());
        importObj.setImportDate(new Date());
        importObj.setImportedBy(UserObjectThreadLocal.getObject().getUser().getScreenName());
        importObj.setStatus(0);
        importObj.setNumOfThreads(threadCount);
        importObj.setImportFileName("Generic Action API");
        importObj.setImportInfo("<table class='statusTable'><tr><td></td>Queued for Parallel processing</td></table>");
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
    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.ase.util.ConcurrentProcessService#cancelImport()
     */
    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.ase.util.ConcurrentProcessService#run()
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
     * Removes the imported file.
     */
    /**
     * Logs the import status.
     *
     * @param status the status
     * @param importInfo the import info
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


    public void logSuccess(String[] dataset)
    {
        statusReporter_.logSuccess(0, "Procesed Successfully", dataset);
    }


    public void logRecord()
    {
        statusReporter_.logRecord();
    }


    public void logFailure(long errorCode, String errorMsg, String[] dataset)
    {
        logger.error("Import Failed: " + errorCode + "," + errorMsg + "," + Arrays.toString(dataset));
        statusReporter_.logFailure(errorCode, errorMsg, dataset);
    }


    public void logCurrentImportStatus()
    {
        statusReporter_.logStatus();
    }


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
