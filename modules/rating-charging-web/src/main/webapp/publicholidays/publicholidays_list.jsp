<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />

<%
	String strutsPath = "/ase/publicholidays_view";
	String mode = request.getParameter("CMD");
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "publicHolidaysForm");
	addURL.setParameter("ENTITY",PublicHolidays.class.getName());
	addURL.setParameter("recordId", "recId_value");
	addURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD","edit");
	editURL.setParameter("ENTITY",PublicHolidays.class.getName());
	editURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deletePublicHolidaysURL = actionURL;
	deletePublicHolidaysURL.setParameter("struts_action", strutsPath);
	deletePublicHolidaysURL.setParameter("CMD", "deletePublicHolidays");
	deletePublicHolidaysURL.setParameter("ENTITY",PublicHolidays.class.getName());
%>

<script type="text/javascript">
	function returnRenderURL(recId, holidayTitle)
	{
		var holidayPolicyIndex = document.getElementById('holidayPolicyIndexId').value
		var URL = '<%=editURL%>' ;
		URL = URL +'&recId=' +recId ;
		URL = URL +'&recordId=' +holidayPolicyIndex;
		var return_url = 'onclick="modalPopup(\'Details\',\'' + URL + '\' )"';
		return "<a href='javascript:;;' "+return_url +">"+ holidayTitle+ "</a>";
	}
	
	function getHolidayPolicyIndex()
	{	
		var holidayPolicyIndex = $("#holidayPolicyIndexId").val() == "" ? "-1" : $("#holidayPolicyIndexId").val();
		return holidayPolicyIndex;
	}

	function addPublicHolidays()
	{	
		var holidayPolicyIndex = document.getElementById('holidayPolicyIndexId').value
		var url = "<%= addURL%>";
		url = url.replace("recId_value",holidayPolicyIndex);
		popup('<liferay-ui:message key="PUBLIC_HOLIDAYS_INFORMATION"/>',url,350,200);
	}
	
	
</script>
<alepo-datatable:datatable tableIdentifier="oTablePublicHolidays"	
	datatableColumns="
		table.publicHolidays.publicHolidayIndex,
		table.publicHolidays.holidayTitle,
		[d]table.publicHolidays.holidayDate,
		table.publicHolidays.holidayPolicyIndex,
		checkbox"
	queryId="PUBLICHOLIDAYS.LIST" 	
	languageKeyPrefix="PUBLICHOLIDAYS"
	entityClass="<%=PublicHolidays.class.getName()%>"
	deleteCMD="deletePublicHolidays"
	hidddenColumnsIndex="0,3"
	addVisible="false" 
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false" >	
	
	<fnrender columnIndex="1"> 
		return returnRenderURL(oObj.aData[0],oObj.aData[1]);
	</fnrender>
	<fnrender columnIndex="4"> 
		return "<input type='checkbox' name='deleteItem1'" +  " value='"+ oObj.aData[0] + "'" + " onClick=\"checkAllRev('deleteItem1');\" />"
	</fnrender>
	
	<fnServerDataAdditionalJS>
		{ 'name': 'appFilter',      'value': 'table.publicHolidays.holidayPolicyIndex:'+getHolidayPolicyIndex()},	
	</fnServerDataAdditionalJS>	
	
	<actionHTML>
		<%if(mode.equals("form")){%>
			<alepo-core:button id="add-button" class="add-button" languageKey="PUBLICHOLIDAY_ADD" onClick="addPublicHolidays();" disabled="disabled" dependson="add-publicholidays-button"/>
		<%}else{ %>
			<alepo-core:button id="add-button" class="add-button" languageKey="PUBLICHOLIDAY_ADD" onClick="addPublicHolidays();" dependson="add-publicholidays-button"/>
		<%}%>
		<input class="delete-button" type="Button" value="<liferay-ui:message key="PUBLICHOLIDAY_DELETE"/>"
		onClick="javascript:confirmDelRecords('delmultiple', '<%=deletePublicHolidaysURL.toString()%>', oTablePublicHolidays,'','','json','deleteItem1','');"
		style="display: none;" />
	</actionHTML>
</alepo-datatable:datatable>