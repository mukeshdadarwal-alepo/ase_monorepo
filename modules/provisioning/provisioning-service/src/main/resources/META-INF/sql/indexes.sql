create index IX_2E9EABC6 on ProvisioningLogs (companyId);
create unique index IX_877B7EFA on ProvisioningLogs (provisioningTransactionId[$COLUMN_LENGTH:75$]);
create index IX_A0EF9F24 on ProvisioningLogs (userIndex, ServiceTransactionIndex, companyId);

create index IX_375E54F8 on ProvisioningRetryLogs (companyId);

create index IX_675BFF47 on ProvisioningScripts (companyId);
create unique index IX_5783439D on ProvisioningScripts (scriptName[$COLUMN_LENGTH:75$], companyId);

create index IX_E5DFC61A on ProvisioningTargetParameters (companyId);
create index IX_55A76D32 on ProvisioningTargetParameters (provisioningTargetIndex, companyId);

create index IX_E1479F53 on ProvisioningTargets (active, companyId);
create index IX_56A41177 on ProvisioningTargets (async, companyId);
create index IX_6110CD8D on ProvisioningTargets (companyId);
create unique index IX_EBC29E78 on ProvisioningTargets (provisioningTargetName[$COLUMN_LENGTH:75$]);

create index IX_544CC47F on WebhookExecutionLog (companyId);
create index IX_7A20B54D on WebhookExecutionLog (eventType[$COLUMN_LENGTH:75$], companyId);
create index IX_AA03882F on WebhookExecutionLog (modelName[$COLUMN_LENGTH:75$], modelId[$COLUMN_LENGTH:75$], companyId);
create index IX_5A7D455E on WebhookExecutionLog (success, companyId);
create index IX_3ABE666D on WebhookExecutionLog (webhookConfigId, companyId);

create index IX_92A6E6C on correlationids (companyId);

create index IX_4545C011 on externaltransactionlog (companyId);

create index IX_8DE23D2 on webhook_config (companyId, active);
create index IX_C31606C6 on webhook_config (companyId, eventType[$COLUMN_LENGTH:75$], active);
create unique index IX_AE0CFB89 on webhook_config (companyId, eventType[$COLUMN_LENGTH:75$], httpMethod[$COLUMN_LENGTH:75$]);

create unique index IX_869E102 on webhook_parameter (companyId, webhookConfigId, name[$COLUMN_LENGTH:75$]);
create index IX_962488CB on webhook_parameter (webhookConfigId, companyId);
create index IX_792D62B on webhook_parameter (webhookConfigId, type[$COLUMN_LENGTH:75$]);