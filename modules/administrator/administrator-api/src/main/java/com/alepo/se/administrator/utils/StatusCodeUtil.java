package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {"service.ranking:Integer=1"}, service = StatusCodeService.class)
public class StatusCodeUtil implements StatusCodeService
{

    /** The Constant SEPARATOR. */
    private static final String SEPARATOR = "";
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(StatusCodeUtil.class);
    private StatusCodeResourceBundleService resourceBundle;
    private static StatusCodeUtil INSTANCE;


    @Reference(unbind = "-")
    protected void setCustomErrorResourceBundle(StatusCodeResourceBundleService resourceBundle)
    {
        this.resourceBundle = resourceBundle;
    }


    @Activate
    public void activate()
    {
        logger.info("StatusCodeUtil Error Resource Bundle Deployed !");
        INSTANCE = this;
    }


    /**
     * Instantiates a new status code util.
     */
    public StatusCodeUtil()
    {
        logger.info("StatusCodeUtil is reading the ResourceBundle");
    }


    /**
     * Gets the single instance of status code util.
     * 
     * @return single instance of StatusCodeUtil
     */
    public static StatusCodeUtil getInstance()
    {
        return INSTANCE;
    }


    /**
     * Returns the status code and message.
     * 
     * @param operation the operation
     * @param statusKey the status key
     * @param args the args
     * @return the status code and message
     * @throws NoSuchElementException the no such element exception
     */
    public Status getStatusCodeAndMessage(String operation, String statusKey, String... args)
    {
        Status status = new Status();
        Long statusCode = getStatusCode(operation, statusKey);
        String statusMessage = "";
        statusMessage = createStatusMessage(operation, statusKey, args);
        status.setStatusKey(statusKey);
        status.setStatusCode(statusCode);
        status.setStatusMessage(statusMessage);
        return status;
    }


    /**
     * Gets the status code.
     *
     * @param operation the operation
     * @param statusKey the status key
     * @return the status code
     */
    public Long getStatusCode(String operation, String statusKey)
    {
        Long statusCode = 0L;
        try
        {
            String errorKey = getOperationStatusKey(operation, statusKey);
            logger.trace("Finding StatusCode for key " + errorKey);
            statusCode = this.getValue(errorKey);
        }
        catch (NoSuchElementException e)
        {
            try
            {
                StringBuilder buffer = new StringBuilder(200);
                buffer.append(SEPARATOR);
                buffer.append("\n Error code is missing for key :" + operation + "_" + statusKey);
                buffer.append(SEPARATOR);
                logger.trace(buffer.toString());
                logger.trace("Finding StatusCode for key " + statusKey);
                statusCode = this.getValue(statusKey);
            }
            catch (NoSuchElementException ex)
            {
                StringBuffer buffer = new StringBuffer(200);
                buffer.append(SEPARATOR);
                buffer.append("\n Please add error code for key : '" + operation + "_" + statusKey + "' or '" + statusKey + "'");
                buffer.append(SEPARATOR);
                logger.error(buffer.toString());
                statusCode = 99999999L;
            }
        }
        return statusCode;
    }


    public Long getValue(String errorKey)
    {
        Long value = 0L;
        try
        {
            value = Long.valueOf(this.getResourceBundle().getErrorKey(errorKey));
        }
        catch (MissingResourceException e)
        {
            throw new NoSuchElementException("Failed to get error key" + e.getMessage());
        }
        return value;
    }


    /**
     * Creates the status message.
     *
     * @param operation the operation
     * @param statusKey the status key
     * @param args the args
     * @return the string
     */
    public String createStatusMessage(String operation, String statusKey, String... args)
    {
        String statusMessage = "";
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Locale locale = serviceContext != null ? serviceContext.getLocale() : LocaleUtil.getDefault();
        String operationStatusKey = getOperationStatusKey(operation, statusKey);
        String languageKey = getOperationLanguageKey(operation, statusKey, operationStatusKey);
        statusMessage = getOperationMessage(locale, languageKey, statusKey, operationStatusKey);
        if (args != null)
        {
            if (statusKey.equalsIgnoreCase(statusMessage) && args.length > 0 && StringUtils.isNotEmpty(args[0]))
            {
                statusMessage = args[0];
            }
            else
            {
                statusMessage = replaceArguments(statusMessage, args);
            }
        }
        return statusMessage;
    }


    /**
     * Gets the operation message.
     *
     * @param locale the locale
     * @param languageKey the language key
     * @param statusKey the status key
     * @param operationStatusKey the operation status key
     * @return the operation message
     */
    public String getOperationMessage(Locale locale, String languageKey, String statusKey, String operationStatusKey)
    {
        logger.trace("Finding StatusMessage for key 1 " + languageKey);
        String statusMessage = LanguageUtil.get(locale, languageKey);
        if (statusMessage.equalsIgnoreCase(operationStatusKey))
        {
            logger.trace("Finding StatusMessage for key 2 " + statusKey);
            statusMessage = LanguageUtil.get(locale, statusKey);
        }
        if (statusMessage.equalsIgnoreCase(statusKey))
        {
            StringBuilder buffer = new StringBuilder(200);
            buffer.append(SEPARATOR);
            buffer.append("\n Language entry for '" + languageKey + "' and '" + statusKey + "' key is missing, please add for either.");
            buffer.append(SEPARATOR);
            logger.trace(buffer.toString());
            logger.debug("Optionally matched error key" + statusKey);
        }
        return statusMessage;
    }


    /**
     * Gets the operation language key.
     *
     * @param operation the operation
     * @param statusKey the status key
     * @param operationStatusKey the operation status key
     * @return the operation language key
     */
    public String getOperationLanguageKey(String operation, String statusKey, String operationStatusKey)
    {
        if (StringUtils.isBlank(operation))
        {
            return statusKey;
        }
        else
        {
            return operationStatusKey;
        }
    }


    /**
     * Gets the operation status key.
     *
     * @param operation the operation
     * @param statusKey the status key
     * @return the operation status key
     */
    public String getOperationStatusKey(String operation, String statusKey)
    {
        if (StringUtils.isBlank(operation))
        {
            return statusKey;
        }
        else
        {
            return operation + "_" + statusKey;
        }
    }


    /**
     * Replaces the arguments based on status message and arguments.
     *
     * @param statusMessage the status message
     * @param args the args
     * @return the string
     */
    public String replaceArguments(String statusMessage, String[] args)
    {
        String messageToReplace = statusMessage;
        for (int argIndex = 0; argIndex < args.length; argIndex++)
        {
            String arg = args[argIndex];
            messageToReplace = replaceArgeument(messageToReplace, arg, argIndex);
        }
        return messageToReplace;
    }


    /**
     * Replaces the arguments based on message to be replaced, argument and argument
     * index.
     *
     * @param messageToReplace the message to replace
     * @param arg the arg
     * @param argIndex the arg index
     * @return the string
     */
    public String replaceArgeument(String messageToReplace, String arg, int argIndex)
    {
        if (StringUtils.isEmpty(arg))
        {
            return messageToReplace.replaceAll("\\[\\{\\d\\}\\]", "");
        }
        else
        {
            String escapedArg = Pattern.quote(arg);
            escapedArg = escapedArg.replaceAll("^\\\\Q|\\\\E$", "");
            return messageToReplace.replaceAll("\\{" + argIndex + "\\}", Matcher.quoteReplacement(escapedArg));
        }
    }


    public StatusCodeResourceBundleService getResourceBundle()
    {
        return resourceBundle;
    }
}
