<%@include file="../../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%
	//String strutsPath = "/ase/usergroup_action";
	//actionURL.setParameter("mvcPath","/usergroup/usergroup_form.jsp");
	actionURL.setParameter("CMD", "assignUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    ResourceURL assignMembersResourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    assignMembersResourceURL.setParameter("BLOCK_MODE", "true");
    assignMembersResourceURL.setParameter("queryId", "liferayextension.usergroup_assignmembers");
    assignMembersResourceURL.setParameter("appFilter", "table.usergroup.userGroupId:" + ParamUtil.getString(request,"recId")); 
%>

<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssign"	
	datatableColumns="
		table.user_.userId,
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName,
		checkBox"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	queryId="liferayextension.usergroup_assignmembers" 	
	languageKeyPrefix= "USERGROUPASSIGNMEMBERS"
	sAjaxSource="<%=assignMembersResourceURL.toString()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<actionHTML>
    	<input id="add-button" type="button" value="<liferay-ui:message key="USERGROUP_ASSING_MEMBERS"/>" onClick="location.href='<%=actionURL.toString()%>'" />
    </actionHTML>
</alepo-datatable:datatable>	

