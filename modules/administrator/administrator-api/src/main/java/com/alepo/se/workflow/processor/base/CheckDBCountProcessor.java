/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The class CheckDBCountProcessor processes the query on DB count check and validates the
 * response.
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckDBCountProcessor extends RequestProcessorAbstract
{

    /** The Constant QUERY. */
    private static final String QUERY = "query";
    /** The Constant FAILURE_COUNT. */
    private static final String FAILURE_COUNT = "failure.count";
    /** The Constant CONTEXT_KEYS. */
    private static final String CONTEXT_KEYS = "contextKeys";


    /**
     * Instantiates a new DB check count processor.
     *
     * @param config the config
     * @throws AlepoCustomException the alepo custom exception
     */
    public CheckDBCountProcessor(String config) throws AlepoCustomException
    {
        super(config, false);
    }


    /**
     * Processes the query.
     * 
     * @param contextMap the context map
     * @return the delegate response
     */
    public DelegateResponse processQuery(Map<String, Object> contextMap)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String config = getConfigurationParamName();
            Map<String, String> map = new HashMap<String, String>();
            logger_.info("config: " + config);
            if (StringUtils.isEmpty(config))
            {
                throw new AlepoCustomException(AdminErrorCodes.KEY_GIVEN_CONFIG_DOESNOT_EXIST);
            }
            String queryKey = "";
            int failureCount = 1;
            String[] arr = config.split(";");
            for (String str : arr)
            {
                String[] keyValues = str.split("=");
                if (keyValues[0].equals(QUERY))
                {
                    queryKey = keyValues[1];
                }
                else if (keyValues[0].equals(FAILURE_COUNT))
                {
                    failureCount = Integer.parseInt(keyValues[1]);
                }
                else if (keyValues[0].equals(CONTEXT_KEYS))
                {
                    map = getContextMap(keyValues[1], contextMap);
                }
            }
            validateWithQuery(map, failureCount, queryKey);
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            delegateResponse.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return delegateResponse;
    }


    /**
     * Validates the query.
     *
     * @param map the map
     * @param failureCount the failure count
     * @param queryKey the query key
     * @throws AlepoCustomException the alepo custom exception
     * @throws SystemException the system exception
     */
    private void validateWithQuery(Map<String, String> map, int failureCount, String queryKey) throws AlepoCustomException, SystemException
    {
        String query = ConfUtil.getInstance().getKeyValue("validationQueries", queryKey, StringPool.BLANK);
        if (!StringUtils.isEmpty(query))
        {
            for (Entry<String, String> entry : map.entrySet())
            {
                query = query.replace("[" + entry.getKey() + "]", entry.getValue());
            }
            List<Object> list = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 1);
            logger_.debug("Query for processing:" + query + ", size :" + list.size());
            if (list.size() == failureCount)
            {
                throw new AlepoCustomException(operation, AdminErrorCodes.KEY_COUNT_VIOLATED_ERROR, failureCount + "", list.size() + "");
            }
        }
    }


    /**
     * Returns the context map.
     *
     * @param replaceValues the replace values
     * @param contextMap the context map
     * @return the context map
     * @throws AlepoCustomException the alepo custom exception
     */
    private Map<String, String> getContextMap(String replaceValues, Map<String, Object> contextMap) throws AlepoCustomException
    {
        Map<String, String> map = new HashMap<String, String>();
        if (StringUtils.isEmpty(replaceValues))
        {
            throw new AlepoCustomException(AdminErrorCodes.KEY_CONTEXT_KEY_DOESNOT_EXIST);
        }
        else
        {
            String[] keys = replaceValues.split(",");
            for (String key : keys)
            {
                String value = String.valueOf(contextMap.get(key));
                map.put(key, value);
            }
        }
        return map;
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processQuery(ctx.getKeyparamMap());
    }
}
