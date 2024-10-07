<%@ include file="../init.jsp"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.workflow.license.LicenseValidator"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="net.padlocksoftware.padlock.license.License"%>
<%@page import="net.padlocksoftware.padlock.license.LicenseImpl"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="org.json.JSONObject"%>

<%
String simpleDateFormat = ConfUtil.get("admin.date.format");
SimpleDateFormat dateFormat = new SimpleDateFormat(simpleDateFormat);
License license =  null;
boolean isExternalLicenseServer = GetterUtil.getBoolean(PropsUtil.get("license.server.enabled"), false);
JSONObject licenseobj = null;
if (isExternalLicenseServer) {
	licenseobj = LicenseValidator.getInstance().getExternalLicenseObject();
} else {
	license = LicenseValidator.getInstance().getLicenseObject();
}

   if(license!=null){
%>		

<div class="container-fluid taglib-search-iterator">
	<div class="row px-4 ">
		<div class="col-sm-6 pb-1" >
			<label><liferay-ui:message key="LICENSE_TO"/></label>
		</div>
		<div class="col-sm-6 pb-1" >
			<%=(license.getLicensedTo() != null) ? license.getLicensedTo()  : "--" %>
		</div>
	</div>
	<div class="row px-4 ">
		<div class="col-sm-6 pb-1" >
			<label><liferay-ui:message key="LICENSE_PERIOD"/></label>
		</div>
		<div class="col-sm-6 pb-1" >
			<%=dateFormat.format(license.getStartDate() ) + " To "%>  
			<%= (license.getExpirationDate() != null) ? dateFormat.format(license.getExpirationDate() ) : "Perpetual"%>
		</div>
	</div>
	<div class="row px-4 ">
		<div class="col-sm-6 pb-1" >
			<label><liferay-ui:message key="HARDWARE_LICENSE"/></label>
		</div>
		<div class="col-sm-6 pb-1" >
			<%=StringUtils.isEmpty(StringUtils.join(license.getHardwareAddresses(), ",")) ? "Disabled" : "Enabled"%>
		</div>
	</div>
	<%
		Properties licenseProps =  license.getProperties();
		for(String key : licenseProps.stringPropertyNames()){
	%>
	<div class="row px-4 ">
		<div class="col-sm-6 pb-1" >
			<label><liferay-ui:message key="<%=key %>"/></label>
		</div>
		<div class="col-sm-6 pb-1" >
			<%=licenseProps.getProperty(key, "")%>
		</div>
	</div>
	<% 
		}
	%>
<%}else if (licenseobj!=null){	 
%>
   <div class="container-fluid taglib-search-iterator">
	<%
			for(int i = 0; i<licenseobj.names().length(); i++){
	%>
	<div class="row px-4 ">
		<div class="col-sm-6 pb-1" >
			<label><liferay-ui:message key="<%=licenseobj.names().getString(i) %>"/></label>
		</div>
		<div class="col-sm-6 pb-1" >
			<%=licenseobj.get(licenseobj.names().getString(i))%>
		</div>
	</div>
	<% 
		}
	%>
<% 
		}
	%>	
	<div class="row px-4">
		<div class="col-sm-12 pb-1" >
			<%=LicenseValidator.getInstance().getLicenseState() %>
		</div>
	</div>
	<div id="actions alepo-card-footer pt-3 mr-0 pr-0 d-flex flex-row-reverse row border-top pt-2">
		<button class="cancel-button float-right" type="button" onclick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
		</button>
	</div>
</div>
