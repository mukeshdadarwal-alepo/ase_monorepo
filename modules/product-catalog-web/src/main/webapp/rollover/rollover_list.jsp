<jsp:directive.page isELIgnored="false" />
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="java.util.Set"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="java.util.Map"/>
<jsp:directive.page import="java.util.HashMap"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:include page="../js/banktypes.js.jsp"></jsp:include>

<%
	actionURL.setParameter("struts_action", "/ase/rollover_action");
	renderURL.setParameter("struts_action", "/ase/rollover_action");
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
		    var url = returnRenderURL(oObj.aData[0]);
			return '<a href="'+ url +'">' + oObj.aData[1] +'<a>';
 		</fnrender>
		
		<fnrender columnIndex="3"> 
		   return getBankCatWithDataType(oObj.aData[3]);
		</fnrender>
		
</alepo-datatable:datatable> 