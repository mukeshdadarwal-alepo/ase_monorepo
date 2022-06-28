<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.model.Role"%>
<%@page import="com.liferay.portal.service.RoleLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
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
    editURL.setParameter("struts_action", strutsPath); 
    editURL.setParameter("CMD", "edit"); 
    editURL.setParameter("recId", "recId_value");
    editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
    
    PortletURL addURL = renderResponse.createRenderURL(); 
    addURL.setParameter("struts_action", strutsPath); 
    addURL.setParameter("CMD", "form"); 
    addURL.setWindowState(LiferayWindowState.EXCLUSIVE);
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
	var oTableApplicationRole;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableApplicationRole = jQuery('#alepo-applicationrole-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push( { "name": "searchColumns", "value": searchColumns},
							 { "name": "searchValues", 	"value": searchValues},
							 { "name": "searchConditions", "value": searchConditions}
                             );
				jQuery.getJSON( sSource, aoData, function (json) {
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.a.roleid" , "bVisible": false , "bSortable": false , "aTargets":[<%=countColumn++%>]},
								{"sName" : "table.a.name" , "bVisible": true , "bSortable": true , "aTargets": [<%=countColumn++%>], 
									"fnRender": function ( oObj ) {
									return '<a href="javascript: ;;" onclick=getEditUrl("'+oObj.aData[0]+'") >'+oObj.aData[1]+'</a>';
									}			
								},
								{"sName" : "table.b.parentrole" , "bVisible": true , "bSortable": true , "aTargets": [<%=countColumn++%>]},
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [<%=countColumn++%>],
										 "fnRender": function ( oObj ) {									
				                		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev(this);" />';
									}
								}
				     		]
		});

	});

</script>

	<form id="alepo-applicationrole-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<fieldset><legend> <liferay-ui:message 	key="APPLICATION_ROLE" /> </legend>
		<div class="actions">
			<input id="add-button" type="Button" value="<liferay-ui:message key="ADD_ROLE"/>" onClick="modalPopup('<liferay-ui:message key="ADD_APPLICATION_ROLE"/>', '<%=addURL.toString()%>');  return false;"/>
			<input type="button" class="delete-button" style="display:none" value="<liferay-ui:message key="DELETE"/>" onclick="javascript: confirmDelRecords('delmultiple','<%=actionURL.toString()%>',oTableApplicationRole,'#alepo-applicationrole-list','','json');"/>
		</div>
		<br>
		<table id="alepo-applicationrole-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="ROLE_ID" /></th>
					<th><liferay-ui:message key="NAME" /></th>
					<th><liferay-ui:message key="PARENT_ROLE" /></th>
					<th width="5%"><%=checkBox1%></th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td colspan="4" class="dataTables_empty">Loading data from	server</td>
				</tr>
			</tbody>
		</table>
	</fieldset>
</form>

<alepo-datatable:datatable tableIdentifier="oTableApplicationRole"	
	datatableColumns="
		table.a.roleid,
		table.a.name,
		table.b.parentrole,
		checkBox"
	queryId="accessProfileTemplate.list" 	
	languageKeyPrefix= "APPLICATION_ROLE"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=RoleMapping.class.getName()%>"
	hidddenColumnsIndex="0,6,7,8"
	sortedColumnIndex="1,2"
	addVisible="true"
	addMvcPath="/groups/groups_form.jsp"
	updateMvcPath="/groups/groups_update.jsp"
	aaSorting="[[ 1, 'asc' ],[ 2, 'asc' ]]"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="1">
	return '<a href="' + addUpdateLink(row['GroupIndex'],row['GroupName'] )+ '">'+row['GroupName']+'</a>';
	</fnrender>
	<fnrender columnIndex="2">
		if(row['active']=='1') return "Active";
		else return "InActive";
	</fnrender>
	<fnrender columnIndex="7">
		return Math.floor(row['sessionLimit']/(60*60)).toFixed(2) ;
	</fnrender>
	<fnrender columnIndex="8">
		return Math.floor(row['idleTime']/(60)).toFixed(2) ;
	</fnrender>
	
	
</alepo-datatable:datatable>	

