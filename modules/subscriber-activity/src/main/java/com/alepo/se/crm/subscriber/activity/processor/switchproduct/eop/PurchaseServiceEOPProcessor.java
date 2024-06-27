package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * The PurchaseServiceEOPProcessor class is responsible for processing end-of-purchase
 * (EOP) service requests.
 *
 * It extends RequestProcessorAbstract to inherit the standard request processing
 * capabilities and provides additional logic specific to purchase service operations.
 *
 * @author jitendra.jaware
 *
 * @AIGeneratedComment.
 */
@Component(service = RequestProcessorAbstract.class)
public class PurchaseServiceEOPProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PurchaseServiceEOPProcessor that initializes the processor for
     * handling purchase service requests.
     *
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public PurchaseServiceEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service request using the provided delegate context.
     *
     * @param ctx The delegate context with all necessary information to process the
     *            request.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            createServiceRequest(ctx, subscriber);
            ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
            serviceFacade.purchaseServices(ctx);
        }
        catch (SystemException se)
        {
            logger_.error(se);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_PURCHASE_SERVICE_IN_EOP_SWITCH);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_PURCHASE_SERVICE_IN_EOP_SWITCH);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * Creates a service request for a given subscriber within the provided delegate
     * context.
     *
     * @param ctx The delegate context containing the environment and state for this
     *            request.
     * @param subscriber The subscriber for whom the service request is being created.
     * @throws PortalException If an error related to the portal operations occurs.
     * @throws SystemException If a system-level error is encountered during the creation
     *             of the request.
     *
     * @AIGeneratedComment.
     */
    public void createServiceRequest(DelegateContext ctx, Subscriber subscriber) throws PortalException, SystemException
    {
        String serviceIndex = (String) ctx.getValue("serviceIndex");
        String serviceOptionIndex = (String) ctx.getValue("serviceOptionIndex");
        Services service = ServicesLocalServiceUtil.getServices(GetterUtil.getLong(serviceIndex));
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(GetterUtil.getLong(serviceOptionIndex));
        Map<String, ServiceParameters> serviceParametersMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        StringBuilder parameters = new StringBuilder();
        for (Entry<String, ServiceParameters> entry : serviceParametersMap.entrySet())
        {
            ServiceParameters objServiceParameters = entry.getValue();
            parameters.append(StringPool.SEMICOLON);
            parameters.append(objServiceParameters.getParameterName());
            parameters.append(StringPool.EQUAL);
            parameters.append(getParameterValue(objServiceParameters, subscriber));
        }
        parameters.deleteCharAt(0);
        logger_.debug(" Service Parameters : " + parameters);
        ctx.setValue("service_" + service.getServiceName(), serviceOption.getServiceOptionName());
        ctx.setValue(service.getServiceName() + "_parameters", parameters.toString());
    }


    /**
     * Extracts the parameter value from service parameters based on the subscriber's
     * information.
     *
     * @param objServiceParameters The service parameters containing various settings.
     * @param subscriber The subscriber whose parameter value is to be retrieved.
     * @return The extracted parameter value as a String.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private String getParameterValue(ServiceParameters objServiceParameters, Subscriber subscriber) throws SystemException, PortalException
    {
        String parameterValue = "";
        if (!StringUtils.isEmpty(objServiceParameters.getStoreValueIn()))
        {
            if ("inventorylist".equalsIgnoreCase(objServiceParameters.getExternalProcessor()) && objServiceParameters.getInventoryTypeIndex() != 0
                    && StringUtils.isNotEmpty(objServiceParameters.getServiceTransactionColumn()))
            {
                InventoryRepository inventoryRepository = getCarryForwardedInvetory(objServiceParameters.getInventoryTypeIndex());
                if (inventoryRepository != null)
                {
                    parameterValue = inventoryRepository.getInventoryItem();
                }
            }
            else
            {
                String[] values = objServiceParameters.getStoreValueIn().split("\\.");
                String tableName = values[0];
                String columnName = values[1];
                logger_.debug("tableName : " + tableName + " columnName : " + columnName);
                if ("ServicesTransactions".equalsIgnoreCase(tableName))
                {
                    List<Object> transactions = new ArrayList<Object>();
                    DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
                    if (ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD))
                    {
                        Map<Long, ServicesTransactions> rollBackTxns = (Map<Long, ServicesTransactions>) ctx.getValue("rollbackTransaction");
                        for (ServicesTransactions transaction : rollBackTxns.values())
                        {
                            if (transaction.getState() == 0 && objServiceParameters.getServiceIndex() == transaction.getServiceIndex()
                                    && transaction.fetchServiceOption() != null && transaction.fetchServiceOption().getPurchaseOption() == 0)
                            {
                                transactions.add(transaction);
                                break;
                            }
                        }
                    }
                    else
                    {
                        transactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(ServicesTransactionsLocalServiceUtil.dynamicQuery()
                                .add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex()))
                                .add(RestrictionsFactoryUtil.eq("serviceIndex", objServiceParameters.getServiceIndex()))
                                .addOrder(OrderFactoryUtil.desc("startDate")));
                    }
                    if (!transactions.isEmpty())
                    {
                        ServicesTransactions servicesTransactions = (ServicesTransactions) transactions.get(0);
                        parameterValue = UIHelper.getValue(servicesTransactions, columnName);
                        logger_.debug("parameterValue  : " + parameterValue);
                    }
                }
                else if ("Subscriber".equalsIgnoreCase(tableName))
                {
                    parameterValue = UIHelper.getValue(subscriber, columnName);
                    logger_.debug("parameterValue  : " + parameterValue);
                }
            }
        }
        return parameterValue;
    }


    /**
     * Retrieves the carry-forwarded inventory repository for a specific inventory type.
     *
     * @param inventoryTypeIndex The index representing the inventory type.
     * @return The InventoryRepository instance associated with the given inventory type
     *         index.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getCarryForwardedInvetory(int inventoryTypeIndex)
    {
        List<InventoryRepository> inventoryRepositories = CanceledInventoriesThreadLocal.getCanceledInventories();
        for (InventoryRepository inv : inventoryRepositories)
        {
            if (inv.getInventoryTypeIndex() == inventoryTypeIndex)
            {
                logger_.info("carrry forword inventories" + inv.getInventoryItem());
                CanceledInventoriesThreadLocal.removeInventory(inv);
                return inv;
            }
        }
        return null;
    }
}
