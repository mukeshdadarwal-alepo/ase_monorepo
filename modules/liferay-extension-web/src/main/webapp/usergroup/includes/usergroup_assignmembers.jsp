<%@include file="../../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.RoleBasedAccessUtility"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.model.Role"%>
<%@page import="com.liferay.portal.service.RoleLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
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
<script type="text/javascript">

var oTableUserGroupAssign;
var searchColumns='';
var searchValues='';
var searchConditions='';
jQuery(document).ready(function() {
	TableToolsInit.sSwfPath = swfPath;
	TableToolsInit.oFeatures.bPrint = false;
	TableToolsInit.oFeatures.bCopy = false;
	TableToolsInit.oFeatures.bXls = false;
	oTableUserGroupAssign = jQuery('#alepo-usergroup-table').dataTable({
		"bProcessing": true,
		"bServerSide": true,
		"sAjaxSource": '<%=assignMembersResourceURL%>',
		"fnServerData": function ( sSource, aoData, fnCallback ) {
			getSearchCriteria('oTableUserGroupAssign');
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
							{"sName" : "table.user_.userId" , "bVisible": false , "bSortable": false , "aTargets":[0]},
							{"sName" : "table.user_.screenName" , "bVisible": true , "bSortable": true , "aTargets": [1]},
							{"sName" : "table.user_.firstName" , "bVisible": true , "bSortable": false , "aTargets":[2]},
							{"sName" : "table.user_.lastName" , "bVisible": true , "bSortable": false , "aTargets":[3]},
							{"sName" : "checkBox" , "bSortable": false, "aTargets": [4],
									 "fnRender": function ( oObj ) {									
			                		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev(this);" />';
								}
							}
			     		]
	});

});
</script>
<fieldset>
	<legend><liferay-ui:message key="USERGROUPASSIGNMEMBERS"/></legend>

<%@include file="useragent_search_assignmembers.jsp" %>
<form id="alepo-usergroupassign-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	
	<table id="alepo-usergroup-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th>
					<liferay-ui:message key="AGENT_DETAILS_USER_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERUSERID" />
				</th>				
				<th>
					<liferay-ui:message key="SYSUSERFIRSTNAME" />
				</th>
				<th>
					<liferay-ui:message key="SYSUSERLASTNAME" />
				</th>
				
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
</fieldset>