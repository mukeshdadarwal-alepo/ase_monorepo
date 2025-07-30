package com.alepo.crm.provisioning.client;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;

import com.alepo.websevice.generic.KeyParam;
import com.alepo.websevice.generic.KeyParamArray;
import com.alepo.websevice.generic.Response;


/**
 * Represents a response for a SOAP service call.
 *
 * This class encapsulates the details of a SOAP response, including status messages and
 * key-value pairs of parameters related to the response. It provides methods to set and
 * retrieve these details in a thread-safe manner.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SoapResponse
{

    /**
     * A thread-safe map for storing key-value pairs of parameters. This map is used to
     * hold various parameters that can be associated with a SOAP response. Being a
     * ConcurrentHashMap, it ensures thread safety when accessed by multiple threads.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> keyparamMap = new ConcurrentHashMap<String, Object>();


    /**
     * Sets the status message of the SOAP response. This method updates the status
     * message field with the provided message, which can be used for logging or providing
     * feedback to the client.
     *
     * @param statusMessage The message that represents the status of the SOAP response.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Sets the status code for the SOAP response. This method allows the status code to
     * be updated to reflect the outcome of processing the SOAP request, which is
     * essential for communicating the result to the client.
     *
     * @param statusCode The status code to be set for the SOAP response.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(long statusCode)
    {
        this.statusCode = statusCode;
    }

    private String statusMessage;
    private long statusCode;


    /**
     * Constructs a new SoapResponse object with the specified status code and message.
     * This constructor allows for the creation of a SoapResponse with predefined values,
     * which can be useful for simulating responses or for initializing responses with
     * default values.
     *
     * @param code The status code to be set for the SoapResponse.
     * @param msg The status message to be associated with the SoapResponse.
     *
     * @AIGeneratedComment.
     */
    public SoapResponse(long code, String msg)
    {
        statusCode = code;
        statusMessage = msg;
    }


    /**
     * Constructs a new SoapResponse object based on an existing Response object. This
     * constructor is used to convert a generic response into a more specific
     * SoapResponse, which provides additional methods for processing SOAP-specific data.
     *
     * @param response The Response object to be converted into a SoapResponse.
     *
     * @AIGeneratedComment.
     */
    public SoapResponse(Response response)
    {
        statusCode = Integer.parseInt(response.getErrorCode().trim());
        statusMessage = response.getErrorMessage();
        KeyParam[] keyparams = response.getKeyParam();
        if (keyparams != null)
        {
            for (int i = 0; i < keyparams.length; i++)
            {
                keyparamMap.put(keyparams[i].getKey(), keyparams[i].getValue());
            }
        }
        KeyParamArray[] keyparamsArray = response.getKeyParamArray();
        if (keyparamsArray != null)
        {
            Map rowMaps[] = new Map[keyparamsArray.length];
            int i = 0;
            for (KeyParamArray keyParamArray : keyparamsArray)
            {
                Map<String, String> temp = new TreeMap<String, String>();
                KeyParam[] columns = keyParamArray.getKeyParam();
                for (KeyParam column : columns)
                {
                    temp.put(column.getKey(), column.getValue());
                }
                rowMaps[i] = temp;
                i++;
            }
            keyparamMap.put("rowMap", rowMaps);
        }
    }


    /**
     * Retrieves the value associated with a given key from the SOAP response. This method
     * is commonly used to access specific data returned in the response.
     *
     * @param key The key for which the value is to be retrieved.
     * @return The value corresponding to the provided key, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public String getValue(String key)
    {
        if (keyparamMap.get(key) != null)
        {
            return String.valueOf(keyparamMap.get(key));
        }
        return null;
    }


    /**
     * Retrieves an array of maps, each containing a set of list values from the SOAP
     * response. This is useful for responses that contain multiple sets of data, such as
     * multiple records from a database query.
     *
     * @return An array of Maps, each representing a set of list values.
     *
     * @AIGeneratedComment.
     */
    public Map[] getListValues()
    {
        return (Map[]) keyparamMap.get("rowMap");
    }


    /**
     * Obtains the status message from the SOAP response. This message provides additional
     * information about the response, such as details of any errors that may have
     * occurred.
     *
     * @return The status message of the SOAP response.
     *
     * @AIGeneratedComment.
     */
    public String getStatusMessage()
    {
        return StringUtils.isBlank(statusMessage) ? "" : statusMessage.trim();
    }


    /**
     * Retrieves the status code from the SOAP response. The status code is indicative of
     * the result of the SOAP request, with different codes representing different
     * outcomes (e.g., success, error).
     *
     * @return The status code of the SOAP response.
     *
     * @AIGeneratedComment.
     */
    public long getStatusCode()
    {
        return statusCode;
    }


    /**
     * Adds a response parameter to the SOAP response. This method allows for the
     * insertion of additional data into the response, which may be required for further
     * processing or logging purposes.
     *
     * @param key The key to associate with the response parameter.
     * @param value The value of the response parameter to be added.
     *
     * @AIGeneratedComment.
     */
    public void addResponseParam(String key, Object value)
    {
        getKeyparamMap().put(key, value);
    }


    /**
     * Fetches the response parameter associated with the given key from the SOAP
     * response. This method is typically used to retrieve specific data from the
     * response, after the SOAP request has been processed.
     *
     * @param key The key whose corresponding response parameter is to be retrieved.
     *
     * @AIGeneratedComment.
     */
    public void getResponseParam(String key)
    {
        getKeyparamMap().get(key);
    }


    /**
     * Retrieves a map containing key-parameter pairs from the SOAP response. This map can
     * be used to extract all the parameters returned by the SOAP service in a structured
     * way, allowing for easy access and manipulation.
     *
     * @return A Map representing the key-parameter pairs of the SOAP response.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getKeyparamMap()
    {
        return keyparamMap;
    }
}
