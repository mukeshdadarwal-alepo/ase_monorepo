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


/**
 * The SetBankBalanceToZeroProcessor class extends the RequestProcessorAbstract to provide
 * specific implementations for setting bank balances to zero as part of a financial
 * transaction or batch operation. It encapsulates the logic required to safely reset
 * account balances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SetBankBalanceToZeroProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SetBankBalanceToZeroProcessor. Initializes the processor and may
     * throw an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public SetBankBalanceToZeroProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes incoming requests and returns a response. This method acts as a central
     * point for handling all types of requests within the SetBankBalanceToZeroProcessor.
     *
     * @param ctx The delegate context containing request data and environmental
     *            information.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Stores the state of old bank instances before a rollover operation. This method is
     * typically called to preserve the previous state of bank instances in case a
     * rollback is necessary after a transactional operation.
     *
     * @param ctx The delegate context containing environmental data for the operation.
     * @param servicesTransactionIndex The index of the transaction associated with the
     *            rollover.
     *
     * @AIGeneratedComment.
     */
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
