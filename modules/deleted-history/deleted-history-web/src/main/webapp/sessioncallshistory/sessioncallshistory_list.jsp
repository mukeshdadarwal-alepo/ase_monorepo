


<%@ include file="../init.jsp"%>

<%@include file="banktypes.js.jsp" %>
<% %>
   
<script type="text/javascript">
function showvolume(upload,download)
{
var volume=(upload)+'/'+(download);
return volume;
}

	function getBaseStationName(basestation){	
	var baseStationMap = new Object();	
			<% 
			Map<String, String> baseStationMap = ConfUtil.getInstance().getKeyValues("[BaseStations]", "Message.properties");
			for (String c : baseStationMap.keySet()){%>
			baseStationMap['<%=c%>'] = '<%=baseStationMap.get(c)%>';
			<%}%>	
			if(basestation in baseStationMap){
				return baseStationMap[basestation];
	   		}else{
				return basestation;
			}
				
	}

	function calculateacctDate(dateString, delay, sessiontime)
		{
			var d = new Date(dateString);
			var milld = d.getTime() - ((delay * 1000) + (sessiontime * 1000));
			var newd=new Date(milld) 
			var dateConverted=searchDateFormat.format(newd);
			return '<span style="white-space: nowrap;">' + dateConverted + '<span>';

		}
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
	
	<%
	
		Map<String,String> objMap = ConfUtil.getInstance().getKeyValues("[Billing]","rbs.conf");
   		objMap = ConfUtil.getInstance().getKeyValues("[Misc]","rbs.conf");
   		float bytes= Integer.parseInt(objMap.get("KbIs1000"))==0?1024:1000; 
   		//Map<String, String> confMap = ConfUtil.getInstance().readNasCfgDbs("SERVICE");
	%>
	
	var mbDivide = <%=bytes%>;

	function fnFormatSessionDetails (aData )
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIBERID' /></label></td><td>" + aData[1] + "</td>";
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
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID' /></label></td><td>" + aData[23] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='BASE_STATION_ID' /></label></td><td>" + aData[24] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SERVICE_IDENTIFIER' /></label></td><td>" + aData[25] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='RATING_GROUP_IDENTIFIER' /></label></td><td>" + aData[26] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='RATED' /></label></td><td>" + aData[27] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_APPLICATION_ID' /></label></td><td>" + aData[28] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='CONNECTFEE' /></label></td><td>" + aData[29] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO1' /></label></td><td>" + aData[30] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO2' /></label></td><td>" + aData[31] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO3' /></label></td><td>" + aData[32] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO4' /></label></td><td>" + aData[32] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO5' /></label></td><td>" + aData[34] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO6' /></label></td><td>" + aData[35] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO7' /></label></td><td>" + aData[36] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO8' /></label></td><td>" + aData[37] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO9' /></label></td><td>" + aData[38] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO10' /></label></td><td>" + aData[39] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='BANKDEDUCTED' /></label></td><td>" + aData[17] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SHARED_BANK_DECUCTED' /></label></td><td>" + aData[40] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_INPUT_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[41] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_OUTPUT_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[42] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_TOTAL_OCTETS' />(GB:MB:KB)</label></td><td>" + aData[16] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ORIGINHOST' /></label></td><td>" + aData[43] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";		
		sOut += "<td width='5%'><label><liferay-ui:message key='ORIGINREALM' /></label></td><td>" + aData[44] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='DESTINATIONHOST' /></label></td><td>" + aData[45] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";			
		sOut += "<td width='5%'><label><liferay-ui:message key='DESTINATIONREALM' /></label></td><td>" + aData[46] + "</td>";
		sOut += "</tr>";
		sOut += "</table>";
		return sOut;
	}

	var oTableAccountingSummaryLog;
	function sessionCallsDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTableAccountingSummaryLog.fnClose( nTr );
		}
		else
		{
           /* Open this row */
           id.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableAccountingSummaryLog.fnGetData( nTr );
           oTableAccountingSummaryLog.fnOpen( nTr, fnFormatSessionDetails(aData), 'details');
		}
	}

	
	$(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		var DISPLAY_ALL_SESSIONS=false;
		oTableAccountingSummaryLog = jQuery('#alepo-accountingSummarylog-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = getSearchCriteria('searchsessionCalls');
				column =0;
				aoData.push(
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "deletedhistory.sessioncallshistory"},
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "append_IsNull_ne", 	"value": true},
						{ "name": "DISPLAY_ALL", 		"value":  DISPLAY_ALL_SESSIONS}
					);
					$.ajax( {
						"dataType": 'json',
						"type": "POST",
						"url": sSource,
						"data": aoData,
						"success": function (json) {
							DISPLAY_ALL_SESSIONS = true;    						
							if (json.iTotalDisplayRecords != 0){
        						hideSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');
    						}
							else{
								showSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');
							}
    						fnCallback(json);
						}
					});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 2, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="sessionCallsDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								{"sName" : "table.b.userid", "bVisible": true, "aTargets": [1]},
								{"sName" : "table.a.policyName", "bVisible": true, "aTargets": [2]},
								{"sName" : "table.a.msisdn", "bVisible": true, "aTargets": [3]},
								{"sName" : "table.a.imsi", "bVisible": true, "aTargets": [4]},
								{"sName" : "longinTime" ,"bVisible": true , "aTargets": [5], 
									"fnRender": function ( oObj ) {
											return calculateacctDate(oObj.aData[6],oObj.aData[13], oObj.aData[7]);
											//return oObj.aData[2];
									} 
								},
								{"sName" : "[d]table.a.acctDate" , "bVisible": true , "aTargets": [6], 
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[6]);
									} 
								},
								{"sName" : "table.a.acctSessionTime" ,"bVisible": true , "aTargets": [7] , 
									"fnRender": function ( oObj ){
											return secondsToTime(oObj.aData[7]);
									} 
								},
								{"sName" : "[ip]table.a.framedAddress" , "bVisible": true ,"bSortable": true,  "aTargets": [8]},
								{"sName" : "table.a.callerId" ,"aTargets": [9],"bVisible": false , "bSortable": false, 
									"fnRender": function ( oObj ) {
									return  '<div style="max-width: 100px; word-wrap: break-word;">' + oObj.aData[9] + '</div>';
									} 
								},
								{"sName" : "table.a.acctInputOctets a1" ,  "bVisible": false , "aTargets": [10], 
									"fnRender": function ( oObj ) {
											return showvolume(oObj.aData[10],oObj.aData[11]);
									} 
								},
								{"sName" : "table.a.acctOutputOctets a2",  "bVisible": false , "aTargets": [11]},
								{"sName" : "table.a.acctDelayTime" , "bVisible": false , "aTargets": [12]},
								{"sName" : "table.a.calledStationId" ,  "bVisible": false , "aTargets": [13]},
								{"sName" : "table.a.acctCharge" , "bVisible": false,  "aTargets": [14], 
									"fnRender": function ( oObj ) {
											return (oObj.aData[14] / 1).toFixed(2);
									} 
								},
								{"sName" : "table.a.ALEPOEDRID" , "bVisible": false , "aTargets": [15]},
								{"sName" : "table.a.accttotaloctets", "bVisible": true, "bSortable": true , "aTargets": [16], 
									"fnRender": function ( oObj ) {
										return convertSmallUnitToBigUnit("DataVolume", oObj.aData[16]);
									} 
								},
								{"sName" : "table.a.bankDeducted", "bVisible": true, "aTargets": [17], 
									"fnRender": function ( oObj ) {
										return showBanksDeducted(oObj.aData[17]);
									} 
								},
								{"sName" : "table.a.ACCTTIMEMARK" , "bVisible": false , "aTargets": [18]},
								{"sName" : "table.a.USAGESECTIONCODE" , "bVisible": false , "aTargets": [19]},
								{"sName" : "table.a.EVENTTIMESTAMP" , "bVisible": false , "aTargets": [20]},
								{"sName" : "table.a.RATED" , "bVisible": false , "aTargets": [21]},
								{"sName" : "table.a.AUTHORITATIVE" , "bVisible": false , "aTargets": [22]},
								{"sName" : "table.b.userId buid", "bVisible": false, "aTargets": [23]},
								{"sName" : "table.a.ECI", "bVisible": false, "aTargets": [24],
									"fnRender": function ( oObj ) {
										return getBaseStationName(oObj.aData[24]) ;
									}
								},
								{"sName" : "table.a.serviceidentifier", "bVisible": false, "aTargets": [25]},
								{"sName" : "table.a.ratinggroupidentifier", "bVisible": false, "aTargets": [26]},
								{"sName" : "table.a.rerated", "bVisible": false, "aTargets": [27],
								"fnRender": function ( oObj ) {
									if(oObj.aData[27]==1){
										return "True";
									}else{
										return "False";
									}
								}
								},
								{"sName" : "table.a.applicationId", "bVisible": false, "aTargets": [28]},
								{"sName" : "table.a.connectFee", "bVisible": false, "aTargets": [29]},			
								{"sName" : "table.a.customField1", "bVisible": false, "aTargets": [30]},
								{"sName" : "table.a.customField2", "bVisible": false, "aTargets": [31]},
								{"sName" : "table.a.customField3", "bVisible": false, "aTargets": [32]},
								{"sName" : "table.a.customField4", "bVisible": false, "aTargets": [33]},
								{"sName" : "table.a.customField5", "bVisible": false, "aTargets": [34]},
								{"sName" : "table.a.customField6", "bVisible": false, "aTargets": [35]},
								{"sName" : "table.a.customField7", "bVisible": false, "aTargets": [36]},
								{"sName" : "table.a.customField8", "bVisible": false, "aTargets": [37]},
								{"sName" : "table.a.customField9", "bVisible": false, "aTargets": [38]},
								{"sName" : "table.a.customField10", "bVisible": false, "aTargets": [39]},
								{"sName" : "table.a.sharedBankDeducted", "bVisible": false, "aTargets": [40], 
									"fnRender": function ( oObj ) {
										return showBanksDeducted(oObj.aData[40]);
									} 
								},
								{"sName" : "table.a.acctinputoctets", "bVisible": false, "bSortable": false , "aTargets": [41], 
									"fnRender": function ( oObj ) {
										return convertSmallUnitToBigUnit("DataVolume", oObj.aData[41]);
									} 
								},
								{"sName" : "table.a.acctoutputoctets oc1", "bVisible": false, "bSortable": true , "aTargets": [42], 
									"fnRender": function ( oObj ) {
										return convertSmallUnitToBigUnit("DataVolume", oObj.aData[42]);
									} 
								},
								{"sName" : "table.a.originhost", "bVisible": false, "aTargets": [43]},
								{"sName" : "table.a.originrealm", "bVisible": false, "aTargets": [44]},
								{"sName" : "table.a.destinationhost", "bVisible": false, "aTargets": [45]},
								{"sName" : "table.a.destinationrealm", "bVisible": false, "aTargets": [46]}
				     		]
		});
	});
var column = 0;
</script>
<form id="alepo-accountingSummarylog-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">
	<div class="actions">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');" />
	</div>
	<br/>
	<table id="alepo-accountingSummarylog-table" class="display">
		<thead>
		
			<tr class="portlet-section-header results-header">
				<TH></TH>
				<th><liferay-ui:message key="SUBSCRIBERID" /></th>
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
				<th><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></th>				
				<th><liferay-ui:message key="BASE_STATION_ID" /></th>
				<th><liferay-ui:message key="SERVICE_IDENTIFIER" /></th>
				<th><liferay-ui:message key="RATING_GROUP_IDENTIFIER" /></th>
				<th><liferay-ui:message key="RATED" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_APPLICATION_ID" /></th>
				<th><liferay-ui:message key="CONNECTFEE" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO1" /></th>
				<th><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO2" /></th>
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
	    	</tr>
		</thead>
		<tbody>
			<tr class="odd">
				<td colspan="60" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</form>
