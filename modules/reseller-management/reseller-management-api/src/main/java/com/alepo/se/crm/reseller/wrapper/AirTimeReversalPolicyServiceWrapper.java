package com.alepo.se.crm.reseller.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.reseller.model.AirTimeReversalPolicy;
import com.alepo.se.crm.reseller.service.AirTimeReversalPolicyLocalService;
import com.alepo.se.crm.reseller.service.AirTimeReversalPolicyLocalServiceWrapper;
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
public class AirTimeReversalPolicyServiceWrapper extends AirTimeReversalPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AirTimeReversalPolicyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AirTimeReversalPolicy entity does not belong to the current company";


    public AirTimeReversalPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AirTimeReversalPolicyLocalService airTimeReversalPolicyLocalService)
    {
        setWrappedService(airTimeReversalPolicyLocalService);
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
    public AirTimeReversalPolicy addAirTimeReversalPolicy(AirTimeReversalPolicy airTimeReversalPolicy) throws SystemException
    {
        airTimeReversalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    @Override
    public AirTimeReversalPolicy createAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
    {
        AirTimeReversalPolicy policy = super.createAirTimeReversalPolicy(airtimeReversalPolicyIndex);
        policy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return policy;
    }


    @Override
    public AirTimeReversalPolicy deleteAirTimeReversalPolicy(long airtimeReversalPolicyIndex) throws PortalException
    {
        AirTimeReversalPolicy policy = fetchAirTimeReversalPolicy(airtimeReversalPolicyIndex);
        if (policy == null)
        {
            throw new PortalException("AirTimeReversalPolicy with index " + airtimeReversalPolicyIndex + " does not exist");
        }
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirTimeReversalPolicy(airtimeReversalPolicyIndex);
    }


    @Override
    public AirTimeReversalPolicy deleteAirTimeReversalPolicy(AirTimeReversalPolicy airTimeReversalPolicy) throws SystemException
    {
        if (airTimeReversalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    @Override
    public AirTimeReversalPolicy fetchAirTimeReversalPolicy(long airtimeReversalPolicyIndex)
    {
        AirTimeReversalPolicy policy = super.fetchAirTimeReversalPolicy(airtimeReversalPolicyIndex);
        if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch AirTimeReversalPolicy belonging to different company");
            return null;
        }
        return policy;
    }


    @Override
    public AirTimeReversalPolicy getAirTimeReversalPolicy(long airtimeReversalPolicyIndex) throws PortalException
    {
        AirTimeReversalPolicy policy = super.getAirTimeReversalPolicy(airtimeReversalPolicyIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return policy;
    }


    @Override
    public AirTimeReversalPolicy updateAirTimeReversalPolicy(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        if (airTimeReversalPolicy.getCompanyId() == 0)
        {
            airTimeReversalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (airTimeReversalPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAirTimeReversalPolicy(airTimeReversalPolicy);
    }


    // List and Count methods
    @Override
    public List<AirTimeReversalPolicy> getAirTimeReversalPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAirTimeReversalPoliciesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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


    // Persisted Model methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AirTimeReversalPolicy)
        {
            ((AirTimeReversalPolicy) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AirTimeReversalPolicy)
        {
            AirTimeReversalPolicy policy = (AirTimeReversalPolicy) persistedModel;
            if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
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