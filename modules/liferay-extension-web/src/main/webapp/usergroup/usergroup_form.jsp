<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>

<%
    actionURL.setParameter("ENTITY", UserGroupExtended.class.getName());
			//actionURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp");

			long recId = ParamUtil.getLong(request, "recId", 0);

			PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
					themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			//cancelURL.setParameter("mvcPath", "/usergroup/usergroup_list.jsp");
			cancelURL.setParameter("CMD", "view");

			PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
					themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			editURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp");
			editURL.setParameter("CMD", "form");
			editURL.setParameter("recId", "recId_value");
			boolean groupDeleted = false;
			UserGroup group = null;
			UserGroupExtended groupExtended = null;
			if (recId == 0) {
				group = UserGroupLocalServiceUtil.createUserGroup(0);
				groupExtended = UserGroupExtendedLocalServiceUtil.createUserGroupExtended(0);
				actionURL.setParameter("CMD", "processUserGroup");
			} else {

				actionURL.setParameter("CMD", "editUserGroup");
				actionURL.setParameter("OPERATION", "edit");
				actionURL.setParameter("userGroupId", recId + "");
				try {
					group = UserGroupLocalServiceUtil.getUserGroup(recId);
				} catch (Exception ex) {
					groupDeleted = true;
					group = UserGroupLocalServiceUtil.createUserGroup(0);
				}
				try {
					groupExtended = UserGroupExtendedLocalServiceUtil.getUserGroupExtended(recId);
				} catch (Exception ex) {
					groupExtended = UserGroupExtendedLocalServiceUtil.createUserGroupExtended(0);
				}

			}

			//String strutsPath = "/ase/usergroup_action";
			PortletURL deleteUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
					themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
			//deleteUrl.setParameter("mvcPath","/usergroup/usergroup_form.jsp");
			deleteUrl.setParameter("CMD", "deleteUserGroups");
			deleteUrl.setParameter("ENTITY", UserGroup.class.getName());
			deleteUrl.setParameter("deleteItem", new String[]{group.getUserGroupId() + ""});

			if (groupDeleted) {
%>

<script>
	window.location = '<%=cancelURL%>';	
</script>
<%
    }
%>

<script type="text/javascript">
 jQuery(document).ready(function() {
	 <%if (recId == 0) {%>
		 makeAjaxSubmit('alepo-usergroup-fm', false, true);
	 <%} else {%>
		 makeAjaxSubmit('alepo-usergroup-fm', false, false);
	 <%}%>	 
	 
 });

 function getEditUrl(pKey)
 {
 	var url="<%=editURL%>
	";
		url = url.replace('recId_value', pKey);
		window.location = url;
	}
	function onSuccessExecute(data) {
		if (data.entity == null) {

		} else {
			getEditUrl(data.entity.UserGroupId);
		}
	}
</script>
<style type="text/css">
#alepo-usergroup-fm input[type="text"], input[type="password"] {
	width: 185px;
}

#alepo-usergroup-fm textarea {
	height: 30px;
	width: 185px;
	min-width: 80px;
}

#alepo-usergroup-fm select {
	min-width: 192px;
	width: 185px;
	max-width: 192px;
}

#alepo-usergroup-fm td {
	width: 25%;
}
</style>
<fieldset>
	<legend>
		<liferay-ui:message key="USERGROUPINFORMATION" />
	</legend>
	<form id="alepo-usergroup-fm" name="<portlet:namespace/>fm"
		action="<%=actionURL%>" method="POST">
		<table class="taglib-search-iterator" style="width: 70%">
			<tr <%=getDisplay("userGroupName")%>>
				<td width="25%"><label><liferay-ui:message
							key="USERGROUPNAME" /><%=getRequiredFont("userGroupName")%> <font
						color="red">*</font> </label></td>
				<td width="25%"><input type="text"
					name="<portlet:namespace/>name" value="<%=group.getName()%>"
					class="<%=getRequiredClass("userGroupName")%> required"
					<%=getDisabled("userGroupName")%> /></td>
				<td width="50%" colspan="2">&nbsp;</td>
			</tr>
			<tr>
				<td><label><liferay-ui:message key="USERGROUPEMAIL" /><%=getRequiredFont("userGroupEmail")%></label></td>
				<td><input type="text" name="<portlet:namespace/>email"
					value="<%=GetterUtil.getString(groupExtended.getEmail())%>"
					class="<%=getRequiredClass("userGroupEmail")%> email"
					<%=getDisabled("userGroupEmail")%> /></td>
				<td colspan="2">&nbsp;</td>
			</tr>
			<tr>
				<td <%=getDisplay("userGroupDescription")%>><label><liferay-ui:message
							key="USERGROUPDESCRIPTION" /><%=getRequiredFont("userGroupDescription")%></label>
				</td>
				<td><textarea name="<portlet:namespace/>description"
						maxchars="1024" maxlength="1024" style="width: 75%; height: 90px;"
						class="<%=getRequiredClass("userGroupDescription")%>"
						<%=getDisabled("userGroupDescription")%>><%=group.getDescription()%></textarea>
				</td>
				<td colspan="2">&nbsp;</td>
			</tr>
		</table>
		<br />
		<hr />
		<br />
		<div class="actions">
			<input type="submit" id="save-button"
				value="<liferay-ui:message key="SAVE"/>" /> <input type="button"
				class="cancel-button "
				onClick="location.href='<%=renderURL.toString()%>'"
				value="<liferay-ui:message key="CANCEL"/>" />
			<%
			    if (recId != 0)
			    {
			%>
			<input type="button" class="trash-button btn btn-outline-danger"
				value="<liferay-ui:message key="DELETE"/>"
				onclick="javascript: if(confirm('Are you sure you want to delete this record?')){submitAjaxAction('<%=deleteUrl%>','alepo-usergroup-fm',true);}" />
			<%
			    }
			%>
		</div>
		<br />
	</form>
</fieldset>
<%
    if (recId != 0)
    {
%>
<%@include file="usergroup_assignments.jsp"%>
<%
    }
%>

