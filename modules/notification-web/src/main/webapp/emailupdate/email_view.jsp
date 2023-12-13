<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp" %>
<%
	//added ajax specific code
	String strutsActionPath = "/notify/email_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	actionURL.setParameter("CMD", "updateEmail");
%>
<script>
	$(document).ready(function(){
		makeAjaxSubmit("email-fm",false,false);		
	});
</script>	

<div class="card">
<form id="email-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="configure-the-mail-server-settings" /></h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="incoming-pop-server" /></label>
				</div>
				<div class="row">
					<alepo-core:input class="lfr-input-text noSpecialChar" name="<portlet:namespace />pop3Host" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_POP3_HOST) %>"></alepo-core:input>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="incoming-port" /></label>
				</div>
				<div class="row">
					<alepo-core:input class="lfr-input-text noSpecialChar" name="<portlet:namespace />pop3Port" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_POP3_PORT) %>"></alepo-core:input>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="user-name" /></label>
				</div>
				<div class="row">
					<input class="lfr-input-text" name="<portlet:namespace />pop3User" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER) %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="password" /></label>
				</div>
				<div class="row">
					<input class="lfr-input-text" name="<portlet:namespace />pop3Password" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PASSWORD) %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<liferay-ui:input-checkbox param="pop3Secure" defaultValue='<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_STORE_PROTOCOL).equals("pop3s") %>' />
					<label><liferay-ui:message key="use-a-secure-network-connection" /></label>
				</div>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="outgoing-smtp-server" /><font color="red"> *</font></label>
				</div>
				<div class="row">
					<alepo-core:input class="lfr-input-text noSpecialChar required" name="<portlet:namespace />smtpHost" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_HOST) %>"></alepo-core:input>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="outgoing-port" /><font color="red"> *</font></label>
				</div>
				<div class="row">
					<alepo-core:input class="lfr-input-text noSpecialChar required" name="<portlet:namespace />smtpPort" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PORT) %>"></alepo-core:input>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="user-name" /></label>
				</div>
				<div class="row">
					<input class="lfr-input-text" name="<portlet:namespace />smtpUser" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER) %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="password" /></label>
				</div>
				<div class="row">
					<input class="lfr-input-text" name="<portlet:namespace />smtpPassword" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PASSWORD) %>" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<liferay-ui:input-checkbox param="smtpSecure" defaultValue='<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_TRANSPORT_PROTOCOL).equals("smtps") %>' />
					<label><liferay-ui:message key="use-a-secure-network-connection" /></label>
				</div>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-12 pb-2" >
				<label><liferay-ui:message key="manually-specify-additional-javamail-properties-to-override-the-above-configuration" /></label>
			</div>
			<div class="col-md-12 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="advanced-properties" /></label>
				</div>
				<div class="row">
					<textarea class="txtarea_fullpage" name="<portlet:namespace />advancedProperties"><%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_ADVANCED_PROPERTIES, StringPool.BLANK) %></textarea>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
		<input type="submit" value="<liferay-ui:message key="UPDATE" />" class="update-button"/>	
	</div>
</form>
</div>

