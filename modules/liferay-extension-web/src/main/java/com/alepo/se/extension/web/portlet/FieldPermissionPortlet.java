package com.alepo.se.extension.web.portlet;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.model.PortletFieldsTable;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceUtil;
import com.alepo.se.extension.service.PortletFieldsTableLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The FieldPermissionPortlet class, a specialized portlet for managing field permissions.
 *
 * This class extends the GenericCRUDPortlet and is designed to handle CRUD (Create, Read,
 * Update, Delete) operations specifically for field permissions within a portlet. It
 * provides additional functionality to manage access control at the field level in a user
 * interface.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class FieldPermissionPortlet extends GenericCRUDPortlet
{

    private static Log logger = LogFactoryUtil.getLog(FieldPermissionPortlet.class);
    private static final String PORTLET_NAME = "portletName";
    private static final String ROLE_NAME = "roleName";


    /**
     * Processes an update request for a given entity class. This method is responsible
     * for handling the business logic associated with updating records of the specified
     * entity type. It takes an ActionRequest containing the update parameters, and the
     * entity class to be updated.
     *
     * @param req The ActionRequest object containing the update parameters.
     * @param entityClass The class of the entity that is to be updated.
     * @return An instance of ActionResponseClass containing the result of the update
     *         operation. @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public ActionResponseClass processUpdate(ActionRequest req, Class<?> entityClass)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        try
        {
            String portletName = (String) request.getParameter(PORTLET_NAME);
            logger.info("portletName:" + portletName);
            // update all selected mandatory fields for portlet
            String[] mandatoryArr = ParamUtil.getStringValues(request, "mandatory", new String[0]);
            logger.info("mandatoryArr :" + Arrays.toString(mandatoryArr));
            String[] fieldIds = ParamUtil.getStringValues(request, "fieldIds", new String[0]);
            logger.info("fieldIds length:" + fieldIds.length);
            for (String fieldId : fieldIds)
            {
                PortletFieldsTable portletFieldsTable = PortletFieldsTableLocalServiceUtil.getPortletFieldsTable(Long.parseLong(fieldId));
                portletFieldsTable.setMandatory(isExist(portletFieldsTable.getId(), mandatoryArr));
                PortletFieldsTableLocalServiceUtil.updatePortletFieldsTable(portletFieldsTable);
            }
            Map<String, List<PortletFieldsTable>> listPortletFieldsTableMap = new HashMap<String, List<PortletFieldsTable>>();
            ServletContext application = request.getSession().getServletContext();
            if (application.getAttribute("listPortletFieldsTableMap") != null)
            {
                listPortletFieldsTableMap = (Map) application.getAttribute("listPortletFieldsTableMap");
            }
            List<PortletFieldsTable> listPortletFieldsTableInit = new ArrayList<PortletFieldsTable>();
            DynamicQuery queryPortletFieldsTableInit = PortletFieldsTableLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName));
            listPortletFieldsTableInit = (List) PortletFieldsTableLocalServiceUtil.dynamicQuery(queryPortletFieldsTableInit);
            listPortletFieldsTableMap.put(portletName, listPortletFieldsTableInit);
            application.setAttribute("listPortletFieldsTableMap", listPortletFieldsTableMap);
            operationOnPortletFieldsPermission(request, portletName, fieldIds);
            String source = ParamUtil.getString(request, "source", StringPool.BLANK);
            logger.info("source:" + source);
            String destination = ParamUtil.getString(request, "destination", StringPool.BLANK);
            logger.info("destination:" + destination);
            String checkAll = ParamUtil.getString(request, "checkAll", StringPool.BLANK);
            logger.info("checkAll:" + checkAll);
            if (!StringUtils.isEmpty(source) && !StringUtils.isEmpty(destination))
            {
                DynamicQuery queryPortletFieldsPermission = null;
                DynamicQuery queryAdd = null;
                if (checkAll == null)
                {
                    logger.info("copy permission for " + portletName + " portlet");
                    queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName))
                            .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(destination));
                    queryAdd = PortletFieldsPermissionLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName))
                            .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(source));
                }
                else
                {
                    logger.info("copy permission across all portlet");
                    queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(destination));
                    queryAdd = PortletFieldsPermissionLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName(ROLE_NAME).eq(source));
                }
                List<PortletFieldsPermission> listPortletFieldsPermission = (List) PortletFieldsPermissionLocalServiceUtil
                        .dynamicQuery(queryPortletFieldsPermission);
                if (null != listPortletFieldsPermission)
                {
                    logger.info("listPortletFieldsPermission size: " + listPortletFieldsPermission.size());
                    for (PortletFieldsPermission portletFieldsPermission : listPortletFieldsPermission)
                    {
                        PortletFieldsPermissionLocalServiceUtil.deletePortletFieldsPermission(portletFieldsPermission);
                    }
                }
                @SuppressWarnings("rawtypes")
                List<PortletFieldsPermission> listAdd = (List) PortletFieldsPermissionLocalServiceUtil.dynamicQuery(queryAdd);
                if (null != listAdd)
                {
                    logger.info("listAdd size: " + listAdd.size());
                    for (PortletFieldsPermission portletFieldsPermission : listAdd)
                    {
                        PortletFieldsPermission entityImpl = PortletFieldsPermissionLocalServiceUtil.createPortletFieldsPermission(0L);
                        entityImpl.setPortletFieldId(portletFieldsPermission.getPortletFieldId());
                        entityImpl.setRoleName(destination);
                        entityImpl.setPermission(portletFieldsPermission.getPermission());
                        entityImpl.setPortletName(portletFieldsPermission.getPortletName());
                        PortletFieldsPermissionLocalServiceUtil.addPortletFieldsPermission(entityImpl);
                        DynamicQuery queryPortletFieldsPermission1 = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                                .add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName))
                                .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(destination))
                                .add(PropertyFactoryUtil.forName("portletFieldId").eq(portletFieldsPermission.getPortletFieldId()));
                        List<PortletFieldsPermission> listPortletFieldsPermission1 = (List) PortletFieldsPermissionLocalServiceUtil
                                .dynamicQuery(queryPortletFieldsPermission1);
                        if (null != listPortletFieldsPermission1 && 0 < listPortletFieldsPermission1.size())
                        {
                            logger.info("listPortletFieldsPermission size: " + listPortletFieldsPermission1.size());
                            entityImpl.setId(listPortletFieldsPermission1.get(0).getId());
                        }
                    }
                }
            }
            actionResponseClass.setStatusCode(0);
            actionResponseClass.setStatusText("Request Processed Successfully");
        }
        catch (SystemException e)
        {
            actionResponseClass.setStatusCode(999);
            actionResponseClass.setStatusText("Failed to process Request");
        }
        catch (PortalException e)
        {
            actionResponseClass.setStatusCode(999);
            actionResponseClass.setStatusText("Failed to process Request");
        }
        return actionResponseClass;
    }


    /**
     * Performs operations related to the permissions of fields within a portlet. This
     * method takes the request, the name of the portlet, and an array of field IDs, and
     * applies permission-related logic to these fields, such as enabling or disabling
     * access.
     *
     * @param request The HttpServletRequest object containing the client's request data.
     * @param portletName The name of the portlet for which the field permissions are
     *            being managed.
     * @param fieldIds An array of field identifiers on which the permission operations
     *            are to be performed. @AIGeneratedComment.
     */
    private void operationOnPortletFieldsPermission(HttpServletRequest request, String portletName, String[] fieldIds)
            throws NumberFormatException, PortalException, SystemException
    {
        String[] roleIds = ParamUtil.getStringValues(request, "roleIds", new String[0]);
        if (roleIds != null)
        {
            logger.info("roleIds length:" + roleIds.length);
            for (String fieldId : fieldIds)
            {
                for (String roleId : roleIds)
                {
                    String roleName = RoleLocalServiceUtil.getRole(Long.parseLong(roleId)).getName();
                    logger.trace("ROLENAME: " + roleName);
                    String paramKey = "permission" + StringPool.COLON + fieldId + StringPool.COLON + roleId;
                    String value = ParamUtil.getString(request, paramKey, StringPool.BLANK);
                    if (StringUtils.isNotEmpty(value))
                    {
                        logger.trace("value: " + value);
                        // add permission for portlet
                        DynamicQuery queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                                .add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName))
                                .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(roleName))
                                .add(PropertyFactoryUtil.forName("portletFieldId").eq(Long.parseLong(fieldId)));
                        List<PortletFieldsPermission> listPortletFieldsPermission = (List) PortletFieldsPermissionLocalServiceUtil
                                .dynamicQuery(queryPortletFieldsPermission);
                        if (null != listPortletFieldsPermission && 0 < listPortletFieldsPermission.size())
                        {
                            logger.trace("List Portlet Fields Permission size: " + listPortletFieldsPermission.size());
                            for (PortletFieldsPermission portletFieldsPermission : listPortletFieldsPermission)
                            {
                                if (!portletFieldsPermission.getPermission().equals(value))
                                {
                                    if ("E".equals(value))
                                    {
                                        PortletFieldsPermissionLocalServiceUtil.deletePortletFieldsPermission(portletFieldsPermission);
                                    }
                                    else
                                    {
                                        portletFieldsPermission.setPermission(value);
                                        PortletFieldsPermissionLocalServiceUtil.updatePortletFieldsPermission(portletFieldsPermission);
                                    }
                                }
                            }
                        }
                        else
                        {
                            if (!"E".equals(value))
                            {
                                PortletFieldsPermission entityImpl = PortletFieldsPermissionLocalServiceUtil.createPortletFieldsPermission(0);
                                entityImpl.setPortletFieldId(Long.parseLong(fieldId));
                                entityImpl.setRoleName(roleName);
                                entityImpl.setPermission(value);
                                entityImpl.setPortletName(portletName);
                                PortletFieldsPermissionLocalServiceUtil.addPortletFieldsPermission(entityImpl);
                                DynamicQuery queryPortletFieldsPermission1 = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                                        .add(PropertyFactoryUtil.forName(PORTLET_NAME).eq(portletName))
                                        .add(PropertyFactoryUtil.forName(ROLE_NAME).eq(roleName))
                                        .add(PropertyFactoryUtil.forName("portletFieldId").eq(Long.parseLong(fieldId)));
                                List<PortletFieldsPermission> listPortletFieldsPermission1 = (List) PortletFieldsPermissionLocalServiceUtil
                                        .dynamicQuery(queryPortletFieldsPermission1);
                                if (null != listPortletFieldsPermission1)
                                {
                                    logger.trace("listPortletFieldsPermission size: " + listPortletFieldsPermission1.size());
                                    entityImpl.setId(listPortletFieldsPermission1.get(0).getId());
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * Checks if the given id exists within the provided array. This method iterates
     * through the array to determine if the specified id is present. It is typically used
     * to verify the existence of an element before performing operations.
     *
     * @param id The id to search for within the array.
     * @param arr The array of string identifiers to be searched.
     * @return true if the id is found in the array, false otherwise. @AIGeneratedComment.
     */
    private boolean isExist(long id, String[] arr)
    {
        if (arr == null)
        {
            return false;
        }
        boolean flag = false;
        for (String ids : arr)
        {
            if (ids.equals(String.valueOf(id)))
            {
                flag = true;
                break;
            }
        }
        return flag;
    }


    /**
     * Renders the specific view for a portlet request. This method handles the rendering
     * logic for a particular portlet based on the RenderRequest and RenderResponse
     * provided. It is responsible for generating the correct output to the user's browser
     * or portlet window.
     *
     * @param request The render request object containing the client's request
     *            information.
     * @param response The render response object used to send data to the client.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet processing error occurs. @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        try
        {
            request.setAttribute("roleMap", RoleBasedAccessUtility.getInstance().getRoleMap());
        }
        catch (Exception e)
        {
            // TODO: handle exception
            logger.warn("Error occurred while rendering the JSP" + e.getMessage());
        }
        super.renderSpecific(request, response);
    }
}
