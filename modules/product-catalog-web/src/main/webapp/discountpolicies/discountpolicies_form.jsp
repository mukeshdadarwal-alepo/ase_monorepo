<jsp:directive.page isELIgnored="false"/>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="java.util.Date"%>

<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>

<jsp:directive.page import="com.alepo.product.ase.model.DiscountPolicies" />
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />

<%@ include file="../init.jsp"%>
<jsp:include page="../js/banktypes.js.jsp"/>
<script src="${pageContext.request.contextPath}/html/js/discountPolicy.js?t=<%=new Date()%>"></script>
<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=new Date()%>"></script>

<portlet:actionURL var="createURL">
	<portlet:param name="struts_action" value="/ase/discountpolicies_action"/>
	<portlet:param name="CMD" value="addDiscountPolicy"/>
	<portlet:param name="ENTITY" value="com.alepo.product.ase.model.DiscountPolicies"/>
	<portlet:param name="generatePrimaryKey" value="true"/>
</portlet:actionURL>

<%
	PortletURL postRequest = renderResponse.createActionURL();
	postRequest.setParameter("struts_action","/ase/discountpolicies_action");
	postRequest.setWindowState(LiferayWindowState.EXCLUSIVE);
    
	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	request.setAttribute("discountsMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts"));
	request.setAttribute("gLcodeMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "GLCode"));
%>


<script type="text/javascript">
	var postRequest ="<%=postRequest%>";

	function onSuccessExecute(data)
	{
	    document.getElementById('alepo-discountpolicies-fm').reset();  
	    onChangeDiscountType($("#type").val());
	    otablediscountpolicies.fnDraw(true);
	}

	function onfailureExecute(data)
	{
		otablediscountpolicies.fnDraw(true);
	} 

	$("#reset-button").click(function() {
		resetForm('alepo-discountpolicies-fm');
		onChangeDiscountType($("#type").val());
		checkInvoiceTotal();
		getPromotionOffers();
	});

 	$('#ignoreInvoiceTotal').click(function() {
       checkInvoiceTotal();
    });
 	
 	function checkInvoiceTotal()
 	{
		if($('#ignoreInvoiceTotal').is(':checked'))
     	{
        	$('.dollarPercentDiscount').hide();
          	$('#percentDiscount').val("");
     	}
     	else
     	{
        	$('.dollarPercentDiscount').show();
		}
 	}
 	
	jQuery(document).ready(function() 
	{
		getPromotionOffers();
		makeAjaxSubmit('alepo-discountpolicies-fm', true, true);
		$('.queryrule').hide();
		loadBankLabelsWithUnit();
		onChangeDiscountType($("#type").val());
		
		showProrateCheckBox();
	});
	
	function showProrateCheckBox(){
		$("#PRORATEFLATDISCOUNT").show();
		$("#PRORATEFLATDISCOUNT").val("0");
	}
	
	var validate = function(e) {
        var t = e.value;
        e.value = (t.indexOf(".") >= 0) ? (t.substr(0, t.indexOf(".")) + t.substr(t.indexOf("."), 3)) : t;
    }
</script>

<form id="alepo-discountpolicies-fm" name="fm" action="<%=createURL%>" method="POST">
    <fieldset>
        <legend>
            <alepo-core:message key="DISCOUNT_POLICIES" />
        </legend>
        <table class="taglib-search-iterator" width="100%">
        	<tr valign="top">
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator">
		                <alepo-core:tr dependson="discountPolicyName">
		                    <alepo-core:td>
		                        <label for="discountPolicyName">
		                            <alepo-core:message key="DISCOUNT_POLICY_NAME" dependson="discountPolicyName" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="discountPolicyName"  class=""name="discountPolicyName" maxlength="255"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                 <alepo-core:tr dependson="description" >
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="DISCOUNT_DESCRIPTION" dependson="description" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea id="discountDescription" name="description" style="height: 48px;" />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="active" dependson="active">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="ACTIVE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left">
		                        <alepo-core:check id="active" name="active" checked="true" />
		                    </alepo-core:td>
		                </alepo-core:tr>
						<alepo-core:tr class="availableFrom" dependson="availableFrom">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="AVAILABLE_FROM" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left" dependson="availableFrom">
		                        <alepo-core:input type="text" name="startDate" readonly="readonly" id="startDate"  class="dateTime" value=''></alepo-core:input>
							</alepo-core:td>
		                </alepo-core:tr>
						<alepo-core:tr class="availableTo" dependson="availableTo">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="AVAILABLE_UNTIL" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left" dependson="availableTo">
		                        <alepo-core:input type="text" name="endDate" readonly="readonly" id="endDate"  class="dateTime" value=''></alepo-core:input>
							</alepo-core:td>
		                </alepo-core:tr>
		              <alepo-core:tr dependson="promotionOffer">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="PROMOTION_OFFER" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:select id="promotionOfferId" name="promotionOfferId" onchange="loadDescription()">
		                           	<option value="">--select offer--</option> 
		                        </alepo-core:select>
		                        <span class="offerDescription"></span>
		                    </alepo-core:td>
		              </alepo-core:tr>
		                <alepo-core:tr dependson="type">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="DISCOUNT_TYPE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:select name="type" id="type" onChange="onChangeDiscountType(this.value);showHideProrateCheckBox()"  >
		                            <c:forEach items="${discountsMap}" var="discountEntry">
		                                <option value="${discountEntry.key}" <c:out value="${'0'==discountEntry.key?'selected':''}" /> >${discountEntry.value}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="queryrule" dependson="rule">
		                    <alepo-core:td>
		                        <label>
		                           <img class="icon" src="/wintersky-theme/images/spacer.png" onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><liferay-ui:message key="TT_RULE"/></font>')" style="background-image: url('/wintersky-theme/images/common/.sprite.png'); background-position: 50% -240px; background-repeat: no-repeat; height: 16px; width: 16px;">
		                            <alepo-core:message key="DISCOUNT_RULE" dependon="rule" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <textarea name="rule" height: 100px;" id="rule"></textarea>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="referralCount" dependson="referralCount">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="REFERRAL_COUNT" dependon="referralCount" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input name="referralCount" id="referralCount" class="digits" />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="minReferralRevenue" dependson="minReferralRevenue">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="MIN_REFERRAL_REVENUE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="minReferralRevenue" type="text" name="minReferralRevenue" class="digits"/><%=currencySymbol%>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="ignoreInvoiceTotal" dependson="ignoreInvoiceTotal">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="IGNORE_INVOICE_TOTAL" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left">
		                        <alepo-core:check id="ignoreInvoiceTotal" name="ignoreInvoiceTotal" checked="" />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="dollarPercentDiscount" dependson="percentDiscount">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="DOLLAR_PERCENT_DISCOUNT" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input type="text" id="percentDiscount" name="percentDiscount" min="0" max="100" class="number"/><b>(%)
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr dependson="fixedDiscount">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="DOLLAR_FIXED_DISCOUNT" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="dollarFixedDiscount" type="text" name="fixedDiscount" class="number"/><%=currencySymbol%>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr dependson="creditGlCode">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="CREDIT_GL_CODE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:select id="creditGlCode" name="creditGlCode">
		                            <c:forEach items="${gLcodeMap}" var="glCodeEntry">
		                                <option value="${glCodeEntry.key}" <c:out value="${'515'==glCodeEntry.key?'selected':''}" />>${glCodeEntry.value}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:td>
		                </alepo-core:tr>
                        <alepo-core:tr class="PRORATEFLATDISCOUNT" dependson="PRORATEFLATDISCOUNT" id="PRORATEFLATDISCOUNT" >
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="PRORATE_FLAT_DISCOUNT" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left">
		                        <alepo-core:check name="PRORATEFLATDISCOUNT" checked="" onchange="checkProrateFlatDiscount()"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                
		                <alepo-core:tr dependson="priority">
		                    <alepo-core:td>
		                        <label>
									<liferay-ui:icon-help message="Enter the priority order in which multiple policies associated to the user will get applied; lowest the number, highest the priority; Limit: 0-999"/>
		                            <alepo-core:message key="PRIORITY_DISCOUNT_POLICIES" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="priority" name="priority" class="number" type="text" min="0" max="999" oninput="this.value=(parseInt(this.value)||0)" />
		                    </alepo-core:td>
		                </alepo-core:tr>
						<alepo-core:tr dependson="cap">
		                    <alepo-core:td>
		                        <label>
									<liferay-ui:icon-help message="Define maximum discount amount given by this policy beyond which this policy will not be applied to the customer"/>
		                            <alepo-core:message key="CAPPING_AMOUNT_DISCOUNT_POLICIES" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="cap" name="cap" class="number" type="text" min="0" oninput="validate(this)" /><%=currencySymbol%>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
            		 </table>
				</alepo-core:td>
				<td width="50%">
					<table>
					</table>
				<td>
			</tr>
        </table>
        <br/>
        <hr/>
        <br/>
        <div class="actions">
            <alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateDiscountPolicy(this);showProrateCheckBox();" dependson="save"/>
            <alepo-core:button id="reset-button" languageKey="RESET"/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="otablediscountpolicies_cancelPage()"/>
        </div>
    </fieldset>
</form>