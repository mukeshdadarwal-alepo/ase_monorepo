<%@ include file="../init.jsp"%>

   
<script type="text/javascript">
	function fnFormatSessionDetails (aData)
	{
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='90%'>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_USER_ID' /></label></td><td>" + aData[1] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_TYPE' /></label></td><td>" + aData[2] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='SUBSCRIPTION_IDENTIFIER' /></label></td><td>" + aData[3] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_LOGIN_TIME' /></label></td><td>" + aData[4] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_DATE' /></label></td><td>" + aData[5] + "</td>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='sessionCalls_eventType' /></label></td><td>" + aData[6] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLED_STATION_ID' /></label></td><td>" + aData[7] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ACCT_SESSION_TIME' /></label></td><td>" + aData[8] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='a_accttotaloctets' /></label></td><td>" + aData[9] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Total_Call_Duration' /></label></td><td>" + aData[10] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='BANKDEDUCTED' /></label></td><td>" + aData[11] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CHARGE' /></label></td><td>" + aData[12] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";
		sOut += "<td width='5%'><label><liferay-ui:message key='CHARGE_LABEL' /></label></td><td>" + aData[13] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO1' /></label></td><td>" + aData[14] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO2' /></label></td><td>" + aData[15] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO3' /></label></td><td>" + aData[16] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO4' /></label></td><td>" + aData[17] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO5' /></label></td><td>" + aData[18] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO6' /></label></td><td>" + aData[19] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO7' /></label></td><td>" + aData[20] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO8' /></label></td><td>" + aData[21] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO9' /></label></td><td>" + aData[22] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CUSTOMINFO10' /></label></td><td>" + aData[23] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField1' /></label></td><td>" + aData[24] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField2' /></label></td><td>" + aData[25] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField3' /></label></td><td>" + aData[26] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField4' /></label></td><td>" + aData[27] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField5' /></label></td><td>" + aData[28] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField6' /></label></td><td>" + aData[29] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField7' /></label></td><td>" + aData[30] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField8' /></label></td><td>" + aData[31] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField9' /></label></td><td>" + aData[32] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom NumField10' /></label></td><td>" + aData[33] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date1' /></label></td><td>" + aData[34] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date2' /></label></td><td>" + aData[35] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date3' /></label></td><td>" + aData[36] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date4' /></label></td><td>" + aData[37] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='Custom Date5' /></label></td><td>" + aData[38] + "</td>";
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_ALEPOEDRID' /></label></td><td>" + aData[39] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
		sOut += "<td width='5%'><label><liferay-ui:message key='ACCOUNTING_LOG_CALLER_ID' /></label></td><td>" + aData[40] + "</td>";
		sOut += "</tr>";
		sOut += "<tr>";	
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
				{"sName" : "table.a.subscriberId buid", "bVisible": true, "bSortable": true,"aTargets": [1]},
				{"sName" : "table.a.SubscriptionType", "bVisible": true,"bSortable": false, "aTargets": [2]},
				{"sName" : "table.a.SubscriptionIdentifier", "bVisible": true,"bSortable": false, "aTargets": [3]},
			
				{"sName" : "[d]table.a.StartTime" , "bVisible": true  ,"bSortable": true,"aTargets": [4], 
					"fnRender": function ( oObj ) {
							return toDateTimeFormat(row[4]);
					} 
				},
				{"sName" : "table.a.EndTime" ,"bVisible": true ,"bSortable": true, "aTargets": [5] , 
					"fnRender": function ( oObj ){
							return toDateTimeFormat(row[5]);
					} 
				},
				{"sName" : "table.a.EventType" , "bVisible": true ,"bSortable": false,  "aTargets": [6]},
				{"sName" : "table.a.CalledStationId" , "bVisible": false ,"bSortable": false,  "aTargets": [7]},
				{"sName" : "table.a.SessionDuration" , "bVisible": false ,"bSortable": true,  "aTargets": [8]},
				{"sName" : "table.a.TotalUsage" , "bVisible": true ,"bSortable": true,  "aTargets": [9]},
				{"sName" : "table.a.CallDuration" , "bVisible": true ,"bSortable": false ,  "aTargets": [10]},
				{"sName" : "table.a.BankDeducted" , "bVisible": false ,"bSortable": false,  "aTargets": [11]},
				{"sName" : "table.a.UnitCharges" , "bVisible": true ,"bSortable": false,  "aTargets": [12]},
				{"sName" : "table.a.ChargeLabel" , "bVisible": false ,"bSortable": false,  "aTargets": [13]},
				{"sName" : "table.a.CustomField1" , "bVisible": false ,"bSortable": false,  "aTargets": [14]},
				{"sName" : "table.a.CustomField2" , "bVisible": false ,"bSortable": false,  "aTargets": [15]},
				{"sName" : "table.a.CustomField3" , "bVisible": false ,"bSortable": false,  "aTargets": [16]},
				{"sName" : "table.a.CustomField4" , "bVisible": false ,"bSortable": false,  "aTargets": [17]},
				{"sName" : "table.a.CustomField5" , "bVisible": false ,"bSortable": false,  "aTargets": [18]},
				{"sName" : "table.a.CustomField6" , "bVisible": false ,"bSortable": false,  "aTargets": [19]},
				{"sName" : "table.a.CustomField7" , "bVisible": false ,"bSortable": false,  "aTargets": [20]},
				{"sName" : "table.a.CustomField8" , "bVisible": false ,"bSortable": false,  "aTargets": [21]},
				{"sName" : "table.a.CustomField9" , "bVisible": false ,"bSortable": false,  "aTargets": [22]},
				{"sName" : "table.a.CustomField10" , "bVisible": false ,"bSortable": false,  "aTargets": [23]},
				{"sName" : "table.a.CustomNumField1" , "bVisible": false ,"bSortable": false,  "aTargets": [24]},
				{"sName" : "table.a.CustomNumField2" , "bVisible": false ,"bSortable": false,  "aTargets": [25]},
				{"sName" : "table.a.CustomNumField3" , "bVisible": false ,"bSortable": false,  "aTargets": [26]},
				{"sName" : "table.a.CustomNumField4" , "bVisible": false ,"bSortable": false,  "aTargets": [27]},
				{"sName" : "table.a.CustomNumField5" , "bVisible": false ,"bSortable": false,  "aTargets": [28]},
				{"sName" : "table.a.CustomNumField6" , "bVisible": false ,"bSortable": false,  "aTargets": [29]},
				{"sName" : "table.a.CustomNumField7" , "bVisible": false ,"bSortable": false,  "aTargets": [30]},
				{"sName" : "table.a.CustomNumField8" , "bVisible": false ,"bSortable": false,  "aTargets": [31]},
				{"sName" : "table.a.CustomNumField9" , "bVisible": false ,"bSortable": false,  "aTargets": [32]},
				{"sName" : "table.a.CustomNumField10" , "bVisible": false ,"bSortable": false,  "aTargets": [33]},
				{"sName" : "table.a.CustomDate1" , "bVisible": false ,"bSortable": false,  "aTargets": [34]},
				{"sName" : "table.a.CustomDate2" , "bVisible": false ,"bSortable": false,  "aTargets": [35]},
				{"sName" : "table.a.CustomDate3" , "bVisible": false ,"bSortable": false,  "aTargets": [36]},
				{"sName" : "table.a.CustomDate4" , "bVisible": false ,"bSortable": false,  "aTargets": [37]},
				{"sName" : "table.a.CustomDate5" , "bVisible": false ,"bSortable": false,  "aTargets": [38]},
				{"sName" : "table.a.ALEPOEDRID" , "bVisible": false , "bSortable": false, "aTargets": [39]},
				{"sName" : "table.a.PARENTSESSIONID" , "bVisible": false , "bSortable": false, "aTargets": [40]}
     		]
		});
	});
</script>
<div class="card">
	<form id="alepo-accountingSummarylog-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
		<div class="alepo-card-body">
			<div class="actions alepo-card-footer p-3 mx-2">
				<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');" />
			</div>
			<br/>
			<div id="alepo-accountingSummarylog-table" class="display row px-4">
				<div>
					<div class="col-md-6 pb-2">
						<div class="row"></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_USER_ID" /></div>
						<div class="row"><liferay-ui:message key="SUBSCRIPTION_TYPE" /></div>
						<div class="row"><liferay-ui:message key="SUBSCRIPTION_IDENTIFIER" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_LOGIN_TIME"/></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE"/></div>
						<div class="row"><liferay-ui:message key="sessionCalls_eventType"/></div>
				    	<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CALLED_STATION_ID"/></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_ACCT_SESSION_TIME"/></div>
				    	<div class="row"><liferay-ui:message key="a_accttotaloctets" /></div>
				    	<div class="row"><liferay-ui:message key="Total_Call_Duration"/></div>
				    	<div class="row"><liferay-ui:message key="BANKDEDUCTED" /></div>
				    	<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CHARGE"/></div>
						<div class="row"><liferay-ui:message key="CHARGE_LABEL" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO1" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO2" /></div>				
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO3" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO4" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO5" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO6" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO7" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO8" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO9" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CUSTOMINFO10" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField1" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField2" /></div>				
						<div class="row"><liferay-ui:message key="Custom NumField3" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField4" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField5" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField6" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField7" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField8" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField9" /></div>
						<div class="row"><liferay-ui:message key="Custom NumField10" /></div>
						<div class="row"><liferay-ui:message key="Custom Date1" /></div>
						<div class="row"><liferay-ui:message key="Custom Date2" /></div>
						<div class="row"><liferay-ui:message key="Custom Date3" /></div>
						<div class="row"><liferay-ui:message key="Custom Date4" /></div>
						<div class="row"><liferay-ui:message key="Custom Date5" /></div>
				    	<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_ALEPOEDRID" /></div>
						<div class="row"><liferay-ui:message key="ACCOUNTING_LOG_CALLER_ID"/></div>
			    	</div>
				</div>
				<div>
					<div class="col-md-6 pb-2">
						<div class="row" colspan="30" class="dataTables_empty">Loading data from server</div>
					</div>
				</div>
			</div>
		</div>
	</form>
</div>