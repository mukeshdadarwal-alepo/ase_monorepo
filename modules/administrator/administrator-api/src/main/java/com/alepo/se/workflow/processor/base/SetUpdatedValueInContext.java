package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.DynamicQueryHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;



/**
 * The SetUpdatedValueInContext class, a subclass of ConvertContextKeyProcessor, is
 * designed to update context values.
 *
 * This class provides functionality to manage and update the values stored in a context
 * based on certain keys. It is typically used in scenarios where context data needs to be
 * transformed or updated before further processing. It extends the
 * ConvertContextKeyProcessor class, leveraging its context key conversion capabilities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SetUpdatedValueInContext extends ConvertContextKeyProcessor
{

    private Map<String, Method> getterMethods;
    private Class entityClass;


    /**
     * Constructs an instance of SetUpdatedValueInContext with the specified configuration
     * parameter. This constructor initializes the object with a configuration parameter
     * that can influence its behavior. The parameter is typically used to tailor the
     * processing logic to different environments or requirements.
     *
     * @param configurationParam The configuration parameter that affects the instance's
     *            processing logic.
     * @throws AlepoCustomException If the configuration parameter is invalid or if
     *             there's an error during initialization.
     *
     * @AIGeneratedComment.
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


    /**
     * Processes a request within the delegate context and returns a response. This method
     * is a key part of the request handling lifecycle. It takes a context that includes
     * the request details and applies business logic to process the request. The result
     * of the processing is encapsulated in a DelegateResponse object that is returned to
     * the caller.
     *
     * @param ctx The delegate context that contains the request to be processed.
     * @return The response resulting from processing the request within the context.
     *
     * @AIGeneratedComment.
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
     * Sets the updated values of an object in the context after processing. This method
     * is responsible for updating the context with the new values of an object that has
     * been processed. It ensures that subsequent operations within the same transaction
     * can work with the most recent data.
     *
     * @param ctx The context to update with the processed object's new values.
     * @throws AlepoCustomException If any error occurs while setting the updated values
     *             in the context.
     *
     * @AIGeneratedComment.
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
     * Retrieves a map of attributes that have been modified in the context compared to
     * the database object. This method compares the current state of an object in the
     * context with its persisted state in the database and identifies which attributes
     * have been changed. It is useful for tracking changes and updating only modified
     * attributes in the database, optimizing the update operations.
     *
     * @param dbObject The object from the database to compare against.
     * @param ctx The context containing the current state of the object.
     * @return A map where keys are the attribute names and values are the modified
     *         attributes from the context.
     * @throws Exception If any error occurs during the comparison process.
     *
     * @AIGeneratedComment.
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
