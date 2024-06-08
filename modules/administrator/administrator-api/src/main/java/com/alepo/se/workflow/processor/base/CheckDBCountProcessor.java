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
 * The CheckDBCountProcessor class is responsible for processing database count checks.
 *
 * This class extends the RequestProcessorAbstract and provides functionality to process
 * requests that involve validating counts in the database, typically used to ensure data
 * integrity and consistency before performing operations that depend on certain data
 * thresholds.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckDBCountProcessor extends RequestProcessorAbstract
{

    private static final String QUERY = "query";
    private static final String FAILURE_COUNT = "failure.count";
    private static final String CONTEXT_KEYS = "contextKeys";


    /**
     * Constructor for CheckDBCountProcessor that initializes the processor with the given
     * configuration. This constructor is responsible for setting up the processor with
     * necessary configurations that are required for its operation.
     *
     * @param config A string representing the configuration settings for the processor.
     * @throws AlepoCustomException if there is an error in processing the
     *             configuration. @AIGeneratedComment.
     */
    public CheckDBCountProcessor(String config) throws AlepoCustomException
    {
        super(config, false);
    }


    /**
     * Processes a query based on the provided context map and returns the response. This
     * method is responsible for executing the query defined in the context map and
     * constructing a DelegateResponse object based on the query results.
     *
     * @param contextMap A map containing the context information required to execute the
     *            query.
     * @return A DelegateResponse object representing the results of the query execution.
     * @throws AlepoCustomException if there is an error in executing the
     *             query. @AIGeneratedComment.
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
     * Validates the given map against a specific query identified by the queryKey. The
     * method keeps track of the number of validation failures and throws an exception if
     * the validation fails.
     *
     * @param map The map containing the data to validate.
     * @param failureCount An integer representing the number of times validation has
     *            failed.
     * @param queryKey The key used to identify the specific query for validation.
     * @throws AlepoCustomException if there is an issue with the validation process.
     * @throws SystemException if there is a system-level error during
     *             validation. @AIGeneratedComment.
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
     * Constructs a context map with string values, replacing template placeholders with
     * actual values. This method is used to prepare the context map for query execution
     * by substituting placeholders in queries with their corresponding values in the
     * context map.
     *
     * @param replaceValues A string containing placeholder values to replace in the
     *            context map.
     * @param contextMap The original context map with object values.
     * @return A new context map with string values where placeholders have been replaced.
     * @throws AlepoCustomException if the placeholder replacement
     *             fails. @AIGeneratedComment.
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


    /**
     * Processes the incoming delegate request and returns a response. This method acts as
     * an entry point for processing the delegate context and is responsible for
     * orchestrating the workflow of the request handling.
     *
     * @param ctx The delegate context containing information about the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     * @throws AlepoCustomException if there is an error in processing the
     *             request. @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processQuery(ctx.getKeyparamMap());
    }
}
