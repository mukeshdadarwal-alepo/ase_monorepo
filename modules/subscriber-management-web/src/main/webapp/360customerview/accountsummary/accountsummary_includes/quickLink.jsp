<%
	boolean isActive = false;
	Subscriber quickSubscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	isActive = quickSubscriberObj.hasFreezePolicy();
	request.setAttribute("isActive", isActive);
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
<alepo-core:div class="card">
<div class="panel panel-primary panel-color">
  <div class="panel-heading">
  
  	<alepo-core:div class="row" dependson="changePassword" >
		<div class="col-lg-12 pt-2">
			<a href="javascript:;;" class="quickLinkChangePassword" id="quickLinkChangePasswordURL" 
			onClick="modalPopup('<liferay-ui:message key="CHANGE" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/changepassword.jsp',500,550); return false;">
			<liferay-ui:message key="CHANGE_PASSWORD" />
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="changePassword">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="sendSms">
		<div class="col-lg-12">
			<a href="javascript:;;"  class="quickLinkSendSms" id="quickLinkSendSmsURL" 
			onClick="modalPopup('<liferay-ui:message key="SEND_SMS_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/accountsummary_includes/confirmsms.jsp',420,350); return false;">
			<liferay-ui:message key="SEND_SMS_PASSWORD" />
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="sendSms">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="viewPassword">
		<div class="col-lg-12">
			<a href="javascript:;;"  class="quickLinkViewPassword" id="quickLinkViewPasswordURL" 
			onClick="modalPopup('<liferay-ui:message key="VIEW_PASSWORD" />','${openPageUrl}&mvcPath=/360customerview/accountsummary/viewpassword.jsp',400,300); return false;">
			<liferay-ui:message key="VIEW_PASSWORD" />
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="viewPassword">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="block">
		<div class="col-lg-12">
			<c:choose>
				<c:when test="${cusPojo.subscriber.state ne 'FINALIZED'}">
					<c:choose>
						<c:when test="${not empty cusPojo.subscriber.accountStatusDate && cusPojo.subscriber.accountStatus eq 6}">
							<a href="javascript:;;" id="quickLinkUnBlockURL" onclick='confirmUnBlockDialog("UnBlock",450,300);'>
								<liferay-ui:message key="UNBLOCK" />
							</a> 
						</c:when>
						<c:otherwise>
							<a href="javascript:;;" id="quickLinkBlockURL" onclick='confirmBlockDialog("Block",450,300);' >
								<liferay-ui:message key="BLOCK" />
							</a> 
						</c:otherwise>
					</c:choose>
				</c:when>
			</c:choose>	
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="block">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<c:if test="${isActive eq 'true'}">
		<alepo-core:div class="row" dependson="freeze">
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
		<alepo-core:div class="row" dependson="freeze">
			<div class="col-lg-12">
				<hr>
			</div>
		</alepo-core:div>
	</c:if>
	
	<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'FINALIZED' }">
		<alepo-core:div class="row" dependson="finalizeUser" >
			<div class="col-lg-12">
				<a href="javascript:;;" id="quickLinkFinalizeUserURL" class="quickLinkFinalize" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp',550,300); return false;">				
				<liferay-ui:message key="FINALISE_USER" /></a>
			</div>
		</alepo-core:div>	
		<alepo-core:div class="row" dependson="finalizeUser">
			<div class="col-lg-12">
				<hr>
			</div>
		</alepo-core:div>
	</c:if>
	
	<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'FINALIZED' && cusPojo.subscriber.state ne 'EXPIRED' && cusPojo.subscriber.state ne 'INACTIVE' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED' }">
		<alepo-core:div class="row" dependson="finalizeUserEop">
			<div class="col-lg-12">
					<a href="javascript:;;" id="quickLinkFinalizeUserEndOfPeriodURL" onClick="modalPopup('<liferay-ui:message key="FINALISEUSER_EOP" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/finalizeUser.jsp&endPeriod=true',550,300); return false;">
					<liferay-ui:message key="FINALISEUSER_EOP" /></a>
			</div>
		</alepo-core:div>
		<alepo-core:div class="row" dependson="finalizeUserEop">
			<div class="col-lg-12">
				<hr>
			</div>
		</alepo-core:div>
	</c:if>	
	<c:if test="${cusPojo.subscriberDetail.mbrUserIndex eq 0 && cusPojo.subscriber.accountStatus ne 6 || cusPojo.subscriberDetail.paymentResponsible eq 'true'}">
		<alepo-core:div class="row" dependson="postPayment">
			<div class="col-lg-12">
	    		<alepo-core:div  class="menu-link postPaymentURL" dependson="postPaymentURL">
	    			<a href="javascript:;;" class="quickLinkPostPayment" onClick="modalPopup('<liferay-ui:message key="POST_PAYMENT" />', '<%=postPaymentURL%>',900,700);  return false;	">
						<liferay-ui:message key="POSTPAYMENTS"/>
					</a> 
				</alepo-core:div>
			</div>
		</alepo-core:div>
		<alepo-core:div class="row" dependson="postPayment">
			<div class="col-lg-12">
				<hr>
			</div>
		</alepo-core:div>
	</c:if>
	
	<alepo-core:div class="row" dependson="viewInvoice">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewInvoices" onClick="modalPopup('<liferay-ui:message key="VIEW_INVOICES" />', '<%=viewInvoiceURL%>',1000,700);  return false;	">
			<liferay-ui:message key="CUSTOMER_VIEWINVOICES" /></a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="viewInvoice">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="viewPayment">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewPayments" onClick="modalPopup('<liferay-ui:message key="VIEW_PAYMENTS" />', '<%=viewPaymentURL%>',1000,700);  return false;	">
				<liferay-ui:message key="CUSTOMER_VIEWPAYMENTS" />
			</a> 
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="viewPayment">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="viewTransactions">
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkViewTransactions" onClick="modalPopup('<liferay-ui:message key="VIEW_TRANSACTIONS" />', '<%=viewTransactionsURL%>',1000,700);  return false;	">
				<liferay-ui:message key="CUSTOMER_TOTALTRANSACTION" />
			</a> 
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="viewTransactions">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<c:if test="${ cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED' }">
		<alepo-core:div class="row" dependson="manualBillingInfo">
			<div class="col-lg-12">
				<a href="javascript:;;" class="quickLinkBalanceAdjustment" onClick="modalPopup('<liferay-ui:message key="MANUAL_BILLING_INFORMATION" />', '<%=balanceAdjustment%>',750,550);  return false;	">
					<liferay-ui:message key="MANUAL_BILLING_INFORMATION"/>
				</a>
			</div>
		</alepo-core:div>
		<alepo-core:div class="row" dependson="manualBillingInfo">
			<div class="col-lg-12">
				<hr>
			</div>
		</alepo-core:div>
	</c:if>
	<alepo-core:div class="row" dependson="changeProduct" >
		<div class="col-lg-12">
			<a href="javascript:;;" class="quickLinkChangeProduct" onClick="modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />', '<%=changePlanURL%>',750,600);  return false;	">
			<liferay-ui:message key="NOW" /> 
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="changeProduct" >
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="changePlanEOP" >
		<div class="col-lg-12">
			<a href="javascript:;;"id="quickLinkChangePlanEOP" onClick="modalPopup('<liferay-ui:message key="CHANGE_PLAN_EOP" />', '<%=changeEOP_URL%>',750,500);  return false;	">
				<liferay-ui:message key="END_OF_PERIOD" />
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="changePlanEOP">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	<c:if test="${not cusPojo.subscriber.isPrepaid && cusPojo.subscriber.state ne 'ACTIVE'}">
	<alepo-core:div class="row" dependson="manualRenew" >
		<div class="col-lg-12">
			<a href="javascript:;;" onClick="modalPopup('<liferay-ui:message key="MANUAL_RENEW" />', '${openPageUrl}&mvcPath=/360customerview/accountsummary/manualRenew.jsp&CMD=manualrenew&autoRenew=1', 500, 450); return false;">
			<liferay-ui:message key="MANUAL_RENEW" />
			</a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="manualRenew">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	</c:if>
	<c:if test="${cusPojo.subscriber.state ne 'FINALIZED' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED'  && cusPojo.subscriber.state ne 'INACTIVE' }"  >
		<c:if test="${cusPojo.isRewardPointPolicyDefine }" >
			<alepo-core:div class="row" dependson="rewardPointRedem">
				<div class="col-lg-12">
				<a href="javascript:;;" class="quickLinkRewardPointRedem" onClick="modalPopup('<liferay-ui:message key="REWARD_POINT_REDEEM" />', '<%=rewardPointRedeemURL%>',750,700);  return false;	">
						<liferay-ui:message key="REWARD_POINT_REDEEM"/>
					</a>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row" dependson="rewardPointRedem">
				<div class="col-lg-12">
					<hr>
				</div>
			</alepo-core:div>
		</c:if>
	</c:if>
	
	<c:if test="${isAlepoPCRFDeployed}">
		<c:if test="${not cusPojo.subscriber.isPrepaid && isMBR && cusPojo.subscriber.state eq 'ACTIVE'}">
			<alepo-core:div class="row" dependson="manageSharing">
				<div class="col-lg-12">
					<a href="javascript:;;" id="manageSharing" onClick="modalPopup('<liferay-ui:message key="MANAGE_SHARING" />', '<%=manageSharingURL%>',750,700);  return false;	">
						<liferay-ui:message key="MANAGE_SHARING" />
					</a>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row" dependson="manageSharing">
				<div class="col-lg-12">
					<hr>
				</div>
			</alepo-core:div>
		</c:if>
	</c:if>
	
	<alepo-core:div class="row"  dependson="rewardPointStatement">
		<div class="col-lg-12 pb-2">
			<a href="javascript:;;" class="quickLinkRewardPointStatement" onClick="modalPopup('<liferay-ui:message key="REWARD_POINT_STATEMENT" />', '<%=rewardPointStatementURL%>',750,500);  return false;	">
				<liferay-ui:message key="REWARD_POINT_STATEMENT"/>
			</a>
		</div>
	</alepo-core:div>
  </div>
</div>
</alepo-core:div>