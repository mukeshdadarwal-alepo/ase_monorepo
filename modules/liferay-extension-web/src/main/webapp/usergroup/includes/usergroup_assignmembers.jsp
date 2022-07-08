<%@include file="../../init.jsp" %>
<%
	String strutsPath = "/ase/usergroup_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "assignUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    String checkBox1 = "<input type='checkbox' name='" + "check' onClick='"   + "checkAll(this);'/>"; 

    ResourceURL assignMembersResourceURL = renderResponse.createResourceURL();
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
	sAjaxSource="<%=assignMembersResourceURL.toString() %>"
	languageKeyPrefix= "USERGROUPASSIGNMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<fnrender columnIndex="4">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['userId'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	

