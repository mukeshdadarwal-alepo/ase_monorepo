package com.alepo.se.crm.subscriber.activity.processor.paymentpromotion;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.exception.NoSuchCashRegisterException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.model.CashRegisterAudit;
import com.alepo.se.crm.billing.service.CashRegisterAuditLocalServiceUtil;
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
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;


/**
 * The CashRegisterAuditProcessor class is responsible for auditing cash register
 * transactions.
 *
 * It extends RequestProcessorAbstract to process audit requests and ensures compliance
 * with financial regulations. This class may interact with transaction logs, generate
 * audit reports, and flag discrepancies for review.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CashRegisterAuditProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CashRegisterAuditProcessor.class);


    /**
     * Constructs a new CashRegisterAuditProcessor and initializes any required resources.
     * Throws an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an issue during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public CashRegisterAuditProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a delegate response.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
                            .createCashRegisterAudit(CounterLocalServiceUtil.increment(CashRegisterAudit.class.getName()));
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
