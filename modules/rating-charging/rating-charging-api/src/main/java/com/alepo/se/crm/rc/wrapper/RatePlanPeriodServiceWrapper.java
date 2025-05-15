package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.RatePlanPeriodLocalService;
import com.alepo.se.crm.rc.service.RatePlanPeriodLocalServiceWrapper;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;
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
public class RatePlanPeriodServiceWrapper extends RatePlanPeriodLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RatePlanPeriodServiceWrapper.class);


    public RatePlanPeriodServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RatePlanPeriodLocalService ratePlanPeriodLocalService)
    {
        setWrappedService(ratePlanPeriodLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public List<RatePlanPeriod> getRatePlanPeriodByRatePlanIndex(int ratePlanIndex) throws PortalException, SystemException
    {
        return super.getRatePlanPeriodByRatePlanIndex(ratePlanIndex);
    }


    // Basic CRUD Methods with Company ID handling
    @Override
    public RatePlanPeriod addRatePlanPeriod(RatePlanPeriod ratePlanPeriod) throws SystemException
    {
        ratePlanPeriod.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRatePlanPeriod(ratePlanPeriod);
    }


    @Override
    public RatePlanPeriod updateRatePlanPeriod(RatePlanPeriod ratePlanPeriod)
    {
        if (ratePlanPeriod.getCompanyId() == 0)
        {
            ratePlanPeriod.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateRatePlanPeriod(ratePlanPeriod);
    }


    @Override
    public RatePlanPeriod fetchRatePlanPeriod(RatePlanPeriodPK ratePlanPeriodPK)
    {
        RatePlanPeriod ratePlanPeriod = super.fetchRatePlanPeriod(ratePlanPeriodPK);
        if (ratePlanPeriod != null && ratePlanPeriod.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ratePlanPeriod;
    }


    @Override
    public RatePlanPeriod getRatePlanPeriod(RatePlanPeriodPK ratePlanPeriodPK) throws PortalException
    {
        RatePlanPeriod ratePlanPeriod = super.getRatePlanPeriod(ratePlanPeriodPK);
        if (ratePlanPeriod.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("RatePlanPeriod does not exist for current company");
        }
        return ratePlanPeriod;
    }


    @Override
    public List<RatePlanPeriod> getRatePlanPeriods(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRatePlanPeriodsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RatePlanPeriod)
        {
            RatePlanPeriod ratePlanPeriod = (RatePlanPeriod) persistedModel;
            if (ratePlanPeriod.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("RatePlanPeriod does not exist for current company");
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