create table ProvisioningLogs (
	companyId LONG,
	provisioningLogIndex LONG not null primary key,
	provisioningLogIdentifier VARCHAR(75) null,
	userIndex LONG,
	command VARCHAR(75) null,
	errorCode INTEGER,
	errorMessage VARCHAR(75) null,
	retryCount INTEGER,
	dateOfProvisioning DATE null,
	lastProvisionedDate DATE null,
	commandName VARCHAR(75) null,
	provisioningTargetIndex LONG,
	ServiceTransactionIndex LONG,
	provisioningTransactionId VARCHAR(75) null,
	operationName VARCHAR(75) null,
	jobName VARCHAR(75) null
);

create table ProvisioningRetryLogs (
	companyId LONG,
	provisioningRetryLogIndex LONG not null primary key,
	provisioningLogIndex LONG,
	command VARCHAR(75) null,
	dateOfProvisioning DATE null,
	retriedByUser LONG,
	ErrorMessage VARCHAR(75) null,
	ErrorCode VARCHAR(75) null
);

create table ProvisioningScripts (
	companyId LONG,
	scriptIndex LONG not null primary key,
	scriptName VARCHAR(75) null,
	scriptContent VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	provisioningTargetIndex LONG
);

create table ProvisioningTargetParameters (
	companyId LONG,
	targetParameterIndex LONG not null primary key,
	targetParameterName VARCHAR(75) null,
	provisioningTargetIndex LONG,
	description VARCHAR(75) null
);

create table ProvisioningTargets (
	companyId LONG,
	provisioningTargetIndex LONG not null primary key,
	provisioningTargetName VARCHAR(75) null,
	provisioningTargetLabel VARCHAR(75) null,
	description VARCHAR(75) null,
	executionOrder INTEGER,
	webServiceEndPoint VARCHAR(75) null,
	webServiceEndPointUser VARCHAR(75) null,
	webServiceEndPointPassword VARCHAR(75) null,
	passwordEncryptionMethod INTEGER,
	BasicAuth BOOLEAN,
	async BOOLEAN,
	active BOOLEAN,
	dateFormat VARCHAR(75) null
);

create table WebhookExecutionLog (
	executionLogId LONG not null primary key,
	companyId LONG,
	createDate DATE null,
	webhookConfigId LONG,
	eventType VARCHAR(75) null,
	modelName VARCHAR(75) null,
	modelId VARCHAR(75) null,
	requestUrl VARCHAR(75) null,
	requestMethod VARCHAR(75) null,
	requestBody VARCHAR(75) null,
	responseCode INTEGER,
	responseBody VARCHAR(75) null,
	status BOOLEAN,
	errorMessage VARCHAR(75) null,
	userIndex LONG
);

create table correlationids (
	companyId LONG,
	servicetransactionindex LONG not null,
	externalsystemname VARCHAR(75) not null,
	externalsystemid VARCHAR(75) null,
	primary key (servicetransactionindex, externalsystemname)
);

create table externaltransactionlog (
	companyId LONG,
	TransactionLogIndex INTEGER not null primary key,
	TransactionTime DATE null,
	UserId VARCHAR(75) null,
	TransactionType INTEGER,
	TransactionData VARCHAR(75) null,
	ExternalSystem INTEGER,
	TransactionResult INTEGER,
	ResponseCode INTEGER,
	RequestType INTEGER
);

create table webhook_config (
	webhookConfigId LONG not null primary key,
	companyId LONG,
	createDate DATE null,
	modifiedDate DATE null,
	name VARCHAR(75) null,
	description VARCHAR(75) null,
	eventType VARCHAR(75) null,
	url VARCHAR(75) null,
	httpMethod VARCHAR(75) null,
	active BOOLEAN,
	secret VARCHAR(75) null,
	httpBody VARCHAR(75) null,
	serviceTags VARCHAR(75) null
);

create table webhook_parameter (
	webhookParameterId LONG not null primary key,
	companyId LONG,
	createDate DATE null,
	modifiedDate DATE null,
	webhookConfigId LONG,
	name VARCHAR(75) null,
	value VARCHAR(75) null,
	type VARCHAR(75) null
);