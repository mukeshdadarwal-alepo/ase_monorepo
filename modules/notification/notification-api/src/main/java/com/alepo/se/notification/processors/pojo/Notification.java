/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.pojo;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.hooks.beanshell.GroovyShellExecutor;
import com.alepo.se.notification.hooks.beanshell.ScriptingExecutor;
import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.model.EventVariables;
import com.alepo.se.notification.processors.impl.EmailNotificationProcessor;
import com.alepo.se.notification.service.EventVariablesLocalServiceUtil;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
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

import org.apache.commons.lang.StringUtils;

import aQute.bnd.annotation.ProviderType;


// TODO: Auto-generated Javadoc
// Referenced classes of package com.alepo.notification.processors.vo:
/**
 * The class Notification is used to manage and send the notifications to the subscriber.
 */
// TriggerResponse, TriggerRequest, DataItem
@ProviderType
public abstract class Notification
{

    /** The request. */
    protected TriggerRequest request;
    /** The notification id. */
    protected long notificationId;
    /** The event. */
    protected Event event;
    /** The event type. */
    protected EventType eventType;
    /** The result map. */
    protected Map<String, Object> resultMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    /** The data items map. */
    private Map<String, Object> dataItemsMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    /** The _log. */
    protected static final Log logger = LogFactoryUtil.getLog(EmailNotificationProcessor.class);


    /**
     * Instantiates a new notification.
     */
    public Notification()
    {
    }


    /**
     * Processes the response.
     * 
     * @return the trigger response
     * @throws TriggerProcessException the trigger process exception
     */
    protected abstract TriggerResponse process() throws TriggerProcessException;


    /**
     * Writes the operation history.
     */
    protected void writeOperationHistory()
    {
        logger.info("default operation history hook invoked");
    }


    /**
     * Writes the notification operation history.
     *
     * @param eventIndex the event index
     * @param emailDesc the email desc
     * @param sendStatus the send status
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
     * @throws IllegalArgumentException the illegal argument exception
     */
    protected void writeNotificationOperationHistory(long eventIndex, String emailDesc, String sendStatus)
            throws SystemException, PortalException, ClassNotFoundException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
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
        if (resultMap.containsKey("SUBSCRIBERINDEX"))
        {
            userIndex = (String) resultMap.get("SUBSCRIBERINDEX");
        }
        else
        {
            Object userObj = DynamicQueryHelper.getObjectByColumnFilter("subscriberIndex",
                    GetterUtil.getLong(String.valueOf(getResultMap().get("CALLERUSER"))), Class.forName("com.alepo.product.ase.model.Subscriber"));
            userIndex = "" + UIHelper.getValue(userObj, "subscriberIndex");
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
        logger.debug("operationsHistory:" + operationsHistory);
        OperationsHistoryLocalServiceUtil.addOperationsHistory(operationsHistory);
    }


    /**
     * Processes the event.
     * 
     * @return the trigger response
     * @throws TriggerProcessException the trigger process exception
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
     * Populates the data item map.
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
     * Populates the result map.
     */
    private void populateResultMap()
    {
        if (request.getDataItems() != null)
        {
            for (DataItem item : request.getDataItems())
            {
                getResultMap().put(item.getKey().toUpperCase(), item.getValue());
                if (!getResultMap().containsKey("subscriberIndex") && item.getKey().toUpperCase().equalsIgnoreCase("userIndex"))
                {
                    getResultMap().put("subscriberIndex", item.getValue());
                }
            }
        }
        getResultMap().put("RESPONSEDATAITEMS", new HashMap<String, Object>());
        getResultMap().put("IMAGESOURCE", "src");
    }


    /**
     * Returns the event.
     * 
     * @return the event
     */
    public Event getEvent()
    {
        return event;
    }


    /**
     * Sets the event.
     * 
     * @param event the new event
     */
    public void setEvent(Event event)
    {
        this.event = event;
    }


    /**
     * Returns the request.
     * 
     * @return the request
     */
    public TriggerRequest getRequest()
    {
        return request;
    }


    /**
     * Sets the request.
     * 
     * @param request the new request
     */
    public void setRequest(TriggerRequest request)
    {
        this.request = request;
    }


    /**
     * Sets the event type.
     * 
     * @param eventType the new event type
     */
    public void setEventType(EventType eventType)
    {
        this.eventType = eventType;
    }


    /**
     * Returns the event type.
     * 
     * @return the event type
     */
    public EventType getEventType()
    {
        return eventType;
    }


    /**
     * Sets the notification id.
     * 
     * @param notificationId the new notification id
     */
    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }


    /**
     * Returns the notification id.
     * 
     * @return the notification id
     */
    public long getNotificationId()
    {
        return notificationId;
    }


    /**
     * Parses the contents.
     * 
     * @return the string
     */
    protected String parseContents()
    {
        return parseContents(event.getContents());
    }


    /**
     * Parses the contents.
     * 
     * @param parseContents the parse contents
     * @return the string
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
        if (getResultMap().containsKey("subscriberIndex"))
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
     * Populates the entity variable in result map.
     * 
     * @param varList the var list
     */
    private void populateEntityVariablesInResultMap(List<String> varList)
    {
        try
        {
            logger.debug("result map contains [subscriberIndex], trying to fetch entity data");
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
     * Fetches the entity data.
     * 
     * @param entities the entities
     */
    private void fetchEntityData(Set<String> entities)
    {
        String entityName = "Subscriber";
        try
        {
            Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("subscriberIndex",
                    GetterUtil.getLong(String.valueOf(getResultMap().get("subscriberIndex"))),
                    Class.forName("com.alepo.product.ase.model.Subscriber"));
            populateObjectData(entityName, objectByColumnFilter);
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "Subscriptions";
        try
        {
            if (entities.contains(entityName))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("subscriberId",
                        GetterUtil.getString(String.valueOf(getResultMap().get("subscriberIndex"))),
                        Class.forName("com.alepo.product.ase.model.Subscriptions"));
                populateObjectData(entityName, objectByColumnFilter);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "plan";
        try
        {
            if (entities.contains(entityName) && getResultMap().containsKey("Subscriber.planIndex"))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("planIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("Subscriber.planIndex"))),
                        Class.forName("com.alepo.product.ase.model.Plan"));
                populateObjectData(entityName, objectByColumnFilter);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "SubscriberDetail";
        try
        {
            if (entities.contains(entityName))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("userIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("subscriberIndex"))),
                        Class.forName("com.alepo.product.ase.model.SubscriberDetail"));
                populateObjectData(entityName, objectByColumnFilter);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "ServicesTransactions";
        try
        {
            if (entities.contains(entityName) && getResultMap().containsKey("ServiceTransactionIndex"))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("serviceTransactionIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("ServiceTransactionIndex"))),
                        Class.forName("com.alepo.product.ase.model.ServicesTransactions"));
                populateObjectData(entityName, objectByColumnFilter);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "Services";
        try
        {
            if (entities.contains(entityName) && (getResultMap().containsKey("ServiceIndex")))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("serviceIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("ServiceIndex"))),
                        Class.forName("com.alepo.product.ase.model.Services"));
                populateObjectData(entityName, objectByColumnFilter);
            }
            else if (entities.contains(entityName) && (getResultMap().containsKey("ServicesTransactions.ServiceIndex")))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("serviceIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("ServicesTransactions.ServiceIndex"))),
                        Class.forName("com.alepo.product.ase.model.Services"));
                populateObjectData(entityName, objectByColumnFilter);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "TroubleTickets";
        try
        {
            if (entities.contains(entityName.toUpperCase()) && getResultMap().containsKey("TroubleTicketIndex"))
            {
                Object objectByColumnFilter = DynamicQueryHelper.getObjectByColumnFilter("troubleTicketIndex",
                        GetterUtil.getLong(String.valueOf(getResultMap().get("TroubleTicketIndex"))),
                        Class.forName("com.alepo.product.ase.model.TroubleTickets"));
                populateObjectData(entityName, objectByColumnFilter);
                if (getResultMap().containsKey(entityName + ".PRIORITY"))
                {
                    String priorityVal = getResultMap().get(entityName + ".PRIORITY") + "";
                    if (StringUtils.isEmpty(priorityVal) && "0".equals(priorityVal))
                    {
                        getResultMap().put(entityName + ".PRIORITY", priorityVal);
                    }
                    else
                    {
                        String value = ConfUtil.getInstance().getKeyValue("TTpriority", priorityVal, "");
                        getResultMap().put(entityName + ".PRIORITY", value);
                    }
                }
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "SystemUser";
        try
        {
            if (entities.contains(entityName) && getResultMap().containsKey("SystemUserIndex"))
            {
                Object userObj = UserLocalServiceUtil.getUser(GetterUtil.getLong(String.valueOf(getResultMap().get("SystemUserIndex"))));
                populateObjectData(entityName, userObj);
                // TODO: Compilation Fix
                // Object extendedUserObj = SystemUserExtendedLocalServiceUtil
                // .getSystemUserExtended(GetterUtil.getLong(String.valueOf(getResultMap().get("SystemUserIndex"))));
                // populateObjectData(entityName, extendedUserObj);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
        entityName = "Agent";
        try
        {
            if (entities.contains(entityName) && getResultMap().containsKey("AgentIndex"))
            {
                Object userObj = UserLocalServiceUtil.getUser(GetterUtil.getLong(String.valueOf(getResultMap().get("AgentIndex"))));
                populateObjectData(entityName, userObj);
                // TODO: Compilation Fix
                // Object extendedUserObj = SystemUserExtendedLocalServiceUtil
                // .getSystemUserExtended(GetterUtil.getLong(getResultMap().get("AgentIndex")
                // +
                // ""));
                // populateObjectData(entityName, extendedUserObj);
            }
        }
        catch (Exception ex)
        {
            logger.debug("Failed to retrieve [" + entityName + "] data [" + ex.getMessage() + "]");
        }
    }


    /**
     * Populates the object data.
     * 
     * @param entityName the entity name
     * @param objectByColumnFilter the object by column filter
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
     * Returns the event variable.
     * 
     * @param variableName the variable name
     * @return the variable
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
     * Extracts the variable.
     * 
     * @param contents the contents
     * @return the list
     */
    protected List<String> extractVariables(String contents)
    {
        List<String> variables = new ArrayList<String>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = pattern.matcher(contents); m.find(); variables.add(m.group(1)));
        return variables;
    }


    /**
     * Executes the event.
     * 
     * @param script the contents
     * @return the object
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
     * Sets the result map.
     * 
     * @param resultMap the result map
     */
    public void setResultMap(Map<String, Object> resultMap)
    {
        this.resultMap = resultMap;
    }


    /**
     * Returns the result map.
     * 
     * @return the result map
     */
    public Map<String, Object> getResultMap()
    {
        return resultMap;
    }


    /**
     * Parses the variable.
     * 
     * @param contents the contents
     * @return the string
     */
    protected String parseVariable(String contents)
    {
        String returnContent = "";
        List<String> variables = new ArrayList<String>();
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
     * Sets the data item map.
     * 
     * @param dataItemsMap the data items map
     */
    public void setDataItemsMap(Map<String, Object> dataItemsMap)
    {
        this.dataItemsMap = dataItemsMap;
    }


    /**
     * Returns the data item map.
     * 
     * @return the data items map
     */
    public Map<String, Object> getDataItemsMap()
    {
        return dataItemsMap;
    }
}