package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ManualPromotion;
import com.alepo.se.crm.subscriber.service.ManualPromotionLocalService;
import com.alepo.se.crm.subscriber.service.ManualPromotionLocalServiceWrapper;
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


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ManualPromotionServiceWrapper extends ManualPromotionLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "ManualPromotion entity does not belong to the current company";


    public ManualPromotionServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ManualPromotionLocalService manualPromotionLocalService)
    {
        setWrappedService(manualPromotionLocalService);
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
    public ManualPromotion addManualPromotion(ManualPromotion manualPromotion) throws SystemException
    {
        manualPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addManualPromotion(manualPromotion);
    }


    @Override
    public ManualPromotion createManualPromotion(long manualPromotionIndex)
    {
        ManualPromotion manualPromotion = super.createManualPromotion(manualPromotionIndex);
        manualPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return manualPromotion;
    }


    @Override
    public ManualPromotion deleteManualPromotion(long manualPromotionIndex) throws PortalException
    {
        ManualPromotion manualPromotion = fetchManualPromotion(manualPromotionIndex);
        if (manualPromotion == null)
        {
            throw new PortalException("ManualPromotion with ID " + manualPromotionIndex + " does not exist");
        }
        if (manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteManualPromotion(manualPromotionIndex);
    }


    @Override
    public ManualPromotion deleteManualPromotion(ManualPromotion manualPromotion)
    {
        if (manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteManualPromotion(manualPromotion);
    }


    @Override
    public ManualPromotion fetchManualPromotion(long manualPromotionIndex)
    {
        ManualPromotion manualPromotion = super.fetchManualPromotion(manualPromotionIndex);
        if (manualPromotion != null && manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return manualPromotion;
    }


    @Override
    public ManualPromotion getManualPromotion(long manualPromotionIndex) throws PortalException
    {
        ManualPromotion manualPromotion = super.getManualPromotion(manualPromotionIndex);
        if (manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return manualPromotion;
    }


    @Override
    public ManualPromotion updateManualPromotion(ManualPromotion manualPromotion)
    {
        if (manualPromotion.getCompanyId() == 0)
        {
            manualPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateManualPromotion(manualPromotion);
    }


    // List and Count methods
    @Override
    public List<ManualPromotion> getManualPromotions(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getManualPromotionsCount()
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
        if (persistedModel instanceof ManualPromotion)
        {
            ManualPromotion manualPromotion = (ManualPromotion) persistedModel;
            if (manualPromotion.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ManualPromotion)
        {
            ((ManualPromotion) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}