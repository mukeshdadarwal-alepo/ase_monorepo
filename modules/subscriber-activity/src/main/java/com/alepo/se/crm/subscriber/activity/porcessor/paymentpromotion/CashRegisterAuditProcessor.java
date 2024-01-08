/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.paymentpromotion;

import java.util.Date;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchCashRegisterException;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.CashRegister;
import com.alepo.product.ase.model.CashRegisterAudit;
import com.alepo.product.ase.service.CashRegisterAuditLocalServiceUtil;
import com.alepo.product.ase.service.CashRegisterLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.AdminErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.counter.service.persistence.CounterUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.model.User;
import com.liferay.portal.security.auth.UserObjectThreadLocal;


/**
 * @author alepo
 *
 */
public class CashRegisterAuditProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(CashRegisterAuditProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public CashRegisterAuditProcessor() throws AlepoCustomException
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
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        try
        {
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            User user = UserObjectThreadLocal.getObject().getUser();
            if (loggedInAffiliateIndex > 0)
            {
                Long cashRegisterIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("cashRegisterIndex")), 0);
                int status = GetterUtil.getInteger(String.valueOf(ctx.getValue("status")));
                CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
                if (status == 1)
                {
                    logger.debug("Add CashRegisterAudit");
                    CashRegisterAudit cashRegisterAudit = CashRegisterAuditLocalServiceUtil
                            .createCashRegisterAudit(CounterUtil.increment(CashRegisterAudit.class.getName()));
                    cashRegisterAudit.setBalanceDifference(0d);
                    cashRegisterAudit.setCashRegisterId(cashRegister.getCashRegisterId());
                    cashRegisterAudit.setUpdatedBy(user.getScreenName());
                    cashRegisterAudit.setCloseBalance(0d);
                    cashRegisterAudit.setOpenBalance(cashRegister.getCurrentBalance());
                    if (ctx.containsKey("remarks"))
                    {
                        cashRegisterAudit.setRemarks(String.valueOf(ctx.getValue("remarks")));
                    }
                    else
                    {
                        cashRegisterAudit.setRemarks("Open");
                    }
                    cashRegisterAudit.setStartDate(new Date());
                    cashRegisterAudit.setStatus(0);
                    CashRegisterAuditLocalServiceUtil.addCashRegisterAudit(cashRegisterAudit);
                }
                else
                {
                    logger.debug("update CashRegisterAudit");
                    CashRegisterAudit cashRegisterAudit = CashRegisterAuditLocalServiceUtil
                            .getByCashRegisterIdAndStatus(cashRegister.getCashRegisterId(), 0);
                    if (cashRegisterAudit != null)
                    {
                        cashRegisterAudit.setBalanceDifference(GetterUtil.getDouble(String.valueOf(ctx.getValue("balanceDifference"))));
                        cashRegisterAudit.setCashRegisterId(cashRegister.getCashRegisterId());
                        cashRegisterAudit.setUpdatedBy(user.getScreenName());
                        cashRegisterAudit.setCloseBalance(cashRegister.getCurrentBalance());
                        if (ctx.containsKey("remarks"))
                        {
                            cashRegisterAudit.setRemarks(String.valueOf(ctx.getValue("remarks")));
                        }
                        else
                        {
                            cashRegisterAudit.setRemarks("Close");
                        }
                        cashRegisterAudit.setCloseTime(ctx.getDateStamp());
                        cashRegisterAudit.setStatus(1);
                        cashRegisterAudit.setIsVerified(GetterUtil.getBoolean(String.valueOf(ctx.getValue("amountVerification"))));
                    }
                }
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
