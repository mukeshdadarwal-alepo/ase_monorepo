package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.crm.billing.model.InstalmentCharge;
import com.alepo.se.crm.billing.service.InstalmentChargeLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * Represents a specialized request processor for handling pending setup fees.
 *
 * This class extends the RequestProcessorAbstract to provide functionality specific to
 * the management and processing of setup fees that have not yet been finalized. It
 * typically interacts with billing and payment systems to ensure accurate handling of
 * these fees.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PendingSetupFee extends RequestProcessorAbstract
{

    private static int SETUP_FEE_CHARGE_TYPE = 11;


    /**
     * Constructor for PendingSetupFee. Initializes a new instance of PendingSetupFee
     * which is responsible for managing the setup fees that are pending. It throws an
     * exception if the initialization fails due to system or configuration issues.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public PendingSetupFee() throws Exception
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes the delegate request using the provided context. This method handles the
     * core logic for processing requests in the system. It uses the context information
     * to perform the necessary actions and returns the result as a DelegateResponse.
     *
     * @param ctx The DelegateContext containing information for processing the request.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String subscriberId = ctx.getValue("subscriberId").toString();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        double balanceSetupFee = 0d;
        Map<String, String> parameterMap = new ConcurrentHashMap<String, String>();
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil
                    .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            for (ServicesTransactions servicesTransaction : servicesTransactions)
            {
                balanceSetupFee = 0d;
                long ServiceOptionIndex = servicesTransaction.getServiceOptionIndex();
                List<InstalmentCharge> instalmentCharge = InstalmentChargeLocalServiceUtil.getBalanceSetupFee(subscriber.getSubscriberIndex(),
                        subscriber.getProductIndex(), ServiceOptionIndex, SETUP_FEE_CHARGE_TYPE);
                for (InstalmentCharge BalanceSetupFee : instalmentCharge)
                {
                    if (BalanceSetupFee.getBilled() == 0)
                    {
                        balanceSetupFee = balanceSetupFee + BalanceSetupFee.getCharge();
                    }
                }
                ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
                if (balanceSetupFee > 0d)
                {
                    parameterMap.put("serviceOptionName_" + ServiceOptions.getServiceOptionName(), String.valueOf(balanceSetupFee));
                }
            }
            mapObj.add(parameterMap);
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.error("Error occurred no such subscriber exist with given info: " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
