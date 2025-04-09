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
    List<String> httpMethods = Arrays.asList("POST", "PUT", "DELETE");
    request.setAttribute("webhookConfig", webhookConfig);
    request.setAttribute("actionURL", actionURL);
%>

<script type="text/javascript">
const schemaContent = {
		    "$schema": "http://json-schema.org/draft-07/schema#",
		    "title": "Subscriber Webhook Event Schema",
		    "description": "Schema for webhook payloads sent when subscriber events occur in the system",
		    "type": "object",
		    "properties": {
		      "eventType": {
		        "type": "string",
		        "description": "The type of event that triggered this webhook",
		        "enum": [
		          "subscriber.created",
		          "subscriber.updated",
		          "subscriber.deleted"
		        ]
		      },
		      "eventTime": {
		        "type": "string",
		        "format": "date-time",
		        "description": "ISO8601 timestamp when the event occurred"
		      },
		      "newValues": {
		        "type": "object",
		        "description": "The current state of the subscriber entities after the event",
		        "properties": {
		          "subscriber": {
		            "$ref": "#/definitions/Subscriber",
		            "description": "Current state of the Subscriber entity"
		          },
		          "subscriberDetail": {
		            "$ref": "#/definitions/SubscriberDetail",
		            "description": "Current state of the SubscriberDetail entity"
		          }
		        },
		        "additionalProperties": false
		      },
		      "UpdatedValue": {
		        "type": "object",
		        "description": "Only populated for update events. Contains only the fields that were changed, with both old and new values",
		        "properties": {
		          "subscriber": {
		            "type": "object",
		            "description": "Changes to the Subscriber entity. Property names match the field names that were updated",
		            "additionalProperties": {
		              "type": "object",
		              "properties": {
		                "oldValue": {
		                  "type": ["string", "number", "boolean", "null"],
		                  "description": "The previous value before the update"
		                },
		                "newValue": {
		                  "type": ["string", "number", "boolean", "null"],
		                  "description": "The new value after the update"
		                }
		              },
		              "required": ["newValue"]
		            }
		          },
		          "subscriberDetail": {
		            "type": "object",
		            "description": "Changes to the SubscriberDetail entity. Property names match the field names that were updated",
		            "additionalProperties": {
		              "type": "object",
		              "properties": {
		                "oldValue": {
		                  "type": ["string", "number", "boolean", "null"],
		                  "description": "The previous value before the update"
		                },
		                "newValue": {
		                  "type": ["string", "number", "boolean", "null"],
		                  "description": "The new value after the update"
		                }
		              },
		              "required": ["newValue"]
		            }
		          }
		        },
		        "additionalProperties": false
		      }
		    },
		    "required": ["eventType", "eventTime", "newValues"],
		    "examples": [
		      {
		        "eventType": "subscriber.created",
		        "eventTime": "2025-04-09T10:15:30Z",
		        "newValues": {
		          "subscriber": {
		            "subscriberIndex": 12345,
		            "subscriberId": "user123",
		            "userActive": true
		          },
		          "subscriberDetail": {
		            "userIndex": 12345,
		            "firstName": "John",
		            "lastName": "Doe",
		            "email": "john.doe@example.com"
		          }
		        },
		        "UpdatedValue": {
		          "subscriber": {},
		          "subscriberDetail": {}
		        }
		      },
		      {
		        "eventType": "subscriber.updated",
		        "eventTime": "2025-04-09T14:27:30Z",
		        "newValues": {
		          "subscriber": {
		            "subscriberIndex": 12345,
		            "subscriberId": "user123",
		            "userActive": true
		          },
		          "subscriberDetail": {
		            "userIndex": 12345,
		            "firstName": "Jane",
		            "lastName": "Doe",
		            "email": "jane.doe@example.com"
		          }
		        },
		        "UpdatedValue": {
		          "subscriber": {},
		          "subscriberDetail": {
		            "firstName": {
		              "oldValue": "John",
		              "newValue": "Jane"
		            },
		            "email": {
		              "oldValue": "john.doe@example.com",
		              "newValue": "jane.doe@example.com"
		            }
		          }
		        }
		      }
		    ],
		    "definitions": {
		      "SubscriberDetail": {
		        "type": "object",
		        "description": "Contains personal and billing information about the subscriber",
		        "properties": {
		          "companyId": { "type": "integer", "description": "The company ID this subscriber belongs to" },
		          "userIndex": { "type": "integer", "description": "Primary identifier for the subscriber detail record" },
		          "firstName": { "type": "string", "description": "Subscriber's first name" },
		          "middleName": { "type": "string", "description": "Subscriber's middle name" },
		          "lastName": { "type": "string", "description": "Subscriber's last name" },
		          "company": { "type": "string", "description": "Subscriber's company name" },
		          "address1": { "type": "string", "description": "First line of billing address" },
		          "address2": { "type": "string", "description": "Second line of billing address" },
		          "city": { "type": "string", "description": "City of billing address" },
		          "state": { "type": "string", "description": "State/province of billing address" },
		          "country": { "type": "integer", "description": "Country code of billing address" },
		          "zip": { "type": "string", "description": "ZIP/Postal code of billing address" },
		          "shippingaddress1": { "type": "string", "description": "First line of shipping address" },
		          "shippingaddress2": { "type": "string", "description": "Second line of shipping address" },
		          "shippingcity": { "type": "string", "description": "City of shipping address" },
		          "shippingstate": { "type": "string", "description": "State/province of shipping address" },
		          "shippingcountry": { "type": "string", "description": "Country of shipping address" },
		          "shippingzip": { "type": "string", "description": "ZIP/Postal code of shipping address" },
		          "phoneHome": { "type": "string", "description": "Home phone number" },
		          "phoneWork": { "type": "string", "description": "Work phone number" },
		          "phoneFax": { "type": "string", "description": "Fax number" },
		          "email": { "type": "string", "description": "Email address" },
		          "createDate": { "type": "string", "format": "date-time", "description": "When the subscriber detail record was created" },
		          "lastModify": { "type": "string", "format": "date-time", "description": "When the subscriber detail record was last modified" },
		          "newUser": { "type": "integer", "description": "Indicates if this is a new user" },
		          "taxType": { "type": "integer", "description": "Type of tax applicable to this subscriber" },
		          "creditCardType": { "type": "integer", "description": "Type of credit card used" },
		          "encryptedCreditCardNumber": { "type": "string", "description": "Encrypted credit card number" },
		          "ccEncryptionMethod": { "type": "integer", "description": "Method used to encrypt the credit card number" },
		          "creditExpiration": { "type": "integer", "description": "Credit card expiration date" },
		          "creditHolderName": { "type": "string", "description": "Name of the credit card holder" },
		          "creditHolderAddress": { "type": "string", "description": "Address of the credit card holder" },
		          "creditHolderCity": { "type": "string", "description": "City of the credit card holder" },
		          "creditHolderState": { "type": "string", "description": "State of the credit card holder" },
		          "creditHolderCountry": { "type": "string", "description": "Country of the credit card holder" },
		          "creditHolderCityZip": { "type": "string", "description": "ZIP/Postal code of the credit card holder" },
		          "customInfo1": { "type": "string", "description": "Custom information field 1" },
		          "customInfo2": { "type": "string", "description": "Custom information field 2" },
		          "customInfo3": { "type": "string", "description": "Custom information field 3" },
		          "customInfo4": { "type": "string", "description": "Custom information field 4" },
		          "customInfo5": { "type": "string", "description": "Custom information field 5" },
		          "customInfo6": { "type": "string", "description": "Custom information field 6" },
		          "customInfo7": { "type": "string", "description": "Custom information field 7" },
		          "customInfo8": { "type": "string", "description": "Custom information field 8" },
		          "customInfo9": { "type": "string", "description": "Custom information field 9" },
		          "customInfo10": { "type": "string", "description": "Custom information field 10" },
		          "customInfo11": { "type": "string", "description": "Custom information field 11" },
		          "customInfo12": { "type": "string", "description": "Custom information field 12" },
		          "customInfo13": { "type": "string", "description": "Custom information field 13" },
		          "customInfo14": { "type": "string", "description": "Custom information field 14" },
		          "customInfo15": { "type": "string", "description": "Custom information field 15" },
		          "customInfo16": { "type": "string", "description": "Custom information field 16" },
		          "customInfo17": { "type": "string", "description": "Custom information field 17" },
		          "customInfo18": { "type": "string", "description": "Custom information field 18" },
		          "customInfo19": { "type": "string", "description": "Custom information field 19" },
		          "customInfo20": { "type": "string", "description": "Custom information field 20" },
		          "customInfo21": { "type": "string", "description": "Custom information field 21" },
		          "customInfo22": { "type": "string", "description": "Custom information field 22" },
		          "customInfo23": { "type": "string", "description": "Custom information field 23" },
		          "customInfo24": { "type": "string", "description": "Custom information field 24" },
		          "customInfo25": { "type": "string", "description": "Custom information field 25" },
		          "customInfo26": { "type": "string", "description": "Custom information field 26" },
		          "customInfo27": { "type": "string", "description": "Custom information field 27" },
		          "customInfo28": { "type": "string", "description": "Custom information field 28" },
		          "customInfo29": { "type": "string", "description": "Custom information field 29" },
		          "customInfo30": { "type": "string", "description": "Custom information field 30" },
		          "comments": { "type": "string", "description": "Additional comments about the subscriber" },
		          "onExpireAction": { "type": "integer", "description": "Action to take when the subscription expires" },
		          "newUserBill": { "type": "integer", "description": "Billing setting for new users" },
		          "mbrUserIndex": { "type": "integer", "description": "Member user index" },
		          "isMbr": { "type": "boolean", "description": "Indicates if this subscriber is a member" },
		          "affiliateIndex": { "type": "integer", "description": "Affiliate index if applicable" },
		          "paymentMethod": { "type": "integer", "description": "Payment method used by the subscriber" },
		          "bankName": { "type": "string", "description": "Name of the subscriber's bank" },
		          "bankAddress": { "type": "string", "description": "Address of the subscriber's bank" },
		          "bankAccountName": { "type": "string", "description": "Name on the bank account" },
		          "bankAccountNumber": { "type": "string", "description": "Bank account number" },
		          "transferCurrencyType": { "type": "string", "description": "Currency type for transfers" },
		          "newPlanIndex": { "type": "integer", "description": "New plan index if changing plans" },
		          "language": { "type": "string", "description": "Preferred language of the subscriber" },
		          "preferredCurrency": { "type": "string", "description": "Preferred currency for billing" },
		          "userCategory": { "type": "string", "description": "Category of the user" },
		          "userIdentificationNo": { "type": "string", "description": "Identification number for the user" },
		          "mobile": { "type": "string", "description": "Mobile phone number" },
		          "securityQuestion": { "type": "string", "description": "Security question for account recovery" },
		          "securityAnswer": { "type": "string", "description": "Answer to the security question" },
		          "faxHome": { "type": "string", "description": "Home fax number" },
		          "salutation": { "type": "string", "description": "Preferred salutation (Mr., Mrs., etc.)" },
		          "dateOfBirth": { "type": "string", "format": "date-time", "description": "Subscriber's date of birth" },
		          "gender": { "type": "integer", "description": "Subscriber's gender" },
		          "userFieldsUpdateFor": { "type": "string", "description": "Fields that were updated" },
		          "lastselfcarelogin": { "type": "string", "format": "date-time", "description": "Date of last self-care portal login" },
		          "paymentResponsible": { "type": "boolean", "description": "Indicates if subscriber is responsible for payments" },
		          "lastRenewalDate": { "type": "string", "format": "date-time", "description": "Date of last subscription renewal" },
		          "customDate1": { "type": "string", "format": "date-time", "description": "Custom date field 1" },
		          "customDate2": { "type": "string", "format": "date-time", "description": "Custom date field 2" },
		          "customDate3": { "type": "string", "format": "date-time", "description": "Custom date field 3" },
		          "customDate4": { "type": "string", "format": "date-time", "description": "Custom date field 4" },
		          "customDate5": { "type": "string", "format": "date-time", "description": "Custom date field 5" },
		          "invoicePreference": { "type": "integer", "description": "Preferred invoice delivery method" },
		          "tags": { "type": "string", "description": "Tags associated with the subscriber" },
		          "userSubCategory": { "type": "string", "description": "Subcategory of the user" }
		        },
		        "required": ["userIndex"],
		        "additionalProperties": false
		      },
		      "Subscriber": {
		        "type": "object",
		        "description": "Contains account, authentication, and subscription information",
		        "properties": {
		          "companyId": { "type": "integer", "description": "The company ID this subscriber belongs to" },
		          "subscriberIndex": { "type": "integer", "description": "Primary identifier for the subscriber" },
		          "subscriberId": { "type": "string", "description": "Subscriber's login ID" },
		          "location": { "type": "string", "description": "Subscriber's location" },
		          "encryptedPassword": { "type": "string", "description": "Encrypted password for authentication" },
		          "expiryDate": { "type": "string", "format": "date-time", "description": "When the subscription expires" },
		          "startDate": { "type": "string", "format": "date-time", "description": "When the subscription started" },
		          "suspendDate": { "type": "string", "format": "date-time", "description": "When the subscription was suspended" },
		          "userActive": { "type": "boolean", "description": "Whether the subscriber account is active" },
		          "billingPolicyIndex": { "type": "integer", "description": "Index of the billing policy applied to this subscriber" },
		          "userPaymentBalance": { "type": "number", "description": "Current payment balance" },
		          "lockout": { "type": "boolean", "description": "Whether the account is locked" },
		          "lockoutTime": { "type": "string", "format": "date-time", "description": "When the account was locked" },
		          "lockoutCount": { "type": "integer", "description": "Number of lockout events" },
		          "gracePeriodExpiration": { "type": "string", "format": "date-time", "description": "When the grace period expires" },
		          "gracePeriodDays": { "type": "integer", "description": "Number of days in the grace period" },
		          "referralCount": { "type": "integer", "description": "Number of referrals by this subscriber" },
		          "referredByUserIndex": { "type": "integer", "description": "User index of the referring subscriber" },
		          "billingCycle": { "type": "integer", "description": "Billing cycle period" },
		          "PIndex": { "type": "integer", "description": "Plan index" },
		          "depositPaid": { "type": "number", "description": "Amount of deposit paid" },
		          "oldPlanIndex": { "type": "integer", "description": "Index of previous plan if changed" },
		          "passwordEncryptionMethod": { "type": "integer", "description": "Method used to encrypt the password" },
		          "enableSelfCare": { "type": "boolean", "description": "Whether self-care portal is enabled" },
		          "forceChangePassword": { "type": "boolean", "description": "Whether password change is forced on next login" },
		          "itemizedBill": { "type": "boolean", "description": "Whether itemized billing is enabled" },
		          "barringStatus": { "type": "integer", "description": "Service barring status" },
		          "suspensionEnd": { "type": "string", "format": "date-time", "description": "When suspension ends" },
		          "usertokens": { "type": "string", "description": "User tokens for authentication" },
		          "hotLineStatus": { "type": "integer", "description": "Hotline service status" },
		          "dunningActionStatus": { "type": "integer", "description": "Status of dunning actions" },
		          "balanceTriggerThresholdsDn": { "type": "string", "description": "Balance trigger thresholds" },
		          "customField1": { "type": "string", "description": "Custom field 1" },
		          "customField2": { "type": "string", "description": "Custom field 2" },
		          "customField3": { "type": "string", "description": "Custom field 3" },
		          "customField4": { "type": "string", "description": "Custom field 4" },
		          "customField5": { "type": "string", "description": "Custom field 5" },
		          "customField6": { "type": "string", "description": "Custom field 6" },
		          "customField7": { "type": "string", "description": "Custom field 7" },
		          "customField8": { "type": "string", "description": "Custom field 8" },
		          "customField9": { "type": "string", "description": "Custom field 9" },
		          "customField10": { "type": "string", "description": "Custom field 10" },
		          "customNumField1": { "type": "number", "description": "Custom numeric field 1" },
		          "customNumField2": { "type": "number", "description": "Custom numeric field 2" },
		          "customNumField3": { "type": "number", "description": "Custom numeric field 3" },
		          "customNumField4": { "type": "number", "description": "Custom numeric field 4" },
		          "customNumField5": { "type": "number", "description": "Custom numeric field 5" },
		          "lastModify": { "type": "string", "format": "date-time", "description": "When the record was last modified" },
		          "firstLogon": { "type": "string", "format": "date-time", "description": "Date of first logon" },
		          "lastLoginTime": { "type": "string", "format": "date-time", "description": "Time of last login" },
		          "ratingTokens": { "type": "string", "description": "Tokens used for rating" },
		          "discountPolicyIndex": { "type": "string", "description": "Index of discount policy applied" },
		          "accountStatus": { "type": "integer", "description": "Current account status" },
		          "accountStatusDate": { "type": "string", "format": "date-time", "description": "Date of last account status change" },
		          "firstActivationDate": { "type": "string", "format": "date-time", "description": "Date of first activation" },
		          "prorateCoefficient": { "type": "number", "description": "Proration coefficient for billing" },
		          "maxDebt": { "type": "integer", "description": "Maximum allowed debt" },
		          "paymentType": { "type": "integer", "description": "Type of payment method" },
		          "lockOutReason": { "type": "string", "description": "Reason for account lockout" },
		          "contractIndex": { "type": "integer", "description": "Index of associated contract" },
		          "purchaseContractDate": { "type": "string", "format": "date-time", "description": "Date contract was purchased" },
		          "pin": { "type": "string", "description": "PIN for authentication" },
		          "deviceToken": { "type": "string", "description": "Token for device authentication" },
		          "pushNotificationToken": { "type": "string", "description": "Token for push notifications" },
		          "mauticId": { "type": "integer", "description": "Mautic marketing automation ID" },
		          "referralBonusNotification": { "type": "integer", "description": "Status of referral bonus notification" },
		          "AutoTopup": { "type": "integer", "description": "Auto top-up setting" },
		          "AutoTopAssociatedServiceOption": { "type": "string", "description": "Service option associated with auto top-up" },
		          "frequencyPeriod": { "type": "integer", "description": "Frequency period for recurring actions" },
		          "frequency": { "type": "integer", "description": "Frequency value for recurring actions" },
		          "nextUpcomingTopupDate": { "type": "string", "format": "date-time", "description": "Date of next scheduled top-up" },
		          "isAffiliate": { "type": "boolean", "description": "Whether subscriber is an affiliate" },
		          "CustomDate1": { "type": "string", "format": "date-time", "description": "Custom date field 1" },
		          "CustomDate2": { "type": "string", "format": "date-time", "description": "Custom date field 2" },
		          "referralDiscountProcessed": { "type": "integer", "description": "Status of referral discount processing" }
		        },
		        "required": ["subscriberIndex"],
		        "additionalProperties": false
		      }
		    }
		  };

//Store example payloads by event type
const examplePayloadsByEventType = {
  "subscriber.created": {
    "eventType": "subscriber.created",
    "eventTime": "2025-04-09T10:15:30Z",
    "newValues": {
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
      }
    },
    "UpdatedValue": {
      "subscriber": {},
      "subscriberDetail": {}
    }
  },
  "subscriber.updated": {
    "eventType": "subscriber.updated",
    "eventTime": "2025-04-09T15:42:17Z",
    "newValues": {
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
      }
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
    "newValues": {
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
      }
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
  }
};

jQuery(document).ready(function() {
    var webhookConfigId = "${webhookConfigId}";
    if (webhookConfigId != 0) {
        makeAjaxSubmit('webhookConfig-general-fm', false, true);
    } else {
        makeAjaxSubmit('webhookConfig-general-fm', true, true);
    }
 // Add event listener to the event type dropdown
    const eventTypeSelect = document.getElementById('eventType');
    if (eventTypeSelect) {
      // Update example content whenever event type changes
      eventTypeSelect.addEventListener('change', updateExampleContent);
    }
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

function switchTab(tabName, event) {
	  if (event) {
	    event.preventDefault();
	    event.stopPropagation();
	  }
	  
	  if (tabName === 'schema') {
	    document.getElementById('schemaContent-container').style.display = 'block';
	    document.getElementById('exampleContent-container').style.display = 'none';
	    document.getElementById('schemaTabBtn').style.borderBottomColor = '#0078d7';
	    document.getElementById('schemaTabBtn').style.color = '#0078d7';
	    document.getElementById('exampleTabBtn').style.borderBottomColor = 'transparent';
	    document.getElementById('exampleTabBtn').style.color = '#666';
	  } else {
	    document.getElementById('schemaContent-container').style.display = 'none';
	    document.getElementById('exampleContent-container').style.display = 'block';
	    document.getElementById('schemaTabBtn').style.borderBottomColor = 'transparent';
	    document.getElementById('schemaTabBtn').style.color = '#666';
	    document.getElementById('exampleTabBtn').style.borderBottomColor = '#0078d7';
	    document.getElementById('exampleTabBtn').style.color = '#0078d7';
	  }
	  
	  // Return false to ensure the event doesn't bubble up
	  return false;
	}
	
//Function to update example content based on selected event type
function updateExampleContent() {
  const eventTypeSelect = document.getElementById('eventType');
  const selectedEventType = eventTypeSelect.value;
  
  if (!selectedEventType || selectedEventType === "") {
    // Show message when no event is selected
    document.getElementById('exampleJsonContent').textContent = "Please select an Event Type to view the example payload.";
  } else if (examplePayloadsByEventType[selectedEventType]) {
    // Update example content if valid event type selected
    document.getElementById('exampleJsonContent').textContent = JSON.stringify(examplePayloadsByEventType[selectedEventType], null, 2);
  } else {
    // Fallback for unknown event types
    document.getElementById('exampleJsonContent').textContent = "No example available for the selected event type.";
  }
}

//Enhanced popup open function
function openSchemaPopup() {
  // Populate schema content
  document.getElementById('schemaContent').textContent = JSON.stringify(schemaContent, null, 2);
  
  // Update example content based on currently selected event type
  updateExampleContent();
  
  // Show popup and reset opacity
  const popup = document.getElementById('schemaPopup');
  popup.style.opacity = '1';
  popup.style.display = 'block';
  
  document.body.style.overflow = 'hidden'; // Prevent background scrolling
  
  // Reset to schema tab by default
  switchTab('schema');
}



//Enhanced popup close function
function closeSchemaPopup() {
const popup = document.getElementById('schemaPopup');
popup.style.opacity = '0';

// Use setTimeout to hide the popup after the fade effect
setTimeout(() => {
 popup.style.display = 'none';
}, 200);

document.body.style.overflow = 'auto'; // Restore background scrolling
}

//Close popup when clicking outside of the content
window.onclick = function(event) {
const popup = document.getElementById('schemaPopup');
if (event.target === popup) {
 closeSchemaPopup();
}
}

//Add keyboard accessibility - close with Escape key
document.addEventListener('keydown', function(event) {
if (event.key === 'Escape') {
 const popup = document.getElementById('schemaPopup');
 if (popup.style.display === 'block') {
   closeSchemaPopup();
 }
}
});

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
				        <label class="field-label"><liferay-ui:message key="event-type" /><font color="red">*</font></label>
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
                        <label><liferay-ui:message key="http-method" /><font color="red">*</font></label>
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
                        <label><liferay-ui:message key="webhook-url" /><font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="webhookUrl">
                        <alepo-core:input type="text" id="webhookUrl" size="35" name="url" class="required" value="${webhookConfig.url}" placeholder="https://example.com/api/webhook" />
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="secret">
                        <label><liferay-ui:message key="Secret" /><font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="secret">
                        <input type="password" id="secret" size="35" name="secret" class="required" value="876545678998765445" />
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row" dependson="executionOrder">
                        <label><liferay-ui:message key="executionOrder" /><font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row" dependson="executionOrder">
                        <alepo-core:input type="text" id="executionOrder" size="35" name="executionOrder" class="required" value="${webhookConfig.executionOrder}" />
                    </alepo-core:div>
                </alepo-core:div>
                
                <alepo-core:div class="col-md-6 pb-2 mt-4">
                    <alepo-core:div class="row" dependson="active">
                        <alepo-core:check id="active" name="active" checked="${webhookConfig.active}" />
                        <label>
                            <liferay-ui:message key="active" />
                        </label>
                    </alepo-core:div>
                </alepo-core:div>
                
				<alepo-core:div class="col-md-6 pb-2">
				    <alepo-core:div class="row" dependson="schema">
				        <label><liferay-ui:message key="Schema" /><font color="red">*</font></label>
				    </alepo-core:div>
				    <alepo-core:div class="row" dependson="schema">
				        <select id="schema" name="schema" class="form-control required">
				            <option value="1.0" selected="selected">1.0</option>
				        </select>
				    </alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2 mt-4">
				    <a href="javascript:void(0);" onclick="openSchemaPopup(); return false;"><i class="fa fa-info-circle"></i> <liferay-ui:message key="Schema 1.0" /></a>
				</alepo-core:div>
				
				<!-- Improved Schema Popup -->
				<!-- Improved Schema Popup -->
				<div id="schemaPopup" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%; background-color:rgba(0,0,0,0.5); z-index:9999; opacity:1; transition:opacity 0.2s;">
				  <div class="popup-content" style="background-color: white; padding: 0; border-radius: 8px; width: 90%; max-width: 1000px; max-height: 90vh; margin: 5vh auto; box-shadow: 0 5px 15px rgba(0,0,0,0.3); display: flex; flex-direction: column; overflow: hidden;">
				    
				    <!-- Header -->
				    <div style="display: flex; justify-content: space-between; align-items: center; padding: 16px 24px; border-bottom: 1px solid #e0e0e0; background-color: #f8f9fa;">
				      <h3 style="margin: 0; font-size: 1.5rem; color: #333;"><liferay-ui:message key="Schema" /></h3>
				      <a href="javascript:void(0);" onclick="closeSchemaPopup(); return false;" style="text-decoration: none; font-size: 1.75rem; color: #666; line-height: 1; transition: color 0.2s;" onmouseover="this.style.color='#000'" onmouseout="this.style.color='#666'">&times;</a>
				    </div>
				    
				    <!-- Tabs -->
				    <div style="display: flex; border-bottom: 1px solid #e0e0e0;">
				      <button id="schemaTabBtn" onclick="return switchTab('schema', event)" style="flex: 1; padding: 12px 16px; background: none; border: none; border-bottom: 3px solid #0078d7; font-weight: 600; color: #0078d7; cursor: pointer;" type="button">Schema Definition</button>
				      <button id="exampleTabBtn" onclick="return switchTab('example', event)" style="flex: 1; padding: 12px 16px; background: none; border: none; border-bottom: 3px solid transparent; color: #666; cursor: pointer;" type="button">Example Payload</button>
				    </div>
				    
				    <!-- Content Area -->
				    <div style="flex: 1; overflow: hidden; display: flex; flex-direction: column;">
				      <!-- Schema Content -->
				      <div id="schemaContent-container" style="flex: 1; padding: 20px; overflow: auto;">
				        <pre id="schemaContent" style="background-color: #f5f5f5; padding: 16px; border-radius: 6px; margin: 0; overflow: auto; font-family: monospace; font-size: 14px; line-height: 1.5; max-height: 100%;">
				        </pre>
				      </div>
				      
				      <!-- Example Content -->
				      <div id="exampleContent-container" style="flex: 1; padding: 20px; overflow: auto; display: none;">
				        <pre id="exampleJsonContent" style="background-color: #f5f5f5; padding: 16px; border-radius: 6px; margin: 0; overflow: auto; font-family: monospace; font-size: 14px; line-height: 1.5; max-height: 100%;">
				        </pre>
				      </div>
				    </div>
				    
				    <!-- Footer -->
				    <div style="padding: 16px 24px; border-top: 1px solid #e0e0e0; text-align: right; background-color: #f8f9fa;">
				      <button type="button" onclick="closeSchemaPopup(); return false;" class="btn btn-secondary" style="padding: 8px 16px; border-radius: 4px; font-weight: 500;">
				        <liferay-ui:message key="Close" />
				      </button>
				    </div>
				  </div>
				</div>    
                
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
                                                <input type="text" class="form-control header-value" name="headerValues" value="{secret}" />
                                            </td>
                                            <td align="center">
                                                <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_HEADER"/></button>
                                            </td>
                                        </tr>
                                        <tr class="header-row">
                                            <td align="center">
                                                <input type="text" class="form-control header-name" name="headerNames" value="Authorization" />
                                            </td>
                                            <td align="center">
                                                <input type="text" class="form-control header-value" name="headerValues" value="Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICI4MVFwbDBFdFV3WGxUNlVkN1ozaWtlUFJ3dkRVUUVDMmJmUHJ3M1VET3BVIn0.eyJleHAiOjE3Mzk3OTk3OTAsImlhdCI6MTczOTc5OTQ5MCwianRpIjoiMjQ5OTc5MmUtZDBmNC00ZTJmLWI5MTktOGIxOTFlODFkNDRiIiwiaXNzIjoiaHR0cDovLzE3Mi4xNy4xMC4xNTc6ODA5MC9hdXRoL3JlYWxtcy9hbGVwbyIsImF1ZCI6ImFjY291bnQiLCJzdWIiOiJkMWE4NGM4Ny03MTcwLTQ5ZjktYWY1YS0yMWFhYTQ1ZDIzYzQiLCJ0eXAiOiJCZWFyZXIiLCJhenAiOiJDUk0iLCJzZXNzaW9uX3N0YXRlIjoiYjY2YzRjNjctZDliZS00ODVmLThlNWMtZjQ3ZmJkOTdkYThkIiwiYWNyIjoiMSIsInJlYWxtX2FjY2VzcyI6eyJyb2xlcyI6WyJBZG1pbmlzdHJhdG9yIiwib2ZmbGluZV9hY2Nlc3MiLCJBUEkiLCJkZWZhdWx0LXJvbGVzLWFsZXBvIiwidW1hX2F1dGhvcml6YXRpb24iXX0sInJlc291cmNlX2FjY2VzcyI6eyJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJ2aWV3LXByb2ZpbGUiXX19LCJzY29wZSI6InByb2ZpbGUgZW1haWwiLCJzaWQiOiJiNjZjNGM2Ny1kOWJlLTQ4NWYtOGU1Yy1mNDdmYmQ5N2RhOGQiLCJjb21wYW55SWQiOiIzMTIzNCIsImVtYWlsX3ZlcmlmaWVkIjpmYWxzZSwiZG9tYWluTmFtZSI6InNhc2t0ZWwiLCJuYW1lIjoiQWxlcG8gQWRtaW4iLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJtYXN0ZXIiLCJnaXZlbl9uYW1lIjoiQWxlcG8iLCJmYW1pbHlfbmFtZSI6IkFkbWluIiwiZW1haWwiOiJhZG1pbkBhbGVwby5jb20ifQ.Th3oibkXrKhHui4n50cAUQYhQdUsaaa7yguzdiroUgBytgrVdkLeYJBa38KVaDRKxlY56E-CPcQhZHsAH5ivqHCeuNx9dy-M5rXK_fVRYXWRIoyFjKDnEd1As61UZCiDOdIZ_gByzlJjGJRbuM8CzPU9Egf2cdEqeKiYn6eCZaztXFt4O4dnisOfoEsVDuOTOfryzF_3l3ooK0pYdTA1wcDi02tqZ8uU9fiilRG0WUV-sybDnWpX7_9aQWIdQrUHIGNkhUhlKypuhJiDNm-ao4xGBVMxzHo6gjfRoacciDCJMTDnToMmPqkgurD_iCYp_2rg-pBOCwXNXinFYfJnfQ" />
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
                
                <!-- Parameters Section -->
                <alepo-core:div class="col-md-12 pb-2" style="display: none;">
                    <alepo-core:div class="row">
                        <fieldset style="width:100%">
                            <legend>
                                <label><liferay-ui:message key="parameters" /></label>
                            </legend>
                            <alepo-core:div>
                                <button type="button" onclick="addParameterRow();" class="add-button float-right"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ADD" /></button>
                            </alepo-core:div>
                            <div class="alert alert-info">
                                <strong><liferay-ui:message key="available-template-variables" />:</strong>
                                <p class="text-muted mb-0">
                                    {{subscriber.subscriberId}}, {{subscriber.name}}, {{subscriber.email}}
                                </p>
                            </div>
                            <table id="parametersTable" class="taglib-search-iterator" width="100%">
                                <thead>
                                    <tr class="portlet-section-header results-header">
                                        <th width="35%" class="pl-4">
                                            <label>
                                                <liferay-ui:message key="parameter-name" />
                                                <font color="red">*</font>
                                            </label>
                                        </th>
                                        <th width="35%" class="pl-4">
                                            <label>
                                                <liferay-ui:message key="parameter-value" />
                                            </label>
                                        </th>
                                        <th width="30%">&nbsp;</th>
                                    </tr>
                                </thead>
                                <tbody id="<portlet:namespace />parametersContainer">
                                    <!-- Template row - hidden, used for adding new rows -->
                                    <tr class="parameter-row-template" style="display: none;">
                                        <td align="center">
                                            <input type="text" class="form-control parameter-name" name="parameterNames" placeholder="Parameter Name" />
                                        </td>
                                        <td align="center">
                                            <input type="text" class="form-control parameter-value" name="parameterValues" placeholder="Parameter Value" />
                                        </td>
                                        <td align="center">
                                            <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_PARAMETER"/></button>
                                        </td>
                                    </tr>
                                    
                                    <%
                                    List<WebhookParameter> bodyParams = parameters.stream().filter(p -> "body".equals(p.getType())).collect(Collectors.toList());
                                    if (bodyParams.isEmpty()) {
                                    %>
                                        <tr class="parameter-row">
                                            <td align="center">
                                                <input type="text" class="form-control parameter-name" name="parameterNames" value="subscriberId" />
                                            </td>
                                            <td align="center">
                                                <input type="text" class="form-control parameter-value" name="parameterValues" value="{{subscriber.subscriberId}}" />
                                            </td>
                                            <td align="center">
                                                <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_PARAMETER" /></button>
                                            </td>
                                        </tr>
                                    <%
                                    } else {
                                        for (WebhookParameter param : bodyParams) {
                                    %>
                                        <tr class="parameter-row">
                                            <td align="center">
                                                <input type="text" class="form-control parameter-name" name="parameterNames" value="<%= param.getName() %>" />
                                            </td>
                                            <td align="center">
                                                <input type="text" class="form-control parameter-value" name="parameterValues" value="<%= param.getValue() %>" />
                                            </td>
                                            <td align="center">
                                                <button type="button" onclick="removeRow(this);" class="cancel-button"><i class="fa-regular fa-trash-can btn-outline-icon"></i><liferay-ui:message key="DELETE_PARAMETER" /></button>
                                                <input type="hidden" name="parameterIds" value="<%= param.getWebhookParameterId() %>" />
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
