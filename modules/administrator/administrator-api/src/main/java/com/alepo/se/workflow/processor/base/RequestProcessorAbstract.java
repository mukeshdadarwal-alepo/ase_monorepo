package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.LogHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Properties;

import org.apache.commons.lang.StringUtils;

import aQute.bnd.annotation.ProviderType;


/**
 * The RequestProcessorAbstract class serves as an abstract base for all request
 * processing classes.
 *
 * This class provides the common structure and mandatory methods that all derived request
 * processors must implement. It defines the template method pattern for processing
 * requests, ensuring that the core workflow is consistent, while allowing subclasses to
 * provide specific implementations for the steps involved in the process.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public abstract class RequestProcessorAbstract
{

    private String configurationParam_;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    public static final int ADD = 1;
    public static final int UPDATE = 2;
    public static final int DELETE = 3;
    public String operation = "";
    protected static final String COMMAND = "command";


    /**
     * Provides a string representation of the current state of the object. This can be
     * useful for logging or debugging purposes, as it can provide insight into the
     * internal state of the object.
     *
     * @return A string representation of the object.
     *
     * @AIGeneratedComment.
     */
    public String toString()
    {
        return getClass().getName();
    }


    /**
     * Constructor for the RequestProcessorAbstract class, initializes the processor with
     * a configuration parameter. This constructor may throw an AlepoCustomException if
     * the initialization fails due to configuration issues.
     *
     * @param configurationParam The configuration parameter name used to initialize the
     *            processor.
     * @param checkProperty A boolean flag indicating whether to check for the existence
     *            of the property.
     * @throws AlepoCustomException If initialization fails due to configuration issues.
     *
     * @AIGeneratedComment.
     */
    public RequestProcessorAbstract(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        configurationParam_ = configurationParam;
        if (checkProperty && !StringUtils.isEmpty(configurationParam_) && StringUtils.isEmpty(getProperty(configurationParam)))
        {
            throw new AlepoCustomException(BasicErrorCodes.KEY_CONFIG_PARAM_MISSING, configurationParam);
        }
    }


    /**
     * Processes the given context and returns a DelegateResponse. This method serves as
     * the entry point for processing a request and will typically invoke the abstract
     * processRequest method. It may also perform additional common processing tasks
     * before or after the request-specific processing.
     *
     * @param ctx The DelegateContext containing the data to be processed.
     * @return A DelegateResponse object representing the result of the processing.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse process(DelegateContext ctx)
    {
        long startTime = System.currentTimeMillis();
        DelegateResponse response = getNewResponseObject();
        try
        {
            operation = ctx.getOperationCode();
            LogHelper.logContext(ctx, logger_);
            response = processRequest(ctx);
            LogHelper.logResponse(response, logger_);
        }
        catch (Exception e)
        {
            logger_.error("Failed to process request ", e);
            response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
            LogHelper.logResponse(response, logger_);
        }
        finally
        {
            PerformanceLogger.logPerformance(this.getClass(), ctx.getOperationCode(), ctx.getValue("userIndex"),
                    (System.currentTimeMillis() - startTime), response.getStatusCode(), response.getStatusMessage(), response.getStatusKey());
        }
        return response;
    }


    /**
     * Abstract method to process a request within a given context. Subclasses must
     * implement this method to define the specific processing logic for different types
     * of requests.
     *
     * @param ctx The context in which the request is being processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    protected abstract DelegateResponse processRequest(DelegateContext ctx);


    /**
     * Gets the name of the configuration parameter specific to the request processor.
     * This method is intended to be overridden by subclasses to provide the name of the
     * parameter they require from configuration.
     *
     * @return The name of the configuration parameter as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getConfigurationParamName()
    {
        return configurationParam_;
    }


    /**
     * Retrieves the property value associated with the given key from the system
     * configuration. If the property does not exist, this method will return null.
     *
     * @param key The key for which the property value is to be retrieved.
     * @return The property value as a String, or null if the key does not exist.
     *
     * @AIGeneratedComment.
     */
    public final String getProperty(String key)
    {
        try
        {
            return DelegateHandler.getInstance().getProperty(key);
        }
        catch (Exception e)
        {
            return "";
        }
    }


    /**
     * Creates and returns a new instance of a DelegateResponse object. This method
     * provides a fresh response object to be used for initiating a response construction
     * during request processing.
     *
     * @return A new, empty instance of a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    protected DelegateResponse getNewResponseObject()
    {
        DelegateResponse response = new DelegateResponse();
        return response;
    }


    /**
     * Copies the contents of one DelegateResponse object to another. This method is
     * useful for transferring data between response objects, often used when modifying or
     * updating responses.
     *
     * @param sourceResponse The source DelegateResponse from which to copy data.
     * @param destResponse The destination DelegateResponse to which data should be
     *            copied.
     * @return The updated destination DelegateResponse object with the data from the
     *         source.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse copyResponse(DelegateResponse sourceResponse, DelegateResponse destResponse)
    {
        DelegateResponse destResponseLocal = sourceResponse.cloneResponse();
        destResponseLocal.getKeyparamMap().putAll(sourceResponse.getKeyparamMap());
        return destResponseLocal;
    }


    /**
     * Retrieves properties from a formatted string using specified separators for base
     * and key-value pairs. This method is useful for parsing configuration strings into a
     * Properties object for easy access.
     *
     * @param key The key to the property string in the configuration.
     * @param baseSeperator The delimiter used to separate individual properties.
     * @param keyValueSeperator The delimiter used to separate keys from their values.
     * @return A Properties object containing the key-value pairs parsed from the property
     *         string.
     *
     * @AIGeneratedComment.
     */
    public Properties getPropertyValueAsPropertyObject(String key, String baseSeperator, String keyValueSeperator)
    {
        Properties properties = new Properties();
        String value = getProperty(key);
        String[] keyValues = value.split(baseSeperator);
        for (String keyValue : keyValues)
        {
            String[] array = keyValue.split(keyValueSeperator);
            properties.put(array[0], array[1]);
        }
        logger_.debug("{ properties :" + properties + "}");
        return properties;
    }


    /**
     * Constructs a successful DelegateResponse object to indicate successful processing
     * of a request. This method is typically used when a process completes without errors
     * and a positive acknowledgment is required.
     *
     * @return A new instance of DelegateResponse indicating success.
     *
     * @AIGeneratedComment.
     */
    protected DelegateResponse getSuccessResponse()
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
