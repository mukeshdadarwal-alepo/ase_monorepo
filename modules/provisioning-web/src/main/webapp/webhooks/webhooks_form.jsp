<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<%@page import="java.util.stream.Collectors"%>
<%@page import="javax.portlet.ActionRequest"%>
<%@ include file="../init.jsp" %>

<%
	actionURL.setParameter("ENTITY", WebhookConfig.class.getName());
    long webhookConfigId = ParamUtil.getLong(request, "webhookConfigId", 0);
    request.setAttribute("webhookConfigId", webhookConfigId);
    WebhookConfig webhookConfig = null;
    List<WebhookParameter> parameters = new ArrayList<>();

    if (webhookConfigId > 0) {
        webhookConfig = WebhookConfigLocalServiceUtil.getWebhookConfig(webhookConfigId);
        parameters = WebhookParameterLocalServiceUtil.getParametersByWebhookConfigId(webhookConfigId);
        actionURL.setParameter("CMD", "updateWebhook");
    } else {
        webhookConfig = WebhookConfigLocalServiceUtil.createWebhookConfig(0);
        webhookConfig.setActive(true);
        actionURL.setParameter("CMD", "addWebhook");
        actionURL.setParameter("generatePrimaryKey", "true");
    }
    List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
    List<String> httpMethods = Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH");
    request.setAttribute("webhookConfig", webhookConfig);
    request.setAttribute("actionURL", actionURL);
   // Map<String, String> webHookEventConfigMap = ConfUtil.getInstance().getKeyValues("[WebHookEventConfig]", "");
    String currentTime = String.valueOf(System.currentTimeMillis());
%>

<!-- Include the schema_table_viewer.jsp file -->
<%@ include file="schema_table_viewer.jsp" %>

<script type="text/javascript">
//Event payload templates extracted from the SQL insert statements
const eventPayloadTemplates = {
  "subscriber.created": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "subscriber": {
      "companyId": "{{subscriber.companyId}}",
      "subscriberIndex": "{{subscriber.subscriberIndex}}",
      "subscriberId": "{{subscriber.subscriberId}}",
      "location": "{{subscriber.location}}",
      "encryptedPassword": "{{subscriber.encryptedPassword}}",
      "expiryDate": "{{subscriber.expiryDate}}",
      "startDate": "{{subscriber.startDate}}",
      "userActive": "{{subscriber.userActive}}",
      "billingPolicyIndex": "{{subscriber.billingPolicyIndex}}",
      "userPaymentBalance": "{{subscriber.userPaymentBalance}}",
      "lockout": "{{subscriber.lockout}}",
      "gracePeriodDays": "{{subscriber.gracePeriodDays}}",
      "referralCount": "{{subscriber.referralCount}}",
      "billingCycle": "{{subscriber.billingCycle}}",
      "planIndex": "{{subscriber.planIndex}}",
      "depositPaid": "{{subscriber.depositPaid}}",
      "enableSelfCare": "{{subscriber.enableSelfCare}}",
      "forceChangePassword": "{{subscriber.forceChangePassword}}",
      "itemizedBill": "{{subscriber.itemizedBill}}",
      "barringStatus": "{{subscriber.barringStatus}}",
      "hotlineStatus": "{{subscriber.hotlineStatus}}",
      "dunningActionStatus": "{{subscriber.dunningActionStatus}}",
      "customField1": "{{subscriber.customField1}}",
      "lastModify": "{{subscriber.lastModify}}",
      "firstLogon": "{{subscriber.firstLogon}}",
      "lastLoginTime": "{{subscriber.lastLoginTime}}",
      "accountStatus": "{{subscriber.accountStatus}}",
      "firstActivationDate": "{{subscriber.firstActivationDate}}",
      "prorateCoefficient": "{{subscriber.prorateCoefficient}}",
      "maxDebt": "{{subscriber.maxDebt}}",
      "paymentType": "{{subscriber.paymentType}}",
      "autoTopup": "{{subscriber.autoTopup}}",
      "isAffiliate": "{{subscriber.isAffiliate}}"
    },
    "subscriberDetail": {
      "companyId": "{{subscriberDetail.companyId}}",
      "userIndex": "{{subscriberDetail.userIndex}}",
      "firstName": "{{subscriberDetail.firstName}}",
      "lastName": "{{subscriberDetail.lastName}}",
      "company": "{{subscriberDetail.company}}",
      "address1": "{{subscriberDetail.address1}}",
      "address2": "{{subscriberDetail.address2}}",
      "city": "{{subscriberDetail.city}}",
      "state": "{{subscriberDetail.state}}",
      "country": "{{subscriberDetail.country}}",
      "zip": "{{subscriberDetail.zip}}",
      "shippingaddress1": "{{subscriberDetail.shippingAddress1}}",
      "shippingaddress2": "{{subscriberDetail.shippingAddress2}}",
      "shippingcity": "{{subscriberDetail.shippingCity}}",
      "shippingstate": "{{subscriberDetail.shippingState}}",
      "shippingcountry": "{{subscriberDetail.shippingCountry}}",
      "shippingzip": "{{subscriberDetail.shippingZip}}",
      "phoneHome": "{{subscriberDetail.phoneHome}}",
      "phoneWork": "{{subscriberDetail.phoneWork}}",
      "email": "{{subscriberDetail.email}}",
      "createDate": "{{subscriberDetail.createDate}}",
      "lastModify": "{{subscriberDetail.lastModify}}",
      "newUser": "{{subscriberDetail.newUser}}",
      "taxType": "{{subscriberDetail.taxType}}",
      "creditCardType": "{{subscriberDetail.creditCardType}}",
      "encryptedCreditCardNumber": "{{subscriberDetail.encryptedCreditCardNumber}}",
      "ccEncryptionMethod": "{{subscriberDetail.ccEncryptionMethod}}",
      "creditExpiration": "{{subscriberDetail.creditExpiration}}",
      "creditHolderName": "{{subscriberDetail.creditHolderName}}",
      "language": "{{subscriberDetail.language}}",
      "preferredCurrency": "{{subscriberDetail.preferredCurrency}}",
      "userCategory": "{{subscriberDetail.userCategory}}",
      "userIdentificationNo": "{{subscriberDetail.userIdentificationNo}}",
      "mobile": "{{subscriberDetail.mobile}}",
      "dateOfBirth": "{{subscriberDetail.dateOfBirth}}",
      "gender": "{{subscriberDetail.gender}}",
      "paymentResponsible": "{{subscriberDetail.paymentResponsible}}",
      "invoicePreference": "{{subscriberDetail.invoicePreference}}",
      "tags": "{{subscriberDetail.tags}}"
    }
  },
  "subscriber.updated": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "subscriber": {
      "companyId": "{{subscriber.companyId}}",
      "subscriberIndex": "{{subscriber.subscriberIndex}}",
      "subscriberId": "{{subscriber.subscriberId}}",
      "location": "{{subscriber.location}}",
      "encryptedPassword": "{{subscriber.encryptedPassword}}",
      "expiryDate": "{{subscriber.expiryDate}}",
      "startDate": "{{subscriber.startDate}}",
      "userActive": "{{subscriber.userActive}}",
      "billingPolicyIndex": "{{subscriber.billingPolicyIndex}}",
      "userPaymentBalance": "{{subscriber.userPaymentBalance}}",
      "lockout": "{{subscriber.lockout}}",
      "gracePeriodDays": "{{subscriber.gracePeriodDays}}",
      "referralCount": "{{subscriber.referralCount}}",
      "billingCycle": "{{subscriber.billingCycle}}",
      "planIndex": "{{subscriber.planIndex}}",
      "depositPaid": "{{subscriber.depositPaid}}",
      "enableSelfCare": "{{subscriber.enableSelfCare}}",
      "forceChangePassword": "{{subscriber.forceChangePassword}}",
      "itemizedBill": "{{subscriber.itemizedBill}}",
      "barringStatus": "{{subscriber.barringStatus}}",
      "hotlineStatus": "{{subscriber.hotlineStatus}}",
      "dunningActionStatus": "{{subscriber.dunningActionStatus}}",
      "customField1": "{{subscriber.customField1}}",
      "customNumField1": "{{subscriber.customNumField1}}",
      "lastModify": "{{subscriber.lastModify}}",
      "firstLogon": "{{subscriber.firstLogon}}",
      "lastLoginTime": "{{subscriber.lastLoginTime}}",
      "accountStatus": "{{subscriber.accountStatus}}",
      "prorateCoefficient": "{{subscriber.prorateCoefficient}}",
      "maxDebt": "{{subscriber.maxDebt}}",
      "paymentType": "{{subscriber.paymentType}}",
      "autoTopup": "{{subscriber.autoTopup}}",
      "frequencyPeriod": "{{subscriber.frequencyPeriod}}",
      "frequency": "{{subscriber.frequency}}",
      "nextUpcomingTopupDate": "{{subscriber.nextUpcomingTopupDate}}",
      "isAffiliate": "{{subscriber.isAffiliate}}"
    },
    "subscriberDetail": {
      "companyId": "{{subscriberDetail.companyId}}",
      "userIndex": "{{subscriberDetail.userIndex}}",
      "firstName": "{{subscriberDetail.firstName}}",
      "middleName": "{{subscriberDetail.middleName}}",
      "lastName": "{{subscriberDetail.lastName}}",
      "company": "{{subscriberDetail.company}}",
      "address1": "{{subscriberDetail.address1}}",
      "address2": "{{subscriberDetail.address2}}",
      "city": "{{subscriberDetail.city}}",
      "state": "{{subscriberDetail.state}}",
      "country": "{{subscriberDetail.country}}",
      "zip": "{{subscriberDetail.zip}}",
      "shippingaddress1": "{{subscriberDetail.shippingAddress1}}",
      "shippingaddress2": "{{subscriberDetail.shippingAddress2}}",
      "shippingcity": "{{subscriberDetail.shippingCity}}",
      "shippingstate": "{{subscriberDetail.shippingState}}",
      "shippingcountry": "{{subscriberDetail.shippingCountry}}",
      "shippingzip": "{{subscriberDetail.shippingZip}}",
      "phoneHome": "{{subscriberDetail.phoneHome}}",
      "phoneWork": "{{subscriberDetail.phoneWork}}",
      "email": "{{subscriberDetail.email}}",
      "createDate": "{{subscriberDetail.createDate}}",
      "lastModify": "{{subscriberDetail.lastModify}}",
      "newUser": "{{subscriberDetail.newUser}}",
      "taxType": "{{subscriberDetail.taxType}}",
      "creditCardType": "{{subscriberDetail.creditCardType}}",
      "encryptedCreditCardNumber": "{{subscriberDetail.encryptedCreditCardNumber}}",
      "ccEncryptionMethod": "{{subscriberDetail.ccEncryptionMethod}}",
      "creditExpiration": "{{subscriberDetail.creditExpiration}}",
      "creditHolderName": "{{subscriberDetail.creditHolderName}}",
      "language": "{{subscriberDetail.language}}",
      "preferredCurrency": "{{subscriberDetail.preferredCurrency}}",
      "userCategory": "{{subscriberDetail.userCategory}}",
      "userIdentificationNo": "{{subscriberDetail.userIdentificationNo}}",
      "mobile": "{{subscriberDetail.mobile}}",
      "dateOfBirth": "{{subscriberDetail.dateOfBirth}}",
      "gender": "{{subscriberDetail.gender}}",
      "paymentResponsible": "{{subscriberDetail.paymentResponsible}}",
      "lastRenewalDate": "{{subscriberDetail.lastRenewalDate}}",
      "invoicePreference": "{{subscriberDetail.invoicePreference}}",
      "tags": "{{subscriberDetail.tags}}"
    }
  },
  "subscriber.deleted": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "subscriber": {
      "companyId": "{{subscriber.companyId}}",
      "subscriberIndex": "{{subscriber.subscriberIndex}}",
      "subscriberId": "{{subscriber.subscriberId}}",
      "userActive": "{{subscriber.userActive}}",
      "accountStatus": "{{subscriber.accountStatus}}",
      "lastModify": "{{subscriber.lastModify}}"
    },
    "subscriberDetail": {
      "companyId": "{{subscriberDetail.companyId}}",
      "userIndex": "{{subscriberDetail.userIndex}}",
      "firstName": "{{subscriberDetail.firstName}}",
      "lastName": "{{subscriberDetail.lastName}}",
      "email": "{{subscriberDetail.email}}",
      "lastModify": "{{subscriberDetail.lastModify}}"
    }
  },
  "servicetransaction.purchased": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "service": {
      "companyId": "{{service.companyId}}",
      "serviceTransactionIndex": "{{service.serviceTransactionIndex}}",
      "serviceOptionIndex": "{{service.serviceOptionIndex}}",
      "serviceIndex": "{{service.serviceIndex}}",
      "userIndex": "{{service.userIndex}}",
      "servicePurchaseDate": "{{service.servicePurchaseDate}}",
      "serviceActivationDate": "{{service.serviceActivationDate}}",
      "startDate": "{{service.startDate}}",
      "endDate": "{{service.endDate}}",
      "inputData1": "{{service.inputData1}}",
      "inputData2": "{{service.inputData2}}",
      "inputData3": "{{service.inputData3}}",
      "provisioningStatus": "{{service.provisioningStatus}}",
      "state": "{{service.state}}",
      "serviceCycleCount": "{{service.serviceCycleCount}}",
      "alertsCount": "{{service.alertsCount}}",
      "lastModify": "{{service.lastModify}}",
      "planIndex": "{{service.planIndex}}",
      "subscriptionIndex": "{{service.subscriptionIndex}}",
      "barringStatus": "{{service.barringStatus}}",
      "item": "{{service.item}}"
    }
  },
  "servicetransaction.updated": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "service": {
      "companyId": "{{service.companyId}}",
      "serviceTransactionIndex": "{{service.serviceTransactionIndex}}",
      "serviceOptionIndex": "{{service.serviceOptionIndex}}",
      "serviceIndex": "{{service.serviceIndex}}",
      "userIndex": "{{service.userIndex}}",
      "servicePurchaseDate": "{{service.servicePurchaseDate}}",
      "serviceActivationDate": "{{service.serviceActivationDate}}",
      "startDate": "{{service.startDate}}",
      "endDate": "{{service.endDate}}",
      "inputData1": "{{service.inputData1}}",
      "inputData2": "{{service.inputData2}}",
      "inputData3": "{{service.inputData3}}",
      "provisioningStatus": "{{service.provisioningStatus}}",
      "state": "{{service.state}}",
      "serviceBillState": "{{service.serviceBillState}}",
      "serviceCycleCount": "{{service.serviceCycleCount}}",
      "alertsCount": "{{service.alertsCount}}",
      "lastModify": "{{service.lastModify}}",
      "planIndex": "{{service.planIndex}}",
      "subscriptionIndex": "{{service.subscriptionIndex}}",
      "barringStatus": "{{service.barringStatus}}",
      "item": "{{service.item}}"
    }
  },
  "servicetransaction.cancelled": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "service": {
      "companyId": "{{service.companyId}}",
      "serviceTransactionIndex": "{{service.serviceTransactionIndex}}",
      "serviceOptionIndex": "{{service.serviceOptionIndex}}",
      "serviceIndex": "{{service.serviceIndex}}",
      "userIndex": "{{service.userIndex}}",
      "startDate": "{{service.startDate}}",
      "endDate": "{{service.endDate}}",
      "state": "{{service.state}}",
      "serviceBillState": "{{service.serviceBillState}}",
      "serviceCycleCount": "{{service.serviceCycleCount}}",
      "lastModify": "{{service.lastModify}}",
      "planIndex": "{{service.planIndex}}",
      "item": "{{service.item}}"
    }
  },
  "servicetransaction.expired": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "service": {
      "companyId": "{{service.companyId}}",
      "serviceTransactionIndex": "{{service.serviceTransactionIndex}}",
      "serviceOptionIndex": "{{service.serviceOptionIndex}}",
      "serviceIndex": "{{service.serviceIndex}}",
      "userIndex": "{{service.userIndex}}",
      "startDate": "{{service.startDate}}",
      "endDate": "{{service.endDate}}",
      "state": "{{service.state}}",
      "serviceBillState": "{{service.serviceBillState}}",
      "serviceCycleCount": "{{service.serviceCycleCount}}",
      "planIndex": "{{service.planIndex}}",
      "item": "{{service.item}}"
    }
  },
  "payment.success": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "payment": {
      "companyId": "{{payment.companyId}}",
      "paymentNumber": "{{payment.paymentNumber}}",
      "paymentMethod": "{{payment.paymentMethod}}",
      "createDate": "{{payment.createDate}}",
      "userIndex": "{{payment.userIndex}}",
      "amount": "{{payment.amount}}",
      "remark": "{{payment.remark}}",
      "exported1": "{{payment.exported1}}",
      "prepayCardId": "{{payment.prepayCardId}}",
      "paymentId": "{{payment.paymentId}}",
      "paymentReceiver": "{{payment.paymentReceiver}}",
      "paymentCurrency": "{{payment.paymentCurrency}}",
      "paymentAmount": "{{payment.paymentAmount}}",
      "paymentCurrencyRate": "{{payment.paymentCurrencyRate}}",
      "transactionFee": "{{payment.transactionFee}}",
      "unallocatedAmount": "{{payment.unallocatedAmount}}"
    }
  },
  "payment.failed": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "payment": {
      "companyId": "{{payment.companyId}}",
      "paymentNumber": "{{payment.paymentNumber}}",
      "paymentMethod": "{{payment.paymentMethod}}",
      "createDate": "{{payment.createDate}}",
      "userIndex": "{{payment.userIndex}}",
      "amount": "{{payment.amount}}",
      "remark": "{{payment.remark}}",
      "paymentId": "{{payment.paymentId}}",
      "paymentCurrency": "{{payment.paymentCurrency}}",
      "status": "FAILED",
      "failureReason": "PROCESSING_ERROR"
    }
  },
  "bill.generated": {
    "eventType": "{{eventType}}",
    "eventTime": "{{eventTime}}",
    "bill": {
      "companyId": "{{bill.companyId}}",
      "billIndex": "{{bill.billIndex}}",
      "billType": "{{bill.billType}}",
      "userIndex": "{{bill.userIndex}}",
      "billStartDate": "{{bill.billStartDate}}",
      "billEndDate": "{{bill.billEndDate}}",
      "createDate": "{{bill.createDate}}",
      "emailed": "{{bill.emailed}}",
      "emailedSessions": "{{bill.emailedSessions}}",
      "paymentNumber": "{{bill.paymentNumber}}",
      "total": "{{bill.total}}",
      "subTotal": "{{bill.subTotal}}",
      "dueDate": "{{bill.dueDate}}",
      "unpaidAmount": "{{bill.unpaidAmount}}",
      "status": "{{bill.status}}",
      "preferredCurrency": "{{bill.preferredCurrency}}"
    }
  }
};

jQuery(document).ready(function() {
    var webhookConfigId = "${webhookConfigId}";
    if (webhookConfigId != 0) {
        makeAjaxSubmit('webhookConfig-general-fm', false, true);
    } else {
        makeAjaxSubmit('webhookConfig-general-fm', true, true);
    }
    const eventTypeSelect = document.getElementById('eventType');
    
    // Initialize the schema table viewer
    initSchemaTableViewer();
    // Add event listener for the event type selection
    if (eventTypeSelect) {
        eventTypeSelect.addEventListener('change', updateHttpBody);
    }
});

// Function to update the HTTP body based on the selected event type
function updateHttpBody() {
    const eventTypeSelect = document.getElementById('eventType');
    const httpBodyTextarea = document.getElementById('httpBody');
    
    if (!eventTypeSelect || !httpBodyTextarea) {
        console.error('Required elements not found');
        return;
    }
    
    const selectedEventType = eventTypeSelect.value;
    
    if (!selectedEventType) {
        httpBodyTextarea.value = 'There is no event selected for now';
        return;
    }
    
    if (eventPayloadTemplates[selectedEventType]) {
        // Convert the object to a properly formatted JSON string
        httpBodyTextarea.value = JSON.stringify(eventPayloadTemplates[selectedEventType], null, 4);
    } else {
        httpBodyTextarea.value = 'No template found for this event type';
    }
}

function validateForm() {
    var form = document.getElementById('<portlet:namespace />fm');

    var headerRows = document.querySelectorAll('.header-row');
    var valid = true;

    headerRows.forEach(function(row) {
        var nameField = row.querySelector('.header-name');
        var valueField = row.querySelector('.header-value');

        if (!nameField.value.trim()) {
            nameField.classList.add('field-error');
            valid = false;
        } else {
            nameField.classList.remove('field-error');
        }
    });

    var parameterRows = document.querySelectorAll('.parameter-row');
    parameterRows.forEach(function(row) {
        var nameField = row.querySelector('.parameter-name');
        var valueField = row.querySelector('.parameter-value');

        if (!nameField.value.trim()) {
            nameField.classList.add('field-error');
            valid = false;
        } else {
            nameField.classList.remove('field-error');
        }
    });

    console.log("Form validation result:", valid);
    return valid;
}

function addHeaderRow() {
    var template = document.querySelector('.header-row-template');
    if (!template) {
        console.error("Header row template not found");
        return;
    }

    var clone = template.cloneNode(true);
    clone.classList.remove('header-row-template');
    clone.classList.add('header-row');
    clone.style.display = '';

    var headerContainer = document.getElementById('<portlet:namespace />headersContainer');
    if (headerContainer) {
        headerContainer.appendChild(clone);
    } else {
        console.error("Headers container not found");
    }
}

function addParameterRow() {
    var template = document.querySelector('.parameter-row-template');
    if (!template) {
        console.error("Parameter row template not found");
        return;
    }

    var clone = template.cloneNode(true);
    clone.classList.remove('parameter-row-template');
    clone.classList.add('parameter-row');
    clone.style.display = '';

    var parameterContainer = document.getElementById('<portlet:namespace />parametersContainer');
    if (parameterContainer) {
        parameterContainer.appendChild(clone);
    } else {
        console.error("Parameters container not found");
    }
}

function removeRow(button) {
    if (!button) {
        console.error("Button reference is missing");
        return;
    }

    var row = button.closest('tr');
    if (row && row.parentNode) {
        try {
            row.parentNode.removeChild(row);
        } catch (e) {
            console.error("Error removing row:", e);
            // Alternative approach for modern browsers
            try {
                row.remove();
            } catch (e2) {
                console.error("Alternative removal also failed:", e2);
            }
        }
    } else {
        console.error("Row or parent node not found");
    }
}
</script>

<alepo-core:div class="card">
    <alepo-core:div class="card-body">
        <form id="webhookConfig-general-fm" name="<portlet:namespace/>fm" action="${actionURL}" method="POST">
            <input type="hidden" name="<%= Constants.CMD %>"
                value="<%= webhookConfigId > 0 ? Constants.UPDATE : Constants.ADD %>" />
            <input type="hidden" name="webhookConfigId" value="<%= webhookConfigId %>" />

            <h4 class="alepo-card-header generic-text-color">
                <c:choose>
                    <c:when test="<%= webhookConfigId > 0 %>">
                        <liferay-ui:message key="edit-webhook" />
                    </c:when>
                    <c:otherwise>
                        <liferay-ui:message key="add-webhook" />
                    </c:otherwise>
                </c:choose>
            </h4>

            <alepo-core:div class="row px-4 pt-3 taglib-search-iterator">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="webhookName">
                        <label>
                            <liferay-ui:message key="webhook-name" />
                            <font color="red">*</font>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="webhookName">
                        <alepo-core:input type="text" id="webhookName" size="35" name="name" class="required" value="<%= webhookConfig.getName() %>" />
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="description">
                        <label>
                            <liferay-ui:message key="description" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="description">
                        <alepo-core:input type="text" id="description" size="35" name="description" value="<%= webhookConfig.getDescription() %>" />
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2">
				    <alepo-core:div class="row" dependson="eventType">
				        <label class="field-label"><liferay-ui:message key="event-type" /> <font color="red">*</font></label>
				    </alepo-core:div>
				    <alepo-core:div class="row" dependson="eventType">
				        <select id="eventType" name="eventType" class="form-control required">
				            <option value="" selected="selected"><liferay-ui:message key="select-event-type" /></option>
				            <c:forEach items="<%= eventTypes %>" var="eventType">
				                <option value="${eventType.key}" <c:if test="${eventType.key eq webhookConfig.eventType}">selected</c:if>>${eventType.value}</option>
				            </c:forEach>
				        </select>
				    </alepo-core:div>
				</alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="httpMethod">
                        <label><liferay-ui:message key="http-method" /> <font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="httpMethod">
                        <select id="httpMethod" name="httpMethod" class="form-control required">
                             <option value="" selected="selected"><liferay-ui:message key="select-http-method" /></option>
					            <c:forEach items="<%= httpMethods %>" var="method">
					                <option value="${method}" <c:if test="${method eq webhookConfig.httpMethod}">selected</c:if>>${method}</option>
					            </c:forEach>
					        </select>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2">
				    <alepo-core:div class="row" dependson="webhookUrl">
				        <label><liferay-ui:message key="webhook-url" /> <font color="red">*</font></label>
				    </alepo-core:div>
				    <alepo-core:div class="row" dependson="webhookUrl">
				        <alepo-core:input type="text" id="webhookUrl" size="35" name="url" class="required"
				            value="<%= (webhookConfig.getUrl() != null && !webhookConfig.getUrl().isEmpty()) ? webhookConfig.getUrl() : "https://ems.alepo.com/api/user" %>"
				            placeholder="https://ems.alepo.com/api/user" />
				    </alepo-core:div>
				</alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="secret">
                        <label><liferay-ui:message key="Secret" /> <font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="secret">
                        <input type="password" id="secret" size="35" name="secret" class="required" value="${webhookConfig.secret}" />
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-md-6 pb-2 mt-4 pl-4">
                    <alepo-core:div class="row" dependson="active">
                        <alepo-core:check id="active" name="active" checked="${webhookConfig.active}" />
                        <label>
                            <liferay-ui:message key="active" />
                        </label>
                    </alepo-core:div>
                </alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" style="display:none;">
				    <alepo-core:div class="row" dependson="schema">
				        <label><liferay-ui:message key="Schema" /> <font color="red">*</font></label>
				    </alepo-core:div>
				    <alepo-core:div class="row" dependson="schema">
				        <select id="schema" name="schema" class="form-control required">
				            <option value="1.0" selected="selected">1.0</option>
				        </select>
				    </alepo-core:div>
				</alepo-core:div>
				
                <!-- HTTP Headers Section -->
                <alepo-core:div class="col-md-12 pb-2">
                    <alepo-core:div class="row">
                        <fieldset style="width:100%">
                            <legend>
                                <label><liferay-ui:message key="http-headers" /></label>
                            </legend>
                            <alepo-core:div>
                                <button type="button" onclick="addHeaderRow();" class="add-button float-right"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ADD" /></button>
                            </alepo-core:div>
                            <table id="headersTable" class="taglib-search-iterator" width="100%">
                                <thead>
                                    <tr class="portlet-section-header results-header">
                                        <th width="35%" class="pl-4">
                                            <label>
                                                <liferay-ui:message key="header-name" />
                                                <font color="red">*</font>
                                            </label>
                                        </th>
                                        <th width="35%" class="pl-4">
                                            <label>
                                                <liferay-ui:message key="header-value" />
                                            </label>
                                        </th>
                                        <th width="30%">&nbsp;</th>
                                    </tr>
                                </thead>
                                <tbody id="<portlet:namespace />headersContainer">
                                    <!-- Template row - hidden, used for adding new rows -->
                                    <tr class="header-row-template" style="display: none;">
                                        <td align="center">
                                            <input type="text" class="form-control header-name" name="headerNames" placeholder="Header Name" />
                                        </td>
                                        <td align="center">
                                            <input type="text" class="form-control header-value" name="headerValues" placeholder="Header Value" />
                                        </td>
                                        <td align="center">
                                            <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_HEADER" /></button>
                                        </td>
                                    </tr>

                                    <%
                                    List<WebhookParameter> headers = parameters.stream().filter(p -> "header".equals(p.getType())).collect(Collectors.toList());
                                    if (headers.isEmpty()) {
                                    %>
                                        <tr class="header-row">
                                            <td align="center">
                                                <input type="text" class="form-control header-name" name="headerNames" value="x-company-secret" />
                                            </td>
                                            <td align="center">
                                                <input type="text" class="form-control header-value" name="headerValues" value="Bearer {{secret}}" />
                                            </td>
                                            <td align="center">
                                                <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_HEADER"/></button>
                                            </td>
                                        </tr>
                                    <%
                                    } else {
                                        for (WebhookParameter header : headers) {
                                    %>
                                        <tr class="header-row">
                                            <td align="center">
                                                <input type="text" class="form-control header-name" name="headerNames" value="<%= header.getName() %>" />
                                            </td>
                                            <td align="center">
                                                <input type="text" class="form-control header-value" name="headerValues" value="<%= header.getValue() %>" />
                                            </td>
                                            <td align="center">
                                                <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_HEADER" /></button>
                                                <input type="hidden" name="headerIds" value="<%= header.getWebhookParameterId() %>" />
                                            </td>
                                        </tr>
                                    <%
                                        }
                                    }
                                    %>
                                </tbody>
                            </table>
                        </fieldset>
                    </alepo-core:div>
                </alepo-core:div>

                <alepo-core:div class="col-md-12 pb-2">
                    <alepo-core:div class="row" dependson="httpBody">
                        <alepo-core:div class="ml-1 pb-2">
                        	<label><liferay-ui:message key="HTTP_JSON_BODY" />&nbsp;<font color="red">*</font></label>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="httpBody">
                        <textarea id="httpBody" name="httpBody" class="form-control required" rows="10" style="font-family: monospace;height: auto;width: 100%;"><c:choose><c:when test="${empty webhookConfig.httpBody}"></c:when><c:otherwise>${webhookConfig.httpBody}</c:otherwise></c:choose></textarea>
                    </alepo-core:div>
                </alepo-core:div>

            </alepo-core:div>
            <alepo-core:div class="col-md-12 pb-2">
	            <alepo-core:div class="row ml-1" dependson="openSchemaTable">
							    <a href="javascript:void(0);" onclick="openSchemaTable(); return false;"><i class="fa fa-info-circle"></i> <liferay-ui:message key="FIELD_REFERENCE" /></a>
				</alepo-core:div>
			</alepo-core:div>
            <alepo-core:div class="actions alepo-card-footer mx-2">
                <% if (webhookConfigId == 0L) { %>
                    <alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateForm();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon" />
                <% } else { %>
                    <alepo-core:submit id="save-button" languageKey="UPDATE" onclick="return validateForm();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" />
                <% } %>
                 <button class="cancel-button" type="button" onClick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL"/></button>
            </alepo-core:div>
        </form>
    </alepo-core:div>
</alepo-core:div>