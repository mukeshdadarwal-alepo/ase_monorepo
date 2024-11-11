<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>

<%
    actionURL.setParameter("ENTITY", UserGroupExtended.class.getName());
			//actionURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp");

			long recId = ParamUtil.getLong(request, "recId", 0);

			PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
					themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			cancelURL.setParameter("mvcPath", "/usergroup/usergroup_list.jsp");
			cancelURL.setWindowState(LiferayWindowState.NORMAL);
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
 	var url="<%=editURL%>";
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
<div class="card">
<form id="alepo-usergroup-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="USERGROUPINFORMATION" /></h4>
  	<div class="alepo-card-body taglib-search-iterator">
		<div class="row px-4">
			<div class="col-md-6 pb-2" <%=getDisplay("userGroupName")%>>
				<div class="row">
					<label><liferay-ui:message key="USERGROUPNAME" /><%=getRequiredFont("userGroupName")%> <font color="red">*</font> </label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>name" value="<%=group.getName()%>" class="<%=getRequiredClass("userGroupName")%> required" <%=getDisabled("userGroupName")%> />
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="USERGROUPEMAIL" /><%=getRequiredFont("userGroupEmail")%></label>
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>email" value="<%=GetterUtil.getString(groupExtended.getEmail())%>" class="<%=getRequiredClass("userGroupEmail")%> email" <%=getDisabled("userGroupEmail")%> />
				</div>
			</div>
			<div class="col-md-6 pb-2" <%=getDisplay("userGroupDescription")%>>
				<div class="row">
					<label><liferay-ui:message key="USERGROUPDESCRIPTION" /><%=getRequiredFont("userGroupDescription")%></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>description" maxchars="1024" maxlength="1024" class="<%=getRequiredClass("userGroupDescription")%>" <%=getDisabled("userGroupDescription")%>><%=group.getDescription()%></textarea>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
		<button type="submit" id="save-button">
			<i class="fa-solid fa-floppy-disk btn-icon"></i>
			<liferay-ui:message key="SAVE"/>
		  </button>
		  
		  <button type="button" class="cancel-button" onClick="location.href='<%=cancelURL.toString()%>'">
			<i class="fa-solid fa-xmark btn-outline-icon"></i>
			<liferay-ui:message key="CANCEL"/>
		  </button>
		  
		  <%
			if (recId != 0)
			{
		  %>
		  <button type="button" class="btn btn-outline-danger" onclick="javascript: if(confirm('Are you sure you want to delete this record?')){submitAjaxAction('<%=deleteUrl%>','alepo-usergroup-fm',true);}">
			<i class="fa-regular fa-trash-can btn-outline-icon"></i>
			<liferay-ui:message key="DELETE"/>
		  </button>
		  <%
			}
		  %>
	</div>
</form>
</div>
<%
    if (recId != 0)
    {
%>
<%@include file="usergroup_assignments.jsp"%>
<%
    }
%>

