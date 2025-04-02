<%@ include file="../init.jsp"%>


<portlet:actionURL var="createURL">
	<portlet:param name="CMD" value="addDiscountPolicy"/>
	<portlet:param name="ENTITY" value="com.alepo.se.crm.pc.model.DiscountPolicies"/>
	<portlet:param name="generatePrimaryKey" value="true"/>
</portlet:actionURL>

<%
	PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	//postRequest.setParameter("mvcPath","/ase/discountpolicies_action");
	postRequest.setWindowState(LiferayWindowState.POP_UP);
     
    
	Map<String, String> currencySymbolMap = ConfUtil.getConfiguration("admin","","Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	request.setAttribute("discountsMap",ConfUtil.getConfiguration("admin","","Discounts"));
	request.setAttribute("gLcodeMap",ConfUtil.getConfiguration("admin","","GLCode"));
	
	
%>
<script src="<%=ctxPath%>/js/discountPolicy.js?t=<%=new Date()%>"></script>
<script type="text/javascript">
var postRequest ="<%=postRequest%>";

function onSuccessExecute(data)
{
    document.getElementById('alepo-discountpolicies-fm').reset();  
    onChangeDiscountType($("#type").val());
    otablediscountpolicies.draw(true);
}

function onfailureExecute(data)
{
	otablediscountpolicies.draw(true);
} 


function renderStringUrl(){
	var returnurl = location.href='<%=renderURL.toString()%>';
	return returnurl;
}


$("#reset-button").click(function(){
	resetForm('alepo-discountpolicies-fm');
	onChangeDiscountType($("#type").val());
	checkInvoiceTotal();
	getPromotionOffers();
});

 $('#ignoreInvoiceTotal').click(function()
    {
       checkInvoiceTotal();
    });
 
 function checkInvoiceTotal(){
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
<alepo-core:div class="card">
<form id="alepo-discountpolicies-fm" name="fm" action="<%=createURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="DISCOUNT_POLICIES" /></h4>
        <div class="alepo-card-body border-bottom card-border-color">
        <alepo-core:div class="taglib-search-iterator">
					<alepo-core:div class="row px-4 taglib-search-iterator">
				    <alepo-core:div class="col-md-6 pb-2" dependson="discountPolicyName">
				        <alepo-core:div class="row">
				            <label for="discountPolicyName">
				                <alepo-core:message key="DISCOUNT_POLICY_NAME" dependson="discountPolicyName" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:input id="discountPolicyName" class="" name="discountPolicyName" maxlength="255" />
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="description">
				        <alepo-core:div class="row">
				            <label>
				                <alepo-core:message key="DISCOUNT_DESCRIPTION" dependson="description" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:textarea id="discountDescription" name="description"/>
				        </alepo-core:div>
				    </alepo-core:div>

					<alepo-core:div class="col-md-6 pb-2 availableFrom" dependson="availableFrom">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="AVAILABLE_FROM" />
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row" dependson="availableFrom">
		                        <alepo-core:input type="text" name="startDate" readonly="readonly" id="startDate"  class="dateTime" value=''></alepo-core:input>
							</alepo-core:div>
		            </alepo-core:div>
		            
					<alepo-core:div class="col-md-6 pb-2 availableTo" dependson="availableTo">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="AVAILABLE_UNTIL" />
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row"dependson="availableTo">
		                        <alepo-core:input type="text" name="endDate" readonly="readonly" id="endDate"  class="dateTime" value=''></alepo-core:input>
							</alepo-core:div>
		             </alepo-core:div>
		             
		             <alepo-core:div class="col-md-6 pb-2 active" dependson="active">
				        <alepo-core:div class="row pt-2 pb-2">
				            <label>
				            	 <alepo-core:check id="active" name="active" checked="true" />
				                <alepo-core:message key="ACTIVE" />
				            </label>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2">
				    </alepo-core:div>
					<div class="col-md-12 h-line"></div>
				    <alepo-core:div class="col-md-6 pb-2" dependson="type">
				        <alepo-core:div class="row">
				            <label>
				                <alepo-core:message key="DISCOUNT_TYPE" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:select name="type" id="type" onChange="onChangeDiscountType(this.value);showHideProrateCheckBox()">
				                <c:forEach items="${discountsMap}" var="discountEntry">
				                    <option value="${discountEntry.key}" <c:out value="${'0'==discountEntry.key?'selected':''}" /> >${discountEntry.value}</option>
				                </c:forEach>
				            </alepo-core:select>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="promotionOffer">
				        <alepo-core:div class="row">
				            <label>
				            	<i id="offerDescription" class="fa-solid fa-circle-question pt-2" title="This shows the description of promotional offer." style="color: black;"></i>
				                <alepo-core:message key="PROMOTION_OFFER" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:select id="promotionOfferId" name="promotionOfferId" onchange="loadDescription()">
				                <option value="">--select offer--</option>
				            </alepo-core:select>
				            <alepo-core:textarea name="offerdetails" id="offerdetails" class="" style="display:none;"></alepo-core:textarea>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 ignoreInvoiceTotal" dependson="ignoreInvoiceTotal">
				        <alepo-core:div class="row pt-2">
				            <label>
				            	 <alepo-core:check id="ignoreInvoiceTotal" name="ignoreInvoiceTotal" checked="" />
				                <alepo-core:message key="IGNORE_INVOICE_TOTAL" />
				            </label>
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 PRORATEFLATDISCOUNT" dependson="PRORATEFLATDISCOUNT" id="PRORATEFLATDISCOUNT" >
		                    <alepo-core:div class="row pt-2">
		                        <label>
		                        	<alepo-core:check name="PRORATEFLATDISCOUNT" checked="" onchange="checkProrateFlatDiscount();"/>
		                            <alepo-core:message key="PRORATE_FLAT_DISCOUNT" />
		                        </label>
		             		</alepo-core:div>
		             </alepo-core:div>
		             
				    <alepo-core:div class="col-md-6 pb-2 referralCount" dependson="referralCount">
				        <alepo-core:div class="row">
				            <label>
				                <alepo-core:message key="REFERRAL_COUNT" dependon="referralCount" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <alepo-core:input name="referralCount" id="referralCount" class="digits" />
				        </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 mt-2 minReferralRevenue" dependson="minReferralRevenue">
				        <alepo-core:div class="row">
				            <label>
				                <alepo-core:message key="MIN_REFERRAL_REVENUE" />
				            </label>
				        </alepo-core:div>
                        <div class="input-group row pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                              </div>
                             <alepo-core:input id="minReferralRevenue" type="text" name="minReferralRevenue" class="digits mx-0 prepend-left"/>
                        </div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 pt-1" dependson="fixedDiscount">
				            <alepo-core:div class="row">
				                <label>
				                    <alepo-core:message key="DOLLAR_FIXED_DISCOUNT" />
				                </label>
				            </alepo-core:div>
                            <div class="input-group row mb-2 pr-4">
                                  <div class="input-group-prepend">
                                    <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                                  </div>
                                  <alepo-core:input id="dollarFixedDiscount" type="text" name="fixedDiscount" class="number mx-0 prepend-left" />
                            </div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 dollarPercentDiscount" id="dollarPercentDiscount" dependson="percentDiscount">
				        <alepo-core:div class="row">
				            <label id="percentage">
				                <alepo-core:message key="DOLLAR_PERCENT_DISCOUNT" />
				            </label>
				        </alepo-core:div>
                        <div class="input-group row pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left" id="percentageSign">(%)</span>
                              </div>
                             <alepo-core:input type="text" id="percentDiscount" name="percentDiscount" min="0" max="100" class="number mx-0 prepend-left" />
                        </div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2" dependson="creditGlCode">
				            <alepo-core:div class="row">
				                <label>
				                    <alepo-core:message key="CREDIT_GL_CODE" />
				                </label>
				            </alepo-core:div>
				            <alepo-core:div class="row">
				                <alepo-core:select id="creditGlCode" name="creditGlCode">
				                    <c:forEach items="${gLcodeMap}" var="glCodeEntry">
				                        <option value="${glCodeEntry.key}" <c:out value="${'515'==glCodeEntry.key?'selected':''}" /> >${glCodeEntry.value}</option>
				                    </c:forEach>
				                </alepo-core:select>
				            </alepo-core:div>
				    </alepo-core:div>
				    
				    <alepo-core:div class="col-md-6 pb-2 queryrule" dependson="rule">
				        <alepo-core:div class="row">
				            <label>
				                <img class="icon" src="/wintersky-theme/images/spacer.png" onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><liferay-ui:message key="TT_RULE"/></font>')" style="background-image: url('/wintersky-theme/images/common/.sprite.png'); background-position: 50% -240px; background-repeat: no-repeat; height: 16px; width: 16px;">
				                <alepo-core:message key="DISCOUNT_RULE" dependon="rule" />
				            </label>
				        </alepo-core:div>
				        <alepo-core:div class="row">
				            <textarea name="rule" id="rule"></textarea>
				        </alepo-core:div>
				    </alepo-core:div>

		             <alepo-core:div class="col-md-6 pb-2" dependson="priority">
		                    <alepo-core:div class="row">
		                        <label>
									<liferay-ui:icon-help message="Enter the priority order in which multiple policies associated to the user will get applied; lowest the number, highest the priority; Limit: 0-999"/>
		                            <alepo-core:message key="PRIORITY_DISCOUNT_POLICIES" />
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:input id="priority" name="priority" class="number" type="text" min="0" max="999" oninput="this.value=(parseInt(this.value)||0)" />
		                    </alepo-core:div>
		            </alepo-core:div>
		           
				    <alepo-core:div class="col-md-6 pb-2" dependson="cap">
		                    <alepo-core:div class="row">
		                        <label>
									<liferay-ui:icon-help message="Define maximum discount amount given by this policy beyond which this policy will not be applied to the customer"/>
		                            <alepo-core:message key="CAPPING_AMOUNT_DISCOUNT_POLICIES" />
		                        </label>
		                    </alepo-core:div>
                            <div class="input-group row mb-3 pr-4">
                                  <div class="input-group-prepend">
                                    <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                                  </div>
                                   <alepo-core:input id="cap" name="cap" type="text" min="0" oninput="validate(this)" class="number mx-0 prepend-left"/>
                            </div>
		             </alepo-core:div>

				</alepo-core:div>
	      </alepo-core:div>
        </div>
        <alepo-core:div class="actions alepo-card-footer mx-2">
			<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateDiscountPolicy(this);" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
            <alepo-core:button id="reset-button" languageKey="RESET" iconClass="fa-solid fa-arrows-rotate btn-outline-icon"/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="renderStringUrl();"/>
        </alepo-core:div>
</form>
</alepo-core:div>