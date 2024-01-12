<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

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
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 0)]);
					}
				},<%}countColumns++;%>
				<%if(isShowable("userid")){%>{"sName" : "table.b.userid", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>]},<%}countColumns++;%>
				<%if(isShowable("createdate")){%>{"sName" : "table.a.adjustedonDate", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 2)]);
					}
				},<%}countColumns++;%>
				<%if(isShowable("type")){%>{"sName" : "table.a.transactionType" , "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						if(parseInt(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 3)]) == 1)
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
<form id="alepo-timecrdbhistory-list" name="<portlet:namespace/>fm" action="" method="post">
	<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchtimecrdbHistory','#alepo-timecrdbhistory-list');" />
	</div>
	<table id="alepo-timecrdbhistory-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<%if(isShowable("historydate")){%><th><liferay-ui:message key="HISTORY_DATE" /></th><% } %>
			<%if(isShowable("userid")){%><th><liferay-ui:message key="USER_ID" /></th><% } %>
			<%if(isShowable("createdate")){%><th><liferay-ui:message key="ADJUSTMENT_DATE" /></th> <% } %>
			<%if(isShowable("type")){%><th><liferay-ui:message key="TRANSACTION_TYPE" /></th> <% } %> 
			<%if(isShowable("days")){%><th><liferay-ui:message key="DAYS" /></th> <% } %>
			<%if(isShowable("months")){%><th><liferay-ui:message key="MONTHS" /></th> <% } %> 
			<%if(isShowable("minutes")){%><th><liferay-ui:message key="MINUTES" /></th> <% } %>
			<%if(isShowable("userCategory")){%><th><liferay-ui:message key="CUSTOMER_TYPE" /></th> <% } %>
			<%if(isShowable("userIndex")){%><th><liferay-ui:message key="USER_INDEX" /></th> <% } %>
			<%if(isShowable("adminUser")){%><th><liferay-ui:message key="CREATOR" /></th> <% } %>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="4" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
	</table>
</form>