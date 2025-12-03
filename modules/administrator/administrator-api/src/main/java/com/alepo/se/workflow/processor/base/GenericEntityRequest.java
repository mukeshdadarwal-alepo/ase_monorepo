/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.CRUDOperationVO;
import com.alepo.se.workflow.helper.CRUDUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.GenericEntityHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.SystemException;


/**
 * The class GenericEntityRequest extends a request processor abstract class to process,
 * add, update and delete the generic entity data.
 *
 */
@Component(service = RequestProcessorAbstract.class)
public abstract class GenericEntityRequest extends RequestProcessorAbstract
{

    /** The entity class. */
    private Class<?> entityClass;
    /** The generate primary key. */
    private boolean generatePrimaryKey = true;
    /** The finder keys. */
    private String finderKeys = "";
    /** The operation command. */
    private String operationCommand;
    /** The unique check columns. */
    private String uniqueCheckColumns;
    /** The primary check columns. */
    private String primaryCheckColumns;
    /** The crud util. */
    private CRUDUtil crudUtil = new CRUDUtil();


    /**
     * Instantiates a new generic entity request.
     *
     * @throws Exception the exception
     */
    public GenericEntityRequest() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new generic entity request.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public GenericEntityRequest(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        try
        {
            JSONObject obj = JSONFactoryUtil.createJSONObject(configurationParam);
            this.entityClass = GenericEntityHelper.validEntityClass(obj.getString("entityClass"));
            this.generatePrimaryKey = GenericEntityHelper.isPrimaryKeyGenerate(obj.getString("generatePrimaryKey"));
            setFinderKeys(GenericEntityHelper.getAllFindersKey(obj.getString("finderKeys")));
            this.operationCommand = obj.getString("command");
            if (obj.has("uniqueCheckColumns"))
            {
                this.uniqueCheckColumns = obj.getString("uniqueCheckColumns");
            }
            if (obj.has("primaryCheckColumns"))
            {
                this.primaryCheckColumns = obj.getString("primaryCheckColumns");
            }
        }
        catch (ClassNotFoundException classNotFoundException)
        {
            throw new AlepoCustomException(AdminErrorCodes.KEY_ENTITY_NOT_FOUND, classNotFoundException.getMessage(), classNotFoundException);
        }
        catch (JSONException jsonException)
        {
            throw new AlepoCustomException(AdminErrorCodes.KEY_ENTITY_NOT_FOUND, jsonException.getMessage(), jsonException);
        }
    }


    /**
     * Creates the process.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = addEntityData(ctx, entity, isGeneratePrimaryKey());
        return delegateResponse;
    }


    /**
     * Updates the process.
     *
     * @param ctx the ctx
     * @param entityClass_ the entity class_
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass_) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = updateData(ctx, entityClass_);
        return delegateResponse;
    }


    /**
     * Deletes the process.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        deleteData(ctx, entity);
        return delegateResponse;
    }


    /**
     * Processes the unique check.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @throws Exception the exception
     */
    public void processUniqueCheck(DelegateContext ctx, Class<?> entity) throws Exception
    {
        String uniqueCheckColumns = getUniqueCheckColumns(ctx);
        String compositeUniqueCheckColumns = getCompositeUniqueCheckColumns(ctx);
        Object entityImplObject = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
        logger_.debug("uniqueCheckColumns : " + uniqueCheckColumns);
        CRUDOperationVO uniqueCheckRequest = new CRUDOperationVO();
        uniqueCheckRequest.setEntity(getEntityClass());
        uniqueCheckRequest.setOperationCode(ctx.getOperationCode());
        uniqueCheckRequest.setUser(ctx.getUser());
        uniqueCheckRequest.setPrimaryCheckColumns(getPrimaryCheckColumns());
        uniqueCheckRequest.setUniqueCheckColumns(uniqueCheckColumns);
        uniqueCheckRequest.setEntityImplObject(entityImplObject);
        uniqueCheckRequest.setOperationCommand(getOperationCommand());
        uniqueCheckRequest.setCompositeUniqueCheckColumns(compositeUniqueCheckColumns);
        crudUtil.processUniqueCheck(uniqueCheckRequest);
    }


    private String getCompositeUniqueCheckColumns(DelegateContext ctx)
    {
        String compositeUniqueCheckColumns = GetterUtil.getString((String) ctx.getValue("compositeUniqueCheckColumns"), "");
        return compositeUniqueCheckColumns.isEmpty() ? "" : compositeUniqueCheckColumns;
    }


    /**
     * Adds the entity data.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @param generatePrimaryKey the generate primary key
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    protected DelegateResponse addEntityData(DelegateContext ctx, Class<?> entity, boolean generatePrimaryKey) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Object entityImplObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            if (generatePrimaryKey)
            {
                logger_.debug("generatePrimaryKey is set to true using counterLocalService");
                Map<String, Method> methods = null;
                try
                {
                    methods = AjaxHelper.getSetterMethods(entity);
                }
                catch (Exception ex)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_EVENT_PROCESSING_FAILED);
                }
                Method pkMethod = methods.get("primaryKey");
                long primaryKey = CounterLocalServiceUtil.increment(entity.getName());
                ctx.setValue("primaryKey", primaryKey);
                pkMethod.invoke(entityImplObj, primaryKey);
            }
            Method method = entityUtilClass.getMethod("add" + entity.getSimpleName(), entity);
            logger_.debug("Before add new entry : " + entityImplObj);
            entityImplObj = method.invoke(null, entityImplObj);
            ctx.setValue(entity.getName(), entityImplObj);
            ctx.setValue("entity", entityImplObj);
            response.setValue("entity", entityImplObj);
            response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (NumberFormatException numExp)
        {
            logger_.trace(numExp);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, numExp, numExp.getMessage());
        }
        catch (IllegalArgumentException illArg)
        {
            logger_.trace(illArg);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArg, illArg.getMessage());
        }
        catch (IllegalAccessException illAcc)
        {
            logger_.trace(illAcc);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illAcc, illAcc.getMessage());
        }
        catch (SecurityException secur)
        {
            logger_.trace(secur);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, secur, secur.getMessage());
        }
        catch (NoSuchMethodException noMethod)
        {
            logger_.trace(noMethod);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noMethod, noMethod.getMessage());
        }
        catch (ClassNotFoundException noClass)
        {
            logger_.trace(noClass);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noClass, noClass.getMessage());
        }
        catch (AlepoCustomException oException)
        {
            logger_.trace(oException);
            throw new AlepoCustomException(ctx.getOperationCode(), oException.getErrorKey(), oException, oException.getMessage());
        }
        catch (InvocationTargetException invoTarget)
        {
            if (invoTarget.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) invoTarget.getCause();
                throw new AlepoCustomException(ctx.getOperationCode(), rollbackException);
            }
            else if (invoTarget.getCause().getCause() instanceof java.sql.BatchUpdateException)
            {
                if (invoTarget.getCause().getCause().getMessage()
                        .contains(LanguageUtil.get(LocaleUtil.getDefault(), AdminErrorCodes.KEY_DATA_LENGTH_ERROR)))
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATA_TOO_LONG_ERROR,
                            invoTarget.getCause().getCause().getMessage());
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, invoTarget,
                            invoTarget.getCause().getCause().getMessage());
                }
            }
            logger_.trace(invoTarget);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, invoTarget, invoTarget.getMessage());
        }
        catch (SystemException sys)
        {
            logger_.trace(sys);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_EVENT_PROCESSING_FAILED, sys, sys.getMessage());
        }
        catch (Exception e)
        {
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR, e);
        }
        return response;
    }


    /**
     * Sets old or new values for provided entity.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse setHistoryForEntity(DelegateContext ctx, Class<?> entity, boolean isNew, String key) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Object entityImplObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            logger_.debug("Entity Object (Update) : " + entityImplObj);
            Method cloneMethod = entity.getMethod("clone", null);
            Object entityImplObjCloned = cloneMethod.invoke(entityImplObj, null);
            if (isNew)
            {
                ctx.overRideOldObjectValue("oldObject", "");
                ctx.overRideOldObjectValue("newObject", entityImplObjCloned);
            }
            else
            {
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                Object actualImplObj = getActualImplObject(ctx, entity, entityImplObj);
                Object actualImplObjCloned = cloneMethod.invoke(actualImplObj, null);
                if (actualImplObjCloned != null)
                {
                    ctx.overRideOldObjectValue(key, actualImplObjCloned);
                    logger_.debug(key + " : " + actualImplObjCloned);
                    delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS, entity.getSimpleName());
                }
            }
        }
        catch (NumberFormatException numberExp)
        {
            logger_.trace(numberExp);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, numberExp,
                    numberExp.getMessage());
        }
        catch (IllegalArgumentException illArgument)
        {
            logger_.trace(illArgument);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArgument, illArgument.getMessage());
        }
        catch (IllegalAccessException illAccess)
        {
            logger_.trace(illAccess);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illAccess, illAccess.getMessage());
        }
        catch (SecurityException security)
        {
            logger_.trace(security);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, security, security.getMessage());
        }
        catch (ClassNotFoundException noClassFound)
        {
            logger_.trace(noClassFound);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noClassFound, noClassFound.getMessage());
        }
        catch (AlepoCustomException customException)
        {
            logger_.trace(customException);
            if (customException.getErrorKey() != null && customException.getErrorKey().equals(AdminErrorCodes.KEY_OBJECT_NOT_FOUND))
            {
                throw customException;
            }
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, customException, customException.getMessage());
        }
        catch (InvocationTargetException invoTargetExcep)
        {
            if (invoTargetExcep.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) invoTargetExcep.getCause();
                throw new AlepoCustomException(ctx.getOperationCode(), rollbackException);
            }
            else if (invoTargetExcep.getCause().getCause() instanceof ORMException)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, invoTargetExcep,
                        invoTargetExcep.getCause().getCause().getMessage());
            }
            logger_.trace(invoTargetExcep);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, invoTargetExcep,
                    invoTargetExcep.getMessage());
        }
        catch (Exception e)
        {
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR);
        }
        delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS, entity.getSimpleName());
        return delegateResponse;
    }


    /**
     * Updates the data.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    protected DelegateResponse updateData(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Object entityImplObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            logger_.debug("Entity Object (Update) : " + entityImplObj);
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            Object actualImplObj = getActualImplObject(ctx, entity, entityImplObj);
            if (actualImplObj != null)
            {
                logger_.debug("Actual Impl : " + actualImplObj);
                String newKey = GenericEntityHelper.getFieldStartsWithNew(ctx.getKeyparamMap().keySet());
                if (!StringUtils.isEmpty(newKey))
                {
                    UIHelper.copyFieldIntoBean(entityImplObj, newKey.substring(3), ctx.getValue(newKey).toString());
                }
                UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
                Method updateMethod = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
                logger_.debug("Updated this object : " + actualImplObj);
                updateMethod.invoke(null, actualImplObj);
                ctx.setValue(entity.getName(), entityImplObj);
                ctx.setValue("entity", entityImplObj);
                delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_RECORD_UPDATED_SUCCESSFULLY, entity.getSimpleName());
            }
        }
        catch (NumberFormatException numberExp)
        {
            logger_.trace(numberExp);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, numberExp,
                    numberExp.getMessage());
        }
        catch (IllegalArgumentException illArgument)
        {
            logger_.trace(illArgument);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArgument, illArgument.getMessage());
        }
        catch (IllegalAccessException illAccess)
        {
            logger_.trace(illAccess);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illAccess, illAccess.getMessage());
        }
        catch (SecurityException security)
        {
            logger_.trace(security);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, security, security.getMessage());
        }
        catch (NoSuchMethodException noSuchMethod)
        {
            logger_.trace(noSuchMethod);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noSuchMethod, noSuchMethod.getMessage());
        }
        catch (ClassNotFoundException noClassFound)
        {
            logger_.trace(noClassFound);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noClassFound, noClassFound.getMessage());
        }
        catch (AlepoCustomException customException)
        {
            logger_.trace(customException);
            if (customException.getErrorKey() != null && customException.getErrorKey().equals(AdminErrorCodes.KEY_OBJECT_NOT_FOUND))
            {
                throw customException;
            }
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, customException, customException.getMessage());
        }
        catch (InvocationTargetException invoTargetExcep)
        {
            if (invoTargetExcep.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) invoTargetExcep.getCause();
                throw new AlepoCustomException(ctx.getOperationCode(), rollbackException);
            }
            else if (invoTargetExcep.getCause().getCause() instanceof ORMException)
            {
                if (invoTargetExcep.getCause().getCause().getMessage()
                        .contains(LanguageUtil.get(LocaleUtil.getDefault(), AdminErrorCodes.KEY_DATA_LENGTH_ERROR)))
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATA_TOO_LONG_ERROR,
                            invoTargetExcep.getCause().getCause().getMessage());
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, invoTargetExcep,
                            invoTargetExcep.getCause().getCause().getMessage());
                }
            }
            logger_.trace(invoTargetExcep);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, invoTargetExcep,
                    invoTargetExcep.getMessage());
        }
        catch (Exception e)
        {
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return delegateResponse;
    }


    /**
     * Deletes the data.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    protected void deleteData(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            Object entityImplObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            logger_.debug("Entity Object in (Delete) : " + entityImplObj);
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            Object actualImplObj = getActualImplObject(ctx, entity, entityImplObj);
            UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            Method deleteMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(), entity);
            logger_.trace("Delete this object : " + actualImplObj);
            deleteMethod.invoke(null, actualImplObj);
        }
        catch (NumberFormatException numExp)
        {
            logger_.trace(numExp);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, numExp, numExp.getMessage());
        }
        catch (IllegalArgumentException illArg)
        {
            logger_.trace(illArg);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArg, illArg.getMessage());
        }
        catch (IllegalAccessException illAcc)
        {
            logger_.trace(illAcc);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illAcc, illAcc.getMessage());
        }
        catch (InvocationTargetException invoTarget)
        {
            if (invoTarget.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) invoTarget.getCause();
                throw new AlepoCustomException(ctx.getOperationCode(), rollbackException);
            }
            logger_.trace(invoTarget);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, invoTarget, invoTarget.getMessage());
        }
        catch (SecurityException secur)
        {
            logger_.trace(secur);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, secur, secur.getMessage());
        }
        catch (NoSuchMethodException noMethod)
        {
            logger_.trace(noMethod);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noMethod, noMethod.getMessage());
        }
        catch (ClassNotFoundException noClass)
        {
            logger_.trace(noClass);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, noClass, noClass.getMessage());
        }
        catch (AlepoCustomException oException)
        {
            logger_.trace(oException);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_DATABASE_ERROR, oException, oException.getMessage());
        }
        catch (Exception e)
        {
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR, e);
        }
    }


    /**
     * Returns the actual impl object.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @param entityImplObj the entity impl obj
     * @return the actual impl object
     * @throws AlepoCustomException the alepo custom exception
     */
    protected Object getActualImplObject(DelegateContext ctx, Class<?> entity, Object entityImplObj) throws AlepoCustomException
    {
        Method getMethod = null;
        Object actualImplObj = null;
        Object objParameter = null;
        try
        {
            Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
            objParameter = methods.get("primaryKey").invoke(entityImplObj);
            if (objParameter != null && !(objParameter instanceof Number && ((Number) objParameter).longValue() == 0))
            {
                logger_.debug("Primary key found in context : " + objParameter);
                getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
            }
            else
            {
                Map<String, Method> finderMethods = AjaxHelper.getFinderMethodsInUtil(entityUtilClass);
                if (StringUtils.isEmpty(getFinderKeys()))
                {
                    String[] ctxKeys = ctx.getKeyparamMap().keySet().toArray(new String[]{});
                    logger_.trace("Actual context keys : " + Arrays.toString(ctxKeys));
                    boolean isFind = false;
                    for (int i = 0; i < ctxKeys.length; i++)
                    {
                        if (finderMethods.containsKey(ctxKeys[i]) && isFind == false)
                        {
                            logger_.trace("Matcher context key : " + ctxKeys[i]);
                            objParameter = AjaxHelper.getValueByType(methods.get(ctxKeys[i]).getReturnType(), ctx.getValue(ctxKeys[i]).toString());
                            logger_.trace("Methos parameter object type : " + objParameter.getClass());
                            getMethod = entityUtilClass.getMethod(finderMethods.get(ctxKeys[i]).getName(), methods.get(ctxKeys[i]).getReturnType());
                            isFind = true;
                        }
                    }
                    if (isFind == false)
                    {
                        logger_.debug("No context key match with finder." + getFinderKeys());
                        throw new AlepoCustomException(AdminErrorCodes.KEY_MISSING_FINDER);
                    }
                }
                else
                {
                    logger_.debug("Finder key available : " + getFinderKeys());
                    String keyName = getFinderKeys();
                    if (keyName.startsWith("findBy"))
                    {
                        keyName = keyName.substring(6);
                    }
                    objParameter = ctx.getValue(keyName);
                    objParameter = AjaxHelper.getValueByType(methods.get(keyName).getReturnType(), ctx.getValue(keyName).toString());
                    logger_.trace("Methos parameter object type : " + objParameter.getClass());
                    getMethod = entityUtilClass.getMethod(finderMethods.get(keyName).getName(), methods.get(keyName).getReturnType());
                }
            }
        }
        catch (AlepoCustomException alepoException)
        {
            throw alepoException;
        }
        catch (Exception e)
        {
            logger_.trace("Unable to process." + e);
            throw new AlepoCustomException(AdminErrorCodes.KEY_UNKNOWN_ERROR);
        }

        try
        {
            actualImplObj = getMethod.invoke(null, objParameter);
            logger_.debug("Option retrieved by method invocation " + actualImplObj);
        }
        catch (InvocationTargetException e)
        {
            actualImplObj = null;
            logger_.trace("No record found or method defination not found or unable to process." + e.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_OBJECT_NOT_FOUND, e, e.getMessage());
        }
        catch (Exception e)
        {
            logger_.trace("Error invoking method: " + e);
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR, e);
        }

        return actualImplObj;
    }


    /**
     * Returns the entity class.
     *
     * @return the entity class
     */
    protected Class<?> getEntityClass()
    {
        return entityClass;
    }


    /**
     * Checks whether it generates the primary key.
     *
     * @return true, if is generate primary key
     */
    protected boolean isGeneratePrimaryKey()
    {
        return generatePrimaryKey;
    }


    /**
     * Returns the finder key.
     *
     * @return the finder keys
     */
    protected String getFinderKeys()
    {
        return finderKeys;
    }


    /**
     * Sets the finder key.
     *
     * @param finderKeys the new finder keys
     */
    private void setFinderKeys(String finderKeys)
    {
        this.finderKeys = finderKeys;
    }


    /**
     * Returns the operation command.
     *
     * @return the operation command
     */
    protected String getOperationCommand()
    {
        return operationCommand;
    }


    /**
     * Checks the dependent entity.
     *
     * @param pkey the pkey
     * @return the delegate response
     */
    public DelegateResponse checkDependentEntity(String pkey)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey("", AdminErrorCodes.KEY_SUCCESS);
        return delegateResponse;
    }


    /**
     * Returns the unique check column.
     *
     * @param ctx the ctx
     * @return the unique check columns
     */
    protected String getUniqueCheckColumns(DelegateContext ctx)
    {
        if (StringUtils.isBlank(uniqueCheckColumns))
        {
            return (String) ctx.getValue("uniqueCheckColumns");
        }
        else
        {
            return uniqueCheckColumns;
        }
    }


    /**
     * Returns the primary check column.
     *
     * @return the primary check columns
     */
    public String getPrimaryCheckColumns()
    {
        return primaryCheckColumns;
    }


    /**
     * Sets the primary check column.
     *
     * @param primaryCheckColumns the new primary check columns
     */
    public void setPrimaryCheckColumns(String primaryCheckColumns)
    {
        this.primaryCheckColumns = primaryCheckColumns;
    }
}
