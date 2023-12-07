<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.include file="../init.jsp" />

<%
	

	String struts_path = "/ase/rewardpointpolicies_action";
	actionURL.setParameter("struts_action", struts_path);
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
		<table class="taglib-search-iterator" style="width:40%">
			<alepo-core:tr dependson="planIndex">
				<alepo-core:td>
						<label><alepo-core:message key="REWARDPOINTPOLICY_PlanName" dependson="planIndex"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:select name="planIndex">
						<option value=""> None </option>
						<c:forEach items="${planList}" var="plan">
							<option value="${plan.planIndex}">${plan.planName}</option>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:td>
				<alepo-core:td colspan="2">&nbsp;</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="rewardPoints">
				<alepo-core:td dependson="rewardPoints" >
						<label><alepo-core:message key="REWARDPOINTPOLICY_rewardPoints" dependson="rewardPoints"/></label>
				</alepo-core:td>
				<alepo-core:td dependson="rewardPoints" style="width:30%">
					<alepo-core:input type="text" name="rewardPoints" size="25" id="rewardPoints" class="rewardPoints digits" ></alepo-core:input>
				</alepo-core:td>
			   <alepo-core:td>=</alepo-core:td>
				<alepo-core:td dependson="amount">
					<span>${currencySymbol}&nbsp;</span><alepo-core:input type="text" name="amount" size="25" id="amount" class="amount RegularExpression" expression="^\d*\.?([0-9]+)?$" ></alepo-core:input>
					
				</alepo-core:td>
			</alepo-core:tr>
		</table>
	</fieldset>
	<br/>
	<hr/>
	<br/>	
	<div class="actions">
		<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateRewardPointPolicy();" dependson="save"/>
		<input id="reset-button" type="button" onclick="resetForm('alepo-RewardPointPolicy-fm');" value="<liferay-ui:message key="RESET" />">
		<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="oTableRewardPointPolicies_cancelPage()"> 
	</div>
</form>