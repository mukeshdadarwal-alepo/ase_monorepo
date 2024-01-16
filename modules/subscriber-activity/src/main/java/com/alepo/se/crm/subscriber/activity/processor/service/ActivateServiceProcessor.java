/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Arrays;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateServiceProcessor is used to update the single or multiple services of a
 * subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class ActivateServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new updated service processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public ActivateServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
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
        try
        {
            ServiceFacade serviceFacade = ServiceFacade.getInstance();
            // Get the serviceTransactionIndex from the context
            if (!ctx.containsKey("subscriptionIdentifierIndex") && ctx.containsKey("serviceTransactionIndex"))
            {
                String serviceTransactionIndexes = ctx.getStringValue("serviceTransactionIndex");
                long[] serviceTransactionIndexArray = Arrays.stream(serviceTransactionIndexes.split(",")).mapToLong(Long::parseLong).toArray();
                int maxActivateServiceAllowed = Integer
                        .parseInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "maxModifyServiceAllowed"));
                if (serviceTransactionIndexArray.length > maxActivateServiceAllowed)
                {
                    // Set error in response maxActivateServiceAllowed is exceeded
                    logger_.info("Maximum limit of service activation allowed exceeded.");
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MAX_MODIFY_SERVICE_ALLOWED,
                            String.valueOf(maxActivateServiceAllowed));
                    return response;
                }
            }
            // Activate the services
            serviceFacade.activateService(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.trace(e);
            response.setStatus(operation, e);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}
