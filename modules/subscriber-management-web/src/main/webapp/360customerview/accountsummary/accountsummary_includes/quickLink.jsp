
<style>
div .panel-primary a{
	color:white;
}
</style>

<%
	boolean isActive = false;
	Subscriber quickSubscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	isActive = quickSubscriberObj.hasFreezePolicy();
	request.setAttribute("isActive", isActive);
%>
<div class="panel panel-primary">
  <div class="panel-heading" style="background-color:#0080C0; padding: 5px 10px;">
  
  	<alepo-core:div class="row" dependson="changePassword" >
		<div class="col-lg-12">
			<a href="javascript: void(0);" class="quickLinkChangePassword" id="quickLinkChangePasswordURL" 
			onClick="modalPopup('<liferay-ui:message key="CHANGE" />', '${openPageUrl}&CMD=changePassword');">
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
			<a href="javascript: void(0);"  class="quickLinkSendSms" id="quickLinkSendSmsURL" 
			onClick="modalPopup('<liferay-ui:message key="SEND_SMS_PASSWORD" />', '${openPageUrl}&CMD=smspassword');">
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
			<a href="javascript: void(0);"  class="quickLinkViewPassword" id="quickLinkViewPasswordURL" 
			onClick="modalPopup('<liferay-ui:message key="VIEW_PASSWORD" />', '${openPageUrl}&CMD=viewPassword');">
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
							<a href="javascript: void(0);" id="quickLinkUnBlockURL" onclick='confirmUnBlockDialog("UnBlock");'>
								<liferay-ui:message key="UNBLOCK" />
							</a> 
						</c:when>
						<c:otherwise>
							<a href="javascript: void(0);" id="quickLinkBlockURL" onclick='confirmBlockDialog("Block");' >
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
						<a href="javascript: void(0);" id="unFreezeURL" onclick='confirmUnFreezeDialog("Unfreeze");'><liferay-ui:message key="UNFREEZE_ACCOUNT" /></a> 
					</c:when>
					<c:otherwise>
						<a href="javascript: void(0);" id="freezeURL" onclick='confirmFreezeDialog("Freeze");' ><liferay-ui:message key="FREEZE_ACCOUNT" /></a> 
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
				<a href="javascript: void(0);" id="quickLinkFinalizeUserURL" class="quickLinkFinalize" onClick="modalPopup('<liferay-ui:message key="FINALISE_USER" />', '${openPageUrl}&CMD=finalizeUser');"><liferay-ui:message key="FINALISE_USER" /></a>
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
					<a href="javascript: void(0);" id="quickLinkFinalizeUserEndOfPeriodURL" onClick="modalPopup('<liferay-ui:message key="FINALISEUSER_EOP" />', '${openPageUrl}&CMD=finalizeUser&endPeriod=true');"  ><liferay-ui:message key="FINALISEUSER_EOP" /></a>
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
					<a href="javascript: void(0);" class="quickLinkPostPayment" onClick="modalPopup('<liferay-ui:message key="POST_PAYMENT"/>', '${postPaymentURL}');  return false;">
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
			<a href="javascript: void(0);" class="quickLinkViewInvoices" onClick="modalPopup('<liferay-ui:message key="VIEW_INVOICES"/>', '${viewInvoiceURL}');" ><liferay-ui:message key="CUSTOMER_VIEWINVOICES" /></a>
		</div>
	</alepo-core:div>
	<alepo-core:div class="row" dependson="viewInvoice">
		<div class="col-lg-12">
			<hr>
		</div>
	</alepo-core:div>
	
	<alepo-core:div class="row" dependson="viewPayment">
		<div class="col-lg-12">
			<a href="javascript: void(0);" class="menu-link quickLinkViewPayments" onClick="modalPopup('<liferay-ui:message key="VIEW_PAYMENTS"/>', '${viewPaymentURL}');" >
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
			<a href="javascript: void(0);" class="menu-link quickLinkViewTransactions" onClick="modalPopup('<liferay-ui:message key="VIEW_TRANSACTIONS"/>', '${viewTransactionsURL}');" >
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
				<a href="javascript: void(0);" class="quickLinkBalanceAdjustment" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="MANUAL_BILLING_INFORMATION"/>_"/>', '${balanceAdjustment}');  return false;">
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
			<a href="javascript: void(0);" class="quickLinkChangeProduct" onClick="modalPopup('<liferay-ui:message key="CHANGE_PRODUCT" />', '${changePlanURL}');  return false;	">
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
			<a href="javascript: void(0);" id="quickLinkChangePlanEOP" onClick="modalPopup('<liferay-ui:message key="CHANGE_PLAN_EOP" />', '${changeEOP_URL}');" >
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
			<a href="javascript: void(0);" onClick="modalPopup('<liferay-ui:message key="MANUAL_RENEW" />', '${openPageUrl}&CMD=manualrenew&autoRenew=1');">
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
	<c:if test="${cusPojo.subscriber.state ne 'FINALISED' && cusPojo.subscriber.state ne 'BLOCKED' && cusPojo.subscriber.state ne 'UNAPPROVED'  && cusPojo.subscriber.state ne 'INACTIVE' }"  >
		<c:if test="${cusPojo.isRewardPointPolicyDefine }" >
			<alepo-core:div class="row" dependson="rewardPointRedem">
				<div class="col-lg-12">
					<a href="javascript: void(0);" class="quickLinkRewardPointRedem" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="REWARD_POINT_REDEEM"/>_"/>', '${rewardPointRedeemURL}');  return false;">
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
					<a href="javascript: void(0);" id="manageSharing" onClick="modalPopup('<liferay-ui:message key="MANAGE_SHARING" />', '${manageSharingURL}');">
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
		<div class="col-lg-12">
			<a href="javascript: void(0);"  class="quickLinkRewardPointStatement" onClick="modalPopup('<liferay-ui:message key="<LIFERAY-UI:MESSAGE_KEY="REWARD_POINT_STATEMENT"/>_"/>', '${rewardPointStatementURL}');  return false;">
				<liferay-ui:message key="REWARD_POINT_STATEMENT"/>
			</a>
		</div>
	</alepo-core:div>
  </div>
</div>