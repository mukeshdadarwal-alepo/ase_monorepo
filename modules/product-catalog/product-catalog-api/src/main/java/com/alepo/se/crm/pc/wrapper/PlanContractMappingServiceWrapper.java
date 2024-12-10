package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.PlanContractMapping;
import com.alepo.se.crm.pc.service.PlanContractMappingLocalService;
import com.alepo.se.crm.pc.service.PlanContractMappingLocalServiceWrapper;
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
public class PlanContractMappingServiceWrapper extends PlanContractMappingLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PlanContractMappingServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PlanContractMapping entity does not belong to the current company";


    public PlanContractMappingServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PlanContractMappingLocalService planContractMappingLocalService)
    {
        setWrappedService(planContractMappingLocalService);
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
    public PlanContractMapping addPlanContractMapping(PlanContractMapping planContractMapping) throws SystemException
    {
        planContractMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPlanContractMapping(planContractMapping);
    }


    @Override
    public PlanContractMapping createPlanContractMapping(long planContractMappingIndex)
    {
        PlanContractMapping planContractMapping = super.createPlanContractMapping(planContractMappingIndex);
        planContractMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return planContractMapping;
    }


    @Override
    public PlanContractMapping deletePlanContractMapping(long planContractMappingIndex) throws PortalException
    {
        PlanContractMapping planContractMapping = fetchPlanContractMapping(planContractMappingIndex);
        if (planContractMapping == null)
        {
            throw new PortalException("PlanContractMapping with ID " + planContractMappingIndex + " does not exist");
        }
        if (planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlanContractMapping(planContractMappingIndex);
    }


    @Override
    public PlanContractMapping deletePlanContractMapping(PlanContractMapping planContractMapping)
    {
        if (planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePlanContractMapping(planContractMapping);
    }


    @Override
    public PlanContractMapping fetchPlanContractMapping(long planContractMappingIndex)
    {
        PlanContractMapping planContractMapping = super.fetchPlanContractMapping(planContractMappingIndex);
        if (planContractMapping != null && planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return planContractMapping;
    }


    @Override
    public PlanContractMapping getPlanContractMapping(long planContractMappingIndex) throws PortalException
    {
        PlanContractMapping planContractMapping = super.getPlanContractMapping(planContractMappingIndex);
        if (planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return planContractMapping;
    }


    @Override
    public PlanContractMapping updatePlanContractMapping(PlanContractMapping planContractMapping)
    {
        if (planContractMapping.getCompanyId() == 0)
        {
            planContractMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePlanContractMapping(planContractMapping);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public List<PlanContractMapping> findByPlan(long planIndex) throws SystemException
    {
        return super.findByPlan(planIndex);
    }


    @Override
    public List<Contract> getContractsByPlan(long planIndex)
    {
        return super.getContractsByPlan(planIndex);
    }


    @Override
    public PlanContractMapping createContractAssociationWithPlan(long planIndex, Contract contractObj) throws SystemException
    {
        PlanContractMapping mapping = super.createContractAssociationWithPlan(planIndex, contractObj);
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return mapping;
    }


    // List and Count Methods
    @Override
    public List<PlanContractMapping> getPlanContractMappings(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPlanContractMappingsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PlanContractMapping)
        {
            PlanContractMapping planContractMapping = (PlanContractMapping) persistedModel;
            if (planContractMapping.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PlanContractMapping)
        {
            ((PlanContractMapping) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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