package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;
import com.alepo.se.crm.subscriber.service.BillingAllowancePromotionLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.BillingAllowancePromotionLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The BillingAllowancePromotionLocalServiceImpl class provides a concrete implementation
 * of the BillingAllowancePromotionLocalService interface. This class is used to interact
 * with the database to manage billing allowance promotions, including operations like
 * updating, retrieving, and storing promotion data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BillingAllowancePromotion", service = AopService.class)
public class BillingAllowancePromotionLocalServiceImpl extends BillingAllowancePromotionLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.BillingAllowancePromotionLocalService</
     * code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.BillingAllowancePromotionLocalServiceUtil
     * </code>.
     */

    /**
     * Updates the billing allowance promotion details in the database. This method takes
     * a status code and a BillingAllowancePromotion object as input, updates the
     * corresponding record in the database with the new details, and returns the updated
     * BillingAllowancePromotion object.
     *
     * @param statusCode The status code that indicates the new state of the promotion.
     * @param billingAllowancePromotion The BillingAllowancePromotion object containing
     *            the updated details.
     * @return The updated BillingAllowancePromotion object after persisting changes to
     *         the database.
     *
     * @AIGeneratedComment.
     */
    public BillingAllowancePromotion updateBillingAllowancePromotion(long statusCode, BillingAllowancePromotion billingAllowancePromotion)
            throws SystemException
    {
        if (statusCode == 0)
        {
            billingAllowancePromotion.setPromotionApplied(true);
            billingAllowancePromotion.setPromotionappliedDate(new Date());
            billingAllowancePromotion.setRetryCount(billingAllowancePromotion.getRetryCount() + 1);
        }
        else
        {
            billingAllowancePromotion.setPromotionApplied(false);
            billingAllowancePromotion.setRetryCount(billingAllowancePromotion.getRetryCount() + 1);
        }
        return BillingAllowancePromotionLocalServiceUtil.updateBillingAllowancePromotion(billingAllowancePromotion);
    }
}
