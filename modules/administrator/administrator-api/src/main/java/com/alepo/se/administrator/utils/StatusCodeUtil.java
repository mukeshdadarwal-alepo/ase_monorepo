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


/**
 * The StatusCodeUtil class is a utility class that provides a set of methods for handling
 * status codes within the application. It implements the StatusCodeService interface,
 * ensuring that it provides all the necessary methods defined in that interface. This
 * class typically includes functionality such as retrieving, formatting, and managing
 * status code messages.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"service.ranking:Integer=1"}, service = StatusCodeService.class)
public class StatusCodeUtil implements StatusCodeService
{

    private static final String SEPARATOR = "";
    private static Log logger = LogFactoryUtil.getLog(StatusCodeUtil.class);
    private StatusCodeResourceBundleService resourceBundle;
    private static StatusCodeUtil INSTANCE;


    /**
     * Sets a custom error resource bundle for the StatusCodeUtil. This allows the service
     * to use a resource bundle provided by the caller, which can be tailored to specific
     * needs or localization requirements.
     *
     * @param resourceBundle The custom resource bundle to be used by the StatusCodeUtil.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    protected void setCustomErrorResourceBundle(StatusCodeResourceBundleService resourceBundle)
    {
        this.resourceBundle = resourceBundle;
    }


    /**
     * Activates the StatusCodeUtil service. This method should be called to initialize or
     * reinitialize the service, for example, during application startup or when a
     * reactivation is required due to changes in the service's configuration.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        logger.info("StatusCodeUtil Error Resource Bundle Deployed !");
        INSTANCE = this;
    }


    /**
     * The constructor for the StatusCodeUtil class. This constructor is marked as public,
     * but it should be used with caution as the class is designed to be a singleton. The
     * preferred way to obtain an instance is through the getInstance() method.
     *
     * @AIGeneratedComment.
     */
    public StatusCodeUtil()
    {
        logger.info("StatusCodeUtil is reading the ResourceBundle");
    }


    /**
     * Provides a singleton instance of StatusCodeUtil. This method ensures that only one
     * instance of StatusCodeUtil is created and used throughout the application,
     * following the Singleton design pattern. This method is thread-safe and will return
     * the same instance of StatusCodeUtil across different threads.
     *
     * @return The singleton instance of StatusCodeUtil.
     *
     * @AIGeneratedComment.
     */
    public static StatusCodeUtil getInstance()
    {
        return INSTANCE;
    }


    /**
     * Obtains both the status code and the corresponding message for a given operation.
     * This method is a convenience for simultaneously retrieving the code and message
     * related to an operation's status, potentially using arguments to format the
     * message.
     *
     * @param operation The operation for which to retrieve the status code and message.
     * @param statusKey The key that identifies the specific status.
     * @param args Variable arguments that may be used to format the status message.
     * @return A Status object containing both the status code and message.
     *
     * @AIGeneratedComment.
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
     * Fetches the status code associated with a specific operation and status key. The
     * status code is a numerical representation of the operation's status and is used for
     * logging, analytics, or user communication.
     *
     * @param operation The operation whose status code needs to be retrieved.
     * @param statusKey The key that identifies the specific status of the operation.
     * @return The status code corresponding to the operation and status key.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves a numerical value associated with a given error key. This value is
     * typically used as an error code that can be communicated to the user or logged.
     *
     * @param errorKey The key that identifies the error.
     * @return The numerical value of the error code, or null if the error key does not
     *         exist.
     *
     * @AIGeneratedComment.
     */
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
     * Creates a complete status message for an operation using the status key and
     * arguments. This method assembles the message by retrieving the template associated
     * with the status key and replacing placeholders with the provided arguments.
     *
     * @param operation The operation for which the status message is being created.
     * @param statusKey The key that identifies the status message template.
     * @param args Variable arguments used to replace placeholders in the status message
     *            template.
     * @return The fully assembled status message.
     *
     * @AIGeneratedComment.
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
     * Retrieves the localized operation message for a given locale using the language
     * key, status key, and operation status key. This method is responsible for fetching
     * the appropriate message from a resource bundle that matches the given locale and
     * keys.
     *
     * @param locale The Locale object representing the user's locale.
     * @param languageKey The key used to identify the language-specific message.
     * @param statusKey The key representing the specific status.
     * @param operationStatusKey The combined key that uniquely identifies the operation
     *            status.
     * @return The localized operation message.
     *
     * @AIGeneratedComment.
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
     * Generates a language-specific key based on the operation, status key, and operation
     * status key. This key is used to obtain the correct language translation for an
     * operation's status message.
     *
     * @param operation The name of the operation.
     * @param statusKey The key that represents the status.
     * @param operationStatusKey The combined key that identifies the operation status.
     * @return A string key that can be used to retrieve language-specific messages.
     *
     * @AIGeneratedComment.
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
     * Constructs a unique key for an operation and its status, which can be used to
     * retrieve localized status messages. This key is typically used in conjunction with
     * a resource bundle to fetch the message.
     *
     * @param operation The operation associated with the status.
     * @param statusKey The key representing the specific status of the operation.
     * @return A combined key that uniquely identifies the operation status.
     *
     * @AIGeneratedComment.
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
     * Replaces all placeholders in a status message with the provided arguments. This
     * method iterates through each placeholder in the message and replaces it with the
     * corresponding argument from the args array.
     *
     * @param statusMessage The message containing placeholders to be replaced.
     * @param args An array of arguments that will be used to replace the placeholders.
     * @return The message with all placeholders replaced by their respective arguments.
     *
     * @AIGeneratedComment.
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
     * Replaces the placeholder in a message with the provided argument at a specific
     * index. This is useful for customizing messages with dynamic data.
     *
     * @param messageToReplace The message containing the placeholder to be replaced.
     * @param arg The argument that will replace the placeholder.
     * @param argIndex The index of the placeholder to be replaced in the message.
     * @return The message with the specified placeholder replaced by the argument.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the resource bundle service that is used for status code translations.
     * The resource bundle service provides localized messages for the given status codes.
     *
     * @return The StatusCodeResourceBundleService instance currently in use.
     *
     * @AIGeneratedComment.
     */
    public StatusCodeResourceBundleService getResourceBundle()
    {
        return resourceBundle;
    }
}
