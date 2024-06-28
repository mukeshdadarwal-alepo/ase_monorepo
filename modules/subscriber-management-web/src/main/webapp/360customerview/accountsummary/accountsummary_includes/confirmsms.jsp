<%@page import="com.alepo.se.administrator.security.EncoderAlgoIntf"%>
<%@ include file="../../../init.jsp"%>







<%
	String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
	
	actionURL.setParameter("CMD", "sendPassword");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	actionURL.setParameter("subscriberId",users.getSubscriberId());
	boolean send = true;
	String mobileNo = "";
	String email = "";
	if(recId!=null && !recId.trim().equals("")){
			SubscriberDetail details = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
			if(details.getMobile()!=null && !details.getMobile().equals("")){
				mobileNo =details.getMobile();
			}
			email = GetterUtil.getString(details.getEmail());
	}
	if(mobileNo.contains(",")){
		mobileNo = mobileNo.substring(0, mobileNo.lastIndexOf(","));
	}
%>


<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-sendsms-fm', false, false);
});
</script>
	
<alepo-core:div class="container-fluid">
	<form id="alepo-sendsms-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="CUSTOMER_DETAILS_SMS_COMPOSER"/></h4>
		<alepo-core:div class="row px-4 taglib-search-iterator">
		<%if(mobileNo.isEmpty() && email.isEmpty()) { 
			send = false;
		%>
			<alepo-core:div class="row"> 
				<alepo-core:div class="col-md-12 pb-2">
					<span class='response portlet-msg-error'><liferay-ui:message key="CUSTOMER_DETAILS_NOCONTACT" /></span>
				</alepo-core:div>
			</alepo-core:div>
		<%} else {
			if(GetterUtil.getInteger(EncoderAlgoIntf.MD5_ALGO)==users.getPasswordEncryptionMethod()){
			%>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-12 pb-2">
					<liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_RESETPASSWORD"/>
				</alepo-core:div>
			</alepo-core:div>
		<%}else{%>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-12 pb-2">
					<liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_PASSWORD"/>
				</alepo-core:div>
			</alepo-core:div>
		<%}}%>
		</alepo-core:div>

		<alepo-core:div class="actions alepo-card-footer p-2 mx-2">
			<%if(send) {%>
				<button type="submit" class="update-button">
					<i class="fa-solid fa-comment-sms btn-icon"></i> 
					<liferay-ui:message key="SEND"/>
				</button>
			<%}%>
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
			</button>
		</alepo-core:div>
	</form>
</alepo-core:div>