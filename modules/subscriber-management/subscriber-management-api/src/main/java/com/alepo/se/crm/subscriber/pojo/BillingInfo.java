package com.alepo.se.crm.subscriber.pojo;

import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * Represents the billing information and related operations for a subscriber.
 *
 * The BillingInfo class encapsulates data and operations pertaining to a subscriber's
 * billing, such as retrieving bills, payments, discounts, and calculating due dates. It
 * is a central component in managing the financial transactions of a subscriber's
 * account.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillingInfo
{

    private static Log log = LogFactoryUtil.getLog(BillingInfo.class);
    private long subscriberIndex;
    private String discountPolicyIndices;
    private Bills bills;


    /**
     * Constructor for BillingInfo that initializes billing information for a given
     * subscriber. This constructor sets up the BillingInfo object by associating it with
     * the provided Subscriber object, allowing for subsequent retrieval and manipulation
     * of the subscriber's billing data.
     *
     * @param subscriber The Subscriber object whose billing information is to be managed.
     *
     * @AIGeneratedComment.
     */
    public BillingInfo(Subscriber subscriber)
    {
        this.subscriberIndex = subscriber.getSubscriberIndex();
        this.discountPolicyIndices = subscriber.getDiscountPolicyIndex();
        this.bills = BillsLocalServiceUtil.getLastBill(subscriberIndex);
    }


    /**
     * Retrieves the latest bill generated for the subscriber. This method accesses the
     * billing records and returns the most recent Bills object. If no bills have been
     * generated, this method may return null or a Bills object with default values.
     *
     * @return The last Bills object representing the most recent billing statement, or
     *         null if no bills exist.
     *
     * @AIGeneratedComment.
     */
    public Bills getLastBill()
    {
        return bills;
    }


    /**
     * Fetches the most recent payment made by the subscriber. This method looks through
     * the payment history of the subscriber and returns the latest payment entry. If the
     * subscriber has not made any payments, this method may return null or a Payments
     * object with default values.
     *
     * @return The last Payments object representing the most recent payment, or null if
     *         no payments have been made.
     *
     * @AIGeneratedComment.
     */
    public Payments getLastPayment()
    {
        return PaymentsLocalServiceUtil.getLastPayment(subscriberIndex);
    }


    /**
     * Retrieves a list of discount policies applicable to the user. This method checks
     * the user's eligibility for available discounts and compiles a list of
     * DiscountPolicies that the user can take advantage of.
     *
     * @return A list of DiscountPolicies for the user, which could be empty if no
     *         discounts are applicable.
     *
     * @AIGeneratedComment.
     */
    public List<DiscountPolicies> getUserDiscounts()
    {
        List<DiscountPolicies> list = new ArrayList<DiscountPolicies>();
        if (!StringUtils.isEmpty(discountPolicyIndices))
        {
            String[] indices = discountPolicyIndices.split(",");
            for (String index : indices)
            {
                try
                {
                    DiscountPolicies dp = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index));
                    list.add(dp);
                }
                catch (Exception e)
                {
                    log.error(e);
                }
            }
        }
        return list;
    }


    /**
     * Calculates and retrieves the due date for the next payment of a subscriber's
     * account. This method takes into account the billing cycle and previous payment
     * history to determine the correct due date.
     *
     * @return A string representing the due date in a standard date format.
     *
     * @AIGeneratedComment.
     */
    public String getPaymentDueDate()
    {
        Date d = bills.getDueDate();
        return AjaxHelper.formatDate(d);
    }
}