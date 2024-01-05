<%@ include file="../init.jsp" %>

<%
ResourceURL resourceURL = renderResponse.createResourceURL();
resourceURL.setParameter("BLOCK_MODE", "true");
resourceURL.setParameter("queryId", "accounthistory_deleted.list");

%>
<script>	

	function fnFormatOperationHistoryDeletedDetails (aData )
	{
		var sOut = '';
		sOut += '<table class="taglib-search-iterator" width="90%">';
		sOut += '<tr>';			
		sOut += '<td width="5%"><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + $(aData[3]).html(); + '</td>';
		sOut += '</tr>';
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData[4] + '</td>';
		sOut += '</tr>';	
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="Command" /></label></td><td >' + aData[5] + '</td>';
		sOut += '</tr>';				
		sOut += '<tr>';
		sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + $(aData[8]).html(); + '</td>';
		sOut += '</tr>';				
		sOut += '</table>';
		return sOut;
	}
	
	
	var oTablehistoryDeletedLog;
	
	function operationHistoryDeletedDetails(id) 
	{
	var nTr = id.parentNode.parentNode;
	if ( id.src.match('minus') )
	{
	    /* This row is already open - close it */
	    id.src = "/wintersky-theme/images/ase/plus.png";
	    oTablehistoryDeletedLog.fnClose( nTr );
	}
	else
	{
	   /* Open this row */
	   id.src = "/wintersky-theme/images/ase/minus.png";
	   var aData = oTablehistoryDeletedLog.fnGetData( nTr );
	   oTablehistoryDeletedLog.fnOpen( nTr, fnFormatOperationHistoryDeletedDetails(aData), 'details');
	}
	}


	var oTablehistoryDeletedLog;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = '/wintersky-theme/javascript/ase/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablehistoryDeletedLog = jQuery('#alepo-usershistory-deleted-users-table').dataTable({
			"oColVis": {
                            "aiExclude": [6]
                     },
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = getSearchCriteria('searchAccountHistory');
				aoData.push( 
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 2, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="operationHistoryDeletedDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								{"sName" : "table.users.userId" , "bVisible": true, "bSortable": true,  "aTargets": [1]},
								{"sName" : "[d]table.operationshistory.eventdate", "bVisible": true, "bSortable": true,  "aTargets": [2],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[2]);
									}
								
								},
								{"sName" : "table.operationshistory.UPDATESUMMARY" ,"bVisible": false, "bSortable": false,  "aTargets": [3],
										"fnRender": function ( oObj ) {
											return '<div style="width:100px; word-wrap: break-word;">' + 
														oObj.aData[3].replace(".0","") +
													'</div>';
										}
									},
								{"sName" : "table.OPERATIONSEVENT.displayeventname", "bVisible": true, "bSortable": false,  "aTargets": [4],
									"fnRender": function ( oObj ) {
										return oObj.aData[4]+' ['+oObj.aData[5]+']';
									}
								
								},
								{"sName" : "table.OPERATIONSEVENT.commandname", "bVisible": false, "bSortable": false,  "aTargets": [5]},
								{"sName" : "table.operationshistory.SOURCE", "bVisible": false, "bSortable": false,  "aTargets": [6]},
								{"sName" : "table.operationshistory.OPERATORID" , "bVisible": true, "bSortable": false,  "aTargets": [7]},
								{"sName" : "table.operationshistory.COMMENTS" , "bVisible": false, "bSortable": false, "aTargets": [8],
									"fnRender": function ( oObj ) {
										return '<div style="max-width:100px; word-wrap: break-word;">' + 
											oObj.aData[8].replace(".0","") +
											'</div>';
									}
								},
								{"sName" : "table.operationshistory.EVENTLOGINDEX" ,  "bSortable": true,  "aTargets": [9], "bVisible": false},
								{"sName" : "table.USERDETAILS.lastname" ,  "bSortable": true,  "aTargets": [10], "bVisible": false},
								{"sName" : "[ip]table.operationshistory.sourceIp" ,  "aTargets": [11], "bVisible": true, "bSortable": false}
				     	]
		});
	});
</script>
<form class="alepo-accounthistory-list">
<fieldset>
<legend> <liferay-ui:message key="DELETED_ACCOUNT_HISTORY_LIST"/> </legend>
<div class="actions">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchAccountHistory','.alepo-accounthistory-list');" />
</div>
<br/>
<table id="alepo-usershistory-deleted-users-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th></th>
			<th >
				<liferay-ui:message key="ACC_HISTORY_USERID" />  
			</th>
			<th>
				<liferay-ui:message key="ACC_HISTORY_TIMESTAMP" />
			</th>
			<th>
				<liferay-ui:message key="ACC_HISTORY_TEXT" />
			</th>
			<th >
				<liferay-ui:message key="ACC_HISTORY_EVENT" />  
			</th>
			<th >
				<liferay-ui:message key="Command" />  
			</th>
			<th >
				<liferay-ui:message key="ACC_HISTORY_SOURCE" />  
			</th>
			<th >
				<liferay-ui:message key="ACC_HISTORY_WHO" />  
			</th>
			<th >
				<liferay-ui:message key="COMMENTS" />  
			</th>
			<th >
				<liferay-ui:message key="id" />  
			</th>
			<th >
				<liferay-ui:message key="LAST_NAME" />  
			</th>
			<th ><liferay-ui:message key="IP_ADDRESS" /></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="11" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</fieldset>
</form>