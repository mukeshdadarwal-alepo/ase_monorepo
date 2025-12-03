package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.PaymentAllocation;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalService;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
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
public class PaymentAllocationServiceWrapper extends PaymentAllocationLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PaymentAllocationServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PaymentAllocation entity does not belong to the current company";


    public PaymentAllocationServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PaymentAllocationLocalService paymentAllocationLocalService)
    {
        setWrappedService(paymentAllocationLocalService);
    }


    // Payment Allocation Business Methods
    @Override
    public double getAdvancePayment(Long subscriberIndex)
    {
        return super.getAdvancePayment(subscriberIndex);
    }


    @Override
    public PaymentAllocation addAgingPaymentAllocation(Payments payment, Bills bill, double amountToAllocate) throws SystemException
    {
        PaymentAllocation allocation = super.addAgingPaymentAllocation(payment, bill, amountToAllocate);
        allocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return allocation;
    }


    @Override
    public List<PaymentAllocation> addPaymentAllocationByNoOfRentals(Payments payment, int noOfRentals, JSONObject json)
            throws SystemException, NumberFormatException, PortalException
    {
        List<PaymentAllocation> allocations = super.addPaymentAllocationByNoOfRentals(payment, noOfRentals, json);
        if (allocations != null)
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            for (PaymentAllocation allocation : allocations)
            {
                allocation.setCompanyId(companyId);
            }
        }
        return allocations;
    }


    @Override
    public PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount, long debitPaymentIndex)
            throws SystemException
    {
        PaymentAllocation allocation = super.addForDebitedPaymentAllocation(userIndex, paymentNumber, allocatedAmount, debitPaymentIndex);
        allocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return allocation;
    }


    @Override
    public List<PaymentAllocation> getAllocatedPaymentsDetails(long paymentNumber)
    {
        return super.getAllocatedPaymentsDetails(paymentNumber);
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
    public PaymentAllocation addPaymentAllocation(PaymentAllocation paymentAllocation)
    {
        paymentAllocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPaymentAllocation(paymentAllocation);
    }


    @Override
    public PaymentAllocation createPaymentAllocation(long paymentAllocationIndex)
    {
        PaymentAllocation paymentAllocation = super.createPaymentAllocation(paymentAllocationIndex);
        paymentAllocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentAllocation;
    }


    @Override
    public PaymentAllocation deletePaymentAllocation(long paymentAllocationIndex) throws PortalException
    {
        PaymentAllocation paymentAllocation = fetchPaymentAllocation(paymentAllocationIndex);
        if (paymentAllocation == null)
        {
            throw new PortalException("PaymentAllocation with ID " + paymentAllocationIndex + " does not exist");
        }
        if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePaymentAllocation(paymentAllocationIndex);
    }


    @Override
    public PaymentAllocation deletePaymentAllocation(PaymentAllocation paymentAllocation)
    {
        if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePaymentAllocation(paymentAllocation);
    }


    @Override
    public PaymentAllocation fetchPaymentAllocation(long paymentAllocationIndex)
    {
        PaymentAllocation paymentAllocation = super.fetchPaymentAllocation(paymentAllocationIndex);
        if (paymentAllocation != null && paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return paymentAllocation;
    }


    @Override
    public PaymentAllocation getPaymentAllocation(long paymentAllocationIndex) throws PortalException
    {
        PaymentAllocation paymentAllocation = super.getPaymentAllocation(paymentAllocationIndex);
        if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return paymentAllocation;
    }


    @Override
    public PaymentAllocation updatePaymentAllocation(PaymentAllocation paymentAllocation)
    {
        if (paymentAllocation.getCompanyId() == 0)
        {
            paymentAllocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePaymentAllocation(paymentAllocation);
    }


    // List and Count Methods
    @Override
    public List<PaymentAllocation> getPaymentAllocations(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getPaymentAllocationsCount()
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
        if (persistedModel instanceof PaymentAllocation)
        {
            ((PaymentAllocation) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PaymentAllocation)
        {
            PaymentAllocation paymentAllocation = (PaymentAllocation) persistedModel;
            if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof PaymentAllocation)
        {
            PaymentAllocation paymentAllocation = (PaymentAllocation) persistedModel;
            if (paymentAllocation.getCompanyId() != CompanyThreadLocal.getCompanyId())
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