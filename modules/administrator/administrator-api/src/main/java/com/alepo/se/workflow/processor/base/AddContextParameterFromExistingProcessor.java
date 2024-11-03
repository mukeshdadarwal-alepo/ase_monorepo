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
 * The AddContextParameterFromExistingProcessor class extends the functionality of
 * RequestProcessorAbstract.
 *
 * This class is designed to add additional parameters to the context of a request by
 * utilizing existing parameters. It is typically used in scenarios where the context of a
 * request needs to be enriched before further processing. The class handles the logic for
 * parameter addition and ensures proper handling of the context data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddContextParameterFromExistingProcessor extends RequestProcessorAbstract
{

    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Constructor for AddContextParameterFromExistingProcessor, initializes the processor
     * with the given configuration parameter. The constructor takes a configuration
     * parameter which is used to set up the processor. It throws an exception if the
     * initialization fails due to invalid configuration.
     * 
     * @param configurationParam The configuration parameter used for initializing the
     *            processor.
     * @throws AlepoCustomException If the initialization of the processor fails due to
     *             invalid configuration parameter.
     *
     * @AIGeneratedComment.
     */
    public AddContextParameterFromExistingProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }


    /**
     * Initializes value mappings based on predefined configurations. This method is used
     * to set up necessary value mappings that are required for the processor to function
     * correctly. It throws an exception if the mapping creation fails due to
     * configuration errors.
     * 
     * @throws AlepoCustomException If there is an error in creating the value mappings
     *             due to invalid configurations.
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
     * Processes the incoming request by applying business logic defined in the
     * DelegateContext. This method is responsible for the core processing of the delegate
     * request, including validation, transformation, and invocation of downstream
     * services or components.
     * 
     * @param delegateCtx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext delegateCtx)
    {
        for (Map.Entry<String, String> entry : defaultValueMappings.entrySet())
        {
            if (!delegateCtx.containsKey(entry.getKey()) && delegateCtx.containsKey(entry.getValue()))
            {
                delegateCtx.setValue(entry.getKey(), delegateCtx.getValue(entry.getValue()));
            }
        }
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
