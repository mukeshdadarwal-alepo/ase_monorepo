package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;
import com.alepo.se.crm.subscriber.service.DunningNotificationLogsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


/**
 * The DunningLogUpdateProcessor class is responsible for updating dunning logs.
 *
 * It extends the RequestProcessorAbstract class to process requests related to dunning
 * log updates, providing specific business logic to handle these operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DunningLogUpdateProcessor extends RequestProcessorAbstract
{

    private static Log _log = LogFactoryUtil.getLog(DunningLogUpdateProcessor.class);


    /**
     * Constructs a new DunningLogUpdateProcessor instance.
     *
     * @throws Exception if an error occurs during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public DunningLogUpdateProcessor() throws Exception
    {
        super("", true);
        _log.info("calling DunningLogUpdateProcessor constructor");
    }


    /**
     * Processes a request using the provided delegate context and returns a response.
     *
     * @param ctx The delegate context containing request data and necessary context for
     *            processing.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        _log.info("calling DunningLogUpdateProcessor");
        DelegateResponse response = getNewResponseObject();
        String userIndex = String.valueOf(ctx.getValue("UserIndex"));
        String hotLineStatus = String.valueOf(ctx.getValue("HotLineStatus"));
        String timeStamp = String.valueOf(ctx.getValue("TimeStamp"));
        String reloadUserSession = String.valueOf(ctx.getValue("ReloadUserSession"));
        String userId = String.valueOf(ctx.getValue("userId"));
        int isAcknowledged = 1;
        _log.info("value of UserIndex is " + userIndex + "\n HotLineStatus is " + hotLineStatus + "\n TimeStamp is " + timeStamp);
        if (userIndex == null || userIndex.isEmpty())
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "UserIndex");
            return response;
        }
        if (reloadUserSession == null || reloadUserSession.isEmpty())
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "ReloadUserSession");
            return response;
        }
        try
        {
            DynamicQuery query = DunningNotificationLogsLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("userIndex").eq(Integer.parseInt(userIndex)));
            query.addOrder(PropertyFactoryUtil.forName("timeStamp").desc());
            List<Object> recordToUpdate = DunningNotificationLogsLocalServiceUtil.dynamicQuery(query);
            DunningNotificationLogs dunningLogObj = null;
            if (recordToUpdate != null && recordToUpdate.size() > 0)
            {
                dunningLogObj = (DunningNotificationLogs) recordToUpdate.get(0);
                _log.debug("value of getTimeStamp is " + dunningLogObj.getTimeStamp());
                _log.debug("value of getHotLineStatus is " + dunningLogObj.getHotLineStatus());
                _log.debug("value of getUserIndex is " + dunningLogObj.getUserIndex());
                _log.debug("value of getNotificationLogIndex is " + dunningLogObj.getNotificationLogIndex());
                _log.debug("Updating the record with NotificationLogIndex = " + dunningLogObj.getNotificationLogIndex() + " \n for the userIndex: "
                        + dunningLogObj.getUserIndex());
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                Date timeDate;
                if (timeStamp != null && !timeStamp.isEmpty())
                {
                    timeDate = sdf.parse(timeStamp);
                    _log.debug("Parsed Date is : " + timeDate);
                }
                else
                {
                    _log.debug("Input date is null or empty so setting it to current date");
                    timeDate = new Date();
                }
                _log.info("Calling Dunning log Updation");
                if (dunningLogObj.getIsAcknowledged() != 1)
                {
                    dunningLogObj.setIsAcknowledged(isAcknowledged);
                    dunningLogObj.setTimeStamp(timeDate);
                    DunningNotificationLogsLocalServiceUtil.updateDunningNotificationLogs(dunningLogObj);
                    _log.info("Dunning log Updation Success");
                }
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            else
            {
                _log.error("No record found for the requested UserIndex: " + userIndex);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_RECORD_NOT_FOUND_FOR_DUNNINGLOG);
            }
        }
        catch (SystemException e)
        {
            _log.error("Exception while updating DunningLog " + e.getCause());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DUNNINGLOG_UPDATE_FAILED, e.getMessage());
        }
        catch (ParseException e)
        {
            _log.error("Exception while updating DunningLog " + e.getCause());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DUNNINGLOG_UPDATE_FAILED, e.getMessage());
        }
        ctx.setValue("userId", userId);
        ctx.setValue("ReloadUserSession", reloadUserSession);
        return response;
    }
}
