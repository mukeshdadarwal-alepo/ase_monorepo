package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.json.JSONException;
import org.osgi.service.component.annotations.Component;


/**
 * The FetchSubscriberHierarchyProcessor class is responsible for processing requests
 * related to subscriber hierarchy data retrieval.
 *
 * This class extends the RequestProcessorAbstract to leverage common request processing
 * functionalities and implements logic specific to subscriber hierarchy processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberHierarchyProcessor extends RequestProcessorAbstract
{

    private final static Log LOGGER = LogFactoryUtil.getLog(FetchSubscriberHierarchyProcessor.class);
    private static final String SUBSCRIBER_INDEX_KEY = "subscriberIndex";


    /**
     * Constructor for FetchSubscriberHierarchyProcessor. Initializes a new instance of
     * the processor which is responsible for handling requests related to fetching
     * subscriber hierarchies. It may throw a custom exception if initialization fails.
     *
     * @throws AlepoCustomException If an error occurs during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriberHierarchyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    // Override the processRequest method of the parent class
    /**
     * Processes the incoming request to fetch subscriber hierarchy information. This
     * method acts as a controller that orchestrates the retrieval of user hierarchy data
     * based on the context provided and returns the processed DelegateResponse.
     *
     * @param ctx The DelegateContext containing the request details and necessary
     *            context.
     * @return The processed DelegateResponse containing the subscriber hierarchy data.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            getUserHierarchy(ctx, delegateResponse);
        }
        catch (SystemException | JSONException e)
        {
            LOGGER.error("Error occured while getting User Hierarchy", e);
        }
        return delegateResponse;
    }


    // Function to get the User hierarchy. It takes in two parameters - A DelegateContext
    /**
     * Retrieves the user hierarchy based on the context provided and sets it to the
     * delegate response. This method queries the system for the hierarchy information and
     * processes it to fit the response structure. It may throw exceptions if issues occur
     * during the retrieval or processing of the data.
     *
     * @param ctx The DelegateContext containing necessary information to fetch the user
     *            hierarchy.
     * @param delegateResponse The DelegateResponse object to populate with the hierarchy
     *            data.
     * @throws SystemException If a system-level error occurs.
     * @throws JSONException If an error occurs during JSON processing.
     *
     * @AIGeneratedComment.
     */
    // and DelegateResponse
    private void getUserHierarchy(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException, JSONException
    {
        if (!ctx.containsKey(SUBSCRIBER_INDEX_KEY))
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, SUBSCRIBER_INDEX_KEY);
        }
        long subscriberIndex = Long.parseLong(ctx.getStringValue(SUBSCRIBER_INDEX_KEY));
        try
        {
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
            Map<Integer, SubscriberHierarchy> hierarchyMap = SubscriberHierarchyLocalServiceUtil.getHierarchyForSubscriber(subscriberIndex);
            if (MapUtils.isEmpty(hierarchyMap))
            {
                LOGGER.info("Subscriber entry not found in hierarchy");
                return;
            }
            List<SubscriberHierarchy> hierarchies = new ArrayList<>();
            for (Map.Entry<Integer, SubscriberHierarchy> entry : hierarchyMap.entrySet())
            {
                SubscriberHierarchy value = entry.getValue();
                if (value.getIsRoot() == 1 || value.getSubscriberIndex() == subscriberIndex
                        || value.getSubscriberIndex() == subscriberDetail.getMbrUserIndex())
                    hierarchies.add(value);
                else
                    continue;
            }
            if (!hierarchies.isEmpty())
            {
                List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(subscriberIndex);
                hierarchies.addAll(children);
                LOGGER.info("hierarchies:" + hierarchies);
                createJsonResponse(hierarchies, delegateResponse);
            }
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUBSCRIBER_NOT_EXIST);
        }
    }


    // Helper method to create a JSON response from a list of hierarchies and set it on
    /**
     * Constructs a JSON response from the list of SubscriberHierarchy objects. This
     * method takes the hierarchies and converts them into a JSON format, setting the
     * result into the provided DelegateResponse object.
     *
     * @param hierarchies The list of SubscriberHierarchy objects to be included in the
     *            response.
     * @param delegateResponse The DelegateResponse object where the JSON response will be
     *            set.
     *
     * @AIGeneratedComment.
     */
    // the delegate response
    private void createJsonResponse(List<SubscriberHierarchy> hierarchies, DelegateResponse delegateResponse)
            throws JSONException, PortalException, SystemException
    {
        delegateResponse.setValue("SubscriberHierarchy", SubscriberHierarchyFacade.convertHierarchiesToJsonList(hierarchies));
    }
}