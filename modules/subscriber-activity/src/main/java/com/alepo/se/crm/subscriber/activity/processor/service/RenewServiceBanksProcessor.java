package com.alepo.se.crm.subscriber.activity.processor.service;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_RENEW_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


/**
 * The RenewServiceBanksProcessor class extends the RequestProcessorAbstract to handle the
 * renewal of service banks. It provides the necessary implementation to process renewal
 * requests and manage service bank lifecycles.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RenewServiceBanksProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for RenewServiceBanksProcessor. Initializes the processor and ensures
     * that it is ready to handle requests. It may throw an AlepoCustomException if there
     * is a problem during initialization.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public RenewServiceBanksProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response based on the context
     * provided. This method is the core of the request handling logic, determining the
     * flow and execution of business rules.
     *
     * @param ctx The DelegateContext containing the necessary information to process the
     *            request.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
            long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
            long serviceOptionIndex = GetterUtil.getLong(ctx.getStringValue("serviceOptionIndex"));
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
            String startDate = ctx.getStringValue("billingDate");
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date endDate = BillingPolicyLocalServiceUtil.getEndDate(subscriber.getBillingPolicyIndex(), serviceOptions, subscriber.getStartDate(),
                    dateFormat.parse(startDate));
            logger_.info("Service valid upto :" + endDate);
            ServiceBankFacade.getInstance().allocationServiceRenewBanks(servicesTransactionIndex, subscriber, serviceOptions, endDate);
            BankInstancesLocalServiceUtil.updateAccumulatedUsage(subscriberIndex);
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex);
            ServiceFacade.getInstance(ctx.getOperationCode()).resetAllSubscriberAndServiceTokens(subscriber, serviceTransaction);
            if (ctx.containsKey(Subscriber.class.getName()))
            {
                ctx.setValue("newObject", ctx.getValue(Subscriber.class.getName()));
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), e));
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
        }
        catch (ParseException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_RENEW_SERVICE);
        }
        return response;
    }
}
