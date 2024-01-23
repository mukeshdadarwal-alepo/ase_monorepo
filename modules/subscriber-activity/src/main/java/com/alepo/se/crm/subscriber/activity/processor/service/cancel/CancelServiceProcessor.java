/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.cancel;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Arrays;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class CancelServiceProcessor is used to cancel the services associated with a
 * subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new cancel service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public CancelServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        if (ctx.containsKey("serviceTransactionIndex") && !StringUtils.isEmpty(ctx.getStringValue("serviceTransactionIndex")))
        {
            try
            {
                // Get the serviceTransactionIndex from the context
                String serviceTransactionIndexes = ctx.getStringValue("serviceTransactionIndex");
                long[] serviceTransactionIndexArray = Arrays.stream(serviceTransactionIndexes.split(",")).mapToLong(Long::parseLong).toArray();
                int maxCancelServiceAllowed = Integer
                        .parseInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "maxModifyServiceAllowed"));
                if (serviceTransactionIndexArray.length > maxCancelServiceAllowed)
                {
                    // Set error in response maxCancelServiceAllowed is exceeded
                    logger_.info("Maximum limit of service cancellation allowed exceeded.");
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MAX_MODIFY_SERVICE_ALLOWED,
                            String.valueOf(maxCancelServiceAllowed));
                    return response;
                }
            }
            catch (NumberFormatException | SystemException e)
            {
                logger_.error("Error during processing service cancellation: " + e.getMessage());
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
                return response;
            }
        }
        // Canceling the services
        return serviceFacade.cancelSubscriberService(ctx);
    }
}
