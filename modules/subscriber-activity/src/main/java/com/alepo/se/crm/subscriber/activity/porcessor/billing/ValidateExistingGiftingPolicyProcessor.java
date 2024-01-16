package com.alepo.se.crm.subscriber.activity.porcessor.billing;

import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.service.CreditTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class ValidateExistingGiftingPolicyProcessor extends RequestProcessorAbstract
{

    // Logger for this class
    private static Log logger = LogFactoryUtil.getLog(ValidateExistingGiftingPolicyProcessor.class);
    // Operation code associated with the current processing
    private String operationCode = "";


    public ValidateExistingGiftingPolicyProcessor(String configurationParam) throws Exception
    {
        // Initialize the RequestProcessor with a configuration parameter
        super(configurationParam, false);
    }


    /**
     * Process a request based on the provided DelegateContext.
     *
     * @param delegateContext The context of the delegate request.
     * @return The DelegateResponse object containing the result of the operation.
     */
    protected DelegateResponse processRequest(DelegateContext delegateContext)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        operationCode = delegateContext.getOperationCode();
        delegateResponse.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_SUCCESS);
        // Retrieve configuration parameter
        String configParameters = getConfigurationParamName();
        try
        {
            CreditTransferPolicy existingGiftPolicy = getExistingGiftingPolicy(delegateContext);
            Long creditTransferPolicyIndex = GetterUtil.getLong(delegateContext.getStringValue("creditTransferPolicyIndex"), 0);
            if (null != existingGiftPolicy)
            {
                logger.info("Existing Gifting Policy " + existingGiftPolicy);
                // Check configuration parameters for add or update
                if (configParameters.equalsIgnoreCase("add") || configParameters.equalsIgnoreCase("update")
                        && existingGiftPolicy.getCreditTransferPolicyIndex() != creditTransferPolicyIndex)
                {
                    logger.info("Gifting Policy already exists with gifter plan index " + existingGiftPolicy.getAllowedPlanIndex()
                            + " and giftee plan index " + existingGiftPolicy.getDestPlanIndex());
                    delegateResponse.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_GIFTING_POLICY_ALREADY_EXISTS_WITH_SAME_COMBINATION);
                }
            }
        }
        catch (SystemException e)
        {
            logger.debug("Unable to validate the existing gifting policy");
            delegateResponse.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_UNABLE_TO_VALIDATE_EXISTING_GIFTING_POLICY);
        }
        return delegateResponse;
    }


    /**
     * Retrieve an existing Gifting Policy based on gifter and giftee plans.
     *
     * @param delegateContext The context of the delegate request.
     * @return The existing CreditTransferPolicy.
     * @throws SystemException If a system error occurs.
     */
    private CreditTransferPolicy getExistingGiftingPolicy(DelegateContext delegateContext) throws SystemException
    {
        String gifterPlan = delegateContext.getStringValue("allowedPlanIndex");
        String gifteePlan = delegateContext.getStringValue("destPlanIndex");
        // Retrieve the existing Gifting Policy using the provided plans
        return CreditTransferPolicyLocalServiceUtil.getGiftPolicyByGifterAndGifteePlan(gifterPlan, gifteePlan);
    }
}
