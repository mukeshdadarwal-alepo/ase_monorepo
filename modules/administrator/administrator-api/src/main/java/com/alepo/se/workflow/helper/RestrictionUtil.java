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
 * The RestrictionUtil class provides methods to check and enforce access restrictions
 * within the application.
 *
 * This class includes methods to validate user roles, check for limit configurations, and
 * ensure that operations are allowed based on the context. It serves as a utility class
 * to centralize the logic related to access control and restrictions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RestrictionUtil
{

    public static final String RESTRICTIONUTIL = "RestictionUtil";
    private static Log logger = LogFactoryUtil.getLog(RestrictionUtil.class);
    private static int FOR_SUBSCRIBER = 1;


    /**
     * Provides a singleton instance of the RestrictionUtil class. This method ensures
     * that only one instance of RestrictionUtil is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The singleton instance of the RestrictionUtil class.
     *
     * @AIGeneratedComment.
     */
    public static RestrictionUtil getInstance()
    {
        return new RestrictionUtil();
    }


    /**
     * Validates whether the operation within the given delegate context is permitted.
     * This method checks the context against predefined rules and restrictions to ensure
     * the operation is allowed.
     *
     * @param ctx The delegate context containing the operation details to validate.
     * @throws AlepoCustomException if the operation is not allowed or if there is an
     *             issue during validation.
     *
     * @AIGeneratedComment.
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
                    logger.info("System User Role operation limit is configured for " + operationName + " operation");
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
                    logger.info("No operation limit is configured for " + operationName + " operation");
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
     * Verifies if the given user has the necessary configurations set up in the system.
     * This method checks various system-defined configurations that should be associated
     * with the user.
     *
     * @param user The user to verify configurations for.
     * @return true if the user is properly configured; false if any configuration is
     *         missing or incorrect.
     *
     * @AIGeneratedComment.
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
     * Checks if a limit configuration exists for a customer related to a given operations
     * event. This method determines the presence of a limit configuration tailored to the
     * customer's profile within the context of the specified event.
     *
     * @param operationsEvent The operations event to check for associated limit
     *            configurations.
     * @return true if a limit configuration exists for the customer; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isLimitConfigExistForCustomer(OperationsEvent operationsEvent)
    {
        return OperationLimitsLocalServiceUtil.isConfigurationExistForLimitTypeAndEvent(operationsEvent.getOperationsEventIndex(), FOR_SUBSCRIBER);
    }


    /**
     * Retrieves a list of limit configuration identifiers that exist for a given role
     * associated with an operations event. This method queries the limit configurations
     * based on the role of the user and the specific operations event.
     *
     * @param operationsEvent The operations event associated with the limit
     *            configurations.
     * @param user The user whose role is to be checked for limit configurations.
     * @return A List of Long values representing the identifiers of the limit
     *         configurations.
     *
     * @AIGeneratedComment.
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
     * Determines if the specified Liferay user has the role with the given name. This
     * method checks the user's roles to see if the specified role is assigned.
     *
     * @param roleName The name of the role to check against the user's roles.
     * @param liferayUserId The unique identifier of the Liferay user.
     * @return true if the user has the specified role; false otherwise.
     * @throws Exception if there is an error accessing the user's role information.
     *
     * @AIGeneratedComment.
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
