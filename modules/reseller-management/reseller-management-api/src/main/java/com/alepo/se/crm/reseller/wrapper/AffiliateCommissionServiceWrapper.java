package com.alepo.se.crm.reseller.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.reseller.model.AffiliateCommission;
import com.alepo.se.crm.reseller.service.AffiliateCommissionLocalService;
import com.alepo.se.crm.reseller.service.AffiliateCommissionLocalServiceWrapper;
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
public class AffiliateCommissionServiceWrapper extends AffiliateCommissionLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AffiliateCommissionServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AffiliateCommission entity does not belong to the current company";


    public AffiliateCommissionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AffiliateCommissionLocalService affiliateCommissionLocalService)
    {
        setWrappedService(affiliateCommissionLocalService);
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
    public AffiliateCommission addAffiliateCommission(AffiliateCommission affiliateCommission) throws SystemException
    {
        affiliateCommission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAffiliateCommission(affiliateCommission);
    }


    @Override
    public AffiliateCommission createAffiliateCommission(long affiliateCommissionIndex)
    {
        AffiliateCommission affiliateCommission = super.createAffiliateCommission(affiliateCommissionIndex);
        affiliateCommission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateCommission;
    }


    @Override
    public AffiliateCommission deleteAffiliateCommission(long affiliateCommissionIndex) throws PortalException
    {
        AffiliateCommission affiliateCommission = fetchAffiliateCommission(affiliateCommissionIndex);
        if (affiliateCommission == null)
        {
            throw new PortalException("AffiliateCommission with index " + affiliateCommissionIndex + " does not exist");
        }
        if (affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateCommission(affiliateCommissionIndex);
    }


    @Override
    public AffiliateCommission deleteAffiliateCommission(AffiliateCommission affiliateCommission) throws SystemException
    {
        if (affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateCommission(affiliateCommission);
    }


    @Override
    public AffiliateCommission fetchAffiliateCommission(long affiliateCommissionIndex)
    {
        AffiliateCommission affiliateCommission = super.fetchAffiliateCommission(affiliateCommissionIndex);
        if (affiliateCommission != null && affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch AffiliateCommission belonging to different company");
            return null;
        }
        return affiliateCommission;
    }


    @Override
    public AffiliateCommission getAffiliateCommission(long affiliateCommissionIndex) throws PortalException
    {
        AffiliateCommission affiliateCommission = super.getAffiliateCommission(affiliateCommissionIndex);
        if (affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return affiliateCommission;
    }


    @Override
    public AffiliateCommission updateAffiliateCommission(AffiliateCommission affiliateCommission)
    {
        if (affiliateCommission.getCompanyId() == 0)
        {
            affiliateCommission.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAffiliateCommission(affiliateCommission);
    }


    // List and Count methods
    @Override
    public List<AffiliateCommission> getAffiliateCommissions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAffiliateCommissionsCount()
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
        if (persistedModel instanceof AffiliateCommission)
        {
            AffiliateCommission affiliateCommission = (AffiliateCommission) persistedModel;
            if (affiliateCommission.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof AffiliateCommission)
        {
            ((AffiliateCommission) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}