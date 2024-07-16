<jsp:directive.include file="../init.jsp" />

<%
	String pushVariables = "ADD_NO_SELECT=ADD_NO_SELECT";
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
<liferay-portlet:renderURL windowState="pop_up" varImpl="importTargetListURL">
	<portlet:param name="mvcPath" value="/billtesttarget/importtargetlist_form.jsp" />
	<portlet:param name="CMD" value="importtargetlist" />
</liferay-portlet:renderURL>

<liferay-portlet:renderURL windowState="pop_up"
	varImpl="addCustomersToTargetListURL">
	<portlet:param name="mvcPath" value="/billtesttarget/addcustomerstotargetlist_form.jsp" />
	<portlet:param name="deleteItem" value="replaceDeleteItem" />
	<portlet:param name="CMD" value="addcustomers" />

</liferay-portlet:renderURL>

<script type="text/javascript">
$(document).ready(function(){
  
 });

function importCustomersToTargetList(){
	var importTargetListURL="${importTargetListURL}";
	modalPopup("Import", importTargetListURL, '530', '450');
}
function addCustomers(){
	var items = document.getElementsByName("deleteItem");
	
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
	var addCustomersToTargetListURL = "${addCustomersToTargetListURL}";
	addCustomersToTargetListURL = addCustomersToTargetListURL.replace('replaceDeleteItem',deleteItem);
	modalPopup('<liferay-ui:message key="ADD_TO_TARGET_LIST"/>', addCustomersToTargetListURL, '430', '400');
}

function getBackUrl()
{
	location.href='<%=renderURL.toString()%>';
}
</script>

<div class="row">
	<div class="col-12 ">
		<a href="javascript: ;;" id="backUrl" style="float:right" onclick="getBackUrl();"><liferay-ui:message key="BACK" /></a>
	</div>
</div>

<alepo-datatable:datatable tableIdentifier="oTableBillTestCustomer"
	datatableColumns="
		checkbox,
		table.users.userid,
		table.UserDetails.firstName"
	searchColumns="
		table.users.userid,
		[d]table.bills.billstartdate,
		[d]table.userdetails.createdate,
		table.plans.planname"
	queryId="billtestcustomer.list" languageKeyPrefix="BILLTESTCUSTOMERS"
	entityClass="<%=BillTestTarget.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	deleteVisible="false" 
	pushVariables="<%=pushVariables%>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	searchColumnCount="2"
	deleteKeyColumnIndex="1">
	
	<searchColumnCriterias columnName="table.plans.planname">            
	</searchColumnCriterias>
	<searchColumnValues columnName="table.plans.planname">
        <%= SearchCriteriasHelper.getCriteriaByList(plans, "planName", "planName")%>
	 </searchColumnValues>
	 
	<actionHTML> 
		<alepo-core:button id="import-customer-to-list-button" class="add-button oTableBillTestCustomer_delete-button d-flex align-items-center" languageKey="IMPORT_TO_TEST_TARGET" iconClass="fa-solid fa-file-import btn-icon mr-1" onClick="javascript:importCustomersToTargetList();" />
		<alepo-core:button id="add-customer-to-list-button" class="add-button d-flex align-items-center" iconClass="fa-solid fa-plus btn-icon mr-1"  languageKey="ADD_TO_TEST_TARGET" onClick="javascript:addCustomers();" />
	</actionHTML>

</alepo-datatable:datatable>