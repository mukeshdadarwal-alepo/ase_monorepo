<%@ include file="../init.jsp" %>











<script type="text/javascript">

<%
	String inventoryRepositoryIndex=ParamUtil.getString(request, "inventoryRepositoryIndex");
	String pushVariables="appFilter=table.inventoryrepositoryhistory.INVENTORYREPOSITORYINDEX:" +inventoryRepositoryIndex;
	Map<String,String> states =  ConfUtil.getConfiguration("admin", "", "InventoryStatus");
	
%>

var statusMap =  new Object();
<%
	Iterator<Map.Entry<String, String>>itr1 = states.entrySet().iterator();
	while (itr1.hasNext())
	{
		Map.Entry<String, String> entry = itr1.next();
%>
	statusMap['<%=entry.getKey()%>'] = '<%=entry.getValue()%>';
<%}%>

function renderStatus(inveRepoQuranTime,releasedOn,status)
{		
	if(status==0 && inveRepoQuranTime > 0 && releasedOn){
		var releaseDate = new Date(releasedOn);
		releaseDate.setDate(releaseDate.getDate() + parseInt(inveRepoQuranTime));
		if (releaseDate > currentDate) {  
			return 'Held';
        } 
	}
	return statusMap[status];
}

</script>

         <alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
	datatableColumns="
	table.inventoryrepositoryhistory.inventoryRepositoryHistoryIndex,
	[d]table.inventoryrepositoryhistory.performedOn,
	table.inventoryrepositoryhistory.operation,
	table.inventoryrepositoryhistory.fromLocation,
	table.inventoryrepositoryhistory.fromLocationType,
	table.inventoryrepositoryhistory.toLocation,
    table.inventoryrepositoryhistory.toLocationType,
	table.inventoryrepositoryhistory.oldStatus,
	table.inventoryrepositoryhistory.newStatus,
	table.inventoryrepositoryhistory.PERFORMEDBY,
	table.inventoryrepositoryhistory.PERFORMEDBYType,
	table.inventoryrepositoryhistory.quarantineperiod,
	table.inventoryrepositoryhistory.ReleaseDate"
	searchColumns=""
	queryId="INVENTORYREPO_HISTORY.LIST"
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="INVENTORYREPO_HISTORY"
	entityClass="<%=InventoryRepositoryHistory.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	hidddenColumnsIndex="0,4,6,10,11,12" addVisible="false" >
	<fnrender columnIndex="3"> 
		if(row['fromLocationType'] && row['fromLocationType']!=''){
			return row['fromLocation'] +" ("+row['fromLocationType']+")";
		}else{
		    return row['fromLocation']	
		}
	</fnrender>
      <fnrender columnIndex="5"> 
		if(row['toLocationType'] && row['toLocationType']!=''){
			return row['toLocation']+" ("+row['toLocationType']+")";
		 }else{
			return row['toLocation']
		 }
	</fnrender>
	<fnrender columnIndex="7"> 
		return renderStatus(row['quarantineperiod'],row['ReleaseDate'],row['oldStatus']);
	</fnrender>
	<fnrender columnIndex="8"> 
		return renderStatus(row['quarantineperiod'],row['ReleaseDate'],row['newStatus']);
	</fnrender>
	<fnrender columnIndex="9"> 
		if(row['PERFORMEDBYType'] && row['PERFORMEDBYType']!=''){
			return row['PERFORMEDBY']+" ("+row['PERFORMEDBYType']+")";
		}else{
			return row['PERFORMEDBY']
		 }
	</fnrender>
</alepo-datatable:datatable>