<%@ include file="../init.jsp" %>

<%
	String strutsActionPath = "/notify/smppconf_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", SMPPConfiguration.class.getName());	
	
	// Get current company ID from the theme display
	long companyId = themeDisplay.getCompanyId();
	
	// Get or create SMPP configuration for the current company
	SMPPConfiguration smppConfig = null;
	try {
		smppConfig = SMPPConfigurationLocalServiceUtil.getOrCreateSMPPConfigurationByCompanyId(companyId);
		actionURL.setParameter("CMD", "updateSMPPConfiguration");
		actionURL.setParameter("recId", String.valueOf(smppConfig.getRecId()));
	} catch (Exception e) {
		// Log the error
		e.printStackTrace();
	}
%>
<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/js/custom_notification.js"></script>
	
<script type="text/javascript">
	// Ajax function for duplicacy check	
	jQuery(document).ready(function() {		
		makeAjaxSubmit('conf-fm',false,false);
	});
</script> 
<style>
.seperatorClass{
	border-left: 1px groove;
	padding: 10px;
}
select {
    padding: 2px;
    width: 145px;
}
</style>	
	
<div class="card">
<form id="conf-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="SMPP_PARAMETERS" /></h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="SMPP_HOST"/> <font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>host" class="required " size="20" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="TYPE_OF_NUMBER_DEST"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>typeofnumberdest">
									<option value="UNKNOWN">Unknown</option>
									<option value="INTERNATIONAL">International</option>
									<option value="NATIONAL">National</option>
									<option value="NETWORK_SPECIFIC">Network Specific</option>
									<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
									<option value="ALPHANUMERIC">Alphanumeric</option>
									<option value="ABBREVIATED">Abbreviated</option>
								</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="SMPP_PORT"/> <font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" class="required noSpecialChar number" name="<portlet:namespace/>port"  size="20" />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="NUMBERING_PLAN_INDICATOR_DEST"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>planindicatordest">
									<option value="UNKNOWN">Unknown</option>
									<option value="ISDN">ISDN</option>
									<option value="DATA">Data</option>
									<option value="TELEX">Telex</option>
									<option value="LAND_MOBILE">Land Mobile</option>
									<option value="NATIONAL">National</option>
									<option value="PRIVATE">Private</option>
									<option value="ERMES">ERMES</option>
									<option value="INTERNET">Internet</option>
									<option value="WAP">WAP Client Id</option>
								</select>	
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="BIND_SYSTEM_TYPE"/><font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" class="required" name="<portlet:namespace/>systemtype"  size="20"  />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="ESM_CLASS"/> <font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="text" class="required" name="<portlet:namespace/>esmclass"  size="20"  />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="TYPE_OF_NUMBER_BIND"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>typeofnumberbind">
									<option value="UNKNOWN">Unknown</option>
									<option value="INTERNATIONAL">International</option>
									<option value="NATIONAL">National</option>
									<option value="NETWORK_SPECIFIC">Network Specific</option>
									<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
									<option value="ALPHANUMERIC">Alphanumeric</option>
									<option value="ABBREVIATED">Abbreviated</option>
								</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="TYPE_OF_NUMBER_SOURCE"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>typeofnumbersource">
								<option value="UNKNOWN">Unknown</option>
								<option value="INTERNATIONAL">International</option>
								<option value="NATIONAL">National</option>
								<option value="NETWORK_SPECIFIC">Network Specific</option>
								<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
								<option value="ALPHANUMERIC">Alphanumeric</option>
								<option value="ABBREVIATED">Abbreviated</option>
								</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
				<label><liferay-ui:message key="NUMBERING_PLAN_INDICATOR_BIND"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>planindicatorbind">
								<option value="UNKNOWN">Unknown</option>
								<option value="ISDN">ISDN</option>
								<option value="DATA">Data</option>
								<option value="TELEX">Telex</option>
								<option value="LAND_MOBILE">Land Mobile</option>
								<option value="NATIONAL">National</option>
								<option value="PRIVATE">Private</option>
								<option value="ERMES">ERMES</option>
								<option value="INTERNET">Internet</option>
								<option value="WAP">WAP Client Id</option>
								</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="PLAN_INDICATOR_SOURCE"/></label>
				</div>
				<div class="row">
					<select name="<portlet:namespace/>planindicatorsource">
									<option value="UNKNOWN">Unknown</option>
									<option value="ISDN">ISDN</option>
									<option value="DATA">Data</option>
									<option value="TELEX">Telex</option>
									<option value="LAND_MOBILE">Land Mobile</option>
									<option value="NATIONAL">National</option>
									<option value="PRIVATE">Private</option>
									<option value="ERMES">ERMES</option>
									<option value="INTERNET">Internet</option>
									<option value="WAP">WAP Client Id</option>
								</select>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="SERVICE_TYPE"/></label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>servicetype"  size="20"  />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="SOURCE_ADDRESS"/></label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>sourceaddress"  size="20"  />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="SYSTEMID"/> <font color="red">*</font></label> 
				</div>
				<div class="row">
					<input type="text" class="required" name="<portlet:namespace/>systemid"  size="20"  />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="PASSWORD"/> <font color="red">*</font></label>
				</div>
				<div class="row">
					<input type="password" class="required" name="<portlet:namespace/>password"  size="20"/>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer mx-2">
			<button class="update-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
			</button>	
			<input type="hidden" name="<portlet:namespace/>recId" value="<%= smppConfig != null ? smppConfig.getRecId() : "" %>" />
			<input type="hidden" name="<portlet:namespace/>companyId" value="<%= companyId %>" />
	</div>
</form>
</div>
	

<%
	if(smppConfig != null){
%>
<script>
	jQuery(document).ready(function(){
		jQuery("input[name=<portlet:namespace/>host]").val('<%=smppConfig.getHost()%>');	
		jQuery("input[name=<portlet:namespace/>port]").val('<%=smppConfig.getPort()%>');	
		jQuery("input[name=<portlet:namespace/>systemtype]").val('<%=smppConfig.getSystemtype()%>');		
		jQuery("select[name=<portlet:namespace/>typeofnumberbind]").val('<%=smppConfig.getTypeofnumberbind()%>');
		jQuery("select[name=<portlet:namespace/>planindicatorbind]").val('<%=smppConfig.getPlanindicatorbind()%>');
		jQuery("input[name=<portlet:namespace/>servicetype]").val('<%=smppConfig.getServicetype()%>');
		jQuery("select[name=<portlet:namespace/>typeofnumberdest]").val('<%=smppConfig.getTypeofnumberdest()%>');
		jQuery("select[name=<portlet:namespace/>planindicatordest]").val('<%=smppConfig.getPlanindicatordest()%>');
		jQuery("select[name=<portlet:namespace/>typeofnumbersource]").val('<%=smppConfig.getTypeofnumbersource()%>');
		jQuery("select[name=<portlet:namespace/>planindicatorsource]").val('<%=smppConfig.getPlanindicatorsource()%>');
		jQuery("input[name=<portlet:namespace/>sourceaddress]").val('<%=smppConfig.getSourceaddress()%>');
		jQuery("input[name=<portlet:namespace/>esmclass]").val('<%=smppConfig.getEsmclass()%>');
		jQuery("input[name=<portlet:namespace/>systemid]").val('<%=smppConfig.getSystemid()%>');
		jQuery("input[name=<portlet:namespace/>password]").val('<%=smppConfig.getPassword()%>');
		
	});
</script>
<% 
	}%>
