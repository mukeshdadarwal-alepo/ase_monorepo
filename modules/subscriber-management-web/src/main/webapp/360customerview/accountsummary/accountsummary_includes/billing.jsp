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
<script type="text/javascript">
	jQuery(document).ready(function()
	{
		$("#showMoreAccContent").hide();
		$("#showMoreBillContent").hide();
		
		<%if (!isParentChildType) {%>
         	$('#tab-15').hide();
		<%}%>	

		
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
		    	modalPopup('<liferay-ui:message key="raiseOTCCharges" />','<%=applyOTCChargeView%>',500,450);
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
		 if ("<%= payment.getPaymentCurrency()%>" === "Dollar") {
		        $('#currencySymbolCls').text("<%=currencySymbol%>");
		    } else {
		        $('#currencySymbolCls').text(currSymbol);
		    }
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

            <alepo-core:div class="row py-2 my-2" >
                <alepo-core:div class="col-md-3 pb-2" id="block2_mainWalletBalance" dependson="mainWalletBalance">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="MAIN_WALLET_BALANCE"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <c:if test="${subscriberMainWalletBalance eq 0 || subscriberMainWalletBalance lt 0}">
                        <span style="color:#980000;font-weight:bold" >
                            <label for="mainWalletBalance" class="font-big">
                                ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big" >${subscriberMainWalletBalance}</alepo-core:span>
                            </label>
                        </span>
                    </c:if>
                    <c:if test="${subscriberMainWalletBalance gt 0}">
                        <span style="color:#31B404;font-weight:bold" >
                            <label for="mainWalletBalance" class="font-big">
                                ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big">${subscriberMainWalletBalance}</alepo-core:span>
                            </label>
                        </span>
                    </c:if>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_mainWalletBalance_PreferredCurrency" dependson="mainWalletBalance" style="display: none;">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="MAIN_WALLET_BALANCE"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <c:if test="${subscriberMainWalletBalance eq 0 || subscriberMainWalletBalance lt 0}">
                        <span style="color:#980000;font-weight:bold">
                            <label for="mainWalletBalance" class="font-big">
                                ${preferredCurrencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${mainWalletBalanceBasedOnPreferredCurrency}</alepo-core:span>
                            </label>
                        </span>
                    </c:if>
                    <c:if test="${subscriberMainWalletBalance gt 0}">
                        <span style="color:#31B404;font-weight:bold" >
                            <label for="mainWalletBalance" class="font-big">
                                ${preferredCurrencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${mainWalletBalanceBasedOnPreferredCurrency}</alepo-core:span>
                            </label>
                        </span>
                    </c:if>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_outstandingBalance" dependson="outstandingBalance">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="OUTSTANDING_BALANCE"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
                            <span style="color:#980000;font-weight:bold" >
                                <label for="outstandingBalance" class="font-big">
                                    ${currencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                        <c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">
                            <span style="color:#31B404;font-weight:bold">
                                <label for="outstandingBalance" class="font-big">
                                    ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big" >${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_outstandingBalance_PreferredCurrency" dependson="outstandingBalance" style="display: none;">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="OUTSTANDING_BALANCE"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
                            <span style="color:#980000;font-weight:bold" >
                                <label for="outstandingBalance" class="font-big">
                                    ${preferredCurrencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${outstandingBalanceBasedOnPreferredCurrency}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                        <c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">
                            <span style="color:#31B404;font-weight:bold">
                                <label for="outstandingBalance" class="font-big">
                                    ${preferredCurrencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${outstandingBalanceBasedOnPreferredCurrency}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2 textWrap" id="block2_allowedOutstanding" dependson="maxDebt">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="MAX_DEBT" />
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <label for="allowedOutstanding" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${cusPojo.subscriber.maxDebt}</alepo-core:span></label>
                        <%	if(isShowable("updateMaxDebt")) { %>
                                <a href="javascript: void(0);" id="editAllowedOutstanding" onClick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>', '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp', 400, 300);">
                                    <i id="block1_edit_maxDebt" class="fa-solid fa-pen-to-square gray-icon pt-1 ml-1 mt-1"></i>
                                </a>
                        <% 	} %>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_allowedOutstanding_PreferredCurrency" dependson="maxDebt" style="display: none;">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="MAX_DEBT" />
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <label for="allowedOutstanding" class="font-big">${preferredCurrencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${maxdebitBalanceBasedOnPreferredCurrency}</alepo-core:span></label>
                        <%	if(isShowable("updateMaxDebt")) { %>
                            <a href="javascript: void(0);" id="editAllowedOutstanding" onClick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>', '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp', 400, 300);">
                                <i id="block1_edit_maxDebt" class="fa-solid fa-pen-to-square gray-icon ml-1 pt-1 mt-1"></i>
                            </a>
                        <% 	} %>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_lastInvoiceAmount" dependson="lastInvoiceAmount">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="LAST_INVOICE_AMOUNT"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <label for="allowedOutstanding" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true"  class="font-big">${lastBillTotal}</alepo-core:span></label>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-3 pb-2" id="block2_lastInvoiceAmount_PreferredCurrency" dependson="lastInvoiceAmount" style="display: none;">
                    <alepo-core:div class="row pb-2 main-gray-text">
                        <liferay-ui:message key="LAST_INVOICE_AMOUNT"/>
                    </alepo-core:div>
                    <alepo-core:div class="row textWrap">
                        <label for="allowedOutstanding" class="font-big">${preferredCurrencySymbol}<alepo-core:span currencyFormat="true" class="font-big" >${lastBillTotalBasedOnPreferredCurrency}</alepo-core:span></label>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="row nowrap pb-2 mb-1" id="block__PreferredCurrency" dependson="PreferredCurrency">
                <div class="col-lg-6 col-md-6 col-xs-6 textWrap">
                    <label class="pull-text-right"><liferay-ui:message key="Preferred_Currency"/> (${cusPojo.subscriberDetail.preferredCurrency})</label>
                </div>
                <div class="col-lg-6 col-md-6 col-xs-6 textWrap">
                    <label class="switch">
                        <input type="checkbox" name="PreferredCurrency" id="PreferredCurrency" onchange="changeofPreferredCurrencyToggle();">
                        <div class="slider round"></div>
                    </label>
                </div>
            </alepo-core:div>


            <div id="hiddenContent" class="hidden-content row px-4" style="display: none;">
            <div class="qk-line"></div>
			<alepo-core:div class="row nowrap pb-2 mb-1" dependson="manualexpiration" id="block2_manualexpiration">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap expirationAccount">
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

				<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_discountPolicyIndex" dependson="discountPolicyIndex">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="DISCOUNT_POLICY_INDEX" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap discountPolicyIndex">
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
							<i id="block2_discount_edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
						</a>
					</div>
				</alepo-core:div>

				<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_expiryDate" dependson="expiryDate">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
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
							<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
								<c:choose>
									<c:when test="${perpetualServiceAvailable}">
										<label for="expiryDate">${perpetualExpirayDate}</label>
									</c:when>
									<c:otherwise>
									 <label for="expiryDate">${cusPojo.subscriber.expiryDateString}</label>
									 <alepo-core:span dependson="expiryDateEdit" >
										<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=expiryDate&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 450, 380);">
											<i id="block2_expiryDate_change" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
										</a>
									  </alepo-core:span>
									</c:otherwise>
								</c:choose>
							</div>
						</c:when>
						<c:otherwise>
							<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
								<label>${cusPojo.subscriber.expiryDateString}
								</label>
							</div>
						</c:otherwise>
					</c:choose>
				</alepo-core:div>

				<c:if test="${not cusPojo.subscriber.isPrepaid}">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_lastInvoiceDate" dependson="lastInvoiceDate">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label for="allowedOutstanding">${billingInfo.lastBill.createDateString }</label>
						</div>
					</alepo-core:div>


				</c:if>

				<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_lastPaymentDate" dependson="lastPaymentDate">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAYMENT_DATE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label for="allowedOutstanding"><%=payment.getCreateDateString() %></label>
					</div>
				</alepo-core:div>

				<alepo-core:div  id="block2_paymentType" dependson="paymentType">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_paymentType" dependson="paymentType">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="ENABLE_DIRECT_DEBIT"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<div class="row">
	    						<div class="">
	      							<label class="switch">
										<input type="checkbox" name="paymentType" id="paymentType" onchange="changePaymentType();">
										<div class="slider round"></div>
									</label>
	    						</div>
	    						<div class="" id="EnableDirectDebit">
										<div class="col-lg-9 col-md-9 col-xs-9">
										<a href="javascript: void(0);" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="BANK_ACCOUNT_DETAILS"/>', '${openPageUrl}&CMD=bankAccountDetails&mvcPath=/360customerview/accountsummary/accountsummary_includes/bankAccountDetails.jsp', 700, 600);">
											<i id="block2_accountInformationChange" class="fa-solid fa-pen-to-square gray-icon mr-2 mt-2"></i>
										</a>
										</div>
	   						 	</div>
	  						</div>
						</div>
					</alepo-core:div>
				</alepo-core:div>

				<c:if test="${cusPojo.subscriber.paymentType eq 1}">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_directDebitStatus" dependson="status">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="DIRECT_DEBIT_STATUS"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<%if(subscriberAccount.getStatus() == 0 || subscriberAccount.getStatus() == 2){ %>
								<span style="color:#980000;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%}else{ %>
								<span style="color:#31b404;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%} %>
						</div>
					</alepo-core:div>
				</c:if>

				<% if("true".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","Misc","enableAutoDataTopup"))) { %>
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_autoDataTopup" dependson="autoDataTopup">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="AUTO_DATA_POP_UP_LABEL"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label for="autoDataTopup"><%=autoTopUpValue%></label>
						<% if(autoTopUpValue == "Yes") { %>
							<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="AUTO_DATA_TOP_UP_DETAILS"/>', '${openPageUrl}&CMD=autoTopupDetails&mvcPath=/360customerview/accountsummary/accountsummary_includes/autoTopupDetails.jsp', 400, 300);">
								View Details
							</a>
						<%}%>
					</div>
				</alepo-core:div>
				<%}%>

				<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_lastPaidAmount" dependson="lastPaidAmount">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAID_AMOUNT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label for="allowedOutstanding"><span id="currencySymbolCls">${currencySymbol}</span>&nbsp;<alepo-core:span currencyFormat="true" >${lastPaidAmount}</alepo-core:span></label>
					</div>
				</alepo-core:div>

				<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_lastPaidAmount_PreferredCurrency" dependson="lastPaidAmount" style="display: none;">
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAID_AMOUNT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
						<label for="allowedOutstanding">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${lastPaidAmountBasedOnPreferredCurrency}</alepo-core:span></label>
					</div>
				</alepo-core:div>

				<c:if test="${not empty cusPojo.subscriber.suspendDate && cusPojo.subscriber.accountStatus eq 6 }">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_suspendDate" dependson="suspendDate">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="SUSPEND_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label for="suspendDate">${cusPojo.subscriber.suspendDateString}</label>
						</div>
					</alepo-core:div>

					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_blockedDate" dependson="blockedDate">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="BLOCKED_DATE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label for="accountStatusDate">${cusPojo.subscriber.accountStatusDateString}</label>
						</div>
					</alepo-core:div>
				</c:if>

				<c:if test="${!cusPojo.subscriber.isPrepaid }">
					<alepo-core:div id="block2_gracePeriodDate" dependson="gracePeriodDate">
						<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_gracePeriodDate" dependson="gracePeriodDate">
							<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
								<label class="pull-text-right"><liferay-ui:message key="GRACE_PERIOD_DATE"/></label>
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
								<label for="gracePeriodDate">${billingInfo.paymentDueDate}</label>
							</div>
						</alepo-core:div>
					</alepo-core:div>
				</c:if>

				<alepo-core:div  id="block2_itemizedBill" dependson="itemizedBill">
					<alepo-core:div class="row nowrap pb-2 mb-1" id="block2_itemizedBill" dependson="itemizedBill">
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
							<label class="pull-text-right"><liferay-ui:message key="ITEMIZED_BILL"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap">
								<label class="switch">
	  								<input type="checkbox" name="itemizedBill" id="itemizedBill" onchange="changeItemizedBillType();">
									<div class="slider round"></div>
								</label>
						</div>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div dependson="INVOICE_PREFERENCE" id="invoicePreference" >
		    		<div class="row nowrap pb-2 mb-1" id="block2_invoicePreference" >
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap ">
							<label class="pull-text-right"><liferay-ui:message key="INVOICE_PREFERENCE"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 textWrap invoicePreference">
							${invoicePreference}
							<alepo-core:span   dependson="invoicePreference">
							   <a href="javascript: void(0);" class="editInvoicePreference" onClick="modalPopup('<liferay-ui:message key="UPDATE_INVOICE_PREFERENCE" />', '${openPageUrl}&CMD=InvoicePreferenceEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/invoicePreferenceEdit.jsp', 400, 300);">
								<i id="block2_edit_invoicePreference" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
							   </a>
							</alepo-core:span>
						</div>
					</div>
				</alepo-core:div>
			</alepo-core:div>
			</div>
			<div class="col-md-12 py-2 px-0">
                <a href="#" id="moreDetailsLink">More Details</a>
            </div>
		</div>
	</alepo-core:div>

	<script type="text/javascript">
	    document.getElementById('moreDetailsLink').addEventListener('click', function(event) {
            event.preventDefault();
            var content = document.getElementById('hiddenContent');
            if (content.style.display === 'none' || content.style.display === '') {
                content.style.display = 'block';
                this.textContent = 'Less Details';
            } else {
                content.style.display = 'none';
                this.textContent = 'More Details';
            }
        });
        jQuery(document).ready(function() {
            if('<%=subscriberObj.getPaymentType()%>' == 0) {
                $("#paymentType").val(0);
                $("#paymentType").removeAttr('checked');
                $("#EnableDirectDebit").hide();
            } else {
                $("#paymentType").val(1);
                $("#paymentType").attr('checked', 'checked');
                $("#EnableDirectDebit").show();
            }

            $('#paymentType').change(function() {
                if ($('#paymentType').is(':checked')) {
                    $("#paymentType").val(1);
                    $("#EnableDirectDebit").show();
                } else {
                    $("#paymentType").val(0);
                    $("#EnableDirectDebit").hide();
                }
            });

            if('<%=subscriberObj.getItemizedBill()%>' == 'false' || '<%=subscriberObj.getItemizedBill()%>' == 0) {
                $("#itemizedBill").val(0);
                $("#itemizedBill").removeAttr('checked');
            } else {
                $("#itemizedBill").val(1);
                $("#itemizedBill").attr('checked', 'checked');
            }

            $('#itemizedBill').change(function() {
                if ($('#itemizedBill').is(':checked')) {
                    $("#itemizedBill").val(1);
                } else {
                    $("#itemizedBill").val(0);
                }
            });

            if('${CurrencyName}'=='${cusPojo.subscriberDetail.preferredCurrency}') {
                $("#block__PreferredCurrency").hide();
            }
        });

        function changePaymentType() {
            if ($('#paymentType').is(':checked')) {
                $("#paymentType").val(1);
                $("#EnableDirectDebit").show();
            } else {
                $("#paymentType").val(0);
                $("#EnableDirectDebit").hide();
            }

            var paymentType = $("input[name='paymentType']").val();
            var postData = {};
            var url = '<%=editSubscriberAccount%>' + '&paymentType='+ paymentType;
            $.ajax({
                url:  url,
                type: 'POST',
                dataType: 'json',
                data: postData,
                beforeSend: function(){
                    $('.response').remove();
                    return true;
                },
                success: function(data) {
                    // Handle success
                },
                error: function(data) {
                    // Handle error
                }
            });
        }

        function changeItemizedBillType() {
            if ($('#itemizedBill').is(':checked')) {
                $("#itemizedBill").val(1);
            } else {
                $("#itemizedBill").val(0);
            }

            var itemizedBill = $("input[name='itemizedBill']").val();
            var postData = {};
            var url = '<%=editItemizedBill%>' + '&itemizedBill='+ itemizedBill;
            $.ajax({
                url:  url,
                type: 'POST',
                dataType: 'json',
                data: postData,
                beforeSend: function(){
                    $('.response').remove();
                    return true;
                },
                success: function(data) {
                    // Handle success
                },
                error: function(data) {
                    // Handle error
                }
            });
        }

        function changeofPreferredCurrencyToggle() {
            var x = document.getElementById('PreferredCurrency').checked ? "selected" : "deselected";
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
    </script>