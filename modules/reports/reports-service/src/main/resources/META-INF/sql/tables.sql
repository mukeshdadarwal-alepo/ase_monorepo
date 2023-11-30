create table reportrolemapping (
	mappingIndex LONG not null primary key,
	reportIndex LONG,
	roleId LONG
);

create table reports (
	ReportIndex LONG not null primary key,
	ReportLanguageKey VARCHAR(75) null,
	RptFileName VARCHAR(75) null,
	TabLanguageKey VARCHAR(75) null,
	Enabled BOOLEAN,
	IconPath VARCHAR(75) null,
	LastUpdatedOn DATE null,
	LastUpdatedBy VARCHAR(75) null
);