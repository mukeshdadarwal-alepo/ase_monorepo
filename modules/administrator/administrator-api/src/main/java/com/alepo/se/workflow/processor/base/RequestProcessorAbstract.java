package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Properties;

import org.apache.commons.lang.StringUtils;

import aQute.bnd.annotation.ProviderType;


@ProviderType
public abstract class RequestProcessorAbstract
{

    /** The configuration param_. */
    private String configurationParam_;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    /** The Constant ADD. */
    public static final int ADD = 1;
    /** The Constant UPDATE. */
    public static final int UPDATE = 2;
    /** The Constant DELETE. */
    public static final int DELETE = 3;
    /** The operation. */
    public String operation = "";
    /** The Command String. */
    protected static final String COMMAND = "command";


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    public String toString()
    {
        return getClass().getName();
    }


    /**
     * Instantiates a new request processor abstract.
     *
     * @param configurationParam the configuration param
     * @param checkProperty the check property
     * @throws AlepoCustomException the alepo custom exception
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
     * Processes the response.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    public DelegateResponse process(DelegateContext ctx)
    {
        long startTime = System.currentTimeMillis();
        DelegateResponse response = getNewResponseObject();
        try
        {
            operation = ctx.getOperationCode();
            // TODO:Jitendra
            // logContext(ctx);
            response = processRequest(ctx);
            logResponse(response);
        }
        catch (Exception e)
        {
            logger_.error("Failed to process request ", e);
            response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
            logResponse(response);
        }
        finally
        {
            PerformanceLogger.logPerformance(this.getClass(), ctx.getOperationCode(), ctx.getValue("userIndex"),
                    (System.currentTimeMillis() - startTime), response.getStatusCode(), response.getStatusMessage(), response.getStatusKey());
        }
        return response;
    }


    /**
     * Processes the request.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    protected abstract DelegateResponse processRequest(DelegateContext ctx);


    /**
     * Returns the configuration parameter name.
     * 
     * @return the configuration param name
     */
    protected String getConfigurationParamName()
    {
        return configurationParam_;
    }


    /**
     * Returns the property.
     * 
     * @param key the key
     * @return the property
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
     * Returns the new response object.
     * 
     * @return the new response object
     */
    protected DelegateResponse getNewResponseObject()
    {
        DelegateResponse response = new DelegateResponse();
        return response;
    }


    /**
     * Copies the response.
     *
     * @param sourceResponse the source response
     * @param destResponse the dest response
     * @return the delegate response
     */
    public DelegateResponse copyResponse(DelegateResponse sourceResponse, DelegateResponse destResponse)
    {
        DelegateResponse destResponseLocal = sourceResponse.cloneResponse();
        destResponseLocal.getKeyparamMap().putAll(sourceResponse.getKeyparamMap());
        return destResponseLocal;
    }


    /**
     * Logs the context.
     * 
     * @param ctx the ctx
     */
    // TODO:Jitendra
    /*
     * private void logContext(DelegateContext ctx) { ctx.log(logger_); }
     */
    /**
     * Logs the response.
     * 
     * @param response the response
     */
    private void logResponse(DelegateResponse response)
    {
        response.log(logger_);
    }


    /**
     * Returns the property value as property object.
     * 
     * @param key the key
     * @param baseSeperator the base seperator
     * @param keyValueSeperator the key value seperator
     * @return the property value as property object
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
     * Returns the new response object.
     * 
     * @return the new response object
     */
    protected DelegateResponse getSuccessResponse()
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
