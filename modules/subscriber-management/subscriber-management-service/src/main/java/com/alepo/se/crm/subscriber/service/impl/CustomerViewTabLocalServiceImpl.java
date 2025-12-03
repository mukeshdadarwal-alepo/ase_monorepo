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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.CustomerViewTab;
import com.alepo.se.crm.subscriber.service.base.CustomerViewTabLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the customer view tab local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.CustomerViewTabLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerViewTabLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.CustomerViewTab", service = AopService.class)
public class CustomerViewTabLocalServiceImpl extends CustomerViewTabLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.CustomerViewTabLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.CustomerViewTabLocalServiceUtil</code>.
     */

    /**
     * Get customer view tabs for a specific company with multi-tenant support. If a tab
     * exists for the current company, it takes precedence over the default (companyId=0).
     * 
     * @param companyId The current company ID
     * @return List of CustomerViewTab with tenant-specific overrides applied
     * @throws SystemException
     */
    public List<CustomerViewTab> getCustomerViewTabsForCompany(long companyId) throws SystemException
    {
        List<CustomerViewTab> resultTabs = new ArrayList<>();
        Map<String, CustomerViewTab> tabMap = new HashMap<>();
        // First, get all default tabs (companyId = 0)
        List<CustomerViewTab> defaultTabs = customerViewTabPersistence.findByCompanyId(0);
        for (CustomerViewTab tab : defaultTabs)
        {
            tabMap.put(tab.getTabName(), tab);
        }
        // If current companyId is not 0, get company-specific tabs and override defaults
        if (companyId != 0)
        {
            List<CustomerViewTab> companyTabs = customerViewTabPersistence.findByCompanyId(companyId);
            for (CustomerViewTab tab : companyTabs)
            {
                // Override default tab with company-specific tab
                tabMap.put(tab.getTabName(), tab);
            }
        }
        // Convert map values to list
        resultTabs.addAll(tabMap.values());
        // Sort by tabIndex for consistent ordering
        resultTabs.sort((t1, t2) -> Long.compare(t1.getTabIndex(), t2.getTabIndex()));
        return resultTabs;
    }
}