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


// TODO;Fix runtime init issue
/**
 * The ConvertContextKeyProcessor class, designed to handle the conversion of context keys
 * for various processing needs.
 *
 * This class extends the RequestProcessorAbstract and provides functionality to convert
 * context keys based on different criteria such as entity-specific rules, system
 * configuration, and custom mapping. It is typically used in scenarios where the context
 * data needs to be adapted before further processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ConvertContextKeyProcessor extends RequestProcessorAbstract
{

    protected ContextColumnVo contextVO;


    /**
     * Constructs a new ConvertContextKeyProcessor with the specified configuration
     * parameter. This constructor initializes the processor with the necessary
     * configuration to handle key conversions as per the provided parameter.
     *
     * @param configurationParam the configuration parameter that defines how keys should
     *            be converted
     * @throws AlepoCustomException if there is an issue with the configuration parameter
     *
     * @AIGeneratedComment.
     */
    public ConvertContextKeyProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        getJSONobjectListToConvertKeys();
    }


    /**
     * Retrieves a list of JSON objects that define key conversion rules. This method
     * fetches the conversion rules from a predefined source and prepares them for use in
     * converting context keys within the system.
     *
     * @throws AlepoCustomException if there is an error retrieving or processing the
     *             conversion rules
     *
     * @AIGeneratedComment.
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


    /**
     * Processes the incoming request by applying context key conversions. This method
     * serves as the entry point for handling a request and initiates the conversion of
     * context keys as necessary before proceeding with further request processing.
     *
     * @param ctx the delegate context representing the incoming request
     * @return DelegateResponse the response after processing the request with converted
     *         context keys
     *
     * @AIGeneratedComment.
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
     * Converts one context key to another within the provided DelegateContext. This
     * method is responsible for mapping one context key to another key as per predefined
     * mapping rules, facilitating the transformation of context data.
     *
     * @param ctx the delegate context containing the key to be converted
     * @throws AlepoCustomException if there is a failure in the key conversion process
     *
     * @AIGeneratedComment.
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
     * Converts context keys based on system configuration within the provided
     * DelegateContext. This method adapts the context keys according to the system's
     * configuration settings, ensuring that the keys meet the required format or
     * standards as configured.
     *
     * @param ctx the context of the delegate with keys to be adjusted according to
     *            configuration
     * @throws AlepoCustomException if the conversion process encounters any configuration
     *             issues
     *
     * @AIGeneratedComment.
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
     * Converts context keys specific to an entity within the provided DelegateContext.
     * This method looks for entity-specific keys and applies conversion logic to modify
     * the keys as per the business rules defined for entities.
     *
     * @param ctx the context of the delegate containing the keys to be converted
     * @throws AlepoCustomException if there is an issue during the conversion process
     *
     * @AIGeneratedComment.
     */
    private void convertContextKeyForEntity(DelegateContext ctx) throws AlepoCustomException
    {
        logger_.trace("Operation command : " + ctx.getOperationCode());
        logger_.debug(contextVO.getEntityClass() + " : " + contextVO.getSourceColumn() + " : " + contextVO.getDestinationColumn());
        try
        {
            Object sourceValue = ctx.getValue(contextVO.getSourceKey());
            if (sourceValue == null || (sourceValue instanceof String && StringUtils.isBlank((String) sourceValue)))
            {
                logger_.warn("Source column value is null or empty in the context, SourceColumn : " + contextVO.getSourceColumn());
                return;
            }
            Class entityClass = Class.forName(contextVO.getEntityClass());
            Object destObject = DynamicQueryHelper.getObjectByColumnFilter(contextVO.getSourceColumn(), ctx.getValue(contextVO.getSourceKey()),
                    entityClass);
            logger_.debug("value of destObject : " + destObject);
            logger_.debug("Searching for entity: " + contextVO.getEntityClass() + " with column: " + contextVO.getSourceColumn() + " and value: "
                    + ctx.getValue(contextVO.getSourceKey()));
            if (destObject == null || (destObject instanceof String && StringUtils.isBlank((String) destObject)))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            }
            Map<String, Method> getterMethods = AjaxHelper.getGetterMethods(entityClass);
            Method method = getterMethods.get(contextVO.getDestinationColumn());
            Object destColumnValue = method.invoke(destObject, null);
            logger_.debug("destColumnValue : " + destColumnValue);
            ctx.setValue(contextVO.getDestinationKey(), destColumnValue);
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_FAILED_TO_CONVERT_COLMUN, e, contextVO.getSourceColumn(),
                    (String) ctx.getValue(contextVO.getSourceColumn()), e.getMessage());
        }
    }
}
