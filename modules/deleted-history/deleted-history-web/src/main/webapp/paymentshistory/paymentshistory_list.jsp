<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@ include file="../init.jsp" %>
<script>	
	var oTablePaymentsHistory;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		$(".search-button").hide();
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablePaymentsHistory = jQuery('#alepo-paymentshistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
   						{ "name": "queryId",			"value": "deletedhistory.paymentshistory.user"},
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
								{"sName" : "table.a.paymentNumber", "bVisible": false, "bSortable": true,  "aTargets": [0]},
								{"sName" : "[d]table.a.historydate", "bVisible": true, "bSortable": true,  "aTargets": [1],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[1]);
									}
								},
								{"sName" : "table.b.UserId", "bVisible": true, "bSortable": true,  "aTargets": [2]},
								{"sName" : "[d]table.a.createDate" , "bVisible": true, "bSortable": true,  "aTargets": [3],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[3]);
									}
								
								},
								{"sName" : "table.ud.firstName" ,"bVisible": true, "bSortable": true,  "aTargets": [4],
								"fnRender": function ( oObj ) {
										return oObj.aData[4] + " " + oObj.aData[5];
									}},
								{"sName" : "table.ud.lastName" ,"bVisible": false, "bSortable": true,  "aTargets": [5]},
								{"sName" : "table.a.amount", "bVisible": true, "bSortable": true,  "aTargets": [6]},
								{"sName" : "table.s.configvalue" ,"bVisible": true, "bSortable": true,  "aTargets": [7]},
								{"sName" : "table.b.userIndex" ,"bVisible": false, "bSortable": true,  "aTargets": [8]}							
				     		]
		});
	});
	
</script>
<form id="alepo-paymentshistory-list" name="<portlet:namespace/>fm" action="" method="post">
	<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchpaymentsHistory','#alepo-paymentshistory-list');" />
	</div>
	<table id="alepo-paymentshistory-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="PAYMENT_NUMBER" /></th>
			<th><liferay-ui:message key="HISTORY_DATE" /></th> 
			<th><liferay-ui:message key="USER_ID" /></th> 
			<th><liferay-ui:message key="PAYMENTS_DATE" /></th> 
			<th><liferay-ui:message key="CUSTOMER_NAME" /></th>
			<th><liferay-ui:message key="LAST_NAME" /></th>
			<th><liferay-ui:message key="INVOIVE_AMOUNT" /></th>
			<th><liferay-ui:message key="CUSTOMER_TYPE" /></th>	
			<th><liferay-ui:message key="USER_INDEX" /></th>		
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="4" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
	</table>
</form>