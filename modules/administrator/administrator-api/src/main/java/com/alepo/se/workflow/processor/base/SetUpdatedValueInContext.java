package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.AjaxHelper;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;


/**
 * @author hussain.rana
 * @SetUpdatedValueInContext sets a Map in the context of the modified values only if one
 *                           or more values are modified It fetches Object from DB and
 *                           compares it with the values in the context of the entity
 *                           class passed as an arguments
 */
public class SetUpdatedValueInContext extends ConvertContextKeyProcessor
{

    /**
     * Map of getter methods of the entity class
     */
    private Map<String, Method> getterMethods;
    private Class entityClass;


    /**
     * @param configurationParam
     * @throws AlepoCustomException
     */
    public SetUpdatedValueInContext(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
        try
        {
            entityClass = Class.forName(contextVO.getEntityClass());
            getterMethods = AjaxHelper.getGetterMethods(entityClass);
        }
        catch (Exception e)
        {
            logger_.debug(e.getCause());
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
            setUpdatedValuesObjInContext(ctx);
            response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            response.setStatus(ae);
        }
        return response;
    }


    /**
     * @param ctx
     * @throws AlepoCustomException sets a Map in the context of the modified values
     */
    private void setUpdatedValuesObjInContext(DelegateContext ctx) throws AlepoCustomException
    {
        logger_.trace("Operation command : " + ctx.getOperationCode());
        logger_.trace(contextVO.getEntityClass() + " : " + contextVO.getSourceColumn() + " : " + contextVO.getDestinationKey());
        try
        {
            if (ctx.getValue(contextVO.getSourceKey()) == null)
            {
                logger_.trace("Source column value does not exist in the context, SourceColumn : " + contextVO.getSourceColumn());
            }
            else
            {
                Method finderMethod = getterMethods.get(contextVO.getSourceKey().toUpperCase());
                Object finderObjParameter = AjaxHelper.getValueByType(finderMethod.getReturnType(), ctx.getStringValue(contextVO.getSourceKey()));
                logger_.trace("value after conversion:" + finderObjParameter);
                Object dbObject = DynamicQueryHelper.getObjectByColumnFilter(contextVO.getSourceColumn(), finderObjParameter, entityClass);
                logger_.trace("destObject : " + dbObject);
                Map<String, Object> modifiedAttributes = getModifiedAttributes(dbObject, ctx);
                logger_.trace("modifiedAttributes : " + modifiedAttributes);
                if (modifiedAttributes.size() > 0)
                {
                    ctx.setValue(contextVO.getDestinationKey(), modifiedAttributes);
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
     * @param dbObject
     * @param ctx
     * @return modifiedAttributes
     * @throws Exception
     */
    private Map<String, Object> getModifiedAttributes(Object dbObject, DelegateContext ctx) throws Exception
    {
        Map<String, Object> modifiedAttributes = new HashMap<String, Object>();
        for (Entry<String, Object> entry : ctx.getKeyparamMap().entrySet())
        {
            Method m = getterMethods.get(entry.getKey().toUpperCase());
            if (m != null)
            {
                String dbValue = String.valueOf(m.invoke(dbObject, null));
                logger_.trace("dbValue:" + dbValue);
                if (!String.valueOf(entry.getValue()).equals(dbValue))
                {
                    modifiedAttributes.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return modifiedAttributes;
    }
}
