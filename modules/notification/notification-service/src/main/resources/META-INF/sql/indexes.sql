create index IX_B2A6D0B6 on emailRuleLog (companyId);

create index IX_68287B04 on emailRuleTransactionLog (companyId);

create index IX_6AD38B0A on emailrule (companyId);

create index IX_94FE2048 on event (companyId);
create index IX_BF14D253 on event (eventname[$COLUMN_LENGTH:75$], companyId);

create index IX_32A75C4E on eventtype (companyId);

create index IX_23C187A5 on eventvariables (companyId);

create index IX_4B7341C8 on notificationlogs (companyId);
create index IX_CE94422E on notificationlogs (notificationId, companyId);

create index IX_EF48ACBA on notifications (companyId);

create index IX_9BE0636B on smppconfigurations (companyId);