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
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service for payment allocation. This class provides functionality
 * to manage the allocation of payments and is an extension of the base implementation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.PaymentAllocation", service = AopService.class)
public class PaymentAllocationLocalServiceImpl extends PaymentAllocationLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(PaymentAllocationLocalServiceImpl.class);
    /**
     * The decimal format for currency values, initialized based on a predefined format
     * from constantsMap.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));


    /**
     * Retrieves the total amount of advance payment made by the subscriber identified by
     * the subscriber index.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the advance
     *            payment is to be retrieved.
     * @return The total amount of advance payment for the specified subscriber.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the total sum of allocated amounts from a list of payment objects.
     *
     * @param allocatedPaymentObjects The list of payment objects to calculate the sum
     *            for.
     * @return The total sum of allocated amounts from the given list of payment objects.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a list of payments that have been allocated to a subscriber. This method
     * is used to track the payments and their allocation status for a particular
     * subscriber based on their unique index.
     *
     * @param subscriberIndex The index of the subscriber for whom to retrieve allocated
     *            payments.
     * @return A list of allocated payment objects.
     *
     * @AIGeneratedComment.
     */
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
     * Allocates a specified amount to an aging payment. This method is used to manage the
     * allocation of funds to bills that are past due, which is part of the accounts
     * receivable aging process.
     *
     * @param payment The payment to which the allocation is being made.
     * @param bill The bill that is receiving the payment allocation.
     * @param amountToAllocate The amount of money to allocate to the bill.
     * @return The PaymentAllocation instance representing the allocation.
     * @throws SystemException If an error occurs during the allocation process.
     *
     * @AIGeneratedComment.
     */
    public PaymentAllocation addAgingPaymentAllocation(Payments payment, Bills bill, double amountToAllocate) throws SystemException
    {
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(pKeyST);
        paymentAllocation.setPaymentAllocationIndex(pKeyST);
        paymentAllocation.setPaymentIndex(payment.getPaymentNumber());
        paymentAllocation.setBillIndex(bill.getBillIndex());
        paymentAllocation.setBillDueDate(bill.getPayBydate());
        paymentAllocation.setAllocatedAmount(amountToAllocate);
        paymentAllocation.setPaymentDate(new Date());
        paymentAllocation.setUserIndex(payment.getUserIndex());
        return PaymentAllocationLocalServiceUtil.addPaymentAllocation(paymentAllocation);
    }


    /**
     * Processes payment allocations based on the number of rentals, using the provided
     * payment data and a JSON object. This method ensures that each rental is associated
     * with a corresponding payment allocation.
     *
     * @param payment The payment for which allocations are to be added.
     * @param noOfRentals The number of rentals to consider for payment allocation.
     * @param json The JSON object containing additional data required for allocation.
     * @return A list of PaymentAllocation instances created for the given number of
     *         rentals.
     *
     * @AIGeneratedComment.
     */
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
                // double nonProrateRentalPayableAmount = payment.getAmount() -
                // prorateRentalPayableAmount;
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


    /**
     * Retrieves the actual amount from a string representation, typically involving
     * parsing the string to extract the numeric value. This method is used to handle
     * string inputs that represent monetary values.
     *
     * @param string The string that contains the amount to be parsed.
     * @return The actual amount as a double.
     *
     * @AIGeneratedComment.
     */
    private double getActualAmount(String string)
    {
        return Double.parseDouble(string.split(StringPool.SPACE)[1]);
    }


    /**
     * Creates an advance payment allocation for a user, including details such as invoice
     * amount, discount, and tax. This method is used when a payment is made in advance
     * and needs to be allocated with applicable discounts and taxes.
     *
     * @param userIndex The index of the user for whom the payment allocation is created.
     * @param paymentNumber The payment number associated with the advance payment.
     * @param discountPolicyIndex The index of the discount policy applied to the payment.
     * @param advanceInvoiceAmount The amount of the advance invoice.
     * @param advanceDiscountAmount The discount amount applied to the advance payment.
     * @param advanceTaxAmount The tax amount applied to the advance payment.
     * @return The newly created PaymentAllocation instance.
     * @throws SystemException If an error occurs during the creation of the payment
     *             allocation.
     *
     * @AIGeneratedComment.
     */
    private PaymentAllocation addAdvancePaymentAllocation(long userIndex, long paymentNumber, long discountPolicyIndex, double advanceInvoiceAmount,
            double advanceDiscountAmount, double advanceTaxAmount) throws SystemException
    {
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(pKeyST);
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


    /**
     * Calculates the total payable amount for prorated rentals using the number of
     * rentals and data from a JSON object. This method is used to adjust the rental
     * charges when the rental period does not align with the full billing cycle.
     *
     * @param noOfRentals The number of rental instances to be prorated.
     * @param json The JSON object with necessary data for the calculation.
     * @return The total prorated rental payable amount.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines the total payable amount for non-prorated rentals based on the number of
     * rentals and the information provided in a JSON object. This method is typically
     * used when calculating the full rental charges that are not subject to proration.
     *
     * @param noOfRentals The number of rental instances to consider for the calculation.
     * @param json The JSON object containing relevant data for the calculation.
     * @return The total non-prorated rental payable amount.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Computes the prorated rental amount based on the number of rentals, extracting the
     * necessary data from a JSON object using a specified key. This method is used when
     * rentals are not for a full billing cycle and need to be adjusted accordingly.
     *
     * @param noOfRentals The number of rental instances to calculate for.
     * @param json The JSON object that contains rental data.
     * @param key The key used to retrieve the specific value from the JSON object.
     * @return The prorated rental amount.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the non-prorated rental amount based on the number of rentals and the
     * data provided in the JSON object. It uses a specific key to extract the relevant
     * value from the JSON object.
     *
     * @param noOfRentals The number of rental instances to consider.
     * @param json The JSON object containing rental data.
     * @param key The key to identify the value within the JSON object.
     * @return The calculated non-prorated rental amount.
     *
     * @AIGeneratedComment.
     */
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
     * Adds a debited payment allocation for a user. This method creates a
     * PaymentAllocation instance and associates it with the user's payment, specifying
     * the amount allocated and the index of the debit payment.
     *
     * @param userIndex The index of the user.
     * @param paymentNumber The payment number to which the allocation should be added.
     * @param allocatedAmount The amount that is being allocated to the payment.
     * @param debitPaymentIndex The index of the debit payment associated with the
     *            allocation.
     * @return The newly created PaymentAllocation instance.
     *
     * @AIGeneratedComment.
     */
    public PaymentAllocation addForDebitedPaymentAllocation(long userIndex, long paymentNumber, double allocatedAmount, long debitPaymentIndex)
            throws SystemException
    {
        long pKeyST = CounterLocalServiceUtil.increment(PaymentAllocation.class.getName());
        PaymentAllocation paymentAllocation = PaymentAllocationLocalServiceUtil.createPaymentAllocation(pKeyST);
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


    public List<PaymentAllocation> getAllocatedPaymentsDetails(long paymentNumber)
    {
        return this.paymentAllocationPersistence.findByAllocatedPaymentDetails(paymentNumber, CompanyThreadLocal.getCompanyId());
    }
}
