

<jsp:directive.include file="../init.jsp" />

<%
	String struts_path = "/ase/rewardpointpolicies_action";
	actionURL.setParameter("mvcPath", struts_path);
	actionURL.setParameter("CMD", "updateRewardPointPolicies");
	actionURL.setParameter("ENTITY", RewardPointPolicies.class.getName());

	String rewardPointPolicyIndex = (String) request.getParameter("recId");
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	Plan planObj = null;
    
	RewardPointPolicies rewardPointPolicyObj = RewardPointPoliciesLocalServiceUtil.getRewardPointPolicies(Long.parseLong(rewardPointPolicyIndex));
	try
	{
		
		planObj = PlanLocalServiceUtil.getPlan(rewardPointPolicyObj.getPlanIndex());
	}
	catch(Exception e)
	{}	
	
	
	
	
	request.setAttribute("rewardPointPolicyObj", rewardPointPolicyObj);
	request.setAttribute("rewardPointPolicyIndex", rewardPointPolicyIndex);
	request.setAttribute("planObj", planObj);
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
	function navigateToList()
	{
		location.href='<%=renderURL.toString()%>';
	}

	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-RewardPointPolicy-fm', false, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
<alepo-core:div class="card">
<form id="alepo-RewardPointPolicy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="BONUSPOINTSBALANCES"/></h4>
	<div class="alepo-card-body border-bottom card-border-color">
		<input type="hidden" name="rewardPointPolicyIndex" value="${rewardPointPolicyIndex}" />
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="col-md-6 pb-2" dependson="planIndex">
				<alepo-core:div class="row">
					<alepo-core:span class="planIndex">
						<label><alepo-core:message key="REWARDPOINTPOLICY_PlanName" dependson="planIndex"/></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<input type="text" readonly="readonly" value="<%=planObj.getPlanName() %>" size="25"/>
					<input type="hidden" name="planIndex" value="${planObj.planIndex}" />
				</alepo-core:div>
				<alepo-core:div class="col-md-12">&nbsp;</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2" dependson="rewardPoints">
				<alepo-core:div class="row" dependson="rewardPoints">
					<alepo-core:span class="rewardPoints">
						<label><alepo-core:message key="REWARDPOINTPOLICY_rewardPoints" dependson="rewardPoints"/></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:div class="col-md-5 pb-2 px-0" dependson="rewardPoints">
						<alepo-core:input type="text" name="rewardPoints" size="25" id="rewardPoints" class="rewardPoints" value="${rewardPointPolicyObj.rewardPoints}" ></alepo-core:input>
					</alepo-core:div>
					<alepo-core:div class="col-md-1 pb-2 pt-1">=</alepo-core:div>
					<div class="input-group col-md-5 pb-2 px-0 mb-3" dependson="amount">
                          <div class="input-group-prepend">
                            <span class="input-group-text input-group-left">${currencySymbol}</span>
                          </div>
                            <alepo-core:input type="text" name="amount" size="25" id="amount" class="amount mx-0 prepend-left RegularExpression" expression="^\d*\.?([0-9]+)?$" value="${rewardPointPolicyObj.amount}"></alepo-core:input>
                    </div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:submit id="update-button" languageKey="UPDATE" onclick="return validateRewardPointPolicy();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
			<button type="button" class="cancel-button" onclick="navigateToList();">
                <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
            </button>
		</alepo-core:div>
	</div>
</form>
</alepo-core:div>