package com.alepo.se.crm.archive.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.archive.model.SubscriberHistory;
import com.alepo.se.crm.archive.service.SubscriberHistoryLocalService;
import com.alepo.se.crm.archive.service.SubscriberHistoryLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SubscriberHistoryServiceWrapper extends SubscriberHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberHistory entity does not belong to the current company";


    public SubscriberHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberHistoryLocalService subscriberHistoryLocalService)
    {
        setWrappedService(subscriberHistoryLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberHistory addSubscriberHistory(SubscriberHistory subscriberHistory) throws SystemException
    {
        subscriberHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberHistory(subscriberHistory);
    }


    @Override
    @Transactional(enabled = false)
    public SubscriberHistory createSubscriberHistory(long userIndex)
    {
        SubscriberHistory subscriberHistory = super.createSubscriberHistory(userIndex);
        subscriberHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberHistory;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public SubscriberHistory deleteSubscriberHistory(long userIndex) throws PortalException
    {
        SubscriberHistory subscriberHistory = fetchSubscriberHistory(userIndex);
        if (subscriberHistory == null)
        {
            throw new PortalException("SubscriberHistory with user index " + userIndex + " does not exist");
        }
        if (subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberHistory(userIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public SubscriberHistory deleteSubscriberHistory(SubscriberHistory subscriberHistory) throws SystemException
    {
        if (subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberHistory(subscriberHistory);
    }


    @Override
    public SubscriberHistory fetchSubscriberHistory(long userIndex)
    {
        SubscriberHistory subscriberHistory = super.fetchSubscriberHistory(userIndex);
        if (subscriberHistory != null && subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SubscriberHistory belonging to different company");
            return null;
        }
        return subscriberHistory;
    }


    @Override
    public SubscriberHistory getSubscriberHistory(long userIndex) throws PortalException
    {
        SubscriberHistory subscriberHistory = super.getSubscriberHistory(userIndex);
        if (subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberHistory;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberHistory updateSubscriberHistory(SubscriberHistory subscriberHistory)
    {
        if (subscriberHistory.getCompanyId() == 0)
        {
            subscriberHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberHistory(subscriberHistory);
    }


    // List and Count methods
    @Override
    public List<SubscriberHistory> getSubscriberHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberHistory)
        {
            SubscriberHistory subscriberHistory = (SubscriberHistory) persistedModel;
            if (subscriberHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriberHistory)
        {
            ((SubscriberHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}