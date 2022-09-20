<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%
	String roles="(";
	List<Role> roles_ = user.getRoles();
    for (Role role : roles_)
    {
        roles+=role.getRoleId()+"@";
    }
    
	Map<String, Long> roleMap=RoleBasedAccessUtility.getInstance().getApplicationRoleMap(user.getUserId());
	Iterator<String> iterator= roleMap.keySet().iterator();
	
	while(iterator.hasNext()){
	    String roleNames=iterator.next();
	    Long roleIds=roleMap.get(roleNames);
	    roles+=roleIds+"@";
	}
	roles=roles.substring(0, roles.length()-1);
	roles+=")";

	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "applicationRole.list");
	
	String appFilter = "table.a.roleId:"+roles+":in";
	resourceURL.setParameter("appFilter", appFilter);
	
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp"); 
    editURL.setParameter("CMD", "edit"); 
    editURL.setParameter("recId", "recId_value");
    editURL.setWindowState(LiferayWindowState.POP_UP);
    
%>

<script type="text/javascript">

function getEditUrl(pKey)
{
	var url="<%= editURL %>";
	url=url.replace('recId_value',pKey);
	z=modalPopup('Edit Role',url,'700','390');
	return z;
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableApplicationRole"	
	datatableColumns="
		table.a.roleid,
		table.a.name,
		table.b.parentrole,
		checkBox"
	queryId="applicationRole.list" 	
	sAjaxSource="<%=resourceURL.toString() %>"
	languageKeyPrefix= "APPLICATION_ROLE"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=RoleMapping.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1,2"
	addVisible="true"
	addMvcPath="/applicationrole/applicationrole_form.jsp"
	updateMvcPath="/applicationrole/applicationrole_form.jsp"
	aaSorting="[[ 1, 'asc' ],[ 2, 'asc' ]]"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="true"
	deleteCMD ="deleteRole" 
	popupWidthHeight = "700,390">
	<fnrender columnIndex="1">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['roleid']+'") >'+row['name']+'</a>';
	</fnrender>
	<fnrender columnIndex="3">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['roleid'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	

