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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The extended model implementation for the SubscriptionIdentifier service. Represents a
 * row in the &quot;subscriptionIdentifier&quot; database table, with each column mapped
 * to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.model.SubscriptionIdentifier</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class SubscriptionIdentifierImpl extends SubscriptionIdentifierBaseImpl
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(SubscriptionIdentifierImpl.class);
    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    public SubscriptionIdentifierImpl()
    {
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
