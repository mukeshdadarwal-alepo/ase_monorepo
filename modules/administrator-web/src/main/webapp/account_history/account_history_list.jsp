<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp"%>

<%
boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
Map<String, String> dataTablesMap = ConfUtil.getInstance().getKeyValues("[DataTables]", "rbs.conf");
String additionalColumns = dataTablesMap.get("accounthistory");
String recId = GetterUtil.getString(request.getParameter("recId"));
String queryId = StringPool.BLANK;
String datatableColumns = StringPool.BLANK;
String searchColumns = StringPool.BLANK;
String sortedColumnIndex = StringPool.BLANK;
String hiddenColumnIndex = StringPool.BLANK;
String aaSortingIndex = StringPool.BLANK;
String fnRender1Index = StringPool.BLANK;
String fnRender2Index = StringPool.BLANK;
String fnRender3Index = StringPool.BLANK;
if(!isFromCust360)
{
	queryId = "accounthistory_active.list";
	datatableColumns = "table.users.userId,[d]table.operationshistory.eventdate,table.operationshistory.UPDATESUMMARY,table.OPERATIONSEVENT.displayeventname,table.OPERATIONSEVENT.commandname,table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.operationshistory.COMMENTS,table.operationshistory.EVENTLOGINDEX,table.operationshistory.userIndex,[ip]table.operationshistory.sourceIp,table.operationshistory.transactionId,table.operationshistory.instanceId";
	if(additionalColumns != null && additionalColumns.length()>0)
	{
		datatableColumns += "," + additionalColumns;
	}
	datatableColumns += ",null";
	searchColumns = "table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.OPERATIONSHISTORY.operationsEventIndex,table.users.userId,[d]table.operationshistory.eventdate";
	if(additionalColumns != null && additionalColumns.length()>0)
	{
	    searchColumns += "," + additionalColumns;
	}
	hiddenColumnIndex="2,4,7,8,9,11,12";
	sortedColumnIndex = "0,1";
	aaSortingIndex = "[[ 1, 'desc' ]]";
	fnRender1Index="2";
	fnRender2Index="7";
	fnRender3Index="3";
}
else
{
    queryId = "accounthistory_user.list";
    datatableColumns = "[d]table.operationshistory.eventdate,table.operationshistory.UPDATESUMMARY,table.OPERATIONSEVENT.displayeventname,table.OPERATIONSEVENT.commandname,table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.operationshistory.COMMENTS,table.operationshistory.EVENTLOGINDEX,table.operationshistory.userIndex,[ip]table.operationshistory.sourceIp,table.operationshistory.transactionId,table.operationshistory.instanceId,null";
	searchColumns = "table.operationshistory.SOURCE,table.operationshistory.OPERATORID,table.OPERATIONSHISTORY.operationsEventIndex,[d]table.operationshistory.eventdate";
	hiddenColumnIndex="1,3,6,7,8,10,11";
	sortedColumnIndex = "0";
	aaSortingIndex = "[[ 0, 'desc' ]]";
	fnRender1Index="1";
	fnRender2Index="6";
	fnRender3Index="2";
}

PortletURL summaryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
summaryURL.setParameter("mvcPath",  "/account_history/account_history_summary.jsp"); 
summaryURL.setParameter("CMD", "summary"); 
summaryURL.setWindowState(LiferayWindowState.POP_UP);
summaryURL.setParameter("recId", "recId_value");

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
function returnRenderURL(dataId,textValue)
{
	var renderURL = '<%=summaryURL.toString()%>';
	renderURL.replace("recId_value", dataId);
	var popup_url=renderURL.replace("recId_value", dataId);
	var return_url = 'onclick="modalPopup(\'View Text\',\'' + popup_url + '\' ,500, 380)"';
	//return "<div style='max-width:100px; word-wrap: break-word;'><a href='javascript:;;' "+return_url +">"+ textValue + "</a></div>";

	if(textValue.length>100)
	{
		var firstPart = textValue.substring(0, 10);
		return '<div style="max-width:300px; word-wrap: break-word;" title="' + textValue + '"><a href="javascript:;;"' + return_url + '>' + firstPart + '</a></div>';
	}
	else
	{
		return '<div style="max-width:300px; word-wrap: break-word;">' + textValue + '</div>';	
	}
}

function fnFormatOperationHistoryActiveDetails(aData )
{
	var sOut = '';
	sOut += '<table class="taglib-search-iterator" width="100%">';
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData['displayeventname'] + '</td>';
	sOut += '</tr>';	
	sOut += '<tr>';
	sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData['commandname'] + '</td>';
	sOut += '</tr>';		
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + aData['COMMENTS'] + '</td>';
	sOut += '</tr>';
	sOut += '<tr>';
	sOut += '<td width="5%"><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + aData['UPDATESUMMARY'] + '</td>';
	sOut += '</tr>';
	sOut += '</table>';
	return sOut;
}

$(document).ready(function() 
{
	// event listener for opening and closing details`
	if(document.getElementsByName("table.operationshistory.userIndex")[0] != undefined){
		if(<%=isFromCust360%> == true)
		{
			document.getElementsByName("table.operationshistory.userIndex")[0].setAttribute('readonly', true);
		}
		else
		{
			document.getElementsByName("table.operationshistory.userIndex")[0].setAttribute('readonly', false);
		}
	}
	$('#oTablehistoryLog-table tbody').on('click', 'td.dt-control', function() 
	{
		var tr = $(this).closest('tr');
		var row = oTablehistoryLog.row(tr);
		if (row.child.isShown()) 
		{
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} 
		else 
		{
			// Open this row
			row.child(fnFormatOperationHistoryActiveDetails(row.data())).show();
			tr.addClass('shown');
		}
	});
});

function userFilter(formId, data)
{
	<%if(isFromCust360){%>
		data['appFilter']= "table.operationshistory.userIndex:<%=recId%>";
	<%}%>
}
</script>

<alepo-datatable:datatable tableIdentifier="oTablehistoryLog"	
	datatableColumns="<%=datatableColumns%>"
	searchColumns="<%=searchColumns%>"
	queryId="<%=queryId%>" 	
	languageKeyPrefix="ACCOUNT_HISTORY"
	hidddenColumnsIndex="<%=hiddenColumnIndex%>"
	entityClass="<%=OperationsHistory.class.getName()%>"
	addVisible="false"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	usePostMethod="true"
	sortedColumnIndex="<%=sortedColumnIndex%>"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false"
	dateRangeRestriction="table.OPERATIONSHISTORY.eventdate:10"
	beforecallbackfunction="userFilter"
	aaSorting="<%=aaSortingIndex%>">

	<searchColumnCriterias columnName="table.operationshistory.SOURCE">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>

	<searchColumnCriterias columnName="table.OPERATIONSHISTORY.operationsEventIndex">        
	</searchColumnCriterias>
	<searchColumnValues columnName="table.OPERATIONSHISTORY.operationsEventIndex">
        <%=SearchCriteriasHelper.getCriteriaByMap(operationEventMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="<%=fnRender1Index%>">
		return returnRenderURL(row['EVENTLOGINDEX'],row['UPDATESUMMARY']) ;
	</fnrender>
	<fnrender columnIndex="<%=fnRender2Index%>">
		return '<div style="max-width:100px; word-wrap: break-word;">' + row['COMMENTS'] + '</div>';
	</fnrender>
	<fnrender columnIndex="<%=fnRender3Index%>">
		return row['displayeventname'] + " [" + row['commandname'] + "]";
	</fnrender>
</alepo-datatable:datatable>