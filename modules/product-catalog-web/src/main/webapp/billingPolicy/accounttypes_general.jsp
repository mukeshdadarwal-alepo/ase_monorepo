<jsp:directive.include file="../init.jsp"/>
<%@page import="com.liferay.portal.kernel.plugin.PluginPackage" %>
<%@page import="com.liferay.portal.plugin.PluginPackageUtil" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.se.workflow.utils.DateParserHelper"%>;
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>;
<%@page import="com.alepo.se.utils.constants.StringPoolExt"%>;
<%
	Log logger=LogFactoryUtil.getLog(BillingPolicy.class.getName());
	
	List<TaxTypes> taxTypes = TaxTypesLocalServiceUtil.getTaxTypeses(0, TaxTypesLocalServiceUtil.getTaxTypesesCount());
	request.setAttribute("taxTypes", taxTypes);
		
	BillingPolicy  accountType=(BillingPolicy)request.getAttribute(BillingPolicy.class.getName());
	request.setAttribute("accountType", accountType);
	boolean isAgingFeatureEnabled=false;
	Iterator<PluginPackage> packagesIter = PluginPackageUtil.getInstalledPluginPackages().iterator();
	while(packagesIter.hasNext()){
	    PluginPackage packages=packagesIter.next();
	    if(packages.getContext().equals("aging-feature-5.2.3.1"))
	    {
	        isAgingFeatureEnabled=true;
	        break;
	    }
	}
	String flag2=(String)request.getAttribute("flag");	
	
	List<FreezeAccountPolicy> freezeAccountPolicies = FreezeAccountPolicyLocalServiceUtil.getActiveFreezePolicies();
	request.setAttribute("freezeAccountPolicies", freezeAccountPolicies);
%>
<script type="text/javascript">
jQuery(document).ready(function() {
	$.validator.addMethod("invoiceTemplate", function(value, element) {					
		var param1 = 'rptdesign'.replace(/,/g, '|');
		return this.optional(element) || value.match(new RegExp("(.(" + param1 + "))$", "i"));				
	 }, "<br />Incorect file type, only .rptdesign allowed ");
	jQuery.validator.addClassRules("invoiceTemplate", {
		invoiceTemplate: true
	});
});
</script>
<style>
.multiSelectOptions{
max-height:110px !important;
}
</style>
<alepo-core:div class="container-fluid">
	<alepo-core:div class="taglib-search-iterator">
			
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label><alepo-core:message key="billingPolicies_billingPolicyName" dependson="billingPolicyName"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" maxchars="64" id="billingPolicyname" name="billingPolicyName" class="" value="${accountType.billingPolicyName}"></alepo-core:input>
						<alepo-core:div id="accountName"></alepo-core:div>
						<input type="hidden" name="billingPolicyindex" value="<%=accountType.getBillingPolicyIndex() %>"/>
					</alepo-core:div>
					<alepo-core:div class="row py-2" >
                        <alepo-core:div class="col-md-6 py-2" dependson="isActive" >
                            <label><alepo-core:check id="isActive" dependson="isActive" checked="${accountType.isActive eq true}" name="isActive" />
                            <alepo-core:message key="billingPolicies_isActive" /></label>
                        </alepo-core:div>
                        <alepo-core:div class="col-md-6 py-2" dependson="isWithdrawn">
                            <label><alepo-core:check id="isWithdrawn" dependson="isWithdrawn" checked="${accountType.isWithdrawn eq true}" name="isWithdrawn" />
                            <alepo-core:message key="ISWITHDRAWON" /></label>
                        </alepo-core:div>
                    </alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2" dependson="description">
					<alepo-core:div class="row">
						<label><alepo-core:message key="billingPolicies_description"/></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:textarea name="description" id="billingPolicyDescription" style="height: 85px !important;" maxchars="255" class="">${accountType.description}</alepo-core:textarea>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2" dependson="maxPaymentDebt">
					<alepo-core:div class="row">
						<label><alepo-core:message key="MAX_PAYMENT_DEBT" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="maxPaymentDebt" id="maxPaymentDebt"  maxlength="11" class="" value="${accountType.maxPaymentDebt}"></alepo-core:input>
					</alepo-core:div>
				</alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2" dependson="startOnFirstConnect">
                    <alepo-core:div class="row pt-4">
                        <label><alepo-core:check id="startOnFirstConnect" dependson="startOnFirstConnect" checked="${accountType.startOnFirstConnect eq true}" name="startOnFirstConnect" />
                        <alepo-core:message key="START_ON_FIRST_CONNECT" /></label>
                    </alepo-core:div>
                </alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="gracePeriodDays">
					<alepo-core:div class="row">
						<label><alepo-core:message key="GRACE_PERIOD_DAYS" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" maxlength="6" name="gracePeriodDays" id="gracePeriodDays" value="${accountType.gracePeriodDays}"></alepo-core:input>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="autoDeleteDays">
					<alepo-core:div class="row">
						<label><liferay-ui:message key="AUTO_DELETE_DAYS" /></label>
					</alepo-core:div>
					<div class="input-group row inputgroupwidth mb-3">
                          <div class="input-group-prepend">
                            <span class="input-group-text input-group-left"><liferay-ui:message key="DAYS" /></span>
                          </div>
                            <alepo-core:input type="text" min="0" class="digits mx-0 prepend-left" name="autoDeleteDays" value="${accountType.autoDeleteDays}"></alepo-core:input>
                    </div>
				</alepo-core:div>
			
				<alepo-core:div class="col-md-6 pb-2" dependson="gracePeriodDays">
						<alepo-core:div class="row">
							<label><alepo-core:message key="INVOICE_TEMPLATE" /></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:input type="text" name="invoiceTemplate" class="invoiceTemplate" maxlength="200" value="${accountType.invoiceTemplate}" />
						</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="billingThreshold">
					<alepo-core:div class="row">
						<label><alepo-core:message key="BILLING_THRESHOLD" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="billingThreshold" maxlength="6" value="${accountType.billingThreshold}"></alepo-core:input>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="taxPolicyIndex">
					<alepo-core:div class="row" dependson="taxType">
						<label><alepo-core:message key="TAX_TYPE" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="taxPolicyIndex" id="taxType">
							<option value="0" <%=0==accountType.getTaxPolicyIndex()? "selected" : "" %> >None</option>
							<c:set var="taxType" scope="request" value="${accountType.taxPolicyIndex}"/>
							<c:forEach var="taxTypes" items="${taxTypes}">
								<option value="${taxTypes.taxTypeIndex}" <c:out value="${taxTypes.taxTypeIndex  == taxType ? 'selected' : ' '}" /> >${taxTypes.name}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="discountPolicy">
					<alepo-core:div class="row">
						<label><alepo-core:message key="DISCOUNT_POLICY" /></label>
					</alepo-core:div>
					<alepo-core:div class="row inputgroupwidth">
					<alepo-core:div class="roleIdWrapper input-group">
							<select name="discountPolicyIndexes" multiple="multiple" id="discountPolicy" class="">
								<%
									String discountIndex = accountType.getDiscountPolicyIndexes();
									logger.debug("discountIndex " + discountIndex);
									List discList = null;
									if (discountIndex != null) {
										discList = Arrays.asList(discountIndex.split(","));
									}
									
									List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies();
									for (DiscountPolicies rowObj : discountPoliciesList) {
										String name = rowObj.getDiscountPolicyName();
										Long index = rowObj.getDiscountPolicyIndex();
                                        Date currentDate = new Date();
                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format")+ " " + ConfUtil.get("admin.time.format"));
										Date startDate=rowObj.getStartDate();
                                        String startDateRange ="";
										String endDateRange ="";
                                        Date endDate=rowObj.getEndDate();
                                        Date newStartDate = null;
                                        Date newEndDate = null;
                                        if (startDate != null)
                                        {
											   startDateRange = simpleDateFormat.format(startDate);
                                               newStartDate = DateParserHelper.getInstance().parseDate(startDateRange, StringPoolExt.EQ);

                                        }
                                        if (endDate != null)
                                        {
											   endDateRange = simpleDateFormat.format(endDate);
                                               newEndDate =  DateParserHelper.getInstance().parseDate(endDateRange, StringPoolExt.EQ);
                                        }
								       boolean showPolicy = false;

                                       if (startDate == null && endDate == null) {
                                           showPolicy = true;
                                       } else if (startDate != null && endDate == null) {
                                           showPolicy = currentDate.after(newStartDate) || currentDate==newStartDate;
                                       } else if (startDate == null && endDate != null) {
                                           showPolicy = currentDate.before(newEndDate) || currentDate==newEndDate;
                                       } else {
                                           showPolicy = currentDate.after(newStartDate) && currentDate.before(newEndDate) || currentDate==newStartDate ||currentDate==newEndDate;
                                       }
                                       if (showPolicy) {
                                       %>
                                        <% if (discountIndex != null) { %>
                                            <option value="<%=index.intValue()%>" <% if (discList.contains(index + "")) { %> selected="selected" <% } %> ><%=name%></option>
                                        <% } else { %>
                                            <option value="<%=index.intValue()%>"><%=name%></option>
                                        <% } %>
                                <%
                                    }
                                %>
                                <% } %>
							</select>
					</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="maxBalanceThenBill">
					<alepo-core:div class="row">
						<label><liferay-ui:message key="MAX_BALANCE_THEN_BILL" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:input type="text" name="maxBalanceThenBill" maxlength="11" value="${accountType.maxBalanceThenBill}" />
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="freezeAccountPolicy">
					<alepo-core:div class="row" dependson="freezeAccountPolicy">
						<label><alepo-core:message key="FREEZEACCOUNTPOLICY" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="freezeAccountPolicyIndex" id="freezeAccountPolicy" >
							<option value="0" <%=0==accountType.getFreezeAccountPolicyIndex()? "selected" : "" %> >None</option>
							<c:set var="freezeAccountPolicy" scope="request" value="${accountType.freezeAccountPolicyIndex}"/>
							<c:forEach var="freezeAccountPolicies" items="${freezeAccountPolicies}">
								<option	 value=${freezeAccountPolicies.freezeAccountPolicyIndex}
								<c:out value="${freezeAccountPolicies.freezeAccountPolicyIndex  == freezeAccountPolicy ? 'selected' : ' '}" />
								>${freezeAccountPolicies.freezeAccountPolicyName}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:div>		
				</alepo-core:div>

			</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>	
