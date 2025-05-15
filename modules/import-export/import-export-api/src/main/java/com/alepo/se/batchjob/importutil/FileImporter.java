package com.alepo.se.batchjob.importutil;

import com.alepo.se.batchjob.importutil.vo.BatchImportData;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * The FileImporter class provides functionality to import files into the system.
 *
 * It is designed as a final class with a private constructor to implement the Singleton
 * design pattern. This ensures that only one instance of the FileImporter can exist,
 * providing a centralized point of control over file import operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class FileImporter
{

    /**
     * The static instance of the FileImporter class. This is a singleton instance used to
     * ensure that only one instance of FileImporter is created and used throughout the
     * application.
     *
     * @AIGeneratedComment.
     */
    private static FileImporter instance = new FileImporter();
    private static ExecutorService batchImporter = Executors.newFixedThreadPool(5);
    /**
     * A thread-safe collection that holds the running import jobs indexed by their unique
     * identifier.
     *
     * @AIGeneratedComment.
     */
    private static ConcurrentSkipListMap<Long, ImportFileProcessor> runningJobs = new ConcurrentSkipListMap<Long, ImportFileProcessor>();
    /**
     * A lock object used for synchronizing access to the singleton instance.
     *
     * @AIGeneratedComment.
     */
    private static Object lock = new Object();


    /**
     * Private constructor to prevent instantiation of this class. This constructor is
     * part of the singleton pattern to ensure only one FileImporter instance exists.
     *
     * @AIGeneratedComment.
     */
    private FileImporter()
    {
    }


    /**
     * Provides access to the singleton instance of the FileImporter. This method ensures
     * that only one instance of the FileImporter is used throughout the application.
     *
     * @return The single instance of FileImporter.
     *
     * @AIGeneratedComment.
     */
    public static FileImporter getInstance()
    {
        return instance;
    }


    /**
     * Initiates the import process for the provided batch of data. This method sets up
     * and starts an import job for the given BatchImportData.
     *
     * @param data The BatchImportData containing information and data to be imported.
     *
     * @AIGeneratedComment.
     */
    public void startImport(BatchImportData data)
    {
        UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
        ImportFileProcessor importFileProcessor = new ImportFileProcessor(data, userThreadObject, CompanyThreadLocal.getCompanyId());
        addImportJob(data.getBatchImportLogObj().getBatchImportLogIndex(), importFileProcessor);
        batchImporter.execute(importFileProcessor);
    }


    /**
     * Adds a new import job to the running jobs list. This method registers an import job
     * so it can be managed and monitored.
     *
     * @param importLogIndex The index to associate with the import job.
     * @param importFileProcessor The ImportFileProcessor instance handling the import
     *            job.
     *
     * @AIGeneratedComment.
     */
    public void addImportJob(Long importLogIndex, ImportFileProcessor importFileProcessor)
    {
        synchronized (lock)
        {
            getRunningJobs().put(importLogIndex, importFileProcessor);
        }
    }


    /**
     * Removes the import job from the list of running jobs. This method is typically
     * called after an import job completes or fails to clean up resources.
     *
     * @param importLogIndex The index of the import job to remove.
     *
     * @AIGeneratedComment.
     */
    public void removeImportJob(Long importLogIndex)
    {
        synchronized (lock)
        {
            getRunningJobs().remove(importLogIndex);
        }
    }


    /**
     * Attempts to cancel an ongoing import job identified by the importIndex. If the job
     * is found and in a cancellable state, it will be terminated.
     *
     * @param importIndex The index of the import job to cancel.
     * @throws Exception if the import job cannot be cancelled or if the job is not found.
     *
     * @AIGeneratedComment.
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
     * Retrieves a thread-safe snapshot of the currently running import jobs. This method
     * provides access to the list of import jobs that are actively being processed.
     *
     * @return A ConcurrentSkipListMap where the key is the import job index and the value
     *         is the ImportFileProcessor handling the job.
     *
     * @AIGeneratedComment.
     */
    public static ConcurrentSkipListMap<Long, ImportFileProcessor> getRunningJobs()
    {
        return runningJobs;
    }


    /**
     * Logs the current status of the import process identified by the importIndex. This
     * method is typically called to audit or debug the state of an ongoing import job.
     *
     * @param importIndex The index of the import job whose status needs to be logged.
     *
     * @AIGeneratedComment.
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
