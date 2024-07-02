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

<div class="container-fluid">
<form id="alepo-changePassword-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>p_u_i_d" value="<%=selectedUser.getUserId() %>" />
	<div class="row px-4 taglib-search-iterator">
		<%if(myaccount){%>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="SYSUSEROLDPASSWORD" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="password"  id="oldPassword"  name="<portlet:namespace/>oldPassword" autocomplete="off"  style="width: 200px;" class="required " value=""/>
			</div>
		</div>
		<% } %>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="SYSUSERPASSWORD" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="password"  id="nasSecretId"  name="<portlet:namespace/>password" autocomplete="off" class="required " value=""/>
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="SYSUSERCONFIRMPASSWORD" /><font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="password" id="confirmPassword" equalTo="#nasSecretId"	name="<portlet:namespace/>confirmPassword" autocomplete="off" class="required" />
			</div>
		</div>
		<% if(!myaccount){ %>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<input type="checkbox" id="systemUserPasswordReset" name="<portlet:namespace/>passwordReset" /> <span><b><liferay-ui:message key="SYSUSERRESETPASSWORD" /></b></span>
			</div>
		</div>
		<% } %>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-1">
		<input type="submit" id="update-button" value="<liferay-ui:message key="UPDATE"/>" />
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
			<button type="button" class="cancel-button" onclick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/>
			</button>	
	</div>
</form>
</div>