package com.alepo.se.crm.pc.model.impl;

import java.util.Calendar;


/**
 * Implementation of BillingPolicy providing concrete behaviors for billing processes.
 *
 * This class extends BillingPolicyBaseImpl to provide specific implementations of billing
 * policy methods, such as calculating charges and managing billing cycles.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillingPolicyImpl extends BillingPolicyBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.pc.model.BillingPolicy} instead.
     */

    /**
     * Retrieves the duration of the billing policy.
     *
     * @return The duration, in days, of the billing policy as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getBillingPolicyDuration()
    {
        int billingDuration = getCycleDuration();
        if (billingDuration == 2)
        {
            return 7;
        }
        else if (billingDuration == 3)
        {
            Calendar now = Calendar.getInstance();
            return now.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        else
        {
            return 0;
        }
    }
}
