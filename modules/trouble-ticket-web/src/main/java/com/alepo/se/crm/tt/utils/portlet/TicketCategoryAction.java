/*
 * Alepo Copyright
 */
package com.alepo.se.crm.tt.utils.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.utils.TroubleTicketUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import javax.portlet.ActionRequest;


/**
 * 
 * The class TicketCategoryAction handles all the operations for trouble ticket category
 * screens(add/update/delete/list).
 * 
 */
public class TicketCategoryAction extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(TicketCategoryAction.class);


    /**
     * Deletes the record from troubleticketcategory, troubleticketsubcategory and
     * ttsubcategorydept table if the record is not pre-configured in trouble ticket or
     * else it deletes the non-configured categories and shows the message for failure
     * records.
     *
     * @param ActionRequest
     * @param Class
     * @return ActionResponseClass
     * @throws Exception
     * 
     */
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        logger.info("Deleting Category and associated Subcategories.");
        ActionResponseClass response = new ActionResponseClass();
        long categoryIndex = 0;
        boolean hasDependency = false;
        TroubleTicketCategory categoryObj = null;
        // Deleting record from troubleticketcategory table
        try
        {
            String fKeys = GetterUtil.getString(req.getParameter("deleteCategory"));
            if (!(fKeys.equals("")))
            {
                DynamicQuery getCategory = TroubleTicketCategoryLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("ttCategoryName").eq(fKeys));
                List<Object> categoryList = TroubleTicketCategoryLocalServiceUtil.dynamicQuery(getCategory);
                if (!categoryList.isEmpty())
                {
                    for (Object object : categoryList)
                    {
                        categoryObj = (TroubleTicketCategory) object;
                        categoryIndex = categoryObj.getTtCategoryIndex();
                    }
                }
                DynamicQuery getTTByCategoryIndex = TroubleTicketsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("ttCategoryIndex").eq(categoryIndex));
                List<Object> dependentTicketList = TroubleTicketsLocalServiceUtil.dynamicQuery(getTTByCategoryIndex);
                if (dependentTicketList.size() == 0)
                {
                    TroubleTicketCategoryLocalServiceUtil
                            .deleteTroubleTicketCategory(TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(categoryIndex));
                    TroubleTicketUtil.getInstance().deleteCategoryReferences(categoryIndex, "Category");
                }
                else
                {
                    logger.debug("The category with index: " + categoryIndex + " is configured in trouble ticket. Hence could not delete");
                    hasDependency = true;
                }
                if (hasDependency)
                {
                    response.setStatusKey("Delete_Category_", TroubleTicketErrorKeys.KEY_FAIL_TO_DELETE_CATEGORY);
                }
                else
                {
                    response.setStatusKey("Delete_Category", BasicErrorCodes.KEY_SUCCESS);
                }
            }
            else
            {
                // Deleting record from troubleTicketSubCategory
                String[] fKeysArray = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
                for (int j = 0; j < fKeysArray.length; j++)
                {
                    long ttSubCategoryIndex = GetterUtil.getLong(fKeysArray[j]);
                    DynamicQuery getTTBySubcategoryIndex = TroubleTicketsLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("ttSubCategoryIndex").eq(ttSubCategoryIndex));
                    List<Object> dependentTicketList = TroubleTicketsLocalServiceUtil.dynamicQuery(getTTBySubcategoryIndex);
                    if (dependentTicketList.size() == 0)
                    {
                        TroubleTicketSubcategory actualObj = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(ttSubCategoryIndex);
                        TroubleTicketUtil.getInstance().deleteCategoryReferences(GetterUtil.getLong(fKeysArray[j]), "Subcategory");
                    }
                    else
                    {
                        logger.debug("The category with index: " + GetterUtil.getLong(fKeysArray[j])
                                + " is configured in trouble ticket. Hence could not delete");
                        hasDependency = true;
                    }
                }
                if (hasDependency)
                {
                    response.setStatusKey("Delete_Subcategory_", TroubleTicketErrorKeys.KEY_FAIL_TO_DELETE_SUBCATEGORY);
                }
                else
                {
                    response.setStatusKey("Delete_Subcategory", BasicErrorCodes.KEY_SUCCESS);
                }
            }
        }
        catch (RuntimeException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Delete Category/SubCategory ", TroubleTicketErrorKeys.KEY_FAIL_TO_DELETE_CATEGORY_SUBCATEGORY);
        }
        catch (PortalException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Delete Category/SubCategory ", TroubleTicketErrorKeys.KEY_FAIL_TO_DELETE_CATEGORY_SUBCATEGORY);
        }
        return response;
    }
}