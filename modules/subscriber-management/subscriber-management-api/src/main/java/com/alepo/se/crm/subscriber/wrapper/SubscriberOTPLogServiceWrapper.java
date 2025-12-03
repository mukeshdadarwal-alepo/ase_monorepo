package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;
import com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalServiceWrapper;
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
public class SubscriberOTPLogServiceWrapper extends SubscriberOTPLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberOTPLogServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberOTPLog does not belong to the current company";


    public SubscriberOTPLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberOTPLogLocalService subscriberOTPLogLocalService)
    {
        setWrappedService(subscriberOTPLogLocalService);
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
    public SubscriberOTPLog addSubscriberOTPLog(SubscriberOTPLog subscriberOTPLog) throws SystemException
    {
        subscriberOTPLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberOTPLog(subscriberOTPLog);
    }


    @Override
    public SubscriberOTPLog createSubscriberOTPLog(long logIndex)
    {
        SubscriberOTPLog subscriberOTPLog = super.createSubscriberOTPLog(logIndex);
        subscriberOTPLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberOTPLog;
    }


    @Override
    public SubscriberOTPLog fetchSubscriberOTPLog(long logIndex)
    {
        SubscriberOTPLog subscriberOTPLog = super.fetchSubscriberOTPLog(logIndex);
        if (subscriberOTPLog != null && subscriberOTPLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subscriberOTPLog;
    }


    @Override
    public SubscriberOTPLog getSubscriberOTPLog(long logIndex) throws PortalException
    {
        SubscriberOTPLog subscriberOTPLog = super.getSubscriberOTPLog(logIndex);
        if (subscriberOTPLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberOTPLog;
    }


    @Override
    public SubscriberOTPLog updateSubscriberOTPLog(SubscriberOTPLog subscriberOTPLog)
    {
        if (subscriberOTPLog.getCompanyId() == 0)
        {
            subscriberOTPLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberOTPLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberOTPLog(subscriberOTPLog);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public SubscriberOTPLog getSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            return super.getSubscriberOTPLogByEmailOrMobile(emailOrMobile);
        }
        catch (SystemException e)
        {
            _logger.warn("No records found with given combination!", e);
            return null;
        }
    }


    @Override
    public void deleteSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            super.deleteSubscriberOTPLogByEmailOrMobile(emailOrMobile);
        }
        catch (SystemException e)
        {
            _logger.warn("No records found with given combination!", e);
        }
    }


    // List and Count Methods
    @Override
    public List<SubscriberOTPLog> getSubscriberOTPLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberOTPLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
        if (persistedModel instanceof SubscriberOTPLog)
        {
            SubscriberOTPLog subscriberOTPLog = (SubscriberOTPLog) persistedModel;
            if (subscriberOTPLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriberOTPLog)
        {
            ((SubscriberOTPLog) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}