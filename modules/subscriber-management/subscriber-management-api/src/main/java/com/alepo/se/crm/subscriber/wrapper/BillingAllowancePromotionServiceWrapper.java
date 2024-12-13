package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;
import com.alepo.se.crm.subscriber.service.BillingAllowancePromotionLocalService;
import com.alepo.se.crm.subscriber.service.BillingAllowancePromotionLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Provides a wrapper for {@link BillingAllowancePromotionLocalService} that handles
 * company-specific data access and dynamic queries.
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class BillingAllowancePromotionServiceWrapper extends BillingAllowancePromotionLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "BillingAllowancePromotion entity does not belong to the current company";


    public BillingAllowancePromotionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillingAllowancePromotionLocalService billingAllowancePromotionLocalService)
    {
        setWrappedService(billingAllowancePromotionLocalService);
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
    public BillingAllowancePromotion addBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion) throws SystemException
    {
        billingAllowancePromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillingAllowancePromotion(billingAllowancePromotion);
    }


    @Override
    public BillingAllowancePromotion createBillingAllowancePromotion(long promotionIndex)
    {
        BillingAllowancePromotion promotion = super.createBillingAllowancePromotion(promotionIndex);
        promotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return promotion;
    }


    @Override
    public BillingAllowancePromotion deleteBillingAllowancePromotion(long promotionIndex) throws PortalException
    {
        BillingAllowancePromotion promotion = super.getBillingAllowancePromotion(promotionIndex);
        if (promotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillingAllowancePromotion(promotionIndex);
    }


    @Override
    public BillingAllowancePromotion deleteBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion)
    {
        if (billingAllowancePromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillingAllowancePromotion(billingAllowancePromotion);
    }


    @Override
    public BillingAllowancePromotion fetchBillingAllowancePromotion(long promotionIndex)
    {
        BillingAllowancePromotion promotion = super.fetchBillingAllowancePromotion(promotionIndex);
        if (promotion != null && promotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return promotion;
    }


    @Override
    public BillingAllowancePromotion getBillingAllowancePromotion(long promotionIndex) throws PortalException
    {
        BillingAllowancePromotion promotion = super.getBillingAllowancePromotion(promotionIndex);
        if (promotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return promotion;
    }


    @Override
    public BillingAllowancePromotion updateBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion)
    {
        if (billingAllowancePromotion.getCompanyId() == 0)
        {
            billingAllowancePromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (billingAllowancePromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillingAllowancePromotion(billingAllowancePromotion);
    }


    // Custom method from LocalServiceImpl
    @Override
    public BillingAllowancePromotion updateBillingAllowancePromotion(long statusCode, BillingAllowancePromotion billingAllowancePromotion)
            throws SystemException
    {
        if (billingAllowancePromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillingAllowancePromotion(statusCode, billingAllowancePromotion);
    }


    // List and Count methods
    @Override
    public List<BillingAllowancePromotion> getBillingAllowancePromotions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getBillingAllowancePromotionsCount()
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillingAllowancePromotion)
        {
            BillingAllowancePromotion promotion = (BillingAllowancePromotion) persistedModel;
            if (promotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof BillingAllowancePromotion)
        {
            ((BillingAllowancePromotion) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}