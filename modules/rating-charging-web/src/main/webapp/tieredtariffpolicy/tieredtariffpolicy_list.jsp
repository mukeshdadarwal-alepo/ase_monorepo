<%@include file="../init.jsp"%>

<%
	Map<String, String> serviceUnitTypeValue = ConfUtil.getInstance().getKeyValues("[serviceunittype]","admin.conf");

    actionURL.setParameter("CMD", "deleteTieredTariffPolicy");
    actionURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/tieredtariffpolicy/tieredtariffpolicy_form.jsp");
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recId_value");
    editURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    editURL.setWindowState(WindowState.NORMAL);
    
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/tieredtariffpolicy/tieredtariffpolicy_form.jsp");
    addURL.setParameter("CMD", "form");
    
    ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
			themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    resourceURL.setParameter("appFilter","table.tieredtariffpolicy.IsPCRF:0");
%>
<script type="text/javascript">
	var serviceUnitType = new Map();
	<%	for(Object key : serviceUnitTypeValue.keySet().toArray()) { %>
			serviceUnitType.set('<%=key%>','<%= serviceUnitTypeValue.get(key)%>');
	<% } %>
	
	function getEditUrl(pKey)
	{
		var url = "<%=editURL%>";
		url = url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}

	function navigateToAddPage()
	{
		location.href='<%=addURL.toString()%>';
	}

	function deleteTieredTariffPolicy()
	{
		javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableTieredTariffPolicy,'#alepo-tieredtariffpolicy-list','Deleting this records will Delete associated Tiered Tariff Periods!! Are you sure you want to delete records?','json');
	}
	
</script>

<alepo-datatable:datatable tableIdentifier="oTableTieredTariffPolicy"	
	datatableColumns="
		table.tieredtariffpolicy.tieredtariffpolicyIndex,
		table.tieredtariffpolicy.name,
		table.tieredtariffpolicy.description,
		table.tieredtariffpolicy.accumulation,
		table.tieredtariffpolicy.serviceidentifier,
		table.tieredtariffpolicy.ratinggroupidentifier,
		table.tieredtariffpolicy.usageaccumulator,
		table.tieredtariffpolicy.serviceUnitType,
		checkbox"
	searchColumns="table.tieredtariffpolicy.name, table.tieredtariffpolicy.accumulation"	
	queryId="TIEREDTARIFFPOLICY.LIST" 	
	languageKeyPrefix="TIEREDTARIFFPOLICY"
	entityClass="<%=TieredTariffPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=resourceURL.toString() %>"
	hidddenColumnsIndex="0,4,5,6,7"
	sortedColumnIndex="1,2"
	aaSorting="[[ 1, 'asc' ]]"
	addVisible="false"
	updateMvcPath="/tieredtariffpolicy/tieredtariffpolicy_form.jsp" 
	deleteVisible="false" 
	showUpdateLink="true" 
	addUpdateWithPopup="false">
	
	<fnrender columnIndex="2">
		return '<div style= "word-wrap: break-word; width: 200px">'+row['description']+'</div>'
	</fnrender>
	<fnrender columnIndex="3">
		return (row['accumulation']=="0") ? "Period Based" : (row['accumulation']=="1")? "Session Based" :"";
	</fnrender>
	<fnrender columnIndex="7">
		return serviceUnitType.get(row['serviceUnitType']);
	</fnrender>
	
	<actionHTML>
    	<alepo-core:button id="add-button"  onClick="navigateToAddPage();" class="add-button" languageKey="TIEREDTARIFFPOLICY_ADD" dependson="add-tieredtariffpolicy-button"/>
	    <alepo-core:button id="delete-button"  languageKey="TIEREDTARIFFPOLICY_DELETE" class="delete-button" onClick="deleteTieredTariffPolicy();" style="display: none;" />
    </actionHTML>
		
</alepo-datatable:datatable>