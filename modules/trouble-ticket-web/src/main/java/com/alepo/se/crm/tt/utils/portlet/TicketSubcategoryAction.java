/*
 * Alepo Copyright
 */
package com.alepo.se.crm.tt.utils.portlet;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * 
 * The class TicketSubcategoryAction handles all the operations for trouble ticket
 * subcategory screens(add/update/delete).
 */
public class TicketSubcategoryAction extends GenericCRUDPortlet
{

    private static final String DUPLICATE_ENTRY = "Duplicate entry found";
    private static Log logger = LogFactoryUtil.getLog(TicketSubcategoryAction.class);


    /**
     * The process specific method is used because the subcategory component deals with
     * more than one entity operation, those entities are troubleticketsubcategory &
     * ttsubcategoryDept.
     *
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass response = null;
        // CMD is a operation command e.g process,edit,delete....etc
        String operation = GetterUtil.getString(req.getParameter("CMD"));
        logger.info("In processSpecific with CMD value = " + operation);
        if (operation.trim().equalsIgnoreCase("createSubcategory"))
        {
            response = createSubcategory(req, url, entity);
        }
        else if (operation.trim().equalsIgnoreCase("updateSubcategory"))
        {
            response = updateSubcategory(req, url, entity);
        }
        else
        {
            return super.processSpecific(req, url, entity);
        }
        return response;
    }


    /**
     * Adds a record into trouble ticket subcategory table and the corresponding reference
     * record in ttsubcategorydept with selected or more user group indexes.
     *
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception
     */
    private ActionResponseClass createSubcategory(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        boolean editSubCategory = false;
        logger.info("Adding Subcategory");
        ActionResponseClass response = new ActionResponseClass();
        validateAddUpdateSubCategory(response, req, editSubCategory);
        if (response.getStatusText().equalsIgnoreCase(DUPLICATE_ENTRY))
        {
            return response;
        }
        // Adding record to troubleticketsubcategory table
        try
        {
            response = processCreate(req, TroubleTicketSubcategory.class);
            if (response.getStatusCode() == 0)
            {
                String userGroupIndex[] = ((req.getParameter("ttUserGroupIndex")).split(","));
                TTSubcategoryDept subcategoryDept = null;
                logger.debug("Adding record(s) to ttsubcategorydept table");
                TroubleTicketSubcategory subcategoryObj = (TroubleTicketSubcategory) response.getEntity();
                logger.debug("index to add " + subcategoryObj.getTtSubcategoryIndex());
                // Below for loop adds the corresponding records in ttsubcategorydept
                // table
                for (int i = 0; i < userGroupIndex.length; i++)
                {
                    long recId = CounterLocalServiceUtil.increment(TTSubcategoryDept.class.getName());
                    subcategoryDept = TTSubcategoryDeptLocalServiceUtil.createTTSubcategoryDept(recId);
                    subcategoryDept.setTtSubcategoryIndex(subcategoryObj.getTtSubcategoryIndex());
                    subcategoryDept.setTtUserGroupIndex(GetterUtil.getLong(userGroupIndex[i]));
                    subcategoryDept.setTtCategoryIndex(subcategoryObj.getTtCategoryIndex());
                    TTSubcategoryDeptLocalServiceUtil.addTTSubcategoryDept(subcategoryDept);
                }
                response.setStatusKey("Create_SubCategory", BasicErrorCodes.KEY_SUCCESS);
                logger.info("Record added successfully.");
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Create_SubCategory", TroubleTicketErrorKeys.KEY_FAILED_TO_CREATE_SUBCATEGORY);
        }
        return response;
    }


    private ActionResponseClass validateAddUpdateSubCategory(ActionResponseClass response, ActionRequest req, boolean editSubCategory)
    {
        logger.info("Validating add TTSubCategory with name:" + req.getParameter("ttSubcategoryName"));
        String currentSubCategoryIndex = req.getParameter("ttSubcategoryIndex");
        String name = req.getParameter("ttSubcategoryName");
        String categoryIdx = req.getParameter("ttCategoryIndex");
        String query = SqlQueriesUtil.getInstance().getQuery("FetchAllSubCategories.list");
        query = query.replace("[SELECT_CLAUSE]", "TTSUBCATEGORYINDEX");
        query = query.replace("[WHERE_CLAUSE]", "TTSUBCATEGORYNAME = " + '"' + name + '"' + " AND " + "TTCATEGORYINDEX = " + categoryIdx);
        logger.info("Query:" + query);
        try
        {
            List<Object[]> dataList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0,
                    TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategoriesCount());
            boolean isDuplicateEntry = false;
            // add
            if (!editSubCategory && dataList.size() > 0)
            {
                isDuplicateEntry = true;
            }
            // edit
            if (editSubCategory && dataList.size() > 1)
            {
                isDuplicateEntry = true;
            }
            if (editSubCategory && dataList.size() == 1)
            {
                String existingSubCategoryIndex = String.valueOf(dataList.get(0));
                if (!(existingSubCategoryIndex.equals(currentSubCategoryIndex)))
                {
                    isDuplicateEntry = true;
                }
            }
            if (isDuplicateEntry)
            {
                response.setStatusKey("Create_SubCategory", TroubleTicketErrorKeys.KEY_DUPLICATE_ENTRY);
            }
        }
        catch (SystemException e)
        {
            logger.warn("Error occured: " + e.getMessage());
        }
        return response;
    }


    /**
     * Updates the trouble ticket sub category records and the dependent records.
     * 
     * @param ActionRequest
     * @param PortletURL
     * @param Class
     * @return ActionResponseClass
     * @throws Exception
     */
    private ActionResponseClass updateSubcategory(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        boolean editSubCategory = true;
        logger.info("Updating Trouble ticket subcategory");
        ActionResponseClass response = new ActionResponseClass();
        // Updating record from troubleticketsubcategory table
        validateAddUpdateSubCategory(response, req, editSubCategory);
        if (response.getStatusText().equalsIgnoreCase(DUPLICATE_ENTRY))
        {
            return response;
        }
        try
        {
            response = processUpdate(req, TroubleTicketSubcategory.class);
            if (response.getStatusCode() == 0)
            {
                String userGroupIndex[] = ((req.getParameter("ttUserGroupIndex")).split(","));
                long ttSubcategoryIndex = GetterUtil.getLong(req.getParameter("ttSubcategoryIndex"));
                TTSubcategoryDept subcategoryDept = null;
                logger.debug("Updating record(s) from ttsubcategorydept table ");
                logger.debug("index to update " + ttSubcategoryIndex);
                // Below for loop updates the corresponding records in ttsubcategorydept
                // table
                try
                {
                    DynamicQuery updateDependent = TTSubcategoryDeptLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("ttSubcategoryIndex").eq(ttSubcategoryIndex));
                    List<Object> ttSubcategoryDeptList = TTSubcategoryDeptLocalServiceUtil.dynamicQuery(updateDependent);
                    if (!ttSubcategoryDeptList.isEmpty())
                    {
                        for (Object object : ttSubcategoryDeptList)
                        {
                            TTSubcategoryDept subcategoryDeptObj = (TTSubcategoryDept) object;
                            TTSubcategoryDeptLocalServiceUtil.deleteTTSubcategoryDept(subcategoryDeptObj.getTtSubcategoryDeptIndex());
                        }
                    }
                    if (userGroupIndex != null)
                    {
                        TroubleTicketSubcategory subcategoryObj = TroubleTicketSubcategoryLocalServiceUtil
                                .getTroubleTicketSubcategory(ttSubcategoryIndex);
                        for (int i = 0; i < userGroupIndex.length; i++)
                        {
                            long recId = CounterLocalServiceUtil.increment(TTSubcategoryDept.class.getName());
                            subcategoryDept = TTSubcategoryDeptLocalServiceUtil.createTTSubcategoryDept(recId);
                            subcategoryDept.setTtSubcategoryIndex(subcategoryObj.getTtSubcategoryIndex());
                            subcategoryDept.setTtUserGroupIndex(GetterUtil.getLong(userGroupIndex[i]));
                            subcategoryDept.setTtCategoryIndex(subcategoryObj.getTtCategoryIndex());
                            TTSubcategoryDeptLocalServiceUtil.addTTSubcategoryDept(subcategoryDept);
                        }
                    }
                    response.setStatusKey("Update_SubCategory", BasicErrorCodes.KEY_SUCCESS);
                    logger.info("Record updated successfully.");
                }
                catch (Exception e)
                {
                    logger.error(e.getMessage());
                    logger.trace(e);
                    response.setStatusKey("Update_SubCategory", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_SUBCATEGORY);
                }
            }
            else
            {
                response.setStatusKey("Update_SubCategory", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_SUBCATEGORY);
            }
        }
        catch (RuntimeException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Update_SubCategory", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_SUBCATEGORY);
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Update_SubCategory", TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_SUBCATEGORY);
        }
        return response;
    }
}