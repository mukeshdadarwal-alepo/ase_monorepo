<%@page import="com.alepo.se.crm.pc.model.BillingPolicy"%>
<%@page import="com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.UserBankLog"%>
<%@page import="com.alepo.se.crm.billing.model.UserAccumulateDays"%>
<%@page import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.SubscriberDetail"%>
<%@page import="com.alepo.se.crm.subscriber.model.Subscriber"%>
<%@page import="com.liferay.portal.kernel.exception.SystemException"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.*"%>
<%@page import="com.alepo.se.crm.subscriber.service.*"%>
<%@page import="com.liferay.portal.kernel.log.*"%>
<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
<%@page import="com.alepo.se.workflow.handler.*"%>
<%@page import="java.text.*"%>
<%@page import="java.util.*"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.*"%>
<%@page import="com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil"%>
<%

	final Log logger = LogFactoryUtil.getLog("accountSummaryScriptlet.jsp");
	
	String[] childSubscribers = SubscriberLocalServiceUtil.getChildSubscribersForParentSubscriber(Integer.parseInt(recId));
	
	PortletURL openDeletePopup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openDeletePopup.setParameter("mvcPath", "/360customerview/accountsummary/deleteUsers.jsp");
	openDeletePopup.setParameter("CMD", "OpenDeletePopup"); 
	openDeletePopup.setParameter("recId", recId); 
	openDeletePopup.setParameter("from360", "true"); 
	
	//pending code for mbr
	openDeletePopup.setParameter("MBRUSER", "notmbr");
	openDeletePopup.setParameter("NOOFCHILDS", childSubscribers.length+"");
	openDeletePopup.setWindowState(LiferayWindowState.POP_UP);
	
	String userIndex[] = { recId };
	Map<String, String[]> resultValuesMBR = new HashMap<String, String[]>();
	String userId = subscriber.getSubscriberId();
	long subscriberIndex = subscriber.getSubscriberIndex();
	
	PortletURL renderURL1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL1.setParameter("mvcPath", "/ase/manualexpiration_view");
	renderURL1.setParameter("userId",userId);
	renderURL1.setWindowState(LiferayWindowState.POP_UP);
	
	SubscriberState currentState = subscriber.getState();
	
	//added ajax specific code
	String strutsActionPath = "";
	
	actionURL.setParameter("CMD", "edit");
	actionURL.setParameter("recId", recId);

	PortletURL renderURL12 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL12.setParameter("mvcPath", "/360customerview/accountsummary/extendexpirydate.jsp");
	renderURL12.setParameter("CMD", "expiryform"); 
	renderURL12.setWindowState(LiferayWindowState.POP_UP);
	renderURL12.setParameter("recId", recId);
	
	PortletURL barUnBarAAA = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	barUnBarAAA.setParameter("mvcPath", "/360customerview/accountsummary/barUnBarAAA.jsp");
	barUnBarAAA.setParameter("CMD", "barUnBarAAA"); 
	barUnBarAAA.setWindowState(LiferayWindowState.POP_UP);
	barUnBarAAA.setParameter("recId", recId);
	
	PortletURL barUnBarICMS = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	barUnBarICMS.setParameter("mvcPath", "/360customerview/accountsummary/barUnBarICMS.jsp");
	barUnBarICMS.setParameter("CMD", "barUnBarICMS"); 
	barUnBarICMS.setWindowState(LiferayWindowState.POP_UP);
	barUnBarICMS.setParameter("recId", recId);
	
	PortletURL updateVolumeQuotaURL1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	updateVolumeQuotaURL1.setParameter("mvcPath", "/360customerview/accountsummary/updateVolumeQuota.jsp");
	updateVolumeQuotaURL1.setParameter("CMD", "updateVolumeQuota"); 
	updateVolumeQuotaURL1.setWindowState(LiferayWindowState.POP_UP);
	updateVolumeQuotaURL1.setParameter("recId", recId);
	
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setParameter("mvcPath", "/360customerview/accountsummary/blockUnBlockUser.jsp");
	renderURL2.setParameter("CMD", "block"); 
	renderURL2.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL accessDetailsMoreURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	accessDetailsMoreURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
	accessDetailsMoreURL.setParameter("CMD", "accessDetailsMore"); 
	accessDetailsMoreURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL accountInformationMoreURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	accountInformationMoreURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
	accountInformationMoreURL.setParameter("CMD", "accountInformationMore"); 
	accountInformationMoreURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL addPaymentsURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
    addPaymentsURL.setParameter("mvcPath", "/postpayment/postpayment_form.jsp"); 
    addPaymentsURL.setParameter("CMD", "form"); 
    addPaymentsURL.setParameter("recId", "12");
    addPaymentsURL.setParameter("userId", "12");
    addPaymentsURL.setParameter("userType","1");
    addPaymentsURL.setWindowState(LiferayWindowState.POP_UP);
    
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
	String section = "Server";
	String key = "File1";
	
	/* For accountsummary */
    long plidViewInvoice=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewinvoice_WAR_billing");
    long plidFinancialTransactions=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewFinancialStatements_WAR_billing");
	long plidValBalanceAdjustment=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"ManualBilling_WAR_billing");
	long plidcreateStatementLink=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_billing");
	long plidcreateValidityStatementLink=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"useraccumulatedays_WAR_billing");
	
	//Scriptlet For Subscription section 
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    
	Map<String, String> creditTransferConfigMap = ConfUtil.getInstance().getKeyValues("[CreditTransfer]", "admin.conf");
	
    PortletURL editBankURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editBankURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
    editBankURL.setParameter("CMD", "form");
    editBankURL.setParameter("isFromCust360", "true");
    editBankURL.setParameter("userId", userId);
    editBankURL.setParameter("bankInstanceIndex", "bankInstanceValue");
    
    PortletURL editWalletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editWalletURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
    editWalletURL.setParameter("CMD", "form");
    editWalletURL.setParameter("isFromCust360", "true");
    editWalletURL.setParameter("userId", userId);
    editWalletURL.setParameter("bankInstanceIndex", "bankInstanceValue");
    
    PortletURL editWalletStatementURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editWalletStatementURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
    editWalletStatementURL.setParameter("CMD", "view");
    editWalletStatementURL.setParameter("isFromCust360", "true");
    editWalletStatementURL.setParameter("userId", userId);
    editWalletStatementURL.setParameter("userType", "1");
    
    boolean isRewardPolicyDefine=RewardPointPoliciesLocalServiceUtil.isRewardPointPolicyDefine(subscriber.getProductIndex());
    long maxPaymentDebt = 0;
    double userBonusPoints = 0;
    BillingPolicy billingPolicy =  BillingPolicyLocalServiceUtil.getBillingPolicy(Long.valueOf(subscriber.getBillingPolicyIndex()));
	maxPaymentDebt = billingPolicy.getMaxPaymentDebt();
    
	PortletURL creditTransferURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    creditTransferURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
    creditTransferURL.setParameter("CMD", "creditTransfer");
    creditTransferURL.setWindowState(LiferayWindowState.POP_UP);
    creditTransferURL.setParameter("userId", subscriber.getSubscriberId());
	
    PortletURL creditTransferHistoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    creditTransferHistoryURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
    creditTransferHistoryURL.setParameter("CMD", "creditTransferHistory");
    creditTransferHistoryURL.setWindowState(LiferayWindowState.POP_UP);
    creditTransferHistoryURL.setParameter("sourceUserId", subscriber.getSubscriberId());
    
    PortletURL redeemURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    redeemURL.setParameter("mvcPath","/ase/pointsredemption_action");
    redeemURL.setParameter("CMD","pointsredemption");
    redeemURL.setWindowState(LiferayWindowState.POP_UP);
    redeemURL.setParameter("userId",subscriber.getSubscriberId());
    redeemURL.setParameter("bankInstanceValue","bankInstanceValue");
	    
    PortletURL redeemHistoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    redeemHistoryURL.setParameter("mvcPath","/ase/pointsredemption_action");
    redeemHistoryURL.setParameter("CMD","pointsredemptionhistory");
    redeemHistoryURL.setWindowState(LiferayWindowState.POP_UP);
    redeemHistoryURL.setParameter("userIndex",String.valueOf(subscriber.getSubscriberIndex()));
	redeemHistoryURL.setParameter("isFromCust360", "true");
    
	PortletURL bankTableRenderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	bankTableRenderURL.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/subscriptionBanksTabular.jsp");
	bankTableRenderURL.setParameter("CMD", "subscriptionBanksTabular"); 
	bankTableRenderURL.setWindowState(LiferayWindowState.POP_UP);
	bankTableRenderURL.setParameter("recId", recId);
	
	String pNameBank="customerview_WAR_billing";
	PortletURL bankStatementURL = PortletURLFactoryUtil.create(request, pNameBank, plidcreateStatementLink, PortletRequest.RENDER_PHASE);
	bankStatementURL.setWindowState(LiferayWindowState.POP_UP);
	bankStatementURL.setParameter("CMD","view");
	bankStatementURL.setParameter("mvcPath","/bankcrdbview/bankcrdbview_view.jsp");
	bankStatementURL.setParameter("ENTITY",UserBankLog.class.getName());
	bankStatementURL.setParameter("userId",subscriber.getSubscriberId());
	
	String pNameValidityBank="useraccumulatedays_WAR_billing";
	PortletURL ValidityStatementURL=PortletURLFactoryUtil.create(request, pNameValidityBank, plidcreateValidityStatementLink, PortletRequest.RENDER_PHASE);
	ValidityStatementURL.setWindowState(LiferayWindowState.POP_UP);
	ValidityStatementURL.setParameter("CMD","view");
	ValidityStatementURL.setParameter("mvcPath","/useraccumulatedays/useraccumulatedays_view.jsp");
	ValidityStatementURL.setParameter("ENTITY",UserAccumulateDays.class.getName());
	ValidityStatementURL.setParameter("userId",subscriber.getSubscriberId());
	ValidityStatementURL.setParameter("bankName","");				
					
					
	long plidPost=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
	long plidValRewardStatement=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"rewardPointStatement_WAR_subscribermanagement");
	boolean quickLinkEnabled=true;
	boolean bankChartEnabled=true;
	Map<String, String> quickLinkMap =null;
	try
	{
	    quickLinkMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "QuickLinks");
	    if(!quickLinkMap.isEmpty())
	    {
	    	quickLinkEnabled=GetterUtil.get(quickLinkMap.get("enabled"), false);
	    	bankChartEnabled=GetterUtil.get(quickLinkMap.get("bankChartEnabled"), false);
	    	request.setAttribute("quickLinkMap", quickLinkMap);
	    }
	}
	catch (SystemException e)
	{
	    logger.debug("Failed to get configuration for quick links.");
	}
	boolean isAlepoPCRFDeployed = true;
	
	Map<String, String> alepoDeployedSyatems = null;
	try
	{
	    alepoDeployedSyatems = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "AlepoDeployedSystems");
	    if(!alepoDeployedSyatems.isEmpty())
	    {
	        isAlepoPCRFDeployed = GetterUtil.get(alepoDeployedSyatems.get("PCRF"), false);
	    }
	}
	catch (SystemException e)
	{
	    logger.debug("Failed to get configuration for Alepo Deployed System.");
	}
	String UpLoadSpeed = "";
	Map<String, String> UpLoadSpeedMap = null;
	try
	{
	    UpLoadSpeedMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "UpLoadSpeed");
	    if(!UpLoadSpeedMap.isEmpty())
	    {
	        UpLoadSpeed = GetterUtil.get(UpLoadSpeedMap.get(subscriber.getCustomField1()), "");
	        logger.info("UploadSpeed : "+UpLoadSpeed);
	    }
	}
	catch (SystemException e)
	{
	    logger.debug("Failed to get configuration for UpLoadSpeed.");
	}
	String DownLoadSpeed = "";
	Map<String, String> DownLoadSpeedMap = null;
	try
	{
	    DownLoadSpeedMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DownLoadSpeed");
	    if(!DownLoadSpeedMap.isEmpty())
	    {
	        DownLoadSpeed = GetterUtil.get(DownLoadSpeedMap.get(subscriber.getCustomField1()), "");
	        logger.info("DownLoadSpeed : "+DownLoadSpeed);
	    }
	}
	catch (SystemException e)
	{
	    logger.debug("Failed to get configuration for DownLoadSpeed.");
	}                        
	boolean isMBR = false;
	if(subscriber != null && subscriberDetail != null)
	{
	    if(subscriberDetail.getIsMbr())
	    {
	        List<Subscriber> subscriberList = subscriber.fetchChlidSubscribers();
	        if(subscriberList != null && !subscriberList.isEmpty())
	        {
	            isMBR = true;
	        }
	    }
	}
	double advancePayment = billingPolicy.isIsPrepaid()
			? 0
			: PaymentAllocationLocalServiceUtil.getAdvancePayment(Long.parseLong(recId));
	request.setAttribute("subscriberRewardPoints", SubscriberRewardPointLocalServiceUtil.getActiveRewardPoints(Long.parseLong(recId))) ;
	request.setAttribute("quickLinksEnabled", quickLinkEnabled);
	request.setAttribute("bankChartEnabled", bankChartEnabled);
	request.setAttribute(Subscriber.class.getName(), subscriber);
	request.setAttribute(SubscriberDetail.class.getName(), subscriberDetail);
	request.setAttribute("isMBR", isMBR);
	request.setAttribute("isAlepoPCRFDeployed", isAlepoPCRFDeployed);
	request.setAttribute("advancePayment", advancePayment);
%>
	
	
<liferay-portlet:renderURL var="viewTransactionsURL" windowState="pop_up" plid='<%=plidFinancialTransactions%>' portletName="viewFinancialStatements_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/viewFinancialStatements/viewFinancialStatement_list.jsp" />
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL windowState="pop_up" varImpl="revokeFinalizeUrl">
	<portlet:param name="struts_action" value="/360customerview/accountsummary/revokeFinalisation.jsp" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
	<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>
		
<!-- Url for block/unblock subscriber -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="blockUnblockURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/blockUnBlockUser.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="blockUnBlockUserForm" />
	<portlet:param name="mode" value="replace" />
</liferay-portlet:renderURL>

<!-- Url for Freeze/UnFreeze subscriber -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="freezeUnFreezeURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/freezeUnFreezeUser.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="freezeUnFreezeURLForm" />
	<portlet:param name="mode" value="replace" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL  windowState="pop_up" 
plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, "changeproductnow_WAR_subscribermanagement")%>' 
portletName="changeproductnow_WAR_subscribermanagement" varImpl="changePlanURL">
	<liferay-portlet:param name="mvcPath" value="/changeproductnow/changeproductnow_form.jsp" />
	<liferay-portlet:param name="subscriberIndex" value="${cusPojo.subscriber.subscriberIndex}"/> 
	<liferay-portlet:param name="productIndex" value="${cusPojo.subscriber.productIndex }"/>
	<liferay-portlet:param name="CMD" value="changeproductnow"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL  windowState="pop_up" varImpl="postPaymentURL">
	<liferay-portlet:param name="mvcPath" value="/postpayment/postpayment_form.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="CMD" value="form"/>
	<liferay-portlet:param name="autoRenew" value="1"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
	<liferay-portlet:param name="userType" value="1"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL windowState="pop_up" varImpl="generateProformaInvoiceUrl">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/proformaInvoice.jsp" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="proformainvoice" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL  windowState="pop_up" varImpl="viewInvoiceURL" plid="<%=plidViewInvoice%>" portletName="viewinvoice_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/viewinvoice/viewinvoice_list.jsp" />
	<liferay-portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="from360" value="true"/>
	<liferay-portlet:param name="userType" value="1"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL varImpl="viewPaymentURL" windowState="pop_up" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"Payments_WAR_billing")%>'  
	portletName="Payments_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/paymentlogs/paymentlogs_view.jsp" />
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
	<liferay-portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL  varImpl="balanceAdjustment" windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidValBalanceAdjustment%>" 
	portletName="ManualBilling_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/balanceadjustment/balanceadjustment_form.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex }"/>
	<liferay-portlet:param name="CMD" value="form"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId }"/>								
</liferay-portlet:renderURL >
	
<liferay-portlet:renderURL windowState="pop_up" varImpl="bankAdjustURL">
	<portlet:param name="mvcPath" value="/bankcrdb/bankcrdb_form.jsp" />
	<portlet:param name="CMD" value="form" />
	<portlet:param name="isFromCust360" value="true" />
	<portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL  windowState="pop_up" varImpl="changeEOP_URL">
 	<liferay-portlet:param name="mvcPath" value="/changeproductendofperiod/changeproductendofperiod_form.jsp" />
	<liferay-portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="productIndex" value="${cusPojo.subscriber.productIndex}"/>
	<liferay-portlet:param name="CMD" value="eopform"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL  windowState="pop_up" varImpl="revokechangePlanEOP_URL">
 	<liferay-portlet:param name="mvcPath" value="/changeproductendofperiod/revokeproductchangeeop_view.jsp" />
	<liferay-portlet:param name="userIndex" value="${cusPojo.subscriber.subscriberIndex}"/>
	<liferay-portlet:param name="productIndex" value="0"/>
	<liferay-portlet:param name="CMD" value="revokeplaneopform"/>
</liferay-portlet:renderURL >
<!--  Url for refill by physical voucher -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="refillByPhysicalVoucherURL">
	<portlet:param name="mvcPath" value="/voucherRefill/physicalVoucherRefill.jsp" />
	<portlet:param name="subscriberIndex" value="${cusPojo.subscriber.subscriberIndex}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="physicalVoucherRefill" />
</liferay-portlet:renderURL>

<!-- Url for voucher refill by offer -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="vocuherRefillByOfferURL">
		<portlet:param name="mvcPath" value="/voucherRefill/voucherRefillByOffer.jsp" />
		<portlet:param name="subscriberIndex" value="${param.recId}" />
		<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
		<portlet:param name="planIndex" value="${cusPojo.subscriber.productIndex}" />
		<portlet:param name="CMD" value="voucherRefillByOffer" />
</liferay-portlet:renderURL>

<!-- Url for voucher refill by offer -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="refillByDynamicBalanceURL">
		<portlet:param name="mvcPath" value="/ase/openPageOn360Action" />
		<portlet:param name="subscriberIndex" value="${param.recId}" />
		<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
		<portlet:param name="planIndex" value="${cusPojo.subscriber.productIndex}" />
		<portlet:param name="CMD" value="refillByDynamicBalance" />
</liferay-portlet:renderURL>

<!-- Url for SOS credit -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="SOSCreditURL"
  plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"creditLineStatement_WAR_subscribermanagement")%>' portletName="creditLineStatement_WAR_subscribermanagement">
	<portlet:param name="mvcPath" value="/creditLinePurchase/creditLinePurchase_list.jsp" />
	<portlet:param name="subscriberIndex" value="${param.recId}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="view" />
</liferay-portlet:renderURL>

<!-- Url for Manage Sharing -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="manageSharingURL"
  plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "manageSharing_WAR_subscribermanagement")%>' portletName="manageSharing_WAR_subscribermanagement">
	<portlet:param name="mvcPath" value="/manageSharing/childSharedLimits_list.jsp" />
	<portlet:param name="subscriberIndex" value="${param.recId}" />
	<portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="view" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL var="bankValidityAdjustURL" windowState="pop_up" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"useraccumulatedays_WAR_billing")%>'  
	portletName="useraccumulatedays_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/useraccumulatedays/useraccumulatedays_form.jsp" />
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
	<liferay-portlet:param name="ENTITY" value="<%=UserAccumulateDays.class.getName()%>"/>
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="CMD" value="form"/>
</liferay-portlet:renderURL >	

<liferay-portlet:renderURL var="viewPayments" windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"payments_WAR_ase")%>'  
	portletName="payments_WAR_ase">
	<liferay-portlet:param name="mvcPath" value="/ase/payments_view" />
	<liferay-portlet:param name="userId" value="<%=userId%>"/>
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >
	
<liferay-portlet:renderURL var="showxpiredBanks" windowState="POP_UP" >
	<liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/accountsummary_includes/expiredBanksList.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex }"/>	
	<liferay-portlet:param name="CMD" value="ShowExpiredBanks"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL var="recurringGift" windowState="POP_UP" >
	<liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/accountsummary_includes/recurringGiftList.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex }"/>	
	<liferay-portlet:param name="CMD" value="RecurringGift"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL var="showExpiredServicesURL" windowState="POP_UP" >
	<liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/accountsummary_includes/expiredServicesList.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex }"/>
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="CMD" value="ShowExpiredServices"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL var="showCanceledServicesURL" windowState="POP_UP" >
	<liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/accountsummary_includes/cancelServiceListPopup.jsp" />
	<liferay-portlet:param name="recId" value="${cusPojo.subscriber.subscriberIndex }"/>
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="CMD" value="ShowCancleServices"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL var="viewTotalTransaction" windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"viewtransactions_WAR_ase")%>' 
	portletName="viewtransactions_WAR_ase">
	<liferay-portlet:param name="mvcPath" value="/viewtransactions/viewtransactions_list.jsp" />
	<liferay-portlet:param name="userId" value="<%=userId%>"/>
	<liferay-portlet:param name="CMD" value="view"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL  var="changePlanNowURL" windowState="pop_up" >
	<liferay-portlet:param name="mvcPath" value="/changeproductnow/changeproductnow_form.jsp" />
	<liferay-portlet:param name="subscriberIndex" value="${cusPojo.subscriber.subscriberIndex }"/> 
	<liferay-portlet:param name="productIndex" value="${cusPojo.subscriber.productIndex }"/>
	<liferay-portlet:param name="CMD" value="changeproductnow"/>
</liferay-portlet:renderURL >


<liferay-portlet:renderURL var="editBankStatementURL" windowState="POP_UP" >
	<liferay-portlet:param name="mvcPath" value="/bankcrdbview/bankcrdbview_list.jsp" />
	<liferay-portlet:param name="isFromCust360" value="true"/>
	<liferay-portlet:param name="userType" value="1"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}"/>
	<liferay-portlet:param name="CMD" value="list"/>
</liferay-portlet:renderURL >

<!-- Generic Url; CMD appended to it to achieve specific functionality -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="openPageUrl">
	<portlet:param name="recId" value="${param.recId}" />
	<portlet:param name="userId" value="${cusPojo.subscriber.subscriberId}" />
</liferay-portlet:renderURL>

<!-- Url for Tablue -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="tableauURL"
  plid='<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"tableauportlet_WAR_administrator")%>' 	portletName="tableauportlet_WAR_administrator">
	<portlet:param name="mvcPath" value="/ase/tableauportlet_action" />
	<portlet:param name="CMD" value="view" />
	<portlet:param name="tablueMetaDesc" value="360pageURLTableau" />
</liferay-portlet:renderURL>


<liferay-portlet:renderURL  varImpl="rewardPointRedeemURL" windowState="pop_up" plid="<%=plidValRewardStatement%>" 
	portletName="rewardPointStatement_WAR_subscribermanagement">
	<liferay-portlet:param name="mvcPath" value="/rewardStatement/pointsredemption_form.jsp" />
	<liferay-portlet:param name="CMD" value="form"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId }"/>
</liferay-portlet:renderURL >

<liferay-portlet:renderURL  varImpl="rewardPointStatementURL" windowState="pop_up" plid="<%=plidValRewardStatement%>" 
	portletName="rewardPointStatement_WAR_subscribermanagement">
	<liferay-portlet:param name="mvcPath" value="/rewardStatement/rewardstatement_list.jsp" />
	<liferay-portlet:param name="CMD" value="view"/>
	<liferay-portlet:param name="userId" value="${cusPojo.subscriber.subscriberId }"/>								
</liferay-portlet:renderURL >

<!-- Url for approve account -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="approveAccountURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/approveAccount.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="approveAccount" />
</liferay-portlet:renderURL>

<!-- Url for approve account -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="approvePaymentPendingURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/approvePaymentPending.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="approvePaymentPending" />
</liferay-portlet:renderURL>

<!-- Url for revoke/suspend dunning actions -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="revokeSuspendDunningURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/revokeSuspendDunning.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="revokeSuspendDunning" />
	
	
</liferay-portlet:renderURL>

<!-- Url for resume dunning actions -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="resumeDunningURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/resumeDunning.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="resumeDunning" />
</liferay-portlet:renderURL>

<!-- Url for remove customer from dunning -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="removeDunningURL">
	<portlet:param name="mvcPath" value="/360customerview/accountsummary/removeDunning.jsp" />
	<portlet:param name="userIndex" value="${param.recId}" />
	<portlet:param name="recId" value="${cusPojo.subscriber.subscriberId}" />
	<portlet:param name="CMD" value="removeDunning" />
</liferay-portlet:renderURL>

<!-- Urls for Contract Purchase, Update, Terminate -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="terminateContractURL">
  <liferay-portlet:param name="mvcPath" value="/contract/terminateContract_view.jsp" />
  <liferay-portlet:param name="subscriberIndex" value="${cusPojo.subscriber.subscriberIndex}"/> 
  <liferay-portlet:param name="contractIndex" value="${cusPojo.subscriber.contractIndex}"/>
  <liferay-portlet:param name="CMD" value="terminateContractView"/>
</liferay-portlet:renderURL>

<liferay-portlet:renderURL windowState="pop_up" varImpl="purchaseContractURL">
  <liferay-portlet:param name="mvcPath" value="/contract/purchaseContract_view.jsp" />
  <liferay-portlet:param name="subscriberIndex" value="${cusPojo.subscriber.subscriberIndex}"/> 
  <liferay-portlet:param name="CMD" value="purchaseContractView"/>
</liferay-portlet:renderURL>

<!-- Urls for Apply OTC -->
<liferay-portlet:renderURL windowState="pop_up" varImpl="applyOTCChargeView">
  <liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/applyOTCChargeView.jsp" />
  <liferay-portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}"/> 
  <liferay-portlet:param name="CMD" value="applyOTCChargeView"/>
</liferay-portlet:renderURL>

<liferay-portlet:renderURL windowState="pop_up" varImpl="listOTCCharges">
  <liferay-portlet:param name="mvcPath" value="/360customerview/accountsummary/listOTCCharges.jsp" />
  <liferay-portlet:param name="subscriberId" value="${cusPojo.subscriber.subscriberId}"/> 
  <liferay-portlet:param name="CMD" value="listOTCCharges"/>
</liferay-portlet:renderURL>


<script type="text/javascript">

	function openPopUp(type, _width=450, _height=300){
		var blockUnBlockSubscriberURL="${blockUnblockURL}";
		 blockUnBlockSubscriberURL=blockUnBlockSubscriberURL.replace('replace',type);
		 modalPopup( type+" Customer Account",blockUnBlockSubscriberURL,500,350);
	}

	function freezeUnFreezePopUp(type, _width, _height)
	{
		var freezeUnFreezeSubscriberURL = "${freezeUnFreezeURL}";
		freezeUnFreezeSubscriberURL = freezeUnFreezeSubscriberURL.replace('replace',type);
		modalPopup(type + "  Account", freezeUnFreezeSubscriberURL, _width, _height);
	}
	function approveAccountPopUp()
	{
		var approveAccountURL = "${approveAccountURL}";
		modalPopup('<liferay-ui:message key="APPROVE_ACCOUNT" />', approveAccountURL, '500', '300');
	}
	function approvePaymentPendingPopUp()
	{
		var approvePaymentPendingURL = "${approvePaymentPendingURL}";
		modalPopup('<liferay-ui:message key="APPROVE_PAYMENT_PENDING" />', approvePaymentPendingURL, '500', '300');
	}
	function revokeSuspendDunningPopup()
	{
		var revokeSuspendDunningURL = "${revokeSuspendDunningURL}";
		modalPopup('<liferay-ui:message key="REVOKE_SUSPEND_DUNNING" />', revokeSuspendDunningURL,500,450);
	}
	function resumeDunningPopup()
	{
		var resumeDunningURL = "${resumeDunningURL}";
		modalPopup('<liferay-ui:message key="RESUME_DUNNING" />', resumeDunningURL,500,320);
	}
	function removeDunningPopup()
	{
		var removeDunningURL = "${removeDunningURL}";
		modalPopup('<liferay-ui:message key="REMOVE_DUNNING" />', removeDunningURL,500,320);
	}
	
	function getURL(userId, userIndex){
		<%
			String pName = "customerview_WAR_subscribermanagement";
			PortletURL pURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			pURL.setWindowState(LiferayWindowState.NORMAL);
			pURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
			pURL.setParameter("CMD", "view");
			%>
			var url = '<%=pURL%>'+ '&userIndex=' +  userIndex + '&_' + '<%=pName%>' + '_recId=' + userIndex + '&userId=' + userId ;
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
	
	
	function confirmBlockDialog(ele, _width=450, _height=330){
		<%if(childSubscribers.length>0){ %>
			if(confirm('<liferay-ui:message key="BLOCK_CONFIRM_MSG" />')){
		<%}%>
		
			openPopUp(ele, _width, _height);
		<%if(childSubscribers.length>0){ %>
			}
		<%}%>
	}
	function confirmUnBlockDialog(ele, _width=450, _height=330){
		<%if(childSubscribers.length>0){ %>
		if(confirm('<liferay-ui:message key="UNBLOCK_CONFIRM_MSG" />')){
		<%}%>	
			openPopUp(ele, _width, _height);
		<%if(childSubscribers.length>0){ %>	
		}
		<%}%>
	}
	
	function confirmFreezeDialog(ele, _width=450, _height=550) {
	<%	if(childSubscribers.length > 0) { %>
			if(confirm('<liferay-ui:message key="FREEZE_CONFIRM_MSG" />')) {
	<%		}	%>
		
			freezeUnFreezePopUp(ele, _width, _height);
	<%		if(childSubscribers.length > 0) { %>
			}
	<%	}	%>
	}
	
	function confirmUnFreezeDialog(ele, _width=450, _height=320) {
	<%	if(childSubscribers.length > 0) { %>
			if(confirm('<liferay-ui:message key="UNFREEZE_CONFIRM_MSG" />')) {
	<%		} %>	
			freezeUnFreezePopUp(ele, _width, _height);
	<%		if(childSubscribers.length > 0) { %>
			}
	<%	}	%>
	}
</script>