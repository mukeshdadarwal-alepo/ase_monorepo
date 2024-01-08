/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberAccount;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.SubscriberAccountLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.AdminErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.alepo.utils.AjaxHelper;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class GetSubscriberColumnValueProcessor is used to fetch the subscriber column information.
 * 
 */
public class GetSubscriberColumnValueProcessor extends RequestProcessorAbstract
{

    /**
	 * Instantiates a new subscriber column value processor.
	 *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public GetSubscriberColumnValueProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            Subscriber subscriber = null;
            SubscriberDetail subscriberDetail = null;
            SubscriberAccount subscriberAccount = null;
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriber = (Subscriber) SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            else if (ctx.containsKey("subscriberId"))
            {
                subscriber = (Subscriber) SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
                subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            }
            if (ctx.containsKey("fieldName"))
            {
                Object requiredValue = null;
                String entityColumn = (String) ctx.getValue("fieldName");
                if (entityColumn.equalsIgnoreCase("balance"))
                {
                    requiredValue = subscriber.fetchBalance();
                }
                else if (entityColumn.equalsIgnoreCase("walletBalance"))
                {
                    requiredValue = subscriber.fetchWalletBalance();
                }
                else if (entityColumn.equalsIgnoreCase("totalBalanceWithMaxDebt"))
                {
                    requiredValue = subscriber.fetchTotalBalanceWithMaxDebt();
                }
                else
                {
                    Map<String, Method> subscriberMethods = AjaxHelper.getGetterMethods(Subscriber.class);
                    Map<String, Method> subscriberDetailsMethods = AjaxHelper.getGetterMethods(SubscriberDetail.class);
                    Method callingMethod = subscriberMethods.get(entityColumn);
                    if (callingMethod == null)
                    {
                        logger_.info("Column not found in Sunscriber entity." + entityColumn);
                        callingMethod = subscriberDetailsMethods.get(entityColumn);
                        if (callingMethod != null)
                        {
                            requiredValue = callingMethod.invoke(subscriberDetail, null);
                            logger_.info("Column found in Sunscriber detail entity." + requiredValue);
                        }
                    }
                    else
                    {
                        requiredValue = callingMethod.invoke(subscriber, null);
                        logger_.info("Column found in Sunscriber entity." + requiredValue);
                    }
                }
                delegateResponse.setValue(entityColumn, String.valueOf(requiredValue));
                delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
            }
            else
            {
                delegateResponse.setStatus(new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING));
            }
            subscriberAccount = SubscriberAccountLocalServiceUtil
                    .getSubscriberAccountBySubscriberIndex(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            if (subscriberAccount == null)
            {
                delegateResponse.setValue("newSubscriberAccount", "true");
            }
            else
            {
                delegateResponse.setValue("newSubscriberAccount", "false");
                delegateResponse.setValue("accountHoldersName", subscriberAccount.getAccountHoldersName());
                delegateResponse.setValue("directDebitStatus", subscriberAccount.getStatus());
                delegateResponse.setValue("accountNumber", subscriberAccount.getAccountNumber());
                delegateResponse.setValue("accountType", subscriberAccount.getAccountType());
                delegateResponse.setValue("bankName", subscriberAccount.getBankName());
                delegateResponse.setValue("branchCode", subscriberAccount.getBranchCode());
                delegateResponse.setValue("branchAddress", subscriberAccount.getBranchAddress());
            }
        }
        catch (PortalException portExcp)
        {
            logger_.error(portExcp);
            logger_.debug(portExcp.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException sysExcp)
        {
            logger_.error(sysExcp);
            logger_.debug(sysExcp.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (AlepoCustomException alpExcp)
        {
            logger_.error(alpExcp);
            logger_.debug(alpExcp.getMessage());
            delegateResponse.setStatus(alpExcp);
        }
        catch (IllegalArgumentException illArg)
        {
            logger_.error(illArg);
            logger_.debug(illArg.getMessage());
            delegateResponse.setStatus(
                    new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArg, illArg.getMessage()));
        }
        catch (IllegalAccessException illAcc)
        {
            logger_.error(illAcc);
            logger_.debug(illAcc.getMessage());
            delegateResponse.setStatus(
                    new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illAcc, illAcc.getMessage()));
        }
        catch (InvocationTargetException invoTarget)
        {
            logger_.error(invoTarget);
            logger_.debug(invoTarget.getMessage());
            delegateResponse.setStatus(new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_INVALID_PARAMETER_VALUE, invoTarget,
                    invoTarget.getMessage()));
        }
        catch (Exception exp)
        {
            logger_.error(exp);
            logger_.debug(exp.getMessage());
            delegateResponse.setStatus(new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR, exp, exp.getMessage()));
        }
        return delegateResponse;
    }
}
