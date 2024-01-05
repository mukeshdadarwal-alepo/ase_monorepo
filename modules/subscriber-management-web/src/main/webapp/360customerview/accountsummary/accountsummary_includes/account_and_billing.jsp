<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<%@page import="org.apache.velocity.runtime.directive.Parse"%>
<jsp:directive.page import="javax.portlet.WindowState"/>

<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>

<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberAccount" />
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberAccountLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.NoSuchSubscriberException" />
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>

<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.constants.SubscriberState"%>
<%@page import="com.alepo.product.ase.model.FreezeRequests"%>
<%@page import="com.alepo.product.ase.model.FreezeAccountPolicy"%>
<%@page import="com.alepo.product.ase.service.FreezeRequestsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.FreezeAccountPolicyLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>


<link rel="stylesheet" type="text/css" href="/wintersky-theme/css/ase/onclick_div.css">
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
	
	String CurrencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencyName");
	String preferredCurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PreferredCurrency", subscriberDetail.getPreferredCurrency());
	double exhangeRate=1f;
	if(!subscriberDetail.getPreferredCurrency().equalsIgnoreCase(CurrencyName)){
		exhangeRate=CurrencyExchangeRatesLocalServiceUtil.getCurrencyExchangeRate(CurrencyName,subscriberDetail.getPreferredCurrency()).getExchangeRate();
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
    request.setAttribute("subscriberMainWalletBalance", subscriberMainWalletBalance);
    request.setAttribute("mainWalletBalanceBasedOnPreferredCurrency", subscriberMainWalletBalance*exhangeRate);
    request.setAttribute("outstandingBalanceBasedOnPreferredCurrency", subscriberObj.getUserPaymentBalance()*exhangeRate);
    request.setAttribute("unallocatedBalanceBasedOnPreferredCurrency", advancePayment*exhangeRate);
    request.setAttribute("maxdebitBalanceBasedOnPreferredCurrency", subscriberObj.getMaxDebt()*exhangeRate);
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
    PortletURL editSubscriberAccount = renderResponse.createActionURL();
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
    editSubscriberAccount.setParameter("struts_action", "/ase/customerview_action");
    editSubscriberAccount.setParameter("SubscriberIndex", String.valueOf(subscriberObj.getSubscriberIndex()));
    editSubscriberAccount.setParameter("ENTITY", SubscriberAccount.class.getName());
    PortletURL editItemizedBill = renderResponse.createActionURL();
    editItemizedBill.setParameter("CMD", "UpdateAccountInformation");
    editItemizedBill.setParameter("struts_action", "/ase/customerview_action");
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
    
    PortletURL viewTransferredInvoicesURL = new PortletURLImpl(request, "transferredinvoices_WAR_billing5231", LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"transferredinvoices_WAR_billing5231"), PortletRequest.RENDER_PHASE);
    viewTransferredInvoicesURL.setWindowState(LiferayWindowState.POP_UP);
    viewTransferredInvoicesURL.setParameter("struts_action", "/ase/transferredinvoices_action");
    viewTransferredInvoicesURL.setParameter("userId",subscriberObj.getSubscriberId());
    viewTransferredInvoicesURL.setParameter("from360", "true");
    viewTransferredInvoicesURL.setParameter("CMD", "view");
    viewTransferredInvoicesURL.setParameter("userIndex", recId);

	Map<String,String> currenciesMap = ConfUtil.getInstance().getKeyValues("[PreferredCurrency]", "admin.conf");
    
%>
<script type="text/javascript">
	jQuery(document).ready(function()
	{
		<%if (!isParentChildType) {%>
         	$('#tab-15').hide();
		<%}%>	

		$("#gotoViewUserHierarchy").click(function()
		{
			$('#tab-15').click();
		});
		
		$(".collapsable").click(function(){
			var collapsable = $(this).hasClass("collapse");
			var handler = $(this).attr("handler");
			if(collapsable){
				$("."+handler).hide();
				$(".collapsable.expand[handler='"+handler+"']").show();
				$(".collapsable.collapse[handler='"+handler+"']").hide();
			}else{
				$("."+handler).show();
				$(".collapsable.expand[handler='"+handler+"']").hide();
				$(".collapsable.collapse[handler='"+handler+"']").show();
			}
			return false;
		});
		if('<%=subscriberObj.getPaymentType()%>' == 0)
		{
			$("#paymentType").val(0);
			$("#paymentType").removeAttr('checked');
		}
		else
		{
			$("#paymentType").val(1);
			$("#paymentType").attr('checked', 'checked');
		}
		
		$('#paymentType').change(function(){
			if ($('#paymentType').is(':checked'))
			{
				$("#paymentType").val(1);
			}
			else
			{
				$("#paymentType").val(0);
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
		}
		else
		{
			$("#paymentType").val(0);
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
				onSuccessReloadFunction(data);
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
				onSuccessReloadFunction(data);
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
		} else {
			$("#block2_mainWalletBalance").show();
			$("#block2_mainWalletBalance_PreferredCurrency").hide();
			$("#block2_outstandingBalance").show();
			$("#block2_outstandingBalance_PreferredCurrency").hide();
			$("#block2_isPrepaid").show();
			$("#block2_isPrepaid_PreferredCurrency").hide();
			$("#block2_allowedOutstanding").show();
			$("#block2_allowedOutstanding_PreferredCurrency").hide();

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
	var currSymbol = CurrrMap.get('${billingInfo.lastPayment.paymentCurrency}');
	document.getElementById('currencySymbolCls').innerHTML=currSymbol;
</script>


<alepo-core:div id="block1" dependson="accountInformation"  width="100%">
	<table width="100%" class="header-style">
		<tr>
			<td align="left">
				<h4>&nbsp; <liferay-ui:message key="ACCOUNT_INFORMATION"/></h4>
			</td>
			<td>
				<alepo-core:div tabindex="0" class="onclick-dropdown"> <div id="accountInformationmenu" class="onclick-Menu" ></div>
					<alepo-core:ul class="onclick-dropdown-content">
						<c:choose>
							<c:when test="${_currentState ne 'FINALISED'}">
								<alepo-core:li  class="menu-link" dependson="changePassword">
									<a href="javascript: void(0);" style="color:#0080C0" class="changePassword" id="changePasswordURL" onClick="modalPopup('<liferay-ui:message key="CHANGE" />','${openPageUrl}&CMD=changePassword');">
										<liferay-ui:message key="CHANGE_PASSWORD" />
									</a>
								</alepo-core:li>
								<c:choose>
									<c:when test="${cusPojo.subscriber.passwordEncryptionMethod eq '1'}">
										<alepo-core:li  class="menu-link" dependson="resetPassword">
											<a href="javascript: void(0);" style="color:#0080C0" class="resetPassword" id="resetPasswordURL" onClick="modalPopup('<liferay-ui:message key="RESET_PASSWORD"/>','${openPageUrl}&CMD=smspassword');">
												<liferay-ui:message key="RESET_PASSWORD" />
											</a>
										</alepo-core:li>
									</c:when>
									<c:otherwise>
										<alepo-core:li  class="menu-link" dependson="sendSms">
											<a href="javascript: void(0);" style="color:#0080C0" class="sendSms" id="sendSmsURL" onClick="modalPopup('<liferay-ui:message key="SEND_SMS_PASSWORD" />','${openPageUrl}&CMD=smspassword');">
												<liferay-ui:message key="SEND_SMS_PASSWORD" />
											</a>
										</alepo-core:li>
									</c:otherwise>
								</c:choose>
							</c:when>
						</c:choose>
						
						<alepo-core:li class="menu-link" dependson="viewPassword" >
							<a href="javascript: void(0);" style="color:#0080C0" class="viewPassword" id="viewPasswordURL" onClick="modalPopup('<liferay-ui:message key="VIEW_PASSWORD" />','${openPageUrl}&CMD=viewPassword');">
								<liferay-ui:message key="VIEW_PASSWORD" />
							</a>
						</alepo-core:li>
						
						<c:choose>
							<c:when test="${_currentState ne 'FINALIZED'}">
								<c:choose>
									<c:when test="${not empty cusPojo.subscriber.accountStatusDate &&  cusPojo.subscriber.accountStatus eq 6}">
										<alepo-core:li  class="menu-link" dependson="unBlock" >
											<a href="javascript: void(0);" style="color:#0080C0" id="unBlockURL" onclick='confirmUnBlockDialog("UnBlock");'><liferay-ui:message key="UNBLOCK" /></a> 
										</alepo-core:li>
									</c:when>
									<c:otherwise>
										<alepo-core:li  class="menu-link" dependson="block" >
											<a href="javascript: void(0);" style="color:#0080C0" id="blockURL" onclick='confirmBlockDialog("Block");' ><liferay-ui:message key="BLOCK" /></a> 
										</alepo-core:li>
									</c:otherwise>
								</c:choose>
							</c:when>
						</c:choose>
						
						<c:if test="${isActive eq 'true'}">
							<c:choose>
								<c:when test="${cusPojo.subscriber.accountStatus eq 8}">
									<alepo-core:li  class="menu-link" dependson="unFreeze" >
										<a href="javascript: void(0);" style="color:#0080C0" id="unFreezeURL" onclick='confirmUnFreezeDialog("Unfreeze");'><liferay-ui:message key="UNFREEZE_ACCOUNT" /></a> 
									</alepo-core:li>
								</c:when>
								<c:otherwise>
									<alepo-core:li  class="menu-link" dependson="freeze" >
										<a href="javascript: void(0);" style="color:#0080C0" id="freezeURL" onclick='confirmFreezeDialog("Freeze");' ><liferay-ui:message key="FREEZE_ACCOUNT" /></a> 
									</alepo-core:li>
								</c:otherwise>
							</c:choose>
						</c:if>
						
						<c:if test="${not cusPojo.subscriber.isPrepaid && _currentState ne 'FINALIZED' }">
							<alepo-core:li dependson="finalizeUser" >
								<a href="javascript: void(0);"  style="color:#0080C0" id="finalizeUserURL" class="finalize" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />','${openPageUrl}&CMD=finalizeUser');"><liferay-ui:message key="FINALISE_USER" /></a>
							</alepo-core:li>
						</c:if>
						
						<c:if test="${not cusPojo.subscriber.isPrepaid && _currentState ne 'FINALIZED' && _currentState ne 'EXPIRED' && _currentState ne 'INACTIVE' && _currentState ne 'BLOCKED' && _currentState ne 'UNAPPROVED' }">
							<alepo-core:li dependson="finalizeUserEop">
								<a href="javascript: void(0);" style="color:#0080C0"  id="finalizeUserEndOfPeriodURL" onClick="modalPopup('<liferay-ui:message key="FINALISEUSER_EOP" />','${openPageUrl}&CMD=finalizeUser&endPeriod=true');">
									<liferay-ui:message key="FINALISEUSER_EOP" />
								</a>
							</alepo-core:li>
						</c:if>
						
							<c:if test="${_currentState eq 'DUNNING' &&  cusPojo.subscriberDetail.paymentResponsible eq 'true'  }">
								<alepo-core:li dependson="revokeSuspendDunning">
									<a href="javascript: void(0);" style="color: #0080C0"
										id="revokeSuspendDunningURL"
										onClick="revokeSuspendDunningPopup();"> <liferay-ui:message
											key="REVOKE_SUSPEND_DUNNING" />
									</a>
								</alepo-core:li>
								<c:if test="${cusPojo.subscriber.dunningActionStatus eq 3}">									
									<alepo-core:li dependson="resumeDunningURL">
										<a href="javascript: void(0);" style="color: #0080C0"
											id="resumeDunningURL" onClick="resumeDunningPopup();"> <liferay-ui:message
												key="RESUME_DUNNING" />
										</a>
									</alepo-core:li>
								</c:if>
								<alepo-core:li dependson="removeDunning">
									<a href="javascript: void(0);" style="color: #0080C0"
										id="removeDunningURL" onClick="removeDunningPopup();"> <liferay-ui:message
											key="REMOVE_FROM_DUNNING" />
									</a>
								</alepo-core:li>
							</c:if>
					</alepo-core:ul>
				</alepo-core:div>
			</td>
		</tr>
	</table>
	<div class="alepo-block"> 
		<alepo-core:div class="panel-body" dependson="accountInformation">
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
								<a href="javascript: void(0);"  style="color:#0080C0" class="editAccountType" onClick="modalPopup('<liferay-ui:message key="UPDATE_USER_ACCOUNT_TYPE" />','${openPageUrl}&CMD=accountTypeEdit');">
									<div  class="edit-icon" id="block1_edit_accounttype"></div>
								</a>
								
								<%if(isParentChildType) {%>
									</br>
									<a href="javascript: void(0);" id="gotoViewUserHierarchy" style="color:#0080C0" ><liferay-ui:message key="VIEW_HIERARCHY"/></a>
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
					<div class="col-lg-6 col-md-6 col-xs-6 affiliateId">
						<c:choose>
							<c:when test="${empty cusPojo.subscriberDetail.affiliateName}">
								<liferay-ui:message key="NONE" />
							</c:when>
							<c:otherwise>
								${cusPojo.subscriberDetail.affiliateName}
							</c:otherwise>
						</c:choose>
						<alepo-core:div dependson="updateAffiliate" >
							<a href="javascript: void(0);" style="color:#0080C0"  class="changeAffiliate" onclick="modalPopup('Update Affiliate Id', '${openPageUrl}&CMD=affiliateIdUpdate&conditional=true&toDisplay=affiliateIdUpdate&affiliateName=${cusPojo.subscriberDetail.affiliateName}&affiliateIndex=${cusPojo.subscriberDetail.affiliateIndex}');">			
							<div class="edit-icon" id="block2_affiliateId_edit"></div>
							</a>
						</alepo-core:div>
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
						<a href="javascript: void(0);" style="color:#0080C0"  id="finalizeUserEndOfPeriodURL" onClick="modalPopup('<liferay-ui:message key="REVOKE_FINAL" />','${revokeFinalizeUrl}&CMD=revokeFinalisation&endPeriod=true');">
							Revoke
						</a> 
					</alepo-core:tr>
				</div>
			</alepo-core:div>	
		<%	}	%>
			<alepo-core:div class="row collapsable expand nowrap" handler="a-collapse">
				<div class="col-lg-6 col-md-6 col-xs-6 "></div>
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<a href="javascript: void(0);"  style="color:#0080C0" ><div class="collapsable-expand" id="block1_expand_img"></div></a>
				</div>
			</alepo-core:div>
			
			<c:choose>
				<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
					<alepo-core:div class="row collapsable expand nowrap a-collapse" dependson="parentMbrUser" id="block1_parentMbrUser">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="PARENT_MBR_USER"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<a href="javascript: void(0);" style="color:#0080C0;float: left;" class="parentMbrUsers" onClick="getURL('${cusPojo.subscriberDetail.parentMbrSubscriberId}', '${cusPojo.subscriberDetail.mbrUserIndex}');"> 
								${cusPojo.subscriberDetail.parentMbrSubscriberId}  
							</a>
						</div>
					</alepo-core:div>
				</c:when>
			</c:choose>
      
      	<c:choose>
				<c:when test="${cusPojo.subscriberDetail.mbrUserIndex gt 0}">
					<alepo-core:div class="row collapsable expand nowrap a-collapse" dependson="parentMbrUser" id="block1_parentMbrUser">
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<label class="pull-text-right"><liferay-ui:message key="ROOT_MBR_USER"/></label>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 ">
							<a href="javascript: void(0);" style="color:#0080C0;float: left;" class="parentMbrUsers" onClick="getURL('<%=rootId%>', '<%=rootIndex%>');"> 
								<%=rootId%>  
							</a>
						</div>
					</alepo-core:div>
				</c:when>
			</c:choose>
      
			<alepo-core:div  dependson="enableSelfCareAccess" id="enableSelfCareAccess">
				<div class="row nowrap a-collapse"  id="block1_enableSelfCareAccess">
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
							<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=enableSelfCare');">
								<div id="block1-enableselfcareaccess-edit" class="edit-icon"></div>
							</a>
						</alepo-core:span>
					</div>
				</div>
			</alepo-core:div>
			<div class="row nowrap a-collapse" dependson="lockout" id="block1_lockout">
    			<div class="col-lg-6 col-md-6 col-xs-6 ">
    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT" /></label>
    			</div>
    			<div class="col-lg-6 col-md-6 col-xs-6  lockout">
					<c:choose>
						<c:when test="${cusPojo.subscriber.lockout}">
							<liferay-ui:message key="YES"/>	                                    
                        <a href="javascript: void(0);" style="color:#0080C0" onclick="modalPopup('<liferay-ui:message key="Unlock Account"/>','${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=lockout');" > Unlock </a>  
						</c:when>
						<c:otherwise>
							<liferay-ui:message key="NO"/>
						</c:otherwise>
					</c:choose> 
				</div>
    		</div>
			
			<c:choose>
				<c:when test="${cusPojo.subscriber.lockout=='true'}">
					<div class="row nowrap a-collapse" dependson="lockoutTime">
		    			<div class="col-lg-6 col-md-6 col-xs-6">
		    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_TIME" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutTime">
							${cusPojo.subscriber.lockOutTimeString}
						</div>
		    		</div>
					<div class="row nowrap a-collapse" dependson="lockoutCount">
		    			<div class="col-lg-6 col-md-6 col-xs-6">
		    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_COUNT" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutCount">
							${cusPojo.subscriber.lockoutCount}
						</div>
		    		</div>
		    		<div class="row nowrap a-collapse" dependson="lockoutReason">
		    			<div class="col-lg-6 col-md-6 col-xs-6">
		    				<label class="pull-text-right"><liferay-ui:message key="LOCKOUT_REASON" /></label>
		    			</div>
		    			<div class="col-lg-6 col-md-6 col-xs-6 lockoutReason">
							${cusPojo.subscriber.lockOutReason}
						</div>
		    		</div>
    			</c:when>
			</c:choose>	
			
			<div class="row nowrap a-collapse" dependson="activationDate" id="block1_activationDate">
    			<div class="col-lg-6 col-md-6 col-xs-6">
    				<label class="pull-text-right"><liferay-ui:message key="ACTIVATION_DATE" /></label>
    			</div>
    			<div class="col-lg-6 col-md-6 col-xs-6 activationDate">
					${cusPojo.subscriberDetail.createDateString}
				</div>
			</div>
		 
			<alepo-core:div  dependson="startDate" id="startDate">
				<div class="row nowrap a-collapse"  id="block1_StartDate">
	    			<div class="col-lg-6 col-md-6 col-xs-6">
	    				<label class="pull-text-right"><liferay-ui:message key="START_DATE" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6"><label for="startDate">${cusPojo.subscriber.startDateString}</label>
					 <alepo-core:span  dependson="startDate_edit" >
						<a href="javascript: void(0);" style="color:#0080C0"  class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=startDate');">
							<div  class="edit-icon" id="block2_startDate_change"></div>
						</a>
					</alepo-core:span>	
					</div>
				</div>
			</alepo-core:div>
		
			<div class="row nowrap a-collapse" dependson="firstLogon" id="block1_firstLogon">
    			<div class="col-lg-6 col-md-6 col-xs-6">
    				<label class="pull-text-right"><liferay-ui:message key="FIRST_LOGON" /></label>
    			</div>
    			<div class="col-lg-6 col-md-6 col-xs-6 firstLogon">
					${cusPojo.subscriber.firstLogonString}
				</div>
    		</div>	
		
			<div class="row nowrap a-collapse" dependson="lastModified" id="block1_lastModified">
    			<div class="col-lg-6 col-md-6 col-xs-6">
    				<label class="pull-text-right"><liferay-ui:message key="LAST_MODIFIED" /></label>
    			</div>
    			<div class="col-lg-6 col-md-6 col-xs-6 lastModified">
					${cusPojo.subscriber.lastModifyString}
				</div>
    		</div>	
		
		
			<alepo-core:div  dependson="hotlinestatus" id="hotlinestatus">
				<div class="row nowrap a-collapse"  id="block1_hotlineStatus">
	    			<div class="col-lg-6 col-md-6 col-xs-6 ">
	    				<label class="pull-text-right"><liferay-ui:message key="HOTLINESTATUS" /></label>
	    			</div>
	    			<div class="col-lg-6 col-md-6 col-xs-6 lastModified">
						${cusPojo.subscriber.hotlineStatusText}
						<c:choose>
							<c:when test="${_currentState ne 'FINALIZED'}">
							 <alepo-core:span dependson="hotlineStatus_edit" >
								<a href="javascript: void(0);"  style="color:#0080C0" class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="HOTLINESTATUS" />','${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=hotlineStatus');">
									<div  class="edit-icon" id="block1_edit_hotlineStatus"></div>
								</a>
							</alepo-core:span>	
							</c:when>
						</c:choose>
					</div>
				</div>
			</alepo-core:div>
		
			<div class="row nowrap a-collapse" dependson="comments" id="block1_comments">
    			<div class="col-lg-6 col-md-6 col-xs-6">
    				<label class="pull-text-right"><liferay-ui:message key="NOTES" /></label>
    			</div>
    			<div class="col-lg-6 col-md-6 col-xs-6 comments">
					${cusPojo.subscriberDetail.comments}
				</div>
			</div>	
    		<alepo-core:div  dependson="addDataPass" id="block1_addDataPass">
	    		<div class="row nowrap a-collapse" dependson="addDataPass" id="block1_addDataPass">
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="ADDDATAPASS" /></label>
					</div>
					<alepo-core:span dependson="addDataPass_edit" >
		    			<div class="col-lg-6 col-md-6 col-xs-6  addDataPass">
							<c:choose>
								<c:when test="${_currentState ne 'FINALIZED'}">
									<a href="javascript: void(0);"  style="color:#0080C0" class="editHotlineStatus" onClick="modalPopup('<liferay-ui:message key="ADDDATAPASS" />','${openPageUrl}&CMD=AddDataPass');" ><div  class="edit-icon" id="block1_edit_addDataPass"></div></a>
								</c:when>
							</c:choose>
						</div>
					</alepo-core:span>
				</div>
			</alepo-core:div>
    	
		
    		<alepo-core:div dependson="INVOICE_PREFERENCE" id="invoicePreference" >
	    		<div class="row a-collapse nowrap" id="block1_invoicePreference" >
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="INVOICE_PREFERENCE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 invoicePreference"> 
						${invoicePreference}
						<alepo-core:span   dependson="invoicePreference">
						   <a href="javascript: void(0);" style="color:#0080C0" class="editInvoicePreference" onClick="modalPopup('<liferay-ui:message key="Update Invoice Preference" />','${openPageUrl}&CMD=InvoicePreferenceEdit');">
							<div class="edit-icon" id="block1_edit_invoicePreference"></div>
						   </a>
						</alepo-core:span>
					</div>
				</div>
			</alepo-core:div>
			
			<%if("1".equals(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin","NotificationPreferences","EnableNotificationPreferences"))){%>
			<alepo-core:div dependson="notificationPreference" id="notificationPreference" >
	    		<div class="row a-collapse nowrap" id="block1_notificationPreference" >
					<div class="col-lg-6 col-md-6 col-xs-6 ">
						<label class="pull-text-right"><liferay-ui:message key="NOTIFICATION_PREFERENCE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 notificationPreference"> 
						<liferay-ui:message key="VIEW_PREFERENCES"/>
						<alepo-core:span>
						   <a href="javascript: void(0);" style="color:#0080C0" class="editNotificationPreference" onClick="modalPopup('<liferay-ui:message key="NOTIFICATION_PREFERENCE" />','${openPageUrl}&CMD=NotificationPreferencesView&userIndex=<%=recId%>');">
							<div class="edit-icon" id="block1_edit_notificationPreference"></div>
						   </a>
						</alepo-core:span>
					</div>
				</div>
			</alepo-core:div>
			<%}%>
		
			<alepo-core:div class="collapsable nowrap collapse"  handler="a-collapse" style="display:none">
				<div class="col-lg-6 col-md-6 col-xs-6 "></div>
				<div class="col-lg-6 col-md-6 col-xs-6 ">
					<a href="javascript: void(0);" style="color:#0080C0">
						<div class="collapsable-collapse" id="block1_collapse_img"></div>
					</a>
				</div>
			</alepo-core:div>
		</alepo-core:div>
	</div>
</alepo-core:div>

<alepo-core:div id="block2">
	<table width="100%" class="header-style">
		<tr>
			<td align="left">
				<h4>&nbsp;<liferay-ui:message key="BILLING_INFORMATION"/></h4>
			</td>
			<td>
				<alepo-core:div tabindex="0" class="onclick-dropdown">
					<div id="billingmenu" class="onclick-Menu" ></div>
					<alepo-core:ul class="onclick-dropdown-content">
		 				<!--  Change password link -->
						<c:choose>
					  		<c:when test="${cusPojo.subscriberDetail.mbrUserIndex eq 0 && cusPojo.subscriber.accountStatus ne 6 || cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
					    		<alepo-core:li  class="menu-link postPaymentURL" dependson="postPaymentURL">
									<a href="javascript: void(0);" style="color:#0080C0" class="postPayment" onClick="modalPopup('Post Payment', '${postPaymentURL}');  return false;">
										<liferay-ui:message key="POSTPAYMENTS"/>
									</a> 
								</alepo-core:li>
					  		</c:when>
						</c:choose>
					
						<alepo-core:li  class="menu-link viewInvoice" dependson="viewInvoice" >
							<a href="javascript: void(0);" style="color:#0080C0" id="viewInvoices" class="viewInvoices" onClick="modalPopup('View Invoices', '${viewInvoiceURL}');">
								<liferay-ui:message key="CUSTOMER_VIEWINVOICES" />
							</a>
						</alepo-core:li>
						
						<%if(viewTransferredInvoices) 
						{%>
						<alepo-core:li  class="menu-link viewTransferredInvoices" dependson="viewTransferredInvoices" >
							<a href="javascript: void(0);" id="viewTransferredInvoices" style="color:#0080C0" onClick="modalPopup('View Transferred Invoices', '<%=viewTransferredInvoicesURL%>');">
								<liferay-ui:message key="CUSTOMER_VIEWTRANSFERREDINVOICES"/>
							</a>
						</alepo-core:li>
						<%}%>
											
						<alepo-core:li  class="menu-link viewPayment" dependson="viewPayment" >
							<a href="javascript: void(0);" style="color:#0080C0" id="viewPayments" class="menu-link viewPayments" onClick="modalPopup('View Payments', '${viewPaymentURL}');">
								<liferay-ui:message key="CUSTOMER_VIEWPAYMENTS" />
							</a> 
						</alepo-core:li>
					
						<alepo-core:li  class="menu-link viewTransactions" dependson="viewTransactions" >
							<a href="javascript: void(0);" style="color:#0080C0" class="menu-link viewPayments" onClick="modalPopup('View Transactions', '${viewTransactionsURL}');">
								<liferay-ui:message key="CUSTOMER_TOTALTRANSACTION" />
							</a> 
						</alepo-core:li>
					
						<c:if test="${ _currentState ne 'BLOCKED' && _currentState ne 'UNAPPROVED' }">
							<alepo-core:li dependson="manualBillingInfo">
								<a href="javascript: void(0);" style="color:#0080C0" class="postPayment"  onClick="modalPopup('<liferay-ui:message key="MANUAL_BILLING_INFORMATION"/> ', '${balanceAdjustment}');  return false;">
									<liferay-ui:message key="MANUAL_BILLING_INFORMATION"/>
						 		</a> &nbsp;	
						 	</alepo-core:li>
					 	</c:if>
						
						<c:if test="${!cusPojo.subscriber.isPrepaid }">
						<alepo-core:li  class="menu-link raiseOTCCharges" dependson="raiseOTCCharges" >
							<a href="javascript: void(0);" style="color:#0080C0" id="raiseOTCCharges" class="menu-link raiseOTCCharges" onClick="modalPopup('<liferay-ui:message key="raiseOTCCharges" />', '${applyOTCChargeView}');">
								<liferay-ui:message key="raiseOTCCharges" />
							</a> 
						</alepo-core:li>
						</c:if>
						
						<c:if test="${!cusPojo.subscriber.isPrepaid }">
						<alepo-core:li  class="menu-link viewOTCCharges" dependson="viewOTCCharges" >
							<a href="javascript: void(0);" style="color:#0080C0" id="viewOTCCharges" class="menu-link viewOTCCharges" onClick="modalPopup('<liferay-ui:message key="viewOTCCharges" />', '${listOTCCharges}');">
								<liferay-ui:message key="viewOTCCharge" />
							</a> 
						</alepo-core:li>
						</c:if>
						
						<c:if test="${!cusPojo.subscriber.isPrepaid && _currentState ne 'FINALIZED' &&  _currentState ne 'NOT_STARTED' }">
							<alepo-core:li  class="menu-link generatePerformaInvoice" dependson="generatePerformaInvoice" >
								<a href="javascript: void(0);" style="color:#0080C0" id="generatePerformaInvoice" class="menu-link generatePerformaInvoice" onClick="modalPopup('<liferay-ui:message key="PROFORMA_INVOICE" />', '${generateProformaInvoiceUrl}');">
									<liferay-ui:message key="GENERATE_PROFORMA_BILL" />
								</a> 
							</alepo-core:li>
						</c:if>

					</alepo-core:ul>
				</alepo-core:div>
			</td>
		</tr>
	</table>
	<div class="alepo-block"> 
		<alepo-core:div class="panel-body" dependson="billingInformation">
			
		

				<alepo-core:div class="row nowrap" id="block__PreferredCurrency" dependson="PreferredCurrency">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="Preferred_Currency"/> (${cusPojo.subscriberDetail.preferredCurrency})</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<div class="col-lg-3 col-md-3 col-xs-3">	
							<label class="switch">
								<input type="checkbox" name="PreferredCurrency" id="PreferredCurrency" onchange="changeofPreferredCurrencyToggle();">
								<div class="slider round"></div>
							</label>		
						</div>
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
		
		<alepo-core:div class="row nowrap" id="block2_mainWalletBalance_PreferredCurrency" dependson="mainWalletBalance" hidden="hidden">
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
		
			<alepo-core:div class="row nowrap" id="block2_outstandingBalance_PreferredCurrency" dependson="outstandingBalance" hidden="hidden">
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
		
			<c:if test="${not cusPojo.subscriber.isPrepaid}">
				<alepo-core:div class="row nowrap" id="block2_isPrepaid" dependson="advancePayment">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="UNALLOCATED_ADVANCE_PAYMENT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<label for="advancePayment">${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${advancePayment}</alepo-core:span></label>
					</div>
				</alepo-core:div>
				<alepo-core:div class="row nowrap" id="block2_isPrepaid_PreferredCurrency" dependson="advancePayment" hidden="hidden">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="UNALLOCATED_ADVANCE_PAYMENT" /></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<label for="advancePayment">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${unallocatedBalanceBasedOnPreferredCurrency}</alepo-core:span></label>
					</div>
				</alepo-core:div>
			</c:if>	
		
			<alepo-core:div class="row nowrap" id="block2_allowedOutstanding" dependson="maxDebt">
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label class="pull-text-right"><liferay-ui:message key="MAX_DEBT" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6">  
					<label for="allowedOutstanding">${currencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${cusPojo.subscriber.maxDebt}</alepo-core:span></label>
				<%	if(isShowable("updateMaxDebt")) { %>
						<a href="javascript: void(0);" style="color:#0080C0" id="editAllowedOutstanding" onClick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>','${openPageUrl}&CMD=maxDebtEdit');">
							<div  class="edit-icon" id="block1_edit_maxDebt"></div>
						</a>
				<% 	} %>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" id="block2_allowedOutstanding_PreferredCurrency" dependson="maxDebt" hidden="hidden">
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label class="pull-text-right"><liferay-ui:message key="MAX_DEBT" /></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6">  
					<label for="allowedOutstanding">${preferredCurrencySymbol}&nbsp;<alepo-core:span currencyFormat="true" >${maxdebitBalanceBasedOnPreferredCurrency}</alepo-core:span></label>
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
							<liferay-ui:message key="PREPAID_CONTRACT_TYPE" />
						</c:when>
						<c:otherwise>
							<liferay-ui:message key="POSTPAID_CONTRACT_TYPE" />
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
							<liferay-ui:message key="NONE" />
						</c:when>
						<c:otherwise>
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
						</c:otherwise>
					</c:choose>
					<a href="javascript: void(0);" style="color:#0080C0"  class="changeDiscountPolicy" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=discountPolicyIndex');">
						<div  class="edit-icon" id="block2_discount_edit"></div>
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
									<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="UPDATE_ACCOUNTS"/>', '${openPageUrl}&CMD=AccountInformationEdit&conditional=true&toDisplay=expiryDate');">
										<div  class="edit-icon" id="block2_expiryDate_change"/>
									</a>
								  </alepo-core:span>
								</c:otherwise>
							</c:choose>
						</div>
					</c:when>
					<c:otherwise>
						<div class="col-lg-6 col-md-6 col-xs-6">  
							${cusPojo.subscriber.expiryDateString}
						</div>
					</c:otherwise>
				</c:choose>
			</alepo-core:div>
		
			<alepo-core:div class="row collapsable expand nowrap" id="block2_expand" handler="b-collapse">
				<div class="col-lg-6 col-md-6 col-xs-6"></div>
				<div class="col-lg-6 col-md-6 col-xs-6">
					<a href="javascript: void(0);"  style="color:#0080C0">
						<div class="collapsable-expand" id="block1_expand_img"></div>
					</a>
				</div>
			</alepo-core:div>
		
			<c:if test="${not cusPojo.subscriber.isPrepaid}">
				<alepo-core:div class="row b-collapse nowrap" id="block2_lastInvoiceDate" dependson="lastInvoiceDate">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_DATE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="allowedOutstanding">${billingInfo.lastBill.createDateString }</label>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row b-collapse nowrap" id="block2_lastInvoiceAmount" dependson="lastInvoiceAmount">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="LAST_INVOICE_AMOUNT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="allowedOutstanding">${billingInfo.lastBill.totalString }</label>
					</div>
				</alepo-core:div>
			</c:if>
		
			<alepo-core:div class="row b-collapse nowrap" id="block2_lastPaymentDate" dependson="lastPaymentDate">
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label class="pull-text-right"><liferay-ui:message key="LAST_PAYMENT_DATE"/></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label for="allowedOutstanding">${billingInfo.lastPayment.createDateString}</label>
				</div>
			</alepo-core:div>
		
			<alepo-core:div  id="block2_paymentType" dependson="paymentType">
				<alepo-core:div class="row b-collapse nowrap" id="block2_paymentType" dependson="paymentType">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="ENABLE_DIRECT_DEBIT"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<div class="col-lg-3 col-md-3 col-xs-3">	
							<label class="switch">
								<input type="checkbox" name="paymentType" id="paymentType" onchange="changePaymentType();">
								<div class="slider round"></div>
							</label>		
						</div>
						<c:if test="${cusPojo.subscriber.paymentType eq 1}">
						<div class="col-lg-9 col-md-9 col-xs-9">	
							<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('<liferay-ui:message key="BANK_ACCOUNT_DETAILS"/>', '${openPageUrl}&CMD=bankAccountDetails');">
								<label><liferay-ui:message key="EDIT_DETAILS"/></label>
							</a>		
						</div>
						</c:if>
					</div>
					
				</alepo-core:div>
			</alepo-core:div>
			
			<c:if test="${cusPojo.subscriber.paymentType eq 1}">
				<alepo-core:div class="row b-collapse nowrap" id="block2_directDebitStatus" dependson="status">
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
				<alepo-core:div class="row b-collapse nowrap" id="block2_autoDataTopup" dependson="autoDataTopup">
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label class="pull-text-right"><liferay-ui:message key="AUTO_DATA_POP_UP_LABEL"/></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label for="autoDataTopup"><%=autoTopUpValue%></label>
					<% if(autoTopUpValue == "Yes") { %>
						<a href="javascript: void(0);" style="color:#0080C0" class="accountInformationChange" onclick="modalPopup('Auto Data Top Up Details', '${openPageUrl}&CMD=autoTopupDetails');">
							View Details
						</a>
					<%}%>
				</div>
			</alepo-core:div>
			<%}%>
			
			<alepo-core:div class="row b-collapse nowrap" id="block2_lastPaidAmount" dependson="lastPaidAmount">
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label class="pull-text-right"><liferay-ui:message key="LAST_PAID_AMOUNT"/></label>
				</div>
				<div class="col-lg-6 col-md-6 col-xs-6">
					<label for="allowedOutstanding"><span id="currencySymbolCls"></span> ${billingInfo.lastPayment.amount}</label>
				</div>
			</alepo-core:div>
		
			<c:if test="${not empty cusPojo.subscriber.suspendDate && cusPojo.subscriber.accountStatus eq 6 }">
				<alepo-core:div class="row b-collapse nowrap" id="block2_suspendDate" dependson="suspendDate">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="SUSPEND_DATE"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label for="suspendDate">${cusPojo.subscriber.suspendDateString}</label>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="row b-collapse nowrap" id="block2_blockedDate" dependson="blockedDate">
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
					<alepo-core:div class="row b-collapse nowrap" id="block2_gracePeriodDate" dependson="gracePeriodDate">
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
				<alepo-core:div class="row b-collapse nowrap" id="block2_itemizedBill" dependson="itemizedBill">
					<div class="col-lg-6 col-md-6 col-xs-6">
						<label class="pull-text-right"><liferay-ui:message key="ITEMIZED_BILL"/></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6">
						<div class="col-lg-3 col-md-3 col-xs-3">	
							<label class="switch">
								<input type="checkbox" name="itemizedBill" id="itemizedBill" onchange="changeItemizedBillType();">
								<div class="slider round"></div>
							</label>		
						</div>
					</div>				
				</alepo-core:div>
			</alepo-core:div>
			
			<alepo-core:div style="display:none"  id="block2_collapse" class="collapsable collapse nowrap"  handler="b-collapse">
				<div class="col-lg-6 col-md-6 col-xs-6" class="pull-text-right"></div>
				<div class="col-lg-6 col-md-6 col-xs-6">
					<a href="javascript: void(0);" style="color:#0080C0">
						<div id="block2_collapse_img" class="collapsable-collapse"></div>
					</a>
				</div>
			</alepo-core:div>
		</alepo-core:div>
	</div>
</alepo-core:div>
