package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalService;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class LocationPlanMappingServiceWrapper extends LocationPlanMappingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(LocationPlanMappingServiceWrapper.class);


    public LocationPlanMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(LocationPlanMappingLocalService locationPlanMappingLocalService)
    {
        setWrappedService(locationPlanMappingLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // Create/Add Methods
    @Override
    public LocationPlanMapping createLocationPlanMapping(long locationPlanMappingIndex)
    {
        LocationPlanMapping locationPlanMapping = super.createLocationPlanMapping(locationPlanMappingIndex);
        locationPlanMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return locationPlanMapping;
    }


    @Override
    public LocationPlanMapping addLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        locationPlanMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addLocationPlanMapping(locationPlanMapping);
    }


    // Custom Business Methods
    @Override
    public void createPlanLocationMapping(long planIndex, String locations) throws SystemException
    {
        super.createPlanLocationMapping(planIndex, locations);
    }


    @Override
    public void removePlanLocationMapping(long planIndex) throws SystemException
    {
        super.removePlanLocationMapping(planIndex);
    }


    @Override
    public List<LocationPlanMapping> getPlanLocationList(long planIndex) throws SystemException
    {
        return super.getPlanLocationList(planIndex);
    }


    @Override
    public List<Long> getLocations(long planIndex) throws SystemException
    {
        return super.getLocations(planIndex);
    }


    // Fetch/Get Methods
    @Override
    public LocationPlanMapping fetchLocationPlanMapping(long locationPlanMappingIndex)
    {
        LocationPlanMapping locationPlanMapping = super.fetchLocationPlanMapping(locationPlanMappingIndex);
        if (locationPlanMapping != null && locationPlanMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return locationPlanMapping;
    }


    @Override
    public LocationPlanMapping getLocationPlanMapping(long locationPlanMappingIndex) throws PortalException
    {
        LocationPlanMapping locationPlanMapping = super.getLocationPlanMapping(locationPlanMappingIndex);
        if (locationPlanMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("LocationPlanMapping does not exist for current company");
        }
        return locationPlanMapping;
    }


    @Override
    public List<LocationPlanMapping> getLocationPlanMappings(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getLocationPlanMappingsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Update Method
    @Override
    public LocationPlanMapping updateLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        if (locationPlanMapping.getCompanyId() == 0)
        {
            locationPlanMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateLocationPlanMapping(locationPlanMapping);
    }


    // Delete Methods
    @Override
    public LocationPlanMapping deleteLocationPlanMapping(LocationPlanMapping locationPlanMapping)
    {
        if (locationPlanMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.warn("Attempt to delete LocationPlanMapping from different company");
            return locationPlanMapping;
        }
        return super.deleteLocationPlanMapping(locationPlanMapping);
    }


    @Override
    public LocationPlanMapping deleteLocationPlanMapping(long locationPlanMappingIndex) throws PortalException
    {
        LocationPlanMapping locationPlanMapping = getLocationPlanMapping(locationPlanMappingIndex);
        return deleteLocationPlanMapping(locationPlanMapping);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof LocationPlanMapping)
        {
            LocationPlanMapping locationPlanMapping = (LocationPlanMapping) persistedModel;
            if (locationPlanMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("LocationPlanMapping does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}