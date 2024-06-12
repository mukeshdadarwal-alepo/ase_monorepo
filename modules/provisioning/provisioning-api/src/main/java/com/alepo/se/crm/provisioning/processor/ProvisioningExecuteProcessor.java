/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.executor.factory.ExecutorFactory;
import com.alepo.se.crm.provisioning.executor.factory.IExecutor;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.provisioning.util.ProvisioningUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The class ProvisioningExecuteProcessor executes the provisioning processor and
 * populates response for every action.
 */
@Component(service = RequestProcessorAbstract.class)
public class ProvisioningExecuteProcessor extends RequestProcessorAbstract
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(ProvisioningExecuteProcessor.class);
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    SimpleDateFormat provisioningDateFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss", Locale.getDefault());


    /**
     * Instantiates a new provisioning execute processor.
     * 
     * @throws Exception the exception
     */
    public ProvisioningExecuteProcessor() throws Exception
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
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        if (ctx.containsKey("queryId"))
        {
            return retryWithQueryId(ctx);
        }
        else if (ctx.containsKey("bulkrecords"))
        {
            return retryMultipleProvisioningFromList(ctx);
        }
        else
        {
            return retryWithTransactionIdAndSubscriberIndex(ctx);
        }
    }


    private DelegateResponse retryWithQueryId(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        logger_.info("Retrying provisionings with QueryId");
        try
        {
            // cron execution
            int failedCount = 0;
            int limit = GetterUtil.getInteger((String) ctx.getValue("recordCountPerBatch"));
            if (limit == 0)
            {
                limit = 50;
            }
            int offset = 0;
            String retryQuery = SqlQueriesUtil.getInstance().getQuery(ctx.getStringValue("queryId"));
            logger.info(" RetryQuery for provisioning log:" + retryQuery);
            if (StringUtils.isNotEmpty(retryQuery))
            {
                boolean execute = true;
                while (execute)
                {
                    List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(retryQuery, offset, limit);
                    if (queryResultSet.size() > 0)
                    {
                        for (Object obj : queryResultSet)
                        {
                            try
                            {
                                String logIndex = StringPool.BLANK, provisioningDate = StringPool.BLANK, subscriberIndex = StringPool.BLANK;
                                if (obj instanceof Object[])
                                {
                                    Object[] itemupdates = (Object[]) obj;
                                    logIndex = String.valueOf(itemupdates[0]);
                                    provisioningDate = String.valueOf(itemupdates[1]);
                                    subscriberIndex = String.valueOf(itemupdates[2]);
                                }
                                logger.info(" Retrying provisioning for subscriberIndex:" + subscriberIndex);
                                Date dateOfProvisioning = simpleDateFormat.parse(provisioningDate);
                                retryProvisioningLog(Long.parseLong(logIndex), dateOfProvisioning, new HashMap<>());
                            }
                            catch (AlepoCustomException | PortalException | RuntimeException | ParseException ex)
                            {
                                logger.error("Failed to process record because of :" + ex.getMessage());
                                failedCount++;
                            }
                        }
                        offset += (limit);
                    }
                    else
                    {
                        execute = false;
                    }
                }
            }
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS, String.valueOf(failedCount));
        }
        catch (RuntimeException e)
        {
            logger.error("Failed to trigger provisioning retry!");
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAILED_TO_RETRY_PROVISIONING, ctx.getStringValue("queryId"));
        }
        return response;
    }


    private DelegateResponse retryMultipleProvisioningFromList(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        logger_.info("Retrying provisionings form list");
        try
        {
            // cron execution
            int failedCount = 0;
            String[] deleteItems = UIHelper.getStringValues(ctx.getKeyparamMap(), StringPoolExt.DELETEITEM);
            reverseArray(deleteItems);
            for (String primaryKey : deleteItems)
            {
                try
                {
                    String logIndex = StringPool.BLANK, provisioningDate = StringPool.BLANK, subscriberIndex = StringPool.BLANK;
                    String[] itemupdates = primaryKey.split("@");
                    //
                    logIndex = String.valueOf(itemupdates[0]);
                    provisioningDate = String.valueOf(itemupdates[1]);
                    subscriberIndex = String.valueOf(itemupdates[2]);
                    logger.info(" Retrying provisioning for subscriberIndex:" + subscriberIndex);
                    Date dateOfProvisioning = AjaxHelper.parseDate(provisioningDate);
                    retryProvisioningLog(Long.parseLong(logIndex), dateOfProvisioning, new HashMap<>());
                }
                catch (AlepoCustomException | PortalException | RuntimeException | ParseException ex)
                {
                    logger.error("Failed to process record because of :" + ex.getMessage());
                    failedCount++;
                }
            }
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS, String.valueOf(failedCount));
        }
        catch (RuntimeException e)
        {
            logger.error("Failed to trigger provisioning retry!");
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAILED_TO_RETRY_PROVISIONING, ctx.getStringValue("queryId"));
        }
        return response;
    }


    // Function to reverse an array
    public void reverseArray(String[] arr)
    {
        int start = 0;
        int end = arr.length - 1;
        while (start < end)
        {
            // Swap elements at start and end positions
            String temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }


    private DelegateResponse retryWithTransactionIdAndSubscriberIndex(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String provisioningDate = ctx.getStringValue("provisioningDate");
            long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
            long provisioningLogIndex = GetterUtil.getLong(ctx.getStringValue("provisioningLogIndex"));
            if (provisioningLogIndex <= 0 || StringUtils.isEmpty(provisioningDate))
            {
                response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,
                        "provisioningLogIndex|provisioningDate");
                return response;
            }
            logger.info("provisioningDate :" + provisioningDate + " subscriberIndex :" + subscriberIndex);
            Map<String, String> httpRequestParameterMap = getProvisioningParameterFromContext(ctx);
            retryProvisioningLog(provisioningLogIndex, getProvisioningDate(provisioningDate), httpRequestParameterMap);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException | SystemException | AlepoCustomException | ParseException e)
        {
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAILED_TO_RETRY_PROVISIONING, e.getMessage());
        }
        return response;
    }


    private Date getProvisioningDate(String provisioningDate) throws AlepoCustomException, ParseException
    {
        Date provisioningFormatedDate = null;
        try
        {
            provisioningFormatedDate = AjaxHelper.convertStringToDate(provisioningDate);
        }
        catch (AlepoCustomException e)
        {
            logger.info("unable to parse date.");
        }
        if (provisioningFormatedDate == null)
        {
            provisioningFormatedDate = AjaxHelper.convertStringToDate(AjaxHelper.formatDate(provisioningDateFormat.parse(provisioningDate)));
        }
        return provisioningFormatedDate;
    }


    public Map<String, String> getProvisioningParameterFromContext(DelegateContext context)
    {
        Map<String, String> contextMap = context.getKeyparamMap().entrySet().stream().filter(pr -> ((String) pr.getKey()).startsWith("keyfield"))
                .filter(pr -> !((String) pr.getValue()).contains("@@TO_BE_REPLACED"))
                .collect(Collectors.toMap(e -> ((String) e.getKey()).trim(), e -> (String) e.getValue()));
        Map<String, String> requestMap = contextMap.entrySet().stream()
                .collect(Collectors.toMap(key -> ((String) key.getValue()).trim(), valueKey -> {
                    String value = ((String) valueKey.getKey()).replace("keyfield", "valuefield");
                    String finalValue = (String) context.getValue(value);
                    System.out.println(" finalValue : " + finalValue);
                    return finalValue;
                }));
        return requestMap;
    }


    private void retryProvisioningLog(long provisioningLogIndex, Date dateOfProvisioning, Map<String, String> httpRequestParameterMap)
            throws PortalException, SystemException, AlepoCustomException
    {
        ProvisioningLogs provisioningLog = ProvisioningLogsLocalServiceUtil.getProvisioningLogs(provisioningLogIndex, dateOfProvisioning);
        //
        ProvisioningTargets provisioningTarget = ProvisioningTargetsLocalServiceUtil
                .getProvisioningTargets(provisioningLog.getProvisioningTargetIndex());
        ProvisioningCommandVO provisioningCommandVO = null;
        ServicesTransactions servicesTransactions = null;
        // Create provisioning command
        int serviceIndex = 0;
        try
        {
            servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(provisioningLog.getServiceTransactionIndex());
            serviceIndex = servicesTransactions.getServiceIndex();
        }
        catch (Exception e)
        {
            JSONObject jsonObject = new JSONObject(provisioningLog.getCommand());
            serviceIndex = GetterUtil.getInteger(jsonObject.getString("servicesIndex"));
        }
        //
        ProvisioningUtil util = new ProvisioningUtil(provisioningTarget, provisioningLog.getCommandName(), servicesTransactions.getServiceIndex());
        //
        String scriptFilePath = util.getScriptFilePath();
        // String scriptFilePath = util.getScriptFilePath(serviceIndex);
        // Get service parameter list
        Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
        List<ServiceParameters> serviceParametersList = null;
        // Create default required parameter map to context
        Map<String, String> provisioningParameterMap = new LinkedHashMap<>();
        provisioningParameterMap = util.addRequiredParametersToContext(entityMap, servicesTransactions, provisioningLog.getOperationName());
        if (Objects.nonNull(servicesTransactions))
        {
            serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(servicesTransactions.getServiceIndex(),
                    servicesTransactions.getServiceOptionIndex());
            entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
            // Add subscriber to context
            Subscriber subscriber = util.addSubscriberToContext(provisioningLog.getUserIndex(), entityMap);
            // Add parent Subscriber to context
            util.addParentSubscriberIDsToContextIfExists(subscriber, entityMap, provisioningParameterMap);
        }
        //
        // Add external system identifier to context
        util.addExternalSystemIdentifierToContextIfExists(provisioningLog.getServiceTransactionIndex(), provisioningParameterMap);
        //
        if (Objects.nonNull(serviceParametersList))
            util.populateEntityMap(entityMap, provisioningParameterMap, serviceParametersList);
        if (httpRequestParameterMap.size() == 0)
        {
            // Forcefully transformServiceParameters as this is the retry call
            if (Objects.nonNull(serviceParametersList))
                util.transformServiceParameters(provisioningTarget, entityMap, provisioningParameterMap, serviceParametersList, true);
        }
        else
        {
            // Adding the parameterMap from edit log form
            provisioningParameterMap.putAll(httpRequestParameterMap);
        }
        //
        provisioningCommandVO = createProvisioningCommandVOForRetry(provisioningTarget, provisioningLog, provisioningParameterMap, scriptFilePath);
        // As this is the manual retry request, we are setting it as sync forcefully.
        IExecutor executor = ExecutorFactory.getInstance(false);
        executor.execute(provisioningCommandVO);
        provisioningCommandVO = null;
    }


    private ProvisioningCommandVO createProvisioningCommandVOForRetry(ProvisioningTargets provisioningTarget, ProvisioningLogs provisioningLog,
            Map<String, String> provisioningParameterMap, String scriptFilePath)
    {
        ProvisioningCommandVO provisioningCommandVO = new ProvisioningCommandVO(provisioningLog.getUserIndex(), provisioningLog.getCommandName(),
                provisioningLog.getServiceTransactionIndex(), provisioningLog.getOperationName(), provisioningLog.getProvisioningTargetIndex(),
                provisioningTarget.getProvisioningTargetName());
        provisioningCommandVO.setAsync(provisioningTarget.getAsync());
        // TODO:CRM - to be tested
        provisioningCommandVO.setBasicAuth(provisioningTarget.getBasicAuth());
        provisioningCommandVO.setDateOfProvisioning(provisioningLog.getDateOfProvisioning());
        provisioningCommandVO.setProvisioningTransactionID(provisioningLog.getProvisioningTransactionId());
        provisioningCommandVO.setTargetServerUser(provisioningTarget.getWebServiceEndPointUser());
        provisioningCommandVO.setTargetServerPassword(provisioningTarget.getWebServiceEndPointPassword());
        provisioningCommandVO.setTargetServerURL(provisioningTarget.getWebServiceEndPoint());
        provisioningCommandVO.setScriptFilePath(scriptFilePath);
        provisioningCommandVO.setProvisioningLogIndex(provisioningLog.getProvisioningLogIndex());
        provisioningCommandVO.setRetryCount(provisioningLog.getRetryCount());
        // Need to create provisioningParameterMap
        provisioningCommandVO.setProvisioningParameterMap(provisioningParameterMap);
        return provisioningCommandVO;
    }
}
