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
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.LayoutTypePortlet;
import com.liferay.portal.kernel.model.PortletPreferences;
import com.liferay.portal.kernel.service.*;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.util.*;

import javax.portlet.*;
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
     * Processes the specific action request.
     * This method overrides the parent's processSpecific to add support for the addField operation.
     * 
     * @param req The ActionRequest containing the client's request.
     * @param url The PortletURL for sending data back to the client.
     * @param entity The class of the entity being processed.
     * @return An ActionResponseClass containing the result of the operation.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
    {
        try {
            String cmd = req.getParameter("CMD");
            
            if (cmd.equalsIgnoreCase("addField")) {
                // Process the add field action
                return addField(req);
            } else if (cmd.equalsIgnoreCase("updateField")) {
                // Process the update field action
                return updateField(req);
            } else {
                // Let the parent handle other commands
                return super.processSpecific(req, url, entity);
            }
        } catch (Exception e) {
            logger.error("Error processing action: " + e.getMessage(), e);
            return new ActionResponseClass(999, "Error processing action: " + e.getMessage());
        }
    }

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
     * Processes the addition of a new field to the portlet.
     * This method adds a new record to the PortletFieldsTable and also adds appropriate entries
     * to the PortletFieldsPermission table for each role.
     *
     * @param req The ActionRequest containing the form parameters.
     * @return An ActionResponseClass with status information.
     */
    /**
     * Processes the addition of a new field to the portlet.
     * This method adds a new record to the PortletFieldsTable and also adds appropriate entries
     * to the PortletFieldsPermission table for each role.
     *
     * @param req The ActionRequest containing the form parameters.
     * @return An ActionResponseClass with status information.
     */
    public ActionResponseClass addField(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);

        try {
            // Get the service context
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            long companyId = serviceContext.getCompanyId();

            // Get form parameters
            String portletName = ParamUtil.getString(request, "portletName", "");
            String controllName = ParamUtil.getString(request, "controllName", "");
            String controllType = ParamUtil.getString(request, "controllType", "");
            String controllKey = ParamUtil.getString(request, "controllKey", "");
            boolean mandatory = ParamUtil.getBoolean(request, "mandatory", false);
            boolean systemMandatory = ParamUtil.getBoolean(request, "systemMandatory", false);
            boolean hidden = ParamUtil.getBoolean(request, "hidden", false);

            logger.info("Adding field - portletName: " + portletName + ", controllName: " + controllName +
                    ", controllType: " + controllType + ", controllKey: " + controllKey);

            // Validate required fields
            if (StringUtils.isEmpty(portletName) || StringUtils.isEmpty(controllName) ||
                    StringUtils.isEmpty(controllType) || StringUtils.isEmpty(controllKey)) {
                actionResponseClass.setStatusCode(999);
                actionResponseClass.setStatusText("Required fields are missing");
                return actionResponseClass;
            }

            // Get the clean portlet name (without numeric suffix)
            String cleanPortletName = portletName.replaceAll("\\d+$", "");

            // Get deployment locations
            List<String> deploymentLocations = Collections.singletonList(getPortletDeploymentLocations(cleanPortletName, companyId));
            String deployedOnStr = String.join(", ", deploymentLocations);

            // Create and save the new PortletFieldsTable entry
            PortletFieldsTable portletField = PortletFieldsTableLocalServiceUtil.createPortletFieldsTable(0);
            portletField.setPortletName(portletName);
            portletField.setControllName(controllName);
            portletField.setControllType(controllType);
            portletField.setControllKey(controllKey);
            portletField.setMandatory(mandatory);
            portletField.setSystemMandatory(systemMandatory);
            portletField.setHidden(hidden);
            portletField.setDeployedOn(deployedOnStr);
            portletField.setCompanyId(companyId);

            // Save the new field to the database
            portletField = PortletFieldsTableLocalServiceUtil.addPortletFieldsTable(portletField);
            long portletFieldId = portletField.getId();

            // If the ID is still 0, try to find the newly created record
            if (portletFieldId == 0) {
                logger.info("Field created but ID is 0, trying to find it by unique attributes");

                // Find the newly created record to get its ID
                DynamicQuery query = PortletFieldsTableLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("portletName").eq(portletName))
                        .add(PropertyFactoryUtil.forName("controllName").eq(controllName))
                        .add(PropertyFactoryUtil.forName("controllType").eq(controllType))
                        .add(PropertyFactoryUtil.forName("controllKey").eq(controllKey));

                List<PortletFieldsTable> results = PortletFieldsTableLocalServiceUtil.dynamicQuery(query);

                if (results != null && !results.isEmpty()) {
                    portletField = results.get(0);
                    portletFieldId = portletField.getId();
                    logger.info("Found field with ID: " + portletFieldId);
                }
            }

            if (portletFieldId > 0) {
                // Process role permissions
                Enumeration<String> paramNames = request.getParameterNames();

                while (paramNames.hasMoreElements()) {
                    String paramName = paramNames.nextElement();

                    // Check if this is a permission parameter (format: "permission:RoleName")
                    if (paramName.contains("permission:")) {
                        // Extract the role name from the parameter name
                        String roleName = paramName.substring(paramName.indexOf(":") + 1);
                        String permission = ParamUtil.getString(request, paramName, "E");

                        logger.info("Processing permission - Role: " + roleName + ", Permission: " + permission);

                        // Only create permission entry if it's not the default ("E" - update)
                        if (!permission.equals("E")) {
                            PortletFieldsPermission permissionEntry = PortletFieldsPermissionLocalServiceUtil.createPortletFieldsPermission(0);
                            permissionEntry.setPortletFieldId(portletFieldId);
                            permissionEntry.setRoleName(roleName);
                            permissionEntry.setPermission(permission);
                            permissionEntry.setPortletName(portletName);
                            permissionEntry.setCompanyId(companyId);

                            PortletFieldsPermissionLocalServiceUtil.addPortletFieldsPermission(permissionEntry);
                            logger.info("Added permission entry for role: " + roleName);
                        }
                    }
                }

                // Success response
                actionResponseClass.setStatusCode(0);
                actionResponseClass.setStatusText("Field added successfully");
                logger.info("Field added successfully with ID: " + portletFieldId);
            } else {
                actionResponseClass.setStatusCode(999);
                actionResponseClass.setStatusText("Failed to add field - ID not generated");
                logger.error("Failed to add field - ID not generated");
            }
        } catch (Exception e) {
            logger.error("Error adding field: " + e.getMessage(), e);
            actionResponseClass.setStatusCode(999);
            actionResponseClass.setStatusText("Failed to add field: " + e.getMessage());
        }

        return actionResponseClass;
    }

    /**
     * Updates an existing field in the portlet.
     * This method updates a record in the PortletFieldsTable and also updates entries
     * in the PortletFieldsPermission table for each role.
     *
     * @param req The ActionRequest containing the form parameters.
     * @return An ActionResponseClass with status information.
     */
    /**
     * Updates an existing field in the portlet.
     * This method updates a record in the PortletFieldsTable and also updates entries
     * in the PortletFieldsPermission table for each role.
     *
     * @param req The ActionRequest containing the form parameters.
     * @return An ActionResponseClass with status information.
     */
    public ActionResponseClass updateField(ActionRequest req)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);

        try {
            // Get the record ID
            String recId = ParamUtil.getString(request, "recId", "");
            if (StringUtils.isEmpty(recId)) {
                actionResponseClass.setStatusCode(999);
                actionResponseClass.setStatusText("Record ID is missing");
                return actionResponseClass;
            }

            long fieldId = Long.parseLong(recId);
            logger.info("Updating field with ID: " + fieldId);

            // Get the existing record
            PortletFieldsTable portletField = PortletFieldsTableLocalServiceUtil.getPortletFieldsTable(fieldId);
            if (portletField == null) {
                actionResponseClass.setStatusCode(999);
                actionResponseClass.setStatusText("Record not found");
                return actionResponseClass;
            }

            // Get form parameters (keep original portletName)
            String portletName = portletField.getPortletName(); // Keep original portlet name
            String controllName = ParamUtil.getString(request, "controllName", "");
            String controllType = ParamUtil.getString(request, "controllType", "");
            String controllKey = ParamUtil.getString(request, "controllKey", "");
            boolean mandatory = ParamUtil.getBoolean(request, "mandatory", false);
            boolean systemMandatory = ParamUtil.getBoolean(request, "systemMandatory", false);
            boolean hidden = ParamUtil.getBoolean(request, "hidden", false);

            logger.info("Updating field - controllName: " + controllName +
                    ", controllType: " + controllType + ", controllKey: " + controllKey);

            // Validate required fields
            if (StringUtils.isEmpty(controllName) || StringUtils.isEmpty(controllType) ||
                    StringUtils.isEmpty(controllKey)) {
                actionResponseClass.setStatusCode(999);
                actionResponseClass.setStatusText("Required fields are missing");
                return actionResponseClass;
            }

            // Get the clean portlet name (without numeric suffix)
            String cleanPortletName = portletName.replaceAll("\\d+$", "");

            // Get the service context
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            long companyId = serviceContext != null ? serviceContext.getCompanyId() : 0;

            // Get deployment locations
            List<String> deploymentLocations = Collections.singletonList(getPortletDeploymentLocations(cleanPortletName, companyId));
            String deployedOnStr = String.join(", ", deploymentLocations);

            // Update the PortletFieldsTable entry
            portletField.setControllName(controllName);
            portletField.setControllType(controllType);
            portletField.setControllKey(controllKey);
            portletField.setMandatory(mandatory);
            portletField.setSystemMandatory(systemMandatory);

            // Update new fields (handle compatibility with older versions)
            try {
                portletField.setHidden(hidden);
            } catch (Exception e) {
                // Field might not exist in older models
                logger.warn("Could not set hidden field: " + e.getMessage());
            }

            try {
                portletField.setDeployedOn(deployedOnStr);
            } catch (Exception e) {
                // Field might not exist in older models
                logger.warn("Could not set deployedon field: " + e.getMessage());
            }

            // Save the updated field to the database
            portletField = PortletFieldsTableLocalServiceUtil.updatePortletFieldsTable(portletField);

            // Update role permissions
            Enumeration<String> paramNames = request.getParameterNames();
            // First get all current permissions for this field
            DynamicQuery permQuery = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("portletFieldId").eq(fieldId));

            List<PortletFieldsPermission> existingPermissions =
                    PortletFieldsPermissionLocalServiceUtil.dynamicQuery(permQuery);

            // Create a map for easier lookup
            Map<String, PortletFieldsPermission> permissionsMap = new HashMap<>();
            for (PortletFieldsPermission perm : existingPermissions) {
                permissionsMap.put(perm.getRoleName(), perm);
            }

            // Process the permissions from the form
            while (paramNames.hasMoreElements()) {
                String paramName = paramNames.nextElement();

                // Check if this is a permission parameter (format: "permission:RoleName")
                if (paramName.contains("permission:")) {
                    // Extract the role name from the parameter name
                    String roleName = paramName.substring(paramName.indexOf(":") + 1);
                    String permission = ParamUtil.getString(request, paramName, "E");

                    logger.info("Processing permission - Role: " + roleName + ", Permission: " + permission);

                    // Check if we already have a permission entry for this role
                    if (permissionsMap.containsKey(roleName)) {
                        PortletFieldsPermission existingPerm = permissionsMap.get(roleName);

                        // If permission is "E" (update), delete the entry as it's the default
                        if (permission.equals("E")) {
                            PortletFieldsPermissionLocalServiceUtil.deletePortletFieldsPermission(existingPerm);
                            logger.info("Deleted permission entry for role: " + roleName);
                        }
                        // If permission is different from current, update it
                        else if (!existingPerm.getPermission().equals(permission)) {
                            existingPerm.setPermission(permission);
                            PortletFieldsPermissionLocalServiceUtil.updatePortletFieldsPermission(existingPerm);
                            logger.info("Updated permission entry for role: " + roleName);
                        }
                    }
                    // If we don't have an entry and permission is not "E", create a new one
                    else if (!permission.equals("E")) {
                        PortletFieldsPermission permissionEntry =
                                PortletFieldsPermissionLocalServiceUtil.createPortletFieldsPermission(0);
                        permissionEntry.setPortletFieldId(fieldId);
                        permissionEntry.setRoleName(roleName);
                        permissionEntry.setPermission(permission);
                        permissionEntry.setPortletName(portletName);
                        permissionEntry.setCompanyId(companyId);

                        PortletFieldsPermissionLocalServiceUtil.addPortletFieldsPermission(permissionEntry);
                        logger.info("Added new permission entry for role: " + roleName);
                    }
                }
            }

            // Success response
            actionResponseClass.setStatusCode(0);
            actionResponseClass.setStatusText("Field updated successfully");
            logger.info("Field updated successfully with ID: " + fieldId);
        } catch (Exception e) {
            logger.error("Error updating field: " + e.getMessage(), e);
            actionResponseClass.setStatusCode(999);
            actionResponseClass.setStatusText("Failed to update field: " + e.getMessage());
        }

        return actionResponseClass;
    }

    /**
     * Retrieves the deployment locations (friendlyURLs) for a specific portlet
     * @param portletId The base portlet ID to search for
     * @param companyId The company ID
     * @return A list of friendly URLs where the portlet is deployed
     */
    public String getPortletDeploymentLocations(String portletId, long companyId) {
        Set<String> uniqueFriendlyURLs = new LinkedHashSet<>(); // Use Set to avoid duplicates

        try {
            logger.debug("Looking for portlet deployments with ID: " + portletId + " in company: " + companyId);

            // Get all site groups for the company
            List<Group> groups = GroupLocalServiceUtil.getCompanyGroups(companyId, 0, 1000);

            for (Group group : groups) {
                if (!group.isActive()) {
                    continue;
                }

                // Get all layouts (pages) for this group - both public and private
                processLayoutsForPortlet(group, false, portletId, uniqueFriendlyURLs);
                processLayoutsForPortlet(group, true, portletId, uniqueFriendlyURLs);
            }

            logger.debug("Found " + uniqueFriendlyURLs.size() + " deployment locations for portlet: " + portletId);

            // Convert the set to a comma-separated string
            return String.join(", ", uniqueFriendlyURLs);
        } catch (Exception e) {
            logger.error("Error retrieving portlet deployment locations", e);
            return "";
        }
    }

    /**
     * Helper method to process layouts and find portlet instances
     */
    private void processLayoutsForPortlet(
            Group group,
            boolean privateLayout,
            String portletId,
            Set<String> uniqueFriendlyURLs) {

        try {
            long groupId = group.getGroupId();

            // Get layouts for this group
            List<Layout> layouts = LayoutLocalServiceUtil.getLayouts(groupId, privateLayout);

            for (Layout layout : layouts) {
                // Get portlet preferences for this layout
                try {
                    List<com.liferay.portal.kernel.model.PortletPreferences> preferences =
                            PortletPreferencesLocalServiceUtil.getPortletPreferencesByPlid(layout.getPlid());

                    for (PortletPreferences pref : preferences) {
                        // Check if this preference is for our target portlet
                        String prefPortletId = pref.getPortletId();

                        if (prefPortletId.startsWith(portletId)) {
                            String friendlyURL = layout.getFriendlyURL();
                            uniqueFriendlyURLs.add(friendlyURL);
                            break;
                        }
                    }

                    // Process child layouts
                    List<Layout> childLayouts = layout.getChildren();
                    for (Layout childLayout : childLayouts) {
                        List<com.liferay.portal.kernel.model.PortletPreferences> childPrefs =
                                PortletPreferencesLocalServiceUtil.getPortletPreferencesByPlid(childLayout.getPlid());

                        for (com.liferay.portal.kernel.model.PortletPreferences childPref : childPrefs) {
                            if (childPref.getPortletId().startsWith(portletId)) {
                                String childFriendlyURL = childLayout.getFriendlyURL();
                                uniqueFriendlyURLs.add(childFriendlyURL);
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    logger.warn("Error processing portlet preferences for layout: " + layout.getPlid(), e);
                }
            }
        } catch (Exception e) {
            logger.warn("Error processing layouts for group: " + group.getGroupId() + ", privateLayout: " + privateLayout, e);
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
