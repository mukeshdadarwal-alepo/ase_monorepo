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
 * The AddUpdateSessionValueProcessor class is responsible for handling requests to add or
 * update session values.
 *
 * This class extends the RequestProcessorAbstract, inheriting its core processing
 * capabilities while implementing the specific logic required to manage session values
 * within the system. It is typically used in scenarios where session data needs to be
 * created or modified in response to certain events or conditions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateSessionValueProcessor extends RequestProcessorAbstract
{

    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Constructor for AddUpdateSessionValueProcessor. Initializes the processor with the
     * given configuration parameter, which is used to set up the processor according to
     * system configurations.
     *
     * @param configurationParam The configuration parameter that dictates certain
     *            behaviors of the processor.
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public AddUpdateSessionValueProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }


    /**
     * Initializes the value mappings required for session updates. This method is
     * responsible for setting up the value mappings that will be used by other methods to
     * map session values to their corresponding database fields.
     *
     * @throws AlepoCustomException If an error occurs during the mapping creation
     *             process.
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
     * Processes the incoming request and generates a response based on the delegate
     * context provided. This method serves as the core business logic handler for
     * updating or adding session values.
     *
     * @param delegateCtx The context of the delegate containing necessary information to
     *            process the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext delegateCtx)
    {
        for (Map.Entry<String, String> entry : defaultValueMappings.entrySet())
        {
            delegateCtx.setValue(entry.getKey(), entry.getValue());
        }
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}