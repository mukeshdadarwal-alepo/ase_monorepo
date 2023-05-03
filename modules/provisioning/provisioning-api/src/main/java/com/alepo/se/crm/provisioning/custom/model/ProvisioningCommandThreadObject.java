/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.custom.model;

import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningThreadObject allows to add and configure multiple external
 * systems for provisioning service.
 */
public class ProvisioningCommandThreadObject
{

    /** The ctx identifier. */
    private String ctxIdentifier;
    /** Transaction start date. */
    private Date dateStamp;
    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandThreadObject.class);
    //
    private ProvisioningList commandList = new ProvisioningList();


    /**
     * Instantiates a new provisioning thread object.
     * 
     * @param ctxIdentifier the ctx identifier
     */
    public ProvisioningCommandThreadObject(String ctxIdentifier)
    {
        this.ctxIdentifier = ctxIdentifier;
        this.dateStamp = ContextHelperUtil.getContextDate();
    }


    /**
     * Sets the ctx identifier.
     * 
     * @param ctxIdentifier the new ctx identifier
     */
    public void setCtxIdentifier(String ctxIdentifier)
    {
        this.ctxIdentifier = ctxIdentifier;
    }


    /**
     * Returns the ctx identifier.
     * 
     * @return the ctx identifier
     */
    public String getCtxIdentifier()
    {
        return ctxIdentifier;
    }


    public Date getDateStamp()
    {
        return dateStamp;
    }


    public void setDateStamp(Date dateStamp)
    {
        this.dateStamp = dateStamp;
    }


    public boolean addToCommandList(ProvisioningCommandVO provisioningItem)
    {
        return this.commandList.add(provisioningItem);
    }


    public ProvisioningList getCommandList()
    {
        return commandList;
    }


    public void resetAndDeletePending()
    {
        deletePendingFromQueues();
        resetCommandList();
    }


    public void resetCommandList()
    {
        commandList.clear();
    }


    private void deletePendingFromQueues()
    {
        while (!commandList.isEmpty())
        {
            ProvisioningCommandVO provisioningObj = commandList.poll();
            try
            {
                ProvisioningLogsLocalServiceUtil.deleteProvisioningLogs(provisioningObj.getProvisioningLogIndex());
            }
            catch (Exception ex)
            {
                logger.error(ex.getMessage());
            }
        }
    }
}