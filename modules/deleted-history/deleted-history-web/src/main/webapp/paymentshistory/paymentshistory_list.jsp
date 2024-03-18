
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
										return toDateTimeFormat(row[1]);
									}
								},
								{"sName" : "table.b.UserId", "bVisible": true, "bSortable": true,  "aTargets": [2]},
								{"sName" : "[d]table.a.createDate" , "bVisible": true, "bSortable": true,  "aTargets": [3],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(row[3]);
									}
								
								},
								{"sName" : "table.ud.firstName" ,"bVisible": true, "bSortable": true,  "aTargets": [4],
								"fnRender": function ( oObj ) {
										return row[4] + " " + row[5];
									}},
								{"sName" : "table.ud.lastName" ,"bVisible": false, "bSortable": true,  "aTargets": [5]},
								{"sName" : "table.a.amount", "bVisible": true, "bSortable": true,  "aTargets": [6]},
								{"sName" : "table.s.configvalue" ,"bVisible": true, "bSortable": true,  "aTargets": [7]},
								{"sName" : "table.b.userIndex" ,"bVisible": false, "bSortable": true,  "aTargets": [8]}							
				     		]
		});
	});
	
</script>
<div class="card">
	<form id="alepo-paymentshistory-list" name="<portlet:namespace/>fm" action="" method="post">
		<div class="alepo-card-body">
			<div class="actions alepo-card-footer p-3 mx-2">
				<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchpaymentsHistory','#alepo-paymentshistory-list');" />
			</div>
			<div id="alepo-paymentshistory-table" class="display row px-4">
				<div>
					<div class="col-md-6 pb-2 portlet-section-header results-header">
						<div class="row"><liferay-ui:message key="PAYMENT_NUMBER" /></div>
						<div class="row"><liferay-ui:message key="HISTORY_DATE" /></div> 
						<div class="row"><liferay-ui:message key="USER_ID" /></div> 
						<div class="row"><liferay-ui:message key="PAYMENTS_DATE" /></div> 
						<div class="row"><liferay-ui:message key="CUSTOMER_NAME" /></div>
						<div class="row"><liferay-ui:message key="LAST_NAME" /></div>
						<div class="row"><liferay-ui:message key="INVOIVE_AMOUNT" /></div>
						<div class="row"><liferay-ui:message key="CUSTOMER_TYPE" /></div>	
						<div class="row"><liferay-ui:message key="USER_INDEX" /></div>		
					</div>
				</div>
				<div>
					<div class="col-md-6 pb-2">
						<div class="row" colspan="4" class="dataTables_empty">Loading data from server</div>
					</div>
				</div>
			</div>
		</div>
	</form>
</div>