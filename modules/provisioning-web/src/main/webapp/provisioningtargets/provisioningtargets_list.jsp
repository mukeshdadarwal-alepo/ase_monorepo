<jsp:directive.include file="../init.jsp"/>

<jsp:directive.page import="com.alepo.product.ase.model.ProvisioningTargets"/>
<alepo-core:help name="provisioningTargets-guide"/>
<%
	String strutsPath = "/ase/provisioningtargets_action";
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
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
	entityClass="<%=ProvisioningTargets.class.getName()%>" 		
	addVisible="false" 
	aaSorting="[[ 3, 'asc' ]]"
	hidddenColumnsIndex="0,7">
	<fnrender columnIndex="5">
		if(oObj.aData[5] == '1') {
			return 'Asynchronous';
		} else {
			return 'Synchronous';
		}
	</fnrender>
	<fnrender columnIndex="6">
		if(oObj.aData[6] == '1') {
			return 'Active';
		} else {
			return 'Deactive';
		}
	</fnrender>
	<actionHTML> 
		<alepo-core:button id="add-button" class="add-button"  languageKey="ADD_PROVISIONINGTARGET" dependson="add"/>
	</actionHTML>
	<fnrender columnIndex="1"> 
		return '<a href="<%=addURL.toString()%>&recId='+oObj.aData[0]+'">'+oObj.aData[1]+'</a>';
	</fnrender>
</alepo-datatable:datatable>