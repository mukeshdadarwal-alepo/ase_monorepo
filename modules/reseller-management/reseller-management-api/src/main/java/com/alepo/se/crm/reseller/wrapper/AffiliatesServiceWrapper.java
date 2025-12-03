package com.alepo.se.crm.reseller.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalService;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceWrapper;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriber;
import com.alepo.se.crm.reseller.vo.AffiliateSubscriberDetail;
import com.alepo.se.extension.model.SystemUserExtended;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class AffiliatesServiceWrapper extends AffiliatesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AffiliatesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "Affiliate entity does not belong to the current company";


    public AffiliatesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AffiliatesLocalService affiliatesLocalService)
    {
        setWrappedService(affiliatesLocalService);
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
    public Affiliates addAffiliates(Affiliates affiliates) throws SystemException
    {
        affiliates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAffiliates(affiliates);
    }


    @Override
    public Affiliates createAffiliates(long affiliateIndex)
    {
        Affiliates affiliates = super.createAffiliates(affiliateIndex);
        affiliates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliates;
    }


    @Override
    public Affiliates deleteAffiliates(Affiliates affiliates) throws SystemException, AlepoRollBackException, PortalException
    {
        if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliates(affiliates);
    }


    @Override
    public Affiliates deleteAffiliates(long affiliateIndex) throws PortalException
    {
        Affiliates affiliates = fetchAffiliates(affiliateIndex);
        if (affiliates == null)
        {
            throw new PortalException("Affiliate with ID " + affiliateIndex + " does not exist");
        }
        if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAffiliates(affiliateIndex);
    }


    @Override
    public Affiliates fetchAffiliates(long affiliateIndex)
    {
        Affiliates affiliates = super.fetchAffiliates(affiliateIndex);
        if (affiliates != null && affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch Affiliate belonging to different company");
            return null;
        }
        return affiliates;
    }


    @Override
    public Affiliates getAffiliates(long affiliateIndex) throws PortalException
    {
        Affiliates affiliates = super.getAffiliates(affiliateIndex);
        if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return affiliates;
    }


    @Override
    public Affiliates updateAffiliates(Affiliates affiliates)
    {
        if (affiliates.getCompanyId() == 0)
        {
            affiliates.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAffiliates(affiliates);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public Affiliates updateAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAffiliates(affiliates, subscriber, subscriberDetail);
    }


    @Override
    public Affiliates createAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, AffiliateSubscriberDetail subscriberDetail)
            throws PortalException, SystemException, AlepoRollBackException
    {
        affiliates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.createAffiliates(affiliates, subscriber, subscriberDetail);
    }


    @Override
    public Affiliates fetchByMobileNumber(String mobileNumber)
    {
        Affiliates affiliates = super.fetchByMobileNumber(mobileNumber);
        if (affiliates != null && affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return affiliates;
    }


    // List and Count Methods
    @Override
    public List<Affiliates> getAffiliateses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAffiliatesesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Affiliates)
        {
            Affiliates affiliates = (Affiliates) persistedModel;
            if (affiliates.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof Affiliates)
        {
            ((Affiliates) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}