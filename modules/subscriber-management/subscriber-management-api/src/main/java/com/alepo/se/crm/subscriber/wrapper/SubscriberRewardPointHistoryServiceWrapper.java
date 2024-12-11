package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SubscriberRewardPointHistoryServiceWrapper extends SubscriberRewardPointHistoryLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberRewardPointHistory entity does not belong to the current company";


    public SubscriberRewardPointHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberRewardPointHistoryLocalService subscriberRewardPointHistoryLocalService)
    {
        setWrappedService(subscriberRewardPointHistoryLocalService);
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
    public SubscriberRewardPointHistory addSubscriberRewardPointHistory(SubscriberRewardPointHistory subscriberRewardPointHistory)
            throws SystemException
    {
        subscriberRewardPointHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
    }


    @Override
    public SubscriberRewardPointHistory createSubscriberRewardPointHistory(long rewardPointHistoryIndex)
    {
        SubscriberRewardPointHistory history = super.createSubscriberRewardPointHistory(rewardPointHistoryIndex);
        history.setCompanyId(CompanyThreadLocal.getCompanyId());
        return history;
    }


    @Override
    public SubscriberRewardPointHistory fetchSubscriberRewardPointHistory(long rewardPointHistoryIndex)
    {
        SubscriberRewardPointHistory history = super.fetchSubscriberRewardPointHistory(rewardPointHistoryIndex);
        if (history != null && history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return history;
    }


    @Override
    public SubscriberRewardPointHistory getSubscriberRewardPointHistory(long rewardPointHistoryIndex) throws PortalException
    {
        SubscriberRewardPointHistory history = super.getSubscriberRewardPointHistory(rewardPointHistoryIndex);
        if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return history;
    }


    @Override
    public SubscriberRewardPointHistory updateSubscriberRewardPointHistory(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        if (subscriberRewardPointHistory.getCompanyId() == 0)
        {
            subscriberRewardPointHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberRewardPointHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberRewardPointHistory(subscriberRewardPointHistory);
    }


    @Override
    public SubscriberRewardPointHistory deleteSubscriberRewardPointHistory(long rewardPointHistoryIndex) throws PortalException
    {
        SubscriberRewardPointHistory history = fetchSubscriberRewardPointHistory(rewardPointHistoryIndex);
        if (history == null)
        {
            throw new PortalException("SubscriberRewardPointHistory with index " + rewardPointHistoryIndex + " does not exist");
        }
        if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberRewardPointHistory(rewardPointHistoryIndex);
    }


    // List and Count methods
    @Override
    public List<SubscriberRewardPointHistory> getSubscriberRewardPointHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberRewardPointHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberRewardPointHistory)
        {
            SubscriberRewardPointHistory history = (SubscriberRewardPointHistory) persistedModel;
            if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriberRewardPointHistory)
        {
            ((SubscriberRewardPointHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}