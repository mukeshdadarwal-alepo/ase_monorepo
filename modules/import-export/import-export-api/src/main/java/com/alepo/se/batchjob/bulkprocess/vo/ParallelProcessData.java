package com.alepo.se.batchjob.bulkprocess.vo;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.batchjob.bulkprocess.util.ConcurrentProcessorUtil;

import javax.portlet.ActionRequest;


/**
 * The ParallelProcessData class is designed to facilitate the handling of data in
 * parallel processing scenarios. It provides a structure to store and manage data that is
 * being processed concurrently by multiple threads or processes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ParallelProcessData
{

    /**
     * Retrieves the index used for batch import logging.
     *
     * This method returns the numerical index that is used to track or reference a batch
     * import operation in the system's logs. This index is previously set by
     * setBatchImportLogIndex.
     *
     * @return The numerical index for the batch import log.
     *
     * @AIGeneratedComment.
     */
    public long getBatchImportLogIndex()
    {
        return batchImportLogIndex;
    }


    /**
     * Sets the index used for batch import logging.
     *
     * This method sets a numerical index that can be used to track or reference a batch
     * import operation in the system's logs.
     *
     * @param batchImportLogIndex The numerical index for the batch import log.
     *
     * @AIGeneratedComment.
     */
    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        this.batchImportLogIndex = batchImportLogIndex;
    }


    /**
     * Retrieves the array of primary keys.
     *
     * This method returns the array of primary key strings that have been previously set.
     * These keys can be used to uniquely identify records or entities.
     *
     * @return An array of primary key strings, or null if they have not been set.
     *
     * @AIGeneratedComment.
     */
    public String[] getpKeys()
    {
        return pKeys;
    }


    /**
     * Sets the array of primary keys.
     *
     * This method allows setting an array of primary key strings, typically used to
     * identify records or entities uniquely.
     *
     * @param pKeys An array of primary key strings to be set.
     *
     * @AIGeneratedComment.
     */
    public void setpKeys(String[] pKeys)
    {
        this.pKeys = pKeys;
    }


    /**
     * Retrieves the GenericPortlet object.
     *
     * This method returns the GenericPortlet object that has been previously set. This
     * object can be used to handle generic portlet actions.
     *
     * @return The GenericPortlet object, or null if it has not been set.
     *
     * @AIGeneratedComment.
     */
    public GenericPortlet getGenericAction()
    {
        return genericPortlet;
    }


    /**
     * Sets the GenericPortlet object.
     *
     * This method allows setting the GenericPortlet object which can be used for handling
     * generic portlet actions.
     *
     * @param genericPortlet The GenericPortlet object to be set.
     *
     * @AIGeneratedComment.
     */
    public void setGenericAction(GenericPortlet genericPortlet)
    {
        this.genericPortlet = genericPortlet;
    }


    /**
     * Gets the ConcurrentProcessorUtil instance.
     *
     * This method returns the ConcurrentProcessorUtil instance that has been previously
     * set. It provides utility methods for concurrent processing.
     *
     * @return The ConcurrentProcessorUtil instance, or null if it has not been set.
     *
     * @AIGeneratedComment.
     */
    public ConcurrentProcessorUtil getConcurrentProcessorUtil()
    {
        return concurrentProcessorUtil;
    }


    /**
     * Sets the ConcurrentProcessorUtil instance.
     *
     * This method allows the injection of a ConcurrentProcessorUtil instance that can be
     * used for managing concurrent processing tasks.
     *
     * @param concurrentProcessorUtil The ConcurrentProcessorUtil instance to be set.
     *
     * @AIGeneratedComment.
     */
    public void setConcurrentProcessorUtil(ConcurrentProcessorUtil concurrentProcessorUtil)
    {
        this.concurrentProcessorUtil = concurrentProcessorUtil;
    }

    private long batchImportLogIndex;
    private String[] pKeys;
    private GenericPortlet genericPortlet;
    private ConcurrentProcessorUtil concurrentProcessorUtil;
    private ActionRequest actionRequest;
    private long companyId;


    /**
     * Retrieves the current ActionRequest object.
     *
     * This method returns the ActionRequest object that has been previously set. This can
     * be used in the context of a portlet action.
     *
     * @return The current ActionRequest object, or null if it has not been set.
     *
     * @AIGeneratedComment.
     */
    public ActionRequest getActionRequest()
    {
        return actionRequest;
    }


    /**
     * Sets the ActionRequest object.
     *
     * This method allows setting the ActionRequest object which can be used for handling
     * action requests in a portlet.
     *
     * @param actionRequest The ActionRequest object to be set.
     *
     * @AIGeneratedComment.
     */
    public void setActionRequest(ActionRequest actionRequest)
    {
        this.actionRequest = actionRequest;
    }

    /**
     * Gets the company ID for multi-tenant context.
     *
     * @return The company ID
     */
    public long getCompanyId()
    {
        return companyId;
    }

    /**
     * Sets the company ID for multi-tenant context.
     *
     * @param companyId The company ID to set
     */
    public void setCompanyId(long companyId)
    {
        this.companyId = companyId;
    }

}
