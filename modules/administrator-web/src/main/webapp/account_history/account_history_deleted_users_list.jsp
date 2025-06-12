<%@ include file="../init.jsp"%>

<%
boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
String recId = GetterUtil.getString(request.getParameter("recId"));

String pushVariables = "appFilter=table.DeletedOperationsHistory.UserIndex:" + recId;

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

PortletURL summaryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
summaryURL.setParameter("mvcPath",  "/account_history/account_history_summary.jsp"); 
summaryURL.setParameter("CMD", "summary"); 
summaryURL.setWindowState(LiferayWindowState.POP_UP);
summaryURL.setParameter("recId", "recId_value");
%>

<script type="text/javascript">
function returnRenderURL(dataId,textValue)
{
	var renderURL = '<%=summaryURL.toString()%>';
	renderURL.replace("recId_value", dataId);
	var popup_url=renderURL.replace("recId_value", dataId);
	var return_url = 'onclick="modalPopup(\'View Text\',\'' + popup_url + '\' ,500, 600)"';
	if(textValue.length>100)
	{
		var firstPart = textValue.substring(0, 100);
		return '<div style="max-width:300px; word-wrap: break-word;" title="' + textValue + '"><a href="javascript:;;"' + return_url + '>' + firstPart + '</a></div>';
	}
	else
	{
		return '<div style="max-width:300px; word-wrap: break-word;">' + textValue + '</div>';	
	}
}

function fnFormatOperationHistoryForDeletedUsers(aData )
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
	$('#oTablehistoryDeletedLog-table tbody').on('click', 'td.dt-control', function() 
	{
		var tr = $(this).closest('tr');
		var row = oTablehistoryDeletedLog.row(tr);
		var icon = $(this).find('i');
		if (row.child.isShown()) 
		{
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else 
		{
			// This row is not yet open - Open this row
			row.child(fnFormatOperationHistoryForDeletedUsers(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
     <%if(isFromCust360 ){%>
     $("[for='table.UsersHistory.UserId']").parent().css("display", "none");
     <%}else{%>
     $("[for='table.UsersHistory.UserId']").parent().css("display", "");
     <%}%>

});
</script>

<alepo-datatable:datatable tableIdentifier="oTablehistoryDeletedLog"	
	datatableColumns="
		table.UsersHistory.UserId,
		[d]table.DeletedOperationsHistory.EventDate,
		table.DeletedOperationsHistory.UpdateSummary,
		table.DeletedOperationsEvent.DisplayEventName,
		table.DeletedOperationsEvent.CommandName,
		table.DeletedOperationsHistory.Source,
		table.DeletedOperationsHistory.OperatorId,
		table.DeletedOperationsHistory.Comments,
		table.DeletedOperationsHistory.EventLogIndex,
		[ip]table.DeletedOperationsHistory.SourceIp,
		table.DeletedOperationsHistory.TransactionId,
		table.DeletedOperationsHistory.InstanceId,
		null"
	searchColumns="
		table.DeletedOperationsHistory.Source,
		table.DeletedOperationsHistory.OperatorId,
		table.DeletedOperationsHistory.OperationsEventIndex,
		table.UsersHistory.UserId,
		[d]table.DeletedOperationsHistory.EventDate"
	queryId="accounthistory_deleted.list" 	
	languageKeyPrefix="DELETED_ACCOUNT_HISTORY"
	hiddenColumnsIndex="2,4,7,8,10,11"
	entityClass="<%=OperationsHistory.class.getName()%>"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	usePostMethod="true"
	sortedColumnIndex="0,1"
	aaSorting="[[ 1, 'desc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false"
	pushVariables="<%=pushVariables%>"
	dateRangeRestriction="table.DeletedOperationsHistory.EventDate:10">
		
	<searchColumnCriterias columnName="table.DeletedOperationsHistory.OperationsEventIndex">      
	</searchColumnCriterias>
	<searchColumnValues columnName="table.DeletedOperationsHistory.OperationsEventIndex">
        <%=SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true)%>
	</searchColumnValues>

	<fnrender columnIndex="2">
		return returnRenderURL(row['EventLogIndex'],row['UpdateSummary']) ;
	</fnrender>
	<fnrender columnIndex="3">
		return row['DisplayEventName'] + " [" + row['CommandName'] + "]";
	</fnrender>
	<fnrender columnIndex="7">
		return '<div style="max-width:100px; word-wrap: break-word;">' + row['Comments'] +'</div>';
	</fnrender>
</alepo-datatable:datatable>