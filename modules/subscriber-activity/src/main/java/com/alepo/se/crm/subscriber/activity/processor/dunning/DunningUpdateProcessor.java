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


/**
 * The DunningUpdateProcessor class extends RequestProcessorAbstract to process dunning
 * (debt collection) update requests.
 *
 * It is responsible for handling the business logic associated with updating dunning
 * statuses and related operations within the system. The class may interact with other
 * services to perform updates and notify relevant parties as required.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DunningUpdateProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for DunningUpdateProcessor which initializes the processor. It may
     * throw an exception if initialization fails or prerequisites are not met.
     *
     * @throws Exception if there is an error during the initialization.
     *
     * @AIGeneratedComment.
     */
    public DunningUpdateProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a request within a given delegate context and returns a response. This
     * method handles the request logic specific to the delegate's context and constructs
     * an appropriate response based on the processing result.
     *
     * @param ctx The delegate context in which the request is processed.
     * @return The response resulting from the request processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Extracts a normalized status from a given status string.
     *
     * @param status The status string to normalize.
     * @return A normalized status derived from the input status string.
     *
     * @AIGeneratedComment.
     */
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
