<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.product.ase.model.Affiliates"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import= "com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.action.GenericAction"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.ConfUtil"/>
<alepo-core:help name="viewPayments-guide"/>

<%
	String strutsActionPath = "/ase/querytransaction_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	Map<String, String> paymentMethodMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "paymentMethods");
	String userId = ParamUtil.getString(request,"userId");
	String userIndex = ParamUtil.getString(request,"userIndex");
	long subscriberIndex = GetterUtil.getLong(userIndex,0);
	PortletURL openPaymentAllocatationPopup = renderResponse.createRenderURL();
  	openPaymentAllocatationPopup.setParameter("struts_action", "/ase/paymentlogs_action");
  	openPaymentAllocatationPopup.setParameter("CMD", "paymentAllocationPopup"); 
  	openPaymentAllocatationPopup.setWindowState(LiferayWindowState.EXCLUSIVE);
	ResourceURL downloadResource = renderResponse.createResourceURL();
  	downloadResource.setParameter("struts_action", "/ase/cashregister_view");
  	downloadResource.setParameter("CMD", "generateReport");
  	downloadResource.setParameter("dir", "payment_receipt");
  	downloadResource.setParameter("group", "Misc");
  	downloadResource.setParameter("key", "GlobalFileBasePath");
  	downloadResource.setParameter("design-file", "paymentreceipt.rptdesign");
  	downloadResource.setParameter("downloadRequest", "downloadRequest");
    
    
  	String pushVariables="";
  	long affiliateIndex=LiferayExtensionHelper.getLoggedInAffiliateIndex();
  	if(affiliateIndex>0){
		try{
		    Affiliates affiliates=AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
		 	if(affiliates.getUserIndex() != subscriberIndex){
		 	   pushVariables="appFilter=table.Payments.paymentReceiver:" + user.getScreenName(); 	    
		 	}   
		}catch(Exception e){}
  	}
%>
<style type="text/css">
  	.viewAllocationButton {
    	background: transparent url("/wintersky-theme/images/ase/Expand.png") no-repeat scroll 5px 50% !important;
	}
</style>
<script type="text/javascript">
	var paymentMethodMap = new Map();
    
	 function sendEmail(pKey, ele) {
		var downlading;
			$.ajax({
				type: 'POST',
				url: '<%=ctxPath%>/html/paymentlogs/payments_popup.jsp',
			//	async:   false,
				dataType: 'json',
				data: {"paymentIndex":pKey,"sendEmail":1,"userIndex":"<%=userIndex%>"},
				beforeSend: function(){
			     	$('.response').remove();
				    return true;
				},
				complete: function(data) {
				 var response =data.response;
				 var res = response.split("}{");
				 var codepair = res[1].split(",");
				 var code =  codepair[0].split(":");
				      if(code[1]==="\"1000\"")
					  {
						  alert("\nThe payment receipt is successfully sent to registered email address\n");
					  }
					  else if(code[1]==="\"9999\"")
					  {
						 alert("\nEmail address not found.Please update subscriber's email address\n");
					  }
					  else {
						   alert("\nunknown error!!\n");
					  }
				}
			});
	}
	
		
	function getResponse(paymentLogIndex,transactionreference)
	{
		$.blockUI({ message: "<h2><img src='/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
		$.ajax({
			type: "POST",
			url: "<%=actionURL%>",
			dataType: "json",
			data: { 
				"paymentLogIndex": paymentLogIndex
			},
			success: function(jsonResult) {
				if(jsonResult.statusCode=="0")
				{
					var message = "";
					if(jsonResult.paymentStatus=="0" || jsonResult.paymentStatus=="00")
					{
						message = "transaction "+transactionreference+"  was a successful";
						if(jsonResult.processCode=="0"){
							message+=" and processed successfully.";
						}else{
							message+=" but <span style='color:red; font-weight:bold'>failed to process payment["+jsonResult.processMessage+"]</span>";
						}
					}
					else
					{
						message = "transaction "+transactionreference+"  was a failed.";
					}
					$("#initerswitchstatus").html(" <span style='color:green; font-weight:bold'> "+message+" </span>");	
				}
				else
				{
					$("#initerswitchstatus").html(" <span style='color:red; font-weight:bold'>Failed to query transaction Reference ["+transactionreference+"] </span>");
				}
				$.unblockUI();
				oPayments.fnDraw(false);
			}, 
			error: function(){
				$("#initerswitchstatus").html("<span style='color:red; font-weight:bold'>Unable to connect to payment gateway for now!!, for transaction refrence: "+transactionreference+"</span>");
				$.unblockUI();
			}
		});
	}

	function getEditUrl(pKey,language,ele)
	{
		var fileName = "paymentReceipt"+pKey+".pdf"
		if(language!=null && language!=""){
			window.open('<%=downloadResource%>&fileName='+fileName+'&language='+language+'&paymentnumber='+pKey);
		}
		else{
		window.open('<%=downloadResource%>&fileName='+fileName+'&paymentnumber='+pKey);
		}

	}


	function openInvoicePopUp(invoiceNumber, ele)
	{
		var downloading;
		$.ajax({
			type: "GET",
			url: '<%=ctxPath%>/html/paymentlogs/payments_popup.jsp',
		//	async:   false,
			dataType: 'json',
			data: {'paymentIndex':invoiceNumber},
			beforeSend: function(){
				downloading = $(ele).html();
				$(ele).html('<span class="processing">&nbsp;</span>');
			},
			success: function(data)
			{
				if(data.downloadFilePath!=null&&data.downloadFilePath!='undefined'){
					
					popup("View Invoice",'<%=ctxPath%>/html/paymentlogs/download_invoice.jsp?downloadFile='+data.downloadFilePath);	
				}
				$(ele).html(downloading);
			},
			error: function(data)
			{
				$(ele).html(downloading);
			}
		});
	}

	function getPaymentMethod(paymentMethodKey) 
	{
	<%	Set<String> paymentMethodKeySet = paymentMethodMap.keySet();
		Iterator<String> setIterator = paymentMethodKeySet.iterator();
		while(setIterator.hasNext()) 
		{
			String key = setIterator.next();
			String value = paymentMethodMap.get(key);
	%>
			paymentMethodMap.set('<%=key%>','<%=value %>');
	<%	}	%>
		var paymentMethodValue = "";
		paymentMethodValue = paymentMethodMap.get(paymentMethodKey);
		return paymentMethodValue;
	}
	
	function excludeReset()
	{
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.users.userId]').val('<%=userId%>');
			$('[name=table.users.userId]').attr('readonly', 'readonly');
			oPayments.fnDraw(true);
		<%}%>
	}
	
	jQuery(document).ready(function() {
		 $('[name=table.Payments.paymentMethod]').attr('style','width:268px;height:22px;'); 
		<%if(StringUtils.isNotEmpty(userId)){%>
			$('[name=table.users.userId]').val('<%=userId%>');
			$('[name=table.users.userId]').attr('readonly', 'readonly');			
		<%}%>				
		
	});
	
	function viewAllocations() 
    {
		var paymentArray = new Array();
		paymentArray = getPaymentIdList();
		if(paymentArray.length > 0)
		{
		  	var allocatePaymentUrl = '<%=openPaymentAllocatationPopup%>' +
		        '&paymentIndex=' + paymentArray;
			popup("Payment Allocations", allocatePaymentUrl);
		}
		else
		  return false;
    }
    
	function getPaymentIdList()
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
		      		alert("Please select single payment entry to view allocations");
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
	
  function returnMenu(index,language){
	var str='';
	str=str+'<div tabindex="0" class="onclick-dropdown"> <img id="ReceiptActionmenu" src="/wintersky-theme/images/navigation/MenuIcon.png" style="height:30px;float:left;padding-left:20px;">';
	str=str+'<ul class="onclick-dropdown-content">';
	str=str+'<li>';
	str=str+'<a href="javascript:;;" onclick="return getEditUrl('+index+','+language+',this);"> View/Download</a>';
	str=str+'</li>';
	<%if(roleBasedAccess.isShowable("EmailPaymentReceipt")){%>
	str=str+'<li>';
	str=str+'<a href="javascript:;;" id="sendPaymentReceipt" onclick="return sendEmail('+index+',this);"><liferay-ui:message key="SEND_EMAIL" /></a>';
	str=str+'</li>';
	<%}%>
	str=str+'</ul>';
	str=str+'</div>';
    return str;
  }	
</script>

<alepo-datatable:datatable tableIdentifier="oPayments"	
	datatableColumns="
		table.Payments.paymentNumber,
		table.Payments.paymentMethod,
		table.users.userId,
		table.Payments.amount,
		table.Payments.paymentInfo2,
		[cf]table.Payments.transactionFee,
		table.Payments.paymentReceiver,
		[d]table.Payments.createDate,
		table.Payments.remark,
		table.Payments.exported1,
		table.Payments.prepayCardId,
		table.Payments.paymentCurrency,
		table.Payments.paymentCurrencyRate,
		table.Payments.paymentInfo1,
		table.Payments.paymentInfo3,
		table.Payments.paymentInfo4,
		table.Payments.paymentInfo5,
		table.Payments.paymentInfo6,
		table.Payments.paymentInfo7,
		table.Payments.paymentInfo8,
		table.Payments.paymentInfo9,
		table.Payments.paymentInfo10,
		table.Payments.customDate1,
		table.Payments.customDate2,
		Actions,
		table.UserDetails.language,
    	checkBox"
	searchColumns="
		table.users.userId,
		table.Payments.paymentNumber,
		table.Payments.paymentReceiver,
		table.Payments.paymentMethod,
		[d]table.Payments.createDate"
	queryId="paymentLogs.list" 	
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="PaymentLogs"
	entityClass="<%= Payments.class.getName()%>"
	hidddenColumnsIndex="4,9,10,11,13,14,15,16,17,18,19,20,21,22,23,25" 
	sortedColumnIndex="0"
	aaSorting="[[ 0, 'desc' ]]"
	addVisible="false"
	defaultDate="1"
	deleteVisible="false"
	dataColumnToAddDefaultDateSerach="table.paymentLogs.createDate">
	<searchColumnCriterias columnName="table.Payments.paymentMethod">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.Payments.paymentMethod">
         <%= SearchCriteriasHelper.getCriteriaByMap(paymentMethodMap, true)%>
	</searchColumnValues>
	 
	<fnrender columnIndex="24">
		var language="'" + oObj.aData[25] + "'";
		return returnMenu(oObj.aData[0],language);
	</fnrender>
	
	<fnrender columnIndex="1"> 
		   return getPaymentMethod(oObj.aData[1]);
	</fnrender>
	<fnrender columnIndex="3"> 
		var transactionValue=oObj.aData[3];
		if(transactionValue>0){
			return '<span style="color:green">'+parseFloat(transactionValue)+'<span>';
		}else{
			return '<span style="color:red">'+parseFloat(transactionValue)+'<span>';
		}
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="paymentallocation-button" class="delete-button viewAllocationButton" style="display:none;" languageKey="VIEW_ALLOCATIONS" onClick="return viewAllocations();"/>
    </actionHTML>
</alepo-datatable:datatable>