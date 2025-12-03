package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalService;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceWrapper;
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
public class PaymentPromotionPolicyDetailServiceWrapper extends PaymentPromotionPolicyDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PaymentPromotionPolicyDetailServiceWrapper.class);


    public PaymentPromotionPolicyDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentPromotionPolicyDetailLocalService paymentPromotionPolicyDetailLocalService)
    {
        setWrappedService(paymentPromotionPolicyDetailLocalService);
    }


    // Dynamic Query Methods with Company ID Restrictions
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


    // Finder Methods with Company ID Handling
    @Override
    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        try
        {
            return super.getPaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error fetching payment promotion policy details for promotion index: " + promotionIndex, e);
            throw new SystemException(e);
        }
    }


    @Override
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex, long promotionIndex)
            throws SystemException
    {
        try
        {
            PaymentPromotionPolicyDetail detail = super.getPaymentPromotionPolicyDetailByPromotionIndex(promotionDetailIndex, promotionIndex);
            if (detail != null && detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                return null;
            }
            return detail;
        }
        catch (Exception e)
        {
            _logger.error("Error fetching payment promotion policy detail", e);
            throw new SystemException(e);
        }
    }


    // CRUD Operations with Company ID Handling
    @Override
    public PaymentPromotionPolicyDetail addPaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
            throws SystemException
    {
        paymentPromotionPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    @Override
    public PaymentPromotionPolicyDetail createPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        PaymentPromotionPolicyDetail detail = super.createPaymentPromotionPolicyDetail(promotionDetailIndex);
        detail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return detail;
    }


    @Override
    public PaymentPromotionPolicyDetail fetchPaymentPromotionPolicyDetail(long promotionDetailIndex)
    {
        PaymentPromotionPolicyDetail detail = super.fetchPaymentPromotionPolicyDetail(promotionDetailIndex);
        if (detail != null && detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return detail;
    }


    @Override
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetail(long promotionDetailIndex) throws PortalException
    {
        PaymentPromotionPolicyDetail detail = super.getPaymentPromotionPolicyDetail(promotionDetailIndex);
        if (detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new NoSuchPaymentPromotionPolicyDetailException("PaymentPromotionPolicyDetail does not exist for current company");
        }
        return detail;
    }


    @Override
    public PaymentPromotionPolicyDetail updatePaymentPromotionPolicyDetail(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        if (paymentPromotionPolicyDetail.getCompanyId() == 0)
        {
            paymentPromotionPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    @Override
    public void deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        try
        {
            List<PaymentPromotionPolicyDetail> details = getPaymentPromotionPolicyDetailByPromotionIndex(promotionIndex);
            for (PaymentPromotionPolicyDetail detail : details)
            {
                if (detail.getCompanyId() == CompanyThreadLocal.getCompanyId())
                {
                    deletePaymentPromotionPolicyDetail(detail);
                }
            }
        }
        catch (Exception e)
        {
            _logger.error("Error deleting payment promotion policy details", e);
            throw new SystemException(e);
        }
    }


    // ActionableDynamicQuery Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PaymentPromotionPolicyDetail)
        {
            PaymentPromotionPolicyDetail detail = (PaymentPromotionPolicyDetail) persistedModel;
            if (detail.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new NoSuchPaymentPromotionPolicyDetailException("PaymentPromotionPolicyDetail does not exist for current company");
            }
        }
        return persistedModel;
    }
}