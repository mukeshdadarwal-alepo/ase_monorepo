<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="com.alepo.se.extension.model.SystemUserExtended"%>
<%@ include file="../init.jsp"%>

<%	
	//actionURL.setParameter("mvcPath", "/ase/agentdetails_action");	
	actionURL.setParameter("ENTITY", SystemUserExtended.class.getName());
	actionURL.setParameter("CMD", "processChangePassword");
	
	User selectedUser = PortalUtil.getSelectedUser(renderRequest,false);
	boolean myaccount = ParamUtil.getBoolean(request,"myaccount");
%>
<script type="text/javascript">
 jQuery(document).ready(function() {
	 makeAjaxSubmit('alepo-changePassword-fm', true, false);
 });
</script>

	<form id="alepo-changePassword-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	  <fieldset>
		<input type="hidden" name="<portlet:namespace/>p_u_i_d" value="<%=selectedUser.getUserId() %>" />
		<table class="taglib-search-iterator" >
			<%if(myaccount){%>
				<tr>
				<td><label><liferay-ui:message key="SYSUSEROLDPASSWORD" /><font color="red">*</font></label></td>
				<td><input type="password"  id="oldPassword"  name="<portlet:namespace/>oldPassword" autocomplete="off"  style="width: 200px;" class="required " value=""/></td>
				</tr>
			<% } %>
			<tr>
				<td><label><liferay-ui:message key="SYSUSERPASSWORD" /><font color="red">*</font></label></td>
				<td><input type="password"  id="nasSecretId"  name="<portlet:namespace/>password" autocomplete="off"  style="width: 200px;" class="required " value=""/></td>
			</tr>
			<tr>
				<td><label><liferay-ui:message key="SYSUSERCONFIRMPASSWORD" /><font color="red">*</font></label></td>
				<td><input type="password" id="confirmPassword" equalTo="#nasSecretId"	name="<portlet:namespace/>confirmPassword" autocomplete="off"  style="width: 200px;"  class="required" /></td>
			</tr>
			<% if(!myaccount){ %>
			<tr>
				<td colspan="2"><input type="checkbox" id="systemUserPasswordReset" name="<portlet:namespace/>passwordReset" /> <span><b><liferay-ui:message key="SYSUSERRESETPASSWORD" /></b></span></td>				
			</tr>
			<% } %>
		</table>
		</fieldset>
		<hr>
		<br>
		<div class="actions"> 
			<input type="submit" id="update-button" value="<liferay-ui:message key="UPDATE"/>" />
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
		</div>
	</form>

