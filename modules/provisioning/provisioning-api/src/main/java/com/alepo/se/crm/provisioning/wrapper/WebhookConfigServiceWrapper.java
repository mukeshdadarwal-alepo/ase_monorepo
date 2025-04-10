package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalService;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceWrapper;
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


/**
 * Provides a wrapper for the webhook config local service that enforces company-specific
 * data isolation. This ensures that each tenant can only access its own webhook
 * configurations.
 *
 * @author Your Name
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class WebhookConfigServiceWrapper extends WebhookConfigLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(WebhookConfigServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "WebhookConfig entity does not belong to the current company";


    /**
     * Default constructor for WebhookConfigServiceWrapper.
     */
    public WebhookConfigServiceWrapper()
    {
        super(null);
    }


    /**
     * Sets the local webhook config service instance. This method is used internally to
     * inject the webhook config service dependency.
     *
     * @param webhookConfigLocalService The WebhookConfigLocalService instance to be used
     *            by this wrapper.
     */
    @Reference(unbind = "-")
    private void serviceSetter(WebhookConfigLocalService webhookConfigLocalService)
    {
        setWrappedService(webhookConfigLocalService);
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
    public WebhookConfig addWebhookConfig(WebhookConfig webhookConfig) throws SystemException
    {
        webhookConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        webhookConfig.setCreateDate(new Date());
        return super.addWebhookConfig(webhookConfig);
    }


    @Override
    public WebhookConfig createWebhookConfig(long webhookConfigId)
    {
        WebhookConfig webhookConfig = super.createWebhookConfig(webhookConfigId);
        webhookConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        webhookConfig.setCreateDate(new Date());
        return webhookConfig;
    }


    @Override
    public WebhookConfig deleteWebhookConfig(long webhookConfigId) throws PortalException
    {
        WebhookConfig webhookConfig = fetchWebhookConfig(webhookConfigId);
        if (webhookConfig == null)
        {
            throw new PortalException("WebhookConfig with ID " + webhookConfigId + " does not exist");
        }
        if (webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebhookConfig(webhookConfigId);
    }


    @Override
    public WebhookConfig deleteWebhookConfig(WebhookConfig webhookConfig)
    {
        if (webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteWebhookConfig(webhookConfig);
    }


    @Override
    public WebhookConfig fetchWebhookConfig(long webhookConfigId)
    {
        WebhookConfig webhookConfig = super.fetchWebhookConfig(webhookConfigId);
        if (webhookConfig != null && webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch WebhookConfig belonging to different company");
            return null;
        }
        return webhookConfig;
    }


    @Override
    public WebhookConfig getWebhookConfig(long webhookConfigId) throws PortalException
    {
        WebhookConfig webhookConfig = super.getWebhookConfig(webhookConfigId);
        if (webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return webhookConfig;
    }


    @Override
    public WebhookConfig updateWebhookConfig(WebhookConfig webhookConfig)
    {
        if (webhookConfig.getCompanyId() == 0)
        {
            webhookConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        webhookConfig.setModifiedDate(new Date());
        return super.updateWebhookConfig(webhookConfig);
    }


    // List and Count methods
    @Override
    public List<WebhookConfig> getWebhookConfigs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getWebhookConfigsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof WebhookConfig)
        {
            WebhookConfig webhookConfig = (WebhookConfig) persistedModel;
            if (webhookConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof WebhookConfig)
        {
            ((WebhookConfig) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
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
    public List<WebhookConfig> getActiveWebhookConfigsByEventType(String eventType, long companyId)
    {
        return super.getActiveWebhookConfigsByEventType(eventType, companyId);
    }
}