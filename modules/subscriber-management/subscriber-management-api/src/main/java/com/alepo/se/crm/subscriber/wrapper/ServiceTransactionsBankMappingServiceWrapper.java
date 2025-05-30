package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalService;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class ServiceTransactionsBankMappingServiceWrapper extends ServiceTransactionsBankMappingLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceTransactionsBankMapping entity does not belong to the current company";


    public ServiceTransactionsBankMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceTransactionsBankMappingLocalService serviceTransactionsBankMappingLocalService)
    {
        setWrappedService(serviceTransactionsBankMappingLocalService);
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


    // Base CRUD Operations
    @Override
    public ServiceTransactionsBankMapping addServiceTransactionsBankMapping(ServiceTransactionsBankMapping mapping) throws SystemException
    {
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServiceTransactionsBankMapping(mapping);
    }


    @Override
    public ServiceTransactionsBankMapping createServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        ServiceTransactionsBankMapping mapping = super.createServiceTransactionsBankMapping(serviceTransactionBankIndex);
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return mapping;
    }


    @Override
    public ServiceTransactionsBankMapping fetchServiceTransactionsBankMapping(long serviceTransactionBankIndex)
    {
        ServiceTransactionsBankMapping mapping = super.fetchServiceTransactionsBankMapping(serviceTransactionBankIndex);
        if (mapping != null && mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return mapping;
    }


    @Override
    public ServiceTransactionsBankMapping getServiceTransactionsBankMapping(long serviceTransactionBankIndex) throws PortalException
    {
        ServiceTransactionsBankMapping mapping = super.getServiceTransactionsBankMapping(serviceTransactionBankIndex);
        if (mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return mapping;
    }


    @Override
    public ServiceTransactionsBankMapping updateServiceTransactionsBankMapping(ServiceTransactionsBankMapping mapping)
    {
        if (mapping.getCompanyId() == 0)
        {
            mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServiceTransactionsBankMapping(mapping);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public ServiceTransactionsBankMapping createServiceBankMapping(long serviceTransactionIndex, long bankInstancesIndex, long bankTypeIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServiceTransactionsBankMapping mapping = super.createServiceBankMapping(serviceTransactionIndex, bankInstancesIndex, bankTypeIndex);
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return mapping;
    }


    @Override
    public ServiceTransactionsBankMapping getServiceBankMapping(long bankInstancesIndex) throws SystemException, PortalException
    {
        ServiceTransactionsBankMapping mapping = super.getServiceBankMapping(bankInstancesIndex);
        if (mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return mapping;
    }


    @Override
    public List<Long> getBankInstanceIndices(long serviceTransactionIndex) throws SystemException
    {
        return super.getBankInstanceIndices(serviceTransactionIndex);
    }


    @Override
    public List<ServiceTransactionsBankMapping> getAssociatedServiceTransactions(long bankInstanceIndex) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(bankInstanceIndex));
        return dynamicQuery(query);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceTransactionsBankMapping)
        {
            ServiceTransactionsBankMapping mapping = (ServiceTransactionsBankMapping) persistedModel;
            if (mapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}