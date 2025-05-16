package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalService;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceWrapper;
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
public class PasswordHistoryServiceWrapper extends PasswordHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PasswordHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PasswordHistory entity does not belong to the current company";


    public PasswordHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PasswordHistoryLocalService passwordHistoryLocalService)
    {
        setWrappedService(passwordHistoryLocalService);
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


    // Custom Methods
    @Override
    public List<PasswordHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
            return super.dynamicQuery(query);
        }
        catch (Exception e)
        {
            _logger.error("Error in findBySubscriberIndex: " + e.getMessage(), e);
            return null;
        }
    }


    // CRUD Operations
    @Override
    public PasswordHistory addPasswordHistory(PasswordHistory passwordHistory) throws SystemException
    {
        passwordHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPasswordHistory(passwordHistory);
    }


    @Override
    public PasswordHistory createPasswordHistory(long passwordHistoryIndex)
    {
        PasswordHistory passwordHistory = super.createPasswordHistory(passwordHistoryIndex);
        passwordHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return passwordHistory;
    }


    @Override
    public PasswordHistory deletePasswordHistory(long passwordHistoryIndex) throws PortalException
    {
        PasswordHistory passwordHistory = fetchPasswordHistory(passwordHistoryIndex);
        if (passwordHistory == null)
        {
            throw new PortalException("PasswordHistory with ID " + passwordHistoryIndex + " does not exist");
        }
        if (passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePasswordHistory(passwordHistoryIndex);
    }


    @Override
    public PasswordHistory deletePasswordHistory(PasswordHistory passwordHistory)
    {
        if (passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePasswordHistory(passwordHistory);
    }


    @Override
    public PasswordHistory fetchPasswordHistory(long passwordHistoryIndex)
    {
        PasswordHistory passwordHistory = super.fetchPasswordHistory(passwordHistoryIndex);
        if (passwordHistory != null && passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return passwordHistory;
    }


    @Override
    public PasswordHistory getPasswordHistory(long passwordHistoryIndex) throws PortalException
    {
        PasswordHistory passwordHistory = super.getPasswordHistory(passwordHistoryIndex);
        if (passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return passwordHistory;
    }


    @Override
    public PasswordHistory updatePasswordHistory(PasswordHistory passwordHistory)
    {
        if (passwordHistory.getCompanyId() == 0)
        {
            passwordHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePasswordHistory(passwordHistory);
    }


    // List and Count methods
    @Override
    public List<PasswordHistory> getPasswordHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPasswordHistoriesCount()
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
        if (persistedModel instanceof PasswordHistory)
        {
            PasswordHistory passwordHistory = (PasswordHistory) persistedModel;
            if (passwordHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PasswordHistory)
        {
            ((PasswordHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}