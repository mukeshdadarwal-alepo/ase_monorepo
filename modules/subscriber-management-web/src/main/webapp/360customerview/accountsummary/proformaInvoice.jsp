
<%@include file="../../init.jsp"%>






<%
	String recId = request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberObj.getSubscriberIndex());
    Boolean emailFlag = false;
    if(!StringUtils.isEmpty(subscriberDetail.getEmail()))
	{
		emailFlag = true;
	}

    String pName = "viewtestinvoices_WAR_subscribermanagement";
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	PortletURL proformaInvoice = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);
	proformaInvoice.setParameter("CMD", "generateProformaInvoice");
	proformaInvoice.setParameter("subscriberId", subscriberObj.getSubscriberId());

	PortletURL getGeneratedProformaInvoice = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);
	getGeneratedProformaInvoice.setParameter("CMD", "getProformaInvoice");

	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("CMD", "downloadFile");
	downloadURL.setParameter("templateName","testinvoice.rptdesign");
	downloadURL.setParameter("testInvoice","true");
	downloadURL.setParameter("proformaInvoice","true");



	actionURL.setParameter("CMD", "emailProformaInvoice");
	actionURL.setParameter("templateName","testinvoice.rptdesign");
	actionURL.setParameter("testInvoice","true");
	actionURL.setParameter("subscriberId", subscriberObj.getSubscriberId());
	String currencyFormat = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");

%>

<script type="text/javascript">

	jQuery(document).ready(function() {
		generateProformaInvoice();
		makeAjaxSubmit('alepo-terminateContract-fm', true, true);
	});
	var billIndex;
	var createDate;
	var invoicePath;
	var downloadFilePath;

	function onSuccessExecute(data)
	{

	}

	function generateProformaInvoice()
	{
		var subscriberId = "<%=subscriberObj.getSubscriberId()%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=proformaInvoice%>',
			data: {"subscriberId":subscriberId},
			success: function(json)
			{

				if(json.statusCode == 0)
				{

					var str = json.additional.proformabill.split(",");
					billIndex = str[0].split("=")[1].trim();
					var total = str[1].split("=")[1].trim();
					getProformaInvoice(billIndex,total);
				}
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}

	function getProformaInvoice(billIndex,total)
	{
		var subscriberId = "<%=subscriberObj.getSubscriberId()%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=getGeneratedProformaInvoice%>',
			data: {"billIndex":billIndex},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.rowMap !== 'undefined')
					{
						var proformaInvoiceRowMap = json.additional.rowMap;
						loadProformaInvoice(proformaInvoiceRowMap,billIndex,total);
					}
				}
				else
				{
					$("#terminateContractSubmitBTN").hide();
				}
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}
	function formatDate(dateString) {
		  const options = { year: 'numeric', month: 'long', day: 'numeric' };
		  const date = new Date(dateString);
		  return date.toLocaleDateString('en-US', options);
	}
	function loadProformaInvoice(proformaInvoiceRowMap, billIndex, total) 
	{
      var TotalAmount = currencyFormater(proformaInvoiceRowMap[0].total);
      var startDate = new Date(proformaInvoiceRowMap[0].billstartdate);
      var endDate = new Date(proformaInvoiceRowMap[0].billenddate);
      createDate = proformaInvoiceRowMap[0].createdate;
      invoicePath = proformaInvoiceRowMap[0].invoicepath;
      const inputStartDate = startDate;
      const formattedStartDate = formatDate(inputStartDate);
      const inputEndDate = endDate;
      const formattedEndDate = formatDate(inputEndDate);

      var date = formattedStartDate + " - " + formattedEndDate;

      // Invoice header section
      var invoiceHeader = '<tr>' +
        '<td class="font-weight-bold text-left" width="25%"><liferay-ui:message key="INVOICE_NUMBER"/></td>' +
        '<td class="text-left" colspan="2">' + billIndex + '</td>' +
        '</tr>' +
        '<tr>' +
        '<td class="font-weight-bold text-left"><liferay-ui:message key="INVOICE_PERIOD"/></td>' +
        '<td class="text-left" colspan="2">' + date + '</td>' +
        '</tr>' +
        '<tr><td colspan="3" class="pb-3"></td></tr>';

      $("#invoiceTable").append(invoiceHeader);

      // Invoice items header
      var invoiceTableHeader = '<tr class="invoice-header">' +
        '<th class="text-center" width="10%"><liferay-ui:message key="SR_NO"/></th>' +
        '<th class="text-left" width="20%"><liferay-ui:message key="ITEM_CODE"/></th>' +
        '<th class="text-left" width="50%"><liferay-ui:message key="ITEM_DESCRIPTION"/></th>' +
        '<th class="text-right" width="20%"><liferay-ui:message key="AMOUNT"/></th>' +
        '</tr>';

      $("#invoiceTable").append(invoiceTableHeader);

      // Process invoice rows
      for(var j = 0; j < proformaInvoiceRowMap.length; j++) {
        var billsectionindex = proformaInvoiceRowMap[j].billsectionindex;
        var remark = proformaInvoiceRowMap[j].remark;
        var charge = proformaInvoiceRowMap[j].charge;
        var configValue = proformaInvoiceRowMap[j].configvalue;

        var invoiceRow = '<tr>' +
          '<td class="text-center">' + billsectionindex + '</td>' +
          '<td class="text-left">' + configValue + '</td>' +
          '<td class="text-left">' + remark + '</td>' +
          '<td class="text-right">' + currencyFormater(charge) + '</td>' +
          '</tr>';

        $("#invoiceTable").append(invoiceRow);
      }

      // Total row
      $("#invoiceTable").append('<tr class="invoice-total">' +
        '<td colspan="2" class="text-left font-weight-bold"><liferay-ui:message key="INVOICE_TOTAL"/></td>' +
        '<td></td>' +
        '<td class="text-right font-weight-bold">' + TotalAmount + '</td>' +
        '</tr>');
    }

	function openInvoicePopUp() {
		window.open('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+<%=recId%>);
		return false;
    }
	function sendEmail(){
		$("#alepo-proformaInvoice-fm .response").remove();
		var formHtml = $("#alepo-proformaInvoice-fm").html();
		if('<%=emailFlag%>' === 'false')
		{   var errorMessage ='<span class="response portlet-msg-error">Email ID not configured</span>';
			$("#alepo-proformaInvoice-fm").html(errorMessage+formHtml);
			return;
		}

		$.getJSON('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+<%=recId%>,function(data){

			if(data.downloadFilePath!=null || data.downloadFilePath!='undefined'){

				downloadFilePath = data.downloadFilePath;
				$.ajax({
					type: "POST",
					dataType: "json",
					url: '<%=actionURL%>',
					data: {"attachment":downloadFilePath},
					success: function(data)
					{
						if(data.statusCode == 0)
						{
							var sucessMessage ='<span class="response portlet-msg-success">Email Sent to customer</span>';
							$("#alepo-proformaInvoice-fm").html(sucessMessage+formHtml);

						}
					},
					error: function(data)
					{
						//$.unblockUI();
					}
				});
			}
		});


	}

	function currencyFormater(amount)
	{
		   amount =amount+"";
		   var decimalPlaces=("<%=currencyFormat%>".match(new RegExp("0", "g")) || []).length;
		   var arr = amount.split(".");
		   var totalAmount = arr[0].replace(/[^0-9 ]/g, "");
			if(arr[1] != undefined && arr[1] >0 )
			{
		     	totalAmount+="."+arr[1].replace(/[^0-9 ]/g, "");
			}
			totalAmount= parseFloat(totalAmount).toFixed(decimalPlaces);
			return totalAmount;
	}
</script>
<style>
.invoice-table {
  width: 100%;
  margin-bottom: 1rem;
}

.invoice-table th, .invoice-table td {
  padding: 0.75rem;
  vertical-align: top;
}

.invoice-header {
  background-color: var(--alepo-gray-thead);
  font-weight: bold;
}

.invoice-total {
  border-top: 1px solid #dee2e6;
  font-weight: bold;
}

.text-right {
  text-align: right !important;
}

.text-left {
  text-align: left !important;
}

.invoice-section {
  margin-bottom: 1.5rem;
}

.btn-icon {
  margin-right: 0.5rem;
}

.response {
  display: block;
  margin-bottom: 1rem;
}
</style>

<alepo-core:div class="container-fluid">
 <form id="alepo-proformaInvoice-fm" name="<portlet:namespace/>fm" method="POST">
  <alepo-core:div class="card">
   <alepo-core:div class="card-body">
    <div class="invoice-section">
     <table class="table table-borderless invoice-table" id="invoiceTable">
      <!-- JavaScript will populate this table -->
     </table>
    </div>

    <alepo-core:div class="d-flex justify-content-end mt-4">
     <button type="button" class="btn btn-primary mr-2" id="terminateContractSubmitBTN" onclick="return openInvoicePopUp()">
      <i class="fa-solid fa-download btn-icon"></i>
      <liferay-ui:message key="DOWNLOAD"/>
     </button>
     <button type="button" class="btn btn-primary" onclick="sendEmail();">
      <i class="fa-solid fa-envelope btn-icon"></i>
      <liferay-ui:message key="SEND_EMAIL"/>
     </button>
    </alepo-core:div>
   </alepo-core:div>
  </alepo-core:div>
 </form>
</alepo-core:div>