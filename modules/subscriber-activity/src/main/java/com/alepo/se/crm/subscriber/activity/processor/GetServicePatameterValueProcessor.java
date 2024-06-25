/**
 * 
 */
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
 * The class GetServicePatameterValueProcessor extends an request processor to fetch the
 * service parameter values.
 */
@Component(service = RequestProcessorAbstract.class)
public class GetServicePatameterValueProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new service parameter value processor.
     *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public GetServicePatameterValueProcessor() throws AlepoCustomException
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
     * Processes the service transactions.
     *
     * @param serviceParameterName
     * @param serviceTranList
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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
     * Returns the parameter value.
     *
     * @param serviceParameterName
     * @param serviceFacade
     * @param parameterValues
     * @param serviceTans
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    private String getParameterValue(String serviceParameterName, ServicesTransactions serviceTans) throws SystemException, AlepoRollBackException
    {
        return ServiceFacade.getInstance().getServiceParameterValue(serviceTans, serviceParameterName);
    }


    /**
     * Returns the list of service transactions.
     *
     * @param ctx
     * @param serviceFacade
     * @param subscriberIndex
     * @param subscriber
     * @return
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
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
