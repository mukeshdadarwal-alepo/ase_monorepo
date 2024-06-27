package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.billing.BillingExecuteProcessor;
import com.alepo.se.crm.subscriber.activity.processor.billing.BillingExecutionFactory;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The TerminateContractProcessor class is responsible for processing contract termination
 * requests. It extends the RequestProcessorAbstract to inherit common request processing
 * capabilities and implements the specific logic required to terminate contracts in a
 * system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TerminateContractProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(TerminateContractProcessor.class.getName());


    /**
     * Constructor for TerminateContractProcessor. Initializes the processor and can throw
     * a custom exception if the initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an error during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public TerminateContractProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and produces a response based on the delegate
     * context provided. This method encapsulates the business logic for handling specific
     * types of requests within the system.
     *
     * @param ctx The delegate context containing request data and environment
     *            information.
     * @return The processed response encapsulating the result of the request handling.
     *
     * @AIGeneratedComment.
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
