create table TraceConfigurations (
	companyId LONG,
	recid LONG not null primary key,
	attributeName VARCHAR(75) null,
	attributeValue VARCHAR(75) null,
	fileName VARCHAR(75) null,
	isGlobal INTEGER,
	nodeType LONG,
	hostAddress VARCHAR(75) null,
	TraceFlag BOOLEAN
);

create table conffilepaths (
	companyId LONG,
	recid LONG not null primary key,
	nodeType LONG,
	pathName VARCHAR(75) null,
	path_ VARCHAR(75) null,
	isGlobal INTEGER,
	operationIds VARCHAR(75) null,
	isHidden INTEGER,
	isSpecial INTEGER
);

create table configurationnodes (
	companyId LONG,
	recid LONG not null primary key,
	nodeId LONG,
	svnVersion LONG,
	configId LONG,
	isProcessed INTEGER,
	updatedDate DATE null
);

create table configurations (
	companyId LONG,
	configId LONG not null primary key,
	updatingHost VARCHAR(75) null,
	operationIds VARCHAR(75) null,
	confPathId LONG,
	configurationFile VARCHAR(75) null,
	dateAdded DATE null,
	configType VARCHAR(75) null,
	clusterOperation INTEGER,
	nodeTypeId LONG,
	updatingUser VARCHAR(75) null
);

create table confnodes (
	companyId LONG,
	recid LONG not null primary key,
	nodeType LONG,
	host VARCHAR(75) null,
	hostAddress VARCHAR(75) null,
	jmxUri VARCHAR(75) null,
	jmxUser VARCHAR(75) null,
	jmxPassword VARCHAR(75) null,
	isMaster INTEGER,
	port INTEGER
);

create table confnodetypes (
	companyId LONG,
	recid LONG not null primary key,
	typeName VARCHAR(75) null,
	description VARCHAR(75) null,
	params VARCHAR(75) null,
	installationPath VARCHAR(75) null
);

create table confoperations (
	companyId LONG,
	recid LONG not null primary key,
	operationName VARCHAR(75) null,
	operationType VARCHAR(75) null,
	operationDescription VARCHAR(75) null,
	filePath VARCHAR(75) null,
	nodeType LONG,
	isGlobal INTEGER,
	isAsync INTEGER
);

create table dscnotifications (
	companyId LONG,
	recid LONG not null primary key,
	configurationId LONG,
	nodeId LONG,
	notifyPort VARCHAR(75) null,
	modifiedData VARCHAR(75) null
);

create table logpaths (
	companyId LONG,
	recid LONG not null primary key,
	nodeType LONG,
	pathName VARCHAR(75) null,
	path_ VARCHAR(75) null
);