<%@ include file="../init.jsp"%>

<%
	List<TroubleTicketCategory> ttCategoryList = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0, TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	List<TroubleTicketSubcategory> ttSubCategoryList = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategories(0, TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategoriesCount());
%>

<alepo-datatable:datatable tableIdentifier="oTableTroubleTicketEscalationRule"	
datatableColumns="
	checkbox,
	table.escalationRule.troubleTicketEscalationRuleIndex,
	table.ttCategory.ttCategoryName,
	table.ttSubCategory.ttSubcategoryName,
	table.escalationRule.assignedTo,
	table.escalationRule.escalationTime,
	table.user.screenName,
	[d]table.escalationRule.createDate,
	table.escalationRule.active,
	table.escalationRule.userRoleNames"
aaSorting="[[2,'asc'],[3,'asc'],[5,'asc']]"
queryId="troubleTicketEscalationRule.list" 	
languageKeyPrefix="TroubleTicketEscalationRule"
entityClass="<%=TroubleTicketEscalationRule.class.getName()%>"
processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
addMvcPath="/troubleticketescalationrule/troubleticketescalationrule_form.jsp"
updateMvcPath="/troubleticketescalationrule/troubleticketescalationrule_form.jsp"
hidddenColumnsIndex="1,7,8"
deleteCMD="deleteTroubleTicketEscalationRule"
addVisible="true" 
deleteVisible="true"
showUpdateLink="true"
addUpdateWithPopup="false"
deleteKeyColumnIndex="1"
linkColumnIndex="2">

<fnrender columnIndex="3">
	if(row['ttSubcategoryName'] === '')
	{
		return 'Any';
	} 
	else 
	{
		return row['ttSubcategoryName'];
	}
</fnrender>
<fnrender columnIndex="6">
	return row['assignedTo@ASSIGNED_TO']=="Affiliate"?'NA':row['screenName'];
</fnrender>
<fnrender columnIndex="8">
	if(row['active'] == '1') 
	{
		return 'Yes';
	} 
	else 
	{
		return 'No';
	}
</fnrender>
<fnrender columnIndex="9">
	if(row['userRoleNames'] !== "")
	{
		var array = row['userRoleNames'].split(',');
		array = $.grep(array, function(value) {
			return $.trim(value) !== "User";
		});
		return array.join( ", " );
	}
	else 
	{
		return row['assignedTo@ASSIGNED_TO']=="Affiliate"?'NA':"";
	}
</fnrender>
<fnrender columnIndex="4">
		return row['assignedTo@ASSIGNED_TO']=="1"?"Affiliate":"Department";
</fnrender>
<searchColumnValues columnName="table.escalationRule.categoryIndex">
     	<%=SearchCriteriasHelper.getCriteriaByList(ttCategoryList, "ttCategoryIndex", "ttCategoryName") %>
</searchColumnValues>

<searchColumnValues columnName="table.escalationRule.subCategoryIndex">
     <%=SearchCriteriasHelper.getCriteriaByList(ttSubCategoryList, "ttSubcategoryIndex", "ttSubcategoryName") %>
</searchColumnValues>
</alepo-datatable:datatable>