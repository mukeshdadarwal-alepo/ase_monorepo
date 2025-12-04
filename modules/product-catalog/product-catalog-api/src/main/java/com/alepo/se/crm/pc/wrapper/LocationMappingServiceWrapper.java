package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.LocationMapping;
import com.alepo.se.crm.pc.service.LocationMappingLocalService;
import com.alepo.se.crm.pc.service.LocationMappingLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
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
public class LocationMappingServiceWrapper extends LocationMappingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(LocationMappingServiceWrapper.class);


    public LocationMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(LocationMappingLocalService locationMappingLocalService)
    {
        setWrappedService(locationMappingLocalService);
    }


    // Dynamic query methods with company ID restrictions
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Base operations with company ID handling
    @Override
    public LocationMapping addLocationMapping(LocationMapping locationMapping)
    {
        locationMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addLocationMapping(locationMapping);
    }


    @Override
    public LocationMapping createLocationMapping(long locationMappingIndex)
    {
        LocationMapping locationMapping = super.createLocationMapping(locationMappingIndex);
        locationMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return locationMapping;
    }


    @Override
    public LocationMapping fetchLocationMapping(long locationMappingIndex)
    {
        LocationMapping locationMapping = super.fetchLocationMapping(locationMappingIndex);
        if (locationMapping != null && locationMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return locationMapping;
    }


    @Override
    public LocationMapping getLocationMapping(long locationMappingIndex) throws PortalException
    {
        LocationMapping locationMapping = super.getLocationMapping(locationMappingIndex);
        if (locationMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("LocationMapping does not exist for current company");
        }
        return locationMapping;
    }


    @Override
    public List<LocationMapping> getLocationMappings(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getLocationMappingsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof LocationMapping)
        {
            LocationMapping locationMapping = (LocationMapping) persistedModel;
            if (locationMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("LocationMapping does not exist for current company");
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
