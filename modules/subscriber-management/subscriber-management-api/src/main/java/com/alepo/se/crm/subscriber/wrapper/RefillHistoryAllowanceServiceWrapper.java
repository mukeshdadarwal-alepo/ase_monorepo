package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;
import com.alepo.se.crm.subscriber.service.RefillHistoryAllowanceLocalService;
import com.alepo.se.crm.subscriber.service.RefillHistoryAllowanceLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class RefillHistoryAllowanceServiceWrapper extends RefillHistoryAllowanceLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "RefillHistoryAllowance entity does not belong to the current company";


    public RefillHistoryAllowanceServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RefillHistoryAllowanceLocalService refillHistoryAllowanceLocalService)
    {
        setWrappedService(refillHistoryAllowanceLocalService);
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
    public RefillHistoryAllowance addRefillHistoryAllowance(RefillHistoryAllowance refillHistoryAllowance) throws SystemException
    {
        refillHistoryAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRefillHistoryAllowance(refillHistoryAllowance);
    }


    @Override
    public RefillHistoryAllowance createRefillHistoryAllowance(long refillhistoryallowanceindex)
    {
        RefillHistoryAllowance refillHistoryAllowance = super.createRefillHistoryAllowance(refillhistoryallowanceindex);
        refillHistoryAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        return refillHistoryAllowance;
    }


    @Override
    public RefillHistoryAllowance fetchRefillHistoryAllowance(long refillhistoryallowanceindex)
    {
        RefillHistoryAllowance refillHistoryAllowance = super.fetchRefillHistoryAllowance(refillhistoryallowanceindex);
        if (refillHistoryAllowance != null && refillHistoryAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return refillHistoryAllowance;
    }


    @Override
    public RefillHistoryAllowance getRefillHistoryAllowance(long refillhistoryallowanceindex) throws PortalException
    {
        RefillHistoryAllowance refillHistoryAllowance = super.getRefillHistoryAllowance(refillhistoryallowanceindex);
        if (refillHistoryAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return refillHistoryAllowance;
    }


    @Override
    public RefillHistoryAllowance updateRefillHistoryAllowance(RefillHistoryAllowance refillHistoryAllowance)
    {
        if (refillHistoryAllowance.getCompanyId() == 0)
        {
            refillHistoryAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (refillHistoryAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateRefillHistoryAllowance(refillHistoryAllowance);
    }


    // List and Count Methods
    @Override
    public List<RefillHistoryAllowance> getRefillHistoryAllowances(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRefillHistoryAllowancesCount()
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
        if (persistedModel instanceof RefillHistoryAllowance)
        {
            ((RefillHistoryAllowance) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RefillHistoryAllowance)
        {
            RefillHistoryAllowance refillHistoryAllowance = (RefillHistoryAllowance) persistedModel;
            if (refillHistoryAllowance.getCompanyId() != CompanyThreadLocal.getCompanyId())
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