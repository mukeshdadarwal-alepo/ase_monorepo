<%@ include file="../init.jsp"%>

<%
Map<String, String> configurationMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
String operationsListString = configurationMap.get("HideOperationEvents");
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
function fnFormatOperationHistoryDeletedUserDetails(aData)
{
	var sOut = '';
	sOut += '<table class="taglib-search-iterator" width="100%">';
	sOut += '<tr>';			
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData['DisplayEventName'] + '</td>';
	sOut += '</tr>';	
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData['CommandName'] + '</td>';
	sOut += '</tr>';		
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + aData['Comments'] + '</td>';
	sOut += '</tr>';
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + aData['UpdateSummary']; + '</td>';
	sOut += '</tr>';
	sOut += '</table>';
	return sOut;
}

$(document).ready(function() 
{
	// event listener for opening and closing details
	$('#oTableCustomerCareAuditTrail-table tbody').on('click', 'td.dt-control', function() 
	{
		var tr = $(this).closest('tr');
		var row = oTableCustomerCareAuditTrail.row(tr);
		if (row.child.isShown()) 
		{
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else 
		{
			// This row is not yet open - Open this row
			row.child(fnFormatOperationHistoryDeletedUserDetails(row.data())).show();
			tr.addClass('shown');
		}
	});
});
</script>

<alepo-datatable:datatable tableIdentifier="oTableCustomerCareAuditTrail"	
	datatableColumns="
    	table.UsersHistory.UserId,
    	[d]table.OperationsHistory.EventDate,
    	table.OperationsHistory.UpdateSummary,
    	table.OperationsEvent.DisplayEventName,
    	table.OperationsEvent.CommandName,
    	table.OperationsHistory.Source,
    	table.OperationsHistory.OperatorId,
    	table.OperationsHistory.Comments,
    	table.OperationsHistory.EventLogIndex,
    	[ip]table.OperationsHistory.SourceIp,
    	table.OperationsHistory.TransactionId,
    	table.OperationsHistory.InstanceId,
    	null"
	searchColumns="
	    table.OperationsHistory.OperatorId,
		table.OperationsHistory.OperationsEventIndex,
	    table.UsersHistory.UserId,
	    [d]table.OperationsHistory.EventDate"
	queryId="accounthistory_deleted.list" 	
	languageKeyPrefix="DELETEDUSERCUSTOMERCAREAUDITTRAIL"
	hidddenColumnsIndex="2,4,7,8,10,11"
	entityClass="<%=OperationsHistory.class.getName()%>"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	usePostMethod="true"
	sortedColumnIndex="0,1"
	aaSorting="[[ 1, 'desc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false"
	dateRangeRestriction="table.OperationsHistory.EventDate:10">
	
	<searchColumnCriterias columnName="table.OperationsHistory.OperationsEventIndex">      
	</searchColumnCriterias>
	<searchColumnValues columnName="table.OperationsHistory.OperationsEventIndex">
        <%=SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="2">
		return '<div style="max-width:100%; word-wrap: break-word;">' + row['UpdateSummary'] +'</div>';
	</fnrender>
	<fnrender columnIndex="3">
		return row['DisplayEventName'] + " [" + row['CommandName'] + "]";
	</fnrender>
	<fnrender columnIndex="7">
		return '<div style="max-width:100%; word-wrap: break-word;">' + row['Comments'] +'</div>';
	</fnrender>
</alepo-datatable:datatable>