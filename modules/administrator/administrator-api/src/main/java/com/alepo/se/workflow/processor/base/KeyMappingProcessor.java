package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;

import java.util.Properties;


/**
 * The KeyMappingProcessor class, extends the RequestProcessorAbstract to provide specific
 * implementations for processing key mapping logic. It is responsible for transforming
 * incoming request data based on defined key mappings and handling any related processing
 * logic. This class may interact with other components and services to fulfill its role.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class KeyMappingProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for KeyMappingProcessor that initializes the processor with the given
     * configuration parameter. The parameter is used to set up the processor according to
     * the specified configuration, which may include setting up field mappings,
     * validation rules, and other necessary setup.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If the initialization fails due to invalid
     *             configuration or other issues.
     *
     * @AIGeneratedComment.
     */
    public KeyMappingProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, true);
    }


    /**
     * Transforms the input request map into a processed map with the necessary
     * modifications applied. This may involve altering key names, converting values, or
     * adding new key-value pairs based on the business logic defined.
     *
     * @param requestMap The original map of request data to be processed.
     * @return A new map with the processed data.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> getProcessedMap(Map<String, Object> requestMap)
    {
        Properties properties = getFieldProperties();
        if (properties != null)
        {
            for (Entry e : properties.entrySet())
            {
                if (requestMap.containsKey(String.valueOf(e.getKey())))
                {
                    requestMap.put(String.valueOf(e.getValue()), requestMap.get(e.getKey()));
                }
            }
        }
        return requestMap;
    }


    /**
     * Retrieves the field properties for the processor. This method is typically used to
     * obtain configuration details such as field mappings or validation rules which are
     * necessary for processing requests.
     *
     * @return Properties object containing field-specific configuration.
     *
     * @AIGeneratedComment.
     */
    private Properties getFieldProperties()
    {
        Properties properties = new Properties();
        try
        {
            String tempProperties = getProperty(getConfigurationParamName());
            logger_.debug("values: " + tempProperties);
            if (tempProperties != null)
            {
                String strArray[] = tempProperties.split(",");
                for (String str : strArray)
                {
                    String[] temp = str.split(":");
                    properties.put(temp[0].trim(), temp[1].trim());
                }
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        return properties;
    }


    /**
     * Processes the incoming delegate request and returns a response. The method utilizes
     * the context provided to determine the necessary actions to be taken and to extract
     * any required information. It may involve operations such as data validation,
     * transformation, and interaction with other services or databases.
     *
     * @param ctx The delegate context containing request data and other relevant
     *            information.
     * @return DelegateResponse containing the result of the request processing.
     * @throws AlepoCustomException if any issue arises during the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        Map<String, Object> processedMap = getProcessedMap(ctx.getKeyparamMap());
        for (Entry<String, Object> e : processedMap.entrySet())
        {
            delegateResponse.setValue(e.getKey(), e.getValue());
        }
        delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        return delegateResponse;
    }
}
