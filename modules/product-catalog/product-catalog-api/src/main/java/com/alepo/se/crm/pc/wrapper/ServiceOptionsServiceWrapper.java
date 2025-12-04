package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalService;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ServiceOptionsServiceWrapper extends ServiceOptionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceOptionsServiceWrapper.class);


    public ServiceOptionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceOptionsLocalService serviceOptionsLocalService)
    {
        setWrappedService(serviceOptionsLocalService);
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


    // Create/Add Methods
    @Override
    public ServiceOptions createServiceOptions(long serviceOptionIndex)
    {
        ServiceOptions serviceOptions = super.createServiceOptions(serviceOptionIndex);
        serviceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceOptions;
    }


    @Override
    public ServiceOptions addServiceOptions(ServiceOptions serviceOptions) throws SystemException
    {
        serviceOptions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServiceOptions(serviceOptions);
    }


    // Custom Business Methods
    @Override
    public ServiceOptions getServiceOptions(String serviceName, String serviceOptionName) throws PortalException, SystemException
    {
        return super.getServiceOptions(serviceName, serviceOptionName);
    }


    @Override
    public ServiceOptions getServiceOptions(String serviceOptionName) throws NoSuchServiceOptionsException, SystemException
    {
        return super.getServiceOptions(serviceOptionName);
    }


    @Override
    public boolean isServiceAssociated(Long serviceIndex) throws SystemException
    {
        return super.isServiceAssociated(serviceIndex);
    }


    @Override
    public void validateServices(ServiceOptions serviceOptions, String subscriberToken) throws AlepoRollBackException
    {
        super.validateServices(serviceOptions, subscriberToken);
    }


    @Override
    public void validatePurchaseCount(ServiceOptions serviceOptions, Long subscriberIndex, Date currentDate) throws AlepoRollBackException
    {
        super.validatePurchaseCount(serviceOptions, subscriberIndex, currentDate);
    }


    // Fetch/Get Methods
    @Override
    public ServiceOptions fetchServiceOptions(long serviceOptionIndex)
    {
        ServiceOptions serviceOptions = super.fetchServiceOptions(serviceOptionIndex);
        if (serviceOptions != null && serviceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return serviceOptions;
    }


    @Override
    public ServiceOptions getServiceOptions(long serviceOptionIndex) throws PortalException
    {
        ServiceOptions serviceOptions = super.getServiceOptions(serviceOptionIndex);
        if (serviceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("ServiceOptions does not exist for current company");
        }
        return serviceOptions;
    }


    @Override
    public List<ServiceOptions> getServiceOptionses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceOptionsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Delete Methods
    @Override
    public ServiceOptions deleteServiceOptions(ServiceOptions serviceOptions) throws SystemException, AlepoRollBackException
    {
        if (serviceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.warn("Attempt to delete ServiceOptions from different company");
            return serviceOptions;
        }
        return super.deleteServiceOptions(serviceOptions);
    }


    @Override
    public ServiceOptions deleteServiceOptions(long serviceOptionIndex) throws PortalException
    {
        ServiceOptions serviceOptions = getServiceOptions(serviceOptionIndex);
        return deleteServiceOptions(serviceOptions);
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceOptions)
        {
            ServiceOptions serviceOptions = (ServiceOptions) persistedModel;
            if (serviceOptions.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("ServiceOptions does not exist for current company");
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