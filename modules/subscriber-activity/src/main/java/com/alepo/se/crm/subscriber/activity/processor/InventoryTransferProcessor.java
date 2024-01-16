/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.inventory.InventoryTransferFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class InventoryTransferProcessor manages inventory transfer movement from one
 * location to another.
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryTransferProcessor extends RequestProcessorAbstract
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
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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