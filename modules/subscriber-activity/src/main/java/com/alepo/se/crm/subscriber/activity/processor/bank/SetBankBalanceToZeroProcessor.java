package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;


@Component(service = RequestProcessorAbstract.class)
public class SetBankBalanceToZeroProcessor extends RequestProcessorAbstract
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
            ServiceBankFacade.getInstance()
                    .restServiceBankBalance(ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex));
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


    public void storeOldBankInstancesForRollover(DelegateContext ctx, long servicesTransactionIndex)
            throws PortalException, SystemException, IllegalAccessException, InstantiationException, InvocationTargetException, NoSuchMethodException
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
