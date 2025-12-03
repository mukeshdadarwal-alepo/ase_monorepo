package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalService;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceWrapper;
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
public class ServiceOptionContractFeesServiceWrapper extends ServiceOptionContractFeesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceOptionContractFeesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceOptionContractFees entity does not belong to the current company";


    public ServiceOptionContractFeesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceOptionContractFeesLocalService serviceOptionContractFeesLocalService)
    {
        setWrappedService(serviceOptionContractFeesLocalService);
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
    public ServiceOptionContractFees addServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees) throws SystemException
    {
        serviceOptionContractFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServiceOptionContractFees(serviceOptionContractFees);
    }


    @Override
    public ServiceOptionContractFees createServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        ServiceOptionContractFees serviceOptionContractFees = super.createServiceOptionContractFees(serviceOptionContractFeeIndex);
        serviceOptionContractFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceOptionContractFees;
    }


    @Override
    public ServiceOptionContractFees deleteServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchServiceOptionContractFees(serviceOptionContractFeeIndex);
        if (serviceOptionContractFees == null)
        {
            throw new PortalException("ServiceOptionContractFees with ID " + serviceOptionContractFeeIndex + " does not exist");
        }
        if (serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    @Override
    public ServiceOptionContractFees deleteServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees)
    {
        if (serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServiceOptionContractFees(serviceOptionContractFees);
    }


    @Override
    public ServiceOptionContractFees fetchServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        ServiceOptionContractFees serviceOptionContractFees = super.fetchServiceOptionContractFees(serviceOptionContractFeeIndex);
        if (serviceOptionContractFees != null && serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ServiceOptionContractFees belonging to different company");
            return null;
        }
        return serviceOptionContractFees;
    }


    @Override
    public ServiceOptionContractFees getServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException
    {
        ServiceOptionContractFees serviceOptionContractFees = super.getServiceOptionContractFees(serviceOptionContractFeeIndex);
        if (serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serviceOptionContractFees;
    }


    @Override
    public ServiceOptionContractFees updateServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees)
    {
        if (serviceOptionContractFees.getCompanyId() == 0)
        {
            serviceOptionContractFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServiceOptionContractFees(serviceOptionContractFees);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex)
    {
        // Company ID is already handled in the persistence layer call
        return super.findByServiceOption(serviceOptionIndex);
    }


    @Override
    public ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex) throws SystemException
    {
        // Company ID is already handled in the persistence layer call
        return super.findByContractSpecificFee(serviceOptionIndex, glCode, contractIndex);
    }


    @Override
    public void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex) throws SystemException, PortalException
    {
        // Company ID is handled in findByServiceOption
        super.deleteServiceOptionContractFeesByServiceOption(serviceOptionIndex);
    }


    @Override
    public void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException, PortalException
    {
        // Company ID is handled in findByServiceOption and addServiceOptionContractFees
        super.cloneServiceOptionContractFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    // List and Count methods
    @Override
    public List<ServiceOptionContractFees> getServiceOptionContractFeeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceOptionContractFeesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery methods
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
        if (persistedModel instanceof ServiceOptionContractFees)
        {
            ServiceOptionContractFees serviceOptionContractFees = (ServiceOptionContractFees) persistedModel;
            if (serviceOptionContractFees.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServiceOptionContractFees)
        {
            ((ServiceOptionContractFees) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}