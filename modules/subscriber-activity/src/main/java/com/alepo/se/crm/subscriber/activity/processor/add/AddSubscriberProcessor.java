/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.add;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryManagementUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberAccountState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Processor perform add subscriber and subscriber details.
 * 
 * @author alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new adds the subscriber processor.
     * 
     * @throws Exception the exception
     */
    public AddSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * 
     * The processRequest method create the subscriber record and persist it to database.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            processAuthenticationDetails(ctx);
            Plan plan = PlanLocalServiceUtil.getPlan((String) ctx.getKeyparamMap().get("productName"));
            if (plan == null)
            {
                throw new NoSuchPlanException();
            }
            plan.validatePlanForPurchase();
            plan.checkIfBillingPolicyIsWithdrawn();
            Subscriber subscriber = (Subscriber) UIHelper.getObject(ctx.getKeyparamMap(), SubscriberImpl.class);
            if (ctx.getKeyparamMap().containsKey("subscriberIndex"))
            {
                subscriber.setSubscriberIndex(Long.parseLong((String) ctx.getKeyparamMap().get("subscriberIndex")));
            }
            else
            {
                subscriber.setSubscriberIndex(CounterLocalServiceUtil.increment(Subscriber.class.getName(), 1));
            }
            if (ctx.getKeyparamMap().containsKey("parentSubscriberId"))
            {
                String parentSubscriberId = String.valueOf(ctx.getValue("parentSubscriberId"));
                subscriber.checkForUnapprovedParent(parentSubscriberId);
                Subscriber parentSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("parentSubscriberId"));
                ctx.setValue("mbrUserIndex", parentSubscriber.getSubscriberIndex());
            }
            setRefrredSubscriberIndex(ctx, subscriber);
            subscriber.activateAccountAndSetDates(plan);
            // In Subscriber on-boarding journey, register subscriber in payment pending
            // state if required parameters are received
            checkPaymentPendingForOnboarding(ctx, subscriber);
            // Validate if same tag is set multiple times
            if (ctx.containsKey("tags"))
            {
                validateTags(ctx.getStringValue("tags"), response);
            }
            // subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);
            SubscriberDetail subscriberDetail = (SubscriberDetail) UIHelper.getObject(ctx.getKeyparamMap(), SubscriberDetailImpl.class);
            boolean paymentResponsible = subscriberDetail.getMbrUserIndex() > 0
                    ? GetterUtil.getBoolean(String.valueOf(ctx.getValue("paymentResponsible")))
                    : true;
            subscriberDetail.setPaymentResponsible(paymentResponsible);
            subscriberDetail.setUserIndex(subscriber.getSubscriberIndex());
            if (subscriber.getAccountStatus() == SubscriberAccountState.UNAPPROVED.getIntValue())
            {
                subscriberDetail.setNewUser(1);
            }
            if (ctx.containsKey("gender") && !StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
            {
                validateGender(ctx.getStringValue("gender"), subscriberDetail);
            }
            // SubscriberDetailLocalServiceUtil.addSubscriberDetail(subscriberDetail);
            logger_.info("Subscriber added with subscriber ID  " + subscriber.getSubscriberId() + " and subscriber index "
                    + subscriber.getSubscriberIndex());
            // set success response with required parameters
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            response.setValue(Subscriber.class.getName(), subscriber);
            response.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            response.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            response.setValue("newObject", subscriber);
            ctx.setValue("gender", subscriberDetail.getGender());
            PasswordHistoryManagementUtil.addSubscriberPasswordHistory(subscriber.getSubscriberIndex(), ctx.getStringValue("password"));
        }
        catch (LicenseValidationException le)
        {
            logger_.error(le.getMessage());
            logger_.trace(le);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER, le.getMessage());
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatus(ae);
        }
        catch (NoSuchPlanException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_SUCH_PLAN_EXIST);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            if (e.getCause() instanceof com.liferay.portal.kernel.dao.orm.ORMException && e.getMessage().contains("Duplicate entry"))
            {
                response.setStatusKey(ctx.getOperationCode(), "DUPLICATE_SUBSCRIBER_ID");
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
            }
        }
        catch (PortalException pe)
        {
            logger_.error(pe);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
        }
        catch (AlepoRollBackException ae)
        {
            logger_.error(ae);
            response.setStatus(ctx.getOperationCode(), ae);
        }
        return response;
    }


    private String getKeyByValue(Map<String, String> map, String value)
    {
        // TODO Auto-generated method stub
        for (Map.Entry<String, String> entry : map.entrySet())
        {
            if (value.equalsIgnoreCase(entry.getValue().toLowerCase()))
            {
                return entry.getKey();
            }
        }
        return null;
    }


    private void checkPaymentPendingForOnboarding(DelegateContext ctx, Subscriber subscriber)
    {
        if (ctx.containsKey("accountStatus") && ctx.containsKey("userActive"))
        {
            int accountStatus = GetterUtil.getInteger(ctx.getStringValue("accountStatus"), 0);
            boolean userActive = GetterUtil.getBoolean(ctx.getStringValue("userActive"), false);
            subscriber.setAccountStatus(accountStatus);
            subscriber.setUserActive(userActive);
        }
    }


    private void setRefrredSubscriberIndex(DelegateContext ctx, Subscriber subscriber)
    {
        if (!ctx.getKeyparamMap().containsKey("referredByUserIndex") && ctx.getKeyparamMap().containsKey("referredByUserId"))
        {
            try
            {
                Subscriber referredSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("referredByUserId"));
                subscriber.setReferredByUserIndex((int) referredSubscriber.getSubscriberIndex());
                ctx.setValue("referredByUserIndex", referredSubscriber.getSubscriberIndex());
            }
            catch (PortalException | SystemException e)
            {
                logger_.warn("Referred By Subscriber not found with subscriber ID :" + ctx.getStringValue("referredByUserId"));
            }
        }
    }


    /**
     * auto generates subscriberid and password if not passed in the context
     * 
     * @param ctx
     */
    private void processAuthenticationDetails(DelegateContext ctx)
    {
        String generateAutoSubscriberId = StringPool.BLANK;
        if (!ctx.containsKey("subscriberId"))
        {
            generateAutoSubscriberId = SubscriberLocalServiceUtil.generateAutoSubscriberId(ConfUtil.get("AutoSubscriberID"), true);
            ctx.setValue("subscriberId", generateAutoSubscriberId);
        }
        if (!ctx.containsKey("password"))
        {
            if (generateAutoSubscriberId.isEmpty())
            {
                generateAutoSubscriberId = SubscriberLocalServiceUtil.generateAutoSubscriberId(ConfUtil.get("AutoSubscriberID"), true);
            }
            ctx.setValue("password", generateAutoSubscriberId);
        }
    }


    private void validateTags(String tags, DelegateResponse response) throws AlepoRollBackException
    {
        logger_.info("Validating tags:" + tags);
        Stream<String> stream = Stream.of(tags.split(","));
        Set<String> items = new HashSet<>();
        if (stream.filter(n -> !items.add(n)).collect(Collectors.toSet()).size() > 0)
        {
            logger_.error("Same tag is set multiple times to the subscriber.");
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_DUPLICATE_SUBSCRIBER_TAGS);
        }
    }


    private void validateGender(String gender, SubscriberDetail userDetail) throws AlepoRollBackException
    {
        Map<String, String> userGenderMap = ConfUtil.getInstance().getConfiguration("admin", "", "UserGender");
        String key = getKeyByValue(userGenderMap, gender);
        if (!StringUtils.isEmpty(gender) && gender != null && key == null)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_GENDER_PROVIDED);
        }
        else
        {
            if (key != null)
            {
                userDetail.setGender(Integer.valueOf(key));
            }
        }
    }
}