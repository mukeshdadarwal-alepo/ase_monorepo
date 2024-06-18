package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The class RefillAccountByOfferProcessor is used to refill the subscriber's account by
 * using offers.
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillAccountByOfferProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new offer refill account processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public RefillAccountByOfferProcessor() throws AlepoCustomException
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
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            boolean isPrepaid = subscriber.isPrepaid();
            double mainwalletbalance = subscriber.getUserPaymentBalance();
            List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
            if (isPrepaid && !walletBanks.isEmpty())
            {
                mainwalletbalance =subscriber.fetchWalletBalance();
                ctx.setValue("MAINWALLETBALANCE", mainwalletbalance);
                logger_.info("MAINWALLETBALANCE"+mainwalletbalance);
            }
            RefillAccountFacade facade = new RefillAccountFacade(ctx.getOperationCode());
            response = facade.refillByOfferID(ctx);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatus(e);
        }
        catch(SystemException|PortalException e) {
            logger_.error("Error while refilling with offers " + e);
        }
        return response;
    }
}
