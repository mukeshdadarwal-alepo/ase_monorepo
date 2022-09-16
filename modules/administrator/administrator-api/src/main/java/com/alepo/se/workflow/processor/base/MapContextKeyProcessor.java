/*
 * Alepo Copyright
 */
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
 * The class ConvertContextKeyProcessor converts the source column value to destination
 * column value for a particular entity. For e.g. If InventoryTypeName value is set in the
 * context it will give the corresponding value of the primary key of inventory type
 * entity. This processor can be used for import operation where system user is not aware
 * about the primary key.
 */
@Component(service = RequestProcessorAbstract.class)
public class MapContextKeyProcessor extends RequestProcessorAbstract
{

    /** The configuration param. */
    JSONObject jsonObject = null;


    /**
     * Instantiates a new generic entity processor.
     * 
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public MapContextKeyProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        getJSONobjectListToConvertKeys();
    }


    /**
     * Returns the JSON object list to convert keys.
     *
     * @return the JSO nobject list to convert keys
     * @throws AlepoCustomException the alepo custom exception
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


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo .delegate.handler.DelegateContext)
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
     * Converts the context key for entity.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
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
