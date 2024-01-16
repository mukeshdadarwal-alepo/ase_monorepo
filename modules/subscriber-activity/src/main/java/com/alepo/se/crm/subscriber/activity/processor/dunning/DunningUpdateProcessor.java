package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.StringHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;

import org.apache.axis.utils.StringUtils;


@Component(service = RequestProcessorAbstract.class)
public class DunningUpdateProcessor extends RequestProcessorAbstract
{

    public DunningUpdateProcessor() throws Exception
    {
        super(null, false);
    }


    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey1(operation, BasicErrorCodes.KEY_SUCCESS);
        String hotlineStatus = (String) ctx.getValue("hotLineStatus");
        if (!StringUtils.isEmpty(hotlineStatus))
        {
            try
            {
                Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                if (subscriber == null)
                {
                    throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
                }
                String newHotLineStatus = "0";
                ctx.setValue("hotLineStatus", newHotLineStatus);
                ctx.setValue("usertokens", StringHelper.removeFromCSV(subscriber.getUsertokens(), "dunning"));
            }
            catch (AlepoCustomException e)
            {
                logger_.debug("Update Failure", e);
                logger_.error("Exception while Users Hotline status update " + e.getMessage());
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_HOTLINESTATUS_UPDATE_FAILED, e.getMessage());
            }
        }
        return response;
    }


    public String extractStatus(String status)
    {
        char[] charArray = status.toCharArray();
        StringBuffer statusArrayBuffer = new StringBuffer();
        int t = 0;
        for (int i = 0; i < charArray.length; i++)
        {
            t = Integer.parseInt(String.valueOf(charArray[i]));
            String key = String.valueOf(t);
            String msg = ConfUtil.getInstance().getKeyValue("[DunnedStatus]", key, "Message.properties");
            statusArrayBuffer.append(StringPool.COMMA);
            statusArrayBuffer.append(msg);
        }
        return statusArrayBuffer.deleteCharAt(0).toString();
    }
}
