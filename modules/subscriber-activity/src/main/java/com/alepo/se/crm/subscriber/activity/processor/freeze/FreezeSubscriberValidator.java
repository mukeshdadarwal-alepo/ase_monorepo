package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides validation functionality for subscriber freeze operations. This class extends
 * RequestProcessorAbstract and includes methods to ensure that freeze requests comply
 * with business rules and policies.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FreezeSubscriberValidator extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(FreezeSubscriberValidator.class);


    /**
     * Constructor for FreezeSubscriberValidator. Initializes the validator and may throw
     * an exception if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during validator initialization.
     *
     * @AIGeneratedComment.
     */
    public FreezeSubscriberValidator() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request within the given context and returns a response. This is a
     * protected method that is expected to be implemented by subclasses.
     *
     * @param ctx The context of the request to be processed.
     * @return A DelegateResponse object representing the outcome of the processed
     *         request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            if (!subscriber.hasFreezePolicy())
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FREEZE_POLICY_NOT_DEFINED_OR_DEACTIVATED);
            }
            FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
            String operation = ctx.getOperationCode();
            validateDateParameter(ctx, freezeAccountPolicy, operation);
            checkAnyPendingRequest(subscriber, operation);
            // checkAnyFreezeRequest(subscriber, operation);
            checkMaxRequestInYear(subscriber, operation);
            checkIntervalBetweenFreezeRequest(subscriber, operation);
            if (subscriber.isPrepaid())
            {
                checkSubscriberHaveBalance(subscriber, operation);
            }
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, e.getMessage());
        }
        catch (AlepoCustomException alepoException)
        {
            response.setStatus(alepoException);
        }
        return response;
    }


    /**
     * Validates the date parameters within the context against the freeze account policy.
     * Throws an exception if the date parameters do not adhere to the policy.
     *
     * @param ctx The context containing the date parameters to validate.
     * @param freezeAccountPolicy The freeze account policy to validate against.
     * @param operation The operation that requires date parameter validation.
     * @throws AlepoCustomException if the date parameters are invalid according to the
     *             policy.
     *
     * @AIGeneratedComment.
     */
    private void validateDateParameter(DelegateContext ctx, FreezeAccountPolicy freezeAccountPolicy, String operation) throws AlepoCustomException
    {
        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
        Date startFreezeDate = null;
        Date endFreezeDate = null;
        try
        {
            startFreezeDate = df.parse(ctx.getStringValue("startFreezeDate"));
            endFreezeDate = df.parse(ctx.getStringValue("endFreezeDate"));
        }
        catch (ParseException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_FROMDATE);
        }
        if (startFreezeDate.before(DateUtils.truncate(AjaxHelper.getCurrentDateTime(), Calendar.DATE)))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_FROMDATE);
        }
        if (endFreezeDate.before(DateUtils.truncate(AjaxHelper.getCurrentDateTime(), Calendar.DATE)))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_TODATE);
        }
        if (endFreezeDate.before(startFreezeDate))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_TODATE);
        }
        checkMaxFreezePeriodPolicy(startFreezeDate, endFreezeDate, freezeAccountPolicy, operation);
    }


    /**
     * Checks if the requested freeze period adheres to the freeze account policy. Does
     * not throw an exception but may result in setting policy violation flags.
     *
     * @param startFreezeDate The start date of the requested freeze period.
     * @param endFreezeDate The end date of the requested freeze period.
     * @param freezeAccountPolicy The policy against which the freeze period is checked.
     * @param operation The operation that requires the freeze period policy check.
     *
     * @AIGeneratedComment.
     */
    private void checkMaxFreezePeriodPolicy(Date startFreezeDate, Date endFreezeDate, FreezeAccountPolicy freezeAccountPolicy, String operation)
            throws AlepoCustomException
    {
        if (freezeAccountPolicy == null)
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_CONFIG_PARAM_MISSING);
        }
        int freezePeriod = DateUtil.daysBetween(startFreezeDate, endFreezeDate);
        int maxFreezePeriod = freezeAccountPolicy.getMaxFreezePeriod();
        logger.info("Freeze period " + freezePeriod + " and Max freeze period defined in policy : " + maxFreezePeriod);
        if (freezePeriod > maxFreezePeriod)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MAX_FREEZE_PERIOD_NOT_GREATER_THAN,
                    String.valueOf(maxFreezePeriod));
        }
    }


    /**
     * Checks for any pending requests associated with the subscriber. Throws an exception
     * if there are pending requests.
     *
     * @param subscriber The subscriber to check for pending requests.
     * @param operation The operation that requires the check for any pending requests.
     * @throws AlepoCustomException if there are any pending requests for the subscriber.
     *
     * @AIGeneratedComment.
     */
    private void checkAnyPendingRequest(Subscriber subscriber, String operation) throws AlepoCustomException
    {
        List<FreezeRequests> freezeRequestsList = null;
        try
        {
            freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                    .getSubscriberCurrentYearPendingFreezeRequests(subscriber.getSubscriberIndex());
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        if (freezeRequestsList != null && !freezeRequestsList.isEmpty())
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_PENDING_FREEZE_REQUEST);
        }
    }


    /**
     * Checks if there is any freeze request currently pending for the subscriber. Throws
     * an exception if there is a pending freeze request.
     *
     * @param subscriber The subscriber to check for pending freeze requests.
     * @param operation The operation that requires the check for pending requests.
     * @throws AlepoCustomException if there is any freeze request currently pending for
     *             the subscriber.
     *
     * @AIGeneratedComment.
     */
    private void checkAnyFreezeRequest(Subscriber subscriber, String operation) throws AlepoCustomException
    {
        List<FreezeRequests> freezeRequestsList = null;
        try
        {
            freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                    .getSubscriberCurrentYearActiveFreezeRequests(subscriber.getSubscriberIndex());
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        if (freezeRequestsList != null && !freezeRequestsList.isEmpty())
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUSBSCRIBER_IN_FREEZE_STATE);
        }
    }


    /**
     * Checks if the subscriber has exceeded the maximum number of requests in a year.
     * Throws an exception if the maximum is exceeded.
     *
     * @param subscriber The subscriber to check the request count for.
     * @param operation The operation that requires the request count check.
     * @throws AlepoCustomException if the subscriber has exceeded the maximum number of
     *             requests allowed in a year.
     *
     * @AIGeneratedComment.
     */
    private void checkMaxRequestInYear(Subscriber subscriber, String operation) throws AlepoCustomException
    {
        FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
        int currentYear = Year.now().getValue();
        int count = 0;
        if (freezeAccountPolicy == null)
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_CONFIG_PARAM_MISSING);
        }
        List<FreezeRequests> freezeRequestsList = null;
        try
        {
            freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                    .getSubscriberCurrentYearUnFreezeRequests(subscriber.getSubscriberIndex(), freezeAccountPolicy.getMaxTimesInYear());
            if (freezeRequestsList != null)
            {
                for (FreezeRequests frObject : freezeRequestsList)
                {
                    Date freezeDate = frObject.getUnFreezeRequestDate();
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(freezeDate);
                    int year = cal.get(Calendar.YEAR);
                    if (currentYear == year)
                    {
                        count++;
                        if (count == freezeAccountPolicy.getMaxTimesInYear())
                        {
                            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_REACH_THE_MAX_FREEZE_LIMIT,
                                    String.valueOf(freezeAccountPolicy.getMaxTimesInYear()));
                        }
                    }
                    else
                    {
                        break;
                    }
                }
            }
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
    }


    /**
     * Validates the interval between freeze requests for a subscriber. Throws an
     * exception if the interval is too short.
     *
     * @param subscriber The subscriber to validate interval for.
     * @param operation The operation that requires the interval check.
     * @throws AlepoCustomException if the interval between freeze requests does not meet
     *             policy requirements.
     *
     * @AIGeneratedComment.
     */
    private void checkIntervalBetweenFreezeRequest(Subscriber subscriber, String operation) throws AlepoCustomException
    {
        List<FreezeRequests> freezeRequestsList = null;
        int currentYear = Year.now().getValue();
        try
        {
            FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
            freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                    .getSubscriberCurrentYearUnFreezeRequests(subscriber.getSubscriberIndex(), freezeAccountPolicy.getMaxTimesInYear());
            if (freezeRequestsList != null)
            {
                for (FreezeRequests frObject : freezeRequestsList)
                {
                    Date freezeDate = frObject.getUnFreezeRequestDate();
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(freezeDate);
                    int year = cal.get(Calendar.YEAR);
                    if (currentYear == year)
                    {
                        int daysBetween = DateUtil.daysBetween(freezeDate, new Date());
                        logger.info("Calculated interval days " + daysBetween + " and defined Min interval in freeze policy : "
                                + freezeAccountPolicy.getMinInterval());
                        if (daysBetween < freezeAccountPolicy.getMinInterval())
                        {
                            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INTERVAL_BETWEEN_TWO_FREEZE,
                                    String.valueOf(freezeAccountPolicy.getMinInterval()));
                        }
                    }
                    else
                    {
                        break;
                    }
                }
            }
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
    }


    /**
     * Checks if the subscriber has sufficient balance for the specified operation. Throws
     * an exception if the balance is insufficient.
     *
     * @param subscriber The subscriber to check balance for.
     * @param operation The operation that requires the balance check.
     * @throws AlepoCustomException if the subscriber's balance is insufficient.
     * @throws PortalException if there is a portal-level exception during the operation.
     * @throws SystemException if there is a system-level exception during the operation.
     *
     * @AIGeneratedComment.
     */
    private void checkSubscriberHaveBalance(Subscriber subscriber, String operation) throws AlepoCustomException, PortalException, SystemException
    {
        double processingFee = 0;
        FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
        processingFee = freezeAccountPolicy.getFixedFreezeFee();
        logger.info("For Prepaid subscriber freeze processing charge : " + processingFee + " & subscriber balance is : " + subscriber.fetchBalance());
        if (!(subscriber.fetchBalance() >= processingFee))
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE, String.valueOf(subscriber.fetchBalance()),
                    String.valueOf(processingFee));
    }
}