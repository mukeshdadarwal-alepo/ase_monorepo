package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.PortStatus;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The FetchPortRequestProcessor class is responsible for processing requests to fetch
 * portRequests information. It extends the RequestProcessorAbstract to inherit the
 * processing framework and implements the necessary logic to retrieve portRequest
 * details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchPortRequestProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchPortRequestProcessor. Initializes a new instance of the
     * processor which is responsible for handling port request data fetch requests.
     *
     * @throws Exception If an error occurs during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public FetchPortRequestProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for portRequests information. It acts as the entry
     * point for the FetchPortRequestProcessor class, orchestrating the flow of retrieving
     * portRequest details.
     *
     * @param ctx The DelegateContext containing the request data and necessary context
     *            for processing.
     * @return A DelegateResponse object with the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        if (ctx.containsKey("portStatus"))
        {
            if ((ctx.getStringValue("portStatus") == null) && StringUtils.isEmpty(ctx.getStringValue("portStatus")))
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PORT_STATUS_NOT_FOUND);
            }
            ctx.setValue("portStatus", PortStatus.valueOf(ctx.getStringValue("portStatus").toUpperCase()).getIntValue());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        return response;
    }
}
