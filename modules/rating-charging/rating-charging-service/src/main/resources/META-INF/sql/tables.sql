create table ChargeableEvent (
	ChargeableEventIndex LONG not null primary key,
	EventName VARCHAR(75) null,
	ApplicationInterface INTEGER,
	EventDescription VARCHAR(75) null,
	isActive BOOLEAN,
	Command INTEGER,
	Priority INTEGER,
	Service INTEGER,
	MessageType VARCHAR(75) null,
	MessageClass VARCHAR(75) null,
	Direction VARCHAR(75) null,
	DestCategory VARCHAR(75) null,
	SubscriberLocation VARCHAR(75) null,
	ChargingEventLabel VARCHAR(75) null,
	ConfiguredRequest VARCHAR(75) null,
	GeneratedRequestScript VARCHAR(75) null,
	GeneratedScriptHash INTEGER,
	ModifiedRequestScript VARCHAR(75) null,
	RequestLuaUpdatedOn DATE null,
	RequestLuaUpdatedby INTEGER,
	CreatedOn DATE null,
	CreatedBy INTEGER,
	LastUpdatedOn DATE null,
	LastUpdatedBy INTEGER
);

create table TieredTariff (
	TieredTariffIndex LONG not null primary key,
	TieredTariffPolicyIndex INTEGER,
	TimeOnline INTEGER,
	Tier DOUBLE,
	TierUnit INTEGER,
	RatePlanIndex INTEGER,
	FixedCharge DOUBLE,
	BankForFixedCharge INTEGER
);

create table TieredTariffPolicy (
	TieredTariffPolicyIndex LONG not null primary key,
	Name VARCHAR(75) null,
	Description VARCHAR(75) null,
	CountFreeTime INTEGER,
	accumulation INTEGER,
	NonAccumulated BOOLEAN,
	AffiliateIndex INTEGER,
	ServiceIdentifier INTEGER,
	RatingGroupidentifier INTEGER,
	IsActive INTEGER,
	UsageAccumulator VARCHAR(75) null,
	ServiceUnitType VARCHAR(75) null
);

create table accountinglog (
	AlepoEDRId VARCHAR(75) not null,
	ParentSessionId VARCHAR(75) null,
	NASIdentifier VARCHAR(75) null,
	NASPort INTEGER,
	AcctSessionId VARCHAR(75) null,
	AcctStatusType INTEGER,
	AcctTimeMark INTEGER not null,
	AcctDate DATE null,
	UserId VARCHAR(75) null,
	AcctAuthentic INTEGER,
	ISPService INTEGER,
	ServiceType INTEGER,
	FramedProtocol INTEGER,
	FramedCompression INTEGER,
	FramedAddress LONG,
	LoginService INTEGER,
	LoginHost INTEGER,
	AcctDelayTime INTEGER,
	AcctSessionTime INTEGER,
	AcctInputOctets DOUBLE,
	AcctOutputOctets DOUBLE,
	NASPortType INTEGER,
	AcctTerminateCause INTEGER,
	CallerId VARCHAR(75) null,
	CallLeg INTEGER,
	CalledStationId VARCHAR(75) null,
	OriginalUserId VARCHAR(75) null,
	AcctCharge DOUBLE,
	TimeCharged INTEGER,
	BytesCharged LONG,
	DollarBankDeducted DOUBLE,
	TimeBankDeducted INTEGER,
	KBBankDeducted INTEGER,
	userName VARCHAR(75) null,
	usageSectionCode INTEGER,
	SupplierId VARCHAR(75) null,
	BuyNumberPrefix VARCHAR(75) null,
	SellNumberPrefix VARCHAR(75) null,
	CallSuccess BOOLEAN,
	BuyCharge DOUBLE,
	eventTimestamp INTEGER,
	Rated INTEGER,
	TieredTariffName VARCHAR(75) null,
	LoggedByInterimPacket INTEGER,
	NASPortId VARCHAR(75) null,
	Authoritative INTEGER not null,
	PDFID VARCHAR(75) null,
	SDFID VARCHAR(75) null,
	CugId VARCHAR(75) null,
	VolumeQuotaLog INTEGER,
	NasLocation VARCHAR(75) null,
	AcctPacketsIn DOUBLE,
	AcctPacketsOut DOUBLE,
	acctMultiSessionId VARCHAR(75) null,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	CustomField6 VARCHAR(75) null,
	CustomField7 VARCHAR(75) null,
	CustomField8 VARCHAR(75) null,
	CustomField9 VARCHAR(75) null,
	CustomField10 VARCHAR(75) null,
	FramedInterfaceId VARCHAR(75) null,
	FramedIPv6Prefix VARCHAR(75) null,
	BankDeducted VARCHAR(75) null,
	SharedBankDeducted VARCHAR(75) null,
	Serviceidentifier INTEGER,
	Ratinggroupidentifier INTEGER,
	Rerated INTEGER,
	ApplicationId INTEGER,
	ConnectFee INTEGER,
	AcctTotalOctets LONG,
	ECI VARCHAR(75) null,
	OriginatingPartyAddress VARCHAR(75) null,
	DestinationPartyAddress VARCHAR(75) null,
	NumberPrefix VARCHAR(75) null,
	Chargelabel VARCHAR(75) null,
	primary key (AlepoEDRId, AcctTimeMark, Authoritative)
);

create table banktypes (
	bankTypeIndex LONG not null primary key,
	bankName VARCHAR(75) null,
	bankDescription VARCHAR(75) null,
	bankCategory INTEGER,
	ServiceUnitType VARCHAR(75) null,
	isActive INTEGER,
	isSharedBank BOOLEAN,
	creditLimitTokenLabel VARCHAR(75) null,
	usageMonitorKey VARCHAR(75) null,
	GLCodeForOverageUsage INTEGER,
	IsExternalBank INTEGER
);

create table cug (
	CugIndex LONG,
	CugId VARCHAR(75) not null primary key,
	RatingIdentifier VARCHAR(75) null,
	BillingGroupId INTEGER,
	CugDescription VARCHAR(75) null
);

create table cugmembers (
	CugId VARCHAR(75) not null,
	MsisdnNumber VARCHAR(75) not null,
	primary key (CugId, MsisdnNumber)
);

create table holidaypolicy (
	HolidayPolicyIndex LONG not null primary key,
	HolidayPolicyName VARCHAR(75) null,
	Description VARCHAR(75) null
);

create table messageattributes (
	messageAttributeIndex LONG not null primary key,
	applicationInterface VARCHAR(75) null,
	attributeName VARCHAR(75) null,
	attributeCode VARCHAR(75) null,
	attributeType VARCHAR(75) null,
	vendorId VARCHAR(75) null,
	parentAttributeId LONG,
	isParent BOOLEAN,
	formId INTEGER,
	valueInputControl INTEGER
);

create table plpmembers (
	SubscriptionIndex LONG not null,
	plpMember VARCHAR(75) null,
	ExpiryDate DATE null,
	ServiceTransactionIndex LONG not null,
	primary key (SubscriptionIndex, ServiceTransactionIndex)
);

create table publicholidays (
	PublicHolidayIndex LONG not null primary key,
	HolidayTitle VARCHAR(75) null,
	HolidayDate DATE null,
	HolidayPolicyIndex INTEGER
);

create table rateplan (
	RatePlanIndex LONG not null primary key,
	Name VARCHAR(75) null,
	RatingGroupIdentifier INTEGER,
	ServiceIdentifier INTEGER,
	ServiceUnitType VARCHAR(75) null,
	Quota DOUBLE,
	QuotaUnit INTEGER,
	QuotaThreshold DOUBLE,
	QuotaThresholdUnit INTEGER,
	RatingMethod INTEGER,
	IsActive INTEGER,
	Balanceexpiryaction INTEGER,
	RedirectAddressType INTEGER,
	RedirectAddress VARCHAR(75) null,
	RestrictionFilterRule VARCHAR(75) null,
	RestrictionFilterID VARCHAR(75) null,
	Description VARCHAR(75) null,
	AffiliateIndex INTEGER,
	ChargeChild BOOLEAN,
	ChargeParent BOOLEAN,
	TimeQuota INTEGER,
	TimeQuotaThreshold INTEGER,
	VolumeQuotaThreshold INTEGER,
	VolumeQuota INTEGER
);

create table rateplanperiod (
	RatePlanIndex INTEGER not null,
	DaysInWeek INTEGER not null,
	StartTime INTEGER not null,
	HolidayPolicyIndex INTEGER not null,
	MinuteRatio DOUBLE,
	TimeDeduct INTEGER,
	TransferRatio DOUBLE,
	TransferDeduct INTEGER,
	MaxSessLength INTEGER,
	ZoneRateID INTEGER,
	UsageSectionCode INTEGER,
	CheckForCredit BOOLEAN,
	MinuteRatioQuery VARCHAR(75) null,
	TransferRatioQuery VARCHAR(75) null,
	PolicyIndex LONG,
	bankDeduction VARCHAR(75) null,
	EndTime INTEGER,
	BankstoDeduct VARCHAR(75) null,
	RateDisplayUnit INTEGER,
	Rate DOUBLE,
	RateQuery VARCHAR(75) null,
	RateSpecifiedAS INTEGER,
	PulseUnit INTEGER,
	EnablePulseRating INTEGER,
	primary key (RatePlanIndex, DaysInWeek, StartTime, HolidayPolicyIndex)
);

create table ratereferencetables (
	RateReferenceTableIndex LONG not null primary key,
	ReferenceTableName VARCHAR(75) null,
	Description VARCHAR(75) null
);

create table sessions (
	sessionId VARCHAR(75) not null primary key,
	originHost VARCHAR(75) null,
	destinationHost VARCHAR(75) null,
	originRealm VARCHAR(75) null,
	framedIpAddress INTEGER,
	startDateTime DATE null,
	lastUpdateTime DATE null,
	policyName VARCHAR(75) null,
	subscriptionIndex LONG,
	destinationRealm VARCHAR(75) null,
	chargeLabel VARCHAR(75) null,
	acculumulatedBanks VARCHAR(75) null
);

create table subscriptions (
	subscriptionIndex LONG not null primary key,
	msisdn VARCHAR(75) null,
	imsi VARCHAR(75) null,
	sip_uri VARCHAR(75) null,
	user_nai VARCHAR(75) null,
	subscriberId VARCHAR(75) null,
	parentAccountId INTEGER,
	subscriptionCategory VARCHAR(75) null,
	subscriptionTokens VARCHAR(75) null,
	ratingTokens VARCHAR(75) null,
	priorityTokens VARCHAR(75) null,
	emailAddress VARCHAR(75) null,
	mobile VARCHAR(75) null,
	customField1 VARCHAR(75) null,
	customField2 VARCHAR(75) null,
	customField3 VARCHAR(75) null,
	customField4 VARCHAR(75) null,
	customField5 VARCHAR(75) null,
	customField6 VARCHAR(75) null,
	customField7 VARCHAR(75) null,
	customField8 VARCHAR(75) null,
	customField9 VARCHAR(75) null,
	customField10 VARCHAR(75) null,
	customNumField1 INTEGER,
	customNumField2 INTEGER,
	customNumField3 INTEGER,
	customNumField4 INTEGER,
	customNumField5 INTEGER,
	customNumField6 INTEGER,
	customNumField7 INTEGER,
	customNumField8 INTEGER,
	customNumField9 INTEGER,
	customNumField10 INTEGER,
	expiryDate DATE null,
	gracePeriodExpiration DATE null,
	startDate DATE null,
	barringStatus INTEGER,
	UPBCharge BOOLEAN
);

create table zoneratenames (
	ZoneRateID LONG not null primary key,
	ZoneRateName VARCHAR(75) null,
	ZoneRateDescription VARCHAR(75) null,
	AffiliateIndex INTEGER,
	IsRoute INTEGER
);

create table zonerates (
	ZoneRateID LONG not null,
	NumberPrefix VARCHAR(75) not null,
	ConnectFee DOUBLE,
	FirstUnitSec INTEGER,
	NextUnitSec INTEGER,
	PerMinFeeFirstUnit DOUBLE,
	PerMinFeeNextUnit DOUBLE,
	CountryCode VARCHAR(75) null,
	Area VARCHAR(75) null,
	RouteHints VARCHAR(75) null,
	BlockNumberPrefix BOOLEAN,
	TimeBillingMetaGroupIndex INTEGER,
	DestinationBanks VARCHAR(75) null,
	primary key (ZoneRateID, NumberPrefix)
);