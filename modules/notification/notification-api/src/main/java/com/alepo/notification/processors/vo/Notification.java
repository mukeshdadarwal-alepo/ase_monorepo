package com.alepo.notification.processors.vo;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.hooks.beanshell.GroovyShellExecutor;
import com.alepo.se.notification.hooks.beanshell.ScriptingExecutor;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.EventVariables;
import com.alepo.se.notification.service.EventVariablesLocalServiceUtil;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.Validator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import aQute.bnd.annotation.ProviderType;
// Referenced classes of package com.alepo.notification.processors.vo:


// TriggerResponse, TriggerRequest, DataItem
/**
 * Abstract base class for creating notifications. This class provides the foundational
 * structure for notification objects and is intended to be subclassed with specific
 * notification logic and behavior.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@ProviderType
public abstract class Notification
{

    protected TriggerRequest request;
    protected long notificationId;
    protected Event event;
    protected EventType eventType;
    /**
     * A map to store results with case-insensitive string keys. The map is sorted and
     * allows protected access to derived classes for storing and retrieving operation
     * results in a case-insensitive manner.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, Object> resultMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A map to hold data items with case-insensitive string keys. This structure is used
     * to store various data items in a sorted order, which can be retrieved without
     * considering the case of the key.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> dataItemsMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    /** The _log. */
    protected static final Log logger = LogFactoryUtil.getLog(Notification.class);


    /**
     * Constructor for Notification class. Initializes any necessary data structures or
     * state required for notification operations.
     *
     * @AIGeneratedComment.
     */
    public Notification()
    {
    }


    /**
     * Abstract method to process the current trigger. Implementations of this method
     * should handle the logic for processing the trigger and return an appropriate
     * response. It throws a TriggerProcessException if the processing cannot be
     * completed.
     *
     * @return TriggerResponse indicating the outcome of the trigger processing.
     * @throws TriggerProcessException if the trigger cannot be processed successfully.
     *
     * @AIGeneratedComment.
     */
    protected abstract TriggerResponse process() throws TriggerProcessException;


    /**
     * Records the history of operations performed by the current process. This method
     * should be implemented to capture operation details such as timestamps, operation
     * types, and user information for audit purposes.
     *
     * @AIGeneratedComment.
     */
    protected void writeOperationHistory()
    {
        logger.info("default operation history hook invoked");
    }


    /**
     * Records an operation history entry for a notification event.
     *
     * @param eventIndex The index of the event for which the operation history is to be
     *            recorded.
     * @param emailDesc The description of the email notification.
     * @param sendStatus The status of the email sending operation.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    protected void writeNotificationOperationHistory(long eventIndex, String emailDesc, String sendStatus) throws SystemException, PortalException,
            ClassNotFoundException, IllegalAccessException, InvocationTargetException, NoSuchMethodException, UnknownHostException
    {
        String caller = "admin";
        if (resultMap.containsKey("INITIATOR"))
        {
            caller = (String) resultMap.get("INITIATOR");
        }
        else if (resultMap.containsKey("SYSTEMUSERINDEX"))
        {
            long systemUserId = GetterUtil.getLong((String) resultMap.get("SYSTEMUSERINDEX"));
            caller = UserLocalServiceUtil.getUser(systemUserId).getScreenName();
        }
        String userIndex = "-1";
        if (resultMap.containsKey("USERINDEX"))
        {
            userIndex = (String) resultMap.get("USERINDEX");
        }
        else
        {
            Class<?> userEntityClass = Class.forName(PropsUtil.get("alepo.application.user.entity"));
            String userEntityPrimaryKey = StringPool.BLANK;
            if ("EMS".equalsIgnoreCase(PropsUtil.get("alepo.application.name")))
            {
                userEntityPrimaryKey = "userIndex";
                Object userObj = DynamicQueryHelper.getObjectByColumnFilter(userEntityPrimaryKey,
                        GetterUtil.getLong(String.valueOf(getResultMap().get("CALLERUSER"))), userEntityClass);
                userIndex = "" + UIHelper.getValue(userObj, userEntityPrimaryKey);
            }
            else
            {
                userEntityPrimaryKey = "subscriberIndex";
                Object userObj = DynamicQueryHelper.getObjectByColumnFilter(userEntityPrimaryKey,
                        GetterUtil.getLong(String.valueOf(getResultMap().get("CALLERUSER"))), userEntityClass);
                userIndex = "" + UIHelper.getValue(userObj, userEntityPrimaryKey);
            }
        }
        long eventLogIndex = CounterLocalServiceUtil.increment(OperationsEvent.class.getName());
        OperationsHistory operationsHistory = OperationsHistoryLocalServiceUtil.createOperationsHistory(0);
        operationsHistory.setEventLogIndex(eventLogIndex);
        operationsHistory.setUserIndex(Integer.parseInt(userIndex));
        operationsHistory.setOperationsEventIndex(eventIndex);
        operationsHistory.setEventDate(new Date());
        operationsHistory.setUpdateSummary(emailDesc + ", Event Name :" + request.getEventName() + ", Send Status :" + sendStatus);
        operationsHistory.setSource("Notification F/W");
        operationsHistory.setOperatorID(caller);
        operationsHistory.setChannelId(caller);
        operationsHistory.setSourceIp(CommonUtils.getInstance().convertStringIntoInt(InetAddress.getLocalHost().getHostAddress()));
        operationsHistory.setInstanceId(MDCHelper.getInstanceId());
        operationsHistory.setTransactionID(MDCHelper.get("RequestId"));
        logger.debug("operationsHistory:" + operationsHistory);
        OperationsHistoryLocalServiceUtil.addOperationsHistory(operationsHistory);
    }


    /**
     * Processes the event and produces a response based on the event type and data. This
     * method encapsulates the business logic for handling different types of events.
     *
     * @return TriggerResponse The response generated after processing the event.
     * @throws TriggerProcessException If any exception occurs during the event
     *             processing.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public TriggerResponse processEvent() throws TriggerProcessException
    {
        populateResultMap();
        populateDataItemMap();
        TriggerResponse response = null;
        logger.debug("Executing before execute script");
        Map<String, Object> events = (Map<String, Object>) execute("BEFORE", event.getBeforesc());
        if (events != null)
        {
            setResultMap(events);
        }
        logger.debug("Executed before execute script successfully");
        logger.debug("event process started");
        if (events != null && events.containsKey("returnCode") && String.valueOf(events.get("returnCode")).equals("103"))
        {
            response = new TriggerResponse();
            response.setStatusCode(102);
            response.setResponseDate(new Date());
            response.setNotificationId(getNotificationId());
            response.setStatusMessage("Processing Bypassed for for specific condition");
        }
        else
        {
            response = process();
        }
        logger.debug("event process successfully");
        if (null != event.getAftersc() && !event.getAftersc().equalsIgnoreCase(""))
        {
            try
            {
                logger.debug("Executing after execute script");
                execute("AFTER", event.getAftersc());
            }
            catch (Exception e)
            {
                logger.error("Error while processing before execute", e);
            }
        }
        writeOperationHistory();
        return response;
    }


    /**
     * Populates the data item map with information extracted from the event. This map is
     * intended for internal use to organize data items related to the event.
     *
     * @AIGeneratedComment.
     */
    private void populateDataItemMap()
    {
        if (request.getDataItems() != null)
        {
            for (DataItem item : request.getDataItems())
            {
                getDataItemsMap().put(item.getKey().toUpperCase(), item.getValue());
            }
        }
    }


    /**
     * Populates the result map with data computed during the event processing. This map
     * is used to store the outcomes of the event handling logic.
     *
     * @AIGeneratedComment.
     */
    private void populateResultMap()
    {
        if (request.getDataItems() != null)
        {
            for (DataItem item : request.getDataItems())
            {
                getResultMap().put(item.getKey().toUpperCase(), item.getValue());
                if (item.getKey().toUpperCase().equalsIgnoreCase("userIndex") || item.getKey().toUpperCase().equalsIgnoreCase("subscriberIndex"))
                {
                    getResultMap().put("userIndex", item.getValue());
                }
            }
        }
        getResultMap().put("RESPONSEDATAITEMS", new HashMap<String, Object>());
        getResultMap().put("IMAGESOURCE", "src");

        // Populate tenant-specific information
        populateTenantInfo();
    }


    /**
     * Populates tenant-specific information in the result map. This method retrieves the
     * tenant's Company object and extracts key tenant information including Web ID,
     * Virtual Host, Mail Domain, and Company Name.
     *
     * The following variables are added to the result map:
     * - TENANT_WEBID: The tenant's web identifier (e.g., "smartel")
     * - TENANT_VIRTUALHOST: The tenant's virtual hostname (e.g., "smartel.bss.alepo.com")
     * - TENANT_MAILDOMAIN: The tenant's mail domain (e.g., "smartel.com")
     * - TENANT_NAME: The tenant's company name for display purposes
     * - TENANT_DOMAIN: Alias for TENANT_VIRTUALHOST
     * - COMPANY_NAME: Alias for TENANT_NAME
     *
     * Note: Email templates should use https://[TENANT_VIRTUALHOST]:1335 format where
     * protocol (http/https) and port (:1335) are hardcoded in templates and can be
     * changed via SQL UPDATE queries if needed.
     *
     * @author adarsh.kotian
     */
    private void populateTenantInfo()
    {
        try
        {
            // Step 1: Attempt to get companyId from data items in result map
            long companyId = 0;

            if (getResultMap().containsKey("COMPANYID"))
            {
                companyId = GetterUtil.getLong(String.valueOf(getResultMap().get("COMPANYID")));
                logger.debug("CompanyId found in result map: " + companyId);
            }

            // Step 2: Fall back to CompanyThreadLocal if not found in result map
            if (companyId == 0)
            {
                companyId = CompanyThreadLocal.getCompanyId();
                logger.debug("CompanyId retrieved from CompanyThreadLocal: " + companyId);
            }

            // Step 3: If still no companyId, log warning and return
            if (companyId == 0)
            {
                logger.warn("Unable to determine companyId for notification. Tenant-specific parameters will not be populated.");
                return;
            }

            // Step 4: Retrieve Company object from Liferay
            Company company = CompanyLocalServiceUtil.getCompany(companyId);

            if (company == null)
            {
                logger.warn("Company not found for companyId: " + companyId);
                return;
            }

            // Step 5: Extract tenant information from Company object
            String webId = company.getWebId();
            String virtualHostname = company.getVirtualHostname();
            String mailDomain = company.getMx();
            String companyName = company.getName();

            // Step 6: Add all tenant-specific variables to result map
            // Primary parameters - only hostname, protocol and port are in email templates
            getResultMap().put("TENANT_WEBID", Validator.isNotNull(webId) ? webId : "");
            getResultMap().put("TENANT_VIRTUALHOST", Validator.isNotNull(virtualHostname) ? virtualHostname : "");
            getResultMap().put("TENANT_MAILDOMAIN", Validator.isNotNull(mailDomain) ? mailDomain : "");
            getResultMap().put("TENANT_NAME", Validator.isNotNull(companyName) ? companyName : "");

            // Aliases for backward compatibility and convenience
            getResultMap().put("TENANT_DOMAIN", Validator.isNotNull(virtualHostname) ? virtualHostname : "");
            getResultMap().put("COMPANY_NAME", Validator.isNotNull(companyName) ? companyName : "");

            // Log success
            logger.debug("Populated tenant information for companyId " + companyId + ": " +
                    "webId=" + webId + ", " +
                    "virtualHost=" + virtualHostname + ", " +
                    "mailDomain=" + mailDomain);
        }
        catch (PortalException e)
        {
            logger.error("PortalException while populating tenant information: " + e.getMessage(), e);
        }
        catch (SystemException e)
        {
            logger.error("SystemException while populating tenant information: " + e.getMessage(), e);
        }
        catch (Exception e)
        {
            logger.error("Unexpected exception while populating tenant information: " + e.getMessage(), e);
        }
    }


    /**
     * Retrieves the event associated with this instance.
     *
     * @return The Event object representing the current event.
     *
     * @AIGeneratedComment.
     */
    public Event getEvent()
    {
        return event;
    }


    /**
     * Sets the event to the current instance.
     *
     * @param event The Event object to be set.
     *
     * @AIGeneratedComment.
     */
    public void setEvent(Event event)
    {
        this.event = event;
    }


    /**
     * Retrieves the TriggerRequest associated with this instance.
     *
     * @return The TriggerRequest object containing information about the trigger.
     *
     * @AIGeneratedComment.
     */
    public TriggerRequest getRequest()
    {
        return request;
    }


    /**
     * Assigns the TriggerRequest object to this instance.
     *
     * @param request The TriggerRequest object containing information about the trigger.
     *
     * @AIGeneratedComment.
     */
    public void setRequest(TriggerRequest request)
    {
        this.request = request;
    }


    /**
     * Sets the type of the current event.
     *
     * @param eventType The EventType enum to set as the type of the event.
     *
     * @AIGeneratedComment.
     */
    public void setEventType(EventType eventType)
    {
        this.eventType = eventType;
    }


    /**
     * Retrieves the type of the current event.
     *
     * @return The EventType enum representing the type of the event.
     *
     * @AIGeneratedComment.
     */
    public EventType getEventType()
    {
        return eventType;
    }


    /**
     * Sets the notification ID for the current instance.
     *
     * @param notificationId The notification ID to be set.
     *
     * @AIGeneratedComment.
     */
    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }


    /**
     * Retrieves the notification ID of the current instance.
     *
     * @return The notification ID as a long value.
     *
     * @AIGeneratedComment.
     */
    public long getNotificationId()
    {
        return notificationId;
    }


    /**
     * Parses the contents of a predefined string source and returns the processed result.
     *
     * @return The parsed and processed string content from a predefined source.
     *
     * @AIGeneratedComment.
     */
    protected String parseContents()
    {
        return parseContents(event.getContents());
    }


    /**
     * Parses the contents of a string and returns the processed result.
     *
     * @param parseContents The string content to parse.
     * @return The parsed and processed string content.
     *
     * @AIGeneratedComment.
     */
    protected String parseContents(String parseContents)
    {
        String parseContent = parseContents;
        if (parseContent == null)
        {
            return "";
        }
        logger.debug(new StringBuilder().append("Parsing Content: ").append(parseContent).toString());
        List<String> varList = extractVariables(parseContent);
        if (getResultMap().containsKey("userIndex"))
        {
            populateEntityVariablesInResultMap(varList);
        }
        for (String var : varList)
        {
            logger.debug(new StringBuilder().append("Content Variables: ").append(var).toString());
            if (getResultMap().containsKey(var))
            {
                String replaceValue = (String) getResultMap().get(var);
                logger.debug(new StringBuilder().append("replace value for ").append(var).append(" is ").append(replaceValue).toString());
                if (replaceValue == null)
                {
                    replaceValue = "";
                }
                parseContent = parseContent.replace(new StringBuilder().append("[").append(var).append("]").toString(), replaceValue);
            }
            else
            {
                parseContent = parseContent.replace(new StringBuilder().append("[").append(var).append("]").toString(), "");
            }
        }
        logger.debug(new StringBuilder().append("Result of parsing: ").append(parseContent).toString());
        return parseContent;
    }


    /**
     * Populates the result map with entity variables derived from the provided list of
     * variable names.
     *
     * @param varList The list of variable names to use for populating entity variables in
     *            the result map.
     *
     * @AIGeneratedComment.
     */
    private void populateEntityVariablesInResultMap(List<String> varList)
    {
        try
        {
            logger.debug("result map contains [userIndex], trying to fetch entity data");
            // Initializes a TreeSet with case-insensitive order for storing unique entity
            // names.
            // @AIGeneratedComment.
            Set<String> entities = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
            for (String var : varList)
            {
                if (!getResultMap().containsKey(var) && var.contains("."))
                {
                    // variable contains ., this is considers as entity variable
                    String temp[] = var.split("\\.");
                    if (temp[0] != null)
                    {
                        entities.add(temp[0]);
                    }
                }
            }
            if (entities.size() > 0)
            {
                fetchEntityData(entities);
            }
        }
        catch (Exception ex)
        {
            logger.error("Failed to extract entity data [" + ex.getMessage() + "]");
        }
    }


    /**
     * Fetches data for all entities specified in the set and populates them with relevant
     * data.
     *
     * @param entities The set of entity names for which data is to be fetched.
     *
     * @AIGeneratedComment.
     */
    private void fetchEntityData(Set<String> entities)
    {
        try
        {
            Class<?> userEntityClass = Class.forName(PropsUtil.get("alepo.application.user.entity"));
            String entityName = userEntityClass.getSimpleName();
            String userEntityPrimaryKey = "EMS".equalsIgnoreCase(PropsUtil.get("alepo.application.name")) ? "userIndex" : "subscriberIndex";
            // For primary entity
            fetchEntityData(entities, entityName, userEntityPrimaryKey, PropsUtil.get("alepo.application.user.entity"));
            // For other entities
            fetchEntityData(entities, "Subscriptions", "subscriberIndex", "com.alepo.se.crm.rc.model.Subscriptions");
            fetchEntityData(entities, "plan", "Subscriber.planIndex", "com.alepo.se.crm.pc.model.Plan");
            fetchEntityData(entities, "SubscriberDetail", "userIndex", "com.alepo.se.crm.subscriber.model.SubscriberDetail");
            fetchEntityData(entities, "ServicesTransactions", "ServiceTransactionIndex", "com.alepo.se.crm.subscriber.model.ServicesTransactions");
            fetchEntityData(entities, "Services", "ServiceIndex", "com.alepo.se.crm.pc.model.Services");
            fetchEntityData(entities, "TroubleTickets", "troubleTicketIndex", "com.alepo.se.crm.tt.model.TroubleTickets");
            // TODO: CRM: Following is not yet handled
            // fetchEntityData(entities, "SystemUser", "SystemUserIndex",
            // "com.alepo.se.extension.model.SystemUserExtended");
            // fetchEntityData(entities, "Agent", "AgentIndex",
            // "com.alepo.se.extension.model.SystemUserExtended");
        }
        catch (ClassNotFoundException e)
        {
            logger.debug("Failed to retrieve data " + e.getMessage());
        }
    }


    /**
     * Fetches data for a specific entity and updates the entities set with the retrieved
     * data.
     *
     * @param entities The set of entity names to be updated with fetched data.
     * @param entityName The name of the entity to fetch data for.
     * @param userEntityPrimaryKey The primary key of the user entity to use in data
     *            retrieval.
     * @param className The class name of the entity for type matching.
     *
     * @AIGeneratedComment.
     */
    private void fetchEntityData(Set<String> entities, String entityName, String userEntityPrimaryKey, String className)
    {
        if (entities.contains(entityName) && (className == null || getResultMap().containsKey(userEntityPrimaryKey)))
        {
            try
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter(userEntityPrimaryKey,
                        GetterUtil.getLong(String.valueOf(getResultMap().get(userEntityPrimaryKey))), Class.forName(className));
                populateObjectData(entityName, objectByColumnFilter);
            }
            catch (Exception ex)
            {
                logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
            }
        }
    }


    /**
     * Populates the object data for a given entity name using the provided filter object.
     *
     * @param entityName The name of the entity for which data is to be populated.
     * @param objectByColumnFilter The filter object used to specify which columns to
     *            populate.
     *
     * @AIGeneratedComment.
     */
    private void populateObjectData(String entityName, Object objectByColumnFilter)
    {
        try
        {
            Map<String, Method> getterMethodsFromObject = UIHelper.getGetterMethodsFromObject(objectByColumnFilter);
            for (Map.Entry<String, Method> entry : getterMethodsFromObject.entrySet())
            {
                getResultMap().put(entityName + "." + entry.getKey(), UIHelper.invokeMethod(objectByColumnFilter, entry.getKey()));
            }
        }
        catch (Exception ex)
        {
            logger.debug(ex.getMessage());
        }
    }


    /**
     * Retrieves an EventVariables object based on the provided variable name.
     *
     * @param variableName The name of the variable to retrieve.
     * @return The EventVariables object associated with the specified name, or null if
     *         not found.
     *
     * @AIGeneratedComment.
     */
    protected EventVariables getVariable(String variableName)
    {
        EventVariables variable = null;
        try
        {
            variable = EventVariablesLocalServiceUtil.getEventVariables(variableName);
        }
        catch (Exception e)
        {
            logger.error(e.getMessage(), e);
        }
        return variable;
    }


    /**
     * Extracts variable names from the given content.
     *
     * @param contents The string content from which variable names are to be extracted.
     * @return A list of extracted variable names.
     *
     * @AIGeneratedComment.
     */
    protected List<String> extractVariables(String contents)
    {
        /**
         * Initializes a list to hold variable names. This list is used to store the names
         * of variables that may be used later in the script.
         *
         * @AIGeneratedComment.
         */
        List<String> variables = new ArrayList<String>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = pattern.matcher(contents); m.find(); variables.add(m.group(1)));
        return variables;
    }


    /**
     * Executes the given script with the specified prefix.
     *
     * @param prefix The prefix to be used for variable names within the script.
     * @param script The script code to be executed.
     * @return The result of the script execution, which could be any type of object.
     *
     * @AIGeneratedComment.
     */
    public Object execute(String prefix, String script)
    {
        if (script != null && !script.equalsIgnoreCase(""))
        {
            ScriptingExecutor executor = GroovyShellExecutor.getInstance();
            try
            {
                return executor.eval(prefix + "_" + getEvent().getEventname(), script, getResultMap(), getDataItemsMap(), getRequest(), getEvent());
            }
            catch (Throwable e)
            {
                logger.error(e.getMessage(), e);
            }
        }
        return null;
    }


    /**
     * Sets the map containing the results of script execution.
     *
     * @param resultMap A map with keys as strings representing the result item names and
     *            values as the corresponding result items to be stored.
     *
     * @AIGeneratedComment.
     */
    public void setResultMap(Map<String, Object> resultMap)
    {
        this.resultMap = resultMap;
    }


    /**
     * Retrieves the map containing the results of script execution.
     *
     * @return A map where each key is a string representing the result item's name, and
     *         the value is the result item itself as an Object.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getResultMap()
    {
        return resultMap;
    }


    /**
     * Parses the given content to extract a variable name.
     *
     * @param contents The string content from which the variable name is to be extracted.
     * @return The extracted variable name as a string.
     *
     * @AIGeneratedComment.
     */
    protected String parseVariable(String contents)
    {
        /**
         * Initializes a list to hold variable names. This list is used to store the names
         * of variables that may be used later in the script.
         *
         * @AIGeneratedComment.
         */
        List<String> variables = new ArrayList<String>();
        String returnContent = "";
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = pattern.matcher(contents); m.find(); variables.add(m.group(1)));
        if (variables.size() == 1)
        {
            String variable = (String) variables.get(0);
            if (resultMap.containsKey(variable))
            {
                return (String) resultMap.get(variable.toUpperCase());
            }
            else
            {
                /**
                 * Initializes a set to store entity names in a case-insensitive order.
                 * This ensures that entity names can be compared without considering
                 * their case.
                 *
                 * @AIGeneratedComment.
                 */
                Set<String> entities = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                if (variable.contains("."))
                {
                    // variable contains ., this is considers as entity variable
                    String temp[] = variable.split("\\.");
                    if (temp[0] != null)
                    {
                        entities.add(temp[0].trim());
                    }
                }
                if (entities.size() > 0)
                {
                    fetchEntityData(entities);
                }
                if (resultMap.containsKey(variable))
                {
                    return (String) resultMap.get(variable.toUpperCase());
                }
                else
                {
                    return variable;
                }
            }
        }
        else
        {
            returnContent = contents;
        }
        return returnContent;
    }


    /**
     * Sets the map containing data items.
     *
     * @param dataItemsMap A map with keys as strings representing the data item names and
     *            values as the corresponding data items to be stored.
     *
     * @AIGeneratedComment.
     */
    public void setDataItemsMap(Map<String, Object> dataItemsMap)
    {
        this.dataItemsMap = dataItemsMap;
    }


    /**
     * Retrieves a map containing data items.
     *
     * @return A map where each key is a string representing the data item's name, and the
     *         value is the data item itself as an Object.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getDataItemsMap()
    {
        return dataItemsMap;
    }
}