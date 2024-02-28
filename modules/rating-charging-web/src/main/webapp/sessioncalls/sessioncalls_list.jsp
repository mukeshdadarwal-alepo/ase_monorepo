<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" %>
<%@ include file="../init.jsp"%>
<%@include file="banktypes.js.jsp" %>
<%
	Map<String, String> subscriptionTypes = ConfUtil.getInstance().getConfiguration("admin","", "SubscriptionTypes");
    Map<String, String> eventTypes = ConfUtil.getInstance().getConfiguration("admin","", "EventTypes");
	boolean isFromCust360 = GetterUtil.getBoolean(GetterUtil.getString(request.getParameter("isFromCust360")),false);
	String userId="",searchColumns="";
	if( request.getParameter("userId")!=null &&  !request.getParameter("userId").equals("")){
		userId = request.getParameter("userId");		
	}

	if(!isFromCust360){
		searchColumns = "table.a.subscriberId,table.a.SubscriptionIdentifier,table.a.SubscriptionType,table.a.EventType,[d]table.a.StartTime";
	}else{
		searchColumns = "table.a.SubscriptionIdentifier,table.a.SubscriptionType,table.a.EventType,[d]table.a.StartTime";
	}
    
    String sessionListDays="10";
    if(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "")!=null && !StringUtils.isEmpty(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", ""))){
        sessionListDays=ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "");
    }
%>
<script type="text/javascript">

$(document).ready(function() {

	if(document.getElementsByName("table.a.subscriberId")[0] != undefined){
		if(<%=isFromCust360%>)
		{
			document.getElementsByName("table.a.subscriberId")[0].setAttribute('readonly', true);
		}
		else
		{
			document.getElementsByName("table.a.subscriberId")[0].setAttribute('readonly', false);
		}
	}
	if(document.getElementsByName("table.users.userId")[0] != undefined){
		if(<%=isFromCust360%>)
		{
			document.getElementsByName("table.users.userId")[0].setAttribute('readonly', true);
		}
		else
		{
			document.getElementsByName("table.users.userId")[0].setAttribute('readonly', false);
		}
	}
	// Add event listener for opening and closing details
	$('#oTableAccountingSummaryLog-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableAccountingSummaryLog.row(tr);
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(fnFormatSessionDetails(row.data())).show();
			tr.addClass('shown');
		}
	});
	
});

	function fnFormatSessionDetails(row)
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID' /></label></td><td>" + row['userId'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_TYPE' /></label></td><td>" + row['SubscriptionType'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_IDENTIFIER' /></label></td><td>" + row['SubscriptionIdentifier'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_DESTINATIONPARTYADDRESS' /></label></td><td>" + row['DestinationPartyAddress'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_LOGIN_TIME' /></label></td><td>" + toDateTimeFormat(row['StartTime']) + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_DATE' /></label></td><td>" + toDateTimeFormat(row['EndTime']) + "</td>";	
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='sessionCalls_eventType' /></label></td><td>" + row['EventType'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLED_STATION_ID' /></label></td><td>" + row['CalledStationId'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_SESSION_TIME' /></label></td><td>" + row['SessionDuration'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='a_accttotaloctets' /></label></td><td>" + row['TotalUsage'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Total_Call_Duration' /></label></td><td>" + row['CallDuration'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='BANKDEDUCTED' /></label></td><td>" + row['BankDeducted'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CHARGE' /></label></td><td>" + row['UnitCharges'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='CHARGE_LABEL' /></label></td><td>" + row['ChargeLabel'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO1' /></label></td><td>" + row['CustomField1'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO2' /></label></td><td>" + row['CustomField2'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO3' /></label></td><td>" + row['CustomField3'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO4' /></label></td><td>" + row['CustomField4'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO5' /></label></td><td>" + row['CustomField5'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO6' /></label></td><td>" + row['CustomField6'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO7' /></label></td><td>" + row['CustomField7'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO8' /></label></td><td>" + row['CustomField8'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO9' /></label></td><td>" + row['CustomField9'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO10' /></label></td><td>" + row['CustomField10'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField1' /></label></td><td>" + row['CustomNumField1'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField2' /></label></td><td>" + row['CustomNumField2'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField3' /></label></td><td>" + row['CustomNumField3'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField4' /></label></td><td>" + row['CustomNumField4'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField5' /></label></td><td>" + row['CustomNumField5'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField6' /></label></td><td>" + row['CustomNumField6'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField7' /></label></td><td>" + row['CustomNumField7'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField8' /></label></td><td>" + row['CustomNumField8'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField9' /></label></td><td>" + row['CustomNumField9'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_NumField10' /></label></td><td>" + row['CustomNumField10'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_Date1' /></label></td><td>" + row['CustomDate1'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_Date2' /></label></td><td>" + row['CustomDate2'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_Date3' /></label></td><td>" + row['CustomDate3'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_Date4' /></label></td><td>" + row['CustomDate4'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom_Date5' /></label></td><td>" + row['CustomDate5'] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ALEPOEDRID' /></label></td><td>" + row['ALEPOEDRID'] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLER_ID' /></label></td><td>" + row['PARENTSESSIONID'] + "</td>";
		sOut += "</tr>";
    	sOut += "<tr>";	
		sOut += "</table>";
		return sOut;
	}

	function userFilter(formId, data){
		<%if(isFromCust360) { %>
			data['appFilter']= "table.a.subscriberId:<%=userId%>";
		<% } %>
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableAccountingSummaryLog"
	datatableColumns="
		table.users.userId,
		table.a.SubscriptionType,
		table.a.SubscriptionIdentifier,
		table.a.DestinationPartyAddress,
		[d]table.a.StartTime,
		[d]table.a.EndTime,
		table.a.EventType,
		table.a.CalledStationId,
		table.a.SessionDuration,
		table.a.TotalUsage,
		table.a.CallDuration,
		table.a.BankDeducted,
		table.a.UnitCharges,
		table.a.ChargeLabel,
		table.a.CustomField1,
		table.a.CustomField2,
		table.a.CustomField3,
		table.a.CustomField4,
		table.a.CustomField5,
		table.a.CustomField6,
		table.a.CustomField7,
		table.a.CustomField8,
		table.a.CustomField9,
		table.a.CustomField10,
		table.a.CustomNumField1,
		table.a.CustomNumField2,
		table.a.CustomNumField3,
		table.a.CustomNumField4,
		table.a.CustomNumField5,
		table.a.CustomNumField6,
		table.a.CustomNumField7,
		table.a.CustomNumField8,
		table.a.CustomNumField9,
		table.a.CustomNumField10,
		table.a.CustomDate1,
		table.a.CustomDate2,
		table.a.CustomDate3,
		table.a.CustomDate4,
		table.a.CustomDate5,
		table.a.ALEPOEDRID,
		table.a.PARENTSESSIONID,
		null"
	searchColumns="<%=searchColumns %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	queryId="EDR.DETAILSLIST"
	usePostMethod="true"	
	languageKeyPrefix="SESSIONCALLS"
	defaultDate="0"
	dateRangeRestriction="table.a.StartTime:<%=sessionListDays%>"
	addVisible="false"
	hidddenColumnsIndex="7,8,11,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40"
	sortedColumnIndex="4,5,8,10,"
	aaSorting="[[ 4, 'desc' ]]"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	entityClass="<%=AccountingLog.class.getName()%>"
	deleteVisible="false"
	beforecallbackfunction="userFilter">
	
	<searchColumnCriterias columnName="table.a.subscriberId">
            [hidden]eq=Equals
    </searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.a.SubscriptionType"></searchColumnCriterias>
	<searchColumnValues columnName="table.a.SubscriptionType">
			<%=SearchCriteriasHelper.getCriteriaByMap(subscriptionTypes, true) %>
	</searchColumnValues>
	
   <searchColumnCriterias columnName="table.a.EventType"></searchColumnCriterias>
	<searchColumnValues columnName="table.a.EventType">
			<%=SearchCriteriasHelper.getCriteriaByMap(eventTypes, true) %>
	</searchColumnValues>
	<fnrender columnIndex="3">
		return toDateTimeFormat(row['StartTime']);
	</fnrender>
	<fnrender columnIndex="4">
		return toDateTimeFormat(row['EndTime']);
	</fnrender>

</alepo-datatable:datatable>