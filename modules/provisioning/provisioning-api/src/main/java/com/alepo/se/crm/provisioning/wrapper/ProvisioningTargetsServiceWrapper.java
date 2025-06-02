package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalService;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceWrapper;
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
public class ProvisioningTargetsServiceWrapper extends ProvisioningTargetsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ProvisioningTargetsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningTargets entity does not belong to the current company";


    public ProvisioningTargetsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningTargetsLocalService provisioningTargetsLocalService)
    {
        setWrappedService(provisioningTargetsLocalService);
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
    public ProvisioningTargets addProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        provisioningTargets.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addProvisioningTargets(provisioningTargets);
    }


    @Override
    public ProvisioningTargets createProvisioningTargets(long provisioningTargetIndex)
    {
        ProvisioningTargets provisioningTargets = super.createProvisioningTargets(provisioningTargetIndex);
        provisioningTargets.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningTargets;
    }


    @Override
    public ProvisioningTargets deleteProvisioningTargets(long provisioningTargetIndex) throws PortalException
    {
        ProvisioningTargets provisioningTargets = fetchProvisioningTargets(provisioningTargetIndex);
        if (provisioningTargets == null)
        {
            throw new PortalException("ProvisioningTargets with index " + provisioningTargetIndex + " does not exist");
        }
        if (provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTargets(provisioningTargetIndex);
    }


    @Override
    public ProvisioningTargets deleteProvisioningTargets(ProvisioningTargets provisioningTargets) throws SystemException
    {
        if (provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningTargets(provisioningTargets);
    }


    @Override
    public ProvisioningTargets fetchProvisioningTargets(long provisioningTargetIndex)
    {
        ProvisioningTargets provisioningTargets = super.fetchProvisioningTargets(provisioningTargetIndex);
        if (provisioningTargets != null && provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ProvisioningTargets belonging to different company");
            return null;
        }
        return provisioningTargets;
    }


    @Override
    public ProvisioningTargets getProvisioningTargets(long provisioningTargetIndex) throws PortalException
    {
        ProvisioningTargets provisioningTargets = super.getProvisioningTargets(provisioningTargetIndex);
        if (provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return provisioningTargets;
    }


    @Override
    public ProvisioningTargets updateProvisioningTargets(ProvisioningTargets provisioningTargets) throws AlepoRollBackException, SystemException
    {
        if (provisioningTargets.getCompanyId() == 0)
        {
            provisioningTargets.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProvisioningTargets(provisioningTargets);
    }


    // List and Count Methods
    @Override
    public List<ProvisioningTargets> getProvisioningTargetses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProvisioningTargetsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query Methods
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


    // Persisted Model Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningTargets)
        {
            ((ProvisioningTargets) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningTargets)
        {
            ProvisioningTargets provisioningTargets = (ProvisioningTargets) persistedModel;
            if (provisioningTargets.getCompanyId() != CompanyThreadLocal.getCompanyId())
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