<%@ include file="../init.jsp"%>

<%
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = constantsMap.get("CurrencySymbol");
	
	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("CMD", "downloadFile");
	downloadURL.setParameter("templateName","testinvoice.rptdesign");
	downloadURL.setParameter("testInvoice","true");
	
	List<BillTestTarget> billTestTargetList = null;

	try {
		billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,BillTestTargetLocalServiceUtil.getBillTestTargetsCount());
	}
	catch(SystemException se){
		
	}
%>

<script>
$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableTestBillInvoices-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableTestBillInvoices.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
			loadDataTable(row.data());
		}
	});
});

function openInvoicePopUp(billIndex,createDate,userindex,invoicePath,ele) {
    window.open('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+userindex+'&invoicePath'+invoicePath);
    return false;
}
    
	function getTable(row) {
        var str = "";
        str = str + "<table id='alepo-test-bills-table-" + row['BillIndex'] + "' class='display' >";
        str = str + "<thead>";
        str = str + "	<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="SR_NO" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_CODE" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_DESCRIPTION" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="AMOUNT" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="TYPE" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_1" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_2" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_3" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="FOREIGN_CURRENCY_CHARGE" />";
        str = str + "</th>";
        str = str + "</tr>";
        str = str + "</thead>";
        str = str + "<tbody>";
        str = str + "<tr class='odd'>";
        str = str + "<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
        str = str + "</tr>";
        str = str + "</tbody>";
        str = str + "</table>";
        return str;
    }
	
	
function loadDataTable(row){
		
		jQuery('#alepo-test-bills-table-' + row['BillIndex'] + '').dataTable({
			'processing': true,
	        'serverSide': true,
	        'colReorder': true,
			'paging': false,
			'dom': '<"alptabletopa">r<"alptablewrappers"t>ip<"alptablebottoms">',
	        'info': false,
	        'autoWidth': false,
	        'aaSorting': [[0, "asc"]],
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                data['queryId'] = 'viewtestinvoices.invoice.child';
	                data['appFilter'] = 'table.billssections.billindex:' + +row['BillIndex'];
	                data['ADD_NO_SELECT'] = 'ADD_NO_SELECT';
	                return data;
	            }
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 3,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 4,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 5,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 6,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 7,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 8,
	            'visible': false,
	            'orderable': false
	        }],
			'columns': [{
	            'data': 'billsectionindex',
	            'name': 'table.billssections.billsectionindex',
	        },
	        {
	            'data': 'configvalue',
	            'name': 'table.systemconfigurations.configvalue',
	        },
	        {
	            'data': 'remark',
	            'name': 'table.billssections.remark',
	        },
	        {
	            'data': 'charge',
	            'name': 'table.billssections.charge',
	            'render': function (  data, type, row  ) { return parseFloat(data).toFixed(2); }
	        },
	        {
	            'data': 'type',
	            'name': 'table.billssections.type',
	        },
	        {
	            'data': 'info1',
	            'name': 'table.billssections.info1',
	        },
	        {
	            'data': 'info2',
	            'name': 'table.billssections.info2',
	        },
	        {
	            'data': 'info3',
	            'name': 'table.billssections.info3',
	        },
	        {
	            'data': 'foreigncurrencycharge',
	            'name': 'table.billssections.foreigncurrencycharge',
	            'render': function (  data, type, row  ) { return parseFloat(data).toFixed(2); }
	        }]
	    });
	}
	
	function returnMenu(index,createDate,userindex,invoicePath){
		return '<a href="javascript:;;" onclick="return openInvoicePopUp(' + index + ',' + createDate + ',' + userindex + ',' + invoicePath + ',this);"><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
	}	

</script>

<alepo-datatable:datatable tableIdentifier="oTableTestBillInvoices"
	datatableColumns="
		table.bills.BillIndex@InvoiceNumber,
		table.billTestTarget.billTestTargetName,
		table.users.userId,
		table.bills.BillIndex,				
		[d]table.bills.BillStartDate,
		[d]table.bills.BillEndDate,
		table.bills.preferredCurrency,
		table.bills.total@InvoiceAmount,
		[d]table.bills.CreateDate,
		table.userDetails.usercategory,
		viewInvoice,
		table.users.userIndex,
		table.bills.invoicePath,
		ACTIONS,
		table.bills.createdate@dbCreateDate,
		null"
	searchColumns="
		table.users.userId,
		table.billTestTarget.billTestTargetName,
		[d]table.bills.CreateDate"
	hidddenColumnsIndex="0,5,6,9,10,11,12,14"
	queryId="viewtestinvoices.list" languageKeyPrefix="InvoiceList"
	entityClass="<%= Bills.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	aaSorting="[[ 8, 'desc' ]]"
	defaultDate="1" addVisible="false"
	dataColumnToAddDefaultDateSearch="table.bills.CreateDate"
	usePostMethod="true">
	
	<searchColumnCriterias columnName="table.billTestTarget.billTestTargetName">            
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.billTestTarget.billTestTargetName">
        <%= SearchCriteriasHelper.getCriteriaByList(billTestTargetList, "billtesttargetName", "billtesttargetName")%>
	 </searchColumnValues>
	
	<fnrender columnIndex="7"> 
		return '<%=currencySymbol%>' + '' + parseFloat(row['total@InvoiceAmount']).toFixed(2); 
	</fnrender>
	
	<fnrender columnIndex="13">
		var createdate="'" + row['createdate@dbCreateDate'] + "'";
		var userindex=row['userIndex']; 
		var invoicePath="'" + row['invoicePath'] + "'";
    	return returnMenu(row['BillIndex@InvoiceNumber'],createdate,userindex,invoicePath);
  	</fnrender>
  	
</alepo-datatable:datatable>