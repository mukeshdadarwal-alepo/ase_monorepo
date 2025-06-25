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
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.SQLQueryPlaceHolderUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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


/**
 * The ProvisioningUtil class provides utility methods for handling various aspects of
 * service provisioning.
 *
 * It includes functionality to manipulate provisioning parameters, determine provisioning
 * logic, and interact with external systems during the provisioning process. The class is
 * designed to be used by other components within the provisioning framework to ensure
 * consistent handling of provisioning operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningUtil
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningUtil.class);
    private String provisioningHook;
    private ProvisioningTargets provisioningTargets;
    private Map<String, String> provisionConfMap = ConfUtil.getInstance().getKeyValues("Provision", "");
    /**
     * A set of keys representing different service tokens used in provisioning. These
     * keys are used to identify specific types of tokens within the provisioning
     * parameters, such as subscription tokens, rating tokens, and priority tokens.
     *
     * @AIGeneratedComment.
     */
    private static Set<String> SERVICE_TOKEN_KEY_SET = new HashSet<>(Arrays.asList("SUBSCRIPTIONTOKENS", "RATINGTOKENS", "PRIORITYTOKENS"));
    private Services service = null;


    /**
     * Constructs a ProvisioningUtil object with specified targets, hook, and service
     * index. This constructor initializes the utility with the necessary context for
     * provisioning operations, setting up targets for provisioning, defining the hook for
     * custom logic, and identifying the service.
     *
     * @param provisioningTargets The targets for provisioning operations.
     * @param provisioningHook The hook for custom provisioning logic.
     * @param serviceIndex The index of the service being provisioned.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds the external system identifier to the provisioning context if it exists. This
     * method checks the provided provisioning parameters for an external system
     * identifier and, if found, adds it to the context to be used in subsequent
     * provisioning logic.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param provisioningParameterMap A map containing the provisioning parameters.
     *
     * @AIGeneratedComment.
     */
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
     * Determines whether provisioning should be skipped for the current operation. This
     * decision is based on specific business rules or configuration settings that
     * identify operations that do not require provisioning.
     *
     * @return true if provisioning should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the file name of the command to be executed as part of provisioning. This
     * method constructs the file name based on internal logic, which may include
     * information such as operation type, service index, or other context-specific
     * details.
     *
     * @return The name of the command file as a String.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds a subscriber to the current provisioning context based on the subscriber
     * index. This method ensures that the subscriber information is available in the
     * context for subsequent provisioning steps.
     *
     * @param subscriberIndex The index identifying the subscriber to be added to the
     *            context.
     * @param entityMap The map containing the current entity's data.
     * @return The Subscriber object that has been added to the context.
     * @throws AlepoCustomException if there is an issue adding the subscriber to the
     *             context.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the subscriber details for a given subscriber index from the provisioning
     * parameter map. This method is utilized to obtain subscriber-specific information
     * that is essential for provisioning and other related operations.
     *
     * @param subscriberIndex The index identifying the subscriber whose details are being
     *            requested.
     * @param provisioningParameterMap The map containing provisioning parameters which
     *            may include subscriber details.
     * @return SubscriberDetail object containing the details of the subscriber.
     * @throws AlepoCustomException if there is an issue retrieving the subscriber
     *             details.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds parent subscriber IDs to the provisioning context if they exist for the given
     * subscriber. This method is important for maintaining hierarchical relationships
     * between subscribers during provisioning operations.
     *
     * @param subscriber The subscriber for whom parent IDs need to be added to the
     *            context.
     * @param entityMap The map containing the current entity's data.
     * @param provisioningParameterMap The map to be updated with the parent subscriber
     *            IDs.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the correlation ID for a member user based on the provisioning target
     * name and member user index. This ID is used to link the member user with the
     * provisioning target in the context of multi-user provisioning scenarios.
     *
     * @param provisioningTargetName The name of the provisioning target.
     * @param mbrUserIndex The index of the member user within the provisioning target.
     * @return The correlation ID for the member user.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Transforms service parameters for provisioning targets based on entity map data and
     * additional context. This method orchestrates the parameter transformation process,
     * which is a critical step in provisioning services.
     *
     * @param provisioningTargets The provisioning targets for which service parameters
     *            should be transformed.
     * @param entityMap The map containing the current entity's data.
     * @param provisioningParameterMap The map to be updated with the transformed
     *            provisioning parameters.
     * @param serviceParametersList The list of service parameters to be transformed.
     * @param postListenerCall Flag indicating whether the transformation is occurring
     *            after a listener call.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes an entity map to update provisioning parameters based on entity-specific
     * data. This method is crucial for ensuring that the correct parameters are used
     * during the provisioning process, and it may be invoked before or after listener
     * calls.
     *
     * @param targetParameterName The name of the target parameter to process.
     * @param defaultValue The default value to use if the entity-specific value is not
     *            found.
     * @param dbStoreEntity The database entity where the parameter is stored.
     * @param dbStoreColumn The column name in the database entity that holds the
     *            parameter value.
     * @param entityMap The map containing the current entity's data.
     * @param provisioningParameterMap The map to be updated with the processed
     *            provisioning parameters.
     * @param postListenerCall Flag indicating whether the processing is occurring after a
     *            listener call.
     * @param objectAsMap A map representation of an object that may contain additional
     *            parameter values.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds historical service transaction data and tokens to the entity map for reference
     * in the current context. This method is used to enrich the entity map with data from
     * previous transactions, which may be needed for current operations.
     *
     * @param lastHistoryIndex The index identifying the last historical transaction.
     * @param entityMap The current entity map to which the historical data will be added.
     * @return The updated entity map containing both current and historical data.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the value of a parameter specific to an entity, falling back to a default
     * value if not found. This method is used to fetch parameter values that are stored
     * in a database entity and are required for provisioning.
     *
     * @param targetParameterName The name of the target parameter to retrieve the value
     *            for.
     * @param defaultValue The default value to return if the target parameter value is
     *            not found.
     * @param dbStoreEntity The database entity where the parameter is stored.
     * @param dbStoreColumn The column name in the database entity that holds the
     *            parameter value.
     * @param entityMap A map containing the current entity's data.
     * @param objectAsMap A map representation of an object that may contain additional
     *            parameter values.
     * @return The value of the target parameter or the default value if the target
     *         parameter is not found.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the target parameter name for a given service parameter based on the
     * provisioning target index. The target parameter name is used to map the service
     * parameter to a specific provisioning target.
     *
     * @param serviceParameter The service parameter for which the target name is
     *            required.
     * @param provisioningTargetIndex The index that identifies the specific provisioning
     *            target.
     * @return The name of the target parameter corresponding to the service parameter and
     *         target index.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if a parameter mapping exists for a given service parameter within the
     * provided mapping map. This method is used to validate the existence of a mapping
     * before attempting to apply it to the service parameters.
     *
     * @param serviceParameter The service parameter to check for an existing mapping.
     * @param parameterMappingMap The map containing parameter mappings, keyed by their
     *            unique identifiers.
     * @return true if a mapping exists for the service parameter, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean parameterMappingExist(ServiceParameters serviceParameter, Map<Long, ParameterMapping> parameterMappingMap)
    {
        String dataStoreValue = serviceParameter.getStoreValueIn();
        return dataStoreValue != null && !dataStoreValue.equals("") && parameterMappingMap != null
                && parameterMappingMap.containsKey(serviceParameter.getServiceParameterIndex());
    }


    /**
     * Adds necessary parameters to the context map based on the service transaction and
     * operation being performed. This method is critical for ensuring that all required
     * data is present in the context for a successful operation.
     *
     * @param entityMap The map representing the context to which parameters will be
     *            added.
     * @param servicesTransactions The service transactions that may dictate which
     *            parameters are required.
     * @param operationName The name of the operation being performed, which can also
     *            influence the required parameters.
     * @throws PortalException If there is an error specific to the portal's operation.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines the target system or component based on the command being executed. This
     * private method is used internally to route commands to the appropriate target for
     * further processing.
     *
     * @return A string representing the target system or component for the command.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the file path of the script used for processing. This method is crucial
     * for locating the script that may contain business logic or data transformation
     * rules.
     *
     * @return The file path of the script as a String.
     *
     * @AIGeneratedComment.
     */
    public String getScriptFilePath()
    {
        String fileName = getCommandFileName();
        return fileName.isEmpty()
                ? StringPool.BLANK
                : AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator + "templates" + File.separator
                        + "provisioning_script" + File.separator + fileName;
    }


    /**
     * Determines whether the service parameters should be pre-parsed before
     * transformation. This decision can be used to optimize the processing of service
     * parameters in certain scenarios.
     *
     * @return true if pre-parsing is required, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean shouldPreParseTransformServiceParameter()
    {
        return (GetterUtil.getBoolean(provisionConfMap.get("ParseCommandBeforeQueue"), false)
                || ProvisioningConstants.SERVICESONREMOVECOMMAND.equalsIgnoreCase(provisioningHook));
    }


    /**
     * Retrieves a list of data store entity names from a list of service parameters. This
     * method is typically used to identify which entities need to be interacted with in
     * the data store based on the service parameters provided.
     *
     * @param serviceParametersList The list of service parameters from which to extract
     *            the entity names.
     * @return A list of strings representing the names of the data store entities.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDataStoreEntities(List<ServiceParameters> serviceParametersList)
    {
        return serviceParametersList.stream().map(mapper -> {
            String storeValue = mapper.getStoreValueIn();
            String[] valueArray = storeValue.split("\\.");
            return valueArray.length > 0 ? valueArray[0] : "";
        }).filter(str -> !str.isEmpty()).distinct().collect(Collectors.toList());
    }


    /**
     * Populates the entity map with parameters derived from the provisioning parameters
     * and service parameters list. This method is essential for preparing the data that
     * will be used during the provisioning process.
     *
     * @param entityMap The map to be populated with entity data.
     * @param provisioningParameterMap The map containing provisioning parameters.
     * @param serviceParametersList The list of service parameters to be considered.
     * @throws AlepoCustomException If there is an error while populating the map with
     *             entity data.
     *
     * @AIGeneratedComment.
     */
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
     * Creates a new provisioning log entry using the provided details. This is used to
     * record the initial log of a provisioning command before the provisioning process
     * begins.
     *
     * @param provisioningCommandVO The provisioning command value object to log.
     * @param statusCode The initial status code for the provisioning process.
     * @param statusMessage The message associated with the initial status.
     * @param jobName The name of the job responsible for the provisioning command.
     * @param currentDate The current date and time at which the log is created.
     * @throws SystemException If there is a system-level error encountered while creating
     *             the log entry.
     *
     * @AIGeneratedComment.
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
        proLog.setProvisioningLogIdentifier(UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
        proLog.setServiceTransactionIndex(provisioningCommandVO.getServiceTransactionIndex());
        proLog.setProvisioningTargetIndex(provisioningCommandVO.getProvisioningTargetIndex());
        proLog.setOperationName(provisioningCommandVO.getOperationName());
        proLog.setJobName(jobName);
        proLog.setCompanyId(provisioningCommandVO.getCompanyId());
        ProvisioningLogsLocalServiceUtil.addProvisioningLogs(proLog);
        //
        provisioningCommandVO.setProvisioningLogIndex(proLog.getProvisioningLogIndex());
    }


    /**
     * Updates the provisioning log with the given details. This method is used to log the
     * status of a provisioning command. It captures essential information such as the
     * command details, status code, message, job name, and the date it was last
     * provisioned.
     *
     * @param provisioningCommandVO The provisioning command value object containing the
     *            command details.
     * @param statusCode The status code representing the outcome of the provisioning
     *            process.
     * @param statusMessage The message associated with the status code.
     * @param jobName The name of the job that executed the provisioning command.
     * @param lastProvisionedDate The date and time when the provisioning was last
     *            performed.
     * @throws SystemException If there is a system-level error.
     * @throws PortalException If there is an error specific to the portal's operation.
     *
     * @AIGeneratedComment.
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


    /**
     * Transforms a map representing an entity into a nested map where each entry contains
     * another map of object properties. This method is typically used to represent
     * complex entity structures in a hierarchical key-value format.
     *
     * @param entityMap The map representing the entity to be transformed.
     * @return A Map where each key is an entity identifier and the value is another Map
     *         with that entity's properties.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Map<String, Object>> getMapOfEntityObjectAsMap(Map<String, Object> entityMap)
    {
        Map<String, Map<String, Object>> mapOfEntities = new LinkedHashMap<String, Map<String, Object>>();
        for (Entry<String, Object> entry : entityMap.entrySet())
        {
            mapOfEntities.put(entry.getKey(), getObjectPropertiesAsMap(entry.getValue()));
        }
        return mapOfEntities;
    }


    /**
     * Converts the properties of the given object into a Map with property names as keys
     * and property values as values. This is useful for serializing an object's state
     * into a format that can be easily iterated over or manipulated.
     *
     * @param obj The object whose properties are to be extracted.
     * @return A Map containing the property names and values of the given object.
     *
     * @AIGeneratedComment.
     */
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
