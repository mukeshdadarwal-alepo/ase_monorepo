<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.include file="../init.jsp" />

<%
	String struts_path = "/ase/rewardpointpolicies_action";
	actionURL.setParameter("struts_action", struts_path);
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
	function validateRewardPointPolicy()
	{
		return true;
	}

	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-RewardPointPolicy-fm', false, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
<form id="alepo-RewardPointPolicy-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<fieldset>
		<br/>
		<br/>
		<input type="hidden" name="rewardPointPolicyIndex" value="${rewardPointPolicyIndex}" />
		<table class="taglib-search-iterator" style="width:40%">
			<alepo-core:tr dependson="planIndex">
				<alepo-core:td valign="top">
					<alepo-core:span class="planIndex">
						<label><alepo-core:message key="REWARDPOINTPOLICY_PlanName" dependson="planIndex"/></label>
					</alepo-core:span>
				</alepo-core:td>
				<alepo-core:td>
					<input type="text" readonly="readonly" value="<%=planObj.getPlanName() %>" size="25"/>
					<input type="hidden" name="planIndex" value="${planObj.planIndex}" />
				</alepo-core:td>
				<alepo-core:td colspan="2">&nbsp;</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="rewardPoints">
				<alepo-core:td dependson="rewardPoints" valign="top">
					<alepo-core:span class="rewardPoints">
						<label><alepo-core:message key="REWARDPOINTPOLICY_rewardPoints" dependson="rewardPoints"/></label>
					</alepo-core:span>
				</alepo-core:td>
				<alepo-core:td dependson="rewardPoints" style="width:30%">
					<alepo-core:input type="text" name="rewardPoints" size="25" id="rewardPoints" class="rewardPoints" value="${rewardPointPolicyObj.rewardPoints}" ></alepo-core:input>
				</alepo-core:td>
				<alepo-core:td>=</alepo-core:td>
				<alepo-core:td dependson="amount">
					${currencySymbol}&nbsp;<alepo-core:input type="text" name="amount" size="25" id="amount" class="amount RegularExpression" expression="^\d*\.?([0-9]+)?$" value="${rewardPointPolicyObj.amount}"></alepo-core:input>
					
				</alepo-core:td>
			</alepo-core:tr>
		</table>
	</fieldset>
	<br/>
	<hr/>
	<br/>	
	<div class="actions">
		<alepo-core:submit id="update-button" languageKey="UPDATE" onclick="return validateRewardPointPolicy();" dependson="update"/>
		<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="oTableRewardPointPolicies_cancelPage()"> 
	</div>
</form>