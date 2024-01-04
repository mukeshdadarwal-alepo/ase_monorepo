package com.alepo.se.crm.inventory.advice;

import java.util.List;

import org.aspectj.lang.JoinPoint;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.InventoryDepletionThreshold;
import com.alepo.product.ase.model.InventoryRepository;
import com.alepo.product.ase.model.InventoryType;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.InventoryDepletionThresholdLocalServiceUtil;
import com.alepo.product.ase.service.InventoryTypeLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * 
 * The class InventoryUpdateAdvice provides advice on update of the every Inventory Item.
 *
 */
public class InventoryUpdateAdvice
{

    /**
     * 
     * @param jp
     */
    private static Log logger = LogFactoryUtil.getLog(InventoryUpdateAdvice.class);


    public void inventoryDepletionAdvice(JoinPoint jp)
    {
        String afflilateName = StringPool.BLANK;
        String customQuery = StringPool.BLANK;
        InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
        if (inventoryRepository.getStatus() != 0 && inventoryRepository.getStatus() != 5)
        {
            afflilateName = inventoryRepository.getLocation();
            try
            {
                InventoryType inventoryType = InventoryTypeLocalServiceUtil
                        .getInventoryType(GetterUtil.getLong(String.valueOf(inventoryRepository.getInventoryTypeIndex())));
                Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(afflilateName);
                if (affiliates != null && inventoryType != null)
                {
                    InventoryDepletionThreshold inventoryDepletionThreshold = InventoryDepletionThresholdLocalServiceUtil
                            .getInventoryDepletionThreshold(affiliates.getAffiliateIndex(), inventoryType.getInventoryTypeIndex());
                    if (inventoryDepletionThreshold != null && inventoryDepletionThreshold.getDepletionAlertThreshold() > 0)
                    {
                        customQuery = "SELECT count(inventoryRepositoryIndex) FROM inventoryrepository inventoryrepository      "
                                + "join inventorytype inventorytype on inventoryrepository.InventoryTypeIndex=inventorytype.InventoryTypeIndex WHERE 1=1 and (inventoryrepository.status = '0' AND "
                                + "inventorytype.inventorytypename = '@INVENTORYTYPENAME@' AND inventoryrepository.location = '@AffiliateName@')";
                        customQuery = customQuery.replace("@INVENTORYTYPENAME@", inventoryType.getInventoryTypeName());
                        customQuery = customQuery.replace("@AffiliateName@", afflilateName);
                        List<Object> countList = CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, null, null, 1);
                        long count = -1;
                        if (countList != null)
                        {
                            Object instance = countList.get(0);
                            if (instance instanceof Object[])
                            {
                                Object[] countObj = (Object[]) instance;
                                count = GetterUtil.getLong(String.valueOf(countObj[0]));
                            }
                            else
                            {
                                count = GetterUtil.getLong(String.valueOf(instance));
                            }
                            if (count != -1 && inventoryDepletionThreshold.getDepletionAlertThreshold() >= count)
                            {
                                logger.info("inventoryType == " + inventoryType.getInventoryTypeName() + " Deflated");
                                DelegateContext ctx = new DelegateContext();
                                ctx.setOperationCode("InventoryDepletionEmailAlert");
                                ctx.setValue("inventoryTypeIndex", inventoryRepository.getInventoryTypeIndex() + "");
                                ctx.setValue("inventoryTypeName", inventoryType.getInventoryTypeName());
                                ctx.setValue("currentCount", count + "");
                                ctx.setValue("depletionThreshold", inventoryDepletionThreshold.getDepletionAlertThreshold() + "");
                                ctx.setValue("affiliate", afflilateName);
                                ctx.setValue("emailAddress", affiliates.getEmail());
                                DelegateHandler.getInstance().process(ctx);
                            }
                        }
                    }
                }
            }
            catch (PortalException | SystemException e)
            {
                logger.error(e.getMessage());
            }
        }
    }
}
