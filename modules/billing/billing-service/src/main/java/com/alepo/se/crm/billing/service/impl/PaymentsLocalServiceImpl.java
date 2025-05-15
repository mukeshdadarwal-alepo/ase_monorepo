package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.constants.BillingErrorKeys;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.model.impl.PaymentsImpl;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.PaymentsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PaymentsLocalServiceImpl class extends the PaymentsLocalServiceBaseImpl to provide
 * concrete implementation of the payment service's local operations.
 *
 * It is responsible for managing payment transactions, updating payment statuses, and
 * interacting with the underlying payment infrastructure. This class serves as a bridge
 * between the application's business logic and the data layer, ensuring that payment
 * information is processed and stored correctly.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.Payments", service = AopService.class)
public class PaymentsLocalServiceImpl extends PaymentsLocalServiceBaseImpl
{

    private static Log _log = LogFactoryUtil.getLog(PaymentsLocalServiceImpl.class);
    private String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", StringPool.BLANK);


    /**
     * Posts a payment against a specific invoice. This method allows for full or partial
     * payment of an invoice and handles currency conversion if necessary.
     *
     * @param payment The payment to be posted.
     * @param invoiceNumber The invoice number to which the payment is to be applied.
     * @param loginUserScreenName The screen name of the user logged in and posting the
     *            payment.
     * @param description A description of the payment.
     * @param transactionType The type of transaction being posted.
     * @param paymentCurrency The currency of the payment.
     * @param partialInvoicePayment A flag indicating if the payment is a partial payment
     *            of the invoice.
     * @param partialPaymentAmount The amount to be paid if it is a partial payment.
     * @return The Payments object representing the posted payment.
     * @throws AlepoRollBackException if there is a transaction failure necessitating a
     *             rollback.
     * @throws SystemException if there is an error during payment processing.
     *
     * @AIGeneratedComment.
     */
    public Payments postPaymentByInvoice(Payments payment, long invoiceNumber, String loginUserScreenName, String description, String transactionType,
            String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount) throws AlepoRollBackException, SystemException
    {
        try
        {
            Bills bill = BillsLocalServiceUtil.getBills(invoiceNumber, payment.getUserIndex());
            JSONObject convertCurrency = null;
            if (partialInvoicePayment)
            {
                convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(partialPaymentAmount, paymentCurrency);
            }
            else
            {
                BillsLocalServiceUtil.checkIfPaymentAlreadyProcessed(bill, payment.getUserIndex());
                convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrencyForBill(payment.getUserIndex(), invoiceNumber,
                        paymentCurrency);
                payment.setPaymentInfo2(String.valueOf(invoiceNumber));
            }
            float exchangeRate = Float.valueOf(convertCurrency.getString("exchangeRate"));
            payment.setAmount(Double.valueOf(convertCurrency.getString("totalForeignCurrencyCharge")));
            payment.setPaymentCurrencyRate(exchangeRate);
            payment.setPaymentCurrency(paymentCurrency);
            payment = postPayment(payment, loginUserScreenName, description, null, transactionType);
            // code added to store payment number in Bills table.
            bill.setPaymentNumber((int) payment.getPaymentNumber());
            bill.setUnpaidAmount(partialInvoicePayment ? bill.getUnpaidAmount() - partialPaymentAmount : 0);
            BillsLocalServiceUtil.updateBills(bill);
        }
        catch (AlepoRollBackException aex)
        {
            throw aex;
        }
        catch (PortalException e)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_INVALID_INVOICE_NO, String.valueOf(invoiceNumber),
                    String.valueOf(payment.getUserIndex()));
        }
        catch (SystemException e)
        {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_INVALID_INVOICE_NO, String.valueOf(invoiceNumber),
                    String.valueOf(payment.getUserIndex()));
        }
        return payment;
    }


    /**
     * Posts a payment to the system. This method handles the recording of a payment
     * transaction, potentially using a voucher card as the payment method.
     *
     * @param payment The payment to be posted.
     * @param loginUserScreenName The screen name of the user logged in and posting the
     *            payment.
     * @param description A description of the payment.
     * @param voucherCardId The ID of the voucher card used, if applicable.
     * @param transactionType The type of transaction being posted.
     * @return The Payments object representing the posted payment.
     *
     * @AIGeneratedComment.
     */
    public Payments postPayment(Payments payment, String loginUserScreenName, String description, String voucherCardId, String transactionType)
            throws AlepoRollBackException, SystemException, PortalException
    {
        // change reverted to disallow post payment in case of open outstanding invocies.
        payment.setRemark(description);
        payment.setCreateDate(new Date());
        double amount = payment.getAmount();
        if (transactionType.equalsIgnoreCase("Debit"))
        {
            amount = -amount;
            payment.setAmount(amount);
        }
        if (voucherCardId != null)
        {
            payment.setPrepayCardId(voucherCardId);
        }
        payment.setPaymentReceiver(loginUserScreenName);
        super.addPayments(payment);
        return getPayment();
    }


    /**
     * Processes an aging post-payment by allocating the payment to the appropriate
     * invoices based on the provided allocation map. It updates the payment and invoice
     * records accordingly.
     *
     * @param payment The payment to be processed.
     * @param allocateedInvoiceAmountMap A map indicating how the payment should be
     *            allocated to invoices.
     * @param loginUserScreenName The screen name of the user logged in and processing the
     *            payment.
     * @param description A description of the transaction.
     * @param transactionType The type of transaction being processed.
     * @return The updated Payments object after allocation.
     * @throws AlepoRollBackException if there is a transaction failure necessitating a
     *             rollback.
     * @throws SystemException if there is an error during payment processing.
     * @throws PortalException if there is an issue with the portal's configuration or
     *             state.
     *
     * @AIGeneratedComment.
     */
    public Payments agingPostPayment(Payments payment, Map<String, Double> allocateedInvoiceAmountMap, String loginUserScreenName, String description,
            String transactionType) throws AlepoRollBackException, SystemException, PortalException
    {
        if (MapUtils.isNotEmpty(allocateedInvoiceAmountMap))
        {
            payment = postPayment(payment, loginUserScreenName, description, null, transactionType);
            double unAllocatedAmount = 0;
            for (Map.Entry<String, Double> entry : allocateedInvoiceAmountMap.entrySet())
            {
                if (!"unAllocatedAmount".equalsIgnoreCase(entry.getKey()))
                {
                    Bills bill = BillsLocalServiceUtil.getBills(new Long(entry.getKey()), payment.getUserIndex());
                    // code added to store payment number in Bills table.
                    bill.setPaymentNumber((int) payment.getPaymentNumber());
                    double unPaidAmount = bill.getUnpaidAmount() - entry.getValue();
                    Double amountToAllocate = entry.getValue();
                    bill.setUnpaidAmount(unPaidAmount);
                    BillsLocalServiceUtil.updateBills(bill);
                    PaymentAllocationLocalServiceUtil.addAgingPaymentAllocation(payment, bill, amountToAllocate);
                }
                else
                {
                    unAllocatedAmount = entry.getValue();
                }
            }
            if (unAllocatedAmount > 0)
            {
                unAllocatedAmount = settleNegativeUnallocatedPayment(payment.getUserIndex(), payment.getPaymentNumber(), unAllocatedAmount);
            }
            payment.setUnAllocatedAmount(unAllocatedAmount);
        }
        return payment;
    }


    /**
     * Retrieves a payment from the system. This private method is typically used
     * internally to fetch payment details that are required for processing.
     *
     * @return A Payments object representing the payment details.
     * @throws PortalException if there is an issue with the portal's configuration or
     *             state.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    private Payments getPayment() throws PortalException, SystemException
    {
        Payments payment = null;
        List<Object> objPaymentList = PaymentsLocalServiceUtil
                .dynamicQuery(PaymentsLocalServiceUtil.dynamicQuery().setProjection(ProjectionFactoryUtil.max("paymentNumber")));
        Long paymentNumber = 0L;;
        if (!(objPaymentList.isEmpty()))
        {
            paymentNumber = (Long) objPaymentList.get(0);
        }
        payment = getPayments(paymentNumber);
        return payment;
    }


    /**
     * Retrieves the most recent payment made by a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose last payment is to be
     *            retrieved.
     * @return The latest Payments object if a payment exists, or null if the subscriber
     *         has no payments.
     *
     * @AIGeneratedComment.
     */
    public Payments getLastPayment(long subscriberIndex)
    {
        DynamicQuery dynamicQuery = PaymentsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("amount").ne((double) 0));
        dynamicQuery.addOrder(OrderFactoryUtil.desc("createDate")).setLimit(0, 2);
        try
        {
            List<Payments> payments = (List) PaymentsLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (payments != null && payments.size() > 0)
            {
                // It will return the last payment based on create Date
                return payments.get(0);
            }
        }
        catch (Exception e)
        {
            _log.error(e);
        }
        _log.debug("returning empty object");
        return new PaymentsImpl();
    }


    /**
     * Adds a payment record for a subscriber. It includes details such as the amount,
     * transaction type, payment method, and associated fees. The payment can be fully
     * allocated, partially allocated, or unallocated based on the UnAllocatedAmount.
     *
     * @param amount The amount of the payment.
     * @param subscriberIndex The index of the subscriber making the payment.
     * @param loginUserScreenName The screen name of the user logged in and recording the
     *            payment.
     * @param description A description of the payment.
     * @param transactionType The type of transaction.
     * @param method The method of payment.
     * @param transactionFee The transaction fee applied to the payment.
     * @param UnAllocatedAmount The amount of the payment that remains unallocated.
     * @throws SystemException if there is an error during the payment addition.
     * @throws AlepoRollBackException if there is a failure in transaction and rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    public void addPayments(double amount, long subscriberIndex, String loginUserScreenName, String description, String transactionType, int method,
            float transactionFee, double UnAllocatedAmount) throws SystemException, AlepoRollBackException
    {
        Payments payment = PaymentsLocalServiceUtil.createPayments(CounterLocalServiceUtil.increment(Payments.class.getName()));
        payment.setRemark(description);
        payment.setCreateDate(new Date());
        payment.setPaymentCurrency(defaultCurrency);
        payment.setPaymentMethod(method);
        payment.setUserIndex(subscriberIndex);
        JSONObject convertTransactionFee = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(transactionFee, defaultCurrency);
        if ("Debit".equalsIgnoreCase(transactionType))
        {
            amount = -amount;
        }
        payment.setAmount(amount);
        payment.setPaymentReceiver(loginUserScreenName);
        payment.setUnAllocatedAmount(UnAllocatedAmount);
        JSONObject convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(payment.getAmount(), defaultCurrency);
        float exchangeRate = Float.valueOf(convertCurrency.getString("exchangeRate"));
        payment.setPaymentCurrencyRate(exchangeRate);
        super.addPayments(payment);
    }


    /**
     * Retrieves a list of unallocated payments for a given subscriber. Unallocated
     * payments are payments that have not yet been assigned to any invoice or debt.
     *
     * @param subscriberIndex The index of the subscriber whose unallocated payments are
     *            to be retrieved.
     * @return A list of Payments objects representing the subscriber's unallocated
     *         payments.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<Payments> getUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return paymentsPersistence.findByUnAllocatedAmount(subscriberIndex, 0d, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of negative unallocated payments for a given subscriber. Negative
     * unallocated payments represent debts or amounts owed by the subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose negative unallocated
     *            payments are to be retrieved.
     * @return A list of Payments objects representing the subscriber's debts.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<Payments> getNegativeUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return paymentsPersistence.findBydebitedPayment(subscriberIndex, 0d, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Settles a negative unallocated payment for a subscriber. It applies the specified
     * amount towards reducing the subscriber's debt starting from the current payment
     * number.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param currentPaymentNumber The payment number from which to start debt reduction.
     * @param amount The amount to settle the debt.
     * @return The remaining debt amount after settlement.
     * @throws SystemException if there is an error during the debt reduction process.
     *
     * @AIGeneratedComment.
     */
    public double settleNegativeUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        List<Payments> listNegativePayments = getNegativeUnallocatedPayments(subscriberIndex);
        for (Payments payments : listNegativePayments)
        {
            if (amount >= (payments.getUnAllocatedAmount() * -1))
            {
                amount = amount + payments.getUnAllocatedAmount();
                PaymentAllocationLocalServiceUtil.addForDebitedPaymentAllocation(subscriberIndex, currentPaymentNumber,
                        payments.getUnAllocatedAmount() * -1, payments.getPaymentNumber());
                payments.setUnAllocatedAmount(0);
            }
            else if (amount < (payments.getUnAllocatedAmount() * -1))
            {
                PaymentAllocationLocalServiceUtil.addForDebitedPaymentAllocation(subscriberIndex, currentPaymentNumber, amount,
                        payments.getPaymentNumber());
                payments.setUnAllocatedAmount(amount + payments.getUnAllocatedAmount());
                return 0;
            }
        }
        return amount;
    }


    /**
     * Settles a positive unallocated payment for a subscriber. It applies the specified
     * amount towards the subscriber's unallocated payments starting from the current
     * payment number.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param currentPaymentNumber The payment number from which to start settlement.
     * @param amount The amount to settle.
     * @return The remaining unallocated amount after settlement.
     * @throws SystemException if there is an error during the settlement process.
     *
     * @AIGeneratedComment.
     */
    public double settlePostiveUnallocatedPayment(long subscriberIndex, long currentPaymentNumber, double amount) throws SystemException
    {
        List<Payments> listPayments = getUnallocatedPayments(subscriberIndex);
        for (Payments payments : listPayments)
        {
            if (amount >= (payments.getUnAllocatedAmount()))
            {
                amount = amount - payments.getUnAllocatedAmount();
                PaymentAllocationLocalServiceUtil.addForDebitedPaymentAllocation(subscriberIndex, payments.getPaymentNumber(),
                        payments.getUnAllocatedAmount(), currentPaymentNumber);
                payments.setUnAllocatedAmount(0);
            }
            else if (amount < (payments.getUnAllocatedAmount()))
            {
                PaymentAllocationLocalServiceUtil.addForDebitedPaymentAllocation(subscriberIndex, payments.getPaymentNumber(), amount,
                        currentPaymentNumber);
                payments.setUnAllocatedAmount(payments.getUnAllocatedAmount() - amount);
                return 0;
            }
        }
        return amount;
    }


    public List<Payments> getReversalPaymentsNumberList(long reversalPaymentNumber)
    {
        return paymentsPersistence.findByReversalPaymentsList(reversalPaymentNumber, CompanyThreadLocal.getCompanyId());
    }
}
