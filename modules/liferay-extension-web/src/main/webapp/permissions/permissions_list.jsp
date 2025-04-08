<%@ include file="../init.jsp"%>
<%@ page import="com.liferay.portal.kernel.model.Portlet" %>
<%@ page import="com.liferay.portal.kernel.service.PortletLocalServiceUtil" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Collections" %>
<%@ page import="java.util.Comparator" %>

<%
renderURL.setParameter("CMD", "edit");
renderURL.setParameter("mvcPath", "/permissions/permissions_form.jsp");
renderURL.setParameter("ENTITY", "com.alepo.se.extension.model.PortletFieldsPermission");
%>
<script type="text/javascript">
    function renderURL(id, portletName) { 
        // Remove numeric suffix from portletName (like '5231' in 'customerview_WAR_subscribermanagement5231')
        var cleanPortletName = portletName.replace(/\d+$/, '');
        
        var url = '<%=renderURL%>' +
            '&portletResource=' + cleanPortletName +
            '&recId=' + id;
            console.log("url is : " + url);
        return '<a href="' + url + '">' + portletName + '</a>'
    }
    
    jQuery(document).ready(function() {
        // Hide the portletName div using jQuery
        jQuery('[for="table.p.portletName"]').parent().css("display", "none");
        
        // Hook into the portlet display name dropdown
        jQuery('select[name="portletDisplayName"]').on('change', function() {
            var selectedValue = jQuery(this).val();
            if (selectedValue && selectedValue !== "All") {
                // Extract the portlet name from the selected value (format: "displayName|portletId")
                var parts = selectedValue.split("|");
                if (parts.length > 1) {
                    var portletBaseId = parts[1];
                    
                    // Set the portlet name in the hidden field - use LIKE with the base portlet ID
                    jQuery('input[name="table.p.portletName"]').val(portletBaseId);
                    
                    // Use 'sw' (starts with) for matching portlet names with possible numeric suffixes
                    jQuery('#PORTLETNAME').val('sw');
                }
            } else {
                // Clear the search if "All" is selected
                jQuery('input[name="table.p.portletName"]').val('');
            }
        });
    });
</script>

<alepo-datatable:datatable tableIdentifier="oTablePortletFieldsTable"	
    datatableColumns="
        table.p.id,
        table.p.portletName,
        table.p.controllName,
        table.p.controllType,
        table.p.controllKey,
        table.p.mandatory,
        table.p.systemMandatory"
    searchColumns="
        portletDisplayName=Portlet Display Name,
        table.p.portletName=PortletName,
        table.p.controllName,
        table.p.controllKey"
    queryId="fieldstable.list" 	
    languageKeyPrefix="PORTLET_FIELDS_TABLE"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    entityClass="<%=PortletFieldsPermission.class.getName()%>"
    hiddenColumnsIndex="0,7"
    sortedColumnIndex="1,2"
    sAjaxSource="<%=cleanResourceURL.toString() %>"
    addVisible="true"
    addMvcPath="/permissions/permissions_addform.jsp"
    deleteVisible="false" 
    showUpdateLink="false"
    addUpdateWithPopup="false">
    <fnrender columnIndex="1">
        return renderURL(row['id'], row['portletName']);
    </fnrender>
    <searchColumnValues columnName="portletDisplayName"><%
        out.print("All=All");
        
        try {
            List<Portlet> portlets = PortletLocalServiceUtil.getPortlets(themeDisplay.getCompanyId());
            Map<String, String> displayNameMap = new HashMap<String, String>();
            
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
                
                // Extract base portlet ID by removing numeric suffix
                String basePortletId = portletId.replaceAll("\\d+$", "");
                
                // Add to display name map (combine display name with base portlet ID)
                String optionValue = displayName + "|" + basePortletId;
                
                // Show display name and base portlet ID in parentheses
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
                out.print("," + entry.getKey() + "=" + entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        %></searchColumnValues>
    <searchColumnCriterias columnName="table.p.portletName">
        [hidden]sw=Starts With
    </searchColumnCriterias>
</alepo-datatable:datatable>