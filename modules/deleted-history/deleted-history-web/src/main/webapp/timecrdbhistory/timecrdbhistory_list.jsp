

<%@include file="../init.jsp" %>

<%
	int countColumn = 0;
	int countColumns = 1;
%>

<script type="text/javascript">	
	function getIndex(columns, column, index)
	{
		var returnindex = index - (parseInt(columns) - parseInt(column));
		return returnindex;
	}
	
	var oTableTimeCrDbHistoryDetails;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		$(".search-button").hide();
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableTimeCrDbHistoryDetails = jQuery('#alepo-timecrdbhistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
					{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
  					{ "name": "queryId",			"value": "deletedhistory.timecdr"},
					{ "name": "searchColumns", 		"value": searchColumns},
					{ "name": "searchValues", 		"value": searchValues},
					{ "name": "searchConditions", 	"value": searchConditions}
				);
				jQuery.getJSON( sSource, aoData, function (json) 
				{ 
					fnCallback(json)
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc"]],
			"aoColumnDefs": [
				<%if(isShowable("historydate")){%>{"sName" : "table.a.historydate", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 0)]);
					}
				},<%}countColumns++;%>
				<%if(isShowable("userid")){%>{"sName" : "table.b.userid", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("createdate")){%>{"sName" : "table.a.adjustedonDate", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 2)]);
					}
				},<%}countColumns++;%>
				<%if(isShowable("type")){%>{"sName" : "table.a.transactionType" , "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						if(parseInt(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 3)]) == 1)
						{
							return "Credit";
						}
						return "Debit";
					}
				},<%}countColumns++;%>
				<%if(isShowable("days")){%>{"sName" : "table.a.days", "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("months")){%>{"sName" : "table.a.months" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("minutes")){%>{"sName" : "table.a.minutes" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("userCategory")){%>{"sName" : "table.s.configvalue", "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("userIndex")){%>{"sName" : "table.b.userIndex", "bVisible": false, "bSortable": true ,"aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("adminUser")){%>{"sName" : "table.a.adminUser", "bVisible": false, "bSortable": true ,"aTargets": [<%=countColumn++%>]}<%}countColumns++;%>
     		]
		});
	});
</script>
<div class="card">
	<div class="alepo-card-body">
		<div class="actions alepo-card-footer p-3 mx-2">
			<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchtimecrdbHistory','#alepo-timecrdbhistory-list');" />
		</div>
		<div id="alepo-timecrdbhistory-table" class="display row px-4">
		<div>
			<div class="col-md-6 pb-2 portlet-section-header results-header">
				<%if(isShowable("historydate")){%><div class="row"><liferay-ui:message key="HISTORY_DATE" /></div><% } %>
				<%if(isShowable("userid")){%><div class="row"><liferay-ui:message key="USER_ID" /></div><% } %>
				<%if(isShowable("createdate")){%><div class="row"><liferay-ui:message key="ADJUSTMENT_DATE" /></div> <% } %>
				<%if(isShowable("type")){%><div class="row"><liferay-ui:message key="TRANSACTION_TYPE" /></div> <% } %> 
				<%if(isShowable("days")){%><div class="row"><liferay-ui:message key="DAYS" /></div> <% } %>
				<%if(isShowable("months")){%><div class="row"><liferay-ui:message key="MONTHS" /></div> <% } %> 
				<%if(isShowable("minutes")){%><div class="row"><liferay-ui:message key="MINUTES" /></div> <% } %>
				<%if(isShowable("userCategory")){%><div class="row"><liferay-ui:message key="CUSTOMER_TYPE" /></div> <% } %>
				<%if(isShowable("userIndex")){%><div class="row"><liferay-ui:message key="USER_INDEX" /></div> <% } %>
				<%if(isShowable("adminUser")){%><div class="row"><liferay-ui:message key="CREATOR" /></div> <% } %>
			</div>
		</div>
		<div>
			<div class="col-md-6 pb-2">
				<div colspan="4" class="dataTables_empty row">Loading data from server</div>
			</div>
		</div>
		</div>
	</div>
</div>