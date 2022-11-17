<%@include file="../../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%
	//String strutsPath = "/ase/usergroup_action";
	//actionURL.setParameter("mvcPath","/usergroup/usergroup_form.jsp");
	actionURL.setParameter("CMD", "assignUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    cleanResourceURL.setParameter("BLOCK_MODE", "true");
    cleanResourceURL.setParameter("queryId", "liferayextension.usergroup_assignmembers");
    cleanResourceURL.setParameter("appFilter", "table.usergroup.userGroupId:" + ParamUtil.getString(request,"recId"));
%>

<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssign"	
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
	queryId="liferayextension.usergroup_assignmembers" 	
	languageKeyPrefix= "USERGROUPASSIGNMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="1"
	sortedColumnIndex="2"
	deleteKeyColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 2, 'asc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<actionHTML> <input id="add-button" type="Button" class="add-button float-right"
		value="<liferay-ui:message key="USERGROUP_ASSING_MEMBERS"/>"
		onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableUserGroupAssign,
		'oTableUserGroupAssign-list','Are you sure you want to add selected user(s) to department as department member(s)?','json');" />
	</actionHTML>
</alepo-datatable:datatable>	

