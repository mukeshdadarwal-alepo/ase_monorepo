package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.listener.rollback.RollBackUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The BillingExecuteProcessor class is responsible for executing billing commands.
 *
 * It extends the RequestProcessorAbstract class to process billing-related requests. The
 * class provides functionality to initialize with specific configurations and to process
 * requests based on the delegate context provided.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BillingExecuteProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(BillingExecuteProcessor.class.getName());


    /**
     * Constructor for BillingExecuteProcessor that initializes with the specified
     * configuration parameter.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public BillingExecuteProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException("", BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes an incoming request within the given delegate context.
     *
     * @param ctx The DelegateContext containing request data and environmental
     *            information.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return BillingExecuteProcessor.executeBilling(getConfigurationParamName(), ctx);
    }


    /**
     * Executes a billing command based on the given string command and context.
     *
     * @param commandToExecute The billing command to be executed.
     * @param ctx The context in which the command should be executed, containing
     *            environmental data.
     * @return A DelegateResponse object representing the outcome of the execution.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse executeBilling(String commandToExecute, DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            logger.info("In Billing ");
            if (ctx.containsKey("skipBilling"))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                logger.info("Skipping Billing");
                return response;
            }
            logger.info(" Not Skipping Billing");
            BillingResponse billingReturnCode = BillingExecutionFactory.getInstance().executeBilling(commandToExecute, ctx);
            if (billingReturnCode.getStatusCode() == 0)
            {
                if ("fetchadvancepayments".equals(commandToExecute))
                {
                    logger.info("Success to fetch advance payment");
                    ctx.setValue("fetchadvancepayments", billingReturnCode.getStatusMessage());
                }
                else if ("proformabill".equals(commandToExecute))
                {
                    response.setValue("proformabill", billingReturnCode.getStatusMessage());
                }
                else if ("proformainvoice".equals(commandToExecute))
                {
                    response.setValue("proformainvoice", billingReturnCode.getStatusMessage().trim());
                }
                else if ("cancelinvoice".equals(commandToExecute))
                {
                    response.setValue(commandToExecute, billingReturnCode.getStatusMessage());
                }
                else if ("generateinvoice".equals(commandToExecute))
                {
                    response.setValue(commandToExecute, billingReturnCode.getStatusMessage());
                }
                else if ("regenerateinvoice".equals(commandToExecute))
                {
                    response.setValue(commandToExecute, billingReturnCode.getStatusMessage());
                }
                logger.info("Billing response : " + billingReturnCode.getStatusMessage());
                if (StringUtils.isNotEmpty(billingReturnCode.getStatusMessage()) && billingReturnCode.getStatusMessage().contains("InvoiceIndex="))
                {
                    try
                    {
                        ctx.setValue("billIndex", billingReturnCode.getStatusMessage().split("=")[1]);
                    }
                    catch (Exception e)
                    {
                        logger.warn(e);
                    }
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                if (ctx.containsKey(Subscriber.class.getName()))
                {
                    ctx.setValue("newObject", ctx.getValue(Subscriber.class.getName()));
                }
            }
            else
            {
                if (PipelineOperationsConstants.SCHEDULEDUNFREEZEJOB.equals(ctx.getOperationCode()))
                {
                    new RollBackUtil().rollBackFreezeRequest(ctx);
                }
                if ((PipelineOperationsConstants.GENERATEINVOICE.equals(ctx.getOperationCode())
                        || PipelineOperationsConstants.CANCELINVOICE.equals(ctx.getOperationCode())
                        || PipelineOperationsConstants.REGENERATEINVOICE.equals(ctx.getOperationCode()))
                        && StringUtils.isNotBlank(billingReturnCode.getStatusMessage()))
                {
                    response.setStatusKey(ctx.getOperationCode(), billingReturnCode.getStatusMessage());
                }
                else if (StringUtils.isNotBlank(billingReturnCode.getStatusMessage()))
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED,
                            billingReturnCode.getStatusMessage());
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED,
                            "Status Code : " + billingReturnCode.getStatusCode());
                }
            }
        }
        catch (AlepoCustomException exception)
        {
            exception.printStackTrace();
            logger.error(exception.getMessage());
            response.setValue(BasicErrorCodes.FAILURE_REASON_KEY, exception.getErrorMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED, exception.getErrorMessage());
        }
        catch (NoSuchSubscriberException e)
        {
            logger.warn("No such subscriber exist with given info: " + e.getMessage());
            response.setValue(BasicErrorCodes.FAILURE_REASON_KEY, e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED, e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            response.setValue(BasicErrorCodes.FAILURE_REASON_KEY, e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error("Error occurred: " + e.getMessage());
            response.setValue(BasicErrorCodes.FAILURE_REASON_KEY, e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_BILLING_COMMAND_FAILED, e.getMessage());
        }
        return response;
    }
}