package com.alepo.delegate.processor.voucher;

import org.json.JSONException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.delegate.processor.base.SubscriberActivityErrorKeys;
import com.alepo.product.ase.model.Affiliates;
import com.liferay.portal.SystemException;


/**
 * @author hussain.rana
 *
 */
public class AirtimeDispatchOrderProcessor extends RequestProcessor
{

    public AirtimeDispatchOrderProcessor(String configurationParams) throws AlepoCustomException
    {
        super(configurationParams, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        DispatchOrderFacade facade = DispatchOrderFacade.getInstance();
        try
        {
            Affiliates affiliate = facade.fetchAffiliateFromContext(ctx);
            if (affiliate != null)
            {
                DispatchOrderFacade.getInstance().checkAndCreateDispatchOrder(ctx, affiliate);
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), "Affiliate record not found");
            }
            facade.setPCOfferIdinContext(getConfigurationParamName(), ctx);
        }
        catch (SystemException | JSONException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatusKey(operation, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatus(e);
        }
        return response;
    }
}
