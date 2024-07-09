package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the updating of inventory following a refund. This class extends
 * RequestProcessorAbstract to provide specific logic for post-refund inventory
 * management. It is responsible for processing refund requests and updating inventory
 * levels accordingly.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PostRefundInventoryUpdateProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PostRefundInventoryUpdateProcessor. Initializes the processor and
     * ensures any required dependencies are available, throwing an AlepoCustomException
     * if initialization fails.
     *
     * @throws AlepoCustomException if there is a failure during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public PostRefundInventoryUpdateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the refund request and updates the inventory accordingly. This method is
     * called to handle the business logic associated with post-refund inventory updates.
     *
     * @param ctx The context containing details of the refund request.
     * @return A DelegateResponse object that indicates the success or failure of the
     *         request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return updateInventory(ctx);
    }


    /**
     * Updates the inventory based on the context provided. This method is used internally
     * to adjust the inventory counts after a refund has been processed.
     *
     * @param ctx The context containing information about the refund and inventory to
     *            update.
     * @return A DelegateResponse object that contains the result of the inventory update
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse updateInventory(DelegateContext ctx)
    {
        InventoryRepository inventoryRepository = null;
        String affiliateName = "";
        String serialNumber = "";
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        try
        {
            if (LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0)
            {
                Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
                affiliateName = affiliates.getAffiliateName();
            }
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray[]").toString()).split(",");
            for (int index = 0; index < dispatchItemIndexArray.length; index++)
            {
                DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                        .getDispatchOrderDetail(GetterUtil.getLong(dispatchItemIndexArray[index]));
                serialNumber = dispatchOrderDetail.getSerialNumber();
                inventoryRepository = InventoryRepositoryLocalServiceUtil.getBySerialNumberAndLocation(serialNumber, affiliateName);
                if (inventoryRepository != null)
                {
                    inventoryRepository.setStatus(9);
                    if (inventoryRepository.getUserIndex() != 0)
                    {
                        inventoryRepository.setUserIndex(0);
                    }
                }
                inventoryRepository.setInputData30("updated");
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
            }
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        catch (Exception e)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        return response;
    }
}