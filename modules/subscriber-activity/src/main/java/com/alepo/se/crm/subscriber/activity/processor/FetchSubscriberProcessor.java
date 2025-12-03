package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The FetchSubscriberProcessor class is responsible for processing requests to fetch
 * subscriber information. It extends the RequestProcessorAbstract to inherit the
 * processing framework and implements the necessary logic to retrieve subscriber details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchSubscriberProcessor. Initializes a new instance of the
     * processor which is responsible for handling subscriber data fetch requests.
     *
     * @throws Exception If an error occurs during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for subscriber information. It acts as the entry
     * point for the FetchSubscriberProcessor class, orchestrating the flow of retrieving
     * subscriber details.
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
        return fetchSubscriberDetails(ctx);
    }


    /**
     * Retrieves subscriber details based on the context provided. This private method is
     * utilized internally within the FetchSubscriberProcessor class to abstract the logic
     * of fetching and encapsulating subscriber information into a DelegateResponse
     * object.
     *
     * @param ctx The DelegateContext containing information required to fetch subscriber
     *            details.
     * @return A DelegateResponse object containing the subscriber details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse fetchSubscriberDetails(DelegateContext ctx)
    {
        return SubscriberUtil.addSubscriberInContext(ctx);
    }
}
