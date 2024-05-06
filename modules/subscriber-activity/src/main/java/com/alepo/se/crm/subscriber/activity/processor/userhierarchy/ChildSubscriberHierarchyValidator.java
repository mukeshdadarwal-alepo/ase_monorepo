package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public final class ChildSubscriberHierarchyValidator extends RequestProcessorAbstract
{

    // LOGGER to log information, debug messages, and errors.
    private static final Log LOGGER = LogFactoryUtil.getLog(ChildSubscriberHierarchyValidator.class);
    private String operation = StringPool.BLANK;


    public ChildSubscriberHierarchyValidator() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the request to validate child user existence within a parent user's
     * hierarchy.
     * 
     * @param delegateContext Context of the delegate containing operation codes and
     *            subscriber IDs.
     * @return DelegateResponse with validation results.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext delegateContext)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        this.operation = delegateContext.getOperationCode();
        // Set the status to success, which may be updated based on validation outcomes.
        delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        LOGGER.debug("Starting validation for child subscriber within parent subscriber hierarchy");
        // Perform the validation of child existence within the parent hierarchy.
        validateChildExistsInParentHierarchy(delegateContext, delegateResponse);
        // Return the populated response object.
        return delegateResponse;
    }


    /**
     * Validates if the child subscriber exists within the parent subscriber's hierarchy.
     * 
     * @param context Context including parent and child subscriber IDs.
     * @param response Response object to set the validation result.
     */
    private void validateChildExistsInParentHierarchy(DelegateContext context, DelegateResponse response)
    {
        // Extract parent and child subscriber IDs from the context.
        String parentSubscriberId = context.getStringValue("parentSubscriberId");
        String childSubscriberId = context.getStringValue("childSubscriberId");
        LOGGER.debug("Validating child subscriber ID " + childSubscriberId + " within parent subscriber ID " + parentSubscriberId);
        // Ensure neither parent nor child subscriber IDs are empty.
        if (StringUtils.isEmpty(parentSubscriberId) || StringUtils.isEmpty(childSubscriberId))
        {
            LOGGER.error("Parent or child subscriber ID is empty. Parent ID " + parentSubscriberId + ", Child ID " + childSubscriberId);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_CHILD_SUBSCRIBER_IN_PARENT_HIERARCHY,
                    "Parent or child subscriber ID cannot be empty.");
            return;
        }
        // Retrieve numeric indices for both subscribers
        long parentSubscriberIndex = getSubscriberIndexFromSubscriberId(parentSubscriberId, response);
        if (parentSubscriberIndex == 0)
            return;
        long childSubscriberIndex = getSubscriberIndexFromSubscriberId(childSubscriberId, response);
        if (childSubscriberIndex == 0)
            return;
        // Log the indices for debugging purposes.
        LOGGER.debug("Fetched subscriber indices - Child: " + childSubscriberIndex + ", Parent: " + parentSubscriberIndex);
        // Checking if the child ID is within the parent's hierarchy.
        Set<String> childSubscriberIds = SubscriberHierarchyFacade.findSubscriberChildrenIds(parentSubscriberIndex);
        boolean isValidChildSubscriber = childSubscriberIds.contains(childSubscriberId);
        // Log the validation result for debugging.
        LOGGER.info("Validation result for child ID " + childSubscriberId + " in parent hierarchy: " + isValidChildSubscriber);
        // Update the response with the validation result and involved subscriber IDs
        response.setValue("isValidChildSubscriber", isValidChildSubscriber);
        response.setValue("parentSubscriberId", parentSubscriberId);
        response.setValue("childSubscriberId", childSubscriberId);
    }


    /**
     * Retrieves the subscriber index using the subscriber ID.
     * 
     * @param subscriberId ID of the subscriber.
     * @param response Response object to report errors.
     * @return The subscriber index or 0 if an error occurs.
     */
    private long getSubscriberIndexFromSubscriberId(String subscriberId, DelegateResponse response)
    {
        long subscriberIndex = 0;
        try
        {
            // Attempt to retrieve the subscriber's index using their ID
            subscriberIndex = SubscriberLocalServiceUtil.getSubscriber(subscriberId).getSubscriberIndex();
        }
        catch (NoSuchSubscriberException | SystemException e)
        {
            LOGGER.error("Failed to retrieve subscriber index for the subscriber ID " + subscriberId, e);
            // Setting an error status on the response object to indicate the failure
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_CHILD_SUBSCRIBER_IN_PARENT_HIERARCHY,
                    "No subscriber exists for the subscriber ID " + subscriberId);
        }
        return subscriberIndex;
    }
}