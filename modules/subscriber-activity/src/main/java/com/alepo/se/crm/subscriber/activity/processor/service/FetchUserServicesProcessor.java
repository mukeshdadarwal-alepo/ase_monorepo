package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The FetchUserServicesProcessor class is responsible for processing requests to fetch
 * user services. It extends RequestProcessorAbstract to utilize common request processing
 * functionality and provides specific implementations for handling user service requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchUserServicesProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchUserServicesProcessor which initializes the processor. It may
     * throw an exception if the initialization fails due to configuration errors or other
     * issues.
     *
     * @throws Exception if there is a problem initializing the processor.
     *
     * @AIGeneratedComment.
     */
    public FetchUserServicesProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request using the provided delegate context. It analyzes the
     * context information and performs the necessary logic to generate a response.
     *
     * @param ctx The delegate context containing request data and environment
     *            information.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Set<String> serviceTransactionIndexSet = new HashSet<String>();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        StringBuilder bundledInventory = new StringBuilder();
        SimpleDateFormat simpleDateFormatdb = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String userId = "";
        Subscriber users = null;
        String endDate = "";
        try
        {
            if (ctx.containsKey("userId") && ctx.getValue("userId") != null)
            {
                userId = (String) ctx.getValue("userId");
                users = SubscriberLocalServiceUtil.getSubscriber(userId);
            }
            if (ctx.containsKey("rowMap"))
            {
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    StringBuilder template = new StringBuilder();
                    if (!serviceTransactionIndexSet.contains(tempMap.get("ServiceTransactionIndex")))
                    {
                        boolean isFirst = true;
                        bundledInventory.delete(0, bundledInventory.length());
                        Map<String, String> parameterMap = new ConcurrentHashMap<String, String>();
                        String optionName = GetterUtil.getString(tempMap.get("serviceOptionName"), "");
                        String optionDisplayName = GetterUtil.getString(tempMap.get("serviceOptionDisplayName"), "");
                        String serviceOptionIndex = GetterUtil.getString(tempMap.get("serviceOptionIndex"), "0");
                        String serviceName = GetterUtil.getString(tempMap.get("serviceName"), "");
                        String serviceDisplayName = GetterUtil.getString(tempMap.get("serviceDisplayName"), "");
                        String serviceIndex = GetterUtil.getString(tempMap.get("serviceIndex"), "0");
                        String serviceTransactionIndex = GetterUtil.getString(tempMap.get("ServiceTransactionIndex"), "0");
                        String purchaseOption = GetterUtil.getString(tempMap.get("purchaseOption"), "");
                        serviceTransactionIndexSet.add(serviceTransactionIndex);
                        ServiceOptions serviceOptionObj;
                        serviceOptionObj = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(serviceOptionIndex));
                        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptionObj);
                        for (Object paramKey : serviceParamMap.keySet().toArray())
                        {
                            ServiceParameters objServiceParameters = serviceParamMap.get(paramKey);
                            // code added to remove the service parameter of type DO not
                            // Dispaly.
                            if (objServiceParameters.getValueInputControl() != 7)
                            {
                                if (objServiceParameters.getStoreValueIn().contains("ServicesTransactions"))
                                {
                                    if (isFirst)
                                    {
                                        template = addParam(objServiceParameters, users, serviceTransactionIndex, bundledInventory, parameterMap);
                                        isFirst = false;
                                    }
                                    else
                                    {
                                        template.append("@@");
                                        template.append(
                                                addParam(objServiceParameters, users, serviceTransactionIndex, bundledInventory, parameterMap));
                                    }
                                    logger_.trace(" Service Parameters : " + template);
                                }
                            }
                        }
                        logger_.trace(" Service Parameters : " + template);
                        parameterMap.put("serviceName", serviceName);
                        parameterMap.put("serviceDisplayName", serviceDisplayName);
                        parameterMap.put("serviceIndex", serviceIndex);
                        parameterMap.put("serviceOptionName", optionName);
                        parameterMap.put("serviceOptionDisplayName", optionDisplayName);
                        parameterMap.put("serviceOptionIndex", serviceOptionIndex);
                        parameterMap.put("purchaseOption", purchaseOption);
                        parameterMap.put("ServiceTransactionIndex", serviceTransactionIndex);
                        if (template.length() != 0)
                        {
                            parameterMap.put("serviceParameters", template.toString());
                        }
                        else
                        {
                            parameterMap.put("serviceParameters", "");
                        }
                        if (bundledInventory != null)
                        {
                            parameterMap.put("bundledInventory", bundledInventory.toString());
                        }
                        if (tempMap.containsKey("endDate") && !tempMap.get("endDate").isEmpty())
                        {
                            endDate = String.valueOf(tempMap.get("endDate"));
                            endDate = simpleDateFormat.format(simpleDateFormatdb.parse(endDate));
                        }
                        parameterMap.put("endDate", endDate);
                        mapObj.add(parameterMap);
                    }
                }
            }
        }
        catch (SystemException e)
        {
            logger_.trace(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_FETCH_SUBSCRIBER_SERVICE);
        }
        catch (PortalException e)
        {
            logger_.trace(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_FETCH_SUBSCRIBER_SERVICE);
        }
        catch (ParseException e)
        {
            logger_.trace(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_FETCH_SUBSCRIBER_SERVICE_END_DATE);
        }
        response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Appends parameters to the given StringBuilder for a bundled inventory operation.
     * This method processes service parameters, subscriber information, and transaction
     * index to build a parameter string for inventory bundling.
     *
     * @param serviceParameters The service parameters to be processed.
     * @param users The subscriber information.
     * @param transactionsIndex The index of the transaction.
     * @param bundledInventory The StringBuilder to which parameters will be appended.
     * @param parameterMap A map of additional parameters to include.
     * @return The updated StringBuilder with appended parameters.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    StringBuilder addParam(ServiceParameters serviceParameters, Subscriber users, String transactionsIndex, StringBuilder bundledInventory,
            Map<String, String> parameterMap) throws PortalException, SystemException
    {
        String inventoryItem = "";
        StringBuilder template = new StringBuilder();
        String defaultValue = serviceParameters.getDefaultValue();
        template.append("parameterName=" + serviceParameters.getParameterName());
        template.append(";inventoryType=" + serviceParameters.getInventoryTypeIndex());
        template.append(";accessmode=" + serviceParameters.getAccessMode());
        template.append(";serviceParameterIndex=" + serviceParameters.getServiceParameterIndex());
        template.append(";actionLink=" + serviceParameters.getActionLink());
        template.append(";displayType=" + serviceParameters.getDisplayType());
        template.append(";validation=" + serviceParameters.getValidation());
        template.append(";externalProcessor=" + serviceParameters.getExternalProcessor());
        template.append(";storeValueIn=" + serviceParameters.getStoreValueIn());
        template.append(";isIdentifierForAddon=" + serviceParameters.isIdentifierForAddon());
        template.append(";packageName=" + serviceParameters.getPackageName());
        template.append(";defaultValue=" + serviceParameters.getDefaultValue());
        if (transactionsIndex != null)
        {
            Long serviceTransactionIndex = Long.parseLong(transactionsIndex);
            ServicesTransactions serviceTransactions = null;
            serviceTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            String serviceTransactionColumn = "";
            if (serviceParameters.getServiceTransactionColumn() != null)
            {
                String serviceTransactionColumnName = serviceParameters.getServiceTransactionColumn();
                if (!StringUtils.isEmpty(serviceTransactionColumnName))
                {
                    serviceTransactionColumn = (String) UIHelper.getValue(serviceTransactions, serviceTransactionColumnName);
                }
                template.append(";serviceTransactionColumnName=" + serviceTransactionColumnName);
                template.append(";serviceTransactionColumn=" + serviceTransactionColumn);
                template.append(";valueInputControl=" + serviceParameters.getValueInputControl());
            }
            template.append(";serviceTransactionIndex=" + serviceTransactionIndex);
        }
        if (defaultValue != null && defaultValue.startsWith("<INV"))
        {
            defaultValue = defaultValue.replace("<", "");
            defaultValue = defaultValue.replace(">", "");
            String[] array = defaultValue.split(":");
            String bundledInventoryName = array[1];
            String columnName = array[2];
            if (StringUtils.isEmpty(bundledInventory.toString()))
            {
                bundledInventory.append(bundledInventoryName + "=" + serviceParameters.getParameterName() + ":" + columnName);
            }
            else
            {
                bundledInventory.append("," + serviceParameters.getParameterName() + ":" + columnName);
            }
            defaultValue = "";
        }
        if (serviceParameters.getInventoryTypeIndex() != 0)
        {
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(serviceParameters.getInventoryTypeIndex()));
            inventoryItem = inventoryType.getInventoryTypeName();
            parameterMap.put("inventoryCategory", String.valueOf(inventoryType.getCategory()));
        }
        template.append(";inventoryItem=");
        template.append(inventoryItem);
        template.append(";regex=");
        template.append(serviceParameters.getRegex());
        return template;
    }
}
