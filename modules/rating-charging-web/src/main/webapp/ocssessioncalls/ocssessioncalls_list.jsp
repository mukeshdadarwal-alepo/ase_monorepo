<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.Map"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"%>

<%@include file="banktypes.js.jsp" %>
<%
	String sessionListDays="10";
	if(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "") != null && !StringUtils.isEmpty(ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "")))
	{
    	sessionListDays = ConfUtil.getInstance().getKeyValue("SECONDARY_DATA_SOURCE", "sessionListDays", "");
	}
%>
   
<script type="text/javascript">
	function showOCSVolume(upload, download)
	{
		var volume = (upload)+'/'+(download);
		return volume;
	}

	function calculateOCSAcctDate(dateString, delay, sessiontime)
	{
		var d = new Date(dateString);
		var milld = d.getTime() - ((delay * 1000) + (sessiontime * 1000));
		var newd=new Date(milld) 
		var dateConverted=searchDateFormat.format(newd);
		return '<span style="white-space: nowrap;">' + dateConverted + '<span>';
	}
	
	function secondsToTime(secs)
	{
		var hour = 0;
		var min = 0;
		var sec = 0;
		hour = Math.floor(secs/3600);
		var minsec = secs % 3600;
		min = Math.floor(minsec/60);
		sec = minsec % 60;
		if(hour<10) 
			hour = "0"+hour;
		if(min<10) 
			min = "0"+min;
		if(sec<10) 
			sec = "0"+sec;
		return hour + ":" + min + ":" + sec;
	}

	function fnFormatOCSSessionDetails(aData)
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID' /></label></td><td>" + aData[1] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_POLICYNAME' /></label></td><td>" + aData[2] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_MSISDN' /></label></td><td>" + aData[3] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_IMSI' /></label></td><td>" + aData[4] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_LOGIN_TIME' /></label></td><td>" + aData[5] + "</td>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_DATE' /></label></td><td>" + aData[6] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_SESSION_TIME' /></label></td><td>" + aData[7] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_FRAMED_ADDRESS' /></label></td><td>" + aData[8] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLER_ID' /></label></td><td>" + aData[9] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_IN_KB' /></label></td><td>" + aData[10] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_OUT_KB' /></label></td><td>" + aData[11] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCOUNT_DELAY_TIME' /></label></td><td>" + aData[12] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLED_STATION_ID' /></label></td><td>" + aData[13] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CHARGE' /></label></td><td>" + aData[14] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ALEPOEDRID' /></label></td><td>" + aData[15] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCTTIMEMARK' /></label></td><td>" + aData[18] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USAGESECTIONCODE' /></label></td><td>" + aData[19] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_EVENTTIMESTAMP' /></label></td><td>" + aData[20] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_RATED' /></label></td><td>" + aData[21] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_AUTHORITATIVE' /></label></td><td>" + aData[22] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='BASE_STATION_ID' /></label></td><td>" + aData[23] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SERVICE_IDENTIFIER' /></label></td><td>" + aData[24] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='RATING_GROUP_IDENTIFIER' /></label></td><td>" + aData[25] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='RATED' /></label></td><td>" + aData[26] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='CONNECTFEE' /></label></td><td>" + aData[27] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIBERID' /></label></td><td>" + aData[28] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO1' /></label></td><td>" + aData[30] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO2' /></label></td><td>" + aData[29] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO3' /></label></td><td>" + aData[31] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO4' /></label></td><td>" + aData[32] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO5' /></label></td><td>" + aData[33] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO6' /></label></td><td>" + aData[34] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO7' /></label></td><td>" + aData[35] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO8' /></label></td><td>" + aData[36] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO9' /></label></td><td>" + aData[37] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO10' /></label></td><td>" + aData[38] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='BANKDEDUCTED' /></label></td><td>" + aData[17] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SHARED_BANK_DECUCTED' /></label></td><td>" + aData[39] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_INPUT_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[40] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_OUTPUT_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[41] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_TOTAL_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[16] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ORIGINHOST' /></label></td><td>" + aData[42] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='ORIGINREALM' /></label></td><td>" + aData[43] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='DESTINATIONHOST' /></label></td><td>" + aData[44] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";			
		sOut += "<td width='5%'><label><liferay-ui:message key='DESTINATIONREALM' /></label></td><td>" + aData[45] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='CHARGE_LABEL' /></label></td><td>" + aData[48] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='ORIGINATING_PARTY_ADDRESS' /></label></td><td>" + aData[46] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='DESTINATION_PARTY_ADDRESS' /></label></td><td>" + aData[47] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCTTERMINATECAUSE' /></label></td><td>" + aData[49] + "</td>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='EVENTSCHARGED' /></label></td><td>" + aData[50] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_SESSION_TIME' /></label></td><td>" + aData[51] + "</td>";		
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}

	var oTableOCSAccountingSummaryLog;
	function ocsSessionCallsDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTableOCSAccountingSummaryLog.fnClose( nTr );
		}
		else
		{
           /* Open this row */
           id.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableOCSAccountingSummaryLog.fnGetData( nTr );
           oTableOCSAccountingSummaryLog.fnOpen( nTr, fnFormatOCSSessionDetails(aData), 'details');
		}
	}
	
	$(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;

		oTableOCSSummaryLog = jQuery('#alepo-ocsaccountinglog-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = validateAndGetSearchData('ocsSearchsessionCalls','fromDateCheck','toDateCheck','<%=sessionListDays%>');
				aoData.push(
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "OCSACCOUNTINGLOG.SUMMARY"},
						{ "name": "ADD_NO_SELECT",		"value": "ADD_NO_SELECT"},
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "replaceValues",      "value":"USERID="+$('[name=replace.userId]').val()},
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
				{"sName" : "table.UserId","bVisible": true,"bSortable": false, "aTargets": [0]},
				{"sName" : "table.customerName" ,  "bVisible": true,"bSortable": false, "aTargets": [1]},
				{"sName" : "table.AccountName" ,"bVisible": false,"bSortable": false, "aTargets": [2]},
				{"sName" : "table.AcctSessionTime" ,"aTargets": [3],"bVisible": true , "bSortable": false,
					"fnRender": function ( oObj ) {
							return secondsToTime(oObj.aData[3]);
					}
				},
				{"sName" : "table.accttotaloctets",  "bVisible": true ,"bSortable": false, "aTargets": [4], 
					"fnRender": function ( oObj ) {
						return convertSmallUnitToBigUnit("DataVolume", oObj.aData[4]);
					} 
				},
				{"sName" : "table.bankDeducted" ,  "bVisible": false,"bSortable": false, "aTargets": [5],
					"fnRender": function ( oObj ) {
						return oObj.aData[5];
						//return showBanksDeducted(oObj.aData[5]);
					}
				},
				{"sName" : "table.c.CustomInfo1", "bVisible": false,"bSortable": false, "aTargets": [6]},
				{"sName" : "table.c.CustomInfo2", "bVisible": false,"bSortable": false, "aTargets": [7]},
				{"sName" : "table.c.CustomInfo3", "bVisible": false,"bSortable": false, "aTargets": [8]},
				{"sName" : "table.c.CustomInfo4", "bVisible": false,"bSortable": false, "aTargets": [9]},
				{"sName" : "table.b.UserActive", "bVisible": false,"bSortable": false, "aTargets": [10]}
     		]
		});
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTableOCSAccountingSummaryLog = jQuery('#alepo-ocsAccountingSummarylog-table').dataTable({
			"oColVis": {
				"aiExclude": [0]
			},
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = validateAndGetSearchData('ocsSearchsessionCalls','fromDateCheck','toDateCheck','<%=sessionListDays%>');
				aoData.push(
					{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
	 				{ "name": "queryId",			"value": "OCSACCOUNTINGLOG.DETAILSLIST"},
					{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
					{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
					{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
					{ "name": "replaceValues",      "value":"USERID="+$('[name=replace.userId]').val()},
					{ "name": "DISPLAY_ALL", 		"value":  false}
				);
				$.ajax({
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
	  					fnCallback(json);
						if (json.iTotalDisplayRecords == 0){
							showSearch('#ocsSearchsessionCalls', '#ocssessioncalls_list');
						}
						else{							
							hideSearch('#ocsSearchsessionCalls', '#ocssessioncalls_list');
						}
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aoColumnDefs": [
				{"sName" : "details",
					"fnRender": function ( oObj ) {
						return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="ocsSessionCallsDetails(this)">';
					}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
				},
				{"sName" : "table.users.userId buid", "bVisible": true, "bSortable": false,"aTargets": [1]},
				{"sName" : "table.a.policyName", "bVisible": true,"bSortable": false, "aTargets": [2]},
				{"sName" : "table.a.msisdn", "bVisible": true,"bSortable": false, "aTargets": [3]},
				{"sName" : "table.a.imsi", "bVisible": true,"bSortable": false, "aTargets": [4]},
				{"sName" : "table.a.imsi" ,"bVisible": true , "bSortable": false, "aTargets": [5], 
					"fnRender": function ( oObj ) {
						return calculateOCSAcctDate(oObj.aData[6],oObj.aData[12], oObj.aData[51]);
					} 
				},
				{"sName" : "[d]table.a.acctDate" , "bVisible": true  ,"bSortable": false,"aTargets": [6], 
					"fnRender": function ( oObj ) {
						return toDateTimeFormat(oObj.aData[6]);
					} 
				},
				{"sName" : "table.a.duration" ,"bVisible": true ,"bSortable": false, "aTargets": [7] , 
					"fnRender": function ( oObj ){
						return secondsToTime(oObj.aData[7]);
					} 
				},
				{"sName" : "[ip]table.a.framedAddress" , "bVisible": true ,"bSortable": false,  "aTargets": [8]},
				{"sName" : "table.a.callerId" ,"aTargets": [9],"bVisible": false , "bSortable": false, 
					"fnRender": function ( oObj ) {
						return  '<div style="max-width: 100px; word-wrap: break-word;">' + oObj.aData[9] + '</div>';
					}
				},
				{"sName" : "table.a.acctInputOctets ioc1" ,  "bVisible": false ,"bSortable": false, "aTargets": [10], 
					"fnRender": function ( oObj ) {
						return showOCSVolume(oObj.aData[10],oObj.aData[11]);
					} 
				},
				{"sName" : "table.a.acctOutputOctets ioo1",  "bVisible": false ,"bSortable": false, "aTargets": [11]},
				{"sName" : "table.a.acctDelayTime" , "bVisible": false ,"bSortable": false, "aTargets": [12]},
				{"sName" : "table.a.calledStationId" ,  "bVisible": false ,"bSortable": false, "aTargets": [13]},
				{"sName" : "table.a.acctCharge" , "bVisible": false, "bSortable": false,  "aTargets": [14], 
					"fnRender": function ( oObj ) {
						return (oObj.aData[14] / 1).toFixed(2);
					} 
				},
				{"sName" : "table.a.ALEPOEDRID" , "bVisible": false , "bSortable": false, "aTargets": [15]},
				{"sName" : "table.a.accttotaloctets", "bVisible": true, "bSortable": false , "aTargets": [16], 
					"fnRender": function ( oObj ) {
						return convertSmallUnitToBigUnit("DataVolume", oObj.aData[16]);
					} 
				},
				{"sName" : "table.a.bankDeducted", "bVisible": true,"bSortable": false, "aTargets": [17], 
					"fnRender": function ( oObj ) {
						return showBanksDeducted(oObj.aData[17]);
					} 
				},
				{"sName" : "table.a.ACCTTIMEMARK" , "bVisible": false ,"bSortable": false, "aTargets": [18]},
				{"sName" : "table.a.USAGESECTIONCODE" , "bVisible": false , "bSortable": false,"aTargets": [19]},
				{"sName" : "table.a.EVENTTIMESTAMP" , "bVisible": false ,"bSortable": false, "aTargets": [20]},
				{"sName" : "table.a.RATED" , "bVisible": false ,"bSortable": false, "aTargets": [21]},
				{"sName" : "table.a.AUTHORITATIVE" , "bVisible": false ,"bSortable": false, "aTargets": [22]},	
				{"sName" : "sc_configvalue", "bVisible": false, "bSortable": false,"aTargets": [23]},
				{"sName" : "table.a.serviceidentifier", "bVisible": false, "bSortable": false,"aTargets": [24]},
				{"sName" : "table.a.ratinggroupidentifier", "bVisible": false, "bSortable": false, "aTargets": [25]},
				{"sName" : "table.a.rerated", "bVisible": false, "bSortable": false,"aTargets": [26],
					"fnRender": function ( oObj ) {
						if(oObj.aData[26]==1){
							return "True";
						}else{
							return "False";
						}
					}
				},
				{"sName" : "table.a.connectFee", "bVisible": false,"bSortable": false, "aTargets": [27]},		
				{"sName" : "table.users.userid", "bVisible": false, "bSortable": false,"aTargets": [28]},
				{"sName" : "table.a.customField2", "bVisible": false, "bSortable": false,"aTargets": [29]},
				{"sName" : "table.a.customField1", "bVisible": false, "bSortable": false,"aTargets": [30]},								
				{"sName" : "table.a.customField3", "bVisible": false, "bSortable": false,"aTargets": [31]},
				{"sName" : "table.a.customField4", "bVisible": false, "bSortable": false,"aTargets": [32]},
				{"sName" : "table.a.customField5", "bVisible": false, "bSortable": false,"aTargets": [33]},
				{"sName" : "table.a.customField6", "bVisible": false, "bSortable": false,"aTargets": [34]},
				{"sName" : "table.a.customField7", "bVisible": false, "bSortable": false,"aTargets": [35]},
				{"sName" : "table.a.customField8", "bVisible": false, "bSortable": false,"aTargets": [36]},
				{"sName" : "table.a.customField9", "bVisible": false, "bSortable": false,"aTargets": [37]},
				{"sName" : "table.a.customField10", "bVisible": false, "bSortable": false,"aTargets": [38]},
				{"sName" : "table.a.sharedBankDeducted", "bVisible": false, "bSortable": false,"aTargets": [39], 
					"fnRender": function ( oObj ) {
						return showBanksDeducted(oObj.aData[39]);
					} 
				},
				{"sName" : "table.a.acctinputoctets ioc2", "bVisible": false, "bSortable": false , "aTargets": [40], 
					"fnRender": function ( oObj ) {
						return convertSmallUnitToBigUnit("DataVolume", oObj.aData[40]);
					} 
				},
				{"sName" : "table.a.acctoutputoctets ioo2", "bVisible": false, "bSortable": false , "aTargets": [41], 
					"fnRender": function ( oObj ) {
						return convertSmallUnitToBigUnit("DataVolume", oObj.aData[41]);
					} 
				},
				{"sName" : "table.a.originhost", "bVisible": false, "bSortable": false, "aTargets": [42]},
				{"sName" : "table.a.originrealm", "bVisible": false, "bSortable": false, "aTargets": [43]},
				{"sName" : "table.a.destinationhost", "bVisible": false, "bSortable": false, "aTargets": [44]},
				{"sName" : "table.a.destinationrealm", "bVisible": false, "bSortable": false, "aTargets": [45]},	
				{"sName" : "table.a.originatingPartyAddress", "bVisible": false, "bSortable": false, "aTargets": [46]},
				{"sName" : "table.a.destinationPartyAddress", "bVisible": false, "bSortable": false, "aTargets": [47]},
				{"sName" : "table.a.chargelabel", "bVisible": false, "bSortable": false, "aTargets": [48]},
				{"sName" : "table.a.ACCTTERMINATECAUSE", "bVisible": false, "bSortable": false, "aTargets": [49]},
				{"sName" : "table.a.EVENTSCHARGED", "bVisible": false, "bSortable": false, "aTargets": [50]},
				{"sName" : "table.a.ACCTSESSIONTIME", "bVisible": false, "bSortable": false, "aTargets": [51],
					"fnRender": function ( oObj ){
						return secondsToTime(oObj.aData[51]);
					} 
				}
			] 
		});
	});
</script>
<form id="ocssessioncalls_list">
	<fieldset><legend><liferay-ui:message key="Summary"/></legend>
		<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#ocsSearchsessionCalls','#ocssessioncalls_list');" />
		</div>
		<br/>
		<table id="alepo-ocsaccountinglog-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="Customer ID"/></th>
					<th><liferay-ui:message key="Customer Name"/></th>   
					<th><liferay-ui:message key="Account Name"/></th>				
			    	<th><liferay-ui:message key="Total Hours"/></th>
					<th><liferay-ui:message key="Total Volume(GB:MB:KB)"/></th>
					<th><liferay-ui:message key="Bank Deducted"/></th> 	
			    	<th><liferay-ui:message key="CustomInfo1" /></th>
					<th><liferay-ui:message key="CustomInfo2" /></th>
					<th><liferay-ui:message key="CustomInfo3" /></th>
					<th><liferay-ui:message key="CustomInfo4" /></th>
					<th><liferay-ui:message key="User Active" /></th>
		    	</tr>
			</thead>
			<tbody>
				<tr class="odd">
					<td colspan="12" class="dataTables_empty">Loading data from server</td>
				</tr>
			</tbody>
		</table>
	</fieldset>
	<fieldset><legend><liferay-ui:message key="SESSIONCALLS_LIST"/></legend>
		<table id="alepo-ocsAccountingSummarylog-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<TH></TH>
					<th><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_POLICYNAME" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_MSISDN" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_IMSI" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_LOGIN_TIME"/></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE"/></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_SESSION_TIME"/></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_FRAMED_ADDRESS"/></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CALLER_ID"/></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_VOLUME"/></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_OUT_KB"/></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_ACCOUNT_DELAY_TIME"/></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_CALLED_STATION_ID"/></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_CHARGE"/></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_ALEPOEDRID" /></th>
			    	<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_TOTAL_OCTETS" /><br/> (GB:MB:KB)</th>
			    	<th><liferay-ui:message key="BANKDEDUCTED" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_ACCTTIMEMARK" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_USAGESECTIONCODE" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_EVENTTIMESTAMP" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_RATED" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_AUTHORITATIVE" /></th>			
					<th><liferay-ui:message key="BASE_STATION_ID" /></th>
					<th><liferay-ui:message key="SERVICE_IDENTIFIER" /></th>
					<th><liferay-ui:message key="RATING_GROUP_IDENTIFIER" /></th>
					<th><liferay-ui:message key="RATED" /></th>
					<th><liferay-ui:message key="CONNECTFEE" /></th>
					<th><liferay-ui:message key="SUBSCRIBERID" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO2" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO1" /></th>				
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO3" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO4" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO5" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO6" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO7" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO8" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO9" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO10" /></th>
					<th><liferay-ui:message key="SHARED_BANK_DECUCTED" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_INPUT_OCTETS" /><br/> (GB:MB:KB)</th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_ACCT_OUTPUT_OCTETS" /><br/> (GB:MB:KB)</th>
					<th><liferay-ui:message key="ORIGINHOST" /></th>
					<th><liferay-ui:message key="ORIGINREALM" /></th>
					<th><liferay-ui:message key="DESTINATIONHOST" /></th>
					<th><liferay-ui:message key="DESTINATIONREALM" /></th>
					<th><liferay-ui:message key="ORIGINATING_PARTY_ADDRESS" /></th>
					<th><liferay-ui:message key="DESTINATION_PARTY_ADDRESS" /></th>
					<th><liferay-ui:message key="CHARGE_LABEL" /></th>
					<th><liferay-ui:message key="ACCTTERMINATECAUSE" /></th>
					<th><liferay-ui:message key="EVENTSCHARGED" /></th>
					<th><liferay-ui:message key="ACCOUNTING_LOG_SESSION_TIME" /></th>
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