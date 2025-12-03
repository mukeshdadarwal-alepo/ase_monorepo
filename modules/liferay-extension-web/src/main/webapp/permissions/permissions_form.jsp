<%@ include file="../init.jsp"%>
<%@ page import="com.liferay.portal.kernel.model.Portlet" %>
<%@ page import="com.liferay.portal.kernel.service.PortletLocalServiceUtil" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Collections" %>
<%@ page import="java.util.Comparator" %>
<%@ page import="com.alepo.se.extension.model.PortletFieldsTable" %>
<%@ page import="com.alepo.se.extension.service.PortletFieldsTableLocalServiceUtil" %>
<%@ page import="com.alepo.se.extension.model.PortletFieldsPermission" %>
<%@ page import="com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.dao.orm.DynamicQuery" %>
<%@ page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil" %>
<%@ page import="com.alepo.se.taglib.util.LiferayExtensionHelper" %>
<%
// Check if we're in edit mode
String mode = ParamUtil.getString(request, "CMD", "create");
String recId = ParamUtil.getString(request, "recId", "");
boolean isEdit = mode.equals("edit") && !recId.isEmpty();

// Initialize variables for field values
PortletFieldsTable fieldData = null;
String fieldPortletName = "";
String controllName = "";
String controllKey = "";
String controllType = "";
boolean mandatory = false;
boolean systemMandatory = false;
boolean hidden = false;
String deployedon = "";
Map<String, String> rolePermissions = new HashMap<String, String>();

// Load data if in edit mode
if (isEdit) {
    try {
        // Get field record
        fieldData = PortletFieldsTableLocalServiceUtil.getPortletFieldsTable(Long.parseLong(recId));
        fieldPortletName = fieldData.getPortletName();
        controllName = fieldData.getControllName();
        controllKey = fieldData.getControllKey();
        controllType = fieldData.getControllType();
        mandatory = fieldData.getMandatory();
        systemMandatory = fieldData.getSystemMandatory();
        hidden = fieldData.getHidden(); 
        
        // Handle new fields that might not be in older models
        try {
            // Check if the deployedOn field exists using reflection - with correct case
            java.lang.reflect.Method getDeployedOnMethod = fieldData.getClass().getMethod("getDeployedOn");
            Object deployedOnValue = getDeployedOnMethod.invoke(fieldData);
            if (deployedOnValue instanceof String) {
                deployedon = (String) deployedOnValue;
                if (deployedon == null) {
                    deployedon = "";
                }
            }
        } catch (Exception e) {
            // Field might not exist in older models
            deployedon = "";
        }
        
        
        // Get permissions for this field
        DynamicQuery permQuery = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
            .add(PropertyFactoryUtil.forName("portletFieldId").eq(fieldData.getId()));
            
        @SuppressWarnings("unchecked")
        List<PortletFieldsPermission> permissions = PortletFieldsPermissionLocalServiceUtil.dynamicQuery(permQuery);
        
        // Create a map of role permissions
        for (PortletFieldsPermission perm : permissions) {
            rolePermissions.put(perm.getRoleName(), perm.getPermission());
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    
    // Set action URL parameters for update
    actionURL.setParameter("CMD", "updateField");
    actionURL.setParameter("ENTITY", "com.alepo.se.extension.model.PortletFieldsTable");
    actionURL.setParameter("recId", recId);
} else {
    // Set action URL parameters for create
    actionURL.setParameter("CMD", "addField");
    actionURL.setParameter("ENTITY", "com.alepo.se.extension.model.PortletFieldsTable");
}

// Retrieve the role map from the request or create it if not present
Map<String, Long> allRolesMap = new HashMap<String, Long>();
Map<Long, String> filteredRoleMap = new HashMap<Long, String>();
try {

    allRolesMap = RoleBasedAccessUtility.getInstance().getApplicationRoleMap(LiferayExtensionHelper.getLoggedInUserId());
    
    // Filter roles based on subtype
    for (Map.Entry<String, Long> entry : allRolesMap.entrySet()) {
        try {
            // Get the role object by its ID
            com.liferay.portal.kernel.model.Role role = 
                com.liferay.portal.kernel.service.RoleLocalServiceUtil.getRole(entry.getValue());
            
            // Check if the role's subtype matches our criteria
            if (role.getSubtype() != null && 
                (role.getSubtype().equalsIgnoreCase("Affiliate Admin") || 
                 role.getSubtype().equalsIgnoreCase("System Admin"))) {
                // Add the role to our filtered map
                filteredRoleMap.put(entry.getValue(), entry.getKey());
            }
        } catch (Exception ex) {
            // Skip this role if there's an error
            System.out.println("Error checking role subtype for role ID: " + entry.getValue());
            ex.printStackTrace();
        }
    }
} catch (Exception e) {
    // Handle exception
    e.printStackTrace();
}

// Use the filtered role map instead of the complete role map
Map<Long, String> roleMap = filteredRoleMap;

// Set backURL to return to the list page
PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
backURL.setParameter("mvcPath", "/permissions/permissions_list.jsp");
%>

<script type="text/javascript">
function savePortletField() {
    // Check if portlet is selected
    if (jQuery('#portletDisplayName').val() === "All" && !jQuery('input[name="<portlet:namespace/>portletName"]').val()) {
        alert('Please select a portlet');
        return false;
    }
    
    <% if (!isEdit) { %>
    // Modify portletName to append 5231 (only for new records)
    var portletNameField = jQuery('input[name="<portlet:namespace/>portletName"]');
    var currentPortletName = portletNameField.val();
    if (currentPortletName && !currentPortletName.endsWith('5231')) {
        portletNameField.val(currentPortletName + '5231');
    }
    <% } %>
    
    return true;
}

jQuery(document).ready(function() {
    
    makeAjaxSubmit('portletField-fm', <%= !isEdit %>, true);
    
    <% if (!isEdit) { %>
    // When portlet display name dropdown changes, update the hidden portlet name field
    jQuery('#portletDisplayName').on('change', function() {
        var selectedValue = jQuery(this).val();
        if (selectedValue && selectedValue !== "All") {
            // Extract the portlet name from the selected value (format: "displayName|portletId")
            var parts = selectedValue.split("|");
            if (parts.length > 1) {
                var portletId = parts[1];
                // Set the portlet name field
                jQuery('input[name="<portlet:namespace/>portletName"]').val(portletId);
            }
        } else {
            // Clear the field if "All" is selected
            jQuery('input[name="<portlet:namespace/>portletName"]').val('');
        }
    });
    <% } %>
    
    // Handle checkbox fields
    jQuery(".checkboxField").on('change', function() {
        if (jQuery(this).is(":checked")) {
            jQuery("[name=" + jQuery(this).attr("id") + "]").val("1");
        } else {
            jQuery("[name=" + jQuery(this).attr("id") + "]").val("0");
        }
    });
    
    // Set default permission for all roles
    jQuery('#setAllPermissions').on('change', function() {
        var selectedValue = jQuery(this).val();
        jQuery('.permission-select').val(selectedValue);
    });
});
</script>

<div class="card">
    <form id="portletField-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
        <h4 class="alepo-card-header generic-text-color">
            <% if (isEdit) { %>
            <alepo-core:message key="EDIT_PORTLET_FIELD" />
            <% } else { %>
            <alepo-core:message key="ADD_NEW_PORTLET_FIELD" />
            <% } %>
        </h4>
        <div class="alepo-card-body">
            <div class="row px-4">
                <!-- Portlet Selection -->
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label>
                            <alepo-core:message key="SELECT_PORTLET" /> <font color="red">*</font>
                        </label>
                    </div>
                    <div class="row">
                        <% if (isEdit) { %>
                        <!-- For edit mode, show disabled dropdown with selected portlet and hidden field -->
                        <select id="portletDisplayName" name="<portlet:namespace/>portletDisplayName" disabled>
                            <%
                            String cleanPortletName = fieldPortletName.replaceAll("\\d+$", "");
                            String displayName = "";
                            
                            try {
                                // Try to find the display name for the current portlet ID
                                List<Portlet> portlets = PortletLocalServiceUtil.getPortlets(themeDisplay.getCompanyId());
                                for (Portlet portlet : portlets) {
                                    String portletId = portlet.getPortletId();
                                    String basePortletId = portletId.replaceAll("\\d+$", "");
                                    
                                    if (basePortletId.equals(cleanPortletName)) {
                                        displayName = portlet.getDisplayName();
                                        if (displayName == null || displayName.trim().isEmpty()) {
                                            displayName = portlet.getPortletName();
                                        }
                                        if (displayName == null || displayName.trim().isEmpty()) {
                                            displayName = portletId;
                                        }
                                        break;
                                    }
                                }
                                
                                if (displayName.isEmpty()) {
                                    displayName = cleanPortletName;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                displayName = cleanPortletName;
                            }
                            %>
                            <option value="<%=displayName + "|" + cleanPortletName%>" selected><%=displayName + " (" + cleanPortletName + ")"%></option>
                        </select>
                        <input type="hidden" name="<portlet:namespace/>portletName" value="<%=fieldPortletName%>">
                        <% } else { %>
                        <!-- For add mode, show active dropdown -->
                        <select id="portletDisplayName" name="<portlet:namespace/>portletDisplayName" class="required">
                            <option value="All">-- Select a Portlet --</option>
                            <% 
                            try {
                                List<Portlet> portlets = PortletLocalServiceUtil.getPortlets(themeDisplay.getCompanyId());
                                Map<String, String> displayNameMap = new HashMap<String, String>();
                                
                                // Process each portlet
                                for (Portlet portlet : portlets) {
                                    String portletId = portlet.getPortletId();
                                    
                                    // Skip if portletId doesn't contain _WAR_
                                    if (!portletId.contains("_WAR_")) {
                                        continue;
                                    }
                                    
                                    String displayName = portlet.getDisplayName();
                                    
                                    // If display name is empty, use portlet name
                                    if (displayName == null || displayName.trim().isEmpty()) {
                                        displayName = portlet.getPortletName();
                                        
                                        // If still empty, use ID as fallback
                                        if (displayName == null || displayName.trim().isEmpty()) {
                                            displayName = portletId;
                                        }
                                    }
                                    
                                    // Remove numeric suffix if any
                                    String basePortletId = portletId.replaceAll("\\d+$", "");
                                    
                                    // Add to display name map (combine display name with base portlet ID)
                                    String optionValue = displayName + "|" + basePortletId;
                                    
                                    // Show display name and base portlet ID in parentheses like in the list view
                                    String optionDisplay = displayName + " (" + basePortletId + ")";
                                    
                                    displayNameMap.put(optionValue, optionDisplay);
                                }
                                
                                // Output sorted options
                                List<Map.Entry<String, String>> entries = new ArrayList<Map.Entry<String, String>>(displayNameMap.entrySet());
                                Collections.sort(entries, new Comparator<Map.Entry<String, String>>() {
                                    public int compare(Map.Entry<String, String> a, Map.Entry<String, String> b) {
                                        return a.getValue().compareToIgnoreCase(b.getValue());
                                    }
                                });
                                
                                for (Map.Entry<String, String> entry : entries) {
                                    %><option value="<%=entry.getKey()%>"><%=entry.getValue()%></option><%
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            %>
                        </select>
                        <input type="hidden" name="<portlet:namespace/>portletName" value="">
                        <% } %>
                    </div>
                </div>
                
                <!-- Control Name -->
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label>
                            <alepo-core:message key="CONTROL_NAME" /> <font color="red">*</font>
                        </label>
                    </div>
                    <div class="row">
                        <input type="text" id="systemUserControlName" name="<portlet:namespace/>controllName" maxlength="75" class="required" value="<%=controllName%>">
                    </div>
                </div>
                
                <!-- Control Key (Label) -->
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label>
                            <alepo-core:message key="CONTROL_KEY" /> <font color="red">*</font>
                        </label>
                    </div>
                    <div class="row">
                        <input type="text" id="systemUserControlKey" name="<portlet:namespace/>controllKey" maxlength="75" class="required" value="<%=controllKey%>">
                    </div>
                </div>
                
                <!-- Control Type -->
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label>
                            <alepo-core:message key="CONTROL_TYPE" /> <font color="red">*</font>
                        </label>
                    </div>
                    <div class="row">
                        <select id="systemUserControlType" name="<portlet:namespace/>controllType" class="required">
                            <option value="">-- Select Type --</option>
                            <option value="text" <%=controllType.equals("text") ? "selected" : ""%>>Text Field</option>
                            <option value="textarea" <%=controllType.equals("textarea") ? "selected" : ""%>>Text Area</option>
                            <option value="select" <%=controllType.equals("select") ? "selected" : ""%>>Select Dropdown</option>
                            <option value="checkbox" <%=controllType.equals("checkbox") ? "selected" : ""%>>Checkbox</option>
                            <option value="radio" <%=controllType.equals("radio") ? "selected" : ""%>>Radio Button</option>
                            <option value="button" <%=controllType.equals("button") ? "selected" : ""%>>Button</option>
                            <option value="date" <%=controllType.equals("date") ? "selected" : ""%>>Date Picker</option>
                            <option value="popup" <%=controllType.equals("popup") ? "selected" : ""%>>Popup</option>
                        </select>
                    </div>
                </div>
                <div class="col-md-12 pb-2">
                    <div class="row">
                        <div class="col-md-6">
                            <div class="row">
                                <label>
                                    <alepo-core:message key="DEPLOYED_ON" />
                                </label>
                            </div>
                            <div class="row">
                                <% if (deployedon != null && !deployedon.trim().isEmpty()) { %>
                                    <div class="deployed-locations">
                                        <% 
                                        String[] locations = deployedon.split(", ");
                                        for (String location : locations) {
                                            if (location != null && !location.trim().isEmpty()) {
                                                String url = "/group/admin" + location.trim();
                                        %>
                                            <div class="deployed-location-item">
                                                <i class="fa-solid fa-link btn-icon"></i> 
                                                <a href="<%= url %>" target="_blank" title="Visit <%= location.trim() %>">
                                                    <%= location.trim() %>
                                                </a>
                                            </div>
                                        <% 
                                            }
                                        } 
                                        %>
                                    </div>
                                <% } else { %>
                                    <div class="text-muted pt-2">
                                        <i class="fa-solid fa-info-circle"></i> This portlet is not currently deployed on any page.
                                    </div>
                                <% } %>
                            </div>
                        </div>
                        <div class="col-md-6 pl-1">
                            <div class="checkbox-group d-flex align-items-center">
                                <div class="form-check form-check-inline">
                                    <input type="checkbox" id="mandatory" name="<portlet:namespace/>mandatory" value="1" class="form-check-input mt-3 checkboxField" <%=mandatory ? "checked" : ""%>>
                                    <label class="form-check-label mb-1">
                                        <alepo-core:message key="MANDATORY" />
                                    </label>
                                </div>
                                <div class="form-check form-check-inline">
                                    <input type="checkbox" id="systemMandatory" name="<portlet:namespace/>systemMandatory" value="1" class="form-check-input mt-3  checkboxField" <%=systemMandatory ? "checked" : ""%>>
                                    <label class="form-check-label mb-1">
                                        <alepo-core:message key="SYSTEM_MANDATORY" />
                                    </label>
                                </div>
                                <div class="form-check form-check-inline">
                                    <input type="checkbox" id="hidden" name="<portlet:namespace/>hidden" value="1" class="form-check-input mt-3 checkboxField" <%=hidden ? "checked" : ""%>>
                                    <label class="form-check-label mb-1">
                                        <alepo-core:message key="HIDDEN" />
                                    </label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                
                
                <!-- Role Permissions Section - Now with improved styling -->
                <div class="col-md-12 mt-4 px-0">
                    <div class="card permissions-card">
                        <div class="card-header bg-light">
                            <div class="d-flex justify-content-between align-items-center">
                                <h5 class="card-title mb-0">Role Permissions</h5>
                                <div class="form-inline">
                                    <label class="mr-2">Set all permissions:</label>
                                    <select id="setAllPermissions" class="form-control form-control-sm">
                                        <option value="E">Update</option>
                                        <option value="R">Read Only</option>
                                        <option value="H">Hide</option>
                                    </select>
                                </div>
                            </div>
                        </div>
                        
                        <div class="card-body">
                            <div class="row">
                                <% 
                                int roleCount = roleMap.size();
                                int halfCount = (roleCount + 1) / 2;
                                int counter = 0;
                                
                                // Left column of roles
                                %>
                                <div class="col-md-6">
                                    <table class="table table-striped table-sm">
                                        <thead class="thead-light">
                                            <tr>
                                                <th>Role Name</th>
                                                <th>Permission</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                        <% 
                                        for (Map.Entry<Long, String> entry : roleMap.entrySet()) {
                                            if (counter++ >= halfCount) continue;
                                            String roleId = String.valueOf(entry.getKey());
                                            String roleName = entry.getValue();
                                            String permission = rolePermissions.getOrDefault(roleName, "E"); // Default is "E" (Update)
                                        %>
                                            <tr>
                                                <td><%=roleName%></td>
                                                <td>
                                                    <select name="<portlet:namespace/>permission:<%=roleName%>" class="form-control form-control-sm permission-select">
                                                        <option value="E" <%=permission.equals("E") ? "selected" : ""%>>Update</option>
                                                        <option value="R" <%=permission.equals("R") ? "selected" : ""%>>Read Only</option>
                                                        <option value="H" <%=permission.equals("H") ? "selected" : ""%>>Hide</option>
                                                    </select>
                                                </td>
                                            </tr>
                                        <% } %>
                                        </tbody>
                                    </table>
                                </div>
                                
                                <!-- Right column of roles -->
                                <div class="col-md-6">
                                    <table class="table table-striped table-sm">
                                        <thead class="thead-light">
                                            <tr>
                                                <th>Role Name</th>
                                                <th>Permission</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                        <% 
                                        counter = 0;
                                        for (Map.Entry<Long, String> entry : roleMap.entrySet()) {
                                            if (counter++ < halfCount) continue;
                                            String roleId = String.valueOf(entry.getKey());
                                            String roleName = entry.getValue();
                                            String permission = rolePermissions.getOrDefault(roleName, "E"); // Default is "E" (Update)
                                        %>
                                            <tr>
                                                <td><%=roleName%></td>
                                                <td>
                                                    <select name="<portlet:namespace/>permission:<%=roleName%>" class="form-control form-control-sm permission-select">
                                                        <option value="E" <%=permission.equals("E") ? "selected" : ""%>>Update</option>
                                                        <option value="R" <%=permission.equals("R") ? "selected" : ""%>>Read Only</option>
                                                        <option value="H" <%=permission.equals("H") ? "selected" : ""%>>Hide</option>
                                                    </select>
                                                </td>
                                            </tr>
                                        <% } %>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <!-- Form Buttons -->
        <div class="actions alepo-card-footer mx-2">
            <% if (isEdit) { %>
            <alepo-core:submit class="save-button" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon" onClick="return savePortletField();" dependson="save"/>
            <% } else { %>
            <alepo-core:submit class="save-button" languageKey="SAVE" iconClass="fa-solid fa-floppy-disk btn-icon" onClick="return savePortletField();" dependson="save"/>
            <% } %>
            <button type="button" class="cancel-button" onclick="location.href='<%=backURL.toString()%>'">
                <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
            </button>
        </div>
    </form>
</div>

<style>
/* Improved styling for the permissions section */
.permissions-card {
    border: 1px solid rgba(0, 0, 0, 0.125);
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.permissions-card .card-header {
    padding: 0.75rem 1.25rem;
    border-bottom: 1px solid rgba(0, 0, 0, 0.125);
}

.permissions-card .card-title {
    color: var(--alepo-color1000);
    font-size: 1rem;
    font-weight: 500;
}

.permissions-card .card-body {
    padding: 1.25rem;
}

.permissions-card .table {
    margin-bottom: 0;
}

.permissions-card .table-striped tbody tr:nth-of-type(odd) {
    background-color: rgba(0, 0, 0, 0.02);
}

.permissions-card .thead-light th {
    background-color: var(--alepo-nav100);
    border-color: var(--alepo-nav300);
    color: var(--alepo-color1000);
    font-weight: 500;
    font-size: 0.875rem;
    padding: 0.5rem;
}
.moon .permissions-card .thead-light th {
    background-color: var(--alepo-dark400);
    border-color: var(--alepo-dark800);
}

.moon .table-striped tbody tr:nth-of-type(odd) td,.moon .table-striped tbody tr:nth-of-type(odd) th {
    background-color: var(--alepo-dark900);
}

.permissions-card .table td {
    vertical-align: middle;
    padding: 0.5rem;
}

/* Make the permission dropdown more compact but still readable */
.permission-select {
    width: 100%;
    max-width: 120px;
    display: inline-block;
}

/* Improved "Set all permissions" control */
#setAllPermissions {
    width: 120px;
}

/* Styling for the deployment locations */
.deployed-locations {
    max-height: 150px;
    overflow-y: auto;
    border: 1px solid var(--alepo-nav300);
    border-radius: 4px;
    padding: 0.5rem;
    background-color: var(--alepo-color50);
}

.moon .deployed-locations {
    background-color: var(--alepo-dark800);
    border-color: var(--alepo-dark700);
}

.deployed-location-item {
    padding: 0.3rem 0.5rem;
    margin-bottom: 0.25rem;
    border-radius: 3px;
    background-color: var(--alepo-nav100);
}

.moon .deployed-location-item {
    background-color: var(--alepo-dark700);
}

.deployed-location-item:last-child {
    margin-bottom: 0;
}

.deployed-location-item i {
    margin-right: 0.5rem;
    color: var(--alepo-color700) !important;
}

/* Responsive adjustments */
@media (max-width: 768px) {
    .permissions-card .card-header {
        padding: 0.5rem 0.75rem;
    }
    
    .permissions-card .card-header .d-flex {
        flex-direction: column;
        align-items: flex-start;
    }
    
    .permissions-card .card-header .form-inline {
        margin-top: 0.5rem;
    }
    
    .permissions-card .table th, 
    .permissions-card .table td {
        padding: 0.4rem;
    }
}

.deployed-location-item a {
    color: var(--alepo-color900);
    text-decoration: none;
}

.deployed-location-item a:hover {
    text-decoration: underline;
    color: var(--alepo-color700);
}

.moon .deployed-location-item a {
    color: var(--alepo-color200);
}

.moon .deployed-location-item a:hover {
    color: var(--alepo-color100);
}
</style>