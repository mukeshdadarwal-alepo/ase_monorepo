package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.RefillHistoryLog;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.RefillHistoryLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.osgi.service.component.annotations.Component;


/**
 * Manages the processing of refill history logs. This class extends
 * RequestProcessorAbstract to process requests related to refill history in the system.
 * It provides functionality to create, retrieve, and manage refill history logs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AsyncRefillHistoryLogProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(AsyncRefillHistoryLogProcessor.class);
    /**
     * A static instance of JSONParser to be used for parsing JSON objects throughout the
     * class.
     * 
     * @AIGeneratedComment.
     */
    private static final ExecutorService executorService = Executors.newFixedThreadPool(10);


    /**
     * Constructor for RefillHistoryLogProcessor. Initializes the processor and may throw
     * a custom exception if initialization fails.
     *
     * @throws AlepoCustomException If there is an error during the construction of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public AsyncRefillHistoryLogProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a delegate response. This method
     * serves as a central point for handling requests and orchestrating the response
     * generation.
     *
     * @param ctx The context of the delegate containing request data and environmental
     *            information.
     * @return The processed DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        try
        {
            // Generate the counter in the main thread
            long counter = CounterLocalServiceUtil.increment(RefillHistoryLog.class.getName());
            // Create copies of ctx and delegateResponse for thread safety
            final Date currentDate = new Date();
            String requestedDate = DateTimeFormatter.ISO_INSTANT.format(ctx.getDateStamp().toInstant());
            String confirmationDate = DateTimeFormatter.ISO_INSTANT.format(currentDate.toInstant());
            ctx.setValue("refillHistoryIndex", counter);
            ctx.setValue("requestedDate", requestedDate);
            ctx.setValue("confirmationDate", confirmationDate);
            final DelegateContext ctxCopy = ctx.deepClone();
            final DelegateResponse responseCopy = delegateResponse.deepClone();
            // Submit the task to the executor service, passing the counter
            executorService.submit(() -> {
                createRefillHistoryLog(ctxCopy, responseCopy, counter, currentDate);
            });
            // Log that the async process has started
            logger.info("Async refill history log creation submitted for operation: " + ctx.getOperationCode() + " with counter: " + counter);
        }
        catch (SystemException e)
        {
            logger.error("Error generating counter for RefillHistoryLog", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
        }
        // Return the response immediately
        return delegateResponse;
    }


    /**
     * Creates a log entry for a refill operation in the system's history.
     *
     * @param ctx The context of the delegate containing environmental data.
     * @param response The response object that may contain results or status of the
     *            refill operation.
     * @param currentDate
     *
     * @AIGeneratedComment.
     */
    private void createRefillHistoryLog(DelegateContext ctx, DelegateResponse response, long counter, Date currentDate)
    {
        try
        {
            RefillHistoryLog refillHistoryLog = RefillHistoryLogLocalServiceUtil.createRefillHistoryLog(counter);
            refillHistoryLog.setPcofferid(ctx.containsKey("OfferId") ? ctx.getStringValue("OfferId") : null);
            refillHistoryLog.setOffercost(ctx.containsKey("OfferCost") ? Double.valueOf(ctx.getStringValue("OfferCost")) : null);
            refillHistoryLog.setEventlogIndex(0l);
            refillHistoryLog.setRefilldate(currentDate);
            refillHistoryLog.setDispatchorderdetailindex(
                    ctx.containsKey("dispatchOrderDetailIndex") ? Long.valueOf(ctx.getStringValue("dispatchOrderDetailIndex")) : null);
            refillHistoryLog.setPerformedby(GetterUtil.getString(ctx.getValue("performedBy"), ctx.getUser().getScreenName()));
            refillHistoryLog.setSources(GetterUtil.getString(ctx.getValue("channelId"), ctx.getSource()));
            refillHistoryLog.setRemark(getJsonString(ctx));
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            refillHistoryLog.setUserid(ctx.getStringValue("subscriberId"));
            refillHistoryLog.setUserindex(subscriber.getSubscriberIndex());
            if (ctx.containsKey("serviceIdentifierKey") && ctx.containsKey("serviceIdentifierValue"))
            {
                refillHistoryLog
                        .setSubscriptionidentifier(ctx.getStringValue("serviceIdentifierKey") + "=" + ctx.getStringValue("serviceIdentifierValue"));
            }
            if (ctx.containsKey("affiliateId"))
            {
                Subscriber affiliate = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("affiliateId"));
                refillHistoryLog.setAffiliateindex(affiliate.getSubscriberIndex());
            }
            RefillHistoryLogLocalServiceUtil.addRefillHistoryLog(refillHistoryLog);
        }
        catch (SystemException | NoSuchSubscriberException e)
        {
            logger.error("Error while logging refill history", e);
        }
    }


    private String getJsonString(DelegateContext ctx)
    {
        try
        {
            JSONObject jSONObject = JSONFactoryUtil.createJSONObject((java.util.Map<?, ?>) ctx.getValue("metaData"));
            JSONObject responseObject = JSONFactoryUtil.createJSONObject();
            responseObject.put("requestedDate", ctx.getValue("requestedDate"));
            responseObject.put("confirmationDate", ctx.getValue("confirmationDate"));
            responseObject.put("refillHistoryIndex", ctx.getValue("refillHistoryIndex"));
            jSONObject.put("response", responseObject);
            return jSONObject.toString();
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }
}
