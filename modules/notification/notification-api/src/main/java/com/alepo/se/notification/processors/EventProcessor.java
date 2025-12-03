package com.alepo.se.notification.processors;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * EventProcessor handles the deletion of notification events by event name or delegates
 * to generic entity deletion logic.
 *
 * <p>
 * This processor extends GenericEntityProcessor to provide custom delete logic for the
 * Event entity. If an eventName is provided in the context, it deletes the event using
 * the eventName (by resolving the primary key internally). If no eventName is provided,
 * it falls back to the default entity deletion logic from the superclass. The processor
 * ensures robust error handling and status reporting as per Alepo ASE standards.
 * </p>
 *
 * @author mukesh.dadarwal
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class EventProcessor extends GenericEntityProcessor
{

    public EventProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the delete operation for the given event using eventName from the
     * context.
     *
     * @param ctx the delegate context
     * @param entity the entity class to delete (not used)
     * @return delegate response with operation status
     * @throws AlepoCustomException if deletion fails due to constraints or data issues
     */
    @Override
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        String eventName = ctx.getStringValue("eventName");
        if (StringUtils.isBlank(eventName))
        {
            return super.processDelete(ctx, entity);
        }
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            deleteEventByName(eventName);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae.getErrorMessage());
            delegateResponse.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAIELD_TO_DELETE);
        }
        return delegateResponse;
    }


    /**
     * Deletes an event by its eventName. Fetches the event, extracts the eventIndex
     * (primary key), and deletes the event using the eventIndex.
     *
     * @param eventName the name of the event to delete
     * @return DelegateResponse indicating the result of the operation
     * @throws AlepoCustomException if the event cannot be found or deletion fails
     */
    public DelegateResponse deleteEventByName(String eventName) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Event event = EventLocalServiceUtil.getEvent(eventName);
            long eventIndex = event.getEventIndex();
            EventLocalServiceUtil.deleteEvent(eventIndex);
            logger_.info("Event deleted successfully: " + eventName + " (eventIndex: " + eventIndex + ")");
        }
        catch (PortalException e)
        {
            logger_.error("Error deleting event by name: " + eventName + ", reason: " + e.getMessage());
            throw new AlepoCustomException(BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return delegateResponse;
    }
}
