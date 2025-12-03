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
 * The AirtimeDispatchOrderProcessor class is responsible for processing airtime dispatch
 * orders. It extends RequestProcessorAbstract to inherit common request processing
 * capabilities, and it implements additional logic specific to airtime order dispatching.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AirtimeDispatchOrderProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new AirtimeDispatchOrderProcessor with the given configuration
     * parameters. It initializes the processor with necessary settings that are required
     * for processing orders.
     *
     * @param configurationParams The configuration parameters required to set up the
     *            processor.
     * @throws AlepoCustomException If there is an issue with the configuration parameters
     *             or initialization.
     *
     * @AIGeneratedComment.
     */
    public AirtimeDispatchOrderProcessor(String configurationParams) throws AlepoCustomException
    {
        super(configurationParams, false);
    }


    /**
     * Processes an incoming request and generates a response based on the given
     * DelegateContext. The method implements the business logic to handle the specific
     * details of the request and to produce an appropriate response.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return The processed response encapsulated in a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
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
