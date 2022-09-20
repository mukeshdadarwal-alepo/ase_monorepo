/*
 * Alepo Copyright
 */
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
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class SqlTableConfigProcessor processes the Sql table configuration parameter and
 * fetches the response.
 */
@Component(service = RequestProcessorAbstract.class)
public final class SqlTableConfigProcessor extends SqlTableProcessor
{

    /** The request str. */
    private String requestStr;
    /** The max result set_. */
    private String maxResultSet_;
    /** The response str. */
    private String responseStr;
    /** The order_. */
    private String order_;


    /**
     * Instantiates a new Sql table config processor.
     *
     * @param propertyName the property name
     * @throws AlepoCustomException the alepo custom exception
     */
    public SqlTableConfigProcessor(String propertyName) throws AlepoCustomException
    {
        super(propertyName, false);
        setProcessorInstanceValues(propertyName);
    }


    /**
     * Sets the processor's instance value.
     *
     * @param propertyName the new processor instance values
     * @throws AlepoCustomException the alepo custom exception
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


    /*
     * Returns the request map.
     * 
     * @see com.alepo.delegate.processor.list.SqlTableProcessor#getRequestMap()
     */
    @Override
    public Map<String, TableData> getRequestMap() throws AlepoCustomException
    {
        Map<String, TableData> map = new TreeMap<String, TableData>(String.CASE_INSENSITIVE_ORDER);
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


    /*
     * Adds the order.
     * 
     * @see com.alepo.delegate.processor.list.SqlTableProcessor#addOrder(java.lang.
     * String, java.lang.String)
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


    /*
     * Returns the response map.
     * 
     * @see com.alepo.delegate.processor.list.SqlTableProcessor#getResponsetMap()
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


    /*
     * Returns the maximum fetch size.
     * 
     * @see com.alepo.delegate.processor.list.SqlTableProcessor#getMaxFetchSize(java.util
     * .Map)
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