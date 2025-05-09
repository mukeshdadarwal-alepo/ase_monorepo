<%@ include file="../init.jsp"%>
<%@page import="java.util.Date"%>

<%
	String passwordPattern = null;
	
	try {
		List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil
				.getCustomerPasswordPolicies(0, 1);
		if (!CollectionUtils.isEmpty(customerPasswordPolicyList)) {
			CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
			passwordPattern = customerPasswordPolicy.getPattern();
			passwordPattern = passwordPattern.replace("\\", "\\\\");
		}
	} catch (Exception e) {
	}
	Map<String, String> promotionalCodeMap = ConfUtil.getInstance().getKeyValues("[PromotionalCode]", "admin.conf");
	String promotionalCodeRegistration= promotionalCodeMap.get("EnablePromotionalCodeRegistration");

	Map<String, String> paymentMethodSubscriptionMap = ConfUtil.getInstance().getKeyValues("[paymentmethods]", "admin.conf");
	paymentMethodSubscriptionMap.remove("10");
	request.setAttribute("paymentMethodSubscriptionMap", paymentMethodSubscriptionMap);
	request.setAttribute("invoicePreferences", ConfUtil.getInstance().getConfiguration("admin"," ","invoicePreference"));
	request.setAttribute("preferedCurrencyMap", ConfUtil.getInstance().getConfiguration("admin", "", "PreferredCurrency"));
	request.setAttribute("discountPoliciesList", DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies());
	Date date=new Date();
	request.setAttribute("currentDate",date);
	//	 request.setAttribute("", ConfUtil.getInstance().getConfiguration(subSystemId, subSystemType, configGroup))

%>
<script type="text/javascript">
	jQuery(document).ready(function() {
	    $("#selMulti").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		$('#paymentResponsible').attr('checked','checked');
		$('#paymentResponsibleContainer').hide();
		$('#enableSelfCare').change(function() {
				var enableSelfCareValue=$("input[name=enableSelfCare]").val();
				if(enableSelfCareValue=="true")
					enableSelfCareValue="false";
				else
					enableSelfCareValue="true";
				$("input[name=enableSelfCare]").val(enableSelfCareValue);
			});
		$('#mbrUserName-error').remove();
        $('<label id="mbrUserName-error" class="error" for="mbrUserName">This field is required.</label>').insertAfter('#search-container');
		$('#paymentResponsible').change(function() {
			var paymentResponsibleValue=$("input[name=paymentResponsible]").val();
				if(paymentResponsibleValue=="true")
					paymentResponsibleValue="false";
				else
					paymentResponsibleValue="true";
				$("input[name=paymentResponsible]").val(paymentResponsibleValue);
		});
	$("#remove").hide();
	});
	
	function hideView(accountType) 
	{ 
		if (accountType.value == 2)
		{
			$('#paymentResponsible').removeAttr('checked');
			$('#paymentResponsibleContainer').show();
	    } 
		else 
		{
			$('#paymentResponsible').attr('checked','checked');
	    	$('#paymentResponsibleContainer').hide();
	    }
	}

	function isStrongPassword() 
	{
		if (document.getElementById('forcePassword').checked
				|| document.getElementById('passwordId').value == '') {
			$('.response').remove();
			return true;
		} else {
			var passwordField = $("#passwordId").val();
			var regExp = new RegExp("<%= passwordPattern %>");
			var validPassword = regExp.test(passwordField);
			if (!(validPassword)) {
				showErrorAlert('releaseId', 'The password must be of minimum 8 characters and it should consists of at least three of Uppercase Letters or Lowercase Letters, Special Characters and/or Numerals');
				$("#passwordId").val("");
				$("#confirmPasswordId").val("");
				return false;
			} else {
				$('.response').remove();
				return true;
			}
		}
	}

function removeOfferDetails(){
document.getElementById("promotionalCode").value="";
$("#offerDesc").remove();
$("#remove").hide();
$("input[name=offerId]").val("");
$("input[name=promotionalOfferName]").val("");
$("input[name=promotionalDiscountIndex]").val("");
$("input[name=searchCouponCodes]").show();
}
</script>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<div id="passwordAlert"></div>
<div class="">
<form id="subscriptionId">
    <div class="alepo-card-body">
	<div class="col-md-12 px-4">
		<alepo-core:div class="row">
			<%	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
  					<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
			<%	} %>
			<alepo-core:div class="col-md-6">
				<alepo-core:div class="row" dependson="subscriberId">
					<label for="userId"><alepo-core:message key="USER_I_D" dependson="subscriberId" /></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input  name="subscriberId" class="UserIdCheck "   maxlength="253" id="subscriberId"/>
				</alepo-core:div>
                
                <alepo-core:div class="row" dependson="invoicePreference">
							<label><alepo-core:message key="INVOICE_PREFERENCE" dependson="invoicePreference"/></label>
						</alepo-core:div>
                <alepo-core:div class="row pb-2">
							<alepo-core:select name="invoicePreference" id="invoicePreference">
								<c:forEach var="choice" items="${invoicePreferences}">
									<option value="${choice.key}">${choice.value}</option>
							 	</c:forEach>
							</alepo-core:select>
				</alepo-core:div>
				
				<alepo-core:div class="row">
						<label><alepo-core:message key="DISCOUNT_POLICY_INDEX" /></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:select name="discountPolicyIndex" multiple="multiple" id="selMulti" class="">
						<c:forEach items="${discountPoliciesList}" var="discountPolicy">
							<c:if test="${discountPolicy.type != '3'}">
								<c:set var="showPolicy" value="false" />
								<c:choose>
									<c:when test="${empty discountPolicy.startDate and empty discountPolicy.endDate}">
										<c:set var="showPolicy" value="true" />
									</c:when>
									<c:when test="${not empty discountPolicy.startDate and empty discountPolicy.endDate}">
										<c:if test="${currentDate.after(discountPolicy.startDate)}">
										<c:set var="showPolicy" value="true" />
										</c:if>
									</c:when>
									<c:when test="${empty discountPolicy.startDate and not empty discountPolicy.endDate}">
										<c:if test="${currentDate.before(discountPolicy.endDate)}">
											<c:set var="showPolicy" value="true" />
										</c:if>
									</c:when>
									<c:otherwise>
										<c:if test="${currentDate.after(discountPolicy.startDate) and currentDate.before(discountPolicy.endDate)}">
											<c:set var="showPolicy" value="true" />
										</c:if>
									</c:otherwise>
								</c:choose>
								<c:if test="${showPolicy}">
									<option value="${discountPolicy.discountPolicyIndex}">${discountPolicy.discountPolicyName}</option>
								</c:if>
							</c:if>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:div>
				
				<alepo-core:div class="row" dependson="isMBR">
					<label for="isMBR"><alepo-core:message key="Account Type" /></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2" dependson="isMBR">
					<alepo-core:select name="isMBR" id="isMBR" onchange="hideView(this);">
						<option value="0">Individual Account</option>
						<option value="1">Root Account</option>
						<option value="2">Child Account</option>
					</alepo-core:select>
				</alepo-core:div>

				<div id="mbrUserContainer">
	                <div id="parentBlock">
						<alepo-core:div class="row">
		                    <label><alepo-core:message key="Select Parent" /></label>
		                </alepo-core:div>
		                <alepo-core:div class="row pb-2">
		                    <div class="search-input-container" id="search-container">
		                        <input type="hidden" name="mbrUserIndex" id="mbrUserIndex" value="">
		                        <input type="text" name="mbrUserName" id="mbrUserName" readonly="readonly" class="form-control required" value="">
		                        <portlet:renderURL var="mbrSearchUrl" windowState="<%= LiferayWindowState.POP_UP.toString() %>">
		                            <portlet:param name="mvcPath" value="/addcustomerwizard/user_popup.jsp" />
		                            <portlet:param name="CMD" value="parent_popup" />
		                        </portlet:renderURL>
		                        <button type="button" name="search" class="search-icon-button" onclick="var acWindow = modalPopup('<liferay-ui:message key="PARENT_USER"/>','<%=mbrSearchUrl%>',700, 600); acWindow.focus();">
		                            <i class="fa-solid fa-magnifying-glass gray-icon"></i>
		                        </button>
		                    </div>
						</alepo-core:div>
	                </div>
                </div>
			</alepo-core:div>

			<alepo-core:div class="col-md-6">
				<alepo-core:div class="row pb-2 pt-4  mt-1 px-0 autouserid" dependson="userGenerateModeAdmin">
					<label>
						<input type="checkbox" name="userGenerateModeAdmin" OnChange="getAutoUserId();"/>
						<alepo-core:message key="AUTO_GENERATE_ID" /></label>
				</alepo-core:div>

				<alepo-core:div class="row py-2 px-0 pb-2 pt-3 mt-1">
					<alepo-core:div class="col-6 px-0 pt-3 pb-2 mt-1" dependson="forceChangePassword">
						<label for="forceChangePassword">
						<alepo-core:check name="forceChangePassword" checked="false" value="false" class="" />
						<alepo-core:message key="FORCE_CHANGE_PASSWORD" /></label>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="row pb-2 pt-4 mt-1 px-0" dependson="itemizedBill">
							<label for="itemizedBill">
							<alepo-core:check checked="false" id="itemizedBill" name="itemizedBill"  class=""/>
							<alepo-core:message key="ITEMIZED_BILL" /></label>
				</alepo-core:div>

				<alepo-core:div id="paymentResponsibleContainer" class="row pb-2 mt-3 pt-4 px-0">
                   <label for="paymentResponsible">
                        <alepo-core:check checked="false" name="paymentResponsible" id="paymentResponsible" class=""/>
                        <alepo-core:message key="PAYMENT_RESPONSIBLE" /></label>
                        <input type="hidden" name="paymentResponsible" value="false" />
                 </alepo-core:div>

			</alepo-core:div>
		</alepo-core:div>
	</div>
    </div>
</form>
</div>
