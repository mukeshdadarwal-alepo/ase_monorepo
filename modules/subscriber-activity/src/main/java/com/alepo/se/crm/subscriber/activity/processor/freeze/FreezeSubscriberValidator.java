/**
 * 
 */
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
 * Freeze subscriber Guard
 * 
 * <pre>
 *      Guard : 1. Check Freeze Start date and End date.
 *              2. Freeze period which is less than the Max freeze period defined in freeze policy.
 *              3. Is there existing pending freeze request or not.
 *              4. Max freeze requests in a year.
 *              5. Interval between two freeze request.
 *              6. Prepaid subscriber having sufficient balance or not.
 * </pre>
 * 
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class FreezeSubscriberValidator extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(FreezeSubscriberValidator.class);


    /**
     * 
     * @throws AlepoCustomException
     */
    public FreezeSubscriberValidator() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
     * This method validate the Freeze Start date and End date.
     * 
     * @param ctx
     * @param freezeAccountPolicy
     * @param operation
     * @throws AlepoRollBackException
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
        if (startFreezeDate.before(DateUtils.truncate(new Date(), Calendar.DATE)))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_FROMDATE);
        }
        if (endFreezeDate.before(DateUtils.truncate(new Date(), Calendar.DATE)))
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
     * This function will check given freeze period which is less than the Max freeze
     * period defined in freeze policy.
     * 
     * @param startFreezeDate
     * @param endFreezeDate
     * @param freezeAccountPolicy
     * @param operation
     * @throws AlepoRollBackException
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
     * This function will check is there existing pending freeze request or not.
     * 
     * @param subscriber
     * @param operation
     * @throws AlepoRollBackException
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
     * This function will check is there existing freeze request or not.
     * 
     * @param subscriber
     * @param operation
     * @throws AlepoRollBackException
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
     * This function will check max freeze requests in a year.
     * 
     * @param subscriber
     * @param operation
     * @throws AlepoRollBackException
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
     * This function will check interval between 2 freeze request.
     * 
     * @param subscriber
     * @param operation
     * @throws AlepoRollBackException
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
     * This funciton check Prepaid subscriber having sufficient balance or not.
     * 
     * @param context
     * @param subscriber
     * @param operation
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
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