/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * CRM will only process one time freeze fee only in case of prepaid user or real time freeze request for postpaid user. For EOP freeze all charge
 * will be handled by billing only.
 * 
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class ApplyFreezeProcessingFeeProcessor extends RequestProcessorAbstract
{

    private Log logger = LogFactoryUtil.getLog(ApplyFreezeProcessingFeeProcessor.class);


    
    /**
     * @throws AlepoCustomException
     */
    public ApplyFreezeProcessingFeeProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return applyFreezeProcessingFee(ctx);
    }


    /**
     * @param ctx
     * @return
     */
    private DelegateResponse applyFreezeProcessingFee(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
            double oneTimeFreezeCharge = freezeAccountPolicy.getFixedFreezeFee();
            if (subscriber.isPrepaid())
            {
                logger.info("Apply Fixed one time fee for prepaid user.");
                logger.debug("Fixed one time freeze fee : " + oneTimeFreezeCharge);
                applyProcessingFee(subscriber, oneTimeFreezeCharge);
            }
            /*
             * This code is for Postpaid Freeze Now request.
            else
            {
                logger.info("Apply Fixed one time fee for postpaid user.");
                logger.debug("Fixed one time fee : " + oneTimeFreezeCharge);
                DelegateContext chargeCtx = new DelegateContext();
                int oneTimeFreezeGLCode = freezeAccountPolicy.getGlCodeForFixedFreezeFee();
                chargeCtx.setValue("subscriberId", subscriber.getSubscriberId());
                chargeCtx.setValue("GLCode", oneTimeFreezeGLCode);
                chargeCtx.setValue("Charge", oneTimeFreezeCharge);
                chargeCtx.setValue("Remarks", "One time freeze charge.");
                chargeCtx.setOperationCode("postCharge");
                response = DelegateHandler.getInstance().process(chargeCtx);
                if (response.getStatusCode() != 0)
                {
                    logger.error("postCharge response code : " + response.getStatusCode());
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_APPLY_FREEZE_CHARGE, subscriber.getSubscriberId());
                }
                logger.info("Post charge for postpaid user done.");
            }*/
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException | SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Debit the one time freeze charge from prepaid subscriber.
     * 
     * @param subscriber
     * @param oneTimeFreezeCharge
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    private void applyProcessingFee(Subscriber subscriber, double oneTimeFreezeCharge) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberLocalServiceUtil.debitAccount(subscriber, oneTimeFreezeCharge);
    }
}
