/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberAccountLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

import org.osgi.service.component.annotations.Component;



/**
 * The class GetSubscriberColumnValueProcessor is used to fetch the subscriber column
 * information.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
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
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
                            requiredValue = callingMethod.invoke(subscriberDetail);
                            logger_.info("Column found in Sunscriber detail entity." + requiredValue);
                        }
                    }
                    else
                    {
                        requiredValue = callingMethod.invoke(subscriber);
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
