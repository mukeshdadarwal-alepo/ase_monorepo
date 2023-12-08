<%@ include file="../init.jsp"%>






<%
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0, PlanLocalServiceUtil.getPlansCount());
%>

<alepo-datatable:datatable tableIdentifier="oTableRewardPointPolicies"	
	datatableColumns="
		table.rp.rewardPointPolicyIndex,
		table.rewardPlan.planName,
		table.rp.rewardPoints,
		table.rp.amount,
		checkbox"
	searchColumns="
		table.rewardPlan.planName"
	queryId="REWARDPOINTPOLICIES.LIST"
	languageKeyPrefix="REWARDPOINTPOLICIES"
	entityClass="<%=RewardPointPolicies.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 		
	hidddenColumnsIndex="0"
	deleteCMD="deleteRewardPointPolicies" 
	addVisible="true"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<searchColumnValues columnName="table.rewardPlan.planName">
         =All,<%=SearchCriteriasHelper.getCriteriaByList(planList, "planName", "planName", false) %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.rewardPlan.planName">
	</searchColumnCriterias>
</alepo-datatable:datatable>