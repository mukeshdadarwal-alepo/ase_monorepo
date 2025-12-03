package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of service parameter value retrieval in the Alepo system.
 *
 * This class extends the RequestProcessorAbstract and is responsible for the logic to
 * extract and process service parameter values from service transactions for subscribers.
 * It defines methods to handle the request, perform actions, and process transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetServicePatameterValueProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetServicePatameterValueProcessor. Initializes the processor and
     * sets up any necessary configurations.
     *
     * @throws AlepoCustomException If an error occurs during initialization that is
     *             specific to the Alepo system.
     *
     * @AIGeneratedComment.
     */
    public GetServicePatameterValueProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes an incoming request and triggers the appropriate action.
     *
     * @param ctx The delegate context containing the request and environmental data.
     * @return A DelegateResponse object that encapsulates the result of processing the
     *         request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response = performAction(ctx);
        }
        catch (AlepoCustomException alpExcp)
        {
            logger_.error(alpExcp);
            logger_.debug(alpExcp.getMessage());
            response.setStatus(alpExcp);
        }
        return response;
    }


    /**
     * Executes the main action of the processor based on the delegate context provided.
     *
     * @param ctx The delegate context containing data required to perform the action.
     * @return A DelegateResponse object representing the outcome of the action.
     * @throws AlepoCustomException If an exception specific to the Alepo system is
     *             encountered during action execution.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse performAction(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        long subscriberIndex = 0;
        Subscriber subscriber = null;
        String serviceParameterName = null;
        try
        {
            if (!ctx.containsKey("serviceParameter") && ctx.getValue("serviceParameter") == null)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING);
            }
            serviceParameterName = (String) ctx.getValue("serviceParameter");
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriber = (Subscriber) SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex").toString()));
                subscriberIndex = subscriber.getSubscriberIndex();
            }
            else if (ctx.containsKey("subscriberId"))
            {
                subscriber = (Subscriber) SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                subscriberIndex = subscriber.getSubscriberIndex();
            }
        }
        catch (PortalException portExcp)
        {
            logger_.error(portExcp);
            logger_.debug(portExcp.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException sysExcp)
        {
            logger_.error(sysExcp);
            logger_.debug(sysExcp.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        try
        {
            List<ServicesTransactions> serviceTranList = getServiceTransactions(ctx, subscriberIndex, subscriber);
            if (serviceTranList != null && !serviceTranList.isEmpty())
            {
                if (serviceParameterName.equalsIgnoreCase("subscriberId"))
                {
                    response.setValue(serviceParameterName,
                            SubscriberLocalServiceUtil.getSubscriber(serviceTranList.get(0).getUserIndex()).getSubscriberId());
                }
                else if (serviceParameterName.equalsIgnoreCase("subscriberIndex"))
                {
                    response.setValue(serviceParameterName, serviceTranList.get(0).getUserIndex());
                }
                else
                {
                    Set<String> parameterValues = processServiceTransaction(serviceParameterName, serviceTranList);
                    // if parameter value is not found
                    if (parameterValues.isEmpty())
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                    }
                    logger_.info("Get Service transaction by using service identifier." + StringUtils.join(parameterValues, StringPool.COMMA));
                    response.setValue(serviceParameterName, StringUtils.join(parameterValues, StringPool.COMMA));
                }
                response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
                return response;
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
        }
        catch (SystemException sysExcp)
        {
            logger_.error(sysExcp);     // NoSuchServiceParametersException
            logger_.debug(sysExcp.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, sysExcp.getMessage());
        }
        catch (PortalException portExcp)
        {
            logger_.error(portExcp);
            logger_.debug(portExcp.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, portExcp.getMessage());
        }
        catch (AlepoRollBackException arExcp)
        {
            logger_.error(arExcp);
            logger_.debug(arExcp.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), arExcp);
        }
    }


    /**
     * Processes service transactions to extract a set of unique parameter values.
     *
     * @param serviceParameterName The name of the service parameter to process.
     * @param serviceTranList The list of service transactions to be processed.
     * @return A set of unique values for the specified service parameter.
     *
     * @AIGeneratedComment.
     */
    private Set<String> processServiceTransaction(String serviceParameterName, List<ServicesTransactions> serviceTranList)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Set<String> parameterValues = new HashSet<String>();
        for (ServicesTransactions serviceTans : serviceTranList)
        {
            try
            {
                String parameterValue = getParameterValue(serviceParameterName, serviceTans);
                if (StringUtils.isNotBlank(parameterValue))
                {
                    parameterValues.add(parameterValue);
                }
            }
            catch (SystemException nspex)
            {
                logger_.debug(nspex.getMessage());
            }
        }
        logger_.info("Parameter value is : " + parameterValues.toString());
        return parameterValues;
    }


    /**
     * Extracts the value of a specified service parameter from a service transaction.
     *
     * @param serviceParameterName The name of the service parameter to retrieve.
     * @param serviceTans The service transaction from which to extract the parameter
     *            value.
     * @return The value of the service parameter as a String.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private String getParameterValue(String serviceParameterName, ServicesTransactions serviceTans) throws SystemException, AlepoRollBackException
    {
        return ServiceFacade.getInstance().getServiceParameterValue(serviceTans, serviceParameterName);
    }


    /**
     * Retrieves a list of service transactions for a given subscriber.
     *
     * @param ctx The delegate context containing environmental data.
     * @param subscriberIndex The index identifying the subscriber in the system.
     * @param subscriber The subscriber object for whom the transactions are to be
     *            retrieved.
     * @return A list of ServicesTransactions associated with the given subscriber.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> getServiceTransactions(DelegateContext ctx, long subscriberIndex, Subscriber subscriber)
            throws SystemException, AlepoRollBackException, PortalException
    {
        List<ServicesTransactions> serviceTranList = null;
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        if (subscriberIndex == 0L)
        {
            logger_.info("Get Service transaction by using service identifier.");
            String serviceIdentifier = "";
            for (String identifier : ServicesTransactionsLocalServiceUtil.getAllowedServiceIdentifiers())
            {
                if (ctx.containsKey(identifier) && ctx.getValue(identifier) != null)
                {
                    logger_.info("Get Service transaction by using [ " + identifier + " ] service identifier and identifier value is : "
                            + ctx.getValue(identifier));
                    serviceIdentifier = identifier;
                    break;
                }
            }
            if (StringUtils.isNotBlank(serviceIdentifier))
            {
                serviceTranList = serviceFacade.getServicesTransactionsByServiceIdentifier(serviceIdentifier.toLowerCase(),
                        (String) ctx.getValue(serviceIdentifier));
            }
        }
        else
        {
            // Fetch all other than canceled servicesTransactions
            serviceTranList = ServicesTransactionsLocalServiceUtil.getServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                    subscriber.getPIndex());
            logger_.info("Get Service transaction by using Subscriber Index." + subscriber.getSubscriberIndex());
        }
        return serviceTranList;
    }
}
