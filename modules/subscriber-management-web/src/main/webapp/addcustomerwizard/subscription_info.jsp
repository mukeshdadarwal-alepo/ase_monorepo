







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
				<alepo-core:div class="row">
					<label for="userId"><alepo-core:message key="USER_I_D" dependson="subscriberId" /></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:input  name="subscriberId" class="UserIdCheck "   maxlength="253" id="subscriberId"/>
				</alepo-core:div>

				<alepo-core:div class="row">
					<label for="password"><alepo-core:message key="PASSWORD"  dependson="password"/></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:password  name="password" onblur="isStrongPassword();" autocomplete="off" class="" maxlength="64" id="passwordId"/>
					<br/>
				</alepo-core:div>

				<alepo-core:div class="row">
                     <label for="password"><alepo-core:message key="CONFIRM_PASSWORD" dependson="confirmPassword" /></label>
                </alepo-core:div>
                <alepo-core:div class="row pb-2">
                      <alepo-core:password name="confirmPassword" onblur="chkPWD();" id="confirmPasswordId" class="" autocomplete="off" maxlength="64" />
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

				<alepo-core:div class="row">
					<label for="isMBR"><alepo-core:message key="Account Type" /></label>
				</alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:select name="isMBR" id="isMBR" onchange="hideView(this);">
						<option value="0">Individual Account</option>
						<option value="1">Root Account</option>
						<option value="2">Child Account</option>
					</alepo-core:select>
				</alepo-core:div>

				<alepo-core:div class="row">
					<label>
					<alepo-core:message key="PAYMENT_METHOD" /></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:select  name="paymentMethod" id="paymentMethod">
						<c:forEach var="entry" items="${paymentMethodSubscriptionMap}">
							<option value="${entry.key}">${entry.value}</option>
					 	</c:forEach>
					</alepo-core:select>
				</alepo-core:div>

				<alepo-core:div id="paymentResponsibleContainer" class="row mt-1 pt-4 px-0">
                   <label for="paymentResponsible">
                        <alepo-core:check checked="false" name="paymentResponsible" id="paymentResponsible" class=""/>
                        <alepo-core:message key="PAYMENT_RESPONSIBLE" /></label>
                        <input type="hidden" name="paymentResponsible" value="false" />
                 </alepo-core:div>

			</alepo-core:div>

			<alepo-core:div class="col-md-6">
				<alepo-core:div class="row pb-2 pt-4  mt-1 px-0 autouserid">
					<label>
						<input type="checkbox" name="userGenerateModeAdmin" OnChange="getAutoUserId();"/>
						<alepo-core:message key="AUTO_GENERATE_ID" /></label>
				</alepo-core:div>

				<alepo-core:div class="row py-2 px-2 pb-2 pt-4 mt-1">
					<alepo-core:div class="row px-1 pt-2">
						<label for="forcePassword">
						<alepo-core:check name="forcePassword" class="" id="forcePassword" value="true" checked="true"/>
						<alepo-core:message key="BYPASS_PASSWORD_POLICY" /></label>
					</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="row py-2 px-0 pb-2 pt-3 mt-1">
					<alepo-core:div class="col-6 px-0 pt-3 pb-2 mt-1">
						<label for="forceChangePassword">
						<alepo-core:check name="forceChangePassword" checked="false" value="false" class="" />
						<alepo-core:message key="FORCE_CHANGE_PASSWORD" /></label>
					</alepo-core:div>
					<alepo-core:div class="col-6 pt-3 pb-2 mt-1">
						<label for="enableSelfCare">
                      	<alepo-core:check checked="false" id="enableSelfCare" name="enableSelfCareCheckBox"  class=""/>
                      	<alepo-core:message key="ENABLE_SELF_CARE" /></label>
                      	<input type="hidden" name="enableSelfCare" value="true" />
					</alepo-core:div>

				</alepo-core:div>
				<alepo-core:div class="row pb-2 pt-4 pb-2 mt-1 px-0">
							<label for="itemizedBill">
							<alepo-core:check checked="false" id="itemizedBill" name="itemizedBill"  class=""/>
							<alepo-core:message key="ITEMIZED_BILL" /></label>
				</alepo-core:div>

				<%if(promotionalCodeRegistration.equals("1")){%>
					<alepo-core:div id="offerDet" class="pb-2 pt-2 mt-1">
						<alepo-core:div class="row"><label> <alepo-core:message key="PROMOTIONAL_COUPON_CODE" /></label></alepo-core:div>
								<alepo-core:div class="row">
									<portlet:renderURL var="couponCodeByUrl" windowState="pop_up">
											<portlet:param name="mvcPath" value="/addcustomerwizard/couponCode_popup.jsp" />
											<portlet:param name="CMD" value="couponCode_popup" />
									</portlet:renderURL>
									<alepo-core:buttonsearch id="promotionalCode" inputValue="" readOnly="readonly" buttonName="searchCouponCodes" buttonClass="" iconClass="" name="promotionalCode" popuptitle="APPLY_COUPON_CODE" modalurl='<%=couponCodeByUrl%>' popupwidth="700" popupheight="600" popupId="" />
									<a href="javascript: void(0);" id="remove" onClick="removeOfferDetails()">&nbsp;Remove&nbsp;</a>
					           </alepo-core:div>
					</alepo-core:div>
					<input type="hidden" name="offerId" value=""/>
    	   			 <input type="hidden" name="promotionalOfferName" value=""/>
          			 <input type="hidden" name="promotionalDiscountIndex" value=""/>
					<span id="couponCodeDesc"/>
				<%}%>

				<alepo-core:div class="row"><label><alepo-core:message key="PREFERRED_CURRENCY"/></label></alepo-core:div>
				<alepo-core:div class="row pb-2">
					<alepo-core:select name="preferredCurrency"  class="">
						<c:forEach var="entry" items="${preferedCurrencyMap}">
							<option value="${entry.key}">${entry.key}</option>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:div>

				<alepo-core:div class="row"><label><alepo-core:message key="GRACE_PERIOD_DAYS_ACCOUNT" /></label></alepo-core:div>
					<div class="input-group row  pr-3 mb-2">
                      <alepo-core:input maxlength="6" class="digits" name="gracePeriodDays" />
                 	</div>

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
                    </div>
                </alepo-core:div>
                </div>
			</alepo-core:div>
		</alepo-core:div>
	</div>
    </div>
</form>
</div>