package com.alepo.se.crm.subscriber.activity.processor.sim.replace;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class SimSwitchProcessor extends RequestProcessorAbstract
{

    private static final String SERVICE_PREFIX = "service_";
    private static final String PRARMETER_SUFIX = "_parameters";
    private static final String SERVICE_IDENTIFIER = "_identifier";


    public SimSwitchProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Map<String, Object> ctxRequestMap = ctx.getKeyparamMap();
            boolean hasServiceKey = false;
            for (Entry<String, Object> entry : ctxRequestMap.entrySet())
            {
                hasServiceKey = ServiceRequestUtil.containsServiceName(entry);
                if (hasServiceKey)
                {
                    String serviceName = entry.getKey().replace(SERVICE_PREFIX, "");
                    String serviceParamToAppend = StringPool.BLANK;
                    Map<String, String> inputDataParameters = ServiceRequestUtil.getInputParameterMap(ctxRequestMap, serviceName);
                    if (inputDataParameters.containsKey(StringPoolExt.EID))
                    {
                        // eSIM to eSIM SIM replacement
                        boolean isNewEid = isNewEid(ctx, serviceName, inputDataParameters.get(StringPoolExt.EID));
                        if (!isNewEid)
                        {
                            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_IS_SAME_AS_OLD);
                        }
                        serviceParamToAppend = "ESIM=true";
                    }
                    else
                    {
                        // Physical to Physical SIM replacement
                        InventoryRepository inventoryRepository = selectRandomIMSI();
                        serviceParamToAppend = "IMSI=" + inventoryRepository.getInventoryItem();
                    }
                    updateServiceParameters(ctx, serviceParamToAppend, serviceName);
                    break;
                }
            }
            if (!hasServiceKey)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_NAME_KEY_MISSING);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (Exception e)
        {
            logger_.error("Error in processing SIM replace : " + e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_SIM_REPLACE);
        }
        return response;
    }


    private boolean isNewEid(DelegateContext ctx, String serviceName, String newEID)
    {
        try
        {
            if (ctx.containsKey(serviceName + SERVICE_IDENTIFIER))
            {
                String serviceTransactionIndex = (String) ctx.getValue(serviceName + SERVICE_IDENTIFIER);
                ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil
                        .getServicesTransactions(Long.valueOf(serviceTransactionIndex));
                String oldEID = servicesTransaction.getServiceParameterValue(StringPoolExt.EID);
                if (!StringUtils.equals(newEID.trim(), oldEID.trim()))
                {
                    return true;
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_IDENTIFIER_KEY_MISSING);
            }
        }
        catch (NoSuchServicesException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (SystemException | NumberFormatException | PortalException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return false;
    }


    private void updateServiceParameters(DelegateContext ctx, String serviceParamToAppend, String serviceName)
    {
        String strInputDataParameters = ContextHelperUtil.getString(ctx.getValue(serviceName + PRARMETER_SUFIX));
        if (StringUtils.isNotEmpty(strInputDataParameters))
        {
            StringBuilder builder = new StringBuilder(strInputDataParameters);
            if (!builder.toString().endsWith(StringPool.SEMICOLON))
            {
                builder.append(StringPool.SEMICOLON);
            }
            builder.append(serviceParamToAppend);
            strInputDataParameters = builder.toString();
            ctx.setValue(serviceName + PRARMETER_SUFIX, strInputDataParameters);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_SERVICE_PARAMETERS_KEY_MISSING);
        }
    }


    private InventoryRepository selectRandomIMSI()
    {
        try
        {
            String queryId = "INVENTORY_ALLOCATION_SERVICES.LIST";
            Map<String, Object> filterClause = new HashMap<String, Object>();
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(StringPoolExt.IMSI);
            filterClause.put("inventorytype.inventorytypeindex", inventoryType.getInventoryTypeIndex());
            List<InventoryRepository> inventoryRepositoryList = InventoryRepositoryLocalServiceUtil.getInventoryRepositoryListByCustomQuery(queryId,
                    filterClause);
            if (inventoryRepositoryList.size() <= 0)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_UNAVAILABLE, StringPoolExt.IMSI);
            }
            return inventoryRepositoryList.get(0);
        }
        catch (NoSuchInventoryTypeException e)
        {
            logger_.error("Inventory type IMSI does not exist: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_TYPE_DOES_NOT_EXIST, StringPoolExt.IMSI);
        }
        catch (SystemException e)
        {
            logger_.error("Failed to get Inventory type IMSI: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_TO_ALLOCATE_RANDOM_INVENTORY, StringPoolExt.IMSI);
        }
    }
}
