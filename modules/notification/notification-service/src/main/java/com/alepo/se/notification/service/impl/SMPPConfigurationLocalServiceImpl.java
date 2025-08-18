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
package com.alepo.se.notification.service.impl;

import com.alepo.se.notification.exception.NoSuchSMPPConfigurationException;
import com.alepo.se.notification.model.SMPPConfiguration;
import com.alepo.se.notification.service.base.SMPPConfigurationLocalServiceBaseImpl;

import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the smpp configuration local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.notification.service.SMPPConfigurationLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfigurationLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.notification.model.SMPPConfiguration", service = AopService.class)
public class SMPPConfigurationLocalServiceImpl extends SMPPConfigurationLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.notification.service.SMPPConfigurationLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.notification.service.SMPPConfigurationLocalServiceUtil</code>.
     */

    public SMPPConfiguration getOrCreateSMPPConfigurationByCompanyId(long companyId) throws Exception
    {
        // First try to find existing configuration for this company
        List<SMPPConfiguration> configs = smppConfigurationPersistence.findByCompanyId(companyId);
        if (configs != null && !configs.isEmpty())
        {
            // Return the first configuration found for this company
            return configs.get(0);
        }
        // If no configuration exists, create a new one
        // Generate a new recId (primary key)
        int newRecId = (int) counterLocalService.increment(SMPPConfiguration.class.getName());
        SMPPConfiguration newConfig = createSMPPConfiguration(newRecId);
        newConfig.setCompanyId(companyId);
        newConfig.setHost("");
        newConfig.setPort("");
        newConfig.setSystemtype("");
        newConfig.setTypeofnumberbind("UNKNOWN");
        newConfig.setPlanindicatorbind("UNKNOWN");
        newConfig.setServicetype("");
        newConfig.setTypeofnumberdest("UNKNOWN");
        newConfig.setPlanindicatordest("UNKNOWN");
        newConfig.setEsmclass("");
        newConfig.setTypeofnumbersource("UNKNOWN");
        newConfig.setPlanindicatorsource("UNKNOWN");
        newConfig.setSourceaddress("");
        newConfig.setSystemid("");
        newConfig.setPassword("");
        return addSMPPConfiguration(newConfig);
    }


    /**
     * Gets SMPP configuration by recId and companyId for multi-tenant safety
     */
    public SMPPConfiguration getSMPPConfigurationByRecIdAndCompanyId(int recId, long companyId) throws Exception
    {
        // First find by recId, then validate companyId
        SMPPConfiguration config = smppConfigurationPersistence.findByRecId(recId);
        if (config != null && config.getCompanyId() == companyId) {
            return config;
        }
        throw new NoSuchSMPPConfigurationException("No SMPPConfiguration found with recId=" + recId + " and companyId=" + companyId);
    }


    /**
     * Updates SMPP configuration with multi-tenant validation
     */
    @Override
    public SMPPConfiguration updateSMPPConfiguration(SMPPConfiguration smppConfiguration) throws SystemException
    {
        // Validate that the configuration belongs to the correct company
        try
        {
            SMPPConfiguration existing = getSMPPConfigurationByRecIdAndCompanyId(smppConfiguration.getRecId(), smppConfiguration.getCompanyId());
            if (existing == null)
            {
                throw new SystemException("SMPP Configuration not found for the given company");
            }
        }
        catch (Exception e)
        {
            throw new SystemException("Error validating SMPP Configuration: " + e.getMessage());
        }
        return super.updateSMPPConfiguration(smppConfiguration);
    }
}