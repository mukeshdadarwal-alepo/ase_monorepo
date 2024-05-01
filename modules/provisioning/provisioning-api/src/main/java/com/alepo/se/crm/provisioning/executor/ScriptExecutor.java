package com.alepo.se.crm.provisioning.executor;

import com.alepo.crm.provisioning.client.AlepoSoapClientFactory;
import com.alepo.crm.provisioning.client.GroovyConverter;
import com.alepo.crm.provisioning.client.SoapResponse;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.Tokens;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.provisioning.util.ProvisioningUtil;
import com.alepo.se.crm.provisioning.util.TokensProvisioningUtil;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.MDC;
import org.codehaus.groovy.control.CompilationFailedException;

import groovy.lang.GroovyShell;
import groovy.lang.Script;


public class ScriptExecutor
{

    private static Log logger = LogFactoryUtil.getLog(ScriptExecutor.class);
    private String targetServerUser;
    private String targetServerPassword;
    private String targetServerURL;
    private String operationName;
    private Long subscriberIndex;
    private static Map<String, ExecutionInstance> executors = new HashMap<String, ExecutionInstance>();
    private static Map<String, String> provisionConfMap = ConfUtil.getInstance().getKeyValues("Provision", "");
    private boolean basicAuth = false;
    private int retryInterval = GetterUtil.getInteger(provisionConfMap.get("retryInterval"), 200);
    String scriptFilePath;
    Date currentDate;


    public ScriptExecutor(String fileName)
    {
        this.scriptFilePath = fileName;
        this.currentDate = new Date();
    }


    public static ScriptExecutor getInstance(String fileName)
    {
        return new ScriptExecutor(fileName);
    }


    public void executeProvisioning(ProvisioningCommandVO provisioningCommandVO)
    {
        if (provisioningCommandVO.isSkipProvisioning())
        {
            // Provisioning can be skipped in case of serviceOptionChange for
            // cancellation old services OR in plan change for old service
            // cancellation.
            return;
        }
        String jobName = StringPool.BLANK;
        long statusCode = 9999;
        String statusMessage = LanguageUtil.get(Locale.getDefault(), ProvisioningErrorKeys.KEY_UNABLE_TO_PARSE_PROVISIONING_COMMAND);
        try
        {
            //
            parseProvisioningCommandParameter(provisioningCommandVO);
            //
            if (provisioningCommandVO.getProvisioningParameterMap().entrySet().stream().filter(map -> map.getValue().startsWith("@@TO_BE_REPLACED:"))
                    .count() > 0)
            {
                ProvisioningUtil.updateProvisioningLog(provisioningCommandVO, 9999, statusMessage, null, this.currentDate);
                throw new SystemException(statusMessage);
            }
            //
            this.setTargetServerURL(provisioningCommandVO.getTargetServerURL());
            this.setTargetServerUser(provisioningCommandVO.getTargetServerUser());
            this.setTargetServerPassword(provisioningCommandVO.getTargetServerPassword());
            this.setBasicAuth(provisioningCommandVO.isBasicAuth());
            this.setOperationName(provisioningCommandVO.getOperationName());
            this.setSubscriberIndex(provisioningCommandVO.getSubscriberIndex());
            //
            int retryCount = 0;
            int maxRetryCount = GetterUtil.getInteger(provisionConfMap.get("maxRetryCount"), 3);
            extecuteScriptOrRetry(provisioningCommandVO, statusCode, statusMessage, jobName, retryCount, maxRetryCount);
        }
        catch (PortalException ex)
        {
            ProvisioningUtil.createProvisioningLog(provisioningCommandVO, statusCode, statusMessage, jobName, currentDate);
        }
        catch (SystemException ex)
        {
            logger.error("Error while executing provionining");
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
    }


    private void extecuteScriptOrRetry(ProvisioningCommandVO provisioningCommandVO, long statusCode, String statusMessage, String jobName,
            int retryCount, int maxRetryCount) throws SystemException, PortalException
    {
        SoapResponse soapResponse = executeScript(provisioningCommandVO);
        statusCode = soapResponse.getStatusCode();
        statusMessage = soapResponse.getStatusMessage();
        //
        jobName = soapResponse.getKeyparamMap().containsKey("jobName")
                ? String.valueOf(soapResponse.getKeyparamMap().get("jobName"))
                : StringPool.BLANK;
        boolean deleteLogOnSuccess = GetterUtil.getBoolean(provisionConfMap.get("deleteLogOnSuccess"), false);
        if (statusCode == 0)
        {
            // In case of success no need to keep log
            if (deleteLogOnSuccess)
            {
                ProvisioningLogsLocalServiceUtil.deleteProvisioningLogs(provisioningCommandVO.getProvisioningLogIndex(),
                        provisioningCommandVO.getDateOfProvisioning().getTime());
            }
            ProvisioningUtil.updateProvisioningLog(provisioningCommandVO, statusCode, statusMessage, jobName, this.currentDate);
        }
        else
        {
            if (retryCount < maxRetryCount)
            {
                try
                {
                    Thread.sleep(retryInterval);
                }
                catch (InterruptedException e)
                {
                    logger.warn("Error occurred: " + e.getMessage());
                }
                extecuteScriptOrRetry(provisioningCommandVO, statusCode, statusMessage, jobName, ++retryCount, maxRetryCount);
            }
            ProvisioningUtil.updateProvisioningLog(provisioningCommandVO, statusCode, statusMessage, jobName, this.currentDate);
        }
    }


    private SoapResponse executeScript(ProvisioningCommandVO provisioningCommandVO)
    {
        // MDC.get("RequestId") value is nullified after script call so keeping in
        // temporary variable to reset it after script call.
        String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
        long startTime = System.currentTimeMillis();
        SoapResponse soapResponse = new SoapResponse(9001, "Status Not Set");
        try
        {
            String[] arguments_ = Arrays.stream(provisioningCommandVO.getProvisioningParameterMap().entrySet().toArray()).map(Object::toString)
                    .toArray(String[]::new);
            logger.debug("Script Input Arguments: " + Arrays.toString(arguments_));
            Script executionScript = getExecutionScript();
            Object[] arguments = new Object[]{soapResponse, getTargetServerURL(), getTargetServerUser(), getTargetServerPassword(),
                    getOperationName(), getBasicAuth(), getSubscriberIndex(), arguments_, provisioningCommandVO.getProvisioningParameterMap()};
            soapResponse = (SoapResponse) executionScript.invokeMethod("execute", arguments);
            MDC.put("RequestId", requestId);
        }
        catch (IOException | RuntimeException e)
        {
            logger.fatal("Failed to run script:" + e.getMessage());
            soapResponse.setStatusCode(9000);
            soapResponse.setStatusMessage(e.getMessage());
        }
        logger.fatal("Processing time - ProvisioningScriptExecuter.execute():" + (System.currentTimeMillis() - startTime) + " mills.");
        return soapResponse;
    }


    private void parseProvisioningCommandParameter(ProvisioningCommandVO provisioningVO)
    {
        try
        {
            ProvisioningTargets provisioningTarget = ProvisioningTargetsLocalServiceUtil
                    .getProvisioningTargets(provisioningVO.getProvisioningTargetIndex());
            // If servicesIndex is not available, default to 0 to prevent a
            // NumberFormatException
            long serviceIndex = Long.parseLong(provisioningVO.getProvisioningParameterMap().getOrDefault("servicesIndex", "0"));
            ProvisioningUtil util = new ProvisioningUtil(provisioningTarget, provisioningVO.getProvisioningHook(), serviceIndex);
            boolean hasSubscriptionIdentifier = provisioningVO.getProvisioningParameterMap().keySet().stream().anyMatch(key -> {
                key = key.toUpperCase();
                return (key.contains("MSISDN") || key.contains("IMSI") || key.contains("SIP_URI") || key.contains("SIPURI")
                        || key.contains("USER_NAI") || key.contains("USERNAI"));
            });
            provisioningVO.getProvisioningParameterMap().put("hasSubscriptionIdentifier", String.valueOf(hasSubscriptionIdentifier));
            provisioningVO.getProvisioningParameterMap().put("provisioningLogIdentifier", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            provisioningVO.getProvisioningParameterMap().put("transactionId", provisioningVO.getProvisioningTransactionID());
            provisioningVO.getProvisioningParameterMap().put("provisioningTransactionID", provisioningVO.getProvisioningTransactionID());
            if (!util.shouldPreParseTransformServiceParameter())
            {
                logger.info("provisioningVO: " + provisioningVO.getProvisioningParameterMap());
                Map<String, String> mapToBeParsed = provisioningVO.getProvisioningParameterMap().entrySet().stream()
                        .filter(map -> map.getValue().startsWith("@@TO_BE_REPLACED:"))
                        .collect(Collectors.toMap(map -> map.getKey(), map -> map.getValue().replace("@@TO_BE_REPLACED:", "")));
                Map<String, Object> entityMap = getEntityMapForPostListenerParsing(provisioningVO, mapToBeParsed);
                // Change for optimizing the entity processing
                Map<String, Map<String, Object>> mapOfEntityObjectAsMap = util.getMapOfEntityObjectAsMap(entityMap);
                for (Entry<String, String> entry : mapToBeParsed.entrySet())
                {
                    logger.info("Provisioning Parameter TO Be Parsed: " + entry.getKey() + " : " + entry.getValue());
                    String targetParameterName = entry.getKey().replace("OLD_", StringPool.BLANK);
                    String[] dbStoreEntityAndColumn = entry.getValue().split("\\.");
                    String dbStoreEntity = dbStoreEntityAndColumn[0];
                    String dbStoreColumn = dbStoreEntityAndColumn[1];
                    String defaultValue = dbStoreEntityAndColumn.length > 2 ? dbStoreEntityAndColumn[2] : StringPool.BLANK;
                    util.entityWiseMapProcessing(targetParameterName, defaultValue, dbStoreEntity, dbStoreColumn, entityMap,
                            provisioningVO.getProvisioningParameterMap(), true,
                            mapOfEntityObjectAsMap.getOrDefault(dbStoreEntity, Collections.emptyMap()));
                }
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Failed to parse command" + e.getMessage());
        }
    }


    private Map<String, Object> getEntityMapForPostListenerParsing(ProvisioningCommandVO provisioningVO, Map<String, String> mapToBeParsed)
            throws PortalException, SystemException
    {
        List<String> list = getDataStoreEntitiesForPostProcessing(mapToBeParsed);
        Map<String, Object> entityMap = new LinkedHashMap<>();
        //
        entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
        if (list.contains("Subscriber"))
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(provisioningVO.getSubscriberIndex());
            entityMap.put(Subscriber.class.getSimpleName(), subscriber);
        }
        if (list.contains("SubscriberDetail"))
        {
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(provisioningVO.getSubscriberIndex());
            entityMap.put(SubscriberDetail.class.getSimpleName(), subscriberDetail);
        }
        // Check if the service transaction index is valid (i.e., greater than 0)
        // If not valid, subsequent code for entity retrieval and mapping is unnecessary
        if (provisioningVO.getServiceTransactionIndex() <= 0)
        {
            return entityMap;
        }
        ServicesTransactions servicesTransactions = waitForServiceTransaction(provisioningVO.getServiceTransactionIndex(), 3, 500);
        entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
        //
        if (list.contains("Tokens"))
        {
            entityMap.put(Tokens.class.getSimpleName(),
                    TokensProvisioningUtil.getTokens(provisioningVO.getProvisioningTargetIndex(), servicesTransactions));
        }
        //
        long historyIndex = GetterUtil.getLong(provisioningVO.getProvisioningParameterMap().get(ProvisioningConstants.OLDSERVICETRANSACTIONINDEX));
        if (historyIndex > 0)
        {
            ServicesTransactionsUpdateHistory servicesTransactionsHistory = ServicesTransactionsUpdateHistoryLocalServiceUtil
                    .getServicesTransactionsUpdateHistory(servicesTransactions.getLastHistoryIndex());
            entityMap.put("OLD_" + ServicesTransactions.class.getSimpleName(), servicesTransactionsHistory);
        }
        //
        return entityMap;
    }


    private Script getExecutionScript() throws CompilationFailedException, IOException
    {
        File file = new File(scriptFilePath);
        long lastModified = file.lastModified();
        if (executors.containsKey(scriptFilePath))
        {
            ExecutionInstance script = executors.get(scriptFilePath);
            if (script.getLastModified() == lastModified)
            {
                return script.getScript();
            }
        }
        ExecutionInstance executionInstance = ExecutionInstance.createExecutionInstance(scriptFilePath);
        executors.put(scriptFilePath, executionInstance);
        return executionInstance.getScript();
    }

    static class ExecutionInstance
    {

        private long lastModified;
        private Script script;


        public long getLastModified()
        {
            return lastModified;
        }


        public Script getScript()
        {
            return script;
        }


        public static ExecutionInstance createExecutionInstance(String filePath) throws CompilationFailedException, IOException
        {
            File file = new File(filePath);
            ExecutionInstance instance = new ExecutionInstance();
            instance.lastModified = file.lastModified();
            String scriptContents = FileUtils.readFileToString(file);
            String methodDefinition = " def execute(" + SoapResponse.class.getName() + " response," + String.class.getName() + " targetServerURL, "
                    + String.class.getName() + " targetServerUser, " + String.class.getName() + " targetServerPassword, " + String.class.getName()
                    + " operationName, " + Boolean.class.getName() + " basicAuth, " + Long.class.getName()
                    + " subscriberIndex, String[] arguments, Map<String, String> provisioningParam)";
            String returnStatement = "return response;";
            String convertContents = GroovyConverter.convertContents(scriptContents, methodDefinition, returnStatement);
            logger.debug("Converted Script Contents:\n" + convertContents);
            instance.script = new GroovyShell().parse(convertContents);
            instance.script.setProperty("logger", logger);
            instance.script.setProperty("factory", AlepoSoapClientFactory.getInstance());
            instance.script.setProperty("restFactory", AlepoRestClientFactory.getInstance());
            return instance;
        }
    }


    public List<String> getDataStoreEntitiesForPostProcessing(Map<String, String> map_)
    {
        return map_.values().stream().map(val -> {
            String[] valueArray = val.replace("@@TO_BE_REPLACED:", "").split("\\.");
            return valueArray.length > 0 ? valueArray[0] : "";
        }).distinct().collect(Collectors.toList());
    }


    public ServicesTransactions waitForServiceTransaction(long serviceTransactionIndex, int maxRetries, long retryDelayMillis)
    {
        logger.debug("Getting in servicesTransactions object with serviceTransactionIndex=" + serviceTransactionIndex + ", maxRetries=" + maxRetries
                + ", retryDelayMillis=" + retryDelayMillis);
        int retries = 0;
        ServicesTransactions servicesTransactions = null;
        while (retries < maxRetries)
        {
            try
            {
                servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                if (servicesTransactions != null)
                {
                    // Object found, exit the loop
                    logger.trace("ServicesTransactions Object found in attempt=" + retries);
                    break;
                }
                else
                {
                    logger.trace("ServicesTransactions Object found null in attempt=" + retries);
                    // Object not found, wait and retry
                    retries++;
                    if (retries < maxRetries)
                    {
                        try
                        {
                            Thread.sleep(retryDelayMillis);
                        }
                        catch (InterruptedException e)
                        {
                            Thread.currentThread().interrupt();
                            // Handle the interruption or log it
                        }
                    }
                }
            }
            catch (SystemException | PortalException ex)
            {
                logger.trace("ServicesTransactions Object found exception in attempt=" + retries + " : " + ex.getMessage());
                // Object not found, wait and retry
                retries++;
                if (retries < maxRetries)
                {
                    try
                    {
                        Thread.sleep(retryDelayMillis);
                    }
                    catch (InterruptedException e)
                    {
                        Thread.currentThread().interrupt();
                        // Handle the interruption or log it
                    }
                }
            }
        }
        logger.info("Object found in " + retries + "retry");
        return servicesTransactions;
    }


    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    public String getOperationName()
    {
        return operationName;
    }


    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    public Long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }


    public boolean getBasicAuth()
    {
        return basicAuth;
    }


    public void setBasicAuth(boolean basicAuth)
    {
        this.basicAuth = basicAuth;
    }
}
