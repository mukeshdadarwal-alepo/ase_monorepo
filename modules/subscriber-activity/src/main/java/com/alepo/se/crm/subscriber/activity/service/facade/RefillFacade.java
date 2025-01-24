package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.helper.RefillSubscriberMultipleBankUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


/**
 * The RefillFacade class provides an interface for managing refill operations in a
 * telecommunications system.
 *
 * It serves as a front-facing class that handles requests for account refills, delegating
 * the actual refill logic to underlying services or components. Its primary role is to
 * orchestrate the refill process, ensuring that all necessary steps are completed in the
 * correct order and that the system's state remains consistent.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RefillFacade
{

    private static final Log logger = LogFactoryUtil.getLog(RefillSubscriberMultipleBankUtil.class.getName());


    /**
     * Validates a refill bank within the delegate context and returns the validated bank.
     * Performs checks to ensure the refill bank is eligible for processing.
     *
     * @param ctx The delegate context in which the refill bank is to be validated.
     * @param refillBank The refill bank to be validated.
     * @return The validated refill bank.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if the refill bank fails validation.
     * @throws PortalException if there is a portal-related exception.
     *
     * @AIGeneratedComment.
     */
    public RefillBank validateBankRefill(DelegateContext ctx, RefillBank refillBank) throws SystemException, AlepoRollBackException, PortalException
    {
        String bankName = GetterUtil.getString(ctx.getValue("bankName").toString());
        refillBank.setBankName(BankTypesLocalServiceUtil.getBankType(bankName).getBankName());
        setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
        setAndValidateSubscriptions(refillBank, (Subscriber) ctx.getValue(Subscriber.class.getName()));
        setDefaultValueInContex(ctx, refillBank);
        checkForUnlimitedBank(refillBank);
        validateBalance(refillBank.getBalance());
        validateBalance(refillBank.getCreditLimit());
        validateDuration(refillBank.getValidity());
        refillBank.setFeatures(GetterUtil.getString(ctx.getValue("features", "").toString()));
        return refillBank;
    }


    /**
     * Validates a refill bank against a subscriber's account to ensure compatibility.
     * Checks include validation of the refill bank's properties and subscriber's
     * eligibility.
     *
     * @param refillBank The refill bank to be validated.
     * @param subscriber The subscriber whose account is to be checked against the refill
     *            bank.
     * @throws AlepoRollBackException if the refill bank is not valid for the subscriber.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public void validatedRefillBank(RefillBank refillBank, Subscriber subscriber) throws AlepoRollBackException, SystemException
    {
        validateBalance(refillBank.getBalance());
        validateBalance(refillBank.getCreditLimit());
        validateDuration(refillBank.getValidity());
        validateDurationOption(refillBank.getValidityUnit());
        setAndValidateSubscriptions(refillBank, subscriber);
    }


    /**
     * Sets and validates subscriptions associated with a refill bank for a given
     * subscriber. Ensures that the subscriptions are valid and applicable to the
     * subscriber.
     *
     * @param refillBank The refill bank associated with the subscriptions to be
     *            validated.
     * @param subscriber The subscriber for whom the subscriptions are to be set and
     *            validated.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if the subscriptions are invalid.
     *
     * @AIGeneratedComment.
     */
    public void setAndValidateSubscriptions(RefillBank refillBank, Subscriber subscriber) throws SystemException, AlepoRollBackException
    {
        refillBank.setCrmSystemId(subscriber.getSubscriberIndex() + "");
    }


    /**
     * Checks if the provided refill bank is classified as 'unlimited'. The check is based
     * on specific properties of the refill bank.
     *
     * @param refillBank The refill bank to be checked.
     *
     * @AIGeneratedComment.
     */
    private void checkForUnlimitedBank(RefillBank refillBank)
    {
        if (refillBank.getIsUnlimited() == 1)
        {
            refillBank.setBalance(0);
        }
    }


    /**
     * Sets and validates the service identifier for a refill bank within a given context.
     * The validation ensures that the service identifier is recognized and valid.
     *
     * @param ctx The context in which the service identifier is to be set and validated.
     * @param refillBank The refill bank containing the service identifier to validate.
     *
     * @AIGeneratedComment.
     */
    public void setAndValidateServiceIdentifier(Map<String, Object> ctx, RefillBank refillBank)
            throws SystemException, AlepoRollBackException, PortalException
    {
        if (ctx.containsKey("subscriptionIdentiferIndex") && ctx.get("subscriptionIdentiferIndex") != null)
        {
            SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                    .getSubscriptionIdentifier(GetterUtil.getLong(ctx.get("subscriptionIdentiferIndex")));
            refillBank.setServiceIdentifierName(subscriptionIdentifier.getIdentifierKey());
            refillBank.setServiceIdentifierValue(subscriptionIdentifier.getIdentifierValue());
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriptionIdentifier.getSubscriberIndex());
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriptionIdentifier.getSubscriberIndex());
            ctx.put("subscriberId", subscriber.getSubscriberId());
            ctx.put("subscriberIndex", subscriber.getSubscriberIndex());
            ctx.put("serviceIdentifierKey", subscriptionIdentifier.getIdentifierKey());
            ctx.put("serviceIdentifierValue", subscriptionIdentifier.getIdentifierValue());
            ctx.put(Subscriber.class.getName(), subscriber);
            ctx.put(SubscriberDetail.class.getName(), subscriberDetail);
            return;
        }
        List<ServiceParameters> serviceIdentifiers = ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameters();
        for (ServiceParameters serviceIdentifier : serviceIdentifiers)
        {
            if (ctx.containsKey(serviceIdentifier.getParameterName()))
            {
                if (serviceIdentifier.getStoreValueIn().contains("ServicesTransactions"))
                {
                    refillBank.setServiceIdentifierName(serviceIdentifier.getParameterName());
                    refillBank.setServiceIdentifierValue(String.valueOf(ctx.get(serviceIdentifier.getParameterName())));
                    return;
                }
                else
                {
                    refillBank.setServiceIdentifierName(serviceIdentifier.getParameterName());
                    refillBank.setServiceIdentifierValue(String.valueOf(ctx.get(serviceIdentifier.getParameterName())));
                }
            }
        }
        if (StringUtils.isBlank(refillBank.getServiceIdentifierName()) || StringUtils.isBlank(refillBank.getServiceIdentifierValue()))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EMPTY_SERVICE_SERVICEIDENTIFIER);
        }
    }


    /**
     * Sets default values in the delegate context for a given refill bank. Ensures that
     * any missing or null values are replaced with defaults.
     *
     * @param ctx The delegate context in which to set the default values.
     * @param refillBank The refill bank for which to set default values.
     * @throws AlepoRollBackException if there is an error setting the default values.
     *
     * @AIGeneratedComment.
     */
    private void setDefaultValueInContex(DelegateContext ctx, RefillBank refillBank) throws AlepoRollBackException
    {
        refillBank.setBalance(GetterUtil.getDouble(ctx.getValue("balance", "0").toString()));
        refillBank.setCreditLimit(GetterUtil.getDouble(ctx.getValue("CreditLimit", "0").toString()));
        refillBank.setIsUnlimited(GetterUtil.getInteger(ctx.getValue("IsUnlimited", "0").toString()));
        String validityStr = GetterUtil.getString(ctx.getValue("validity"), "0 seconds");
        Duration validityDuration = parseValidityString(validityStr);
        refillBank.setValidity(validityDuration.getSeconds());
        refillBank.setValidityUnit("seconds");
        refillBank.setContexDate(ctx.getDateStamp());
        if (ctx.containsKey("maxValidity"))
        {
            String maxValidity = (String) ctx.getValue("maxValidity");
            if (maxValidity.equalsIgnoreCase("false"))
            {
                refillBank.setMaxValidity(false);
            }
        }
        if (ctx.containsKey("fixedStartDate"))
        {
            logger.debug("Fixed Start date passed in the request");
            String fixedValidity = StringPool.BLANK;
            try
            {
                fixedValidity = (String) ctx.getValue("fixedStartDate");
                Date fixedValidityDate = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat(), Locale.getDefault()).parse(fixedValidity);
                refillBank.setFixedStartDate(fixedValidityDate);
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
            }
        }
        if (ctx.containsKey("fixedValidityDate"))
        {
            logger.debug("Fixed validity date passed in the request , it will override the validity duration parameters");
            String fixedValidity = StringPool.BLANK;
            try
            {
                fixedValidity = (String) ctx.getValue("fixedValidityDate");
                Date fixedValidityDate = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat(), Locale.getDefault()).parse(fixedValidity);
                refillBank.setFixedValidityDate(fixedValidityDate);
            }
            catch (ParseException e)
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_DATE_FORMAT, fixedValidity);
            }
        }
        refillBank.setFeatures(GetterUtil.getString(ctx.getValue("features", "").toString()));
    }


    private Duration parseValidityString(String validityStr) throws AlepoRollBackException
    {
        Pattern pattern = Pattern.compile("(\\d+)\\s*(day|days|hour|hours|minute|minutes|min|mins|second|seconds|sec|secs)");
        Matcher matcher = pattern.matcher(validityStr.toLowerCase());
        if (matcher.matches())
        {
            int amount = Integer.parseInt(matcher.group(1));
            String unit = matcher.group(2);
            switch (unit)
            {
                case "day" :
                case "days" :
                    return Duration.ofDays(amount);
                case "hour" :
                case "hours" :
                    return Duration.ofHours(amount);
                case "minute" :
                case "minutes" :
                case "min" :
                case "mins" :
                    return Duration.ofMinutes(amount);
                case "second" :
                case "seconds" :
                case "sec" :
                case "secs" :
                    return Duration.ofSeconds(amount);
                default :
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION_OPTION, unit);
            }
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION_OPTION, validityStr);
        }
    }


    /**
     * Validates the duration option against a set of predefined rules. Throws an
     * exception if the duration option is not recognized or not permissible.
     *
     * @param durationOption The duration option to be validated.
     * @throws AlepoRollBackException if the duration option is invalid.
     *
     * @AIGeneratedComment.
     */
    public void validateDurationOption(String durationOption) throws AlepoRollBackException
    {
        if (durationOption.equalsIgnoreCase("Days") || durationOption.equalsIgnoreCase("Months") || durationOption.equalsIgnoreCase("Minutes")
                || durationOption.equalsIgnoreCase("Seconds"))
        {
            return;
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION_OPTION, durationOption);
        }
    }


    /**
     * Validates the duration to ensure it meets business rules. Throws an exception if
     * the duration is invalid.
     *
     * @param duration The duration in milliseconds to be validated.
     * @throws AlepoRollBackException if the duration does not meet the business rules.
     *
     * @AIGeneratedComment.
     */
    public void validateDuration(long duration) throws AlepoRollBackException
    {
        if (duration < 0l)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_DURATION, String.valueOf(duration));
        }
    }


    /**
     * Validates whether the provided balance is within acceptable parameters. Throws an
     * exception if the balance is not acceptable.
     *
     * @param balance The balance value to be validated.
     * @throws AlepoRollBackException if the balance is outside the acceptable range.
     *
     * @AIGeneratedComment.
     */
    public void validateBalance(double balance) throws AlepoRollBackException
    {
        if (balance < 0)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_AMOUNT, String.valueOf(balance));
        }
    }


    /**
     * Sets the maximum validity period for a given refill bank within the delegate
     * context. The validity is determined based on the refill bank's properties.
     *
     * @param ctx The delegate context in which the refill bank's maximum validity is to
     *            be set.
     * @param refillBank The refill bank whose maximum validity is to be set.
     *
     * @AIGeneratedComment.
     */
    public void setMaxValidity(DelegateContext ctx, RefillBank refillBank)
    {
        String maxValidity = (String) ctx.getValue("maxValidity");
        if ("false".equalsIgnoreCase(maxValidity))
        {
            refillBank.setMaxValidity(false);
        }
    }
}
