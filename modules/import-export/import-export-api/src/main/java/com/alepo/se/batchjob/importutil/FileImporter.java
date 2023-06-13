/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil;

import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;

import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * The class FileImporter allows to import the data file into the system.
 * 
 */
public final class FileImporter
{

    /** The instance. */
    private static FileImporter instance = new FileImporter();
    /** The batch importer. */
    private static ExecutorService batchImporter = Executors.newFixedThreadPool(5);
    /** The running jobs. */
    private static ConcurrentSkipListMap<Long, ImportFileProcessor> runningJobs = new ConcurrentSkipListMap<Long, ImportFileProcessor>();
    /** The lock. */
    private static Object lock = new Object();


    /**
     * Instantiates a new file importer.
     */
    private FileImporter()
    {
    }


    /**
     * Returns the single instance of file importer.
     *
     * @return single instance of FileImporter
     */
    public static FileImporter getInstance()
    {
        return instance;
    }


    /**
     * Starts the import of data.
     *
     * @param data the data
     */
    public void startImport(BatchImportData data)
    {
        UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
        ImportFileProcessor importFileProcessor = new ImportFileProcessor(data, userThreadObject);
        addImportJob(data.getBatchImportLogObj().getBatchImportLogIndex(), importFileProcessor);
        batchImporter.execute(importFileProcessor);
    }


    /**
     * Adds the import job.
     *
     * @param importLogIndex the import log index
     * @param importFileProcessor the import file processor
     */
    public void addImportJob(Long importLogIndex, ImportFileProcessor importFileProcessor)
    {
        synchronized (lock)
        {
            getRunningJobs().put(importLogIndex, importFileProcessor);
        }
    }


    /**
     * Removes the import job.
     *
     * @param importLogIndex the import log index
     */
    public void removeImportJob(Long importLogIndex)
    {
        synchronized (lock)
        {
            getRunningJobs().remove(importLogIndex);
        }
    }


    /**
     * Cancels the import.
     *
     * @param importIndex the import index
     * @throws Exception the exception
     */
    public void cancelImport(long importIndex) throws Exception
    {
        synchronized (lock)
        {
            if (getRunningJobs().containsKey(importIndex))
            {
                ImportFileProcessor importFileProcessor = getRunningJobs().get(importIndex);
                importFileProcessor.cancelImport();
            }
        }
    }


    /**
     * Returns the running job.
     *
     * @return the running jobs
     */
    public static ConcurrentSkipListMap<Long, ImportFileProcessor> getRunningJobs()
    {
        return runningJobs;
    }


    /**
     * Logs the current import status.
     *
     * @param importIndex the import index
     */
    public void logCurrentStatus(long importIndex)
    {
        synchronized (lock)
        {
            if (getRunningJobs().containsKey(importIndex))
            {
                ImportFileProcessor importFileProcessor = getRunningJobs().get(importIndex);
                importFileProcessor.logCurrentImportStatus();
            }
        }
    }
}
