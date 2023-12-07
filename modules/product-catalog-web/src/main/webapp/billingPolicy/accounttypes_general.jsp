
<%@page import="com.alepo.product.ase.service.TaxTypesService"%>
<%@page import="com.alepo.product.ase.service.TaxTypesLocalServiceUtil"%>

<jsp:directive.page import= "com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.OrderFactoryUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.Arrays"/>
<jsp:directive.page import="java.util.Iterator"/>
<jsp:directive.page import="com.alepo.product.ase.model.DiscountPolicies"/>
<jsp:directive.page import="com.alepo.product.ase.model.TaxTypes"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.plugin.PluginPackageUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.plugin.PluginPackage"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page import="com.alepo.product.ase.service.FreezeAccountPolicyService" />
<jsp:directive.page import="com.alepo.product.ase.service.FreezeAccountPolicyLocalServiceUtil" />
<%
	Log logger=LogFactoryUtil.getLog("accounttypes_general.jsp");
	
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
<fieldset>		
	<table class="taglib-search-iterator">
		<alepo-core:tr>
		<alepo-core:td >
			<table>
			<alepo-core:tr>			
				<alepo-core:td><label><alepo-core:message key="billingPolicies_billingPolicyName" dependson="billingPolicyName"/></label><br/>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:input type="text" maxchars="64" id="billingPolicyname" name="billingPolicyName"    class="" value="${accountType.billingPolicyName}"> </alepo-core:input>
				<div id="accountName"></div>
				<input type="hidden" name="billingPolicyindex" value="<%=accountType.getBillingPolicyIndex() %>"/>
				</alepo-core:td>
			</alepo-core:tr>			
			<alepo-core:tr dependson="description">
				<alepo-core:td><label><alepo-core:message key="billingPolicies_description"/></label><br/>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:textarea name="description" id="billingPolicyDescription" maxchars="255"	class="">${accountType.description}</alepo-core:textarea> </alepo-core:td>			
			</alepo-core:tr>	
			<alepo-core:tr dependson="maxPaymentDebt">
				<alepo-core:td><label><alepo-core:message key="MAX_PAYMENT_DEBT" /></label></alepo-core:td>
				<alepo-core:td><alepo-core:input type="text" name="maxPaymentDebt" id="maxPaymentDebt" maxlength="11" class=""   value="${accountType.maxPaymentDebt}"></alepo-core:input>  </alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="gracePeriodDays">
				<alepo-core:td><label><alepo-core:message key="GRACE_PERIOD_DAYS" /></label></alepo-core:td>
				<alepo-core:td> <alepo-core:input type="text" maxlength="6" name="gracePeriodDays"  id="gracePeriodDays"  value="${accountType.gracePeriodDays}"></alepo-core:input> </alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="gracePeriodDays">
				<alepo-core:td><label><alepo-core:message key="INVOICE_TEMPLATE" /></label></alepo-core:td>
				<alepo-core:td><alepo-core:input type="text" name="invoiceTemplate" class="invoiceTemplate" maxlength="200" value="${accountType.invoiceTemplate}" /></alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="taxPolicyIndex">
			<alepo-core:td dependson="taxType">
			 	<label><alepo-core:message key="TAX_TYPE" /></label>
			</alepo-core:td>
			<alepo-core:td>
			<alepo-core:select name="taxPolicyIndex" id="taxType" >
				<option value="0" <%=0==accountType.getTaxPolicyIndex()? "selected" : "" %> >None</option>
			  <c:set var="taxType" scope="request" value="${accountType.taxPolicyIndex}"/>
			  <c:forEach var="taxTypes" items="${taxTypes}">
					<option	 value=${taxTypes.taxTypeIndex}
					 <c:out value="${taxTypes.taxTypeIndex  == taxType ? 'selected' : ' '}" />
					 >${taxTypes.name}</option>
				</c:forEach>
			</alepo-core:select>
			</alepo-core:td>		
			</alepo-core:tr>
		</table>
		</alepo-core:td>
		<alepo-core:td ><table>
			<alepo-core:tr dependson="isActive">		
				<alepo-core:td>	
					<label><alepo-core:message key="billingPolicies_isActive" /></label>
					</alepo-core:td>
				<alepo-core:td>
					<alepo-core:check  id="isActive" dependson="isActive"  checked="${accountType.isActive eq true}" name="isActive" />
				</alepo-core:td>
			</alepo-core:tr>		
			<alepo-core:tr dependson="startOnFirstConnect">
				<alepo-core:td>	
				<label><alepo-core:message key="START_ON_FIRST_CONNECT" /></label></alepo-core:td>
				<alepo-core:td>
				<alepo-core:check  id="startOnFirstConnect" dependson="startOnFirstConnect"  checked="${accountType.startOnFirstConnect eq true}" name="startOnFirstConnect" />
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="isWithdrawn">		
				<alepo-core:td>
				<label><alepo-core:message key="ISWITHDRAWON" /></label>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:check  id="isWithdrawn" dependson="isWithdrawn"  checked="${accountType.isWithdrawn eq true}" name="isWithdrawn" />
				</alepo-core:td>
			</alepo-core:tr>	
			<br/>
			<alepo-core:tr dependson="autoDeleteDays">	
				<alepo-core:td><label><liferay-ui:message key="AUTO_DELETE_DAYS" /></label>
				</alepo-core:td>
				<alepo-core:td>
				<alepo-core:input type="text"  min='0' class='digits' name="autoDeleteDays" value="${accountType.autoDeleteDays}"></alepo-core:input> </alepo-core:td>
				<alepo-core:td><label><liferay-ui:message key="DAYS" /></label></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="billingThreshold">
				<alepo-core:td><label><alepo-core:message key="BILLING_THRESHOLD"/></label></alepo-core:td>
				<alepo-core:td><alepo-core:input type="text" name="billingThreshold" maxlength="6" value="${accountType.billingThreshold}"></alepo-core:input> </alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="maxBalanceThenBill">
				<alepo-core:td><label><liferay-ui:message key="MAX_BALANCE_THEN_BILL"/></label></alepo-core:td>
				<alepo-core:td><alepo-core:input type="text" name="maxBalanceThenBill"  maxlength="11" value="${accountType.maxBalanceThenBill}" /></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>				
				<alepo-core:td dependson="discountPolicy" ><label><alepo-core:message key="DISCOUNT_POLICY" /></label>
				</alepo-core:td>
				<alepo-core:td>
					<select name="discountPolicyIndexes" multiple="multiple" id="discountPolicy" class=""  >
					<%	String discountIndex=accountType.getDiscountPolicyIndexes();
						List discList = null;
						if(discountIndex != null){
							discList = Arrays.asList(discountIndex.split(","));
						}
						
						List<DiscountPolicies> discountPoliciesList = DiscountPoliciesLocalServiceUtil.getActiveDiscountPolicies();
						for (DiscountPolicies rowObj : discountPoliciesList) {
							
							String name = rowObj.getDiscountPolicyName();
							Long index = rowObj.getDiscountPolicyIndex();
					%>
							<%if(discountIndex != null){ %>
								<option value="<%=index.intValue()%>" <%if(discList.contains(index+"")){%> selected="selected" <%} %> ><%=name%></option>
							<%}else{%>
								<option value="<%=index.intValue()%>"><%=name%></option>
							<%}} %>
					</select>			
				</alepo-core:td>	
			</alepo-core:tr>
			<alepo-core:tr dependson="freezeAccountPolicy">
				<alepo-core:td dependson="freezeAccountPolicy">
				 	<label><alepo-core:message key="FREEZEACCOUNTPOLICY" /></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:select name="freezeAccountPolicyIndex" id="freezeAccountPolicy" >
						<option value="0" <%=0==accountType.getFreezeAccountPolicyIndex()? "selected" : "" %> >None</option>
						<c:set var="freezeAccountPolicy" scope="request" value="${accountType.freezeAccountPolicyIndex}"/>
					  	<c:forEach var="freezeAccountPolicies" items="${freezeAccountPolicies}">
							<option	 value=${freezeAccountPolicies.freezeAccountPolicyIndex}
							 <c:out value="${freezeAccountPolicies.freezeAccountPolicyIndex  == freezeAccountPolicy ? 'selected' : ' '}" />
							 >${freezeAccountPolicies.freezeAccountPolicyName}</option>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:td>		
			</alepo-core:tr>
		</table>
		</alepo-core:td>
		</alepo-core:tr>
	</table>
</fieldset>
	
