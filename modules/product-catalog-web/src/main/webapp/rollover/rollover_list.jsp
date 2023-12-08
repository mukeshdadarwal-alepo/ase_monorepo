

<jsp:directive.include file="../init.jsp" />








<jsp:include page="../js/banktypes.js.jsp"></jsp:include>

<%
	actionURL.setParameter("mvcPath", "/ase/rollover_action");
	renderURL.setParameter("mvcPath", "/ase/rollover_action");
	renderURL.setParameter("recId", "replaceRecId");
	renderURL.setParameter("CMD", "edit");
	
	Map<String, String> bankMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	Map<String, String> bankCategoryMap = new HashMap<String, String>();
	Set<String> bankCategoryKeySet = bankMap.keySet();
	Iterator<String> setIterator = bankCategoryKeySet.iterator();
	while(setIterator.hasNext()) 
	{
	    String key = setIterator.next();
		String value = bankMap.get(key);
		bankCategoryMap.put(key,value);
	}
%>
<script type="text/javascript">

	var jsBankCategoryMap = new Map();

	$(document).ready(function(){
		<%
			Set<String> jsKS = bankMap.keySet();
			Iterator<String> jsItt = jsKS.iterator();
			while(jsItt.hasNext()) 
			{
			    String key = jsItt.next();
			    String value = bankMap.get(key);
		%>
				jsBankCategoryMap.set('<%=key%>','<%=value %>');
		<%}%>
	});
	
	function getBankCatWithDataType(category) {
		var bankCat = getCategoryValue(category);
		return bankCat+getBankTypeUnitAndValue(bankCat)[0];
	}
	
	function returnRenderURL(recId){
		var renderURL='<%=renderURL%>';
		renderURL = renderURL.replace('replaceRecId', recId);
		return renderURL;
	}


</script>

<alepo-datatable:datatable tableIdentifier="oTableRolloverPolicy" 
		datatableColumns="
				table.rolloverpolicies.rolloverpolicyindex,
				table.rolloverpolicies.rolloverpolicyname,
				table.rolloverpolicies.description,
				table.rolloverpolicies.bankcategory,
				checkbox" 
		searchColumns="
				table.rolloverpolicies.rolloverpolicyname,
				table.rolloverpolicies.bankcategory"
		queryId="rolloverpolicies.list" 
		entityClass="<%=RolloverPolicies.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
		hidddenColumnsIndex="0"
		deleteVisible="true" 
		addVisible="true"
		languageKeyPrefix="ROLLOVERPOLICIES"
		showUpdateLink="true" 
		addUpdateWithPopup="false"
		deleteCMD="deleteRolloverPolicies"
		aaSorting="[[ 1, 'asc' ]]" 		>  
		
		<searchColumnCriterias columnName="table.rolloverpolicies.bankcategory">        
		</searchColumnCriterias>
		
		<searchColumnValues columnName="table.rolloverpolicies.bankcategory">
			<%=SearchCriteriasHelper.getCriteriaByMap(bankCategoryMap, true) %>
		</searchColumnValues>
		
		<fnrender columnIndex="1"> 
		    var url = returnRenderURL(row[0]);
			return '<a href="'+ url +'">' + row[1] +'<a>';
 		</fnrender>
		
		<fnrender columnIndex="3"> 
		   return getBankCatWithDataType(row[3]);
		</fnrender>
		
</alepo-datatable:datatable> 