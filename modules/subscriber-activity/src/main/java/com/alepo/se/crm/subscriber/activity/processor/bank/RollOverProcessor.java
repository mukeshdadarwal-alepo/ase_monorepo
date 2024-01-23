package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;


@Component(service = RequestProcessorAbstract.class)
public class RollOverProcessor extends RequestProcessorAbstract
{

    public RollOverProcessor() throws AlepoCustomException
    {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        long serviceOptionIndex = GetterUtil.getLong(ctx.getStringValue("serviceOptionIndexForRollover"));
        try
        {
            @SuppressWarnings("unchecked")
            List<BankInstances> bankInstances = (List<BankInstances>) ctx.getValue("oldBankInstancesList");
            for (BankInstances bankInstance : bankInstances)
            {
                logger_.debug("Old BankInstances -- " + bankInstance.toString());
                Double rolledoverBalance = BankInstancesLocalServiceUtil.getRollOveredBanks(bankInstance, serviceOptionIndex);
                logger_.debug("Rollovered Balance -- " + rolledoverBalance);
                BankInstances newBankInstances = BankInstancesLocalServiceUtil.getBankInstances(bankInstance.getBankInstanceIndex());
                logger_.debug("Balance before rollover  -- " + newBankInstances.getBalance());
                newBankInstances.setBalance(newBankInstances.getBalance() + rolledoverBalance);
                UserBankLogLocalServiceUtil.addUserBankLog(newBankInstances.getCrmSystemId(), rolledoverBalance,
                        newBankInstances.getBankTypeIndex(), "credit", "On Renewal rollover value");
                BankInstancesLocalServiceUtil.updateBankInstances(newBankInstances);
                //adding userBankLog
               
            }
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
        catch (Throwable e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ROLLOVER_BALANCE);
        }
        return response;
    }
}
