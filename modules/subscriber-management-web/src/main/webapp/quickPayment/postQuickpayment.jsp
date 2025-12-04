<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.utils.constants.AdminConstants" %>

	<%
	
	actionURL.setParameter("CMD","postAmount");	
	actionURL.setParameter("paymentMethod","0");
	PortletURL currencyExchangeRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    currencyExchangeRateURL.setParameter("mvcPath", "/quickPayment/view.jsp");
    currencyExchangeRateURL.setParameter("CMD", "convertCurrency");
    String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", "");
    String foreignCurrencyName = ConfUtil.getInstance().getKeyValue("Constants", "ForeignCurrencyName", "");
    ResourceURL downloadResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloadResource.setParameter("CMD", "generateReport");
  	downloadResource.setParameter("dir", "payment_receipt");
  	downloadResource.setParameter("group", "Misc");
  	downloadResource.setParameter("key", AdminConstants.getTemplatesFolderPath());
  	downloadResource.setParameter("design-file", "paymentreceipt.rptdesign");
  	downloadResource.setParameter("downloadRequest", "downloadRequest");
	%>

<script type="text/javascript">	
	jQuery(document).ready(function() { 
		$('.save-button').hide();	
		$('.amount').hide();
		var actionHTML;	  
	   $('#postquickPayment').ajaxForm({		 
		dataType: 'json',
			beforeSubmit: function(arr, $form, options) {
				$('.response').remove();   			
				if($('#postquickPayment').valid() && checkCurrency(true)){
					// Get field to remove based on payment type
					const fieldToRemove = $('#billsSelect').val() == 0 ? 'invoiceNumber' : 'amount';
        			// Find and remove the field from the array
        			const index = arr.findIndex(item => item.name === fieldToRemove);
        			if(index !== -1) {
            			arr.splice(index, 1);
        			}
					actionHTML = $('#postquickPayment').find('.actions').html();
					$('#postquickPayment').find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
					return true;
				} 
				return false;
			}, 
			success: function(data) {
				if(data.statusCode == 0){
					$("#postquickPayment")[0].reset();
					$(".subscriberDetails").hide();	
					$(".search-button").show();
					$(".reset-button").show();
					$("#quickUserSearch")[0].reset();
					$('#postquickPayment').find('.actions').html(actionHTML);
					var message = data.statusText +  data.additional.paymentNumber;
					var invoicePopup = '<a id="paymentView" href="javascript: ;;"  onclick="openInvoicePopUp('+ data.additional.paymentNumber + ',this);" > View </a>';
					showSuccessAlert('postquickPayment', message + invoicePopup, 10000);
					$('.save-button').hide();
				}else{
					$('.processing').removeClass('processing');
					var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
					$('#postquickPayment').find('.actions').html(actionHTML);			
					showErrorAlert('postquickPayment',data.statusText);
				}
			}
		});
   });
	
	function validatePayment(){		
		if($('#billsSelect option').length > 1 && $(".manualPayment").val() > 0){
			var message="<liferay-ui:message key='OUTSTANDING_INVOICES'/>";
			if (confirm(message)) {
				return true;
			} else {
				return false;
			}
		}
	}
    
	function checkCurrency(validate)
	{
		 var inputAmount;		
		 if($('#billsSelect').val() == 0){
			 inputAmount =  $("#manualPayment").val();
		 }else{
			inputAmount = $(".amount").val();	
		 }				
		 if(inputAmount <=0 ){
			 alert("Payment amount must be > 0")
			 return false;
		 }
         var inputInvoiceNumber = $.trim($("#invoiceNumber").val());		 
		 $("#exchangeRateDiv").hide();
		 $('.response').remove();		 		 		
		 var paymentCurrency = $("#paymentCurrency option:selected").val();
		 var subscriberIndex = $("#subscriberIndex").val();
		 var postData = {"exchangeCurrency":paymentCurrency,"subscriberIndex":subscriberIndex};
		 if(paymentCurrency !='<%=defaultCurrency%>'){
		 if(inputAmount > 0){
			 postData.amount = inputAmount;
		 }else{
			 postData.invoiceNumber = inputInvoiceNumber;
		 }
		 processAjaxPostRequest('<%=currencyExchangeRateURL%>',postData,function(err,data){
			 if(err){
				 alert(err);
				 return;
			 }
			 if(data.statusCode == '0'){
				var response = data.additional;	
				$("label[for=currencyExchangeRate]").html(response.exchangeRate);
				$("label[for=totalAmountToPost]").html(response.totalAmountToPost);
				$("label[for=defaultCurrencyName]").html(response.defaultCurrency);
				$("label[for=totalForeignCurrencyCharge]").html(response.totalForeignCurrencyCharge);
				$("#exchangeRateDiv").show();	
				$('.processing').removeClass('processing');
		 	 }else{	
				$('.processing').removeClass('processing');
		 		$('#postquickPayment').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
		 	 }
		 });	
		 }         
		 return true;
	}

	function openInvoicePopUp(pKey, ele){
		var fileName = "paymentReceipt"+pKey+"."+"<%=CommonUtils.getRPTFileExtension()%>";
		window.open('<%=downloadResource%>&fileName='+fileName+'&paymentnumber='+pKey);
		return false;
	}
</script>

<div class="card">
	<form id="postquickPayment" name="<portlet:namespace/>fm" class="crudform" action="<%=actionURL %>" method="POST">
		<div class="subscriberDetails" style="display:none">
			<div class="alepo-card-body">	
			<div class="row px-4 taglib-search-iterator">
					<input type="hidden" class="subscriberId" name="subscriberId" value=""/>
					<input type="hidden" name="identifier" class="serviceIdentifier" />
					<input type="hidden" name="mobile" class="mobile" /> 
					<%	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
						<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
					<%	} %>			
					<alepo-core:div class="col-md-6 pb-2 pt-2">
						<alepo-core:div class="row"><label><alepo-core:message key="NAME"/></label>
						<span id="userName" class="ml-4"> </span> <input type="hidden"  readonly="readonly" name="userName" /></alepo-core:div>
					</alepo-core:div>			
					<alepo-core:div class="col-md-6 pb-2 pt-2">
						<alepo-core:div class="row"><label><alepo-core:message key="CURRENT_BALANCE" /></label>
						<span id="outStandingBalance" class="ml-4"> </span></alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row"><label><alepo-core:message key="INVOICE"/></label></alepo-core:div>
						<alepo-core:div class="row"><select id="billsSelect" onchange="appendPayment();"> 
								<option value="0">None </option>
							</select> 
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row pt-4 mt-1">
							<label> <liferay-ui:message key="TRANSACTION_TYPE" /> <font color="red">*</font></label>
							<alepo-core:div id="transactionType" class="row pl-2">
							<alepo-core:div class="col-md-1 pb-2">
								<input type="radio" id="credittransaction" dependson="credit" checked="checked" name="transactionType" class="credit"  value="Credit"/>
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">
								<label><alepo-core:message key="CREDIT"/></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-1 pb-2">	
								<input type="radio" id="debittransaction" dependson="debit" name="transactionType" class="debit"  value="Debit"/>						
							</alepo-core:div>
							<alepo-core:div class="col-md-4 pb-2">	
								<label><alepo-core:message key="DEBIT"/></label>
							</alepo-core:div>	
							</alepo-core:div>
							<span id="transType" class="pl-2"> </span>					
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row"><label><alepo-core:message key="PAYMENT_PAYMENT_AMOUNT"/></label><font color="red">*</font></alepo-core:div>
						<alepo-core:div class="row"><input type="hidden" class="invoiceNumber"  readonly="readonly" name="invoiceNumber" />
							<span id="invoiceAmount"> </span>
							<alepo-core:div class="col-md-5 px-0 pb-2 amount">
								<input type="text"  readonly="readonly" name="invoiceAmount" class="amount" />
							</alepo-core:div>
							<alepo-core:div class="col-md-5 px-0 pb-2 manualPayment">
								<input type="text" class="manualPayment required number" id="manualPayment" name="amount" /> 
							</alepo-core:div>	
							<alepo-core:div class="col-md-5 px-0 pb-2">
								<alepo-core:select name="paymentCurrency" id="paymentCurrency" onchange="checkCurrency()" configGroup="PreferredCurrency">
									<option value="<%=defaultCurrency%>"><%=defaultCurrency%></option>
									<% 	if(foreignCurrencyName!=null && !foreignCurrencyName.equals(defaultCurrency)) { %>
										<option value="<%=foreignCurrencyName%>"><%=foreignCurrencyName%></option>
								  <% 	} %>
								</alepo-core:select>
							</alepo-core:div>
							<alepo-core:div class="col-md-2 px-0 pb-2 pt-2">
								<alepo-core:message key="CASH" /> 
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div class="row">
							<label> <liferay-ui:message key="Comments" /> <font color="red">*</font> </label> 
						</alepo-core:div>
						<alepo-core:div class="row"> 
							<textarea id="operationComment" name="description" maxchars="750" cols="30" rows="5" class="required"></textarea>
							</alepo-core:div>
					</alepo-core:div>
			</div>
			</div>	
			
			<div class="actions alepo-card-footer mx-2">
				<button type="submit" class="save-button" onclick="return validatePayment();"><i class="fa-solid fa-circle-check btn-icon"></i> <alepo-core:message key='SUBMIT'/></button>
                <button type="reset" class="cancel-button" onclick="onfailureExecute();$('.response').remove();"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key='CANCEL'/></button>
			</div>	
		</div>
	</form> 
</div>	
			
