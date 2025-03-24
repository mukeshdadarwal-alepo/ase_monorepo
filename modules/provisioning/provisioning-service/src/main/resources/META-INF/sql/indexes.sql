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

create index IX_92A6E6C on correlationids (companyId);

create index IX_4545C011 on externaltransactionlog (companyId);