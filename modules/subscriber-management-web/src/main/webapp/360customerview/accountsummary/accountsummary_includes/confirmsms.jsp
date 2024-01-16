<%@page import="com.alepo.se.administrator.security.EncoderAlgoIntf"%>
<%@ include file="../../../init.jsp"%>







<%
	String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
	actionURL.setParameter("mvcPath", "/ase/customerview_action");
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
	
<!-- 	
<fieldset>
	<legend><label><liferay-ui:message key="CUSTOMER_DETAILS_SMS_COMPOSER" /></label></legend>  -->
	<form id="alepo-sendsms-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
		<alepo-core:div class="row px-4 taglib-search-iterator">
		<%if(mobileNo.isEmpty() && email.isEmpty()) { 
			send = false;
		%>
			<alepo-core:div class="row"> 
				<alepo-core:div class="col-md-6 pb-2">
					<span class='response portlet-msg-error'><liferay-ui:message key="CUSTOMER_DETAILS_NOCONTACT" /></span>
				</alepo-core:div>
			</alepo-core:div>
		<%} else {
			if(GetterUtil.getInteger(EncoderAlgoIntf.MD5_ALGO)==users.getPasswordEncryptionMethod()){
			%>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-6 pb-2">
					<liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_RESETPASSWORD"/>
				</alepo-core:div>
			</alepo-core:div>
		<%}else{%>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-6 pb-2">
					<liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_PASSWORD"/>
				</alepo-core:div>
			</alepo-core:div>
		<%}}%>
		</alepo-core:div>

		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<%if(send) {%>
			<input type="submit" class="update-button" value="<liferay-ui:message key="SEND"/>" />
			<%}%>
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);"/>
		</alepo-core:div>
	</form>
<!--  </fieldset> -->