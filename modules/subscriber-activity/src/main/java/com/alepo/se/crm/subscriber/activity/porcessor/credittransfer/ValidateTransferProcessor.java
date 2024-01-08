package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import java.util.List;
import java.util.Map;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.CreditTransferPolicy;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.PCRFDataRolloverFacade;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class ValidateTransferProcessor is used to check and validate the transfer
 * associated with banks.
 */
public class ValidateTransferProcessor extends RequestProcessor
{

    /** The facade. */
    ValidateTransferFacade facade;


    /**
     * Instantiates a new validate transfer processor.
     * 
     * @throws Exception the exception
     */
    public ValidateTransferProcessor() throws Exception
    {
        super(null, false);
        facade = new ValidateTransferFacade(operation);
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
        return validateTransfer(ctx);
    }


    /**
     * Validates the transfer.
     * 
     * @param ctx the ctx
     * @return the delegate response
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
