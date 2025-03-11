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

INSERT INTO operationsevent(COMMANDNAME,DISPLAYEVENTNAME,FIELDSUPDATED,ENTITYCLASS,ALLOWINSERT,ROLLBACKSUPPORTED,OPERATIONHISTORYSUPPORTED,RELATIVE) VALUES ('tenantOnboardNotification', 'tenantOnboardNotification', '', 'com.alepo.se.notification.model.EventType', '0', '0', '1', '0');

INSERT INTO systemconfigurations (CONFIGKEY,CONFIGVALUE,VALUETYPE,SUBSYSTEMINDEX,CONFIGGROUP,DESCRIPTION,DISABLED,WhoCanUpdate) VALUES ('tenantNotificationParam', 'Email,UserName,TenantName,LoginLink,LoginUser,Password,CompanyName', 'text', '1', 'PipelineConfig', 'Notification params used to send the notification to the user on new tenant onboarding', '0', '0');

set FOREIGN_KEY_CHECKS = 1;