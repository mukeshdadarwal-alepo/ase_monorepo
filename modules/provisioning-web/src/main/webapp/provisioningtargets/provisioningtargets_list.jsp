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
		table.p.provisioningTargetIndex,
		table.p.provisioningTargetName,
		table.p.description,
		table.p.executionOrder,
		table.p.webServiceEndPoint,
		table.p.async,
		table.p.active,
		table.p.dateFormat,
		checkbox"
	queryId="PROVISIONINGTARGET.LIST"
	deleteCMD="deleteProvisioningTarget"
	languageKeyPrefix="PROVISIONINGTARGET"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=ProvisioningTargets.class.getName()%>" 		
	addVisible="true" 
	aaSorting="[[ 3, 'asc' ]]"
	hidddenColumnsIndex="0,7"
	addMvcPath="/provisioningtargets/provisioningtargets_form.jsp">
	<fnrender columnIndex="1"> 
		return '<a href="<%=addURL.toString()%>&recId='+row['provisioningTargetIndex']+'">'+row['provisioningTargetName']+'</a>';
	</fnrender>
	<fnrender columnIndex="5">
		if(data == '1') {
			return 'Asynchronous';
		} else {
			return 'Synchronous';
		}
	</fnrender>
	<fnrender columnIndex="6">
		if(data == '1') {
			return 'Active';
		} else {
			return 'Inactive';
		}
	</fnrender>
</alepo-datatable:datatable>