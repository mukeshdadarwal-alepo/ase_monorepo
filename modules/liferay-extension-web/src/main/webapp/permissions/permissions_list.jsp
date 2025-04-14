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
// For edit, now redirect to permissions_form.jsp instead of permissions_form.jsp
renderURL.setParameter("CMD", "edit");
renderURL.setParameter("mvcPath", "/permissions/permissions_form.jsp");
renderURL.setParameter("ENTITY", "com.alepo.se.extension.model.PortletFieldsPermission");
renderURL.setParameter("portletResource", request.getParameter("portletResource"));
%>
<script type="text/javascript">
    function renderURL(id, portletName, controllKey) { 
		var cleanPortletName = portletName.replace(/\d+$/, '');
		
		var url = '<%=renderURL%>' +
			'&portletResource=' + encodeURIComponent(cleanPortletName) +
			'&recId=' + id;
		return '<a href="' + url + '">' + controllKey + '</a>'
	}

	function formatPortletName(portletName) {
        return portletName.replace(/\d+$/, '');
    }

	function formatBooleanValue(value) {
        return (value == 1) ? "Yes" : "No";
    }
    
    function formatDeploymentLocations(deployedon) {
        if (!deployedon || deployedon === '') {
            return '<span class="text-muted">Not deployed</span>';
        }
        
        var locations = deployedon.split(", ");
        var count = locations.length;
        
        if (count === 0) {
            return '<span class="text-muted">Not deployed</span>';
        } else if (count === 1) {
            // Create a direct link to the single location
            // Don't encode the entire path - just use it directly since it already includes forward slashes
            var url = '/group/admin' + deployedon; // Notice no encoding and adding deployedon directly
            return '<a href="' + url + '" title="' + deployedon + '">' + deployedon + '</a>';
        } else {
            // Create a list of direct links for each location
            var linksList = [];
            for (var i = 0; i < locations.length; i++) {
                var location = locations[i];
                var url = '/group/admin' + location; // No encoding, add location directly
                linksList.push('<a href="' + url + '">' + location + '</a>');
            }
            
            // Return a dropdown or expandable list for multiple locations
            return '<div class="deployment-links">' +
                   '<span class="deployed-count" onclick="toggleDeploymentLinks(this)">' +
                   'Deployed on ' + count + ' pages <i class="fa fa-caret-down"></i></span>' +
                   '<div class="deployment-links-list" style="display:none;">' + 
                   linksList.join('<br>') + 
                   '</div></div>';
        }
    }

    function toggleDeploymentLinks(element) {
        var linksList = jQuery(element).siblings('.deployment-links-list');
        linksList.toggle();
        
        // Change the caret icon based on visibility
        var caretIcon = jQuery(element).find('i.fa');
        if (linksList.is(':visible')) {
            caretIcon.removeClass('fa-caret-down').addClass('fa-caret-up');
        } else {
            caretIcon.removeClass('fa-caret-up').addClass('fa-caret-down');
        }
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
		table.p.controllKey,
        table.p.controllName,
        table.p.controllType,
        table.p.portletName,
        table.p.mandatory,
        table.p.systemMandatory,
		table.p.hidden,
		table.p.deployedon"
    searchColumns="
        portletDisplayName=Portlet Display Name,
        table.p.portletName=PortletName,
        table.p.controllKey"
    queryId="fieldstable.list" 	
    languageKeyPrefix="PORTLET_FIELDS_TABLE"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    entityClass="<%=PortletFieldsPermission.class.getName()%>"
    hiddenColumnsIndex="0,2"
    sortedColumnIndex="1"
    sAjaxSource="<%=cleanResourceURL.toString() %>"
    addVisible="true"
    addMvcPath="/permissions/permissions_form.jsp"
    deleteVisible="false" 
    showUpdateLink="false"
    addUpdateWithPopup="false">
    <fnrender columnIndex="1">
        return renderURL(row['id'], row['portletName'], row['controllKey']);
    </fnrender>
	<fnrender columnIndex="4">
        return formatPortletName(row['portletName']);
    </fnrender>
	<fnrender columnIndex="5">
        return formatBooleanValue(row['mandatory']);
    </fnrender>
    <fnrender columnIndex="6">
        return formatBooleanValue(row['systemMandatory']);
    </fnrender>
	<fnrender columnIndex="7">
        return formatBooleanValue(row['hidden']);
    </fnrender>
    <fnrender columnIndex="8">
        return formatDeploymentLocations(row['deployedon']);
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
	<searchColumnCriterias columnName="portletDisplayName">
		[hidden]eq=Equals
	</searchColumnCriterias>
</alepo-datatable:datatable>