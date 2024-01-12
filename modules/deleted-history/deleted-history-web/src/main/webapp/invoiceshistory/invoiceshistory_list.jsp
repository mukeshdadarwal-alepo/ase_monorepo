<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

<%@ include file="../init.jsp" %>

<% 
	PortletURL renderURL3 = renderResponse.createRenderURL();
    renderURL3.setParameter("struts_action", "/history/invoiceview_action");
	renderURL3.setParameter("CMD", "detail");
	renderURL3.setParameter("createDate", "create_date_value");		 			  
	renderURL3.setParameter("invoiceNumber", "reference_number");
	renderURL3.setWindowState(LiferayWindowState.POP_UP); 

	PortletURL renderURL4 = renderResponse.createRenderURL();
	renderURL4.setParameter("struts_action", "/history/invoiceview_action");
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
			url: '<%=ctxPath%>/html/invoiceshistory/viewinvoice_html_view.jsp',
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
					popup("Download Invoice",'<%=ctxPath%>/html/invoiceshistory/download_invoice.jsp?downloadFile='+data.downloadFilePath);	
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
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 0)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.b.UserId", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.createdate", "bVisible": true, "bSortable": true ,"aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 2)]);
					}
				},<%countColumns++;%>
				
				{"sName" : "table.a.BillIndex", "bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>] },<%countColumns++;%>
				{"sName" : "table.a.BillStartDate" , "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 4)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.a.BillEndDate", "bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						return removeLastZeroOfDate(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 5)]);
					}
				},<%countColumns++;%>
				{"sName" : "table.a.Emailed" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						if (oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)] == 0)
						{
							return "No";
						}
						else if (oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)] == 1)
						{
							return "Yes";
						}
						return oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 6)];
					}
				},<%countColumns++;%>
				{"sName" : "table.(Select Sum(c.charge) From BillsSectionsHistory c Where a.BillIndex  = c.BillIndex And a.HistoryDate = c.HistoryDate)" ,"bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.b.userIndex" ,"bVisible": false, "bSortable": true,  "aTargets": [<%=countColumn++%>]},<%countColumns++;%>
				{"sName" : "table.a.billtype" ,"bVisible": true, "bSortable": true,  "aTargets": [<%=countColumn++%>],
					"fnRender": function ( oObj ) 
					{
						var crFormat = new SimpleDateFormat('dd/MM/yyyy');
						var dateObj = crFormat.format(Date.parse(oObj.aData[getIndex('<%=countColumns%>', '<%=countColumn%>', 1)]));
						return "<a href='javascript:;;' onclick=openInvoicePopUp('"+oObj.aData[3]+"','"+dateObj+"',this);><liferay-ui:message key="VIEW_DOWNLOAD" /></a>";
					}
				 }<%countColumns++;%>
     		]
		});
	});
</script>
<form id="alepo-billshistory-list" name="<portlet:namespace/>fm" action="" method="post">
	<div class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchInvoicesHistory','#alepo-billshistory-list');" />
	</div>
	<table id="alepo-billshistory-table" class="display">
	<thead>
		<tr class="portlet-section-header results-header">
			<th><liferay-ui:message key="HISTORY_DATE" /></th>
			<th><liferay-ui:message key="USER_ID" /></th> 
			<th><liferay-ui:message key="INVOICE_CREATED_DATE" /></th>		
			<th><liferay-ui:message key="INVOICE_NUMBER" /></th>
			<th><liferay-ui:message key="START_DATE" /></th>
			<th><liferay-ui:message key="END_DATE" /></th>
			<th><liferay-ui:message key="E_MAILED" /></th>
			<th><liferay-ui:message key="TOTAL" /></th>
			<th><liferay-ui:message key="USER_INDEX" /></th>
			<th><liferay-ui:message key="INVOICE" /></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td colspan="4" class="dataTables_empty">Loading data from server</td>
		</tr>
	</tbody>
	</table>
</form>
