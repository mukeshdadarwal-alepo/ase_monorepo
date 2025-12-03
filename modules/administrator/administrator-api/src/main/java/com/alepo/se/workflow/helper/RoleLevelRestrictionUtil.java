package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationLimitsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The RoleLevelRestrictionUtil class is a utility class that provides methods to check
 * role-based access restrictions for various operations within the application. It serves
 * as a central point to manage and enforce role-level security constraints, helping to
 * keep the authorization logic consistent and maintainable.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RoleLevelRestrictionUtil
{

    private Log logger = LogFactoryUtil.getLog(RoleLevelRestrictionUtil.class);
    private static int FOR_SYSTEM_USER_ROLE = 0;


    /**
     * Provides a singleton instance of the RoleLevelRestrictionUtil class. This method
     * ensures that only one instance of the utility class is used throughout the
     * application, which is a common pattern for utility classes that provide a stateless
     * set of functions or a cache of objects.
     *
     * @return An instance of the RoleLevelRestrictionUtil class.
     *
     * @AIGeneratedComment.
     */
    public static RoleLevelRestrictionUtil getInstances()
    {
        return new RoleLevelRestrictionUtil();
    }


    /**
     * Public method to determine if a specific role identified by roleId is allowed to
     * perform the operation described by operationsEvent. It acts as a gateway to enforce
     * role-based access control within the system by throwing an exception when the
     * operation is not permitted.
     *
     * @param ctx The delegate context which provides runtime data for the current
     *            operation.
     * @param operationsEvent The event that encapsulates the operation to be authorized.
     * @param roleId The unique identifier of the role to be checked for permission.
     * @throws AlepoCustomException if the role is not allowed to perform the operation.
     *
     * @AIGeneratedComment.
     */
    public void isAllowed(DelegateContext ctx, OperationsEvent operationsEvent, Long roleId) throws AlepoCustomException
    {
        try
        {
            List<OperationLimits> operationLimitList = OperationLimitsLocalServiceUtil
                    .getListByEventAndRoleId(operationsEvent.getOperationsEventIndex(), roleId);
            if (operationLimitList != null)
            {
                OperationLimits operationLimitObj = operationLimitList.get(0);
                switch (operationLimitObj.getLimitType())
                {
                    case 0 :
                        logger.info("Role is not allowed to perform this operation.");
                        throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.USER_NOT_ALLOWED_TO_PERFORM_OPERATION,
                                operationsEvent.getDisplayEventName());
                    case 1 :
                        logger.info("For this system user role allowed to perform this operation an unlimited time.");
                        break;
                    case 2 :
                        isRoleAllowedToPerformOperation(ctx, operationsEvent, operationLimitObj);
                        break;
                }
            }
        }
        catch (SystemException e)
        {
            logger.trace("No operation limit found for given command.");
        }
    }


    /**
     * Checks if the role associated with the current operation is allowed to perform the
     * given operation. This method evaluates the operation limits against the role's
     * permissions within the context. It is a key part of the authorization mechanism,
     * ensuring that roles with insufficient privileges cannot execute operations beyond
     * their scope.
     *
     * @param ctx The delegate context containing user and role information.
     * @param operationsEvent The event that represents the operation being performed.
     * @param operationLimitObj The object containing the operation limits to be checked
     *            against the role's permissions.
     *
     * @AIGeneratedComment.
     */
    private void isRoleAllowedToPerformOperation(DelegateContext ctx, OperationsEvent operationsEvent, OperationLimits operationLimitObj)
            throws AlepoCustomException
    {
        if (StringUtils.isNotBlank(operationLimitObj.getLimitConfiguration()))
        {
            OperationsHistoryHelper ohHelper = new OperationsHistoryHelper();
            ohHelper.isAllowedToPerformWithLimit(ctx, operationsEvent, operationLimitObj, FOR_SYSTEM_USER_ROLE);
        }
    }
}
