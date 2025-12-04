package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the validation of email uniqueness for subscribers.
 *
 * This class extends RequestProcessorAbstract to provide functionality for validating
 * that email addresses are unique across all subscribers in the system. It performs
 * case-insensitive uniqueness checking and handles both new subscriber creation and
 * existing subscriber updates. The processor ensures that email addresses are unique
 * within the system.
 *
 * @author mukesh.dadarwal
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateUniqueEmailProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(ValidateUniqueEmailProcessor.class);


    /**
     * Constructor for ValidateUniqueEmailProcessor.
     *
     * Initializes a new instance of the processor used for validation of email
     * uniqueness. This constructor may throw an exception if there is an issue with the
     * setup or configuration required for the validation process.
     *
     * @throws Exception if there is a failure during processor initialization.
     */
    public ValidateUniqueEmailProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for email uniqueness validation.
     *
     * This method performs email uniqueness verification. It handles both new subscriber
     * creation and existing subscriber updates by excluding the current user from
     * duplicate checks during updates. The method provides detailed error responses for
     * various validation failures.
     *
     * @param ctx The DelegateContext containing the request and environment data.
     * @return The DelegateResponse representing the outcome of the email validation.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String email = ctx.getStringValue("email");
            if (StringUtils.isEmpty(email))
            {
                logger.debug("Email parameter is empty or null, skipping validation");
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
                return response;
            }
            String currentSubscriberId = ctx.getStringValue("subscriberId");
            long currentSubscriberIndex = 0;
            if (StringUtils.isNotEmpty(currentSubscriberId))
            {
                try
                {
                    Subscriber currentSubscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                    if (currentSubscriber == null)
                    {
                        currentSubscriber = SubscriberLocalServiceUtil.getSubscriber(currentSubscriberId);
                    }
                    currentSubscriberIndex = currentSubscriber.getSubscriberIndex();
                    logger.debug("Validating email for existing subscriber: " + currentSubscriberId + ", index: " + currentSubscriberIndex);
                }
                catch (PortalException e)
                {
                    logger.warn("Could not find current subscriber with ID: " + currentSubscriberId + ". Treating as new subscriber.");
                }
            }
            if (isEmailAlreadyExists(email, currentSubscriberIndex))
            {
                logger.warn("Duplicate email found: " + email);
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_DUPLICATE_EMAIL_ADDRESS, email);
                return response;
            }
            logger.debug("Email validation successful for: " + email);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger.error("Unexpected error during email validation: " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_VALIDATE_EMAIL, e.getMessage());
        }
        return response;
    }


    /**
     * Checks if a subscriber with the provided email address already exists in the system
     * using case-insensitive comparison.
     *
     * This method queries the database to determine if any subscriber detail record
     * already contains the specified email address. It performs case-insensitive
     * comparison and handles exceptions appropriately. For update scenarios, it excludes
     * the current user from the duplicate check.
     *
     * @param email The normalized email address to check for duplicates (should be
     *            lowercase)
     * @param currentSubscriberIndex The subscriber index of the current user (0 if new
     *            user)
     * @return true if a subscriber with the email already exists (excluding current
     *         user), false otherwise
     * @throws SystemException if there is a system-level error during the database query
     */
    private boolean isEmailAlreadyExists(String email, long currentSubscriberIndex) throws SystemException
    {
        if (email == null || email.trim().isEmpty())
        {
            return false;
        }
        try
        {
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetailsByEmail(email);
            if (subscriberDetail == null)
            {
                return false;
            }
            if (currentSubscriberIndex == 0)
            {
                return true;
            }
            return currentSubscriberIndex != subscriberDetail.getUserIndex();
        }
        catch (SystemException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            return false;
        }
    }
}