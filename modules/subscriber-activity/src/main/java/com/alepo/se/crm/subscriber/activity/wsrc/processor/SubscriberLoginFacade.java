/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.CustomerPasswordPolicyDurationUnitEnum;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.CollectionUtils;


/**
 * The class SubscriberLoginFacade allows to perform the login operations on a subscriber.
 */
public class SubscriberLoginFacade
{

    /** The Constant logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(SubscriberLoginFacade.class.getName());
    private static final String ERROR_OCCURED = "Error occured while authenticating :";
    private static final String DATETIMEFORMAT = "yyyy-MM-dd HH:mm:ss.S";
    /** The operation. */
    private final String operation;
    /** The ctx. */
    private final DelegateContext ctx;
    CustomerPasswordPolicy customerPasswordPolicy = null;


    /**
     * Instantiates a new subscriber login facade.
     * 
     * @param ctx the ctx
     */
    public SubscriberLoginFacade(DelegateContext context)
    {
        this.ctx = context;
        this.operation = ctx.getOperationCode();
    }


    /**
     * Processes the login.
     * 
     * @return the delegate response
     */
    public DelegateResponse processLogin()
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
            if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
            {
                customerPasswordPolicy = customerPasswordPolicyList.get(0);
                logger_.debug("Lockout Enabled:" + customerPasswordPolicy.getLockout() + " Retries:" + customerPasswordPolicy.getRetryAttempts()
                        + " Lockout Duration:" + customerPasswordPolicy.getLockoutDuration() + " Lockout Duration Units:"
                        + CustomerPasswordPolicyDurationUnitEnum.nameForValue(customerPasswordPolicy.getLockoutDurationUnit()));
            }
            // validating if subscriber is eligible to login
            JSONObject obj = new JSONObject();
            Subscriber subscriber = validateSubscriberLogin();
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            boolean enableAutoLockout = customerPasswordPolicy.getLockout();
            logger_.info("enableAutoLockout:" + enableAutoLockout);
            if (getAllowLoginAttempt(subscriber, enableAutoLockout))
            {
                if ((ctx.containsKey("password") && subscriber.getPassword().equals(GetterUtil.getString(String.valueOf(ctx.getValue("password")))))
                        || ((ctx.containsKey("pin") && ctx.containsKey("deviceToken"))
                                && (subscriber.getPin().equalsIgnoreCase(encryptPIN(ctx.getStringValue("pin"))) && subscriber.getDeviceToken()
                                        .equalsIgnoreCase(GetterUtil.getString(String.valueOf(ctx.getValue("deviceToken"))))))
                        || isSwitchAccountRequest())
                {
                    try
                    {
                        Date expiryDate = null;
                        String passwordPin = "Password/PIN";
                        if (ctx.containsKey("password") && !StringUtils.isEmpty(subscriber.getPasswordExpiry()))
                        {
                            logger_.debug("PASSWORD EXPIRY:" + subscriber.getPasswordExpiry());
                            expiryDate = new SimpleDateFormat(DATETIMEFORMAT).parse(subscriber.getPasswordExpiry());
                            passwordPin = "password";
                        }
                        else if (ctx.containsKey("pin") && !StringUtils.isEmpty(subscriber.getPinExpiry()))
                        {
                            logger_.debug("PIN EXPIRY:" + subscriber.getPinExpiry());
                            expiryDate = new SimpleDateFormat(DATETIMEFORMAT).parse(subscriber.getPinExpiry());
                            passwordPin = "PIN";
                        }
                        if (expiryDate != null && expiryDate.compareTo(new Date()) == -1)
                        {
                            logger_.error(passwordPin + " expired");
                            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PASSWORD_PIN_EXPIRED, passwordPin);
                            return response;
                        }
                    }
                    catch (ParseException e)
                    {
                        logger_.error("Password/ PIN expiry date is not is correct format", e);
                    }
                    logger_.debug("Lock Out ---------" + subscriber.getLockout());
                    logger_.debug("Get Lockout Time : " + subscriber.getLockoutTime());
                    subscriber.setLockoutCount(0);
                    subscriber.setLockout(false);
                    subscriber.setLockoutTime(null);
                    subscriber.setLockOutReason("");
                    subscriber.setLastLoginTime(ctx.getDateStamp());
                    if (subscriber.getFirstLogon() == null)
                    {
                        subscriber.setFirstLogon(ctx.getDateStamp());
                    }
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                }
                else
                {
                    setSubscriberLockOut(enableAutoLockout, subscriber);
                    if (!subscriber.getLockout() || (subscriber.getLockoutTime() != null && subscriber.getLockoutTime().before(new Date())))
                    {
                        String retryAttempts = String.valueOf((customerPasswordPolicy.getRetryAttempts() - subscriber.getLockoutCount()));
                        obj.put("value", retryAttempts);
                        obj.put("message", LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_WSC_AUTHENTICATION_FAILURE));
                        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_WSC_AUTH_FAILURE, obj.toString());
                    }
                    else
                    {
                        long remainingLockoutTime = remaingLockoutTime(subscriber.getLockoutTime());
                        obj.put("value", remainingLockoutTime);
                        obj.put("message", LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_WSC_ACCOUNT_LOCKED));
                        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_WSC_AUTH_FAILURE, obj.toString());
                    }
                    logger_.info("Invalid Username or password!!!");
                }
            }
            else
            {
                long remainingLockoutTime = remaingLockoutTime(subscriber.getLockoutTime());
                obj.put("value", remainingLockoutTime);
                obj.put("message", LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_ACCOUNT_LOCKED));
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_WSC_AUTH_FAILURE, obj.toString());
                logger_.debug("Account Locked. Please Contact the Administrator. ");
            }
            if (ctx.containsKey("pushNotificationToken") && StringUtils.isNotBlank(ctx.getStringValue("pushNotificationToken")))
            {
                String newPushToken = ctx.getStringValue("pushNotificationToken");
                String oldPushToken = subscriber.getPushNotificationToken();
                if (null == oldPushToken || StringUtils.isBlank(oldPushToken))
                {
                    logger_.info("Subscriber push notification token is empty. So we set new push token.");
                    subscriber.setPushNotificationToken(newPushToken);
                }
                else if (null != oldPushToken && StringUtils.isNotBlank(oldPushToken))
                {
                    if (!oldPushToken.equals(newPushToken))
                    {
                        logger_.info("Existing subscriber push notification token is OLD. So we set new push token.");
                        subscriber.setPushNotificationToken(newPushToken);
                    }
                }
                subscriber.setPushNotificationToken(ctx.getStringValue("pushNotificationToken"));
            }
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            ctx.setValue("newObject", subscriber);
            return response;
        }
        catch (SystemException | NumberFormatException | PortalException | JSONException e)
        {
            logger_.error(ERROR_OCCURED + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException ae)
        {
            response.setStatus(ae);
        }
        return response;
    }


    /**
     * Returns the lock out duration.
     * 
     * @return the lock out duration
     */
    private int getLockOutDuration()
    {
        int lockoutDurationMin = customerPasswordPolicy.getLockoutDuration();
        if (customerPasswordPolicy.getLockoutDurationUnit() == CustomerPasswordPolicyDurationUnitEnum.HOURS.value)
        {// If in hours
            lockoutDurationMin = lockoutDurationMin * 60;
        }
        return lockoutDurationMin;
    }


    /**
     * Validates the subscriber login.
     * 
     * @param subscriber the subscriber
     * @throws AlepoCustomException the alepo custom exception
     * @throws AlepoRollBackException
     */
    private Subscriber validateSubscriberLogin() throws AlepoCustomException, AlepoRollBackException, SystemException, PortalException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        boolean isSwitchAccount = false;
        boolean parentSelfCareEnabled = false;
        if (isSwitchAccountRequest())
        {
            isSwitchAccount = true;
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            if (ctx.containsKey("parentSubscriberId"))
            {
                Subscriber parentSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("parentSubscriberId"));
                parentSelfCareEnabled = parentSubscriber.getEnableSelfCare();
                if ((long) subscriberDetail.getMbrUserIndex() != parentSubscriber.getSubscriberIndex())
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
                }
            }
            else if (ctx.containsKey("childSubscriberId"))
            {
                parentSelfCareEnabled = subscriber.getEnableSelfCare();
                SubscriberDetail childSubscriberDetail = SubscriberDetailLocalServiceUtil
                        .getSubscriberDetails(ctx.getStringValue("childSubscriberId"));
                if ((long) childSubscriberDetail.getMbrUserIndex() != subscriber.getSubscriberIndex())
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
                }
            }
        }
        if (subscriber == null)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        DelegateResponse response = SubscriberUtil.validateSubcriberStateForSelfcare(ctx, subscriber);
        if (response.getStatusCode() == 110100095)
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_OPERATION_NOT_ALLOWED_ACCOUNT_IS_DEACTIVATED);
        }
        else if (response.getStatusCode() != 0l)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
        }
        else if ((isSwitchAccount && !parentSelfCareEnabled) || (!isSwitchAccount && !subscriber.getEnableSelfCare()))
        {
            throw new AlepoCustomException(operation, SubscriberManagementErrorKeys.KEY_SELFCARE_NOT_ACCESSIBLE);
        }
        return subscriber;
    }


    private boolean isSwitchAccountRequest()
    {
        return (ctx.containsKey("switchAccount") && ctx.containsKey("subscriberId")
                && (ctx.containsKey("parentSubscriberId") || ctx.containsKey("childSubscriberId")));
    }


    /**
     * Sets the subscriber lock out.
     * 
     * @param enableAutoLockout the enable auto lockout
     * @param subscriber the subscriber
     * @param objMap the obj map
     */
    private void setSubscriberLockOut(boolean enableAutoLockout, Subscriber subscriber)
    {
        int lockoutDurationMin = getLockOutDuration();
        Date lockTime = Date.from(LocalDateTime.now().plusMinutes(lockoutDurationMin).atZone(ZoneId.systemDefault()).toInstant());
        int lockoutRetries = customerPasswordPolicy.getRetryAttempts();
        int lockoutCount = subscriber.getLockoutCount();
        if (enableAutoLockout)
        {
            logger_.info("LOCKOUT COUNT======" + lockoutCount);
            if (lockoutCount == 0)
            {
                lockoutCount = 1;
                subscriber.setLockoutCount(lockoutCount);
            }
            else
            {
                if (lockoutCount < lockoutRetries - 1)
                {
                    lockoutCount += 1;
                    subscriber.setLockoutCount(lockoutCount);
                }
                else
                {
                    subscriber.setLockout(true);
                    lockoutCount = 0;
                    subscriber.setLockoutCount(lockoutCount);
                    subscriber.setLockoutTime(lockTime);
                    subscriber.setLockOutReason("LoginWSC:101011001");
                    lockoutCount = 0;
                }
            }
        }
    }


    /**
     * Returns the allowed login attempt.
     * 
     * @param subscriber the subscriber
     * @param enableAutoLockout the enable auto lockout
     * @return the allow login attempt
     */
    private boolean getAllowLoginAttempt(Subscriber subscriber, boolean enableAutoLockout)
    {
        boolean allowLoginAttempt = true;
        if (enableAutoLockout && subscriber.getLockout())
        {
            if (subscriber.getLockoutTime() == null || subscriber.getLockoutTime().before(new Date()))
            {
                allowLoginAttempt = true;
            }
            else
            {
                allowLoginAttempt = false;
            }
        }
        return allowLoginAttempt;
    }


    private String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return null;
    }


    private long remaingLockoutTime(Date lockoutTime)
    {
        Date currentDate = new Date();
        long timeDiff = lockoutTime.getTime() - currentDate.getTime();
        long difference_In_Seconds = (timeDiff / 1000) % 60;
        long difference_In_Minutes = (timeDiff / (1000 * 60)) % 60;
        long difference_In_Hours = (timeDiff / (1000 * 60 * 60)) % 24;
        long timeInseconds = difference_In_Seconds + (difference_In_Minutes * 60) + (difference_In_Hours * 60 * 60);
        return timeInseconds;
    }
}
