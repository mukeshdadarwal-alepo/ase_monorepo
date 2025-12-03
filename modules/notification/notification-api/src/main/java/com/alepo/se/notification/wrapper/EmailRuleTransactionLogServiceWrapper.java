package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.EmailRuleTransactionLog;
import com.alepo.se.notification.service.EmailRuleTransactionLogLocalService;
import com.alepo.se.notification.service.EmailRuleTransactionLogLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class EmailRuleTransactionLogServiceWrapper extends EmailRuleTransactionLogLocalServiceWrapper
{

    public EmailRuleTransactionLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EmailRuleTransactionLogLocalService emailRuleTransactionLogLocalService)
    {
        setWrappedService(emailRuleTransactionLogLocalService);
    }


    // Dynamic Query Methods with Company ID Restrictions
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


    // Adding Company ID for New Entities
    @Override
    public EmailRuleTransactionLog addEmailRuleTransactionLog(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        emailRuleTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEmailRuleTransactionLog(emailRuleTransactionLog);
    }


    @Override
    public EmailRuleTransactionLog createEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
    {
        EmailRuleTransactionLog emailRuleTransactionLog = super.createEmailRuleTransactionLog(emailRuleTransactionLogIndex);
        emailRuleTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return emailRuleTransactionLog;
    }


    // Company ID Verification for Fetch/Get Operations
    @Override
    public EmailRuleTransactionLog fetchEmailRuleTransactionLog(long emailRuleTransactionLogIndex)
    {
        EmailRuleTransactionLog emailRuleTransactionLog = super.fetchEmailRuleTransactionLog(emailRuleTransactionLogIndex);
        if (emailRuleTransactionLog != null && emailRuleTransactionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return emailRuleTransactionLog;
    }


    @Override
    public EmailRuleTransactionLog getEmailRuleTransactionLog(long emailRuleTransactionLogIndex) throws PortalException
    {
        EmailRuleTransactionLog emailRuleTransactionLog = super.getEmailRuleTransactionLog(emailRuleTransactionLogIndex);
        if (emailRuleTransactionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EmailRuleTransactionLog does not exist for current company");
        }
        return emailRuleTransactionLog;
    }


    // Handling Company ID for Update Operations
    @Override
    public EmailRuleTransactionLog updateEmailRuleTransactionLog(EmailRuleTransactionLog emailRuleTransactionLog)
    {
        if (emailRuleTransactionLog.getCompanyId() == 0)
        {
            emailRuleTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEmailRuleTransactionLog(emailRuleTransactionLog);
    }


    // Company ID Restrictions for List Operations
    @Override
    public List<EmailRuleTransactionLog> getEmailRuleTransactionLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEmailRuleTransactionLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Handling Company ID for Actionable Dynamic Queries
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


    // Persisted Model Operations with Company ID Verification
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EmailRuleTransactionLog)
        {
            EmailRuleTransactionLog emailRuleTransactionLog = (EmailRuleTransactionLog) persistedModel;
            if (emailRuleTransactionLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EmailRuleTransactionLog does not exist for current company");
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