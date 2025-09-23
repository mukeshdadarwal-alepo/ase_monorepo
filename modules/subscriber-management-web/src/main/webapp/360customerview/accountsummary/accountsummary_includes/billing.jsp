<%@page import="com.alepo.se.administrator.utils.TimeZoneHelper"%>
<%@ page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@ page import="com.liferay.portal.kernel.util.PropsUtil" %>
<%
    // Check if legacy mode is enabled
    boolean isLegacyMode = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false);

    FreezeAccountPolicy freezeAccountPolicy = null;
	boolean isActive = false;
	String endFreezeDate = "";
	String startFreezeDate = "";
	SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
	String freezeAccountPolicyName = "";
	boolean isParentChildType = false;
	boolean viewTransferredInvoices = false;

	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberState subscriberState = subscriberObj.getState();
	float subscriberMainWalletBalance = subscriberObj.fetchWalletBalance();

	isActive = subscriberObj.hasFreezePolicy();
	if (isActive) {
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
	try {
		if(SubscriberLocalServiceUtil.isActivePerpetualServiceAvailableOfSubscriber(subscriberObj.getSubscriberId())) {
		    perpetualServiceAvailable = true;
		    SimpleDateFormat sDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"));
		    Date pExpirayDate =  DateUtils.addYears(subscriberDetail.getCreateDate(), 99);
		    perpetualExpirayDate = sDateFormat.format(pExpirayDate);
		}
	} catch(Exception e) {
        // Log exception if needed
    }

    String invoicePreferenceIndex = String.valueOf(subscriberDetail.getInvoicePreference());
    String invoicePreference = invoicePreferenceMap.get(invoicePreferenceIndex);
	int onExpireAction=subscriberDetail.getOnExpireAction();

	double lastBillTotal = BillsLocalServiceUtil.getLastBill(subscriberObj.getSubscriberIndex()).getTotal();

	String CurrencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencyName");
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
    request.setAttribute("lastBillTotal", lastBillTotal);
    request.setAttribute("subscriberMainWalletBalance", subscriberMainWalletBalance);

    String[] statusList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "Status").split(",");
    String subscriberAccountStatus = "";
    String accountIndex = "0";
    SubscriberAccount subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(subscriberObj.getSubscriberIndex());
    if (subscriberObj.getPaymentType() == 1) {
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
    String autoTopUpValue = (subscriberObj.getAutoTopup() != 0 && StringUtils.isNotBlank(subscriberObj.getAutoTopAssociatedServiceOption())) ? "Yes" : "No";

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

    SubscriberDetail subdetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
    String rootId = subdetails.getParentMbrSubscriberId();
    long rootIndex = subdetails.getMbrUserIndex();
    if (subdetails.getMbrUserIndex() > 0) {
        SubscriberHierarchy subscriberHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(Long.parseLong(recId));
        if (subscriberHierarchy != null) {
            rootIndex = subscriberHierarchy.getRootUserIndex();
            try {
                Subscriber root = SubscriberLocalServiceUtil.getSubscriber(rootIndex);
                rootId = root.getSubscriberId();
                isParentChildType = true;
                if(subscriberHierarchy.getIsParent() > 0) {
                    viewTransferredInvoices = true;
                }
            } catch (NoSuchSubscriberException e) {
                // Log exception if needed
            }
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

	Payments payment = PaymentsLocalServiceUtil.getLastPayment(subscriberObj.getSubscriberIndex());
	double exchangeRate1 = 1f;
	if(StringUtils.isNotEmpty(payment.getPaymentCurrency()) && !subscriberDetail.getPreferredCurrency().equalsIgnoreCase(payment.getPaymentCurrency())){
		exchangeRate1 = CurrencyExchangeRatesLocalServiceUtil.getCurrencyExchangeRate(payment.getPaymentCurrency(),subscriberDetail.getPreferredCurrency()).getExchangeRate();
	}
	request.setAttribute("lastPaidAmount", payment.getAmount());
	

%>

<script type="text/javascript">
	jQuery(document).ready(function()
	{		
		$('.billingInformationCard ul.dropdown-menu a').click(function(event) {
		    event.preventDefault();
		    if($(this).parent().attr('class').indexOf('postPaymentURL')>-1){
		    	modalPopup('<liferay-ui:message key="ACCOUNT_ADJUSTMENT" />','<%=postPaymentURL%>',1100,850);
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
		    	modalPopup('<liferay-ui:message key="raiseOTCCharges" />','<%=applyOTCChargeView%>',700,310);
		    }else if($(this).parent().attr('class').indexOf('viewOTCCharges')>-1){
		    	modalPopup('<liferay-ui:message key="viewOTCCharges" />','<%=listOTCCharges%>',1000,670);
		    }else if($(this).parent().attr('class').indexOf('generatePerformaInvoice')>-1){
                modalPopup('<liferay-ui:message key="PROFORMA_INVOICE" />','<%=generateProformaInvoiceUrl%>',700,450);
            }
		});
	});
</script>
<style>
    .currencyBreak {
        word-break: break-all;
    }

    /* Style for disabled auto pay toggle */
    input[type="checkbox"]:disabled + .slider {
        opacity: 0.5;
        cursor: not-allowed;
    }

    .switch input:disabled {
        cursor: not-allowed;
    }

    /* Responsive styles for billing fields - Legacy mode only */
    <% if(isLegacyMode) { %>
    @media (min-width: 768px) and (max-width: 1399px) {
        #block2_mainWalletBalance,
        #block2_outstandingBalance,
        #block2_maxDebtAmount,
        #block2_lastInvoiceAmount {
            flex: 0 0 50% !important;
            max-width: 50% !important;
        }
    }

    @media (min-width: 1400px) {
        #block2_mainWalletBalance,
        #block2_outstandingBalance,
        #block2_maxDebtAmount,
        #block2_lastInvoiceAmount {
            flex: 0 0 25% !important;
            max-width: 25% !important;
        }
    }
    <% } %>
</style>
<alepo-core:div id="block2" dependson="billingInformation"  class="customer360card billingInformationCard mb-3">
		<div class="customer-card-header">
				<h4 ><liferay-ui:message key="BILLING_INFORMATION"/> </h4>
				<div id="billingmenu" class="onclick-Menu" >
				<liferay-ui:icon-menu id="billingmenu" cssClass="onclick-Menu" direction="left-side" icon="<%= StringPool.BLANK %>" markupView="lexicon" message="<%= StringPool.BLANK %>" showWhenSingleIcon="<%= true %>" showArrow="false" extended="false">
						<c:choose>
						  		<c:when test="${cusPojo.subscriberDetail.mbrUserIndex eq 0 && cusPojo.subscriber.accountStatus ne 6 || cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
						    		<%if(isShowable("postPaymentURL")) {%>
						    			<liferay-ui:icon  message="ACCOUNT_ADJUSTMENT" target="_blank" id="postPaymentURL" cssClass="postPaymentURL" url="#"/>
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
						<% if((GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false))){ %>
						<c:if test="${!cusPojo.subscriber.isPrepaid && _currentState ne 'FINALIZED' &&  _currentState ne 'NOT_STARTED' }">
                            <%if(isShowable("generatePerformaInvoice")) {%>
                                <liferay-ui:icon  message="GENERATE_PROFORMA_BILL" target="_blank" id="generatePerformaInvoice" cssClass="generatePerformaInvoice" url="#"/>
                            <%} %>
                        </c:if>
                        <% } %>
				</liferay-ui:icon-menu>
				</div>
		</div>

		<div class="customer-card-body">
			<alepo-core:div dependson="billingInformation">

            <alepo-core:div class="row py-2 px-4 my-2" >
                <% if(isLegacyMode) { %>
                <!-- Legacy Mode: Main Wallet, Outstanding, Max Debt, Last Invoice -->
                <alepo-core:div class="col-12 col-md-6 col-xl-3 mb-3 mb-xl-0" id="block2_mainWalletBalance" dependson="mainWalletBalance">
                    <alepo-core:div class="row pb-2">
                        <label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
                            <liferay-ui:message key="MAIN_WALLET_BALANCE"/>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <label for="mainWalletBalance" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${subscriberMainWalletBalance}</alepo-core:span></label>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-12 col-md-6 col-xl-3 mb-3 mb-xl-0" id="block2_outstandingBalance" dependson="outstandingBalance">
                    <alepo-core:div class="row pb-2">
	                    <label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
	                    	<liferay-ui:message key="OUTSTANDING_BALANCE"/>
	                    </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
                            <span style="color:#980000;font-weight:bold" >
                                <label for="outstandingBalance" class="font-big">
                                    <c:if test="${cusPojo.subscriber.userPaymentBalance lt 0}">
					                    ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance * -1}</alepo-core:span>
					                </c:if>
					                <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0}">
					                    ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
					                </c:if>
                                </label>
                            </span>
                        </c:if>
                        <c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">
                            <span style="color:#31B404;font-weight:bold">
                                <label for="outstandingBalance" class="font-big">
                                    -${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-12 col-md-6 col-xl-3 mb-3 mb-xl-0" id="block2_maxDebtAmount" dependson="maxDebtAmount">
                    <alepo-core:div class="row pb-2">
                        <label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
                            <liferay-ui:message key="MAX_DEBT"/>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <label for="maxDebtAmount" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.maxDebt}</alepo-core:span></label>
                        <%if(isShowable("maxDebtEdit")) {%>
                            <a href="javascript: void(0);" class="changeMaxDebt" onclick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>', '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp', 400, 300);">
                                <i id="block2_maxDebt_edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
                            </a>
                        <%} %>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-12 col-md-6 col-xl-3 mb-3 mb-xl-0" id="block2_lastInvoiceAmount" dependson="lastInvoiceAmount">
                    <alepo-core:div class="row pb-2">
                     	<label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
	                    	<liferay-ui:message key="LAST_INVOICE_AMOUNT"/>
	                    </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <label for="allowedOutstanding" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true"  class="font-big currencyBreak">${lastBillTotal}</alepo-core:span></label>
                    </alepo-core:div>
                </alepo-core:div>
                <% } else { %>
                <!-- Non-Legacy Mode: Outstanding, Last Invoice, Next Renewal -->
                <alepo-core:div class="col-4" id="block2_outstandingBalance" dependson="outstandingBalance">
                    <alepo-core:div class="row pb-2">
	                    <label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
	                    	<liferay-ui:message key="OUTSTANDING_BALANCE"/>
	                    </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0 || cusPojo.subscriber.userPaymentBalance lt 0}">
                            <span style="color:#980000;font-weight:bold" >
                                <label for="outstandingBalance" class="font-big">
                                    <c:if test="${cusPojo.subscriber.userPaymentBalance lt 0}">
					                    ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance * -1}</alepo-core:span>
					                </c:if>
					                <c:if test="${cusPojo.subscriber.userPaymentBalance eq 0}">
					                    ${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
					                </c:if>
                                </label>
                            </span>
                        </c:if>
                        <c:if test="${cusPojo.subscriber.userPaymentBalance gt 0}">
                            <span style="color:#31B404;font-weight:bold">
                                <label for="outstandingBalance" class="font-big">
                                    -${currencySymbol}<alepo-core:span currencyFormat="true" class="font-big currencyBreak">${cusPojo.subscriber.userPaymentBalance}</alepo-core:span>
                                </label>
                            </span>
                        </c:if>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-4" id="block2_lastInvoiceAmount" dependson="lastInvoiceAmount">
                    <alepo-core:div class="row pb-2">
                     	<label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
	                    	<liferay-ui:message key="LAST_INVOICE_AMOUNT"/>
	                    </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <label for="allowedOutstanding" class="font-big">${currencySymbol}<alepo-core:span currencyFormat="true"  class="font-big currencyBreak">${lastBillTotal}</alepo-core:span></label>
                    </alepo-core:div>
                </alepo-core:div>

               <alepo-core:div class="col-4" id="block2_expiryDate" dependson="expiryDate">
					 <alepo-core:div class="row pb-2">
							<c:choose >
								<c:when test="${cusPojo.subscriber.isPrepaid}">
									 <label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
				                    	<liferay-ui:message key="PREPAID_EXPIRY_DATE" />
				                    </label>
								</c:when>
								<c:otherwise>
									<label class="pull-text-right main-gray-text" style="font-size: 16px !important;">
				                    	<liferay-ui:message key="POSTPAID_EXPIRY_DATE" />
				                    </label>
								</c:otherwise>
							</c:choose>
					</alepo-core:div>
					<alepo-core:div class="row">
						<c:choose>
							<c:when test="${cusPojo.subscriber.isPrepaid}">
									<c:choose>
										<c:when test="${perpetualServiceAvailable}">
											<label for="expiryDate" class="font-big"><%=TimeZoneHelper.convertDateToTenantPreferredTimeZone(perpetualExpirayDate)%></label>
										</c:when>
										<c:otherwise>
										 <label for="expiryDate" class="font-big"><%=TimeZoneHelper.convertDateToTenantPreferredTimeZone(subscriberObj.getExpiryDate())%></label>
										</c:otherwise>
									</c:choose>
							</c:when>
							<c:otherwise>
									<label class="font-big"> <%=TimeZoneHelper.convertDateToTenantPreferredTimeZone(subscriberObj.getExpiryDate())%></label>
							</c:otherwise>
						</c:choose>
					</alepo-core:div>
				</alepo-core:div>
                <% } %>
            </alepo-core:div>

            <% if(isLegacyMode){ %>
            <div class="row px-4">
                <div class="col-12 text-left">
                    <a href="javascript:void(0);" id="billingToggler" class="billing-toggler" onclick="toggleBillingContent();">
                        <span class="toggler-text"><liferay-ui:message key="MORE_DETAILS" /></span>
                        <i class="fa fa-chevron-down ml-1"></i>
                    </a>
                </div>
            </div>
            <% } %>

            <div id="hiddenContent" class="hidden-content px-4" style="display: block;">
            <div class="qk-line"></div>
			<alepo-core:div class="row nowrap customer-info-row" dependson="manualexpiration" id="block2_manualexpiration">
					<div class="col-4">
						<label class="pull-text-right"><liferay-ui:message key="USE_MANUAL_EXPIRATION_ACCOUNT" /></label>
					</div>
					<div class="col-4 pl-1 expirationAccount">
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

				<alepo-core:div class="row nowrap customer-info-row" id="block2_discountPolicyIndex" dependson="discountPolicyIndex">
					<div class="col-4">
						<label class="pull-text-right"><liferay-ui:message key="DISCOUNT_POLICY_INDEX" /></label>
					</div>
					<div class="col-4 pl-1 discountPolicyIndex">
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
						<%if(isShowable("discountPolicyIndex")) {%>
							<a href="javascript: void(0);"  class="changeDiscountPolicy" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=discountPolicyIndex&mvcPath=/360customerview/accountsummary/accountsummary_includes/accountInformationEdit.jsp', 400, 300);">
								<i id="block2_discount_edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
							</a>
						<%} %>
					</div>
				</alepo-core:div>

				<c:if test="${not cusPojo.subscriber.isPrepaid}">
					<alepo-core:div class="row nowrap customer-info-row" id="block2_lastInvoiceDate" dependson="lastInvoiceDate">
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_DATE"/></label>
						</div>
						<div class="col-4 pl-1">
							<label for="allowedOutstanding">${billingInfo.lastBill.createDateString }</label>
						</div>
					</alepo-core:div>


				</c:if>

				<alepo-core:div class="row nowrap customer-info-row" id="block2_lastPaymentDate" dependson="lastPaymentDate">
					<div class="col-4">
						<label class="pull-text-right"><liferay-ui:message key="LAST_PAYMENT_DATE"/></label>
					</div>
					<div class="col-4 pl-1">
						 <label for="allowedOutstanding">
				            <c:choose>
				                <c:when test="${lastPaidAmount lt 0}">
				                    -&nbsp;<span id="currencySymbolCls">${currencySymbol}</span>
				                    <alepo-core:span currencyFormat="true" >${-lastPaidAmount}</alepo-core:span>
				                </c:when>
				                <c:otherwise>
				                    <span id="currencySymbolCls">${currencySymbol}</span>
				                    <alepo-core:span currencyFormat="true" >${lastPaidAmount}</alepo-core:span>
				                </c:otherwise>
				            </c:choose>
				            &nbsp;<alepo-core:span><% if(payment != null && payment.getCreateDateString() != null && !payment.getCreateDateString().isEmpty()) { %>( paid on <%= TimeZoneHelper.convertDateToTenantPreferredTimeZone(payment.getCreateDate())%> )<% } %></alepo-core:span>
				        </label>
					</div>
				</alepo-core:div>
				
			
				<alepo-core:div class="row nowrap customer-info-row" id="block2_paymentType" dependson="paymentType">
                    <div class="col-4">
                        <label class="pull-text-right">
                            <liferay-ui:message key="ENABLE_DIRECT_DEBIT"/>
                        </label>
                    </div>
                    <div class="d-flex align-items-center col-4 pl-1">
                        <label class="switch" style="top: 0 !important;">
                            <input type="checkbox" name="paymentType" id="paymentType" onchange="changePaymentType();"
                                   <%=subscriberObj.getPaymentType() == 0 ? "disabled" : ""%>>
                            <div class="slider round"></div>
                        </label>
                        <div class="ml-2 direct-debit-status mb-1">
                            <span id="status-enrolled" style="display:none; color:#31B404;">
                                <liferay-ui:message key="ENROLLED"/>
                            </span>
                            <span id="status-not-enrolled" style="display:none; color:#980000;">
                                <liferay-ui:message key="NOT_ENROLLED"/>
                                <i class="fa-solid fa-circle-info gray-icon ml-1"
                                   id="autoPayInfoIcon"
                                   data-toggle="popover"
                                   data-placement="right"
                                   data-content="Autopay can be enabled only by subscriber from self care"
                                   data-trigger="hover"
                                   tabindex="0"
                                   role="button"
                                   style="display: none;">
                                </i>
                            </span>
                        </div>
                    </div>
                </alepo-core:div>

				<c:if test="${cusPojo.subscriber.paymentType eq 1}">
					<alepo-core:div class="row nowrap customer-info-row d-none" id="block2_directDebitStatus" dependson="status">
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="DIRECT_DEBIT_STATUS"/></label>
						</div>
						<div class="col-4 pl-1">
							<%if(subscriberAccount.getStatus() == 0 || subscriberAccount.getStatus() == 2){ %>
								<span style="color:#980000;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%}else{ %>
								<span style="color:#31b404;font-weight:bold"><label for="allowedOutstanding"><%=subscriberAccountStatus%></label></span>
							<%} %>
						</div>
					</alepo-core:div>
				</c:if>

				<% if("true".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","Misc","enableAutoDataTopup"))) { %>
					<alepo-core:div class="row nowrap customer-info-row" id="block2_autoDataTopup" dependson="autoDataTopup">
					<div class="col-4">
						<label class="pull-text-right"><liferay-ui:message key="AUTO_DATA_POP_UP_LABEL"/></label>
					</div>
					<div class="col-4 pl-1">
						<label for="autoDataTopup"><%=autoTopUpValue%></label>
						<% if(autoTopUpValue == "Yes") { %>
							<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange mt-3" onclick="modalPopup('<liferay-ui:message key="AUTO_DATA_TOP_UP_DETAILS"/>', '${openPageUrl}&CMD=autoTopupDetails&mvcPath=/360customerview/accountsummary/accountsummary_includes/autoTopupDetails.jsp', 400, 300);">
								View Details
							</a>
						<%}%>
					</div>
				</alepo-core:div>
				<%}%>


				<c:if test="${not empty cusPojo.subscriber.suspendDate && cusPojo.subscriber.accountStatus eq 6 }">
					<alepo-core:div class="row nowrap customer-info-row" id="block2_suspendDate" dependson="suspendDate">
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="SUSPEND_DATE"/></label>
						</div>
						<div class="col-4 pl-1">
							<label for="suspendDate"><%=TimeZoneHelper.convertDateToTenantPreferredTimeZone(subscriberObj.getSuspendDate())%></label>
						</div>
					</alepo-core:div>

					<alepo-core:div class="row nowrap customer-info-row" id="block2_blockedDate" dependson="blockedDate">
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="BLOCKED_DATE"/></label>
						</div>
						<div class="col-4 pl-1">
							<label for="accountStatusDate"><%=TimeZoneHelper.convertDateToTenantPreferredTimeZone(subscriberObj.getAccountStatusDate())%></label>
						</div>
					</alepo-core:div>
				</c:if>

				<c:if test="${!cusPojo.subscriber.isPrepaid }">
					<alepo-core:div class="row nowrap customer-info-row" id="block2_gracePeriodDate" dependson="gracePeriodDate">
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="GRACE_PERIOD_DATE"/></label>
						</div>
						<div class="col-4 pl-1">
							<label for="gracePeriodDate">${billingInfo.paymentDueDate}</label>
						</div>
					</alepo-core:div>
				</c:if>

				<alepo-core:div class="row nowrap customer-info-row" id="block2_itemizedBill" dependson="itemizedBill">
					<div class="col-4">
						<label class="pull-text-right"><liferay-ui:message key="ITEMIZED_BILL"/></label>
					</div>
					<div class="col-4 pl-1">
							<label class="switch" style="top: 0 !important;">
	  							<input type="checkbox" name="itemizedBill" id="itemizedBill" onchange="changeItemizedBillType();">
								<div class="slider round"></div>
							</label>
					</div>
				</alepo-core:div>
				
				<alepo-core:div dependson="INVOICE_PREFERENCE" id="invoicePreference" >
		    		<div class="row nowrap customer-info-row" id="block2_invoicePreference" >
						<div class="col-4">
							<label class="pull-text-right"><liferay-ui:message key="INVOICE_PREFERENCE"/></label>
						</div>
						<div class="col-4 pl-1 invoicePreference">
							<label for="invoicePreference">${invoicePreference}</label>
							<alepo-core:span   dependson="invoicePreference">
							   <a href="javascript: void(0);" class="editInvoicePreference" onClick="modalPopup('<liferay-ui:message key="UPDATE_INVOICE_PREFERENCE" />', '${openPageUrl}&CMD=InvoicePreferenceEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/invoicePreferenceEdit.jsp', 400, 300);">
								<i id="block2_edit_invoicePreference" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
							</a>
						</alepo-core:span>
					</div>
				</alepo-core:div>
			</alepo-core:div>
			</div>
		</div>
	</alepo-core:div>

	<script type="text/javascript">
        function updateAutoPayTooltip() {
            var currentPaymentType = '<%=subscriberObj.getPaymentType()%>';
            var $infoIcon = $('#autoPayInfoIcon');

            // Convert to string for comparison safety
            var paymentTypeStr = String(currentPaymentType);

            if(paymentTypeStr === '0' || paymentTypeStr === '' || paymentTypeStr === 'null' || paymentTypeStr === null) {
                // Show tooltip when not enrolled
                $infoIcon.show();
            } else if(paymentTypeStr === '1') {
                // Hide tooltip when enrolled
                $infoIcon.hide();
            }
        }


        jQuery(document).ready(function() {
            // Set default payment type to disabled (0) if not already set
            var currentPaymentType = '<%=subscriberObj.getPaymentType()%>';
            var paymentTypeStr = String(currentPaymentType);

            if(paymentTypeStr === '0' || paymentTypeStr === '' || paymentTypeStr === 'null' || paymentTypeStr === null) {
                $("#paymentType").val(0);
                $("#paymentType").removeAttr('checked');
                $("#paymentType").prop('disabled', true); // Disable toggle when not enrolled
                $("#status-enrolled").hide();
                $("#status-not-enrolled").show();
            } else if(paymentTypeStr === '1') {
                $("#paymentType").val(1);
                $("#paymentType").attr('checked', 'checked');
                $("#paymentType").prop('disabled', false); // Enable toggle when enrolled (can be disabled)
                $("#status-enrolled").show();
                $("#status-not-enrolled").hide();
            }

            // Initialize tooltip visibility
            setTimeout(function() {
                updateAutoPayTooltip();
            }, 100);

            // Initialize Bootstrap popover
            $('[data-toggle="popover"]').popover({
                container: 'body',
                html: true
            });

            $('#paymentType').change(function() {
                if ($('#paymentType').is(':checked')) {
                    $("#paymentType").val(1);
                    $("#status-enrolled").show();
                    $("#status-not-enrolled").hide();
                } else {
                    $("#paymentType").val(0);
                    $("#status-enrolled").hide();
                    $("#status-not-enrolled").show();
                    // Once disabled, prevent re-enabling from CRM
                    $("#paymentType").prop('disabled', true);
                }

                // Update tooltip visibility after state change
                setTimeout(function() {
                    updateAutoPayTooltip();
                }, 50);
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
        });

       function changePaymentType() {
           // Only allow disabling, not enabling
           var currentPaymentType = '<%=subscriberObj.getPaymentType()%>';
           var paymentTypeStr = String(currentPaymentType);

           if ($('#paymentType').is(':checked')) {
               // This should not happen due to UI restrictions, but safety check
               if(paymentTypeStr === '0' || paymentTypeStr === '' || paymentTypeStr === 'null') {
                   // Prevent enabling from CRM
                   $("#paymentType").prop('checked', false);
                   $("#paymentType").val(0);
                   return false;
               }
               $("#paymentType").val(1);
           } else {
               // Show confirmation dialog when trying to disable auto-pay
               var confirmMessage = "Disable Auto-Pay?\n\n" +
                                  "Disabling auto-pay means subscriber will need to pay manually each billing cycle. " +
                                  "If a payment is missed, service may be interrupted or incur late fees.\n\n" +
                                  "Are you sure you want to proceed?";

               if (confirm(confirmMessage)) {
                   // User confirmed - proceed with disabling
                   $("#paymentType").val(0);
                   $("#paymentType").prop('disabled', true);
                   $("#status-enrolled").hide();
                   $("#status-not-enrolled").show();

                   // Update tooltip visibility after disabling
                   setTimeout(function() {
                       updateAutoPayTooltip();
                   }, 100);

                   // Process the change
                   processPaymentTypeChange();
               } else {
                   // User cancelled - revert the checkbox
                   $("#paymentType").prop('checked', true);
                   $("#paymentType").val(1);
               }
               return false; // Prevent default processing
           }

           // This will only execute for enabling (which shouldn't happen)
           processPaymentTypeChange();
       }

       // Add this new function to handle the actual payment type change processing:
       function processPaymentTypeChange() {
           var paymentType = $("input[name='paymentType']").val();
           var postData = {};
           var url = '<%=editSubscriberAccount%>' + '&paymentType='+ paymentType;

           $.ajax({
               url: url,
               type: 'POST',
               dataType: 'json',
               data: postData,
               beforeSend: function(){
                   $('.response').remove();
                   return true;
               },
               success: function(data) {
                   // Handle success
                   if(paymentType == '0') {
                       $("#status-enrolled").hide();
                       $("#status-not-enrolled").show();
                       // Update tooltip visibility after successful change
                       setTimeout(function() {
                           updateAutoPayTooltip();
                       }, 100);
                   } else if(paymentType == '1') {
                       $("#status-enrolled").show();
                       $("#status-not-enrolled").hide();
                       // Update tooltip visibility after successful change
                       setTimeout(function() {
                           updateAutoPayTooltip();
                       }, 100);
                   }
               },
               error: function(data) {
                   // Handle error - revert UI state
                   if(paymentType == '0') {
                       $("#paymentType").prop('checked', true);
                       $("#paymentType").val(1);
                       $("#paymentType").prop('disabled', false);
                       $("#status-enrolled").show();
                       $("#status-not-enrolled").hide();
                   }
                   // Revert tooltip visibility
                   setTimeout(function() {
                       updateAutoPayTooltip();
                   }, 100);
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
                url: url,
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

        function toggleBillingContent() {
            var hiddenContent = $('#hiddenContent');
            var toggler = $('#billingToggler');
            var togglerText = toggler.find('.toggler-text');
            var togglerIcon = toggler.find('i');
            
            if (hiddenContent.is(':visible')) {
                hiddenContent.slideUp(400);
                togglerText.html('<liferay-ui:message key="MORE_DETAILS" />');
                togglerIcon.removeClass('fa-chevron-up').addClass('fa-chevron-down');
            } else {
                hiddenContent.slideDown(400);
                togglerText.html('<liferay-ui:message key="LESS_DETAILS" />');
                togglerIcon.removeClass('fa-chevron-down').addClass('fa-chevron-up');
            }
        }

    </script>