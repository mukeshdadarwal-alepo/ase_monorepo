/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The class ConvertContextKeyProcessor converts the source column value to destination
 * column value for a particular entity. For e.g. If InventoryTypeName value is set in the
 * context it will give the corresponding value of the primary key of inventory type
 * entity. This processor can be used for import operation where system user is not aware
 * about the primary key.
 */
// TODO;Fix runtime init issue
@Component(service = RequestProcessorAbstract.class)
public class ConvertContextKeyProcessor extends RequestProcessorAbstract
{

    /** The configuration param. */
    protected ContextColumnVo contextVO;


    /**
     * Instantiates a new generic entity processor.
     * 
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public ConvertContextKeyProcessor(String configurationParam) throws AlepoCustomException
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
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject(getConfigurationParamName());
            contextVO = ContextColumnVo.createContextVO(jsonObject);
        }
        catch (JSONException e)
        {
            throw new AlepoCustomException(BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage(), e);
        }
        catch (ClassNotFoundException e)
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
            convertContextKeyToAnotherKey(ctx);
            response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            response.setStatus(ae);
        }
        return response;
    }


    /**
     * Converts the context key to another key.
     *
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private void convertContextKeyToAnotherKey(DelegateContext ctx) throws AlepoCustomException
    {
        if (contextVO.getEntityClass().equalsIgnoreCase("SystemConfigurations"))
        {
            convertContextKeyForConfiguration(ctx);
        }
        else
        {
            convertContextKeyForEntity(ctx);
        }
    }


    /**
     * Converts the context key for configuration.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    private void convertContextKeyForConfiguration(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (StringUtils.isNotBlank((String) ctx.getValue(contextVO.getSourceColumn())))
            {
                Object destColumnValue = null;
                Iterator<Entry<String, String>> iterator = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", contextVO.getConfigGroup())
                        .entrySet().iterator();
                while (iterator.hasNext())
                {
                    Entry<String, String> next = iterator.next();
                    String sourceColumnValue = GetterUtil.getString(ctx.getValue(contextVO.getSourceColumn()).toString(), "");
                    logger_.debug("sourceColumnValue " + sourceColumnValue);
                    if (next.getValue().equalsIgnoreCase(sourceColumnValue))
                    {
                        logger_.debug(" Key : " + next.getKey() + " Value :" + next.getValue());
                        destColumnValue = next.getKey();
                        break;
                    }
                }
                logger_.debug("The configuration key for given column is :" + destColumnValue);
                if (destColumnValue != null)
                {
                    ctx.setValue(contextVO.getDestinationColumn(), destColumnValue);
                }
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN, e, contextVO.getSourceColumn(),
                    (String) ctx.getValue(contextVO.getSourceColumn()), e.getMessage());
        }
    }


    /**
     * Converts the context key for entity.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    private void convertContextKeyForEntity(DelegateContext ctx) throws AlepoCustomException
    {
        logger_.trace("Operation command : " + ctx.getOperationCode());
        logger_.debug(contextVO.getEntityClass() + " : " + contextVO.getSourceColumn() + " : " + contextVO.getDestinationColumn());
        try
        {
            if (ctx.getValue(contextVO.getSourceKey()) == null)
            {
                logger_.warn("Source column value does not exist in the context, SourceColumn : " + contextVO.getSourceColumn());
            }
            else
            {
                Class entityClass = Class.forName(contextVO.getEntityClass());
                Object destObject = DynamicQueryHelper.getObjectByColumnFilter(contextVO.getSourceColumn(), ctx.getValue(contextVO.getSourceKey()),
                        entityClass);
                logger_.debug("destObject : " + destObject);
                Map<String, Method> getterMethods = AjaxHelper.getGetterMethods(entityClass);
                Method method = getterMethods.get(contextVO.getDestinationColumn());
                Object destColumnValue = method.invoke(destObject, null);
                logger_.debug("destColumnValue : " + destColumnValue);
                ctx.setValue(contextVO.getDestinationKey(), destColumnValue);
            }
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN, e, contextVO.getSourceColumn(),
                    (String) ctx.getValue(contextVO.getSourceColumn()), e.getMessage());
        }
    }
}
