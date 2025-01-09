package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.SensitiveDataMasker;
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
 * The GenericBeanActions class extends RequestProcessorAbstract to provide functionality
 * for performing create, read, update, and delete (CRUD) actions on generic entity beans.
 * It serves as a central component for managing the lifecycle of entities within the
 * system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericBeanActions extends RequestProcessorAbstract
{

    /**
     * Default constructor for GenericBeanActions. It initializes a new instance capable
     * of performing actions on generic beans. The constructor may throw an Exception if
     * the initialization encounters problems.
     *
     * @throws Exception if there is an issue during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GenericBeanActions() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a new GenericBeanActions instance for a specific entity class name. This
     * constructor allows initialization with the name of the entity class that this
     * instance will act upon. It may throw an Exception if initialization fails.
     *
     * @param entityClassName The name of the entity class this instance is associated
     *            with.
     * @throws Exception if there is an issue during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GenericBeanActions(String entityClassName) throws Exception
    {
        super(entityClassName, false);
    }


    /**
     * The method processRequest serves as a general entry point for processing various
     * types of requests within the system. It uses the provided DelegateContext to
     * interact with system resources and perform the necessary request processing.
     *
     * @param ctx The DelegateContext containing environmental data and services for
     *            request processing.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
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
     * The method processCreate is responsible for handling the creation of a new entity.
     * It uses the DelegateContext for accessing required services and data, and it
     * requires the class type of the entity being created. The method may throw an
     * Exception if any issues arise during the creation process.
     *
     * @param ctx The context associated with the delegate, providing access to necessary
     *            resources.
     * @param entity The class type of the entity to be created.
     * @return A DelegateResponse encapsulating the result of the creation operation.
     * @throws Exception if there are any issues executing the create operation.
     *
     * @AIGeneratedComment.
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
        logger_.debug("Adding New Entry: " + SensitiveDataMasker.maskSensitiveData(entityImplObj) + " in " + entityImplObj.getClass().getSimpleName());
        method.invoke(null, entityImplObj);
        ctx.setValue(entity.getName(), entityImplObj);
        response.setValue(String.valueOf((ctx.getValue(StringPoolExt.ENTITY))), entityImplObj);
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * The method processUpdate manages the update request for an entity. It leverages the
     * DelegateContext to obtain required resources and expects the class type of the
     * entity to update. Any issues during the update process may result in an Exception.
     *
     * @param ctx The delegate's context with necessary data and services for the
     *            operation.
     * @param entity The class type of the entity to update.
     * @return A DelegateResponse with the outcome of the update process.
     * @throws Exception if an error occurs during the update process.
     *
     * @AIGeneratedComment.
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
            logger_.debug("Actual Impl : " + SensitiveDataMasker.maskSensitiveData(actualImplObj));
            UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            Method updateMethod = entityUtilClass.getMethod(StringPoolExt.UPDATE + entity.getSimpleName(), entity);
            logger_.debug("Updating " + SensitiveDataMasker.maskSensitiveData(actualImplObj));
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
     * The method processDelete handles the request to delete an entity in the system. It
     * uses the provided DelegateContext to access necessary data and services, and
     * expects the entity's class type to be specified. If the operation encounters
     * issues, it may throw an Exception.
     *
     * @param ctx The context of the delegate containing environmental data and services.
     * @param entity The class type of the entity to be deleted.
     * @return A DelegateResponse object containing the result of the delete operation.
     * @throws Exception if there is a problem executing the delete operation.
     *
     * @AIGeneratedComment.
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
            logger_.debug("Actual Impl : " + SensitiveDataMasker.maskSensitiveData(actualImplObj));
            UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            Method deleteMethod = entityUtilClass.getMethod(StringPoolExt.DELETE + entity.getSimpleName(), entity);
            logger_.debug("Deleting " + SensitiveDataMasker.maskSensitiveData(actualImplObj));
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
