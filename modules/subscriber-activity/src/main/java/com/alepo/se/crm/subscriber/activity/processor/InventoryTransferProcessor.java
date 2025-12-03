package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.inventory.InventoryTransferFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * Manages the processing of inventory transfer requests.
 *
 * The InventoryTransferProcessor extends the abstract RequestProcessorAbstract class and
 * is responsible for handling all aspects of inventory transfer, including request
 * validation, inventory movement, and response generation. It is designed to integrate
 * with other systems and services that require inventory management capabilities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryTransferProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new InventoryTransferProcessor with the specified configuration
     * parameter. The constructor sets up the processor with necessary configurations that
     * dictate how inventory transfers should be handled.
     *
     * @param configurationParam A string parameter used to configure the processor.
     * @throws Exception If there is an issue with the configuration or initialization of
     *             the processor.
     *
     * @AIGeneratedComment.
     */
    public InventoryTransferProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes an inventory transfer request. This method is the entry point for
     * initiating the inventory transfer process. It validates the request context,
     * initiates the transfer through transferInventory, and handles any necessary
     * post-processing.
     *
     * @param ctx The context of the delegate request, containing all necessary data to
     *            process the inventory transfer.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        ctx.setValue("configurationParams", getConfigurationParamName());
        return transferInventory(ctx);
    }


    /**
     * Handles the transfer of inventory items within the system based on the provided
     * context. The method encapsulates the logic required to move inventory from one
     * location to another or to adjust inventory quantities. It is intended to be called
     * internally by other methods within InventoryTransferProcessor.
     *
     * @param ctx The context containing information required for inventory transfer.
     * @return A DelegateResponse object containing the results of the inventory transfer
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse transferInventory(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            InventoryTransferFacade inventoryTransferFacade = InventoryTransferFacade.getInstance();
            inventoryTransferFacade.validateAffiliateAccountStatus(ctx);
            inventoryTransferFacade.fetchPolicyForTransfer(ctx);
            inventoryTransferFacade.validateTransferAllowed(ctx);
            inventoryTransferFacade.calculateChargesForTransfer(ctx);
            inventoryTransferFacade.validateAffiliateBalance(ctx);
            inventoryTransferFacade.transferInventory(ctx, response);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            if (e.getCause() instanceof ORMException)
            {
                response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_COLUMN_LEN_ISSUE, e.getCause().getMessage());
            }
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_INSERT_TRANSFER_ITEMS, "ALL");
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY, e.getMessage());
        }
        return response;
    }
}