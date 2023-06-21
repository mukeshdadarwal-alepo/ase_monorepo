<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Role"%>
<%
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

function filterRoles(formId, data)
{
	var filteredRoleIDs;
	$.ajax({
		type: "GET",
		url: '<%=ctxPath%>/applicationrole/applicationrole_filter.jsp',
		dataType: 'json',
		async:   false,
		success: function(json)
		{
			filteredRoleIDs = json.roleIDs;
		},
		error: function(json)
		{
			filteredRoleIDs ='(0)'
		}
	});
	data['appFilter']="table.a.roleId:"+filteredRoleIDs+":in";
}

</script>

<alepo-datatable:datatable tableIdentifier="oTableApplicationRole"	
	datatableColumns="
		checkBox,
		table.a.roleid,
		table.a.name,
		table.b.parentrole"
	queryId="applicationRole.list" 	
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
	popupWidthHeight = "720,410"
	beforecallbackfunction="filterRoles">
	<fnrender columnIndex="2">
	return '<a href="javascript: ;;" onclick=getEditUrl("'+row['roleid']+'") >'+row['name']+'</a>';
	</fnrender>
	<fnrender columnIndex="4">
	return '<input type="checkbox" name="deleteItem"' +  ' value="'+ row['roleid'] + '"' + ' onClick="checkAllRev(this);" />';
	</fnrender>
</alepo-datatable:datatable>	

