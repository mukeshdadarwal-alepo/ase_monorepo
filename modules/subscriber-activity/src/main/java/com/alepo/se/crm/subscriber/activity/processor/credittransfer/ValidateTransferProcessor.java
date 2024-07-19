package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.provisioning.facade.PCRFDataRolloverFacade;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;


/**
 * The ValidateTransferProcessor class is responsible for processing transfer validation
 * requests.
 *
 * It extends the RequestProcessorAbstract class to leverage common request processing
 * behavior. This class specifically deals with the logic required to validate transfer
 * requests within a system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateTransferProcessor extends RequestProcessorAbstract
{

    ValidateTransferFacade facade;


    /**
     * Constructor for ValidateTransferProcessor. Initializes the processor and throws an
     * exception if initialization fails.
     *
     * @throws Exception if there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateTransferProcessor() throws Exception
    {
        super(null, false);
        facade = new ValidateTransferFacade(operation);
    }


    /**
     * Processes the incoming request by validating the transfer details. This is the
     * entry point for the request processing logic which delegates to specific validation
     * methods.
     *
     * @param ctx The context of the delegate request to be processed.
     * @return The result of the request processing, encapsulated in a DelegateResponse
     *         object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateTransfer(ctx);
    }


    /**
     * Validates the transfer request based on the provided delegate context. It checks
     * for the necessary conditions and constraints to approve the transfer.
     *
     * @param ctx The delegate context containing transfer request data.
     * @return The response of the validation process, including approval or rejection
     *         details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateTransfer(DelegateContext ctx)
    {
        DelegateResponse dResponse = new DelegateResponse();
        Map<String, Object> requestMap = ctx.getKeyparamMap();
        String sourceSubscriberId = (String) requestMap.get("subscriberId");
        String destSubscriberId = (String) requestMap.get("destSubscriberId");
        String sourceSubscriberremaiderValue = "None";
        String destinationSubscriberremaiderValue = "None";
        try
        {
            PCRFDataRolloverFacade pcrfDataRolloverFacade = new PCRFDataRolloverFacade("PCRF");
            if (isExternalSystemIsDeployed())
            {
                sourceSubscriberremaiderValue = pcrfDataRolloverFacade.getPCRFDataValue(sourceSubscriberId);
                destinationSubscriberremaiderValue = pcrfDataRolloverFacade.getPCRFDataValue(destSubscriberId);
                logger_.debug("source subscriber remainder data value::" + sourceSubscriberremaiderValue);
                logger_.debug("destination subscriber remainder data value::" + destinationSubscriberremaiderValue);
            }
            else
            {
                logger_.info("Alepo PCRF system is not deployed. If Alepo PCRF system is deployed then please check configuration.");
            }
            logger_.debug("[Input Parameters: sourceSubscriberId- " + sourceSubscriberId + ", destSubscriberId- " + destSubscriberId + "]");
            Subscriber sourceSubscriber = facade.getSubscriber(sourceSubscriberId);
            Subscriber destSubscriber = facade.getSubscriber(destSubscriberId);
            facade.validateSourceSubscriberState(sourceSubscriber);
            facade.validateDestSubscriberState(destSubscriber);
            CreditTransferPolicy giftTransferPolicy = facade.validateGiftTransferPolicy(sourceSubscriber.getProductIndex(),
                    destSubscriber.getProductIndex());
            logger_.info("Gifting policy validation: " + giftTransferPolicy);
            if (giftTransferPolicy != null)
            {
                String allowedTransfer = giftTransferPolicy.getAllowedTransfer();
                boolean allowedToTransferAmount = true;
                String sourceBankInstancesIndexes = facade.fetchSubscriberBankInstances(sourceSubscriber.getSubscriberIndex(), allowedTransfer);
                List<Map<String, String>> userSourceBankObj = facade.fetchSubscriberBanksDetails(sourceSubscriber, allowedToTransferAmount);
                dResponse.setValue("allowedTransfer", allowedTransfer);
                dResponse.setValue("sourceBankInstancesIndexes", sourceBankInstancesIndexes);
                if (ctx.containsKey("isExternalSelfcareAPI") && ctx.getStringValue("isExternalSelfcareAPI").equalsIgnoreCase("true"))
                {
                    dResponse.setValue("availableBanksrowMap", userSourceBankObj);
                }
                else
                {
                    dResponse.setValue("rowMap", userSourceBankObj.toArray(new Map[userSourceBankObj.size()]));
                }
                if (isExternalSystemIsDeployed())
                {
                    if (sourceSubscriberremaiderValue.equals("None") || destinationSubscriberremaiderValue.equals("None"))
                    {
                        logger_.debug(
                                "Either the source or destination subscriber does not have PCRF data from the bank, so gifting is not allowed.");
                    }
                    else
                    {
                        dResponse.setValue("sourceSubscriberremaiderValue", sourceSubscriberremaiderValue);
                        dResponse.setValue("destinationSubscriberremaiderValue", destinationSubscriberremaiderValue);
                    }
                }
                else
                {
                    logger_.info("Alepo PCRF system is not deployed");
                }
                dResponse.setValue("chargeAmount", giftTransferPolicy.getChargeAmount());
                dResponse.setValue("chargeAmountType", giftTransferPolicy.getChargeAmountType());
                dResponse.setValue("dataAllowance", giftTransferPolicy.getDataCommission());
                dResponse.setValue("dataAllowanceType", giftTransferPolicy.getDataCommissionType());
                dResponse.setValue("dataAllowanceUnit", giftTransferPolicy.getDataCommissionUnit());
                dResponse.setValue("creditTransferPolicyIndex", giftTransferPolicy.getCreditTransferPolicyIndex());
                dResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            else
            {
                dResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_GIFTING_POLICY_DEFINED);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred while fetching gifting policies : " + e);
            dResponse.setStatus(e);
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while fetching gifting policies : " + e);
            dResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_GIFTING_POLICY, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred while fetching gifting policies : " + e);
            dResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_GIFTING_POLICY, e.getMessage());
        }
        return dResponse;
    }


    /**
     * Determines if an external system is currently deployed and available.
     *
     * @return True if the external system is deployed, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isExternalSystemIsDeployed()
    {
        boolean isAlepoPCRFDeployed = false;
        Map<String, String> alepoDeployedSystems = null;
        try
        {
            alepoDeployedSystems = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AlepoDeployedSystems");
            if (!alepoDeployedSystems.isEmpty())
            {
                isAlepoPCRFDeployed = GetterUtil.get(alepoDeployedSystems.get("PCRF"), false);
            }
        }
        catch (SystemException e)
        {
            logger_.debug("Failed to get configuration for Alepo Deployed System.");
        }
        return isAlepoPCRFDeployed;
    }
}
