<%@include file="../init.jsp"%>

<% 
	Map<String, String> subscriptionTypesMap = ConfUtil.getInstance().getConfiguration("admin","", "SubscriptionTypes");
	Map<String, String> eventTypesMap = ConfUtil.getInstance().getConfiguration("admin","", "EventTypes");
%>
   
<script type="text/javascript">
function fnFormatSessionCallsHistory (aData) 
{
    var sOut = '';
    sOut += "<table class='taglib-search-iterator' width='90%'>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID'/></label></td><td>" + aData['UserId'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_TYPE'/></label></td><td>" + aData['SubscriptionType'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_IDENTIFIER'/></label></td><td>" + aData['SubscriptionIdentifier'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_LOGIN_TIME'/></label></td><td>" + aData['StartTime'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_DATE'/></label></td><td>" + aData['EndTime'] + "</td>";    
    sOut += "<td width='5%'><label><liferay-ui:message key='sessionCalls_eventType'/></label></td><td>" + aData['EventType'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLED_STATION_ID'/></label></td><td>" + aData['CalledStationId'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_SESSION_TIME'/></label></td><td>" + aData['SessionDuration'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='a_accttotaloctets'/></label></td><td>" + aData['TotalUsage'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Total_Call_Duration'/></label></td><td>" + aData['CallDuration'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='BANKDEDUCTED'/></label></td><td>" + aData['BankDeducted'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CHARGE'/></label></td><td>" + aData['UnitCharges'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='CHARGE_LABEL'/></label></td><td>" + aData['ChargeLabel'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO1'/></label></td><td>" + aData['CustomField1'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO2'/></label></td><td>" + aData['CustomField2'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO3'/></label></td><td>" + aData['CustomField3'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO4'/></label></td><td>" + aData['CustomField4'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO5'/></label></td><td>" + aData['CustomField5'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO6'/></label></td><td>" + aData['CustomField6'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO7'/></label></td><td>" + aData['CustomField7'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO8'/></label></td><td>" + aData['CustomField8'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO9'/></label></td><td>" + aData['CustomField9'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO10'/></label></td><td>" + aData['CustomField10'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField1'/></label></td><td>" + aData['CustomNumField1'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField2'/></label></td><td>" + aData['CustomNumField2'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField3'/></label></td><td>" + aData['CustomNumField3'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField4'/></label></td><td>" + aData['CustomNumField4'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField5'/></label></td><td>" + aData['CustomNumField5'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField6'/></label></td><td>" + aData['CustomNumField6'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField7'/></label></td><td>" + aData['CustomNumField7'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField8'/></label></td><td>" + aData['CustomNumField8'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField9'/></label></td><td>" + aData['CustomNumField9'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField10'/></label></td><td>" + aData['CustomNumField10'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date1'/></label></td><td>" + aData['CustomDate1'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date2'/></label></td><td>" + aData['CustomDate2'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date3'/></label></td><td>" + aData['CustomDate3'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date4'/></label></td><td>" + aData['CustomDate4'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date5'/></label></td><td>" + aData['CustomDate5'] + "</td>";
    sOut += "</tr>";
    sOut += "<tr>";    
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ALEPOEDRID'/></label></td><td>" + aData['AlepoEDRId'] + "</td>";
    sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLER_ID'/></label></td><td>" + aData['ParentSessionId'] + "</td>";
    sOut += "</tr>";
    sOut += "</table>";
    return sOut;
}

$(document).ready(function() 
{
	// event listener for opening and closing details
	$('#oTableSessionCallsHistory-table tbody').on('click', 'td.dt-control', function() 
	{
		var tr = $(this).closest('tr');
		var row = oTableSessionCallsHistory.row(tr);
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
			row.child(fnFormatSessionCallsHistory(row.data())).show();
			tr.addClass('shown');
            icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
});
</script>
	
<alepo-datatable:datatable tableIdentifier="oTableSessionCallsHistory"	
	datatableColumns="
    	table.UsersHistory.UserId,
    	table.MediationEDRHistory.SubscriptionType,
    	table.MediationEDRHistory.SubscriptionIdentifier,
    	[d]table.MediationEDRHistory.StartTime,
    	[d]table.MediationEDRHistory.EndTime,
    	table.MediationEDRHistory.EventType,
    	table.MediationEDRHistory.CalledStationId,
    	table.MediationEDRHistory.SessionDuration,
    	table.MediationEDRHistory.TotalUsage,
    	table.MediationEDRHistory.CallDuration,
    	table.MediationEDRHistory.BankDeducted,
    	table.MediationEDRHistory.UnitCharges,
    	table.MediationEDRHistory.ChargeLabel,
    	table.MediationEDRHistory.CustomField1,
    	table.MediationEDRHistory.CustomField2,
    	table.MediationEDRHistory.CustomField3,
    	table.MediationEDRHistory.CustomField4,
    	table.MediationEDRHistory.CustomField5,
    	table.MediationEDRHistory.CustomField6,
    	table.MediationEDRHistory.CustomField7,
    	table.MediationEDRHistory.CustomField8,
    	table.MediationEDRHistory.CustomField9,
    	table.MediationEDRHistory.CustomField10,
    	table.MediationEDRHistory.CustomNumField1,
    	table.MediationEDRHistory.CustomNumField2,
    	table.MediationEDRHistory.CustomNumField3,
    	table.MediationEDRHistory.CustomNumField4,
    	table.MediationEDRHistory.CustomNumField5,
    	table.MediationEDRHistory.CustomNumField6,
    	table.MediationEDRHistory.CustomNumField7,
    	table.MediationEDRHistory.CustomNumField8,
    	table.MediationEDRHistory.CustomNumField9,
    	table.MediationEDRHistory.CustomNumField10,
    	[d]table.MediationEDRHistory.CustomDate1,
    	[d]table.MediationEDRHistory.CustomDate2,
    	[d]table.MediationEDRHistory.CustomDate3,
    	[d]table.MediationEDRHistory.CustomDate4,
    	[d]table.MediationEDRHistory.CustomDate5,
    	table.MediationEDRHistory.AlepoEDRId,
    	table.MediationEDRHistory.ParentSessionId,
    	null"
    searchColumns="
    	table.UsersHistory.UserId,
    	table.MediationEDRHistory.SubscriptionIdentifier,
    	table.MediationEDRHistory.SubscriptionType,		
    	table.MediationEDRHistory.EventType,
    	[d]table.MediationEDRHistory.StartTime,
    	[d]table.MediationEDRHistory.EndTime" 	
    queryId="deletedhistory.sessioncallshistory"
	languageKeyPrefix="DELETEDUSERSESSIONCALLSHISTORY"
	entityClass="<%=SubscriberHistory.class.getName()%>"	
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	hiddenColumnsIndex="6,7,10,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39"
	aaSorting="[[ 0, 'asc']]"
	sortedColumnIndex="0,3,4,7,8"
	addVisible="false"
	deleteVisible="false"
	showUpdateLink="false"
	addUpdateWithPopup="false"
	sPaginationType="full_numbers"
	usePostMethod="true"
	bAutoWidth="false">
	
	<searchColumnCriterias columnName="table.UsersHistory.UserId">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.MediationEDRHistory.SubscriptionIdentifier">
		eq=Is,sw=StartsWith,ew=EndsWith,like=Contains
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.MediationEDRHistory.SubscriptionType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.MediationEDRHistory.SubscriptionType">
    	<%=SearchCriteriasHelper.getCriteriaByMap(subscriptionTypesMap, true)%>
    </searchColumnValues>
    <searchColumnCriterias columnName="table.MediationEDRHistory.EventType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.MediationEDRHistory.EventType">
    	<%=SearchCriteriasHelper.getCriteriaByMap(eventTypesMap, true)%>
    </searchColumnValues>
	
	<fnrender columnIndex="3">
    	return toDateTimeFormat(row['StartTime']);
    </fnrender>
    <fnrender columnIndex="4">
    	return toDateTimeFormat(row['EndTime']);
    </fnrender>	
</alepo-datatable:datatable>