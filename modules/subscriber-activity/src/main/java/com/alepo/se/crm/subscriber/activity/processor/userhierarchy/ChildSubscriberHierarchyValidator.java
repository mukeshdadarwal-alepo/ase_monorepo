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


/**
 * Provides validation for child subscriber hierarchies in a telecommunications system.
 * This final class extends the RequestProcessorAbstract to enforce specific validation
 * rules ensuring that child subscribers are correctly positioned within their parent's
 * hierarchy. It encapsulates the business logic for the validation process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public final class ChildSubscriberHierarchyValidator extends RequestProcessorAbstract
{

    // LOGGER to log information, debug messages, and errors.
    private static final Log LOGGER = LogFactoryUtil.getLog(ChildSubscriberHierarchyValidator.class);
    private String operation = StringPool.BLANK;


    /**
     * Constructor for ChildSubscriberHierarchyValidator. Initializes a new instance of
     * the validator, potentially throwing an AlepoCustomException if there is an issue
     * during initialization (e.g., configuration errors).
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public ChildSubscriberHierarchyValidator() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and determines the response for child subscriber
     * hierarchy validation. This method orchestrates the validation workflow by utilizing
     * various helper methods to ensure the integrity of the subscriber hierarchy. The
     * resulting DelegateResponse encapsulates the outcome of the process.
     *
     * @param delegateContext The context of the delegate containing request-specific
     *            information.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
     * Validates whether a child subscriber exists within the parent subscriber's
     * hierarchy. This method checks the context to ensure that the child subscriber is
     * indeed part of the hierarchy represented in the response. If the validation fails,
     * it may throw an exception or handle the failure according to business rules.
     *
     * @param context The DelegateContext containing information about the current
     *            request.
     * @param response The DelegateResponse with the hierarchy to validate against.
     *
     * @AIGeneratedComment.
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
     * Retrieves the index of a subscriber within a hierarchy based on the subscriber's
     * ID. The method searches through the hierarchy data stored in the response and
     * returns the index position of the subscriber. If the subscriber ID is not found,
     * this method may return a special value indicating the absence (e.g., -1).
     *
     * @param subscriberId The unique identifier of the subscriber to search for.
     * @param response The DelegateResponse containing the hierarchy data.
     * @return The index of the subscriber if found, or a special value indicating not
     *         found.
     *
     * @AIGeneratedComment.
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