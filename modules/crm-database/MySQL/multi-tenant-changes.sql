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

set FOREIGN_KEY_CHECKS = 1;