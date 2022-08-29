package com.alepo.se.workflow.handler;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;
import com.rits.cloning.Cloner;

import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class DelegateContext is used to add, read and update the user.
 */
public class DelegateContext
// TODO: Statefull library
// implements StateFullContext
{

    /** The Constant WSRC_SUBSYSTEM. */
    public static final String WSRC_SUBSYSTEM = "wsrc";
    /** The Constant SOURCE_WSRC. */
    public static final String SOURCE_WSRC = "Selfcare";
    /** The Constant SOURCE_ADMIN. */
    public static final String SOURCE_ADMIN = "Customer care";
    /** The Constant PASSWORD_ADMIN. */
    public static final String PASSWORD_ADMIN = "Customer0123ABCabccare";
    /** The Constant SOURCE_IMPORT. */
    public static final String SOURCE_IMPORT = "Bulk Import";
    /** The Constant SOURCE_PREPAY_CARD. */
    public static final String SOURCE_PREPAY_CARD = "Prepay Card";
    /** The Constant SOURCE_DATAPASS. */
    public static final String SOURCE_DATAPASS = "Datapass";
    /** The keyparam map. */
    private Map<String, Object> keyparamMap;
    /** The operation code. */
    private String operationCode;
    /** The user_. */
    private User user_;
    /** The source_. */
    private String source_;
    /** The last logged key param map. */
    private Map<String, Object> lastLoggedKeyParamMap;
    /** The operations event. */
    private OperationsEvent operationsEvent;
    /** The Constant logger. */
    private final static Log logger = LogFactoryUtil.getLog(DelegateContext.class);
    /** The Constant BACKWORD_COMPATIBILITY_KEYMAPPING. */
    private static final Map<String, String> BACKWORD_COMPATIBILITY_KEYMAPPING = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Instantiates a new delegate context.
     */
    public DelegateContext()
    {
        this(SOURCE_ADMIN);
    }


    /**
     * Instantiates a new delegate context.
     * 
     * @param source the source
     */
    public DelegateContext(String source)
    {
        source_ = source;
        keyparamMap = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        // TODO: This is to be resolved for CRM
        // BACKWORD_COMPATIBILITY_KEYMAPPING.put("userIndex", "subscriberIndex");
        // BACKWORD_COMPATIBILITY_KEYMAPPING.put("userId", "subscriberId");
    }


    /*
     * Checks whether the state full context is internal.
     * 
     * @see com.alepo.stateful.context.StateFullContext#isInternal()
     */
    public boolean isInternal()
    {
        if (getSource().equalsIgnoreCase(SOURCE_ADMIN) || getSource().equalsIgnoreCase(SOURCE_PREPAY_CARD)
                || getSource().equalsIgnoreCase(SOURCE_DATAPASS))
        {
            return true;
        }
        return false;
    }


    // TODO: user from request
    /**
     * Sets the user.
     * 
     * @see com.alepo.stateful.context.StateFullContext#setUser(com.liferay.portal.model.
     *      User)
     */
    public void setUser(User user)
    {
        user_ = user;
    }


    /**
     * Returns the user.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getUser()
     */
    public User getUser()
    {
        return user_;
    }


    /*
     * Returns the value.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getValue(java.lang.String)
     */
    public Object getValue(String key)
    {
        String keyLocal = key.trim();
        if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(keyLocal))
        {
            keyLocal = BACKWORD_COMPATIBILITY_KEYMAPPING.get(keyLocal);
        }
        return keyparamMap.get(keyLocal) == null ? keyparamMap.get(key) : keyparamMap.get(keyLocal);
    }


    /**
     * Returns the string value of the key from object. Returns blank string if the value
     * is not present in the context.
     * 
     * @param key the key
     * @return the string value
     */
    public String getStringValue(String key)
    {
        String keyLocal = key.trim();
        if (BACKWORD_COMPATIBILITY_KEYMAPPING.containsKey(keyLocal))
        {
            keyLocal = BACKWORD_COMPATIBILITY_KEYMAPPING.get(keyLocal);
        }
        return keyparamMap.get(keyLocal) == null
                ? GetterUtil.getString(keyparamMap.get(key), StringPool.BLANK)
                : GetterUtil.getString(keyparamMap.get(keyLocal), StringPool.BLANK);
    }


    /*
     * Returns the value.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getValue(java.lang.String,
     * java.lang.String)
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


    /*
     * Checks whether the context contains key.
     * 
     * @see com.alepo.stateful.context.StateFullContext#containsKey(java.lang.String)
     */
    public boolean containsKey(String key)
    {
        return keyparamMap.containsKey(key.trim());
    }


    /*
     * Sets the value.
     * 
     * @see com.alepo.stateful.context.StateFullContext#setValue(java.lang.String,
     * java.lang.Object)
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


    /*
     * Overrides the old object value.
     * 
     * @see com.alepo.stateful.context.StateFullContext#overRideOldObjectValue(java.lang.
     * String , java.lang.Object)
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


    /*
     * Sets the operation code.
     * 
     * @see com.alepo.stateful.context.StateFullContext#setOperationCode(java.lang.
     * String)
     */
    public void setOperationCode(String operationCode)
    {
        this.operationCode = operationCode;
    }


    /*
     * Returns the operation code.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getOperationCode()
     */
    public String getOperationCode()
    {
        return operationCode;
    }


    /*
     * Maps the key parameters.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getKeyparamMap()
     */
    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }


    /*
     * Returns KeyParameterMap which don't have password, confirmPassword,pin.Use this
     * method if you need to log keyParameterMap.
     * 
     * Maps the key parameters.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getKeyparamMap()
     */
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


    /*
     * Sets the source.
     * 
     * @see com.alepo.stateful.context.StateFullContext#setSource(java.lang.String)
     */
    public void setSource(String source)
    {
        this.source_ = source;
    }


    /*
     * Returns the source.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getSource()
     */
    public String getSource()
    {
        return source_;
    }


    /*
     * Returns the date stamp.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getDateStamp()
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


    /*
     * Sets the date stamp.
     * 
     * @see com.alepo.stateful.context.StateFullContext#setDateStamp(java.util.Date)
     */
    public void setDateStamp(Date date)
    {
        keyparamMap.put("process_dateStamp", AjaxHelper.formatDate(date));
    }


    /*
     * Maps the parameter.
     * 
     * @see com.alepo.stateful.context.StateFullContext#getHTTPParameterMap()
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


    /*
     * Puts the http parameter map.
     * 
     * @see com.alepo.stateful.context.StateFullContext#putHTTPParameterMap(java.util.
     * Map)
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
     * Logs the logger.
     * 
     * @param logger_ the logger_
     */
    /**
     * Returns the last logged key parameter map.
     * 
     * @return the last logged key param map
     */
    public Map<String, Object> getLastLoggedKeyParamMap()
    {
        return lastLoggedKeyParamMap;
    }


    /**
     * Sets the last logged key parameter map.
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
     * Sets the last logged key parameter map.
     */
    // TODO:
    /**
     * The class Equals.
     */
    /**
     * Sets the operation event.
     *
     * @param operationsEvent the new operation event
     */
    public void setOperationEvent(OperationsEvent operationsEvent)
    {
        this.operationsEvent = operationsEvent;
    }


    /**
     * Returns the operation event.
     *
     * @return the operation event
     */
    public OperationsEvent getOperationEvent()
    {
        return this.operationsEvent;
    }
}
