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
    String currentTime = String.valueOf(System.currentTimeMillis());
%>
<!-- Include the external CSS file -->
<link href="<%=request.getContextPath()%>/css/json_viewer/json_viewer.css?<%=currentTime%>" rel="stylesheet" type="text/css" />
<script type="text/javascript">
const examplePayloadsByEventType = {
        "subscriber.created": {
		    "eventType": "subscriber.created",
		    "eventTime": "2025-04-09T10:15:30Z",
		    "subscriber": {
		      "companyId": 1001,
		      "subscriberIndex": 12346,
		      "subscriberId": "janesmith@example.com",
		      "location": "San Francisco",
		      "encryptedPassword": "hashedpassword456",
		      "expiryDate": "2026-04-09T00:00:00Z",
		      "startDate": "2025-04-09T00:00:00Z",
		      "userActive": true,
		      "billingPolicyIndex": 2,
		      "userPaymentBalance": 0,
		      "lockout": false,
		      "gracePeriodDays": 14,
		      "referralCount": 0,
		      "billingCycle": 1,
		      "PIndex": 2,
		      "depositPaid": 50.00,
		      "enableSelfCare": true,
		      "forceChangePassword": true,
		      "itemizedBill": false,
		      "barringStatus": 0,
		      "hotLineStatus": 0,
		      "dunningActionStatus": 0,
		      "customField1": "New Customer",
		      "lastModify": "2025-04-09T10:15:30Z",
		      "firstLogon": null,
		      "lastLoginTime": null,
		      "accountStatus": 1,
		      "firstActivationDate": "2025-04-09T10:15:30Z",
		      "prorateCoefficient": 1.0,
		      "maxDebt": 200,
		      "paymentType": 1,
		      "AutoTopup": 0,
		      "isAffiliate": false
		    },
		    "subscriberDetail": {
		      "companyId": 1001,
		      "userIndex": 12346,
		      "firstName": "Jane",
		      "lastName": "Smith",
		      "company": "Tech Solutions LLC",
		      "address1": "456 Market Street",
		      "address2": "Suite 300",
		      "city": "San Francisco",
		      "state": "CA",
		      "country": 840,
		      "zip": "94105",
		      "shippingaddress1": "456 Market Street",
		      "shippingaddress2": "Suite 300",
		      "shippingcity": "San Francisco",
		      "shippingstate": "CA",
		      "shippingcountry": "US",
		      "shippingzip": "94105",
		      "phoneHome": "415-555-1234",
		      "phoneWork": "415-555-5678",
		      "email": "janesmith@example.com",
		      "createDate": "2025-04-09T10:15:30Z",
		      "lastModify": "2025-04-09T10:15:30Z",
		      "newUser": 1,
		      "taxType": 1,
		      "creditCardType": 1,
		      "encryptedCreditCardNumber": "encryptedvalue456",
		      "ccEncryptionMethod": 2,
		      "creditExpiration": 202712,
		      "creditHolderName": "Jane Smith",
		      "language": "en-US",
		      "preferredCurrency": "USD",
		      "userCategory": "business",
		      "userIdentificationNo": "ID789012",
		      "mobile": "415-555-9876",
		      "dateOfBirth": "1990-08-21T00:00:00Z",
		      "gender": 2,
		      "paymentResponsible": true,
		      "invoicePreference": 1,
		      "tags": "business,new"
		    },
		    "UpdatedValue": {
		      "subscriber": {},
		      "subscriberDetail": {}
		    }
		  },
		  "subscriber.updated": {
		    "eventType": "subscriber.updated",
		    "eventTime": "2025-04-09T15:42:17Z",
		    "subscriber": {
		      "companyId": 1001,
		      "subscriberIndex": 12345,
		      "subscriberId": "johndoe@example.com",
		      "location": "New York",
		      "encryptedPassword": "hashedpassword123",
		      "expiryDate": "2026-04-09T00:00:00Z",
		      "startDate": "2025-01-15T00:00:00Z",
		      "userActive": true,
		      "billingPolicyIndex": 3,
		      "userPaymentBalance": 250.75,
		      "lockout": false,
		      "gracePeriodDays": 14,
		      "referralCount": 3,
		      "billingCycle": 1,
		      "PIndex": 4,
		      "depositPaid": 100.00,
		      "enableSelfCare": true,
		      "forceChangePassword": false,
		      "itemizedBill": true,
		      "barringStatus": 0,
		      "hotLineStatus": 0,
		      "dunningActionStatus": 0,
		      "customField1": "VIP Customer",
		      "customNumField1": 1500,
		      "lastModify": "2025-04-09T15:42:17Z",
		      "firstLogon": "2025-01-15T12:30:45Z",
		      "lastLoginTime": "2025-04-08T18:22:33Z",
		      "accountStatus": 1,
		      "prorateCoefficient": 1.0,
		      "maxDebt": 500,
		      "paymentType": 2,
		      "AutoTopup": 1,
		      "frequencyPeriod": 30,
		      "frequency": 1,
		      "nextUpcomingTopupDate": "2025-05-09T00:00:00Z",
		      "isAffiliate": false
		    },
		    "subscriberDetail": {
		      "companyId": 1001,
		      "userIndex": 12345,
		      "firstName": "John",
		      "middleName": "Robert",
		      "lastName": "Doe",
		      "company": "Acme Inc.",
		      "address1": "123 Main Street",
		      "address2": "Apt 4B",
		      "city": "New York",
		      "state": "NY",
		      "country": 840,
		      "zip": "10001",
		      "shippingaddress1": "123 Main Street",
		      "shippingaddress2": "Apt 4B",
		      "shippingcity": "New York",
		      "shippingstate": "NY",
		      "shippingcountry": "US",
		      "shippingzip": "10001",
		      "phoneHome": "212-555-1234",
		      "phoneWork": "212-555-5678",
		      "email": "johndoe@example.com",
		      "createDate": "2025-01-15T00:00:00Z",
		      "lastModify": "2025-04-09T15:42:17Z",
		      "newUser": 0,
		      "taxType": 1,
		      "creditCardType": 2,
		      "encryptedCreditCardNumber": "encryptedvalue123",
		      "ccEncryptionMethod": 2,
		      "creditExpiration": 202612,
		      "creditHolderName": "John R Doe",
		      "language": "en-US",
		      "preferredCurrency": "USD",
		      "userCategory": "residential",
		      "userIdentificationNo": "ID123456",
		      "mobile": "212-555-9876",
		      "dateOfBirth": "1985-06-15T00:00:00Z",
		      "gender": 1,
		      "paymentResponsible": true,
		      "lastRenewalDate": "2025-03-15T00:00:00Z",
		      "invoicePreference": 2,
		      "tags": "premium,loyal,early-adopter"
		    },
		    "UpdatedValue": {
		      "subscriber": {
		        "userPaymentBalance": {
		          "oldValue": 200.25,
		          "newValue": 250.75
		        },
		        "lastModify": {
		          "oldValue": "2025-03-15T09:22:45Z",
		          "newValue": "2025-04-09T15:42:17Z"
		        },
		        "lastLoginTime": {
		          "oldValue": "2025-04-01T14:15:32Z",
		          "newValue": "2025-04-08T18:22:33Z"
		        }
		      },
		      "subscriberDetail": {
		        "phoneWork": {
		          "oldValue": "212-555-4321",
		          "newValue": "212-555-5678"
		        },
		        "lastModify": {
		          "oldValue": "2025-03-15T09:22:45Z",
		          "newValue": "2025-04-09T15:42:17Z"
		        }
		      }
		    }
		  },
		  "subscriber.deleted": {
		    "eventType": "subscriber.deleted",
		    "eventTime": "2025-04-09T18:22:45Z",
		    "subscriber": {
		      "companyId": 1001,
		      "subscriberIndex": 12344,
		      "subscriberId": "michaelwilson@example.com",
		      "userActive": false,
		      "accountStatus": 0,
		      "lastModify": "2025-04-09T18:22:45Z"
		    },
		    "subscriberDetail": {
		      "companyId": 1001,
		      "userIndex": 12344,
		      "firstName": "Michael",
		      "lastName": "Wilson",
		      "email": "michaelwilson@example.com",
		      "lastModify": "2025-04-09T18:22:45Z"
		    },
		    "UpdatedValue": {
		      "subscriber": {
		        "userActive": {
		          "oldValue": true,
		          "newValue": false
		        },
		        "accountStatus": {
		          "oldValue": 1,
		          "newValue": 0
		        },
		        "lastModify": {
		          "oldValue": "2025-03-12T14:30:22Z",
		          "newValue": "2025-04-09T18:22:45Z"
		        }
		      },
		      "subscriberDetail": {
		        "lastModify": {
		          "oldValue": "2025-03-12T14:30:22Z",
		          "newValue": "2025-04-09T18:22:45Z"
		        }
		      }
		    }
		  },
    "servicetransaction.purchased": {
      "eventType": "servicetransaction.purchased",
      "eventTime": "2025-04-10T09:22:15Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12345,
        "subscriberId": "johndoe@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "service": {
        "transactionId": "TX-98765432",
        "serviceId": "PREMIUM-PLAN",
        "serviceIndex": 345,
        "planCode": "PREM-MONTHLY",
        "startDate": "2025-04-10T00:00:00Z",
        "endDate": "2025-05-10T00:00:00Z",
        "status": "ACTIVE",
        "quantity": 1,
        "basePrice": 49.99,
        "discountAmount": 5.00,
        "taxAmount": 4.50,
        "totalAmount": 49.49,
        "billingCycle": 1,
        "autoRenew": true,
        "transactionDate": "2025-04-10T09:22:15Z",
        "transactionType": "NEW",
        "paymentMethod": "CREDIT_CARD",
        "prorationApplied": false,
        "subscriptionFeatures": ["HD_STREAMING", "MULTI_DEVICE", "OFFLINE_DOWNLOAD"],
        "promotionCode": "NEWUSER5",
        "isTrialPeriod": false,
        "deviceId": "DEVICE-ID-123456",
        "ipAddress": "192.168.1.100",
        "notes": "Initial subscription purchase"
      }
    },
    "servicetransaction.updated": {
      "eventType": "servicetransaction.updated",
      "eventTime": "2025-04-15T14:35:27Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12345,
        "subscriberId": "johndoe@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "service": {
        "transactionId": "TX-98765432",
        "serviceId": "PREMIUM-PLAN",
        "serviceIndex": 345,
        "planCode": "PREM-ANNUAL",
        "startDate": "2025-04-10T00:00:00Z",
        "endDate": "2026-04-10T00:00:00Z",
        "status": "ACTIVE",
        "quantity": 1,
        "basePrice": 499.99,
        "discountAmount": 100.00,
        "taxAmount": 39.99,
        "totalAmount": 439.98,
        "billingCycle": 12,
        "autoRenew": true,
        "transactionDate": "2025-04-15T14:35:27Z",
        "transactionType": "UPGRADE",
        "paymentMethod": "CREDIT_CARD",
        "prorationApplied": true,
        "prorationAmount": 45.50,
        "subscriptionFeatures": ["HD_STREAMING", "MULTI_DEVICE", "OFFLINE_DOWNLOAD", "PREMIUM_SUPPORT"],
        "promotionCode": "ANNUAL20",
        "deviceId": "DEVICE-ID-123456",
        "ipAddress": "192.168.1.100",
        "notes": "Upgraded from monthly to annual plan"
      },
      "UpdatedValue": {
        "service": {
          "planCode": {
            "oldValue": "PREM-MONTHLY",
            "newValue": "PREM-ANNUAL"
          },
          "endDate": {
            "oldValue": "2025-05-10T00:00:00Z",
            "newValue": "2026-04-10T00:00:00Z"
          },
          "basePrice": {
            "oldValue": 49.99,
            "newValue": 499.99
          },
          "discountAmount": {
            "oldValue": 5.00,
            "newValue": 100.00
          },
          "taxAmount": {
            "oldValue": 4.50,
            "newValue": 39.99
          },
          "totalAmount": {
            "oldValue": 49.49,
            "newValue": 439.98
          },
          "billingCycle": {
            "oldValue": 1,
            "newValue": 12
          },
          "subscriptionFeatures": {
            "oldValue": ["HD_STREAMING", "MULTI_DEVICE", "OFFLINE_DOWNLOAD"],
            "newValue": ["HD_STREAMING", "MULTI_DEVICE", "OFFLINE_DOWNLOAD", "PREMIUM_SUPPORT"]
          },
          "promotionCode": {
            "oldValue": "NEWUSER5",
            "newValue": "ANNUAL20"
          }
        }
      }
    },
    "servicetransaction.cancelled": {
      "eventType": "servicetransaction.cancelled",
      "eventTime": "2025-04-20T16:45:30Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12346,
        "subscriberId": "janesmith@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "service": {
        "transactionId": "TX-87654321",
        "serviceId": "BASIC-PLAN",
        "serviceIndex": 267,
        "planCode": "BASIC-MONTHLY",
        "startDate": "2025-04-09T00:00:00Z",
        "endDate": "2025-05-09T00:00:00Z",
        "cancellationDate": "2025-04-20T16:45:30Z",
        "effectiveCancellationDate": "2025-05-09T00:00:00Z",
        "status": "CANCELLED",
        "previousStatus": "ACTIVE",
        "quantity": 1,
        "basePrice": 19.99,
        "cancellationReason": "SWITCHED_TO_COMPETITOR",
        "cancellationCategory": "VOLUNTARY",
        "refundAmount": 6.50,
        "refundId": "REF-123456",
        "prorationApplied": true,
        "prorationAmount": 6.50,
        "autoRenew": false,
        "retentionOfferMade": true,
        "retentionOfferAccepted": false,
        "notes": "Customer cancelled due to switching to competitor service",
        "ipAddress": "192.168.2.200",
        "deviceId": "DEVICE-ID-654321"
      },
      "UpdatedValue": {
        "service": {
          "status": {
            "oldValue": "ACTIVE",
            "newValue": "CANCELLED"
          },
          "autoRenew": {
            "oldValue": true,
            "newValue": false
          }
        }
      }
    },
    "servicetransaction.expired": {
      "eventType": "servicetransaction.expired",
      "eventTime": "2025-04-25T00:00:15Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12347,
        "subscriberId": "roberthughes@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "service": {
        "transactionId": "TX-76543210",
        "serviceId": "PREMIUM-TRIAL",
        "serviceIndex": 189,
        "planCode": "PREM-TRIAL-14DAY",
        "startDate": "2025-04-11T00:00:00Z",
        "endDate": "2025-04-25T00:00:00Z",
        "expirationDate": "2025-04-25T00:00:15Z",
        "status": "EXPIRED",
        "previousStatus": "ACTIVE",
        "quantity": 1,
        "basePrice": 0.00,
        "isTrialPeriod": true,
        "autoRenew": false,
        "conversionOfferMade": true,
        "conversionOfferCode": "TRIALTOREGULAR",
        "renewalReminders": 2,
        "lastReminderDate": "2025-04-24T10:00:00Z",
        "notes": "Trial period expired without conversion",
        "accessEndGracePeriod": "2025-04-27T00:00:00Z",
        "deviceId": "DEVICE-ID-789012",
        "ipAddress": "192.168.3.150"
      },
      "UpdatedValue": {
        "service": {
          "status": {
            "oldValue": "ACTIVE",
            "newValue": "EXPIRED"
          }
        }
      }
    },
    "payment.success": {
      "eventType": "payment.success",
      "eventTime": "2025-04-18T10:05:22Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12345,
        "subscriberId": "johndoe@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "payment": {
        "paymentId": "PAY-123456789",
        "invoiceId": "INV-987654",
        "transactionId": "TXN-AB12345",
        "paymentDate": "2025-04-18T10:05:22Z",
        "amount": 439.98,
        "currency": "USD",
        "paymentMethod": "CREDIT_CARD",
        "paymentMethodDetails": {
          "cardType": "VISA",
          "lastFourDigits": "4321",
          "expiryDate": "12/27",
          "cardHolderName": "John R Doe"
        },
        "processorResponse": {
          "processorId": "PROCESSOR-123",
          "authorizationCode": "AUTH123456",
          "responseCode": "00",
          "responseMessage": "APPROVED",
          "transactionId": "PROCTR-987654",
          "avsResult": "Y",
          "cvvResult": "M"
        },
        "status": "COMPLETED",
        "paymentFor": "SUBSCRIPTION_UPGRADE",
        "serviceId": "PREMIUM-PLAN",
        "serviceTransactionId": "TX-98765432",
        "ipAddress": "192.168.1.100",
        "deviceId": "DEVICE-ID-123456",
        "notes": "Payment for annual subscription upgrade"
      },
      "balanceAfter": 250.75
    },
    "payment.failed": {
      "eventType": "payment.failed",
      "eventTime": "2025-04-22T08:15:45Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12348,
        "subscriberId": "sarahjones@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "payment": {
        "paymentId": "PAY-987654321",
        "invoiceId": "INV-123456",
        "transactionId": "TXN-CD67890",
        "paymentAttemptDate": "2025-04-22T08:15:45Z",
        "amount": 29.99,
        "currency": "USD",
        "paymentMethod": "CREDIT_CARD",
        "paymentMethodDetails": {
          "cardType": "MASTERCARD",
          "lastFourDigits": "9876",
          "expiryDate": "05/26",
          "cardHolderName": "Sarah Jones"
        },
        "processorResponse": {
          "processorId": "PROCESSOR-456",
          "responseCode": "05",
          "responseMessage": "DECLINED",
          "failureReason": "INSUFFICIENT_FUNDS",
          "transactionId": "PROCTR-123456",
          "avsResult": "N",
          "cvvResult": "N"
        },
        "status": "FAILED",
        "paymentFor": "SUBSCRIPTION_RENEWAL",
        "serviceId": "STANDARD-PLAN",
        "serviceTransactionId": "TX-12345678",
        "retryAttempt": 1,
        "maxRetryAttempts": 3,
        "nextRetryDate": "2025-04-23T08:15:45Z",
        "ipAddress": "192.168.4.200",
        "deviceId": "DEVICE-ID-456789",
        "notes": "Payment failed due to insufficient funds"
      },
      "paymentFailureActions": {
        "dunningCycle": 1,
        "graceExpiryDate": "2025-05-06T00:00:00Z",
        "notificationSent": true,
        "notificationId": "NOTIFY-123456",
        "remedialActionsTaken": ["EMAIL_NOTIFICATION", "SERVICE_WARNING"]
      },
      "balanceAfter": 0.00
    },
    "bill.generated": {
      "eventType": "bill.generated",
      "eventTime": "2025-04-28T00:05:10Z",
      "subscriber": {
        "companyId": 1001,
        "subscriberIndex": 12345,
        "subscriberId": "johndoe@example.com",
        "userActive": true,
        "accountStatus": 1
      },
      "bill": {
        "billId": "BILL-123456789",
        "invoiceNumber": "INV-2025-04-12345",
        "billDate": "2025-04-28T00:05:10Z",
        "billDueDate": "2025-05-15T00:00:00Z",
        "billingPeriodStart": "2025-04-01T00:00:00Z",
        "billingPeriodEnd": "2025-04-30T23:59:59Z",
        "billAmount": 549.95,
        "outstandingBalance": 0.00,
        "totalDue": 549.95,
        "currency": "USD",
        "billStatus": "GENERATED",
        "billType": "REGULAR",
        "billFormat": "PDF",
        "billDeliveryMethod": "EMAIL",
        "billDeliveryStatus": "QUEUED",
        "billItems": [
          {
            "itemId": "ITEM-001",
            "serviceId": "PREMIUM-PLAN",
            "description": "Premium Annual Subscription",
            "quantity": 1,
            "unitPrice": 499.99,
            "discount": 0.00,
            "subtotal": 499.99,
            "tax": 49.96,
            "total": 549.95,
            "periodStart": "2025-04-01T00:00:00Z",
            "periodEnd": "2025-04-30T23:59:59Z"
          }
        ],
        "taxes": [
          {
            "taxType": "STATE",
            "taxRate": 0.08,
            "taxableAmount": 499.99,
            "taxAmount": 40.00
          },
          {
            "taxType": "CITY",
            "taxRate": 0.02,
            "taxableAmount": 499.99,
            "taxAmount": 9.96
          }
        ],
        "notes": "Monthly bill for April 2025",
        "paymentMethods": [
          {
            "type": "CREDIT_CARD",
            "lastFourDigits": "4321",
            "expiryDate": "12/27",
            "default": true
          }
        ],
        "autoPaymentScheduled": true,
        "autoPaymentDate": "2025-05-01T00:00:00Z"
      },
      "billGenerationDetails": {
        "generatedBy": "AUTOMATED_BILLING_SYSTEM",
        "templateId": "TEMPLATE-STANDARD",
        "version": "2.1",
        "processingTime": 0.45,
        "notificationId": "NOTIFY-987654"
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
    if (eventTypeSelect) {
      eventTypeSelect.addEventListener('change', function() {
        // If the JSON viewer is open, update its content
        if (document.getElementById('customJsonViewer').style.display === 'block') {
          openJsonViewer();
        }
      });
    }
    
    // Initialize the JSON viewer
    initJsonViewer();
});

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

//Function to open the JSON viewer with example payload
function openJsonViewer() {
  const eventTypeSelect = document.getElementById('eventType');
  const selectedEventType = eventTypeSelect.value;
  
  // Set the title based on the event type
  const title = "Example Payload";
  
  document.getElementById('jsonViewerTitle').textContent = title;
  
  // Set the content
  if (!selectedEventType || selectedEventType === "") {
    document.getElementById('jsonViewerContent').textContent = "Please select an Event Type to view the example payload.";
  } else if (examplePayloadsByEventType[selectedEventType]) {
    const jsonContent = JSON.stringify(examplePayloadsByEventType[selectedEventType], null, 2);
    document.getElementById('jsonViewerContent').textContent = jsonContent;
  } else {
    document.getElementById('jsonViewerContent').textContent = "No example available for the selected event type.";
  }
  
  // Show the JSON viewer
  document.getElementById('customJsonViewer').style.display = 'block';
}

// Initialize the JSON viewer controls
function initJsonViewer() {
  // Close button in the header
  const closeBtn = document.querySelector('.json-viewer-close');
  if (closeBtn) {
    closeBtn.addEventListener('click', function() {
      document.getElementById('customJsonViewer').style.display = 'none';
    });
  }
  
  // Close button in the footer
  const closeJsonBtn = document.getElementById('closeJsonBtn');
  if (closeJsonBtn) {
    closeJsonBtn.addEventListener('click', function() {
      document.getElementById('customJsonViewer').style.display = 'none';
    });
  }
  
  // Copy to clipboard button
  const copyJsonBtn = document.getElementById('copyJsonBtn');
  if (copyJsonBtn) {
    copyJsonBtn.addEventListener('click', function() {
      const content = document.getElementById('jsonViewerContent').textContent;
      
      // Create a temporary textarea element to copy the content
      const textarea = document.createElement('textarea');
      textarea.value = content;
      document.body.appendChild(textarea);
      textarea.select();
      
      try {
        // Execute copy command
        document.execCommand('copy');
       // alert('JSON copied to clipboard!');
      } catch (err) {
        console.error('Failed to copy: ', err);
       // alert('Failed to copy JSON to clipboard');
      } finally {
        document.body.removeChild(textarea);
      }
    });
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
                                                <input type="text" class="form-control header-value" name="headerValues" value="{{secret}}" />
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
                        <alepo-core:div class=" ml-2 pb-2">
						    <a href="javascript:void(0);" onclick="openJsonViewer(); return false;"><i class="fa fa-info-circle"></i> <liferay-ui:message key="EXAMPLE_PAYLOAD" /></a>
						</alepo-core:div>
						
						<!-- Custom JSON Viewer -->
							<div id="customJsonViewer" class="json-viewer-overlay">
							    <div class="json-viewer-container">
							        <div class="json-viewer-header">
							            <h5 class="json-viewer-title" id="jsonViewerTitle">JSON Data</h5>
							            <span class="json-viewer-close">&times;</span>
							        </div>
							        <div class="json-viewer-content">
							            <pre id="jsonViewerContent"></pre>
							        </div>
							        <div class="json-viewer-footer alepo-card-footer">
							            <button id="copyJsonBtn" class="btn btn-primary" type="button">
							                <i class="fa-solid fa-copy btn-icon"></i>Copy to Clipboard
							            </button>
							            <button id="closeJsonBtn" class="btn cancel-button" type="button">
							                <i class="fa-solid fa-xmark btn-outline-icon"></i>Close
							            </button>
							        </div>
							    </div>
							</div>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="httpBody">
                        <textarea id="httpBody" name="httpBody" class="form-control required" rows="10" style="font-family: monospace;height: auto;width: 100%;"><c:choose><c:when test="${empty webhookConfig.httpBody}">{
    "subscriberId": "{{subscriber.subscriberId}}",
    "email": "{{subscriber.email}}",
    "status": "{{subscriber.status}}"
}</c:when><c:otherwise>${webhookConfig.httpBody}</c:otherwise></c:choose></textarea>
                    </alepo-core:div>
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
