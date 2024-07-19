package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * Handles the finalization process for subscribers in a telecommunication system.
 *
 * This class extends RequestProcessorAbstract to provide specific implementation for
 * finalizing subscribers. It includes methods for verifying subscriber states, processing
 * requests, and executing cyclic operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FinalizeSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FinalizeSubscriberProcessor which initializes the processor.
     *
     * This constructor may throw an exception if initialization fails or if the processor
     * encounters an error during setup. It is part of the lifecycle management of the
     * processor object.
     *
     * @throws Exception If there is any error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public FinalizeSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a request within a given delegate context and returns a response.
     *
     * This method serves as the main entry point for processing a delegate request. It
     * takes the context of the request and performs the necessary business logic,
     * producing a DelegateResponse object that encapsulates the result of the request.
     *
     * @param ctx The delegate context that contains information and parameters for the
     *            request.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String userIndex = (String) ctx.getValue("subscriberIndex");
        logger_.debug("subscriber Index for Finalize operation ::" + userIndex);
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            boolean isCyclic = subscriber.getType() == SubscriberType.CYCLIC;
            if (operation.equals(PipelineOperationsConstants.SETFORFINALIZESUBSCRIBEREOP))
            {
                response.setStatusKey(operation,
                        isCyclic
                                ? SubscriberActivityErrorKeys.KEY_SUCCESS
                                : SubscriberActivityErrorKeys.KEY_FINALIZED_OPERATION_NOT_ALLOWED_NON_CYCLIC_SUBSCRIBER);
                return response;
            }
            if (isCyclic)
            {
                executeCyclicSubscriberOperations(ctx, subscriber);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FINALIZED_OPERATION_NOT_ALLOWED_NON_CYCLIC_SUBSCRIBER);
            }
        }
        catch (PortalException | SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(operation, e);
            logger_.trace(e);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
            logger_.error(e);
        }
        return response;
    }


    /**
     * Executes operations that need to be run on a regular cycle for a subscriber.
     *
     * This method is responsible for performing recurring tasks associated with a
     * subscriber, such as updating subscription status or renewals. It is a private
     * method, indicating it is an internal operation within the class.
     *
     * @param ctx The context in which the delegate operation is executed.
     * @param subscriber The subscriber object on which cyclic operations are performed.
     *
     * @AIGeneratedComment.
     */
    private void executeCyclicSubscriberOperations(DelegateContext ctx, Subscriber subscriber)
            throws PortalException, SystemException, AlepoCustomException
    {
        SubscriberDetail subscriberDetails = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        varifySubscriberChildState(subscriberDetails);
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        serviceFacade.finalizeSubscriberServices(ctx, subscriber);
        SubscriberLocalServiceUtil.finalizedSubscriber(subscriber);
        if (PipelineOperationsConstants.FINALIZESUBSCRIBER.equalsIgnoreCase(ctx.getOperationCode()))
        {
            subscriber.validateAndDecreaseReferralCount();
        }
        SubscriberDetailLocalServiceUtil.resetOnExpirationAction(subscriber.getSubscriberIndex());
    }


    /**
     * Verifies the state of a subscriber's child entities in the system.
     *
     * This method checks the integrity and validity of the child entities associated with
     * a given subscriber detail. It throws specific exceptions if the state does not meet
     * the expected criteria.
     *
     * @param subscriberDetail The subscriber detail whose child entities are to be
     *            verified.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If there is an issue specific to the portal operations.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public void varifySubscriberChildState(SubscriberDetail subscriberDetail) throws SystemException, PortalException, AlepoCustomException
    {
        if (subscriberDetail.isIsMbr())
        {
            DynamicQuery queryTogetTheChildUSers = SubscriberDetailLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq((int) subscriberDetail.getUserIndex()));
            List<Object> listOfchildUser = SubscriberDetailLocalServiceUtil.dynamicQuery(queryTogetTheChildUSers);
            logger_.debug("Child user::" + listOfchildUser.size());
            if (listOfchildUser.size() > 0)
            {
                for (Object obj : listOfchildUser)
                {
                    SubscriberDetail uDetails = (SubscriberDetail) obj;
                    Subscriber childUser = SubscriberLocalServiceUtil.getSubscriber(uDetails.getUserIndex());
                    SubscriberState currentState = childUser.getState();
                    if (currentState != SubscriberState.FINALIZED)
                    {
                        logger_.debug("Child user " + childUser.getSubscriberId() + " is not finalized.");
                        throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_HAS_CHILD_ACCOUNTS);
                    }
                }
            }
        }
    }
}
