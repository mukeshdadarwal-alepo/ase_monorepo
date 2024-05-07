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
     * Primary method that processes the incoming request using DelegateContext.
     *
     * @param ctx The context containing request data
     * @return A response indicating success or failure of the process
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
        if (!ctx.containsKey("screenName"))
        {
            logger.info("Parameter " + SCREEN_NAME + " is missing");
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, SCREEN_NAME);
            return response;
        }
        String inputScreenName = ctx.getStringValue("screenName");
        String query = SqlQueriesUtil.getInstance().getQuery(SCREENNAME_QUERY_ID).replace("userid", "userid, active_").replace("WHERE_CLAUSE",
                "screenName='" + inputScreenName + "'");
        logger.debug("Executing query : " + query);
        List<Object> userObject = CustomQueryLocalServiceUtil.queryResultSet(query, 10);
        // Checking whether the system user exists with the provided screen name
        if (userObject.isEmpty() && userObject.size() == 0)
        {
            logger.info("No system user exist with screen name " + inputScreenName);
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
            return prepareResponse(inputScreenName, affiliate, idAndStatus);
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_ERROR_WHILE_FETCHING_DETAILS, e.getMessage());
            return response;
        }
    }


    /**
     * Prepares the response object with details of the affiliate.
     *
     * @param screenName The screen name of the affiliate's related system user
     * @param affiliate The affiliate entity with details to be returned
     * @param idAndStatus Array containing system user's ID and status
     * @return Response object populated with affiliate details.
     * @throws PortalException if there is a failure fetching subscriber details
     */
    private DelegateResponse prepareResponse(String screenName, Affiliates affiliate, Object[] idAndStatus) throws PortalException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        // Checking whether the system user is active or inactive
        if ("0".equals(String.valueOf(idAndStatus[1])))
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