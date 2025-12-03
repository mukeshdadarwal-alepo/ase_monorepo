package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.RateReferenceTables;
import com.alepo.se.crm.rc.service.RateReferenceTablesLocalService;
import com.alepo.se.crm.rc.service.RateReferenceTablesLocalServiceWrapper;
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
public class RateReferenceTablesServiceWrapper extends RateReferenceTablesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RateReferenceTablesServiceWrapper.class);


    public RateReferenceTablesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RateReferenceTablesLocalService rateReferenceTablesLocalService)
    {
        setWrappedService(rateReferenceTablesLocalService);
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
    public RateReferenceTables addRateReferenceTables(RateReferenceTables rateReferenceTables)
    {
        rateReferenceTables.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRateReferenceTables(rateReferenceTables);
    }


    @Override
    public RateReferenceTables createRateReferenceTables(long rateReferenceTableIndex)
    {
        RateReferenceTables rateReferenceTables = super.createRateReferenceTables(rateReferenceTableIndex);
        rateReferenceTables.setCompanyId(CompanyThreadLocal.getCompanyId());
        return rateReferenceTables;
    }


    @Override
    public RateReferenceTables updateRateReferenceTables(RateReferenceTables rateReferenceTables)
    {
        if (rateReferenceTables.getCompanyId() == 0)
        {
            rateReferenceTables.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateRateReferenceTables(rateReferenceTables);
    }


    @Override
    public RateReferenceTables deleteRateReferenceTables(long rateReferenceTableIndex) throws PortalException
    {
        RateReferenceTables rateReferenceTables = super.getRateReferenceTables(rateReferenceTableIndex);
        if (rateReferenceTables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("Cannot delete RateReferenceTables from different company");
        }
        return super.deleteRateReferenceTables(rateReferenceTableIndex);
    }


    @Override
    public RateReferenceTables deleteRateReferenceTables(RateReferenceTables rateReferenceTables)
    {
        if (rateReferenceTables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.error("Cannot delete RateReferenceTables from different company");
            return rateReferenceTables;
        }
        return super.deleteRateReferenceTables(rateReferenceTables);
    }


    @Override
    public RateReferenceTables fetchRateReferenceTables(long rateReferenceTableIndex)
    {
        RateReferenceTables rateReferenceTables = super.fetchRateReferenceTables(rateReferenceTableIndex);
        if (rateReferenceTables != null && rateReferenceTables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return rateReferenceTables;
    }


    @Override
    public RateReferenceTables getRateReferenceTables(long rateReferenceTableIndex) throws PortalException
    {
        RateReferenceTables rateReferenceTables = super.getRateReferenceTables(rateReferenceTableIndex);
        if (rateReferenceTables.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("RateReferenceTables does not exist for current company");
        }
        return rateReferenceTables;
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
        if (persistedModel instanceof RateReferenceTables)
        {
            RateReferenceTables rateReferenceTables = (RateReferenceTables) persistedModel;
            if (rateReferenceTables.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("RateReferenceTables does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<RateReferenceTables> getRateReferenceTableses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRateReferenceTablesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}