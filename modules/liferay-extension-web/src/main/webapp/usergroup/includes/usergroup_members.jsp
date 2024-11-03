<%@include file="../../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%
	//String strutsPath = "/ase/usergroup_action";
	//actionURL.setParameter("mvcPath", "/usergroup/includes/usergroup_members.jsp");
	actionURL.setWindowState(WindowState.NORMAL);
	actionURL.setParameter("CMD", "deleteUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
    
	cleanResourceURL.setParameter("BLOCK_MODE", "true");
    cleanResourceURL.setParameter("queryId", "liferayextension.usergroup_members");
    cleanResourceURL.setParameter("appFilter", "table.users_usergroups.userGroupId:" + ParamUtil.getString(request,"recId"));
    
%>

<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssigned"	
	datatableColumns="
		checkBox,
		table.user_.userId,
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	queryId="liferayextension.usergroup_members" 
	languageKeyPrefix="USERGROUPMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	entityClass="<%=UserGroup.class.getName()%>"
	hiddenColumnsIndex="1"
	sortedColumnIndex="2"
	deleteKeyColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 2, 'asc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<actionHTML> 
    <button type="button" class="btn btn-outline-danger float-right"
        onClick="javascript:confirmDelRecords('delmultiple', '${actionURL.toString()}',oTableUserGroupAssigned,
        'oTableUserGroupAssigned-list','Are you sure you want to remove selected member(s) from department','json');">
    <i class="fa-solid fa-trash-can btn-outline-icon"></i> <liferay-ui:message key="DELETE_USERGROUPMEMBERS"/>
</button>
	</actionHTML>
</alepo-datatable:datatable>	



