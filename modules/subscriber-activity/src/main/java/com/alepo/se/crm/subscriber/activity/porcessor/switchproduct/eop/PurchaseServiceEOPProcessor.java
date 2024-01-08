package com.alepo.se.crm.subscriber.activity.porcessor.switchproduct.eop;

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
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;


public class PurchaseServiceEOPProcessor extends RequestProcessor
{

    public PurchaseServiceEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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


    private String getParameterValue(ServiceParameters objServiceParameters, Subscriber subscriber) throws SystemException,
            PortalException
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
                        transactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(DynamicQueryFactoryUtil.forClass(ServicesTransactions.class)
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
