<%@page import="com.alepo.se.crm.subscriber.web.AccountSummaryUrlHelper"%>
<%@page import="com.alepo.se.crm.pc.model.BillingPolicy"%>
<%@page import="com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.UserBankLog"%>
<%@page import="com.alepo.se.crm.billing.model.UserAccumulateDays"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.SubscriberDetail"%>
<%@page import="com.alepo.se.crm.subscriber.model.Subscriber"%>
<%@page import="com.liferay.portal.kernel.exception.SystemException"%>
<%@page import="com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.alepo.se.crm.subscriber.service.*"%>
<%@page import="com.liferay.portal.kernel.log.*"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
<%@page import="com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil"%>
<%@page import="com.alepo.se.workflow.handler.*"%>
<%@page import="java.text.*"%>
<%@page import="java.util.*"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.*"%>
<%@page import="com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil"%>
<%
	final Log logger = LogFactoryUtil.getLog("accountSummaryScriptlet.jsp");
	
	// Get child subscribers
	String[] childSubscribers = SubscriberLocalServiceUtil.getChildSubscribersForParentSubscriber(Integer.parseInt(recId));
	
	// Basic data setup
	String userIndex[] = { recId };
	Map<String, String[]> resultValuesMBR = new HashMap<String, String[]>();
	String userId = subscriber.getSubscriberId();
	long subscriberIndex = subscriber.getSubscriberIndex();
	long productIndex = subscriber.getProductIndex();
	long newproductIndex = subscriberDetail.getNewPlanIndex();
	
	// Create URL helper instance
	AccountSummaryUrlHelper urlHelper = new AccountSummaryUrlHelper(request, themeDisplay, recId, subscriber);
	Map<String, PortletURL> urls = urlHelper.generateAllUrls();
	
	// Special handling for delete popup URL - needs child count
	PortletURL openDeletePopup = urls.get("openDeletePopup");
	if (openDeletePopup != null) {
		openDeletePopup.setParameter("NOOFCHILDS", String.valueOf(childSubscribers.length));
	}
	
	// Get all the URLs from the helper
	PortletURL renderURL1 = urls.get("manualExpiration");
	PortletURL renderURL12 = urls.get("extendExpiryDate");
	PortletURL barUnBarAAA = urls.get("barUnBarAAA");
	PortletURL barUnBarICMS = urls.get("barUnBarICMS");
	PortletURL updateVolumeQuotaURL1 = urls.get("updateVolumeQuota");
	PortletURL renderURL2 = urls.get("blockUnBlock");
	PortletURL accessDetailsMoreURL = urls.get("accessDetailsMore");
	PortletURL accountInformationMoreURL = urls.get("accountInformationMore");
	
	// Additional URLs not in helper (custom ones)
	PortletURL accessDetailsMore = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	accessDetailsMore.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
	accessDetailsMore.setParameter("CMD", "accessDetailsMore"); 
	accessDetailsMore.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL accountInformationMore = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	accountInformationMore.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
	accountInformationMore.setParameter("CMD", "accountInformationMore"); 
	accountInformationMore.setWindowState(LiferayWindowState.POP_UP);
	
	// Manual expiration URL
	PortletURL manualExpirationURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	manualExpirationURL.setParameter("mvcPath", "/ase/manualexpiration_view");
	manualExpirationURL.setParameter("userId", userId);
	manualExpirationURL.setWindowState(LiferayWindowState.POP_UP);
	
	// Get subscriber state
	SubscriberState currentState = subscriber.getState();
	
	// Setup action URL
	String strutsActionPath = "";
	actionURL.setParameter("CMD", "edit");
	actionURL.setParameter("recId", recId);
	
	// Get more URLs from helper
	PortletURL editBankURL = urls.get("editBank");
	PortletURL editWalletURL = urls.get("editWallet");
	PortletURL editWalletStatementURL = urls.get("editWalletStatement");
	PortletURL creditTransferURL = urls.get("creditTransfer");
	PortletURL creditTransferHistoryURL = urls.get("creditTransferHistory");
	PortletURL redeemURL = urls.get("redeem");
	PortletURL redeemHistoryURL = urls.get("redeemHistory");
	PortletURL bankTableRenderURL = urls.get("bankTableRender");
	PortletURL bankStatementURL = urls.get("bankStatement");
	PortletURL ValidityStatementURL = urls.get("validityStatement");
	
	// Bank table render URL (custom)
	PortletURL bankTableRender = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	bankTableRender.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/subscriptionBanksTabular.jsp");
	bankTableRender.setParameter("CMD", "subscriptionBanksTabular"); 
	bankTableRender.setWindowState(LiferayWindowState.POP_UP);
	bankTableRender.setParameter("recId", recId);
	
	// Configuration and constants
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement");
	String section = "Server";
	String key = "File1";
	
	// Get configuration values
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = constantsMap.get("CurrencySymbol");
	
	Map<String, String> creditTransferConfigMap = ConfUtil.getInstance().getKeyValues("[CreditTransfer]", "admin.conf");
	
	// Billing policy and reward points
	boolean isRewardPolicyDefine = RewardPointPoliciesLocalServiceUtil.isRewardPointPolicyDefine(subscriber.getProductIndex());
	long maxPaymentDebt = 0;
	double userBonusPoints = 0;
	BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(Long.valueOf(subscriber.getBillingPolicyIndex()));
	maxPaymentDebt = billingPolicy.getMaxPaymentDebt();
	
	// Portal layout IDs for different modules
	long plidPost = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement");
	long plidValRewardStatement = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "rewardPointStatement_WAR_subscribermanagement");
	
	// Quick link configuration
	boolean quickLinkEnabled = true;
	boolean bankChartEnabled = true;
	Map<String, String> quickLinkMap = null;
	try {
		quickLinkMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "QuickLinks");
		if (!quickLinkMap.isEmpty()) {
			quickLinkEnabled = GetterUtil.get(quickLinkMap.get("enabled"), false);
			bankChartEnabled = GetterUtil.get(quickLinkMap.get("bankChartEnabled"), false);
			request.setAttribute("quickLinkMap", quickLinkMap);
		}
	} catch (SystemException e) {
		logger.debug("Failed to get configuration for quick links.");
	}
	
	// Alepo PCRF deployment check
	boolean isAlepoPCRFDeployed = true;
	Map<String, String> alepoDeployedSystems = null;
	try {
		alepoDeployedSystems = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AlepoDeployedSystems");
		if (!alepoDeployedSystems.isEmpty()) {
			isAlepoPCRFDeployed = GetterUtil.get(alepoDeployedSystems.get("PCRF"), false);
		}
	} catch (SystemException e) {
		logger.debug("Failed to get configuration for Alepo Deployed System.");
	}
	
	// Speed configurations
	String UpLoadSpeed = "";
	Map<String, String> UpLoadSpeedMap = null;
	try {
		UpLoadSpeedMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "UpLoadSpeed");
		if (!UpLoadSpeedMap.isEmpty()) {
			UpLoadSpeed = GetterUtil.get(UpLoadSpeedMap.get(subscriber.getCustomField1()), "");
			logger.info("UploadSpeed : " + UpLoadSpeed);
		}
	} catch (SystemException e) {
		logger.debug("Failed to get configuration for UpLoadSpeed.");
	}
	
	String DownLoadSpeed = "";
	Map<String, String> DownLoadSpeedMap = null;
	try {
		DownLoadSpeedMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DownLoadSpeed");
		if (!DownLoadSpeedMap.isEmpty()) {
			DownLoadSpeed = GetterUtil.get(DownLoadSpeedMap.get(subscriber.getCustomField1()), "");
			logger.info("DownLoadSpeed : " + DownLoadSpeed);
		}
	} catch (SystemException e) {
		logger.debug("Failed to get configuration for DownLoadSpeed.");
	}
	
	// Check if subscriber is MBR
	boolean isMBR = false;
	if (subscriber != null && subscriberDetail != null) {
		if (subscriberDetail.getIsMbr()) {
			List<Subscriber> subscriberList = subscriber.fetchChlidSubscribers();
			if (subscriberList != null && !subscriberList.isEmpty()) {
				isMBR = true;
			}
		}
	}
	
	// Calculate advance payment
	double advancePayment = billingPolicy.isIsPrepaid()
			? 0
			: PaymentAllocationLocalServiceUtil.getAdvancePayment(Long.parseLong(recId));
	
	// Set request attributes
	request.setAttribute("subscriberRewardPoints", SubscriberRewardPointLocalServiceUtil.getActiveRewardPoints(Long.parseLong(recId)));
	request.setAttribute("quickLinksEnabled", quickLinkEnabled);
	request.setAttribute("bankChartEnabled", bankChartEnabled);
	request.setAttribute(Subscriber.class.getName(), subscriber);
	request.setAttribute(SubscriberDetail.class.getName(), subscriberDetail);
	request.setAttribute("isMBR", isMBR);
	request.setAttribute("isAlepoPCRFDeployed", isAlepoPCRFDeployed);
	request.setAttribute("advancePayment", advancePayment);
	request.setAttribute("_currentState", currentState.name());
	
	// Get switch product config
	List<SwitchProductConfigEOP> recordList = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(Long.parseLong(recId), "SWITCHPRODUCT_EOP");
	
	// Get remaining URLs from helper
	PortletURL viewTransactionsURL = urls.get("viewTransactions");
	PortletURL revokeFinalizeUrl = urls.get("revokeFinalizeUrl");
	PortletURL blockUnblockURL = urls.get("blockUnBlock");
	PortletURL freezeUnFreezeURL = urls.get("freezeUnFreeze");
	PortletURL changePlanURL = urls.get("changePlan");
	PortletURL postPaymentURL = urls.get("postPayment");
	PortletURL generateProformaInvoiceUrl = urls.get("generateProformaInvoice");
	PortletURL viewInvoiceURL = urls.get("viewInvoice");
	PortletURL viewPaymentURL = urls.get("viewPayment");
	PortletURL balanceAdjustment = urls.get("balanceAdjustment");
	PortletURL bankAdjustURL = urls.get("bankAdjust");
	PortletURL changeEOP_URL = urls.get("changeEOP");
	PortletURL changePlanEOPInfo_URL = urls.get("changePlanEOPInfo");
	PortletURL revokechangePlanEOP_URL = urls.get("revokeChangePlanEOP");
	PortletURL refillByPhysicalVoucherURL = urls.get("refillByPhysicalVoucher");
	PortletURL vocuherRefillByOfferURL = urls.get("voucherRefillByOffer");
	PortletURL SOSCreditURL = urls.get("SOSCredit");
	PortletURL manageSharingURL = urls.get("manageSharing");
	PortletURL bankValidityAdjustURL = urls.get("bankValidityAdjust");
	PortletURL showExpiredBanks = urls.get("showExpiredBanks");
	PortletURL recurringGift = urls.get("recurringGift");
	PortletURL rewardPointRedeemURL = urls.get("rewardPointRedeem");
	PortletURL rewardPointStatementURL = urls.get("rewardPointStatement");
	PortletURL approveAccountURL = urls.get("approveAccount");
	PortletURL approvePaymentPendingURL = urls.get("approvePaymentPending");
	PortletURL revokeSuspendDunningURL = urls.get("revokeSuspendDunning");
	PortletURL resumeDunningURL = urls.get("resumeDunning");
	PortletURL removeDunningURL = urls.get("removeDunning");
	PortletURL terminateContractURL = urls.get("terminateContract");
	PortletURL purchaseContractURL = urls.get("purchaseContract");
	PortletURL applyOTCChargeView = urls.get("applyOTCChargeView");
	PortletURL listOTCCharges = urls.get("listOTCCharges");
	
	// View payments URL (custom - not in helper)
	String pNameViewPayments = "payments_WAR_ase";
	long plidViewPayments = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameViewPayments);
	PortletURL viewPayments = PortletURLFactoryUtil.create(request, pNameViewPayments, plidViewPayments, PortletRequest.RENDER_PHASE);
	viewPayments.setParameter("mvcPath", "/ase/payments_view");
	viewPayments.setParameter("userId", userId);
	viewPayments.setParameter("isFromCust360", "true");
	viewPayments.setParameter("CMD", "view");
	viewPayments.setWindowState(LiferayWindowState.POP_UP);
	
	// Update changePlanEOPInfo_URL with newproductIndex
	if (changePlanEOPInfo_URL != null) {
		changePlanEOPInfo_URL.setParameter("productIndex", String.valueOf(newproductIndex));
	}
	
	// Update terminateContractURL with contractIndex
	if (terminateContractURL != null) {
		terminateContractURL.setParameter("contractIndex", String.valueOf(subscriber.getContractIndex()));
	}
%>

<!-- Generic Url; CMD appended to it to achieve specific functionality -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="openPageUrl">
	<portlet:param name="recId" value="${param.recId}" />
	<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>

<script type="text/javascript">

	function openPopUp(type, _width=450, _height=300){
		var blockUnBlockSubscriberURL="<%=blockUnblockURL%>";
		 blockUnBlockSubscriberURL=blockUnBlockSubscriberURL.replace('replace',type);
		 modalPopup( type+" Customer Account",blockUnBlockSubscriberURL,400,270);
	}

	function freezeUnFreezePopUp(type, _width, _height)
	{
		var freezeUnFreezeSubscriberURL = "<%=freezeUnFreezeURL%>";
		freezeUnFreezeSubscriberURL = freezeUnFreezeSubscriberURL.replace('replace',type);
		modalPopup(type + "  Account", freezeUnFreezeSubscriberURL, _width, _height);
	}
	function approveAccountPopUp()
	{
		var approveAccountURL = "<%=approveAccountURL%>";
		modalPopup('<liferay-ui:message key="APPROVE_ACCOUNT" />', approveAccountURL, '500', '270');
	}
	function approvePaymentPendingPopUp()
	{
		var approvePaymentPendingURL = "<%=approvePaymentPendingURL%>";
		modalPopup('<liferay-ui:message key="APPROVE_PAYMENT_PENDING" />', approvePaymentPendingURL, '500', '300');
	}
	function revokeSuspendDunningPopup()
	{
		var revokeSuspendDunningURL = "<%=revokeSuspendDunningURL%>";
		modalPopup('<liferay-ui:message key="REVOKE_SUSPEND_DUNNING" />', revokeSuspendDunningURL,500,430);
	}
	function resumeDunningPopup()
	{
		var resumeDunningURL = "<%=resumeDunningURL%>";
		modalPopup('<liferay-ui:message key="RESUME_DUNNING" />', resumeDunningURL,500,320);
	}
	function removeDunningPopup()
	{
		var removeDunningURL = "<%=removeDunningURL%>";
		modalPopup('<liferay-ui:message key="REMOVE_DUNNING" />', removeDunningURL,500,320);
	}
	function redeemPopup()
	{
	  var rewardPointRedeemURL ="<%=rewardPointRedeemURL%>";
	  modalPopup('<liferay-ui:message key="REWARD_POINT_REDEEM" />',rewardPointRedeemURL,800,500);
	}
	
	function getURL(userId, userIndex){
		<%
			String pName = "customerview_WAR_subscribermanagement";
			PortletURL pURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			pURL.setWindowState(LiferayWindowState.NORMAL);
			pURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
			pURL.setParameter("CMD", "view");
			%>
			var encodedUserIndex = base64EncodeUTF8(userIndex);
			var encodedUserId = base64EncodeUTF8(userId);
			var url = '<%=pURL%>'+ '&userIndex=' +  encodedUserIndex + '&_' + '<%=pName%>' + '_recId=' + encodedUserIndex + '&userId=' + encodedUserId ;
			window.location=url;
	}
	function createAdjustLink(bankInstanceId)
	{
		var url='<%=editBankURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="POST_BANK_CR_DB" />', url);
		return url;
	}
	
	function createStatementLink()
	{
		var urledit='<%=bankStatementURL%>';		
		var localizedLang = '<liferay-ui:message key="VIEW_BANK_CR_DB" />';
		modalPopup(localizedLang, urledit.toString(),900,600);
		return false;
	}
	
	function createValidityStatementLink(bankName)
	{
		var urledit='<%=ValidityStatementURL%>';
		var localizedLang = '<liferay-ui:message key="ADJUST_VALIDITY" />';
		modalPopup(localizedLang, urledit.toString(),900,600);
		return false;
	}
	
	function createRedeemLink(bankInstanceId)
	{
		var url='<%=redeemURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="BONUSPOINTSREDMPTION" />', url);
		return url;
	}
	
	function createWalletAdjustLink(bankInstanceId) 
	{
		var url='<%=editWalletURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="POST_BALANCE_CR_DB" />', url);
		return url;
	}

	function createWalletStatementLink(bankInstanceId) 
	{
		var url='<%=editWalletStatementURL%>';
		url = url.replace("bankInstanceValue", bankInstanceId);
		modalPopup('<liferay-ui:message key="VIEW_BALANCE_CR_DB" />', url);
		return url;
	}

	function validateCreditTransferHistory()
	{
		modalPopup('<liferay-ui:message key="POPUP_CREDIT_TRANSFER_HISTORY"/>', '<%=creditTransferHistoryURL.toString()%>');
		return true;
	}
	
	function getIndex(columns, column, index)
	{
		var returnindex = index - (parseInt(columns) - parseInt(column));
		return returnindex;
	}
	
	function createValidityAdjustLink(bankInstanceId,bankName)
	{
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("POP_UP");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "useraccumulatedays_WAR_billing")%>');
		urledit.setPortletId('useraccumulatedays_WAR_billing');
		urledit.setParameter("CMD","form");
		urledit.setPortletMode("view");
		urledit.setParameter("mvcPath","/useraccumulatedays/useraccumulatedays_form.jsp");
		urledit.setParameter("ENTITY",'<%=UserAccumulateDays.class.getName()%>');
		urledit.setParameter("userId","${cusPojo.subscriber.subscriberId}");
		urledit.setParameter("bankInstanceIndex",bankInstanceId);
		urledit.setParameter("bankName",bankName);
		var localizedLang = '<liferay-ui:message key="ADJUST_VALIDITY" />';
		modalPopup(localizedLang, urledit.toString());
	}
	
	
	function openUpdateCancelPopup(titleKey,cmd,serviceOptionName,servieName,transactionIndex){
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("pop_up");
	    urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "customerview_WAR_subscribermanagement")%>');
		urledit.setPortletId('customerview_WAR_subscribermanagement');
		urledit.setPortletMode("view");
		urledit.setParameter("CMD",cmd);
		urledit.setParameter("mvcPath", "/managedaddonservices/managedaddonservices_form.jsp");
		urledit.setParameter("userId","${cusPojo.subscriber.subscriberId}");
		urledit.setParameter("isFromCust360","true");
		urledit.setParameter("OptionName",serviceOptionName);
		urledit.setParameter("Name",servieName);
		urledit.setParameter("serviceTransactionIndex",transactionIndex);
		urledit.setParameter("subscriberId","${cusPojo.subscriber.subscriberId}");
		urledit.setParameter("userIndex",${cusPojo.subscriber.subscriberIndex});
		var localizedLang = '<liferay-ui:message key="'+titleKey+'" />';
		modalPopup(localizedLang, urledit.toString());
		return false;
	}
	
	
	function confirmBlockDialog(ele, _width=450, _height=270){
		<%if(childSubscribers.length>0){ %>
			if(confirm('<liferay-ui:message key="BLOCK_CONFIRM_MSG" />')){
		<%}%>
		
			openPopUp(ele, _width, _height);
		<%if(childSubscribers.length>0){ %>
			}
		<%}%>
	}
	function confirmUnBlockDialog(ele, _width=450, _height=270){
		<%if(childSubscribers.length>0){ %>
		if(confirm('<liferay-ui:message key="UNBLOCK_CONFIRM_MSG" />')){
		<%}%>	
			openPopUp(ele, _width, _height);
		<%if(childSubscribers.length>0){ %>	
		}
		<%}%>
	}
	
	function confirmFreezeDialog(ele, _width=430, _height=390) {
	<%	if(childSubscribers.length > 0) { %>
			if(confirm('<liferay-ui:message key="FREEZE_CONFIRM_MSG" />')) {
	<%		}	%>
		
			freezeUnFreezePopUp(ele, _width, _height);
	<%		if(childSubscribers.length > 0) { %>
			}
	<%	}	%>
	}
	
	function confirmUnFreezeDialog(ele, _width=450, _height=390) {
	<%	if(childSubscribers.length > 0) { %>
			if(confirm('<liferay-ui:message key="UNFREEZE_CONFIRM_MSG" />')) {
	<%		} %>	
			freezeUnFreezePopUp(ele, _width, _height);
	<%		if(childSubscribers.length > 0) { %>
			}
	<%	}	%>
	}
</script>