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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.LocationPlanMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the location plan mapping local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.LocationPlanMappingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMappingLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.LocationPlanMapping", service = AopService.class)
public class LocationPlanMappingLocalServiceImpl extends LocationPlanMappingLocalServiceBaseImpl
{

    /**
     * Creates the plan location mapping. Adds multiple entry for same plan index for
     * various location.
     *
     * @param planIndex the plan index
     * @param locations the locations
     * @throws SystemException the system exception
     */
    public void createPlanLocationMapping(long planIndex, String locations) throws SystemException
    {
        if (StringUtils.isNotBlank(locations))
        {
            String[] loactionIndexces = locations.split(",");
            for (String locationIndex : loactionIndexces)
            {
                if ("ALL".equalsIgnoreCase(locationIndex))
                {
                    createMapping("0", planIndex);
                    break;
                }
                else
                {
                    createMapping(locationIndex, planIndex);
                }
            }
        }
    }


    /**
     * Creates the mapping.
     *
     * @param locationIndex the location index
     * @param planIndex the plan index
     * @throws SystemException the system exception
     */
    private void createMapping(String locationIndex, long planIndex) throws SystemException
    {
        LocationPlanMapping locationPlanMapping = LocationPlanMappingLocalServiceUtil.createLocationPlanMapping(0L);
        locationPlanMapping.setLocationPlanMappingIndex(CounterLocalServiceUtil.increment(LocationPlanMapping.class.getName()));
        locationPlanMapping.setLocationIndex(Long.parseLong(locationIndex));
        locationPlanMapping.setPlanIndex(planIndex);
        super.addLocationPlanMapping(locationPlanMapping);
    }


    /**
     * Deletes all the plan location mapping.
     *
     * @param planIndex the plan index
     * @throws SystemException the system exception
     */
    public void removePlanLocationMapping(long planIndex) throws SystemException
    {
        List<LocationPlanMapping> plansLocations = this.locationPlanMappingPersistence.findByPlanLocations(planIndex);
        if (!plansLocations.isEmpty())
        {
            for (LocationPlanMapping locationPlanMapping : plansLocations)
            {
                super.deleteLocationPlanMapping(locationPlanMapping);
            }
        }
    }


    /**
     * Returns the list of location plan mapping.
     *
     * @param planIndex the plan index
     * @return the plan location list
     * @throws SystemException the system exception
     */
    public List<LocationPlanMapping> getPlanLocationList(long planIndex) throws SystemException
    {
        return this.locationPlanMappingPersistence.findByPlanLocations(planIndex);
    }


    /*
     * Returns the location.
     * 
     * @see
     * com.alepo.product.ase.service.LocationPlanMappingLocalService#getLocations(long)
     */
    public List<Long> getLocations(long planIndex) throws SystemException
    {
        List<Long> locationList = new ArrayList<Long>();
        List<LocationPlanMapping> plansLocations = this.locationPlanMappingPersistence.findByPlanLocations(planIndex);
        for (LocationPlanMapping locationPlan : plansLocations)
        {
            locationList.add(locationPlan.getLocationIndex());
        }
        return locationList;
    }
}