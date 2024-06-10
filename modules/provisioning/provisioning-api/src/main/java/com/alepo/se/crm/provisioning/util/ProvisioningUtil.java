package com.alepo.se.crm.provisioning.util;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ParameterMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.Tokens;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.SQLQueryPlaceHolderUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


public class ProvisioningUtil
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningUtil.class);
    private String provisioningHook;
    private ProvisioningTargets provisioningTargets;
    private Map<String, String> provisionConfMap = ConfUtil.getInstance().getKeyValues("Provision", "");
    private static Set<String> SERVICE_TOKEN_KEY_SET = new HashSet<>(Arrays.asList("SUBSCRIPTIONTOKENS", "RATINGTOKENS", "PRIORITYTOKENS"));
    private Services service = null;


    public ProvisioningUtil(ProvisioningTargets provisioningTargets, String provisioningHook, long serviceIndex)
    {
        this.provisioningHook = provisioningHook;
        this.provisioningTargets = provisioningTargets;
        try
        {
            // Check if the service index is valid (i.e., greater than 0)
            if (serviceIndex > 0)
            {
                service = ServicesLocalServiceUtil.getServices(serviceIndex);
            }
        }
        catch (PortalException | SystemException e)
        {
            // skipped to handle exception , as this is very rare condition. If found null
            // the other part of code is assigning blank string values
        }
    }


    @SuppressWarnings("unchecked")
    public void addExternalSystemIdentifierToContextIfExists(Long serviceTransactionIndex, Map<String, String> provisioningParameterMap)
    {
        try
        {
            DynamicQuery dynamicQuery = CorrelationIdsLocalServiceUtil.dynamicQuery()
                    .add(RestrictionsFactoryUtil.eq("primaryKey.serviceTransactionIndex", serviceTransactionIndex))
                    .add(RestrictionsFactoryUtil.eq("primaryKey.externalSystemName", provisioningTargets.getProvisioningTargetName()));
            List<CorrelationIds> correllist = (List) CorrelationIdsLocalServiceUtil.dynamicQuery(dynamicQuery);
            for (CorrelationIds corre : correllist)
            {
                provisioningParameterMap.put("EXTERNAL_SYSTEM_IDENTIFIER", corre.getExternalSystemId());
            }
        }
        catch (SystemException e)
        {
            logger.warn("No correlation ID already exists, will be created at the end of provisioning: " + e.getMessage());
        }
    }


    /**
     * @param provisioningHook
     * @return
     */
    public boolean skipProvisioningForOperation()
    {
        // Skip SERVICESONUPDATECOMMAND in case of addSubscriber, as
        // SERVICESONADDCOMMAND
        // will be also triggered for add operation.
        String operationName = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        return ProvisioningConstants.SERVICESONUPDATECOMMAND.equalsIgnoreCase(provisioningHook) && !StringUtils.isEmpty(operationName)
                && (operationName.equalsIgnoreCase("addSubscriber") || operationName.equalsIgnoreCase("addSubscriptionService")
                        || operationName.equalsIgnoreCase("addSubscriberMigration") || operationName.equalsIgnoreCase("purchaseService")
                        || operationName.equalsIgnoreCase("purchaseServiceMigration"));
    }


    public String getCommandFileName()
    {
        String commandFileName = StringPool.BLANK;
        switch (provisioningHook)
        {
            case ProvisioningConstants.SERVICESONADDCOMMAND :
                commandFileName = service == null ? "" : service.getAddCommmandByTarget(provisioningTargets.getProvisioningTargetName());
                break;
            case ProvisioningConstants.SERVICESONUPDATECOMMAND :
                commandFileName = service == null ? "" : service.getAddCommmandByTarget(provisioningTargets.getProvisioningTargetName());
                break;
            case ProvisioningConstants.SERVICESONREMOVECOMMAND :
                commandFileName = service == null ? "" : service.getAddCommmandByTarget(provisioningTargets.getProvisioningTargetName());
                break;
        }
        return commandFileName;
    }


    public Subscriber addSubscriberToContext(long subscriberIndex, Map<String, Object> entityMap) throws AlepoCustomException
    {
        try
        {
            // TODO: Remove this Comment : Subscriber will probably exist in case the call
            // is triggered from
            // SubscriberProvisioning advice. If subscriber does not exist in the context
            // fetch it from database
            Subscriber subscriber = null;
            try
            {
                subscriber = entityMap.containsKey(Subscriber.class.getSimpleName())
                        && null != (Subscriber) entityMap.get(Subscriber.class.getSimpleName())
                                ? (Subscriber) entityMap.get(Subscriber.class.getSimpleName())
                                : SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            }
            catch (NoSuchSubscriberException e)
            {
                subscriber = (Subscriber) DelegateHandlerThreadLocal.getThreadObect().getContext().getKeyparamMap().get(Subscriber.class.getName());
            }
            entityMap.put(Subscriber.class.getSimpleName(), subscriber);
            return subscriber;
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoCustomException("provisioningproducer", ProvisioningErrorKeys.KEY_SUBSCRIBER_NOT_EXIST, String.valueOf(subscriberIndex));
        }
    }


    public SubscriberDetail getSubscriberDetail(long subscriberIndex, Map<String, Object> provisioningParameterMap) throws AlepoCustomException
    {
        try
        {
            if (provisioningParameterMap.containsKey(SubscriberDetail.class.getName()))
            {
                // SubscriberDetail will probably exist in case the call is triggered from
                // SubscriberProvisioning advice.
                return (SubscriberDetail) provisioningParameterMap.get(SubscriberDetail.class.getName());
            }
            else
            {
                // If SubscriberDetail does not exist in the context fetch it from
                // database
                SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
                provisioningParameterMap.put(SubscriberDetail.class.getName(), subscriberDetail);
                return subscriberDetail;
            }
        }
        catch (SystemException | PortalException e)
        {
            throw new AlepoCustomException("provisioningproducer", ProvisioningErrorKeys.KEY_SUBSCRIBER_NOT_EXIST, String.valueOf(subscriberIndex));
        }
    }


    public void addParentSubscriberIDsToContextIfExists(Subscriber subscriber, Map<String, Object> entityMap,
            Map<String, String> provisioningParameterMap)
    {
        try
        {
            SubscriberDetail subscriberDetail = entityMap.containsKey(SubscriberDetail.class.getSimpleName())
                    && null != (SubscriberDetail) entityMap.get(SubscriberDetail.class.getSimpleName())
                            ? (SubscriberDetail) entityMap.get(SubscriberDetail.class.getSimpleName())
                            : SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            if (subscriberDetail.getMbrUserIndex() != 0)
            {
                String mbrUserCorelation = getMbrUserCorelation(provisioningTargets.getProvisioningTargetName(), subscriberDetail.getMbrUserIndex());
                provisioningParameterMap.put("MBR_CORRELATION_ID", GetterUtil.getString(mbrUserCorelation));
            }
            else
            {
                provisioningParameterMap.put("MBR_CORRELATION_ID", "0");
            }
            provisioningParameterMap.put("CRM_CORRELATION_INDEX", String.valueOf(subscriber.getSubscriberIndex()));
            provisioningParameterMap.put("CRM_CORRELATION_ID", subscriber.getSubscriberId());
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error occurred while adding parent subscriber IDs to context: " + e.getMessage());
        }
    }


    private String getMbrUserCorelation(String provisioningTargetName, int mbrUserIndex)
    {
        String mbrUserQuery = SqlQueriesUtil.getInstance().getQuery("PROVISIONING.MBRUSER.CORELLATIONS");
        if (mbrUserQuery != null)
        {
            Map<String, String> inputMap = new ConcurrentHashMap<String, String>();
            inputMap.put("EXTERNALSYSTEMNAME", provisioningTargetName);
            inputMap.put("USERINDEX", mbrUserIndex + "");
            mbrUserQuery = SQLQueryPlaceHolderUtil.parseQueryPlaceHolders(inputMap, mbrUserQuery);
            try
            {
                List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(mbrUserQuery, 1);
                String correlationId = null;
                for (Object obj : queryResultSet)
                {
                    if (obj instanceof String)
                    {
                        correlationId = (String) obj;
                    }
                    else
                    {
                        Object[] values = (Object[]) obj;
                        correlationId = (String) values[1];
                    }
                }
                return correlationId;
            }
            catch (SystemException e)
            {
                logger.error("Error occurred while getting MBR user correlation: " + e.getMessage());
            }
        }
        return null;
    }


    public void transformServiceParameters(ProvisioningTargets provisioningTargets, Map<String, Object> entityMap,
            Map<String, String> provisioningParameterMap, List<ServiceParameters> serviceParametersList, boolean postListenerCall)
            throws AlepoCustomException
    {
        try
        {
            Map<Long, ParameterMapping> parameterMappingMap = ParameterMappingLocalServiceUtil
                    .getParameterMappingByProvisioningTarget(provisioningTargets.getProvisioningTargetIndex()).stream()
                    .collect(Collectors.toMap(ParameterMapping::getServiceParameterIndex, Function.identity()));
            // Change for optimizing the entity processing
            Map<String, Map<String, Object>> mapOfEntityObjectAsMap = getMapOfEntityObjectAsMap(entityMap);
            for (ServiceParameters serviceParameter : serviceParametersList)
            {
                if (parameterMappingExist(serviceParameter, parameterMappingMap))
                {
                    String[] tmp = serviceParameter.getStoreValueIn().split("\\.");
                    String dbStoreEntity = tmp[0];
                    String dbStoreColumn = tmp[1];
                    String targetParameterName = getTargetParameterName(serviceParameter, provisioningTargets.getProvisioningTargetIndex());
                    if (StringUtils.isNotEmpty(targetParameterName))
                    {
                        entityWiseMapProcessing(targetParameterName, serviceParameter.getDefaultValue(), dbStoreEntity, dbStoreColumn, entityMap,
                                provisioningParameterMap, postListenerCall,
                                mapOfEntityObjectAsMap.getOrDefault(dbStoreEntity, Collections.emptyMap()));
                    }
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Error occurred while transforming service parameters: " + e.getMessage());
            throw new AlepoCustomException("transformServiceParameters", ProvisioningErrorKeys.KEY_FAIL_TO_PROCESS_PROVISIONING_TARGETS_PARAMETER);
        }
    }


    public void entityWiseMapProcessing(String targetParameterName, String defaultValue, String dbStoreEntity, String dbStoreColumn,
            Map<String, Object> entityMap, Map<String, String> provisioningParameterMap, boolean postListenerCall, Map<String, Object> objectAsMap)
    {
        boolean addOldServiceTransactionParsing = provisioningParameterMap.containsKey(ProvisioningConstants.OLDSERVICETRANSACTIONINDEX)
                && Integer.valueOf(provisioningParameterMap.get(ProvisioningConstants.OLDSERVICETRANSACTIONINDEX)) > 0;
        // In case post operation parsing the parameterValue will be replaced by
        // dbStoreEntity.dbStoreColumn.defaultValue
        // The placeholders are removed from defaultValue.
        String parameterValue = "@@TO_BE_REPLACED:" + dbStoreEntity + "." + dbStoreColumn + "." + (defaultValue.contains("<") ? "" : defaultValue);
        // - Creating placeholder entry in the map with blank value, in case preParsing
        // is disabled.
        // - In case the call is from postListener the parsing should be done anyway,
        // in this case control will come here only when the pre-parsing is disabled .
        if (shouldPreParseTransformServiceParameter() ^ postListenerCall)
        {
            if (addOldServiceTransactionParsing)
            {
                addOldServiceTransactionAndTokensToEntityMap(provisioningParameterMap.get(ProvisioningConstants.OLDSERVICETRANSACTIONINDEX),
                        entityMap);
            }
            if (addOldServiceTransactionParsing && dbStoreEntity.equalsIgnoreCase("ServicesTransactions"))
            {
                parameterValue = getEntityWiseParameterValue(targetParameterName, defaultValue, "OLD_" + dbStoreEntity, dbStoreColumn, entityMap,
                        getMapOfEntityObjectAsMap(entityMap).getOrDefault("OLD_" + dbStoreEntity, Collections.emptyMap()));
                provisioningParameterMap.put("OLD_" + targetParameterName, parameterValue);
            }
            else if (dbStoreEntity.equalsIgnoreCase("Tokens") && SERVICE_TOKEN_KEY_SET.contains(dbStoreColumn))
            {
                if (addOldServiceTransactionParsing)
                {
                    parameterValue = getEntityWiseParameterValue(targetParameterName, defaultValue, "OLD_" + dbStoreEntity, dbStoreColumn, entityMap,
                            objectAsMap);
                    provisioningParameterMap.put("OLD_SERVICE_" + targetParameterName, parameterValue);
                }
                parameterValue = getEntityWiseParameterValue(targetParameterName, defaultValue, dbStoreEntity, dbStoreColumn, entityMap, objectAsMap);
                provisioningParameterMap.put("SERVICE_" + targetParameterName, parameterValue);
            }
            parameterValue = getEntityWiseParameterValue(targetParameterName, defaultValue, dbStoreEntity, dbStoreColumn, entityMap, objectAsMap);
        }
        provisioningParameterMap.put(targetParameterName, parameterValue);
    }


    private Map<String, Object> addOldServiceTransactionAndTokensToEntityMap(String lastHistoryIndex, Map<String, Object> entityMap)
    {
        String oldServicesTransactionsKey = "OLD_" + ServicesTransactions.class.getSimpleName();
        String oldTokensKey = "OLD_" + Tokens.class.getSimpleName();
        if (entityMap.containsKey(oldServicesTransactionsKey) && entityMap.containsKey(oldTokensKey))
        {
            logger.info("Old ServicesTransactions and Tokens are already present in the entity map.");
            return entityMap;
        }
        ServicesTransactionsUpdateHistory oldTransactionHistory = null;
        try
        {
            oldTransactionHistory = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .getServicesTransactionsUpdateHistory(Long.valueOf(lastHistoryIndex));
        }
        catch (NumberFormatException | PortalException e)
        {
            logger.warn("Failed to retrieve old ServicesTransactionsUpdateHistory: " + e.getMessage());
        }
        if (!entityMap.containsKey(oldServicesTransactionsKey))
        {
            logger.debug("Adding old ServicesTransactions to the entity map.");
            entityMap.put(oldServicesTransactionsKey, oldTransactionHistory != null ? oldTransactionHistory : Collections.emptyMap());
        }
        if (!entityMap.containsKey(oldTokensKey))
        {
            logger.debug("Adding old Tokens to the entity map.");
            Tokens oldServiceTokens = TokensProvisioningUtil.getTokens(this.provisioningTargets.getProvisioningTargetIndex(), oldTransactionHistory);
            entityMap.put(oldTokensKey, oldServiceTokens);
        }
        return entityMap;
    }


    private String getEntityWiseParameterValue(String targetParameterName, String defaultValue, String dbStoreEntity, String dbStoreColumn,
            Map<String, Object> entityMap, Map<String, Object> objectAsMap)
    {
        String value = defaultValue;
        try
        {
            Object columnValue = objectAsMap.get(dbStoreColumn);
            if (columnValue instanceof Date && !provisioningTargets.getDateFormat().isEmpty())
            {
                DateFormat dateFormat = new SimpleDateFormat(provisioningTargets.getDateFormat());
                value = dateFormat.format((Date) columnValue);
            }
            else
            {
                value = columnValue != null ? columnValue.toString() : defaultValue;
            }
            logger.info("Getting value for " + dbStoreEntity + "." + dbStoreColumn + " Got " + value);
        }
        catch (Exception e)
        {
            logger.warn("Valid value not found, assigning a default value: " + e.getMessage());
        }
        return value;
    }


    private String getTargetParameterName(ServiceParameters serviceParameter, long provisioningTargetIndex)
    {
        String targetParameterName = StringPool.BLANK;
        try
        {
            targetParameterName = ProvisioningTargetParametersLocalServiceUtil
                    .findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameter.getServiceParameterIndex())
                    .getTargetParameterName();
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("No parameter mapping configuration found: " + e.getMessage());
        }
        return targetParameterName;
    }


    private boolean parameterMappingExist(ServiceParameters serviceParameter, Map<Long, ParameterMapping> parameterMappingMap)
    {
        String dataStoreValue = serviceParameter.getStoreValueIn();
        return dataStoreValue != null && !dataStoreValue.equals("") && parameterMappingMap != null
                && parameterMappingMap.containsKey(serviceParameter.getServiceParameterIndex());
    }


    public Map<String, String> addRequiredParametersToContext(Map<String, Object> entityMap, ServicesTransactions servicesTransactions,
            String operationName) throws PortalException, SystemException
    {
        Map<String, String> provisioningParameterMap = new LinkedHashMap<>();
        if (entityMap.size() > 0)
        {
            Subscriber subscriber = (Subscriber) entityMap.get(Subscriber.class.getSimpleName());
            provisioningParameterMap.put("SUBSCRIBERSTATE", subscriber.getState().toString());
            provisioningParameterMap.put("SUBSCRIBERID", subscriber.getSubscriberId());
            provisioningParameterMap.put("USERID", subscriber.getSubscriberId());
        }
        provisioningParameterMap.put("OPERATIONNAME", operationName);
        provisioningParameterMap.put("PROVISIONING_HOOK", provisioningHook);
        if (Objects.nonNull(servicesTransactions))
        {
            provisioningParameterMap.put(ProvisioningConstants.SERVICETRANSACTIONINDEX,
                    String.valueOf(servicesTransactions.getServiceTransactionIndex()));
            provisioningParameterMap.put(ProvisioningConstants.SERVICESINDEX, String.valueOf(servicesTransactions.getServiceIndex()));
            provisioningParameterMap.put(ProvisioningConstants.SERVICESTATE, String.valueOf(servicesTransactions.getState()));
            provisioningParameterMap.put(ProvisioningConstants.SERVICETYPE, String.valueOf(servicesTransactions.fetchService().getServiceType()));
            provisioningParameterMap.put(ProvisioningConstants.SERVICENAME, String.valueOf(servicesTransactions.fetchService().getServiceName()));
            provisioningParameterMap.put(ProvisioningConstants.OLDSERVICETRANSACTIONINDEX,
                    String.valueOf(servicesTransactions.getLastHistoryIndex()));
            provisioningParameterMap.put(ProvisioningConstants.TARGETSYSTEM, getCommandWiseTarget());
        }
        return provisioningParameterMap;
    }


    private String getCommandWiseTarget()
    {
        String commandWiseTarget = StringPool.BLANK;
        switch (provisioningHook)
        {
            case ProvisioningConstants.SERVICESONADDCOMMAND :
                commandWiseTarget = service == null ? "" : service.getOnAddCommand();
                break;
            case ProvisioningConstants.SERVICESONUPDATECOMMAND :
                commandWiseTarget = service == null ? "" : service.getOnUpdateCommand();
                break;
            case ProvisioningConstants.SERVICESONREMOVECOMMAND :
                commandWiseTarget = service == null ? "" : service.getOnRemoveCommand();
                break;
        }
        return commandWiseTarget;
    }


    public String getScriptFilePath()
    {
        String fileName = getCommandFileName();
        return fileName.isEmpty() ? StringPool.BLANK : provisionConfMap.get("ProvisionExecPath") + File.separator + fileName;
    }


    /*
     * For a valid parameterName if flag is on to parse the fields before queueing or the
     * provisioning command is to remove the service then only provisioning parameters
     * will be added to map
     */
    public boolean shouldPreParseTransformServiceParameter()
    {
        return (GetterUtil.getBoolean(provisionConfMap.get("ParseCommandBeforeQueue"), false)
                || ProvisioningConstants.SERVICESONREMOVECOMMAND.equalsIgnoreCase(provisioningHook));
    }


    public List<String> getDataStoreEntities(List<ServiceParameters> serviceParametersList)
    {
        return serviceParametersList.stream().map(mapper -> {
            String storeValue = mapper.getStoreValueIn();
            String[] valueArray = storeValue.split("\\.");
            return valueArray.length > 0 ? valueArray[0] : "";
        }).filter(str -> !str.isEmpty()).distinct().collect(Collectors.toList());
    }


    public void populateEntityMap(Map<String, Object> entityMap, Map<String, String> provisioningParameterMap,
            List<ServiceParameters> serviceParametersList) throws AlepoCustomException
    {
        try
        {
            List<String> list = getDataStoreEntities(serviceParametersList);
            ServicesTransactions servicesTransactions = (ServicesTransactions) entityMap.get(ServicesTransactions.class.getSimpleName());
            if (list.contains("SubscriberDetail"))
            {
                SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(servicesTransactions.getUserIndex());
                entityMap.put(SubscriberDetail.class.getSimpleName(), subscriberDetail);
                logger.debug("Adding SubscriberDetail to entity map");
            }
            if (list.contains("Tokens"))
            {
                Tokens tokens = TokensProvisioningUtil.getTokens(this.provisioningTargets.getProvisioningTargetIndex(), servicesTransactions);
                entityMap.put(Tokens.class.getSimpleName(), tokens);
                logger.debug("Adding Tokens to entity map");
            }
            long lastHistoryIndex = servicesTransactions.getLastHistoryIndex();
            if (lastHistoryIndex > 0)
            {
                entityMap = addOldServiceTransactionAndTokensToEntityMap(String.valueOf(lastHistoryIndex), entityMap);
                logger.debug("Adding old ServicesTransactions and old Tokens to the entity map for service transaction history index: "
                        + lastHistoryIndex);
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error occurred while populating entity map: " + e.getMessage());
            throw new AlepoCustomException("populateEntity", e.getMessage());
        }
    }


    /**
     * Create provisioning log and update the provisioning log index of provisioningItem
     * 
     * @param provisioningItem
     * @throws SystemException
     * @throws JsonProcessingException
     */
    public static void createProvisioningLog(ProvisioningCommandVO provisioningCommandVO, long statusCode, String statusMessage, String jobName,
            Date currentDate) throws SystemException
    {
        String command = "";
        try
        {
            ObjectMapper objectMapper = new ObjectMapper();
            command = objectMapper.writeValueAsString(provisioningCommandVO.getProvisioningParameterMap());
        }
        catch (Exception e)
        {
            logger.warn("Could not convert the provisioning parameter map to string: " + e.getMessage());
        }
        // TODO:CRM - to be tested
        ProvisioningLogs proLog = ProvisioningLogsLocalServiceUtil
                .createProvisioningLogs(CounterLocalServiceUtil.increment(ProvisioningLogs.class.getName()));
        proLog.setUserIndex(provisioningCommandVO.getSubscriberIndex());
        proLog.setCommand(command);
        proLog.setErrorCode((int) statusCode);
        proLog.setErrorMessage(statusMessage.toUpperCase() + ", operationName: " + provisioningCommandVO.getOperationName());
        proLog.setLastProvisionedDate(currentDate);
        proLog.setDateOfProvisioning(currentDate);
        // Unique random UUID
        proLog.setProvisioningTransactionId(provisioningCommandVO.getProvisioningTransactionID());
        proLog.setRetryCount(provisioningCommandVO.getRetryCount());
        proLog.setCommandName(provisioningCommandVO.getProvisioningHook());
        // ProvisioningLogIdentifier is same for multiple ProvisioningLog belonging to
        // the same operation event
        proLog.setProvisioningLogIdentifier(UIHelper.getNonNullStringValue(MDC.get("RequestId")));
        proLog.setServiceTransactionIndex(provisioningCommandVO.getServiceTransactionIndex());
        proLog.setProvisioningTargetIndex(provisioningCommandVO.getProvisioningTargetIndex());
        proLog.setOperationName(provisioningCommandVO.getOperationName());
        proLog.setJobName(jobName);
        ProvisioningLogsLocalServiceUtil.addProvisioningLogs(proLog);
        //
        provisioningCommandVO.setProvisioningLogIndex(proLog.getProvisioningLogIndex());
    }


    /**
     * 
     * @param provisioningCommandVO
     * @param statusCode
     * @param statusMessage
     * @param jobName
     * @param lastProvisionedDate
     * @throws SystemException
     * @throws PortalException
     * @throws JsonProcessingException
     */
    public static void updateProvisioningLog(ProvisioningCommandVO provisioningCommandVO, long statusCode, String statusMessage, String jobName,
            Date lastProvisionedDate) throws SystemException, PortalException
    {
        if (provisioningCommandVO.getProvisioningLogIndex() > 0)
        {
            String command = "";
            try
            {
                ObjectMapper objectMapper = new ObjectMapper();
                command = objectMapper.writeValueAsString(provisioningCommandVO.getProvisioningParameterMap());
            }
            catch (Exception e)
            {
                logger.warn("Could not convert the provisioning parameter map to string: " + e.getMessage());
            }
            //
            ProvisioningLogs proLog = ProvisioningLogsLocalServiceUtil.getProvisioningLogs(provisioningCommandVO.getProvisioningLogIndex());
            proLog.setCommand(command);
            proLog.setErrorCode((int) statusCode);
            proLog.setErrorMessage(statusMessage.toUpperCase() + ", operationName: " + provisioningCommandVO.getOperationName());
            proLog.setLastProvisionedDate(lastProvisionedDate);
            proLog.setRetryCount(provisioningCommandVO.getRetryCount() + 1);
            proLog.setJobName(jobName);
            ProvisioningLogsLocalServiceUtil.updateProvisioningLogs(proLog);
        }
    }


    public Map<String, Map<String, Object>> getMapOfEntityObjectAsMap(Map<String, Object> entityMap)
    {
        Map<String, Map<String, Object>> mapOfEntities = new LinkedHashMap<String, Map<String, Object>>();
        for (Entry<String, Object> entry : entityMap.entrySet())
        {
            mapOfEntities.put(entry.getKey(), getObjectPropertiesAsMap(entry.getValue()));
        }
        return mapOfEntities;
    }


    public Map<String, Object> getObjectPropertiesAsMap(Object obj)
    {
        Map<String, Object> modelAttributes = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        if (obj instanceof BaseModel)
        {
            BaseModel<?> model = (BaseModel<?>) obj;
            Map<String, Object> attributes = model.getModelAttributes();
            for (Entry<String, Object> entry : attributes.entrySet())
            {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key.startsWith("encrypted"))
                {
                    String columnKey = key.replace("encrypted", "");
                    String getterName = "get" + columnKey;
                    try
                    {
                        Method method = model.getModelClass().getMethod(getterName);
                        Object propertyValue = method.invoke(obj);
                        modelAttributes.put(columnKey, propertyValue);
                    }
                    catch (Exception e)
                    {
                        logger.warn("Error occurred while getting value for property " + key + ": " + e.getMessage());
                    }
                }
                else
                {
                    modelAttributes.put(key, value);
                }
            }
        }
        else
        {
            modelAttributes = UIHelper.convertPojoObjectToMap(obj);
        }
        return modelAttributes;
    }
}
