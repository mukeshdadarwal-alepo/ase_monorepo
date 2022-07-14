<%@include file="../../init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%
	//String strutsPath = "/ase/usergroup_action";
	//actionURL.setParameter("mvcPath", "/usergroup/usergroup_form.jsp");
	actionURL.setParameter("CMD", "deleteUserGroupMembers");
	actionURL.setParameter("recId", ParamUtil.getString(request,"recId"));
	actionURL.setParameter("ENTITY", UserGroup.class.getName());
	
    ResourceURL memberResourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    memberResourceURL.setParameter("BLOCK_MODE", "true");
    
%>

<alepo-datatable:datatable tableIdentifier="oTableUserGroupAssigned"	
	datatableColumns="
		table.user_.userId,
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName,
		checkBox"
	searchColumns="
		table.user_.screenName,
		table.user_.firstName,
		table.user_.lastName"
	queryId="liferayextension.usergroup_members" 
	sAjaxSource="<%=memberResourceURL.toString()%>"
	languageKeyPrefix="USERGROUPMEMBERS"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	entityClass="<%=UserGroup.class.getName()%>"
	hidddenColumnsIndex="0"
	sortedColumnIndex="1"
	addVisible="false"
	aaSorting="[[ 1, 'asc' ]]"
	deleteVisible="false" 
	showUpdateLink="false" 
	addUpdateWithPopup="false">
	<actionHTML>
    	<input id="add-button" type="button" value="<liferay-ui:message key="DELETE_USERGROUPMEMBERS"/>" onClick="location.href='<%=actionURL.toString()%>'" />
    </actionHTML>
</alepo-datatable:datatable>	



