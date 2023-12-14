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
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.PaymentAllocation;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.billing.service.base.PaymentAllocationLocalServiceBaseImpl;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the payment allocation local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.PaymentAllocationLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.PaymentAllocation",
	service = AopService.class
)
public class PaymentAllocationLocalServiceImpl
	extends PaymentAllocationLocalServiceBaseImpl {

    private static Log logger = LogFactoryUtil.getLog(PaymentAllocationLocalServiceImpl.class);
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));


    public double getAdvancePayment(Long subscriberIndex)
    {
        List<Object> allocatedPaymentObjects = getAllocatedPayments(subscriberIndex);
        if (allocatedPaymentObjects != null && !allocatedPaymentObjects.isEmpty())
        {
            logger.info("Subscriber have advance payment amount.");
            double advancePayment = getSumOfAllocatedAmount(allocatedPaymentObjects);
            logger.debug("Advance payment amount : " + advancePayment);
            return advancePayment;
        }
        else
            return 0;
    }


    private double getSumOfAllocatedAmount(List<Object> allocatedPaymentObjects)
    {
        logger.debug("Sum Of available advance amount : " + allocatedPaymentObjects.get(0));
        if (allocatedPaymentObjects.get(0) != null)
        {
            Double availableAmount = (Double) allocatedPaymentObjects.get(0);
            return availableAmount;
        }
        else
            return 0;
    }


    private List<Object> getAllocatedPayments(long subscriberIndex)
    {
        List<Object> objectList = null;
        String queryId = "ADVANCE_PAYMENT";
        String query = SqlQueriesUtil.getInstance().getQuery(queryId);
        query = query.replace("[USERINDEX]", String.valueOf(subscriberIndex));
        try
        {
            logger.info("Executing Query : " + queryId + " : " + query);
            objectList = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
            return objectList;
        }
        catch (SystemException e)
        {
            logger.debug(e.getCause());
            logger.error(e);
        }
        return null;
    }


    /**
     * 
     * @param payment
     * @param bill
     * @param amountToAllocate
     * @return
     * @throws SystemException
     */
    public PaymentAllocation addAgingPaymentAllocation(Payments payment, Bills bill, double amountToAllocate) throws SystemException
    {
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(/* TODO: FIX PRIMARY KEY*/);
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        paymentAllocation.setPaymentAllocationIndex(pKeyST);
        paymentAllocation.setPaymentIndex(payment.getPaymentNumber());
        paymentAllocation.setBillIndex(bill.getBillIndex());
        paymentAllocation.setBillDueDate(bill.getPayBydate());
        paymentAllocation.setAllocatedAmount(amountToAllocate);
        paymentAllocation.setPaymentDate(new Date());
        paymentAllocation.setUserIndex(payment.getUserIndex());
        return PaymentAllocationLocalServiceUtil.addPaymentAllocation(paymentAllocation);
    }


    public List<PaymentAllocation> addPaymentAllocationByNoOfRentals(Payments payment, int noOfRentals, JSONObject json)
            throws SystemException, NumberFormatException, PortalException
    {
        List<PaymentAllocation> listOfPayments = null;
        if (payment.getAmount() > 0 && noOfRentals > 0 && json != null)
        {
            String discountPolicyString = json.getString("discountPolicyIndex");
            logger.debug("Fetch Discount policy : " + discountPolicyString);
            DiscountPolicies discountPolicies = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(new Long(discountPolicyString));
            logger.info("Amount and no of rental is greater than ZERO");
            String proratecoeff = json.getString("proratecoeff");
            if (Double.parseDouble(proratecoeff) == 1)
            {
                double actualPayableAmount = Double.parseDouble(json.getString("actualPayableAmount"));
                double actualDiscountAmount = getActualAmount(json.getString("discountAmount"));
                double actualTaxAmount = getActualAmount(json.getString("taxAmount"));
                double advanceInvoiceAmount = Double.parseDouble(decimalFormat.format(actualPayableAmount / noOfRentals));
                double advanceDiscountAmount = Double.parseDouble(decimalFormat.format(actualDiscountAmount / noOfRentals));
                double advanceTaxAmount = Double.parseDouble(decimalFormat.format(actualTaxAmount / noOfRentals));
                logger.debug("Total amount : " + actualPayableAmount + " & amount per invoice is : " + advanceInvoiceAmount + " for " + noOfRentals
                        + " rentals.");
                logger.debug("Per month Amount : " + advanceInvoiceAmount + " & Discount amount : " + advanceDiscountAmount + " & Tax amount : "
                        + advanceTaxAmount);
                listOfPayments = new ArrayList<PaymentAllocation>();
                for (int i = 1; i <= noOfRentals; i++)
                {
                    listOfPayments.add(addAdvancePaymentAllocation(payment.getUserIndex(), payment.getPaymentNumber(),
                            discountPolicies.getDiscountPolicyIndex(), advanceInvoiceAmount, advanceDiscountAmount, advanceTaxAmount));
                }
            }
            else
            {
                listOfPayments = new ArrayList<PaymentAllocation>();
                double prorateRentalPayableAmount = getProrateRentalPayableAmount(noOfRentals, json);
                double prorateRentalDiscountAmount = getProrateRentalAmount(noOfRentals, json, "discountAmount");
                double prorateRentalTaxAmount = getProrateRentalAmount(noOfRentals, json, "taxAmount");
                listOfPayments.add(addAdvancePaymentAllocation(payment.getUserIndex(), payment.getPaymentNumber(),
                        discountPolicies.getDiscountPolicyIndex(), prorateRentalPayableAmount, prorateRentalDiscountAmount, prorateRentalTaxAmount));
                // double nonProrateRentalPayableAmount = payment.getAmount() - prorateRentalPayableAmount;
                logger.debug("Prorate month Amount : " + prorateRentalPayableAmount + " & Prorate Discount amount : " + prorateRentalDiscountAmount
                        + " & Prorate Tax amount : " + prorateRentalTaxAmount);
                if ((noOfRentals - 1) > 0)
                {
                    double nonProrateRentalPayableAmount = getNonProrateRentalPayableAmount(noOfRentals, json);
                    if (nonProrateRentalPayableAmount > 0)
                    {
                        double nonProrateRentalDiscountAmount = getNonProrateRentalAmount(noOfRentals, json, "discountAmount");
                        double nonProrateRentalTaxAmount = getNonProrateRentalAmount(noOfRentals, json, "taxAmount");
                        double advanceInvoiceAmount = Double.parseDouble(decimalFormat.format(nonProrateRentalPayableAmount / (noOfRentals - 1)));
                        double advanceDiscountAmount = Double.parseDouble(decimalFormat.format(nonProrateRentalDiscountAmount / (noOfRentals - 1)));
                        double advanceTaxAmount = Double.parseDouble(decimalFormat.format(nonProrateRentalTaxAmount / (noOfRentals - 1)));
                        logger.debug("Non-Prorate Per month Amount : " + advanceInvoiceAmount + " & Discount amount : " + advanceDiscountAmount
                                + " & Tax amount : " + advanceTaxAmount);
                        for (int i = 1; i <= (noOfRentals - 1); i++)
                        {
                            listOfPayments.add(addAdvancePaymentAllocation(payment.getUserIndex(), payment.getPaymentNumber(),
                                    discountPolicies.getDiscountPolicyIndex(), advanceInvoiceAmount, advanceDiscountAmount, advanceTaxAmount));
                        }
                    }
                }
            }
        }
        return listOfPayments;
    }


    private double getActualAmount(String string)
    {
        return Double.parseDouble(string.split(StringPool.SPACE)[1]);
    }


    /**
     * @param payments
     * @param discountPolicies
     * @param advanceInvoiceAmount
     * @param advanceTaxAmount
     * @param advanceDiscountAmount
     * @return
     * @throws SystemException
     */
    private PaymentAllocation addAdvancePaymentAllocation(long userIndex, long paymentNumber, long discountPolicyIndex, double advanceInvoiceAmount,
            double advanceDiscountAmount, double advanceTaxAmount) throws SystemException
    {
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(/* TODO: FIX PRIMARY KEY*/);
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        paymentAllocation.setPaymentAllocationIndex(pKeyST);
        paymentAllocation.setPaymentIndex(paymentNumber);
        paymentAllocation.setBillIndex(0);
        paymentAllocation.setAllocatedAmount(advanceInvoiceAmount);
        paymentAllocation.setPaymentDate(new Date());
        paymentAllocation.setCustomNumField1((double) discountPolicyIndex);
        paymentAllocation.setUserIndex(userIndex);
        paymentAllocation.setCustomNumField2(advanceDiscountAmount);
        paymentAllocation.setCustomNumField3(advanceTaxAmount);
        return PaymentAllocationLocalServiceUtil.addPaymentAllocation(paymentAllocation);
    }


    private double getProrateRentalPayableAmount(int noOfRentals, JSONObject json)
    {
        double proratePayableAmount = 0;
        if (json != null && json.has("prorateRental"))
        {
            JSONObject prorateRentalJSON = json.getJSONObject("prorateRental");
            String proratePayableAmountVal = prorateRentalJSON.getJSONObject("prorateMonth").getString("actualPayableAmount");
            proratePayableAmount = Double.parseDouble(proratePayableAmountVal);
        }
        return proratePayableAmount;
    }


    private double getNonProrateRentalPayableAmount(int noOfRentals, JSONObject json)
    {
        double monthlyPayableAmountAmount = 0d;
        if (json != null && json.has("prorateRental"))
        {
            JSONObject prorateRentalJSON = json.getJSONObject("prorateRental");
            String monthlyPayableAmountVal = prorateRentalJSON.getJSONObject("Months").getString("actualPayableAmount");
            monthlyPayableAmountAmount = Double.parseDouble(monthlyPayableAmountVal);
        }
        return monthlyPayableAmountAmount;
    }


    private double getProrateRentalAmount(int noOfRentals, JSONObject json, String key)
    {
        double proratePayableAmount = 0;
        if (json != null && json.has("prorateRental"))
        {
            JSONObject prorateRentalJSON = json.getJSONObject("prorateRental");
            String proratePayableAmountVal = prorateRentalJSON.getJSONObject("prorateMonth").getString(key);
            proratePayableAmount = getActualAmount(proratePayableAmountVal);
        }
        return proratePayableAmount;
    }


    private double getNonProrateRentalAmount(int noOfRentals, JSONObject json, String key)
    {
        double monthlyPayableAmountAmount = 0d;
        if (json != null && json.has("prorateRental"))
        {
            JSONObject prorateRentalJSON = json.getJSONObject("prorateRental");
            String monthlyPayableAmountVal = prorateRentalJSON.getJSONObject("Months").getString(key);
            monthlyPayableAmountAmount = getActualAmount(monthlyPayableAmountVal);
        }
        return monthlyPayableAmountAmount;
    }


    /**
     * 
     * @param userIndex
     * @param paymentNumber
     * @param allocatedAmount
     * @param debitPaymentIndex
     * @return
     * @throws SystemException
     */
    public PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount, long debitPaymentIndex)
            throws SystemException
    {
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(/* TODO: FIX PRIMARY KEY*/);
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        paymentAllocation.setPaymentAllocationIndex(pKeyST);
        paymentAllocation.setPaymentIndex(paymentNumber);
        paymentAllocation.setBillIndex(-1);
        paymentAllocation.setAllocatedAmount(allocatedAmount);
        paymentAllocation.setPaymentDate(new Date());
        paymentAllocation.setUserIndex(userIndex);
        paymentAllocation.setDebitPaymentIndex(debitPaymentIndex);
        logger.trace("paymentAllocation" + paymentAllocation);
        return PaymentAllocationLocalServiceUtil.addPaymentAllocation(paymentAllocation);
    }
}