/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import java.util.Arrays;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class UpdateServiceProcessor is used to update the single or multiple services of a
 * subscriber.
 */
public class ActivateServiceProcessor extends RequestProcessor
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
