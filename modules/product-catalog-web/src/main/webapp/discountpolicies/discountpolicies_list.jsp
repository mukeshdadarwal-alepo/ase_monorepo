<%@ include file="../init.jsp"%>

<%
Map<String,String> discounts =  ConfUtil.getConfiguration("admin","","Discounts");
%>

<script type="text/javascript">
	function getDiscountType(type) {
		if (type == 0){
			return  "<%=discounts.get("0")%>";
		}
		else if (type == 1){
			return  "<%=discounts.get("1")%>";
		}else if (type == 2){
			return  "<%=discounts.get("2")%>";
		}
	}	
</script>
<script src="<%=ctxPath%>/js/discountPolicy.js?">
</script>
<alepo-datatable:datatable tableIdentifier="otablediscountpolicies"	
	datatableColumns="
		checkbox,
		table.discountpolicies.discountPolicyIndex,
		table.discountpolicies.discountPolicyName,
		table.discountpolicies.description,
		table.discountpolicies.referralCount,
		table.systemconfigPolicies.configvalue@CreditGlCode,
		table.discountpolicies.type,
		table.discountpolicies.noOfRentals,
		table.discountpolicies.priority"
	searchColumns="table.discountpolicies.discountPolicyName,
	  table.discountpolicies.type"
	queryId="discountpolicies.list" 	
	languageKeyPrefix="DISCOUNT"
	entityClass="<%=DiscountPolicies.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/discountpolicies/discountpolicies_form.jsp"
	updateMvcPath="/discountpolicies/discountpolicies_edit.jsp" 		
	hidddenColumnsIndex="1,7" 
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	addVisible="true" 
	deleteVisible="true"
	deleteCMD="deleteDiscountPolicy"
    addUpdateWithPopup="false"
	showUpdateLink="true">
	<fnrender columnIndex="6"> 
       return  getDiscountType(row['type']);
	</fnrender>
	<searchColumnCriterias columnName="table.discountpolicies.type">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.discountpolicies.type">
       <%=SearchCriteriasHelper.getCriteriaByMap(discounts, true) %>
	 </searchColumnValues>

</alepo-datatable:datatable>