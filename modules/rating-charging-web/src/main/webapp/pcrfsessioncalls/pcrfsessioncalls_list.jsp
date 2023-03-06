<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.Map"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>
<%@include file="banktypes.js.jsp" %>
<%
	String sessionListDays = "10";
	if(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "")!=null && !StringUtils.isEmpty(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "")))
	{
    	sessionListDays = ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "");
	}
%>
   
<script type="text/javascript">
	function showvolume(upload, download)
	{
		var volume = (upload) + '/' + (download);
		return volume;
	}

	function calculatePCRFAcctDate(dateString, sessiontime)
	{
		var d = new Date(dateString);
		var milld = d.getTime() - (sessiontime * 1000);
		var newd = new Date(milld) 
		var dateConverted = searchDateFormat.format(newd);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
		
	function secondsToTime(secs)
	{
		var hour = 0;
		var min = 0;
		var sec = 0;
		hour = Math.floor(secs/3600);
		var minsec = secs%3600;
		min = Math.floor(minsec/60);
		sec = minsec%60;
		if(hour < 10) hour = "0" + hour;
		if(min < 10) min = "0" + min;
		if(sec < 10) sec = "0" + sec;
		return hour + ":" + min + ":" + sec;
	}

	function fnFormatSessionDetails (aData )
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID' /></label></td><td>" + aData[1] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTIN_LOG_POLICYNAME' /></label></td><td>" + aData[2] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTIN_LOG_ACCTTIMEMARK' /></label></td><td>" + aData[3] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_LOGIN_TIME' /></label></td><td>" + aData[4] + "</td>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_DATE' /></label></td><td>" + aData[5] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_FRAMEDADDRESS' /></label></td><td>" + aData[6] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_SESSION_TIME' /></label></td><td>" + aData[7] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_VOLUME' /></label></td><td>" + aData[8] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_OUT_KB' /></label></td><td>" + aData[9] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ACCTTERMINATECAUSE' /></label></td><td>" + aData[10] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_APPLICATIONID' /></label></td><td>" + aData[11] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_MSISDN' /></label></td><td>" + aData[12] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_IMSI' /></label></td><td>" + aData[13] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ECI' /></label></td><td>" + aData[14] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ACCTTOTALOCTETS' /></label></td><td>" + aData[15] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_DESTINATIONHOST' /></label></td><td>" + aData[16] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_DESTINATIONREALM' /></label></td><td>" + aData[17] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ORIGINHOST' /></label></td><td>" + aData[18] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ORIGINREALM' /></label></td><td>" + aData[19] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_SIP_URI' /></label></td><td>" + aData[20] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_USER_NAI' /></label></td><td>" + aData[21] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_PCRFHostName' /></label></td><td>" + aData[22] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_RAT_Type' /></label></td><td>" + aData[23] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_IP_CAN_Type' /></label></td><td>" + aData[24] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_Request_Type' /></label></td><td>" + aData[25] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_Request_Number' /></label></td><td>" + aData[26] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_CGI' /></label></td><td>" + aData[27] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_EquipmentType' /></label></td><td>" + aData[28] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_IMEI' /></label></td><td>" + aData[29] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_PACKAGENAME' /></label></td><td>" + aData[30] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_POLICYMAPNAME' /></label></td><td>" + aData[31] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_MONITORINGKEY' /></label></td><td>" + aData[32] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_RECORDTYPE' /></label></td><td>" + aData[33] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ASSETNAME' /></label></td><td>" + aData[34] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_DISCOUNTEDACCTINPUTOCTETS' /></label></td><td>" + aData[35] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_DISCOUNTEDACCTOUTPUTOCTETS' /></label></td><td>" + aData[36] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_DISCOUNTEDACCTTOTALOCTETS' /></label></td><td>" + aData[37] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='PCRFACCOUNTING_LOG_ACCTTERMINATECAUSE' /></label></td><td>" + aData[38] + "</td>";		
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}

	var oTablePCRFAccountingSummaryLog;
	function sessionCallsDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTablePCRFAccountingSummaryLog.fnClose( nTr );
		}
		else
		{
           /* Open this row */
           id.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTablePCRFAccountingSummaryLog.fnGetData( nTr );
           oTablePCRFAccountingSummaryLog.fnOpen( nTr, fnFormatSessionDetails(aData), 'details');
		}
	}

	
	$(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;

		oTableSummaryLog = jQuery('#alepo-pcrfaccountinglog-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = validateAndGetSearchData('pcrfSearchsessionCalls','fromDateCheck','toDateCheck','<%=sessionListDays%>');
				aoData.push(
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "PCRFACCOUNTINGLOG.SUMMARY"},
						{ "name": "ADD_NO_SELECT",		"value": "ADD_NO_SELECT"},
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "replaceValues",      "value":"SUBSCRIBERID="+$('[name=replace.SUBSCRIBERID]').val()},
						{ "name": "DISPLAY_ALL", 		"value":  false}
					);
					jQuery.getJSON( sSource, aoData, function (json) { 
						fnCallback(json);
					});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"bAutoWidth": false,
			"aoColumnDefs": [
								{"sName" : "table.SUBSCRIBERID","bVisible": true,"bSortable": false, "aTargets": [0]},
								{"sName" : "table.MSISDN", "bVisible": true,"bSortable": false, "aTargets": [1]},
								{"sName" : "[ip]table.FRAMEDADDRESS" , "bVisible": true,"bSortable": false,  "aTargets": [2]},
								{"sName" : "table.PACKAGENAME", "bVisible": true,"bSortable": false, "aTargets": [3]},
								{"sName" : "table.POLICYMAPNAME", "bVisible": true,"bSortable": false, "aTargets": [4]},
								{"sName" : "table.ASSETNAME", "bVisible": true,"bSortable": false, "aTargets": [5]},
								{"sName" : "table.AcctSessionTime", "bVisible": true,"bSortable": false, "aTargets": [6]},
								{"sName" : "table.accttotaloctets", "bVisible": true,"bSortable": false, "aTargets": [7],
									"fnRender": function ( oObj ) {
										return convertSmallUnitToBigUnit("DataVolume", oObj.aData[7]);
									} 
								}
				     		]
			});
	
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTablePCRFAccountingSummaryLog = jQuery('#alepo-pcrfaccountingSummarylog-table').dataTable({
		"oColVis": {
				"aiExclude": [50]
			},
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = validateAndGetSearchData('pcrfSearchsessionCalls','fromDateCheck','toDateCheck','<%=sessionListDays%>');
				aoData.push(
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "PCRFACCOUNTINGLOG.DETAILSLIST"},
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "replaceValues",      "value":"SUBSCRIBERID="+$('[name=replace.SUBSCRIBERID]').val()},
						{ "name": "DISPLAY_ALL", 		"value":  false}
					);
					$.ajax( {
						"dataType": 'json',
						"type": "POST",
						"url": sSource,
						"data": aoData,
						"success": function (json) {
    						fnCallback(json);
							if (json.iTotalDisplayRecords == 0){
								showSearch('#pcrfSearchsessionCalls', '#pcrfSessioncalls_list');
							}
							else{
								hideSearch('#pcrfSearchsessionCalls', '#pcrfSessioncalls_list');
							}
						}
					});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 5, "asc" ]],
			"aoColumnDefs": [
			 				{"sName" : "details",
								"fnRender": function ( oObj ) {
									return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
								}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
							},
							{"sName" : "table.a.SUBSCRIBERID", "bVisible": true, "bSortable": false,"aTargets": [1]},
							{"sName" : "table.a.policyName", "bVisible": true,"bSortable": false, "aTargets": [2]},
							{"sName" : "table.a.ACCTTIMEMARK", "bVisible": true,"bSortable": false, "aTargets": [3]},
							{"sName" : "table.a.ACCTTIMEMARK" ,"bVisible": true , "bSortable": false, "aTargets": [4],
								"fnRender": function ( oObj ) {
									return calculatePCRFAcctDate(oObj.aData[5], oObj.aData[7]);
								} 
							},
							{"sName" : "[d]table.a.ACCTDATE","bVisible": true,"bSortable": false, "aTargets": [5],
								"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[5]);
								} 
							},
							{"sName" : "[ip]table.a.FRAMEDADDRESS", "bVisible": true ,"bSortable": false, "aTargets": [6]},
							{"sName" : "table.a.acctSessionTime" ,"bVisible": true ,"bSortable": false, "aTargets": [7] , 
								"fnRender": function ( oObj ){
										return secondsToTime(oObj.aData[7]);
								} 
							},
							{"sName" : "table.a.ACCTINPUTOCTETS", "bVisible": false ,"bSortable": false, "aTargets": [8]},
							{"sName" : "table.a.ACCTOUTPUTOCTETS" , "bVisible": false ,"bSortable": false, "aTargets": [9]},
							{"sName" : "table.a.ACCTTERMINATECAUSE" , "bVisible": false , "bSortable": false,"aTargets": [10]},
							{"sName" : "table.a.APPLICATIONID" , "bVisible": false ,"bSortable": false, "aTargets": [11]},
							{"sName" : "table.a.MSISDN" , "bVisible": false ,"bSortable": false, "aTargets": [12]},
							{"sName" : "table.a.IMSI" , "bVisible": false ,"bSortable": false, "aTargets": [13]},
							{"sName" : "table.a.ECI", "bVisible": false, "bSortable": false,"aTargets": [14]},
							{"sName" : "table.a.ACCTTOTALOCTETS", "bVisible": false, "bSortable": false, "aTargets": [15],
								"fnRender": function ( oObj ) {
									return convertSmallUnitToBigUnit("DataVolume", oObj.aData[15]);
								} 
							},
							{"sName" : "table.a.DESTINATIONHOST", "bVisible": false,"bSortable": false, "aTargets": [16]},
							{"sName" : "table.a.DESTINATIONREALM", "bVisible": false, "bSortable": false,"aTargets": [17]},
							{"sName" : "table.a.ORIGINHOST", "bVisible": false, "bSortable": false,"aTargets": [18]},
							{"sName" : "table.a.ORIGINREALM", "bVisible": false, "bSortable": false,"aTargets": [19]},
							{"sName" : "table.a.SIP_URI", "bVisible": false, "bSortable": false,"aTargets": [20]},
							{"sName" : "table.a.USER_NAI", "bVisible": false, "bSortable": false,"aTargets": [21]},
							{"sName" : "table.a.PCRFHostName", "bVisible": false, "bSortable": false,"aTargets": [22]},
							{"sName" : "table.a.RAT_Type", "bVisible": false, "bSortable": false,"aTargets": [23]},
							{"sName" : "table.a.IP_CAN_Type", "bVisible": false, "bSortable": false,"aTargets": [24]},
							{"sName" : "table.a.CC_REQUEST_TYPE", "bVisible": false, "bSortable": false,"aTargets": [25]},
							{"sName" : "table.a.CC_REQUEST_NUMBER", "bVisible": false, "bSortable": false,"aTargets": [26]},
							{"sName" : "table.a.CGI", "bVisible": false, "bSortable": false,"aTargets": [27]},
							{"sName" : "table.a.EquipmentType", "bVisible": false, "bSortable": false,"aTargets": [28]},
							{"sName" : "table.a.IMEI", "bVisible": false, "bSortable": false,"aTargets": [29]},
							{"sName" : "table.a.PACKAGENAME", "bVisible": false, "bSortable": false,"aTargets": [30]},
							{"sName" : "table.a.POLICYMAPNAME", "bVisible": false, "bSortable": false,"aTargets": [31]},
							{"sName" : "table.a.MONITORINGKEY", "bVisible": false, "bSortable": false,"aTargets": [32]},
							{"sName" : "table.a.RECORDTYPE", "bVisible": false, "bSortable": false,"aTargets": [33]},
							{"sName" : "table.a.ASSETNAME", "bVisible": false, "bSortable": false,"aTargets": [34]},
							{"sName" : "table.a.DISCOUNTEDACCTINPUTOCTETS", "bVisible": false, "bSortable": false,"aTargets": [35],
								"fnRender": function ( oObj ) {
									return convertSmallUnitToBigUnit("DataVolume", oObj.aData[35]);
								} 
							},
							{"sName" : "table.a.DISCOUNTEDACCTOUTPUTOCTETS", "bVisible": false, "bSortable": false,"aTargets": [36],
								"fnRender": function ( oObj ) {
									return convertSmallUnitToBigUnit("DataVolume", oObj.aData[36]);
								} 
							},
							{"sName" : "table.a.DISCOUNTEDACCTTOTALOCTETS", "bVisible": false, "bSortable": false,"aTargets": [37],
								"fnRender": function ( oObj ) {
									return convertSmallUnitToBigUnit("DataVolume", oObj.aData[37]);
								} 	
							},
							{"sName" : "table.a.ACCTTERMINATECAUSE", "bVisible": false, "bSortable": false,"aTargets": [38]},
							{"sName" : "table.a.CUSTOMFIELD3", "bVisible": true, "bSortable": false,"aTargets": [39]},
							] 
				});
				
				});
</script>
<form id="pcrfSessioncalls_list">
<fieldset><legend><liferay-ui:message key="Summary"/></legend>
	<div class="actions">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#pcrfSearchsessionCalls','#pcrfSessioncalls_list');" />
	</div>
	<br/>
	<table id="alepo-pcrfaccountinglog-table" class="display">
		<thead>
		
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="Customer ID"/></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_MSISDN"/></th>
		    	<th><liferay-ui:message key="PCRFACCOUNTING_LOG_FRAMEDADDRESS"/></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_PACKAGENAME"/></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_POLICYMAPNAME"/></th>
		    	<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ASSETNAME"/></th>
		    	<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_SESSION_TIME"/></th>
		    	<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ACCTTOTALOCTETS"/></th>
	    	</tr>
		</thead>
		<tbody>
			<tr class="odd">
				<td colspan="12" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</fieldset>


<fieldset><legend><liferay-ui:message key="PCRFSESSIONCALLS_LIST"/></legend>
	<table id="alepo-pcrfaccountingSummarylog-table" class="display">
		<thead>
		
			<tr class="portlet-section-header results-header">
				<TH></TH>
				<th><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_POLICYNAME" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_ACCTTIMEMARK" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_LOGIN_TIME" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE"/></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_FRAMEDADDRESS" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_SESSION_TIME"/></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_VOLUME"/></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_OUT_KB"/></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ACCTTERMINATECAUSE" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_APPLICATIONID" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_MSISDN" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_IMSI" /></th>	
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ECI" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ACCTTOTALOCTETS" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_DESTINATIONHOST" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_DESTINATIONREALM" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ORIGINHOST" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ORIGINREALM" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_SIP_URI" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_USER_NAI" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_PCRFHostName" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_RAT_Type" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_IP_CAN_Type" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_Request_Type" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_Request_Number" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_CGI" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_EquipmentType" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_IMEI" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_PACKAGENAME" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_POLICYMAPNAME" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_MONITORINGKEY" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_RECORDTYPE" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ASSETNAME" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_DISCOUNTEDACCTINPUTOCTETS" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_DISCOUNTEDACCTOUTPUTOCTETS" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_DISCOUNTEDACCTTOTALOCTETS" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_ACCTTERMINATECAUSE" /></th>
				<th><liferay-ui:message key="PCRFACCOUNTING_LOG_CUSTOMFIELD3" /></th>
	    	</tr>
		</thead>
		<tbody>
			<tr class="odd">
				<td colspan="60" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</fieldset>

</form>