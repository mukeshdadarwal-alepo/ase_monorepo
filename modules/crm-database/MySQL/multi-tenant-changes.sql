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

UPDATE customerviewtabs SET ACTIVE = 0 WHERE tabname IN ('CUSTOMER_DETAILS_UPLOAD_DOCUMENT','USAGE','VIEW_EDR','CUSTOMER_INSIGHT','SCHEDULED_FREEZE','DUNNING_ACTIVITIES','VIEW_USER_HIERARCHY');
UPDATE customfieldsentity SET enabled = 0 WHERE entityName = 'Subscriber' AND fieldname not IN ('CUSTOMFIELD1','CUSTOMFIELD2');
UPDATE customfieldsentity SET enabled = 0 WHERE entityName = 'SubscriberDetail' AND fieldname not IN ('CUSTOMINFO1','CUSTOMINFO2');

CREATE TABLE webhook_config (
  webhookConfigId bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Primary key for webhook configuration',
  companyId bigint(20) DEFAULT 0 COMMENT 'Company identifier',
  createDate datetime DEFAULT NULL COMMENT 'Record creation timestamp',
  modifiedDate datetime DEFAULT NULL COMMENT 'Record last modified timestamp',
  name varchar(255) DEFAULT NULL COMMENT 'Webhook configuration name',
  description varchar(255) DEFAULT NULL COMMENT 'Webhook configuration description',
  eventType varchar(255) DEFAULT NULL COMMENT 'Type of event that triggers the webhook',
  url varchar(255) DEFAULT NULL COMMENT 'Target URL for webhook execution',
  httpMethod varchar(50) DEFAULT NULL COMMENT 'HTTP method for webhook request (GET, POST, PUT, DELETE)',
  active tinyint(1) DEFAULT NULL COMMENT 'Flag indicating if webhook is active (1) or inactive (0)',
  executionOrder bigint(20) DEFAULT NULL COMMENT 'Order of execution when multiple webhooks exist for same event',
  async smallint(6) DEFAULT NULL COMMENT 'Flag indicating if webhook should execute asynchronously',
  secret varchar(1045) DEFAULT NULL COMMENT 'Secret key for webhook authentication/validation',
  httpBody varchar(4096) DEFAULT NULL COMMENT 'HTTP request body content for webhook',
  serviceTags VARCHAR(1024) DEFAULT NULL COMMENT 'Comma-separated list of service tags for filtering webhooks',
  PRIMARY KEY (webhookConfigId) USING BTREE,
  UNIQUE KEY IDX_WEBHOOK_CONFIG_UNIQUE (companyId, eventType, httpMethod, executionOrder) USING BTREE
);

CREATE TABLE webhook_parameter (
  webhookParameterId bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Primary key for webhook parameter',
  companyId bigint(20) DEFAULT 0 COMMENT 'Company identifier',
  createDate timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT 'Record creation timestamp with auto-update',
  modifiedDate timestamp NOT NULL DEFAULT '0000-00-00 00:00:00' COMMENT 'Record last modified timestamp',
  webhookConfigId bigint(20) DEFAULT NULL COMMENT 'Foreign key reference to webhook_config table',
  name varchar(255) DEFAULT NULL COMMENT 'Parameter name',
  value varchar(255) DEFAULT NULL COMMENT 'Parameter value',
  type varchar(50) DEFAULT NULL COMMENT 'Parameter type (header, query, body, etc.)',
  PRIMARY KEY (webhookParameterId),
  UNIQUE KEY IDX_WEBHOOK_PARAMETER_UNIQUE (companyId, webhookConfigId, name),
  KEY IDX_WEBHOOK_PARAMETER_CONFIG_ID (webhookConfigId),
  KEY IDX_WEBHOOK_PARAMETER_CONFIG_TYPE (webhookConfigId, type)
);

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'WEBHOOKS.LIST', 'SELECT 1 FROM webhook_config P WHERE P.companyId = ${CompanyId} AND 1=1', 'ALL', NULL, 0);

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'FIELDSTABLE.LIST', 'SELECT SELECT_CLAUSE From portletFieldsTable p Where p.companyId = ${CompanyId} AND WHERE_CLAUSE', 'ALL', 'TestDescription', 0);

INSERT INTO sqlquery (QUERYID, SQLQUERY, DATABASETYPE, DESCRIPTION, EXPORTENABLED) VALUES ('COMPANY.LIST', 'SELECT SELECT_CLAUSE FROM COMPANY WHERE WHERE_CLAUSE', 'ALL', 'This query is used to fetch all the companies', '0');

INSERT INTO sqlquery (QUERYID, SQLQUERY, DESCRIPTION, EXPORTENABLED) VALUES ("TENANT_FORMAT_SETTINGS", "SELECT CONFIGVALUE FROM systemconfigurations WHERE ((CONFIGGROUP = 'Constants' AND CONFIGKEY IN ('currencyFormat', 'CurrencyName')) OR (CONFIGGROUP = 'Misc' AND CONFIGKEY IN ('admin.date.format', 'admin.time.format'))) AND WHERE_CLAUSE", "This query is used to fetch tenant Specific currency and date formate", "0");

ALTER TABLE portletfieldstable ADD COLUMN HIDDEN smallint(6) DEFAULT 0 COMMENT 'Indicates whether the field is hidden' AFTER CONTROLLKEY,ADD COLUMN DEPLOYEDON varchar(75) DEFAULT NULL COMMENT 'Deployment information for the field' AFTER HIDDEN;

UPDATE systemconfigurations SET CONFIGVALUE = '$', CONFIGKEY = 'US Dollar - USD' WHERE CONFIGGROUP = 'PreferredCurrency' AND CONFIGKEY = 'Dollar';

UPDATE systemconfigurations SET CONFIGVALUE = 'US Dollar - USD' WHERE CONFIGGROUP = 'Constants' AND CONFIGKEY in ('CurrencyName','ForeignCurrencyName');

CREATE TABLE webhookexecutionlog (
  executionLogId int(11) NOT NULL AUTO_INCREMENT,
  companyId bigint(20) DEFAULT 0,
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
  userIndex bigint(20) DEFAULT NULL,
  PRIMARY KEY (executionLogId)
);

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('admin.javascript.dateformat', 'dd-mm-yy', 'text', 1, 'Misc', NULL, NULL, '0', '0');

INSERT INTO sqlquery (queryId, sqlquery, databasetype, description, exportenabled) VALUES ( 'WEBHOOKLOGS.LIST', 'select 1 FROM webhookexecutionlog P WHERE P.companyId = ${CompanyId} AND 1=1', 'ALL', NULL, 0);

UPDATE systemconfigurations SET CONFIGVALUE = 'false' WHERE (CONFIGKEY = 'IsServiceOrderShowable') and (CONFIGGROUP = 'ExternalSystems') ;

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('users', 'subscriber', 'text', 1, 'schema', NULL, NULL, '0', '0');

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('userdetails', 'subscriberDetails', 'text', 1, 'schema', NULL, NULL, '0', '0');

INSERT INTO webhook_config (webhookConfigId, companyId, createDate, modifiedDate, name, description, eventType, url, httpMethod, active, executionOrder, async, httpBody, secret) VALUES (101, 0, '2025-04-22 19:48:36', '2025-05-28 18:29:16', 'AddUser', 'This is a create user event', 'subscriber.created', 'http://10.79.8.168:8080/o/aaa-ems/v12.0/users/{{subscriber.subscriberId}}', 'PUT', 1, NULL, NULL, '{\n    \"eventType\": \"{{eventType}}\",\n    \"eventTime\": \"{{eventTime}}\",\n    \"companyId\": \"{{subscriber.companyId}}\",\n    \"subscriberId\": \"{{subscriber.subscriberId}}\",\n    \"group\": \"Default\",\n    \"password\": \"{{subscriber.password}}\",\n    \"firstName\": \"{{subscriberDetails.firstName}}\",\n    \"lastName\": \"{{subscriberDetails.lastName}}\",\n    \"address1\": \"{{subscriberDetails.address1}}\",\n    \"address2\": \"{{subscriberDetails.address2}}\",\n    \"city\": \"{{subscriberDetails.city}}\",\n    \"state\": \"{{subscriberDetails.state}}\",\n    \"country\": \"{{subscriberDetails.country}}\",\n    \"zip\": \"{{subscriberDetails.zip}}\",\n    \"shippingaddress1\": \"{{subscriberDetails.shippingAddress1}}\",\n    \"shippingaddress2\": \"{{subscriberDetails.shippingAddress2}}\",\n    \"shippingcity\": \"{{subscriberDetails.shippingCity}}\",\n    \"shippingstate\": \"{{subscriberDetails.shippingState}}\",\n    \"shippingcountry\": \"{{subscriberDetails.shippingCountry}}\",\n    \"shippingzip\": \"{{subscriberDetails.shippingZip}}\",\n    \"phoneHome\": \"{{subscriberDetails.phoneHome}}\",\n    \"phoneWork\": \"{{subscriberDetails.phoneWork}}\",\n    \"email\": \"{{subscriberDetails.email}}\",\n    \"language\": \"{{subscriberDetails.language}}\",\n    \"preferredCurrency\": \"{{subscriberDetails.preferredCurrency}}\",\n    \"userCategory\": \"{{subscriberDetails.userCategory}}\",\n    \"mobile\": \"{{subscriberDetails.mobile}}\",\n    \"dateOfBirth\": \"{{subscriberDetails.dateOfBirth}}\",\n    \"gender\": \"{{subscriberDetails.gender}}\",\n    \"tags\": \"{{subscriberDetails.tags}}\"\n}', 'd943c2cc770ffc9a93d31849b48583ca90d48338ab8c312c8a38a44cb2c90c63');

INSERT INTO webhook_parameter (webhookParameterId, companyId, createDate, modifiedDate, webhookConfigId, name, value, type) VALUES (102, 0, '2025-04-22 19:50:47', '2025-05-28 18:29:17', 0, 'Authorization', 'Basic {{secret}}', 'header');

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('UseArrayStructure', 'true', 'text', 1, 'Misc', NULL, NULL, '0', '0');

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate) VALUES ('UseNestedStructure', 'false', 'text', 1, 'Misc', NULL, NULL, '0', '0');

INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, LISTVALUE, DISABLED, WhoCanUpdate, tags, companyId) VALUES
	('US Dollar - USD', '$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for US Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Euro - EUR', '€', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Euro', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Japanese Yen - JPY', '¥', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Japanese Yen', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('British Pound - GBP', '£', 'text', '1', 'AvailableCurrencies', 'Currency configuration for British Pound', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Chinese Yuan - CNY', '¥', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Chinese Yuan', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Australian Dollar - AUD', 'A$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Australian Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Canadian Dollar - CAD', 'C$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Canadian Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Swiss Franc - CHF', 'Fr', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Swiss Franc', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Hong Kong Dollar - HKD', 'HK$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Hong Kong Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Singapore Dollar - SGD', 'S$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Singapore Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Swedish Krona - SEK', 'kr', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Swedish Krona', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('South Korean Won - KRW', '₩', 'text', '1', 'AvailableCurrencies', 'Currency configuration for South Korean Won', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Norwegian Krone - NOK', 'kr', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Norwegian Krone', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('New Zealand Dollar - NZD', 'NZ$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for New Zealand Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Indian Rupee - INR', '₹', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Indian Rupee', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Mexican Peso - MXN', '$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Mexican Peso', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Taiwan Dollar - TWD', 'NT$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Taiwan Dollar', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Brazilian Real - BRL', 'R$', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Brazilian Real', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('South African Rand - ZAR', 'R', 'text', '1', 'AvailableCurrencies', 'Currency configuration for South African Rand', NULL, NULL, 'Authorized System User,SI', NULL, '0'),
	('Danish Krone - DKK', 'kr', 'text', '1', 'AvailableCurrencies', 'Currency configuration for Danish Krone', NULL, NULL, 'Authorized System User,SI', NULL, '0');

	INSERT INTO portletfieldstable (PORTLETNAME,CONTROLLNAME,CONTROLLTYPE,CONTROLLKEY,MANDATORY,SYSTEMMANDATORY) VALUES ('addcustomerwizard_WAR_subscribermanagement5231','UserDetails_email','text','email',1,1);
	INSERT INTO portletfieldstable (PORTLETNAME, CONTROLLNAME, CONTROLLTYPE, CONTROLLKEY, HIDDEN, DEPLOYEDON, MANDATORY, SYSTEMMANDATORY) VALUES ('Products_WAR_productcatalog5231', 'Plan_productAffiliates', 'select', 'productAffiliates', 1, '/account-types, /products', 0, 0);
	INSERT INTO portletfieldstable (PORTLETNAME, CONTROLLNAME, CONTROLLTYPE, CONTROLLKEY, HIDDEN, DEPLOYEDON, MANDATORY, SYSTEMMANDATORY) VALUES ('Products_WAR_productcatalog5231', 'Plan_allowedRoles', 'select', 'allowedRoles', 1, '/account-types, /products', 0, 0);
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="availableOnDay" AND CONTROLLNAME="Plan_availableOnDay" AND PORTLETNAME="Products_WAR_productcatalog5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="block" AND CONTROLLNAME="userDetails_block" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="manualBillingInfo" AND CONTROLLNAME="userDetails_manualBillingInfo" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="sendSMS" AND CONTROLLNAME="Span_sendSMS" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="changePassword" AND CONTROLLNAME="userDetails_changePassword" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="viewPassword" AND CONTROLLNAME="userDetails_viewPassword" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="paymentResponsible" AND CONTROLLNAME="userDetails_paymentResponsible" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="customerType" AND CONTROLLNAME="userDetails_customerType" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="firstLogon" AND CONTROLLNAME="userDetails_firstLogon" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="updateAffiliateBlock" AND CONTROLLNAME="userDetails_updateAffiliateBlock" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="comments" AND CONTROLLNAME="userDetails_comments" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET CONTROLLNAME = "userDetails_userAccountTypeEdit", CONTROLLKEY = "userAccountType" WHERE CONTROLLNAME = "userDetails_userAccountType_edit" AND CONTROLLKEY = "userAccountType_edit";
	UPDATE portletfieldstable SET CONTROLLNAME = "userDetails_enableSelfCareAccessEdit", CONTROLLKEY = "enableSelfCareAccessEdit" WHERE CONTROLLNAME = "userDetails_enableSelfCareAccess_edit" AND CONTROLLKEY = "enableSelfCareAccess_edit";
	UPDATE portletfieldstable SET CONTROLLNAME = "userDetails_hotlinestatusEdit", CONTROLLKEY = "hotlinestatusEdit" WHERE CONTROLLNAME = "userDetails_hotlinestatus_edit" AND CONTROLLKEY = "hotlinestatus_edit";
	UPDATE portletfieldstable SET CONTROLLNAME = "userDetails_addDataPassEdit", CONTROLLKEY = "addDataPassEdit" WHERE CONTROLLNAME = "userDetails_addDataPass_edit" AND CONTROLLKEY = "addDataPass_edit";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="enableSelfCareAccess" AND CONTROLLNAME="userDetails_enableSelfCareAccess" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="hotlinestatus" AND CONTROLLNAME="userDetails_hotlinestatus" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="lockoutTime" AND CONTROLLNAME="userDetails_lockoutTime" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="lockoutCount" AND CONTROLLNAME="userDetails_lockoutCount" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="lockoutReason" AND CONTROLLNAME="userDetails_lockoutReason" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="lockoutCount" AND CONTROLLNAME="userDetails_lockoutCount" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="addDataPass" AND CONTROLLNAME="userDetails_addDataPass" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1,CONTROLLNAME="userDetails_rewardpoints"  WHERE CONTROLLKEY="rewardpoints" AND CONTROLLNAME="userDetails_rewardPointStatement" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="referredByUserIndex" AND CONTROLLNAME="userDetails_referredByUserIndex" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="referralCount" AND CONTROLLNAME="userDetails_referralCount" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET HIDDEN = 1 WHERE CONTROLLKEY="itemizedBill" AND CONTROLLNAME="userDetails_itemizedBill" AND PORTLETNAME="customerview_WAR_subscribermanagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="lastName" AND CONTROLLNAME="userDetails_lastName" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="MOBILE" AND CONTROLLNAME="UserDetails_mobile" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="EMAIL" AND CONTROLLNAME="UserDetails_email" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="ADDRESS1" AND CONTROLLNAME="UserDetails_address1" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="ZIP" AND CONTROLLNAME="UserDetails_zip" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="City" AND CONTROLLNAME="UserDetails_city" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	UPDATE portletfieldstable SET MANDATORY = 1,SYSTEMMANDATORY=1 WHERE CONTROLLKEY="COUNTRY" AND CONTROLLNAME="UserDetails_country" AND PORTLETNAME="addcustomerwizard_WAR_SubscriberManagement5231";
	INSERT INTO portletfieldstable (PORTLETNAME,CONTROLLNAME,CONTROLLTYPE,CONTROLLKEY,MANDATORY,SYSTEMMANDATORY) VALUES ("addcustomerwizard_WAR_SubscriberManagement5231","UserDetails_state","text","state",1,1);
	UPDATE portletfieldstable SET CONTROLLNAME = CONCAT(SUBSTRING_INDEX(CONTROLLNAME, '_', 1),'_',CONCAT(UPPER(SUBSTRING(SUBSTRING_INDEX(SUBSTRING_INDEX(CONTROLLNAME, '_', 2), '_', -1), 1, 1)),SUBSTRING(SUBSTRING_INDEX(SUBSTRING_INDEX(CONTROLLNAME, '_', 2), '_', -1), 2)),CONCAT(UPPER(SUBSTRING(SUBSTRING_INDEX(CONTROLLNAME, '_', -1), 1, 1)),SUBSTRING(SUBSTRING_INDEX(CONTROLLNAME, '_', -1), 2))) WHERE CONTROLLNAME REGEXP '^[^_]+_[^_]+_[^_]+$';
	
set FOREIGN_KEY_CHECKS = 1;