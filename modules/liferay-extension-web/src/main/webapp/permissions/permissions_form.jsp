<%@ include file="../init.jsp"%>
<%@ page import="java.util.*" %>
<%@ page import="com.liferay.portal.kernel.dao.orm.*" %>
<%@ page import="com.liferay.portal.kernel.util.*" %>

<%
    // Using the existing portletNameVar and actionURL from init.jsp
    
    // Initialize lists and maps for field permissions
    List<PortletFieldsTable> listPortletFields = new ArrayList<PortletFieldsTable>();
    Map<Long, String> fieldTypeMap = new HashMap<Long, String>();
    TreeMap<Long, String> fieldMap = new TreeMap<Long, String>();
    
    // Query for portlet fields
    DynamicQuery queryPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery()
            .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar))
            .addOrder(OrderFactoryUtil.asc("controllType"));
    
    List<Object> listPortletFieldsTable = new ArrayList<Object>();
    listPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery(queryPortletFieldsTable);
    
    if (null != listPortletFieldsTable && 0 < listPortletFieldsTable.size()) {
        Iterator<Object> pdlitr = listPortletFieldsTable.iterator();
        while (pdlitr.hasNext()) {
            PortletFieldsTable pd = (PortletFieldsTable) pdlitr.next();
            listPortletFields.add(pd);
            fieldMap.put(pd.getId(), pd.getControllKey());
            fieldTypeMap.put(pd.getId(), pd.getControllType());
        }
    }
    
    // Get field permissions
    Map<String, String> fieldPermissionMap = new HashMap<String, String>();
    DynamicQuery queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
            .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar));
    
    List<Object> listPortletFieldsPermission = new ArrayList<Object>();
    listPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery(queryPortletFieldsPermission);
    
    if (null != listPortletFieldsPermission && 0 < listPortletFieldsPermission.size()) {
        Iterator<Object> pdlitr = listPortletFieldsPermission.iterator();
        while (pdlitr.hasNext()) {
            PortletFieldsPermission pd = (PortletFieldsPermission) pdlitr.next();
            fieldPermissionMap.put(pd.getPortletFieldId() + ":" + pd.getRoleName(), pd.getPermission());
        }
    }
    
    String divDisplay = "style=\"display: none;\"";
    if (null != session.getAttribute("divDisplayAttr")) {
        divDisplay = (String) session.getAttribute("divDisplayAttr");
        session.removeAttribute("divDisplayAttr");
    }
    
    // Get request parameters
    PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/permissions/permissions_list.jsp");
    
    // Update actionURL parameters
    actionURL.setParameter("struts_action", "/ase/fieldpermission_action");
    actionURL.setParameter("CMD", "edit");
    actionURL.setParameter("ENTITY", PortletFieldsPermission.class.getName());
%>

<div id="search-list-panel">
    <!-- List Panel Section -->
    <div class="card">
        <div class="alepo-list-header card-header list-header-padding border-bottom card-border-color">
            <div class="row">
                <div class="col-auto generic-text-color list-header-align">
                    <liferay-ui:message key="FIELD_PERMISSION_LIST" />
                </div>
                <div class="col actions list-button-padding">
                    <!-- Action Buttons -->
                </div>
            </div>
        </div>
        
        <div class="alepo-list-body">
            <form id="fieldPermission-fm" action="<%=actionURL%>" method="post">
                <div style="display: none">
                    Copy permissions from <select name="<portlet:namespace/>source" id="source">
                        <option value="">--Select--</option>
                        <% for (Map.Entry<Long, String> entry1 : roleMap.entrySet()) { %>
                        <option value="<%=entry1.getValue()%>"><%=entry1.getValue()%></option>
                        <% } %>
                    </select> to <select name="<portlet:namespace/>destination" id="destination">
                        <option value="">--Select--</option>
                        <% for (Map.Entry<Long, String> entry1 : roleMap.entrySet()) { %>
                        <option value="<%=entry1.getValue()%>"><%=entry1.getValue()%></option>
                        <% } %>
                    </select> role. <input type="checkbox" name="<portlet:namespace/>checkAll" id="checkAll"></input> Across all the pages.
                </div>
                
                <input type="hidden" name="portletName" value="<%=portletNameVar%>" />
                
                <table id="field-permission-table" class="display dataTable no-footer"> 
                    <thead>
                        <tr class="portlet-section-header results-header">
                            <th style="width: 150px; min-width: 150px; max-width: 150px;" class="sorting_disabled" data-column-index="0">
                                <div class="rbacontrols"><liferay-ui:message key="ROLES" /></div>
                            </th>
                            <% 
                            int columnIndex = 1;
                            for (Map.Entry<Long, String> entry1 : roleMap.entrySet()) { 
                            %>
                            <th style="width: 90px; min-width: 90px; max-width: 90px;" class="sorting_disabled" data-column-index="<%=columnIndex++%>">
                                <input type="hidden" name="roleIds" value="<%=entry1.getKey()%>" /> 
                                <%=entry1.getValue()%>
                            </th>
                            <% } %>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                        Iterator<PortletFieldsTable> pdlitr = listPortletFields.iterator();
                        while (pdlitr.hasNext()) {
                            PortletFieldsTable pdf = pdlitr.next();
                            long id = pdf.getId();
                            boolean mandatory = (pdf.getMandatory()) ? pdf.getMandatory() : false;
                            boolean systemmandatory = (pdf.getSystemMandatory()) ? pdf.isSystemMandatory() : false;
                        %>
                        <tr>
                            <td>
                                <div class="rbacontrols" style="width: 150px; min-width: 150px; max-width: 150px;">
                                    <input type="hidden" name="fieldIds" value="<%=id%>" /> 
                                    <input type="hidden" name="fieldNames" value="<%=pdf.getControllName()%>" />
                                    
                                    <% if (systemmandatory) { %> 
                                    <input type="checkbox" name="mandatory" style="display: none;" id="mandatory:<%=id%>" value="<%=id%>" checked /> 
                                    <input type="checkbox" checked disabled="disabled" />
                                    <% } else { %> 
                                    <input type="checkbox" name="mandatory" id="mandatory:<%=id%>" value="<%=id%>" <%=(mandatory) ? "checked" : ""%> /> 
                                    <% } %>

                                    <!-- Control Type Icons -->
                                    <% if (pdf.getControllType().equals("button")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Button OK)/Form Input (Button OK)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("checkbox")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Checkbox)/Form Input (Checkbox)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("text")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("textarea")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Textarea)/Form Input (Textarea)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("radio")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Radio)/Form Input (Radio)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("select")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Select Single)/Form Input (Select Single)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("date")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png">
                                    <% } else if (pdf.getControllType().equals("popup")) { %>
                                    <img alt="DATE" src="/o/alepo-theme/images/ase/html/View Source/View Source_24x24.png">
                                    <% } %>

                                    <liferay-ui:message key="<%=pdf.getControllKey()%>" />
                                </div>
                            </td>
                            <% for (Map.Entry<Long, String> entry3 : roleMap.entrySet()) { %>
                            <% 
                                String permissionValue = fieldPermissionMap.get(id + ":" + entry3.getValue());
                                if (permissionValue == null) permissionValue = "E";
                            %>
                            <input type="hidden" name="allaccess" value="<%=id + ":" + entry3.getKey()%>" />
                            <td style="width: 90px; min-width: 90px; max-width: 90px;">
                                <div id="text:<%=id + ":" + entry3.getKey()%>" style="display: block;">
                                    <a href="javascript:;;" onclick="show('<%=id + ":" + entry3.getKey()%>')"> 
                                        <%=(permissionValue.equals("E")) ? "Update" : (permissionValue.equals("R")) ? "Read Only" : "Hide"%>
                                    </a>
                                </div>
                                <div id="select:<%=id + ":" + entry3.getKey()%>" style="display: none;">
                                    <select id="permission:<%=id + ":" + entry3.getKey()%>" name="permission:<%=id + ":" + entry3.getKey()%>" class="permission-select">
                                        <option value="E" <%=(permissionValue.equals("E")) ? "selected" : ""%>>Update</option>
                                        <option value="R" <%=(permissionValue.equals("R")) ? "selected" : ""%>>Read Only</option>
                                        <option value="H" <%=(permissionValue.equals("H")) ? "selected" : ""%>>Hide</option>
                                    </select>
                                </div>
                            </td>
                            <% } %>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
                
                <!-- Buttons in bottom right corner of the card -->
                <div class="actions text-right p-3">
                    <button type="submit" class="save-button btn btn-primary" onclick="return checkmandatoryfields();">
                        <i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE" />
                    </button>
                    <button type="button" class="cancel-button btn btn-outline-danger ml-2" onClick="location.href='<%=backURL.toString()%>'">
                        <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="Back" />
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<div id="view-content-panel" style="display:none"></div>
<div id='preferences-dialog' style='display:none' title='Basic dialog'><p>This is the default dialog</p></div>

<!-- DataTable initialization script -->
<script type="text/javascript">
    var fieldPermission;
    
    jQuery(document).ready(function() {
        fieldPermission = jQuery('#field-permission-table').DataTable({
            'processing': true,
            'serverSide': false,
            'lengthMenu': [[10, 50, 100, 1000, 5000], [10, 50, 100, 1000, 5000]],
            'fnFormatNumber': function(iIn) { return iIn + ''; },
            'buttons': [],
            'colReorder': true,
            'pagingType': 'full_numbers',
            'dom': '<"alptabletop"lB>r<"alptablewrapper"t>ip<"alptablebottom">',
            'autoWidth': false,
            'order': [[1, 'asc']],
            'bSort': false,
            scrollY: "300px",
            scrollX: true,
            scrollCollapse: true,
            fixedColumns: {
                left: 1
            },
            language: {
                processing: "Processing...",
                search: "Search:",
                lengthMenu: "Show _MENU_ entries",
                info: "Showing _START_ to _END_ of _TOTAL_ entries",
                infoEmpty: "Showing 0 to 0 of 0 entries",
                infoFiltered: "(filtered from _MAX_ total entries)",
                emptyTable: "No data available in table",
                zeroRecords: "No matching records found"
            },
            columnDefs: [
                { width: '150px', targets: 0, orderable: false, className: 'sorting_disabled' },
                { width: '90px', targets: '_all', orderable: false, className: 'sorting_disabled' }
            ],
            fixedHeader: true
        });
        loadInnerDatatableCss();
        makeAjaxSubmit('fieldPermission-fm', false, false);
    });
    
    function checkmandatoryfields() {
        var source = document.getElementById("source").value;
        var destination = document.getElementById("destination").value;
        if ((source == "" && destination == "") || (source != "" && destination != "")) {
            if (source != "" && source == destination) {
                alert("source and destination role can not be same.");
                return false;
            } else {
                var fieldIds = document.getElementsByName("fieldIds");
                var fieldNames = document.getElementsByName("fieldNames");
                var roleIds = document.getElementsByName("roleIds");
                var countIndex = 1;
                var errormsg = '';
                var flag = false;
                for (var i = 0; i < fieldIds.length; i++) {
                    if (document.getElementById("mandatory:" + fieldIds[i].value).checked) {
                        var flagrole = false;
                        for (var j = 0; j < roleIds.length; j++) {
                            var per = document.getElementById("permission:" + fieldIds[i].value + ":" + roleIds[j].value).value;

                            if (per == "E") {
                                flagrole = false;
                                break;
                            } else {
                                flagrole = true;
                            }
                        }
                        if (flagrole) {
                            errormsg += "\n" + countIndex + ". " + fieldNames[i].value;
                            flag = true;
                            countIndex++;
                        }
                    }
                }
                if (flag) {
                    alert("Atleast one role should have update permission for following fields:" + errormsg + ".");
                    return false;
                } else {
                    return true;
                }
            }
        } else {
            if (source == "") {
                alert("please select source role.");
            }
            if (destination == "") {
                alert("please select destination role.");
            }
            return false;
        }
    }
    
    function show(id) {
        document.getElementById("select:" + id).style.display = "block";
        document.getElementById("text:" + id).style.display = "none";
    }

    
    function closePopup() {
        // Implement your close popup functionality
        window.close();
    }
</script>

<style>
.portal-popup:not(.article-preview) #main-content{
    top: 50px;
}
.rbacontrols{
    width: 150px !important;
    max-width: 150px !important;
}
.managerba .portlet-body {
    overflow: hidden;
}
.text-right {
    text-align: right !important;
}
.ml-2 {
    margin-left: 0.5rem !important;
}
#field-permission-table th, 
#field-permission-table td {
    width: 100px;
    min-width: 100px;
    max-width: 100px;
    overflow: visible;
}
#field-permission-table th:first-child, 
#field-permission-table td:first-child {
    width: 150px;
    min-width: 150px;
    max-width: 150px;
}
.permission-select {
    width: 100%;
    max-width: 85px;
    font-size: 0.8em;
    padding: 2px;
}
/* Make dropdown options wrap text */
.permission-select option {
    white-space: normal;
    font-size: 0.9em;
}
</style>