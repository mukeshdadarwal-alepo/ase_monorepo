package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.workflow.WorkflowConstants;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of requests to retrieve affiliate details by screen name.
 *
 * This class extends RequestProcessorAbstract and is responsible for managing requests
 * that involve fetching and responding with affiliate details based on a given screen
 * name. It utilizes helper methods to perform the necessary retrieval and response
 * preparation.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateDetailsByScreenName extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateDetailsByScreenName.class);
    private static final String SCREEN_NAME = "screenName";
    private final String SCREENNAME_QUERY_ID = "affiliatedetails.screenname";


    /**
     * Constructs a new AffiliateDetailsByScreenName instance. This constructor
     * initializes the object and may throw an AlepoCustomException if initialization
     * fails.
     *
     * @throws AlepoCustomException If there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public AffiliateDetailsByScreenName() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming delegate request and returns a response. This method serves
     * as the main entry point for processing the request contained within the
     * DelegateContext. It orchestrates the flow of fetching affiliate details and
     * preparing the response.
     *
     * @param ctx The delegate context containing request information.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getAffiliateDetailsByScreenName(ctx);
    }


    /**
     * Retrieves affiliate details based on the screen name provided within the delegate
     * context. This method queries the system for the affiliate's details using the
     * screen name found in the context and returns a populated DelegateResponse object
     * with the affiliate's information.
     *
     * @param ctx The delegate context containing the screen name and other relevant
     *            information.
     * @return A DelegateResponse object containing the affiliate's details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getAffiliateDetailsByScreenName(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
        String inputScreenName = ctx.getStringValue(SCREEN_NAME);
        String query = SqlQueriesUtil.getInstance().getQuery(SCREENNAME_QUERY_ID).replace("userid", "userid, status").replace("WHERE_CLAUSE",
                SCREEN_NAME + "='" + inputScreenName + "'");
        logger.debug("Executing query : " + query);
        List<Object> userObject = CustomQueryLocalServiceUtil.queryResultSet(query, 10);
        // Checking whether the system user exists with the provided screen name
        if (userObject.isEmpty())
        {
            logger.info("No system user exists with screen name " + inputScreenName);
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SYSTEM_USER_NOT_EXIST, inputScreenName);
            return response;
        }
        Object[] idAndStatus = (Object[]) userObject.get(0);
        try
        {
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(
                    SystemUserExtendedLocalServiceUtil.getSystemUserExtended(Long.valueOf(String.valueOf(idAndStatus[0]))).getAffiliateIndex());
            // Checking whether the affiliate is active or not
            if (affiliate.getAccountStatus() != AffiliateState.Active.getIntValue())
            {
                logger.info("The system user's affiliate with affiliate name " + affiliate.getAffiliateName() + " is not in active state");
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_AFFILIATE_NOT_ACTIVE, affiliate.getAffiliateName());
                return response;
            }
            return prepareResponse(response, inputScreenName, affiliate, idAndStatus);
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_ERROR_WHILE_FETCHING_DETAILS, e.getMessage());
            return response;
        }
    }


    /**
     * Prepares a response object by setting affiliate details and status information
     * based on the screen name provided. This method populates the DelegateResponse with
     * the necessary information from the affiliate and the corresponding id and status,
     * which are passed as an array.
     *
     * @param delegateResponse The initial delegate response object to be populated.
     * @param screenName The screen name used to identify the affiliate.
     * @param affiliate The affiliate object containing detailed information.
     * @param idAndStatus An array containing the affiliate's ID and status.
     * @return The updated DelegateResponse object with the affiliate's details and
     *         status.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse prepareResponse(DelegateResponse delegateResponse, String screenName, Affiliates affiliate, Object[] idAndStatus)
            throws PortalException
    {
        DelegateResponse response = delegateResponse;
        // Checking whether the system user is active or inactive
        if (WorkflowConstants.STATUS_INACTIVE == Integer.parseInt(String.valueOf(idAndStatus[1])))
        {
            logger.info("The system user with the screen name " + screenName + " is not in active state");
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SYSTEM_USER_NOT_ACTIVE, screenName);
            return response;
        }
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getUserIndex());
        boolean associateAffiliateWithPlan = GetterUtil
                .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan"));
        double balance, allocatedLimit, remainingLimit = 0.0;
        if (associateAffiliateWithPlan)
        {
            logger.debug("The affiliate is associated with an plan");
            balance = subscriber.getUserPaymentBalance();
            allocatedLimit = subscriber.getMaxDebt();
            remainingLimit = subscriber.getUserPaymentBalance() > 0
                    ? subscriber.getMaxDebt()
                    : subscriber.getUserPaymentBalance() + subscriber.getMaxDebt();
        }
        else
        {
            logger.debug("The affiliate is not associated with any plan");
            balance = affiliate.getUserPaymentBalance();
            allocatedLimit = affiliate.getCreditLimit();
            remainingLimit = affiliate.getUserPaymentBalance() > 0
                    ? affiliate.getCreditLimit()
                    : affiliate.getUserPaymentBalance() + affiliate.getCreditLimit();
        }
        response.setValue("Affiliate Name", affiliate.getAffiliateName());
        response.setValue("Affiliate Index", affiliate.getAffiliateIndex());
        response.setValue("Payment Balance", balance);
        response.setValue("Credit Limit", allocatedLimit);
        response.setValue("Remaining Credit Limit", remainingLimit);
        logger.info("Successfully fetched the affiliate details for the screen name " + screenName);
        return response;
    }
}