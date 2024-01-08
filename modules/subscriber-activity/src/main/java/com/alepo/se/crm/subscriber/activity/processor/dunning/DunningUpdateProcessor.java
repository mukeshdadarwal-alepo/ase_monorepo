package com.alepo.se.crm.subscriber.activity.processor.dunning;

import org.apache.axis.utils.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.util.StringHelper;
import com.alepo.util.StringPoolExt;
import com.liferay.portal.kernel.util.StringPool;


public class DunningUpdateProcessor extends RequestProcessor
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
