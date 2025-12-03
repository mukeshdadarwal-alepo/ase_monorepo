package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;

import java.util.Arrays;
import java.util.Map;


/**
 * The GetCustomerInfo class extends RequestProcessorAbstract to provide a specific
 * implementation for retrieving customer information based on incoming requests. It
 * defines the necessary methods and logic to extract and process customer data from the
 * system it interacts with.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetCustomerInfo extends RequestProcessorAbstract
{

    /**
     * Constructs a new instance of GetCustomerInfo, initializing any necessary resources.
     * It may throw an exception if the initialization fails due to issues such as
     * configuration errors or inability to establish necessary connections.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GetCustomerInfo() throws Exception
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes a request using the provided delegate context and returns the response.
     * This method serves as a central point of execution for handling requests and is
     * responsible for orchestrating the various steps involved in processing.
     *
     * @param ctx The delegate context containing all necessary information for the
     *            request processing.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
        for (int i = 0; i < maps.length; i++)
        {
            Map<String, String> tempMap = maps[i];
            try
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(tempMap.get("subscriberId"));
                tempMap.put("state", subscriber.getState().toString());
            }
            catch (Exception e)
            {
                logger_.debug("error in fetch::" + e.getMessage());
            }
            logger_.trace("map :" + Arrays.toString(maps));
        }
        response.setValue("rowMap", maps);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}