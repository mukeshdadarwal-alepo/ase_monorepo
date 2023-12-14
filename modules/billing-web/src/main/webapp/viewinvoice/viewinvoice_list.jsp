<%@page import="au.id.jericho.lib.html.Logger"%>
<%@page import="sun.util.logging.resources.logging"%>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="org.apache.commons.lang.StringEscapeUtils"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="com.alepo.ase.utils.CommonUtils"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />
<jsp:directive.page import="com.alepo.product.ase.service.BillsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="java.util.Set"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.GenericAjaxProcessor"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="java.util.HashMap"/>
<jsp:directive.page import="java.util.HashSet"/>

<%
    String strutsPath="/ase/viewinvoice_action";
    PortletURL renderURLResendInvoice = renderResponse.createActionURL();
    renderURLResendInvoice.setParameter("struts_action", strutsPath);
    renderURLResendInvoice.setParameter("CMD", "resendinvoice");
    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    String checkBox1 = "<input type='checkbox' name='" + plns + "check' onClick='" + plns + "checkAll(this);'/>";
    long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement5231");
    String strutsPath1 = "/ase/customerdetails_action";
    renderURL.setParameter("struts_action", strutsPath1);
    renderURL.setParameter("recId", "recId_value");
    renderURL.setParameter("CMD", "viewpage");
    Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
    Map<String, String> statusMap = new HashMap<String,String>();
    statusMap.put("0","Cancelled");
    statusMap.put("1","Others");
    String searchColumns = "";
    boolean from360 = false;
    if(!ParamUtil.getString(request,"from360").equals("from360")){
        searchColumns += "table.b.UserId,";
    }else{
        from360 = true;
        searchColumns += "[hidden]table.b.userIndex,";
    }
    searchColumns += "table.a.BillIndex,[d]table.a.CreateDate,table.a.isactive";
    
    ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("struts_action", strutsPath);
	downloadURL.setParameter("CMD", "downloadFile");
	downloadURL.setParameter("templateName","invoice.rptdesign");
	
	PortletURL openAllocatePaymentPopup = renderResponse.createRenderURL();
    openAllocatePaymentPopup.setParameter("struts_action", strutsPath);
    openAllocatePaymentPopup.setParameter("CMD", "allocatePaymentPopup"); 
    openAllocatePaymentPopup.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	ResourceURL sendEmailURL = renderResponse.createResourceURL();
	sendEmailURL.setParameter("struts_action", strutsPath);
	sendEmailURL.setParameter("CMD", "sendInvoice");
	sendEmailURL.setParameter("templateName","invoice.rptdesign");
	String currencyPattern = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
	Map<Long, String> preferredCurrencyInvoiceAmountMap = new HashMap<Long, String>();
    Map<Long, String> preferredCurrencyUnpaidAmountMap = new HashMap<Long, String>();
    Map<Long, String> preferredCurrencyPaidAmountMap = new HashMap<Long, String>();
    Map<Long, String> preferredCurrencyMap = new HashMap<Long, String>();
    Log logger = LogFactoryUtil.getLog(Bills.class);
    try
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(Bills.class);
        if (request.getParameter("userIndex") != null)
        {
            dynamicQuery.add(RestrictionsFactoryUtil.eq("userIndex", GetterUtil.getLong(request.getParameter("userIndex"))));
        }
        List<Bills> billsList = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
        for (Bills bill : billsList)
        {
            double exchangeRate = bill.getToForeignCurrencyExchRate();
            String foreignCurrencyUnpaidValue = "";
            if (bill.getUnpaidAmount() != 0)
            {
                foreignCurrencyUnpaidValue += bill.getUnpaidAmount() * exchangeRate;
            }
            else
            {
                foreignCurrencyUnpaidValue += "0";
            }
            preferredCurrencyInvoiceAmountMap.put(bill.getBillIndex(), bill.getForeignCurrencyTotal() + "");
            preferredCurrencyUnpaidAmountMap.put(bill.getBillIndex(), foreignCurrencyUnpaidValue);
            String foreignCurrencypaidValue = "";
            if ((bill.getTotal() - bill.getUnpaidAmount()) != 0)
            {
                foreignCurrencypaidValue += (bill.getTotal() - bill.getUnpaidAmount()) * exchangeRate;
            }
            else
            {
                foreignCurrencypaidValue += "0";
            }
            preferredCurrencyPaidAmountMap.put(bill.getBillIndex(), foreignCurrencypaidValue);
            preferredCurrencyMap.put(bill.getBillIndex(), SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                    "PreferredCurrency", bill.getPreferredCurrency()));
        }
        request.setAttribute("preferredCurrencyInvoiceAmountMap", preferredCurrencyInvoiceAmountMap);
        request.setAttribute("preferredCurrencyUnpaidAmountMap", preferredCurrencyUnpaidAmountMap);
        request.setAttribute("preferredCurrencyPaidAmountMap", preferredCurrencyPaidAmountMap);
        request.setAttribute("preferredCurrencyMap", preferredCurrencyMap);
    }
    catch (Exception e)
    {
        logger.info("Error occured : " + e.getStackTrace());
    }
%>
<style type="text/css">
  .viewAllocationButton {
    background: transparent url("/wintersky-theme/images/ase/Expand.png") no-repeat scroll 5px 50% !important;
  }
</style>
<style>
    #A_ISACTIVE{
        display:none;
    }
    .search{
        width: 130px;
    }
</style>
<script>

var pcInvoiceAmountMap = new Map();
var pcUnpaidAmountMap = new Map();
var pcPaidAmountMap = new Map();
var pcMap = new Map();

jQuery(document).ready(function() {
	  $("input").remove("#delete-button");
	<%
	Set<Long> pcInvoiceAmountMapKeySet = preferredCurrencyInvoiceAmountMap.keySet();
			Iterator<Long> setIterator = pcInvoiceAmountMapKeySet.iterator();
			while (setIterator.hasNext()) {
				Long key = setIterator.next();
				String value = preferredCurrencyInvoiceAmountMap.get(key);
				%>
		pcInvoiceAmountMap.set('<%=key%>','<%=value%>');
	<%}%>
	
	<%
	Set<Long> pcUnpaidAmountMapKeySet = preferredCurrencyUnpaidAmountMap.keySet();
			Iterator<Long> setUnpaidAmountIterator = pcUnpaidAmountMapKeySet.iterator();
			while (setUnpaidAmountIterator.hasNext()) {
				Long key = setUnpaidAmountIterator.next();
				String value = preferredCurrencyUnpaidAmountMap.get(key);
				%>
		pcUnpaidAmountMap.set('<%=key%>','<%=value%>');
	<%}%>
	
	<%
	Set<Long> pcPaidAmountMapKeySet = preferredCurrencyPaidAmountMap.keySet();
			Iterator<Long> setPaidAmountIterator = pcPaidAmountMapKeySet.iterator();
			while (setPaidAmountIterator.hasNext()) {
				Long key = setPaidAmountIterator.next();
				String value = preferredCurrencyPaidAmountMap.get(key);
				%>
		pcPaidAmountMap.set('<%=key%>','<%=value%>');
	<%}%>
	
	<%
	Set<Long> pcMapKeySet = preferredCurrencyMap.keySet();
			Iterator<Long> setPCIterator = pcMapKeySet.iterator();
			while (setPCIterator.hasNext()) {
				Long key = setPCIterator.next();
				String value = preferredCurrencyMap.get(key);
				%>
		pcMap.set('<%=key%>','<%=value%>');
	<%}%>
	
});

	 function sendEmail(billIndex, ele) {
		   var postData = {};
			$.ajax({
			url: '<%=sendEmailURL%>&billIndex='+billIndex,
			type: 'POST',
			dataType: 'json',
			data:postData,
			beforeSend: function(){
				$('.response').remove();
				return true;
			},
			success:    function(data) {
				if(data.code === "100"){
					alert('\nEmail address not found. Please update subscriber\'s email address\n');
				}else if(data.downloadFilePath!=null || data.downloadFilePath!='undefined'){
				alert("\nInvoice is successfully sent to registered email address\n");}  		    
			},
			error: function(data)
			{	
				alert('\nEmail address not found. Please update subscriber\'s email address\n');					
			}
			
		});
	}
	
	
    function openInvoicePopUp(billIndex, ele) {
		window.open('<%=downloadURL%>&billIndex='+billIndex);
		return false;
    }

    function removeLastZero(date) {
        if (date != "") {
            var crFormat = new SimpleDateFormat('<%=ConfUtil.get("admin.date.format")%>');
            var dateObj = crFormat.format(Date.parse(date));
            return dateObj;
        } else {
            return "";
        }
    }

    function redirectToSession(recId) { <% PortletURL renderURL4 = renderResponse.createRenderURL();
        renderURL4.setParameter("struts_action", "/ase/viewinvoice_action");
        renderURL4.setParameter("CMD", "session_call");
        renderURL4.setParameter("recId", "<recId>"); %>
        var renderUrl = "<%=renderURL4%>";
        var unescaped = unescape(renderUrl)
        unescaped = unescaped.replace("<recId>", recId);
        unescaped = unescaped.replace("exclusive", "normal");
        window.location = unescaped;
    }

    function renderURL(userId, userIndex) { <% String pName = "customerview_WAR_subscribermanagement5231";
        PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
        pUsersURL.setWindowState(WindowState.NORMAL);
        pUsersURL.setParameter("struts_action", "/ase/customerview_action");
        pUsersURL.setParameter("CMD", "view");
        String currentTime = String.valueOf(System.currentTimeMillis()); %>
        var url = '<%=pUsersURL%>' +
            '&userIndex=' + userIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + userIndex +
            '&userId=' + userId +
            '&refreshTime=<%=currentTime%>';
        return '<a href="' + url + '">' + userId + '</a>'
    }

    function openPostPaymentPopUp(userIndex, invoiceNumber) { <% PortletURL pUsersURL_1 = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
        pUsersURL_1.setWindowState(LiferayWindowState.POP_UP);
        pUsersURL_1.setParameter("struts_action", "/ase/postpayment_action");
        pUsersURL_1.setParameter("CMD", "form"); %>
        var url_1 = '<%=pUsersURL_1%>' +
            '&userIndex=' + userIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + userIndex +
            '&outstandingInvoiceNumber=' + invoiceNumber +
            '&refreshTime=<%=currentTime%>';
        popup("Post Payment", url_1);
    }

    function redirectToUser(recId) { <% PortletURL userDetails = renderResponse.createRenderURL();
        userDetails.setParameter("recId", "<recId>");
        userDetails.setParameter("struts_action", "<struts_action>");
        userDetails.setParameter("CMD", "edit");
        userDetails.setParameter("Source", "<Source>"); %>
        var userDetails = "<%=userDetails%>";
        var unescaped = unescape(userDetails)
        unescaped = unescaped.replace("<recId>", recId);

        if ($('[name=queryType]').val() == 'user') {
            unescaped = unescaped.replace("<struts_action>", "/ase/customerdetails_action");
            unescaped = unescaped.replace("<Source>", "viewInvoices");
        } 
        window.location = unescaped;
    }

    function UserCategory(index) {
        if (index == '') {
            return '';
        }
        var categorymap = new Object(); <% Iterator < Map.Entry < String, String >> category = paramOption1.entrySet().iterator();
        while (category.hasNext()) {
            Map.Entry < String, String > entry = category.next(); %>
            categorymap['<%=entry.getKey()%>'] = ('<%=StringEscapeUtils.escapeJavaScript(entry.getValue())%>'); <%
        } %>
        return categorymap[index];
    }

    function showStatus(newinvoiceamount,newPaidAmount,newDUEDATE,status){
        var newcurrencySymbol = '<%=currencySymbol%>';
        var total = $.trim(newinvoiceamount.replace(newcurrencySymbol, ''));
        var paid = $.trim(newPaidAmount.replace(newcurrencySymbol, ''));
        var invoiceamount = parseFloat(currencyFormater(parseFloat(total),'<%=currencyPattern%>'));
        var PaidAmount = parseFloat(currencyFormater(parseFloat(paid),'<%=currencyPattern%>'));
        var currAmount ='<%=currencyPattern%>'.replace(/#/g, '0');
        var currentDate = new Date();
        var DueDate = '--';
         if(newDUEDATE != '--')
         {
           DueDate = new Date(newDUEDATE.replace(/<\/?[^>]+(>|$)/g, ''));
         }
		 if(status == 'true'){
            if(DueDate == '--')
            {
                return 'Overdue';
            }
			if(DueDate > currentDate  &&  PaidAmount == parseFloat(currAmount))
            {
             return 'Pending';
            }
            else if(invoiceamount == PaidAmount)
            {
                return 'Paid';
            }
             else if (PaidAmount < invoiceamount)
            {
                if (DueDate > currentDate)
                {
                    return 'Partially Paid';
                }
                if (DueDate < currentDate )
                {
                return 'Overdue'; 
                }
            }
		 }
		 else{
			return 'Cancelled';
		 }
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
        oTableChildMbrUsers = jQuery('#alepo-bills-table-' + billingIndex + '').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
            "fnServerData": function(sSource, aoData, fnCallback) {
                aoData.push({
                    "name": "processorType",
                    "value": '<%=SQLTableAjaxProcessor.class.getName()%>'
                }, {
                    "name": "queryId",
                    "value": "ase.invoice.child.query"
                }, {
                    "name": "appFilter",
                    "value": 'table.a.billindex:' + billingIndex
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
                "sName": "table.a.billsectionindex",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [0]
            }, {
                "sName": "table.b.configvalue",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [1]
            }, {
                "sName": "table.a.remark",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [2]
            }, {
                "sName": "table.a.charge",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [3],
                "fnRender": function(oObj) {
                    return currencyFormater(oObj.aData[3],'<%=currencyPattern%>');
                }
            }, {
                "sName": "table.a.type",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [4]
            }, {
                "sName": "table.a.info1",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [5]
            }, {
                "sName": "table.a.info2",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [6]
            }, {
                "sName": "table.a.info3",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [7]
            }, {
                "sName": "table.a.foreigncurrencycharge",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [8],
                "fnRender": function(oObj) {
                    return currencyFormater(oObj.aData[8],'<%=currencyPattern%>');
                }
            }]
        });
        // code end to populate dataTable
    }

    function getTable(billingIndex) {
        var str = "";
        str = str + "<table id='alepo-bills-table-" + billingIndex + "' class='display' >";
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

    function details(obj, billingIndex) {
        var nTr = obj.parentNode.parentNode;
        if (obj.src.match('minus')) {
            /* This row is already open - close it */
            obj.src = "/wintersky-theme/images/ase/plus.png";
            oTableInvoices.fnClose(nTr);
            var aData = oTableInvoices.fnGetData(nTr);
        } else {
            obj.src = "/wintersky-theme/images/ase/minus.png";
            var aData = oTableInvoices.fnGetData(nTr);
            oTableInvoices.fnOpen(nTr, getTable(billingIndex), 'details');
            loadDataTable(billingIndex);
        }
    }
    
    function viewAllocatedPayments() 
    {
      var invoiceArray = new Array();
      invoiceArray = getInvoiceList();
      if(invoiceArray.length > 0)
      {
        var allocatePaymentUrl = '<%=openAllocatePaymentPopup%>' +
              '&billIndex=' + invoiceArray;
          popup("View Payment Allocations", allocatePaymentUrl);
      }
      else
        return false;
    }
    
    
    function getInvoiceList()
  {
    var tempArray = new Array();
    var index = 0;
    var checkedCount = 0;
    
    var items = document.getElementsByName("deleteItem");
    
    for (i = 0; i < items.length; i++)
    {
          if(items[i].checked)
          {
        checkedCount++;
        if(checkedCount > 1)
        {
          alert("Please select single invoice to view payments");
          return false;
        }
        else
        {
          var src = items[i].value;
          tempArray[index++] = src;
        }
      }
    }
    return tempArray;
  }
  function returnMenu(index){
	var str='';
	str=str+'<div tabindex="0" class="onclick-dropdown"> <img id="invoiceActionmenu" src="/wintersky-theme/images/navigation/MenuIcon.png" style="height:30px;float:left;padding-left:20px;">';
	str=str+'<ul class="onclick-dropdown-content">';
	str=str+'<li>';
	str=str+'<a href="javascript:;;" onclick="return openInvoicePopUp('+index+',this);"><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
	str=str+'</li>';
   <%if(roleBasedAccess.isShowable("EmailUserInvoice")){%>
	str=str+'<li>';
	str=str+'<a href="javascript:;;" id="sendInvoice" onclick="return sendEmail('+index+',this);"><liferay-ui:message key="SEND_EMAIL" /></a>';
	str=str+'</li>';
	  <%}%>
	str=str+'</ul>';
	str=str+'</div>';
    return str;
  }
  
	function getPCInvoiceAmount(billIndex) {
		var PCInvoiceAmountValue = "";
		PCInvoiceAmountValue = pcInvoiceAmountMap.get(billIndex);
		return PCInvoiceAmountValue;
	}

	function getPCUnpaidAmount(billIndex) {
		var PCUnpaidAmountValue = "";
		PCUnpaidAmountValue = pcUnpaidAmountMap.get(billIndex);
		return PCUnpaidAmountValue;
	}

	function getPCPaidAmount(billIndex) {
		var PCPaidAmountValue = "";
		PCPaidAmountValue = pcPaidAmountMap.get(billIndex);
		return PCPaidAmountValue;
	}

	function getPC(billIndex) {
		var PCValue = "";
		PCValue = pcMap.get(billIndex);
		return PCValue;
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableInvoices" 
	datatableColumns="
		table.a.BillIndex@InvoiceNumber,
		details,
		table.b.UserId,
		table.a.BillIndex,				
		[d]table.a.BillStartDate,
		[d]table.a.BillEndDate,
		table.a.total@preferredCurrencyInvoiceAmount,
		table.a.total@InvoiceAmount,
		table.a.unpaidAmount@preferredCurrencyUnPaidAmount,
		table.a.unpaidAmount@UnpaidAmount,
		table.a.total@preferredCurrencyPaidAmount,
    	PaidAmount,
		[d]table.a.createdate,
	    table.ud.userCategory,
		[d]table.a.DUEDATE,
        table.a.isactive@Status,
		viewInvoice@InvoiceAction,
		table.b.UserIndex,
		checkBox" 
	searchColumns="<%=searchColumns %>"
	queryId="ase.invoice.user" 
	languageKeyPrefix="InvoiceList" 
	entityClass="<%= Bills.class.getName()%>" 
	hidddenColumnsIndex="0,6,8,10,13,17" 
  	aaSorting="[[ 10, 'desc' ]]" 
	addVisible="false" 
	sortedColumnIndex="0,2,4,5,7,12,17"
	defaultDate="1" 
	autoAlignDates="true"
	dataColumnToAddDefaultDateSerach="table.a.CreateDate">
	
    <searchColumnValues columnName="table.b.userIndex"><%=ParamUtil.getString(request,"userIndex") %>=<%=ParamUtil.getString(request,"userIndex")  %></searchColumnValues>
    <searchColumnValues columnName="table.a.isactive">
     <%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>
    </searchColumnValues> 
    <fnrender columnIndex="1">
        var temp = oObj.aData[1]; return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+oObj.aData[0]+')">'
    </fnrender>
    <fnrender columnIndex="3">
        return oObj.aData[3];
    </fnrender>   
	<fnrender columnIndex="6">
         return getPC(oObj.aData[0]) + ' ' + currencyFormater(getPCInvoiceAmount(oObj.aData[0]),'<%=currencyPattern%>');
    </fnrender> 
    <fnrender columnIndex="7">
        return '<%=currencySymbol%>' + ' ' + currencyFormater(oObj.aData[7],'<%=currencyPattern%>');
    </fnrender>
    <fnrender columnIndex="8">
    	 return getPC(oObj.aData[0]) + ' ' + currencyFormater(getPCUnpaidAmount(oObj.aData[0]),'<%=currencyPattern%>');
  	</fnrender>    
    <fnrender columnIndex="9">
        return '<%=currencySymbol%>' + ' ' + currencyFormater(oObj.aData[9],'<%=currencyPattern%>');
    </fnrender>
    	<fnrender columnIndex="10">
    	 return getPC(oObj.aData[0]) + ' ' + currencyFormater(getPCPaidAmount(oObj.aData[0]),'<%=currencyPattern%>');
  	</fnrender>
    <fnrender columnIndex="11">
    	var total = oObj.aData[7];
    	var unPaid = oObj.aData[9];
    	var currencySymbol = '<%=currencySymbol%>';
    	total = $.trim(total.replace(currencySymbol, ''));
    	unPaid = $.trim(unPaid.replace(currencySymbol, ''));
        return currencySymbol + ' ' + currencyFormater((parseFloat(total) - parseFloat(unPaid)),'<%=currencyPattern%>');
    </fnrender>
    <fnrender columnIndex="15">
    	return showStatus(oObj.aData[7],oObj.aData[11],oObj.aData[14],oObj.aData[15]);
  	</fnrender>
    <fnrender columnIndex="16">
    	return returnMenu(oObj.aData[0]);
  	</fnrender>
  	<actionHTML>
    	<alepo-core:button id="paymentallocation-button" class="delete-button viewAllocationButton" style="display:none;" languageKey="VIEW_PAYMENTS" onClick="return viewAllocatedPayments();"/>
    </actionHTML>  
</alepo-datatable:datatable>