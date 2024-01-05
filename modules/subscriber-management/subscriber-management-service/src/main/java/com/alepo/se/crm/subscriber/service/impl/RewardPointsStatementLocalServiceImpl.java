/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.RewardPointsStatementLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the reward points statement local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatementLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.RewardPointsStatement", service = AopService.class)
public class RewardPointsStatementLocalServiceImpl extends RewardPointsStatementLocalServiceBaseImpl
{

    /**
     * Create subscriber reward point statement
     */
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws SystemException
    {
        createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName, 0);
    }


    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName,
            long paymentNumber) throws SystemException
    {
        RewardPointsStatement rewardPointStatment = createRewardPointsStatement(
                CounterLocalServiceUtil.increment(RewardPointsStatement.class.getName()));
        rewardPointStatment.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        rewardPointStatment.setTransactionValue(rewardPoint);
        rewardPointStatment.setPerformedBy(ContextHelperUtil.getActor());
        rewardPointStatment.setTransactionType(transactionType);
        rewardPointStatment.setComments(comments);
        rewardPointStatment.setTransactionDate(ContextHelperUtil.getContextDate());
        rewardPointStatment.setSubscriberIndex(subscriberIndex);
        if (offerName != null)
        {
            rewardPointStatment.setOfferName(offerName);
        }
        if (transactionType.equalsIgnoreCase("Earned"))
        {
            rewardPointStatment.setExpiryDate(DateUtil.calculateRewordPointExpireDate(ContextHelperUtil.getContextDate()));
        }
        rewardPointStatment.setPaymentNumber(paymentNumber);
        RewardPointsStatementLocalServiceUtil.addRewardPointsStatement(rewardPointStatment);
    }
}