package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.ConfigurationNodes;
import com.alepo.se.config.management.service.ConfigurationNodesLocalService;
import com.alepo.se.config.management.service.ConfigurationNodesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ConfigurationNodesServiceWrapper extends ConfigurationNodesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ConfigurationNodesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ConfigurationNodes entity does not belong to the current company";


    public ConfigurationNodesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ConfigurationNodesLocalService configurationNodesLocalService)
    {
        setWrappedService(configurationNodesLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public ConfigurationNodes addConfigurationNodes(ConfigurationNodes configurationNodes) throws SystemException
    {
        configurationNodes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addConfigurationNodes(configurationNodes);
    }


    @Override
    @Transactional(enabled = false)
    public ConfigurationNodes createConfigurationNodes(long recId)
    {
        ConfigurationNodes configurationNodes = super.createConfigurationNodes(recId);
        configurationNodes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return configurationNodes;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfigurationNodes deleteConfigurationNodes(long recId) throws PortalException
    {
        ConfigurationNodes configurationNodes = fetchConfigurationNodes(recId);
        if (configurationNodes == null)
        {
            throw new PortalException("ConfigurationNodes with ID " + recId + " does not exist");
        }
        if (configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfigurationNodes(recId);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ConfigurationNodes deleteConfigurationNodes(ConfigurationNodes configurationNodes) throws SystemException
    {
        if (configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteConfigurationNodes(configurationNodes);
    }


    @Override
    public ConfigurationNodes fetchConfigurationNodes(long recId)
    {
        ConfigurationNodes configurationNodes = super.fetchConfigurationNodes(recId);
        if (configurationNodes != null && configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ConfigurationNodes belonging to different company");
            return null;
        }
        return configurationNodes;
    }


    @Override
    public ConfigurationNodes getConfigurationNodes(long recId) throws PortalException
    {
        ConfigurationNodes configurationNodes = super.getConfigurationNodes(recId);
        if (configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return configurationNodes;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ConfigurationNodes updateConfigurationNodes(ConfigurationNodes configurationNodes)
    {
        if (configurationNodes.getCompanyId() == 0)
        {
            configurationNodes.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateConfigurationNodes(configurationNodes);
    }


    // List and Count methods
    @Override
    public List<ConfigurationNodes> getConfigurationNodeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getConfigurationNodesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ConfigurationNodes)
        {
            ConfigurationNodes configurationNodes = (ConfigurationNodes) persistedModel;
            if (configurationNodes.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ConfigurationNodes)
        {
            ((ConfigurationNodes) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}