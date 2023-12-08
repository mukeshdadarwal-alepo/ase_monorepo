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

package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.base.PaymentPromotionPolicyDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the payment promotion policy detail local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail",
	service = AopService.class
)
public class PaymentPromotionPolicyDetailLocalServiceImpl
	extends PaymentPromotionPolicyDetailLocalServiceBaseImpl {

    public List<PaymentPromotionPolicyDetail> getPaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        return this.paymentPromotionPolicyDetailPersistence.findByPromotionIndex(promotionIndex);
    }


    public PaymentPromotionPolicyDetail getPaymentPromotionPolicyDetailByPromotionIndex(long promotionDetailIndex, long promotionIndex)
            throws SystemException
    {
        try
        {
            return this.paymentPromotionPolicyDetailPersistence.findByPromotionAndDetail(promotionDetailIndex, promotionIndex);
        }
        catch (NoSuchPaymentPromotionPolicyDetailException e)
        {
            return null;
        }
    }


    public PaymentPromotionPolicyDetailByPromotionIndex deletePaymentPromotionPolicyDetailByPromotionIndex(long promotionIndex) throws SystemException
    {
        List<PaymentPromotionPolicyDetail> findByPromotionDetails = this.paymentPromotionPolicyDetailPersistence.findByPromotionIndex(promotionIndex);
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : findByPromotionDetails)
        {
            deletePaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
        }
    }
}