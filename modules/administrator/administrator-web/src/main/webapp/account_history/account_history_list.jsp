<%@ include file="../init.jsp" %>
<%

    
	boolean isFromCust360 = false;
 
    if (request.getParameter("isFromCust360")!= null){
	       isFromCust360 = true;
	}
	
	PortletURL editURL = renderResponse.createRenderURL(); 
    editURL.setParameter("struts_action",  "/ase/accounthistory_action"); 
    editURL.setParameter("CMD", "event"); 
	editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    editURL.setParameter("recId", "recId_value");
    
    PortletURL summaryURL = renderResponse.createRenderURL(); 
    summaryURL.setParameter("struts_action",  "/ase/accounthistory_action"); 
    summaryURL.setParameter("CMD", "summary"); 
	summaryURL.setWindowState(LiferayWindowState.POP_UP);
    summaryURL.setParameter("recId", "recId_value");
    
    ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	if(!isFromCust360){
		resourceURL.setParameter("queryId", "accounthistory_active.list");
	}
	else
	{
		resourceURL.setParameter("queryId", "accounthistory_user.list");
	}
 %>
 <script type="text/javascript">
function opRenderURL(dataValue)
	{
		var renderURL = '<%=editURL.toString()%>';
		renderURL.replace("recId_value", dataValue);
		var popup_url=renderURL.replace("recId_value", dataValue);
		var return_url = 'onclick="modalPopup(\'Details\',\'' + popup_url + '\' )"';
		return "<a href='javascript:;;' "+return_url +"> Edit </a>";
	}
function returnRenderURL(dataId,textValue)
{
	var renderURL = '<%=summaryURL.toString()%>';
	renderURL.replace("recId_value", dataId);
	var popup_url=renderURL.replace("recId_value", dataId);
	var return_url = 'onclick="modalPopup(\'View Text\',\'' + popup_url + '\' )"';
	return "<div style='max-width:100px; word-wrap: break-word;'><a href='javascript:;;' "+return_url +">"+ textValue + "</a></div>";
}
</script>
<script>	
		function fnFormatOperationHistoryActiveDetails (aData )
		{
			var sOut = '';
			sOut += '<table class="taglib-search-iterator" width="90%">';
			sOut += '<tr>';			
			sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_TEXT" /></label></td><td >' + $(aData[3]).html(); + '</td>';
			sOut += '</tr>';
			sOut += '<tr>';
			sOut += '<td width="5%" ><label><liferay-ui:message key="ACC_HISTORY_EVENT" /></label></td><td >' + aData[4] + '</td>';
			sOut += '</tr>';	
			sOut += '<tr>';
			sOut += '<td width="5%" ><label><liferay-ui:message key="Command" /></label></td><td >' + aData[5] + '</td>';
			sOut += '</tr>';		
			sOut += '<tr>';
			sOut += '<td width="5%"><label><liferay-ui:message key="COMMENTS" /></label></td><td >' + $(aData[8]).html(); + '</td>';
			sOut += '</tr>';				
			sOut += '</table>';
			return sOut;
		}
		
		
		var oTablehistoryLog;
		
		function operationHistoryActiveDetails(id) 
		{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    /* This row is already open - close it */
		    id.src = "/wintersky-theme/images/ase/plus.png";
		    oTablehistoryLog.fnClose( nTr );
		}
		else
		{
		   /* Open this row */
		   id.src = "/wintersky-theme/images/ase/minus.png";
		   var aData = oTablehistoryLog.fnGetData( nTr );
		   oTablehistoryLog.fnOpen( nTr, fnFormatOperationHistoryActiveDetails(aData), 'details');
		}
		}

	var oTablehistoryLog;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = '/wintersky-theme/javascript/ase/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablehistoryLog = jQuery('#alepo-usershistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"bFilter": false,			
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search  = validateAndGetSearchData('searchAccountHistory','fromDateCheck','toDateCheck','10');                 
				aoData.push( 
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "DISPLAY_ALL", 		"value": false}
						);
				jQuery.getJSON( sSource, aoData, function (json) {
					if (json.iTotalDisplayRecords == 0){
						showSearch('#searchAccountHistory','.alepo-accounthistory-list');
					}
					else{
						hideSearch('#searchAccountHistory','.alepo-accounthistory-list');
					}
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 9, "desc" ]],			
			"aoColumnDefs": [
								{"sName" : "details",
									"fnRender": function ( oObj ) {
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="operationHistoryActiveDetails(this)">';
									}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
								},
								<%if(isFromCust360){%>
									{"sName" : "CustomerID" , "bVisible": false, "bSortable": true,  "aTargets": [1],
										"fnRender": function ( oObj ) {										
											return '';
										}
									}
								<%}else{%>
									{"sName" : "table.users.userId" , "bVisible": true, "bSortable": true,  "aTargets": [1],
											"fnRender": function ( oObj ) {
												if (oObj.aData[1].length == 0){
													return '[UserIndex:' + oObj.aData[14]  + ']';
												}
												return oObj.aData[1];
										  }
									}
								<%}%>
								,
								{"sName" : "[d]table.operationshistory.eventdate", "bVisible": true, "bSortable": true,  "aTargets": [2],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[2]);
									}
								
								},
								{"sName" : "table.operationshistory.UPDATESUMMARY" ,"bVisible": false, "bSortable": false,  "aTargets": [3],
										"fnRender": function ( oObj ) {
											return returnRenderURL(oObj.aData[9],oObj.aData[3]);
										}
									},
								{"sName" : "table.OPERATIONSEVENT.displayeventname", "bVisible": true, "bSortable": false,  "aTargets": [4],
									"fnRender": function ( oObj ) {
										return oObj.aData[4]+' ['+oObj.aData[5]+']';
									}
								
								},
								{"sName" : "table.OPERATIONSEVENT.commandname", "bVisible": false, "bSortable": false,  "aTargets": [5]},
								{"sName" : "table.operationshistory.SOURCE", "bVisible": true, "bSortable": false,  "aTargets": [6]},
								{"sName" : "table.operationshistory.OPERATORID" , "bVisible": true, "bSortable": false,  "aTargets": [7]},
								{"sName" : "table.operationshistory.COMMENTS" , "bVisible": false, "bSortable": false, "aTargets": [8],
									"fnRender": function ( oObj ) {
										return '<div style="max-width:100px; word-wrap: break-word;">' + 
											oObj.aData[8].replace(".0","") +
											'</div>';
									}
								},
         						{"sName" : "table.operationshistory.EVENTLOGINDEX" ,  "aTargets": [9], "bVisible": false, "bSortable": false},
         						{"sName" : "table.operationshistory.userIndex" , "bVisible": false, "bSortable": false,  "aTargets": [10]},
         						{"sName" : "[ip]table.operationshistory.sourceIp" ,  "aTargets": [11], "bVisible": true, "bSortable": false},
         						{"sName" : "table.operationshistory.transactionId" ,  "aTargets": [12], "bVisible": false, "bSortable": false},
         						{"sName" : "table.operationshistory.instanceId" ,  "aTargets": [13], "bVisible": false, "bSortable": false}
				     		]
		});
	});
</script>
<form class="alepo-accounthistory-list">
<fieldset>
<legend> <liferay-ui:message key="ACCOUNT_HISTORY_LIST"/> </legend>
<div class="actions">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchAccountHistory','.alepo-accounthistory-list');" />
</div>
<br/>
<table id="alepo-usershistory-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th></th>
			<th >
				<liferay-ui:message key="USER_ID" />  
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
				<liferay-ui:message key="USER_INDEX" />  
			</th>
			<th ><liferay-ui:message key="IP_ADDRESS" /></th>
			<th ><liferay-ui:message key="operationshistory_transactionId" /></th>
			<th ><liferay-ui:message key="operationshistory_instanceId" /></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="13" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
</fieldset>
</form>