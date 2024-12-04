package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException;
import com.alepo.se.crm.rc.model.ZoneRateNames;
import com.alepo.se.crm.rc.service.ZoneRateNamesLocalService;
import com.alepo.se.crm.rc.service.ZoneRateNamesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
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
public class ZoneRateNamesServiceWrapper extends ZoneRateNamesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ZoneRateNamesServiceWrapper.class);


    public ZoneRateNamesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ZoneRateNamesLocalService zoneRateNamesLocalService)
    {
        setWrappedService(zoneRateNamesLocalService);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public ZoneRateNames deleteZoneRateNames(ZoneRateNames zoneRateNames) throws PortalException, SystemException
    {
        if (zoneRateNames.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete ZoneRateNames from different company");
        }
        return super.deleteZoneRateNames(zoneRateNames);
    }


    @Override
    public ZoneRateNames getByZoneRateName(String zoneRateName) throws NoSuchZoneRateNamesException, SystemException
    {
        return super.getByZoneRateName(zoneRateName);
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


    // CRUD Operations with Company ID handling
    @Override
    public ZoneRateNames addZoneRateNames(ZoneRateNames zoneRateNames)
    {
        zoneRateNames.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addZoneRateNames(zoneRateNames);
    }


    @Override
    public ZoneRateNames createZoneRateNames(long zoneRateID)
    {
        ZoneRateNames zoneRateNames = super.createZoneRateNames(zoneRateID);
        zoneRateNames.setCompanyId(CompanyThreadLocal.getCompanyId());
        return zoneRateNames;
    }


    @Override
    public ZoneRateNames updateZoneRateNames(ZoneRateNames zoneRateNames)
    {
        if (zoneRateNames.getCompanyId() == 0)
        {
            zoneRateNames.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateZoneRateNames(zoneRateNames);
    }


    @Override
    public ZoneRateNames deleteZoneRateNames(long zoneRateID) throws PortalException
    {
        ZoneRateNames zoneRateNames = super.getZoneRateNames(zoneRateID);
        if (zoneRateNames.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete ZoneRateNames from different company");
        }
        return super.deleteZoneRateNames(zoneRateID);
    }


    @Override
    public ZoneRateNames fetchZoneRateNames(long zoneRateID)
    {
        ZoneRateNames zoneRateNames = super.fetchZoneRateNames(zoneRateID);
        if (zoneRateNames != null && zoneRateNames.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return zoneRateNames;
    }


    @Override
    public ZoneRateNames getZoneRateNames(long zoneRateID) throws PortalException
    {
        ZoneRateNames zoneRateNames = super.getZoneRateNames(zoneRateID);
        if (zoneRateNames.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ZoneRateNames does not exist for current company");
        }
        return zoneRateNames;
    }


    // Actionable Dynamic Query Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ZoneRateNames)
        {
            ZoneRateNames zoneRateNames = (ZoneRateNames) persistedModel;
            if (zoneRateNames.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ZoneRateNames does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<ZoneRateNames> getZoneRateNameses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getZoneRateNamesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}