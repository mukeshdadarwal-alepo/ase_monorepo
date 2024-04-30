<jsp:directive.include file="../init.jsp" />
<%@page import="com.alepo.se.crm.reseller.model.Affiliates"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil"%>
<%
	boolean isFromCust360 = GetterUtil.getBoolean(ParamUtil.getString(request, "from360"),false);
	Map<String, String> paymentMethodMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "paymentMethods");
	String userId = ParamUtil.getString(request,"userId");
	String userIndex = ParamUtil.getString(request,"userIndex");
	long subscriberIndex = GetterUtil.getLong(userIndex,0);
	PortletURL openPaymentAllocatationPopup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
  	openPaymentAllocatationPopup.setParameter("mvcPath", "/paymentlogs/paymentallocation_list.jsp");
  	openPaymentAllocatationPopup.setParameter("CMD", "paymentAllocationPopup"); 
  	openPaymentAllocatationPopup.setWindowState(LiferayWindowState.POP_UP);
	ResourceURL downloadResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadResource.setParameter("CMD", "generateReport");
	downloadResource.setParameter("dir", "payment_receipt");
	downloadResource.setParameter("group", "Misc");
	downloadResource.setParameter("key", "GlobalFileBasePath");
	downloadResource.setParameter("design-file", "paymentreceipt.rptdesign");
	downloadResource.setParameter("downloadRequest", "downloadRequest");

	String searchColumns = "table.Payments.paymentNumber,table.Payments.paymentReceiver,table.Payments.paymentMethod,[d]table.Payments.createDate";
	if(!isFromCust360){
	    searchColumns = "table.users.userId,table.Payments.paymentNumber,table.Payments.paymentReceiver,table.Payments.paymentMethod,[d]table.Payments.createDate";
	}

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
<script type="text/javascript">
	var paymentMethodMap = new Map();
    
	 function sendEmail(pKey, ele) {
			$.ajax({
				type: 'POST',
				url: '<%=ctxPath%>/paymentlogs/payments_popup.jsp',
			//	async:   false,
				dataType: 'json',
				data: {"paymentIndex":pKey,"sendEmail":1,"userIndex":"<%=userIndex%>"},
				beforeSend: function(){
			     	$('.response').remove();
				    return true;
				},
				complete: function(data) {
				 var response =data.responseText;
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
				oPayments.draw(false);
			}, 
			error: function(){
				$("#initerswitchstatus").html("<span style='color:red; font-weight:bold'>Unable to connect to payment gateway for now!!, for transaction refrence: "+transactionreference+"</span>");
				$.unblockUI();
			}
		});
	}

	function getEditUrl(pKey,language,ele)
	{
		var fileName = "paymentReceipt"+pKey+"."+"<%=CommonUtils.getRPTFileExtension()%>";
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
			url: '<%=ctxPath%>/paymentlogs/payments_popup.jsp',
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
					
					modalPopup("View Invoice",'<%=ctxPath%>/paymentlogs/download_invoice.jsp?downloadFile='+data.downloadFilePath);	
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
			$("[name='table.users.userId']").val('<%=userId%>');
			$("[name='table.users.userId']").attr('readonly', 'readonly');
			oPayments.draw(true);
		<%}%>
	}
	
	jQuery(document).ready(function() {
		<%if(StringUtils.isNotEmpty(userId)){%>
			$("[name='table.users.userId']").val('<%=userId%>');
			$("[name='table.users.userId']").attr('readonly', 'readonly');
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
			modalPopup('<liferay-ui:message key="PAYMENTS_ALLOCATIONS" />', allocatePaymentUrl,'800','500');
		}
		else
		  return false;
    }
    function toggleDropdown(element) {
            var dropdown = element.querySelector('ul');
            dropdown.style.display = (dropdown.style.display === 'none' || dropdown.style.display === '') ? 'block' : 'none';
            var actionmenu = document.querySelectorAll("#paymentActionmenu");
            actionmenu.style.display = "none";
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
  	
	function returnMenu(index,language) {
		var str='';
		str += '<div tabindex="0" style="position: relative; display: inline-block;" onclick="toggleDropdown(this);">';
        str += '<i id="paymentActionmenu" class="fa-solid fa-bars"></i>';
        str += '<ul style="list-style-type: none; margin: 0; padding: 0; position: absolute; display: none; background-color: #f9f9f9; min-width: 160px; box-shadow: 0px 8px 16px 0px rgba(0,0,0,0.2);">';
        str += '<li>';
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
  	
	function pushFunctionPaymentsLogs(formId, data){
	<%if(isFromCust360){%>
		data['appFilter']= "table.users.userIndex:<%=userIndex%>";
	<%}%>
	}
</script>
<alepo-datatable:datatable tableIdentifier="oPayments"
	datatableColumns="
		checkBox,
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
		ACTIONS,
		table.UserDetails.language"
	searchColumns="<%=searchColumns %>"
	queryId="paymentLogs.list" 	
	languageKeyPrefix="PaymentLogs"
	entityClass="<%= Payments.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="5,10,11,12,14,15,16,17,18,19,20,21,22,23,24,26"
	sortedColumnIndex="1"
	addVisible="false"
	deleteVisible="false"
	defaultDate="1"
	usePostMethod="true"
	deleteKeyColumnIndex="1"
	beforecallbackfunction="pushFunctionPaymentsLogs"
	dataColumnToAddDefaultDateSerach="table.paymentLogs.createDate"
	aaSorting="[[1,'desc']]">
	<searchColumnCriterias columnName="table.Payments.paymentMethod">        
	</searchColumnCriterias>
	<searchColumnValues columnName="table.Payments.paymentMethod">
        <%= SearchCriteriasHelper.getCriteriaByMap(paymentMethodMap, true)%>
	</searchColumnValues>
	
	<fnrender columnIndex="25">
		var language="'" + row['language'] + "'";
		return returnMenu(row['paymentNumber'],language);
	</fnrender>
	<fnrender columnIndex="2"> 
		   return getPaymentMethod(row['paymentMethod']);
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="paymentallocation-button" class="oPayments_delete-button delete-button float-right btn btn-primary" style="display:none;" languageKey="VIEW_ALLOCATIONS" onClick="return viewAllocations();"/>
    </actionHTML>
</alepo-datatable:datatable>