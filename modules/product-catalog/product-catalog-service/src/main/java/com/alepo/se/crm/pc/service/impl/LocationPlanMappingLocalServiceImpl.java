package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.LocationPlanMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing location and plan mappings. This
 * service handles the creation, retrieval, and deletion of mappings between locations and
 * plans within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.LocationPlanMapping", service = AopService.class)
public class LocationPlanMappingLocalServiceImpl extends LocationPlanMappingLocalServiceBaseImpl
{
    
    private static final Log _log = LogFactoryUtil.getLog(LocationPlanMappingLocalServiceImpl.class);
    
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.LocationPlanMappingLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil</code>.
     */

    /**
     * Creates mappings between a plan and multiple locations. The locations parameter
     * contains location indexes separated by commas.
     *
     * @param planIndex The index of the plan for which mappings are to be created.
     * @param locations A comma-separated string of location indexes to be mapped to the
     *            plan.
     * @throws SystemException if there is an error while creating the mappings.
     *
     * @AIGeneratedComment.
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
     * Creates a mapping between a location and a plan using their respective indexes.
     * This is a private utility method used internally within the service.
     *
     * @param locationIndex The index of the location to be mapped.
     * @param planIndex The index of the plan to which the location will be mapped.
     * @throws SystemException if there is an error creating the mapping in the data
     *             store.
     *
     * @AIGeneratedComment.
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
     * Removes all mappings between locations and a specific plan indexed by planIndex.
     *
     * @param planIndex The index of the plan for which mappings should be removed.
     * @throws SystemException if there is an error while removing the mappings.
     *
     * @AIGeneratedComment.
     */
    public void removePlanLocationMapping(long planIndex) throws SystemException
    {
        List<LocationPlanMapping> plansLocations = this.locationPlanMappingPersistence.findByPlanLocations(planIndex,
                CompanyThreadLocal.getCompanyId());
        if (!plansLocations.isEmpty())
        {
            for (LocationPlanMapping locationPlanMapping : plansLocations)
            {
                super.deleteLocationPlanMapping(locationPlanMapping);
            }
        }
    }


    /**
     * Fetches a list of LocationPlanMapping objects for a specific plan index. Each
     * object represents a mapping between a plan and a location.
     *
     * @param planIndex The plan index used to retrieve the mappings.
     * @return A list of LocationPlanMapping objects.
     * @throws SystemException if there is an error during the data retrieval process.
     *
     * @AIGeneratedComment.
     */
    public List<LocationPlanMapping> getPlanLocationList(long planIndex) throws SystemException
    {
        return this.locationPlanMappingPersistence.findByPlanLocations(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of location identifiers associated with a given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve location identifiers.
     * @return A list of location identifiers.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<Long> getLocations(long planIndex) throws SystemException
    {
        List<Long> locationList = new ArrayList<Long>();
        List<LocationPlanMapping> plansLocations = this.locationPlanMappingPersistence.findByPlanLocations(planIndex,
                CompanyThreadLocal.getCompanyId());
        for (LocationPlanMapping locationPlan : plansLocations)
        {
            locationList.add(locationPlan.getLocationIndex());
        }
        return locationList;
    }

    /**
     * Gets location indices for a plan (optimized for company).
     * 
     * @param planIndex The plan index
     * @return List of location indices
     */
    public List<Long> getLocationsByPlanIndex(long planIndex)
    {
        List<Long> locationIndices = new ArrayList<>();
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            List<LocationPlanMapping> mappings = locationPlanMappingPersistence.findByPlanLocations(planIndex, companyId);
            for (LocationPlanMapping mapping : mappings)
            {
                locationIndices.add(mapping.getLocationIndex());
            }
        }
        catch (Exception e)
        {
            _log.error("Failed to get locations for plan " + planIndex, e);
        }
        return locationIndices;
    }

    /**
     * Gets plan location mappings for a plan (optimized for company).
     * 
     * @param planIndex The plan index
     * @return List of LocationPlanMapping objects
     */
    public List<LocationPlanMapping> getPlanLocationMappings(long planIndex)
    {
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            return locationPlanMappingPersistence.findByPlanLocations(planIndex, companyId);
        }
        catch (Exception e)
        {
            _log.error("Failed to get mappings for plan " + planIndex, e);
            return new ArrayList<>();
        }
    }
}
