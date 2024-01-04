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
		if(row[4] && row[4]!=''){
			return row[3] +" ("+row[4]+")";
		}else{
		    return row[3]	
		}
	</fnrender>
      <fnrender columnIndex="5"> 
		if(row[6] && row[6]!=''){
			return row[5]+" ("+row[6]+")";
		 }else{
			return row[5]
		 }
	</fnrender>
	<fnrender columnIndex="7"> 
		return renderStatus(row[11],row[12],row[7]);
	</fnrender>
	<fnrender columnIndex="8"> 
		return renderStatus(row[11],row[12],row[8]);
	</fnrender>
	<fnrender columnIndex="9"> 
		if(row[10] && row[10]!=''){
			return row[9]+" ("+row[10]+")";
		}else{
			return row[9]
		 }
	</fnrender>
</alepo-datatable:datatable>