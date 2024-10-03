package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * The DefaultValueProcessor class extends the RequestProcessorAbstract to provide default
 * processing capabilities.
 *
 * This class serves as an implementation of a request processor that applies default
 * logic to incoming requests. It may be used when a specific type of processing is not
 * required or when default behavior is sufficient. It inherits common functionalities
 * from the RequestProcessorAbstract and potentially overrides them to achieve its default
 * processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DefaultValueProcessor extends RequestProcessorAbstract
{

    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Constructor for DefaultValueProcessor that initializes with a given configuration
     * parameter. This constructor takes a configuration parameter that is used to set up
     * the processor with necessary settings. It throws an AlepoCustomException if the
     * initialization fails due to invalid or insufficient configuration data.
     * 
     * @param configurationParam The configuration parameter used for initializing the
     *            processor.
     * @throws AlepoCustomException If the initialization fails due to configuration
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public DefaultValueProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }


    /**
     * Initializes the value mapping from a configuration source. This method is
     * responsible for setting up the mappings of values that will be used throughout the
     * processing of requests. It throws an AlepoCustomException if the initialization
     * fails due to issues with the configuration source.
     * 
     * @throws AlepoCustomException If there is a failure in creating the value mapping
     *             due to configuration issues.
     *
     * @AIGeneratedComment.
     */
    private void createValueMapping() throws AlepoCustomException
    {
        try
        {
            JSONObject object = JSONFactoryUtil.createJSONObject(getConfigurationParamName());
            Iterator<String> keysItr = object.keys();
            while (keysItr.hasNext())
            {
                String key = keysItr.next();
                String value = String.valueOf(object.get(key));
                defaultValueMappings.put(key, value);
            }
        }
        catch (JSONException e)
        {
            throw new AlepoCustomException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage(), e);
        }
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. This method
     * acts as a core business logic executor by taking the context of the delegate
     * request, performing necessary actions, and returning the processed response
     * encapsulated in DelegateResponse.
     * 
     * @param delegateCtx The context of the delegate request containing all necessary
     *            information.
     * @return The processed response as a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext delegateCtx)
    {
        for (Map.Entry<String, String> entry : defaultValueMappings.entrySet())
        {
            if (!delegateCtx.containsKey(entry.getKey()))
            {
                delegateCtx.setValue(entry.getKey(), entry.getValue());
            }
        }
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
