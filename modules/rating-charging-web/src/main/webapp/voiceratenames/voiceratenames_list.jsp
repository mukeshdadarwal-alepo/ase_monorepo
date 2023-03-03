
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRateNames" />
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
	strutsPath="/ase/voiceratenames_action"
	deleteCMD="deleteVoiceRateName"
	entityClass="<%=ZoneRateNames.class.getName()%>"
	pushVariables="">
	<fnrender columnIndex="4"> 
       return showRoute(oObj.aData[4]);
	</fnrender>	
</alepo-datatable:datatable>