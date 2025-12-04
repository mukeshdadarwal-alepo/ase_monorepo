<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@ include file="../init.jsp" %>

<%
	// Check if it's legacy or multitenant mode
	boolean legacyEnabled = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), true);
	List<Region> regions = new ArrayList<Region>();

	if (legacyEnabled) {
		// Legacy mode: Get all regions globally
		regions = RegionServiceUtil.getRegions();
	} else {
		// Multitenant mode: Get company-specific regions
		long currentCompanyId = CompanyThreadLocal.getCompanyId();
		Country usCountry = CountryLocalServiceUtil.getCountryByA2(currentCompanyId, "US");
		if (usCountry != null) {
			regions = RegionServiceUtil.getRegions(usCountry.getCountryId());
		}
	}

	// Use LinkedHashMap to maintain insertion order and TreeMap for case-insensitive sorting
	Map<String, Long> uniqueRegionNames = new TreeMap<String, Long>(String.CASE_INSENSITIVE_ORDER);
	Map<Long, String> regionsMap = new HashMap<Long, String>();

	// Deduplicate regions by name - keep the first occurrence
	for (Region r : regions) {
		String regionName = r.getName();
		if (!uniqueRegionNames.containsKey(regionName)) {
			uniqueRegionNames.put(regionName, r.getRegionId());
			regionsMap.put(r.getRegionId(), regionName);
		}
	}

	// Create deduplicated list for search dropdown
	List<Region> deduplicatedRegions = new ArrayList<Region>();
	for (Map.Entry<String, Long> entry : uniqueRegionNames.entrySet()) {
		for (Region r : regions) {
			if (r.getRegionId() == entry.getValue().longValue()) {
				deduplicatedRegions.add(r);
				break;
			}
		}
	}
	regions = deduplicatedRegions;
%>
<script>
	var regionIdNameMap = new Map();
	<% for (Map.Entry<Long, String> entry : regionsMap.entrySet()) {%>
			regionIdNameMap.set("<%=entry.getKey()%>","<%=entry.getValue()%>");
	<%}%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableTaxPolicy"
	datatableColumns="
		checkbox,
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
	hiddenColumnsIndex="1,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23"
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
         <%=SearchCriteriasHelper.getCriteriaByList(regions, "RegionId", "Name") %>
  	 </searchColumnValues>
  	 <fnrender columnIndex="3">
			return regionIdNameMap.get(row['regionId@stateName']); 
	</fnrender>
</alepo-datatable:datatable>