<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%
	List<Role> items = RoleBasedAccessUtility.getInstance().getRoleList();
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
	PortletURL renderURL2 = renderResponse.createRenderURL();
	renderURL2.setParameter("struts_action", "/ase/applicationrole_view");
	renderURL2.setParameter("CMD", "detail");

	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "applicationRole.list");
	
	String appFilter = "table.a.roleId:"+roles+":in";
	resourceURL.setParameter("appFilter", appFilter);
	
	String strutsPath = "/ase/applicationrole_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deleteRole");
	
    String checkBox1 = "<input type='checkbox' name='" + "check' onClick='"  
            + "checkAll(this);'/>"; 
    PortletURL editURL = renderResponse.createRenderURL(); 
    editURL.setParameter("mvcPath", "/applicationrole/applicationrole_form.jsp"); 
    editURL.setParameter("CMD", "edit"); 
    editURL.setParameter("recId", "recId_value");
    editURL.setWindowState(LiferayWindowState.POP_UP);
    
    PortletURL addURL = renderResponse.createRenderURL(); 
    addURL.setParameter("struts_action", strutsPath); 
    addURL.setParameter("CMD", "form"); 
    addURL.setWindowState(LiferayWindowState.POP_UP);
    int countColumn=0;
    
%>

<script type="text/javascript">

function getEditUrl(pKey)
{
	var url="<%= editURL %>";
	url=url.replace('recId_value',pKey);
	z=modalPopup('Edit Role',url);
	return z;
}


function renderURL(userId, recId){
	
	var url = '<%=editURL%>';
	url=url.replace('recId_value',recId);
	return '<a href="' + url + '">' + userId + '</a>'
}
</script>

<alepo-datatable:datatable tableIdentifier="oTableApplicationRole"	
	datatableColumns="
		table.a.roleid,
		table.a.name,
		table.b.parentrole,
		checkBox"
	queryId="applicationRole.list" 	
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
	popupWidthHeight = "700,400">
	<fnrender columnIndex="1">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['roleid']+'") >'+row['name']+'</a>';
	</fnrender>
	<fnrender columnIndex="3">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['roleid'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	

