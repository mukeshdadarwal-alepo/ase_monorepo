package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServicesLocalService;
import com.alepo.se.crm.pc.service.ServicesLocalServiceWrapper;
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
public class ServicesServiceWrapper extends ServicesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServicesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "Services entity does not belong to the current company";


    public ServicesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServicesLocalService servicesLocalService)
    {
        setWrappedService(servicesLocalService);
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
    public Services addServices(Services services) throws SystemException
    {
        services.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addServices(services);
    }


    @Override
    public Services createServices(long serviceIndex)
    {
        Services services = super.createServices(serviceIndex);
        services.setCompanyId(CompanyThreadLocal.getCompanyId());
        return services;
    }


    @Override
    public Services deleteServices(long serviceIndex) throws PortalException
    {
        Services services = fetchServices(serviceIndex);
        if (services == null)
        {
            throw new PortalException("Services with ID " + serviceIndex + " does not exist");
        }
        if (services.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServices(serviceIndex);
    }


    @Override
    public Services deleteServices(Services services) throws PortalException, SystemException, AlepoRollBackException
    {
        if (services.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteServices(services);
    }


    @Override
    public Services fetchServices(long serviceIndex)
    {
        Services services = super.fetchServices(serviceIndex);
        if (services != null && services.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch Services belonging to different company");
            return null;
        }
        return services;
    }


    @Override
    public Services getServices(long serviceIndex) throws PortalException
    {
        Services services = super.getServices(serviceIndex);
        if (services.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return services;
    }


    @Override
    public Services updateServices(Services services) throws SystemException
    {
        if (services.getCompanyId() == 0)
        {
            services.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (services.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateServices(services);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public Services getServices(String serviceName) throws SystemException, NoSuchServicesException
    {
        // Company ID is handled in the persistence layer call
        return super.getServices(serviceName);
    }


    @Override
    public List<Services> getServicesBySubscriptionType(String subscriptionType) throws SystemException, NoSuchServicesException
    {
        // Company ID is handled in the persistence layer call
        return super.getServicesBySubscriptionType(subscriptionType);
    }


    @Override
    public boolean isSubscriptionTypePresent(long serviceIndex, String subscriptionType) throws SystemException, NoSuchServicesException
    {
        // Company ID is handled in the persistence layer call
        return super.isSubscriptionTypePresent(serviceIndex, subscriptionType);
    }


    // List and Count methods
    @Override
    public List<Services> getServiceses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServicesesCount()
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
        if (persistedModel instanceof Services)
        {
            Services services = (Services) persistedModel;
            if (services.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof Services)
        {
            ((Services) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }
}