/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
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
 * The class ContextHelperUtil contains the utility methods to perform and maintain the
 * context operation.
 */
public class ContextHelperUtil
{

    protected static final Log logger = LogFactoryUtil.getLog(ContextHelperUtil.class.getName());


    /**
     * Verifies whether the incoming request contains passed given parameters.
     * 
     * @param ctx the ctx
     * @param mandatoryParameters the mandatory parameters
     * @throws AlepoCustomException the alepo custom exception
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
     * Throws exception if key string does not contains mandatory parameters.
     * 
     * @param ctx the ctx
     * @param mandatoryParam the mandatory param
     * @throws AlepoCustomException the alepo custom exception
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
     * Returns the string.
     * 
     * @param obj the obj
     * @return the string
     */
    public static String getString(Object obj)
    {
        return obj == null ? null : String.valueOf(obj);
    }


    /**
     * Returns the logged in user id if call is internal i.e call from self-care and then
     * returns the subscriber index.
     * 
     * @param subscriberIndex the subscriber index
     * @return the operation performed by
     */
    @Deprecated
    public static int getOperationPerformedBy(Long subscriberIndex)
    {
        User user = DelegateHandlerThreadLocal.getThreadObect().getContext().getUser();
        String source = GetterUtil.getString(user.getExpandoBridge().getAttribute("source"), user.getScreenName());
        return StringPoolExt.WSRC_SUBSYSTEM.equalsIgnoreCase(source) ? subscriberIndex.intValue() : (int) user.getUserId();
    }


    /**
     * Returns the screen name.
     * 
     * @param subscriberId
     * @return
     */
    public static String getActor()
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        User user = context.getUser();
        String source = GetterUtil.getString(user.getExpandoBridge().getAttribute("source"), user.getScreenName());
        return StringPoolExt.WSRC_SUBSYSTEM.equalsIgnoreCase(source) ? (String) context.getValue("subscriberId") : user.getScreenName();
    }


    /**
     * Returns the actor ip.
     * 
     * @return the actor ip
     */
    public static String getActorIP()
    {
        // TODO: get client ip
        /*
         * if (StringUtils.isNotEmpty(UserObjectThreadLocal.getObject().getRemoteIp())) {
         * return UserObjectThreadLocal.getObject().getRemoteIp(); }
         */
        return "";
    }


    /**
     * Returns the subsystem.
     * 
     * @param ctx the ctx
     * @return the subsystem
     */
    public static String getSubsystem()
    {
        if (DelegateHandlerThreadLocal.getThreadObect() != null && DelegateHandlerThreadLocal.getThreadObect().getContext() != null)
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            return GetterUtil.getString(context.getUser().getExpandoBridge().getAttribute("source"), context.getUser().getScreenName());
        }
        return StringPoolExt.SOURCE_ADMIN;
    }


    /**
     * Returns the context date.
     * 
     * @return
     */
    public static Date getContextDate()
    {
        return DelegateHandlerThreadLocal.getThreadObect().getContext().getDateStamp();
    }


    /**
     * Returns the operation event index.
     * 
     * @return the opereation index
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
     * Returns the operation code.
     * 
     * @return the opereation index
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
