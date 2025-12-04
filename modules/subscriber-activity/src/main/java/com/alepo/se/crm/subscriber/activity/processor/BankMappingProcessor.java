package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the processing of bank mapping requests.
 *
 * The BankMappingProcessor class extends the functionality of RequestProcessorAbstract to
 * provide specific implementations for handling bank mapping logic. It deals with the
 * intricacies of mapping bank instances to subscriptions and service transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BankMappingProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for BankMappingProcessor. Initializes a new instance of the
     * BankMappingProcessor class, setting up necessary configurations and resources. It
     * may throw an AlepoCustomException if the initialization process encounters any
     * issues that prevent the processor from being ready to use.
     *
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public BankMappingProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is the core of
     * the request handling logic, where the context of the request is analyzed and
     * processed to generate an appropriate response. It operates within the scope of
     * protected access, meaning it can be accessed by subclasses and within the same
     * package.
     *
     * @param ctx The context of the delegate request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        if (!ctx.containsKey("subscriptionIndex") || !ctx.containsKey("serviceTransactionIndex"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                    "subscriptionIndex/serviceTransactionIndex");
            return response;
        }
        try
        {
            long subscriptionIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIndex"));
            long serviceTransactionIndex = GetterUtil.getLong((String) ctx.getValue("serviceTransactionIndex"));
            mapBankInstanceIndexes(subscriptionIndex, serviceTransactionIndex);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException alepoException)
        {
            response.setStatus(alepoException);
        }
        return response;
    }


    /**
     * Maps the bank instance indexes for a given subscription and service transaction.
     * This method is used internally to associate the correct bank instance with the
     * provided subscription index and service transaction index. It throws an
     * AlepoCustomException if the mapping process fails.
     *
     * @param subscriptionIndex The index of the subscription to map.
     * @param serviceTransactionIndex The index of the service transaction to map.
     * @throws AlepoCustomException If the mapping cannot be completed due to a custom
     *             business logic constraint.
     *
     * @AIGeneratedComment.
     */
    private void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex) throws AlepoCustomException
    {
        try
        {
            BankInstancesLocalServiceUtil.mapBankInstanceIndexes(subscriptionIndex, serviceTransactionIndex);
        }
        catch (PortalException exception)
        {
            logger_.error(exception);
            throw new AlepoCustomException(RatingErrorKeys.KEY_FAIL_TO_UPDATE_BANKMAPPING, exception.getMessage());
        }
        catch (SystemException exception)
        {
            logger_.error(exception);
            throw new AlepoCustomException(RatingErrorKeys.KEY_FAIL_TO_UPDATE_BANKMAPPING, exception.getMessage());
        }
    }
}
