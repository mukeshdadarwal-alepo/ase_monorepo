create table emailRuleLog (
	companyId LONG,
	emailRuleLogIndex LONG not null primary key,
	executionTime DATE null,
	ruleName VARCHAR(75) null
);

create table emailRuleTransactionLog (
	companyId LONG,
	emailRuleTransactionLogIndex LONG not null primary key,
	emailRuleLogIndex LONG,
	userIndex VARCHAR(75) null,
	emailEvent VARCHAR(75) null,
	smsEvent VARCHAR(75) null,
	failureReason VARCHAR(75) null
);

create table emailrule (
	companyId LONG,
	ruleIndex LONG not null primary key,
	ruleName VARCHAR(75) null,
	run VARCHAR(75) null,
	runSchedule VARCHAR(75) null,
	runScheduleDescription VARCHAR(75) null,
	emailEventName VARCHAR(75) null,
	smsEventName VARCHAR(75) null,
	deliveryReports VARCHAR(75) null,
	sendDeliveryReportTo VARCHAR(75) null,
	successfulEmails VARCHAR(75) null,
	toSqlStatement VARCHAR(75) null,
	templateIndex LONG,
	isDisabled INTEGER,
	startDate DATE null
);

create table event (
	eventIndex LONG not null primary key,
	companyId LONG,
	eventname VARCHAR(75) null,
	eventtype INTEGER,
	subject VARCHAR(75) null,
	contents VARCHAR(75) null,
	sentfrom VARCHAR(75) null,
	beforesc VARCHAR(75) null,
	aftersc VARCHAR(75) null,
	custom1 VARCHAR(75) null,
	custom2 VARCHAR(75) null,
	custom3 VARCHAR(75) null,
	custom4 VARCHAR(75) null,
	isUpdatableByCustomer BOOLEAN,
	displayName VARCHAR(75) null,
	eventCategory INTEGER
);

create table eventtype (
	companyId LONG,
	eventtypeid INTEGER not null primary key,
	classname VARCHAR(75) null,
	typename VARCHAR(75) null,
	htmlcontents VARCHAR(75) null,
	fieldconfig VARCHAR(75) null
);

create table eventvariables (
	companyId LONG,
	variableName VARCHAR(75) not null primary key,
	executeScript VARCHAR(75) null
);

create table notificationlogs (
	companyId LONG,
	notificationLogId LONG not null primary key,
	notificationId LONG,
	createdDate DATE null,
	processDate DATE null,
	responseCode INTEGER,
	responseString VARCHAR(75) null,
	currentRetryCount INTEGER,
	Contents VARCHAR(75) null,
	EventName VARCHAR(75) null,
	EventTypeIndex LONG,
	TimeToLive LONG,
	Sync BOOLEAN,
	SerializedObj VARCHAR(75) null
);

create table notifications (
	companyId LONG,
	notificationId LONG not null primary key,
	contents VARCHAR(75) null,
	createdDate DATE null,
	lastProcessDate DATE null,
	responseCode INTEGER,
	responseString VARCHAR(75) null,
	retryCount INTEGER,
	timetolive LONG,
	sync BOOLEAN,
	eventName VARCHAR(75) null,
	eventTypeIndex LONG,
	serializedObj VARCHAR(75) null
);

create table smppconfigurations (
	companyId LONG,
	recid INTEGER not null primary key,
	host VARCHAR(75) null,
	port VARCHAR(75) null,
	systemtype VARCHAR(75) null,
	typeofnumberbind VARCHAR(75) null,
	planindicatorbind VARCHAR(75) null,
	servicetype VARCHAR(75) null,
	typeofnumberdest VARCHAR(75) null,
	planindicatordest VARCHAR(75) null,
	esmclass VARCHAR(75) null,
	typeofnumbersource VARCHAR(75) null,
	planindicatorsource VARCHAR(75) null,
	sourceaddress VARCHAR(75) null,
	systemid VARCHAR(75) null,
	password_ VARCHAR(75) null
);