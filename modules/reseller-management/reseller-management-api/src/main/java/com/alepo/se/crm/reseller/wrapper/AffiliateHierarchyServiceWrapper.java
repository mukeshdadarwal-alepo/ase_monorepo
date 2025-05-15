package com.alepo.se.crm.reseller.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalService;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceWrapper;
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
public class AffiliateHierarchyServiceWrapper extends AffiliateHierarchyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AffiliateHierarchyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AffiliateHierarchy does not belong to the current company";


    public AffiliateHierarchyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AffiliateHierarchyLocalService affiliateHierarchyLocalService)
    {
        setWrappedService(affiliateHierarchyLocalService);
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


    // CRUD Operations with Company ID Handling
    @Override
    public AffiliateHierarchy addAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        affiliateHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAffiliateHierarchy(affiliateHierarchy);
    }


    @Override
    public AffiliateHierarchy createAffiliateHierarchy(long affiliateIndex)
    {
        AffiliateHierarchy affiliateHierarchy = super.createAffiliateHierarchy(affiliateIndex);
        affiliateHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateHierarchy;
    }


    @Override
    public AffiliateHierarchy deleteAffiliateHierarchy(long affiliateIndex) throws PortalException
    {
        AffiliateHierarchy affiliateHierarchy = fetchAffiliateHierarchy(affiliateIndex);
        if (affiliateHierarchy == null)
        {
            throw new PortalException("AffiliateHierarchy with index " + affiliateIndex + " does not exist");
        }
        if (affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateHierarchy(affiliateIndex);
    }


    @Override
    public AffiliateHierarchy deleteAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy) throws AlepoRollBackException
    {
        if (affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new AlepoRollBackException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliateHierarchy(affiliateHierarchy);
    }


    @Override
    public AffiliateHierarchy fetchAffiliateHierarchy(long affiliateIndex)
    {
        AffiliateHierarchy affiliateHierarchy = super.fetchAffiliateHierarchy(affiliateIndex);
        if (affiliateHierarchy != null && affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch AffiliateHierarchy belonging to different company");
            return null;
        }
        return affiliateHierarchy;
    }


    @Override
    public AffiliateHierarchy getAffiliateHierarchy(long affiliateIndex) throws PortalException
    {
        AffiliateHierarchy affiliateHierarchy = super.getAffiliateHierarchy(affiliateIndex);
        if (affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return affiliateHierarchy;
    }


    @Override
    public AffiliateHierarchy updateAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy)
    {
        if (affiliateHierarchy.getCompanyId() == 0)
        {
            affiliateHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAffiliateHierarchy(affiliateHierarchy);
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof AffiliateHierarchy)
        {
            AffiliateHierarchy affiliateHierarchy = (AffiliateHierarchy) persistedModel;
            if (affiliateHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof AffiliateHierarchy)
        {
            ((AffiliateHierarchy) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // List and Count Methods
    @Override
    public List<AffiliateHierarchy> getAffiliateHierarchies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAffiliateHierarchiesCount()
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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}