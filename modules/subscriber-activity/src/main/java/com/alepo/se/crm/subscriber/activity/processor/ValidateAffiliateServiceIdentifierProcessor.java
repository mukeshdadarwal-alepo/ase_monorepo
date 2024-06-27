package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.inventory.InventoryTransferFacade;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * The ValidateAffiliateServiceIdentifierProcessor class is responsible for processing
 * requests related to affiliate service identifier validation.
 *
 * This class extends RequestProcessorAbstract and provides specific implementations for
 * handling validation of affiliate service identifiers as part of the request processing
 * workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAffiliateServiceIdentifierProcessor extends RequestProcessorAbstract
{

    private final Log logger = LogFactoryUtil.getLog(ValidateAffiliateServiceIdentifierProcessor.class);


    /**
     * Constructs a new ValidateAffiliateServiceIdentifierProcessor with the specified
     * configuration parameter. This constructor initializes the processor with necessary
     * configuration to handle affiliate service identifier validation.
     *
     * @param configurationParam The configuration parameter necessary for initializing
     *            the processor.
     * @throws AlepoCustomException If there is an issue with the provided configuration
     *             parameter.
     *
     * @AIGeneratedComment.
     */
    public ValidateAffiliateServiceIdentifierProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and determines the appropriate response. This method
     * orchestrates the validation flow, invoking necessary validation steps and
     * constructing the response.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process.
     * @return The DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response = validateAffiliateStatus(ctx, response);
        if (!response.getStatusKey().equals(ResellerErrorCode.KEY_SUCCESS))
        {
            return response;
        }
        Affiliates transferFrom = null, transferTo = null;
        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        try
        {
            transferFrom = AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(String.valueOf(ctx.getValue("from")));
            logger.info("Transfer from affiliate : " + transferFrom);
            transferTo = AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(String.valueOf(ctx.getValue("to")));
            logger.info("Transfer to affiliate : " + transferTo);
        }
        catch (SystemException e)
        {
            logger.info(e.getMessage());
        }
        if (transferFrom != null && transferTo != null)
        {
            if (!StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers(transferFrom.getAffiliateIndex()))
            {
                Integer fromPartnerType = transferFrom.getPartnerType();
                Integer toPartnerType = transferTo.getPartnerType();
                fromPartnerType = fromPartnerType != null ? fromPartnerType : 0;
                toPartnerType = toPartnerType != null ? toPartnerType : 0;
                if (fromPartnerType.intValue() == 3 && toPartnerType.intValue() == 1)
                {
                    response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_EXTERNAL_TO_INTERNAL);
                    return response;
                }
            }
            if (!StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy(transferFrom.getAffiliateIndex()))
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFrom.getAffiliateIndex()));
                for (Affiliates aff : upwardAffiliateList)
                {
                    logger_.info(aff.getAffiliateIndex() + " aff upward list");
                    if (aff.getAffiliateName().equals(transferTo.getAffiliateName()))
                    {
                        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_UPWARDS_IN_HIERARCHY);
                        return response;
                    }
                }
            }
            if (transferFrom.getAffiliateName().equals(transferTo.getAffiliateName()))
            {
                response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_TRANSFER_SAME_AFFILIATE);
            }
            else if (!StockTransferPolicyLocalServiceUtil.isAllowedOutsideHierarchcy(transferFrom.getAffiliateIndex()))
            {
                try
                {
                    if (!AffiliatesLocalServiceUtil
                            .getAllAffiliateMapByPartnerCategory(transferFrom.getAffiliateIndex(),
                                    StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers(transferFrom.getAffiliateIndex()),
                                    transferFrom.getAffiliateIndex(),
                                    StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy(transferFrom.getAffiliateIndex()))
                            .containsKey((transferTo.getAffiliateName())))
                    {
                        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_OUTSIDE_HIERARCHY);
                    }
                }
                catch (AlepoRollBackException e)
                {
                    response.setStatus(e);
                }
            }
            ctx.setValue("subscriberId", transferTo.getAffiliateName());
            ctx.setValue("transferFrom", transferFrom.getAffiliateName());
            ctx.setValue("transferTo", transferTo.getAffiliateName());
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
        }
        return response;
    }


    /**
     * Validates the affiliate status based on the provided DelegateContext and updates
     * the response accordingly. This method checks for the affiliate's eligibility and
     * accordingly sets the status in the DelegateResponse.
     *
     * @param ctx The context containing affiliate and request information.
     * @param response The initial response prior to status validation.
     * @return The updated DelegateResponse after validating the affiliate's status.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateAffiliateStatus(DelegateContext ctx, DelegateResponse response)
    {
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        ctx.setValue("configurationParams", getConfigurationParamName());
        InventoryTransferFacade inventoryTransferFacade = InventoryTransferFacade.getInstance();
        try
        {
            inventoryTransferFacade.validateIdentifierAffiliateAccountStatus(ctx);
        }
        catch (AlepoCustomException ex)
        {
            response.setStatus(ex);
            return response;
        }
        catch (SystemException | PortalException ex)
        {
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
            return response;
        }
        return response;
    }
}
