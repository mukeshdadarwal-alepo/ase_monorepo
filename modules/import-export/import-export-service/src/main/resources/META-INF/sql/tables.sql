create table batchimportedrecords (
	companyId LONG,
	recordIndex LONG not null primary key,
	batchImportLogIndex LONG,
	ErrorCode VARCHAR(75) null,
	ErrorMessage VARCHAR(75) null,
	RecordData VARCHAR(75) null
);

create table batchimportfiles (
	companyId LONG,
	BatchImportLogIndex LONG not null primary key,
	ImportFileContents VARCHAR(75) null
);

create table batchimportlogs (
	companyId LONG,
	BatchImportLogIndex LONG not null primary key,
	Identifier VARCHAR(75) null,
	NumberOfThreads INTEGER,
	Status INTEGER,
	ImportInfo VARCHAR(75) null,
	ImportDate DATE null,
	ImportedBy VARCHAR(75) null,
	ImportFileName VARCHAR(75) null
);

create table exporttemplate (
	companyId LONG,
	templateIndex LONG not null primary key,
	templateName VARCHAR(75) null,
	templateDescription VARCHAR(75) null,
	createdBy VARCHAR(75) null,
	lastUpdatedBy VARCHAR(75) null,
	lastUpdatedOn DATE null,
	tplTables VARCHAR(75) null,
	selectedFields VARCHAR(75) null,
	whereClause VARCHAR(75) null,
	outputFormat INTEGER,
	queryType INTEGER,
	queryId VARCHAR(75) null
);