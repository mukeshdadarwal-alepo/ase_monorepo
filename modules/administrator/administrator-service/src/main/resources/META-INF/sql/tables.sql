create table DataTableViewPreferences (
	companyId LONG,
	plId LONG not null,
	userid LONG not null,
	tableId VARCHAR(75) not null,
	hiddenColumns VARCHAR(75) null,
	searchColumns VARCHAR(75) null,
	columnOrder VARCHAR(75) null,
	primary key (plId, userid, tableId)
);

create table QustomQuery (
	companyId LONG,
	queryId LONG not null primary key
);

create table TransactionHandler (
	companyId LONG,
	queryId LONG not null primary key
);

create table actionlog (
	companyId LONG,
	ActionLogIndex LONG not null primary key,
	ActionTime DATE null,
	userId VARCHAR(75) null,
	operation INTEGER,
	tableName VARCHAR(75) null,
	recordId VARCHAR(75) null,
	IPAddress LONG,
	comments VARCHAR(75) null,
	actionLogData VARCHAR(75) null,
	Reason VARCHAR(75) null,
	SourceIp VARCHAR(75) null
);

create table customFieldsEntity (
	companyId LONG not null,
	entityName VARCHAR(75) not null,
	fieldName VARCHAR(75) not null,
	fieldlabel VARCHAR(75) null,
	fieldvalues VARCHAR(75) null,
	required BOOLEAN,
	validation VARCHAR(75) null,
	expression VARCHAR(75) null,
	fieldtype VARCHAR(75) null,
	isnumeric BOOLEAN,
	enabled BOOLEAN,
	readonly BOOLEAN,
	fieldLength INTEGER,
	OrderNumber INTEGER,
	primary key (companyId, entityName, fieldName)
);

create table languageresources (
	companyId LONG,
	languageKey VARCHAR(75) not null,
	content VARCHAR(75) null,
	locale VARCHAR(75) not null,
	primary key (languageKey, locale)
);

create table logedInTableauClientIp (
	companyId LONG,
	ClientIp VARCHAR(75) not null primary key,
	TableauTicket VARCHAR(75) null,
	AccessCount INTEGER
);

create table operationlimits (
	companyId LONG,
	OperationLimitIndex LONG not null primary key,
	OperationsEventIndex LONG,
	ApplyLimitFor INTEGER,
	RoleId LONG,
	LimitType INTEGER,
	LimitConfiguration VARCHAR(75) null,
	Description VARCHAR(75) null
);

create table operationsErrorhistory (
	companyId LONG,
	EventLogIndex LONG not null primary key,
	userId VARCHAR(75) null,
	OperationsEventIndex LONG,
	EventDate DATE null,
	OperationErrorMessage VARCHAR(75) null,
	OperationErrorCode VARCHAR(75) null,
	Comments VARCHAR(75) null,
	Source VARCHAR(75) null,
	OperatorID VARCHAR(75) null,
	transactionID VARCHAR(75) null,
	ChannelId VARCHAR(75) null,
	instanceId VARCHAR(75) null
);

create table operationsevent (
	companyId LONG,
	OperationsEventIndex LONG not null primary key,
	CommandName VARCHAR(75) null,
	DisplayEventName VARCHAR(75) null,
	FieldsUpdated VARCHAR(75) null,
	EntityClass VARCHAR(75) null,
	AllowInsert BOOLEAN,
	relative BOOLEAN,
	rolesLimit VARCHAR(75) null,
	rollBackSupported BOOLEAN,
	fieldPermissionKey VARCHAR(75) null,
	operationHistorySupported BOOLEAN
);

create table operationshistory (
	companyId LONG,
	EventLogIndex LONG not null primary key,
	UserIndex LONG,
	OperationsEventIndex LONG,
	SourceIp LONG,
	EventDate DATE null,
	UpdateSummary VARCHAR(75) null,
	Comments VARCHAR(75) null,
	Source VARCHAR(75) null,
	OperatorID VARCHAR(75) null,
	transactionID VARCHAR(75) null,
	ChannelId VARCHAR(75) null,
	instanceId VARCHAR(75) null
);

create table pipelinebeanshells (
	companyId LONG,
	processorIndex LONG not null primary key,
	beanShellScript VARCHAR(75) null
);

create table pipelineoperations (
	companyId LONG,
	operationIndex LONG not null primary key,
	operationName VARCHAR(75) null,
	operationDescription VARCHAR(75) null
);

create table pipelineprocessors (
	companyId LONG,
	processorIndex LONG not null primary key,
	operationIndex LONG,
	processorType VARCHAR(75) null,
	processorData VARCHAR(75) null,
	processorArguments VARCHAR(75) null,
	parentProcessorIndex LONG,
	returnExecution BOOLEAN
);

create table servernodes (
	companyId LONG,
	ip LONG not null primary key,
	servername VARCHAR(75) null,
	port INTEGER,
	secret VARCHAR(75) null
);

create table sqlquery (
	companyId LONG,
	sqlid LONG not null primary key,
	queryid VARCHAR(75) null,
	sqlquery VARCHAR(75) null,
	databasetype VARCHAR(75) null,
	description VARCHAR(75) null,
	exportEnabled BOOLEAN
);

create table subsystems (
	companyId LONG,
	SubSystemIndex LONG not null primary key,
	SubSystemId VARCHAR(75) null,
	SubSystemType VARCHAR(75) null
);

create table systemconfigurations (
	companyId LONG not null,
	SubSystemIndex LONG not null,
	ConfigGroup VARCHAR(75) not null,
	ConfigKey VARCHAR(75) not null,
	ConfigValue VARCHAR(75) null,
	ValueType VARCHAR(75) null,
	Description VARCHAR(75) null,
	ListValue VARCHAR(75) null,
	Disabled BOOLEAN,
	WhoCanUpdate INTEGER,
	tags VARCHAR(75) null,
	primary key (companyId, SubSystemIndex, ConfigGroup, ConfigKey)
);