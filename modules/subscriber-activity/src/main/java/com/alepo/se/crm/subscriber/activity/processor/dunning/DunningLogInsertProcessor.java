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


@Component(service = RequestProcessorAbstract.class)
public class DunningLogInsertProcessor extends RequestProcessorAbstract
{

    private static Log _log = LogFactoryUtil.getLog(DunningLogInsertProcessor.class);
    JSONObject obj = JSONFactoryUtil.createJSONObject();


    public DunningLogInsertProcessor(String configurationKey) throws Exception
    {
        super(configurationKey, true);
        _log.info("calling constructor");
    }


    public DunningLogInsertProcessor() throws Exception
    {
        super(null, false);
        _log.info("calling DunningLogInsertProcessor constructor");
    }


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
