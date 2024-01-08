package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class RefillAccountByOfferProcessor is used to refill the subscriber's account by using offers.
 */
public class GiftCreditProcessor extends RequestProcessor
{

    /**
     * Instantiates a new offer refill account processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public GiftCreditProcessor() throws AlepoCustomException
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
        	GiftCreditFacade facade = new GiftCreditFacade(ctx.getOperationCode());
            try {
				response = facade.giftCredit(ctx);
				if(StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1")){
					ctx.setValue("response",response);
					response = new RecurringGiftTransferProcessor().processRequest(ctx);
				}
			} catch (NumberFormatException | PortalException | SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatus(e);
        }
        return response;
    }
}
