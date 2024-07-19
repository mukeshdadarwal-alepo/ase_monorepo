package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The FreezeSubscriberProcessor class is responsible for processing subscriber freeze
 * requests.
 *
 * This class extends RequestProcessorAbstract to handle the specific business logic
 * associated with freezing subscribers in the system. It provides methods to process
 * requests, update freeze statuses, and manage the overall freeze operation workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FreezeSubscriberProcessor extends RequestProcessorAbstract
{

    private static final int FREEZE = 1;
    private static Log logger = LogFactoryUtil.getLog(FreezeSubscriberProcessor.class);


    /**
     * Constructor for FreezeSubscriberProcessor. Initializes a new instance of the
     * processor used for handling subscriber freeze requests. It sets up necessary state
     * and configurations.
     *
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public FreezeSubscriberProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request to handle subscriber freezing logic. This method
     * serves as an entry point for processing freeze requests and delegates to specific
     * methods based on the request context.
     *
     * @param ctx The DelegateContext containing the request details.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return freezeSubscriber(ctx);
    }


    /**
     * Freezes the subscriber associated with the given delegate context. This method
     * performs the necessary business logic to freeze the subscriber's services and
     * updates the system state accordingly.
     *
     * @param ctx The DelegateContext containing the subscriber information.
     * @return A DelegateResponse indicating the result of the freeze operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse freezeSubscriber(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        long freezePeriod = 0;
        try
        {
            if (subscriber.isPrepaid())
            {
                String subscriberId = subscriber.getSubscriberId();
                freezePeriod = GetterUtil.getLong(String.valueOf(ctx.getValue("freezePeriod")));
                logger.info("Subscriber is prepaid and freeze account interval period is : " + freezePeriod);
                SubscriberLocalServiceUtil.freezeSubscriber(subscriber, freezePeriod, true);
                try
                {
                    ctx.setValue("subscriberId", subscriberId);
                    FreezeSubscriberFacade freezeSubscriberFacade = FreezeSubscriberFacade.getInstance(operation);
                    freezeSubscriberFacade.adjustDataPassValidity(ctx, "add-validity", freezePeriod);
                }
                catch (AlepoCustomException e)
                {
                    logger_.error(e);
                    throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_ADJUST_DATAPASS_VALIDITY);
                }
            }
            else
            {
                logger.info("Subscriber is postpaid, So freeze account");
                SubscriberLocalServiceUtil.freezeSubscriber(subscriber, freezePeriod, false);
            }
            FreezeRequests freezeRequests = updateFreezeStatus(freezeRequestString);
            logger.info("Freeze request updated with status freeze = 1");
            ctx.setValue("newObject", SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex()));
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * Updates the status of a freeze request based on the provided freeze request string.
     * The method parses the string to determine the new status and applies the update.
     *
     * @param freezeRequestString The string representation of the freeze request to
     *            update.
     * @return The updated FreezeRequests object reflecting the new status.
     * @throws PortalException if there is an issue with the portal's integrity during the
     *             update.
     * @throws SystemException if there is a system-level error during the update
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private FreezeRequests updateFreezeStatus(String freezeRequestString) throws PortalException, SystemException
    {
        FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
        freezeRequests.setStatus(FREEZE);
        FreezeRequestsLocalServiceUtil.updateFreezeRequests(freezeRequests);
        return freezeRequests;
    }
}
