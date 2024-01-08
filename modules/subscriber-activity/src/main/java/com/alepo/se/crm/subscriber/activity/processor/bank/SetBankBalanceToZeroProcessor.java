package com.alepo.se.crm.subscriber.activity.processor.bank;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class SetBankBalanceToZeroProcessor extends RequestProcessor
{

    public SetBankBalanceToZeroProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        try
        {
            storeOldBankInstancesForRollover(ctx, servicesTransactionIndex);
            ServiceBankFacade.getInstance().restServiceBankBalance(
                    ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex));
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_BANK_BALANCE);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_BANK_BALANCE);
        }
        catch (Throwable e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
            logger_.error(e);
        }
        return response;
    }


    public void storeOldBankInstancesForRollover(DelegateContext ctx, long servicesTransactionIndex) throws PortalException, SystemException,
            IllegalAccessException, InstantiationException, InvocationTargetException, NoSuchMethodException
    {
        int serviceOptionIndex = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex).getServiceOptionIndex();
        List<Long> bankInstanceIndices = ServiceTransactionsBankMappingLocalServiceUtil.getBankInstanceIndices(servicesTransactionIndex);
        logger_.debug("Old BankInstance indexes -- " + bankInstanceIndices.toString());
        List<BankInstances> oldBankInstancesList = new ArrayList<BankInstances>();
        for (long bankIndex : bankInstanceIndices)
        {
            BankInstances bankInstances = BankInstancesLocalServiceUtil.getBankInstances(bankIndex);
            bankInstances = (BankInstances) BeanUtils.cloneBean(bankInstances);
            oldBankInstancesList.add(bankInstances);
        }
        logger_.debug("oldBankInstancesList :: " + oldBankInstancesList.toString());
        ctx.setValue("oldBankInstancesList", oldBankInstancesList);
        ctx.setValue("serviceOptionIndexForRollover", serviceOptionIndex);
    }
}
