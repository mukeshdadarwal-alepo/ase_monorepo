<%@page import="com.alepo.se.crm.pc.model.FreezeAccountPolicy"%>
<%@page import="com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<%@page import="com.alepo.se.crm.billing.service.*"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.alepo.se.crm.billing.model.Payments"%>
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
	SubscriberState subscriberState = SubscriberLocalServiceUtil.getSubscriber(new Long(recId)).getState();	
	float subscriberMainWalletBalance = subscriberObj.fetchWalletBalance();
	
	isActive = subscriberObj.hasFreezePolicy();
	if (isActive)
	{
		freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriberObj.getBillingPolicyIndex());
		freezeAccountPolicyName = freezeAccountPolicy.getFreezeAccountPolicyName();
	}
	
	
	if(subscriberState == SubscriberState.FREEZE) {
	    List<FreezeRequests> freezeReqList = FreezeRequestsLocalServiceUtil.getSubscriberCurrentYearActiveFreezeRequests(subscriberObj.getSubscriberIndex());
	    if(freezeReqList != null)
	    {
	        FreezeRequests freezeRequests = freezeReqList.get(0);
	        endFreezeDate = dateFormat.format(freezeRequests.getEndFreezeDate());
	        startFreezeDate = dateFormat.format(freezeRequests.getStartFreezeDate());
	    }
	}
	
	Map<String, String> invoicePreferenceMap = ConfUtil.getInstance().getKeyValues("[invoicePreference]", "admin.conf");
	boolean perpetualServiceAvailable = false;
	String perpetualExpirayDate = "";
	try
	{
        if(SubscriberLocalServiceUtil.isActivePerpetualServiceAvailableOfSubscriber(subscriberObj.getSubscriberId()))
        {
    perpetualServiceAvailable = true;
        }
		if(perpetualServiceAvailable)
		{
		    SimpleDateFormat sDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"));
		    Date pExpirayDate =  DateUtils.addYears(subscriberDetail.getCreateDate(), 99);
		    perpetualExpirayDate = sDateFormat.format(pExpirayDate);
		}
		
	}
	catch(Exception e)
	{}
	
    String invoicePreferenceIndex = String.valueOf(subscriberDetail.getInvoicePreference());
    String invoicePreference = invoicePreferenceMap.get(invoicePreferenceIndex);
	int onExpireAction=subscriberDetail.getOnExpireAction();
	
	double lastBillTotal = BillsLocalServiceUtil.getLastBill(subscriberObj.getSubscriberIndex()).getTotal();
	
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
    
    String[] statusList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "Status").split(",");
    String subscriberAccountStatus = "";
    String accountIndex = "0";
    SubscriberAccount subscriberAccount = null;
    if (subscriberObj.getPaymentType() == 1)
    {
        subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(subscriberObj.getSubscriberIndex());
        accountIndex = String.valueOf(subscriberAccount.getAccountIndex());
        subscriberAccountStatus = String.valueOf(subscriberAccount.getStatus());
        for (int i = 0; i < statusList.length; i++)
        {
            String[] statusVal = statusList[i].split("=");
            if (statusVal[0].equalsIgnoreCase(subscriberAccountStatus))
            {
                subscriberAccountStatus = statusVal[1];
            }
        }
    }
    String autoTopUpValue = "No";
    int autoTopup = subscriberObj.getAutoTopup();
    if (autoTopup != 0 && StringUtils.isNotBlank(subscriberObj.getAutoTopAssociatedServiceOption()))
    {
        autoTopUpValue = "Yes";
    }
    PortletURL editSubscriberAccount = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(subscriberObj.getSubscriberIndex());
    if (subscriberAccount == null)
    {
        editSubscriberAccount.setParameter("CMD", "addSubscriberAccount");
    }
    else
    {
        editSubscriberAccount.setParameter("CMD", "updateSubscriberAccount");
        accountIndex = String.valueOf(subscriberAccount.getAccountIndex());
        editSubscriberAccount.setParameter("accountIndex", accountIndex);
    }
    editSubscriberAccount.setParameter("SubscriberIndex", String.valueOf(subscriberObj.getSubscriberIndex()));
    editSubscriberAccount.setParameter("ENTITY", SubscriberAccount.class.getName());
    PortletURL editItemizedBill = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    editItemizedBill.setParameter("CMD", "UpdateAccountInformation");
    editItemizedBill.setParameter("SubscriberIndex", String.valueOf(subscriberObj.getSubscriberIndex()));
    editItemizedBill.setParameter("ENTITY", Subscriber.class.getName());
    SubscriberDetail subdetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
    String rootId = subdetails.getParentMbrSubscriberId();
    long rootIndex = subdetails.getMbrUserIndex();
    if (subdetails.getMbrUserIndex() > 0)
    {
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
        if (subscriberHierarchy != null)
        {
            rootIndex = subscriberHierarchy.getRootUserIndex();
            try
            {
                Subscriber root = SubscriberLocalServiceUtil.getSubscriber(rootIndex);
                rootId = root.getSubscriberId();
                isParentChildType = true;
                if(subscriberHierarchy.getIsParent()>0)
                {
                    viewTransferredInvoices = true;
                }
            }
            catch (NoSuchSubscriberException e)
            {
            }
        }
    }
    if (subdetails.getIsMbr())
    {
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

<link href="<%=ctxPath %>/360customerview/css/toggle-switch.css?t=<%=timeStamp %>" rel="stylesheet">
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
		    	modalPopup('<liferay-ui:message key="CHANGE" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/changepassword.jsp',490,480);
		    }else if($(this).parent().attr('class').indexOf('resetPassword')>-1){
		    	modalPopup('<liferay-ui:message key="RESET_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/confirmsms.jsp',380,225);
		    }else if($(this).parent().attr('class').indexOf('sendSms')>-1){
		    	modalPopup('<liferay-ui:message key="SEND_SMS_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/confirmsms.jsp',380,225);
		    }else if($(this).parent().attr('class').indexOf('viewPassword')>-1){
		    	modalPopup('<liferay-ui:message key="VIEW_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/viewpassword.jsp',330,220);
		    }else if($(this).parent().attr('class').indexOf('unBlock')>-1){
		    	confirmUnBlockDialog("UnBlock",300,200);
		    }else if($(this).parent().attr('class').indexOf('block')>-1){
		    	confirmBlockDialog("Block",300,200);
		    }else if($(this).parent().attr('class').indexOf('unFreeze')>-1){
		    	confirmUnFreezeDialog("Unfreeze",450,350);
		    }else if($(this).parent().attr('class').indexOf('freeze')>-1){
		    	confirmFreezeDialog("Freeze",450,350);
		    }else if($(this).parent().attr('class').indexOf('finalizeUserEop')>-1){
		    	modalPopup('<liferay-ui:message key="FINALISEUSER_EOP" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp&endPeriod=true',550,230);
		    }else if($(this).parent().attr('class').indexOf('finalize')>-1){
		    	modalPopup('<liferay-ui:message key="FINALISE_USER" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp',550,230);
		    }else if($(this).parent().attr('class').indexOf('revokeSuspendDunning')>-1){
		    	revokeSuspendDunningPopup();
		    }else if($(this).parent().attr('class').indexOf('resumeDunning')>-1){
		    	resumeDunningPopup();
		    }else if($(this).parent().attr('class').indexOf('removeDunning')>-1){
		    	 removeDunningPopup();
		    }
		  });
		$('.billingInformationCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('postPaymentURL')>-1){
		    	modalPopup('<liferay-ui:message key="POST_PAYMENT" />','<%=postPaymentURL%>',1100,850);
		    }else if($(this).parent().attr('class').indexOf('viewInvoice')>-1){
		    	modalPopup('<liferay-ui:message key="VIEW_INVOICES" />','<%=viewInvoiceURL%>',1100,800);
		    }else if($(this).parent().attr('class').indexOf('viewTransferredInvoices')>-1){
		    	modalPopup('<liferay-ui:message key="CUSTOMER_VIEWTRANSFERREDINVOICES" />','<%=viewTransferredInvoicesURL%>',1100,900);
		    }else if($(this).parent().attr('class').indexOf('viewPayment')>-1){
		    	modalPopup('<liferay-ui:message key="VIEW_PAYMENTS" />','<%=viewPaymentURL%>',1100,800);
		    }else if($(this).parent().attr('class').indexOf('viewTransactions')>-1){
		    	modalPopup('<liferay-ui:message key="VIEW_TRANSACTIONS" />','<%=viewTransactionsURL%>',1100,750);
		    }else if($(this).parent().attr('class').indexOf('balanceAdjustment')>-1){
		    	modalPopup('<liferay-ui:message key="MANUAL_BILLING_INFORMATION" />','<%=balanceAdjustment%>',550,480);
		    }else if($(this).parent().attr('class').indexOf('raiseOTCCharges')>-1){
		    	modalPopup('<liferay-ui:message key="raiseOTCCharges" />','<%=applyOTCChargeView%>',500,440);
		    }else if($(this).parent().attr('class').indexOf('viewOTCCharges')>-1){
		    	modalPopup('<liferay-ui:message key="viewOTCCharges" />','<%=listOTCCharges%>',1000,670);
		    }else if($(this).parent().attr('class').indexOf('generatePerformaInvoice')>-1){
		    	modalPopup('<liferay-ui:message key="PROFORMA_INVOICE" />','<%=generateProformaInvoiceUrl%>',700,450);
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
	
	function showMore(section, collapse) {
		$("#" + section).show();
	    $("#" + collapse).hide();
	}
	
	function showLess(section, collapse) {
	    $("#" + section).hide();
	    $("#" + collapse).show();
	}
</script>

<alepo-core:div class="row px-1">
	<alepo-core:div class="col-lg  col-md col-sm">
	<alepo-core:div id="block1" dependson="accountInformation"  class="customer360card accountInformationCard">
		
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
				</liferay-ui:icon-menu>
				</div>
		</div>
		<div class="customer-card-body">
			<alepo-core:div dependson="accountInformation">
				<alepo-core:div class="row nowrap" dependson="subscriberId" id="block1_subscriberId">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="SUBSCRIBERID" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  userId">  
						${cusPojo.subscriber.subscriberId}
						<input type="hidden" name='firstName' class='firstName' value="${cusPojo.subscriberDetail.firstName}"> 
						<input type="hidden" name='lastName' class='lastName' value="${cusPojo.subscriberDetail.lastName}">					
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap"  dependson="subscriberState" id="block1_subscriberState">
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
			
			<%	if(subscriberState == SubscriberState.FREEZE) {	%>
					<alepo-core:div class="row nowrap" dependson="subscriberState" id="block1_endFreezeDate">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="FREEZE_UPTO"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 endFreezeDate">
							${startFreezeDate} To ${endFreezeDate}
						</div>
					</alepo-core:div>
					<alepo-core:div class="row nowrap" dependson="subscriberState" id="freezePolicy">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="FREEZE_POLICY"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 endFreezeDate">
							${freezeAccountPolicyName}
						</div> 
					</alepo-core:div>
			<% 	} %>
			
			
				<alepo-core:div dependson="userAccountType" id="block2_userAccountType">
					<div class="row nowrap"  id="block1_userAccountType">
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
									'${openPageUrl}&CMD=accountTypeEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountTypeEdit.jsp', '710', '280');">
										<i class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1" id="block1_edit_accounttype"></i>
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
					<alepo-core:div class="row nowrap" id="block1_paymentResponsible">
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
				
				<alepo-core:div class="row nowrap"  dependson="customerType" id="block1_customerType">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="CUSTOMER_TYPE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  customerType">
						${cusPojo.subscriberDetail.userCategoryName}  
					</div>
				</alepo-core:div>
	
				<alepo-core:div class="row nowrap" dependson="userSubCategory" id="block1_userSubCategory">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="SUB_TYPE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6  userSubCategory">
						${cusPojo.subscriberDetail.userSubCategory}
					</div>
				</alepo-core:div>
					
				
				<alepo-core:div class="row nowrap"  dependson="rewardpoints" id="block1_rewardpoints">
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
							
				<alepo-core:div id="block2_affiliateId" dependson="updateAffiliateBlock">
					<div class="row nowrap"  id="block1_affiliateId">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="AFFILIATE_ID"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 affiliateId pr-10px">
							<div class="row">
								<div class="col">
									<c:choose>
									<c:when test="${empty cusPojo.subscriberDetail.affiliateName}">
										<liferay-ui:message key="NONE" />
									</c:when>
									<c:otherwise>
										${cusPojo.subscriberDetail.affiliateName}
									</c:otherwise>
									</c:choose>
								</div>
								<alepo-core:div class="col" dependson="updateAffiliate" >
									<a href="javascript: void(0);"  class="changeAffiliate" onclick="modalPopup('<liferay-ui:message key="UPDATE_AFFILIATE_ID"/>',
									'${openPageUrl}&CMD=affiliateIdUpdate&conditional=true&toDisplay=affiliateIdUpdate&affiliateName=${cusPojo.subscriberDetail.affiliateName}&affiliateIndex=${cusPojo.subscriberDetail.affiliateIndex}&mvcPath=/360customerview/accountsummary/accountsummary_includes/affiliateUpdate.jsp', 400, 300);">
									<i id="block2_affiliateId_edit" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
									</a>
								</alepo-core:div>
							</div>
						</div>
					</div>
				</alepo-core:div>	
		 
			<%	if(subscriberDetail.getOnExpireAction() == 2) { %>
				<alepo-core:div class="row nowrap"  dependson="finaliseaccount" id="block1_finalise_acc">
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
			
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "></div>
					<div class="col-lg-6 col-md-6 col-xs-6  pt-4 mb-1">
						<a href="javascript: void(0);" id="show_more1" onClick="showMore('showMoreAccContent', 'show_more1');" style="float:right;"><liferay-ui:message key="SHOW_MORE" />&nbsp;<i class="fa-solid fa-angle-right"></i></a>
					</div>
				</alepo-core:div>
				
			<div id="showMoreAccContent">	
				<c:choose>
					<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
						<alepo-core:div class="row nowrap" dependson="parentMbrUser" id="block1_parentMbrUser">
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<label class="pull-text-right"><liferay-ui:message key="PARENT_MBR_USER"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<a href="javascript: void(0);" style="float: left;" class="parentMbrUsers" onClick="getURL('${cusPojo.subscriberDetail.parentMbrSubscriberId}', '${cusPojo.subscriberDetail.mbrUserIndex}');">
									${cusPojo.subscriberDetail.parentMbrSubscriberId}  
								</a>
							</div>
						</alepo-core:div>
					</c:when>
				</c:choose>
	      
	      	<c:choose>
					<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
						<alepo-core:div class="row nowrap" dependson="parentMbrUser" id="block1_parentMbrUser">
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<label class="pull-text-right"><liferay-ui:message key="ROOT_MBR_USER"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 ">
								<a href="javascript: void(0);" style=";float: left;" class="parentMbrUsers" onClick="getURL('<%=rootId%>', '<%=rootIndex%>');">
									<%=rootId%>  
								</a>
							</div>
						</alepo-core:div>
					</c:when>
				</c:choose>
	      
				<alepo-core:div  dependson="enableSelfCareAccess" id="enableSelfCareAccess">
					<div class="row nowrap"  id="block1_enableSelfCareAccess">
		    			<div class="col-lg-6 col-md-6 col-xs-6 ">
		    				<label class="pull-text-right"><liferay-ui:message key="ENABLE_SELF_CARE_ACCESS" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6  <portlet:namespace/>enableSelfCare">
							<c:choose>
								<c:when test="${cusPojo.subscriber.enableSelfCare}">
									<liferay-ui:message key="Enabled"/>
								</c:when>
								<c:otherwise>
									<liferay-ui:message key="Disabled"/>
								</c:otherwise>
							</c:choose>
							<alepo-core:span dependson="enableSelfCareAccess_edit" >
								<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="ENABLE_SELFCARE"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=enableSelfCare&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 260);">
									<i id="block1-enableselfcareaccess-edit" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
								</a>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>
				<div class="row nowrap" dependson="lockout" id="block1_lockout">
	    			<div class="col-lg-6 col-md-6 col-xs-6 ">
	    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6  lockout">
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
				
				<c:choose>
					<c:when test="${cusPojo.subscriber.lockout=='true'}">
						<div class="row nowrap" dependson="lockoutTime">
			    			<div class="col-lg-6 col-md-6 col-xs-6">
			    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_TIME" /></label>
			    			</div>
			    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutTime">
								${cusPojo.subscriber.lockOutTimeString}
							</div>
			    		</div>
						<div class="row nowrap" dependson="lockoutCount">
			    			<div class="col-lg-6 col-md-6 col-xs-6">
			    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_COUNT" /></label>
			    			</div>
			    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutCount">
								${cusPojo.subscriber.lockoutCount}
							</div>
			    		</div>
			    		<div class="row nowrap" dependson="lockoutReason">
			    			<div class="col-lg-6 col-md-6 col-xs-6">
			    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_REASON" /></label>
			    			</div>
			    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutReason">
								${cusPojo.subscriber.lockOutReason}
							</div>
			    		</div>
	    			</c:when>
				</c:choose>	
				
				<div class="row nowrap" dependson="activationDate" id="block1_activationDate">
	    			<div class="col-lg-6 col-md-6 col-xs-6">
	    				<label class="pull-text-right"><liferay-ui:message key="ACTIVATION_DATE" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6 activationDate">
						${cusPojo.subscriberDetail.createDateString}
					</div>
				</div>
			 
				<alepo-core:div  dependson="startDate" id="startDate">
					<div class="row nowrap"  id="block1_StartDate">
		    			<div class="col-lg-6 col-md-6 col-xs-6">
		    				<label class="pull-text-right"><liferay-ui:message key="START_DATE" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6">
		    			${cusPojo.subscriber.startDateString}
						 <alepo-core:span  dependson="startDate_edit" >
							<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_STARTDATE"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=startDate&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 300);">
								<i id="block2_startDate_change" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
							</a>
						</alepo-core:span>	
						</div>
					</div>
				</alepo-core:div>
			
				<div class="row nowrap" dependson="firstLogon" id="block1_firstLogon">
	    			<div class="col-lg-6 col-md-6 col-xs-6">
	    				<label class="pull-text-right"><liferay-ui:message key="FIRST_LOGON" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6 firstLogon">
						${cusPojo.subscriber.firstLogonString}
					</div>
	    		</div>	
			
				<div class="row nowrap" dependson="lastModified" id="block1_lastModified">
	    			<div class="col-lg-6 col-md-6 col-xs-6">
	    				<label class="pull-text-right"><liferay-ui:message key="LAST_MODIFIED" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6 lastModified">
						${cusPojo.subscriber.lastModifyString}
					</div>
	    		</div>	
			
			
				<alepo-core:div  dependson="hotlinestatus" id="hotlinestatus">
					<div class="row nowrap"  id="block1_hotlineStatus">
		    			<div class="col-lg-6 col-md-6 col-xs-6 ">
		    				<label class="pull-text-right"><liferay-ui:message key="HOTLINESTATUS" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6 lastModified">
							${cusPojo.subscriber.hotlineStatusText}
							<c:choose>
								<c:when test="${_currentState ne 'FINALIZED'}">
								 <alepo-core:span dependson="hotlineStatus_edit" >
									<a href="javascript: void(0);"  class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="HOTLINESTATUS" />', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=hotlineStatus&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 300);">
										<i id="block1_edit_hotlineStatus" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
									</a>
								</alepo-core:span>	
								</c:when>
							</c:choose>
						</div>
					</div>
				</alepo-core:div>
			
				<div class="row nowrap" dependson="comments" id="block1_comments">
	    			<div class="col-lg-6 col-md-6 col-xs-6">
	    				<label class="pull-text-right"><liferay-ui:message key="NOTES" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6 comments">
						${cusPojo.subscriberDetail.comments}
					</div>
				</div>	
	    		<alepo-core:div  dependson="addDataPass" id="block1_addDataPass">
		    		<div class="row nowrap " dependson="addDataPass" id="block1_addDataPass">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="ADDDATAPASS" /></label>
						</div>
	                    <div class="col-lg-6 col-md-6 col-xs-6  addDataPass" dependson="addDataPass_edit">
								<c:choose>
									<c:when test="${_currentState ne 'FINALIZED'}">
										<a href="javascript: void(0);" class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="ADDDATAPASS" />', '${openPageUrl}&CMD=AddDataPass&mvcPath=/360customerview/accountsummary/accountsummary_includes/addDataPass.jsp', 500, 430);" >
										<i id="block1_edit_addDataPass" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
										</a>
									</c:when>
								</c:choose>
						</div>
					</div>
				</alepo-core:div>
	    	
			
	    		<alepo-core:div dependson="INVOICE_PREFERENCE" id="invoicePreference" >
		    		<div class="row nowrap" id="block1_invoicePreference" >
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="INVOICE_PREFERENCE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 invoicePreference"> 
							${invoicePreference}
							<alepo-core:span   dependson="invoicePreference">
							   <a href="javascript: void(0);" class="editInvoicePreference" onClick="modalPopup('<liferay-ui:message key="UPDATE_INVOICE_PREFERENCE" />', '${openPageUrl}&CMD=InvoicePreferenceEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/invoicePreferenceEdit.jsp', 400, 300);">
								<i id="block1_edit_invoicePreference" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
							   </a>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>
				
				<%if("1".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","EnableNotificationPreferences"))){%>
				<alepo-core:div dependson="notificationPreference" id="notificationPreference" >
		    		<div class="row nowrap" id="block1_notificationPreference" >
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="NOTIFICATION_PREFERENCE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 notificationPreference"> 
							<liferay-ui:message key="VIEW_PREFERENCES"/>
							<alepo-core:span>
							   <a href="javascript: void(0);" class="editNotificationPreference" onClick="modalPopup('<liferay-ui:message key="NOTIFICATION_PREFERENCE" />', '${openPageUrl}&CMD=NotificationPreferencesView&userIndex=<%=recId%>&mvcPath=/notificationpreferences/notificationPreferences_view.jsp', 1000, 600);">
								<i id="block1_edit_notificationPreference" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
							   </a>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>
				<%}%>
			
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<a href="javascript: void(0);" id="show_less1" onClick="showLess('showMoreAccContent', 'show_more1');" style="float:right;"><liferay-ui:message key="SHOW_LESS" />&nbsp;<i class="fa-solid fa-angle-up"></i></a>
					</div>
				</alepo-core:div>
			  </div>
			</alepo-core:div>
		</div>
	</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="col-lg  col-md col-sm">
	<alepo-core:div id="block2" dependson="billingInformation"  class="customer360card billingInformationCard">
		<div class="customer-card-header">
				<h4 ><liferay-ui:message key="BILLING_INFORMATION"/> </h4>	
				<div id="billingmenu" class="onclick-Menu" >
				<liferay-ui:icon-menu id="billingmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">
						<c:choose>
						  		<c:when test="${cusPojo.subscriberDetail.mbrUserIndex eq 0 && cusPojo.subscriber.accountStatus ne 6 || cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
						    		<%if(isShowable("postPaymentURL")) {%>
						    			<liferay-ui:icon  message="POSTPAYMENTS" target="_blank" id="postPaymentURL" cssClass="postPaymentURL" url="#"/>
						    		<%} %>
						  		</c:when>
						</c:choose>
						<%if(isShowable("viewInvoice")) {%>
							<liferay-ui:icon  message="CUSTOMER_VIEWINVOICES" target="_blank" id="viewInvoiceURL" cssClass="viewInvoice" url="#"/>
						<%} %>
						<%if(viewTransferredInvoices) {%>
							<%if(isShowable("viewTransferredInvoices")) {%>
										<liferay-ui:icon  message="CUSTOMER_VIEWTRANSFERREDINVOICES" target="_blank" id="viewTransferredInvoicesURL" cssClass="viewTransferredInvoices" url="#"/>
						<%}}%>
						<%if(isShowable("viewPayment")) {%>
							<liferay-ui:icon  message="CUSTOMER_VIEWPAYMENTS" target="_blank" id="viewPayments" cssClass="viewPayment" url="#"/>
						<%} %>
						<%if(isShowable("viewTransactions")) {%>
							<liferay-ui:icon  message="CUSTOMER_TOTALTRANSACTION" target="_blank" id="viewTransactionsURL" cssClass="viewTransactions" url="#"/>
						<%} %>
						<c:if test="${ _currentState ne 'BLOCKED' && _currentState ne 'UNAPPROVED' }">
							<%if(isShowable("manualBillingInfo")) {%>
								<liferay-ui:icon  message="MANUAL_BILLING_INFORMATION" target="_blank" id="balanceAdjustment" cssClass="balanceAdjustment" url="#"/>
							<%} %>	
						</c:if>
						<c:if test="${!cusPojo.subscriber.isPrepaid }">
							<%if(isShowable("raiseOTCCharges")) {%>
								<liferay-ui:icon  message="raiseOTCCharges" target="_blank" id="raiseOTCCharges" cssClass="raiseOTCCharges" url="#"/>
							<%} %>												
						</c:if>
						<c:if test="${!cusPojo.subscriber.isPrepaid }">
							<%if(isShowable("viewOTCCharges")) {%>
								<liferay-ui:icon  message="viewOTCCharge" target="_blank" id="viewOTCCharges" cssClass="viewOTCCharges" url="#"/>
							<%} %>						
						</c:if>
						<c:if test="${!cusPojo.subscriber.isPrepaid && _currentState ne 'FINALIZED' &&  _currentState ne 'NOT_STARTED' }">
							<%if(isShowable("generatePerformaInvoice")) {%>
								<liferay-ui:icon  message="GENERATE_PROFORMA_BILL" target="_blank" id="generatePerformaInvoice" cssClass="generatePerformaInvoice" url="#"/>						
							<%} %>				
						</c:if>					
				</liferay-ui:icon-menu>
				</div>
		</div>
	
		<div class="customer-card-body">
			<alepo-core:div dependson="billingInformation">
					<alepo-core:div class="row nowrap" id="block__PreferredCurrency" dependson="PreferredCurrency">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="Preferred_Currency"/> (${cusPojo.subscriberDetail.preferredCurrency})</label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="switch">
								<input type="checkbox" name="PreferredCurrency" id="PreferredCurrency" onchange="changeofPreferredCurrencyToggle();">
								<div class="slider round"></div>
							</label>		
						</div>
					</alepo-core:div>
			
				<alepo-core:div class="row nowrap" id="block2_mainWalletBalance" dependson="mainWalletBalance">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right">
							<liferay-ui:message key="MAIN_WALLET_BALANCE"/>
						</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<c:if test="${subscriberMainWalletBalance eq 0 || subscriberMainWalletBalance lt 0}">
							<span style="color:#980000;font-weight:bold">
								<label for="mainWalletBalance">
									${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${subscriberMainWalletBalance}</alepo-core:span>
								</label> 
							</span>
						</c:if>
						<c:if test="${subscriberMainWalletBalance gt 0}">	
							<span style="color:#31B404;font-weight:bold">
								<label for="mainWalletBalance">
									${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${subscriberMainWalletBalance}</alepo-core:span>
								</label>
							</span>
						</c:if>
					</div>
				</alepo-core:div>
			
			<alepo-core:div class="row nowrap" id="block2_mainWalletBalance_PreferredCurrency" dependson="mainWalletBalance" style="display: none;">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right">
							<liferay-ui:message key="MAIN_WALLET_BALANCE"/>
						</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<c:if test="${subscriberMainWalletBalance eq 0 || subscriberMainWalletBalance lt 0}">
							<span style="color:#980000;font-weight:bold">
								<label for="mainWalletBalance">
									${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${mainWalletBalanceBasedOnPreferredCurrency}</alepo-core:span>
								</label> 
							</span>
						</c:if>
						<c:if test="${subscriberMainWalletBalance gt 0}">	
							<span style="color:#31B404;font-weight:bold">
								<label for="mainWalletBalance">
									${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${mainWalletBalanceBasedOnPreferredCurrency}</alepo-core:span>
								</label>
							</span>
						</c:if>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row nowrap" id="block2_outstandingBalance" dependson="outstandingBalance">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right">
							<liferay-ui:message key="OUTSTANDING_BALANCE"/>
						</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
							<span style="color:#980000;font-weight:bold">
								<label for="outstandingBalance">
									${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
								</label>
							</span>
						</c:if>
						<c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">	
							<span style="color:#31B404;font-weight:bold">
								<label for="outstandingBalance">
									${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
								</label>
							</span>
						</c:if>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row nowrap" id="block2_outstandingBalance_PreferredCurrency" dependson="outstandingBalance" style="display: none;">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right">
							<liferay-ui:message key="OUTSTANDING_BALANCE"/>
						</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
							<span style="color:#980000;font-weight:bold">
								<label for="outstandingBalance">
									${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${outstandingBalanceBasedOnPreferredCurrency}</alepo-core:span>
								</label>
							</span>
						</c:if>
						<c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">	
							<span style="color:#31B404;font-weight:bold">
								<label for="outstandingBalance">
									${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${outstandingBalanceBasedOnPreferredCurrency}</alepo-core:span>
								</label>
							</span>
						</c:if>
					</div>
				</alepo-core:div>
				<alepo-core:div class="row nowrap" id="block2_allowedOutstanding" dependson="maxDebt">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="MAX_DEBT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<label for="allowedOutstanding">${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${cusPojo.subscriber.maxDebt}</alepo-core:span></label>
					<%	if(isShowable("updateMaxDebt")) { %>
							<a href="javascript: void(0);" id="editAllowedOutstanding" onClick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>', '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp', 400, 300);">
								<i id="block1_edit_maxDebt" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
							</a>
					<% 	} %>
					</div>
				</alepo-core:div>
				<alepo-core:div class="row nowrap" id="block2_allowedOutstanding_PreferredCurrency" dependson="maxDebt" style="display: none;">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="MAX_DEBT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<label for="allowedOutstanding">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${maxdebitBalanceBasedOnPreferredCurrency}</alepo-core:span></label>
						<%	if(isShowable("updateMaxDebt")) { %>
							<a href="javascript: void(0);" id="editAllowedOutstanding" onClick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>', '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp', 400, 300);">
								<i id="block1_edit_maxDebt" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
							</a>
					<% 	} %>
					</div>
				</alepo-core:div>
			<br>
			<hr>
			<br>
			<alepo-core:div class="row nowrap" dependson="manualexpiration" id="block2_manualexpiration">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 expirationAccount">  
						<c:choose >
							<c:when test="${cusPojo.subscriber.isPrepaid }">
								<label><liferay-ui:message key="PREPAID_CONTRACT_TYPE" /></label>
							</c:when>
							<c:otherwise>
								<label><liferay-ui:message key="POSTPAID_CONTRACT_TYPE" /></label>
							</c:otherwise>
						</c:choose>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row nowrap" id="block2_discountPolicyIndex" dependson="discountPolicyIndex">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="DISCOUNT_POLICY_INDEX" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 discountPolicyIndex">  
						<c:choose>
							<c:when test="${empty billingInfo.userDiscounts }">
								<label><liferay-ui:message key="NONE" /></label>
							</c:when>
							<c:otherwise>
							<label>
								<c:forEach items="${billingInfo.userDiscounts}" var="discountPolicy" varStatus = "statusDiv">
									<c:choose >
										<c:when test="${statusDiv.first}">
											${discountPolicy.discountPolicyName} 
										</c:when>
										<c:otherwise>
											,${discountPolicy.discountPolicyName} 
										</c:otherwise>
									</c:choose>
								</c:forEach>
								</label>
							</c:otherwise>
						</c:choose>
						<a href="javascript: void(0);"  class="changeDiscountPolicy" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=discountPolicyIndex&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 300);">
							<i id="block2_discount_edit" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
						</a>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row nowrap" id="block2_expiryDate" dependson="expiryDate">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right">
							<c:choose >
								<c:when test="${cusPojo.subscriber.isPrepaid}">
									<liferay-ui:message key="PREPAID_EXPIRY_DATE" />
								</c:when>
								<c:otherwise>
									<liferay-ui:message key="POSTPAID_EXPIRY_DATE" />
								</c:otherwise>
							</c:choose>
						</label>
					</div>
					<c:choose>
						<c:when test="${cusPojo.subscriber.isPrepaid}">
							<div class="col-lg-6 col-md-6 col-xs-6">
								<c:choose>
									<c:when test="${perpetualServiceAvailable}">
										<label for="expiryDate">${perpetualExpirayDate}</label>
									</c:when>
									<c:otherwise>
									 <label for="expiryDate">${cusPojo.subscriber.expiryDateString}</label>
									 <alepo-core:span dependson="expiryDateEdit" >
										<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=expiryDate&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 450, 380);">
											<i id="block2_expiryDate_change" class="fa-solid fa-pen-to-square gray-icon float-right mr-6 mt-1"></i>
										</a>
									  </alepo-core:span>
									</c:otherwise>
								</c:choose>
							</div>
						</c:when>
						<c:otherwise>
							<div class="col-lg-6 col-md-6 col-xs-6">  
								<label>${cusPojo.subscriber.expiryDateString}
								</label>
							</div>
						</c:otherwise>
					</c:choose>
				</alepo-core:div>
			
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<a href="javascript: void(0);" id="show_more2" onClick="showMore('showMoreBillContent', 'show_more2');" style="float:right;"><liferay-ui:message key="SHOW_MORE" />&nbsp;<i class="fa-solid fa-angle-right"></i></a>
					</div>
				</alepo-core:div>
			
			 <div id="showMoreBillContent">
				<c:if test="${not cusPojo.subscriber.isPrepaid}">
					<alepo-core:div class="row nowrap" id="block2_lastInvoiceDate" dependson="lastInvoiceDate">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label for="allowedOutstanding">${billingInfo.lastBill.createDateString }</label>
						</div>
					</alepo-core:div>
				
					<alepo-core:div class="row nowrap" id="block2_lastInvoiceAmount" dependson="lastInvoiceAmount">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_AMOUNT"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label for="allowedOutstanding">${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${lastBillTotal}</alepo-core:span></label>
						</div>
					</alepo-core:div>
					
					<alepo-core:div class="row nowrap" id="block2_lastInvoiceAmount_PreferredCurrency" dependson="lastInvoiceAmount" style="display: none;">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_AMOUNT"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label for="allowedOutstanding">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${lastBillTotalBasedOnPreferredCurrency}</alepo-core:span></label>
						</div>
					</alepo-core:div>
				</c:if>
			
				<alepo-core:div class="row nowrap" id="block2_lastPaymentDate" dependson="lastPaymentDate">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAYMENT_DATE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="allowedOutstanding"><%=payment.getCreateDateString() %></label>
					</div>
				</alepo-core:div>
			
				<alepo-core:div  id="block2_paymentType" dependson="paymentType">
					<alepo-core:div class="row nowrap" id="block2_paymentType" dependson="paymentType">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="ENABLE_DIRECT_DEBIT"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<div class="row">
	    						<div class="col">
	      							<label class="switch">
										<input type="checkbox" name="paymentType" id="paymentType" onchange="changePaymentType();">
										<div class="slider round"></div>
									</label>
	    						</div>
	    						<div class="col" id="EnableDirectDebit">
										<div class="col-lg-9 col-md-9 col-xs-9">
										<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="BANK_ACCOUNT_DETAILS"/>', '${openPageUrl}&CMD=bankAccountDetails&mvcPath=/360customerview/accountsummary/accountsummary_includes/bankAccountDetails.jsp', 700, 600);">
											<i id="block2_accountInformationChange" class="fa-solid fa-pen-to-square gray-icon float-right mr-2 mt-2"></i>
										</a>		
										</div>
	   						 	</div>
	  						</div>
						</div>
					</alepo-core:div>
				</alepo-core:div>
				
				<c:if test="${cusPojo.subscriber.paymentType eq 1}">
					<alepo-core:div class="row nowrap" id="block2_directDebitStatus" dependson="status">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="DIRECT_DEBIT_STATUS"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<%if(subscriberAccount.getStatus() == 0 || subscriberAccount.getStatus() == 2){ %>
								<span style="color:#980000;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%}else{ %>
								<span style="color:#31b404;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%} %>					
						</div>
					</alepo-core:div>
				</c:if>
				
				<% if("true".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","Misc","enableAutoDataTopup"))) { %>
					<alepo-core:div class="row nowrap" id="block2_autoDataTopup" dependson="autoDataTopup">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="AUTO_DATA_POP_UP_LABEL"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="autoDataTopup"><%=autoTopUpValue%></label>
						<% if(autoTopUpValue == "Yes") { %>
							<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="AUTO_DATA_TOP_UP_DETAILS"/>', '${openPageUrl}&CMD=autoTopupDetails&mvcPath=/360customerview/accountsummary/accountsummary_includes/autoTopupDetails.jsp', 400, 300);">
								View Details
							</a>
						<%}%>
					</div>
				</alepo-core:div>
				<%}%>
				
				<alepo-core:div class="row nowrap" id="block2_lastPaidAmount" dependson="lastPaidAmount">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAID_AMOUNT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="allowedOutstanding"><span id="currencySymbolCls"></span>&nbsp;<alepo-core:span currencyFormat="true" >${lastPaidAmount}</alepo-core:span></label>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap" id="block2_lastPaidAmount_PreferredCurrency" dependson="lastPaidAmount" style="display: none;">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAID_AMOUNT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="allowedOutstanding">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${lastPaidAmountBasedOnPreferredCurrency}</alepo-core:span></label>
					</div>
				</alepo-core:div>
			
				<c:if test="${not empty cusPojo.subscriber.suspendDate && cusPojo.subscriber.accountStatus eq 6 }">
					<alepo-core:div class="row nowrap" id="block2_suspendDate" dependson="suspendDate">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="SUSPEND_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label for="suspendDate">${cusPojo.subscriber.suspendDateString}</label>
						</div>
					</alepo-core:div>
				
					<alepo-core:div class="row nowrap" id="block2_blockedDate" dependson="blockedDate">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="BLOCKED_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label for="accountStatusDate">${cusPojo.subscriber.accountStatusDateString}</label>
						</div>
					</alepo-core:div>
				</c:if>
			
				<c:if test="${!cusPojo.subscriber.isPrepaid }"> 	
					<alepo-core:div id="block2_gracePeriodDate" dependson="gracePeriodDate">
						<alepo-core:div class="row nowrap" id="block2_gracePeriodDate" dependson="gracePeriodDate">
							<div class="col-lg-6 col-md-6 col-xs-6">
								<label class="pull-text-right"><liferay-ui:message key="GRACE_PERIOD_DATE"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6">
								<label for="gracePeriodDate">${billingInfo.paymentDueDate}</label>			
							</div>
						</alepo-core:div>
					</alepo-core:div>
				</c:if>
			
				<alepo-core:div  id="block2_itemizedBill" dependson="itemizedBill">
					<alepo-core:div class="row nowrap" id="block2_itemizedBill" dependson="itemizedBill">
						<div class="col-lg-6 col-md-6 col-xs-6">
							<label class="pull-text-right"><liferay-ui:message key="ITEMIZED_BILL"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6">
								<label class="switch">
	  								<input type="checkbox" name="itemizedBill" id="itemizedBill" onchange="changeItemizedBillType();">
									<div class="slider round"></div>
								</label>		
						</div>				
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<a href="javascript: void(0);" id="show_less2" onClick="showLess('showMoreBillContent', 'show_more2');" style="float:right;"><liferay-ui:message key="SHOW_LESS" />&nbsp;<i class="fa-solid fa-angle-up"></i></a>
					</div>
				</alepo-core:div>
			 </div>
			</alepo-core:div>
		</div>
	</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>
