

<%
	Map<String, String> promotionalCodeMap = ConfUtil.getInstance().getKeyValues("[PromotionalCode]", "admin.conf");
	String promotionalCodeRegistration= promotionalCodeMap.get("EnablePromotionalCodeRegistration");
%>
<%@ include file="../init.jsp"%>
		<div class="taglib-search-iterator" width="100%">
            <alepo-core:div class="container-fluid">
                <alepo-core:div class="row">
                    <alepo-core:div class="col-md-6 content-tab">
                        <alepo-core:div  class="card  addcustomercard">
                            <div class="alepo-card-header rose-gradient-background generic-text-color">
                                <label><alepo-core:message key="CUSTOMER_INFORMATION" /></label>
                            </div>
                            <div class="alepo-card-body">
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="Customer name"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="salutation"></span>
                                        <span class="firstName"></span>
                                        <span class="middleName"></span>
                                        <span class="lastName"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label for="mobile"><liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="mobile"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="Date of birth"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="dateOfBirth"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label for="phoneHome"><liferay-ui:message key="HOME_PSTN" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="phoneHome"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label for="userIdentificationNo"><liferay-ui:message key="NATIONALID_PASSPORT" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="userIdentificationNo"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="Email"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="email"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="COMPANY_NAME"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="companyName"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="Address" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="address1"></span><br/>
                                        <span class="address2"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="CUSTOMER_TYPE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="userCategory"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2 ">
                                        <label><liferay-ui:message key="City & Zip" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="cityzip"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2 ">
                                        <label><liferay-ui:message key="SUB_TYPE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="userSubCategory"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="COUNTRY" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="country"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="REFERRED_BY_USER" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="referredByUser"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="STATE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="state"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="LANGUAGE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="language"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                            </div>
                        </alepo-core:div>
                        <alepo-core:div  class="card addcustomercard">
                            <div class="alepo-card-header rose-gradient-background generic-text-color">
                                <label><alepo-core:message key="ACCOUNT_INFORMATION" /></label>
                            </div>
                            <div class="alepo-card-body">
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label ><liferay-ui:message key="USER_I_D" /> </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="userId"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="PASSWORD"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="password"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label ><liferay-ui:message key="CONFIRM_PASSWORD" /> </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="confirmpassword"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="PREFERRED_CURRENCY"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="preferredCurrency"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="PAYMENT_METHOD" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="paymentMethod"></span>
                                    </alepo-core:div>
                                </alepo-core:div>`
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label for="gracePeriodDays"><liferay-ui:message key="GRACE_PERIOD_DAYS_ACCOUNT" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="gracePeriodDays"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label for="enableSelfCare"><liferay-ui:message key="ENABLE_SELF_CARE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="enableSelfCare"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="DISCOUNT_POLICY_INDEX"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="discountPolicyIndex"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="PROMOTIONAL_COUPON_CODE"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="promotionalCodeValue"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 pb-2">
                                        <label><liferay-ui:message key="Account Type"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6">
                                        <span class="isMBR" style=" white-space: nowrap;"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row px-4">
                                    <alepo-core:div class="col-md-6 mbrUserIndexlabel pb-2">
                                        <label><liferay-ui:message key="PARENT_ACCOUNT"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-6" >
                                        <span class="mbrUserIndex"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                            </div>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 content-tab">
                        <alepo-core:div  class="card addcustomercard">
                            <div class="alepo-card-header rose-gradient-background generic-text-color">
                                <label><alepo-core:message key="SUBSCRIPTION_INFORMATION" /></label>
                            </div>
                            <div class="alepo-card-body">
                                <div id="serviceview"></div>
                            </div>
                        </alepo-core:div>
                        <div id="customInfo" style="display:none;"></div>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
        </div>