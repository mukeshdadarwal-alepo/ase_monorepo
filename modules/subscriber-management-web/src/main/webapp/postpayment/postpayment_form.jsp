<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%@page import="com.alepo.se.crm.subscriber.service.*"%>
<%@page import="com.alepo.se.crm.reseller.service.*"%>
<%@page import="com.alepo.se.crm.reseller.model.*"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.alepo.se.crm.billing.service.*"%>
<%@page import="com.alepo.se.taglib.util.*"%>
<%@page import="com.alepo.se.utils.user.UserObjectThreadLocal"%>
<%@page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"%>


<%
	boolean isAffiliate = GetterUtil.getBoolean(ParamUtil.get(request, "isAffiliate", "false"), false);
	boolean associateAffiliateWithPlan = GetterUtil.getBoolean(ParamUtil.get(request, "associateAffiliateWithPlan", "false"), false);

	String userIndex =(String) request.getParameter("recId");
	Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	SubscriberDetail userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
	long productIndex = users.getProductIndex();
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	Map<Integer, Map<String, String[]>> valueMap = new HashMap<Integer, Map<String, String[]>>();
	Map<String, String[]> operationMap = new HashMap<String, String[]>();
	Map<String, String[]> parameterMap = new HashMap<String, String[]>();
	String[] operationName = new String[1];
	String errorCode = "";
	String userId = "";
	String userType = "1";
	String mode = (String) request.getParameter("CMD");
	String invoiceNumber = request.getParameter("invoiceNumber");
	String outstandingInvoiceNumber = request.getParameter("outstandingInvoiceNumber");
	boolean isAgingFeatureEnabled = false;
	boolean restrictionForGreaterAmountThanInvoiceAmount=GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "restrictionForGreaterAmountThanInvoiceAmount", ""));
	String agingModuleContext = "";
	String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", "");
	String defaultCurrencySymbol = ConfUtil.getInstance().getKeyValue("Constants", "CurrencySymbol", "");
	String PostPaymentWithPreferredCurrency = ConfUtil.getInstance().getKeyValue("Constants", "PostPaymentWithPreferredCurrency", "");
	String userPreferredCurrency=userDetails.getPreferredCurrency();
	String foreignCurrencyName = ConfUtil.getInstance().getKeyValue("Constants", "ForeignCurrencyName", "");
	Map<String, String> preferredCurrencyMap = ConfUtil.getInstance().getKeyValues("[PreferredCurrency]", "admin.conf");
	Map<String, String> paymentMethodMap = ConfUtil.getInstance().getKeyValues("[paymentmethods]", "admin.conf");
	paymentMethodMap.remove("10");
	paymentMethodMap.remove("9");
	SubscriberState subscriberState = users.getState();
	boolean isPrepaid = true;
    if(!users.isIsAffiliate()){
        isPrepaid = users.isPrepaid();
    }
	Date forAutorenewUserExpiryDate = users.getExpiryDate();
	Date todayDate = new Date();
	boolean isBackDatedUserExpiry = false;
	boolean isPrepaidUser = false;
    ResourceURL downloadResource = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
  	downloadResource.setParameter("mvcPath", "/postpayment/postpayment_msg.jsp");
  	downloadResource.setParameter("CMD", "generateReport");
  	downloadResource.setParameter("dir", "payment_receipt");
  	downloadResource.setParameter("group", "Misc");
  	downloadResource.setParameter("key", "GlobalFileBasePath");
  	downloadResource.setParameter("design-file", "paymentreceipt.rptdesign");
  	downloadResource.setParameter("downloadRequest", "downloadRequest");
	
	if(forAutorenewUserExpiryDate != null && forAutorenewUserExpiryDate.before(todayDate))
	{
	    isBackDatedUserExpiry = true;
	}
	
	double userPaymentBalance = 0d;
	if(isAffiliate && !associateAffiliateWithPlan)
	{
	    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(users.getSubscriberId());
	    userPaymentBalance = affiliate.getUserPaymentBalance();
	    actionURL.setParameter("CMD", "postAmountForAffiliate");
	}
	else
	{
	    
	    userPaymentBalance = users.getUserPaymentBalance();
	    actionURL.setParameter("CMD", "postAmount");
	    downloadResource.setParameter("language", userDetails.getLanguage());
	}
	
	if (invoiceNumber == null) {
		invoiceNumber = "";
	}
	
	if (outstandingInvoiceNumber == null) {
		outstandingInvoiceNumber = "";
	}
	if (request.getParameter("userId") != null && !request.getParameter("userId").equals("")) 
	{
		userId = request.getParameter("userId");
	}
	if (request.getParameter("userType") != null && !request.getParameter("userType").equals("")) 
	{
		userType = request.getParameter("userType");
	}
	
	if(users.isIsAffiliate()){
        isPrepaidUser = true;
    }else{
        isPrepaidUser = users.isPrepaid();
    }
	
	// Configuration to check isAgingFeatureEnabled is enable
	if(!isPrepaidUser)
		isAgingFeatureEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("Constants", "isAgingFeatureEnabled", ""));
	
	
	actionURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL currencyExchangeRateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	currencyExchangeRateURL.setParameter("mvcPath", "/postpayment/postpayment_msg.jsp");
	currencyExchangeRateURL.setParameter("CMD", "convertCurrency");
		
	PortletURL newManualRenewURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	newManualRenewURL.setParameter("mvcPath", "/360customerview/view.jsp");
	newManualRenewURL.setParameter("subscriberId", userId);
	newManualRenewURL.setParameter("CMD", "manualRenew");
	newManualRenewURL.setParameter("operationComment", "Auto renew after post payment.");
	
	PortletURL newChangePlanURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	newChangePlanURL.setParameter("mvcPath", "/changeproductnow/changeproductnow_form.jsp");
	newChangePlanURL.setParameter("subscriberIndex", userIndex);	
	newChangePlanURL.setParameter("productIndex", String.valueOf(users.getProductIndex()));
	newChangePlanURL.setParameter("CMD", "changeproductnow");
	newChangePlanURL.setWindowState(LiferayWindowState.POP_UP);

	PortletURL paymentPromotionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	paymentPromotionURL.setParameter("mvcPath", "/postpayment/postpayment_msg.jsp");
	paymentPromotionURL.setParameter("CMD", "getPaymentPromotion");
	paymentPromotionURL.setParameter("paymentMethod", "PAYMENTMETHOD");
	paymentPromotionURL.setParameter("transactionType", "TRANSACTIONTYPE");
	paymentPromotionURL.setParameter("amount", "AMOUNT");
	paymentPromotionURL.setParameter("paymentCurrency", "PAYMENTCURRENCY");
	
	
	request.setAttribute("paymentMethodMap", paymentMethodMap);
	request.setAttribute("preferredCurrencyMap", preferredCurrencyMap);
%>
<script src="<%=ctxPath%>/js/commonFunctions.js"></script>

<script type="text/javascript">
	var convertedAmount = 0;
	
	jQuery(document).ready(function() {
		
		$("#exchangeRateDiv").hide();
		$('#descchq').hide();
		var autoRenewFlag = false;
		var isAffiliate='<%=isAffiliate%>'; 
		if(isAffiliate =='true')
		{
			$('.invoiceNumber').hide(); 
		}
		$('#amount').change(function () {
			checkCurrency();
		});
		$('#invoiceNumber').change(function () {
			checkCurrency();
		});
		var paymentCurrency = $("#paymentCurrency option:selected").val();
		$(".paymentCurrency").val(paymentCurrency);
		
		var actionHTML;
		$('#alepo-postpayments-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				$('.response').remove();
			<%	if (isAgingFeatureEnabled) { %>
					var allocatedAmount = 0.0;
					$("#alepo-paymentallocation-table").find('tbody').children("tr").each(function() {
						allocatedAmount+=parseFloat($(this).find(':input.allocatedAmount').val());
					});
					if((allocatedAmount < parseFloat($('#amount').val())) && $('.manual-allocation').css('display')!='none') {
						$('#alepo-postpayments-fm').before('<span class="response portlet-msg-alert">Please adjust the complete payment amount!<span>');
						$('.response').fadeOut(3000);
						return false;
					}
					<% if (restrictionForGreaterAmountThanInvoiceAmount) { %>
					 if(allocatedAmount > parseFloat($('#amount').val())) {
						$('#alepo-postpayments-fm').before('<span class="response portlet-msg-alert">Allocated amount is more than payment amount!<span>');
						$('.response').fadeOut(3000);
						return false;
						} 
					<%	}	%>
			<%	}	%>
				
				if($('#alepo-postpayments-fm').valid() && checkCurrency(true)) {
					actionHTML = $('#alepo-postpayments-fm').find('.actions').html();
					$('#alepo-postpayments-fm').find('.actions').html('<span class="processing">&nbsp;</span>');
					return true;
				}
				$('#changePlanTbl').css('display','none');
				return false;
			},
			success: function(data) {
				if(data.statusCode == 0)
				{
					var amount = 0;
					var paymentCurrency = $("#paymentCurrency option:selected").val();
					var userPaymentBalance = '<%=userPaymentBalance%>';
					if(paymentCurrency !='<%=defaultCurrency%>')
					{
						amount =  convertedAmount;
					}
					else
					{
						amount = $('#amount').val();
					}
					var bal = $('#affbalance').text();
					var tbalance = $('#afftotalBalance').text();
					var transactionType = $('[name=_customerview_WAR_subscribermanagement_transactionType]').val();
					var balance;
					var totalBalance;
					if(transactionType == "Credit")
					{
						balance = parseFloat(bal) + parseFloat(amount);
						totalBalance = parseFloat(tbalance) + parseFloat(amount);
						var actualUserBalance = parseFloat(userPaymentBalance) + parseFloat(amount);
						if(actualUserBalance >= 0)
						{
							autoRenewFlag = true;
						}
					}
					else
					{
						balance = parseFloat(bal) - parseFloat(amount);
						totalBalance = parseFloat(tbalance) - parseFloat(amount) ;
					}
					$('#affbalance').html(balance);
					$('#afftotalBalance').html(totalBalance);
					//end of code
					$('#alepo-postpayments-fm').find('.actions').html(actionHTML);
					$('#reload-account-summary').click();
					$('#alepo-postpayments-fm').resetForm();
					$("#postPaymentSubmitBTN").hide();
					$("#postPaymentResetBTN").hide();
					$("#exchangeRateDiv").hide();
					$("#paymentCurrency").removeAttr('disabled');
					var message = data.statusText + '<a href="#" onclick="getPaymentReciept('+ data.additional.paymentNumber +',this)">'+data.additional.paymentNumber +'</a>';
					var sendEmail = '<a href="#" style="float:right;" onclick="send_Email('+ data.additional.paymentNumber +',this)"><liferay-ui:message key="SEND_EMAIL" /></a>';
					transactionTypeChange();
					clearAndHidePromotionDiv();
					$('#alepo-postpayments-fm').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ message + sendEmail+ '</span>');
					if(typeof data.additional.paymentPromotionType !== 'undefined')
					{
						var paymentPromotionType = data.additional.paymentPromotionType;
						if(paymentPromotionType === "Cashback")
						{
							$('#alepo-postpayments-fm').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ data.additional.valueString + '&nbsp;<liferay-ui:message key="CASHBACK_SUCCESSFULLY_CREDITED" /></span>');
						}
						else
						{
							$('#alepo-postpayments-fm').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ data.additional.valueString + '&nbsp;<liferay-ui:message key="REWARDPOINT_SUCCESSFULLY_CREDITED" /> </span>');
						}	
					}
				<%	if((isBackDatedUserExpiry) && (isPrepaid == false)) { %>
						if(autoRenewFlag)
						{
							$('#alepo-postpayments-fm').empty();
							$('#alepo-postpayments-fm').append('<label>Do you want to switch plan</label>'); 
							$('#alepo-postpayments-fm').append('<input type=button class="nobt"' + 
									'onclick="autoManualRenew()"' + 'value="No" />');
							$('#alepo-postpayments-fm').append('<input type=button class="yesbt"' + 
									'onclick="changePlan()"' + 'value="Yes" />');
							$('#alepo-postpayments-fm').append('<input type=button style="display:none;" id="autoRenewCloseId" class="autoRenewClose"' + 
									'onclick="closePostPaymentPopup(this)"' + 'value="Close" />');
						}
				<%	} %>
				<%	if (isAgingFeatureEnabled) {	%>
						oTablePaymetAllocation.draw(true);
				<%	}	%>
				}
				else
				{
					$('#alepo-postpayments-fm').find('.actions').html(actionHTML);
					$('#alepo-postpayments-fm').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
				}
			}
		});
	});
	
	function checkTransactionType()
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
		checkPaymentPromotionAvailable();
	}
	
	function checkCurrency(validate)
	{
		var inputAmount = $("#amount").val();
		var inputInvoiceNumber = $.trim($("#invoiceNumber").val());
		if((inputAmount > 0) && (inputInvoiceNumber !== ""))
		{
			alert("Please enter either 'Valid Amount'");
			return false;
		}
		var paymentCurrency = $("#paymentCurrency option:selected").val();
		$(".paymentCurrency").val(paymentCurrency);
		$("#exchangeRateDiv").hide();
		$('.response').remove();
		checkPaymentPromotionAvailable();
		$(".convertedCurrencyAmount").val('0');
		if((inputAmount > 0) || (inputInvoiceNumber !== ""))
		{
			var postData = {"exchangeCurrency":paymentCurrency,"subscriberIndex":'<%=userIndex%>'};
			if(paymentCurrency !='<%=defaultCurrency%>')
			{
				if(inputAmount > 0)
				{
					postData.amount = inputAmount;
				}
				else
				{
					postData.invoiceNumber = inputInvoiceNumber;
				}
				processAjaxPostRequest('<%=currencyExchangeRateURL%>',postData,function(err,data){
					if(err)
					{
						alert(err);
						return;
					}
					if(data.statusCode == '0')
					{
						var response = data.additional;	
						$("label[for=currencyExchangeRate]").html("1 "+ response.defaultCurrency +  " = "+ response.exchangeRate +" "+paymentCurrency +" ("+ response.appiledExchangeRateDate +")");
						$("label[for=totalAmountToPost]").html(paymentCurrency + " "+response.totalForeignCurrencyCharge + " = " + response.totalAmountToPost + " " +response.defaultCurrency );
						$("label[for=defaultCurrencyName]").html(response.defaultCurrency);
						//$("label[for=totalForeignCurrencyCharge]").html(response.totalForeignCurrencyCharge);
						$("#exchangeRateDiv").show();
						convertedAmount = response.totalAmountToPost;
						$(".convertedCurrencyAmount").val(convertedAmount);
						allocateAmount();
					}
					else
					{
						$('#alepo-postpayments-fm').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
					}
				});	
			}
		}
		else if(validate)
		{
			alert("Please enter either 'Valid Amount'.");
			return false;
		}
		return true;
	}
	
	function addBanks(Op,Src,Dst,Cdt) 
	{
		if(document.getElementById("paymentMethod").value=="4")
		{
			SrcValue = document.getElementById(Src).value;
			DstValue = document.getElementById(Dst).value;
			CdtValue = document.getElementById(Cdt).value;
			document.getElementById("desc").value=document.getElementById("desc").value.trim();
			var desc=$('#descchq').val();
			if(desc==("Cheque details:"+"Bank Name"+"-"+SrcValue+","+"Cheque Number"+"-"+DstValue+","+"Cheque Date"+"-"+CdtValue)){
			}
			else
			{
				if(desc=="")
					document.getElementById("desc").value="Cheque details:"+"Bank Name"+"-"+SrcValue+","+"Cheque Number"+"-"+DstValue+","+"Cheque Date"+"-"+CdtValue;
				else
					document.getElementById("desc").value="Cheque details:"+"Bank Name"+"-"+SrcValue+","+"Cheque Number"+"-"+DstValue+","+"Cheque Date"+"-"+CdtValue+"\n"+desc;
			}
		}
	}
	
	function showpayment() 
	{
		var paymentMethod = document.getElementById("paymentMethod").value;	
    	if(paymentMethod=="4")
    	{
    		$('#desc').hide();
    		$('#desc').removeClass('required');
    		$('#descchq').show();
    		$('#descchq').val("");
    		$('#descchq').addClass('required');
    		document.getElementById("chequeDetails").style.display="block";
    		$('#bankName').addClass('required');
    		$('#chequeNumber').addClass('required');
    		$('#chequeDate').addClass('required');
    	}
    	else
    	{
    		document.getElementById("chequeDetails").style.display="none";
    		$('#desc').show();
    		$('#desc').val("");
    		$('#desc').addClass('required');
    		$('#descchq').hide();
    		$('#descchq').removeClass('required');
    		$('#bankName').removeClass('required');
    		$('#chequeNumber').removeClass('required');
    		$('#chequeDate').removeClass('required');
    	}
    	checkPaymentPromotionAvailable();
	}  

	function checkPaymentPromotionAvailable()
	{
		var selectedPaymentMethod = $("#paymentMethod").val();
		var selectedTransType = $('#transactionType').val();
		var promotionAmout = $('#amount').val();
		var paymentCurrency = $("#paymentCurrency option:selected").val();
		
		if("Credit" == selectedTransType)
		{
			promotionAmout = parseInt(promotionAmout);
			if(promotionAmout > 0)
			{
				var paymentPromotionURL = '<%=paymentPromotionURL%>';
				paymentPromotionURL = paymentPromotionURL.replace('PAYMENTMETHOD', selectedPaymentMethod);
				paymentPromotionURL = paymentPromotionURL.replace('TRANSACTIONTYPE', selectedTransType);
				paymentPromotionURL = paymentPromotionURL.replace('AMOUNT', promotionAmout);
				paymentPromotionURL = paymentPromotionURL.replace('PAYMENTCURRENCY', paymentCurrency);
				
				$.ajax({
					type:"POST",
					url:paymentPromotionURL,
					dataType:'json',
					data:{},
					success: function(json){
						if(json.statusCode == "0")
						{
							if(typeof json.additional.fetchedPaymentPromotion !== 'undefined' && json.additional.fetchedPaymentPromotion !== "{}")
							{
								$("#paymentPromotionDiv").show();
								var operationSuccessJSON = json.additional.fetchedPaymentPromotion;
								var jsonObj = $.parseJSON(operationSuccessJSON);
								if(!isJSONEmpty(jsonObj) && "NOT_DEFINED" !== jsonObj.promotionString) 
								{
									$("label[for=paymentPromotionString]").html(jsonObj.promotionString);
								}
								else
								{
									clearAndHidePromotionDiv();
								}
							}
							else
							{
								clearAndHidePromotionDiv();
							}
						}
						else
						{
							clearAndHidePromotionDiv();
						}
					},
					error: function(json){
						clearAndHidePromotionDiv();
					}
				});
			}
			else
			{
				clearAndHidePromotionDiv();
			}
		}
		else
		{
			clearAndHidePromotionDiv();
		}
	}
	
	function clearAndHidePromotionDiv()
	{
		$("label[for=paymentPromotionString]").html("");
		$("#paymentPromotionDiv").hide();
	}
	

	 function send_Email(pKey, ele) {
			$.ajax({
				type: 'POST',
				url: '<%=ctxPath%>/quickPayment/payments_popup.jsp',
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
	
	function getPaymentReciept(pKey,ele)
	{
		var fileName = "paymentReceipt"+pKey+".pdf"
		window.open('<%=downloadResource%>&fileName='+fileName+'&paymentnumber='+pKey);
	}
	
	function changePlan() 
	{
		$('.changeProductLink').find('a').trigger('click');
		$(".autoRenewClose").trigger("click");
	}
	
	function closePostPaymentPopup(obj)
	{
		var thisObj = obj.form.getElementsByTagName('input');
		Liferay.Popup.close(thisObj);
	}
	
	function autoManualRenew()
	{
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=newManualRenewURL%>',
			data: {},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					$(".autoRenewClose").trigger("click");
					$('#alepo-acountSummary-fm').parent('<filedset>').before('<span class="response portlet-msg-success"> '+ json.statusText +' </span>');
					setTimeout(function() {
						$('#reload-account-summary').click();
					}, 1000);
				}
				else
				{
					$(".autoRenewClose").trigger("click");
					$('#alepo-acountSummary-fm').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ json.statusText +' </span>');
					setTimeout(function() {
						$('#reload-account-summary').click();
					}, 1000);
					
				}
			},
			error: function(data)
			{
				$(".autoRenewClose").trigger("click");
				$('#alepo-acountSummary-fm').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ json.statusText +' </span>');
				setTimeout(function() {
					$('#reload-account-summary').click();
				}, 1000);
			}
		});
	}
	
	function refreshAfterAutoRenewPage()
	{
		$('#reload-account-summary').click();
	}
	
	function transactionTypeChange()
	{
		var selectedType = $('#transactionType').val();
		if(selectedType == "Credit")
		{
			$("#payableAmount").val("");
			$("#amount").attr('readonly', false);
		}
		else
		{
			$("#payableAmount").val("");
			$("#amount").attr('readonly', false);
		}
		
	}
	
	function allocateAmount()
	{
		$("#alepo-unpaidinvoice-list").show();
		var totalOutstanding = 0.0;
			$("#alepo-paymentallocation-table").find('tbody').children("tr").each(function() {
				var unpaidAmount = parseFloat($(this).find("td:nth-child(3)").html().replace('<%=defaultCurrencySymbol%>','').trim());
				totalOutstanding += unpaidAmount;
			});
			/* if(parseFloat(totalOutstanding) < parseFloat($(obj).val()) ){
				$('.manual-allocation').css('display','none');
				$('#enableManualAllocation').attr('checked', true);
				$("#enableManualAllocation").click();
				$(".allocatedAmount").attr('readonly','readonly');
				$(".allocatedAmount").css('background','#DEDEDE');
			}else{
				$('.manual-allocation').css('display','');
			} */
			
			if(!isNaN($('#amount').val())){
				$('#paymentAmtSpan').remove();
				var paymentAmount = parseFloat($('#amount').val());
				var paymentCurrency = $("#paymentCurrency option:selected").val();
				if(paymentCurrency !='<%=defaultCurrency%>')
				{
					paymentAmount = parseFloat($(".convertedCurrencyAmount").val());
				}
				
				$("#alepo-paymentallocation-table").find('tbody').children("tr").each(function() 
				{
					var invoiceAmount = parseFloat($(this).find("td:nth-child(3)").html().replace('<%=defaultCurrencySymbol%>','').trim());
					if(paymentAmount >= invoiceAmount)
					{
						$(this).find(':input.allocatedAmount').val(invoiceAmount.toFixed(4));
						paymentAmount = paymentAmount.toFixed(4)-invoiceAmount.toFixed(4);
					}
					else
					{
						if(!isNaN(paymentAmount.toFixed(4)))
						{
							$(this).find(':input.allocatedAmount').val(paymentAmount.toFixed(4));
							paymentAmount = paymentAmount.toFixed(4)-paymentAmount.toFixed(4);
						}
						else
						{
							$(this).find(':input.allocatedAmount').val(0);
						}
						
					}
				});
			}else{
				$('#amount').val(0);
				$(".allocatedAmount").val(0);
				$('#paymentAmtSpan').remove();
				$('#amount').after('<br><span id="paymentAmtSpan" style="color:red">Only digits allowed !<span>');
			}
		
	}
</script>
<br/>

<alepo-core:div class="changeProductLink" dependson="changeProduct" style="display:none;">
	<alepo-core:div class="col-lg-12">
		<a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />', '<%=newChangePlanURL%>');  return false;	">
			<liferay-ui:message key="NOW" /> 
		</a>
	</alepo-core:div>
</alepo-core:div>

<alepo-core:div class="container-fluid">
   <form id="alepo-postpayments-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
   <%if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
		<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
	<%}%>
      <alepo-core:div class="row px-2 taglib-search-iterator">
      
         <alepo-core:div class="col-sm-12 pb-2 px-4">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="USER_ID" /></label>
            	<alepo-core:div class="ml-6"><label><%=userId%></label></alepo-core:div>
				<input type="hidden" name="<portlet:namespace/>subscriberId" value="<%=userId%>" />
				<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=userIndex%>" />
				<input type="hidden" name="<portlet:namespace/>postType" value="Total" />
				<input type="hidden" name="<portlet:namespace/>userType" value="<%=userType%>" />
				<input type="hidden" name="<portlet:namespace/>isAffiliateLogged" value="<%=RoleBasedAccessUtility.getInstance().hasRole("POS Admin", user.getUserId())%>" />
				<input type="hidden" name="<portlet:namespace/>payableAmount" id="payableAmount"/>
				<input type="hidden" class="convertedCurrencyAmount"/>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="TRANSACTION_TYPE" /><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<select id="transactionType" name="<portlet:namespace/>transactionType" onchange="checkTransactionType(); transactionTypeChange();" class="required">
					<option value="">---Select---</option>
					<option value="Credit">Credit</option>
					<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) == null)  { %>
					<option value="Debit">Debit</option>
					<%}%>
				</select>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="AMOUNT" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<input type="text" name="<portlet:namespace/>amount" value="0" id="amount" maxlength="11" size="25" class="number"/>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="PREFERRED_CURRENCY" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<alepo-core:select name="currency" id="paymentCurrency" onchange="checkCurrency()" configGroup="PreferredCurrency">
			   <%if (PostPaymentWithPreferredCurrency.equalsIgnoreCase("true"))
				{%>
					<option value="<%=userPreferredCurrency%>"><%=userPreferredCurrency%></option>
				<%
				}
				else
			    {%>
					<option value="<%=defaultCurrency%>"><%=defaultCurrency%></option>
				<%}
				Set<String> preferredCurrencyKeySet = preferredCurrencyMap.keySet();
				Iterator<String> setPaidAmountIterator = preferredCurrencyKeySet.iterator();
				while (setPaidAmountIterator.hasNext())
				{
					String key = setPaidAmountIterator.next();
					String value = preferredCurrencyMap.get(key);
					if (PostPaymentWithPreferredCurrency.equalsIgnoreCase("true") && !userPreferredCurrency.equalsIgnoreCase(key))
					{%>
						<option value="<%=key%>"><%=key%></option>
					<%}
					else if (PostPaymentWithPreferredCurrency.equalsIgnoreCase("false") && !defaultCurrency.equalsIgnoreCase(key))
					{%>
						<option value="<%=key%>"><%=key%></option><%
					}
				}
				%>
				</alepo-core:select>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label> <liferay-ui:message key="PAYMENT_MODE" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<alepo-core:select name="paymentMethod" id="paymentMethod" class="required" onchange="showpayment()">
				<c:forEach items="${paymentMethodMap}" var="paymentMethodEntry">
					<option value="${paymentMethodEntry.key}" <c:out value="${paymentMethodsIndex == paymentMethodEntry.key? 'selected' : ''}" /> >${paymentMethodEntry.value}</option>
				</c:forEach>
				</alepo-core:select>
				<alepo-core:div id="paymentPromotionDiv" style="display:none;">
					<span><label for="paymentPromotionString" class="paymentPromotionLabel"></label></span>
				</alepo-core:div>
				
			   </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label> <liferay-ui:message key="RECEIVER" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<input type="text" name="<portlet:namespace/>paymentReceiver" size="25" value="<%=UserObjectThreadLocal.getObject().getUser().getScreenName()%>" readonly="readonly" class="" />
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label> <liferay-ui:message key="DESCRIPTION"/><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
				<textarea id="descchq" maxchars="500" style="height: 45px;"></textarea>
				<textarea name="<portlet:namespace/>description" class="required" maxchars="500" style="height: 45px;" id="desc"></textarea>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
				<textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" style="height: 45px;" class="required"></textarea>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-6 pb-2 px-4" id="exchangeRateDiv" style="display:none;">
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="DEFAULT_CURRENCY_NAME" /></label>
				<label for="defaultCurrencyName"></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="CURRENCY_EXCHANGE_RATE" /></label>
				<label for="currencyExchangeRate"></label>
            </alepo-core:div>
            <alepo-core:div class="row">
            	<label><liferay-ui:message key="TOTAL_AMOUNT_TO_ADJUST" /></label>
				<label for="totalAmountToPost"></label>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div class="col-sm-12 pb-2 px-4">
            <alepo-core:div class="row">
            <%if (isAgingFeatureEnabled) { %>
				<jsp:include page="postpayment_content.jsp"></jsp:include>
			<%}%>
            </alepo-core:div>
         </alepo-core:div>
         
         <alepo-core:div id="chequeDetails"style="display: none;">
         <fieldset><legend><label><alepo-core:message key="CHEQUE_DETAILS"/></label></legend>
            <alepo-core:div class="taglib-search-iterator row px-4">
				 <alepo-core:div class="col-sm-6 pb-2 px-4">
				 	<alepo-core:div class="row">
				 		 <label><liferay-ui:message key="REAL_BANK_NAME" /><font color="red">*</font></label>
				 	</alepo-core:div>
				 	<alepo-core:div class="row">
				 		 <input type="text" name="<portlet:namespace/>bankName" size="25" id="bankName">
				 	</alepo-core:div>
				 </alepo-core:div>
				 
				 <alepo-core:div class="col-sm-6 pb-2 px-4">
				 	<alepo-core:div class="row">
				 		 <label><liferay-ui:message key="CHEQUE_NUMBER" /><font color="red">*</font></label>
				 	</alepo-core:div>
				 	<alepo-core:div class="row">
				 		 <input type="text" name="<portlet:namespace/>chequeNumber" size="25" id="chequeNumber">
				 	</alepo-core:div>
				 </alepo-core:div>
				 
				 <alepo-core:div class="col-sm-6 pb-2 px-4">
				 	<alepo-core:div class="row">
				 		 <label><liferay-ui:message key="CHEQUE_DATE" /><font color="red">*</font></label>
				 	</alepo-core:div>
				 	<alepo-core:div class="row">
				 		 <input type="text" name="<portlet:namespace/>chequeDate" size="25" id="chequeDate" readonly="readonly" class="dateTime">
				 	</alepo-core:div>
				 </alepo-core:div>           
            </alepo-core:div>
        </fieldset>
     </alepo-core:div>
         
      </alepo-core:div>
      
      <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
          <input type="submit" class="save-button" id="postPaymentSubmitBTN" value="<liferay-ui:message key="SUBMIT"/>" onclick="addBanks(0,'bankName','chequeNumber','chequeDate');" /> 
          <input type="reset" class="reset-button" id="postPaymentResetBTN" value="<liferay-ui:message key="RESET"/>" /> 
          <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);" />
      </alepo-core:div>
   </form>
</alepo-core:div>
