
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.model.*"%>
<%@page import="com.liferay.portal.service.*"%>
<%@ include file="../init.jsp"%>

<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js?t=<%=request.getSession().getCreationTime()%>"></script>


<%
actionURL.setParameter("ENTITY", UserGroupExtended.class.getName());
actionURL.setParameter("struts_action", "/ase/usergroup_action");

long recId = ParamUtil.getLong(request,"recId",0);	

PortletURL cancelURL = renderResponse.createRenderURL();
cancelURL.setParameter("struts_action", "/ase/usergroup_action");
cancelURL.setParameter("CMD", "view");

PortletURL editURL = renderResponse.createRenderURL();
editURL.setParameter("struts_action", "/ase/usergroup_action");
editURL.setParameter("CMD", "form");
editURL.setParameter("recId", "recId_value");
boolean groupDeleted = false;
UserGroup group = null;
UserGroupExtended groupExtended = null;
if(recId == 0){
	group = UserGroupLocalServiceUtil.createUserGroup(0);
	groupExtended = UserGroupExtendedLocalServiceUtil.createUserGroupExtended(0);
	actionURL.setParameter("CMD", "processUserGroup");
}else{
	
	actionURL.setParameter("CMD", "editUserGroup");
	actionURL.setParameter("OPERATION", "edit");
	actionURL.setParameter("userGroupId", recId+"");
	try{
		group = UserGroupLocalServiceUtil.getUserGroup(recId);
	}catch(Exception ex){
		groupDeleted = true;
		group = UserGroupLocalServiceUtil.createUserGroup(0);
	}
	try{
		groupExtended = UserGroupExtendedLocalServiceUtil.getUserGroupExtended(recId);
	}catch(Exception ex){
		groupExtended = UserGroupExtendedLocalServiceUtil.createUserGroupExtended(0);
	}
	
}

String strutsPath = "/ase/usergroup_action";
PortletURL deleteUrl = renderResponse.createActionURL();
deleteUrl.setParameter("struts_action", strutsPath);
deleteUrl.setParameter("CMD", "deleteUserGroups");
deleteUrl.setParameter("ENTITY", UserGroup.class.getName());
deleteUrl.setParameter("deleteItem", new String[]{group.getUserGroupId()+""} );

if(groupDeleted){
%>
<script>
	window.location = '<%=cancelURL%>';	
</script>
<%} %>

<script type="text/javascript">
 jQuery(document).ready(function() {
	 <% if(recId == 0){%>
		 makeAjaxSubmit('alepo-usergroup-fm', false, true);
	 <% }else{%>
		 makeAjaxSubmit('alepo-usergroup-fm', false, false);
	 <% }%>	 
	 
 });

 function getEditUrl(pKey)
 {
 	var url="<%= editURL %>";
 	url=url.replace('recId_value',pKey);
 	window.location = url;
 }
 function onSuccessExecute(data)
	{
	 if(data.entity == null){
		 window.location = '<%=cancelURL%>';	 
	 }else{
		 getEditUrl(data.entity.UserGroupId);
	 }	 	
	}
</script>
<style type="text/css">
	#alepo-usergroup-fm input[type="text"],input[type="password"] {
		width: 185px;
	}
	#alepo-usergroup-fm textarea 
	{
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
<legend><liferay-ui:message key="USERGROUPINFORMATION"/></legend>
<form id="alepo-usergroup-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST">
	<table class="taglib-search-iterator" style="width:70%">					
		<tr <%=getDisplay("userGroupName")%>>
			<td width="25%"><label><liferay-ui:message key="USERGROUPNAME"/><%=getRequiredFont("userGroupName")%></label></td>
			<td width="25%">
				<input type="text" name="<portlet:namespace/>name" value="<%=group.getName() %>" class="<%=getRequiredClass("userGroupName")%>" <%=getDisabled("userGroupName")%>  />
			</td>						
			<td width="50%" colspan="2">&nbsp;
			</td>					
		</tr>	
		<tr >
			<td ><label><liferay-ui:message key="USERGROUPEMAIL"/><%=getRequiredFont("userGroupEmail")%></label></td>
			<td >
				<input type="text" name="<portlet:namespace/>email" value="<%=GetterUtil.getString(groupExtended.getEmail()) %>"   class="<%=getRequiredClass("userGroupEmail")%> email" <%=getDisabled("userGroupEmail")%>  />
			</td>
			<td colspan="2">&nbsp;
			</td>					
		</tr>		
		<tr>
			<td  <%=getDisplay("userGroupDescription")%>>
					<label><liferay-ui:message key="USERGROUPDESCRIPTION"/><%=getRequiredFont("userGroupDescription")%></label>
				</td>
				<td >
					<textarea name="<portlet:namespace/>description" maxchars="1024" maxlength="1024" class="<%=getRequiredClass("userGroupDescription")%>" <%=getDisabled("userGroupDescription")%>  ><%=group.getDescription() %></textarea>
			</td>
			<td colspan="2">&nbsp;
			</td>		
		</tr>	
	</table>	
	<br/>
	<hr/>
	<br/>
	<div class="actions"> 			
			<input type="submit" id="save-button"  value="<liferay-ui:message key="SAVE"/>" />
			<input type="button" class="cancel-button" onclick="window.location='<%=cancelURL %>'" value="<liferay-ui:message key="CANCEL"/>" />
			<% if(recId != 0){%>
				<input type="button" class="delete-button" value="<liferay-ui:message key="DELETE_USERGROUP"/>" onclick="javascript: if(confirm('Are you sure you want to delete this record?')){submitAjaxAction('<%=deleteUrl%>','alepo-usergroup-fm',true);}"/>
	 		<% }%>		
	</div>
</form>
</fieldset>		
<% if(recId != 0){%>
	<%@include file="usergroup_assignments.jsp" %>		
<% }%>

