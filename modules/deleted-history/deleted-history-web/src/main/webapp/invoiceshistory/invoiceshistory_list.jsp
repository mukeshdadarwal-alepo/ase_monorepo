



<%@ include file="../init.jsp" %>

<% 
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderURL3.setParameter("mvcPath", "/history/invoiceview_action");
	renderURL3.setParameter("CMD", "detail");
	renderURL3.setParameter("createDate", "create_date_value");		 			  
	renderURL3.setParameter("invoiceNumber", "reference_number");
	renderURL3.setWindowState(LiferayWindowState.POP_UP); 

	PortletURL renderURL4 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL4.setParameter("mvcPath", "/history/invoiceview_action");
    renderURL4.setParameter("CMD", "session_call");
    renderURL4.setParameter("recId", "recId_value");
    renderURL4.setParameter("historyDate", "historyDate_value");
    
    int countColumn = 0;
	int countColumns = 1;
%>

<script type="text/javascript">
	<%-- function openInvoicePopUp(cDate, rNo){
	
		var renderUrl = "<%=renderURL3%>";
		renderUrl = renderUrl.replace("create_date_value",cDate);
		renderUrl = renderUrl.replace("reference_number",rNo);
		window.open(renderUrl , '','height=800,width=600');
	
	} --%>

	function getIndex(columns, column, index)
	{
		var returnindex = index - (parseInt(columns) - parseInt(column));
		return returnindex;
	}

	function redirectToSession(recId)
	{
		var renderUrl = "<%=renderURL4%>";
		renderUrl = renderUrl.replace("recId_value", recId);
		renderUrl = renderUrl.replace("historyDate_value", "test");
		window.location = renderUrl;
	}

	// changing it to open invoice if exist
	function openInvoicePopUp(invoiceNumber, createDate, ele)
	{
		var downlading;
		$.ajax({
			type: "GET",
			url: '<%=ctxPath%>/invoiceshistory/viewinvoice_html_view.jsp',
			//async:   false,
			dataType: 'json',
			data: {'billIndex':invoiceNumber, 'createDate' : createDate},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$(ele).html('<span class="processing">&nbsp;</span>');
			},
			success: function(data)
			{
				if(data.downloadFilePath != null && data.downloadFilePath != 'undefined' && data.downloadFilePath != " ")
				{
					modalPopup("Download Invoice",'<%=ctxPath%>/invoiceshistory/download_invoice.jsp?downloadFile='+data.downloadFilePath);	
				}
				else
				{
					alert("invoice not genrated");
				}				
				$(ele).html(downloading);
			},
			error: function(data)
			{
				$(ele).html(downloading);
			}
		});
	}
	
	var oTableInvoicesHistory;
	var searchColumns = '';
	var searchValues = '';
	var searchConditions = '';
	jQuery(document).ready(function() {
		$(".search-button").hide();
		TableToolsInit.sSwfPath =swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableInvoicesHistory = jQuery('#alepo-billshistory-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
					{ "name": "processorType",		"value": '<%=SQLTableAjaxProcessor.class.getName()%>'},
  					{ "name": "queryId",			"value": "deletedhistory.invoicehistory.user"},   						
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
				{"sName" : "table.a.HistoryDate", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 0)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.b.UserId", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.createdate", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 2)]);
					}
				},<%countColumns++;%>
				
				{"sName" : "table.a.BillIndex", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>] },<%countColumns++;%>
				{"sName" : "table.a.BillStartDate" , "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 4)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.a.BillEndDate", "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 5)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.a.Emailed" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						if (row[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)] == 0)
						{
							return "No";
						}
						else if (row[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)] == 1)
						{
							return "Yes";
						}
						return row[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)];
					}
				},<%countColumns++;%>
				{"sName" : "table.(Select Sum(c.charge) From BillsSectionsHistory c Where a.BillIndex  = c.BillIndex And a.HistoryDate = c.HistoryDate)" ,"bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.b.userIndex" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.billtype" ,"bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						var crFormat = new SimpleDateFormat('dd/MM/yyyy');
						var dateObj = crFormat.format(Date.parse(row[getIndex('<%=countColumns%>', '<%=countColumn%>', 1)]));
						return "<a href='javascript:;;' onclick=openInvoicePopUp('"+row[3]+"','"+dateObj+"',this);><liferay-ui:message key="VIEW_DOWNLOAD" /></a>";
					}
				 }<%countColumns++;%>
     		]
		});
	});
</script>
<div class="card">
	<div class="alepo-card-body">
		<div class="actions alepo-card-footer p-3 mx-2">
			<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchInvoicesHistory','#alepo-billshistory-list');" />
		</div>
		<div id="alepo-billshistory-table" class="display row px-4">
			<div>
				<div class="col-md-6 pb-2 portlet-section-header results-header">
					<div class="row"><liferay-ui:message key="HISTORY_DATE" /></div>
					<div class="row"><liferay-ui:message key="USER_ID" /></div> 
					<div class="row"><liferay-ui:message key="INVOICE_CREATED_DATE" /></div>		
					<div class="row"><liferay-ui:message key="INVOICE_NUMBER" /></div>
					<div class="row"><liferay-ui:message key="START_DATE" /></div>
					<div class="row"><liferay-ui:message key="END_DATE" /></div>
					<div class="row"><liferay-ui:message key="E_MAILED" /></div>
					<div class="row"><liferay-ui:message key="TOTAL" /></div>
					<div class="row"><liferay-ui:message key="USER_INDEX" /></div>
					<div class="row"><liferay-ui:message key="INVOICE" /></div>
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