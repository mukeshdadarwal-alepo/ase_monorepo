/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.ResellerErrorCode;
import com.alepo.se.crm.subscriber.activity.porcessor.inventory.InventoryTransferFacade;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.dao.orm.ORMException;


// TODO: Auto-generated Javadoc
/**
 * The class InventoryTransferProcessor manages inventory transfer movement from one location to another.
 */
@SuppressWarnings("serial")
public class InventoryTransferProcessor extends RequestProcessor
{

    /**
     * Instantiates a new inventory transfer processor.
     * 
     * @throws Exception the exception
     */
    public InventoryTransferProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        ctx.setValue("configurationParams", getConfigurationParamName());
        return transferInventory(ctx);
    }


    /**
     * Accepts the delegate context and transfers the inventory to a selected location.
     * 
     * @param ctx the ctx
     * @return the delegate response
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
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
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