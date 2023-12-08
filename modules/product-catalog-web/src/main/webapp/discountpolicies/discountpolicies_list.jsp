


<%@ include file="../init.jsp"%>

<script src="/rating-charging-5.2.3.1/js/bankHelper.js?" />
<script src="/product-catalog-5.2.3.1/js/discountPolicy.js?" />



<%
	Map<String,String> discounts =  SystemConfigurationsLocalServiceUtil.getConfiguration("admin","Discounts");
%>

<script type="text/javascript">
	function getDiscountType(type) {
		if (type == 0){
			return  "<%=discounts.get("0")%>";
		}else if (type == 1){
			return  "<%=discounts.get("1")%>";
		}else if (type == 2){
			return  "<%=discounts.get("2")%>";
		}else if (type == 3){
			return  "<%=discounts.get("3")%>";
		}
	}	
</script>

<alepo-datatable:datatable tableIdentifier="otablediscountpolicies"	
	datatableColumns="
		table.discountpolicies.discountPolicyIndex,
		table.discountpolicies.discountPolicyName,
		table.discountpolicies.description,
		table.discountpolicies.referralCount,
		table.systemconfigPolicies.configvalue@CreditGlCode,
		table.discountpolicies.type,
		table.discountpolicies.noOfRentals,
		table.discountpolicies.priority,
		checkbox"
	searchColumns="table.discountpolicies.discountPolicyName,
	  table.discountpolicies.type"
	queryId="discountpolicies.list"
	languageKeyPrefix="DISCOUNT"
	entityClass="<%=DiscountPolicies.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0,6" 
	addVisible="true" 
	deleteVisible="true"
	deleteCMD="deleteDiscountPolicy"
    addUpdateWithPopup="false"
	showUpdateLink="true">
	<fnrender columnIndex="5"> 
    	return  getDiscountType(row[5])
	</fnrender>
	
	<searchColumnCriterias columnName="table.discountpolicies.type">
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.discountpolicies.type">
    	<%=SearchCriteriasHelper.getCriteriaByMap(discounts, true) %>
	</searchColumnValues>
	
</alepo-datatable:datatable>