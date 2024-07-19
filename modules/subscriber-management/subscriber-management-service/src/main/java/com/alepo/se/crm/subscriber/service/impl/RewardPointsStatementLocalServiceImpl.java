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
 * Implements the local service for managing reward points statements. This service
 * provides methods to record and retrieve the history of transactions involving reward
 * points for subscribers. It extends RewardPointsStatementLocalServiceBaseImpl to utilize
 * common functionality provided by the base implementation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.RewardPointsStatement", service = AopService.class)
public class RewardPointsStatementLocalServiceImpl extends RewardPointsStatementLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil</
     * code>.
     */

    /**
     * Records the history of reward points transactions for a subscriber without a
     * payment reference. This method captures details about the reward points earned or
     * redeemed, the associated subscriber, comments regarding the transaction, the type
     * of transaction, and the name of the offer related to the transaction.
     *
     * @param rewardPoint the number of reward points to record in the history
     * @param subscriberIndex the unique index of the subscriber for whom the points are
     *            recorded
     * @param comments additional comments about the transaction
     * @param transactionType the type of transaction (e.g., 'earn', 'redeem')
     * @param offerName the name of the offer associated with this transaction
     * @throws SystemException if there is a problem accessing the system's storage to
     *             record the history
     *
     * @AIGeneratedComment.
     */
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws SystemException
    {
        createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName, 0);
    }


    /**
     * Records the history of reward points transactions for a subscriber. This method
     * captures details about the reward points earned or redeemed, the associated
     * subscriber, comments regarding the transaction, the type of transaction, the name
     * of the offer related to the transaction, and a payment reference number.
     *
     * @param rewardPoint the number of reward points to record in the history
     * @param subscriberIndex the unique index of the subscriber for whom the points are
     *            recorded
     * @param comments additional comments about the transaction
     * @param transactionType the type of transaction (e.g., 'earn', 'redeem')
     * @param offerName the name of the offer associated with this transaction
     * @param paymentNumber a reference number for the payment associated with this
     *            transaction
     * @throws SystemException if there is a problem accessing the system's storage to
     *             record the history
     *
     * @AIGeneratedComment.
     */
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
