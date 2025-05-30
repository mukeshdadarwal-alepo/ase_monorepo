package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalService;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceWrapper;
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
import java.util.Map;
import java.util.Set;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ServiceParametersWrapper extends ServiceParametersLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ServiceParametersWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ServiceParameters entity does not belong to the current company";


    public ServiceParametersWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ServiceParametersLocalService serviceParametersLocalService)
    {
        setWrappedService(serviceParametersLocalService);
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
    public List<ServiceParameters> getOverridenServiceParamters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return super.getOverridenServiceParamters(serviceIndex, serviceOptionIndex);
    }


    @Override
    public List<ServiceParameters> getServiceParamters(int serviceIndex) throws SystemException
    {
        return super.getServiceParamters(serviceIndex);
    }


    @Override
    public Map<String, ServiceParameters> getAllServiceParameter(ServiceOptions serviceOption) throws SystemException
    {
        return super.getAllServiceParameter(serviceOption);
    }


    @Override
    public ServiceParameters getServiceParameter(int serviceOptionIndex, int serviceIndex, String inputData)
    {
        return super.getServiceParameter(serviceOptionIndex, serviceIndex, inputData);
    }


    @Override
    public List<ServiceParameters> getAllParameters(int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return super.getAllParameters(serviceIndex, serviceOptionIndex);
    }


    @Override
    public ServiceParameters findParameterServiceAndServiceOptions(String serviceParam, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        return super.findParameterServiceAndServiceOptions(serviceParam, serviceIndex, serviceOptionIndex);
    }


    @Override
    public List<ServiceParameters> getServiceParameterByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return super.getServiceParameterByInventoryType(inventoryTypeIndex);
    }


    @Override
    public void clonedServiceParameters(List<ServiceParameters> olServiceParameters, Long serviceIndex, Long serviceOptionIndex)
            throws AlepoRollBackException, SystemException
    {
        super.clonedServiceParameters(olServiceParameters, serviceIndex, serviceOptionIndex);
        clearCache();
    }


    @Override
    public void deleteOverriddenServiceParameter(int serviceIndex, Long serviceOptionIndex) throws SystemException, AlepoRollBackException
    {
        super.deleteOverriddenServiceParameter(serviceIndex, serviceOptionIndex);
        clearCache();
    }


    @Override
    public boolean isAnyOtherSubscriptionIdentifierAlreadyExist(int serviceIndex, int serviceOptionIndex, long serviceParameterIndex)
            throws SystemException, AlepoRollBackException
    {
        return super.isAnyOtherSubscriptionIdentifierAlreadyExist(serviceIndex, serviceOptionIndex, serviceParameterIndex);
    }


    @Override
    public Set<String> getSubscriptionIdentifierParameterNameSet()
    {
        return super.getSubscriptionIdentifierParameterNameSet();
    }


    @Override
    public List<ServiceParameters> getSubscriptionIdentifierParameters() throws SystemException
    {
        return super.getSubscriptionIdentifierParameters();
    }


    @Override
    public Set<String> getSubscriptionIdentifierParameterNameSet(int serviceIndex)
    {
        return super.getSubscriptionIdentifierParameterNameSet(serviceIndex);
    }


    @Override
    public String fetchValueByProvisioningTargetAndTargetParam(int serviceIndex, String targetParamName, int taregetIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        return super.fetchValueByProvisioningTargetAndTargetParam(serviceIndex, targetParamName, taregetIndex);
    }


    // CRUD Operations
    @Override
    public ServiceParameters addServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        serviceParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        ServiceParameters result = super.addServiceParameters(serviceParameters);
        clearCache();
        return result;
    }


    @Override
    public ServiceParameters createServiceParameters(long serviceParameterIndex)
    {
        ServiceParameters serviceParameters = super.createServiceParameters(serviceParameterIndex);
        serviceParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceParameters;
    }


    @Override
    public ServiceParameters deleteServiceParameters(long serviceParameterIndex) throws PortalException
    {
        ServiceParameters serviceParameters = getServiceParameters(serviceParameterIndex);
        if (serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceParameters result = super.deleteServiceParameters(serviceParameterIndex);
        clearCache();
        return result;
    }


    @Override
    public ServiceParameters deleteServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        if (serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceParameters result = super.deleteServiceParameters(serviceParameters);
        clearCache();
        return result;
    }


    @Override
    public ServiceParameters fetchServiceParameters(long serviceParameterIndex)
    {
        ServiceParameters serviceParameters = super.fetchServiceParameters(serviceParameterIndex);
        if (serviceParameters != null && serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return serviceParameters;
    }


    @Override
    public ServiceParameters getServiceParameters(long serviceParameterIndex) throws PortalException
    {
        ServiceParameters serviceParameters = super.getServiceParameters(serviceParameterIndex);
        if (serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return serviceParameters;
    }


    @Override
    public ServiceParameters updateServiceParameters(ServiceParameters serviceParameters) throws SystemException, AlepoRollBackException
    {
        if (serviceParameters.getCompanyId() == 0)
        {
            serviceParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        ServiceParameters result = super.updateServiceParameters(serviceParameters);
        clearCache();
        return result;
    }


    // List and Count Methods
    @Override
    public List<ServiceParameters> getServiceParameterses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getServiceParametersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ServiceParameters)
        {
            ServiceParameters serviceParameters = (ServiceParameters) persistedModel;
            if (serviceParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ServiceParameters)
        {
            ((ServiceParameters) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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