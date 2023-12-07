<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="org.apache.commons.lang.StringEscapeUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.DiscountPolicies"/>
<jsp:directive.page import="com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>

<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>

<%@ include file="../init.jsp"%>
<jsp:include page="../js/banktypes.js.jsp"></jsp:include>

<%
	PortletURL postRequest = renderResponse.createActionURL();
	postRequest.setParameter("struts_action","/ase/discountpolicies_action");
	postRequest.setWindowState(LiferayWindowState.EXCLUSIVE);
	String sd = ""; 
	String ed = ""; 
	String recId = request.getParameter("recId");
	DiscountPolicies discountPolicies = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(recId));
	request.setAttribute("discountPolicies",discountPolicies);
	
	PortletURL updateURL = renderResponse.createActionURL();
	updateURL.setParameter("ENTITY", DiscountPolicies.class.getName());
	updateURL.setParameter("CMD", "updateDiscountPolicy");
	updateURL.setParameter("struts_action", "/ase/discountpolicies_action");
	
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	request.setAttribute("discountsMap",ConfUtil.getInstance().getKeyValues( "[Discounts]","rbs.conf"));
	request.setAttribute("gLcodeMap",ConfUtil.getInstance().getKeyValues( "[GLCode]","Message.properties"));
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
%>
<script src="${pageContext.request.contextPath}/html/js/discountPolicy.js?t=<%=new Date()%>"></script>
<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=new Date()%>"></script>
<script type="text/javascript">
	var postRequest ="<%=postRequest%>";
	var selectedOfferID="<%=discountPolicies.getPromotionOfferId()%>";
	$(document).ready(function() 
	{	
		onChangeDiscountType("<%=discountPolicies.getType()%>");
	});

	jQuery(document).ready(function()
	{	
		makeAjaxSubmit('alepo-discountpolicies-updatefm', false, true);
		fetchbankValues();
		loadBankLabelsWithUnit();
		getPromotionOffers(selectedOfferID);
		showHideProrateCheckBox();
	});
	
	function onSuccessExecute(data)
	{
		otablediscountpolicies.fnDraw(true);
	}
	
	$(function() {
	    $('#ignoreInvoiceTotal','#alepo-discountpolicies-updatefm').click(function() {
	        if($('#ignoreInvoiceTotal','#alepo-discountpolicies-updatefm').is(':checked'))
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

<form id="alepo-discountpolicies-updatefm" name="updatefm" action="<%=updateURL%>" method="POST">
	<input type="hidden" name="discountPolicyIndex" value="<%=discountPolicies.getDiscountPolicyIndex() %>" />
	<fieldset>
		<legend><alepo-core:message key="DISCOUNT_POLICIES"/></legend>
		<table class="taglib-search-iterator" width="100%">
        	<tr valign="top">
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator">
					<alepo-core:tr dependson="discountPolicyName">
						<alepo-core:td>
							<label><alepo-core:message key="DISCOUNT_POLICY_NAME" dependson="discountPolicyName"/> </label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input type="text" name="discountPolicyName" maxlength="255"  class="required" value="${discountPolicies.discountPolicyName}"/>
							
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="description">
						<alepo-core:td>
							<label><alepo-core:message key="DISCOUNT_DESCRIPTION"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:textarea name="description" id="description" class="" >${discountPolicies.description}</alepo-core:textarea>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr class="active" dependson="active">
		                  <alepo-core:td>
		                      <label>
		                          <alepo-core:message key="ACTIVE" />
		                      </label>
		                  </alepo-core:td>
		                  <alepo-core:td align="left">
		                      <alepo-core:check id="active" name="active" checked="${discountPolicies.active eq true}" />
		                  </alepo-core:td>
		            </alepo-core:tr>
				<%	if(discountPolicies.getStartDate() != null) {
						sd = AjaxHelper.formatDate(discountPolicies.getStartDate());
					}
					if(discountPolicies.getEndDate() != null) {
						ed = AjaxHelper.formatDate(discountPolicies.getEndDate());
					}	%>
					<alepo-core:tr class="availableFrom" dependson="availableFrom">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="AVAILABLE_FROM" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left" dependson="availableFrom">
		                        <alepo-core:input type="text" name="startDate" readonly="readonly" id="startDate"  class="dateTime" value="<%=sd%>"></alepo-core:input>
							</alepo-core:td>
		            </alepo-core:tr>	
					<alepo-core:tr class="availableTo" dependson="availableTo">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="AVAILABLE_UNTIL" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left" dependson="availableTo">
		                        <alepo-core:input type="text" name="endDate" readonly="readonly" id="endDate"  class="dateTime" value="<%=ed%>"></alepo-core:input>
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
					<alepo-core:tr>
						<alepo-core:td style="display:none;">
							<alepo-core:textarea name="offerdetails" id="offerdetails" class="" >${discountPolicies.offerDetails}</alepo-core:textarea>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="type">
						<alepo-core:td>
							<label><alepo-core:message key="DISCOUNT_TYPE"/></label>
						</alepo-core:td>
						<alepo-core:td >
							<alepo-core:select  name="type" id="type"  onChange="onChangeDiscountType(this.value);showHideProrateCheckBox()">
							<c:forEach items="${discountsMap}" var="discountEntry" >
							<option value="${discountEntry.key}" <c:out value="${discountPolicies.type==discountEntry.key?'selected':''}"/> >${discountEntry.value}</option>
							</c:forEach>
							</alepo-core:select>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr  class="queryrule" dependson="rule">
						<alepo-core:td>
							<label><alepo-core:message key="DISCOUNT_RULE"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<textarea name="rule" id="rule" class="">${discountPolicies.rule}</textarea>
						</alepo-core:td>
					</alepo-core:tr>	
					<alepo-core:tr class="referralCount" dependson="referralCount">
						<alepo-core:td>
							<label><alepo-core:message key="REFERRAL_COUNT" /></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input type="text" name="referralCount" id="referralCount" class="digits" value="${discountPolicies.referralCount}"/>
						</alepo-core:td>
				   	</alepo-core:tr>
				   	<alepo-core:tr class="minReferralRevenue" dependson="minReferralRevenue">
						<alepo-core:td>
							<label><alepo-core:message key="MIN_REFERRAL_REVENUE"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input type="text" id="minReferralRevenue" name="minReferralRevenue" class="digits" value="${discountPolicies.minReferralRevenue}" /><%=currencySymbol%>
						</alepo-core:td>
				  	</alepo-core:tr> 
				  	<alepo-core:tr class="ignoreInvoiceTotaledit" dependson="ignoreInvoiceTotal">
						<alepo-core:td>
							<label><alepo-core:message key="IGNORE_INVOICE_TOTAL"/></label>
						</alepo-core:td>
						<alepo-core:td align="left">
							<alepo-core:check id="ignoreInvoiceTotalvalueedit" value="${discountPolicies.ignoreInvoiceTotal==true}" name="ignoreInvoiceTotal" checked="${discountPolicies.ignoreInvoiceTotal==true}"/>								
						</alepo-core:td>
				  	</alepo-core:tr>
				  	<alepo-core:tr class="percentDiscount" dependson="percentDiscount"> 
						<alepo-core:td>
							<label><alepo-core:message key="DOLLAR_PERCENT_DISCOUNT"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input type="text" id="percentDiscount" name="percentDiscount" class="number" min="0" max="100" value="${discountPolicies.percentDiscount}" />(%)
						</alepo-core:td>
			  		</alepo-core:tr>
				  	<alepo-core:tr dependson="fixedDiscount">
						<alepo-core:td>
							<label><alepo-core:message key="DOLLAR_FIXED_DISCOUNT"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:input type="text" id="dollarFixedDiscount" name="fixedDiscount" class=" number" value="${discountPolicies.fixedDiscount}" /><%=currencySymbol%>
						</alepo-core:td>
				  	</alepo-core:tr> 
			  		<alepo-core:tr dependson="creditGlCode">
						<alepo-core:td>
							<label><alepo-core:message key="CREDIT_GL_CODE"/></label>
						</alepo-core:td>
						<alepo-core:td>
							<alepo-core:select name="creditGlCode"   >
							<c:forEach items="${gLcodeMap}" var="glCodeEntry">
								<option value="${glCodeEntry.key}" <c:out value="${discountPolicies.creditGlCode==glCodeEntry.key?'selected':''}"/>>${glCodeEntry.value}</option>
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

		                    <alepo-core:check id="PRORATEFLATDISCOUNT" name="PRORATEFLATDISCOUNT" value="${discountPolicies.prorateFlatDiscount==true}" checked="${discountPolicies.prorateFlatDiscount==true}" onchange="checkProrateFlatDiscount()"/>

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
							<alepo-core:input id="priority" name="priority" class="number" type="text" value="${discountPolicies.priority}" min="0" max="999" oninput="this.value=(parseInt(this.value)||0)" />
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
							<%double capAmount_ = discountPolicies.getCap(); %>
							<%=capAmount_%><%=" "+currencySymbol%>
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
	    <alepo-core:div class="actions">
			<alepo-core:submit id="update-button"  languageKey="UPDATE" onclick="return validateDiscountPolicy(this);" dependson="update"/>
			<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="otablediscountpolicies_cancelPage()">
		</alepo-core:div>
	</fieldset>
</form>