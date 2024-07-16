package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * The FetchSubscriptionWithRequestParamProcessor class extends the
 * RequestProcessorAbstract to provide specific functionality for fetching subscriptions
 * using request parameters.
 *
 * This class is designed to handle requests that require fetching subscription details by
 * providing additional parameters in the request context. It overrides necessary methods
 * to tailor the request processing to the needs of fetching subscriptions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriptionWithRequestParamProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(FetchSubscriptionWithRequestParamProcessor.class);


    /**
     * Constructor for FetchSubscriptionWithRequestParamProcessor. Initializes a new
     * instance of the processor which is capable of fetching subscription information
     * with specific request parameters.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriptionWithRequestParamProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by executing the necessary business logic. This
     * method is the core of handling the request, where the DelegateContext is analyzed
     * and processed to produce a DelegateResponse.
     *
     * @param ctx The DelegateContext containing all necessary data to process the
     *            request.
     * @return The DelegateResponse resulting from processing the context.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            FetchSubscriptionWithRequestParamProcessor.setSubscriptionIndexWithParams(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException alepoException)
        {
            response.setStatus(alepoException);
        }
        return response;
    }


    /**
     * Sets the subscription index within the provided DelegateContext based on
     * parameters. This static method is used to assign subscription-related parameters to
     * the context for later processing within the application flow.
     *
     * @param ctx The DelegateContext containing the subscription and parameters.
     * @throws AlepoCustomException if setting the subscription index fails.
     *
     * @AIGeneratedComment.
     */
    public static void setSubscriptionIndexWithParams(DelegateContext context) throws AlepoCustomException
    {
        logger.debug("Processing subscription index with params");
        try
        {
            Subscriptions currentSubscription = (Subscriptions) UIHelper.getObjectByType(context.getKeyparamMap(),
                    UIHelper.returnEntityIMPL(Subscriptions.class));
            Subscriptions fetchedSubscription = SubscriptionsLocalServiceUtil.fetchFromDatabase(currentSubscription);
            if (fetchedSubscription == null)
            {
                logger.warn("Failed to fetch subscription from database");
                return;
            }
            context.setValue("subscriptionIndex", String.valueOf(fetchedSubscription.getSubscriptionIndex()));
            String updatedSubscriptionTokens = processOcsSubscriptionTokens(fetchedSubscription.getSubscriptionTokens(),
                    context.getStringValue("OLD_SUBSCRIPTIONTOKENS"), context.getStringValue("SUBSCRIPTIONTOKENS"));
            context.setValue("SUBSCRIPTIONTOKENS", updatedSubscriptionTokens);
            context.setValue(Subscriptions.class.getName(), fetchedSubscription);
            logger.info("######################################Updated Subscription Tokens: " + updatedSubscriptionTokens);
            logger.info("Updated subscription tokens for index: " + fetchedSubscription.getSubscriptionIndex());
        }
        catch (SystemException | ClassNotFoundException e)
        {
            logger.error("Error processing subscription index: " + e.getMessage());
            throw new AlepoCustomException(context.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
    }


    /**
     * Processes OCS subscription tokens by comparing current, old, and new tokens to
     * determine the result. The specific logic of processing is encapsulated within this
     * method.
     *
     * @param currentTokens The current set of tokens as a comma-separated string.
     * @param oldTokens The old set of tokens as a comma-separated string.
     * @param newTokens The new set of tokens as a comma-separated string.
     * @return A string representing the processed tokens.
     *
     * @AIGeneratedComment.
     */
    private static String processOcsSubscriptionTokens(String currentTokens, String oldTokens, String newTokens)
    {
        logger.debug("Processing OCS subscription tokens - Current: [" + currentTokens + "], Old: [" + oldTokens + "], New: [" + newTokens + "]");
        if (currentTokens == null || currentTokens.isEmpty())
        {
            logger.debug("Current tokens empty or null. Returning new tokens.");
            return newTokens;
        }
        /**
         * Initializes a set of active tokens by splitting the currentTokens string by
         * commas. The tokens are stored in a LinkedHashSet to preserve the insertion
         * order without duplicates.
         *
         * @AIGeneratedComment.
         */
        Set<String> activeTokens = new LinkedHashSet<>(Arrays.asList(currentTokens.split(",")));
        if (oldTokens != null && !oldTokens.isEmpty())
        {
            activeTokens.removeAll(new HashSet<>(Arrays.asList(oldTokens.split(","))));
        }
        if (newTokens != null && !newTokens.isEmpty())
        {
            activeTokens.addAll(Arrays.asList(newTokens.split(",")));
        }
        return String.join(",", activeTokens);
    }
}
