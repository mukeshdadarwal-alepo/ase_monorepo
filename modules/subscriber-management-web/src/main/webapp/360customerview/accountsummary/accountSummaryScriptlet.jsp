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
	long productIndex = subscriber.getProductIndex();
	long newproductIndex = subscriberDetail.getNewPlanIndex();
	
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
    
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
	String section = "Server";
	String key = "File1";
	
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
    creditTransferURL.setParameter("userId", userId);
	
    PortletURL creditTransferHistoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    creditTransferHistoryURL.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
    creditTransferHistoryURL.setParameter("CMD", "creditTransferHistory");
    creditTransferHistoryURL.setWindowState(LiferayWindowState.POP_UP);
    creditTransferHistoryURL.setParameter("sourceUserId", userId);
    
    PortletURL redeemURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    redeemURL.setParameter("mvcPath","/ase/pointsredemption_action");
    redeemURL.setParameter("CMD","pointsredemption");
    redeemURL.setWindowState(LiferayWindowState.POP_UP);
    redeemURL.setParameter("userId",userId);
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
	long plidcreateStatementLink=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameBank);
	PortletURL bankStatementURL = PortletURLFactoryUtil.create(request, pNameBank, plidcreateStatementLink, PortletRequest.RENDER_PHASE);
	bankStatementURL.setWindowState(LiferayWindowState.POP_UP);
	bankStatementURL.setParameter("CMD","view");
	bankStatementURL.setParameter("mvcPath","/bankcrdbview/bankcrdbview_view.jsp");
	bankStatementURL.setParameter("ENTITY",UserBankLog.class.getName());
	bankStatementURL.setParameter("userId",userId);
	
	String pNameValidityBank="useraccumulatedays_WAR_billing";
	long plidcreateValidityStatementLink=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameValidityBank);
	PortletURL ValidityStatementURL=PortletURLFactoryUtil.create(request, pNameValidityBank, plidcreateValidityStatementLink, PortletRequest.RENDER_PHASE);
	ValidityStatementURL.setWindowState(LiferayWindowState.POP_UP);
	ValidityStatementURL.setParameter("CMD","view");
	ValidityStatementURL.setParameter("mvcPath","/useraccumulatedays/useraccumulatedays_view.jsp");
	ValidityStatementURL.setParameter("ENTITY",UserAccumulateDays.class.getName());
	ValidityStatementURL.setParameter("userId",userId);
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
	
	List<SwitchProductConfigEOP> recordList = SwitchProductConfigEOPLocalServiceUtil.getSwitchProductConfigEOPsByUserIndexAndOperationType(Long.parseLong(recId), "SWITCHPRODUCT_EOP");
	
	// View Transactions URL
	String pNameViewTrans = "viewFinancialStatements_WAR_billing"; 
    long plidValViewTrans=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameViewTrans);
	PortletURL viewTransactionsURL = PortletURLFactoryUtil.create(request, pNameViewTrans, plidValViewTrans, PortletRequest.RENDER_PHASE);
	viewTransactionsURL.setParameter("mvcPath", "/viewFinancialStatements/viewFinancialStatement_list.jsp");
	viewTransactionsURL.setParameter("userId", userId);
	viewTransactionsURL.setParameter("CMD", "view");
	viewTransactionsURL.setWindowState(LiferayWindowState.POP_UP);
	
	// Revoke Finalization URL
	PortletURL revokeFinalizeUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	revokeFinalizeUrl.setParameter("mvcPath", "/360customerview/accountsummary/revokeFinalisation.jsp");
	revokeFinalizeUrl.setParameter("recId", String.valueOf(subscriberIndex));
	revokeFinalizeUrl.setParameter("userId", userId);
	revokeFinalizeUrl.setWindowState(LiferayWindowState.POP_UP);

	// Block/Unblock URL
	PortletURL blockUnblockURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	blockUnblockURL.setParameter("mvcPath", "/360customerview/accountsummary/blockUnBlockUser.jsp");
	blockUnblockURL.setParameter("userIndex", recId);
	blockUnblockURL.setParameter("recId", userId);
	blockUnblockURL.setParameter("subscriberId", userId);
	blockUnblockURL.setParameter("CMD", "blockUnBlockUserForm");
	blockUnblockURL.setParameter("mode", "replace");
	blockUnblockURL.setWindowState(LiferayWindowState.POP_UP);

	// Freeze/UnFreeze URL
	PortletURL freezeUnFreezeURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	freezeUnFreezeURL.setParameter("mvcPath", "/360customerview/accountsummary/freezeUnFreezeUser.jsp");
	freezeUnFreezeURL.setParameter("userIndex", recId);
	freezeUnFreezeURL.setParameter("recId", userId);
	freezeUnFreezeURL.setParameter("subscriberId", userId);
	freezeUnFreezeURL.setParameter("CMD", "freezeUnFreezeURLForm");
	freezeUnFreezeURL.setParameter("mode", "replace");
	freezeUnFreezeURL.setWindowState(LiferayWindowState.POP_UP);

	// Change Plan URL
	String pNameChangePlan = "changeproductnow_WAR_subscribermanagement";
	long plidChangePlan = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameChangePlan);
	PortletURL changePlanURL = PortletURLFactoryUtil.create(request, pNameChangePlan, plidChangePlan, PortletRequest.RENDER_PHASE);
	changePlanURL.setParameter("mvcPath", "/changeproductnow/changeproductnow_form.jsp");
	changePlanURL.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
	changePlanURL.setParameter("productIndex", String.valueOf(productIndex));
	changePlanURL.setParameter("CMD", "changeproductnow");
	changePlanURL.setWindowState(LiferayWindowState.POP_UP);

	// Post Payment URL
	PortletURL postPaymentURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	postPaymentURL.setParameter("mvcPath", "/postpayment/postpayment_form.jsp");
	postPaymentURL.setParameter("recId", String.valueOf(subscriberIndex));
	postPaymentURL.setParameter("CMD", "form");
	postPaymentURL.setParameter("autoRenew", "1");
	postPaymentURL.setParameter("userId", userId);
	postPaymentURL.setParameter("userType", "1");
	postPaymentURL.setWindowState(LiferayWindowState.POP_UP);

	// Generate Proforma Invoice URL
	PortletURL generateProformaInvoiceUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	generateProformaInvoiceUrl.setParameter("mvcPath", "/360customerview/accountsummary/proformaInvoice.jsp");
	generateProformaInvoiceUrl.setParameter("recId", String.valueOf(subscriberIndex));
	generateProformaInvoiceUrl.setParameter("subscriberId", userId);
	generateProformaInvoiceUrl.setParameter("CMD", "proformainvoice");
	generateProformaInvoiceUrl.setWindowState(LiferayWindowState.POP_UP);

	// View Invoice URL
	String pNameViewInvoice = "viewinvoice_WAR_billing"; 
    long plidViewInvoice=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameViewInvoice);
	PortletURL viewInvoiceURL = PortletURLFactoryUtil.create(request, pNameViewInvoice, plidViewInvoice, PortletRequest.RENDER_PHASE);
	viewInvoiceURL.setParameter("mvcPath", "/viewinvoice/viewinvoice_list.jsp");
	viewInvoiceURL.setParameter("userIndex", String.valueOf(subscriberIndex));
	viewInvoiceURL.setParameter("from360", "true");
	viewInvoiceURL.setParameter("userType", "1");
	viewInvoiceURL.setParameter("userId", userId);
	viewInvoiceURL.setWindowState(LiferayWindowState.POP_UP);
	
	

	// View Payment URL
	String pNamePayment = "Payments_WAR_billing";
	long plidPayment = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNamePayment);
	PortletURL viewPaymentURL = PortletURLFactoryUtil.create(request, pNamePayment, plidPayment, PortletRequest.RENDER_PHASE);
	viewPaymentURL.setParameter("mvcPath", "/paymentlogs/paymentlogs_view.jsp");
	viewPaymentURL.setParameter("userId", userId);
	viewPaymentURL.setParameter("userIndex", String.valueOf(subscriberIndex));
	viewPaymentURL.setParameter("recId", String.valueOf(subscriberIndex));
	viewPaymentURL.setParameter("isFromCust360", "true");
	viewPaymentURL.setParameter("CMD", "view");
	viewPaymentURL.setWindowState(LiferayWindowState.POP_UP);

	// Balance Adjustment URL
	String pNameBalanceAdjust = "ManualBilling_WAR_billing"; 
    long plidValBalanceAdjust=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameBalanceAdjust);
	PortletURL balanceAdjustment = PortletURLFactoryUtil.create(request, pNameBalanceAdjust, plidValBalanceAdjust, PortletRequest.RENDER_PHASE);
	balanceAdjustment.setParameter("mvcPath", "/balanceadjustment/balanceadjustment_form.jsp");
	balanceAdjustment.setParameter("recId", String.valueOf(subscriberIndex));
	balanceAdjustment.setParameter("CMD", "form");
	balanceAdjustment.setParameter("userId", userId);
	balanceAdjustment.setWindowState(LiferayWindowState.POP_UP);

	// Bank Adjustment URL
	PortletURL bankAdjustURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	bankAdjustURL.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
	bankAdjustURL.setParameter("CMD", "form");
	bankAdjustURL.setParameter("isFromCust360", "true");
	bankAdjustURL.setParameter("userIndex", String.valueOf(subscriberIndex));
	bankAdjustURL.setWindowState(LiferayWindowState.POP_UP);

	// Change End of Period (EOP) URL
	
	String pNameChangePlanEOP = "changeproducteop_WAR_subscribermanagement";
	long plidChangePlanEOP = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameChangePlanEOP);
	PortletURL changeEOP_URL = PortletURLFactoryUtil.create(request, pNameChangePlanEOP, plidChangePlanEOP, PortletRequest.RENDER_PHASE);
	changeEOP_URL.setParameter("mvcPath", "/changeproductendofperiod/changeproductendofperiod_form.jsp");
	changeEOP_URL.setParameter("userIndex", String.valueOf(subscriberIndex));
	changeEOP_URL.setParameter("productIndex", String.valueOf(productIndex));
	changeEOP_URL.setParameter("CMD", "eopform");
	changeEOP_URL.setWindowState(LiferayWindowState.POP_UP);
	
	// Change End of Period Detail (EOP) URL
	PortletURL changePlanEOPInfo_URL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	changePlanEOPInfo_URL.setParameter("mvcPath", "/changeproductendofperiod/changeproductEOPdetails.jsp");
	changePlanEOPInfo_URL.setParameter("userIndex", String.valueOf(subscriberIndex));
	changePlanEOPInfo_URL.setParameter("userId", userId);
	changePlanEOPInfo_URL.setParameter("recId", recId);
	changePlanEOPInfo_URL.setParameter("productIndex", String.valueOf(newproductIndex));
	changePlanEOPInfo_URL.setParameter("CMD", "changeproducteopdetails");
	changePlanEOPInfo_URL.setWindowState(LiferayWindowState.POP_UP);


	// Revoke Change Plan EOP URL
	PortletURL revokechangePlanEOP_URL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	revokechangePlanEOP_URL.setParameter("mvcPath", "/changeproductendofperiod/revokeproductchangeeop_view.jsp");
	revokechangePlanEOP_URL.setParameter("userIndex", String.valueOf(subscriberIndex));
	revokechangePlanEOP_URL.setParameter("productIndex", "0");
	revokechangePlanEOP_URL.setParameter("CMD", "revokeplaneopform");
	revokechangePlanEOP_URL.setWindowState(LiferayWindowState.POP_UP);

	// Refill By Physical Voucher URL
	PortletURL refillByPhysicalVoucherURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	refillByPhysicalVoucherURL.setParameter("mvcPath", "/voucherRefill/physicalVoucherRefill.jsp");
	refillByPhysicalVoucherURL.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
	refillByPhysicalVoucherURL.setParameter("subscriberId", userId);
	refillByPhysicalVoucherURL.setParameter("CMD", "physicalVoucherRefill");
	refillByPhysicalVoucherURL.setWindowState(LiferayWindowState.POP_UP);

	// Voucher Refill By Offer URL
	PortletURL vocuherRefillByOfferURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	vocuherRefillByOfferURL.setParameter("mvcPath", "/voucherRefill/voucherRefillByOffer.jsp");
	vocuherRefillByOfferURL.setParameter("subscriberIndex", recId);
	vocuherRefillByOfferURL.setParameter("subscriberId", userId);
	vocuherRefillByOfferURL.setParameter("planIndex", String.valueOf(productIndex));
	vocuherRefillByOfferURL.setParameter("CMD", "voucherRefillByOffer");
	vocuherRefillByOfferURL.setWindowState(LiferayWindowState.POP_UP);

	// SOS Credit URL
	String pNameSOSCredit = "creditLineStatement_WAR_subscribermanagement";
	long plidSOSCredit = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameSOSCredit);
	PortletURL SOSCreditURL = PortletURLFactoryUtil.create(request, pNameSOSCredit, plidSOSCredit, PortletRequest.RENDER_PHASE);
	SOSCreditURL.setParameter("mvcPath", "/creditLinePurchase/creditLinePurchase_list.jsp");
	SOSCreditURL.setParameter("subscriberIndex", recId);
	SOSCreditURL.setParameter("subscriberId", userId);
	SOSCreditURL.setParameter("CMD", "view");
	SOSCreditURL.setWindowState(LiferayWindowState.POP_UP);

	// Manage Sharing URL
	String pNameManageSharing = "manageSharing_WAR_subscribermanagement";
	long plidManageSharing = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameManageSharing);
	PortletURL manageSharingURL = PortletURLFactoryUtil.create(request, pNameManageSharing, plidManageSharing, PortletRequest.RENDER_PHASE);
	manageSharingURL.setParameter("mvcPath", "/manageSharing/childSharedLimits_list.jsp");
	manageSharingURL.setParameter("subscriberIndex", recId);
	manageSharingURL.setParameter("subscriberId", userId);
	manageSharingURL.setParameter("CMD", "view");
	manageSharingURL.setWindowState(LiferayWindowState.POP_UP);

	// Bank Validity Adjust URL
	String pNameBankValidityAdjust = "useraccumulatedays_WAR_billing";
	long plidBankValidityAdjust = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameBankValidityAdjust);
	PortletURL bankValidityAdjustURL = PortletURLFactoryUtil.create(request, pNameBankValidityAdjust, plidBankValidityAdjust, PortletRequest.RENDER_PHASE);
	bankValidityAdjustURL.setParameter("mvcPath", "/useraccumulatedays/useraccumulatedays_form.jsp");
	bankValidityAdjustURL.setParameter("userId", userId);
	bankValidityAdjustURL.setParameter("ENTITY", UserAccumulateDays.class.getName());
	bankValidityAdjustURL.setParameter("isFromCust360", "true");
	bankValidityAdjustURL.setParameter("CMD", "form");
	bankValidityAdjustURL.setWindowState(LiferayWindowState.POP_UP);

	// View Payments URL
	String pNameViewPayments = "payments_WAR_ase";
	long plidViewPayments = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, pNameViewPayments);
	PortletURL viewPayments = PortletURLFactoryUtil.create(request, pNameViewPayments, plidViewPayments, PortletRequest.RENDER_PHASE);
	viewPayments.setParameter("mvcPath", "/ase/payments_view");
	viewPayments.setParameter("userId", userId);
	viewPayments.setParameter("isFromCust360", "true");
	viewPayments.setParameter("CMD", "view");
	viewPayments.setWindowState(LiferayWindowState.POP_UP);

	// Show Expired Banks URL
	PortletURL showExpiredBanks = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	showExpiredBanks.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/expiredBanksList.jsp");
	showExpiredBanks.setParameter("recId", String.valueOf(subscriberIndex));
	showExpiredBanks.setParameter("CMD", "ShowExpiredBanks");
	showExpiredBanks.setWindowState(LiferayWindowState.POP_UP);

	// Recurring Gift URL
	PortletURL recurringGift = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	recurringGift.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/recurringGiftList.jsp");
	recurringGift.setParameter("recId", String.valueOf(subscriberIndex));
	recurringGift.setParameter("CMD", "RecurringGift");
	recurringGift.setWindowState(LiferayWindowState.POP_UP);

	// Reward Point Redeem URL
	String pNameRewardRedeem = "rewardPointStatement_WAR_subscribermanagement"; 
    long plidRewardRedeem=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameRewardRedeem);
	PortletURL rewardPointRedeemURL = PortletURLFactoryUtil.create(request, pNameRewardRedeem, plidRewardRedeem, PortletRequest.RENDER_PHASE);
	rewardPointRedeemURL.setParameter("mvcPath", "/rewardStatement/pointsredemption_form.jsp");
	rewardPointRedeemURL.setParameter("CMD", "form");
	rewardPointRedeemURL.setParameter("userId", userId);
	rewardPointRedeemURL.setWindowState(LiferayWindowState.POP_UP);

	// Reward Point Statement URL
	PortletURL rewardPointStatementURL = PortletURLFactoryUtil.create(request, pNameRewardRedeem, plidRewardRedeem, PortletRequest.RENDER_PHASE);
	rewardPointStatementURL.setParameter("mvcPath", "/rewardStatement/rewardstatement_list.jsp");
	rewardPointStatementURL.setParameter("CMD", "view");
	rewardPointStatementURL.setParameter("userId", userId);
	rewardPointStatementURL.setWindowState(LiferayWindowState.POP_UP);

	// Approve Account URL
	PortletURL approveAccountURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	approveAccountURL.setParameter("mvcPath", "/360customerview/accountsummary/approveAccount.jsp");
	approveAccountURL.setParameter("userIndex", recId);
	approveAccountURL.setParameter("recId", userId);
	approveAccountURL.setParameter("CMD", "approveAccount");
	approveAccountURL.setWindowState(LiferayWindowState.POP_UP);

	// Approve Payment Pending URL
	PortletURL approvePaymentPendingURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	approvePaymentPendingURL.setParameter("mvcPath", "/360customerview/accountsummary/approvePaymentPending.jsp");
	approvePaymentPendingURL.setParameter("userIndex", recId);
	approvePaymentPendingURL.setParameter("recId", userId);
	approvePaymentPendingURL.setParameter("CMD", "approvePaymentPending");
	approvePaymentPendingURL.setWindowState(LiferayWindowState.POP_UP);

	// Revoke/Suspend Dunning URL
	PortletURL revokeSuspendDunningURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	revokeSuspendDunningURL.setParameter("mvcPath", "/360customerview/accountsummary/revokeSuspendDunning.jsp");
	revokeSuspendDunningURL.setParameter("userIndex", recId);
	revokeSuspendDunningURL.setParameter("recId", userId);
	revokeSuspendDunningURL.setParameter("CMD", "revokeSuspendDunning");
	revokeSuspendDunningURL.setWindowState(LiferayWindowState.POP_UP);

	// Resume Dunning URL
	PortletURL resumeDunningURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	resumeDunningURL.setParameter("mvcPath", "/360customerview/accountsummary/resumeDunning.jsp");
	resumeDunningURL.setParameter("userIndex", recId);
	resumeDunningURL.setParameter("recId", userId);
	resumeDunningURL.setParameter("CMD", "resumeDunning");
	resumeDunningURL.setWindowState(LiferayWindowState.POP_UP);

	// Remove Dunning URL
	PortletURL removeDunningURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	removeDunningURL.setParameter("mvcPath", "/360customerview/accountsummary/removeDunning.jsp");
	removeDunningURL.setParameter("userIndex", recId);
	removeDunningURL.setParameter("recId", userId);
	removeDunningURL.setParameter("CMD", "removeDunning");
	removeDunningURL.setWindowState(LiferayWindowState.POP_UP);

	// Terminate Contract URL
	PortletURL terminateContractURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	terminateContractURL.setParameter("mvcPath", "/contract/terminateContract_view.jsp");
	terminateContractURL.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
	terminateContractURL.setParameter("contractIndex", String.valueOf(subscriber.getContractIndex()));
	terminateContractURL.setParameter("CMD", "terminateContractView");
	terminateContractURL.setWindowState(LiferayWindowState.POP_UP);

	// Purchase Contract URL
	PortletURL purchaseContractURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	purchaseContractURL.setParameter("mvcPath", "/contract/purchaseContract_view.jsp");
	purchaseContractURL.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
	purchaseContractURL.setParameter("CMD", "purchaseContractView");
	purchaseContractURL.setWindowState(LiferayWindowState.POP_UP);
	
	// Apply OTC Charge View URL
	PortletURL applyOTCChargeView = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	applyOTCChargeView.setParameter("mvcPath", "/360customerview/accountsummary/applyOTCChargeView.jsp");
	applyOTCChargeView.setParameter("subscriberId", userId);
	applyOTCChargeView.setParameter("CMD", "applyOTCChargeView");
	applyOTCChargeView.setWindowState(LiferayWindowState.POP_UP);
	
	// List OTC Charges URL
	PortletURL listOTCCharges = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	listOTCCharges.setParameter("mvcPath", "/360customerview/accountsummary/listOTCCharges.jsp");
	listOTCCharges.setParameter("subscriberId", userId);
	listOTCCharges.setParameter("CMD", "listOTCCharges");
	listOTCCharges.setWindowState(LiferayWindowState.POP_UP);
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