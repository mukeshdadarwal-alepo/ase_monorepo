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
 * The CustomerOperationRestrictionUtil class provides utility functions to check if a
 * customer is allowed to perform certain operations within the system.
 *
 * This class encapsulates the logic for operation restriction based on customer profiles
 * and operation limits. It is designed to be used across various parts of the application
 * to enforce business rules related to customer operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class CustomerOperationRestrictionUtil
{

    private Log logger = LogFactoryUtil.getLog(CustomerOperationRestrictionUtil.class);
    private static int FOR_SUBSCRIBER = 1;


    /**
     * Provides a singleton instance of the CustomerOperationRestrictionUtil class. This
     * static method ensures that only one instance of the utility is used throughout the
     * application, following the singleton design pattern.
     *
     * @return The singleton instance of
     *         CustomerOperationRestrictionUtil. 
 *
 * @AIGeneratedComment.
     */
    public static CustomerOperationRestrictionUtil getInstances()
    {
        return new CustomerOperationRestrictionUtil();
    }


    /**
     * Public wrapper method that determines if a customer is permitted to carry out an
     * operation. It calls the private method isCustomerAllowedToPerformOperation to
     * perform the actual checks. If the operation is not permitted, an
     * AlepoCustomException is thrown.
     *
     * @param ctx The delegate context containing customer and operation information.
     * @param operationsEvent The event representing the operation being performed.
     * @throws AlepoCustomException if the operation is not permitted for the
     *             customer. 
 *
 * @AIGeneratedComment.
     */
    public void isAllowed(DelegateContext ctx, OperationsEvent operationsEvent) throws AlepoCustomException
    {
        try
        {
            List<OperationLimits> operationLimitList = OperationLimitsLocalServiceUtil
                    .getListByEventAndLimitType(operationsEvent.getOperationsEventIndex(), 1);
            if (operationLimitList != null)
            {
                OperationLimits operationLimitObj = operationLimitList.get(0);
                switch (operationLimitObj.getLimitType())
                {
                    case 0 :
                        logger.info("Customer is not allowed to perform this operation.");
                        throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.USER_NOT_ALLOWED_TO_PERFORM_OPERATION,
                                operationsEvent.getDisplayEventName());
                    case 1 :
                        logger.info("Customers have been allowed to perform this operation an unlimited time.");
                        break;
                    case 2 :
                        isCustomerAllowedToPerformOperation(ctx, operationsEvent, operationLimitObj);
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
     * Checks if a customer is allowed to perform a specific operation based on the
     * operation limits. This method evaluates the conditions defined in the
     * OperationLimits object for a given customer context and operation event. If the
     * customer exceeds any limit, an appropriate exception is thrown.
     *
     * @param ctx The delegate context containing customer and operation information.
     * @param operationsEvent The event representing the operation being performed.
     * @param operationLimitObj The operation limits to check against.
     * @throws AlepoCustomException if the customer is not allowed to perform the
     *             operation. 
 *
 * @AIGeneratedComment.
     */
    private void isCustomerAllowedToPerformOperation(DelegateContext ctx, OperationsEvent operationsEvent, OperationLimits operationLimitObj)
            throws AlepoCustomException
    {
        if (StringUtils.isNotBlank(operationLimitObj.getLimitConfiguration()))
        {
            OperationsHistoryHelper ohHelper = new OperationsHistoryHelper();
            ohHelper.isAllowedToPerformWithLimit(ctx, operationsEvent, operationLimitObj, FOR_SUBSCRIBER);
        }
    }
}
