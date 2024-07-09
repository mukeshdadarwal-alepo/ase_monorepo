package com.alepo.se.crm.inventory.advice;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryDepletionThresholdLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


@Aspect
/**
 * The InventoryUpdateAdvice class is an aspect-oriented programming (AOP) aspect that
 * contains advice methods for cross-cutting concerns related to inventory updates, such
 * as logging, security checks, or validations. It is typically used in the context of an
 * application where inventory management is critical and where actions such as adding or
 * removing inventory items require additional checks or related operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressAjWarnings("adviceDidNotMatch")
public class InventoryUpdateAdvice
{

    private static Log logger = LogFactoryUtil.getLog(InventoryUpdateAdvice.class);


    @AfterReturning(
            /**
             * The method inventoryDepletionAdvice is invoked as an aspect advice after a
             * method that affects inventory levels is executed. It uses AOP's JoinPoint
             * to access the details of the method execution that triggered this advice.
             * The purpose is to perform additional operations related to inventory
             * depletion, such as logging, notification, or validation.
             *
             * @param jp The join point providing the context where the advice is
             *            executed.
             *
             * @AIGeneratedComment.
             */
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.updateInventoryRepository(..))")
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
