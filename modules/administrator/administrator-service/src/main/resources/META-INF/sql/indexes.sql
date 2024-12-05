create index IX_35F628B3 on DataTableViewPreferences (companyId);

create index IX_F2012614 on actionlog (companyId);

create index IX_8DFA27B5 on customFieldsEntity (companyId);
create index IX_562FB6F3 on customFieldsEntity (entityName[$COLUMN_LENGTH:75$], companyId);

create index IX_DA777D90 on logedInTableauClientIp (ClientIp[$COLUMN_LENGTH:75$], companyId);
create index IX_BA3163B6 on logedInTableauClientIp (companyId);

create index IX_66A79F0B on operationlimits (OperationsEventIndex, companyId);

create index IX_4A69BC0A on operationsErrorhistory (companyId);

create index IX_ED10ABD6 on operationsevent (CommandName[$COLUMN_LENGTH:75$], companyId);
create index IX_54A85534 on operationsevent (companyId);

create index IX_86F0E3E7 on operationshistory (UserIndex, OperationsEventIndex, companyId);
create index IX_46ABDE7A on operationshistory (companyId);

create index IX_F36752AD on pipelinebeanshells (companyId);

create index IX_AC85EF54 on pipelineoperations (companyId);
create index IX_F98F997A on pipelineoperations (operationName[$COLUMN_LENGTH:75$], companyId);

create index IX_EF68FF3F on pipelineprocessors (companyId);

create index IX_865FA214 on servernodes (companyId);

create index IX_F6F49B28 on sqlquery (companyId);
create index IX_8E11239F on sqlquery (databasetype[$COLUMN_LENGTH:75$], companyId);

create index IX_62A006F8 on subsystems (SubSystemId[$COLUMN_LENGTH:75$], companyId);
create index IX_5D1B2D3E on subsystems (companyId);

create index IX_3AE44916 on systemconfigurations (ConfigGroup[$COLUMN_LENGTH:75$], SubSystemIndex, companyId);
create index IX_EE6ED1F6 on systemconfigurations (companyId);