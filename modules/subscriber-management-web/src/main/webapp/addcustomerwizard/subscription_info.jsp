<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import= "org.apache.commons.collections.CollectionUtils"/>
<jsp:directive.page import= "com.alepo.product.ase.service.CustomerPasswordPolicyLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.CustomerPasswordPolicy"/>
<jsp:directive.page import= "com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.DiscountPolicies"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page  import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.include file="../init.jsp" />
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
	//	 request.setAttribute("", ConfUtil.getInstance().getConfiguration(subSystemId, subSystemType, configGroup))

%>
<script type="text/javascript">
	jQuery(document).ready(function() {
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
				$('#passwordAlert')
						.html(
								'<div class="response portlet-msg-error">The password must be of minimum 8 characters and it should consists of at least three of Uppercase Letters or Lowercase Letters, Special Characters and/or Numerals</div>');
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
<form id="subscriptionId">
	<table class="taglib-search-iterator" style="width:100%">
		<alepo-core:tr>
			<alepo-core:td width="50%">
				<table class="taglib-search-iterator">
					<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
  							<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
					<%	} %>
					<alepo-core:tr>
						<alepo-core:td >
							<label for="userId"><alepo-core:message key="USER_I_D" dependson="subscriberId" /></label>
						</alepo-core:td>
						<alepo-core:td >
							<alepo-core:input  name="subscriberId" class="UserIdCheck "   maxlength="253" id="subscriberId"/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr >
						<alepo-core:td>
							<label for="password"><alepo-core:message key="PASSWORD"  dependson="password"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:password  name="password" onblur="isStrongPassword();" style="width: 200px;" autocomplete="off" class="" maxlength="64" id="passwordId"/>
							<br/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td >
							<label for="password"><alepo-core:message key="CONFIRM_PASSWORD" dependson="confirmPassword" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:password name="confirmPassword" onblur="chkPWD();" id="confirmPasswordId" style="width: 200px;" class="" autocomplete="off" maxlength="64" />
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label><alepo-core:message key="DISCOUNT_POLICY_INDEX" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:select name="discountPolicyIndex" multiple="multiple" id="selMulti"  class="">
								<c:forEach items="${discountPoliciesList}" var="discountPolicies"> 
									<!-- The below condition is added to not list out 'Advance Payment Promotion' at the time of user registration. -->
									<c:if test = "${discountPolicies.type!='3'}">
									<option value="${discountPolicies.discountPolicyIndex}">${discountPolicies.discountPolicyName}</option>
									</c:if>
								</c:forEach>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<%if(promotionalCodeRegistration.equals("1")){%>
					<alepo-core:tr id="offerDet">
						<alepo-core:td><label> <alepo-core:message key="PROMOTIONAL_COUPON_CODE" /></label></alepo-core:td>
								<alepo-core:td>
								<alepo-core:input type="text" readonly="readonly" id="promotionalCode"  value="" name="promotionalCode" class="" />
									<portlet:renderURL var="couponCodeByUrl" windowState="pop_up">
											<portlet:param name="struts_action" value="/ase/addcustomerwizard_action" />
											<portlet:param name="CMD" value="couponCode_popup" />
									</portlet:renderURL>
									<input type="button" name="searchCouponCodes" id="search-button" onclick="var acWindow = modalPopup('Apply Coupon Code','${couponCodeByUrl}'); acWindow.focus();" class="hight22px">
									<a href="javascript: void(0);" id="remove" style="color:#0080C0" onClick="removeOfferDetails()">&nbsp;Remove&nbsp;</a>	
							</alepo-core:td>							
							</alepo-core:tr>
					<input type="hidden" name="offerId" value=""/>
    	    <input type="hidden" name="promotionalOfferName" value=""/>
           <input type="hidden" name="promotionalDiscountIndex" value=""/>
					<span id="couponCodeDesc"/>
					<%}%>
					<alepo-core:tr>
						<alepo-core:td>
							<label for="isMBR"><alepo-core:message key="Account Type" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:select name="isMBR" id="isMBR" onchange="hideView(this);">
								<option value="0">Individual Account</option>
								<option value="1">Root Account</option>
								<option value="2">Child Account</option>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr><td></td>
						<alepo-core:td id="mbrUserContainer" colspan="2">
							<alepo-core:div id="parentBlock">
								<input type="hidden" name="mbrUserIndex" id="index" value="">
								<input type="text"  name="mbrUserName" readonly="readonly" class="" id="name" value="">
								<portlet:renderURL var="mbrSearchUrl" windowState="<%= LiferayWindowState.POP_UP.toString() %>">
									<portlet:param name="struts_action" value="/ase/addcustomerwizard_action" />
									<portlet:param name="CMD" value="parent_popup" />
								</portlet:renderURL>
								<input type="button" name="search" id="search-button" onclick="var acWindow = modalPopup('Parent User','<%=mbrSearchUrl%>'); acWindow.focus();"/>
							</alepo-core:div>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<td><label><alepo-core:message key="PREFERRED_CURRENCY"/></label></td>
						<alepo-core:td>
							<alepo-core:select name="preferredCurrency"  class="">
								<c:forEach var="entry" items="${preferedCurrencyMap}">
									<option value="${entry.key}">${entry.key}</option>
								</c:forEach>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label>
								<alepo-core:message key="PAYMENT_METHOD" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:select  name="paymentMethod"class="" id="paymentMethod">
								<c:forEach var="entry" items="${paymentMethodSubscriptionMap}">
									<option value="${entry.key}">${entry.value}</option>
							 	</c:forEach>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td><label><alepo-core:message key="GRACE_PERIOD_DAYS_ACCOUNT" /></label></alepo-core:td>
						<alepo-core:td><alepo-core:input maxlength="6" class="digits" name="gracePeriodDays" /><b> days</b> </alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="invoicePreference" >
						<alepo-core:td>
							<label><alepo-core:message key="INVOICE_PREFERENCE" dependson="invoicePreference"/></label>
						</alepo-core:td>
						<alepo-core:td >
							<alepo-core:select name="invoicePreference" id="invoicePreference">
								<c:forEach var="choice" items="${invoicePreferences}">
									<option value="${choice.key}">${choice.value}</option>
							 	</c:forEach>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</alepo-core:td>
			<alepo-core:td valign="top" width="50%">
				<table class="taglib-search-iterator">
					<alepo-core:tr>
						<alepo-core:td class="autouserid">
							<label><alepo-core:message key="AUTO_GENERATE_ID" /></label>
						</alepo-core:td>
						<alepo-core:td class="autouserid" width="80%">
							<input type="checkbox" name="userGenerateModeAdmin" OnChange="getAutoUserId();"/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label for="forcePassword"><alepo-core:message key="BYPASS_PASSWORD_POLICY" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:check name="forcePassword" class="" id="forcePassword" value="true" checked="true"/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
							<label for="enableSelfCare"><alepo-core:message key="ENABLE_SELF_CARE" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:check checked="false" id="enableSelfCare" name="enableSelfCareCheckBox"  class=""/>
							<input type="hidden" name="enableSelfCare" value="true" />
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td nowrap="nowrap">
							<label for="forceChangePassword" style="white-space: nowrap;"><alepo-core:message key="FORCE_CHANGE_PASSWORD" /></label>
						</alepo-core:td>
						<alepo-core:td nowrap="nowrap">
							<alepo-core:check name="forceChangePassword" checked="false" value="false" class="" />
						</alepo-core:td>
					</alepo-core:tr>					
					<alepo-core:tr id="paymentResponsibleContainer">
						<alepo-core:td nowrap="nowrap">
							<label for="paymentResponsible"><alepo-core:message key="PAYMENT_RESPONSIBLE" /></label>
						</alepo-core:td>
						<alepo-core:td nowrap="nowrap">
							<alepo-core:check checked="false" name="paymentResponsible" id="paymentResponsible" class=""/>
							<input type="hidden" name="paymentResponsible" value="false" />
						</alepo-core:td>
					</alepo-core:tr>
					
					<alepo-core:tr>
						<alepo-core:td nowrap="nowrap">
							<label for="itemizedBill"><alepo-core:message key="ITEMIZED_BILL" /></label>
						</alepo-core:td>
						<alepo-core:td nowrap="nowrap">
							<alepo-core:check checked="false" id="itemizedBill" name="itemizedBill"  class=""/>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
</form>