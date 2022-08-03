/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.handler;

import com.alepo.se.administrator.custom.exception.AlepoException;
import com.alepo.se.administrator.specs.DelegateResponseIntf;
import com.alepo.se.administrator.utils.Status;
import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.pojo.Response;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class DelegateResponse is used to print the delegate response information.
 */
public class DelegateResponse implements DelegateResponseIntf
{

    private Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    /** The keyparam map. */
    private Map<String, Object> keyparamMap = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    /** The status code. */
    private long statusCode = 999999999;
    /** The status message. */
    private String statusMessage = "";
    /** The status key. */
    private String statusKey = BasicErrorCodes.KEY_UNKNOWN_ERROR;
    /** The _locale. */
    private static Locale _locale = null;
    static
    {
        try
        {
            _locale = new Locale(PropsUtil.getArray("locales")[0]);
        }
        catch (Exception e)
        {
            _locale = Locale.ENGLISH;
        }
    }


    /**
     * Instantiates a new delegate response.
     */
    public DelegateResponse()
    {
    }


    /**
     * Prints the status information.
     * 
     * @return the string
     */
    public String printStatusInfo()
    {
        return "[statusCode=" + statusCode + ", statusMessage=" + statusMessage + "]";
    }


    /**
     * Returns the key parameter map.
     * 
     * @return the keyparam map
     */
    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }


    /**
     * Sets the value.
     * 
     * @param key the key
     * @param value the value
     */
    public void setValue(String key, Object value)
    {
        if (value == null)
        {
            return;
        }
        keyparamMap.put(key, value);
    }


    /**
     * Puts the key parameter map.
     * 
     * @param map the map
     */
    public void putKeyparamMap(Map<String, Object> map)
    {
        keyparamMap.putAll(map);
    }


    /**
     * Returns the status message.
     * 
     * @return the status message
     */
    public String getStatusMessage()
    {
        if (StringUtils.isBlank(statusMessage) && StringUtils.isNotBlank(statusKey))
        {
            Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage("", statusKey);
            this.statusMessage = status.getStatusMessage();
        }
        return statusMessage;
    }


    /**
     * Returns the status code.
     * 
     * @return the status code
     */
    public Long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Logs the logger.
     * 
     * @param logger_ the logger_
     */
    public void log(Log logger_)
    {
        StringBuffer buff = new StringBuffer("\n----- Output Parameters for thread : " + Thread.currentThread().getName() + " starts--------");
        buff.append("\nResponse Code=" + this.getStatusCode());
        buff.append("\nResponse Message=" + this.getStatusMessage());
        for (Map.Entry<String, Object> mapEntry : this.getKeyparamMap().entrySet())
        {
            if (!StringUtils.isEmpty(String.valueOf(mapEntry.getValue())) && !mapEntry.getKey().toLowerCase().contains("password")
                    && !mapEntry.getKey().toLowerCase().contains("pin"))
            {
                buff.append("\n" + mapEntry.getKey() + "=" + mapEntry.getValue());
            }
        }
        buff.append("\n------------------ Output Parameters for thread : " + Thread.currentThread().getName() + " ends --------------");
        logger_.debug(buff.toString());
    }


    /**
     * Sets the status key, appending the class name to opertion.
     * 
     * @param operation the operation
     * @param statusKey the status key
     * @param args the args
     */
    public void setStatusKey(String operation, String statusKey, String... args)
    {
        String callerName = (new Exception().getStackTrace()[1].getClassName());
        String operationWithClass = operation + "_" + callerName.substring(callerName.lastIndexOf(".") + 1);
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operationWithClass, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusMessage = status.getStatusMessage();
        this.statusKey = statusKey;
    }


    public void setStatusKey1(String operation, String statusKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusMessage = status.getStatusMessage();
        this.statusKey = status.getStatusKey();
    }


    /**
     * Returns the status key.
     * 
     * @return the status key
     */
    public String getStatusKey()
    {
        return statusKey;
    }


    /**
     * Sets the status.
     * 
     * @param ae the new status
     */
    public void setStatus(AlepoException ae)
    {
        this.statusKey = ae.getErrorKey();
        this.statusCode = ae.getErrorCode();
        this.statusMessage = ae.getErrorMessage();
    }


    /**
     * Sets the status.
     * 
     * @param operation the operation
     * @param ae the new status
     */
    public void setStatus(String operation, AlepoException ae)
    {
        String callerName = (new Exception().getStackTrace()[1].getClassName());
        String operationWithClass = operation + "_" + callerName.substring(callerName.lastIndexOf(".") + 1);
        setStatusKey1(operationWithClass, ae.getErrorKey(), ae.getArgs());
    }


    /**
     * Clones the response.
     * 
     * @return the delegate response
     */
    public DelegateResponse cloneResponse()
    {
        DelegateResponse response = new DelegateResponse();
        response.statusCode = this.statusCode;
        response.statusMessage = this.statusMessage;
        response.statusKey = this.statusKey;
        return response;
    }


    /**
     * Sets the status.
     * 
     * @param response the new status
     */
    public void setStatus(Response response)
    {
        this.statusCode = GetterUtil.getInteger(response.getErrorCode(), 0);
        this.statusMessage = response.getErrorMessage();
        this.statusKey = "";
    }


    public static DelegateResponse createResponse()
    {
        return new DelegateResponse();
    }


    private Set<Long> getSuccessStatusCodes()
    {
        return successStatusCodes;
    }


    public void setSuccessStatusCodes(Set<Long> successStatusCodes)
    {
        this.successStatusCodes = successStatusCodes;
    }


    public boolean isSucceeded()
    {
        return this.getSuccessStatusCodes().contains(this.getStatusCode());
    }
}
