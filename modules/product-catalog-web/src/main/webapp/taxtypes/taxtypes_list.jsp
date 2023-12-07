<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import= "com.alepo.product.ase.model.TaxTypes"/>
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.model.Region" />
<jsp:directive.page import="com.liferay.portal.service.RegionServiceUtil" />
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />
<%
    List<Region> regions = RegionServiceUtil.getRegions();
			Map<Long, String> regionsMap = new HashMap<Long, String>();
			for (Region r : regions) {
			    regionsMap.put(r.getRegionId(), r.getName());
			}
%>
<script>
	var regionIdNameMap = new Map();
	<% for (Map.Entry<Long, String> entry : regionsMap.entrySet()) {%>
			regionIdNameMap.set("<%=entry.getKey()%>","<%=entry.getValue()%>");
	<%}%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableTaxPolicy"	
	datatableColumns="
		table.taxtypes.taxTypeIndex,
		table.taxtypes.name,
		table.region.regionId@stateName,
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
		table.taxtypesextended.Tax10GLCode,
		checkbox"
	searchColumns="
		table.taxtypes.name,	
		table.region.regionId"
	queryId="taxtypes.list" 	
	languageKeyPrefix="TAXTYPES"
	deleteCMD="deleteTaxTypes"
	entityClass="<%=TaxTypes.class.getName()%>"
	hidddenColumnsIndex="0,13,14,15,16,17,18,19,20,21,22" 
	addVisible="true" 
	deleteVisible="true" 
	showUpdateLink="true"
	addUpdateWithPopup="false">
	
	<searchColumnCriterias columnName="table.region.regionId">
     
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.region.regionId">
         <%=SearchCriteriasHelper.getCriteriaByList(RegionServiceUtil.getRegions(), "RegionId", "Name") %>
  	 </searchColumnValues>
	
	<fnrender columnIndex="2">
			return regionIdNameMap.get(oObj.aData[2]); 
	</fnrender>
</alepo-datatable:datatable>
<script>
function onfailureExecute()
{
	oTableTaxPolicy.fnDraw(true);
	
}
</script>