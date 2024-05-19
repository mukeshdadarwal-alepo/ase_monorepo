<jsp:directive.include file="../init.jsp"/>
<%
	PortletURL addURL = renderURL;
	addURL.setParameter("mvcPath", "/provisioningtargets/provisioningtargets_form.jsp");
	addURL.setParameter("CMD", "form");
%>
<script type="text/javascript">
	$().ready(function()
	{
	   $(".add-button").click(function()
	   {
	        var URL = "<%=addURL%>";
			window.location = URL; 
	   });
	});
</script>
<alepo-datatable:datatable tableIdentifier="oTableProvisioningTargets"	
	datatableColumns="
		checkbox,
		table.p.provisioningTargetIndex,
		table.p.provisioningTargetName,
		table.p.description,
		table.p.executionOrder,
		table.p.webServiceEndPoint,
		table.p.async,
		table.p.active,
		table.p.dateFormat"
		
	queryId="PROVISIONINGTARGET.LIST"
	deleteCMD="deleteProvisioningTarget"
	languageKeyPrefix="PROVISIONINGTARGET"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=ProvisioningTargets.class.getName()%>" 		
	addVisible="true" 
	aaSorting="[[ 3, 'asc' ]]"
	hidddenColumnsIndex="1,8"
	deleteKeyColumnIndex="1"
	addMvcPath="/provisioningtargets/provisioningtargets_form.jsp"
	addUpdateWithPopup="false">
	<fnrender columnIndex="2"> 
		return '<a href="<%=addURL.toString()%>&recId='+row['provisioningTargetIndex']+'"><i class="fa-solid fa-pen pr-1"></i>'+row['provisioningTargetName']+'</a>';
	</fnrender>
	<fnrender columnIndex="6">
		if(data == '1') {
			return 'Asynchronous';
		} else {
			return 'Synchronous';
		}
	</fnrender>
	<fnrender columnIndex="7">
		if(data == '1') {
			return 'Active';
		} else {
			return 'Inactive';
		}
	</fnrender>
</alepo-datatable:datatable>