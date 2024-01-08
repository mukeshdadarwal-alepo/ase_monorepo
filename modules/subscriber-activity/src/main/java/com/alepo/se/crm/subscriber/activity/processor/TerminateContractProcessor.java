/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.billing.BillingExecuteProcessor;
import com.alepo.se.crm.subscriber.activity.porcessor.billing.BillingExecutionFactory;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author KailasChougule
 *
 *         The class TerminateContractProcessor is used to terminate the subscriber contract.
 */
public class TerminateContractProcessor extends RequestProcessor
{

    protected final static Log logger = LogFactoryUtil.getLog(TerminateContractProcessor.class.getName());


    /**
     * @throws AlepoCustomException
     */
    public TerminateContractProcessor() throws AlepoCustomException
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
        DelegateResponse response = getNewResponseObject();
        String remark = "Contract termination";
        try
        {
            String terminateFeesToBePaidStr = StringPool.BLANK;
            if (ctx.containsKey("terminateFeesToBePaid") && ctx.getValue("terminateFeesToBePaid") != null)
            {
                terminateFeesToBePaidStr = ctx.getValue("terminateFeesToBePaid").toString();
            }
            else
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_PAID_TERMINATE_FEES_PARAMETER_MISSING);
            }
            if (StringUtils.isNotBlank(terminateFeesToBePaidStr) && GetterUtil.getDouble(terminateFeesToBePaidStr) >= 0)
            {
                double terminateFeesToBePaid = GetterUtil.getDouble(terminateFeesToBePaidStr);
                int tfFeeGLCode = (ctx.getValue("tfFeeGLCode-1-1") != null) ? GetterUtil.getInteger(ctx.getValue("tfFeeGLCode-1-1").toString()) : 0;
                if (!ctx.containsKey("oldObject"))
                {
                    Subscriber oldSubscriber = (Subscriber) BeanUtils
                            .cloneBean(SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString()));
                    ctx.setValue("oldObject", oldSubscriber);
                }
                if (ctx.containsKey("remark") && ctx.getValue("remark") != null)
                {
            		remark = ctx.getValue("remark").toString();
                }
                
                Subscriber subscriber_ = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                logger.info("ExecuteBilling ADHOCBILL method with 32 billingFunctionCode");
                ctx.setValue("billingFunctionCode", "32");
                ctx.setValue("GLCode", tfFeeGLCode);
                ctx.setValue("ChargeAmount", terminateFeesToBePaid);
                ctx.setValue("Remark", remark);
                ctx.setValue("eventId", "CONTRACT_TERMINATE");
                ctx.setValue("ADHOCBILL", "true");
                ctx.setValue("contractIndex", subscriber_.getContractIndex());
                response = BillingExecuteProcessor.executeBilling(BillingExecutionFactory.ADHOCBILL, ctx);
                if (response.getStatusCode() == 0)
                {
                    try
                    {
                        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
                        subscriber.setContractIndex(0);
                        subscriber.setPurchaseContractDate(null);
                        subscriber.setLastModify(new Date());
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                    catch (NumberFormatException | PortalException | SystemException e)
                    {
                        logger.error("Failed to terminate contract : " + e.getCause());
                        throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED, e,
                                e.getMessage());
                    }
                }
                else
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_TERMINATE_CONTRACT_PROCESS_FAIL);
                }
            }
            else
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_PAID_TERMINATE_FEES_PARAMETER_MISSING);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.debug("Alepo Roll Back exception : " + e.getCause());
            logger_.error(e);
            response.setStatus(ctx.getOperationCode(), e);
        }
        catch (AlepoCustomException aex)
        {
            logger_.debug("Custom exception : " + aex.getCause());
            logger_.error(aex);
            response.setStatus(aex);
        }
        catch (NoSuchSubscriberException noSubExcp)
        {
            logger_.debug("error in fetch : " + noSubExcp.getMessage());
            logger_.error(noSubExcp);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (SystemException sysExcp)
        {
            logger_.debug("error in fetch : " + sysExcp.getMessage());
            logger_.error(sysExcp);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (Throwable e)
        {
            logger_.debug("error in fetch : " + e.getMessage());
            logger_.error(e);
        }
        return response;
    }
}
