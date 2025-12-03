package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceWrapper;
import com.alepo.se.administrator.service.persistence.SystemConfigurationsPK;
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

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SystemConfigurationsServiceWrapper extends SystemConfigurationsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SystemConfigurationsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SystemConfigurations entity does not belong to the current company";


    public SystemConfigurationsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        setWrappedService(systemConfigurationsLocalService);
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


    // Custom Implementation Methods
    @Override
    public Map<String, String> getConfiguration(String subSystemId, String configGroup) throws SystemException
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.getConfiguration(subSystemId, configGroup);
    }


    @Override
    public Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input) throws SystemException
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.getConfiguration(subSystemId, configGroup, tags_input);
    }


    @Override
    public String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey) throws SystemException
    {
        // No need to modify as it uses getConfiguration which already handles company ID
        return super.getSystemConfigurationValue(subSystemId, configGroup, configKey);
    }


    // CRUD Operations
    @Override
    public SystemConfigurations addSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        systemConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSystemConfigurations(systemConfigurations);
    }


    @Override
    public SystemConfigurations createSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK)
    {
        SystemConfigurations systemConfigurations = super.createSystemConfigurations(systemConfigurationsPK);
        systemConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return systemConfigurations;
    }


    @Override
    public SystemConfigurations deleteSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK) throws PortalException
    {
        SystemConfigurations systemConfigurations = fetchSystemConfigurations(systemConfigurationsPK);
        if (systemConfigurations == null)
        {
            throw new PortalException("SystemConfigurations not found with ID: " + systemConfigurationsPK);
        }
        if (systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSystemConfigurations(systemConfigurationsPK);
    }


    @Override
    public SystemConfigurations deleteSystemConfigurations(SystemConfigurations systemConfigurations)
    {
        if (systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSystemConfigurations(systemConfigurations);
    }


    @Override
    public SystemConfigurations fetchSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK)
    {
        SystemConfigurations systemConfigurations = super.fetchSystemConfigurations(systemConfigurationsPK);
        if (systemConfigurations != null && systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SystemConfigurations belonging to different company");
            return null;
        }
        return systemConfigurations;
    }


    @Override
    public SystemConfigurations getSystemConfigurations(SystemConfigurationsPK systemConfigurationsPK) throws PortalException
    {
        SystemConfigurations systemConfigurations = super.getSystemConfigurations(systemConfigurationsPK);
        if (systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return systemConfigurations;
    }


    @Override
    public SystemConfigurations updateSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        if (systemConfigurations.getCompanyId() == 0)
        {
            systemConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSystemConfigurations(systemConfigurations);
    }


    // List and Count methods
    @Override
    public List<SystemConfigurations> getSystemConfigurationses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSystemConfigurationsesCount()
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
        if (persistedModel instanceof SystemConfigurations)
        {
            SystemConfigurations systemConfigurations = (SystemConfigurations) persistedModel;
            if (systemConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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