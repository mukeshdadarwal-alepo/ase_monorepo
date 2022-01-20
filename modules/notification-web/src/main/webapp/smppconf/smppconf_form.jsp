<%@page import="com.alepo.product.ase.service.SMPPConfigurationLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.SMPPConfiguration"%>

<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>

<%
	String strutsActionPath = "/notify/smppconf_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", SMPPConfiguration.class.getName());	
	actionURL.setParameter("CMD", "updateSMPPConfiguration");
%>
<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/html/js/custom_notification.js"></script>
	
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
	<form id="conf-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<table class="taglib-search-iterator" width="80%">
			<tr>
				<td >	
					<table class="taglib-search-iterator">
						<tr>
							<td width="25%"><label><liferay-ui:message key="SMPP_HOST"/> <font color="red">*</font></label> </td>
							<td width="25%"><input type="text" name="<portlet:namespace/>host" class="required" size="20"  /></td>
							
							<td width="25%"><label><liferay-ui:message key="TYPE_OF_NUMBER_DEST"/></label></td>
							<td width="25%">
								<select name="<portlet:namespace/>typeofnumberdest">
									<option value="UNKNOWN">Unknown</option>
									<option value="INTERNATIONAL">International</option>
									<option value="NATIONAL">National</option>
									<option value="NETWORK_SPECIFIC">Network Specific</option>
									<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
									<option value="ALPHANUMERIC">Alphanumeric</option>
									<option value="ABBREVIATED">Abbreviated</option>
								</select>
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="SMPP_PORT"/> <font color="red">*</font></label> </td>
							<td><input type="text" class="required" name="<portlet:namespace/>port"  size="20"  /></td>
							
							<td><label><liferay-ui:message key="NUMBERING_PLAN_INDICATOR_DEST"/></label></td>
							<td>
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
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="BIND_SYSTEM_TYPE"/><font color="red">*</font></label></td>
							<td><input type="text" class="required" name="<portlet:namespace/>systemtype"  size="20"  /></td>
							
							<td><label><liferay-ui:message key="ESM_CLASS"/> <font color="red">*</font></label> </td>
							<td><input type="text" class="required" name="<portlet:namespace/>esmclass"  size="20"  /></td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="TYPE_OF_NUMBER_BIND"/></label></td>
							<td>
								<select name="<portlet:namespace/>typeofnumberbind">
									<option value="UNKNOWN">Unknown</option>
									<option value="INTERNATIONAL">International</option>
									<option value="NATIONAL">National</option>
									<option value="NETWORK_SPECIFIC">Network Specific</option>
									<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
									<option value="ALPHANUMERIC">Alphanumeric</option>
									<option value="ABBREVIATED">Abbreviated</option>
								</select>
							</td>
							
							<td><label><liferay-ui:message key="TYPE_OF_NUMBER_SOURCE"/></label></td>
							<td>
								<select name="<portlet:namespace/>typeofnumbersource">
								<option value="UNKNOWN">Unknown</option>
								<option value="INTERNATIONAL">International</option>
								<option value="NATIONAL">National</option>
								<option value="NETWORK_SPECIFIC">Network Specific</option>
								<option value="SUBSCRIBER_NUMBER">Subscriber Number</option>
								<option value="ALPHANUMERIC">Alphanumeric</option>
								<option value="ABBREVIATED">Abbreviated</option>
								</select>
							</td>
						</tr>
						<tr>
							<td><label><liferay-ui:message key="NUMBERING_PLAN_INDICATOR_BIND"/></label></td>
							<td>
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
							</td>
							
							<td><label><liferay-ui:message key="PLAN_INDICATOR_SOURCE"/></label></td>
							<td>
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
							</td>	
						</tr>		
						<tr>
							<td><label><liferay-ui:message key="SERVICE_TYPE"/></label> </td>
							<td><input type="text" name="<portlet:namespace/>servicetype"  size="20"  /></td>
						</tr>		
						<tr>
							<td><label><liferay-ui:message key="SYSTEMID"/> <font color="red">*</font></label> </td>
							<td><input type="text" class="required" name="<portlet:namespace/>systemid"  size="20"  /></td>
							
							<td colspan="2"></td>
						</tr>	
						<tr>
							<td><label><liferay-ui:message key="PASSWORD"/> <font color="red">*</font></label> </td>
							<td><input type="password" class="required" name="<portlet:namespace/>password"  size="20"  style="width: 200px;"/></td>
							
							<td colspan="2"></td>
						</tr>						
					</table>
				</td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input class="update-button" type="submit" value="<liferay-ui:message key="UPDATE"/>" />	
			<input type="hidden" name="<portlet:namespace/>recId" value="1" />
		</div> 
	</form>
<%
	try{
	SMPPConfiguration conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(1);
%>
<script>
	jQuery(document).ready(function(){
		jQuery("input[name=<portlet:namespace/>host]").val('<%=conf.getHost()%>');	
		jQuery("input[name=<portlet:namespace/>port]").val('<%=conf.getPort()%>');	
		jQuery("input[name=<portlet:namespace/>systemtype]").val('<%=conf.getSystemtype()%>');		
		jQuery("select[name=<portlet:namespace/>typeofnumberbind]").val('<%=conf.getTypeofnumberbind()%>');
		jQuery("select[name=<portlet:namespace/>planindicatorbind]").val('<%=conf.getPlanindicatorbind()%>');
		jQuery("input[name=<portlet:namespace/>servicetype]").val('<%=conf.getServicetype()%>');
		jQuery("select[name=<portlet:namespace/>typeofnumberdest]").val('<%=conf.getTypeofnumberdest()%>');
		jQuery("select[name=<portlet:namespace/>planindicatordest]").val('<%=conf.getPlanindicatordest()%>');
		jQuery("select[name=<portlet:namespace/>typeofnumbersource]").val('<%=conf.getTypeofnumbersource()%>');
		jQuery("select[name=<portlet:namespace/>planindicatorsource]").val('<%=conf.getPlanindicatorsource()%>');
		jQuery("input[name=<portlet:namespace/>sourceaddress]").val('<%=conf.getSourceaddress()%>');
		jQuery("input[name=<portlet:namespace/>esmclass]").val('<%=conf.getEsmclass()%>');
		jQuery("input[name=<portlet:namespace/>systemid]").val('<%=conf.getSystemid()%>');
		jQuery("input[name=<portlet:namespace/>password]").val('<%=conf.getPassword()%>');
		
	});
</script>
<% }catch(Exception ex){}%>
