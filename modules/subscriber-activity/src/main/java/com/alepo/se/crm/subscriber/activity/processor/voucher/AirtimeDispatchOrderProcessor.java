package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;

import org.json.JSONException;


/**
 * @author hussain.rana
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class AirtimeDispatchOrderProcessor extends RequestProcessorAbstract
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
