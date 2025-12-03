create unique index IX_877B7EFA on ProvisioningLogs (provisioningTransactionId[$COLUMN_LENGTH:75$]);
create index IX_427D6A84 on ProvisioningLogs (userIndex, ServiceTransactionIndex);

create index IX_AAD9D936 on ProvisioningTargetParameters (provisioningTargetIndex);

create index IX_8843B1B5 on ProvisioningTargets (active);
create index IX_17B92E11 on ProvisioningTargets (async);
create unique index IX_EBC29E78 on ProvisioningTargets (provisioningTargetName[$COLUMN_LENGTH:75$]);