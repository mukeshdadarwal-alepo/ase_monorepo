package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


/**
 * The ActivateServiceProcessor class is responsible for processing service activation
 * requests.
 *
 * This class extends RequestProcessorAbstract to inherit the framework for processing
 * requests and implements the specific logic required to activate services as per
 * business requirements. It defines the necessary methods and utilizes helper classes to
 * complete the activation process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ActivateServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ActivateServiceProcessor.
     *
     * Initializes a new instance of the ActivateServiceProcessor, which is responsible
     * for handling service activation requests. It may throw an AlepoCustomException if
     * an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to a custom exception
     *             condition.
     *
     * @AIGeneratedComment.
     */
    public ActivateServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service activation request.
     *
     * This method takes a DelegateContext object containing request data and orchestrates
     * the necessary steps to activate a service. It may interact with other systems,
     * validate the request, and perform the activation process.
     *
     * @param ctx The context of the delegate containing necessary data to process the
     *            request.
     * @return A DelegateResponse object representing the outcome of the service
     *         activation process.
     *
     * @AIGeneratedComment.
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
                if (StringUtils.isBlank(ctx.getStringValue("serviceTransactionIndex")))
                {
                    throw new AlepoRollBackException(BasicErrorCodes.KEY_EMPTY_SERVICE_TRANSACTION_INDEX);
                }
                String serviceTransactionIndexes = ctx.getStringValue("serviceTransactionIndex");
                long[] serviceTransactionIndexArray = Arrays.stream(serviceTransactionIndexes.split(",")).mapToLong(Long::parseLong).toArray();
                int maxActivateServiceAllowed = Integer
                        .parseInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "maxModifyServiceAllowed"));
                if (serviceTransactionIndexArray.length > maxActivateServiceAllowed)
                {
                    logger_.info("Maximum limit of service activation allowed exceeded.");
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MAX_MODIFY_SERVICE_ALLOWED,
                            String.valueOf(maxActivateServiceAllowed));
                    return response;
                }
                List<Long> servicesToActivate = new ArrayList<>();
                List<Long> skippedServices = new ArrayList<>();
                for (long serviceTransactionIndex : serviceTransactionIndexArray)
                {
                    ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                    if (serviceTransaction.getState() == ServiceState.ACTIVE.getIntValue())
                    {
                        skippedServices.add(serviceTransactionIndex);
                    }
                    else
                    {
                        servicesToActivate.add(serviceTransactionIndex);
                    }
                }
                if (servicesToActivate.isEmpty())
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_ALREADY_ACTIVE_SERVICE);
                    return response;
                }
                ctx.setValue("serviceTransactionIndex", servicesToActivate.stream().map(String::valueOf).collect(Collectors.joining(",")));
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
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}
