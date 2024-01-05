<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.utils.UIHelper"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil" />
<jsp:directive.include file="../init.jsp" />

<% 
	Map<String, String> salutationOptions = new LinkedHashMap<String, String>();

	Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
	Map<String, String> paramPreferredLanguage = ConfUtil.getInstance().getConfiguration("admin", "", "PreferredLanguage");
	
	String salutationName = ConfUtil.getInstance().getKeyValue("salutation", "salutationKeys", "Message.properties");
	if(salutationName != null)
	{
		String[] salutations =  salutationName.split(",");
		for(String salutationKey: salutations )
		{
			salutationOptions.put(salutationKey, salutationKey);
		}
	}
	
	request.setAttribute("userCategory", paramOption1);
	request.setAttribute("preferredLanguage", paramPreferredLanguage);
%>	

<script type="text/javascript">
	$("#ui-datepicker-div").bind("click", function() {
		$("#dateOfBirth").valid();
	});
</script>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<alepo-core:div class="content-tab" style="border:0px;">		
	<table class="taglib-search-iterator" style="width:100%;">					
		<alepo-core:tr>
				<alepo-core:td  valign="top" width="50%">
					<div class="content-tab">
					<h2 style="text-align: center" ><alepo-core:message key="CUSTOMER_INFORMATION" /></h2>
					<table class="taglib-search-iterator" width="100%">
						<alepo-core:tr>
							<alepo-core:td width="25%">
								<label><liferay-ui:message key="Customer name"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<span class="salutation"></span>
								<span class="firstName"></span>
								<span class="middleName"></span>
								<span class="lastName"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label for="mobile">
							<liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="mobile"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
								<label><liferay-ui:message key="Date of birth"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%" class="dateOfBirth"></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label for="phoneHome">
							<liferay-ui:message key="HOME_PSTN" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="phoneHome"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label for="userIdentificationNo">
							<liferay-ui:message key="NATIONALID_PASSPORT" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="userIdentificationNo"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label><liferay-ui:message key="Email"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="email"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label><liferay-ui:message key="COMPANY_NAME"/></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="company"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="Address" /></label>
							</alepo-core:td>
							<alepo-core:td style="word-wrap:break-word;width:20em;">
							<span class="address1"></span><br/>
							<span class="address2"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="CUSTOMER_TYPE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="userCategoryName"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="City & Zip" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="cityzip"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="LANGUAGE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="language"></span>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="COUNTRY" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="countryName"></span>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<label>
							<liferay-ui:message key="STATE" /></label>
							</alepo-core:td>
							<alepo-core:td width="25%">
							<span class="regionName"></span>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
					</div>
					<div class="content-tab">
						<h2 style="text-align: center"><alepo-core:message key="ACCOUNT_INFORMATION" /></h2>
							<table class="taglib-search-iterator" width="100%">
								<alepo-core:tr>
									<alepo-core:td width="25%"><label ><liferay-ui:message key="USER_I_D" /> </label></alepo-core:td>
									<alepo-core:td width="25%"><span class="subscriberId"></span></alepo-core:td>
									<alepo-core:td width="25%"><label><liferay-ui:message key="PREFERRED_CURRENCY"/></label></alepo-core:td>
									<alepo-core:td width="25%">
										<span class="preferredCurrency"></span>			
									</alepo-core:td>										
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td width="25%">
										<label><liferay-ui:message key="PAYMENT_METHOD" /></label>
									</alepo-core:td>
									<alepo-core:td width="25%">
										<span class="paymentMethod"></span>			
									</alepo-core:td>										
									<alepo-core:td width="25%">
										<label for="enableSelfCare"><liferay-ui:message key="ENABLE_SELF_CARE" />
										</label>
									</alepo-core:td>
									<alepo-core:td width="25%"><span class="enableSelfCare"></span></alepo-core:td>										
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td width="25%"><label><liferay-ui:message key="Account Type"/></label></alepo-core:td>
									<alepo-core:td width="25%">
										<span class="userAccountType" ></span>			
									</alepo-core:td>
									<alepo-core:td class="mbrUserIndexlabel"><label><liferay-ui:message key="PARENT_ACCOUNT"/></label></alepo-core:td>
									<alepo-core:td width="25%">
										<span class="mbrUserIndex"></span>			
									</alepo-core:td>									
								</alepo-core:tr>
							</table>
					</div>
				</alepo-core:td>
				<alepo-core:td valign="top" width="60%" rowspan="2">
					<div class="content-tab">
						<h2 style="text-align: center;"><alepo-core:message key="SUBSCRIPTION_INFORMATION" /></h2>
						<table class="taglib-search-iterator" width="100%" style="white-space: nowrap;">
								<alepo-core:tr>
									<alepo-core:td>&nbsp;</alepo-core:td>
									<alepo-core:td colspan="2" style="padding-left: 8px;" width="25%"><label><liferay-ui:message key="PLAN" /></label></alepo-core:td>
									<alepo-core:td colspan="2" ><span class="productName"></span></alepo-core:td>
									<alepo-core:td >&nbsp;</alepo-core:td>
								</alepo-core:tr>
								<alepo-core:tr>
									<alepo-core:td colspan="6"><hr></alepo-core:td>
								</alepo-core:tr>
								<% 
									List<ServicesTransactions> list=ServicesTransactionsLocalServiceUtil.getServiceTransactionsBySubscriberIndex((Long)request.getAttribute("subscriberIndex"));
									for(ServicesTransactions servicesTransaction:list){
									    ServiceOptions serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions((long)servicesTransaction.getServiceOptionIndex());
									    %>
									    <alepo-core:tr style="border-bottom: 1px solid #aaa;">
											<alepo-core:td><label>Service</label></alepo-core:td>
											<alepo-core:td><%=serviceOptions.getServiceName() %></alepo-core:td>
											<alepo-core:td><label>Option</label></alepo-core:td>
											<alepo-core:td><%=serviceOptions.getServiceOptionName() %></alepo-core:td>
											<alepo-core:td><label>Service State</label></alepo-core:td>
											<alepo-core:td class="<%=servicesTransaction.fetchServiceTransactionState() %>"><%=servicesTransaction.fetchServiceTransactionState() %></alepo-core:td>
										</alepo-core:tr>
								<%
									List<ServiceParameters> paramaeterList =  ServiceParametersLocalServiceUtil.getServiceParamters(servicesTransaction.getServiceIndex());
									for(ServiceParameters serviceParameter: paramaeterList){
									    if(StringUtils.isNotEmpty(UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()))){
									    %>
									    <alepo-core:tr>
											<alepo-core:td>&nbsp;</alepo-core:td>
											<alepo-core:td>&nbsp;</alepo-core:td>
											<alepo-core:td style="text-align:right;"><%=serviceParameter.getParameterName() %></alepo-core:td>
											<alepo-core:td><%=UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()) %></alepo-core:td>
											<alepo-core:td>&nbsp;</alepo-core:td>
											<alepo-core:td>&nbsp;</alepo-core:td>
										</alepo-core:tr>
									    <%
									    }
									}%>
									<alepo-core:tr>
										<alepo-core:td colspan="6"><hr></alepo-core:td>
									</alepo-core:tr>
									<%
								}
								%>
						</table>
					</div>	
				</alepo-core:td>
			</alepo-core:tr>
	</table>
</alepo-core:div>	
