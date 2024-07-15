<jsp:directive.include file="../init.jsp" />

<%
	actionURL.setParameter("CMD", "addRewardPointPolicies");
	actionURL.setParameter("ENTITY", RewardPointPolicies.class.getName());

	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	List<Plan> planList = null;
    
	try
	{
	  planList = PlanLocalServiceUtil.getAllNonConfigRewordPolicyPlans();
	}
	catch(Exception e)
	{}	
	request.setAttribute("planList", planList);
	request.setAttribute("currencySymbol", currencySymbol);
%>

<script type="text/javascript">
	function onSuccessExecute(data)
	{
		oTableRewardPointPolicies.draw(true);
	}
	function validateRewardPointPolicy()
	{
		return true;
	}

	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-RewardPointPolicy-fm', false, true);
		
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
	
	function navigateToList()
	{
		location.href='<%=renderURL.toString()%>';
	}
</script>
<alepo-core:div class="card">
<form id="alepo-RewardPointPolicy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="BONUSPOINTSBALANCES"/></h4>
	<div class="alepo-card-body border-bottom card-border-color">
	<alepo-core:div class="taglib-search-iterator">
		<alepo-core:div class="col-md-6 pb-2" dependson="planIndex">
			<alepo-core:div class="row">
				<label><alepo-core:message key="REWARDPOINTPOLICY_PlanName" dependson="planIndex"/></label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<alepo-core:select name="planIndex">
					<option value=""> None </option>
					<c:forEach items="${planList}" var="plan">
						<option value="${plan.planIndex}">${plan.planName}</option>
					</c:forEach>
				</alepo-core:select>
			</alepo-core:div>
			<alepo-core:div class="col-md-12">&nbsp;</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2" dependson="rewardPoints">
			<alepo-core:div class="row" dependson="rewardPoints">
				<label><alepo-core:message key="REWARDPOINTPOLICY_rewardPoints" dependson="rewardPoints"/></label>
			</alepo-core:div>
			<alepo-core:div class="row">
			<alepo-core:div class="col-md-5 pb-2 px-0" dependson="rewardPoints">
				<alepo-core:input type="text" name="rewardPoints" size="25" id="rewardPoints" class="rewardPoints digits"></alepo-core:input>
			</alepo-core:div>
 			<alepo-core:div class="col-md-1 pb-2 pt-1">=</alepo-core:div>
			<div class="input-group col-md-5 pb-2 px-0 mb-3" dependson="amount">
                  <div class="input-group-prepend">
                    <span class="input-group-text input-group-left">${currencySymbol}</span>
                  </div>
                    <alepo-core:input type="text" name="amount" size="25" id="amount" class="amount mx-0 prepend-left RegularExpression" expression="^\d*\.?([0-9]+)?$"></alepo-core:input>
            </div>
		</alepo-core:div>
	</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateRewardPointPolicy();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
		<button type="button" id="reset-button" onclick="resetForm('alepo-RewardPointPolicy-fm');">
            <i class="fa-solid  fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
        </button>
		<button type="button" id="cancel-button" onclick="navigateToList()">
            <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
        </button>
	</alepo-core:div>
	</div>
</form>
</alepo-core:div>