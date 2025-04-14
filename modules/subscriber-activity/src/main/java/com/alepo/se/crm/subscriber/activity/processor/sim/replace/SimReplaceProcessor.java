package com.alepo.se.crm.subscriber.activity.processor.sim.replace;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Processor class responsible for handling SIM card replacement requests in the CRM
 * system. This processor supports two types of SIM replacements:
 * <ul>
 * <li>eSIM to eSIM replacement</li>
 * <li>Physical SIM to Physical SIM replacement</li>
 * </ul>
 * 
 * The processor validates the subscriber and service information, then processes the
 * replacement request based on the SIM type. For physical SIM replacements, it can either
 * use a provided IMSI or automatically select one from the inventory. For eSIM
 * replacements, it validates the EID (eUICC Identifier) to ensure it's different from the
 * existing one.
 *
 * @author Shubham.Mahajan
 * @version 1.0
 * @since 1.0
 */
@Component(service = RequestProcessorAbstract.class)
public class SimReplaceProcessor extends RequestProcessorAbstract
{

    private static final String SERVICE_PREFIX = "service_";
    private static final String PARAMETER_SUFFIX = "_parameters";
    private static final String SERVICE_IDENTIFIER_SUFFIX = "_identifier";


    /**
     * Constructor for SimReplaceProcessor.
     * 
     * @throws AlepoCustomException if initialization fails
     */
    public SimReplaceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a SIM replacement request.
     *
     * @param ctx The delegate context containing request parameters and subscriber
     *            information
     * @return DelegateResponse containing the status of the operation
     *
     * @throws AlepoRollBackException if:
     *             <ul>
     *             <li>Mandatory service name is missing</li>
     *             <li>Service identifier is missing or invalid</li>
     *             <li>Service is not associated with the user</li>
     *             <li>Required service parameters are missing</li>
     *             <li>For eSIM replacement, if EID parameter is missing or same as old
     *             EID</li>
     *             <li>For physical SIM replacement, if no IMSI is available in
     *             inventory</li>
     *             </ul>
     * @throws SystemException if there's a system-level error during processing
     * @throws PortalException if there's an error accessing portal services
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            validateSubscriber(ctx);
            boolean hasServiceKey = false;
            for (Entry<String, Object> entry : ctx.getKeyparamMap().entrySet())
            {
                hasServiceKey = ServiceRequestUtil.containsServiceName(entry);
                if (hasServiceKey)
                {
                    String serviceName = entry.getKey().replace(SERVICE_PREFIX, "");
                    String serviceParamToAppend = StringPool.BLANK;
                    Map<String, String> inputServiceParameters = ServiceRequestUtil.getInputParameterMap(ctx.getKeyparamMap(), serviceName);
                    boolean isEsimReplaceRequest = isEsimReplaceRequest(ctx, serviceName, inputServiceParameters);
                    if (isEsimReplaceRequest)
                    {
                        // eSIM to eSIM SIM replacement
                        serviceParamToAppend = "ESIM=TRUE";
                    }
                    else
                    {
                        // Physical to Physical SIM replacement
                        if (!inputServiceParameters.containsKey(StringPoolExt.IMSI))
                        {
                            InventoryRepository imsiInventory = selectRandomIMSI(ctx);
                            serviceParamToAppend = "IMSI=" + imsiInventory.getInventoryItem();
                        }
                        else
                        {
                            serviceParamToAppend = "IMSI=" + inputServiceParameters.get(StringPoolExt.IMSI);
                        }
                    }
                    updateServiceParameters(ctx, serviceParamToAppend, serviceName);
                    break;
                }
            }
            if (!hasServiceKey)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_NAME_KEY_MISSING);
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error in processing SIM replacement : " + e.getMessage(), e);
            response.setStatus(operation, e);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Error in processing SIM replacement : " + e.getMessage(), e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_SIM_REPLACE, e.getMessage());
        }
        return response;
    }


    /**
     * Validates if the request is for eSIM replacement and performs necessary checks.
     *
     * @param ctx The delegate context
     * @param serviceName The name of the service being processed
     * @param inputServiceParameters Map containing input service parameters
     * @return boolean true if it's an eSIM replacement request, false otherwise
     * @throws PortalException if there's an error accessing portal services
     * @throws AlepoRollBackException if validation fails
     */
    private boolean isEsimReplaceRequest(DelegateContext ctx, String serviceName, Map<String, String> inputServiceParameters)
            throws NumberFormatException, PortalException
    {
        try
        {
            if (!ctx.containsKey(serviceName + SERVICE_IDENTIFIER_SUFFIX)
                    || StringUtils.isBlank(ctx.getStringValue(serviceName + SERVICE_IDENTIFIER_SUFFIX)))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_IDENTIFIER_KEY_MISSING);
            }
            String serviceTransactionIndex = ctx.getStringValue(serviceName + SERVICE_IDENTIFIER_SUFFIX);
            ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil
                    .getServicesTransactions(Long.valueOf(serviceTransactionIndex));
            if (servicesTransaction.getUserIndex() != GetterUtil.getLong(ctx.getValue("subscriberIndex")))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SERVICE_NOT_ASSOCIATED_WITH_USER);
            }
            if (servicesTransaction.isEsimService())
            {
                if (!ctx.containsKey(serviceName + PARAMETER_SUFFIX) || StringUtils.isBlank(ctx.getStringValue(serviceName + PARAMETER_SUFFIX)))
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_PARAMETERS_KEY_MISSING);
                }
                String existingEID = servicesTransaction.getServiceParameterValue(StringPoolExt.EID);
                if (!inputServiceParameters.containsKey(StringPoolExt.EID))
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_PARAMETER_MISSING, StringPoolExt.EID);
                }
                String inputEID = inputServiceParameters.get(StringPoolExt.EID);
                if (StringUtils.equals(inputEID.trim(), existingEID.trim()))
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_IS_SAME_AS_OLD);
                }
                return true;
            }
            return false;
        }
        catch (NumberFormatException e)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SERVICE_IDENTIFIER_IS_NOT_NUMBER);
        }
    }


    /**
     * Validates the subscriber information and updates the context with subscriber index.
     *
     * @param ctx The delegate context
     * @throws NoSuchSubscriberException if subscriber is not found
     * @throws SystemException if there's a system-level error
     */
    private void validateSubscriber(DelegateContext ctx) throws NoSuchSubscriberException, SystemException
    {
        String subscriberId = ctx.getStringValue("subscriberId");
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
        ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());
    }


    /**
     * Updates the service parameters with additional parameters required for SIM
     * replacement.
     *
     * @param ctx The delegate context
     * @param serviceParamToAppend The parameter to be appended
     * @param serviceName The name of the service
     */
    private void updateServiceParameters(DelegateContext ctx, String serviceParamToAppend, String serviceName)
    {
        String strInputDataParameters = ctx.getStringValue(serviceName + PARAMETER_SUFFIX);
        StringBuilder builder = new StringBuilder(strInputDataParameters);
        if (StringUtils.isNotBlank(strInputDataParameters) && !builder.toString().endsWith(StringPool.SEMICOLON))
        {
            builder.append(StringPool.SEMICOLON);
        }
        builder.append(serviceParamToAppend);
        strInputDataParameters = builder.toString();
        ctx.setValue(serviceName + PARAMETER_SUFFIX, strInputDataParameters);
    }


    /**
     * Selects a random IMSI from the inventory for physical SIM replacement.
     *
     * @param ctx The delegate context
     * @return InventoryRepository containing the selected IMSI
     * @throws NoSuchInventoryTypeException if IMSI inventory type is not found
     * @throws SystemException if there's a system-level error
     * @throws AlepoRollBackException if no IMSI is available in inventory
     */
    private InventoryRepository selectRandomIMSI(DelegateContext ctx) throws NoSuchInventoryTypeException, SystemException
    {
        String queryId = "INVENTORY_ALLOCATION_SERVICES.LIST";
        Map<String, Object> filterClause = new HashMap<>();
        Map<String, String> placeholders = new HashMap<>();
        InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(StringPoolExt.IMSI);
        filterClause.put("inventorytype.inventorytypeindex", inventoryType.getInventoryTypeIndex());
        placeholders.put("@userIndex@", ctx.getStringValue("subscriberIndex"));
        List<InventoryRepository> inventoryRepositoryList = InventoryRepositoryLocalServiceUtil.getInventoryRepositoryListByCustomQuery(queryId,
                filterClause, placeholders);
        if (inventoryRepositoryList.size() <= 0)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_UNAVAILABLE, StringPoolExt.IMSI);
        }
        return inventoryRepositoryList.get(0);
    }
}