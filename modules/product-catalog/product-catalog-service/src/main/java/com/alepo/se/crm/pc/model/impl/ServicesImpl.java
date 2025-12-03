package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The ServicesImpl class provides the implementation of service-related operations.
 *
 * This class extends ServicesBaseImpl to offer concrete implementations of service
 * management functionalities, such as adding, updating, or removing services in external
 * systems. It serves as a bridge between the application and external service providers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServicesImpl extends ServicesBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link com.alepo.se.crm.pc.model.Services}
     * instead.
     */

    private static final long serialVersionUID = 1L;
    private static final Log logger = LogFactoryUtil.getLog(ServicesImpl.class);
    public static final int SERVICE_BASE_ = 1;
    public static final int SERVICE_DEVICE_ = 2;
    public static final int SERVICE_ADD_ON_ = 3;
    public static final int SERVICE_CUG_ = 4;
    public static final int SERVICE_CONTENT_ = 5;


    /**
     * Retrieves the add command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to add or activate a service. It is an essential part of the
     * service provisioning process, enabling the integration with external systems.
     *
     * @param targetSystem The target system where the service is to be added.
     * @return The add command string for the specified target system.
     *
     * @AIGeneratedComment.
     */
    public String getAddCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnAddCommand");
    }


    /**
     * Retrieves the update command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to update a service. It supports service lifecycle management by
     * enabling updates to services in external systems.
     *
     * @param targetSystem The target system where the service is to be updated.
     * @return The update command string for the specified target system.
     *
     * @AIGeneratedComment.
     */
    public String getUpdateCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnUpdateCommand");
    }


    /**
     * Retrieves the remove command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to remove or deactivate a service. It is part of the service
     * lifecycle management where services may need to be removed from external systems.
     *
     * @param targetSystem The target system from which the service is to be removed.
     * @return The remove command string for the specified target system.
     *
     * @AIGeneratedComment.
     */
    public String getRemoveCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnRemoveCommand");
    }


    /**
     * Fetches the service type value as a JSON object.
     *
     * This method retrieves service type information from the system, which is typically
     * used for processing service-related operations. The result is formatted as a JSON
     * object for easy manipulation and integration with other components.
     *
     * @return A JSONObject containing the service type value.
     * @throws SystemException if there is a system-related exception.
     * @throws AlepoRollBackException if there is an exception that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public JSONObject fetchServiceTypeValue() throws SystemException, AlepoRollBackException
    {
        String serviceTypeValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "serviceType",
                String.valueOf(getServiceType()));
        logger.debug("Service type :" + serviceTypeValue);
        try
        {
            return JSONFactoryUtil.createJSONObject(serviceTypeValue);
        }
        catch (JSONException je)
        {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_UNABLE_TO_CONVERT_SERVICE_TYPE_VALUE_IN_JSON, je.getMessage());
        }
    }


    /**
     * Retrieves the command associated with a target system and event.
     *
     * This method maps a target system and a specific event to the corresponding command
     * that should be executed. It is typically used to determine the command to send to
     * an external system for processing events.
     *
     * @param targetSystem The system for which the command is to be retrieved.
     * @param event The event related to the command.
     * @return The command string for the specified target system and event.
     *
     * @AIGeneratedComment.
     */
    private String getCommandForTarget(String targetSystem, String event)
    {
        String finalCommand = "";
        try
        {
            String[] onCommand = null;
            if (event.equals("OnAddCommand"))
            {
                onCommand = getOnAddCommand().split("#");
            }
            else if (event.equals("OnUpdateCommand"))
            {
                onCommand = getOnUpdateCommand().split("#");
            }
            else if (event.equals("OnRemoveCommand"))
            {
                onCommand = getOnRemoveCommand().split("#");
            }
            if (onCommand != null)
            {
                for (String commandStr : onCommand)
                {
                    commandStr = commandStr.trim();
                    if ((!commandStr.equals("")) && (commandStr.startsWith(targetSystem)) && (commandStr.split(targetSystem + ":").length == 2))
                    {
                        finalCommand = commandStr.split(targetSystem + ":")[1];
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.error(e);
        }
        return finalCommand.trim();
    }


    /**
     * Checks if an external action based on the actionType is required.
     *
     * This method is used internally to determine if an external system should be
     * notified or interacted with for a given action type (e.g., activation,
     * cancellation).
     *
     * @param actionType The type of action to check for, such as 'activation' or
     *            'cancellation'.
     * @return True if an external action is required for the given action type, false
     *         otherwise.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-related exception.
     *
     * @AIGeneratedComment.
     */
    private boolean isExternalActionRequired(String actionType) throws PortalException, SystemException
    {
        logger.debug("Checking if external " + actionType + " is required.");
        boolean isExternalActionRequired = false;
        String workflowConfigKey = "SubscriptionTagsFor" + actionType + "WorkFlow";
        String tagsForWorkflowConf = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems", workflowConfigKey);
        if (StringUtils.isNotEmpty(tagsForWorkflowConf))
        {
            List<String> configuredTokenList = Arrays.asList(tagsForWorkflowConf.split(","));
            // Check if the subscription type is among the configured tokens
            if (configuredTokenList.contains(this.getSubscriptionType()))
            {
                isExternalActionRequired = true;
            }
        }
        return isExternalActionRequired;
    }


    /**
     * Determines if an external activation is required for the service.
     *
     * This method checks specific business rules or conditions to decide if an external
     * system needs to be notified about an activation event.
     *
     * @return True if external activation is required, false otherwise.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-related exception.
     *
     * @AIGeneratedComment.
     */
    public boolean isExternalActivationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Activation");
    }


    /**
     * Determines if an external cancellation is required for the service.
     *
     * This method checks specific business rules or conditions to decide if an external
     * system needs to be notified about a cancellation event.
     *
     * @return True if external cancellation is required, false otherwise.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-related exception.
     *
     * @AIGeneratedComment.
     */
    public boolean isExternalCancellationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Cancellation");
    }
}
