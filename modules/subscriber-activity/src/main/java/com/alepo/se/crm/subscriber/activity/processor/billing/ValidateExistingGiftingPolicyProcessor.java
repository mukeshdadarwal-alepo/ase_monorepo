package com.alepo.se.crm.subscriber.activity.processor.billing;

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


/**
 * The ValidateExistingGiftingPolicyProcessor class is responsible for validating the
 * existing gifting policies.
 *
 * It extends RequestProcessorAbstract and provides functionality to ensure that gifting
 * policies meet certain criteria before proceeding with credit transfers. This class is
 * typically used in scenarios where policy validation is critical to the business logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateExistingGiftingPolicyProcessor extends RequestProcessorAbstract
{

    // Logger for this class
    private static Log logger = LogFactoryUtil.getLog(ValidateExistingGiftingPolicyProcessor.class);
    // Operation code associated with the current processing
    private String operationCode = "";


    /**
     * Constructor for ValidateExistingGiftingPolicyProcessor that initializes with a
     * configuration parameter. The configuration parameter is used to set up the
     * processor with necessary settings.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws Exception If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateExistingGiftingPolicyProcessor(String configurationParam) throws Exception
    {
        // Initialize the RequestProcessor with a configuration parameter
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request using the provided delegate context. This method
     * serves as the core business logic handler for processing requests related to
     * gifting policies.
     *
     * @param delegateContext The delegate context containing request-specific
     *            information.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
     * Retrieves the existing gifting policy from the provided delegate context. This
     * method looks up the policy by using context-specific information and is intended to
     * be used internally.
     *
     * @param delegateContext The context of the delegate providing necessary information
     *            for the lookup.
     * @return The retrieved CreditTransferPolicy object representing the gifting policy.
     * @throws SystemException If there is an issue retrieving the policy from the
     *             context.
     *
     * @AIGeneratedComment.
     */
    private CreditTransferPolicy getExistingGiftingPolicy(DelegateContext delegateContext) throws SystemException
    {
        String gifterPlan = delegateContext.getStringValue("allowedPlanIndex");
        String gifteePlan = delegateContext.getStringValue("destPlanIndex");
        // Retrieve the existing Gifting Policy using the provided plans
        return CreditTransferPolicyLocalServiceUtil.getGiftPolicyByGifterAndGifteePlan(gifterPlan, gifteePlan);
    }
}
