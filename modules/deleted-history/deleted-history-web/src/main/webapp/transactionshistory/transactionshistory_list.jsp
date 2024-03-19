





<%@include file="../init.jsp"%>

<% 
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL3.setParameter("mvcPath", "/history/invoiceview_action");
	renderURL3.setParameter("CMD", "detail");
	renderURL3.setParameter("createDate", "create_date_value");		 			  
	renderURL3.setParameter("invoiceNumber", "reference_number");
	renderURL3.setWindowState(LiferayWindowState.POP_UP); 
	
	PortletURL renderURL4 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL4.setParameter("mvcPath", "/history/invoiceview_action");
	renderURL4.setParameter("CMD", "viewpayment");
	renderURL4.setParameter("recId", "reference_number");
	renderURL4.setParameter("historyDate", "history_date_value");
	renderURL4.setWindowState(LiferayWindowState.POP_UP);
	int countColumn = 0;
    int countColumns = 1;
%>

<script type="text/javascript">
	function openInvoicePopUp(cDate, rNo)
	{
		var arr = cDate.split("/");
		cDate = arr[0] + "-" + arr[1] + "-" + arr[2];
		
		var d1 = Date.parse(cDate);
		var displayDateFormat1 = new SimpleDateFormat('yyyy-MM-dd');
		var dateConverted = displayDateFormat1.format(d1);
		var renderUrl = "<%=renderURL3%>";
		renderUrl = renderUrl.replace("create_date_value", dateConverted);
		renderUrl = renderUrl.replace("reference_number", rNo);
		window.open(renderUrl, '', 'height=800,width=600');
	}
	
	function openPaymentPopUpTemp(hDate, hTime, rNo)
	{
		var renderUrl = "<%=renderURL4%>";
		renderUrl = renderUrl.replace("reference_number", rNo);
		renderUrl = renderUrl.replace("history_date_value", hDate+" "+hTime);
		window.open(renderUrl, '','height=350,width=600');
	}
	
	function openPaymentPopUp(hDate, rNo)
	{
		var renderUrl = "<%=renderURL4%>";
		renderUrl = renderUrl.replace("reference_number",rNo);
		var arr = hDate.split("/");
		hDate = arr[0] + "-" + arr[1] + "-" + arr[2] + " " + arr[3];
		renderUrl = renderUrl.replace("history_date_value", hDate);
		window.open(renderUrl, '', 'height=350,width=600');
	}
	
	function getIndex(columns, column, index)
	{
		var returnindex = index - (parseInt(columns) - parseInt(column));
		return returnindex;
	}

	var oTableTransactionsHistoryDetails;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() 
	{
		$(".search-button").hide();
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableTransactionsHistoryDetails = jQuery('#alepo-transactionhistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) 
			{
				aoData.push( 
					{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
  					{ "name": "queryId",			"value": "deletedhistory.transactions."+$('[name=queryType]').val()},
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
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
				{"sName" : "[d]table.a.historydate", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.transtype", "bVisible": false, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.b.userid uid1", "bVisible": true, "bSortable": false , "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "[d]table.a.createdate", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.reference", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.total", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.b.userpaymentbalance", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.b.userindex", "bVisible": false, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.s.configvalue", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.transtype", "bVisible": true, "bSortable": true, "aTargets": [<%=countColumn++%>],
					"fnRender": function(oObj)
					{
						if(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 10)] == 1)
						{
							return "Invoice";
						}
						else if(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 10)] == 2)
						{
							return "Payment";
						}					
					}
				}<%countColumns++;%>
			]
		});
	});
</script>
<div class="card">
	<h4 class="alepo-card-header generic-text-color"><legend></legend></h4>
	<div class="alepo-card-body">
		<div class="actions alepo-card-footer p-3 mx-2">
			<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchTransactionsHistory','#alepo-transactionhistory-list');" />
		</div>
		<div id="alepo-transactionhistory-table" class="display row px-4">
		<thead>
			<div class="portlet-section-header results-header col-md-6 pb-2">
				<div><liferay-ui:message key="HISTORY_DATE" /></div> 
				<div><liferay-ui:message key="TRANSACTION_TYPE" /></div>
				<div><liferay-ui:message key="USER_ID" /></div>
				<div><liferay-ui:message key="ADJUSTMENT_DATE" /></div>
				<div><liferay-ui:message key="REFERENCE" /></div>
				<div><liferay-ui:message key="AMOUNT" /></div>
				<div><liferay-ui:message key="BALANCE" /></div>
				<div><liferay-ui:message key="USER_INDEX" /></div>
				<div><liferay-ui:message key="CUSTOMER_TYPE" /></div>
				<div><liferay-ui:message key="TRANSACTION_TYPE" /></div>
			</div>
		</thead>
		<tbody>
			<div class="col-md-6 pb-2">
				<div colspan="8" class="dataTables_empty row">Loading data from server</div>
			</div>
		</tbody>
		</div>
	</div>
</div>