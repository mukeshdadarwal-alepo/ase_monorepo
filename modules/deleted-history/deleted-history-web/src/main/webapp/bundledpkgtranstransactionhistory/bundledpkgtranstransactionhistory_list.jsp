<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp" %>
<script>	
	var oTableBundledPkgTransHistory;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = '<%=ctxPath%>/html/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableBundledPkgTransHistory = jQuery('#alepo-bundledpkgtranshistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "deletedhistory.bundledpkgtransactions"},
   						{ "name": "ADD_NO_SELECT",		"value": "ADD_NO_SELECT"},
						{ "name": "searchColumns", 		"value": searchColumns},
						{ "name": "searchValues", 		"value": searchValues},
						{ "name": "searchConditions", 	"value": searchConditions}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.b.UserId", "bVisible": true, "bSortable": true,  "aTargets": [0]},
								{"sName" : "table.a.purchaseDate", "bVisible": true, "bSortable": true ,"aTargets": [ 1 ],
									"fnRender": function ( oObj ) {
										return removeLastZeroOfDate(oObj.aData[1]);
									}
								
								},
								{"sName" : "table.c.bundledName", "bVisible": true, "bSortable": true,  "aTargets": [2]},
								{"sName" : "table.a.purchaseAttempt" , "bVisible": true, "bSortable": true,  "aTargets": [3]},
								{"sName" : "table.a.provScriptResult", "bVisible": true, "bSortable": true,  "aTargets": [4],
									"fnRender": function ( oObj ) {									
										if(parseInt(oObj.aData[4])==0){
											return "Success";
										}
											return "Failed";
										}
								},
								{"sName" : "table.a.provScriptMessage" ,"bVisible": true, "bSortable": true,  "aTargets": [5]}							
				     		]
		});
	});
	
</script>
<table id="alepo-bundledpkgtranshistory-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="USER_ID" /></th> 
			<th><liferay-ui:message key="PURCHASE_DATE" /></th> 
			<th><liferay-ui:message key="BUNDLE_PACKAGE_NAME" /></th> 
			<th><liferay-ui:message key="POST_PURCHASE_ACTION" /></th> 
			<th><liferay-ui:message key="STATUS" /></th>
			<th><liferay-ui:message key="REMARK" /></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="4" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
</table>
