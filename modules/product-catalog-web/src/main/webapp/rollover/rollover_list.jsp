<jsp:directive.include file="../init.jsp" />
<%
	actionURL.setParameter("mvcPath", "/rollover/rollover_form.jsp");
	renderURL.setParameter("mvcPath", "/rollover/rollover_edit.jsp");
	renderURL.setParameter("recId", "replaceRecId");
	renderURL.setParameter("CMD", "edit");
	
	Map<String, String> bankMap = ConfUtil.getInstance().getKeyValues("[BankCategory]", "admin.conf");
	bankCategoryMap = new HashMap<String, String>();
	bankCategoryKeySet = bankMap.keySet();
	setIterator = bankCategoryKeySet.iterator();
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
				checkbox,
				table.rolloverpolicies.rolloverpolicyindex,
				table.rolloverpolicies.rolloverpolicyname,
				table.rolloverpolicies.description,
				table.rolloverpolicies.bankcategory" 
		searchColumns="
				table.rolloverpolicies.rolloverpolicyname,
				table.rolloverpolicies.bankcategory"
		queryId="rolloverpolicies.list" 
		entityClass="<%=RolloverPolicies.class.getName()%>"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		addMvcPath="/rollover/rollover_form.jsp"
		hidddenColumnsIndex="1"
		deleteKeyColumnIndex="1"
		deleteVisible="true" 
		addVisible="true"
		languageKeyPrefix="ROLLOVERPOLICIES"
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		deleteCMD="deleteRolloverPolicies"
		aaSorting="[[ 2, 'asc' ]]">  
		
		<searchColumnCriterias columnName="table.rolloverpolicies.bankcategory">        
		</searchColumnCriterias>
		
		<searchColumnValues columnName="table.rolloverpolicies.bankcategory">
			<%=SearchCriteriasHelper.getCriteriaByMap(bankCategoryMap, true) %>
		</searchColumnValues>
		
		<fnrender columnIndex="2"> 
		    var url = returnRenderURL(row['rolloverpolicyindex']);
			return '<a href="'+ url +'"><i class="fa-solid fa-pen pr-1"></i>' + row['rolloverpolicyname'] +'<a>';
 		</fnrender>
		
		<fnrender columnIndex="4"> 
		   return getBankCatWithDataType(row['bankcategory']);
		</fnrender>
		
</alepo-datatable:datatable> 