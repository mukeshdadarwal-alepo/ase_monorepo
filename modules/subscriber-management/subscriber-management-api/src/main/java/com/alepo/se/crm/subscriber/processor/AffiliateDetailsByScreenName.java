package com.alepo.se.crm.subscriber.processor;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
@Component(service = RequestProcessorAbstract.class)
public class AffiliateDetailsByScreenName extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AffiliateDetailsByScreenName.class);
    private static final String SCREEN_NAME = "screenName";
    private final String SCREENNAME_QUERY_ID = "affiliatedetails.screenname";
    String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
            "associateAffiliateWithPlan");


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
            logger_.debug("Parameter SCREEN_NAME missing");
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, SCREEN_NAME);
            return response;
        }
        else
        {
            try
            {
                String query = SqlQueriesUtil.getInstance().getQuery(SCREENNAME_QUERY_ID);
                logger.debug(query);
                query = query.replace("WHERE_CLAUSE", "screenName='" + ctx.getValue("screenName") + "'");
                logger.debug(query);
                List<Object> id = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
                String userId = String.valueOf(id.get(0));
                logger.debug(userId);
                SystemUserExtended sysext = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(Long.valueOf(userId));
                Long index = sysext.getAffiliateIndex();
                logger.debug(index);
                Affiliates af = AffiliatesLocalServiceUtil.getAffiliates(index);
                String name = af.getAffiliateName();
                logger.debug(name);
                Subscriber sr = SubscriberLocalServiceUtil.getSubscriber(af.getUserIndex());
                double balance = sr.getUserPaymentBalance();
                double allocatedLimit = sr.getMaxDebt();
                double remainingLimit = sr.getUserPaymentBalance() > 0 ? sr.getMaxDebt() : sr.getUserPaymentBalance() + sr.getMaxDebt();
                if (associateAffiliateWithPlan.equals("false"))
                {
                    balance = af.getUserPaymentBalance();
                    allocatedLimit = af.getCreditLimit();
                    remainingLimit = af.getUserPaymentBalance() > 0 ? af.getCreditLimit() : af.getUserPaymentBalance() + af.getCreditLimit();
                }
                logger.debug(balance);
                logger.debug(allocatedLimit);
                logger.debug(remainingLimit);
                response.setValue("Affiliate Name", name);
                response.setValue("Affiliate Index", index);
                response.setValue("Payment Balance", balance);
                response.setValue("Credit Limit", allocatedLimit);
                response.setValue("Remaining Credit Limit", remainingLimit);
                logger.debug(response);
            }
            catch (SystemException | PortalException e)
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_ERROR_WHILE_FETCHING_DETAILS, e.getMessage());
            }
            return response;
        }
    }
}