package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.SystemActionHistory;
import com.alepo.se.crm.billing.service.SystemActionHistoryLocalService;
import com.alepo.se.crm.billing.service.SystemActionHistoryLocalServiceWrapper;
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
public class SystemActionHistoryServiceWrapper extends SystemActionHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SystemActionHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SystemActionHistory entity does not belong to the current company";


    public SystemActionHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SystemActionHistoryLocalService systemActionHistoryLocalService)
    {
        setWrappedService(systemActionHistoryLocalService);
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
    public SystemActionHistory addSystemActionHistory(SystemActionHistory systemActionHistory)
    {
        systemActionHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSystemActionHistory(systemActionHistory);
    }


    @Override
    public SystemActionHistory createSystemActionHistory(int actionType)
    {
        SystemActionHistory systemActionHistory = super.createSystemActionHistory(actionType);
        systemActionHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return systemActionHistory;
    }


    @Override
    public SystemActionHistory deleteSystemActionHistory(int actionType) throws PortalException
    {
        SystemActionHistory systemActionHistory = fetchSystemActionHistory(actionType);
        if (systemActionHistory == null)
        {
            throw new PortalException("SystemActionHistory with action type " + actionType + " does not exist");
        }
        if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSystemActionHistory(actionType);
    }


    @Override
    public SystemActionHistory deleteSystemActionHistory(SystemActionHistory systemActionHistory)
    {
        if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSystemActionHistory(systemActionHistory);
    }


    @Override
    public SystemActionHistory fetchSystemActionHistory(int actionType)
    {
        SystemActionHistory systemActionHistory = super.fetchSystemActionHistory(actionType);
        if (systemActionHistory != null && systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return systemActionHistory;
    }


    @Override
    public SystemActionHistory getSystemActionHistory(int actionType) throws PortalException
    {
        SystemActionHistory systemActionHistory = super.getSystemActionHistory(actionType);
        if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return systemActionHistory;
    }


    @Override
    public SystemActionHistory updateSystemActionHistory(SystemActionHistory systemActionHistory)
    {
        if (systemActionHistory.getCompanyId() == 0)
        {
            systemActionHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSystemActionHistory(systemActionHistory);
    }


    // List and Count Methods
    @Override
    public List<SystemActionHistory> getSystemActionHistories(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getSystemActionHistoriesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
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
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SystemActionHistory)
        {
            ((SystemActionHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SystemActionHistory)
        {
            SystemActionHistory systemActionHistory = (SystemActionHistory) persistedModel;
            if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof SystemActionHistory)
        {
            SystemActionHistory systemActionHistory = (SystemActionHistory) persistedModel;
            if (systemActionHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}