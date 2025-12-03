package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


/**
 * The ContextHelperUtil class provides utility methods for dealing with delegate
 * contexts.
 *
 * This class includes methods to validate and check for mandatory parameters required for
 * delegate execution. It is designed to improve code reusability and ensure that
 * delegates have the necessary data to perform their tasks.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ContextHelperUtil
{

    protected static final Log logger = LogFactoryUtil.getLog(ContextHelperUtil.class.getName());


    /**
     * Checks for the presence of mandatory parameters in the delegate context. This
     * method is a utility function that is used to ensure that all required parameters
     * are present before a delegate's execution. If a mandatory parameter is missing, an
     * AlepoCustomException is thrown.
     *
     * @param ctx The delegate context to check for mandatory parameters.
     * @param mandatoryParameters A comma-separated string containing the names of the
     *            mandatory parameters.
     * @throws AlepoCustomException if any mandatory parameter is missing from the
     *             context.
     *
     * @AIGeneratedComment.
     */
    public static void checkMandatoryParam(DelegateContext ctx, String mandatoryParameters) throws AlepoCustomException
    {
        String[] mandatoryParams = mandatoryParameters.split(",");
        StringBuilder missingParameters = new StringBuilder();
        for (String mandatoryParamter : mandatoryParams)
        {
            logger.trace("Checking for mandatoryParamter :" + mandatoryParamter);
            if (null == ctx.getValue(mandatoryParamter) || StringUtils.isEmpty(String.valueOf(ctx.getValue(mandatoryParamter)).trim()))
            {
                missingParameters.append(StringPool.COMMA);
                missingParameters.append(mandatoryParamter);
                validateManatoryParameterAccess(ctx, mandatoryParamter);
            }
        }
        if (!StringUtils.isEmpty(missingParameters.toString()))
        {
            missingParameters.deleteCharAt(0);
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, missingParameters.toString());
        }
    }


    /**
     * Validates if the mandatory parameter specified is accessible within the delegate
     * context. This method throws an AlepoCustomException if the parameter is not found
     * or inaccessible, ensuring that the processing logic has all the required parameters
     * before proceeding.
     *
     * @param ctx The delegate context in which the parameter should be validated.
     * @param mandatoryParamter The name of the mandatory parameter to validate.
     * @throws AlepoCustomException if the mandatory parameter is not accessible in the
     *             context.
     *
     * @AIGeneratedComment.
     */
    private static void validateManatoryParameterAccess(DelegateContext ctx, String mandatoryParamter) throws AlepoCustomException
    {
        if (ctx.containsKey("removedKeySet"))
        {
            Set<String> removedKeySet = (Set<String>) ctx.getValue("removedKeySet");
            if (removedKeySet.contains(mandatoryParamter))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_BUT_ACCESS_DENIED, mandatoryParamter,
                        removedKeySet.toString());
            }
        }
    }


    /**
     * Verifies that the delegate context contains the specified mandatory parameter. If
     * the parameter is missing, an AlepoCustomException is thrown. This method is crucial
     * for validating the presence of required data before an operation is executed.
     *
     * @param ctx The delegate context to check for the presence of the mandatory
     *            parameter.
     * @param mandatoryParam The name of the mandatory parameter to check.
     * @throws AlepoCustomException if the mandatory parameter is not present in the
     *             context.
     *
     * @AIGeneratedComment.
     */
    public static void checkContains(DelegateContext ctx, String mandatoryParam) throws AlepoCustomException
    {
        String[] mandatoryParams = mandatoryParam.split(",");
        Map<String, Boolean> chkMap = new HashMap<String, Boolean>();
        for (String param : mandatoryParams)
        {
            chkMap.put(param, false);
        }
        Map<String, Object> requestMap = ctx.getKeyparamMap();
        for (Entry<String, Object> entry : requestMap.entrySet())
        {
            for (String param : mandatoryParams)
            {
                if (entry.getKey().contains(param))
                {
                    chkMap.put(param, true);
                }
            }
        }
        for (Entry<String, Boolean> entry : chkMap.entrySet())
        {
            if (!entry.getValue())
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, entry.getKey());
            }
        }
    }


    /**
     * Checks if the mandatory parameter in the context is invalid and throws an exception
     * if it is. This method is used to ensure that required parameters for an operation
     * are present and valid before proceeding.
     *
     * @param ctx The delegate context containing the parameters of the current operation.
     * @param mandatoryParam The name of the mandatory parameter to validate.
     * @throws AlepoCustomException if the mandatory parameter is invalid.
     *
     * @AIGeneratedComment.
     */
    public static void checkInvalidValue(DelegateContext ctx, String mandatoryParam) throws AlepoCustomException
    {
        String[] mandatoryParams = mandatoryParam.split(",");
        for (String param : mandatoryParams)
        {
            String validateParamName = param.split(StringPool.COLON)[0];
            String notAllowedChar = param.split(StringPool.COLON)[1];
            if (ctx.getStringValue(validateParamName).contains(notAllowedChar))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, validateParamName,
                        notAllowedChar);
            }
        }
    }


    /**
     * Converts the provided object to its string representation. If the object is null, a
     * default string indicating the absence of value is returned.
     *
     * @param obj The object to be converted to a string.
     * @return A string representation of the object or a default string if the object is
     *         null.
     *
     * @AIGeneratedComment.
     */
    public static String getString(Object obj)
    {
        return obj == null ? null : String.valueOf(obj);
    }


    /**
     * Determines the type of actor who performed the operation based on the subscriber
     * index. This method is typically used to distinguish between different kinds of
     * users or systems that initiate operations.
     *
     * @param subscriberIndex The index of the subscriber to check.
     * @return An integer representing the type of actor.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public static int getOperationPerformedBy(Long subscriberIndex)
    {
        User user = DelegateHandlerThreadLocal.getThreadObect().getContext().getUser();
        String source = getSource(user);
        return StringPoolExt.WSRC_SUBSYSTEM.equalsIgnoreCase(source) ? subscriberIndex.intValue() : (int) user.getUserId();
    }


    /**
     * Retrieves the source attribute for a given user.
     * 
     * @param user The User object from which to retrieve the source.
     * @return A String representing the user's source. If the source attribute is not
     *         set, returns the user's screen name. If the source attribute is set but
     *         null, returns an empty string.
     * 
     * @AIGeneratedComment.
     */
    private static String getSource(User user)
    {
        try
        {
            return GetterUtil.getString(user.getExpandoBridge().getAttribute("source"), user.getScreenName());
        }
        catch (Exception e)
        {
            return user.getScreenName();
        }
    }


    /**
     * Returns the identifier of the actor who is performing the current operation. This
     * could be a user name, system account, or any other identifier used to track
     * operation sources.
     *
     * @return The identifier of the actor as a string.
     *
     * @AIGeneratedComment.
     */
    public static String getActor()
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        User user = context.getUser();
        String source = getSource(user);
        return StringPoolExt.WSRC_SUBSYSTEM.equalsIgnoreCase(source) ? (String) context.getValue("subscriberId") : user.getScreenName();
    }


    /**
     * Gets the IP address of the actor who initiated the current operation. This is used
     * for security and auditing purposes to track who is performing operations within the
     * system.
     *
     * @return A string containing the IP address of the actor.
     *
     * @AIGeneratedComment.
     */
    public static String getActorIP()
    {
        String actorIp = UserObjectThreadLocal.getObject().getRemoteIp();
        return StringUtils.isNotEmpty(actorIp) ? actorIp : StringPool.BLANK;
    }


    /**
     * Retrieves the name of the subsystem where the operation is being executed. This
     * information is valuable for logging and to determine the source of the operation
     * within a complex system.
     *
     * @return The name of the subsystem as a string.
     *
     * @AIGeneratedComment.
     */
    public static String getSubsystem()
    {
        if (DelegateHandlerThreadLocal.getThreadObect() != null && DelegateHandlerThreadLocal.getThreadObect().getContext() != null)
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            return getSource(context.getUser());
        }
        return StringPoolExt.SOURCE_ADMIN;
    }


    /**
     * Fetches the current context date, typically used for setting timestamps on
     * operations or records. This date may be used for validation, logging, or as a
     * reference point within the application.
     *
     * @return The current context date as a Date object.
     *
     * @AIGeneratedComment.
     */
    public static Date getContextDate()
    {
        return DelegateHandlerThreadLocal.getThreadObect().getContext().getDateStamp();
    }


    /**
     * Obtains the index associated with the current operation. This index serves as a
     * unique identifier for operations and is used to reference them in the system.
     *
     * @return The operation index as a long value.
     *
     * @AIGeneratedComment.
     */
    public static long getOpereationIndex()
    {
        if (DelegateHandlerThreadLocal.getThreadObect().getContext() != null
                && DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationEvent() != null)
        {
            return DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationEvent().getOperationsEventIndex();
        }
        return -1;
    }


    /**
     * Retrieves the operation code that uniquely identifies the current operation being
     * processed. This code is used for logging and auditing purposes to track the flow of
     * operations.
     *
     * @return A string representing the operation code of the current operation.
     *
     * @AIGeneratedComment.
     */
    public static String getOpereationCode()
    {
        if (DelegateHandlerThreadLocal.getThreadObect() != null && DelegateHandlerThreadLocal.getThreadObect().getContext() != null)
        {
            return DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        }
        return StringPool.BLANK;
    }
}
