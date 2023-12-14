/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.model.impl.PaymentsImpl;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.PaymentsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the payments local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.PaymentsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.Payments",
	service = AopService.class
)
public class PaymentsLocalServiceImpl extends PaymentsLocalServiceBaseImpl {

    /**
     * Executes the post payment against the invoice.
     * 
     * @param payment the payment
     * @param invoiceNumber the invoice number
     * @param loginUserScreenName the login user screen name
     * @param description the description
     * @param transactionType the transaction type
     * @return the payments
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    private static Log _log = LogFactoryUtil.getLog(PaymentsLocalServiceImpl.class);
    private String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", StringPool.BLANK);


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
            bill.setPaymentNumber(payment.getPaymentNumber().intValue());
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
     * Executes the post payment against a specific amount.
     * 
     * @param payment the payment
     * @param loginUserScreenName the login user screen name
     * @param description the description
     * @param voucherCardId the voucher card id
     * @param transactionType the transaction type
     * @return the payments
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public Payments postPayment(Payments payment, String loginUserScreenName, String description, String voucherCardId, String transactionType)
            throws AlepoRollBackException, SystemException, PortalException
    {
        // change reverted to disallow post payment in case of open outstanding invocies.
        /*
         * if(payment.getPaymentInfo2().isEmpty()){ List<Bills> bills =
         * BillsLocalServiceUtil
         * .getOutstandingInvociesOfSubscriber(payment.getUserIndex()); if(bills.size() >
         * 0){ throw new
         * AlepoRollBackException(BillingErrorKeys.KEY_SUBSCRIBER_HAS_OUTSTANDING_INVOCIES
         * ); } }
         */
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
     * Executes the post payment against a specific amount.
     * 
     * @param payment the payment
     * @param allocateedInvoiceAmountMap Map object
     * @param loginUserScreenName login screen name
     * @param description payment description
     * @param transactionType the transaction type
     * @return the payments
     * @throws AlepoRollBackException the alepo rollback exception
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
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
                    bill.setPaymentNumber(payment.getPaymentNumber().intValue());
                    double unPaidAmount = bill.getUnpaidAmount() - entry.getValue();
                    Double amountToAllocate = entry.getValue();
                    bill.setUnpaidAmount(unPaidAmount);
                    BillsLocalServiceUtil.updateBills(bill);
                    /*
                     * ADD PAYMENT ALLOCATION
                     */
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
     * Returns the payment after updating the payment resource.
     * 
     * @return the payment
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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


    public Payments getLastPayment(long subscriberIndex)
    {
        DynamicQuery dynamicQuery = PaymentsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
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
     * This method persists payments into the db.
     * 
     * @param amount
     * @param subscriberIndex
     * @param loginUserScreenName
     * @param description
     * @param transactionType
     * @param method
     * @throws SystemException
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
     * fetch payments of the subscribers having unallocated payment amount.
     * 
     * @param subscriberIndex
     * @return
     */
    public List<Payments> getUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return paymentsPersistence.findByUnAllocatedAmount(subscriberIndex, 0d);
    }


    /**
     * fetch payments of the subscribers having unallocated payment amount.
     * 
     * @param subscriberIndex
     * @return
     */
    public List<Payments> getNegativeUnallocatedPayments(long subscriberIndex) throws SystemException
    {
        return paymentsPersistence.findBydebitedPayment(subscriberIndex, 0d);
    }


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
}