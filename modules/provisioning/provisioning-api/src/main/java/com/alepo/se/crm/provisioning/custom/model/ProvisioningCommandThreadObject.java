package com.alepo.se.crm.provisioning.custom.model;

import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;


/**
 * The ProvisioningCommandThreadObject class serves as a container for managing
 * provisioning commands.
 *
 * This class encapsulates the functionality required to handle the execution of various
 * provisioning commands in a multi-threaded environment. It maintains a commandList to
 * queue and process commands sequentially or in parallel, depending on the implementation
 * of the ProvisioningList.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningCommandThreadObject
{

    private String ctxIdentifier;
    private Date dateStamp;
    private static Log logger = LogFactoryUtil.getLog(ProvisioningCommandThreadObject.class);
    /**
     * The commandList holds a list of provisioning commands to be executed. It is
     * initialized as a new instance of ProvisioningList, which is a custom data structure
     * designed to manage and queue provisioning commands for processing.
     *
     * @AIGeneratedComment.
     */
    //
    private ProvisioningList commandList = new ProvisioningList();


    /**
     * Constructs a new ProvisioningCommandThreadObject with the specified context
     * identifier. This constructor initializes a new instance of the provisioning command
     * thread object, setting the context identifier to track the provisioning operations
     * executed by this thread.
     *
     * @param ctxIdentifier The unique identifier for the provisioning context associated
     *            with this object.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningCommandThreadObject(String ctxIdentifier)
    {
        this.ctxIdentifier = ctxIdentifier;
        this.dateStamp = ContextHelperUtil.getContextDate();
    }


    /**
     * Sets the context identifier for the provisioning operation. This method assigns a
     * unique identifier to the provisioning operation, which is used to track and manage
     * the operation within the system.
     *
     * @param ctxIdentifier The unique identifier to set for the provisioning context.
     *
     * @AIGeneratedComment.
     */
    public void setCtxIdentifier(String ctxIdentifier)
    {
        this.ctxIdentifier = ctxIdentifier;
    }


    /**
     * Gets the context identifier associated with the provisioning operation. This method
     * retrieves the unique identifier that correlates to the specific provisioning
     * context, aiding in identifying and tracking the operation.
     *
     * @return The context identifier for the provisioning operation.
     *
     * @AIGeneratedComment.
     */
    public String getCtxIdentifier()
    {
        return ctxIdentifier;
    }


    /**
     * Retrieves the date stamp of the provisioning operation. This method is used to
     * obtain the timestamp that was set for the provisioning operation, which can be
     * useful for auditing or monitoring the operation's progress.
     *
     * @return The date and time stamp of the operation.
     *
     * @AIGeneratedComment.
     */
    public Date getDateStamp()
    {
        return dateStamp;
    }


    /**
     * Sets the date stamp for the provisioning operation. This method is used to record
     * the time at which the provisioning operation was initiated, providing a timestamp
     * that can be used for logging or tracking purposes.
     *
     * @param dateStamp The date and time to set as the timestamp for the operation.
     *
     * @AIGeneratedComment.
     */
    public void setDateStamp(Date dateStamp)
    {
        this.dateStamp = dateStamp;
    }


    /**
     * Adds a provisioning item to the command list. This method is responsible for
     * queuing new provisioning commands into the command list. It returns a boolean
     * indicating the success of the operation.
     *
     * @param provisioningItem The provisioning command object to add to the list.
     * @return true if the item was successfully added, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean addToCommandList(ProvisioningCommandVO provisioningItem)
    {
        return this.commandList.add(provisioningItem);
    }


    /**
     * Retrieves the current list of provisioning commands. This method allows access to
     * the list of commands that are pending execution, providing visibility into the
     * operations queued for provisioning.
     *
     * @return The current list of provisioning commands.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningList getCommandList()
    {
        return commandList;
    }


    /**
     * Resets the command list and deletes any pending provisioning items. This method
     * combines the functionality of resetting the command list and deleting pending items
     * from the queue, ensuring that the system is in a clean state for new provisioning
     * operations.
     *
     * @AIGeneratedComment.
     */
    public void resetAndDeletePending()
    {
        deletePendingFromQueues();
        resetCommandList();
    }


    /**
     * Resets the internal command list to its initial state. This method is used to clear
     * the current list of provisioning commands, effectively resetting the state of the
     * command list to accept new provisioning items.
     *
     * @AIGeneratedComment.
     */
    public void resetCommandList()
    {
        commandList.clear();
    }


    /**
     * Removes all pending elements from the processing queues. This method is typically
     * called to clear the queue of any pending operations that should not be processed
     * further, for instance, when a reset operation is initiated.
     *
     * @AIGeneratedComment.
     */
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