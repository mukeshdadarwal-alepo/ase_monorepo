package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.service.RatePlanLocalService;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class RatePlanServiceWrapper extends RatePlanLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(RatePlanServiceWrapper.class);


    public RatePlanServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RatePlanLocalService ratePlanLocalService)
    {
        setWrappedService(ratePlanLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public RatePlan getRatePlan(String name) throws SystemException
    {
        DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name)));
        List<RatePlan> ratePlan = super.dynamicQuery(query);
        return ratePlan.isEmpty() ? null : ratePlan.get(0);
    }


    @Override
    public List<RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = DynamicQueryUtil
                .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier)));
        return super.dynamicQuery(query);
    }


    @Override
    public List<RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = DynamicQueryUtil
                .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("ratingGroupIdentifier").eq(ratingGroupIdentifier)));
        return super.dynamicQuery(query);
    }


    @Override
    public RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier) throws SystemException
    {
        return super.getRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier);
    }


    // CRUD Operations with Company ID handling
    @Override
    public RatePlan addRatePlan(RatePlan ratePlan) throws SystemException
    {
        ratePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRatePlan(ratePlan);
    }


    @Override
    public RatePlan updateRatePlan(RatePlan ratePlan) throws SystemException
    {
        if (ratePlan.getCompanyId() == 0)
        {
            ratePlan.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateRatePlan(ratePlan);
    }


    @Override
    public RatePlan deleteRatePlan(RatePlan ratePlan) throws SystemException
    {
        if (ratePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException("Cannot delete RatePlan from different company");
        }
        return super.deleteRatePlan(ratePlan);
    }


    @Override
    public RatePlan fetchRatePlan(long ratePlanId)
    {
        RatePlan ratePlan = super.fetchRatePlan(ratePlanId);
        if (ratePlan != null && ratePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return ratePlan;
    }


    @Override
    public RatePlan getRatePlan(long ratePlanId) throws PortalException
    {
        RatePlan ratePlan = super.getRatePlan(ratePlanId);
        if (ratePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("RatePlan does not exist for current company");
        }
        return ratePlan;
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
        if (persistedModel instanceof RatePlan)
        {
            RatePlan ratePlan = (RatePlan) persistedModel;
            if (ratePlan.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("RatePlan does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<RatePlan> getRatePlans(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRatePlansCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}