/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;

import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;

import java.util.Properties;


// TODO: Auto-generated Javadoc
/**
 * The class KeyMappingProcessor is used to map the key process request and return the processed map.
 */
@Component(service = RequestProcessorAbstract.class)
public class KeyMappingProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new key mapping processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public KeyMappingProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, true);
    }


    /**
     * Returns the processed map.
     * 
     * @param requestMap the request map
     * @return the processed map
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
     * Returns the field properties.
     * 
     * @return the field properties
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


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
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
