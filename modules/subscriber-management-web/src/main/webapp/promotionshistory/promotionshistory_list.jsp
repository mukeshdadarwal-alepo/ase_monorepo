<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%
	String userIndex1 = (String)request.getAttribute("userIndex");
%>

<script type="text/javascript">	
	var oTablePromotionHistory;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() 
	{
		TableToolsInit.sSwfPath = '<%=ctxPath%>/html/media/swf/ZeroClipboard.swf';
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablePromotionHistory = jQuery('#alepo-promotionhistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) 
			{
				aoData.push( 
					{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
  					{ "name": "queryId",			"value": "offerpromotions.promotionhistory"},
  					{ "name": "appFilter",			"value": 'table.f.userIndex:' + '<%=userIndex1 %>'},
					{ "name": "searchColumns", 		"value": searchColumns},
					{ "name": "searchValues", 		"value": searchValues},
					{ "name": "searchConditions", 	"value": searchConditions}
				);
				jQuery.getJSON( sSource, aoData, function (json) 
				{ 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
				{"sName" : "table.f.userIndex", "bVisible": false, "bSortable": false,  "aTargets": [0]},
				{"sName" : "table.e.promotionalOfferName", "bVisible": true, "bSortable": true,  "aTargets": [1]},
				{"sName" : "table.e.offerDescription", "bVisible": true, "bSortable": true,  "aTargets": [2]},
				{"sName" : "table.e.products", "bVisible": true, "bSortable": true,  "aTargets": [3]},
				{"sName" : "table.f.priority", "bVisible": true, "bSortable": true,  "aTargets": [4]},
				{"sName" : "table.f.purchased", "bVisible": true, "bSortable": true,  "aTargets": [5],
					"fnRender": function ( oObj ) 
					{									
						if(parseInt(oObj.aData[5]) == 0)
						{
							return "No";
						}
						return "Yes";
					}
				},
				{"sName" : "[d]table.f.promotionOfferedDate", "bVisible": true, "bSortable": true ,"aTargets": [6],
					"fnRender": function ( oObj ) 
					{																		
						return toDateTimeFormat(oObj.aData[6]);
					}								
				},
				{"sName" : "table.e.promotionType", "bVisible": false, "bSortable": false,  "aTargets": [7]},
				{"sName" : "table.e.days" , "bVisible": false, "bSortable": false,  "aTargets": [8]},
				{"sName" : "table.e.months", "bVisible": false, "bSortable": false,  "aTargets": [9]},
				{"sName" : "table.e.minutes" ,"bVisible": false, "bSortable": false,  "aTargets": [10]}								
     		]
		});
	});
	
	function onSuccessExecute(data)
	{
		oTablePromotionHistory.fnDraw(true);
	}
</script>
<fieldset>
	<legend>
		<liferay-ui:message key="PROMOTION_HISTORY_LIST"/>
	</legend>
	<table id="alepo-promotionhistory-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="USER_INDEX" /></th>
				<th><liferay-ui:message key="OFFER_NAME" /></th>
				<th><liferay-ui:message key="DESCRIPTION" /></th>
				<th><liferay-ui:message key="PRODUCTS_ON_OFFER" /></th>
				<th><liferay-ui:message key="PRIORITY" /></th>
				<th><liferay-ui:message key="PURCHASED" /></th>
				<th><liferay-ui:message key="OFFERED_DATE" /></th>
				<th><liferay-ui:message key="TYPE" /></th> 
				<th><liferay-ui:message key="DAYS" /></th> 
				<th><liferay-ui:message key="MONTHS" /></th> 
				<th><liferay-ui:message key="MINUTES" /></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="4" class="dataTables_empty">Loading data from server</td>
			</tr>
		</tbody>
	</table>
</fieldset>