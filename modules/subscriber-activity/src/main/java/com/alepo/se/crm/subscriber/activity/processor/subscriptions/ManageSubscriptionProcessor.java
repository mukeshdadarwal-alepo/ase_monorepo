package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ManageSubscriptionProcessor class handles the processing of subscription requests
 * in a system.
 *
 * This class extends RequestProcessorAbstract and is responsible for managing the
 * lifecycle of subscription requests, including creation, update, and deletion. It
 * encapsulates the business logic required to process these requests and ensures they are
 * handled according to the system's rules and procedures.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageSubscriptionProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for the ManageSubscriptionProcessor class. Initializes a new instance
     * of the subscription processor, which may throw a custom exception if the
     * initialization fails due to system or configuration issues.
     *
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ManageSubscriptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a subscription management request encapsulated within the delegate
     * context. This public method is the entry point for handling subscription requests,
     * directing the flow of logic through various private methods that handle the
     * specifics of subscription management.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            subscription request.
     * @return A response object indicating the success or failure of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return manageSubscription(ctx);
    }


    /**
     * Processes mandatory checks on the delegate context before proceeding with
     * subscription operations. This method ensures that all required conditions and
     * validations are met before any subscription manipulation takes place, throwing a
     * custom exception if any checks fail.
     *
     * @param ctx The delegate context containing the data to be checked.
     * @throws AlepoCustomException If any of the mandatory checks do not pass.
     *
     * @AIGeneratedComment.
     */
    private void processMandatoryCheck(DelegateContext ctx) throws AlepoCustomException
    {
        if (!ctx.containsKey("subscriberId") || GetterUtil.getString(String.valueOf(ctx.getValue("subscriberId"))).isEmpty())
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberId");
        }
        if (!ctx.containsKey("msisdn") && !ctx.containsKey("imsi") && !ctx.containsKey("sip_uri") && !ctx.containsKey("user_nai"))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "msisdn/imsi/sip_uri/user_nai");
        }
    }


    /**
     * Manages the subscription lifecycle within the delegate context. This method
     * orchestrates the various operations required to manage a subscription, such as
     * validation, creation, updating, and deletion, based on the context's current state.
     *
     * @param ctx The delegate context that drives the subscription management process.
     * @return A response object encapsulating the outcome of the subscription management
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse manageSubscription(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            processMandatoryCheck(ctx);
            ManageRateCutterRecordsUtil rateCutterUtil = ManageRateCutterRecordsUtil.getInstance(ctx);
            if (rateCutterUtil.isRateCutterRequest())
            {
                DelegateResponse rateCutterResponse = rateCutterUtil.processRateCutterRecords();
                if (rateCutterResponse.getStatusCode() != 0)
                {
                    response = rateCutterResponse;
                }
            }
            Subscriptions subscriptions = checkIfSubscriptionExistAndUpdateElseAdd(ctx);
            response.setValue("subscriptionIndex", String.valueOf(subscriptions.getSubscriptionIndex()));
            ctx.setValue("subscriptionIndex", String.valueOf(subscriptions.getSubscriptionIndex()));
            response.setValue("newSubscription", ctx.getStringValue("newSubscription"));
            ctx.setValue(Subscriptions.class.getName(), subscriptions);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Checks if a subscription exists in the system and updates it, otherwise adds a new
     * subscription. This method acts as a gatekeeper to prevent duplicate subscriptions
     * and to maintain the integrity of the subscription data. It throws exceptions if the
     * data provided in the context is not properly formatted or is invalid.
     *
     * @param ctx The delegate context containing the subscription data and necessary
     *            checks.
     * @return The updated or newly added subscription object.
     * @throws NumberFormatException If the subscription data includes improperly
     *             formatted numbers.
     * @throws IllegalArgumentException If the subscription data is invalid or
     *             insufficient.
     *
     * @AIGeneratedComment.
     */
    private Subscriptions checkIfSubscriptionExistAndUpdateElseAdd(DelegateContext ctx) throws NumberFormatException, IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, ClassNotFoundException, AlepoCustomException, SystemException, AlepoRollBackException
    {
        Subscriptions subscriptionFromRequest = (Subscriptions) UIHelper.getObjectByType(ctx.getKeyparamMap(),
                UIHelper.returnEntityIMPL(Subscriptions.class));
        Subscriptions updateSubscriptions = updateSubscriptionWithSubscriptionIndex(subscriptionFromRequest, ctx);
        if (updateSubscriptions == null)
        {
            updateSubscriptions = updateSubscriptionWithIdentifiers(subscriptionFromRequest, ctx);
            if (updateSubscriptions == null)
            {
                logger_.info("No subscription identifiers present, trying to add subscription record");
                updateSubscriptions = addNewSubscription(subscriptionFromRequest, ctx);
                ctx.setValue("newSubscription", String.valueOf(true));
            }
        }
        return updateSubscriptions;
    }


    /**
     * Adds a new subscription to the system using the information provided in the
     * delegate context. This method is responsible for creating a new subscription record
     * and ensuring it is correctly initialized with the necessary data from the request
     * and context.
     *
     * @param subscriptionFromRequest The subscription object containing the initial data
     *            from the request.
     * @param ctx The delegate context containing additional information required for
     *            creating the subscription.
     * @return The newly created subscription object.
     *
     * @AIGeneratedComment.
     */
    private Subscriptions addNewSubscription(Subscriptions subscriptionFromRequest, DelegateContext ctx)
            throws SystemException, AlepoRollBackException
    {
        subscriptionFromRequest.setSubscriptionIndex(CounterLocalServiceUtil.increment(Subscriptions.class.getName()));
        subscriptionFromRequest.setSubscriptionActive(1);
        return subscriptionFromRequest;
    }


    /**
     * Updates the subscription object with identifiers obtained from the delegate
     * context. This method ensures that the subscription object is properly identified
     * with the correct identifiers as per the business logic defined in the delegate
     * context.
     *
     * @param subscriptionFromRequest The subscription object to be updated with
     *            identifiers.
     * @param ctx The delegate context providing the necessary identifiers.
     * @return The subscription object updated with new identifiers.
     *
     * @AIGeneratedComment.
     */
    private Subscriptions updateSubscriptionWithIdentifiers(Subscriptions subscriptionFromRequest, DelegateContext ctx)
    {
        try
        {
            Subscriptions existingDBObj = SubscriptionsLocalServiceUtil.fetchFromDatabase(subscriptionFromRequest);
            if (subscriptionFromRequest != null && existingDBObj != null)
            {
                logger_.debug("requested subscription Index" + subscriptionFromRequest.getSubscriptionIndex() + " , subscription index in db:"
                        + existingDBObj.getSubscriptionIndex());
                subscriptionFromRequest.setSubscriptionIndex(existingDBObj.getSubscriptionIndex());
                setDBPriorirtyTokens(existingDBObj, ctx);
            }
            UIHelper.copyBean(existingDBObj, subscriptionFromRequest, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            return existingDBObj;
        }
        catch (SystemException e)
        {
            logger_.warn(" No Subscription found with given identifier : " + subscriptionFromRequest);
        }
        return null;
    }


    /**
     * Updates the subscription object with the subscription index contained within the
     * delegate context. This method is responsible for aligning the subscription's
     * internal index with the context's current state, ensuring consistency across the
     * subscription management process.
     *
     * @param subscriptionFromRequest The subscription object that is to be updated.
     * @param ctx The delegate context containing the subscription index and other
     *            relevant data.
     * @return The updated subscription object with the new subscription index.
     *
     * @AIGeneratedComment.
     */
    private Subscriptions updateSubscriptionWithSubscriptionIndex(Subscriptions subscriptionFromRequest, DelegateContext ctx)
    {
        if ((Long) subscriptionFromRequest.getSubscriptionIndex() != null && subscriptionFromRequest.getSubscriptionIndex() > 0)
        {
            try
            {
                Subscriptions existingDBObj = SubscriptionsLocalServiceUtil.getSubscriptions(subscriptionFromRequest.getSubscriptionIndex());
                setDBPriorirtyTokens(existingDBObj, ctx);
                UIHelper.copyBean(existingDBObj, subscriptionFromRequest, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
                return existingDBObj;
            }
            catch (PortalException e)
            {
                logger_.error(e);
            }
            catch (SystemException e)
            {
                logger_.error(e);
            }
        }
        return null;
    }


    /**
     * Sets the database priority tokens for the existing subscription object based on the
     * context provided. This method is used internally to ensure that the priority
     * settings of the subscription are updated to reflect any changes made during the
     * processing of the subscription.
     *
     * @param existingDBObj The existing subscription object from the database.
     * @param ctx The delegate context containing the processing information.
     *
     * @AIGeneratedComment.
     */
    private void setDBPriorirtyTokens(Subscriptions existingDBObj, DelegateContext ctx)
    {
        if (StringUtils.isNotBlank(existingDBObj.getPriorityTokens()))
        {
            ctx.setValue("DBPRIORITYTOKENS", existingDBObj.getPriorityTokens());
        }
    }
}
