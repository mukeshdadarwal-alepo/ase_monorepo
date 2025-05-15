package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalService;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ProvisioningTargetParametersServiceWrapper extends ProvisioningTargetParametersLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningTargetParameters does not exist for current company";


    public ProvisioningTargetParametersServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningTargetParametersLocalService provisioningTargetParametersLocalService)
    {
        setWrappedService(provisioningTargetParametersLocalService);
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
    public ProvisioningTargetParameters addProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters)
            throws SystemException
    {
        provisioningTargetParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addProvisioningTargetParameters(provisioningTargetParameters);
    }


    @Override
    public ProvisioningTargetParameters createProvisioningTargetParameters(long targetParameterIndex)
    {
        ProvisioningTargetParameters parameters = super.createProvisioningTargetParameters(targetParameterIndex);
        parameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return parameters;
    }


    @Override
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(long targetParameterIndex) throws PortalException
    {
        ProvisioningTargetParameters parameters = fetchProvisioningTargetParameters(targetParameterIndex);
        if (parameters == null)
        {
            throw new PortalException("ProvisioningTargetParameters with index " + targetParameterIndex + " does not exist");
        }
        if (parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTargetParameters(targetParameterIndex);
    }


    @Override
    public ProvisioningTargetParameters deleteProvisioningTargetParameters(ProvisioningTargetParameters provisioningTargetParameters)
            throws SystemException
    {
        if (provisioningTargetParameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTargetParameters(provisioningTargetParameters);
    }


    @Override
    public ProvisioningTargetParameters fetchProvisioningTargetParameters(long targetParameterIndex)
    {
        ProvisioningTargetParameters parameters = super.fetchProvisioningTargetParameters(targetParameterIndex);
        if (parameters != null && parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return parameters;
    }


    @Override
    public ProvisioningTargetParameters getProvisioningTargetParameters(long targetParameterIndex) throws PortalException
    {
        ProvisioningTargetParameters parameters = super.getProvisioningTargetParameters(targetParameterIndex);
        if (parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return parameters;
    }


    // List and Count methods
    @Override
    public List<ProvisioningTargetParameters> getProvisioningTargetParameterses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProvisioningTargetParametersesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Implementing custom methods from LocalServiceImpl with company ID handling
    @Override
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex) throws SystemException
    {
        DynamicQuery query = dynamicQuery();
        query.add(PropertyFactoryUtil.forName("provisioningTargetIndex").eq(provisioningTargetIndex));
        return dynamicQuery(query);
    }


    @Override
    public ProvisioningTargetParameters findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
            throws SystemException, PortalException
    {
        return super.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
    }


    @Override
    public List<ProvisioningTargetParameters> getAllParametersByProvisioningTarget(Long provisioningTargetIndex)
            throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = dynamicQuery();
        query.add(PropertyFactoryUtil.forName("provisioningTargetIndex").eq(provisioningTargetIndex));
        return dynamicQuery(query);
    }


    @Override
    public Long getMaxTargetParameterIndex()
    {
        return super.getMaxTargetParameterIndex();
    }


    @Override
    public JSONObject getParameterMappingByProvisioningTargetAndServiceParameter(String provisioningTargetName, long serviceOptionIndex)
    {
        return super.getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetName, serviceOptionIndex);
    }


    // ActionableDynamicQuery handling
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
        if (persistedModel instanceof ProvisioningTargetParameters)
        {
            ProvisioningTargetParameters parameters = (ProvisioningTargetParameters) persistedModel;
            if (parameters.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ProvisioningTargetParameters)
        {
            ((ProvisioningTargetParameters) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}