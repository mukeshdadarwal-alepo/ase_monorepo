package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.model.impl.BillsImpl;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.BillsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing bills. It extends the base
 * implementation and includes methods for fetching and processing bill-related data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.Bills", service = AopService.class)
public class BillsLocalServiceImpl extends BillsLocalServiceBaseImpl
{

    private static Log _log = LogFactoryUtil.getLog(BillsLocalServiceImpl.class);


    /**
     * Retrieves a specific bill using its bill index and the user index.
     *
     * @param billIndex The index of the bill to retrieve.
     * @param userIndex The index of the user associated with the bill.
     * @return The requested Bills object or null if the bill cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the bill.
     *
     * @AIGeneratedComment.
     */
    public Bills getBills(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        return this.billsPersistence.findByBills(billIndex, userIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of outstanding invoices for a subscriber identified by the user
     * index.
     *
     * @param userIndex The unique identifier for the subscriber.
     * @return A list of outstanding Bills objects for the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the invoices.
     *
     * @AIGeneratedComment.
     */
    public List<Bills> getOutstandingInvociesOfSubscriber(long userIndex) throws PortalException, SystemException
    {
        DynamicQuery checkPaymentAgainstInvoiceQuery = BillsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("paymentNumber").eq(0))
                .add(PropertyFactoryUtil.forName("userIndex").eq(userIndex));
        List<Bills> paymentAgainstInvoiceList = (List) PaymentsLocalServiceUtil.dynamicQuery(checkPaymentAgainstInvoiceQuery);
        return paymentAgainstInvoiceList;
    }


    /**
     * Retrieves the amount due for a bill identified by the bill index.
     *
     * @param billIndex The index of the bill.
     * @param userIndex The index of the user associated with the bill.
     * @return The amount due for the specified bill.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the bill
     *             amount.
     *
     * @AIGeneratedComment.
     */
    public float getBillAmount(Long billIndex, long userIndex) throws PortalException, SystemException
    {
        Bills bill = getBills(billIndex, userIndex);
        return (float) bill.getTotal();
    }


    /**
     * Checks if a payment for the given bill has already been processed to prevent
     * duplicate processing.
     *
     * @param bill The bill to check for processed payment.
     * @param userIndex The index of the user associated with the bill.
     * @throws AlepoRollBackException If the payment has already been processed and an
     *             error needs to be signaled.
     *
     * @AIGeneratedComment.
     */
    public void checkIfPaymentAlreadyProcessed(Bills bill, long userIndex) throws AlepoRollBackException
    {
        try
        {
            DynamicQuery checkPaymentAgainstInvoiceQuery = PaymentsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("paymentInfo2").eq(bill.getBillIndex() + ""))
                    .add(PropertyFactoryUtil.forName("userIndex").eq(userIndex));
            List<Payments> paymentAgainstInvoiceList = (List) PaymentsLocalServiceUtil.dynamicQuery(checkPaymentAgainstInvoiceQuery);
            if (paymentAgainstInvoiceList.size() != 0)
            {
                throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_ALREADY_DONE_AGAINST_INVOICE, bill.getBillIndex() + "",
                        paymentAgainstInvoiceList.get(0).getPaymentNumber() + "");
            }
        }
        catch (SystemException ex)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PRINTMESSAGE, ex, ex.getMessage());
        }
    }


    /**
     * Retrieves the most recent bill for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return The last Bills object generated for the subscriber or null if no bills are
     *         found.
     *
     * @AIGeneratedComment.
     */
    public Bills getLastBill(long subscriberIndex)
    {
        DynamicQuery dynamicQuery = BillsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
        dynamicQuery.addOrder(OrderFactoryUtil.desc("createDate")).setLimit(0, 2);
        List<Bills> bills;
        try
        {
            bills = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (bills != null && bills.size() > 0)
            {
                return bills.get(0);
            }
        }
        catch (SystemException e)
        {
            _log.error(e);
        }
        _log.debug("returning empty payment Object");
        return new BillsImpl();
    }


    /**
     * Fetches all bills associated with a specific subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of Bills objects for the specified subscriber index.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system error while retrieving the bills.
     *
     * @AIGeneratedComment.
     */
    public List<Bills> fetchBillsBySubscriberIndex(long subscriberIndex) throws PortalException, SystemException
    {
        return billsPersistence.findByBillsBySubscriberIndex(subscriberIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of unpaid bills for a given subscriber index.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @return A list of Bills objects representing unpaid bills for the subscriber.
     * @throws SystemException If there is a system error while retrieving the bills.
     *
     * @AIGeneratedComment.
     */
    public List<Bills> getUnPaidBills(long subscriberIndex) throws SystemException
    {
        return billsPersistence.findByUnPaidAmount(subscriberIndex, 0d, 1, CompanyThreadLocal.getCompanyId());
    }
}
