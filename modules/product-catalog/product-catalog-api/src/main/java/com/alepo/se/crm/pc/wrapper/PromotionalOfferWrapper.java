package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.PromotionalOffer;
import com.alepo.se.crm.pc.service.PromotionalOfferLocalService;
import com.alepo.se.crm.pc.service.PromotionalOfferLocalServiceWrapper;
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
public class PromotionalOfferWrapper extends PromotionalOfferLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PromotionalOfferWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PromotionalOffer entity does not belong to the current company";


    public PromotionalOfferWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PromotionalOfferLocalService promotionalOfferLocalService)
    {
        setWrappedService(promotionalOfferLocalService);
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
    public PromotionalOffer addPromotionalOffer(PromotionalOffer promotionalOffer)
    {
        promotionalOffer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPromotionalOffer(promotionalOffer);
    }


    @Override
    public PromotionalOffer createPromotionalOffer(long promotionalOfferIndex)
    {
        PromotionalOffer promotionalOffer = super.createPromotionalOffer(promotionalOfferIndex);
        promotionalOffer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return promotionalOffer;
    }


    @Override
    public PromotionalOffer deletePromotionalOffer(long promotionalOfferIndex) throws PortalException
    {
        PromotionalOffer promotionalOffer = getPromotionalOffer(promotionalOfferIndex);
        if (promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePromotionalOffer(promotionalOfferIndex);
    }


    @Override
    public PromotionalOffer deletePromotionalOffer(PromotionalOffer promotionalOffer)
    {
        if (promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePromotionalOffer(promotionalOffer);
    }


    @Override
    public PromotionalOffer fetchPromotionalOffer(long promotionalOfferIndex)
    {
        PromotionalOffer promotionalOffer = super.fetchPromotionalOffer(promotionalOfferIndex);
        if (promotionalOffer != null && promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return promotionalOffer;
    }


    @Override
    public PromotionalOffer getPromotionalOffer(long promotionalOfferIndex) throws PortalException
    {
        PromotionalOffer promotionalOffer = super.getPromotionalOffer(promotionalOfferIndex);
        if (promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return promotionalOffer;
    }


    @Override
    public PromotionalOffer updatePromotionalOffer(PromotionalOffer promotionalOffer)
    {
        if (promotionalOffer.getCompanyId() == 0)
        {
            promotionalOffer.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePromotionalOffer(promotionalOffer);
    }


    // List and Count Methods
    @Override
    public List<PromotionalOffer> getPromotionalOffers(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPromotionalOffersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PromotionalOffer)
        {
            PromotionalOffer promotionalOffer = (PromotionalOffer) persistedModel;
            if (promotionalOffer.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PromotionalOffer)
        {
            ((PromotionalOffer) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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