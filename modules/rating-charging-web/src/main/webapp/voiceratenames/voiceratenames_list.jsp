<%@ include	file="../init.jsp"%>

<script type="text/javascript">
function showRoute(route)
{
	if(route==0)
		return 'No';
	else
		return 'Yes';
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableZoneRateNames"
	datatableColumns="	
	table.zoneratenames.zoneRateID,
	table.zoneratenames.zoneRateName,
	table.zoneratenames.zoneRateDescription,
	table.zoneratenames.affiliateIndex,
	table.zoneratenames.isRoute,
	checkBox"
	queryId="ZONERATENAMES.LIST"
	addVisible="false"
	deleteVisible="true" 
	languageKeyPrefix="ZONERATENAMES"
	deleteCMD="deleteVoiceRateName"
	entityClass="<%=ZoneRateNames.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>">
	
	<fnrender columnIndex="4"> 
       return showRoute(row['isRoute']);
	</fnrender>	
</alepo-datatable:datatable>