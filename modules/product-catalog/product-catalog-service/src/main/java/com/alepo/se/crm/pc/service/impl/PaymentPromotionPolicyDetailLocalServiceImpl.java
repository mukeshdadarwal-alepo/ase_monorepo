package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.base.PaymentPromotionPolicyDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing payment promotion policy
 * details.
 *
 * This class implements the business logic for adding, retrieving, and deleting payment
 * promotion policy details. It extends the base service implementation to leverage common
 * functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail", service = AopService.class)
public class PaymentPromotionPolicyDetailLocalServiceImpl extends PaymentPromotionPolicyDetailLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceUtil</
     * code>.
     */

    /**
     * Retrieves a list of payment promotion policy details associated with a given
     * promotion index. This method fetches all the policy details that are linked to the
     * specified promotion.
     *
     * @param promotionIndex The index of the promotion for which policy details are
     *            requested.
     * @return A list of PaymentPromotionPolicyDetail objects associated with the given
     *         promotion index.
     * @throws SystemException if there is an error fetching the details from the
     *             database.
     *
     * @AIGeneratedComment.
     */
    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        return this.paymentPromotionPolicyDetailPersistence.findByPromotionIndex(promotionIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a specific payment promotion policy detail by its detail index and
     * promotion index. If the policy detail does not exist for the given indexes, this
     * method may return null.
     *
     * @param promotionDetailIndex The index of the promotion detail to retrieve.
     * @param promotionIndex The index of the promotion associated with the detail.
     * @return The requested PaymentPromotionPolicyDetail or null if not found.
     *
     * @AIGeneratedComment.
     */
    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex, long promotionIndex)
            throws SystemException
    {
        try
        {
            return this.paymentPromotionPolicyDetailPersistence.findByPromotionAndDetail(promotionDetailIndex, promotionIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchPaymentPromotionPolicyDetailException e)
        {
            return null;
        }
    }


    /**
     * Deletes the payment promotion policy detail associated with the given promotion
     * index. This method will remove the policy detail from the database.
     *
     * @param promotionIndex The index of the promotion for which the policy detail is to
     *            be deleted.
     * @throws SystemException if there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    public void deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        List<PaymentPromotionPolicyDetail> findByPromotionDetails = this.paymentPromotionPolicyDetailPersistence.findByPromotionIndex(promotionIndex,
                CompanyThreadLocal.getCompanyId());
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : findByPromotionDetails)
        {
            deletePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
        }
    }
}
