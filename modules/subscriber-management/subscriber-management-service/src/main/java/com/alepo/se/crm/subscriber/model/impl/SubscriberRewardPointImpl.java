package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.workflow.utils.AjaxHelper;


/**
 * The SubscriberRewardPointImpl class is an implementation of the
 * SubscriberRewardPointBaseImpl that provides the methods to manage subscriber reward
 * point data.
 *
 * This class includes functionality to handle business logic associated with the reward
 * points that subscribers accumulate. It may interact with a database to retrieve and
 * update reward point balances, calculate expiry dates, and handle redemption of points.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberRewardPointImpl extends SubscriberRewardPointBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.subscriber.model.SubscriberRewardPoint} instead.
     */

    /**
     * Retrieves the expiry date of the reward points as a formatted string. This method
     * formats the expiry date according to a predefined date format and returns it as a
     * string for display or logging purposes.
     *
     * @return A string representing the formatted expiry date of the reward points.
     *
     * @AIGeneratedComment.
     */
    public String getExpiryDateString()
    {
        return AjaxHelper.formatDate(getExpiryDate()).split(" ")[0];
    }
}
