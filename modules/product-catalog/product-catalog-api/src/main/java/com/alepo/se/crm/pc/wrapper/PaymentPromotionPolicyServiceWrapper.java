package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalService;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceWrapper;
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
public class PaymentPromotionPolicyServiceWrapper extends PaymentPromotionPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PaymentPromotionPolicyServiceWrapper.class);


    public PaymentPromotionPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentPromotionPolicyLocalService paymentPromotionPolicyLocalService)
    {
        setWrappedService(paymentPromotionPolicyLocalService);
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


    // Custom Finder Methods with Company ID handling
    @Override
    public PaymentPromotionPolicy getPaymentPromotionPolicyByPaymentMethod(int paymentMethod)
            throws NoSuchPaymentPromotionPolicyException, SystemException
    {
        try
        {
            PaymentPromotionPolicy policy = super.getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
            if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new NoSuchPaymentPromotionPolicyException("Payment promotion policy not found for payment method: " + paymentMethod);
            }
            return policy;
        }
        catch (NoSuchPaymentPromotionPolicyException e)
        {
            _logger.debug("No payment promotion policy found for payment method: " + paymentMethod);
            throw e;
        }
        catch (Exception e)
        {
            _logger.error("Error fetching payment promotion policy for payment method: " + paymentMethod, e);
            throw new SystemException(e);
        }
    }


    @Override
    public boolean isPaymentPromotionPolicyAvailable(int paymentMethod) throws NoSuchPaymentPromotionPolicyException, SystemException
    {
        try
        {
            PaymentPromotionPolicy policy = getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
            return policy != null;
        }
        catch (NoSuchPaymentPromotionPolicyException e)
        {
            return false;
        }
    }


    // CRUD Operations with Company ID handling
    @Override
    public PaymentPromotionPolicy addPaymentPromotionPolicy(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        paymentPromotionPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPaymentPromotionPolicy(paymentPromotionPolicy);
    }


    @Override
    public PaymentPromotionPolicy createPaymentPromotionPolicy(long promotionIndex)
    {
        PaymentPromotionPolicy policy = super.createPaymentPromotionPolicy(promotionIndex);
        policy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return policy;
    }


    @Override
    public PaymentPromotionPolicy fetchPaymentPromotionPolicy(long promotionIndex)
    {
        PaymentPromotionPolicy policy = super.fetchPaymentPromotionPolicy(promotionIndex);
        if (policy != null && policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return policy;
    }


    @Override
    public PaymentPromotionPolicy getPaymentPromotionPolicy(long promotionIndex) throws PortalException
    {
        PaymentPromotionPolicy policy = super.getPaymentPromotionPolicy(promotionIndex);
        if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new NoSuchPaymentPromotionPolicyException("PaymentPromotionPolicy does not exist for current company");
        }
        return policy;
    }


    @Override
    public PaymentPromotionPolicy updatePaymentPromotionPolicy(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        if (paymentPromotionPolicy.getCompanyId() == 0)
        {
            paymentPromotionPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updatePaymentPromotionPolicy(paymentPromotionPolicy);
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
        if (persistedModel instanceof PaymentPromotionPolicy)
        {
            PaymentPromotionPolicy policy = (PaymentPromotionPolicy) persistedModel;
            if (policy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new NoSuchPaymentPromotionPolicyException("PaymentPromotionPolicy does not exist for current company");
            }
        }
        return persistedModel;
    }
}