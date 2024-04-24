<%@ include file="../init.jsp"%>

<%	
Map<String, String> priorityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTpriority");
%>

<script type="text/javascript">
	function onSuccessExecute(data){
		oTableSubcategory.draw(false);
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableSubcategory"
	datatableColumns="
		checkbox,
		table.a.ttsubcategoryIndex,
		table.a.ttsubcategoryName,
		table.a.ttsubcategoryPriority,
		table.b.ttcategoryName,
		table.a.estimatedHoursToClose"
	queryId="troubleticket.subcategoryquery"	
	searchColumns="
		table.a.ttsubcategoryName,
		table.a.ttsubcategoryPriority"
	languageKeyPrefix="TROUBLETICKETSUBCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/troubleticketcategory/troubleticketsubcategory_form.jsp"
	deleteCMD="deleteSubCategory"
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	popupWidthHeight = "1000,700">
	<searchColumnValues columnName="table.a.ttsubcategoryPriority">
			<%=SearchCriteriasHelper.getCriteriaByMap(priorityMap, true) %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.a.ttsubcategoryPriority">
	</searchColumnCriterias>
</alepo-datatable:datatable>
