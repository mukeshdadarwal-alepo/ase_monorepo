package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;
import com.alepo.se.crm.subscriber.service.ServiceStatusHistoryLocalService;
import com.alepo.se.crm.subscriber.service.ServiceStatusHistoryLocalServiceWrapper;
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
public class ServiceStatusHistoryServiceWrapper extends ServiceStatusHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceStatusHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceStatusHistory entity does not belong to the current company";


    public ServiceStatusHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceStatusHistoryLocalService serviceStatusHistoryLocalService)
    {
        setWrappedService(serviceStatusHistoryLocalService);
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
    public ServiceStatusHistory addServiceStatusHistory(ServiceStatusHistory serviceStatusHistory) throws SystemException
    {
        serviceStatusHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServiceStatusHistory(serviceStatusHistory);
    }


    @Override
    public ServiceStatusHistory createServiceStatusHistory(long serviceStatusHistoryIndex)
    {
        ServiceStatusHistory serviceStatusHistory = super.createServiceStatusHistory(serviceStatusHistoryIndex);
        serviceStatusHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceStatusHistory;
    }


    @Override
    public ServiceStatusHistory fetchServiceStatusHistory(long serviceStatusHistoryIndex)
    {
        ServiceStatusHistory serviceStatusHistory = super.fetchServiceStatusHistory(serviceStatusHistoryIndex);
        if (serviceStatusHistory != null && serviceStatusHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ServiceStatusHistory belonging to different company");
            return null;
        }
        return serviceStatusHistory;
    }


    @Override
    public ServiceStatusHistory getServiceStatusHistory(long serviceStatusHistoryIndex) throws PortalException
    {
        ServiceStatusHistory serviceStatusHistory = super.getServiceStatusHistory(serviceStatusHistoryIndex);
        if (serviceStatusHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serviceStatusHistory;
    }


    @Override
    public ServiceStatusHistory updateServiceStatusHistory(ServiceStatusHistory serviceStatusHistory)
    {
        if (serviceStatusHistory.getCompanyId() == 0)
        {
            serviceStatusHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serviceStatusHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServiceStatusHistory(serviceStatusHistory);
    }


    // List and Count methods
    @Override
    public List<ServiceStatusHistory> getServiceStatusHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceStatusHistoriesCount()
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceStatusHistory)
        {
            ServiceStatusHistory serviceStatusHistory = (ServiceStatusHistory) persistedModel;
            if (serviceStatusHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServiceStatusHistory)
        {
            ((ServiceStatusHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}