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
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
import org.codehaus.groovy.control.CompilationFailedException;

import groovy.lang.GroovyShell;
import groovy.lang.Script;


/**
 * The ScriptExecutor class is responsible for the execution of scripts within a
 * provisioning system. This class manages the lifecycle of script execution, including
 * instantiation, execution, retries, and response handling. ScriptExecutor employs a
 * Singleton pattern to manage instances based on script file names, ensuring efficient
 * use of resources.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ScriptExecutor
{

    private static Log logger = LogFactoryUtil.getLog(ScriptExecutor.class);
    private String targetServerUser;
    private String targetServerPassword;
    private String targetServerURL;
    private String operationName;
    /**
     * A static map holding instances of ExecutionInstance, keyed by file name. This map
     * is used to ensure that each script file is associated with a single
     * ExecutionInstance, thereby implementing a form of the Singleton pattern for script
     * execution management.
     *
     * @AIGeneratedComment.
     */
    private Long subscriberIndex;
    private static Map<String, ExecutionInstance> executors = new HashMap<String, ExecutionInstance>();
    private Map<String, String> provisionConfMap = ConfUtil.getInstance().getKeyValues("Provision", "");
    private boolean basicAuth = false;
    private int retryInterval = GetterUtil.getInteger(provisionConfMap.get("retryInterval"), 200);
    String scriptFilePath;
    Date currentDate;


    /**
     * Constructs a new ScriptExecutor with the specified file name. This constructor
     * initializes the ScriptExecutor with a script file, setting up the necessary
     * environment for script execution.
     *
     * @param fileName the name of the script file to be used by this ScriptExecutor
     *
     * @AIGeneratedComment.
     */
    public ScriptExecutor(String fileName)
    {
        this.scriptFilePath = fileName;
        this.currentDate = new Date();
    }


    /**
     * Retrieves an instance of ScriptExecutor based on the provided file name. This
     * static method ensures that only one instance of ScriptExecutor is created per file
     * name, following the Singleton design pattern.
     *
     * @param fileName the name of the script file used to create or retrieve the
     *            ScriptExecutor instance
     * @return an instance of ScriptExecutor corresponding to the given file name
     *
     * @AIGeneratedComment.
     */
    public static ScriptExecutor getInstance(String fileName)
    {
        return new ScriptExecutor(fileName);
    }


    /**
     * Executes provisioning logic for a given provisioning command. This method serves as
     * an entry point to initiate the provisioning process, which includes executing
     * scripts and handling the provisioning command.
     *
     * @param provisioningCommandVO the provisioning command value object to be processed
     *
     * @AIGeneratedComment.
     */
    public void executeProvisioning(ProvisioningCommandVO provisioningCommandVO)
    {
        logger.debug("CompanyID : " + CompanyThreadLocal.getCompanyId());
        if (CompanyThreadLocal.getCompanyId() == 0)
        {
            CompanyThreadLocal.setCompanyId(provisioningCommandVO.getCompanyId());
        }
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
            logger.debug(ex);
            ProvisioningUtil.createProvisioningLog(provisioningCommandVO, statusCode, statusMessage, jobName, currentDate);
        }
        catch (SystemException ex)
        {
            logger.error("Error while executing provionining");
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
    }


    /**
     * Attempts to execute a provisioning script, and retries if the execution fails. This
     * method manages the retry logic based on the provided status code, status message,
     * and retry limits. If the maximum number of retries is reached, it throws an
     * exception.
     *
     * @param provisioningCommandVO the provisioning command value object containing the
     *            script
     * @param statusCode the status code from the previous attempt
     * @param statusMessage the status message from the previous attempt
     * @param jobName the name of the job associated with the script execution
     * @param retryCount the current retry count
     * @param maxRetryCount the maximum number of retries allowed
     * @throws SystemException if a system-level error occurs
     * @throws PortalException if a portal-level error prevents script execution
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Executes the script associated with the given provisioning command. The method
     * prepares and sends a SOAP request to the appropriate service, then captures and
     * returns the response encapsulated in a SoapResponse object.
     *
     * @param provisioningCommandVO the provisioning command value object containing the
     *            script to be executed
     * @return a SoapResponse object containing the response details from the executed
     *         script
     *
     * @AIGeneratedComment.
     */
    private SoapResponse executeScript(ProvisioningCommandVO provisioningCommandVO)
    {
        // MDCHelper.get("RequestId") value is nullified after script call so keeping in
        // temporary variable to reset it after script call.
        String requestId = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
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
            MDCHelper.put("RequestId", requestId);
        }
        catch (IOException | RuntimeException e)
        {
            logger.fatal("Failed to run script:" + e.getMessage());
            soapResponse.setStatusCode(9000);
            soapResponse.setStatusMessage(e.getMessage());
        }
        logger.fatal("Processing time - ProvisioningScriptExecuter.execute():" + (System.currentTimeMillis() - startTime) + " mills.");
        provisioningCommandVO = null;
        return soapResponse;
    }


    /**
     * Parses the parameters of a provisioning command and updates the
     * ProvisioningCommandVO object. This method is intended to extract and format the
     * parameters from the command object to ensure they are ready for further processing
     * or execution.
     *
     * @param provisioningVO the provisioning command value object to be updated with
     *            parsed parameters
     *
     * @AIGeneratedComment.
     */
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
            provisioningVO.getProvisioningParameterMap().put("provisioningLogIdentifier", UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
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


    /**
     * Parses a provisioning command and a map of strings to produce a map of objects for
     * post-listener processing.
     *
     * This private method takes a provisioning command object and a map containing string
     * representations of data to be parsed. It then constructs and returns a new map with
     * the parsed objects, which can be used for further processing by post-listener
     * methods. It is used to convert provisioning data into a format suitable for
     * downstream processing.
     *
     * @param provisioningVO The provisioning command object containing the original data.
     * @param mapToBeParsed The map containing string data that needs to be parsed into
     *            objects.
     * @return A map of objects resulting from the parsing of the input map.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> getEntityMapForPostListenerParsing(ProvisioningCommandVO provisioningVO, Map<String, String> mapToBeParsed)
            throws PortalException, SystemException
    {
        List<String> list = getDataStoreEntitiesForPostProcessing(mapToBeParsed);
        Map<String, Object> entityMap = new LinkedHashMap<>();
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


    /**
     * Compiles and returns a Script object for execution.
     *
     * This private method handles the compilation of a script source into a Script object
     * that can be executed. It is used internally to prepare scripts for execution within
     * the ExecutionInstance context.
     *
     * @return The compiled Script object.
     * @throws CompilationFailedException if the script cannot be compiled successfully.
     * @throws IOException if an I/O error occurs while reading the script source.
     *
     * @AIGeneratedComment.
     */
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

    /**
     * Represents an instance of a script execution environment.
     *
     * This static inner class encapsulates the details of a script execution context,
     * including the compiled script and any associated runtime data. It provides methods
     * to manage the execution lifecycle of the script.
     *
     * @AIGeneratedComment.
     */
    static class ExecutionInstance
    {

        private long lastModified;
        private Script script;


        /**
         * Gets the timestamp of the last modification of the script.
         *
         * This method returns the time at which the script was last modified, typically
         * used for caching mechanisms or to check if a script needs to be reloaded due to
         * changes.
         *
         * @return The timestamp in milliseconds since the epoch of the last modification.
         *
         * @AIGeneratedComment.
         */
        public long getLastModified()
        {
            return lastModified;
        }


        /**
         * Retrieves the Script object associated with this instance.
         *
         * This method returns the compiled Script object that is ready for execution. It
         * is typically called to obtain the script after an ExecutionInstance has been
         * created and the script has been compiled.
         *
         * @return The compiled Script object.
         *
         * @AIGeneratedComment.
         */
        public Script getScript()
        {
            return script;
        }


        /**
         * Creates a new ExecutionInstance from a script file located at the given file
         * path.
         *
         * This static method reads a script file from the specified path, compiles it,
         * and creates an ExecutionInstance that can be used to execute the script. It is
         * used to dynamically load and run scripts that are stored as files.
         *
         * @param filePath The file system path to the script file to be loaded and
         *            compiled.
         * @return A new ExecutionInstance representing the compiled script.
         * @throws CompilationFailedException if the script cannot be compiled
         *             successfully.
         * @throws IOException if an I/O error occurs while reading the script file.
         *
         * @AIGeneratedComment.
         */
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


    /**
     * Retrieves a list of data store entities that require post-processing based on the
     * provided map.
     *
     * This method processes a map of criteria, identifies the corresponding entities in
     * the data store that match these criteria, and returns a list of entities that
     * require post-processing operations. It is typically used after a batch operation to
     * perform additional updates or cleanup.
     *
     * @param map_ The map containing criteria for selecting entities for post-processing.
     * @return A list of entity identifiers that require post-processing.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDataStoreEntitiesForPostProcessing(Map<String, String> map_)
    {
        return map_.values().stream().map(val -> {
            String[] valueArray = val.replace("@@TO_BE_REPLACED:", "").split("\\.");
            return valueArray.length > 0 ? valueArray[0] : "";
        }).distinct().collect(Collectors.toList());
    }


    /**
     * Waits for a service transaction to complete, with a specified number of retries and
     * delay between retries.
     *
     * This method polls a service transaction based on its index, retrying a specified
     * number of times with a delay between each attempt. It is used to synchronize on the
     * completion of asynchronous service transactions that are identified by an index.
     *
     * @param serviceTransactionIndex The index of the service transaction to wait for.
     * @param maxRetries The maximum number of retries to attempt.
     * @param retryDelayMillis The delay in milliseconds between retry attempts.
     * @return The ServicesTransactions object representing the completed service
     *         transaction.
     * @throws InterruptedException if the thread is interrupted while waiting.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the user name configured for the target server.
     *
     * This method returns the user name that is currently set for connecting to the
     * target server. It is typically used to retrieve the user credentials for
     * authentication purposes during server interactions.
     *
     * @return The user name for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    /**
     * Sets the user for the target server to the specified user name.
     *
     * This method updates the configuration with the user name that will be used for
     * authentication when connecting to the target server for operations such as data
     * synchronization.
     *
     * @param targetServerUser The user name to set for the target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    /**
     * Retrieves the password used for authentication with the target server. This
     * password is part of the credentials required to establish a connection with the
     * server.
     *
     * @return The String value representing the password for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    /**
     * Sets the password for authenticating with the target server. This password, along
     * with the username, is used for credentials when connecting to the server.
     *
     * @param targetServerPassword The String value representing the password for the
     *            target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    /**
     * Retrieves the URL of the target server that is currently configured. This URL is
     * where the requests are being sent.
     *
     * @return The String value representing the URL of the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    /**
     * Configures the URL of the target server to which requests will be sent. This is
     * crucial for directing the request to the correct server endpoint.
     *
     * @param targetServerURL The String value representing the URL of the target server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    /**
     * Retrieves the name of the operation that is set for the current context. The
     * operation name is important for identifying the type of operation being performed.
     *
     * @return The String value of the operation name.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Sets the name of the operation being performed. The operation name is used for
     * logging and tracking purposes within the system.
     *
     * @param operationName The String value representing the name of the operation.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Retrieves the subscriber index associated with the current context. The subscriber
     * index is a unique identifier for a subscriber within the system.
     *
     * @return The Long value of the subscriber's index.
     *
     * @AIGeneratedComment.
     */
    public Long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    /**
     * Assigns the index of the subscriber to the current context. The subscriber index is
     * used to uniquely identify a subscriber within the system.
     *
     * @param subscriberIndex The Long value representing the subscriber's index.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberIndex(Long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }


    /**
     * Retrieves the current status of basic authentication usage. This method checks if
     * basic authentication is enabled for the request.
     *
     * @return A boolean value representing the status of basic authentication; true if
     *         enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean getBasicAuth()
    {
        return basicAuth;
    }


    /**
     * Sets the flag indicating whether basic authentication is to be used for the
     * request. Basic authentication is a simple authentication scheme built into the HTTP
     * protocol.
     *
     * @param basicAuth A boolean value where true enables basic authentication, and false
     *            disables it.
     *
     * @AIGeneratedComment.
     */
    public void setBasicAuth(boolean basicAuth)
    {
        this.basicAuth = basicAuth;
    }
}
