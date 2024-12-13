package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceWrapper;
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
public class SubscriberRewardPointServiceWrapper extends SubscriberRewardPointLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberRewardPointServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberRewardPoint entity does not belong to the current company";


    public SubscriberRewardPointServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberRewardPointLocalService subscriberRewardPointLocalService)
    {
        setWrappedService(subscriberRewardPointLocalService);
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


    // CRUD Operations
    @Override
    public SubscriberRewardPoint addSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint) throws SystemException
    {
        subscriberRewardPoint.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberRewardPoint(subscriberRewardPoint);
    }


    @Override
    public SubscriberRewardPoint createSubscriberRewardPoint(long rewardPointIndex)
    {
        SubscriberRewardPoint subscriberRewardPoint = super.createSubscriberRewardPoint(rewardPointIndex);
        subscriberRewardPoint.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberRewardPoint;
    }


    @Override
    public SubscriberRewardPoint deleteSubscriberRewardPoint(long rewardPointIndex) throws PortalException
    {
        SubscriberRewardPoint subscriberRewardPoint = fetchSubscriberRewardPoint(rewardPointIndex);
        if (subscriberRewardPoint == null)
        {
            throw new PortalException("SubscriberRewardPoint with index " + rewardPointIndex + " does not exist");
        }
        if (subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberRewardPoint(rewardPointIndex);
    }


    @Override
    public SubscriberRewardPoint deleteSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint)
    {
        if (subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberRewardPoint(subscriberRewardPoint);
    }


    @Override
    public SubscriberRewardPoint fetchSubscriberRewardPoint(long rewardPointIndex)
    {
        SubscriberRewardPoint subscriberRewardPoint = super.fetchSubscriberRewardPoint(rewardPointIndex);
        if (subscriberRewardPoint != null && subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SubscriberRewardPoint belonging to different company");
            return null;
        }
        return subscriberRewardPoint;
    }


    @Override
    public SubscriberRewardPoint getSubscriberRewardPoint(long rewardPointIndex) throws PortalException
    {
        SubscriberRewardPoint subscriberRewardPoint = super.getSubscriberRewardPoint(rewardPointIndex);
        if (subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberRewardPoint;
    }


    @Override
    public SubscriberRewardPoint updateSubscriberRewardPoint(SubscriberRewardPoint subscriberRewardPoint)
    {
        if (subscriberRewardPoint.getCompanyId() == 0)
        {
            subscriberRewardPoint.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberRewardPoint(subscriberRewardPoint);
    }


    // List and Count Methods
    @Override
    public List<SubscriberRewardPoint> getSubscriberRewardPoints(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberRewardPointsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery Methods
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
        if (persistedModel instanceof SubscriberRewardPoint)
        {
            SubscriberRewardPoint subscriberRewardPoint = (SubscriberRewardPoint) persistedModel;
            if (subscriberRewardPoint.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberRewardPoint)
        {
            ((SubscriberRewardPoint) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}