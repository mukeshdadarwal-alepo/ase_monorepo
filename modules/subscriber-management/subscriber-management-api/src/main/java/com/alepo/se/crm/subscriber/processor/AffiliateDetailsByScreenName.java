package com.alepo.se.crm.subscriber.processor;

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


@Component(service = RequestProcessorAbstract.class)
public class AffiliateDetailsByScreenName extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateDetailsByScreenName.class);
    private static final String SCREEN_NAME = "screenName";
    private final String SCREENNAME_QUERY_ID = "affiliatedetails.screenname";
    boolean associateAffiliateWithPlan = GetterUtil
            .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan"));


    public AffiliateDetailsByScreenName() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getAffiliateDetailsByScreenName(ctx);
    }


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
        else
        {
            try
            {
                String query = SqlQueriesUtil.getInstance().getQuery(SCREENNAME_QUERY_ID);
                String inputScreenName = ctx.getStringValue("screenName");
                query = query.replace("userid", "userid" + "," + "active_");
                query = query.replace("WHERE_CLAUSE", "screenName='" + inputScreenName + "'");
                logger.debug("Executing query : " + query);
                List<Object> userObject = CustomQueryLocalServiceUtil.queryResultSet(query, 10);
                // Checking whether the system user exists with the provided screen name
                if (userObject.size() == 0)
                {
                    logger.info("No system user exist with screen name " + inputScreenName);
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SYSTEM_USER_NOT_EXIST, inputScreenName);
                    return response;
                }
                Object[] idAndStatus = (Object[]) userObject.get(0);
                Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(
                        SystemUserExtendedLocalServiceUtil.getSystemUserExtended(Long.valueOf(String.valueOf(idAndStatus[0]))).getAffiliateIndex());
                // Checking whether the affiliate is active or not
                if (affiliate.getAccountStatus() != AffiliateState.Active.getIntValue())
                {
                    logger.info("The system user's affiliate with affiliate name " + affiliate.getAffiliateName() + " is not in active state");
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_AFFILIATE_NOT_ACTIVE, affiliate.getAffiliateName());
                    return response;
                }
                // Checking whether the system user is active or inactive
                if ("0".equals(String.valueOf(idAndStatus[1])))
                {
                    logger.info("The system user with the screen name " + inputScreenName + " is not in active state");
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SYSTEM_USER_NOT_ACTIVE, inputScreenName);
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
                logger.info("Successfully fetched the affiliate details for the screen name " + inputScreenName);
            }
            catch (SystemException | PortalException e)
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_ERROR_WHILE_FETCHING_DETAILS, e.getMessage());
            }
            return response;
        }
    }
}