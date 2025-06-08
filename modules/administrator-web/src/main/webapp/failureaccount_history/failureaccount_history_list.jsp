<%@include file="../init.jsp"%>

<%
Map<String, String> configurationMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
String operationsListString = configurationMap.get("HideOpearionEvents");
Set<String> operationsEventsSet = (operationsListString != null) ? new HashSet<>(Arrays.asList(operationsListString.split(","))) : Collections.emptySet();

Map<String, String> operationEventMap = new TreeMap<>();
List<OperationsEvent> operationEventList = OperationsEventLocalServiceUtil.getOperationsEvents(0, OperationsEventLocalServiceUtil.getOperationsEventsCount());

for (OperationsEvent operationEvent : operationEventList) 
{
    if (!operationEvent.getIsCommentable() && operationsEventsSet.contains(operationEvent.getCommandName())) 
	{
        operationEventMap.put(String.valueOf(operationEvent.getOperationsEventIndex()), operationEvent.getDisplayEventName() + " [" + operationEvent.getCommandName() + "]");
    }
}
%>

<script type="text/javascript">
function fnFormatOperationErrorHistoryDetails(aData)
{
	var sOut = '';
	sOut += '<table class="taglib-search-iterator" width="90%">';
	sOut += '<tr>';			
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + aData['OperationErrorMessage'] + '</td>';
	sOut += '</tr>';
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData['DisplayEventName'] + '</td>';
	sOut += '</tr>';	
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData['CommandName'] + '</td>';
	sOut += '</tr>';		
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + aData['Comments'] + '</td>';
	sOut += '</tr>';				
	sOut += '</table>';
	return sOut;
}

$(document).ready(function() 
{
	// event listener for opening and closing details
	$('#oTableOperationErrorHistory-table tbody').on('click', 'td.dt-control', function() 
	{
		var tr = $(this).closest('tr');
		var row = oTableOperationErrorHistory.row(tr);
		var icon = $(this).find('i');
		if (row.child.isShown()) 
		{
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} 
		else
		{
			// This row is not yet open - Open this row
			row.child(fnFormatOperationErrorHistoryDetails(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
});	
</script>

<alepo-datatable:datatable tableIdentifier="oTableOperationErrorHistory"	
	datatableColumns="
    	table.OperationsErrorHistory.UserId,
    	table.OperationsErrorHistory.OperationErrorCode,
    	table.OperationsErrorHistory.OperationErrorMessage,
    	table.OperationsEvent.DisplayEventName,
    	table.OperationsEvent.CommandName,
    	table.OperationsErrorHistory.Source,
    	table.OperationsErrorHistory.OperatorId,
    	table.OperationsErrorHistory.Comments,
    	table.OperationsErrorHistory.EventLogIndex,
    	[d]table.OperationsErrorHistory.EventDate,
    	table.OperationsErrorHistory.TransactionId,
    	table.OperationsErrorHistory.InstanceId,
    	null"
	searchColumns="
	    table.OperationsErrorHistory.UserId,
	    table.OperationsErrorHistory.OperatorId,
	    [d]table.OperationsErrorHistory.EventDate,
	    table.OperationsErrorHistory.OperationErrorMessage,
	    table.OperationsErrorHistory.OperationsEventIndex"
	queryId="failure_operations_hisotry.list" 	
	languageKeyPrefix="OPERATIONSERRORHISTORYLIST"
	entityClass="<%=OperationsHistory.class.getName()%>"
	hiddenColumnsIndex="4,7,8,10"
	sortedColumnIndex="0,1,4,5,6,9" 
	aaSorting="[[ 9, 'desc' ]]"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	addVisible="false"
	deleteVisible="false"
	showUpdateLink="false"
	addUpdateWithPopup="false"
	sPaginationType="numbers"
	usePostMethod="true"
	bAutoWidth="false">
	
	<searchColumnCriterias columnName="table.OperationsErrorHistory.OperationsEventIndex">      
	</searchColumnCriterias>
	<searchColumnValues columnName="table.OperationsErrorHistory.OperationsEventIndex">
        <%=SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="3">
		return row['DisplayEventName'] + " [" + row['CommandName'] + "]";
	</fnrender>
	<fnrender columnIndex="7">
		return '<div style="max-width:100px; word-wrap: break-word;">' + row['Comments'] + '</div>';
	</fnrender>
</alepo-datatable:datatable>