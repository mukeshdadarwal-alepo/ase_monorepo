




<%@ include file="../init.jsp"%>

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
<style>
.border_top_btm{
    border-top: 1px solid #aaa;
    border-bottom: 1px solid #aaa;
}
</style>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<div class="container-fluid">
    <div class="row">
        <div class="col-md-6">

                <h4 class="text-light bg-dark p-2 rounded"><alepo-core:message key="CUSTOMER_INFORMATION" /></h4>
                <div class="row">
                    <div class="col-md-6">
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="Customer name"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                    <span class="salutation"></span>
                                    <span class="firstName"></span>
                                    <span class="middleName"></span>
                                    <span class="lastName"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label for="mobile"><liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="mobile"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label for="phoneHome">
                                <liferay-ui:message key="HOME_PSTN" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="phoneHome"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="Email"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="email"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label>
                                <liferay-ui:message key="Address" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="address1"></span><br/>
							    <span class="address2"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label>
                                <liferay-ui:message key="City & Zip" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="cityzip"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2"><label>
                                <liferay-ui:message key="COUNTRY" /></label></div>
                            <div class="col-md-6 pb-2">
                                <span class="countryName"></span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="row mt-4">
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="Date of birth"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row dateOfBirth"></div>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label for="userIdentificationNo">
                                <liferay-ui:message key="NATIONALID_PASSPORT" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="userIdentificationNo"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="COMPANY_NAME"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="company"></span>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label>
                                <liferay-ui:message key="CUSTOMER_TYPE" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="userCategoryName"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label>
                                <liferay-ui:message key="LANGUAGE" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="language"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label>
                                <liferay-ui:message key="STATE" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="regionName"></span>
                            </div>
                        </div>
                    </div>
                </div>


                <h4 class="text-light bg-dark p-2 rounded"><alepo-core:message key="ACCOUNT_INFORMATION" /></h4>
                <div class="row">
                    <div class="col-md-6">
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label ><liferay-ui:message key="USER_I_D" /> </label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="subscriberId"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="PAYMENT_METHOD" /></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="paymentMethod"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="Account Type"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="userAccountType" ></span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="PREFERRED_CURRENCY"/>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="preferredCurrency"></span>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-md-6 pb-2">
                                <label for="enableSelfCare"><liferay-ui:message key="ENABLE_SELF_CARE" />
                                </label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="enableSelfCare"></span>
                            </div>
                        </div>
                        <div class="row mbrUserIndexlabel">
                            <div class="col-md-6 pb-2">
                                <label><liferay-ui:message key="PARENT_ACCOUNT"/></label>
                            </div>
                            <div class="col-md-6 pb-2">
                                <span class="mbrUserIndex"></span>
                            </div>
                        </div>
                    </div>
                </div>

        </div>
       <div class="col-md-6">
                    <h4 class="text-light bg-dark p-2 rounded"><alepo-core:message key="SUBSCRIPTION_INFORMATION" /></h4>
                   <table class="taglib-search-iterator" width="100%" style="white-space: nowrap;">
                        <alepo-core:tr>
                            <alepo-core:td>&nbsp;</alepo-core:td>
                            <alepo-core:td colspan="2" style="padding-left: 8px;" width="25%"><label><liferay-ui:message key="PLAN" /></label></alepo-core:td>
                            <alepo-core:td colspan="2" ><span class="productName"></span></alepo-core:td>
                            <alepo-core:td >&nbsp;</alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr>
                            <alepo-core:td colspan="6"></alepo-core:td>
                        </alepo-core:tr>
                        <%
                            List<ServicesTransactions> list=ServicesTransactionsLocalServiceUtil.getServiceTransactionsBySubscriberIndex((Long)request.getAttribute("subscriberIndex"));
                            for(ServicesTransactions servicesTransaction:list){
                                ServiceOptions serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions((long)servicesTransaction.getServiceOptionIndex());
                                %>
                                <alepo-core:tr class="border_top_btm">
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
                                <alepo-core:td colspan="6"></alepo-core:td>
                            </alepo-core:tr>
                            <%
                        }
                        %>
                   </table>

    </div>
</div>