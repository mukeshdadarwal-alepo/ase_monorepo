<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%
	String userIndex=(String) request.getParameter("recId");
	Map<String, String> dateFormatMap = ConfUtil.getInstance().getKeyValues("[Misc]","rbs.conf");
	String dateFormat = dateFormatMap.get("admin.date.format");
	String systemCurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
%>
<script type="text/javascript">
	var oTablePaymetAllocation;
	var invTypeWindow;
	var searchColumns = '';
	var searchValues = '';
	var searchConditions = '';
	var unPaidInvoiceRowCount = 0;
	
	jQuery(document).ready(function() {
		unPaidInvoiceRowCount = 0;
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTablePaymetAllocation = jQuery('#alepo-paymentallocation-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",		  "value": "BILLSALLOCATION.LIST"},
						{ "name": "searchColumns", 	  "value": 'table.b.userIndex'},
						{ "name": "searchValues", 	  "value": '<%=userIndex%>'},
						{ "name": "DISPLAY_ALL", 	  "value": 'true'},
						{ "name": "searchConditions", "value": 'eq'}
						);
				jQuery.getJSON( sSource, aoData, function (json) {
					fnCallback(json);
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"bFilter": true,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.a.BillIndex","bVisible": true, "bSortable": false, "aTargets": [0],
									"fnRender": function ( oObj ) {
										unPaidInvoiceRowCount +=parseInt(unPaidInvoiceRowCount + 1);
										var textboxHtml = '<input type="hidden" name="billIndex" value="'+oObj.aData[0]+'">'+oObj.aData[0]+'';
                  						return textboxHtml;
									}
								},
								{"sName" : "[d]table.a.dueDate","bVisible": false,"aTargets": [1],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[1]);
									}
								},
								{"sName" : "table.a.total","bVisible": true,"aTargets": [2],
									"fnRender": function ( oObj ) {
										var num = parseFloat(oObj.aData[2]).toFixed(4);
										return '<%=systemCurrencySymbol%>'+num;
									}
								},
								{"sName" : "table.a.UnpaidAmount","bVisible": true, "bSortable": false, "aTargets": [3],
									"fnRender": function ( oObj ) {
										var num=parseFloat(oObj.aData[3]).toFixed(4);
										return '<%=systemCurrencySymbol%>'+num;
									}
								},
								{"sName" : "textBox" , "bSortable": false, "aTargets": [4],
									"fnRender": function ( oObj ) {
										var textboxHtml = '<input type="text" size="10" name="allocatedAmount" style="background:#DEDEDE;" class="allocatedAmount" readonly="readonly">';
                  						return '<%=systemCurrencySymbol%>'+textboxHtml;
									}
								}
				     		]
		});
		
		$("#amount").blur(function()
		{
			var transactionType = $("#transactionType").val();
			
			if("Credit" == transactionType)
			{
				allocateAmount();
			}
			else
			{
				$("#alepo-unpaidinvoice-list").hide();
				$("#alepo-paymentallocation-table").find('tbody').children("tr").each(function() 
				{
					var invoiceAmount = parseFloat('0');
					$(this).find(':input.allocatedAmount').val(invoiceAmount.toFixed(2));
				});
			}
		});
		
		$("#enableManualAllocation").click(function(){
			if(($("#enableManualAllocation").attr('checked')==true)){
				$(".allocatedAmount").attr('readonly','');
				$(".allocatedAmount").css('background','white');
				//$(".allocatedAmount").val(0);
			}else{
				$(".allocatedAmount").attr('readonly','readonly');
				$(".allocatedAmount").css('background','#DEDEDE');
				$('#amount').blur();
				//$(".allocatedAmount").val(0);
			}
		});
	});
	
	function onSuccessExecute(data){
		oTablePaymetAllocation.fnDraw(true);
		if(unPaidInvoiceRowCount > 0)
		{
			$("#alepo-unpaidinvoice-list").show();
		}
		else
		{
			$("#alepo-unpaidinvoice-list").hide();
		}
	}
</script>
<div id="alepo-unpaidinvoice-list">
	<div class="manual-allocation" style="display:none;">
		<input type="checkBox" id="enableManualAllocation"/>
		<liferay-ui:message key="OVERRIDE_AUTOMATIC_ALLOCATION"/>
	</div>
	<br/>
	<table id="alepo-paymentallocation-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="INVOICE_NO" /></th>
				<th><liferay-ui:message key="DUE_DATE" /></th>
				<th><liferay-ui:message key="INVOICE_AMOUNT" /></th>
				<th><liferay-ui:message key="UNPAID_AMOUNT" /></th>
				<th><liferay-ui:message key="ALLOCATED_AMOUNT" /></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="5" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</div>