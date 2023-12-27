<%@ include file="../init.jsp"%>
<%
	List<Plan> planList = PlanLocalServiceUtil.getPlans(0, PlanLocalServiceUtil.getPlansCount());
%>

<alepo-datatable:datatable tableIdentifier="oTableRewardPointPolicies"	
	datatableColumns="
		checkbox,
		table.rp.rewardPointPolicyIndex,
		table.rewardPlan.planName,
		table.rp.rewardPoints,
		table.rp.amount"
	searchColumns="
		table.rewardPlan.planName"
	queryId="REWARDPOINTPOLICIES.LIST"
	languageKeyPrefix="REWARDPOINTPOLICIES"
	entityClass="<%=RewardPointPolicies.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addMvcPath="/rewardpointpolicies/rewardpointpolicies_form.jsp"
	updateMvcPath="/rewardpointpolicies/rewardpointpolicies_edit.jsp" 		
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	deleteCMD="deleteRewardPointPolicies" 
	addVisible="true"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	<searchColumnValues columnName="table.rewardPlan.planName">
         =All,<%=SearchCriteriasHelper.getCriteriaByList(planList, "planName", "planName", false) %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.rewardPlan.planName">
	</searchColumnCriterias>
</alepo-datatable:datatable>
