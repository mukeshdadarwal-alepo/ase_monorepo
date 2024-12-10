package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.PaymentsLocalService;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class PaymentsServiceWrapper extends PaymentsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PaymentsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "Payments entity does not belong to the current company";


    public PaymentsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentsLocalService paymentsLocalService)
    {
        setWrappedService(paymentsLocalService);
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
    public Payments addPayments(Payments payments)
    {
        payments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPayments(payments);
    }


    @Override
    public Payments createPayments(long paymentNumber)
    {
        Payments payments = super.createPayments(paymentNumber);
        payments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return payments;
    }


    @Override
    public Payments deletePayments(long paymentNumber) throws PortalException
    {
        Payments payments = fetchPayments(paymentNumber);
        if (payments == null)
        {
            throw new PortalException("Payments with ID " + paymentNumber + " does not exist");
        }
        if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePayments(paymentNumber);
    }


    @Override
    public Payments deletePayments(Payments payments)
    {
        if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePayments(payments);
    }


    @Override
    public Payments fetchPayments(long paymentNumber)
    {
        Payments payments = super.fetchPayments(paymentNumber);
        if (payments != null && payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return payments;
    }


    @Override
    public Payments getPayments(long paymentNumber) throws PortalException
    {
        Payments payments = super.getPayments(paymentNumber);
        if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return payments;
    }


    @Override
    public Payments updatePayments(Payments payments)
    {
        if (payments.getCompanyId() == 0)
        {
            payments.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePayments(payments);
    }


    // Payment Processing Methods
    @Override
    public Payments postPaymentByInvoice(Payments payment, long invoiceNumber, String loginUserScreenName, String description, String transactionType,
            String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount) throws AlepoRollBackException, SystemException
    {
        payment.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.postPaymentByInvoice(payment, invoiceNumber, loginUserScreenName, description, transactionType, paymentCurrency,
                partialInvoicePayment, partialPaymentAmount);
    }


    @Override
    public Payments postPayment(Payments payment, String loginUserScreenName, String description, String voucherCardId, String transactionType)
            throws AlepoRollBackException, SystemException, PortalException
    {
        payment.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.postPayment(payment, loginUserScreenName, description, voucherCardId, transactionType);
    }


    @Override
    public Payments agingPostPayment(Payments payment, Map<String, Double> allocateedInvoiceAmountMap, String loginUserScreenName, String description,
            String transactionType) throws AlepoRollBackException, SystemException, PortalException
    {
        payment.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.agingPostPayment(payment, allocateedInvoiceAmountMap, loginUserScreenName, description, transactionType);
    }


    @Override
    public Payments getLastPayment(long subscriberIndex)
    {
        DynamicQuery dynamicQuery = DynamicQueryUtil
                .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
                        .add(PropertyFactoryUtil.forName("amount").ne((double) 0)).addOrder(OrderFactoryUtil.desc("createDate")));
        dynamicQuery.setLimit(0, 2);
        try
        {
            List<Payments> payments = dynamicQuery(dynamicQuery);
            if (payments != null && !payments.isEmpty())
            {
                return payments.get(0);
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return PaymentsLocalServiceUtil.createPayments(0);
    }


    @Override
    public void addPayments(double amount, long subscriberIndex, String loginUserScreenName, String description, String transactionType, int method,
            float transactionFee, double UnAllocatedAmount) throws SystemException, AlepoRollBackException
    {
        super.addPayments(amount, subscriberIndex, loginUserScreenName, description, transactionType, method, transactionFee, UnAllocatedAmount);
    }


    @Override
    public List<Payments> getUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return super.getUnallocatedPayments(subscriberIndex);
    }


    @Override
    public List<Payments> getNegativeUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return super.getNegativeUnallocatedPayments(subscriberIndex);
    }


    @Override
    public double settleNegativeUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        return super.settleNegativeUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


    @Override
    public double settlePostiveUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        return super.settlePostiveUnallocatedPayment(subscriberIndex, currentPaymentNumber, amount);
    }


    @Override
    public List<Payments> getReversalPaymentsNumberList(long reversalPaymentNumber)
    {
        return super.getReversalPaymentsNumberList(reversalPaymentNumber);
    }


    // List and Count Methods
    @Override
    public List<Payments> getPaymentses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getPaymentsesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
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
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Payments)
        {
            ((Payments) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof Payments)
        {
            Payments payments = (Payments) persistedModel;
            if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof Payments)
        {
            Payments payments = (Payments) persistedModel;
            if (payments.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}