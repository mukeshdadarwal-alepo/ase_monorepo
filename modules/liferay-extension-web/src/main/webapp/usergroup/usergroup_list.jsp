<%@ include file="../init.jsp"%>
<%
	String strutsPath = "/ase/usergroup_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deleteUserGroups");
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    String checkBox1 = "<input type='checkbox' name='" + "check' onClick='"   + "checkAll(this);'/>"; 
    
    PortletURL editURL = renderResponse.createRenderURL(); 
    editURL.setParameter("struts_action", strutsPath); 
    editURL.setParameter("CMD", "form"); 
    editURL.setParameter("recId", "recId_value");
    
    PortletURL addURL = renderResponse.createRenderURL(); 
    addURL.setParameter("struts_action", strutsPath); 
    addURL.setParameter("CMD", "form"); 
    
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	
	if(!RoleBasedAccessUtility.getInstance().hasRole("Administrator", user.getUserId())){
	    resourceURL.setParameter("appFilter",  
	            user.getUserId() + 
	            "," +
	            "table.usergroup.companyid:" + user.getCompanyId());
	    resourceURL.setParameter("queryId", "usergroup.list");
	}else{
	    resourceURL.setParameter("appFilter", "table.usergroup.companyid:" + user.getCompanyId());
	    resourceURL.setParameter("queryId", "usergroup.list");
	}
    int countColumn  =0;
%>
<script type="text/javascript">
function getEditUrl(pKey)
{
	var url="<%= editURL %>";
	url=url.replace('recId_value',pKey);
	window.location = url;
}
function getAddUrl()
{
	var url="<%= addURL %>";
	window.location = url;
}


var oTableUserGroup;
var searchColumns='';
var searchValues='';
var searchConditions='';
jQuery(document).ready(function() {
	$(".search-button").hide();
	TableToolsInit.sSwfPath = swfPath;
	TableToolsInit.oFeatures.bPrint = false;
	TableToolsInit.oFeatures.bCopy = false;
	TableToolsInit.oFeatures.bXls = false;
	oTableUserGroup = jQuery('#alepo-usergroup-table').dataTable({
		"bProcessing": true,
		"bServerSide": true,
		"sAjaxSource": '<%=resourceURL%>',
		"fnServerData": function ( sSource, aoData, fnCallback ) {
			getSearchCriteria('searchUserGroup');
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
							{"sName" : "table.usergroup.userGroupId" , "bVisible": false , "bSortable": false , "aTargets":[<%=countColumn++%>]},
							{"sName" : "table.usergroup.name" , "bVisible": true , "bSortable": true , "aTargets": [<%=countColumn++%>], 
								"fnRender": function ( oObj ) {
								return '<a href="javascript: ;;" onclick=getEditUrl("'+oObj.aData[0]+'") >'+oObj.aData[1]+'</a>';
								}			
							},
							{"sName" : "table.usergroupextended.Email" , "bVisible": true , "bSortable": false , "aTargets":[<%=countColumn++%>]},
							{"sName" : "checkBox" , "bSortable": false, "aTargets": [<%=countColumn++%>],
									 "fnRender": function ( oObj ) {									
			                		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
								}
							}
			     		]
	});

});
</script>

	<form id="alepo-usergroup-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
		<div class="actions">
			<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchUserGroup','#alepo-usergroup-list');" />
			<input id="add-button" type="Button" value="<liferay-ui:message key="ADD_USERGROUP"/>" onClick="getAddUrl();return false;"/>
			<input type="button" class="delete-button" style="display:none" value="<liferay-ui:message key="DELETE"/>" onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableUserGroup,'#alepo-usergroup-list','','json');"/>
		</div>
		<br>
		<table id="alepo-usergroup-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="USERGROUPINDEX" /></th>
					<th><liferay-ui:message key="USERGROUPNAME" /></th>
					<th><liferay-ui:message key="USERGROUPEMAIL" /></th>
					<th width="5%"><%=checkBox1%></th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td colspan="4" class="dataTables_empty">Loading data from	server</td>
				</tr>
			</tbody>
		</table>
</form>

<alepo-datatable:datatable tableIdentifier="oTableUserGroup"	
	datatableColumns="
		table.usergroup.userGroupId,
		table.usergroup.name,
		table.usergroupextended.Email,
		checkBox"
	searchColumns="
		table.usergroup.name"
	queryId="accessProfileTemplate.list" 	
	languageKeyPrefix= "ACCESS_PROFILE_TEMPLATE_LIST"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=Groups.class.getName()%>"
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
