<%@ page import="org.apache.commons.lang3.StringEscapeUtils" %>
<%
    FreezeAccountPolicy freezeAccountPolicy = null;
	boolean isActive = false;
	String endFreezeDate = "";
	String startFreezeDate = "";
	SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
	String freezeAccountPolicyName = "";
	boolean isParentChildType = false;
	boolean viewTransferredInvoices = false;

	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	SubscriberState subscriberState = subscriberObj.getState();
	float subscriberMainWalletBalance = subscriberObj.fetchWalletBalance();

	isActive = subscriberObj.hasFreezePolicy();
	if (isActive){
		freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriberObj.getBillingPolicyIndex());
		freezeAccountPolicyName = freezeAccountPolicy.getFreezeAccountPolicyName();
	}

	if(subscriberState == SubscriberState.FREEZE) {
		List<FreezeRequests> freezeReqList = FreezeRequestsLocalServiceUtil.getSubscriberCurrentYearActiveFreezeRequests(subscriberObj.getSubscriberIndex());
	    if(freezeReqList != null && !freezeReqList.isEmpty()) {
	        FreezeRequests freezeRequests = freezeReqList.get(0);
	        endFreezeDate = dateFormat.format(freezeRequests.getEndFreezeDate());
	        startFreezeDate = dateFormat.format(freezeRequests.getStartFreezeDate());
	    }
	}

	Map<String, String> invoicePreferenceMap = ConfUtil.getInstance().getKeyValues("[invoicePreference]", "admin.conf");
	boolean perpetualServiceAvailable = false;
	String perpetualExpirayDate = "";
	try{
        if(SubscriberLocalServiceUtil.isActivePerpetualServiceAvailableOfSubscriber(subscriberObj.getSubscriberId())) {
			perpetualServiceAvailable = true;
		    SimpleDateFormat sDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"));
		    Date pExpirayDate =  DateUtils.addYears(subscriberDetail.getCreateDate(), 99);
		    perpetualExpirayDate = sDateFormat.format(pExpirayDate);
		}
	} catch(Exception e) {}

    String invoicePreferenceIndex = String.valueOf(subscriberDetail.getInvoicePreference());
    String invoicePreference = invoicePreferenceMap.get(invoicePreferenceIndex);
	int onExpireAction=subscriberDetail.getOnExpireAction();

	double lastBillTotal = BillsLocalServiceUtil.getLastBill(subscriberObj.getSubscriberIndex()).getTotal();

	Map<String, String> taxExemptionCodesMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TaxExemptionCodesForSubscriber");		
	String CurrencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencyName");
	String preferredCurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PreferredCurrency", subscriberDetail.getPreferredCurrency());
	double exchangeRate=1f;
	if(!subscriberDetail.getPreferredCurrency().equalsIgnoreCase(CurrencyName)){
		exchangeRate=CurrencyExchangeRatesLocalServiceUtil.getCurrencyExchangeRate(CurrencyName,subscriberDetail.getPreferredCurrency()).getExchangeRate();
	}

    request.setAttribute("invoicePreference", invoicePreference);
    request.setAttribute("isActive", isActive);
	request.setAttribute("endFreezeDate", endFreezeDate);
	request.setAttribute("perpetualServiceAvailable", perpetualServiceAvailable);
	request.setAttribute("perpetualExpirayDate", perpetualExpirayDate);
	request.setAttribute("onExpireAction", onExpireAction);
	request.setAttribute("startFreezeDate", startFreezeDate);
	request.setAttribute("freezeAccountPolicyName", freezeAccountPolicyName);
	request.setAttribute("currencySymbol", currencySymbol);
    request.setAttribute("CurrencyName", CurrencyName);
    request.setAttribute("preferredCurrencySymbol", preferredCurrencySymbol);
    request.setAttribute("lastBillTotal", lastBillTotal);
    request.setAttribute("subscriberMainWalletBalance", subscriberMainWalletBalance);
    request.setAttribute("mainWalletBalanceBasedOnPreferredCurrency", subscriberMainWalletBalance*exchangeRate);
    request.setAttribute("outstandingBalanceBasedOnPreferredCurrency", subscriberObj.getUserPaymentBalance()*exchangeRate);
    request.setAttribute("maxdebitBalanceBasedOnPreferredCurrency", subscriberObj.getMaxDebt()*exchangeRate);
    request.setAttribute("lastBillTotalBasedOnPreferredCurrency", lastBillTotal*exchangeRate);
	request.setAttribute("taxExemptionCodesMap", taxExemptionCodesMap);

    String[] statusList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "Status").split(",");
    String subscriberAccountStatus = "";
    String accountIndex = "0";
    SubscriberAccount subscriberAccount = null;
    if (subscriberObj.getPaymentType() == 1) {
        subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(subscriberObj.getSubscriberIndex());
        accountIndex = String.valueOf(subscriberAccount.getAccountIndex());
        subscriberAccountStatus = String.valueOf(subscriberAccount.getStatus());
        for (String status : statusList) {
            String[] statusVal = status.split("=");
            if (statusVal[0].equalsIgnoreCase(subscriberAccountStatus)) {
                subscriberAccountStatus = statusVal[1];
                break;
            }
        }
    }
    String autoTopUpValue = subscriberObj.getAutoTopup() != 0 && StringUtils.isNotBlank(subscriberObj.getAutoTopAssociatedServiceOption()) ? "Yes" : "No";

    PortletURL editSubscriberAccount = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    editSubscriberAccount.setParameter("CMD", subscriberAccount == null ? "addSubscriberAccount" : "updateSubscriberAccount");
    editSubscriberAccount.setParameter("SubscriberIndex", String.valueOf(subscriberObj.getSubscriberIndex()));
    editSubscriberAccount.setParameter("ENTITY", SubscriberAccount.class.getName());
    if (subscriberAccount != null) {
        editSubscriberAccount.setParameter("accountIndex", accountIndex);
    }

    PortletURL editItemizedBill = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    editItemizedBill.setParameter("CMD", "UpdateAccountInformation");
    editItemizedBill.setParameter("SubscriberIndex", String.valueOf(subscriberObj.getSubscriberIndex()));
    editItemizedBill.setParameter("ENTITY", Subscriber.class.getName());

    SubscriberDetail subdetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
    String rootId = subdetails.getParentMbrSubscriberId();
    long rootIndex = subdetails.getMbrUserIndex();
    if (subdetails.getMbrUserIndex() > 0) {
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
        if (subscriberHierarchy != null) {
            rootIndex = subscriberHierarchy.getRootUserIndex();
            try {
                Subscriber root = SubscriberLocalServiceUtil.getSubscriber(rootIndex);
                rootId = root.getSubscriberId();
                isParentChildType = true;
                if(subscriberHierarchy.getIsParent()>0) {
                    viewTransferredInvoices = true;
                }
            } catch (NoSuchSubscriberException e) {}
        }
    }
    if (subdetails.getIsMbr()) {
        isParentChildType = true;
        viewTransferredInvoices = true;
    }

	String pName1 = "transferredinvoices_WAR_billing";
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName1);
    PortletURL viewTransferredInvoicesURL = PortletURLFactoryUtil.create(request, pName1, plidVal1, PortletRequest.RENDER_PHASE);
    viewTransferredInvoicesURL.setWindowState(LiferayWindowState.POP_UP);
    viewTransferredInvoicesURL.setParameter("mvcPath", "/transferredInvoices/transferredinvoices_list.jsp");
    viewTransferredInvoicesURL.setParameter("userId",subscriberObj.getSubscriberId());
    viewTransferredInvoicesURL.setParameter("from360", "true");
    viewTransferredInvoicesURL.setParameter("CMD", "view");
    viewTransferredInvoicesURL.setParameter("userIndex", recId);

	Map<String,String> currenciesMap = ConfUtil.getInstance().getKeyValues("[PreferredCurrency]", "admin.conf");

	Payments payment = PaymentsLocalServiceUtil.getLastPayment(subscriberObj.getSubscriberIndex());
	double exchangeRate1 = 1f;
	if(StringUtils.isNotEmpty(payment.getPaymentCurrency()) && !subscriberDetail.getPreferredCurrency().equalsIgnoreCase(payment.getPaymentCurrency())){
		exchangeRate1 = CurrencyExchangeRatesLocalServiceUtil.getCurrencyExchangeRate(payment.getPaymentCurrency(),subscriberDetail.getPreferredCurrency()).getExchangeRate();
	}
	request.setAttribute("lastPaidAmount", payment.getAmount());
	request.setAttribute("lastPaidAmountBasedOnPreferredCurrency", payment.getAmount()*exchangeRate1);
%>
<script type="text/javascript">
    $(function () {
      $('[data-toggle="popover"]').popover({
        container: 'body',
        trigger: 'hover',
        html: true,
        delay: {show: 0, hide: 100}  // Optional: adds a small delay before hiding
      });
    });

    function getURL(userId, userIndex){
        <%
            String userpName = "customerview_WAR_subscribermanagement";
            PortletURL userURL = renderResponse.createRenderURL();
            userURL.setWindowState(WindowState.NORMAL);
            userURL.setParameter("mvc_Path", "/360customerview/view.jsp");
            userURL.setParameter("CMD", "view");
            %>
            var encodedUserIndex = base64EncodeUTF8(userIndex);
			var encodedUserId = base64EncodeUTF8(userId);
            var url = '<%=pURL%>'+ '&userIndex=' +  encodedUserIndex + '&_' + '<%=userpName%>' + '_recId=' + encodedUserIndex + '&userId=' + encodedUserId ;
            window.location=url;
    }

    function openTab(tabIndex) {
        $('#tabs').tabs("option", "active", tabIndex);
        return false;
    }
</script>

<script type="text/javascript">
	jQuery(document).ready(function()
	{
		$("#showMoreAccContent").hide();
		$("#showMoreBillContent").hide();
		
		<%if (!isParentChildType) {%>
         	$('#tab-15').hide();
		<%}%>	

		
		$('.accountInformationCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    // Add your desired functionality here
		    if($(this).parent().attr('class').indexOf('changePassword')>-1){
		    	modalPopup('<liferay-ui:message key="CHANGE" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/changepassword.jsp',490,500);
		    }else if($(this).parent().attr('class').indexOf('resetPassword')>-1){
		    	modalPopup('<liferay-ui:message key="RESET_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/confirmsms.jsp',380,190);
		    }else if($(this).parent().attr('class').indexOf('sendSms')>-1){
		    	modalPopup('<liferay-ui:message key="SEND_SMS_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/confirmsms.jsp',380,190);
		    }else if($(this).parent().attr('class').indexOf('viewPassword')>-1){
		    	modalPopup('<liferay-ui:message key="VIEW_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/viewpassword.jsp',330,240);
		    }else if($(this).parent().attr('class').indexOf('unBlock')>-1){
		    	confirmUnBlockDialog("UnBlock",300,280);
		    }else if($(this).parent().attr('class').indexOf('block')>-1){
		    	confirmBlockDialog("Block",300,280);
		    }else if($(this).parent().attr('class').indexOf('unFreeze')>-1){
		    	confirmUnFreezeDialog("Unfreeze",400,275);
		    }else if($(this).parent().attr('class').indexOf('freeze')>-1){
		    	confirmFreezeDialog("Freeze",400,375);
		    }else if($(this).parent().attr('class').indexOf('finalizeUserEop')>-1){
		    	modalPopup('<liferay-ui:message key="FINALISEUSER_EOP" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp&endPeriod=true',550,240);
		    }else if($(this).parent().attr('class').indexOf('finalize')>-1){
		    	modalPopup('<liferay-ui:message key="FINALISE_USER" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp',550,240);
		    }else if($(this).parent().attr('class').indexOf('revokeSuspendDunning')>-1){
		    	revokeSuspendDunningPopup();
		    }else if($(this).parent().attr('class').indexOf('resumeDunning')>-1){
		    	resumeDunningPopup();
		    }else if($(this).parent().attr('class').indexOf('removeDunning')>-1){
		    	 removeDunningPopup();
		    }
		    else if($(this).parent().attr('class').indexOf('quickLinkRewardPointRedem')>-1){
              redeemPopup();
            }
		  });
		
		if('<%=subscriberObj.getPaymentType()%>' == 0)
		{
			$("#paymentType").val(0);
			$("#paymentType").removeAttr('checked');
			$("#EnableDirectDebit").hide();
		}
		else
		{
			$("#paymentType").val(1);
			$("#paymentType").attr('checked', 'checked');
			$("#EnableDirectDebit").show();
		}
		
		$('#paymentType').change(function(){
			if ($('#paymentType').is(':checked'))
			{
				$("#paymentType").val(1);
				$("#EnableDirectDebit").show();
			}
			else
			{
				$("#paymentType").val(0);
				$("#EnableDirectDebit").hide();
			}
		});
		
		if('<%=subscriberObj.getItemizedBill()%>' == 'false' || '<%=subscriberObj.getItemizedBill()%>' == 0)
		{
			$("#itemizedBill").val(0);
			$("#itemizedBill").removeAttr('checked');
		}
		else
		{
			$("#itemizedBill").val(1);
			$("#itemizedBill").attr('checked', 'checked');
		}
		
		$('#itemizedBill').change(function(){
			if ($('#itemizedBill').is(':checked'))
			{
				$("#itemizedBill").val(1);
			}
			else
			{
				$("#itemizedBill").val(0);
			}
		});
		if('${CurrencyName}'=='${cusPojo.subscriberDetail.preferredCurrency}'){
			$("#block__PreferredCurrency").hide();
		}
		
	});
	
	function changePaymentType()
	{		
		if ($('#paymentType').is(':checked'))
		{
			$("#paymentType").val(1);
			$("#EnableDirectDebit").show();
		}
		else
		{
			$("#paymentType").val(0);
			$("#EnableDirectDebit").hide();
		}

		var paymentType = $("input[name='paymentType']").val();
		var postData = {};
		var url = '<%=editSubscriberAccount%>' + '&paymentType='+ paymentType;
		var actionHTML ="";
		$.ajax({
			url:  url,
			type: 'POST',
			dataType: 'json',
			data:postData,
			beforeSend: function(){
				$('.response').remove();
				return true;
			},
			success:    function(data) {
				if(data.statusCode == 0)
				{				
				}
				else
				{			
				}
			},
			error: function(data)
			{				
			}
			
		});
	}
	
	function changeItemizedBillType()
	{		
		if ($('#itemizedBill').is(':checked'))
		{
			$("#itemizedBill").val(1);
		}
		else
		{
			$("#itemizedBill").val(0);
		}

		var itemizedBill = $("input[name='itemizedBill']").val();
		var postData = {};
		var url = '<%=editItemizedBill%>' + '&itemizedBill='+ itemizedBill;
		var actionHTML ="";
		$.ajax({
			url:  url,
			type: 'POST',
			dataType: 'json',
			data:postData,
			beforeSend: function(){
				$('.response').remove();
				return true;
			},
			success:    function(data) {
				if(data.statusCode == 0)
				{			
				}
				else
				{					
				}
			},
			error: function(data)
			{				
			}
			
		});
	}
		
	function onSuccessReloadFunction()
	{
		$('#reload-account-summary').click();
	}
	
	
	function changeofPreferredCurrencyToggle() {
		var x = document.getElementById('PreferredCurrency').checked ? "selected"
				: "deselected";
		if (x == 'selected') {
			$("#block2_mainWalletBalance").hide();
			$("#block2_mainWalletBalance_PreferredCurrency").show();
			$("#block2_outstandingBalance").hide();
			$("#block2_outstandingBalance_PreferredCurrency").show();
			$("#block2_isPrepaid").hide();
			$("#block2_isPrepaid_PreferredCurrency").show();
			$("#block2_allowedOutstanding").hide();
			$("#block2_allowedOutstanding_PreferredCurrency").show();
			$("#block2_lastInvoiceAmount").hide();
			$("#block2_lastInvoiceAmount_PreferredCurrency").show();
			$("#block2_lastPaidAmount").hide();
			$("#block2_lastPaidAmount_PreferredCurrency").show();
		} else {
			$("#block2_mainWalletBalance").show();
			$("#block2_mainWalletBalance_PreferredCurrency").hide();
			$("#block2_outstandingBalance").show();
			$("#block2_outstandingBalance_PreferredCurrency").hide();
			$("#block2_isPrepaid").show();
			$("#block2_isPrepaid_PreferredCurrency").hide();
			$("#block2_allowedOutstanding").show();
			$("#block2_allowedOutstanding_PreferredCurrency").hide();
			$("#block2_lastInvoiceAmount").show();
			$("#block2_lastInvoiceAmount_PreferredCurrency").hide();
			$("#block2_lastPaidAmount").show();
			$("#block2_lastPaidAmount_PreferredCurrency").hide();
		}
	}

	//code for the Previous payment currency
	var CurrrMap = new Map();
	<% 
		for (Map.Entry<String, String> entry : currenciesMap.entrySet())
		{%>
			CurrrMap.set("<%=entry.getKey()%>","<%=entry.getValue()%>");
		<%}
	%>
	var currSymbol = CurrrMap.get("<%=payment.getPaymentCurrency()%>");
	if(CurrrMap.has("<%= payment.getPaymentCurrency()%>")){
		$('#currencySymbolCls').text(currSymbol);
	}
	else{
		$('#currencySymbolCls').text("<%=currencySymbol%>");
	}
	
	function showMore() {
		$(".showMore").show();
	    $(".showMoreLink").hide();
	}
	
	function showLess() {
	    $(".showMore").hide();
	    $(".showMoreLink").show();
	}
</script>

<alepo-core:div id="block1" dependson="accountInformation"  class="customer360card accountInformationCard h-100">

		<div class="customer-card-header">
				<h4 ><liferay-ui:message key="ACCOUNT_INFORMATION"/> </h4>
				<div id="accountInformationmenu" class="onclick-Menu" >
				<liferay-ui:icon-menu id="accountInformationmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">
						<c:choose>
							<c:when test="${cusPojo.subscriber.state ne 'FINALIZED'}">
								<%if(isShowable("changePassword")) {%>
								<liferay-ui:icon message="CHANGE_PASSWORD" target="_blank" id="changePasswordURL" cssClass="changePassword" url="#"/>
								<%} %>
								<c:choose>
									<c:when test="${cusPojo.subscriber.passwordEncryptionMethod eq '1'}">
										<%if(isShowable("resetPassword")) {%>
										<liferay-ui:icon  message="RESET_PASSWORD" target="_blank" id="resetPasswordURL" cssClass="resetPassword" url="#"/>
										<%} %>
									</c:when>
									<c:otherwise>
										<%if(isShowable("sendSms")) {%>
										<liferay-ui:icon message="SEND_SMS_PASSWORD" target="_blank" id="sendSmsURL" cssClass="sendSms" url="#"/>
										<%} %>
									</c:otherwise>
								</c:choose>
							</c:when>
						</c:choose>
						<%if(isShowable("viewPassword")) {%>
						<liferay-ui:icon  message="VIEW_PASSWORD" target="_blank" id="viewPasswordURL" cssClass="viewPassword" url="#"/>
						<%} %>

						<c:choose>
							<c:when test="${_currentState ne 'FINALIZED'}">
									<c:choose>
										<c:when test="${not empty cusPojo.subscriber.accountStatusDate &&  cusPojo.subscriber.accountStatus eq 6}">
											<%if(isShowable("unBlock")) {%>
											<liferay-ui:icon  message="UNBLOCK" target="_blank" id="unBlockURL"  cssClass="unBlock" url="#"/>
											<%} %>
										</c:when>
										<c:otherwise>
											<%if(isShowable("block")) {%>
											<liferay-ui:icon  message="BLOCK" target="_blank" id="blockURL"  cssClass="block" url="#"/>
											<%} %>
										</c:otherwise>
									</c:choose>
							</c:when>
						</c:choose>

						<c:if test="${isActive eq 'true'}">
							<c:choose>
								<c:when test="${cusPojo.subscriber.accountStatus eq 8}">
									<%if(isShowable("unFreeze")) {%>
									<liferay-ui:icon  message="UNFREEZE_ACCOUNT" target="_blank" id="unFreezeURL"  cssClass="unFreeze" url="#"/>
									<%} %>
								</c:when>
								<c:otherwise>
									<%if(isShowable("freeze")) {%>
									<liferay-ui:icon  message="FREEZE_ACCOUNT" target="_blank" id="freezeURL"  cssClass="freeze" url="#"/>
									<%} %>
								</c:otherwise>
							</c:choose>
						</c:if>
						<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'FINALIZED' }">
							<%if(isShowable("finalizeUser")) {%>
							<liferay-ui:icon  message="FINALISE_USER" target="_blank" id="finalizeUserURL"  cssClass="finalize" url="#"/>
							<%} %>
						</c:if>
						<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'FINALIZED' && cusPojo.subscriber.state ne 'EXPIRED' && cusPojo.subscriber.state ne 'INACTIVE' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED' }">
							<%if(isShowable("finalizeUserEop")) {%>
							<liferay-ui:icon  message="FINALISEUSER_EOP" target="_blank" id="finalizeUserEndOfPeriodURL"  cssClass="finalizeUserEop" url="#"/>
							<%} %>
						</c:if>
						<c:if test="${_currentState eq 'DUNNING' &&  cusPojo.subscriberDetail.paymentResponsible eq 'true'  }">
							<%if(isShowable("revokeSuspendDunning")) {%>
							<liferay-ui:icon  message="REVOKE_SUSPEND_DUNNING" target="_blank" id="revokeSuspendDunningURL"  cssClass="revokeSuspendDunning" url="#"/>
							<%} %>
							<c:if test="${cusPojo.subscriber.dunningActionStatus eq 3}">
								<%if(isShowable("resumeDunningURL")) {%>
							<liferay-ui:icon  message="RESUME_DUNNING" target="_blank" id="resumeDunningURL"  cssClass="resumeDunningURL" url="#"/>
							<%} %>
							</c:if>
							<%if(isShowable("removeDunning")) {%>
							<liferay-ui:icon  message="REMOVE_FROM_DUNNING" target="_blank" id="removeDunningURL"  cssClass="removeDunning" url="#"/>
							<%} %>
						</c:if>
						<c:if test="${cusPojo.subscriber.state ne 'FINALIZED' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED'  && cusPojo.subscriber.state ne 'INACTIVE' }"  >
                        		<c:if test="${cusPojo.isRewardPointPolicyDefine }" >
                        		     <%if(isShowable("quickLinkRewardPointRedem")) {%>
                        				<liferay-ui:icon  message="REWARD_POINT_REDEEM" target="_blank" id="rewardPointRedeemURL"  cssClass="quickLinkRewardPointRedem" url="#"/>
                        			 <%} %>
                        		</c:if>
                        	</c:if>
				</liferay-ui:icon-menu>
				</div>
		</div>
		<div class="customer-card-body">
			<alepo-core:div dependson="accountInformation">
				<alepo-core:div class="row nowrap pb-2 mb-1" dependson="subscriberId" id="block1_subscriberId">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="SUBSCRIBERID" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  userId">
						${cusPojo.subscriber.subscriberId}
						<input type="hidden" name='firstName' class='firstName' value="${cusPojo.subscriberDetail.firstName}">
						<input type="hidden" name='lastName' class='lastName' value="${cusPojo.subscriberDetail.lastName}">
					</div>
				</alepo-core:div>

				<alepo-core:div class="row nowrap pb-2 mb-1"  dependson="subscriberState" id="block1_subscriberState">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="DSL_STATE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  <portlet:namespace/>userActive">
						<c:if test="${ _currentState eq 'ACTIVE'  }">
							<span style="color:#31B404;font-weight:bold" class='userState'>
								<liferay-ui:message key="${_currentState}"/>
							</span>
						</c:if>
						<c:if test="${ _currentState ne 'ACTIVE'  }">
							<span style="color:#980000;font-weight:bold" class='userState'>
								<liferay-ui:message key="${_currentState}"/>
							</span>
							<c:if test="${ _currentState eq 'UNAPPROVED' }">
								<alepo-core:span  dependson="approveAccountURL" >
								<a href="javascript: void(0);"  style="color:#0080C0" id="approveAccountURL" onClick='approveAccountPopUp();'><liferay-ui:message key="CLICK_HERE_TO_APPROVE" /></a>
								</alepo-core:span>
							</c:if>
							<c:if test="${ _currentState eq 'PAYMENTPENDING' }">
								<alepo-core:span  dependson="approvePaymentPendingURL" >
								<a href="javascript: void(0);"  style="color:#0080C0" id="approvePaymentPendingURL" onClick='approvePaymentPendingPopUp();'><liferay-ui:message key="CLICK_HERE_TO_APPROVE" /></a>
								</alepo-core:span>
							</c:if>
						</c:if>
					</div>
				</alepo-core:div>
				<div class="h-line"></div>
                <alepo-core:div dependson="subscription">
					<alepo-core:div class="row nowrap pb-2 mb-1" dependson="planName" id="block3_planName">
                        <div class="col-lg-6 col-md-6 col-xs-6 ">
                           <label class="pull-text-right"><liferay-ui:message key="PLAN_NAME" /></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6 planName">
                           ${sInfo.planName}
                           <i class="fa-solid fa-circle-info gray-icon"
                              data-toggle="popover"
                              data-placement="right"
                              data-content="${sInfo.planDescription}"
                              data-trigger="hover"
                              tabindex="0"
                              role="button">
                           </i>
                        </div>
                    </alepo-core:div>
					<% if(!recordList.isEmpty() && subscriberDetail.getNewPlanIndex()!=0)
					{ 
					    Plan plandetail=PlanLocalServiceUtil.getPlan(Long.parseLong(String.valueOf(subscriberDetail.getNewPlanIndex())));%>
						<alepo-core:div class="row nowrap pb-2 mb-1" dependson="eopPlanName" id="block3_eopPlanName">
                            <div class="col-lg-6 col-md-6 col-xs-6 ">
                               <label class="pull-text-right"><liferay-ui:message key="NEW_PLAN_NAME" /></label>
                            </div>
                            <div class="col-lg-6 col-md-6 col-xs-6 pb-2 NewPlan">
                               <%=plandetail.getPlanName() %>
                               <i class="fa-solid fa-circle-info gray-icon ml-1"
                                  data-toggle="popover"
                                  data-placement="right"
                                  data-content="<%=StringEscapeUtils.escapeHtml4(plandetail.getDescription())%>"
                                  data-trigger="hover"
                                  tabindex="0"
                                  role="button">
                               </i>
							<br>
							<a href="javascript: void(0);" 
							   id="destPlan" 
							   onClick="modalPopup('<liferay-ui:message key="DESTINATION_PLAN_DETAILS" />','<%=changePlanEOPInfo_URL%>',800,600);">
							   <liferay-ui:message key="VIEW_DETAILS" />
							</a>
							</div>
							
							<alepo-core:div class="row nowrap pb-2 mb-1" dependson="planChangeScheduled" id="block3_planScheduled">
								<div class="col-lg-6 col-md-6 col-xs-6 ">
									<label class="pull-text-right px-2"><liferay-ui:message key="PLAN_CHANGE_SCHEDULED" /></label>
								</div>
								<div class="col-lg-6 col-md-6 col-xs-6  planChangeScheduled"> 
										<%=subscriber.getExpiryDate()!=null?(dateFormat.format(subscriber.getExpiryDate())):" " %> 
								
								</br>
								<a href="javascript: void(0);"
                                  id="revokeChangePlanEOP"
                                  onClick="modalPopup('<liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" />', '<%=revokechangePlanEOP_URL%>', 450, 310);">
                                 <liferay-ui:message key="REVOKE_CHANGE_PLAN_EOP" />
                               </a>	</div>
							</alepo-core:div>
                        </alepo-core:div>
					<%} %> 	
                </alepo-core:div>
                <div class="h-line"></div>
			<%	if(subscriberState == SubscriberState.FREEZE) {	%>
					<alepo-core:div class="row nowrap pb-2 mb-1" dependson="subscriberState" id="block1_endFreezeDate">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="FREEZE_UPTO"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 endFreezeDate">
							${startFreezeDate} To ${endFreezeDate}
						</div>
					</alepo-core:div>
					<alepo-core:div class="row nowrap pb-2 mb-1" dependson="subscriberState" id="freezePolicy">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="FREEZE_POLICY"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 endFreezeDate">
							${freezeAccountPolicyName}
						</div>
					</alepo-core:div>
			<% 	} %>


				<alepo-core:div dependson="userAccountType" id="block2_userAccountType">
					<div class="row nowrap pb-2 mb-1"  id="block1_userAccountType">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="USER_ACCOUNT_TYPE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 accountType">
							${cusPojo.subscriberDetail.userAccountType}
							<alepo-core:span dependson="userAccountType_edit" >
							<c:choose>
								<c:when test="${_currentState ne 'FINALIZED'}">
								<alepo-core:span  dependson="userAccountType" >
									<a href="javascript: void(0);"  class="editAccountType" onClick="modalPopup('<liferay-ui:message key="UPDATE_USER_ACCOUNT_TYPE" />',
									'${openPageUrl}&CMD=accountTypeEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountTypeEdit.jsp', '500', '290');">
										<i class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1" id="block1_edit_accounttype"></i>
									</a>

									<%if(isParentChildType) {%>
										</br>
										<a href="javascript:;;" id="gotoViewUserHierarchy" onclick="return openTab(<%=((Map)session.getAttribute("tabsMap")).get("VIEW_USER_HIERARCHY") %>);"><liferay-ui:message key="VIEW_HIERARCHY" /></a>
									<%}%>

								</alepo-core:span>
								</c:when>
							</c:choose>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>

				<c:if test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block1_paymentResponsible" dependson="paymentResponsible" >
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="PAYMENT_RESPONSIBLE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6  accountType">
							<c:if test="${cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
								True
							</c:if>
							<c:if test="${cusPojo.subscriberDetail.paymentResponsible eq 'false'}">
								False
							</c:if>
						</div>
					</alepo-core:div>
				</c:if>

				<alepo-core:div class="row nowrap pb-2 mb-1"  dependson="customerType" id="block1_customerType">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="CUSTOMER_TYPE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  customerType">
						${cusPojo.subscriberDetail.userCategoryName}
					</div>
				</alepo-core:div>

				<alepo-core:div  dependson="enableSelfCareAccess" id="enableSelfCareAccess">
                    <div class="row nowrap pb-2 mb-1"  id="block1_enableSelfCareAccess">
                        <div class="col-lg-6 col-md-6 col-xs-6 ">
                            <label class="pull-text-right"><liferay-ui:message key="ENABLE_SELF_CARE_ACCESS" /></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6  <portlet:namespace/>enableSelfCare" >
                            <c:choose>
                                <c:when test="${cusPojo.subscriber.enableSelfCare}">
                                    <liferay-ui:message key="Enabled"/>
                                </c:when>
                                <c:otherwise>
                                    <liferay-ui:message key="Disabled"/>
                                </c:otherwise>
                            </c:choose>
                            <alepo-core:span dependson="enableSelfCareAccess_edit" >
                                <a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="ENABLE_SELFCARE"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=enableSelfCare&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 270);">
                                    <i id="block1-enableselfcareaccess-edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                                </a>
                            </alepo-core:span>
                        </div>
                    </div>
                </alepo-core:div>
                
                <alepo-core:div id="taxExemptionCode">
                    <div class="row nowrap pb-2 mb-1"  id="block1_taxExemptionCode">
                        <div class="col-lg-6 col-md-6 col-xs-6 ">
                            <label class="pull-text-right"><liferay-ui:message key="TAX_EXEMPTION_CODE" /></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6  <portlet:namespace/>taxExemptionCode" >
							${taxExemptionCodesMap[cusPojo.subscriberDetail.taxExemptionCode]}
                            <alepo-core:span>
                                <a href="javascript: void(0);" onclick="modalPopup('<liferay-ui:message key="TAX_EXEMPTION_CODE"/>', '${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/updateTaxExemptionCode.jsp', 390, 275);">
                                    <i id="block1-taxExemptionCode-edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                                </a>
                            </alepo-core:span>
                        </div>
                    </div>
                </alepo-core:div>
                
                <div class="h-line"></div>
                <div class="row nowrap pb-2 mb-1" dependson="activationDate" id="block1_activationDate">
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <label class="pull-text-right"><liferay-ui:message key="ACTIVATION_DATE" /></label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6 activationDate">
                        ${cusPojo.subscriberDetail.createDateString}
                    </div>
                </div>

                <alepo-core:div  dependson="startDate" id="startDate">
                    <div class="row nowrap pb-2 mb-1" dependson="startDate" id="block1_StartDate">
                        <div class="col-lg-6 col-md-6 col-xs-6">
                            <label class="pull-text-right"><liferay-ui:message key="START_DATE" /></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6">
                        ${cusPojo.subscriber.startDateString}
                         <alepo-core:span  dependson="startDate_edit" >
                            <a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_STARTDATE"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=startDate&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 310);">
                                <i id="block2_startDate_change" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                            </a>
                        </alepo-core:span>
                        </div>
                    </div>
                </alepo-core:div>

                <div class="row nowrap pb-2 mb-1" dependson="firstLogon" id="block1_firstLogon">
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <label class="pull-text-right"><liferay-ui:message key="FIRST_LOGON" /></label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6 firstLogon">
                        ${cusPojo.subscriber.firstLogonString}
                    </div>
                </div>

                <div class="row nowrap pb-2 mb-1" dependson="lastModified" id="block1_lastModified">
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <label class="pull-text-right"><liferay-ui:message key="LAST_MODIFIED" /></label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6 lastModified">
                        ${cusPojo.subscriber.lastModifyString}
                    </div>
                </div>
                
                <alepo-core:div  dependson="hotlinestatus" id="hotlinestatus">
					<div class="row nowrap" dependson="hotlinestatus"  id="block1_hotlineStatus">
		    			<div class="col-lg-6 col-md-6 col-xs-6  ">
		    				<label class="pull-text-right"><liferay-ui:message key="HOTLINESTATUS" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6 lastModified">
							${cusPojo.subscriber.hotlineStatusText}
							<c:choose>
								<c:when test="${_currentState ne 'FINALIZED'}">
								 <alepo-core:span dependson="hotlineStatus_edit" >
									<a href="javascript: void(0);"  class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="HOTLINESTATUS" />', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=hotlineStatus&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 320);">
										<i id="block1_edit_hotlineStatus" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
									</a>
								</alepo-core:span>	
								</c:when>
							</c:choose>
						</div>
					</div>
				</alepo-core:div>
                
                <div class="h-line"></div>
                <alepo-core:div id="block2_affiliateId" dependson="updateAffiliateBlock">
                    <div class="row nowrap pb-2 mb-1"  id="block1_affiliateId">
                        <div class="col-lg-6 col-md-6 col-xs-6 pt-1 ">
                            <label class="pull-text-right"><liferay-ui:message key="AFFILIATE_ID"/></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6 affiliateId">
                            <div class="row">
                                <div class="col-auto">
                                    <c:choose>
                                    <c:when test="${empty cusPojo.subscriberDetail.affiliateName}">
                                        <liferay-ui:message key="NONE" />
                                    </c:when>
                                    <c:otherwise>
                                        ${cusPojo.subscriberDetail.affiliateName}
                                    </c:otherwise>
                                    </c:choose>
                                </div>
                                <% if(isShowable("updateAffiliate")){ %>
                                <alepo-core:div dependson="updateAffiliate" class="col" >
                                    <a href="javascript: void(0);"  class="changeAffiliate" onclick="modalPopup('<liferay-ui:message key="UPDATE_AFFILIATE_ID"/>',
                                    '${openPageUrl}&CMD=affiliateIdUpdate&conditional=true&toDisplay=affiliateIdUpdate&affiliateName=${cusPojo.subscriberDetail.affiliateName}&affiliateIndex=${cusPojo.subscriberDetail.affiliateIndex}&mvcPath=/360customerview/accountsummary/accountsummary_includes/affiliateUpdate.jsp', 400, 310);">
                                    <i id="block2_affiliateId_edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                                    </a>
                                </alepo-core:div>
                                <%} %>
                            </div>
                        </div>
                    </div>
                </alepo-core:div>

                <div class="row nowrap pb-2 mb-1" dependson="comments" id="block1_comments">
                    <div class="col-lg-6 col-md-6 col-xs-6">
                        <label class="pull-text-right"><liferay-ui:message key="NOTES" /></label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6 comments">
                         ${(not empty cusPojo.subscriberDetail.comments) ? cusPojo.subscriberDetail.comments : '--'}
                    </div>
                </div>

				<alepo-core:div class="row nowrap pb-2 mb-1"  dependson="rewardpoints" id="block1_rewardpoints">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="REWARD_POINTS"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  rewardpoints">
						 <c:forEach var="subscriberRewardPoint" items="${subscriberRewardPoints}">
							<alepo-core:tr >
								<alepo-core:td style="text-align: center">
									<b>${subscriberRewardPoint.rewardPoint}</b>
									<liferay-ui:message key="POINTS_VALID_UPTO" /> ${subscriberRewardPoint.expiryDateString}
								</alepo-core:td>
							</alepo-core:tr>
						</c:forEach>
					</div>
				</alepo-core:div>

                <c:choose>
                    <c:when test="${cusPojo.subscriber.lockout=='true'}">
                        <div class="row nowrap pb-2 mb-1" dependson="lockoutTime">
                            <div class="col-lg-6 col-md-6 col-xs-6">
                                <label class="pull-text-right"><liferay-ui:message key="LOCKOUT_TIME" /></label>
                            </div>
                            <div class="col-lg-6 col-md-6 col-xs-6 lockoutTime">
                                ${cusPojo.subscriber.lockOutTimeString}
                            </div>
                        </div>
                        <div class="row nowrap pb-2 mb-1" dependson="lockoutCount">
                            <div class="col-lg-6 col-md-6 col-xs-6">
                                <label class="pull-text-right"><liferay-ui:message key="LOCKOUT_COUNT" /></label>
                            </div>
                            <div class="col-lg-6 col-md-6 col-xs-6 lockoutCount">
                                ${cusPojo.subscriber.lockoutCount}
                            </div>
                        </div>
                        <div class="row nowrap pb-2 mb-1" dependson="lockoutReason">
                            <div class="col-lg-6 col-md-6 col-xs-6">
                                <label class="pull-text-right"><liferay-ui:message key="LOCKOUT_REASON" /></label>
                            </div>
                            <div class="col-lg-6 col-md-6 col-xs-6 lockoutReason">
                                ${cusPojo.subscriber.lockOutReason}
                            </div>
                        </div>
                    </c:when>
                </c:choose>
                <alepo-core:div  dependson="addDataPass" id="block1_addDataPass">
                    <div class="row nowrap pb-2 mb-1 " dependson="addDataPass" id="block1_addDataPass">
                        <div class="col-lg-6 col-md-6 col-xs-6 ">
                            <label class="pull-text-right"><liferay-ui:message key="ADDDATAPASS" /></label>
                        </div>
                        <div class="col-lg-6 col-md-6 col-xs-6  addDataPass" dependson="addDataPass_edit">
                                <c:choose>
                                    <c:when test="${_currentState ne 'FINALIZED'}">
                                        <a href="javascript: void(0);" class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="ADDDATAPASS" />', '${openPageUrl}&CMD=AddDataPass&mvcPath=/360customerview/accountsummary/accountsummary_includes/addDataPass.jsp', 420, 420);" >
                                        <i id="block1_edit_addDataPass" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                                        </a>
                                    </c:when>
                                </c:choose>
                        </div>
                    </div>
                </alepo-core:div>
			<%	if(subscriberDetail.getOnExpireAction() == 2) { %>
				<alepo-core:div class="row nowrap pb-2 mb-1"  dependson="finaliseaccount" id="block1_finalise_acc">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="FINALISE_ACC"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  finaliseaccount">
						<alepo-core:tr >
							<alepo-core:td style="text-align: center">
								${cusPojo.subscriber.expiryDateString}
								<%--<%=subscriber.getExpiryDate() %>--%>
							</alepo-core:td>
							<a href="javascript: void(0);"  id="finalizeUserEndOfPeriodURL" onClick="modalPopup('<liferay-ui:message key="REVOKE_FINAL" />', '<%=revokeFinalizeUrl%>&CMD=revokeFinalisation&endPeriod=true', 400, 260);">
								Revoke
							</a>
						</alepo-core:tr>
					</div>
				</alepo-core:div>
			<%	}	%>

				<c:choose>
					<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
						<alepo-core:div class="row nowrap pb-2 mb-1" dependson="parentMbrUser" id="block1_parentMbrUser">
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<label class="pull-text-right"><liferay-ui:message key="PARENT_MBR_USER"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<a href="javascript: void(0);" style="float: left;" class="parentMbrUsers text-ellipsis" onClick="getURL('${cusPojo.subscriberDetail.parentMbrSubscriberId}', '${cusPojo.subscriberDetail.mbrUserIndex}');">
									${cusPojo.subscriberDetail.parentMbrSubscriberId}
								</a>
							</div>
						</alepo-core:div>
					</c:when>
				</c:choose>

	      	<c:choose>
					<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
						<alepo-core:div class="row nowrap pb-2 mb-1" dependson="parentMbrUser" id="block1_parentMbrUser">
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<label class="pull-text-right"><liferay-ui:message key="ROOT_MBR_USER"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<a href="javascript: void(0);" style=";float: left;" class="parentMbrUsers text-ellipsis" onClick="getURL('<%=rootId%>', '<%=rootIndex%>');">
									<%=rootId%>
								</a>
							</div>
						</alepo-core:div>
					</c:when>
				</c:choose>

				<div class="row nowrap pb-2 mb-1" dependson="lockout" id="block1_lockout">
	    			<div class="col-lg-6 col-md-6 col-xs-6 ">
	    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6   lockout">
						<c:choose>
							<c:when test="${cusPojo.subscriber.lockout}">
								<liferay-ui:message key="YES"/>
	                        <a href="javascript: void(0);" onclick="modalPopup('<liferay-ui:message key="Unlock Account"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=lockout&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 430, 300);" > Unlock </a>
							</c:when>
							<c:otherwise>
								<liferay-ui:message key="NO"/>
							</c:otherwise>
						</c:choose>
					</div>
	    		</div>

				<%if("1".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","EnableNotificationPreferences"))){%>
				<alepo-core:div dependson="notificationPreference" id="notificationPreference" >
		    		<div class="row nowrap pb-2 mb-1" id="block1_notificationPreference" >
						<div class="col-lg-6 col-md-6 col-xs-6  ">
							<label class="pull-text-right"><liferay-ui:message key="NOTIFICATION_PREFERENCE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6  notificationPreference">
							<liferay-ui:message key="VIEW_PREFERENCES"/>
							<alepo-core:span>
							   <a href="javascript: void(0);" class="editNotificationPreference" onClick="modalPopup('<liferay-ui:message key="NOTIFICATION_PREFERENCE" />', '${openPageUrl}&CMD=NotificationPreferencesView&userIndex=<%=recId%>&mvcPath=/notificationpreferences/notificationPreferences_view.jsp', 1000, 600);">
								<i id="block1_edit_notificationPreference" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
							   </a>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>
				<%}%>

			</alepo-core:div>
		</div>
	</alepo-core:div>
<style type="text/css">
    .text-ellipsis {
        display: inline-block;
        max-width: 100%;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
    }
</style>