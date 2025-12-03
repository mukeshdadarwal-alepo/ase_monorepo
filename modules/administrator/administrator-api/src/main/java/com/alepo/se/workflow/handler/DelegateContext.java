package com.alepo.se.workflow.handler;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;
import com.rits.cloning.Cloner;

import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;


/**
 * The DelegateContext class, represents a context object that holds state and user
 * information for a session or request.
 *
 * This class provides methods to manage and retrieve context-specific data such as user
 * details, configuration settings, and other state information. It is designed to be used
 * throughout an application to provide consistent access to context-related data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateContext implements StateFullContext
{

    public static final String WSRC_SUBSYSTEM = "wsrc";
    public static final String SOURCE_WSRC = "Selfcare";
    private Map<String, Object> keyparamMap;
    private String operationCode;
    private User user_;
    private String source_;
    private Long performedBy;
    private Map<String, Object> lastLoggedKeyParamMap;
    private OperationsEvent operationsEvent;
    private final static Log logger = LogFactoryUtil.getLog(DelegateContext.class);
    /**
     * A mapping of keys to support backward compatibility. The TreeMap is initialized
     * with case-insensitive order to ensure that key lookups are not case-sensitive. This
     * is used to map old keys to new ones where the keys have changed over time but
     * backward compatibility must be maintained.
     *
     * @AIGeneratedComment.
     */
    private static final Map<String, String> BACKWORD_COMPATIBILITY_KEYMAPPING = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Constructs a new DelegateContext with default settings. This constructor
     * initializes a new context instance without a specific source or initial values. It
     * is typically used when a new session or request is started.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext()
    {
        this(StringPoolExt.SOURCE_ADMIN);
    }


    /**
     * Constructs a new DelegateContext with a specified source. The source parameter can
     * be used to trace the origin of the context or to provide additional information
     * about the context's creator.
     *
     * @param source A string representing the source or origin of the context.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext(String source)
    {
        source_ = source;
        keyparamMap = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        // backward compatibility functionality is moved in
        // DelegateHandler.processBackwardCompatibility
    }


    /**
     * Checks if the current context is marked as internal. This method is used to
     * determine if the context is for internal use within the system, as opposed to being
     * used in interactions with external clients.
     *
     * @return true if the context is internal, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isInternal()
    {
        return (getSource().equalsIgnoreCase(StringPoolExt.SOURCE_ADMIN) || getSource().equalsIgnoreCase(StringPoolExt.SOURCE_PREPAY_CARD)
                || getSource().equalsIgnoreCase(StringPoolExt.SOURCE_DATAPASS));
    }


    // TODO: user from request
    /**
     * Sets the User object in the context. This method is used to associate a user with
     * the current session or request context.
     *
     * @param user The User object to set in the context.
     *
     * @AIGeneratedComment.
     */
    public void setUser(User user)
    {
        user_ = user;
    }


    /**
     * Retrieves the current User object from the context. This method is typically used
     * to obtain the user information associated with the current session or request.
     *
     * @return The User object representing the user associated with the current context.
     *
     * @AIGeneratedComment.
     */
    public User getUser()
    {
        if (user_ == null)
        {
            LogFactoryUtil.getLog(this.getClass())
                    .fatal("Not sure how User Object is Null." + " This should ideally never occur, " + "just in case returning Default User");
            try
            {
                return UserObjectThreadLocal.getObject().getUser();
            }
            catch (Exception e)
            {
            }
        }
        return user_;
    }


    /**
     * Retrieves the object associated with the specified key in the context. If the key
     * is not found, null is returned. Use this method when it is acceptable to receive a
     * null value for non-existent keys.
     *
     * @param key The key for the value to retrieve.
     * @return The object corresponding to the key, or null if the key does not exist.
     *
     * @AIGeneratedComment.
     */
    public Object getValue(String key)
    {
        String keyLocal = key.trim();
        return keyparamMap.get(keyLocal) == null ? keyparamMap.get(key) : keyparamMap.get(keyLocal);
    }


    /**
     * Retrieves the string representation of the value associated with the specified key
     * in the context. If the key is not found, an empty string is returned, avoiding null
     * values.
     *
     * @param key The key for the value to retrieve.
     * @return The string value of the object corresponding to the key, or an empty string
     *         if the key does not exist.
     *
     * @AIGeneratedComment.
     */
    public String getStringValue(String key)
    {
        String keyLocal = key.trim();
        if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(keyLocal))
        {
            keyLocal = BACKWORD_COMPATIBILITY_KEYMAPPING.get(keyLocal);
        }
        return keyparamMap.get(keyLocal) == null
                ? Objects.toString(keyparamMap.get(key), StringPool.BLANK)
                : Objects.toString(keyparamMap.get(keyLocal), StringPool.BLANK);
    }


    /**
     * Retrieves the object associated with the specified key in the context, or the
     * default value if the key is not found. This method is particularly useful when a
     * default value is to be returned instead of null in case the key does not exist in
     * the context.
     *
     * @param key The key for the value to retrieve.
     * @param defaultValue The default value to return if the key is not present.
     * @return The object corresponding to the key, or the defaultValue if the key does
     *         not exist.
     *
     * @AIGeneratedComment.
     */
    public Object getValue(String key, String defaultValue)
    {
        Object value = getValue(key);
        if (value == null)
        {
            return defaultValue;
        }
        else
        {
            return value;
        }
    }


    /**
     * Checks if the context contains a value associated with the specified key. This
     * method is used to determine if a certain key is present in the context before
     * attempting to retrieve its value.
     *
     * @param key The key to check for presence in the context.
     * @return true if the context contains the key; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean containsKey(String key)
    {
        return keyparamMap.containsKey(key.trim());
    }


    /**
     * Sets a value associated with a specific reference key. This method is used to store
     * a value in the context, which can later be retrieved or used for further
     * processing.
     *
     * @param refKey The reference key for the value to set.
     * @param value The value to associate with the refKey.
     *
     * @AIGeneratedComment.
     */
    public void setValue(String refKey, Object value)
    {
        String key = refKey;
        if (value == null)
        {
            return;
        }
        if (key.equalsIgnoreCase("oldObject") && keyparamMap.containsKey("oldObject"))
        {
            return;
        }
        if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(key.trim()))
        {
            key = BACKWORD_COMPATIBILITY_KEYMAPPING.get(key.trim());
        }
        keyparamMap.put(key.trim(), value);
    }


    /**
     * Overrides the existing value associated with the given reference key. This method
     * is typically used to update the value of an object if it already exists, or add it
     * if it does not exist in the context.
     *
     * @param refKey The reference key for the value to override.
     * @param value The new value to set.
     *
     * @AIGeneratedComment.
     */
    public void overRideOldObjectValue(String refKey, Object value)
    {
        String key = refKey;
        if (value == null)
        {
            return;
        }
        if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(key.trim()))
        {
            key = BACKWORD_COMPATIBILITY_KEYMAPPING.get(key.trim());
        }
        keyparamMap.put(key.trim(), value);
    }


    /**
     * Sets the operation code for this object. This method is used to assign a specific
     * action or command code to the object, which dictates the operation to be performed.
     *
     * @param operationCode The operation code to set for this object.
     *
     * @AIGeneratedComment.
     */
    public void setOperationCode(String operationCode)
    {
        this.operationCode = operationCode;
    }


    /**
     * Retrieves the operation code that represents the specific action or command
     * associated with this object. This method is often used to identify the type of
     * operation that should be performed or has been performed.
     *
     * @return The operation code of this object.
     *
     * @AIGeneratedComment.
     */
    public String getOperationCode()
    {
        return operationCode;
    }


    /**
     * Gets a map containing the key parameters associated with this object. This method
     * is commonly used to retrieve all the parameters for processing or for passing to
     * other layers or components.
     *
     * @return A map of key parameters associated with this object.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }


    /**
     * Retrieves a map of key parameters specifically formatted for logging purposes. This
     * method formats the key parameters in a way that is suitable for log entries, which
     * may be different from their representation in the business logic.
     *
     * @return A map of key parameters formatted for logging.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public Map<String, Object> getKeyparamMapForLog()
    {
        Map<String, Object> keyparamMapforLog = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        for (Entry<String, Object> mapEntry : keyparamMap.entrySet())
        {
            if (!StringUtils.isEmpty(String.valueOf(mapEntry.getValue())) && !mapEntry.getKey().toLowerCase().contains("password")
                    && !mapEntry.getKey().toLowerCase().contains("pin") && !mapEntry.getKey().toLowerCase().contains("confirmPassword"))
            {
                keyparamMapforLog.put(mapEntry.getKey(), mapEntry.getValue());
            }
        }
        return keyparamMapforLog;
    }


    /**
     * Sets the source identifier for this object. This method is used to label the object
     * with an identifier that denotes its origin, which can be used for tracking and
     * filtering purposes.
     *
     * @param source The source identifier to set for this object.
     *
     * @AIGeneratedComment.
     */
    public void setSource(String source)
    {
        this.source_ = source;
    }


    /**
     * Gets the source identifier that indicates where this object originated from. This
     * method is useful for tracing the object back to its origin, especially when
     * multiple sources contribute to the data pool.
     *
     * @return The source identifier of this object.
     *
     * @AIGeneratedComment.
     */
    public String getSource()
    {
        return source_;
    }


    /**
     * Retrieves the timestamp when this object was last updated. This method is typically
     * used for auditing purposes, to track the last modification time of the object.
     *
     * @return The date and time of the last update to this object.
     *
     * @AIGeneratedComment.
     */
    public Date getDateStamp()
    {
        if (keyparamMap.containsKey("process_dateStamp") && !StringUtils.isEmpty(keyparamMap.get("process_dateStamp") + ""))
        {
            try
            {
                return AjaxHelper.convertStringToDate(keyparamMap.get("process_dateStamp") + "");
            }
            catch (Exception e)
            {
            }
        }
        return new Date();
    }


    /**
     * Sets the timestamp for the current context to the specified date. This method
     * records the date and time at which the context was last active or modified, by
     * setting it to the provided Date object.
     *
     * @param date The Date object representing the timestamp to set.
     *
     * @AIGeneratedComment.
     */
    public void setDateStamp(Date date)
    {
        keyparamMap.put("process_dateStamp", AjaxHelper.formatDate(date));
    }


    /**
     * Retrieves the map of HTTP request parameters stored in the current context. This
     * method returns a map containing the HTTP request parameters and their corresponding
     * array of string values that were previously stored in the context.
     *
     * @return The map of stored HTTP request parameters.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String[]> getHTTPParameterMap()
    {
        Map<String, String[]> parameterMap = new TreeMap<String, String[]>(String.CASE_INSENSITIVE_ORDER);
        for (Entry<String, Object> e : getKeyparamMap().entrySet())
        {
            String key = e.getKey();
            if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(key.trim()))
            {
                key = BACKWORD_COMPATIBILITY_KEYMAPPING.get(key.trim());
            }
            parameterMap.put(key, GetterUtil.getString(e.getValue() + "").split(",", -1));
        }
        return parameterMap;
    }


    /**
     * Stores the HTTP request parameters in the current context. This method accepts a
     * map of HTTP request parameters and their corresponding array of string values,
     * storing them within the context for later retrieval or processing.
     *
     * @param parameterMap The map of HTTP request parameters to store.
     *
     * @AIGeneratedComment.
     */
    public void putHTTPParameterMap(Map<String, String[]> parameterMap)
    {
        for (Entry<String, String> entry : BACKWORD_COMPATIBILITY_KEYMAPPING.entrySet())
        {
            if (parameterMap.containsKey(entry.getKey()))
            {
                parameterMap.put(entry.getValue(), parameterMap.get(entry.getKey()));
                parameterMap.remove(entry.getKey());
            }
        }
        getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(parameterMap));
    }


    /**
     * Retrieves the map of key parameters used in the last logging operation. This method
     * returns a map representing the key-value pairs of parameters that were used in the
     * most recent logging operation within the current context.
     *
     * @return A map of the key parameters from the last log, or null if no parameters
     *         were logged.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getLastLoggedKeyParamMap()
    {
        return lastLoggedKeyParamMap;
    }


    /**
     * Resets the map of key parameters used in the last logging operation. This method
     * clears the current key parameter map, typically in preparation for a new logging
     * operation, ensuring that the previous parameters do not interfere.
     *
     * @AIGeneratedComment.
     */
    public void setLastLoggedKeyParamMap()
    {
        try
        {
            Cloner cloner = new Cloner();
            lastLoggedKeyParamMap = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
            for (Entry<String, Object> e : getKeyparamMap().entrySet())
            {
                lastLoggedKeyParamMap.put(e.getKey(), cloner.deepClone(e.getValue()));
            }
        }
        catch (Exception ex)
        {
            logger.error(ex);
        }
    }


    /**
     * Creates a deep copy of the current DelegateContext instance. This method performs a
     * deep cloning process to create a new instance of DelegateContext that is a complete
     * and independent copy of the current context, including all its nested objects and
     * state.
     *
     * @return A new, deep-cloned instance of DelegateContext.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext deepClone()
    {
        Cloner cloner = new Cloner();
        return cloner.deepClone(this);
    }


    // TODO:
    /**
     * Associates an operation event with the current context. This method accepts an
     * OperationsEvent object that represents the event to be associated with the context
     * of the current operation.
     *
     * @param operationsEvent The OperationsEvent to associate with the current context.
     *
     * @AIGeneratedComment.
     */
    public void setOperationEvent(OperationsEvent operationsEvent)
    {
        this.operationsEvent = operationsEvent;
    }


    /**
     * Retrieves the operation event associated with the current context. This method
     * returns an instance of OperationsEvent that represents the specific event that
     * occurred during the operation's execution.
     *
     * @return The OperationsEvent associated with the current context, or null if not
     *         set.
     *
     * @AIGeneratedComment.
     */
    public OperationsEvent getOperationEvent()
    {
        return this.operationsEvent;
    }


    /**
     * Sets the identifier of the user who performed the operation. This method accepts a
     * Long value representing the unique identifier (ID) of the user and associates it
     * with the current context, indicating who performed the action.
     *
     * @param performedBy The user ID to set as the performer of the operation.
     *
     * @AIGeneratedComment.
     */
    public void setPerformedBy(Long performedBy)
    {
        this.performedBy = performedBy;
    }


    /**
     * Retrieves the identifier of the user who performed the operation. This method
     * returns the unique identifier (ID) of the user that executed the action which is
     * associated with the current context.
     *
     * @return The user ID of the user who performed the operation or null if not set.
     *
     * @AIGeneratedComment.
     */
    public Long getPerformedBy()
    {
        return performedBy;
    }
}
