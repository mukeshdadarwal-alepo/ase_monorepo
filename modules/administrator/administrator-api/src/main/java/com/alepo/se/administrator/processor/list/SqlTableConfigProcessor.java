package com.alepo.se.administrator.processor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The SqlTableConfigProcessor class extends the functionality of SqlTableProcessor to
 * handle specific configuration-related processing.
 *
 * This class provides methods to manage and process configuration data for SQL tables. It
 * includes functionality to set instance values, retrieve request maps, add orders, and
 * manage response mappings, all with respect to the SQL table configurations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public final class SqlTableConfigProcessor extends SqlTableProcessor
{

    private String requestStr;
    private String maxResultSet_;
    private String responseStr;
    private String order_;


    /**
     * Constructs a new SqlTableConfigProcessor instance using the provided property name
     * to initialize configuration. The constructor may throw an AlepoCustomException if
     * there is an issue with the provided property name or during the initialization
     * process.
     *
     * @param propertyName The name of the property to initialize the processor with.
     * @throws AlepoCustomException If the initialization fails due to an invalid property
     *             name or other issues.
     *
     * @AIGeneratedComment.
     */
    public SqlTableConfigProcessor(String propertyName) throws AlepoCustomException
    {
        super(propertyName, false);
        setProcessorInstanceValues(propertyName);
    }


    /**
     * Sets the processor instance values based on the provided property name. The method
     * updates internal configuration based on the property value retrieved from a
     * configuration source. It may throw an AlepoCustomException if the property name is
     * invalid or if there is an error setting the instance values.
     *
     * @param propertyName The name of the property to retrieve the configuration value
     *            for.
     * @throws AlepoCustomException If the property name is invalid or an error occurs
     *             during the setting of instance values.
     *
     * @AIGeneratedComment.
     */
    private void setProcessorInstanceValues(String propertyName) throws AlepoCustomException
    {
        try
        {
            JSONObject obj = JSONFactoryUtil.createJSONObject(propertyName);
            requestStr = obj.getString("request");
            responseStr = obj.getString("response");
            setQueryId(obj.getString("query"));
            maxResultSet_ = obj.getString("maxresultset");
            order_ = GetterUtil.getString(obj.getString("orderby"), "asc");
            _withoutWhereAllowed = obj.getBoolean("withoutWhereClause");
            _requestMap = getRequestMap();
            _responseMap = getResponsetMap();
        }
        catch (JSONException ex)
        {
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
    }


    /**
     * Fetches and returns the current request map that contains mappings between request
     * identifiers and their corresponding TableData objects. The method may throw an
     * AlepoCustomException if an error occurs during the retrieval process.
     *
     * @return A map where keys are request identifiers and values are TableData objects
     *         representing the request data.
     * @throws AlepoCustomException If there is an issue retrieving the request map.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Map<String, TableData> getRequestMap() throws AlepoCustomException
    {
        Map<String, TableData> map = new HashMap<String, TableData>();
        if (!_withoutWhereAllowed)
        {
            if (StringUtils.isEmpty(requestStr))
            {
                logger_.error("\"request\" parameter not found in Properties");
                throw new AlepoCustomException(BasicErrorCodes.KEY_CONFIG_PARAM_MISSING, "\"request\" parameter not found in Properties");
            }
        }
        if (StringUtils.isNotEmpty(requestStr))
        {
            for (String entity : requestStr.split(";"))
            {
                String columns[] = entity.split(":");
                if (columns.length != 3)
                {
                    throw new AlepoCustomException(BasicErrorCodes.KEY_CONFIG_PARAM_MISSING,
                            "Invalid Input in pipeline:[" + entity + "], expected: [<requestKey>:<tableColumn>:[ge/le/gt/lt/eq]]");
                }
                map.put(columns[0], TableData.setKeyValue(columns[1].trim(), columns[2].trim()));
            }
        }
        return map;
    }


    /**
     * Adds a new order into the system based on the provided query and order parameters.
     * The method processes the query and integrates the forcedOrder into the system's
     * order management. It returns a confirmation string that includes the result of the
     * operation.
     *
     * @param query The query string that defines the order to be added.
     * @param forcedOrder A string indicating any specific order constraints or
     *            requirements.
     * @return A confirmation string indicating the success or failure of the operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String addOrder(String query, String forcedOrder)
    {
        String order = null;
        if (!StringUtils.isEmpty(forcedOrder))
        {
            logger_.debug("{ order taken from forcedOrder: " + forcedOrder + "}");
            order = forcedOrder;
        }
        else
        {
            order = order_;
        }
        return query.replace("[ORDERBY_CLAUSE]", order);
    }


    /**
     * Constructs and returns a map of response strings based on the current state of the
     * processor. The method may throw an AlepoCustomException if an error occurs while
     * constructing the map.
     *
     * @return A map where keys are response identifiers and values are the corresponding
     *         response strings.
     * @throws AlepoCustomException If there is an issue generating the response map.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Map<String, String> getResponsetMap() throws AlepoCustomException
    {
        Map<String, String> map = new HashMap<String, String>();
        if (StringUtils.isEmpty(responseStr))
        {
            logger_.error("\"response\" parameter not found in Properties");
            throw new AlepoCustomException(BasicErrorCodes.KEY_CONFIG_PARAM_MISSING, "\"response\" parameter not found in Properties");
        }
        for (String entity : responseStr.split(";"))
        {
            String columns[] = entity.split(":");
            if (columns.length != 2)
            {
                throw new AlepoCustomException(BasicErrorCodes.KEY_CONFIG_PARAM_MISSING,
                        "Invalid Input in pipeline:[" + entity + "], expected: [<tableColumn>:<responseKey>]");
            }
            if (!columns[1].contains("[d]") && columns[0].contains("[d]"))
            {
                map.put(columns[0].replace("[COL]", ":"), columns[1].replace("[COL]", ":") + "[d]");
            }
            else
            {
                map.put(columns[0].replace("[COL]", ":"), columns[1].replace("[COL]", ":"));
            }
        }
        return map;
    }


    /**
     * Retrieves the maximum number of records that can be fetched from the database, as
     * specified in the inputMap. The method looks for a specific key within the inputMap
     * that defines the fetch size limit. If the key is not present, a default value is
     * used.
     *
     * @param inputMap A map containing configuration parameters, including the max fetch
     *            size key.
     * @return The maximum fetch size as an integer value.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int getMaxFetchSize(Map<String, String> inputMap)
    {
        int maxFetchSize = 1000;
        try
        {
            if (maxResultSet_ != null && !maxResultSet_.equals(""))
            {
                maxFetchSize = Integer.parseInt(maxResultSet_);
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        if ("first".equalsIgnoreCase(inputMap.get("mode")) || "last".equalsIgnoreCase(inputMap.get("mode")))
        {
            logger_.trace("mode value: first, hence processing accordingly");
            maxFetchSize = 1;
        }
        else if (!StringUtils.isEmpty(inputMap.get("MaxCount")))
        {
            logger_.trace("overriding default MaxCount, Maxcount=" + inputMap.get("MaxCount"));
            try
            {
                maxFetchSize = Integer.parseInt(inputMap.get("MaxCount"));
            }
            catch (Exception e)
            {
                logger_.error(e);
            }
        }
        return maxFetchSize;
    }
}