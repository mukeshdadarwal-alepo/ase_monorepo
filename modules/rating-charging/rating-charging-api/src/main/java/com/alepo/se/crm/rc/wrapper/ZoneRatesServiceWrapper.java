package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.ZoneRates;
import com.alepo.se.crm.rc.service.ZoneRatesLocalService;
import com.alepo.se.crm.rc.service.ZoneRatesLocalServiceWrapper;
import com.alepo.se.crm.rc.service.persistence.ZoneRatesPK;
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
public class ZoneRatesServiceWrapper extends ZoneRatesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ZoneRatesServiceWrapper.class);


    public ZoneRatesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ZoneRatesLocalService zoneRatesLocalService)
    {
        setWrappedService(zoneRatesLocalService);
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
    public ZoneRates addZoneRates(ZoneRates zoneRates)
    {
        zoneRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addZoneRates(zoneRates);
    }


    @Override
    public ZoneRates createZoneRates(ZoneRatesPK zoneRatesPK)
    {
        ZoneRates zoneRates = super.createZoneRates(zoneRatesPK);
        zoneRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return zoneRates;
    }


    @Override
    public ZoneRates updateZoneRates(ZoneRates zoneRates)
    {
        if (zoneRates.getCompanyId() == 0)
        {
            zoneRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateZoneRates(zoneRates);
    }


    @Override
    public ZoneRates deleteZoneRates(ZoneRatesPK zoneRatesPK) throws PortalException
    {
        ZoneRates zoneRates = super.getZoneRates(zoneRatesPK);
        if (zoneRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete ZoneRates from different company");
        }
        return super.deleteZoneRates(zoneRatesPK);
    }


    @Override
    public ZoneRates deleteZoneRates(ZoneRates zoneRates)
    {
        if (zoneRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete ZoneRates from different company");
            return zoneRates;
        }
        return super.deleteZoneRates(zoneRates);
    }


    @Override
    public ZoneRates fetchZoneRates(ZoneRatesPK zoneRatesPK)
    {
        ZoneRates zoneRates = super.fetchZoneRates(zoneRatesPK);
        if (zoneRates != null && zoneRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return zoneRates;
    }


    @Override
    public ZoneRates getZoneRates(ZoneRatesPK zoneRatesPK) throws PortalException
    {
        ZoneRates zoneRates = super.getZoneRates(zoneRatesPK);
        if (zoneRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ZoneRates does not exist for current company");
        }
        return zoneRates;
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
        if (persistedModel instanceof ZoneRates)
        {
            ZoneRates zoneRates = (ZoneRates) persistedModel;
            if (zoneRates.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ZoneRates does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<ZoneRates> getZoneRateses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getZoneRatesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}