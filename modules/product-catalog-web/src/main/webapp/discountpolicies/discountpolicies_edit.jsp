<%@ include file="../init.jsp"%>
<%
    
PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
//postRequest.setParameter("mvcPath","/ase/discountpolicies_action");
postRequest.setWindowState(LiferayWindowState.NORMAL);
	String sd = ""; 
	String ed = ""; 
	String recId = request.getParameter("recId");
	DiscountPolicies discountPolicies = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(recId));
	request.setAttribute("discountPolicies",discountPolicies);
	
	PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	updateURL.setParameter("ENTITY", DiscountPolicies.class.getName());
	updateURL.setParameter("CMD", "updateDiscountPolicy");
	updateURL.setParameter("mvcPath", "/ase/discountpolicies_action");
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	request.setAttribute("discountsMap",ConfUtil.getInstance().getKeyValues( "[Discounts]","rbs.conf"));
	request.setAttribute("gLcodeMap",ConfUtil.getInstance().getKeyValues( "[GLCode]","Message.properties"));
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");

%>
<script src="<%=ctxPath%>/js/discountPolicy.js?t=<%=new Date()%>"></script>
<script type="text/javascript">
	var postRequest ="<%=postRequest%>";
	var selectedOfferID="<%=discountPolicies.getPromotionOfferId()%>";
	$(document).ready(function() 
	{	
		onChangeDiscountType("<%=discountPolicies.getType()%>");
		if(<%=discountPolicies.isIgnoreInvoiceTotal()%>)
		{
			$('.percentDiscount','#alepo-discountpolicies-updatefm').hide();
		}
	});

	jQuery(document).ready(function() 
	{	
		makeAjaxSubmit('alepo-discountpolicies-updatefm', false, true);
		fetchbankValues();
		loadBankLabelsWithUnit();
		getPromotionOffers(selectedOfferID);
		showHideProrateCheckBox();
		datepickerDestroyandRecreate();
	});
	
	function onSuccessExecute(data)
	{
		otablediscountpolicies.draw(true);
	}
	
	function renderStringUrl(){
		var returnurl = location.href='<%=renderURL.toString()%>';
		return returnurl;
	}

	
	$(function()
			{
			    $('#ignoreInvoiceTotalValueEdit','#alepo-discountpolicies-updatefm').click(function() {
			        if($('#ignoreInvoiceTotalValueEdit','#alepo-discountpolicies-updatefm').is(':checked'))
			        {  
						 $('.percentDiscount','#alepo-discountpolicies-updatefm').hide();
			             $('#percentDiscount','#alepo-discountpolicies-updatefm').val("");
			        }
			        else
			        {
			        	$('.percentDiscount','#alepo-discountpolicies-updatefm').show();
					}
			    });
		    });
  			
</script>
<alepo-core:div class="card">
<form id="alepo-discountpolicies-updatefm" name="updatefm" action="<%=updateURL%>" method="POST">
	<input type="hidden" name="discountPolicyIndex" value="<%=discountPolicies.getDiscountPolicyIndex() %>" />
		<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="DISCOUNT_POLICIES"/></h4>
		<div class="alepo-card-body border-bottom card-border-color">
 			<alepo-core:div class="taglib-search-iterator">			
			<alepo-core:div class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-6 pb-2" dependson="discountPolicyName">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DISCOUNT_POLICY_NAME" dependson="discountPolicyName"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="discountPolicyName" maxlength="255" class="required" value="${discountPolicies.discountPolicyName}"/>
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="row px-4 active" dependson="active">
						<alepo-core:div class="row pt-4">
							<alepo-core:check id="active" name="active" checked="${discountPolicies.active eq true}"/>
							<label><alepo-core:message key="ACTIVE"/></label>
					</alepo-core:div>
				</alepo-core:div>
				
				
				<%	if(discountPolicies.getStartDate() != null) {
					sd = AjaxHelper.formatDate(discountPolicies.getStartDate());
				}
				if(discountPolicies.getEndDate() != null) {
					ed = AjaxHelper.formatDate(discountPolicies.getEndDate());
				}	%>
				<alepo-core:div class="col-md-6 pb-2 availableFrom" dependson="availableFrom">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="AVAILABLE_FROM" />
							</label>
						</alepo-core:div>
						<alepo-core:div class="row" dependson="availableFrom">
							<alepo-core:input type="text" name="startDate" readonly="readonly" id="startDate"  class="dateTime" value="<%=sd%>"></alepo-core:input>
						</alepo-core:div>
				</alepo-core:div>	
				<alepo-core:div class="col-md-6 pb-2 availableTo" dependson="availableTo">
						<alepo-core:div class="row">
							<label>
								<alepo-core:message key="AVAILABLE_UNTIL" />
							</label>
						</alepo-core:div>
						<alepo-core:div class="row" dependson="availableTo">
							<alepo-core:input type="text" name="endDate" readonly="readonly" id="endDate"  class="dateTime" value="<%=ed%>"></alepo-core:input>
						</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 pb-2" dependson="description">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DISCOUNT_DESCRIPTION"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:textarea name="description" id="description" class="">${discountPolicies.description}</alepo-core:textarea>
						</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 pb-2" dependson="promotionOffer">
						<alepo-core:div class="row">
							<label><alepo-core:message key="PROMOTION_OFFER"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:select id="promotionOfferId" name="promotionOfferId" onchange="loadDescription()">
								<option value="">--select offer--</option>
							</alepo-core:select>
							<i id="offerDescription" class="fa-solid fa-circle-question pt-2" title="This shows the description of promotional offer." style="color: black;"></i>
							<alepo-core:textarea name="offerdetails" id="offerdetails" class="" style="display:none;">${discountPolicies.offerDetails}</alepo-core:textarea>
						</alepo-core:div>
				</alepo-core:div>
		
				<alepo-core:div class="col-md-6 pb-2" dependson="type">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DISCOUNT_TYPE"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:select name="type" id="type" onChange="onChangeDiscountType(this.value);showHideProrateCheckBox()">
								<c:forEach items="${discountsMap}" var="discountEntry">
									<option value="${discountEntry.key}" <c:out value="${discountPolicies.type==discountEntry.key?'selected':''}"/> >${discountEntry.value}</option>
								</c:forEach>
							</alepo-core:select>
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 queryrule" dependson="rule">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DISCOUNT_RULE"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<textarea name="rule" id="rule" class="">${discountPolicies.rule}</textarea>
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 referralCount" dependson="referralCount">
						<alepo-core:div class="row">
							<label><alepo-core:message key="REFERRAL_COUNT"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="referralCount" id="referralCount" class="digits" value="${discountPolicies.referralCount}"/>
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 minReferralRevenue" dependson="minReferralRevenue">
						<alepo-core:div class="row">
							<label><alepo-core:message key="MIN_REFERRAL_REVENUE"/></label>
						</alepo-core:div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                  <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                              </div>
                              <alepo-core:input type="text" id="minReferralRevenue" name="minReferralRevenue" class="digits mx-0 prepend-left" value="${discountPolicies.minReferralRevenue}" />
                        </div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 ignoreInvoiceTotaledit" dependson="ignoreInvoiceTotal">
						<alepo-core:div class="row pt-4">
							<alepo-core:check id="ignoreInvoiceTotalValueEdit" value="${discountPolicies.ignoreInvoiceTotal==true}" name="ignoreInvoiceTotal" checked="${discountPolicies.ignoreInvoiceTotal==true}"/>
							<label><alepo-core:message key="IGNORE_INVOICE_TOTAL"/></label>
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 percentDiscount" dependson="percentDiscount">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DOLLAR_PERCENT_DISCOUNT"/></label>
						</alepo-core:div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left">(%)</span>
                              </div>
                              <alepo-core:input type="text" id="percentDiscount" name="percentDiscount" class="number mx-0 prepend-left" min="0" max="100" value="${discountPolicies.percentDiscount}" />
                        </div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="fixedDiscount">
						<alepo-core:div class="row">
							<label><alepo-core:message key="DOLLAR_FIXED_DISCOUNT"/></label>
						</alepo-core:div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                              </div>
                              <alepo-core:input type="text" id="dollarFixedDiscount" name="fixedDiscount" class="number mx-0 prepend-left" value="${discountPolicies.fixedDiscount}" />
                        </div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="creditGlCode">
						<alepo-core:div class="row">
							<label><alepo-core:message key="CREDIT_GL_CODE"/></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:select name="creditGlCode">
								<c:forEach items="${gLcodeMap}" var="glCodeEntry">
									<option value="${glCodeEntry.key}" <c:out value="${discountPolicies.creditGlCode==glCodeEntry.key?'selected':''}"/>>${glCodeEntry.value}</option>
								</c:forEach>
							</alepo-core:select>
						</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 pb-2 PRORATEFLATDISCOUNT" dependson="PRORATEFLATDISCOUNT" id="PRORATEFLATDISCOUNT" >
		                <alepo-core:div class="row">
		                        <label>
             			            <alepo-core:check id="PRORATEFLATDISCOUNT" name="PRORATEFLATDISCOUNT" value="${discountPolicies.prorateFlatDiscount==true}" checked="${discountPolicies.prorateFlatDiscount==true}" onchange="checkProrateFlatDiscount()"/>
		                            <alepo-core:message key="PRORATE_FLAT_DISCOUNT" />
		                        </label>
		                 </alepo-core:div>
		         </alepo-core:div>
		                
		          <alepo-core:div class="col-md-6 pb-2"  dependson="priority">
						<alepo-core:div class="row">
							<label>
								<liferay-ui:icon-help message="Enter the priority order in which multiple policies associated to the user will get applied; lowest the number, highest the priority; Limit: 0-999"/>
		                        <alepo-core:message key="PRIORITY_DISCOUNT_POLICIES" />
							</label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input id="priority" name="priority" class="number" type="text" value="${discountPolicies.priority}" min="0" max="999" oninput="this.value=(parseInt(this.value)||0)" />
						</alepo-core:div>
				  </alepo-core:div> 
				  
				  <alepo-core:div class="col-md-6 pb-2" dependson="cap">
						<alepo-core:div class="row">
							<label>
								<liferay-ui:icon-help message="Define maximum discount amount given by this policy beyond which this policy will not be applied to the customer"/>
		                        <alepo-core:message key="CAPPING_AMOUNT_DISCOUNT_POLICIES" />
							</label>
						</alepo-core:div>
              			<alepo-core:div class="row">
							<%double capAmount_ = discountPolicies.getCap(); %>
							<%=capAmount_%><%=" "+currencySymbol%>
						</alepo-core:div>
				  </alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
        </div>
        <alepo-core:div class="actions alepo-card-footer mx-2">
			<alepo-core:submit id="update-button"  languageKey="UPDATE" onclick="return validateDiscountPolicy(this);" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="update"/>
			<button type="button" class="cancel-button" onclick="renderStringUrl();">
                <i class="fa fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
            </button>
		</alepo-core:div>
</form>
</alepo-core:div>