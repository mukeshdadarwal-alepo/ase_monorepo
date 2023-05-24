<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp"%>
<%
boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
Map<String, String> dataTablesMap = ConfUtil.getInstance().getKeyValues("[DataTables]", "rbs.conf");
String additionalColumns = dataTablesMap.get("accounthistory");
String recId = GetterUtil.getString(request.getParameter("recId"));
String queryId = StringPool.BLANK;
String datatableColumns=StringPool.BLANK;
String searchColumns=StringPool.BLANK;
String sortedColumnIndex=StringPool.BLANK;
if(!isFromCust360){
	queryId = "accounthistory_active.list";
	datatableColumns = "[d]table.operationshistory.eventdate,table.operationshistory.UPDATESUMMARY,table.OPERATIONSEVENT.displayeventname,table.OPERATIONSEVENT.commandname,table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.operationshistory.COMMENTS,table.operationshistory.EVENTLOGINDEX,table.operationshistory.userIndex,[ip]table.operationshistory.sourceIp,table.operationshistory.transactionId,table.operationshistory.instanceId,table.users.userId";
	if(additionalColumns.length()>0){
		datatableColumns += ","+additionalColumns;
	}
	datatableColumns += ",null";
	searchColumns = "table.OPERATIONSHISTORY.SOURCE,table.OPERATIONSHISTORY.OPERATORID,table.USERS.userid,table.OPERATIONSHISTORY.operationsEventIndex,[d]table.OPERATIONSHISTORY.eventdate";
	if(additionalColumns.length()>0){
	    searchColumns += ","+additionalColumns;
	}
	sortedColumnIndex = "0,12";
}
else
{
    queryId = "accounthistory_user.list";
    datatableColumns = "[d]table.operationshistory.eventdate,table.operationshistory.UPDATESUMMARY,table.OPERATIONSEVENT.displayeventname,table.OPERATIONSEVENT.commandname,table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.operationshistory.COMMENTS,table.operationshistory.EVENTLOGINDEX,table.operationshistory.userIndex,[ip]table.operationshistory.sourceIp,table.operationshistory.transactionId,table.operationshistory.instanceId,null";
	searchColumns = "table.OPERATIONSHISTORY.SOURCE,table.OPERATIONSHISTORY.OPERATORID,table.OPERATIONSHISTORY.operationsEventIndex,[d]table.OPERATIONSHISTORY.eventdate";
	sortedColumnIndex = "0";
}

PortletURL summaryURL = renderResponse.createRenderURL(); 
summaryURL.setParameter("mvcPath",  "/account_history/account_history_summary.jsp"); 
summaryURL.setParameter("CMD", "summary"); 
summaryURL.setWindowState(LiferayWindowState.POP_UP);
summaryURL.setParameter("recId", "recId_value");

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
	var renderURL = '<%=summaryURL.toString()%>';
	renderURL.replace("recId_value", dataId);
	var popup_url=renderURL.replace("recId_value", dataId);
	var return_url = 'onclick="modalPopup(\'View Text\',\'' + popup_url + '\' ,500, 600)"';
	//return "<div style='max-width:100px; word-wrap: break-word;'><a href='javascript:;;' "+return_url +">"+ textValue + "</a></div>";

	if(textValue.length>100){
		var firstPart = textValue.substring(0, 10);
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
	$('#oTablehistoryLog-table tbody').on('click', 'td.dt-control', function() {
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

function userFilter(formId, data){
	<%if(isFromCust360) { %>
		data['appFilter']= "table.operationshistory.userIndex:<%=recId%>";
	<% } %>
}

</script>
<alepo-datatable:datatable tableIdentifier="oTablehistoryLog"	
	datatableColumns="<%=datatableColumns %>"
	searchColumns="<%=searchColumns %>"
	queryId="<%=queryId %>" 	
	languageKeyPrefix="ACCOUNT_HISTORY"
	hidddenColumnsIndex="2,4,7,8,9,10,11"
	entityClass="<%=OperationsHistory.class.getName() %>"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	usePostMethod="true"
	sortedColumnIndex="<%=sortedColumnIndex %>"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false"
	dateRangeRestriction="table.OPERATIONSHISTORY.eventdate:10"
	beforecallbackfunction="userFilter">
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