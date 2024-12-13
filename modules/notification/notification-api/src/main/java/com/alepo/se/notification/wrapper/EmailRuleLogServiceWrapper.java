package com.alepo.se.notification.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.notification.model.EmailRuleLog;
import com.alepo.se.notification.service.EmailRuleLogLocalService;
import com.alepo.se.notification.service.EmailRuleLogLocalServiceWrapper;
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
public class EmailRuleLogServiceWrapper extends EmailRuleLogLocalServiceWrapper
{

    public EmailRuleLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EmailRuleLogLocalService emailRuleLogLocalService)
    {
        setWrappedService(emailRuleLogLocalService);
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
    public EmailRuleLog addEmailRuleLog(EmailRuleLog emailRuleLog) throws SystemException
    {
        emailRuleLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEmailRuleLog(emailRuleLog);
    }


    @Override
    public EmailRuleLog createEmailRuleLog(long emailRuleLogIndex)
    {
        EmailRuleLog emailRuleLog = super.createEmailRuleLog(emailRuleLogIndex);
        emailRuleLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return emailRuleLog;
    }


    @Override
    public EmailRuleLog fetchEmailRuleLog(long emailRuleLogIndex)
    {
        EmailRuleLog emailRuleLog = super.fetchEmailRuleLog(emailRuleLogIndex);
        if (emailRuleLog != null && emailRuleLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return emailRuleLog;
    }


    @Override
    public EmailRuleLog getEmailRuleLog(long emailRuleLogIndex) throws PortalException
    {
        EmailRuleLog emailRuleLog = super.getEmailRuleLog(emailRuleLogIndex);
        if (emailRuleLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EmailRuleLog does not exist for current company");
        }
        return emailRuleLog;
    }


    @Override
    public List<EmailRuleLog> getEmailRuleLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEmailRuleLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public EmailRuleLog updateEmailRuleLog(EmailRuleLog emailRuleLog)
    {
        if (emailRuleLog.getCompanyId() == 0)
        {
            emailRuleLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEmailRuleLog(emailRuleLog);
    }


    // ActionableDynamicQuery handling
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


    // Additional PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EmailRuleLog)
        {
            EmailRuleLog emailRuleLog = (EmailRuleLog) persistedModel;
            if (emailRuleLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EmailRuleLog does not exist for current company");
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