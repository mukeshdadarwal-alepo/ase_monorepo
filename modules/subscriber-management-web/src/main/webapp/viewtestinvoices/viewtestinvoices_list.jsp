<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.page
	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page
	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.Bills" />
<jsp:directive.page import="com.liferay.portal.SystemException" />


<%
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = constantsMap.get("CurrencySymbol");
	
    String searchColumns = "";
    searchColumns += "table.users.UserId,";
  

    searchColumns += "table.billtesttarget.billtesttargetName,[d]table.bills.CreateDate";
	String strutsPath="/ase/viewtestinvoices_view";
	
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("struts_action", "/ase/viewtestinvoices_view");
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
function openInvoicePopUp(billIndex,createDate,userindex,invoicePath,ele) {
	

		window.open('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+userindex+'&invoicePath'+invoicePath);
		
		
		return false;
    }
    function details(obj, billingIndex) {
        var nTr = obj.parentNode.parentNode;
        if (obj.src.match('minus')) {
            /* This row is already open - close it */
            obj.src = "/wintersky-theme/images/ase/plus.png";
            oTableTestBillInvoices.fnClose(nTr);
            var aData = oTableTestBillInvoices.fnGetData(nTr);
        } else {
            obj.src = "/wintersky-theme/images/ase/minus.png";
            var aData = oTableTestBillInvoices.fnGetData(nTr);
            oTableTestBillInvoices.fnOpen(nTr, getTable(billingIndex), 'details');
            loadDataTable(billingIndex);
        }
    }
	function getTable(billingIndex) {
        var str = "";
        str = str + "<table id='alepo-test-bills-table-" + billingIndex + "' class='display' >";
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
	function loadDataTable(billingIndex) {
        var oTableChildMbrUsers;
        var searchColumnsChild = '';
        var searchValuesChild = '';
        var searchConditionsChild = '';
        //code to start data Table

        TableToolsInit.sSwfPath = swfPath;
        TableToolsInit.oFeatures.bPrint = false;
        TableToolsInit.oFeatures.bCopy = false;
        TableToolsInit.oFeatures.bXls = false;
        oTableChildMbrUsers = jQuery('#alepo-test-bills-table-' + billingIndex + '').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
            "fnServerData": function(sSource, aoData, fnCallback) {
                aoData.push({
                    "name": "processorType",
                    "value": '<%=SQLTableAjaxProcessor.class.getName()%>'
                }, {
                    "name": "queryId",
                    "value": "viewtestinvoices.invoice.child"
                }, {
                    "name": "appFilter",
                    "value": 'table.billssections.billindex:' + billingIndex
                }, {
                    "name": "ADD_NO_SELECT",
                    "value": "ADD_NO_SELECT"
                });
                jQuery.getJSON(sSource, aoData, function(json) {
                    fnCallback(json);
                });
            },
            "sPaginationType": "full_numbers",
            "sDom": 'rRt',
            "iDisplayLength": 1000,
            "bAutoWidth": false,
            "aaSorting": [[0, "asc"]],
            "aoColumnDefs": [{
                "sName": "table.billssections.billsectionindex",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [0]
            }, {
                "sName": "table.systemconfigurations.configvalue",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [1]
            }, {
                "sName": "table.billssections.remark",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [2]
            }, {
                "sName": "table.billssections.charge",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [3],
                "fnRender": function(oObj) {
                    return parseFloat(oObj.aData[3]).toFixed(2);
                }
            }, {
                "sName": "table.billssections.type",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [4]
            }, {
                "sName": "table.billssections.info1",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [5]
            }, {
                "sName": "table.billssections.info2",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [6]
            }, {
                "sName": "table.billssections.info3",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [7]
            }, {
                "sName": "table.billssections.foreigncurrencycharge",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [8],
                "fnRender": function(oObj) {
                    return parseFloat(oObj.aData[8]).toFixed(2);
                }
            }]
        });
        // code end to populate dataTable
    }
	
	function returnMenu(index,createDate,userindex,invoicePath){
		return '<a href="javascript:;;" onclick="return openInvoicePopUp(' + index + ',' + createDate + ',' + userindex + ',' + invoicePath + ',this);"><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
	}	

</script>

<alepo-datatable:datatable tableIdentifier="oTableTestBillInvoices"
	datatableColumns="
		table.bills.BillIndex@InvoiceNumber,
		details,
		table.billtesttarget.billtesttargetName,
		table.users.UserId,
		table.bills.BillIndex,				
		[d]table.bills.BillStartDate,
		[d]table.bills.BillEndDate,
		table.bills.preferredCurrency,
		table.bills.total@InvoiceAmount,
		[d]table.bills.createdate,
		table.userdetails.userCategory,
		viewInvoice,
		table.users.UserIndex,
		table.bills.invoicePath,
		Actions,
		table.bills.createdate@dbCreateDate"
	searchColumns="<%=searchColumns %>"
	hidddenColumnsIndex="0,6,7,10,11,12,13,15"
	queryId="viewtestinvoices.list" languageKeyPrefix="InvoiceList"
	entityClass="<%= Bills.class.getName()%>" aaSorting="[[ 9, 'desc' ]]"
	defaultDate="1" addVisible="false"
	dataColumnToAddDefaultDateSerach="table.bills.CreateDate">
	
	<searchColumnCriterias columnName="table.billtesttarget.billtesttargetName">            
	</searchColumnCriterias>
	
	<fnrender columnIndex="1"> var temp = oObj.aData[1]; return
	'<img class="expand" src="/wintersky-theme/images/ase/plus.png"
		onclick="details(this,'+oObj.aData[0]+')">' </fnrender>


	<fnrender columnIndex="8"> return '<%=currencySymbol%>' + '
	' + parseFloat(oObj.aData[8]).toFixed(2); </fnrender>
	<searchColumnValues columnName="table.billtesttarget.billtesttargetName">
        <%= SearchCriteriasHelper.getCriteriaByList(billTestTargetList, "billtesttargetName", "billtesttargetName")%>
	 </searchColumnValues>
	<actionHTML> <alepo-core:button
		id="paymentallocation-button"
		class="delete-button viewAllocationButton" style="display:none;"
		languageKey="VIEW_PAYMENTS" onClick="return viewAllocatedPayments();" />
	</actionHTML>
	<fnrender columnIndex="14">
		var createdate="'" + oObj.aData[15] + "'";
		var userindex=oObj.aData[12]; 
		var invoicePath="'" + oObj.aData[13] + "'";
    	return returnMenu(oObj.aData[0],createdate,userindex,invoicePath);
  	</fnrender>
</alepo-datatable:datatable>