<jsp:directive.page isELIgnored="false" />
<jsp:directive.page
	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page
	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.model.BillTestTarget" />
<jsp:directive.page
	import="com.alepo.product.ase.service.BillTestTargetLocalServiceUtil" />
<jsp:directive.page import="java.util.List" />
<jsp:directive.page import="com.liferay.portal.SystemException" />
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>

<%String pushVariables = "ADD_NO_SELECT=ADD_NO_SELECT";
	List<Plan> allPlans=PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
	List<Plan> plans = new ArrayList<Plan>();
	BillingPolicy billingPolicy;
	for(Plan plan:allPlans){
		billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(plan.getBillingPolicyIndex());
		if(!billingPolicy.getIsPrepaid()){
			plans.add(plan);
		}
	}
%>
<liferay-portlet:renderURL windowState="exclusive"
	varImpl="importTargetListURL">
	<portlet:param name="struts_action" value="/ase/billtesttarget_import" />
	<portlet:param name="CMD" value="importtargetlist" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL windowState="exclusive"
	varImpl="addCustomersToTargetListURL">
	<portlet:param name="struts_action" value="/ase/billtesttarget_view" />
	<portlet:param name="deleteItem" value="replaceDeleteItem" />
	<portlet:param name="CMD" value="addcustomers" />

</liferay-portlet:renderURL>

<script type="text/javascript">
$(document).ready(function(){
  
 });

function importCustomersToTargetList(){
	var importTargetListURL="${importTargetListURL}";
	
	modalPopup("Import", importTargetListURL);
}
function addCustomers(){
	var form = document.getElementById("oTableBillTestCustomer-list");
	var items = form.elements.namedItem("deleteItem");
	
	var deleteItem = "";
	if(typeof items.length === 'undefined'){
		deleteItem = items.value;
	}
	else{
		for (i=0; i< items.length;i++)
		{
			//alert(items[i].checked);
			if(items[i].checked)
			{
				//alert(deleteItem +"-"+ items[i].value);
				deleteItem = deleteItem + items[i].value + ",";
			}
		}
		if(deleteItem==""){
			alert("Please select 1 or more record(s)");
			return;
		}
	deleteItem = deleteItem.substring(0, deleteItem.length-1);
	}
	
	
	//alert(deleteItem);
	var addCustomersToTargetListURL = "${addCustomersToTargetListURL}";
	addCustomersToTargetListURL = addCustomersToTargetListURL.replace('replaceDeleteItem',deleteItem);
	modalPopup("Add Subscribers To Target List", addCustomersToTargetListURL);
}

</script>

<ul class="tabs ui-tabs">

	<li class="current first"
		id="_subscriberdetails_WAR_subscribermanagement5231_tabs1ListTabsId">
		<span> List </span>
	</li>
	<li class="toggle last"><a href="/group/admin/test-bill-view"
		id="tabs1TabsBack">« Back</a></li>
</ul>

<alepo-datatable:datatable tableIdentifier="oTableBillTestCustomer"
	datatableColumns="
				table.users.userid,
				table.userdetails.firstname,
				checkbox"
	searchColumns="
				table.users.userid,
				[d]table.bills.billstartdate,
				[d]table.userdetails.createdate,
				table.plans.planname"
	queryId="billtestcustomer.list" languageKeyPrefix="BILLTESTCUSTOMERS"
	entityClass="<%=BillTestTarget.class.getName()%>" addVisible="false"
	deleteVisible="false" pushVariables="<%=pushVariables%>"
	searchColumnCount="2">
	
	<searchColumnCriterias columnName="table.plans.planname">            
	</searchColumnCriterias>
	<searchColumnValues columnName="table.plans.planname">
        <%= SearchCriteriasHelper.getCriteriaByList(plans, "planName", "planName")%>
	 </searchColumnValues>
	<actionHTML> <alepo-core:button
		id="add-customer-to-list-button" class="add-button"
		languageKey="ADD_TO_TEST_TARGET" onClick="javascript:addCustomers();" />
	<alepo-core:button id="import-customer-to-list-button"
		class="import-button add-button" languageKey="IMPORT_TO_TEST_TARGET"
		onClick="javascript:importCustomersToTargetList();" /> </actionHTML>

</alepo-datatable:datatable>

