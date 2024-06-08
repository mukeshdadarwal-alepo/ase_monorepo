package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import java.util.Iterator;

import org.osgi.service.component.annotations.Component;


/**
 * The MapContextKeyProcessor class, extends the RequestProcessorAbstract to provide
 * functionality for processing requests by mapping context keys to destination keys. This
 * class is responsible for translating keys as per the configuration provided to it, and
 * ensuring that the requests are processed in accordance with the mapped keys. It serves
 * as a critical component in systems where context key translation is necessary for
 * interoperability between different services or applications.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class MapContextKeyProcessor extends RequestProcessorAbstract
{

    JSONObject jsonObject = null;


    /**
     * Constructor for MapContextKeyProcessor, initializes the processor with the given
     * configuration parameter. The configuration parameter typically contains settings
     * and rules required for context key mapping. The constructor ensures that the
     * processor is ready to handle requests with the provided configuration.
     *
     * @param configurationParam The configuration parameter string used to set up the key
     *            processor.
     * @throws AlepoCustomException if there is an issue with the configuration
     *             parameter. @AIGeneratedComment.
     */
    public MapContextKeyProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        getJSONobjectListToConvertKeys();
    }


    /**
     * The method getJSONobjectListToConvertKeys, retrieves a list of JSON objects that
     * represent the key conversion rules. These rules are used to convert context keys to
     * their respective destination keys. The method ensures that all necessary conversion
     * rules are available for the key mapping process.
     *
     * @throws AlepoCustomException if the JSON object list cannot be retrieved or
     *             parsed. @AIGeneratedComment.
     */
    private void getJSONobjectListToConvertKeys() throws AlepoCustomException
    {
        try
        {
            jsonObject = JSONFactoryUtil.createJSONObject(getConfigurationParamName());
        }
        catch (JSONException e)
        {
            throw new AlepoCustomException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage(), e);
        }
    }


    /**
     * The method processRequest, processes a delegate request using the context provided.
     * It handles the business logic required to process the request and prepare a
     * response. This may involve operations such as context key mapping, validation, and
     * interaction with other system components.
     *
     * @param ctx The DelegateContext containing the request data and context.
     * @return DelegateResponse representing the outcome of the request
     *         processing. @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            mapContextKeyToDestKey(ctx);
            response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            response.setStatus(ae);
        }
        return response;
    }


    /**
     * The method mapContextKeyToDestKey, maps keys from the context to destination keys
     * as specified in the system configuration. This process involves translating context
     * keys to a set of destination keys that can be understood by downstream systems or
     * services.
     *
     * @param ctx The DelegateContext containing the keys to be mapped.
     * @throws AlepoCustomException if any error occurs during the key mapping
     *             process. @AIGeneratedComment.
     */
    private void mapContextKeyToDestKey(DelegateContext ctx) throws AlepoCustomException
    {
        logger_.trace("Operation command : " + ctx.getOperationCode());
        try
        {
            Iterator<String> keys = jsonObject.keys();
            while (keys.hasNext())
            {
                String sourceKey = keys.next();
                String destinationKey = jsonObject.getString(sourceKey);
                logger_.info("Source Key:" + sourceKey + "Destination Key:" + destinationKey);
                Object objectValue = ctx.getValue(sourceKey);
                logger_.debug("objectValue : " + objectValue);
                ctx.setValue(destinationKey, objectValue);
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN, e, e.getMessage());
        }
    }
}
