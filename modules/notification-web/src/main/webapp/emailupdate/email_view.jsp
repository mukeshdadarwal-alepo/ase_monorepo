<%@page import="com.liferay.portal.kernel.util.StringPool"%>
<%@page import="com.liferay.portal.util.PropsKeys"%>
<%@page import="com.liferay.portal.util.PrefsPropsUtil"%>
<%@page import="com.alepo.product.ase.model.EventType"%>

<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<alepo-core:help name="emailSettings-guide"/>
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
		makeAjaxSubmit("variables-fm",false,false);		
	});
</script>	

<form id="variables-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<fieldset>
	<legend><liferay-ui:message key="configure-the-mail-server-settings" /></legend>
	<table class="taglib-search-iterator" width="99%">
				<tr>
					<td width="20%">
						<label><liferay-ui:message key="incoming-pop-server" /></label>
					</td>
					<td width="80%">
						<input class="lfr-input-text" name="<portlet:namespace />pop3Host" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_POP3_HOST) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="incoming-port" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />pop3Port" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_POP3_PORT) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="use-a-secure-network-connection" /></label>
					</td>
					<td>
						<liferay-ui:input-checkbox param="pop3Secure" defaultValue='<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_STORE_PROTOCOL).equals("pop3s") %>' />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="user-name" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />pop3User" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="password" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />pop3Password" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PASSWORD) %>" />
					</td>
				</tr>
				<tr>
					<td colspan="2">
						<hr><br />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="outgoing-smtp-server" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />smtpHost" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_HOST) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="outgoing-port" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />smtpPort" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PORT) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="use-a-secure-network-connection" /></label>
					</td>
					<td>
						<liferay-ui:input-checkbox param="smtpSecure" defaultValue='<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_TRANSPORT_PROTOCOL).equals("smtps") %>' />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="user-name" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />smtpUser" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER) %>" />
					</td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="password" /></label>
					</td>
					<td>
						<input class="lfr-input-text" name="<portlet:namespace />smtpPassword" type="text" value="<%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_SMTP_PASSWORD) %>" />
					</td>
				</tr>
				<tr>
					<td colspan="2"><hr><br><liferay-ui:message key="manually-specify-additional-javamail-properties-to-override-the-above-configuration" /></td>
				</tr>
				<tr>
					<td>
						<label><liferay-ui:message key="advanced-properties" /></label>
					</td>
					<td>
						<textarea name="<portlet:namespace />advancedProperties"><%= PrefsPropsUtil.getString(PropsKeys.MAIL_SESSION_MAIL_ADVANCED_PROPERTIES, StringPool.BLANK) %></textarea>
					</td>
				</tr>
				</table>
	<br/>
	<hr/>
	<br/>
	<div class="actions">
		<input type="submit" value="<liferay-ui:message key="UPDATE" />" class="update-button"/>	
	</div>
			
</form>
	</fieldset>	
