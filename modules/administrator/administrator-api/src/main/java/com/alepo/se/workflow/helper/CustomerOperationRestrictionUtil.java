/**
 * 
 */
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
 * @author kailas.chougule
 *
 */
public class CustomerOperationRestrictionUtil
{

    /** The LOGGER. */
    private Log logger = LogFactoryUtil.getLog(CustomerOperationRestrictionUtil.class);
    /** For end subscriber limit type value */
    private static int FOR_SUBSCRIBER = 1;


    public static CustomerOperationRestrictionUtil getInstances()
    {
        return new CustomerOperationRestrictionUtil();
    }


    /**
     * This method check the current operation is allowed or not on the basis of below
     * criteria.
     * 
     * @see 0 : Is not permitted to perform this operation.
     * @see 1 : Can perform this operation any number of times.
     * @see 2 : Can perform this operations with limits.
     * 
     * @param ctx
     * @param operationsEvent
     * @throws AlepoCustomException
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
     * This method check the limit configuration is available for CUSTOMER or not and if
     * it is available then call the role operations counts.
     * 
     * @param ctx
     * @param operationsEvent
     * @param operationLimitObj
     * @throws AlepoCustomException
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
