package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.UserGroup;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The TroubleTicketSubCategoryDetailProcessor class processes trouble ticket subcategory
 * details.
 *
 * This class extends RequestProcessorAbstract to leverage common request processing
 * functionality. It is specifically designed to handle operations related to trouble
 * ticket subcategories within a ticketing system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TroubleTicketSubCategoryDetailProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(TroubleTicketSubCategoryDetailProcessor.class);


    /**
     * Constructor for TroubleTicketSubCategoryDetailProcessor. Initializes the processor
     * and may throw an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketSubCategoryDetailProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. It uses the provided
     * DelegateContext to perform operations and construct the DelegateResponse.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return The response of the processed request encapsulated in a DelegateResponse
     *         object.
     *
     * @AIGeneratedComment.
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
                /**
                 * Initializes an empty list to store department names. This list will be
                 * populated with department names retrieved from a data source.
                 *
                 * @AIGeneratedComment.
                 */
                List<String> departmentNamesList = new ArrayList<String>();
                /**
                 * Initializes an empty list to store department indices. This list will
                 * be used to keep track of department indices for further processing.
                 *
                 * @AIGeneratedComment.
                 */
                List<String> departmentIndexList = new ArrayList<String>();
                /**
                 * Initializes an empty list to store new department names. This list will
                 * be populated with department names after processing.
                 *
                 * @AIGeneratedComment.
                 */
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


    /**
     * Extracts and returns the roles associated with a user from the provided JSON
     * object. This method parses the jsonObject to identify user roles and may throw
     * exceptions if parsing fails.
     *
     * @param jsonObject The JSON object containing user information.
     * @return A JSONObject with user role information.
     * @throws NumberFormatException if the jsonObject contains invalid number formats.
     * @throws SystemException if there is a system error during role extraction.
     *
     * @AIGeneratedComment.
     */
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
                /**
                 * Initializes an empty list to store roles. This list will be populated
                 * with roles associated with a user or entity.
                 *
                 * @AIGeneratedComment.
                 */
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


    /**
     * Retrieves the selected department members based on the provided department index
     * list. The method queries the database or another data source to fetch the
     * department members.
     *
     * @param departmentIndexList A list of department indices used to identify the
     *            members.
     * @return A JSONObject containing the selected department members.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getSelectedDepartmentMember(List<String> departmentIndexList)
    {
        /**
         * Removes duplicate entries from departmentIndexList and creates a new list. The
         * HashSet is used to eliminate duplicates and the ArrayList constructor is used
         * to convert the set back to a list.
         *
         * @AIGeneratedComment.
         */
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