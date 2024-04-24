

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
	var unPaidInvoiceRowCount = 0;
	
	jQuery(document).ready(function() {
		
			$("#amount").blur(function()
			{
				var transactionType = $("#transactionType").val();
				
				if("Credit" == transactionType)
				{
					allocateAmount();
				}
				else
				{
					$("#oTablePaymetAllocation-list").hide();
					$("#oTablePaymetAllocation-table").find('tbody').children("tr").each(function() 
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
			oTablePaymetAllocation.draw(true);
			if(unPaidInvoiceRowCount > 0)
			{
				$("#oTablePaymetAllocation-list").show();
			}
			else
			{
				$("#oTablePaymetAllocation-list").hide();
			}
		}
		
		function pushFunctionInvoices(formId, data){
				data['appFilter']= "table.b.userIndex:<%=userIndex%>";
		}

</script>	

<div class="manual-allocation" style="display:none;">
		<input type="checkBox" id="enableManualAllocation"/>
		<liferay-ui:message key="OVERRIDE_AUTOMATIC_ALLOCATION"/>
</div>
<alepo-datatable:datatable tableIdentifier="oTablePaymetAllocation" 
	datatableColumns="
		table.a.BillIndex,
		[d]table.a.dueDate,
		table.a.total,
		table.a.UnpaidAmount,
		textBox"
	queryId="BILLSALLOCATION.LIST" 
	languageKeyPrefix="OVERRIDE_AUTOMATIC_ALLOCATION" 
	entityClass="<%= Bills.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hidddenColumnsIndex="1"
	sortedColumnIndex="0"
	aaSorting="[[ 0, 'asc' ]]" 
	addVisible="false"
	beforecallbackfunction="pushFunctionInvoices"
	deleteVisible="false">
	<fnrender columnIndex="0">
    	unPaidInvoiceRowCount +=parseInt(unPaidInvoiceRowCount + 1);
		var textboxHtml = '<input type="hidden" name="billIndex" value="'+row['BillIndex']+'">'+row['BillIndex']+'';
        return textboxHtml;
	</fnrender>
	<fnrender columnIndex="1">
		return toDateTimeFormat(row['dueDate']);
	</fnrender>
	<fnrender columnIndex="2">
		var num = parseFloat(row['total']).toFixed(4);
		return '<%=systemCurrencySymbol%>'+num;
	</fnrender>
	<fnrender columnIndex="3">
		var num=parseFloat(row['UnpaidAmount']).toFixed(4);
		return '<%=systemCurrencySymbol%>'+num;
	</fnrender>
	<fnrender columnIndex="4">
		var textboxHtml = '<input type="text" size="10" name="allocatedAmount" style="background:#DEDEDE;" class="allocatedAmount ml-1" readonly="readonly">';
        return '<%=systemCurrencySymbol%>'+textboxHtml;
	</fnrender>	
</alepo-datatable:datatable>
