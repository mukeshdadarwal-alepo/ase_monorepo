package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;

import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.util.Date;
import java.util.List;


/**
 * The UnFreezeServicesProcessor class handles the processing of unfreezing services.
 *
 * This class extends the RequestProcessorAbstract and provides an implementation specific
 * to the unfreezing of services within the system. It defines the necessary methods to
 * handle the unfreeze request and ensure the services are properly activated.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UnFreezeServicesProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(UnFreezeServicesProcessor.class);


    /**
     * Constructor for UnFreezeServicesProcessor.
     *
     * Initializes a new instance of the UnFreezeServicesProcessor class, setting up any
     * necessary resources or configurations needed for the unfreezing process.
     *
     * @throws AlepoCustomException If there is an issue during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public UnFreezeServicesProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the request to unfreeze services.
     *
     * This method overrides the abstract processRequest method from the superclass and
     * calls the unFreezeServices method to perform the actual unfreezing of services. It
     * serves as an entry point for the request processing workflow.
     *
     * @param ctx The context containing information about the services to be unfrozen.
     * @return A DelegateResponse object representing the result of the process.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return unFreezeServices(ctx);
    }


    /**
     * Handles the unfreezing of services for a given context.
     *
     * This method is responsible for the internal logic to unfreeze services that have
     * been previously frozen. It updates the service status in the context and ensures
     * that the operation is reflected in the system.
     *
     * @param ctx The context containing the necessary information to unfreeze services.
     * @return A DelegateResponse object containing the outcome of the unfreeze operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse unFreezeServices(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String freezeRequestString = String.valueOf(ctx.getValue("freezeRequestIndex"));
        Subscriber subscriber = null;
        try
        {
            if (!ctx.containsKey("freezeRequestIndex"))
            {
                subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                List<FreezeRequests> freezeRequestsList = (List<FreezeRequests>) FreezeRequestsLocalServiceUtil
                        .getSubscriberCurrentYearActiveFreezeRequests(subscriber.getSubscriberIndex());
                if (freezeRequestsList != null && !freezeRequestsList.isEmpty())
                {
                    freezeRequestString = String.valueOf(freezeRequestsList.get(0).getFreezeRequestIndex());
                    ctx.setValue("freezeRequestIndex", freezeRequestString);
                }
                else
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_FREEZE_REQUEST_OF_SUSBSCRIBER);
                    return response;
                }
            }
            logger.info("UnFreeze request : " + freezeRequestString);
            FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(GetterUtil.getLong(freezeRequestString));
            if (freezeRequests != null)
            {
                ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
                subscriber = SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex());
                if (subscriber.isPrepaid())
                {
                    long freezePeriod = DateUtil.daysBetween(AjaxHelper.getCurrentDateTime(), freezeRequests.getEndFreezeDate());
                    serviceFacade.unFreezeServices(subscriber, freezeRequests, true);
                    ctx.setValue("freezePeriod", freezePeriod);
                }
                else
                {
                    serviceFacade.unFreezeServices(subscriber, freezeRequests, false);
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_FREEZE_REQUEST_OF_SUSBSCRIBER);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (ParseException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_ADJUST_BANK_VALIDITY, e.getMessage());
        }
        return response;
    }
}
