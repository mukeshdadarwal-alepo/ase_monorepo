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
	checkBox,
	table.zoneratenames.zoneRateID,
	table.zoneratenames.zoneRateName,
	table.zoneratenames.zoneRateDescription,
	table.zoneratenames.affiliateIndex,
	table.zoneratenames.isRoute"
	queryId="ZONERATENAMES.LIST"
	addVisible="false"
	deleteVisible="true" 
	languageKeyPrefix="ZONERATENAMES"
	deleteCMD="deleteVoiceRateName"
	deleteKeyColumnIndex="1"
	entityClass="<%=ZoneRateNames.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>">
	
	<fnrender columnIndex="5"> 
       return showRoute(row['isRoute']);
	</fnrender>	
</alepo-datatable:datatable>