package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the dunning process for child accounts or entities.
 *
 * This class extends the functionality of RequestProcessorAbstract to implement the
 * specific logic required for processing dunning on child entities. It provides methods
 * to initiate processing, handle individual requests, and manage the overall dunning
 * workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ChildDunningProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ChildDunningProcessor.class);


    /**
     * Constructor for ChildDunningProcessor. Initializes a new instance of the processor
     * which is capable of handling dunning operations for child entities. It ensures that
     * all necessary prerequisites are met before instantiation.
     *
     * @throws AlepoCustomException if the initialization fails due to custom constraints.
     *
     * @AIGeneratedComment.
     */
    public ChildDunningProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the provided delegate context. This method
     * is the core of the request processing logic, handling the delegation of tasks and
     * aggregation of results.
     *
     * @param ctx The delegate context containing request data and processing directives.
     * @return The response resulting from the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        startProcessingChilds(ctx);
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        return response;
    }


    /**
     * Initiates the processing of child entities in the given context. This method is
     * responsible for iterating over child entities and applying the necessary processing
     * logic defined within the DelegateContext.
     *
     * @param ctx The context containing child entities and relevant processing
     *            information.
     *
     * @AIGeneratedComment.
     */
    private void startProcessingChilds(DelegateContext ctx)
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String transactionId = MDCHelper.get("RequestId") == null ? "" : MDCHelper.get("RequestId").toString();
        try
        {
            if (subscriber.isParentSubscriber())
            {
                Thread thread = new ChildDunningThread(subscriber, ctx, transactionId, UserObjectThreadLocal.getObject(),
                        CompanyThreadLocal.getCompanyId());
                thread.start();
                logger.info("Child dunning processing started!");
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Failed to get parent status of subscriber!");
        }
    }
}
