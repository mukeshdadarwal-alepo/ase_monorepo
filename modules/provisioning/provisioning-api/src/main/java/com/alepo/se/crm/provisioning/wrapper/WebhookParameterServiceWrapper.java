package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalService;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceWrapper;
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
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class WebhookParameterServiceWrapper extends WebhookParameterLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(WebhookParameterServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "WebhookParameter entity does not belong to the current company";


    public WebhookParameterServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(WebhookParameterLocalService webhookParameterLocalService)
    {
        setWrappedService(webhookParameterLocalService);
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
    public WebhookParameter addWebhookParameter(WebhookParameter webhookParameter) throws SystemException
    {
        webhookParameter.setCompanyId(CompanyThreadLocal.getCompanyId());
        webhookParameter.setCreateDate(new Date());
        return super.addWebhookParameter(webhookParameter);
    }


    @Override
    public WebhookParameter createWebhookParameter(long webhookParameterId)
    {
        WebhookParameter webhookParameter = super.createWebhookParameter(webhookParameterId);
        webhookParameter.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webhookParameter;
    }


    @Override
    public WebhookParameter deleteWebhookParameter(long webhookParameterId) throws PortalException
    {
        WebhookParameter webhookParameter = fetchWebhookParameter(webhookParameterId);
        if (webhookParameter == null)
        {
            throw new PortalException("WebhookParameter with ID " + webhookParameterId + " does not exist");
        }
        if (webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebhookParameter(webhookParameterId);
    }


    @Override
    public WebhookParameter deleteWebhookParameter(WebhookParameter webhookParameter)
    {
        if (webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebhookParameter(webhookParameter);
    }


    @Override
    public WebhookParameter fetchWebhookParameter(long webhookParameterId)
    {
        WebhookParameter webhookParameter = super.fetchWebhookParameter(webhookParameterId);
        if (webhookParameter != null && webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch WebhookParameter belonging to different company");
            return null;
        }
        return webhookParameter;
    }


    @Override
    public WebhookParameter getWebhookParameter(long webhookParameterId) throws PortalException
    {
        WebhookParameter webhookParameter = super.getWebhookParameter(webhookParameterId);
        if (webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return webhookParameter;
    }


    @Override
    public WebhookParameter updateWebhookParameter(WebhookParameter webhookParameter)
    {
        if (webhookParameter.getCompanyId() == 0)
        {
            webhookParameter.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        webhookParameter.setModifiedDate(new Date());
        return super.updateWebhookParameter(webhookParameter);
    }


    // List and Count methods
    @Override
    public List<WebhookParameter> getWebhookParameters(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebhookParametersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebhookParameter)
        {
            WebhookParameter webhookParameter = (WebhookParameter) persistedModel;
            if (webhookParameter.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof WebhookParameter)
        {
            ((WebhookParameter) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }


    // Custom method from WebhookParameterLocalServiceImpl
    @Override
    public List<WebhookParameter> getParametersByWebhookConfigId(long webhookConfigId)
    {
        // The implementation already includes company ID filtering in the persistence
        // method
        return super.getParametersByWebhookConfigId(webhookConfigId);
    }


    @Override
    public void deleteParametersByWebhookConfigId(long webhookConfigId)
    {
        // The implementation already includes company ID filtering in
        // getParametersByWebhookConfigId
        super.deleteParametersByWebhookConfigId(webhookConfigId);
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
}