<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<alepo-core:help name="holiday-guide"></alepo-core:help>
<%
	String strutsPath = "/ase/holidaypolicy_view";
	PortletURL deleteHolidayPolicy = actionURL;
	deleteHolidayPolicy.setParameter("struts_action", strutsPath);
	deleteHolidayPolicy.setParameter("CMD", "deleteHolidayPolicy");
	deleteHolidayPolicy.setParameter("ENTITY",HolidayPolicy.class.getName());
%>
<script>
	function deleteHolidayPolicy()
	{
		javascript:confirmDelRecords('delmultiple', '<%=deleteHolidayPolicy.toString()%>',
				oTableHolidayPolicy,'','Deleting this records will Delete associated Public Holidays!! Are you sure you want to delete records?','json');
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableHolidayPolicy"	
	datatableColumns="
		table.holidaypolicy.holidayPolicyIndex,
		table.holidaypolicy.holidayPolicyName,
		table.holidaypolicy.description,
		checkbox"
	searchColumns=""	
	queryId="HOLIDAYPOLICY.LIST" 	
	languageKeyPrefix="HOLIDAYPOLICY"
	entityClass="<%=HolidayPolicy.class.getName()%>"
	hidddenColumnsIndex="0"
	addVisible="true" 
	deleteVisible="false" 
	showUpdateLink="true" 
	addUpdateWithPopup="false" >
		
	<actionHTML>
		 <input class="delete-button" type="Button" value="<liferay-ui:message key="HOLIDAYPOLICY_DELETE"/>" onClick="deleteHolidayPolicy();" style="display: none;" />
	</actionHTML>
</alepo-datatable:datatable>