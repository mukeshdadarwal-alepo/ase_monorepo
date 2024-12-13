package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalService;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceWrapper;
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
public class ServiceAllowanceWrapper extends ServiceAllowanceLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceAllowanceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceAllowance entity does not belong to the current company";


    public ServiceAllowanceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceAllowanceLocalService serviceAllowanceLocalService)
    {
        setWrappedService(serviceAllowanceLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public List<ServiceAllowance> getServiceOptionBanks(long serviceOptionIndex) throws SystemException
    {
        return super.getServiceOptionBanks(serviceOptionIndex);
    }


    @Override
    public ServiceAllowance getServiceBank(Long bankTypeIndex, Long serviceOptionIndex) throws SystemException
    {
        return super.getServiceBank(bankTypeIndex, serviceOptionIndex);
    }


    @Override
    public void serviceBanksDelete(Long serviceOptionIndex) throws SystemException
    {
        super.serviceBanksDelete(serviceOptionIndex);
        clearCache();
    }


    @Override
    public ServiceAllowance serviceBankAdd(String bankValue, Long serviceOptionIndex) throws SystemException, AlepoRollBackException, PortalException
    {
        ServiceAllowance serviceAllowance = super.serviceBankAdd(bankValue, serviceOptionIndex);
        serviceAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        clearCache();
        return serviceAllowance;
    }


    @Override
    public void cloneServiceAllowance(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        super.cloneServiceAllowance(oldServiceOptionIndex, newServiceOptionIndex);
        clearCache();
    }


    // CRUD Operations
    @Override
    public ServiceAllowance addServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        serviceAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        ServiceAllowance result = super.addServiceAllowance(serviceAllowance);
        clearCache();
        return result;
    }


    @Override
    public ServiceAllowance createServiceAllowance(long ServiceAllowanceIndex)
    {
        ServiceAllowance serviceAllowance = super.createServiceAllowance(ServiceAllowanceIndex);
        serviceAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceAllowance;
    }


    @Override
    public ServiceAllowance deleteServiceAllowance(long ServiceAllowanceIndex) throws PortalException
    {
        ServiceAllowance serviceAllowance = getServiceAllowance(ServiceAllowanceIndex);
        if (serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceAllowance result = super.deleteServiceAllowance(ServiceAllowanceIndex);
        clearCache();
        return result;
    }


    @Override
    public ServiceAllowance deleteServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        if (serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceAllowance result = super.deleteServiceAllowance(serviceAllowance);
        clearCache();
        return result;
    }


    @Override
    public ServiceAllowance fetchServiceAllowance(long ServiceAllowanceIndex)
    {
        ServiceAllowance serviceAllowance = super.fetchServiceAllowance(ServiceAllowanceIndex);
        if (serviceAllowance != null && serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return serviceAllowance;
    }


    @Override
    public ServiceAllowance getServiceAllowance(long ServiceAllowanceIndex) throws PortalException
    {
        ServiceAllowance serviceAllowance = super.getServiceAllowance(ServiceAllowanceIndex);
        if (serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serviceAllowance;
    }


    @Override
    public ServiceAllowance updateServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        if (serviceAllowance.getCompanyId() == 0)
        {
            serviceAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceAllowance result = super.updateServiceAllowance(serviceAllowance);
        clearCache();
        return result;
    }


    // List and Count Methods
    @Override
    public List<ServiceAllowance> getServiceAllowances(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceAllowancesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceAllowance)
        {
            ServiceAllowance serviceAllowance = (ServiceAllowance) persistedModel;
            if (serviceAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServiceAllowance)
        {
            ((ServiceAllowance) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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