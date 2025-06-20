<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.SubscriberDetail"%>
<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>

<%

	boolean isActive = false;
	Subscriber quickSubscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	isActive = quickSubscriberObj.hasFreezePolicy();
	request.setAttribute("isActive", isActive);
	
	String provisioninglogspName = "provisioninglogs_WAR_provisioning";
	long provisioninglogsplidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, provisioninglogspName);
	PortletURL provisioninglogsURL = PortletURLFactoryUtil.create(request, provisioninglogspName, provisioninglogsplidVal, PortletRequest.RENDER_PHASE);
	provisioninglogsURL.setParameter("isFromCust360", "true");
	provisioninglogsURL.setParameter("mvcPath", "/provisioninglogs/provisioninglogs_view.jsp");
	provisioninglogsURL.setParameter("CMD", "view");
	provisioninglogsURL.setParameter("recId", recId);
	provisioninglogsURL.setParameter("userIndex", recId);
	provisioninglogsURL.setParameter("userId", subscriber.getSubscriberId());
	provisioninglogsURL.setWindowState(LiferayWindowState.POP_UP);
	PortletURL webhooklogsURL = null;
	
	if (!(GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false) || GetterUtil.getBoolean(PropsUtil.get("provisioning.legacy.application"), true))){
		String webhooklogspName = "webhooklogs_WAR_provisioning";
		long webhooklogsplidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, webhooklogspName);
		webhooklogsURL = PortletURLFactoryUtil.create(request, webhooklogspName, webhooklogsplidVal, PortletRequest.RENDER_PHASE);
		webhooklogsURL.setParameter("mvcPath","/webhooklogs/webhooklogs_list.jsp");
		webhooklogsURL.setParameter("CMD","list");
		webhooklogsURL.setParameter("isFromCust360", "true");
		webhooklogsURL.setParameter("userIndex", recId);
		webhooklogsURL.setWindowState(LiferayWindowState.POP_UP);
	}
	String email = "";
	try {
		if (subscriberDetail != null) {
			email = subscriberDetail.getEmail();
		}
	} catch (Exception e) {
		// Handle exception if needed
	}
%>
<style>
hr{
	
	height: 0 !important;
	border: double !important;
	border-width: thin !important;
    border-color: darkgrey !important;
	opacity: 1 !important;
	margin-block-end: 0.5em !important;
}
</style>
  <div class="quicklink-header">
        <h4><liferay-ui:message key="QUICK_ACTIONS" /></h4>
  </div>
	<alepo-core:div class="row qk-row" dependson="block">
		<div class="col-lg-12">
			<c:choose>
				<c:when test="${cusPojo.subscriber.state ne 'FINALIZED'}">
					<c:choose>
						<c:when
							test="${not empty cusPojo.subscriber.accountStatusDate && cusPojo.subscriber.accountStatus eq 6}">
							<a href="javascript:;;" id="quickLinkUnBlockURL"
								onclick='confirmUnBlockDialog("UnBlock",400,270);'> <liferay-ui:message
									key="UNBLOCK" />
							</a>
						</c:when>
						<c:otherwise>
							<a href="javascript:;;" id="quickLinkBlockURL"
								onclick='confirmBlockDialog("Block",400,270);'> <liferay-ui:message
									key="BLOCK" />
							</a>
						</c:otherwise>
					</c:choose>
				</c:when>
			</c:choose>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row qk-row" dependson="resetPassword">
		<div class="col-lg-12">
			<a href="javascript:;;" class="onclick-Menu" onClick="modalPopup('<liferay-ui:message key="RESET_PASSWORD" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/resetPassword.jsp&CMD=requestPassword&recId=<%=recId%>&subscriberId=<%=subscriber.getSubscriberId()%>&email=<%=com.liferay.portal.kernel.util.HtmlUtil.escapeURL(email)%>', 500, 300); return false;">
				<liferay-ui:message key="RESET_PASSWORD"/>
			</a>
		</div>
	</alepo-core:div>
   	<alepo-core:div class="row qk-row" dependson="changeProduct" >
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkChangeProduct" onClick="modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />', '<%=changePlanURL%>',600,440);  return false;	">
			<liferay-ui:message key="NOW" />
			</a>
		</div>
	</alepo-core:div>
	<c:if test="${isActive eq 'true'}">
		<alepo-core:div class="row qk-row" dependson="freeze">
			<div class="col-lg-12">
				<c:choose>
					<c:when test="${cusPojo.subscriber.accountStatus eq 8}">
						<a href="javascript:;;" id="unFreezeURL" onclick='confirmUnFreezeDialog("Unfreeze");'><liferay-ui:message key="UNFREEZE_ACCOUNT" /></a>
					</c:when>
					<c:otherwise>
						<a href="javascript:;;" id="freezeURL" onclick='confirmFreezeDialog("Freeze");' ><liferay-ui:message key="FREEZE_ACCOUNT" /></a>
					</c:otherwise>
				</c:choose>
			</div>
		</alepo-core:div>
	</c:if>

	<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'FINALIZED' }">
		<alepo-core:div class="row qk-row" dependson="finalizeUser" >
			<div class="col-lg-12">
				<a href="javascript:;;" id="quickLinkFinalizeUserURL" class="quickLinkFinalize" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp',550,240); return false;">
				<liferay-ui:message key="FINALISE_USER" /></a>
			</div>
		</alepo-core:div>
	</c:if>
 <div class="qk-line"></div>
	<c:if test="${cusPojo.subscriberDetail.mbrUserIndex eq 0 && cusPojo.subscriber.accountStatus ne 6 || cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
		<alepo-core:div class="row qk-row" dependson="postPayment">
			<div class="col-lg-12">
	    		<alepo-core:div  class="menu-link postPaymentURL" dependson="postPaymentURL">
	    			<a href="javascript:;;" class="quickLinkPostPayment" onClick="modalPopup('<liferay-ui:message key="ACCOUNT_ADJUSTMENT" />', '<%=postPaymentURL%>',1100,850);  return false;	">
						<liferay-ui:message key="ACCOUNT_ADJUSTMENT"/>
					</a>
				</alepo-core:div>
			</div>
		</alepo-core:div>
	</c:if>

	<alepo-core:div class="row qk-row" dependson="viewInvoice">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewInvoices" onClick="modalPopup('<liferay-ui:message key="VIEW_INVOICES" />', '<%=viewInvoiceURL%>',1000,700);  return false;	">
			<liferay-ui:message key="CUSTOMER_VIEWINVOICES" /></a>
		</div>
	</alepo-core:div>

	<alepo-core:div class="row qk-row" dependson="viewPayment">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewPayments" onClick="modalPopup('<liferay-ui:message key="VIEW_PAYMENTS" />', '<%=viewPaymentURL%>',1000,700);  return false;	">
				<liferay-ui:message key="CUSTOMER_VIEWPAYMENTS" />
			</a>
		</div>
	</alepo-core:div>

	<alepo-core:div class="row qk-row" dependson="viewTransactions">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewTransactions" onClick="modalPopup('<liferay-ui:message key="VIEW_TRANSACTIONS" />', '<%=viewTransactionsURL%>',1000,700);  return false;	">
				<liferay-ui:message key="CUSTOMER_TOTALTRANSACTION" />
			</a>
		</div>
	</alepo-core:div>

	<c:if test="${ cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED' }">
		<alepo-core:div class="row qk-row " dependson="manualBillingInfo">
			<div class="col-lg-12">
				<a href="javascript:;;" class="quickLinkBalanceAdjustment" onClick="modalPopup('<liferay-ui:message key="MANUAL_BILLING_INFORMATION" />', '<%=balanceAdjustment%>',550,480);  return false;	">
					<liferay-ui:message key="MANUAL_BILLING_INFORMATION"/>
				</a>
			</div>
		</alepo-core:div>
	</c:if>
	<div class="qk-line"></div>

	<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'ACTIVE'}">
	<alepo-core:div class="row qk-row" dependson="manualRenew" >
		<div class="col-lg-12">
			<a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="MANUAL_RENEW" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/manualRenew.jsp&CMD=manualrenew&autoRenew=1', 500, 350); return false;">
			<liferay-ui:message key="MANUAL_RENEW" />
			</a>
		</div>
	</alepo-core:div>
	</c:if>
	<c:if test="${cusPojo.subscriber.state ne 'FINALIZED' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED'  && cusPojo.subscriber.state ne 'INACTIVE' }"  >
		<c:if test="${cusPojo.isRewardPointPolicyDefine }" >
			<alepo-core:div class="row qk-row" dependson="rewardPointRedem">
				<div class="col-lg-12">
				<a href="javascript:;;" class="quickLinkRewardPointRedem" onClick="modalPopup('<liferay-ui:message key="REWARD_POINT_REDEEM" />', '<%=rewardPointRedeemURL%>',800,500);  return false;	">
						<liferay-ui:message key="REWARD_POINT_REDEEM"/>
					</a>
				</div>
			</alepo-core:div>
		</c:if>
	</c:if>

	<c:if test="${isAlepoPCRFDeployed}">
		<c:if test="${not cusPojo.subscriber.isPrepaid && isMBR && cusPojo.subscriber.state eq 'ACTIVE'}">
			<alepo-core:div class="row qk-row" dependson="manageSharing">
				<div class="col-lg-12">
					<a href="javascript:;;" id="manageSharing" onClick="modalPopup('<liferay-ui:message key="MANAGE_SHARING" />', '<%=manageSharingURL%>',750,700);  return false;	">
						<liferay-ui:message key="MANAGE_SHARING" />
					</a>
				</div>
			</alepo-core:div>
		</c:if>
	</c:if>
	
	<% if (GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false) || GetterUtil.getBoolean(PropsUtil.get("provisioning.legacy.application"), true)) { %>
	<alepo-core:div class="row qk-row"  dependson="provisioningStatus">
		<div class="col-lg-12">
			<a href="javascript:;;" class="onclick-Menu" onClick="modalPopup('<liferay-ui:message key="PROVISIONING_STATUS" />', '<%=provisioninglogsURL.toString()%>',1100,590);  return false;">
				<liferay-ui:message key="PROVISIONING_STATUS"/>
			</a>
		</div>
	</alepo-core:div>
	<% } else { %>
	<alepo-core:div class="row qk-row"  dependson="webhookStatus">
        <div class="col-lg-12">
            <a href="javascript:;;" class="onclick-Menu" onClick="modalPopup('<liferay-ui:message key="WEBHOOK_STATUS" />', '<%=webhooklogsURL.toString()%>',1100,590);  return false;">
                <liferay-ui:message key="WEBHOOK_STATUS"/>
            </a>
        </div>
    </alepo-core:div>
	<% } %>
   