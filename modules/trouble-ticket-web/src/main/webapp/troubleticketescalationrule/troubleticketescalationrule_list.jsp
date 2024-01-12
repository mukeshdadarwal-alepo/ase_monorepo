<%@page import="com.alepo.product.ase.service.persistence.TroubleTicketCategoryUtil"%>
<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />

<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />

<%
	List<TroubleTicketCategory> ttCategoryList = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0, TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	List<TroubleTicketSubcategory> ttSubCategoryList = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategories(0, TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategoriesCount());
%>

<alepo-datatable:datatable tableIdentifier="oTableTroubleTicketEscalationRule"	
	datatableColumns="
		table.escalationRule.troubleTicketEscalationRuleIndex,
		table.ttCategory.ttCategoryName,
		table.ttSubCategory.ttSubcategoryName,
		table.escalationRule.assignedTo@ASSIGNED_TO,
		table.escalationRule.escalationTime,
		table.user.screenName,
		[d]table.escalationRule.createDate,
		table.escalationRule.active,
		table.escalationRule.userRoleNames,
		checkbox"
	aaSorting="[[1,'asc'],[2,'asc'],[4,'asc']]"
	searchColumns=""
	queryId="troubleTicketEscalationRule.list" 	
	languageKeyPrefix="TroubleTicketEscalationRule"
	entityClass="<%=TroubleTicketEscalationRule.class.getName()%>"
	hidddenColumnsIndex="0,6,7"
	deleteCMD="deleteTroubleTicketEscalationRule"
	addVisible="true" 
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	
	<fnrender columnIndex="2">
		if(oObj.aData[2] === '')
		{
			return 'Any';
		} 
		else 
		{
			return oObj.aData[2];
		}
	</fnrender>
	<fnrender columnIndex="5">
		return oObj.aData[3]=="Affiliate"?'NA':oObj.aData[5];
	</fnrender>
	<fnrender columnIndex="7">
		if(oObj.aData[7] == '1') 
		{
			return 'Yes';
		} 
		else 
		{
			return 'No';
		}
	</fnrender>
	<fnrender columnIndex="8">
		if(oObj.aData[8] !== "")
		{
			var array = oObj.aData[8].split(',');
			array = $.grep(array, function(value) {
				return $.trim(value) !== "User";
			});
			return array.join( ", " );
		}
		else 
		{
			return oObj.aData[3]=="Affiliate"?'NA':"";
		}
	</fnrender>
	<fnrender columnIndex="3">
			return oObj.aData[3]=="1"?"Affiliate":"Department";
	</fnrender>
	<searchColumnValues columnName="table.escalationRule.categoryIndex">
         	<%=SearchCriteriasHelper.getCriteriaByList(ttCategoryList, "ttCategoryIndex", "ttCategoryName") %>
	</searchColumnValues>
	
	<searchColumnValues columnName="table.escalationRule.subCategoryIndex">
         <%=SearchCriteriasHelper.getCriteriaByList(ttSubCategoryList, "ttSubcategoryIndex", "ttSubcategoryName") %>
	</searchColumnValues>
</alepo-datatable:datatable>