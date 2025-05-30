package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalService;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class CreditTransferLimitsServiceWrapper extends CreditTransferLimitsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CreditTransferLimitsServiceWrapper.class);


    public CreditTransferLimitsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CreditTransferLimitsLocalService creditTransferLimitsLocalService)
    {
        setWrappedService(creditTransferLimitsLocalService);
    }


    // Dynamic query methods with company ID restrictions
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
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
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


    // Implementation-specific methods with company ID handling
    @Override
    public CreditTransferLimits addCreditTransferLimits(CreditTransferLimits creditTransferLimits) throws SystemException
    {
        // Add company ID before checking for duplicates
        creditTransferLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        // Add company ID restriction to duplicate check query
        DynamicQuery query = dynamicQuery()
                .add(PropertyFactoryUtil.forName("creditTransferPolicyIndex").eq(creditTransferLimits.getCreditTransferPolicyIndex()))
                .add(PropertyFactoryUtil.forName("limitType").eq(creditTransferLimits.getLimitType()))
                .add(PropertyFactoryUtil.forName("bankTypeIndex").eq(creditTransferLimits.getBankTypeIndex()));
        List<CreditTransferLimits> list = dynamicQuery(query, 0, 1);
        if (list != null && !list.isEmpty())
        {
            throw new SystemException("Duplicate credit transfer limit");
        }
        return super.addCreditTransferLimits(creditTransferLimits);
    }


    @Override
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(long creditTransferPolicyIndex) throws PortalException, SystemException
    {
        // Using persistence directly as it already handles company ID
        return super.findByCreditTransferPolicyIndex(creditTransferPolicyIndex);
    }


    @Override
    public CreditTransferLimits findByPolicyLimitypeAndBank(long creditTransferPolicyIndex, int limitType, long bankTypeIndex)
    {
        // Using persistence directly as it already handles company ID
        return super.findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex);
    }


    // Base operations with company ID handling
    @Override
    public CreditTransferLimits createCreditTransferLimits(long creditTransferLimitIndex)
    {
        CreditTransferLimits limits = super.createCreditTransferLimits(creditTransferLimitIndex);
        limits.setCompanyId(CompanyThreadLocal.getCompanyId());
        return limits;
    }


    @Override
    public CreditTransferLimits fetchCreditTransferLimits(long creditTransferLimitIndex)
    {
        CreditTransferLimits limits = super.fetchCreditTransferLimits(creditTransferLimitIndex);
        if (limits != null && limits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return limits;
    }


    @Override
    public CreditTransferLimits getCreditTransferLimits(long creditTransferLimitIndex) throws PortalException
    {
        CreditTransferLimits limits = super.getCreditTransferLimits(creditTransferLimitIndex);
        if (limits.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CreditTransferLimits does not exist for current company");
        }
        return limits;
    }


    @Override
    public List<CreditTransferLimits> getCreditTransferLimitses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCreditTransferLimitsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public CreditTransferLimits updateCreditTransferLimits(CreditTransferLimits creditTransferLimits)
    {
        if (creditTransferLimits.getCompanyId() == 0)
        {
            creditTransferLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCreditTransferLimits(creditTransferLimits);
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CreditTransferLimits)
        {
            CreditTransferLimits limits = (CreditTransferLimits) persistedModel;
            if (limits.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CreditTransferLimits does not exist for current company");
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