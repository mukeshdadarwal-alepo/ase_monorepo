<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%

    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
    editURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp"); 
    editURL.setParameter("CMD", "form"); 
    editURL.setParameter("recId", "recId_value");
    
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	
	if(!RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId())){
	    resourceURL.setParameter("appFilter",user.getUserId() + "," + "table.usergroup.companyid:" + user.getCompanyId());
	    resourceURL.setParameter("queryId", "usergroup.list");
	}else{
	    resourceURL.setParameter("appFilter", "table.usergroup.companyid:" + user.getCompanyId());
	    resourceURL.setParameter("queryId", "usergroup.list");
	}
%>
<script type="text/javascript">
function getEditUrl(pKey)
{
	var url="<%= editURL %>";
	url=url.replace('recId_value',pKey);
	window.location = url;
}
</script>

<alepo-datatable:datatable tableIdentifier="oTableUserGroup"	
	datatableColumns="
		table.usergroup.userGroupId,
		table.usergroup.name,
		table.usergroupextended.Email,
		checkBox"
	searchColumns="
		table.usergroup.name"
	queryId="usergroup.list" 	
	sAjaxSource="<%=resourceURL.toString() %>"
	languageKeyPrefix= "USERGROUPLIST"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1"
	addVisible="true"
	addMvcPath="/usergroup/usergroup_form.jsp"
	updateMvcPath="/usergroup/usergroup_form.jsp"
	aaSorting="[[ 1, 'asc' ]]"
	deleteCMD="deleteUserGroups"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="1">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['userGroupId']+'") >'+row['name']+'</a>';
	</fnrender>
	<fnrender columnIndex="3">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['userGroupId'] + '"' + ' onClick="checkAllRev();" />';
	</fnrender>
</alepo-datatable:datatable>	
