package com.alepo.se.crm.archive.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.archive.model.SubscriberDetailHistory;
import com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalService;
import com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalServiceWrapper;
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
public class SubscriberDetailHistoryServiceWrapper extends SubscriberDetailHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberDetailHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberDetailHistory entity does not belong to the current company";


    public SubscriberDetailHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberDetailHistoryLocalService subscriberDetailHistoryLocalService)
    {
        setWrappedService(subscriberDetailHistoryLocalService);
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
    public SubscriberDetailHistory addSubscriberDetailHistory(SubscriberDetailHistory subscriberDetailHistory)
    {
        subscriberDetailHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberDetailHistory(subscriberDetailHistory);
    }


    @Override
    public SubscriberDetailHistory createSubscriberDetailHistory(long userIndex)
    {
        SubscriberDetailHistory subscriberDetailHistory = super.createSubscriberDetailHistory(userIndex);
        subscriberDetailHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberDetailHistory;
    }


    @Override
    public SubscriberDetailHistory deleteSubscriberDetailHistory(long userIndex) throws PortalException
    {
        SubscriberDetailHistory subscriberDetailHistory = fetchSubscriberDetailHistory(userIndex);
        if (subscriberDetailHistory == null)
        {
            throw new PortalException("SubscriberDetailHistory with userIndex " + userIndex + " does not exist");
        }
        if (subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberDetailHistory(userIndex);
    }


    @Override
    public SubscriberDetailHistory deleteSubscriberDetailHistory(SubscriberDetailHistory subscriberDetailHistory)
    {
        if (subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberDetailHistory(subscriberDetailHistory);
    }


    @Override
    public SubscriberDetailHistory fetchSubscriberDetailHistory(long userIndex)
    {
        SubscriberDetailHistory subscriberDetailHistory = super.fetchSubscriberDetailHistory(userIndex);
        if (subscriberDetailHistory != null && subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SubscriberDetailHistory belonging to different company");
            return null;
        }
        return subscriberDetailHistory;
    }


    @Override
    public SubscriberDetailHistory getSubscriberDetailHistory(long userIndex) throws PortalException
    {
        SubscriberDetailHistory subscriberDetailHistory = super.getSubscriberDetailHistory(userIndex);
        if (subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberDetailHistory;
    }


    @Override
    public SubscriberDetailHistory updateSubscriberDetailHistory(SubscriberDetailHistory subscriberDetailHistory)
    {
        if (subscriberDetailHistory.getCompanyId() == 0)
        {
            subscriberDetailHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberDetailHistory(subscriberDetailHistory);
    }


    // List and Count methods
    @Override
    public List<SubscriberDetailHistory> getSubscriberDetailHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberDetailHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberDetailHistory)
        {
            SubscriberDetailHistory subscriberDetailHistory = (SubscriberDetailHistory) persistedModel;
            if (subscriberDetailHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriberDetailHistory)
        {
            ((SubscriberDetailHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}