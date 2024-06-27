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


/**
 * Provides implementation for processing service cancellation requests.
 *
 * The CancelServiceProcessor class extends the RequestProcessorAbstract class to provide
 * specific logic for handling cancellation of services. It is responsible for
 * orchestrating the steps involved in the service cancellation process, such as
 * validating the request, updating service status, and communicating with other system
 * components.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CancelServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the CancelServiceProcessor class. This constructor
     * may throw an AlepoCustomException if an error occurs during the initialization
     * process, such as failure to load necessary resources or configuration issues.
     *
     * @throws AlepoCustomException if initialization fails due to custom business logic
     *             conditions.
     *
     * @AIGeneratedComment.
     */
    public CancelServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service request within the given delegate context. This
     * method is responsible for handling the business logic associated with a service
     * cancellation request. It ensures that all necessary validations and operations are
     * performed before a service is canceled.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
