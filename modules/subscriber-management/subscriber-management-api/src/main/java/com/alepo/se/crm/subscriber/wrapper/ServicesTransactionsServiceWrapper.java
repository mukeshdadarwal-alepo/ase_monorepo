package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalService;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceWrapper;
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
public class ServicesTransactionsServiceWrapper extends ServicesTransactionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServicesTransactionsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServicesTransactions entity does not belong to the current company";


    public ServicesTransactionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServicesTransactionsLocalService servicesTransactionsLocalService)
    {
        setWrappedService(servicesTransactionsLocalService);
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
    public ServicesTransactions addServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException
    {
        servicesTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServicesTransactions(servicesTransactions);
    }


    @Override
    public ServicesTransactions createServicesTransactions(long serviceTransactionIndex)
    {
        ServicesTransactions servicesTransactions = super.createServicesTransactions(serviceTransactionIndex);
        servicesTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return servicesTransactions;
    }


    @Override
    public ServicesTransactions deleteServicesTransactions(long serviceTransactionIndex) throws PortalException
    {
        ServicesTransactions servicesTransactions = fetchServicesTransactions(serviceTransactionIndex);
        if (servicesTransactions == null)
        {
            throw new PortalException("ServicesTransactions with index " + serviceTransactionIndex + " does not exist");
        }
        if (servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServicesTransactions(serviceTransactionIndex);
    }


    @Override
    public ServicesTransactions deleteServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException
    {
        if (servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServicesTransactions(servicesTransactions);
    }


    @Override
    public ServicesTransactions fetchServicesTransactions(long serviceTransactionIndex)
    {
        ServicesTransactions servicesTransactions = super.fetchServicesTransactions(serviceTransactionIndex);
        if (servicesTransactions != null && servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ServicesTransactions belonging to different company");
            return null;
        }
        return servicesTransactions;
    }


    @Override
    public ServicesTransactions getServicesTransactions(long serviceTransactionIndex) throws PortalException
    {
        ServicesTransactions servicesTransactions = super.getServicesTransactions(serviceTransactionIndex);
        if (servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return servicesTransactions;
    }


    @Override
    public ServicesTransactions updateServicesTransactions(ServicesTransactions servicesTransactions)
    {
        if (servicesTransactions.getCompanyId() == 0)
        {
            servicesTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServicesTransactions(servicesTransactions);
    }


    // List and Count Methods
    @Override
    public List<ServicesTransactions> getServicesTransactionses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServicesTransactionsesCount()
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


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServicesTransactions)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) persistedModel;
            if (servicesTransactions.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServicesTransactions)
        {
            ((ServicesTransactions) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}