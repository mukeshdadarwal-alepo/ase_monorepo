<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%

    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
    editURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp"); 
    editURL.setParameter("CMD", "form"); 
    editURL.setParameter("recId", "recId_value");

	cleanResourceURL.setParameter("BLOCK_MODE", "true");
	
	if(!RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId())){
	    cleanResourceURL.setParameter("appFilter",user.getUserId() + "," + "table.usergroup.companyid:" + user.getCompanyId());
	    cleanResourceURL.setParameter("queryId", "usergroup.list");
	}else{
	    cleanResourceURL.setParameter("appFilter", "table.usergroup.companyid:" + user.getCompanyId());
	    cleanResourceURL.setParameter("queryId", "usergroup.list");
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
		checkBox,
		table.usergroup.userGroupId,
		table.usergroup.name,
		table.usergroupextended.Email"
	searchColumns="
		table.usergroup.name"
	queryId="usergroup.list" 	
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	languageKeyPrefix= "USERGROUPLIST"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="1"
	sortedColumnIndex="2"
	addVisible="true"
	addMvcPath="/usergroup/usergroup_form.jsp?renderAjaxForm=false"
	updateMvcPath="/usergroup/usergroup_form.jsp?renderAjaxForm=false"
	aaSorting="[[ 2, 'asc' ]]"
	deleteKeyColumnIndex="1"
	deleteCMD="deleteUserGroups"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="2">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['userGroupId']+'") ><i class="fa-solid fa-pen pr-1"></i>'+row['name']+'</a>';
	</fnrender>
</alepo-datatable:datatable>	
