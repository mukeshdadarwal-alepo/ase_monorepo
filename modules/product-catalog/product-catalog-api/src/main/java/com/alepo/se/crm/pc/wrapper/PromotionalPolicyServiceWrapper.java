package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.PromotionalPolicy;
import com.alepo.se.crm.pc.service.PromotionalPolicyLocalService;
import com.alepo.se.crm.pc.service.PromotionalPolicyLocalServiceWrapper;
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
public class PromotionalPolicyServiceWrapper extends PromotionalPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PromotionalPolicyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PromotionalPolicy entity does not belong to the current company";


    public PromotionalPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PromotionalPolicyLocalService promotionalPolicyLocalService)
    {
        setWrappedService(promotionalPolicyLocalService);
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
    public PromotionalPolicy addPromotionalPolicy(PromotionalPolicy promotionalPolicy) throws SystemException
    {
        promotionalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPromotionalPolicy(promotionalPolicy);
    }


    @Override
    public PromotionalPolicy createPromotionalPolicy(long promotionalPolicyIndex)
    {
        PromotionalPolicy promotionalPolicy = super.createPromotionalPolicy(promotionalPolicyIndex);
        promotionalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return promotionalPolicy;
    }


    @Override
    public PromotionalPolicy deletePromotionalPolicy(long promotionalPolicyIndex) throws PortalException
    {
        PromotionalPolicy promotionalPolicy = fetchPromotionalPolicy(promotionalPolicyIndex);
        if (promotionalPolicy == null)
        {
            throw new PortalException("PromotionalPolicy with ID " + promotionalPolicyIndex + " does not exist");
        }
        if (promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePromotionalPolicy(promotionalPolicyIndex);
    }


    @Override
    public PromotionalPolicy deletePromotionalPolicy(PromotionalPolicy promotionalPolicy)
    {
        if (promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePromotionalPolicy(promotionalPolicy);
    }


    @Override
    public PromotionalPolicy fetchPromotionalPolicy(long promotionalPolicyIndex)
    {
        PromotionalPolicy promotionalPolicy = super.fetchPromotionalPolicy(promotionalPolicyIndex);
        if (promotionalPolicy != null && promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PromotionalPolicy belonging to different company");
            return null;
        }
        return promotionalPolicy;
    }


    @Override
    public PromotionalPolicy getPromotionalPolicy(long promotionalPolicyIndex) throws PortalException
    {
        PromotionalPolicy promotionalPolicy = super.getPromotionalPolicy(promotionalPolicyIndex);
        if (promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return promotionalPolicy;
    }


    @Override
    public PromotionalPolicy updatePromotionalPolicy(PromotionalPolicy promotionalPolicy)
    {
        if (promotionalPolicy.getCompanyId() == 0)
        {
            promotionalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePromotionalPolicy(promotionalPolicy);
    }


    // List and Count methods
    @Override
    public List<PromotionalPolicy> getPromotionalPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPromotionalPoliciesCount()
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
        if (persistedModel instanceof PromotionalPolicy)
        {
            PromotionalPolicy promotionalPolicy = (PromotionalPolicy) persistedModel;
            if (promotionalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PromotionalPolicy)
        {
            ((PromotionalPolicy) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}