package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


/**
 * The ReferralNotificationExecutor class is responsible for executing the notification
 * process for users who have made referrals.
 *
 * It implements the Runnable interface, enabling it to be executed by a thread. The class
 * is designed to handle the task of validating referral counts and sending notifications
 * to users who are entitled to discounts according to the referral program's policy.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ReferralNotificationExecutor implements Runnable
{

    private final String REFERRAL_SUB_LIST_QUERY_ID = "REFERRAL_SUBSCRIBER.LIST";
    private final String REFERRAL_REFERRED_LIST_QUERY_ID = "REFERRAL_REFERRED_AMOUNT.LIST";
    private final Log LOGGER = LogFactoryUtil.getLog(this.getClass());
    private int offset, limit;
    private long companyId;


    /**
     * Constructs a new ReferralNotificationExecutor with specified index range. This
     * constructor initializes the executor with a range of indices to process, allowing
     * for segmented processing of users in a larger list.
     *
     * @param startIndex The starting index of the user list to process.
     * @param endIndex The ending index of the user list to process.
     *
     * @AIGeneratedComment.
     */
    public ReferralNotificationExecutor(int startIndex, int endIndex, long companyId)
    {
        super();
        this.offset = startIndex;
        this.limit = endIndex;
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when the executor is started. This method
     * orchestrates the process of fetching subscribers, validating their referral status,
     * and sending notifications if applicable.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            fetchSubscribersForReferralNotification();
        }
        finally
        {
            this.offset = 0;
            this.limit = 0;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Fetches the list of subscribers eligible for referral notifications. This method is
     * responsible for identifying users who have participated in the referral program and
     * determining if they are eligible to receive a notification based on their referral
     * count.
     *
     * @AIGeneratedComment.
     */
    private void fetchSubscribersForReferralNotification()
    {
        // Get all subscribers eligible for referral bonus.
        // The number of users fetched is determined by the calling class passing the
        // offset, limit remains constant.
        String query = SqlQueriesUtil.getInstance().getQuery(REFERRAL_SUB_LIST_QUERY_ID);
        try
        {
            List<Object> subscribersList = (List<Object>) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
            LOGGER.debug("Subscribers Count : " + subscribersList.size() + " Offset:Limit : " + offset + ":" + limit);
            for (Object subscriber : subscribersList)
            {
                String userId = String.valueOf(subscriber);
                LOGGER.debug("User Id :" + userId);
                fetchDiscountPolicyForReferralNotification(userId);
            }
        }
        catch (SystemException e)
        {
            LOGGER.error("Error while fetching subscribers list");
            LOGGER.error(e.getMessage());
        }
    }


    /**
     * Retrieves the discount policies associated with a referral notification for a
     * specific user. This method queries the database or relevant service to find
     * applicable discount policies based on the user's referral activity.
     *
     * @param userId The identifier of the user for whom to fetch discount policies.
     *
     * @AIGeneratedComment.
     */
    private void fetchDiscountPolicyForReferralNotification(String userId)
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userId);
            int referralCount = subscriber.getReferralCount();
            LOGGER.debug("Referal Count : " + referralCount);
            // Process for discount policy allocated to the billing policy assigned to
            // subscriber.
            long billingPolicyIdx = subscriber.getBillingPolicyIndex();
            BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIdx);
            String bpDiscountPolicyIdx = billingPolicy.getDiscountPolicyIndexes();
            if (StringUtils.isNotEmpty(bpDiscountPolicyIdx))
            {
                boolean isNotificationSent = validateAndSendNotification(subscriber.getPrimaryKey(), referralCount, bpDiscountPolicyIdx);
                if (isNotificationSent)
                {
                    // increment counter after sending notification
                    int notificationCount = subscriber.getReferralBonusNotification();
                    notificationCount++;
                    subscriber.setReferralBonusNotification(notificationCount);
                    SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                }
            }
        }
        catch (SystemException | PortalException e)
        {
            LOGGER.error("Error while fetching data from database :" + e.getMessage());
        }
        catch (NumberFormatException | AlepoRollBackException e)
        {
            LOGGER.error("Error while saving data to database :" + e.getMessage());
        }
        catch (ParseException e)
        {
            LOGGER.error("Error while parsing offer details :" + e.getMessage());
        }
    }


    /**
     * Validates the referral count for a given user and sends a notification if the
     * criteria are met. This method checks if the user's referral count meets the
     * required threshold and sends a discount notification based on the provided discount
     * policy identifiers.
     *
     * @param userIdx The index of the user to validate.
     * @param referralCount The number of referrals made by the user.
     * @param discountPolicyIdxs Comma-separated string of discount policy identifiers.
     * @return True if the notification was sent successfully, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateAndSendNotification(long userIdx, int referralCount, String discountPolicyIdxs)
            throws NumberFormatException, PortalException, SystemException, ParseException
    {
        boolean isNotificationSent = false;
        String discountPolicyIdxArray[] = discountPolicyIdxs.split(",");
        for (String disountPolicyIdx : discountPolicyIdxArray)
        {
            DiscountPolicies discountPolicy = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.valueOf(disountPolicyIdx));
            // Process only if the discount policy of active, if of type 'Referral' and
            // the subscribers referral count is greater than the threshold defined in
            // discount policy
            if (discountPolicy.getActive() && discountPolicy.getType() == 1 && discountPolicy.getReferralCount() <= referralCount)
            {
                double referalAmount = 0;
                // Get payment balance for all the subscribers that are referred by user.
                String query = SqlQueriesUtil.getInstance().getQuery(REFERRAL_REFERRED_LIST_QUERY_ID);
                query = query.replace("REFERRERID", String.valueOf(userIdx));
                List<Object> balances = (List<Object>) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10000);
                // perform summation of all referred subscribers payment balance
                if (CollectionUtils.isNotEmpty(balances))
                {
                    for (Object balance : balances)
                    {
                        if (balance != null)
                        {
                            referalAmount += Double.valueOf(balance.toString());
                        }
                    }
                }
                LOGGER.debug("Referal Amount:" + referalAmount);
                // if sum of referred subscribers payment balance is greater than the
                // minimum
                // revenue in discount policy,
                // than send notification.
                if (Math.abs(referalAmount) >= discountPolicy.getMinReferralRevenue())
                {
                    SubscriberDetail sd = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIdx);
                    String discount, offer = null;
                    // check if we need to apply percent or flat discount.
                    if (!discountPolicy.getIgnoreInvoiceTotal())
                    {
                        discount = String.valueOf(discountPolicy.getPercentDiscount()) + "%";
                    }
                    else
                    {
                        String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants",
                                "CurrencySymbol");
                        discount = currencySymbol + " " + String.valueOf(discountPolicy.getFixedDiscount());
                    }
                    if (StringUtils.isNotEmpty(discountPolicy.getOfferDetails()))
                    {
                        JSONParser parser = new JSONParser();
                        org.json.simple.JSONObject offerDetails = (org.json.simple.JSONObject) parser.parse(discountPolicy.getOfferDetails());
                        offer = "and " + offerDetails.get("name");
                    }
                    LOGGER.debug("Sending Notification");
                    DelegateContext ctx = new DelegateContext();
                    ctx.setOperationCode("referralBonusNotification");
                    ctx.setValue("subscribername", sd.getFirstName());
                    ctx.setValue("discount", discount);
                    ctx.setValue("offer", offer);
                    ctx.setValue("email", sd.getEmail());
                    ctx.setValue("mobile", sd.getMobile());
                    DelegateResponse response = DelegateHandler.getInstance().process(ctx);
                    LOGGER.debug("Response:" + response);
                    isNotificationSent = true;
                }
            }
        }
        return isNotificationSent;
    }
}
