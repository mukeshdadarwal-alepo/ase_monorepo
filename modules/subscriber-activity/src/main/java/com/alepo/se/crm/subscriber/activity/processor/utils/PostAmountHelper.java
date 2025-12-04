package com.alepo.se.crm.subscriber.activity.processor.utils;

import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.PaymentAllocation;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Provides utility functions for posting amounts to subscriber invoices. This final class
 * contains methods to allocate payment amounts to invoices, add bank adjustments, and
 * manage the overall posting process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class PostAmountHelper
{

    private static final Log logger = LogFactoryUtil.getLog(PostAmountHelper.class);
    private static PostAmountHelper postAmountHelper = null;


    /**
     * Private constructor for PostAmountHelper to prevent instantiation. This enforces
     * the singleton pattern, ensuring that only one instance of this class is used.
     *
     * @AIGeneratedComment.
     */
    private PostAmountHelper()
    {
    }


    /**
     * Retrieves the singleton instance of the PostAmountHelper class. This method
     * provides access to the instance that is used to handle posting amounts to invoices.
     *
     * @return The singleton instance of PostAmountHelper.
     *
     * @AIGeneratedComment.
     */
    public static PostAmountHelper getInstance()
    {
        if (postAmountHelper == null)
        {
            postAmountHelper = new PostAmountHelper();
        }
        return postAmountHelper;
    }


    /**
     * Adds a bank adjustment record to the given context. This method is used to update
     * the context with a financial adjustment due to bank transactions. It captures the
     * adjustment amount and updates the user's payment balance accordingly.
     *
     * @param ctx The context to which the bank adjustment will be added.
     * @param amount The adjustment amount to be recorded.
     * @param oldUserPaymentBalance The user's payment balance before the adjustment.
     * @param newUserPaymentBalance The user's payment balance after the adjustment.
     *
     * @AIGeneratedComment.
     */
    public void addBankAdjustmentToContext(StateFullContext ctx, double amount, double oldUserPaymentBalance, double newUserPaymentBalance)
    {
        if (amount > (newUserPaymentBalance - oldUserPaymentBalance))
        {
            ctx.setValue("walletBankAdjustment", String.valueOf(amount - (newUserPaymentBalance - oldUserPaymentBalance)));
        }
    }


    /**
     * Calculates and retrieves a map of invoice identifiers to their allocated amounts
     * based on the amount to post and the subscriber's details. This method is used to
     * distribute a payment amount across a subscriber's outstanding invoices.
     *
     * @param amountToPost The total amount to be allocated across the subscriber's
     *            invoices.
     * @param subscriber The subscriber whose invoices are to be allocated amounts.
     * @return A Map where the key is the invoice identifier and the value is the
     *         allocated amount for that invoice.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Double> getAllocatedInvoiceAmountList(double amountToPost, Subscriber subscriber)
    {
        Map<String, Double> invoicesAmountMap = null;
        List<Bills> unPaidBillsList;
        try
        {
            unPaidBillsList = BillsLocalServiceUtil.getUnPaidBills(subscriber.getSubscriberIndex());
            if (unPaidBillsList != null && !unPaidBillsList.isEmpty())
            {
                logger.info("Unpaid invoice list found");
                invoicesAmountMap = new HashMap<String, Double>();
                Double amount = amountToPost;
                logger.debug("Total amount to allocate : " + amount);
                for (Bills bill : unPaidBillsList)
                {
                    double unpaidAmount = bill.getUnpaidAmount();
                    if (amount >= unpaidAmount)
                    {
                        invoicesAmountMap.put(String.valueOf(bill.getBillIndex()), unpaidAmount);
                        logger.debug(
                                "Payment fully allocated for invoice number " + bill.getBillIndex() + " with an amount of " + unpaidAmount + ".");
                        amount = amount - unpaidAmount;
                    }
                    else
                    {
                        if (amount > 0)
                        {
                            logger.debug("Payment allocated for invoice no " + bill.getBillIndex() + ". Allocated amount " + amount + " out of the "
                                    + unpaidAmount + " remaining.");
                            invoicesAmountMap.put(String.valueOf(bill.getBillIndex()), amount);
                            amount = amount - amount;
                        }
                        else
                        {
                            break;
                        }
                    }
                }
                if (amount > 0)
                {
                    logger.debug("Un Allocated Amount : " + amount);
                    invoicesAmountMap.put("unAllocatedAmount", amount);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e);
            logger.debug(e.getCause());
        }
        return invoicesAmountMap;
    }


    public Map<String, Double> getReversalAmountList(Payments payment, Subscriber subscriber)
    {
        Map<String, Double> paymentReversalAmountMap = new HashMap<String, Double>();
        Double amount = payment.getAmount();
        List<PaymentAllocation> allocation = PaymentAllocationLocalServiceUtil.getAllocatedPaymentsDetails(payment.getPaymentNumber());
        Double totalInvoiceAmount = 0.0;
        for (PaymentAllocation paymentAllocation : allocation)
        {
            totalInvoiceAmount = totalInvoiceAmount + paymentAllocation.getAllocatedAmount();
            if (paymentAllocation.getBillIndex() != -1)
            {
                paymentReversalAmountMap.put(String.valueOf(paymentAllocation.getBillIndex()), -paymentAllocation.getAllocatedAmount());
            }
        }
        if (amount != totalInvoiceAmount)
        {
            paymentReversalAmountMap.put("unAllocatedAmount", -(amount - totalInvoiceAmount));
        }
        return paymentReversalAmountMap;
    }


    public long isPaymentAlreadyReversed(long paymentNumber)
    {
        List<Payments> reversalPaymentsList = PaymentsLocalServiceUtil.getReversalPaymentsNumberList(paymentNumber);
        if (reversalPaymentsList.size() > 0)
        {
            return reversalPaymentsList.get(0).getPaymentNumber();
        }
        return 0;
    }
}
