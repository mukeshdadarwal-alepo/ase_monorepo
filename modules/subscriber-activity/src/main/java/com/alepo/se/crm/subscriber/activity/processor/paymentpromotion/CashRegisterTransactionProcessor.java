/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.paymentpromotion;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.exception.NoSuchCashRegisterException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.CashRegisterLedgerLocalServiceUtil;
import com.alepo.se.crm.billing.service.CashRegisterLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class CashRegisterTransactionProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CashRegisterTransactionProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public CashRegisterTransactionProcessor() throws AlepoCustomException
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
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        try
        {
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            User user = UserObjectThreadLocal.getObject().getUser();
            if (loggedInAffiliateIndex > 0)
            {
                Long cashRegisterIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("cashRegisterIndex")), 0);
                double amount = GetterUtil.getDouble((String) ctx.getValue("amount"));
                String transactionType = String.valueOf(ctx.getValue("transactionType"));
                String remarks = String.valueOf(ctx.getValue("remarks"));
                String adjustmentType = String.valueOf(ctx.getValue("adjustmentType"));
                CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
                if ("Debit".equalsIgnoreCase(transactionType))
                {
                    if (cashRegister.getCurrentBalance() < amount)
                    {
                        throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALNCE_TO_WITHDRAW_FROM_THIS_TILL,
                                cashRegister.getCashRegisterId());
                    }
                    amount = -amount;
                }
                //
                cashRegister.setCurrentBalance(cashRegister.getCurrentBalance() + amount);
                CashRegisterLocalServiceUtil.updateCashRegister(cashRegister);
                CashRegisterLedgerLocalServiceUtil.logCashRegisterLedger(cashRegister.getPrimaryKey(), amount, transactionType, remarks,
                        adjustmentType, user.getScreenName(), ctx.getOperationCode(), 0, 0, "", 0d);
            }
            else
            {
                throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_OPERATION_ALLOWED_ONLY_FOR_POS_USER);
            }
        }
        catch (NoSuchCashRegisterException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.NO_CASH_REGISTER_NOT_ASSIGNED, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (Exception e)
        {
            logger_.error("Error Occurred while creating cash ledger :" + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        return response;
    }
}
