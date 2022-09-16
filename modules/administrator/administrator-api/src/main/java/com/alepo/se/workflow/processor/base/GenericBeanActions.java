/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The class GenericBeanActions is used to create, update and delete the generic bean
 * actions.
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericBeanActions extends RequestProcessorAbstract
{

    /**
     * Instantiates a new generic bean action.
     * 
     * @throws Exception the exception
     */
    public GenericBeanActions() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new generic bean action.
     * 
     * @param entityClassName the entity class name
     * @throws Exception the exception
     */
    public GenericBeanActions(String entityClassName) throws Exception
    {
        super(entityClassName, false);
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
        String beanOperation = String.valueOf(ctx.getValue(StringPoolExt.COMMAND));
        DelegateResponse response = getNewResponseObject();
        try
        {
            String entityClassName = "";
            if (ctx.getValue(StringPoolExt.ENTITY) == null || ctx.getValue(StringPoolExt.ENTITY).equals(""))
            {
                logger_.debug("Entity from configuration: " + getConfigurationParamName());
                entityClassName = getConfigurationParamName();
            }
            else
            {
                logger_.debug("Entity from context: " + ctx.getValue(StringPoolExt.ENTITY));
                entityClassName = String.valueOf(ctx.getValue(StringPoolExt.ENTITY));
            }
            Class<?> entityClass = Class.forName(entityClassName);
            if (beanOperation.equalsIgnoreCase(StringPoolExt.ADD))
            {
                response = processCreate(ctx, entityClass);
            }
            else if (beanOperation.equalsIgnoreCase(StringPoolExt.UPDATE))
            {
                response = processUpdate(ctx, entityClass);
            }
            else if (beanOperation.equalsIgnoreCase(StringPoolExt.DELETE))
            {
                response = processDelete(ctx, entityClass);
            }
            else
            {
                response.setStatusKey(operation, BasicErrorCodes.KEY_OPERATION_NOT_SUPPORTED);
            }
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatusKey(operation, ae.getErrorKey(), ae.getErrorMessage());
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    /**
     * Creates the process.
     * 
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws Exception the exception
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws Exception
    {
        DelegateResponse response = new DelegateResponse();
        Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
        if (ctx.containsKey("generatePrimaryKey") && GetterUtil.getBoolean(ctx.getValue("generatePrimaryKey").toString()))
        {
            logger_.debug("generatePrimaryKey is set to true using counterLocalService");
            Map<String, Method> methods = AjaxHelper.getSetterMethods(entity);
            Method pkMethod = methods.get(StringPoolExt.PRIMARYKEY);
            pkMethod.invoke(entityImplObj, CounterLocalServiceUtil.increment(entity.getName()));
        }
        Method method = entityUtilClass.getMethod(StringPoolExt.ADD + entity.getSimpleName(), entity);
        logger_.debug("Adding New Entry: " + entityImplObj + " in " + entityImplObj.getClass().getSimpleName());
        method.invoke(null, entityImplObj);
        ctx.setValue(entity.getName(), entityImplObj);
        response.setValue(String.valueOf((ctx.getValue(StringPoolExt.ENTITY))), entityImplObj);
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Updates the process.
     * 
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws Exception the exception
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entity) throws Exception
    {
        DelegateResponse response = new DelegateResponse();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
        logger_.debug("Entity Object : " + entityImplObj);
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
        try
        {
            Object primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj);
            Method getMethod = entityUtilClass.getMethod(StringPoolExt.GET + entity.getSimpleName(),
                    methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
            Object actualImplObj = getMethod.invoke(null, primaryKey);
            logger_.debug("Actual Impl : " + actualImplObj);
            UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            Method updateMethod = entityUtilClass.getMethod(StringPoolExt.UPDATE + entity.getSimpleName(), entity);
            logger_.debug("Updating " + actualImplObj);
            updateMethod.invoke(null, actualImplObj);
        }
        catch (Exception ex)
        {
            logger_.error(ex);
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        response.setValue(String.valueOf((ctx.getValue(StringPoolExt.ENTITY))), entityImplObj);
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Deletes the process.
     * 
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws Exception the exception
     */
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws Exception
    {
        DelegateResponse response = new DelegateResponse();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
        try
        {
            logger_.debug("Entity Object : " + entityImplObj);
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            Object primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj);
            Method getMethod = entityUtilClass.getMethod(StringPoolExt.GET + entity.getSimpleName(),
                    methods.get(StringPoolExt.PRIMARYKEY).getReturnType());
            Object actualImplObj = getMethod.invoke(null, primaryKey);
            logger_.debug("Actual Impl : " + actualImplObj);
            UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            Method deleteMethod = entityUtilClass.getMethod(StringPoolExt.DELETE + entity.getSimpleName(), entity);
            logger_.debug("Deleting " + actualImplObj);
            deleteMethod.invoke(null, actualImplObj);
        }
        catch (Exception ex)
        {
            logger_.error(ex);
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        response.setValue(String.valueOf((ctx.getValue(StringPoolExt.ENTITY))), entityImplObj);
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
