/*
 * Alepo Copyright
 */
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
 * The class DefaultValueProcessor processes the default value request for an operation.
 */
@Component(service = RequestProcessorAbstract.class)
public class AddContextParameterFromExistingProcessor extends RequestProcessorAbstract
{

    /** The default value mappings. */
    Map<String, String> defaultValueMappings = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public AddContextParameterFromExistingProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        createValueMapping();
    }


    /**
     * Creates the value mapping.
     *
     * @throws AlepoCustomException the alepo custom exception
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


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo.delegate.handler.DelegateContext)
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
