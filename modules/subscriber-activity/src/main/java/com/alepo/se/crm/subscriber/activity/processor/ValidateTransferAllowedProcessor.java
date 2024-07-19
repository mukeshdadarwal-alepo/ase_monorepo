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

import java.util.ArrayList;
import java.util.List;


/**
 * The ValidateTransferAllowedProcessor class is responsible for processing requests to
 * determine if a transfer action is permitted based on business rules and configurations.
 *
 * This class extends RequestProcessorAbstract and provides specific implementations for
 * transfer validation logic. It is designed to be used in scenarios where transfer
 * requests need to be validated against certain criteria before proceeding.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateTransferAllowedProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new ValidateTransferAllowedProcessor with the specified configuration
     * parameter. This constructor initializes the processor with the necessary
     * configuration to validate transfers.
     *
     * @param configurationParam The configuration parameter required to set up the
     *            processor.
     * @throws Exception If there is an issue with the configuration or initialization of
     *             the processor.
     *
     * @AIGeneratedComment.
     */
    public ValidateTransferAllowedProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request based on the provided DelegateContext. This method
     * acts as a central point for request handling, invoking specific validation and
     * business logic methods as required.
     *
     * @param ctx The context of the current request, encapsulating all necessary data.
     * @return The DelegateResponse resulting from processing the request.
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
            transferFrom = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferFrom", "")));
            transferTo = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferTo", "")));
        }
        catch (SystemException e)
        {
            logger_.info(e.getMessage());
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
            ctx.setValue("subscriberId", ctx.getStringValue("transferTo"));
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
        }
        return response;
    }


    /**
     * Validates the status of the affiliate based on the context and the current
     * response. This method checks if the affiliate meets certain criteria and updates
     * the response accordingly.
     *
     * @param ctx The context containing information required for validation.
     * @param response The current response that may be modified based on the affiliate's
     *            status.
     * @return The updated DelegateResponse after performing the validation.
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
            inventoryTransferFacade.validateAffiliateAccountStatus(ctx);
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