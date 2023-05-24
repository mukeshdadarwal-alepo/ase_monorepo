<%@ include file="../init.jsp"%>
<%
boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
String recId = GetterUtil.getString(request.getParameter("recId"));

Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[Misc]", "rbs.conf");
String opearionsList = configMap.get("HideOpearionEvents");
List<String> listOperationsEvent = new ArrayList<String>();
if(opearionsList!=null){
	listOperationsEvent = Arrays.asList(opearionsList.split(","));
}
Map<String, String> operationEventMap = new TreeMap<String, String>();
List<OperationsEvent> operationEventList = OperationsEventLocalServiceUtil.getOperationsEvents(0, OperationsEventLocalServiceUtil.getOperationsEventsCount());
for(OperationsEvent operationEvent:operationEventList){
	if(!operationEvent.getIsCommentable() && listOperationsEvent.contains(operationEvent.getCommandName())){
		operationEventMap.put(String.valueOf(operationEvent.getOperationsEventIndex()) , operationEvent.getDisplayEventName()+" ["+operationEvent.getCommandName()+"]");
	}
}
%>
 <script type="text/javascript">
function returnRenderURL(dataId,textValue)
{
	if(textValue.length>100){
		var firstPart = textValue.substring(0, 100);
		return '<div style="max-width:300px; word-wrap: break-word;" title="'+textValue+'"><a href="javascript:;;"'+return_url+'>' + firstPart + '</a></div>';
	}else{
		return '<div style="max-width:300px; word-wrap: break-word;">' + textValue + '</div>';	
	}
}

function fnFormatOperationHistoryActiveDetails(aData )
{
	var sOut = '';
	sOut += '<table class="taglib-search-iterator" width="100%">';
	sOut += '<tr>';			
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + aData['displayeventname']; + '</td>';
	sOut += '</tr>';
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData['commandname'] + '</td>';
	sOut += '</tr>';	
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData['SOURCE'] + '</td>';
	sOut += '</tr>';		
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + aData['COMMENTS'] + '</td>';
	sOut += '</tr>';
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="UPDATESUMMARY" /></label></td><td >' + aData['UPDATESUMMARY'] + '</td>';
	sOut += '</tr>';
	sOut += '</table>';
	return sOut;
}

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTablehistoryDeletedLog-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTablehistoryDeletedLog.row(tr);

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
<alepo-datatable:datatable tableIdentifier="oTablehistoryDeletedLog"	
	datatableColumns="[d]table.operationshistory.eventdate,
	table.operationshistory.UPDATESUMMARY,
	table.OPERATIONSEVENT.displayeventname,
	table.OPERATIONSEVENT.commandname,
	table.operationshistory.SOURCE,
	table.operationshistory.OPERATORID,
	table.operationshistory.COMMENTS,
	table.operationshistory.EVENTLOGINDEX,
	table.USERDETAILS.lastname,
	[ip]table.operationshistory.sourceIp,
	table.operationshistory.transactionId,
	table.operationshistory.instanceId,
	table.users.userId,
	null"
	searchColumns="table.OPERATIONSHISTORY.SOURCE,
	table.OPERATIONSHISTORY.OPERATORID,
	table.USERS.userid,
	table.OPERATIONSHISTORY.operationsEventIndex,
	[d]table.OPERATIONSHISTORY.eventdate"
	queryId="accounthistory_deleted.list" 	
	languageKeyPrefix="DELETED_ACCOUNT_HISTORY"
	hidddenColumnsIndex="1,3,6,7,8,9,10,11"
	entityClass="<%=OperationsHistory.class.getName() %>"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	usePostMethod="true"
	sortedColumnIndex="0,1"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false"
	dateRangeRestriction="table.OPERATIONSHISTORY.eventdate:10">
	<searchColumnValues columnName="table.OPERATIONSHISTORY.operationsEventIndex">
          <%=SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true)%>
	 </searchColumnValues>
	<fnrender columnIndex="1">
			return returnRenderURL(row['EVENTLOGINDEX'],row['UPDATESUMMARY']) ;
	</fnrender>
	<fnrender columnIndex="6">
			return '<div style="max-width:100px; word-wrap: break-word;">' + row['COMMENTS'] +'</div>';
	</fnrender>
</alepo-datatable:datatable>