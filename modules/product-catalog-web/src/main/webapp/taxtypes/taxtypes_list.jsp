



<jsp:directive.include file="../init.jsp" />



<alepo-datatable:datatable tableIdentifier="oTableTaxPolicy"	
	datatableColumns="
		checkbox,
		table.taxtypes.taxTypeIndex,
		table.taxtypes.name,
		table.region.name@stateName,
		table.taxtypes.Tax1Rate,
		table.taxtypes.Tax2Rate,
		table.taxtypes.Tax3Rate,
		table.taxtypesextended.Tax4Rate,
		table.taxtypesextended.Tax5Rate,
		table.taxtypesextended.Tax6Rate,
		table.taxtypesextended.Tax7Rate,
		table.taxtypesextended.Tax8Rate,
		table.taxtypesextended.Tax9Rate,
		table.taxtypesextended.Tax10Rate,
		table.taxtypes.Tax1GLCode,
		table.taxtypes.Tax2GLCode,
		table.taxtypes.Tax3GLCode,
		table.taxtypesextended.Tax4GLCode,
		table.taxtypesextended.Tax5GLCode,
		table.taxtypesextended.Tax6GLCode,
		table.taxtypesextended.Tax7GLCode,
		table.taxtypesextended.Tax8GLCode,
		table.taxtypesextended.Tax9GLCode,
		table.taxtypesextended.Tax10GLCode"
	searchColumns="
		table.taxtypes.name,	
		table.region.regionId"
	queryId="TAXTYPES.LIST" 	
	entityClass="<%=TaxTypes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	languageKeyPrefix="TAXTYPES"
	deleteCMD="deleteTaxTypes"
	addMvcPath="/taxtypes/taxtypes_form.jsp"
	updateMvcPath="/taxtypes/taxtypes_form.jsp"
	hidddenColumnsIndex="1,14,15,16,17,18,19,20,21,22,23" 
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	addVisible="true"
	usePostMethod="true" 
	deleteVisible="true" 
	showUpdateLink="true"
	addUpdateWithPopup="false">
	<searchColumnCriterias columnName="table.region.regionId">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.region.regionId">
         <%=SearchCriteriasHelper.getCriteriaByList(RegionServiceUtil.getRegions(), "RegionId", "Name") %>
  	 </searchColumnValues>
</alepo-datatable:datatable>