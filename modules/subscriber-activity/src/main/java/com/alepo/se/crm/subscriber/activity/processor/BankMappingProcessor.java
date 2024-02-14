/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class BankMappingProcessor is used to manage and map the subscriber's bank details.
 */
@Component(service = RequestProcessorAbstract.class)
public class BankMappingProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new bank mapping processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public BankMappingProcessor() throws AlepoCustomException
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
     * Maps the bank instance indexes.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param subscriptionIndex the subscription index
     * @throws AlepoCustomException the alepo custom exception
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
