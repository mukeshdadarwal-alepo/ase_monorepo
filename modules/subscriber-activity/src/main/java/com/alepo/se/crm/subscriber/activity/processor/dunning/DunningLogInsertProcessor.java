package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;
import com.alepo.se.crm.subscriber.service.DunningNotificationLogsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Date;


/**
 * The DunningLogInsertProcessor class is responsible for inserting dunning log entries.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * processing dunning-related requests. It manages the insertion of dunning logs based on
 * the business rules and workflows defined for dunning operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DunningLogInsertProcessor extends RequestProcessorAbstract
{

    private static Log _log = LogFactoryUtil.getLog(DunningLogInsertProcessor.class);
    JSONObject obj = JSONFactoryUtil.createJSONObject();


    /**
     * Constructs a new DunningLogInsertProcessor with the specified configuration key.
     *
     * This constructor initializes the processor with a configuration key that will
     * dictate certain behaviors or settings used during request processing.
     *
     * @param configurationKey The key used to retrieve specific configuration settings.
     * @throws Exception If there is an error during initialization with the given
     *             configuration key.
     *
     * @AIGeneratedComment.
     */
    public DunningLogInsertProcessor(String configurationKey) throws Exception
    {
        super(configurationKey, true);
        _log.info("calling constructor");
    }


    /**
     * Default constructor for DunningLogInsertProcessor.
     *
     * Initializes a new instance of the DunningLogInsertProcessor class, setting up any
     * necessary resources or state.
     *
     * @throws Exception If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public DunningLogInsertProcessor() throws Exception
    {
        super(null, false);
        _log.info("calling DunningLogInsertProcessor constructor");
    }


    /**
     * Processes a request using the provided delegate context.
     *
     * This method takes the context of the delegate request, performs the necessary
     * business logic, and returns a DelegateResponse object representing the outcome of
     * the request processing.
     *
     * @param ctx The context of the delegate request.
     * @return The response object containing the results of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        _log.info("calling DunningLogInsertProcessor");
        DelegateResponse response = getNewResponseObject();
        String userIndex = String.valueOf(ctx.getValue("UserIndex"));
        String hotLineStatus = String.valueOf(ctx.getValue("HotLineStatus"));
        String timeStamp = String.valueOf(ctx.getValue("TimeStamp"));
        _log.info("value of UserIndex is " + userIndex + "\n HotLineStatus is " + hotLineStatus + "\n TimeStamp is " + timeStamp);
        long dunningLogIndex;
        if (userIndex == null || userIndex.isEmpty())
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "UserIndex");
            return response;
        }
        try
        {
            dunningLogIndex = CounterLocalServiceUtil.increment(DunningNotificationLogs.class.getName());
            DunningNotificationLogs dunningNotificationLogs = DunningNotificationLogsLocalServiceUtil.createDunningNotificationLogs(dunningLogIndex);
            dunningNotificationLogs.setHotLineStatus(Integer.parseInt(hotLineStatus));
            dunningNotificationLogs.setIsAcknowledged(0);
            dunningNotificationLogs.setUserIndex(Integer.parseInt(userIndex));
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
            Date timeDate = sdf.parse(timeStamp);
            _log.debug("Parsed Date is : " + timeDate);
            dunningNotificationLogs.setTimeStamp(timeDate);
            DunningNotificationLogsLocalServiceUtil.addDunningNotificationLogs(dunningNotificationLogs);
            _log.info("Dunning log insertion Success");
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            _log.error("Exception while inserting in to DunningLog " + e.getCause());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DUNNINGLOG_INSERT_FAILED, e.getMessage());
        }
        return response;
    }
}
