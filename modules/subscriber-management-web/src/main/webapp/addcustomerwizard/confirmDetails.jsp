<%
	Map<String, String> promotionalCodeMap = ConfUtil.getInstance().getKeyValues("[PromotionalCode]", "admin.conf");
	String promotionalCodeRegistration= promotionalCodeMap.get("EnablePromotionalCodeRegistration");
%>
<script type="text/javascript">
$(document).ready(function() {
    // For the Subscription Information accordion
    $('#subscriptionInformationAccordion .card-header').on('click', function() {
        setTimeout(function() {
            $("#smartwizard").smartWizard('fixHeight');
        }, 350);  // Delay to allow accordion animation to complete
    });

    // For the Additional Details accordion
    $('#additionalDetailsAccordion .card-header').on('click', function() {
        setTimeout(function() {
            $("#smartwizard").smartWizard('fixHeight');
        }, 350);  // Delay to allow accordion animation to complete
    });
});
</script>
<%@ include file="../init.jsp"%>
		<div class="taglib-search-iterator" width="100%">
            <alepo-core:div class="container-fluid">
                <alepo-core:div class="row">
                    <alepo-core:div class="col-md-12 content-tab">
                        <alepo-core:div class="customer360card mb-3">
                            <div class="customer-card-header ">
                                <h4><alepo-core:message key="CUSTOMER_INFORMATION" /></h4>
                            </div>
                            <div class="customer-card-body">
                                <alepo-core:div class="row pb-2 mb-1">
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="USER_I_D" /> </label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="userId"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="Customer name"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="salutation"></span>
                                        <span class="firstName"></span>
                                        <span class="middleName"></span>
                                        <span class="lastName"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="Account Type"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="isMBR" style=" white-space: nowrap;"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row pb-2 mb-1">
                                    <alepo-core:div class="col-md-2">
                                        <label for="userIdentificationNo"><liferay-ui:message key="NATIONALID_PASSPORT" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="userIdentificationNo"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="Date of birth"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="dateOfBirth"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="Email"/></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="email"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <div class="row h-line"></div>
                                <alepo-core:div class="row pb-2 mb-1">
                                    <alepo-core:div class="col-md-2">
                                        <label for="mobile"><liferay-ui:message key="CUSTOMER_DETAILS_MOBILE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="mobile"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label for="phoneHome"><liferay-ui:message key="HOME_PSTN" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="phoneHome"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="Address" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="address1"></span><br/>
                                        <span class="address2"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row pb-2 mb-1">
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="City & Zip" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="cityzip"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="STATE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="state"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="COUNTRY" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="country"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <div class="row h-line"></div>
                                <alepo-core:div class="row pb-2 mb-3">
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="CUSTOMER_TYPE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="userCategory"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="SUB_TYPE" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="userSubCategory"></span>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="REFERRED_BY_USER" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="referredByUser"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row pb-2 mb-3">
									<alepo-core:div class="col-md-2">
										<label><liferay-ui:message key="DISCOUNT_POLICY_INDEX"/></label>
									</alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="discountPolicyIndex"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                                <alepo-core:div class="row pb-2 mb-1">
                                    <alepo-core:div class="col-md-2">
                                        <label><liferay-ui:message key="PREFERRED_COMMUNICATION_METHOD" /></label>
                                    </alepo-core:div>
                                    <alepo-core:div class="col-md-2">
                                        <span class="preferredCommunicationMethod"></span>
                                    </alepo-core:div>
                                </alepo-core:div>
                            </div>
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <div class="accordion w-100 mx-2" id="subscriptionInformationAccordion">
                        <div class="card">
                            <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color" data-toggle="collapse" data-target="#collapseSubscriptionInfo" aria-expanded="true">
                                <a class="accordion-toggle font-weight-bold generic-text-color" data-toggle="collapse" data-parent="#subscriptionInformationAccordion" href="#collapseSubscriptionInfo">
                                    <alepo-core:message key="SUBSCRIPTION_INFORMATION" />
                                </a>
                            </div>
                            <div id="collapseSubscriptionInfo" class="collapse show" data-parent="#subscriptionInformationAccordion">
                                 <div id="serviceview"></div>
                            </div>
                        </div>
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <div id="customInfo" style="display:none;" class="w-100 mx-2"></div>
                </alepo-core:div>
            </alepo-core:div>
        </div>