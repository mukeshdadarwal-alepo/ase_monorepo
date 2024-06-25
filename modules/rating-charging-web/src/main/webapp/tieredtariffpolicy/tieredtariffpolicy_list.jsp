<%@include file="../init.jsp"%>

<%
	Map<String, String> serviceUnitTypeValue = ConfUtil.getInstance().getKeyValues("[serviceunittype]","admin.conf");

    actionURL.setParameter("CMD", "deleteTieredTariffPolicy");
    actionURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/tieredtariffpolicy/tieredtariffpolicy_form.jsp");
    addURL.setParameter("CMD", "form");
    
%>
<script type="text/javascript">
	var serviceUnitTypeMap = new Map();
	<%	for(Object key : serviceUnitTypeValue.keySet().toArray()) { %>
		serviceUnitTypeMap.set('<%=key%>','<%= serviceUnitTypeValue.get(key)%>');
	<% } %>

	function navigateToAddPage()
	{
		location.href='<%=addURL.toString()%>';
	}

	function deleteTieredTariffPolicy()
	{
		javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableTieredTariffPolicy,'#alepo-tieredtariffpolicy-list','Deleting this records will Delete associated Tiered Tariff Periods!! Are you sure you want to delete records?','json');
	}
	
	function getAppFilterForTieredTariffPolicy(formId, data){
		data['appFilter']="table.tieredtariffpolicy.IsPCRF:"+ 0;
 	}
	
	function getServiceUnitType(serviceUnitTypeVal)
	{
	 	var value = serviceUnitTypeMap.get(serviceUnitTypeVal);
		return  value ?  value : "";
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableTieredTariffPolicy"	
	datatableColumns="
		checkbox,
		table.tieredtariffpolicy.tieredtariffpolicyIndex,
		table.tieredtariffpolicy.name,
		table.tieredtariffpolicy.description,
		table.tieredtariffpolicy.accumulation,
		table.tieredtariffpolicy.serviceidentifier,
		table.tieredtariffpolicy.ratinggroupidentifier,
		table.tieredtariffpolicy.usageaccumulator,
		table.tieredtariffpolicy.serviceUnitType"
	searchColumns="table.tieredtariffpolicy.name, table.tieredtariffpolicy.accumulation"	
	queryId="TIEREDTARIFFPOLICY.LIST" 	
	languageKeyPrefix="TIEREDTARIFFPOLICY"
	entityClass="<%=TieredTariffPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	beforecallbackfunction="getAppFilterForTieredTariffPolicy"
	hiddenColumnsIndex="1,5,6,7,8"
	sortedColumnIndex="2,3"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	aaSorting="[[ 2, 'asc' ]]"
	addVisible="false"
	updateMvcPath="/tieredtariffpolicy/tieredtariffpolicy_form.jsp" 
	deleteVisible="false" 
	showUpdateLink="true" 
	addUpdateWithPopup="false">
	
	<searchColumnCriterias columnName="table.tieredtariffpolicy.accumulation">
		eq=Is,ne=Is Not           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.tieredtariffpolicy.accumulation">
    	=All,1=Session Based,0=Period Based
	</searchColumnValues>
	
	<fnrender columnIndex="3">
		return '<div style= "word-wrap: break-word; width: 200px">'+row['description']+'</div>'
	</fnrender>
	<fnrender columnIndex="4">
		return (row['accumulation']=="0") ? "Period Based" : (row['accumulation']=="1")? "Session Based" :"";
	</fnrender>
	<fnrender columnIndex="8">
		return getServiceUnitType(row['serviceUnitType']);
	</fnrender>
	
	<actionHTML>
    	<button type="button" id="add-button" onclick="navigateToAddPage();" class="add-button float-right" dependson="add-tieredtariffpolicy-button"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="TIEREDTARIFFPOLICY_ADD"/></button>
	    <button type="button" id="oTableTieredTariffPolicy_delete-button" class="delete-button float-right" onclick="deleteTieredTariffPolicy();" style="display: none;"><i class="fa-regular fa-trash-can btn-icon"></i> <alepo-core:message key="TIEREDTARIFFPOLICY_DELETE"/>
		</button>
    </actionHTML>
		
</alepo-datatable:datatable>