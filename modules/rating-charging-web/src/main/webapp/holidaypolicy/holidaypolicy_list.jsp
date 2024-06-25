<jsp:directive.include file="../init.jsp" />

<%
	PortletURL deleteHolidayPolicy = actionURL;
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
		checkbox,
		table.holidaypolicy.holidayPolicyIndex,
		table.holidaypolicy.holidayPolicyName,
		table.holidaypolicy.description"
	queryId="HOLIDAYPOLICY.LIST" 	
	languageKeyPrefix="HOLIDAYPOLICY"
	entityClass="<%=HolidayPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1"
	addVisible="true"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	addMvcPath="/holidaypolicy/holidaypolicy_form.jsp"
	updateMvcPath="/holidaypolicy/holidaypolicy_form.jsp" 
	deleteVisible="false" 
	showUpdateLink="true" 
	addUpdateWithPopup="false" >
		
	<actionHTML>
		 <input id="oTableHolidayPolicy_delete-button" class="delete-button float-right" type="Button" value="<liferay-ui:message key="HOLIDAYPOLICY_DELETE"/>" onClick="deleteHolidayPolicy();" style="display: none;" />
		 <button type="button" id="oTableHolidayPolicy_delete-button" class="delete-button float-right" style="display: none;" onclick="deleteHolidayPolicy();">
             <i class="fa-solid fa-trash-can btn-icon"></i> <liferay-ui:message key="HOLIDAYPOLICY_DELETE" />
         </button>

	</actionHTML>
</alepo-datatable:datatable>