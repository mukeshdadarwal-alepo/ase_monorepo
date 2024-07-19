package com.alepo.se.crm.subscriber.activity.processor.service.delete;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * Handles the preprocessing of subscriber deletion requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic specific to the preprocessing of subscriber deletion operations. It ensures that
 * the requests are valid and ready to be processed by the downstream systems or handlers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberDeletePreProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SubscriberDeletePreProcessor.
     *
     * Initializes a new instance of the SubscriberDeletePreProcessor class, setting up
     * any necessary state or dependencies required for processing subscriber deletion
     * requests.
     *
     * @throws AlepoCustomException if an initialization error occurs.
     *
     * @AIGeneratedComment.
     */
    public SubscriberDeletePreProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for subscriber deletion.
     *
     * This method overrides the abstract processRequest method from the superclass to
     * provide the specific logic for processing subscriber deletion requests. It may
     * involve validating the request, authorizing the operation, and invoking the
     * createDeleteSubscriberContext method.
     *
     * @param ctx The DelegateContext containing information about the request to be
     *            processed.
     * @return DelegateResponse object resulting from the request processing.
     * @throws ProcessingException if the request processing fails.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return createDeleteSubscriberContext(ctx);
    }


    /**
     * Creates a context for deleting a subscriber.
     *
     * This method is responsible for constructing a DelegateResponse object that
     * encapsulates the necessary context for a delete operation on a subscriber entity.
     *
     * @param ctx The DelegateContext containing information required to process the
     *            deletion.
     * @return DelegateResponse object containing the context for deletion.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse createDeleteSubscriberContext(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            List<ServiceRequest> serviceRequestList = ServiceRequestUtil.processContextForDeleteSubscriber(ctx);
            ctx.setValue(Iterable.class.getName(), serviceRequestList);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, e.getErrorKey());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIELD_TO_FETCH_SERVICES_FOR_CANCEL_IN_DELETE);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIELD_TO_FETCH_SERVICES_FOR_CANCEL_IN_DELETE);
        }
        return response;
    }
}
