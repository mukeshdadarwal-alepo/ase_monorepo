<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />

<script type="text/javascript">
function secondsToTime(secs)
{
    var hour=0;
    var min=0;
    var sec=0;
    hour=Math.floor(secs/3600);
	var minsec=secs%3600;
	min=Math.floor(minsec/60);
	sec=minsec%60;
	if(hour<10) hour="0"+hour;
	if(min<10) min="0"+min;
	if(sec<10) sec="0"+sec;
	return hour+":"+min+":"+sec;
	
}

var oTablePcrfAccountingLogsHistory;
function pcrfHistoryDetails(id) 
{
	var nTr = id.parentNode.parentNode;
	if ( id.src.match('minus') )
	{
	    /* This row is already open - close it */
	    id.src = "/wintersky-theme/images/ase/plus.png";
	    oTablePcrfAccountingLogsHistory.fnClose( nTr );
	}
	else
	{
       /* Open this row */
       id.src = "/wintersky-theme/images/ase/minus.png";
       var aData = oTablePcrfAccountingLogsHistory.fnGetData( nTr );
       oTablePcrfAccountingLogsHistory.fnOpen( nTr, fnFormatSessionDetails(aData), 'details');
	}	
	
	function fnFormatSessionDetails (aData )
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_subscriberId' /></label></td><td>" + aData[1] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_policyName' /></label></td><td>" + aData[2] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctTimeMark' /></label></td><td>" + aData[3] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctDate' /></label></td><td>" + aData[4] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_framedAddress' /></label></td><td>" + aData[5] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctSessionTime' /></label></td><td>" + aData[6] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctInputOctets' /></label></td><td>" + aData[7] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctOutputOctets' /></label></td><td>" + aData[8] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_acctTerminateCause' /></label></td><td>" + aData[9] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_applicationId' /></label></td><td>" + aData[10] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_msisdn' /></label></td><td>" + aData[11] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_imsi' /></label></td><td>" + aData[12] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_historyDate' /></label></td><td>" + aData[13] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_alepoEdrId' /></label></td><td>" + aData[14] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_parentSessionId' /></label></td><td>" + aData[15] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_subscriptionIndex' /></label></td><td>" + aData[16] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_eci' /></label></td><td>" + aData[17] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_accttotalOctets' /></label></td><td>" + aData[18] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_destinationHost' /></label></td><td>" + aData[19] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_destinationRealm' /></label></td><td>" + aData[20] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_originHost' /></label></td><td>" + aData[21] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_originRealm' /></label></td><td>" + aData[22] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_sip_uri' /></label></td><td>" + aData[23] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_user_nai' /></label></td><td>" + aData[24] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_pcrfHostName' /></label></td><td>" + aData[25] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_rat_type' /></label></td><td>" + aData[26] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_ip_can_type' /></label></td><td>" + aData[27] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_request_Type' /></label></td><td>" + aData[28] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_request_Number' /></label></td><td>" + aData[29] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_cgi' /></label></td><td>" + aData[30] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_equipmentType' /></label></td><td>" + aData[31] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_imei' /></label></td><td>" + aData[32] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_packageName' /></label></td><td>" + aData[33] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_policyMapName' /></label></td><td>" + aData[34] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_monitoringKey' /></label></td><td>" + aData[35] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_recordType' /></label></td><td>" + aData[36] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_assetName' /></label></td><td>" + aData[37] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_discountedacctinputoctets' /></label></td><td>" + aData[38] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_discountedacctoutputoctets' /></label></td><td>" + aData[39] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='pcrfHistory_discountedaccttotaloctets' /></label></td><td>" + aData[40] + "</td>";
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}
}
    
</script>

<alepo-datatable:datatable tableIdentifier="oTablePcrfAccountingLogsHistory"	
	datatableColumns="		
		details,
		table.pcrfHistory.subscriberId,
		table.pcrfHistory.policyName,
		table.pcrfHistory.acctTimeMark,
		[d]table.pcrfHistory.acctDate,
		[ip]table.pcrfHistory.framedAddress,	
		table.pcrfHistory.acctSessionTime,		
		table.pcrfHistory.acctInputOctets,
		table.pcrfHistory.acctOutputOctets,
		table.pcrfHistory.acctTerminateCause,
		table.pcrfHistory.applicationId,
		table.pcrfHistory.msisdn,
		table.pcrfHistory.imsi,
		table.pcrfHistory.historyDate,
		table.pcrfHistory.alepoEdrId,
		table.pcrfHistory.parentSessionId,
		table.pcrfHistory.subscriptionIndex,
		table.pcrfHistory.eci,		
		table.pcrfHistory.accttotalOctets,
		table.pcrfHistory.destinationHost,
		table.pcrfHistory.destinationRealm,
		table.pcrfHistory.originHost,
		table.pcrfHistory.originRealm,
		table.pcrfHistory.sip_uri,
		table.pcrfHistory.user_nai,
		table.pcrfHistory.pcrfHostName,
		table.pcrfHistory.rat_type,
		table.pcrfHistory.ip_can_type,
		table.pcrfHistory.request_Type,
		table.pcrfHistory.request_Number,
		table.pcrfHistory.cgi,
		table.pcrfHistory.equipmentType,
		table.pcrfHistory.imei,
		table.pcrfHistory.packageName,
		table.pcrfHistory.policyMapName,
		table.pcrfHistory.monitoringKey,
		table.pcrfHistory.recordType,
		table.pcrfHistory.assetName,
		table.pcrfHistory.discountedacctinputoctets,
		table.pcrfHistory.discountedacctoutputoctets,
		table.pcrfHistory.discountedaccttotaloctets"
	searchColumns="
		table.pcrfHistory.subscriberId,
		[ip]table.pcrfHistory.framedAddress,
		table.pcrfHistory.msisdn,
		table.pcrfHistory.imsi,
		[d]table.pcrfHistory.acctDate"
	queryId="DELETEDHISTORY.PCRFACCOUNTINGLOGHISTORY" 	
	languageKeyPrefix="PCRFACCOUNTINGLOGSHISTORY"
	entityClass=""
	hidddenColumnsIndex="7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40" 
	addVisible="false" 
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false"
	dataColumnToAddDefaultDateSerach="table.pcrfHistory.acctDate">
	<fnrender columnIndex="0">
        var temp = oObj.aData[0]; return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="pcrfHistoryDetails(this)">'
    </fnrender>
	<fnrender columnIndex="4"> 
		return toDateTimeFormat( oObj.aData[4] );
	</fnrender>
	<fnrender columnIndex="6"> 
		return secondsToTime(oObj.aData[6]);
	</fnrender>		
</alepo-datatable:datatable>