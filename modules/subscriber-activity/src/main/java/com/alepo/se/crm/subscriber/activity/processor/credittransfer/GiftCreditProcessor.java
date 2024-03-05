package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class RefillAccountByOfferProcessor is used to refill the subscriber's account by
 * using offers.
 */
@Component(service = RequestProcessorAbstract.class)
public class GiftCreditProcessor extends RequestProcessorAbstract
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
            try
            {
                response = facade.giftCredit(ctx);
                if (StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1"))
                {
                    ctx.setValue("response", response);
                    response = new RecurringGiftTransferProcessor().processRequest(ctx);
                }
            }
            catch (NumberFormatException | PortalException | SystemException e)
            {
                // TODO Auto-generated catch block
                logger_.error("Error occurred: "+e.getMessage());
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
