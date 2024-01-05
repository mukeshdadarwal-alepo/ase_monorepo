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

@Component(service = RequestProcessorAbstract.class)
public class PostRefundInventoryUpdateProcessor extends RequestProcessorAbstract
{

    public PostRefundInventoryUpdateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return updateInventory(ctx);
    }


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
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray").toString()).split(",");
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