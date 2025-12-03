package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.service.base.PaymentPromotionPolicyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing payment promotion policies.
 *
 * This service handles the business logic for retrieving and evaluating promotion
 * policies based on payment methods. It extends the base service implementation to
 * utilize common functionality and implement additional business logic specific to
 * payment promotions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PaymentPromotionPolicy", service = AopService.class)
public class PaymentPromotionPolicyLocalServiceImpl extends PaymentPromotionPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceUtil</code>.
     */

    /**
     * Retrieves the payment promotion policy associated with a specific payment method.
     *
     * @param paymentMethod The payment method for which the promotion policy is to be
     *            retrieved.
     * @return The PaymentPromotionPolicy object corresponding to the specified payment
     *         method. If no policy is found, this method may return null or throw an
     *         exception, depending on the implementation.
     *
     * @AIGeneratedComment.
     */
    public PaymentPromotionPolicy getPaymentPromotionPolicyByPaymentMethod(int paymentMethod)
            throws NoSuchPaymentPromotionPolicyException, SystemException
    {
        return paymentPromotionPolicyPersistence.findByPaymentMethod(paymentMethod, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Determines if a payment promotion policy is available for the specified payment
     * method.
     *
     * @param paymentMethod The payment method to check for a promotion policy.
     * @return True if a promotion policy exists for the given payment method, false
     *         otherwise.
     * @throws NoSuchPaymentPromotionPolicyException if the payment promotion policy does
     *             not exist.
     * @throws SystemException if a system error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isPaymentPromotionPolicyAvailable(int paymentMethod) throws NoSuchPaymentPromotionPolicyException, SystemException
    {
        PaymentPromotionPolicy paymentPromotionPolicy;
        paymentPromotionPolicy = getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
        if (paymentPromotionPolicy != null)
        {
            return true;
        }
        return false;
    }
}
