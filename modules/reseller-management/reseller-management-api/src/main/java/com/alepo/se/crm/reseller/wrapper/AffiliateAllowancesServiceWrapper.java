package com.alepo.se.crm.reseller.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalService;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceWrapper;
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
public class AffiliateAllowancesServiceWrapper extends AffiliateAllowancesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AffiliateAllowancesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AffiliateAllowances entity does not belong to the current company";


    public AffiliateAllowancesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AffiliateAllowancesLocalService affiliateAllowancesLocalService)
    {
        setWrappedService(affiliateAllowancesLocalService);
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


    // Custom Methods from LocalServiceImpl
    @Override
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(long affiliateIndex, long bankTypeIndex)
    {
        try
        {
            AffiliateAllowances allowances = super.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex);
            if (allowances != null && allowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                return null;
            }
            return allowances;
        }
        catch (SystemException e)
        {
            _logger.error("Error fetching affiliate allowances", e);
            return null;
        }
    }


    @Override
    public List<AffiliateAllowances> findByAffiliateIndex(long affiliateIndex)
    {
        try
        {
            return super.findByAffiliateIndex(affiliateIndex);
        }
        catch (SystemException e)
        {
            _logger.error("Error finding affiliate allowances by affiliate index", e);
            return java.util.Collections.emptyList();
        }
    }


    // CRUD Operations
    @Override
    public AffiliateAllowances addAffiliateAllowances(AffiliateAllowances affiliateAllowances) throws SystemException
    {
        affiliateAllowances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAffiliateAllowances(affiliateAllowances);
    }


    @Override
    public AffiliateAllowances createAffiliateAllowances(long bankInstanceIndex)
    {
        AffiliateAllowances affiliateAllowances = super.createAffiliateAllowances(bankInstanceIndex);
        affiliateAllowances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateAllowances;
    }


    @Override
    public AffiliateAllowances fetchAffiliateAllowances(long bankInstanceIndex)
    {
        AffiliateAllowances affiliateAllowances = super.fetchAffiliateAllowances(bankInstanceIndex);
        if (affiliateAllowances != null && affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return affiliateAllowances;
    }


    @Override
    public AffiliateAllowances getAffiliateAllowances(long bankInstanceIndex) throws PortalException
    {
        AffiliateAllowances affiliateAllowances = super.getAffiliateAllowances(bankInstanceIndex);
        if (affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return affiliateAllowances;
    }


    @Override
    public AffiliateAllowances updateAffiliateAllowances(AffiliateAllowances affiliateAllowances)
    {
        if (affiliateAllowances.getCompanyId() == 0)
        {
            affiliateAllowances.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAffiliateAllowances(affiliateAllowances);
    }


    @Override
    public AffiliateAllowances deleteAffiliateAllowances(long bankInstanceIndex) throws PortalException
    {
        AffiliateAllowances affiliateAllowances = fetchAffiliateAllowances(bankInstanceIndex);
        if (affiliateAllowances == null)
        {
            throw new PortalException("AffiliateAllowances with ID " + bankInstanceIndex + " does not exist");
        }
        if (affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateAllowances(bankInstanceIndex);
    }


    @Override
    public AffiliateAllowances deleteAffiliateAllowances(AffiliateAllowances affiliateAllowances)
    {
        if (affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateAllowances(affiliateAllowances);
    }


    // List and Count methods
    @Override
    public List<AffiliateAllowances> getAffiliateAllowanceses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAffiliateAllowancesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AffiliateAllowances)
        {
            AffiliateAllowances affiliateAllowances = (AffiliateAllowances) persistedModel;
            if (affiliateAllowances.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof AffiliateAllowances)
        {
            ((AffiliateAllowances) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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