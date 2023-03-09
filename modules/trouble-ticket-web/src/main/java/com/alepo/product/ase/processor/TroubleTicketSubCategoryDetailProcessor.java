/**
 * 
 */
package com.alepo.product.ase.processor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.TTSubcategoryDept;
import com.alepo.product.ase.model.TroubleTicketSubcategory;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.TTSubcategoryDeptLocalServiceUtil;
import com.alepo.product.ase.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.model.Role;
import com.liferay.portal.model.UserGroup;
import com.liferay.portal.service.RoleLocalServiceUtil;
import com.liferay.portal.service.UserGroupLocalServiceUtil;


/**
 * @author alepo
 *
 */
public class TroubleTicketSubCategoryDetailProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(TroubleTicketSubCategoryDetailProcessor.class);


    /**
     * @throws AlepoCustomException
     */
    public TroubleTicketSubCategoryDetailProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        if ((!ctx.containsKey("ttsubcategoryindex") && StringUtils.isBlank(ctx.getValue("ttsubcategoryindex").toString())))
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED);
            json.put("departmentMemberList", StringPool.BLANK);
            response.setValue("subCategoryDetail", json);
            return response;
        }
        else
        {
            String ttsubcategoryindex = ctx.getValue("ttsubcategoryindex").toString();
            Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties");
            Object jsonObject = null;
            try
            {
                List<TTSubcategoryDept> subcategoryDeptList = null;
                if ("-1".equals(ttsubcategoryindex))
                {
                    json.put("subCategoryPriority", StringPool.BLANK);
                    json.put("subCategoryPriorityString", StringPool.BLANK);
                    json.put("subCategorySeverity", StringPool.BLANK);
                    subcategoryDeptList = TTSubcategoryDeptLocalServiceUtil
                            .findByCategoryDepartment(Long.parseLong(ctx.getValue("ttcategoryindex").toString()));
                }
                else
                {
                    TroubleTicketSubcategory troubleTicketSubcategory = TroubleTicketSubcategoryLocalServiceUtil
                            .getTroubleTicketSubcategory(Long.parseLong(ttsubcategoryindex));
                    json.put("subCategoryPriority", troubleTicketSubcategory.getTtSubcategoryPriority());
                    json.put("subCategoryPriorityString", priorityMap.get(troubleTicketSubcategory.getTtSubcategoryPriority()));
                    json.put("subCategorySeverity", troubleTicketSubcategory.getTtSubcategorySeverity());
                    subcategoryDeptList = TTSubcategoryDeptLocalServiceUtil.getSubcategoryDept(Long.parseLong(ttsubcategoryindex));
                }
                List<String> departmentNamesList = new ArrayList<String>();
                List<String> departmentIndexList = new ArrayList<String>();
                List<String> newDepartmentNamesList = new ArrayList<String>();
                for (TTSubcategoryDept subcategoryDept : subcategoryDeptList)
                {
                    UserGroup userGroup = UserGroupLocalServiceUtil.getUserGroup(subcategoryDept.getTtUserGroupIndex());
                    departmentIndexList.add(String.valueOf(userGroup.getUserGroupId()));
                    departmentNamesList.add(userGroup.getName());
                }
                if (!departmentIndexList.isEmpty())
                    newDepartmentNamesList = new ArrayList<String>(new HashSet<String>(departmentNamesList));
                json.put("departmentIndexList", StringUtils.join(departmentIndexList, ','));
                json.put("departmentNamesList", StringUtils.join(newDepartmentNamesList, ", "));
                jsonObject = (JSONObject) getSelectedDepartmentMember(departmentIndexList);
                json.put("departmentMemberList", jsonObject.toString());
                JSONObject jsonUserRoleObject = (JSONObject) getUserRoles(jsonObject);
                json.put("departmentMemberRoleList", jsonUserRoleObject.toString());
                response.setValue("subCategoryDetail", json);
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            }
            catch (NumberFormatException | PortalException | SystemException e)
            {
                logger.debug(e.getCause());
                logger.error(e.getMessage());
                json.put("departmentMemberList", StringPool.BLANK);
                response.setValue("subCategoryDetail", json);
                response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
            }
        }
        return response;
    }


    private JSONObject getUserRoles(Object jsonObject) throws NumberFormatException, SystemException
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        JSONObject userjson = (JSONObject) jsonObject;
        if (jsonObject != null)
        {
            Iterator<String> keys = userjson.keys();
            while (keys.hasNext())
            {
                String userIndex = keys.next();
                List<Role> userRoles = RoleLocalServiceUtil.getUserRoles(Long.parseLong(userIndex));
                List<String> rolesList = new ArrayList<String>();
                for (Role role : userRoles)
                {
                    rolesList.add(role.getName());
                }
                json.put(userIndex, StringUtils.join(rolesList, ", "));
            }
            logger.debug("User role JSON " + json);
        }
        return json;
    }


    private JSONObject getSelectedDepartmentMember(List<String> departmentIndexList)
    {
        List<String> newList = new ArrayList<String>(new HashSet<String>(departmentIndexList));
        String queryId = "GETTROUBLETICKETSUBCATEGORYDEPARTMENTMEMBER.LIST";
        String query = SqlQueriesUtil.getInstance().getQuery(queryId);
        query = query.replace("[DEPARTMENT_INDEX]", String.valueOf(StringUtils.join(newList, ',')));
        JSONObject json = JSONFactoryUtil.createJSONObject();
        try
        {
            logger.debug("Executing Query : " + queryId + " : " + query);
            List<Object> objectList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
            if (!objectList.isEmpty())
            {
                logger.debug("Query result : " + objectList);
                for (Object item : objectList)
                {
                    Object[] values = (Object[]) item;
                    json.put(values[0].toString(), values[1].toString());
                }
            }
            logger.debug("Department Member List : " + json);
            return json;
        }
        catch (SystemException e)
        {
            logger.debug(e.getCause());
            logger.error(e);
        }
        return null;
    }
}
