/*
 * Alepo Copyright
 */
package com.alepo.product.ase.utils;

import java.util.List;

import com.alepo.product.ase.model.TTReplyDept;
import com.alepo.product.ase.model.TroubleTicketSubcategory;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.TTReplyDeptLocalServiceUtil;
import com.alepo.product.ase.service.TTReplyDeptServiceUtil;
import com.alepo.product.ase.service.TTStandardReplyLocalServiceUtil;
import com.alepo.product.ase.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class TroubleTicketUtil
{

    private static Log logger = LogFactoryUtil.getLog(TroubleTicketUtil.class);
    private static TroubleTicketUtil troubleTicketUtil;


    public static TroubleTicketUtil getInstance()
    {
        if (troubleTicketUtil == null)
        {
            troubleTicketUtil = new TroubleTicketUtil();
        }
        return troubleTicketUtil;
    }


    /**
     * Deletes the reference record from ttstandardreply table if insert operation fails on ttreplydept.
     * 
     * @param long ttStandardReplyIndex
     * @return void
     */
    public void deleteReplyReferences(long ttStandardReplyIndex)
    {
        try
        {
            TTStandardReplyLocalServiceUtil.deleteTTStandardReply(TTStandardReplyLocalServiceUtil.getTTStandardReply(ttStandardReplyIndex));
            for (TTReplyDept ttReplyDept : TTReplyDeptLocalServiceUtil.getTTReplyDeptByStandardReplyIndex(ttStandardReplyIndex))
            {
                TTReplyDeptLocalServiceUtil.deleteTTReplyDept(TTReplyDeptLocalServiceUtil.getTTReplyDept(ttReplyDept.getTtReplyDeptIndex()));
            }
        }
        catch (PortalException e)
        {
            logger.error("Could not delete Standard reply : " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error("Could not delete Standard reply : " + e.getMessage());
        }
    }


    /**
     * Deletes the record from troubleticketcategory and reference record from troubleticketsubcategory.
     *
     * @param long ttCategoryIndex
     * @return void
     */
    public void deleteCategoryReferences(long ttCategorySubcategoryIndex, String type)
    {
        try
        {
            if (type.equalsIgnoreCase("Category"))
            {
                logger.info("Deleting Category, Subcategory and subcategory department");
                DynamicQuery getSubcategoryIndex = DynamicQueryFactoryUtil.forClass(TroubleTicketSubcategory.class)
                        .add(PropertyFactoryUtil.forName("ttCategoryIndex").eq(ttCategorySubcategoryIndex));
                List<Object> subcategoryObjList = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery(getSubcategoryIndex);
                String deleteSubcategory = "delete from troubleticketsubcategory where ttCategoryIndex = '" + ttCategorySubcategoryIndex + "'";
                CustomQueryLocalServiceUtil.queryExecute(deleteSubcategory, null);
                if (!subcategoryObjList.isEmpty())
                {
                    for (Object object : subcategoryObjList)
                    {
                        TroubleTicketSubcategory subcategoryObj = (TroubleTicketSubcategory) object;
                        String deleteSubcategoryDept = "delete from ttsubcategorydept where ttSubcategoryIndex = '"
                                + subcategoryObj.getTtSubcategoryIndex() + "'";
                        CustomQueryLocalServiceUtil.queryExecute(deleteSubcategoryDept, null);
                    }
                }
            }
            else if (type.equalsIgnoreCase("Subcategory"))
            {
                logger.info("Deleting Subcategory and subcategory department");
                TroubleTicketSubcategoryLocalServiceUtil.deleteTroubleTicketSubcategory(
                        TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(ttCategorySubcategoryIndex));
                String deleteSubcategoryDept = "delete from ttsubcategorydept where ttSubcategoryIndex = '" + ttCategorySubcategoryIndex + "'";
                CustomQueryLocalServiceUtil.queryExecute(deleteSubcategoryDept, null);
            }
        }
        catch (SystemException e)
        {
            logger.error("Could not delete Category / Subcategory : " + e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error("Could not delete Category / Subcategory : " + e.getMessage());
        }
    }
}
