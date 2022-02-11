<%@ include file="../init.jsp"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.workflow.license.LicenseValidator"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="net.padlocksoftware.padlock.license.License"%>
<%@page import="net.padlocksoftware.padlock.license.LicenseImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%
String simpleDateFormat = ConfUtil.get("admin.date.format");
SimpleDateFormat dateFormat = new SimpleDateFormat(simpleDateFormat);
License license = LicenseValidator.getInstance().getLicenseObject();
%>
<div class="container-fluid container-fluid-max-xl">
<fieldset class="crudform">
	<table class="taglib-search-iterator">
		<tr>
			<td><label><liferay-ui:message key="LICENSE_TO"/></label></td>
			<td><%=(license.getLicensedTo() != null) ? license.getLicensedTo()  : "--" %></td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="LICENSE_NUMBER"/></label></td>
			<td><%=license.getLicenseNumber()%></td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="LICENSE_PERIOD"/></label></td>
			<td><%=dateFormat.format(license.getStartDate() ) + " To "%>  
			<%= (license.getExpirationDate() != null) ? dateFormat.format(license.getExpirationDate() ) : "Perpetual"%>
			</td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="HARDWARE_LICENSE"/></label></td>
			<td><%=StringUtils.isEmpty(StringUtils.join(license.getHardwareAddresses(), ",")) ? "Disabled" : "Enabled"%></td>
		</tr>
		<%
		Properties licenseProps =  license.getProperties();
		for(String key : licenseProps.stringPropertyNames()){
		%>
		    <tr>
			<td><label><liferay-ui:message key="<%=key %>"/></label></td>
			<td><%=licenseProps.getProperty(key, "")%></td>
		</tr> 
		<% 
		}
		%>
		<tr>
			<td colspan="2" nowrap="nowrap"><%=LicenseValidator.getInstance().getLicenseState() %></td>
		</tr>
	</table>
	<hr/>
	<div id="actions">
		<input class="cancel-button" TYPE="button"" value="<liferay-ui:message key="CANCEL"/>" onclick="closePopup();"/>
	</div>
</fieldset>
</div>