<jsp:directive.page isELIgnored="false"/>
<%@include file="../../init.jsp"%>
<jsp:directive.page import= "java.time.temporal.ChronoUnit"/>
<jsp:directive.page import= "org.apache.commons.lang.time.DateUtils"/>
<jsp:directive.page import= "com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import= "org.apache.commons.lang.StringUtils"/>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>

<%
	String recId = request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberObj.getSubscriberIndex());
    Boolean emailFlag = false;
    if(!StringUtils.isEmpty(subscriberDetail.getEmail()))
	{
		emailFlag = true;
	}		
	
	
	PortletURL proformaInvoice = renderResponse.createActionURL();
	proformaInvoice.setParameter("struts_action", "/ase/proformainvoice_action");
	proformaInvoice.setParameter("CMD", "generateProformaInvoice");
	proformaInvoice.setParameter("subscriberId", subscriberObj.getSubscriberId());
	
	PortletURL getGeneratedProformaInvoice = renderResponse.createActionURL();
	getGeneratedProformaInvoice.setParameter("struts_action", "/ase/proformainvoice_action");
	getGeneratedProformaInvoice.setParameter("CMD", "getProformaInvoice");
	
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("struts_action", "/ase/viewtestinvoices_view");
	downloadURL.setParameter("CMD", "downloadFile");
	downloadURL.setParameter("templateName","testinvoice.rptdesign");
	downloadURL.setParameter("testInvoice","true");
	downloadURL.setParameter("proformaInvoice","true");

	
	actionURL.setParameter("struts_action", "/ase/viewtestinvoices_view");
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
	function loadProformaInvoice(proformaInvoiceRowMap,billIndex,total)
	{		
		var TotalAmount = currencyFormater(proformaInvoiceRowMap[0].total);
		var startDate = new Date(proformaInvoiceRowMap[0].billstartdate); 
		var endDate = new Date(proformaInvoiceRowMap[0].billenddate); 
		createDate = proformaInvoiceRowMap[0].createdate; 
		invoicePath = new Date(proformaInvoiceRowMap[0].invoicepath); 
		
		var date = startDate.format('M d, Y') + " - " + endDate.format('M d, Y');
		var invoiceHeader = 	"	<tr> " +
									"	<td> " +
									"		<label style='text-align:left;'><liferay-ui:message key='INVOICE_NUMBER'/></label> " +
									"	</td> " +
									"	<td colspan=2> " +
									"		<label style='text-align:left;'>" + billIndex + "</label> " + 
									"	</td>" +
								"	</tr>"	+
								"	<tr rowspan=2> " +
									"	<td> " +
									"		<label style='text-align:left;'><liferay-ui:message key='INVOICE_PERIOD'/></label> " +
									"	</td> " +
									"	<td colspan=2> " +
									"		<label style='text-align:left;'>"+date+"</label> " + 
									"	</td>" +
								"	</tr>"+
								"	<tr><td>&nbsp;</td><td>&nbsp;</td>"+
								"	</tr>";
		$("#invoiceTable").append(invoiceHeader);	
		var invoiceTableHeader = "<tr> " +
								"	<td width='20%'> " +
								"		<label style='text-align:right;'><liferay-ui:message key='SR_NO'/></label> " +
								"	</td> " +
								"	<td width='20%'> " +
								"		<label style='text-align:left;'><liferay-ui:message key='ITEM_CODE'/></label> " + 
								"	</td>" +
								"	<td width='40%'> " +
								"		<label style='text-align:left;'><liferay-ui:message key='ITEM_DESCRIPTION'/></label> " + 
								"	</td>" +
								"	<td width='20%'> " +
								"		<label style='text-align:left;'><liferay-ui:message key='AMOUNT'/></label> " + 
								"	</td>" +
								"</tr>";	
		$("#invoiceTable").append(invoiceTableHeader);
		var invoiceRow = "<tr> " +
								"	<td> " +
								"		[BILLSECTIONINDEX]" +
								"	</td> " +
								"	<td> " +
								"		[CONFIG_VALUE] " + 
								"	</td>" +
								"	<td> " +
								"		[REMARKS] " + 
								"	</td>" +
								"	<td> " +
								"		[CHARGE]" + 
								"	</td>" +
								"</tr> ";
									
		var tempServiceName = "";
		
		for(var j = 0; j < proformaInvoiceRowMap.length; j++)
		{
			
			var updatedInvoiceRow = invoiceRow;
				
			var billsectionindex = proformaInvoiceRowMap[j].billsectionindex;
			var remark = proformaInvoiceRowMap[j].remark;
			var charge = proformaInvoiceRowMap[j].charge;
			var configValue = proformaInvoiceRowMap[j].configvalue;
			
			updatedInvoiceRow = updatedInvoiceRow.replace('[BILLSECTIONINDEX]', billsectionindex);
			updatedInvoiceRow = updatedInvoiceRow.replace('[CONFIG_VALUE]', configValue);
			updatedInvoiceRow = updatedInvoiceRow.replace('[REMARKS]', remark);			
			updatedInvoiceRow = updatedInvoiceRow.replace('[CHARGE]', currencyFormater(charge));
			
			$("#invoiceTable").append(updatedInvoiceRow);
			
		}
		$("#invoiceTable").append("<tr style=' border-top: thin solid; border-bottom: thin solid;'><td colspan = 2><label style='text-align:left;'><liferay-ui:message key='INVOICE_TOTAL'/><label></td><td></td><td>"+TotalAmount+"</td></tr>");
	}
	function openInvoicePopUp() {	
		window.open('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+<%=recId%>+'&invoicePath'+invoicePath);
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
			
		$.getJSON('<%=downloadURL%>&billIndex='+billIndex+'&createDate='+createDate+'&userIndex='+<%=recId%>+'&invoicePath'+invoicePath,function(data){
			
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
.column td{
	padding: 5px;
}

</style>	
<fieldset>
	<form id="alepo-proformaInvoice-fm" name="<portlet:namespace/>fm"  method="POST">

		<table  class="taglib-search-iterator">
			

		<fieldset class="ui-accordion-header">
			
			<table style="padding:10px 10px 20px 20px" class="column">
				<tbody id="invoiceTable">
				</tbody>
			</table>
			
		</fieldset>
		<br>
		<hr>
		<br>
		<div class="actions">
			<input type="button" class="save-button" id="terminateContractSubmitBTN" value="<liferay-ui:message key="DOWNLOAD"/>" onclick="return openInvoicePopUp()" /> 
			<input type="button" class="email-button" value="<liferay-ui:message key="SEND_EMAIL"/>"  onclick="sendEmail();" />
		</div>
		
		</table>
	</form>
</fieldset>