<%@ include file="../../../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.security.EncoderAlgoIntf"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%
	String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
	actionURL.setParameter("struts_action", "/ase/customerview_action");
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
	
	
<fieldset>
	<legend><liferay-ui:message key="CUSTOMER_DETAILS_SMS_COMPOSER" /></legend>
	<form id="alepo-sendsms-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
		<table class="taglib-search-iterator" width="90%">
		<%if(mobileNo.isEmpty() && email.isEmpty()) { 
			send = false;
		%>
			<tr >
				<td ><span class='response portlet-msg-error'><liferay-ui:message key="CUSTOMER_DETAILS_NOCONTACT" /></span></td>
			</tr>
		<%} else {
			if(GetterUtil.getInteger(EncoderAlgoIntf.MD5_ALGO)==users.getPasswordEncryptionMethod()){
			%>
			<tr >
				<td ><liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_RESETPASSWORD"/></td>
			</tr>
		<%}else{%>
			<tr >
				<td ><liferay-ui:message key="CUSTOMER_DETAILS_CONFIRM_PASSWORD"/></td>
			</tr>
		<%}}%>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<%if(send) {%>
			<input type="submit" class="update-button" value="<liferay-ui:message key="SEND"/>" />
			<%}%>
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);"/>
		</div>
	</form>
</fieldset>
