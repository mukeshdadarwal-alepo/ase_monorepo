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
 * Processor class responsible for fetching affiliate details based on screen name.
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateDetailsByScreenName extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateDetailsByScreenName.class);
    private static final String SCREEN_NAME = "screenName";
    private final String SCREENNAME_QUERY_ID = "affiliatedetails.screenname";
    boolean associateAffiliateWithPlan = GetterUtil
            .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan"));


    /**
     * Constructs an instance of AffiliateDetailsByScreenName processor.
     * 
     * @throws AlepoCustomException if there is an error during construction
     */
    public AffiliateDetailsByScreenName() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Overrides processRequest method of RequestProcessorAbstract to handle the incoming
     * request.
     *
     * @param ctx The context providing access to request-specific data.
     * @return A DelegateResponse instance representing the result of the processing.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getAffiliateDetailsByScreenName(ctx);
    }


    /**
     * Fetches the details of an affiliate using the given screen name from the
     * DelegateContext.
     *
     * @param ctx The context containing request data, specifically screen name
     * @return A response populated with the affiliate's details or an error status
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
     * Prepares the affiliate details in the DelegateResponse object.
     *
     * @param delegateResponse The response instance being populated with affiliate
     *            information.
     * @param screenName The screen name of the associated system user.
     * @param affiliate The affiliate entity to extract details from.
     * @param idAndStatus An array containing the system user's ID and status.
     * @return The updated DelegateResponse with added affiliate details.
     * @throws PortalException If there is an issue retrieving subscriber information from
     *             the service layer.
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
        double balance = subscriber.getUserPaymentBalance();
        double allocatedLimit = subscriber.getMaxDebt();
        double remainingLimit = subscriber.getUserPaymentBalance() > 0
                ? subscriber.getMaxDebt()
                : subscriber.getUserPaymentBalance() + subscriber.getMaxDebt();
        if (!associateAffiliateWithPlan)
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