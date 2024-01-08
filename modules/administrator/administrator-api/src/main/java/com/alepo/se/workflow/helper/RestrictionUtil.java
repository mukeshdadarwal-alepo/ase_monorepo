/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationLimitsLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.service.UserGroupRoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;


/**
 * The class RestrictionUtil exposes functions to check the allowed limit for a process
 * based on role.
 * 
 */
public class RestrictionUtil
{

    /** The Constant RESTRICTIONUTIL. */
    public static final String RESTRICTIONUTIL = "RestictionUtil";
    /** The LOGGER. */
    private static Log logger = LogFactoryUtil.getLog(RestrictionUtil.class);
    /** For end subscriber limit type value */
    private static int FOR_SUBSCRIBER = 1;


    public static RestrictionUtil getInstance()
    {
        return new RestrictionUtil();
    }


    /**
     * Returns check if system user/customer is allowed to proceed for given operation
     * name. Throws AlepoCustomException for known cases.
     * 
     * Exceptions thrown are: <br/>
     * AdminErrorCodes.DAYS_LIMIT_EXHAUSTED, <br/>
     * AdminErrorCodes.WEEKS_LIMIT_EXHAUSTED, <br/>
     * AdminErrorCodes.MONTHS_LIMIT_EXHAUSTED, <br/>
     * AdminErrorCodes.YEAR_LIMIT_EXHAUSTED, <br/>
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    public void isAllowed(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            String operationName = ctx.getOperationCode();
            if (ctx.containsKey("skipOperationLimitCheck"))
            {
                logger.info("Performing this operation through Bulk Import so not considering operation limit");
                return;
            }
            else
            {
                String SYSTEM_USERS_NAME = ConfUtil.get("restrictedUsers");
                OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operationName);
                User user = ctx.getUser();
                List<Long> definedRole = getLimitConfigExistForRole(operationsEvent, user);
                boolean isConfigurationDefined = false;
                if (!definedRole.isEmpty())
                {
                    isConfigurationDefined = true;
                    logger.info("System User Role operaiton limit is configured for " + operationName + " operation");
                    for (Long roleIndex : definedRole)
                    {
                        RoleLevelRestrictionUtil.getInstances().isAllowed(ctx, operationsEvent, roleIndex);
                    }
                }
                if (StringUtils.isNotBlank(SYSTEM_USERS_NAME))
                {
                    boolean forCustomer = isLimitConfigExistForCustomer(operationsEvent);
                    boolean isUserConfigured = checkUserIsConfigured(user);
                    if (forCustomer && isUserConfigured)
                    {
                        isConfigurationDefined = true;
                        logger.info("For customer level limit is configured for " + operationName + " operation");
                        CustomerOperationRestrictionUtil.getInstances().isAllowed(ctx, operationsEvent);
                    }
                }
                if (!isConfigurationDefined)
                    logger.info("No operaiton limit is configured for " + operationName + " operation");
            }
        }
        catch (NoSuchOperationsEventException nex)
        {
            logger.trace("No operation event found for given command, so this system user is authorized.");
        }
        catch (AlepoCustomException ae)
        {
            logger.error("Exception occurred while checking operation limit : " + ae.getMessage());
            logger.trace(ae);
            throw ae;
        }
        catch (Throwable e)
        {
            logger.error("Exception occurred while checking operation limit : " + e.getMessage());
            logger.error(e);
        }
    }


    /**
     * This method will check given system user is configured in restricted list.
     * 
     * @param user
     * @return
     */
    private boolean checkUserIsConfigured(User user)
    {
        String SYSTEM_USERS_NAME = ConfUtil.get("restrictedUsers");
        List<String> restrictedUsersList = Stream.of(SYSTEM_USERS_NAME.split(",")).collect(Collectors.toList());
        if (restrictedUsersList.contains(user.getScreenName()))
        {
            return true;
        }
        return false;
    }


    /**
     * It will return TRUE if operation limit configuration is exist for customer
     * otherwise return FALSE.
     * 
     * @param operationsEvent
     * @return
     */
    private boolean isLimitConfigExistForCustomer(OperationsEvent operationsEvent)
    {
        return OperationLimitsLocalServiceUtil.isConfigurationExistForLimitTypeAndEvent(operationsEvent.getOperationsEventIndex(), FOR_SUBSCRIBER);
    }


    /**
     * Return the list of role id which is configured in operation limit.
     * 
     * @param operationsEvent
     * @param user
     * @return
     */
    private List<Long> getLimitConfigExistForRole(OperationsEvent operationsEvent, User user)
    {
        List<Long> definedRole = new ArrayList<Long>();
        try
        {
            List<UserGroupRole> groupRoles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(user.getUserId());
            for (UserGroupRole groupRole : groupRoles)
            {
                boolean flag = OperationLimitsLocalServiceUtil.isConfigurationExistForEventAndRoleId(operationsEvent.getOperationsEventIndex(),
                        groupRole.getRoleId());
                if (flag)
                {
                    logger.trace("Operation Limit configuration exist for group role id : " + groupRole.getRoleId());
                    definedRole.add(groupRole.getRoleId());
                }
            }
            List<Role> roles = user.getRoles();
            for (Role role : roles)
            {
                boolean flag = OperationLimitsLocalServiceUtil.isConfigurationExistForEventAndRoleId(operationsEvent.getOperationsEventIndex(),
                        role.getRoleId());
                if (flag)
                {
                    logger.trace("Operation Limit configuration exist for role id : " + role.getRoleId());
                    definedRole.add(role.getRoleId());
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        return definedRole;
    }


    /**
     * Checks for role.
     *
     * @param roleName the role name
     * @param liferayUserId the liferay user id
     * @return true, if successful
     * @throws Exception the exception
     */
    protected boolean hasRole(String roleName, long liferayUserId) throws Exception
    {
        User user = UserLocalServiceUtil.getUser(liferayUserId);
        List<Role> roles = user.getRoles();
        for (Role role : roles)
        {
            if (role.getName().equalsIgnoreCase(roleName))
                return true;
        }
        return false;
    }
}
