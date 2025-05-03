set FOREIGN_KEY_CHECKS = 0;

-- First drop the existing unique constraint on PROVISIONINGTARGETNAME 
ALTER TABLE provisioningtargets DROP INDEX PROVISIONINGTARGETNAME_UNIQUE; 
 
 --Then add the new unique constraint for the combination 
ALTER TABLE provisioningtargets ADD UNIQUE INDEX PROVISIONINGTARGETNAME_UNIQUE (PROVISIONINGTARGETNAME, companyId);

 --add the companyId at its relative place to maintain the history while delete subscriber  
ALTER TABLE BANKINSTANCESHISTORY MODIFY COLUMN companyId int(11) NOT NULL AFTER RECURRINGBALANCE;

-- Drop the existing unique index
ALTER TABLE sqlquery DROP INDEX UQ_QUERYID_DBTYPE;

-- Create the new unique index with companyId
ALTER TABLE sqlquery ADD UNIQUE INDEX UQ_QUERYID_DBTYPE (QUERYID, DATABASETYPE, companyId);

ALTER TABLE customerviewhistorytabs MODIFY COLUMN TABINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the tab';

ALTER TABLE customerviewtabs MODIFY COLUMN TABINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the tab';

ALTER TABLE customfieldsentity DROP PRIMARY KEY,ADD PRIMARY KEY (ENTITYNAME, FIELDNAME, companyId);

ALTER TABLE provisioningtargets MODIFY COLUMN PROVISIONINGTARGETINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of target provisioning system';

ALTER TABLE smppconfigurations MODIFY RECID bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Unique ID';

ALTER TABLE subsystems MODIFY SUBSYSTEMINDEX int(11) NOT NULL AUTO_INCREMENT;

INSERT INTO event (EVENTNAME, EVENTTYPE, SENTFROM, SUBJECT, CUSTOM1, CONTENTS, isUpdatableByCustomer, displayname, eventCategory) VALUES ('TENANT_ONBOARD_EMAIL', '1', 'admin@alepo.com', 'New Tenant Onboarded - [TenantName]', '[Email]', 'Dear [UserName], \n\nWelcome on-board ! \n\nYour tenant [TenantName] has been successfully set up. \n\nLogin Details: \nURL: [LoginLink] \nUsername: [LoginUser] \nPassword: [Password] \n\nPlease log in and update your password at your earliest convenience. For any assistance, contact support. \n\nBest Regards, \n[longgedUserName]\n[longgedUserEmail]\n[CompanyName]', '0', 'TENANT_ONBOARD_EMAIL', '0');

INSERT INTO operationsevent(COMMANDNAME,DISPLAYEVENTNAME,FIELDSUPDATED,ENTITYCLASS,ALLOWINSERT,ROLLBACKSUPPORTED,OPERATIONHISTORYSUPPORTED,RELATIVE) VALUES ('tenantOnboardNotification', 'tenantOnboardNotification', '', 'com.alepo.se.notification.model.EventType', '0', '0', '1', '0');

INSERT INTO systemconfigurations (CONFIGKEY,CONFIGVALUE,VALUETYPE,SUBSYSTEMINDEX,CONFIGGROUP,DESCRIPTION,DISABLED,WhoCanUpdate) VALUES ('tenantNotificationParam', 'Email,UserName,TenantName,LoginLink,LoginUser,Password,CompanyName', 'text', '1', 'PipelineConfig', 'Notification params used to send the notification to the user on new tenant onboarding', '0', '0');

CREATE TABLE ProvisioningScripts(scriptIndex INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT 'Unique identifier and ordering index for the provisioning script',scriptName VARCHAR(255) COMMENT 'Descriptive name of the provisioning script for identification and reference',scriptContent TEXT COMMENT 'The Groovy script code/content to be executed during provisioning',createDate DATETIME COMMENT 'Date and time when the provisioning script was initially created',modifiedDate DATETIME COMMENT 'Date and time when the provisioning script was last modified',provisioningTargetIndex INT NOT NULL DEFAULT 0 COMMENT 'The ID reference to the provisioning target that this script is associated with. Each script belongs to a specific provisioning target, allowing for target-specific scripting functionality.',companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy, identifies which Liferay instance the script belongs to');
CREATE INDEX IX_PROVISIONINGSCRIPT_COMPANYID ON ProvisioningScripts(companyId);
CREATE INDEX IX_PROVISIONINGSCRIPT_NAME ON ProvisioningScripts(scriptName);
CREATE UNIQUE INDEX UQ_PROVISIONINGSCRIPT_NAME_COMPANY ON ProvisioningScripts(scriptName, companyId);

INSERT INTO sqlquery (QUERYID, SQLQUERY, DATABASETYPE, DESCRIPTION, EXPORTENABLED) VALUES ("PROVISIONINGSCRIPT.LIST", "Select SELECT_CLAUSE From ProvisioningScripts where companyId = ${CompanyId} AND WHERE_CLAUSE", "ALL", "This query is used to fetch tenant Specific Provisioning Script", "0");

DELETE FROM customerviewtabs WHERE tabname IN ('USAGE','VIEW_EDR','CUSTOMER_INSIGHT','SCHEDULED_FREEZE','DUNNING_ACTIVITIES','VIEW_USER_HIERARCHY');
UPDATE customfieldsentity SET enabled = 0 WHERE entityName = 'Subscriber' AND fieldname not IN ('CUSTOMFIELD1','CUSTOMFIELD2');
UPDATE customfieldsentity SET enabled = 0 WHERE entityName = 'SubscriberDetail' AND fieldname not IN ('CUSTOMINFO1','CUSTOMINFO2');

CREATE TABLE webhook_config (
	webhookConfigId BIGINT(20) NOT NULL,
	companyId BIGINT(20) NULL DEFAULT NULL,
	createDate DATETIME NULL DEFAULT NULL COMMENT 'Users Start Date.',
	modifiedDate DATETIME NULL DEFAULT NULL COMMENT 'Users Start Date.',
	name VARCHAR(255) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	description VARCHAR(255) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	eventType VARCHAR(255) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	url VARCHAR(255) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	httpMethod VARCHAR(50) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',
	active TINYINT(1) NULL DEFAULT NULL,
	executionOrder BIGINT(20) NULL DEFAULT NULL,
	async SMALLINT(6) NULL DEFAULT NULL,
	secret varchar(1045) DEFAULT NULL,
	httpBody varchar(4096) DEFAULT NULL,
	PRIMARY KEY (webhookConfigId) USING BTREE,
	UNIQUE INDEX uk_webhook_config (companyId,eventType, httpMethod, executionOrder) USING BTREE
);

CREATE TABLE webhook_parameter (
    webhookParameterId BIGINT PRIMARY KEY,
    -- Audit fields
    companyId BIGINT,
    createDate TIMESTAMP,
    modifiedDate TIMESTAMP,
    -- Foreign key
    webhookConfigId BIGINT,
    -- Other fields
    name VARCHAR(255),
    value VARCHAR(255),
    type VARCHAR(50), -- header, query, body
    -- Unique constraint
    CONSTRAINT uk_webhook_parameter UNIQUE (companyId, webhookConfigId, name)
);

-- Index for finder methods (optional but recommended)
CREATE INDEX idx_webhook_parameter_config_id ON webhook_parameter(webhookConfigId);
CREATE INDEX idx_webhook_parameter_w_t ON webhook_parameter(webhookConfigId, type);

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'WEBHOOKS.LIST', 'SELECT 1 FROM webhook_config P WHERE P.companyId = ${CompanyId} AND 1=1', 'ALL', NULL, 0);

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'FIELDSTABLE.LIST', 'SELECT SELECT_CLAUSE From portletFieldsTable p Where p.companyId = ${CompanyId} AND WHERE_CLAUSE', 'ALL', 'TestDescription', 0);

INSERT INTO sqlquery (QUERYID, SQLQUERY, DATABASETYPE, DESCRIPTION, EXPORTENABLED) VALUES ('COMPANY.LIST', 'SELECT SELECT_CLAUSE FROM COMPANY WHERE WHERE_CLAUSE', 'ALL', 'This query is used to fetch all the companies', '0');

INSERT INTO sqlquery (QUERYID, SQLQUERY, DESCRIPTION, EXPORTENABLED) VALUES ("TENANT_FORMAT_SETTINGS", "SELECT CONFIGVALUE FROM systemconfigurations WHERE ((CONFIGGROUP = 'Constants' AND CONFIGKEY = 'currencyFormat') OR (CONFIGGROUP = 'Misc' AND (CONFIGKEY = 'admin.date.format' OR CONFIGKEY = 'admin.time.format'))) AND WHERE_CLAUSE", "This query is used to fetch tenant Specific currency and date formate", "0");

ALTER TABLE portletfieldstable ADD COLUMN HIDDEN smallint(6) DEFAULT 0 COMMENT 'Indicates whether the field is hidden' AFTER CONTROLLKEY,ADD COLUMN DEPLOYEDON varchar(75) DEFAULT NULL COMMENT 'Deployment information for the field' AFTER HIDDEN;

update systemconfigurations set CONFIGVALUE='$' where CONFIGGROUP='PreferredCurrency' and CONFIGKEY='Dollar';

CREATE TABLE webhookexecutionlog (
  executionLogId int(11) NOT NULL AUTO_INCREMENT,
  companyId bigint(20) DEFAULT NULL,
  createDate datetime DEFAULT NULL,
  webhookConfigId bigint(20) DEFAULT NULL,
  eventType varchar(255) DEFAULT NULL,
  modelName varchar(255) DEFAULT NULL,
  modelId varchar(255) DEFAULT NULL,
  requestUrl varchar(2000) DEFAULT NULL,
  requestMethod varchar(10) DEFAULT NULL,
  requestBody mediumtext DEFAULT NULL,
  responseCode int(11) DEFAULT NULL,
  responseBody mediumtext DEFAULT NULL,
  status tinyint(1) DEFAULT NULL,
  errorMessage text DEFAULT NULL,
  PRIMARY KEY (executionLogId)
);

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('admin.javascript.dateformat', 'dd-mm-yy', 'text', 1, 'Misc', NULL, NULL, '0', '0');

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'WEBHOOKLOGS.LIST', 'select 1 FROM webhookexecutionlog P WHERE P.companyId = ${CompanyId} AND 1=1', 'ALL', NULL, 0);

UPDATE systemconfigurations SET CONFIGVALUE = '' WHERE CONFIGKEY = 'admin.time.format' and CONFIGGROUP = 'Misc' ;

UPDATE systemconfigurations SET CONFIGVALUE = 'false' WHERE (CONFIGKEY = 'IsServiceOrderShowable') and (CONFIGGROUP = 'ExternalSystems') ;
-- Subscriber Created Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('subscriber.created', '{\"eventType\":\"subscriber.created\",\"eventTime\":\"2025-04-09T10:15:30Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12346,\"subscriberId\":\"janesmith@example.com\",\"location\":\"San Francisco\",\"encryptedPassword\":\"hashedpassword456\",\"expiryDate\":\"2026-04-09T00:00:00Z\",\"startDate\":\"2025-04-09T00:00:00Z\",\"userActive\":true,\"billingPolicyIndex\":2,\"userPaymentBalance\":0,\"lockout\":false,\"gracePeriodDays\":14,\"referralCount\":0,\"billingCycle\":1,\"PIndex\":2,\"depositPaid\":50,\"enableSelfCare\":true,\"forceChangePassword\":true,\"itemizedBill\":false,\"barringStatus\":0,\"hotLineStatus\":0,\"dunningActionStatus\":0,\"customField1\":\"New Customer\",\"lastModify\":\"2025-04-09T10:15:30Z\",\"firstLogon\":null,\"lastLoginTime\":null,\"accountStatus\":1,\"firstActivationDate\":\"2025-04-09T10:15:30Z\",\"prorateCoefficient\":1,\"maxDebt\":200,\"paymentType\":1,\"AutoTopup\":0,\"isAffiliate\":false},\"subscriberDetail\":{\"companyId\":1001,\"userIndex\":12346,\"firstName\":\"Jane\",\"lastName\":\"Smith\",\"company\":\"Tech Solutions LLC\",\"address1\":\"456 Market Street\",\"address2\":\"Suite 300\",\"city\":\"San Francisco\",\"state\":\"CA\",\"country\":840,\"zip\":\"94105\",\"shippingaddress1\":\"456 Market Street\",\"shippingaddress2\":\"Suite 300\",\"shippingcity\":\"San Francisco\",\"shippingstate\":\"CA\",\"shippingcountry\":\"US\",\"shippingzip\":\"94105\",\"phoneHome\":\"415-555-1234\",\"phoneWork\":\"415-555-5678\",\"email\":\"janesmith@example.com\",\"createDate\":\"2025-04-09T10:15:30Z\",\"lastModify\":\"2025-04-09T10:15:30Z\",\"newUser\":1,\"taxType\":1,\"creditCardType\":1,\"encryptedCreditCardNumber\":\"encryptedvalue456\",\"ccEncryptionMethod\":2,\"creditExpiration\":202712,\"creditHolderName\":\"Jane Smith\",\"language\":\"en-US\",\"preferredCurrency\":\"USD\",\"userCategory\":\"business\",\"userIdentificationNo\":\"ID789012\",\"mobile\":\"415-555-9876\",\"dateOfBirth\":\"1990-08-21T00:00:00Z\",\"gender\":2,\"paymentResponsible\":true,\"invoicePreference\":1,\"tags\":\"business,new\"},\"UpdatedValue\":{\"subscriber\":{},\"subscriberDetail\":{}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for subscriber creation ', 'Authorized System User,SI');

-- Subscriber Updated Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('subscriber.updated', '{\"eventType\":\"subscriber.updated\",\"eventTime\":\"2025-04-09T15:42:17Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12345,\"subscriberId\":\"johndoe@example.com\",\"location\":\"New York\",\"encryptedPassword\":\"hashedpassword123\",\"expiryDate\":\"2026-04-09T00:00:00Z\",\"startDate\":\"2025-01-15T00:00:00Z\",\"userActive\":true,\"billingPolicyIndex\":3,\"userPaymentBalance\":250.75,\"lockout\":false,\"gracePeriodDays\":14,\"referralCount\":3,\"billingCycle\":1,\"PIndex\":4,\"depositPaid\":100,\"enableSelfCare\":true,\"forceChangePassword\":false,\"itemizedBill\":true,\"barringStatus\":0,\"hotLineStatus\":0,\"dunningActionStatus\":0,\"customField1\":\"VIP Customer\",\"customNumField1\":1500,\"lastModify\":\"2025-04-09T15:42:17Z\",\"firstLogon\":\"2025-01-15T12:30:45Z\",\"lastLoginTime\":\"2025-04-08T18:22:33Z\",\"accountStatus\":1,\"prorateCoefficient\":1,\"maxDebt\":500,\"paymentType\":2,\"AutoTopup\":1,\"frequencyPeriod\":30,\"frequency\":1,\"nextUpcomingTopupDate\":\"2025-05-09T00:00:00Z\",\"isAffiliate\":false},\"subscriberDetail\":{\"companyId\":1001,\"userIndex\":12345,\"firstName\":\"John\",\"middleName\":\"Robert\",\"lastName\":\"Doe\",\"company\":\"Acme Inc.\",\"address1\":\"123 Main Street\",\"address2\":\"Apt 4B\",\"city\":\"New York\",\"state\":\"NY\",\"country\":840,\"zip\":\"10001\",\"shippingaddress1\":\"123 Main Street\",\"shippingaddress2\":\"Apt 4B\",\"shippingcity\":\"New York\",\"shippingstate\":\"NY\",\"shippingcountry\":\"US\",\"shippingzip\":\"10001\",\"phoneHome\":\"212-555-1234\",\"phoneWork\":\"212-555-5678\",\"email\":\"johndoe@example.com\",\"createDate\":\"2025-01-15T00:00:00Z\",\"lastModify\":\"2025-04-09T15:42:17Z\",\"newUser\":0,\"taxType\":1,\"creditCardType\":2,\"encryptedCreditCardNumber\":\"encryptedvalue123\",\"ccEncryptionMethod\":2,\"creditExpiration\":202612,\"creditHolderName\":\"John R Doe\",\"language\":\"en-US\",\"preferredCurrency\":\"USD\",\"userCategory\":\"residential\",\"userIdentificationNo\":\"ID123456\",\"mobile\":\"212-555-9876\",\"dateOfBirth\":\"1985-06-15T00:00:00Z\",\"gender\":1,\"paymentResponsible\":true,\"lastRenewalDate\":\"2025-03-15T00:00:00Z\",\"invoicePreference\":2,\"tags\":\"premium,loyal,early-adopter\"},\"UpdatedValue\":{\"subscriber\":{\"userPaymentBalance\":{\"oldValue\":200.25,\"newValue\":250.75},\"lastModify\":{\"oldValue\":\"2025-03-15T09:22:45Z\",\"newValue\":\"2025-04-09T15:42:17Z\"},\"lastLoginTime\":{\"oldValue\":\"2025-04-01T14:15:32Z\",\"newValue\":\"2025-04-08T18:22:33Z\"}},\"subscriberDetail\":{\"phoneWork\":{\"oldValue\":\"212-555-4321\",\"newValue\":\"212-555-5678\"},\"lastModify\":{\"oldValue\":\"2025-03-15T09:22:45Z\",\"newValue\":\"2025-04-09T15:42:17Z\"}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for subscriber update ', 'Authorized System User,SI');

-- Subscriber Deleted Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('subscriber.deleted', '{\"eventType\":\"subscriber.deleted\",\"eventTime\":\"2025-04-09T18:22:45Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12344,\"subscriberId\":\"michaelwilson@example.com\",\"userActive\":false,\"accountStatus\":0,\"lastModify\":\"2025-04-09T18:22:45Z\"},\"subscriberDetail\":{\"companyId\":1001,\"userIndex\":12344,\"firstName\":\"Michael\",\"lastName\":\"Wilson\",\"email\":\"michaelwilson@example.com\",\"lastModify\":\"2025-04-09T18:22:45Z\"},\"UpdatedValue\":{\"subscriber\":{\"userActive\":{\"oldValue\":true,\"newValue\":false},\"accountStatus\":{\"oldValue\":1,\"newValue\":0},\"lastModify\":{\"oldValue\":\"2025-03-12T14:30:22Z\",\"newValue\":\"2025-04-09T18:22:45Z\"}},\"subscriberDetail\":{\"lastModify\":{\"oldValue\":\"2025-03-12T14:30:22Z\",\"newValue\":\"2025-04-09T18:22:45Z\"}}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for subscriber deletion ', 'Authorized System User,SI');

-- Service Transaction Purchased Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('servicetransaction.purchased', '{\"eventType\":\"servicetransaction.purchased\",\"eventTime\":\"2025-04-10T09:22:15Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12345,\"subscriberId\":\"johndoe@example.com\",\"userActive\":true,\"accountStatus\":1},\"service\":{\"transactionId\":\"TX-98765432\",\"serviceId\":\"PREMIUM-PLAN\",\"serviceIndex\":345,\"planCode\":\"PREM-MONTHLY\",\"startDate\":\"2025-04-10T00:00:00Z\",\"endDate\":\"2025-05-10T00:00:00Z\",\"status\":\"ACTIVE\",\"quantity\":1,\"basePrice\":49.99,\"discountAmount\":5,\"taxAmount\":4.5,\"totalAmount\":49.49,\"billingCycle\":1,\"autoRenew\":true,\"transactionDate\":\"2025-04-10T09:22:15Z\",\"transactionType\":\"NEW\",\"paymentMethod\":\"CREDIT_CARD\",\"prorationApplied\":false,\"subscriptionFeatures\":[\"HD_STREAMING\",\"MULTI_DEVICE\",\"OFFLINE_DOWNLOAD\"],\"promotionCode\":\"NEWUSER5\",\"isTrialPeriod\":false,\"deviceId\":\"DEVICE-ID-123456\",\"ipAddress\":\"192.168.1.100\",\"notes\":\"Initial subscription purchase\"}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for service purchase ', 'Authorized System User,SI');

-- Service Transaction Updated Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('servicetransaction.updated', '{\"eventType\":\"servicetransaction.updated\",\"eventTime\":\"2025-04-15T14:35:27Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12345,\"subscriberId\":\"johndoe@example.com\",\"userActive\":true,\"accountStatus\":1},\"service\":{\"transactionId\":\"TX-98765432\",\"serviceId\":\"PREMIUM-PLAN\",\"serviceIndex\":345,\"planCode\":\"PREM-ANNUAL\",\"startDate\":\"2025-04-10T00:00:00Z\",\"endDate\":\"2026-04-10T00:00:00Z\",\"status\":\"ACTIVE\",\"quantity\":1,\"basePrice\":499.99,\"discountAmount\":100,\"taxAmount\":39.99,\"totalAmount\":439.98,\"billingCycle\":12,\"autoRenew\":true,\"transactionDate\":\"2025-04-15T14:35:27Z\",\"transactionType\":\"UPGRADE\",\"paymentMethod\":\"CREDIT_CARD\",\"prorationApplied\":true,\"prorationAmount\":45.5,\"subscriptionFeatures\":[\"HD_STREAMING\",\"MULTI_DEVICE\",\"OFFLINE_DOWNLOAD\",\"PREMIUM_SUPPORT\"],\"promotionCode\":\"ANNUAL20\",\"deviceId\":\"DEVICE-ID-123456\",\"ipAddress\":\"192.168.1.100\",\"notes\":\"Upgraded from monthly to annual plan\"},\"UpdatedValue\":{\"service\":{\"planCode\":{\"oldValue\":\"PREM-MONTHLY\",\"newValue\":\"PREM-ANNUAL\"},\"endDate\":{\"oldValue\":\"2025-05-10T00:00:00Z\",\"newValue\":\"2026-04-10T00:00:00Z\"},\"basePrice\":{\"oldValue\":49.99,\"newValue\":499.99},\"discountAmount\":{\"oldValue\":5,\"newValue\":100},\"taxAmount\":{\"oldValue\":4.5,\"newValue\":39.99},\"totalAmount\":{\"oldValue\":49.49,\"newValue\":439.98},\"billingCycle\":{\"oldValue\":1,\"newValue\":12},\"subscriptionFeatures\":{\"oldValue\":[\"HD_STREAMING\",\"MULTI_DEVICE\",\"OFFLINE_DOWNLOAD\"],\"newValue\":[\"HD_STREAMING\",\"MULTI_DEVICE\",\"OFFLINE_DOWNLOAD\",\"PREMIUM_SUPPORT\"]},\"promotionCode\":{\"oldValue\":\"NEWUSER5\",\"newValue\":\"ANNUAL20\"}}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for service update ', 'Authorized System User,SI');

-- Service Transaction Cancelled Event  
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('servicetransaction.cancelled', '{\"eventType\":\"servicetransaction.cancelled\",\"eventTime\":\"2025-04-20T16:45:30Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12346,\"subscriberId\":\"janesmith@example.com\",\"userActive\":true,\"accountStatus\":1},\"service\":{\"transactionId\":\"TX-87654321\",\"serviceId\":\"BASIC-PLAN\",\"serviceIndex\":267,\"planCode\":\"BASIC-MONTHLY\",\"startDate\":\"2025-04-09T00:00:00Z\",\"endDate\":\"2025-05-09T00:00:00Z\",\"cancellationDate\":\"2025-04-20T16:45:30Z\",\"effectiveCancellationDate\":\"2025-05-09T00:00:00Z\",\"status\":\"CANCELLED\",\"previousStatus\":\"ACTIVE\",\"quantity\":1,\"basePrice\":19.99,\"cancellationReason\":\"SWITCHED_TO_COMPETITOR\",\"cancellationCategory\":\"VOLUNTARY\",\"refundAmount\":6.5,\"refundId\":\"REF-123456\",\"prorationApplied\":true,\"prorationAmount\":6.5,\"autoRenew\":false,\"retentionOfferMade\":true,\"retentionOfferAccepted\":false,\"notes\":\"Customer cancelled due to switching to competitor service\",\"ipAddress\":\"192.168.2.200\",\"deviceId\":\"DEVICE-ID-654321\"},\"UpdatedValue\":{\"service\":{\"status\":{\"oldValue\":\"ACTIVE\",\"newValue\":\"CANCELLED\"},\"autoRenew\":{\"oldValue\":true,\"newValue\":false}}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for service cancellation ', 'Authorized System User,SI');

-- Service Transaction Expired Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('servicetransaction.expired', '{\"eventType\":\"servicetransaction.expired\",\"eventTime\":\"2025-04-25T00:00:15Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12347,\"subscriberId\":\"roberthughes@example.com\",\"userActive\":true,\"accountStatus\":1},\"service\":{\"transactionId\":\"TX-76543210\",\"serviceId\":\"PREMIUM-TRIAL\",\"serviceIndex\":189,\"planCode\":\"PREM-TRIAL-14DAY\",\"startDate\":\"2025-04-11T00:00:00Z\",\"endDate\":\"2025-04-25T00:00:00Z\",\"expirationDate\":\"2025-04-25T00:00:15Z\",\"status\":\"EXPIRED\",\"previousStatus\":\"ACTIVE\",\"quantity\":1,\"basePrice\":0,\"isTrialPeriod\":true,\"autoRenew\":false,\"conversionOfferMade\":true,\"conversionOfferCode\":\"TRIALTOREGULAR\",\"renewalReminders\":2,\"lastReminderDate\":\"2025-04-24T10:00:00Z\",\"notes\":\"Trial period expired without conversion\",\"accessEndGracePeriod\":\"2025-04-27T00:00:00Z\",\"deviceId\":\"DEVICE-ID-789012\",\"ipAddress\":\"192.168.3.150\"},\"UpdatedValue\":{\"service\":{\"status\":{\"oldValue\":\"ACTIVE\",\"newValue\":\"EXPIRED\"}}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for service expiration ', 'Authorized System User,SI');

-- Payment Success Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('payment.success', '{\"eventType\":\"payment.success\",\"eventTime\":\"2025-04-18T10:05:22Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12345,\"subscriberId\":\"johndoe@example.com\",\"userActive\":true,\"accountStatus\":1},\"payment\":{\"paymentId\":\"PAY-123456789\",\"invoiceId\":\"INV-987654\",\"transactionId\":\"TXN-AB12345\",\"paymentDate\":\"2025-04-18T10:05:22Z\",\"amount\":439.98,\"currency\":\"USD\",\"paymentMethod\":\"CREDIT_CARD\",\"paymentMethodDetails\":{\"cardType\":\"VISA\",\"lastFourDigits\":\"4321\",\"expiryDate\":\"12/27\",\"cardHolderName\":\"John R Doe\"},\"processorResponse\":{\"processorId\":\"PROCESSOR-123\",\"authorizationCode\":\"AUTH123456\",\"responseCode\":\"00\",\"responseMessage\":\"APPROVED\",\"transactionId\":\"PROCTR-987654\",\"avsResult\":\"Y\",\"cvvResult\":\"M\"},\"status\":\"COMPLETED\",\"paymentFor\":\"SUBSCRIPTION_UPGRADE\",\"serviceId\":\"PREMIUM-PLAN\",\"serviceTransactionId\":\"TX-98765432\",\"ipAddress\":\"192.168.1.100\",\"deviceId\":\"DEVICE-ID-123456\",\"notes\":\"Payment for annual subscription upgrade\"},\"balanceAfter\":250.75}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for successful payment ', 'Authorized System User,SI');

-- Payment Failed Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('payment.failed', '{\"eventType\":\"payment.failed\",\"eventTime\":\"2025-04-22T08:15:45Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12348,\"subscriberId\":\"sarahjones@example.com\",\"userActive\":true,\"accountStatus\":1},\"payment\":{\"paymentId\":\"PAY-987654321\",\"invoiceId\":\"INV-123456\",\"transactionId\":\"TXN-CD67890\",\"paymentAttemptDate\":\"2025-04-22T08:15:45Z\",\"amount\":29.99,\"currency\":\"USD\",\"paymentMethod\":\"CREDIT_CARD\",\"paymentMethodDetails\":{\"cardType\":\"MASTERCARD\",\"lastFourDigits\":\"9876\",\"expiryDate\":\"05/26\",\"cardHolderName\":\"Sarah Jones\"},\"processorResponse\":{\"processorId\":\"PROCESSOR-456\",\"responseCode\":\"05\",\"responseMessage\":\"DECLINED\",\"failureReason\":\"INSUFFICIENT_FUNDS\",\"transactionId\":\"PROCTR-123456\",\"avsResult\":\"N\",\"cvvResult\":\"N\"},\"status\":\"FAILED\",\"paymentFor\":\"SUBSCRIPTION_RENEWAL\",\"serviceId\":\"STANDARD-PLAN\",\"serviceTransactionId\":\"TX-12345678\",\"retryAttempt\":1,\"maxRetryAttempts\":3,\"nextRetryDate\":\"2025-04-23T08:15:45Z\",\"ipAddress\":\"192.168.4.200\",\"deviceId\":\"DEVICE-ID-456789\",\"notes\":\"Payment failed due to insufficient funds\"},\"paymentFailureActions\":{\"dunningCycle\":1,\"graceExpiryDate\":\"2025-05-06T00:00:00Z\",\"notificationSent\":true,\"notificationId\":\"NOTIFY-123456\",\"remedialActionsTaken\":[\"EMAIL_NOTIFICATION\",\"SERVICE_WARNING\"]},\"balanceAfter\":0}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for failed payment ', 'Authorized System User,SI');

-- Bill Generated Event
INSERT INTO systemconfigurations 
(CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, WhoCanUpdate)
VALUES
('bill.generated', '{\"eventType\":\"bill.generated\",\"eventTime\":\"2025-04-28T00:05:10Z\",\"subscriber\":{\"companyId\":1001,\"subscriberIndex\":12345,\"subscriberId\":\"johndoe@example.com\",\"userActive\":true,\"accountStatus\":1},\"bill\":{\"billId\":\"BILL-123456789\",\"invoiceNumber\":\"INV-2025-04-12345\",\"billDate\":\"2025-04-28T00:05:10Z\",\"billDueDate\":\"2025-05-15T00:00:00Z\",\"billingPeriodStart\":\"2025-04-01T00:00:00Z\",\"billingPeriodEnd\":\"2025-04-30T23:59:59Z\",\"billAmount\":549.95,\"outstandingBalance\":0,\"totalDue\":549.95,\"currency\":\"USD\",\"billStatus\":\"GENERATED\",\"billType\":\"REGULAR\",\"billFormat\":\"PDF\",\"billDeliveryMethod\":\"EMAIL\",\"billDeliveryStatus\":\"QUEUED\",\"billItems\":[{\"itemId\":\"ITEM-001\",\"serviceId\":\"PREMIUM-PLAN\",\"description\":\"Premium Annual Subscription\",\"quantity\":1,\"unitPrice\":499.99,\"discount\":0,\"subtotal\":499.99,\"tax\":49.96,\"total\":549.95,\"periodStart\":\"2025-04-01T00:00:00Z\",\"periodEnd\":\"2025-04-30T23:59:59Z\"}],\"taxes\":[{\"taxType\":\"STATE\",\"taxRate\":0.08,\"taxableAmount\":499.99,\"taxAmount\":40},{\"taxType\":\"CITY\",\"taxRate\":0.02,\"taxableAmount\":499.99,\"taxAmount\":9.96}],\"notes\":\"Monthly bill for April 2025\",\"paymentMethods\":[{\"type\":\"CREDIT_CARD\",\"lastFourDigits\":\"4321\",\"expiryDate\":\"12/27\",\"default\":true}],\"autoPaymentScheduled\":true,\"autoPaymentDate\":\"2025-05-01T00:00:00Z\"},\"billGenerationDetails\":{\"generatedBy\":\"AUTOMATED_BILLING_SYSTEM\",\"templateId\":\"TEMPLATE-STANDARD\",\"version\":\"2.1\",\"processingTime\":0.45,\"notificationId\":\"NOTIFY-987654\"}}}', 'text', 1, 'WebHookEventConfig', 'Webhook event configuration for bill generation ', 'Authorized System User,SI');

set FOREIGN_KEY_CHECKS = 1;