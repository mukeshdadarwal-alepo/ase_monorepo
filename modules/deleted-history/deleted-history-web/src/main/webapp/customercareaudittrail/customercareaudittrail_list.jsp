<%@ include file="../init.jsp" %>

<%
ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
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
										return toDateTimeFormat(row[2]);
									}
								
								},
								{"sName" : "table.operationshistory.UPDATESUMMARY" ,"bVisible": false, "bSortable": false,  "aTargets": [3],
										"fnRender": function ( oObj ) {
											return '<div style="width:100px; word-wrap: break-word;">' + 
														row[3].replace(".0","") +
													'</div>';
										}
									},
								{"sName" : "table.OPERATIONSEVENT.displayeventname", "bVisible": true, "bSortable": false,  "aTargets": [4],
									"fnRender": function ( oObj ) {
										return row[4]+' ['+row[5]+']';
									}
								
								},
								{"sName" : "table.OPERATIONSEVENT.commandname", "bVisible": false, "bSortable": false,  "aTargets": [5]},
								{"sName" : "table.operationshistory.SOURCE", "bVisible": true, "bSortable": false,  "aTargets": [6]},
								{"sName" : "table.operationshistory.OPERATORID" , "bVisible": true, "bSortable": false,  "aTargets": [7]},
								{"sName" : "table.operationshistory.COMMENTS" , "bVisible": false, "bSortable": false, "aTargets": [8],
									"fnRender": function ( oObj ) {
										return '<div style="max-width:100px; word-wrap: break-word;">' + 
											row[8].replace(".0","") +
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
<div class="card">
    <h4 class="alepo-card-header generic-text-color"> <liferay-ui:message key="DELETED_ACCOUNT_HISTORY_LIST"/> </h4>
    <div class="alepo-card-body">
        <div class="actions alepo-card-footer p-3 mx-2">
            <input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchAccountHistory','.alepo-accounthistory-list');" />
        </div>
        <br/>
        <div id="alepo-usershistory-deleted-users-table" class="display row px-4">
            <div class="col-md-6 pb-2">
                <div class="portlet-section-header results-header row">
                    <div class="row"></div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_USERID" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_TIMESTAMP" />
                    </div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_TEXT" />
                    </div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_EVENT" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="Command" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_SOURCE" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="ACC_HISTORY_WHO" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="COMMENTS" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="id" />  
                    </div>
                    <div class="row">
                        <liferay-ui:message key="LAST_NAME" />  
                    </div>
                    <div class="row"><liferay-ui:message key="IP_ADDRESS" /></div>
                </div>
            </div>
            <div class="col-md-6 pb-2">
                <div class="row">
                    <div colspan="11" class="dataTables_empty row">Loading data from server</div>
                </div>
            </div>
        </div>
    </div>
</div>