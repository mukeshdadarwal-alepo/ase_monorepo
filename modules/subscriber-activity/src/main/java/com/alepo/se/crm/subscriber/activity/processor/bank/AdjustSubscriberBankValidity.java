package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


/**
 * The class AdjustSubscriberBankValidity is used to adjust the bank validity of a
 * subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class AdjustSubscriberBankValidity extends RequestProcessorAbstract
{

    public AdjustSubscriberBankValidity() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            String bankName = String.valueOf(ctx.getValue("bankName"));
            String transactionType = GetterUtil.getString(String.valueOf(ctx.getValue("transactionType")));
            String durationOption = GetterUtil.getString(String.valueOf(ctx.getValue("DurationOption")));
            String duration = GetterUtil.getString(String.valueOf(ctx.getValue("Duration")));
            RefillBank refillBank = new RefillBank();
            RefillFacade refillFacade = new RefillFacade();
            refillFacade.setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
            Map<String, String> serviceIdentifiers = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            List<String> identifierList = Arrays.asList(serviceIdentifiers.get(refillBank.getServiceIdentifierName()).split(","));
            if (!(identifierList.contains(refillBank.getServiceIdentifierValue())))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_SERVICEIDENTIFIER);
            }
            ServiceBankFacade.getInstance().adjustBankValidity(subscriber.getSubscriberIndex(), bankName, transactionType, durationOption, duration,
                    refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_ADJUST_BANK_VALIDITY, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_ADJUST_BANK_VALIDITY, e.getMessage());
        }
        catch (ParseException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_ADJUST_BANK_VALIDITY, e.getMessage());
        }
        return response;
    }
}
