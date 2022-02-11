<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<% 
	Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
	String opearionsList = configMap.get("HideOpearionEvents");
	List<String> listOperationsEvent = new ArrayList<String>();
	if(opearionsList != null)
	{
		listOperationsEvent = Arrays.asList(opearionsList.split(","));
	}
	
	List<OperationsEvent> operationEventList = OperationsEventLocalServiceUtil.getOperationsEvents(0, OperationsEventLocalServiceUtil.getOperationsEventsCount());
	Map<String, String> operationEventMap = new TreeMap<String, String>();
	for(OperationsEvent operationEvent:operationEventList)
	{
		if(!(operationEvent.getIsCommentable()) && !(listOperationsEvent.contains(operationEvent.getCommandName())))
		{
		    String key = String.valueOf(operationEvent.getOperationsEventIndex());
		    String value = operationEvent.getDisplayEventName()+" ["+operationEvent.getCommandName()+"]";
			operationEventMap.put(key, value);
		}
	}
%>



<alepo-datatable:datatable tableIdentifier="oTablehistoryLog"	
	datatableColumns="
		details,
		table.operationserrorhistory.userId,		
		table.operationserrorhistory.operationerrorcode,
		table.operationserrorhistory.operationerrormessage,
		table.OPERATIONSEVENT.displayeventname,
		table.OPERATIONSEVENT.commandname,
		table.operationserrorhistory.SOURCE,
		table.operationserrorhistory.OPERATORID,
		table.operationserrorhistory.COMMENTS,
		table.operationserrorhistory.EVENTLOGINDEX,
		[d]table.operationserrorhistory.eventdate,
		table.operationserrorhistory.transactionID,
		table.operationserrorhistory.instanceID"
	searchColumns="
		[d]table.operationserrorhistory.eventdate,
		table.operationserrorhistory.userid,
		table.operationserrorhistory.OPERATORID,
		table.operationserrorhistory.operationerrormessage,
		table.operationserrorhistory.operationsEventIndex"
	queryId="failure_operations_hisotry.list" 	
	languageKeyPrefix="OPERATIONSERRORHISTORY"
	entityClass="<%=OperationsErrorHistory.class.getName()%>"
	hidddenColumnsIndex="8,9,11" 
	aaSorting="[[ 9, \"desc\" ]]"
	addVisible="false" 
	defaultDate="0" 
    dataColumnToAddDefaultDateSerach="table.operationserrorhistory.eventdate">
	<fnrender columnIndex="0">
		return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="operationHistoryActiveDetails(this)">';
	</fnrender>
	<fnrender columnIndex="4">
		return '<div style="max-width:100px; word-wrap: break-word;">' + row['displayeventname'].replace(".0","") + '</div>';
	</fnrender>
	<fnrender columnIndex="5">
		return row['commandname']+' ['+row['SOURCE']+']';
	</fnrender>
	<fnrender columnIndex="9">
		return '<div style="max-width:100px; word-wrap: break-word;">' + row['EVENTLOGINDEX'].replace(".0","") + '</div>';
	</fnrender>
	<searchColumnValues columnName="table.operationserrorhistory.operationsEventIndex">
        <%= SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true) %>
	</searchColumnValues>
</alepo-datatable:datatable>
<script type="text/javascript">
	var oTablehistoryLog;
	
	function fnFormatOperationHistoryActiveDetails (aData )
	{
		var sOut = '';
		sOut += '<table class="taglib-search-iterator" width="90%">';
		sOut += '<tr>';			
		sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + $(aData['displayeventname']).html(); + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';
		sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData['commandname'] + '</td>';
		sOut += '</tr>';	
		sOut += '<tr>';
		sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData['SOURCE'] + '</td>';
		sOut += '</tr>';		
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + $(aData['EVENTLOGINDEX']).html(); + '</td>';
		sOut += '</tr>';				
		sOut += '</table>';
		return sOut;
	}
		
	function operationHistoryActiveDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTablehistoryLog.fnClose(nTr);
		}
		else
		{
		   /* Open this row */
		   id.src = "/wintersky-theme/images/ase/minus.png";
		   var aData = oTablehistoryLog.fnGetData( nTr );
		   oTablehistoryLog.fnOpen(nTr, fnFormatOperationHistoryActiveDetails(aData), 'details');
		}
	}
	
	$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableSystemConfiguration-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTablehistoryLog.row(tr);

			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
			} else {
				// Open this row
				row.child(fnFormatOperationHistoryActiveDetails(row.data())).show();
				tr.addClass('shown');
			}
		});
	});
</script>