<%@include file="../../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%
	actionURL.setParameter("CMD", "assignUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    cleanResourceURL.setParameter("BLOCK_MODE", "true");
    cleanResourceURL.setParameter("queryId", "liferayextension.usergroup_assignmembers");
    cleanResourceURL.setParameter("appFilter", "table.usergroup.userGroupId:" + ParamUtil.getString(request,"recId"));
%>
<script type="text/javascript">
function onSuccessExecute(data){
	oTableUserGroupAssign.draw(true);
}
function assignAndReloadMembers() {
    var assignTable = oTableUserGroupAssign;
    var membersTable = oTableUserGroupAssigned;
    confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', 
        oTableUserGroupAssign, 'oTableUserGroupAssign-list',
        'Are you sure you want to add selected user(s) to department as department member(s)?', 'json');
    setTimeout(function() {
        if (assignTable && assignTable.ajax) {
            assignTable.ajax.reload();
        }
        if (typeof oTableUserGroupAssigned !== 'undefined' && oTableUserGroupAssigned && oTableUserGroupAssigned.ajax) {
            oTableUserGroupAssigned.ajax.reload();
        }
    }, 1500); 
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssign"	
	datatableColumns="
		checkBox,
		table.user_.userId,
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	queryId="liferayextension.usergroup_assignmembers" 	
	languageKeyPrefix= "USERGROUPASSIGNMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	entityClass="<%=UserGroup.class.getName()%>"
	hiddenColumnsIndex="1"
	sortedColumnIndex="2"
	deleteKeyColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 2, 'asc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<actionHTML> <button id="add-button" type="button" class="add-button float-right" onClick="javascript:assignAndReloadMembers();">
		<i class="fa-solid fa-user-plus btn-icon"></i>
		<liferay-ui:message key="USERGROUP_ASSING_MEMBERS"/>
	  </button>
	</actionHTML>
</alepo-datatable:datatable>	

