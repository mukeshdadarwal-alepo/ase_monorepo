package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.billing.BillingExecuteProcessor;
import com.alepo.se.crm.subscriber.activity.processor.billing.BillingExecutionFactory;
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
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The PurchaseContractProcessor class is responsible for processing purchase contract
 * requests.
 *
 * It extends RequestProcessorAbstract to inherit the capabilities for handling requests
 * and providing a framework for request processing specific to purchase contracts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PurchaseContractProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(PurchaseContractProcessor.class.getName());


    /**
     * Constructs a new PurchaseContractProcessor.
     *
     * @throws Exception if an error occurs during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public PurchaseContractProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes an incoming request within the given delegate context.
     *
     * @param ctx The delegate context containing the request and other relevant data.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        logger.info("Purchasing contract for subscriber");
        String remark = "Contract termination";
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            if (!ctx.containsKey("contractIndex") && !ctx.containsKey("contractName"))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "contractIndex / contractName");
                return response;
            }
            if (ctx.containsKey("contractName") && StringUtils.isNotBlank(ctx.getStringValue("contractName")))
            {
                List<Contract> listContract = ContractLocalServiceUtil.getContractsByName(ctx.getStringValue("contractName"));
                if (listContract.size() > 0)
                {
                    for (Contract contract : listContract)
                    {
                        ctx.setValue("contractIndex", contract.getContractIndex());
                    }
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_ADD_CONTRACT);
                }
            }
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("subscriberId"));
            if (ctx.containsKey("remark") && ctx.getValue("remark") != null)
                remark = ctx.getValue("remark").toString();
            int tfFeeGLCode = (ctx.getValue("tfFeeGLCode-1-1") != null) ? GetterUtil.getInteger(ctx.getValue("tfFeeGLCode-1-1").toString()) : 0;
            logger.info("ExecuteBilling ADHOCBILL method with 32 billingFunctionCode");
            ctx.setValue("billingFunctionCode", "32");
            ctx.setValue("GLCode", Integer.valueOf(tfFeeGLCode));
            ctx.setValue("ChargeAmount", "0");
            ctx.setValue("Remark", remark);
            ctx.setValue("eventId", "CONTRACT_PURCHASE");
            ctx.setValue("ADHOCBILL", "true");
            ctx.setValue("contractIndex", ctx.getValue("contractIndex"));
            response = BillingExecuteProcessor.executeBilling(BillingExecutionFactory.ADHOCBILL, ctx);
            if (subscriber.getContractIndex() == 0)
            {
                subscriber.setContractIndex(GetterUtil.getLong(ctx.getStringValue("contractIndex")));
                subscriber.setPurchaseContractDate(new Date());
                subscriber.setLastModify(new Date());
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUBSCRIBER_ALREADY_HAS_CONTRACT);
            }
        }
        catch (SystemException | NumberFormatException | PortalException | AlepoRollBackException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_ADD_CONTRACT);
        }
        return response;
    }
}
