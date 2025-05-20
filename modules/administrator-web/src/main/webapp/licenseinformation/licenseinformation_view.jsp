<%@page import="java.text.SimpleDateFormat"%>
<%@ include file="../init.jsp"%>
<%@page import="net.padlocksoftware.padlock.license.License"%>
<%@page import="com.alepo.se.workflow.license.LicenseValidator"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="org.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<% 
    String simpleDateFormat = ConfUtil.get("admin.date.format");
    SimpleDateFormat dateFormat = new SimpleDateFormat(simpleDateFormat);
    License license = null;
    boolean isExternalLicenseServer = GetterUtil.getBoolean(PropsUtil.get("license.server.enabled"), false);
    JSONObject licenseobj = null;
	if (isExternalLicenseServer) {
		licenseobj = LicenseValidator.getInstance().getExternalLicenseObject();
	} else {
		license = LicenseValidator.getInstance().getLicenseObject();
	}
		
    if(license!=null){
%>		

<div class="card lic-popup lic-card-margin">
	<div class="alepo-card-header"><liferay-ui:message key="SERVER_INFORMATION" /></div>
	<div class="alepo-card-body">
		<div class="row p-2">
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_TO"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic"><%=(license.getLicensedTo() != null) ? license.getLicensedTo()  : "--" %></label>
			</div>
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_NUMBER"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic">
				<%=license.getLicenseNumber()%>
					&nbsp;
					<%
					PortletURL licenseDetailURL = renderResponse.createRenderURL();
					licenseDetailURL.setParameter("mvcPath", "/licenseinformation/license_details.jsp");
					licenseDetailURL.setParameter("CMD", "license_details");
					licenseDetailURL.setWindowState(LiferayWindowState.POP_UP);
					%>
				</label>
			</div>
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_PERIOD"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic">
				<%=dateFormat.format(license.getStartDate() ) + " To "%>  
				<%= (license.getExpirationDate() != null) ? dateFormat.format(license.getExpirationDate() ) : "Perpetual"%>
				</label>
			</div>
			<br>
			<br>
			<br>
			<div class="col-md-12">
				<div style="font-weight: normal;"><%=LicenseValidator.getInstance().getLicenseState() %></div>
			</div>
			<br>
			<br>
			<br>
			<div class="col-md-12  d-flex flex-row border-top card-border-color justify-content-center mx-0 pt-2">
				<a href="javascript: modalPopup('<liferay-ui:message key="SERVER_INFORMATION" />', '<%=licenseDetailURL.toString()%>',600);"><liferay-ui:message key="SHOW_LICENSE_INFORMATION" /></a>
			</div>
		</div>
	</div>
</div>
<%}else if (licenseobj!=null){	 
%>
<div class="card lic-popup lic-card-margin">
	<div class="alepo-card-header"><liferay-ui:message key="SERVER_INFORMATION" /></div>
	<div class="alepo-card-body">
		<div class="row p-2">
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_TO"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic"><%=(licenseobj.get("licensedTo").toString() != null) ? licenseobj.get("licensedTo").toString()  : "--" %></label>
			</div>
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_NUMBER"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic">
				<%=licenseobj.get("licenseNumber").toString()%>
					&nbsp;
					<%
					PortletURL licenseDetailURL = renderResponse.createRenderURL();
					licenseDetailURL.setParameter("mvcPath", "/licenseinformation/license_details.jsp");
					licenseDetailURL.setParameter("CMD", "license_details");
					licenseDetailURL.setWindowState(LiferayWindowState.POP_UP);
					%>
				</label>
			</div>
			<div class="col-md-12">
				<label class="text-font-a2a2a2"><liferay-ui:message key="LICENSE_PERIOD"/></label>
			</div>
			<div class="col-md-12">
				<label class="font-size-lic">
		
				<% 
					String startDate = licenseobj.get("startDate").toString();
					String expirationDate = licenseobj.get("expirationDate").toString();
					SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
				%>
				<%=dateFormat.format(format.parse(startDate)) + " To "%>  
				<%= (expirationDate != null) ? dateFormat.format(format.parse(expirationDate)) : "Perpetual"%>
				</label>
			</div>
			<br>
			<br>
			<br>
			<div class="col-md-12">
				<div style="font-weight: normal;"><%=LicenseValidator.getInstance().getLicenseState() %></div>
			</div>
			<br>
			<br>
			<br>
			<div class="col-md-12  d-flex flex-row border-top card-border-color justify-content-center mx-0 pt-2">
				<a href="javascript: modalPopup('<liferay-ui:message key="SERVER_INFORMATION" />', '<%=licenseDetailURL.toString()%>',600);"><liferay-ui:message key="SHOW_LICENSE_INFORMATION" /></a>
			</div>
		</div>
	</div>
</div>
<%} 
else if(licenseobj==null && license==null && isExternalLicenseServer){%>
	 <div class="col-md-12">
				<div style="font-weight: normal;"><font color='red'>Unable to connect License Server</font></div>
			</div>
<%}%> 
<style>

#portlet_licenseinformation_WAR_administrator fieldset {
  height : 215px
}
</style>
