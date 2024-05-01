/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
 * The extended model implementation for the Services service. Represents a row in the
 * &quot;services&quot; database table, with each column mapped to a property of this
 * class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.model.Services</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class ServicesImpl extends ServicesBaseImpl
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(ServicesImpl.class);
    /** The Constant SERVICE_BASE_. */
    public static final int SERVICE_BASE_ = 1;
    /** The Constant SERVICE_DEVICE_. */
    public static final int SERVICE_DEVICE_ = 2;
    /** The Constant SERVICE_ADD_ON_. */
    public static final int SERVICE_ADD_ON_ = 3;
    /** The Constant SERVICE_CUG_. */
    public static final int SERVICE_CUG_ = 4;
    /** The Constant SERVICE_CONTENT_. */
    public static final int SERVICE_CONTENT_ = 5;


    /*
     * Returns the add command based on target.
     * 
     * @see com.alepo.product.ase.model.Services#getAddCommmandByTarget(java.lang.String)
     */
    public String getAddCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnAddCommand");
    }


    /*
     * Updates the command based on target.
     * 
     * @see
     * com.alepo.product.ase.model.Services#getUpdateCommmandByTarget(java.lang.String)
     */
    public String getUpdateCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnUpdateCommand");
    }


    /*
     * Removes the command based on target.
     * 
     * @see
     * com.alepo.product.ase.model.Services#getRemoveCommmandByTarget(java.lang.String)
     */
    public String getRemoveCommmandByTarget(String targetSystem)
    {
        return getCommandForTarget(targetSystem, "OnRemoveCommand");
    }


    /**
     * Fetches the service type value of given service type.
     * 
     * @return
     * @throws SystemException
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
     * Returns the command for target.
     * 
     * @param targetSystem the target system
     * @param event the event
     * @return the command for target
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


    public boolean isExternalActivationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Activation");
    }


    public boolean isExternalCancellationRequired() throws PortalException, SystemException
    {
        return isExternalActionRequired("Cancellation");
    }
}
