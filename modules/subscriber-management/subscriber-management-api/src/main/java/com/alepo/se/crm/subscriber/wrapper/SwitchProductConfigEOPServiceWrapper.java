package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalService;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceWrapper;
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
import java.util.Date;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SwitchProductConfigEOPServiceWrapper extends SwitchProductConfigEOPLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SwitchProductConfigEOPServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SwitchProductConfigEOP entity does not belong to the current company";


    public SwitchProductConfigEOPServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SwitchProductConfigEOPLocalService switchProductConfigEOPLocalService)
    {
        setWrappedService(switchProductConfigEOPLocalService);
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
    public SwitchProductConfigEOP addSwitchProductConfigEOP(SwitchProductConfigEOP switchProductConfigEOP) throws SystemException
    {
        switchProductConfigEOP.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSwitchProductConfigEOP(switchProductConfigEOP);
    }


    @Override
    public SwitchProductConfigEOP createSwitchProductConfigEOP(long planChangeRequestIndex)
    {
        SwitchProductConfigEOP switchProductConfigEOP = super.createSwitchProductConfigEOP(planChangeRequestIndex);
        switchProductConfigEOP.setCompanyId(CompanyThreadLocal.getCompanyId());
        return switchProductConfigEOP;
    }


    @Override
    public SwitchProductConfigEOP deleteSwitchProductConfigEOP(long planChangeRequestIndex) throws PortalException
    {
        SwitchProductConfigEOP switchProductConfigEOP = fetchSwitchProductConfigEOP(planChangeRequestIndex);
        if (switchProductConfigEOP == null)
        {
            throw new PortalException("SwitchProductConfigEOP with index " + planChangeRequestIndex + " does not exist");
        }
        if (switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSwitchProductConfigEOP(planChangeRequestIndex);
    }


    @Override
    public SwitchProductConfigEOP deleteSwitchProductConfigEOP(SwitchProductConfigEOP switchProductConfigEOP) throws SystemException
    {
        if (switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSwitchProductConfigEOP(switchProductConfigEOP);
    }


    @Override
    public SwitchProductConfigEOP fetchSwitchProductConfigEOP(long planChangeRequestIndex)
    {
        SwitchProductConfigEOP switchProductConfigEOP = super.fetchSwitchProductConfigEOP(planChangeRequestIndex);
        if (switchProductConfigEOP != null && switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SwitchProductConfigEOP belonging to different company");
            return null;
        }
        return switchProductConfigEOP;
    }


    @Override
    public SwitchProductConfigEOP getSwitchProductConfigEOP(long planChangeRequestIndex) throws PortalException
    {
        SwitchProductConfigEOP switchProductConfigEOP = super.getSwitchProductConfigEOP(planChangeRequestIndex);
        if (switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return switchProductConfigEOP;
    }


    @Override
    public SwitchProductConfigEOP updateSwitchProductConfigEOP(SwitchProductConfigEOP switchProductConfigEOP)
    {
        if (switchProductConfigEOP.getCompanyId() == 0)
        {
            switchProductConfigEOP.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSwitchProductConfigEOP(switchProductConfigEOP);
    }


    // List and Count methods
    @Override
    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSwitchProductConfigEOPsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SwitchProductConfigEOP)
        {
            SwitchProductConfigEOP switchProductConfigEOP = (SwitchProductConfigEOP) persistedModel;
            if (switchProductConfigEOP.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SwitchProductConfigEOP)
        {
            ((SwitchProductConfigEOP) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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


    // Custom methods from original implementation
    @Override
    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndex(long userIndex) throws SystemException
    {
        return super.getSwitchProductConfigEOPsByUserIndex(userIndex);
    }


    @Override
    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByEffectiveDate(Date effectiveDate) throws SystemException
    {
        return super.getSwitchProductConfigEOPsByEffectiveDate(effectiveDate);
    }


    @Override
    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByPlanIndex(long planIndex) throws SystemException
    {
        return super.getSwitchProductConfigEOPsByPlanIndex(planIndex);
    }


    @Override
    public List<SwitchProductConfigEOP> getSwitchProductConfigEOPsByUserIndexAndOperationType(long userIndex, String operationType)
            throws SystemException
    {
        return super.getSwitchProductConfigEOPsByUserIndexAndOperationType(userIndex, operationType);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}