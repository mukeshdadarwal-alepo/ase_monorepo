package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningScript;
import com.alepo.se.crm.provisioning.service.ProvisioningScriptLocalService;
import com.alepo.se.crm.provisioning.service.ProvisioningScriptLocalServiceWrapper;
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
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides a wrapper implementation for ProvisioningScript service operations with proper
 * company ID restrictions for multi-tenancy support.
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ProvisioningScriptServiceWrapper extends ProvisioningScriptLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ProvisioningScriptServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningScript entity does not belong to the current company";


    /**
     * Default constructor for ProvisioningScriptServiceWrapper.
     */
    public ProvisioningScriptServiceWrapper()
    {
        super(null);
    }


    /**
     * Sets the local provisioning script service instance.
     *
     * @param provisioningScriptLocalService The ProvisioningScriptLocalService instance
     *            to be used by this wrapper.
     */
    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningScriptLocalService provisioningScriptLocalService)
    {
        setWrappedService(provisioningScriptLocalService);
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
    public ProvisioningScript addProvisioningScript(ProvisioningScript provisioningScript) throws SystemException
    {
        provisioningScript.setCompanyId(CompanyThreadLocal.getCompanyId());
        provisioningScript.setCreateDate(new Date());
        return super.addProvisioningScript(provisioningScript);
    }


    @Override
    @Transactional(enabled = false)
    public ProvisioningScript createProvisioningScript(long scriptIndex)
    {
        ProvisioningScript provisioningScript = super.createProvisioningScript(scriptIndex);
        provisioningScript.setCompanyId(CompanyThreadLocal.getCompanyId());
        provisioningScript.setCreateDate(new Date());
        return provisioningScript;
    }


    @Override
    public ProvisioningScript deleteProvisioningScript(long scriptIndex) throws PortalException
    {
        ProvisioningScript provisioningScript = fetchProvisioningScript(scriptIndex);
        if (provisioningScript == null)
        {
            throw new PortalException("ProvisioningScript with index " + scriptIndex + " does not exist");
        }
        if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningScript(scriptIndex);
    }


    @Override
    public ProvisioningScript deleteProvisioningScript(ProvisioningScript provisioningScript)
    {
        if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningScript(provisioningScript);
    }


    @Override
    public ProvisioningScript fetchProvisioningScript(long scriptIndex)
    {
        ProvisioningScript provisioningScript = super.fetchProvisioningScript(scriptIndex);
        if (provisioningScript != null && provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ProvisioningScript belonging to different company");
            return null;
        }
        return provisioningScript;
    }


    @Override
    public ProvisioningScript getProvisioningScript(long scriptIndex) throws PortalException
    {
        ProvisioningScript provisioningScript = super.getProvisioningScript(scriptIndex);
        if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return provisioningScript;
    }


    @Override
    public ProvisioningScript updateProvisioningScript(ProvisioningScript provisioningScript)
    {
        if (provisioningScript.getCompanyId() == 0)
        {
            provisioningScript.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        provisioningScript.setModifiedDate(new Date());
        return super.updateProvisioningScript(provisioningScript);
    }


    // List and Count methods
    @Override
    public List<ProvisioningScript> getProvisioningScripts(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProvisioningScriptsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningScript)
        {
            ProvisioningScript provisioningScript = (ProvisioningScript) persistedModel;
            if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ProvisioningScript)
        {
            ((ProvisioningScript) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof ProvisioningScript)
        {
            ProvisioningScript provisioningScript = (ProvisioningScript) persistedModel;
            if (provisioningScript.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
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


    // DSL query pass-through
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}