create index IX_EC4EBE70 on helpdoc (pointer[$COLUMN_LENGTH:75$]);

create index IX_1550EFD3 on helpdocconfiguration (pagename[$COLUMN_LENGTH:75$]);

create index IX_8FE654FD on operationlimits (OperationsEventIndex);

create index IX_D0455912 on operationsevent (CommandName[$COLUMN_LENGTH:75$]);

create index IX_993781A1 on operationshistory (UserIndex, OperationsEventIndex);

create index IX_F55289EE on pipelineoperations (operationName[$COLUMN_LENGTH:75$]);

create index IX_B4C1E4E9 on sqlquery (databasetype[$COLUMN_LENGTH:75$]);

create index IX_FA8F83D2 on systemconfigurations (ConfigGroup[$COLUMN_LENGTH:75$], SubSystemIndex);