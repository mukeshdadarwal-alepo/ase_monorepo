<%@page import="java.text.SimpleDateFormat"%>
<%@ include file="../init.jsp"%>
<%@page import="net.padlocksoftware.padlock.license.License"%>
<%@page import="com.alepo.se.workflow.license.LicenseValidator"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<% 
    String simpleDateFormat = ConfUtil.get("admin.date.format");
    SimpleDateFormat dateFormat = new SimpleDateFormat(simpleDateFormat);
    License license = LicenseValidator.getInstance().getLicenseObject();
    
    if(license!=null){
%>		
<fieldset class="info crudform">
		<legend><liferay-ui:message key="SERVER_INFORMATION" /></legend>
			
		<table class="taglib-search-iterator">
			<tr>
				<td><label><liferay-ui:message key="LICENSE_TO"/></label></td>
				<td><%=(license.getLicensedTo() != null) ? license.getLicensedTo()  : "--" %></td>
			</tr>
			<tr>
				<td><label><liferay-ui:message key="LICENSE_NUMBER"/></label></td>
				<td>
					<%=license.getLicenseNumber()%>
					&nbsp;
					<%
					PortletURL licenseDetailURL = renderResponse.createRenderURL();
					licenseDetailURL.setParameter("mvcPath", "/licenseinformation/license_details.jsp");
					licenseDetailURL.setParameter("CMD", "license_details");
					licenseDetailURL.setWindowState(LiferayWindowState.POP_UP);
					%>
					<a href="javascript: modalPopup('<liferay-ui:message key="SERVER_INFORMATION" />', '<%=licenseDetailURL.toString()%>',600);">(<liferay-ui:message key="SHOW_LICENSE_INFORMATION" />)</a>
					
				</td>
			</tr>
			<tr>
				<td><label><liferay-ui:message key="LICENSE_PERIOD"/></label></td>
				<td><%=dateFormat.format(license.getStartDate() ) + " To "%>  
				<%= (license.getExpirationDate() != null) ? dateFormat.format(license.getExpirationDate() ) : "Perpetual"%>
				</td>
			</tr>
			<tr>
				<td colspan="2" nowrap="nowrap"><div style="font-weight: normal;"><%=LicenseValidator.getInstance().getLicenseState() %></div></td>
			</tr>
		</table>
	</fieldset>
<%}%>
<style>
#portlet_licenseinformation_WAR_administrator fieldset {
  height : 215px
}
</style>
