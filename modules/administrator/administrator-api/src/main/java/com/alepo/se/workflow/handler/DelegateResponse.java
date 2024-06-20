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
import com.rits.cloning.Cloner;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;


/**
 * The DelegateResponse class implements the DelegateResponseIntf interface and serves as
 * a data transfer object for responses from various delegated tasks or operations.
 *
 * This class encapsulates the result data and status information from an operation that
 * has been delegated to a separate process or service. It is used to standardize the
 * communication between different parts of the system that may operate asynchronously or
 * require a uniform response structure.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DelegateResponse implements DelegateResponseIntf
{

    /**
     * A set of status codes that are considered to represent successful operation
     * outcomes. These codes are used to quickly determine if an operation has completed
     * successfully without the need to evaluate additional conditions.
     *
     * @AIGeneratedComment.
     */
    // The same set is member is of RestResponse
    private Set<Long> successStatusCodes = new HashSet<Long>(Arrays.asList(0L, 200L, 1016001L, 1018001L));
    /**
     * A thread-safe map that stores key-value pairs with case-insensitive keys. This is
     * used to hold parameters that may be accessed by multiple threads concurrently
     * without the risk of race conditions.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> keyparamMap = new ConcurrentSkipListMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
    private long statusCode = 999999999;
    private String statusMessage = "";
    private String statusKey = BasicErrorCodes.KEY_UNKNOWN_ERROR;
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
     * Constructor for the DelegateResponse class. Initializes the object and sets up any
     * necessary default values or configurations for the response handling.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse()
    {
    }


    /**
     * Compiles and returns a string representation of the current status information,
     * including status code and message. This is typically used for logging or debugging
     * purposes to provide insights into the operation's progress or outcome.
     *
     * @return A String containing formatted status information.
     *
     * @AIGeneratedComment.
     */
    public String printStatusInfo()
    {
        return "[statusCode=" + statusCode + ", statusMessage=" + statusMessage + "]";
    }


    /**
     * Retrieves the key-value parameter map that contains data relevant to the operation
     * being performed. This map can be used to access various parameters and status
     * information.
     *
     * @return The keyparamMap as a Map of String keys to Object values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }


    /**
     * Assigns a value to a specified key within the keyparamMap. This method is used to
     * update the map with new data or modify existing key-value pairs.
     *
     * @param key The key under which the value should be stored.
     * @param value The value to be associated with the key.
     *
     * @AIGeneratedComment.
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
     * Stores key-value pairs in the keyparamMap. The keyparamMap is used to hold various
     * parameters and data that may be required during the processing of an operation.
     *
     * @param map A Map containing key-value pairs to be stored.
     *
     * @AIGeneratedComment.
     */
    public void putKeyparamMap(Map<String, Object> map)
    {
        keyparamMap.putAll(map);
    }


    /**
     * Obtains the status message that corresponds to the current status code. This
     * message provides additional information about the outcome of an operation and can
     * be used for logging or user notifications.
     *
     * @return The status message as a String.
     *
     * @AIGeneratedComment.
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
     * Retrieves the status code of the current operation. The status code is typically
     * used to determine the outcome of an operation, where specific codes correspond to
     * success or various error conditions.
     *
     * @return The long value representing the status code of the operation.
     *
     * @AIGeneratedComment.
     */
    public Long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status key and the associated message for a given operation. This method
     * allows for dynamic message formatting by accepting variable number of arguments
     * that can be used within the message template.
     *
     * @param operation The name of the operation for which the status is being set.
     * @param statusKey The key that identifies the specific status message.
     * @param args Optional arguments to be included in the status message, used for
     *            message formatting.
     *
     * @AIGeneratedComment.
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


    /**
     * Sets the status key for the DelegateResponse with additional context. This method
     * sets a status key along with variable arguments to provide additional context about
     * the operation's status.
     *
     * @param operation The operation name associated with the status.
     * @param statusKey The key representing the specific status.
     * @param args Variable arguments providing additional context about the status.
     *
     * @AIGeneratedComment.
     */
    public void setStatusKey1(String operation, String statusKey, String... args)
    {
        Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, statusKey, args);
        this.statusCode = status.getStatusCode();
        this.statusMessage = status.getStatusMessage();
        this.statusKey = status.getStatusKey();
    }


    /**
     * Gets the status key of the DelegateResponse. This method returns the key used to
     * identify the status of the DelegateResponse.
     *
     * @return The status key as a String.
     *
     * @AIGeneratedComment.
     */
    public String getStatusKey()
    {
        return statusKey;
    }


    /**
     * Sets the status of the DelegateResponse based on an AlepoException. This method
     * updates the status of the DelegateResponse to reflect the error state indicated by
     * the AlepoException.
     *
     * @param ae The AlepoException that encapsulates the error state.
     *
     * @AIGeneratedComment.
     */
    public void setStatus(AlepoException ae)
    {
        this.statusKey = ae.getErrorKey();
        this.statusCode = ae.getErrorCode();
        this.statusMessage = ae.getErrorMessage();
    }


    /**
     * Sets the status of the DelegateResponse based on an operation and an exception.
     * This method uses the provided operation and AlepoException to determine and set the
     * status of the DelegateResponse.
     *
     * @param operation The operation name that is being reported on.
     * @param ae The AlepoException that was thrown during the operation.
     *
     * @AIGeneratedComment.
     */
    public void setStatus(String operation, AlepoException ae)
    {
        String callerName = (new Exception().getStackTrace()[1].getClassName());
        String operationWithClass = operation + "_" + callerName.substring(callerName.lastIndexOf(".") + 1);
        setStatusKey1(operationWithClass, ae.getErrorKey(), ae.getArgs());
    }


    /**
     * Clones the current DelegateResponse instance. This method is used to create a copy
     * of the current instance. It may not guarantee a deep clone.
     *
     * @return A clone of the current DelegateResponse instance.
     *
     * @AIGeneratedComment.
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
     * Creates a deep copy of the current DelegateResponse instance. This method creates a
     * new instance of DelegateResponse that is a deep copy of the current instance,
     * ensuring no shared references.
     *
     * @return A deep clone of the current DelegateResponse instance.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse deepClone()
    {
        Cloner cloner = new Cloner();
        return cloner.deepClone(this);
    }


    /**
     * Sets the status of the DelegateResponse based on the provided Response object. This
     * method updates the status fields of the DelegateResponse to reflect the status
     * contained within the Response parameter.
     *
     * @param response The Response object from which to extract status information.
     *
     * @AIGeneratedComment.
     */
    public void setStatus(Response response)
    {
        this.statusCode = GetterUtil.getInteger(response.getErrorCode(), 0);
        this.statusMessage = response.getErrorMessage();
        this.statusKey = "";
    }


    /**
     * Factory method to create a new instance of DelegateResponse. This method
     * initializes a new DelegateResponse with default values.
     *
     * @return A new instance of DelegateResponse.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse createResponse()
    {
        return new DelegateResponse();
    }


    /**
     * Retrieves a set of status codes that are considered successful for the operation.
     * This private method defines which status codes indicate that an operation
     * succeeded.
     *
     * @return A Set of Long values representing successful status codes.
     *
     * @AIGeneratedComment.
     */
    private Set<Long> getSuccessStatusCodes()
    {
        return successStatusCodes;
    }


    /**
     * Determines if the operation associated with the response has succeeded. This method
     * checks if the status code of the response is within the success range.
     *
     * @return true if the status code is within the success range, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isSucceeded()
    {
        return this.getSuccessStatusCodes().contains(this.getStatusCode());
    }
}
