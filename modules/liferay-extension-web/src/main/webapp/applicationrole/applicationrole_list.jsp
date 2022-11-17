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
	z=modalPopup('Edit Role',url,'720','410');
	return z;
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableApplicationRole"	
	datatableColumns="
		checkBox,
		table.a.roleid,
		table.a.name,
		table.b.parentrole"
	queryId="applicationRole.list" 	
	sAjaxSource="<%=resourceURL.toString() %>"
	languageKeyPrefix= "APPLICATION_ROLE"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=RoleMapping.class.getName()%>"
	hidddenColumnsIndex="1"
	sortedColumnIndex="2,3"
	addVisible="true"
	deleteKeyColumnIndex="1"
	addMvcPath="/applicationrole/applicationrole_form.jsp"
	updateMvcPath="/applicationrole/applicationrole_form.jsp"
	aaSorting="[[ 2, 'asc' ],[ 3, 'asc' ]]"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="true"
	deleteCMD ="deleteRole" 
	popupWidthHeight = "720,410">
	<fnrender columnIndex="2">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['roleid']+'") >'+row['name']+'</a>';
	</fnrender>
	<fnrender columnIndex="4">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['roleid'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	

