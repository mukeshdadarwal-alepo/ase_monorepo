create table AffiliatePlans (
	companyId LONG,
	affiliatePlanIndex LONG not null primary key,
	affiliateIndex LONG,
	planIndex LONG
);

create table ChargePolicy (
	companyId LONG,
	chargePolicyIndex LONG not null primary key,
	chargeType INTEGER,
	chargePolicyName VARCHAR(75) null,
	chargePolicyDescription VARCHAR(75) null,
	active BOOLEAN,
	glcode INTEGER,
	charge DOUBLE,
	taxPolicy INTEGER,
	customField1 VARCHAR(75) null,
	customField2 VARCHAR(75) null,
	customField3 VARCHAR(75) null,
	customField4 VARCHAR(75) null,
	customField5 VARCHAR(75) null,
	customNumField1 LONG,
	customNumField2 LONG,
	customNumField3 LONG,
	customNumField4 LONG,
	customNumField5 LONG,
	customDate1 DATE null,
	customDate2 DATE null,
	customDate3 DATE null,
	customDate4 DATE null,
	customDate5 DATE null
);

create table LocationPlanMappings (
	companyId LONG,
	locationPlanMappingIndex LONG not null primary key,
	locationIndex LONG,
	planIndex LONG
);

create table ParameterMapping (
	companyId LONG,
	parameterMappingIndex LONG not null primary key,
	provisioningTargetIndex LONG,
	serviceParameterIndex LONG,
	targetParameterIndex LONG
);

create table ServiceAllowances (
	companyId LONG,
	ServiceAllowanceIndex LONG not null primary key,
	serviceOptionIndex LONG,
	bankTypeIndex LONG,
	isUnlimited BOOLEAN,
	creditValue LONG,
	creditLimit LONG,
	validity LONG,
	rollOverRule VARCHAR(75) null,
	rolloverpoliciesindex LONG
);

create table ServiceParameters (
	companyId LONG,
	serviceParameterIndex LONG not null primary key,
	serviceIndex INTEGER,
	serviceOptionIndex INTEGER,
	eventType INTEGER,
	parameterName VARCHAR(75) null,
	accessMode VARCHAR(75) null,
	defaultValue VARCHAR(75) null,
	inventoryTypeIndex INTEGER,
	actionLink VARCHAR(75) null,
	subscriptionColumn VARCHAR(75) null,
	serviceTransactionColumn VARCHAR(75) null,
	valueInputControl INTEGER,
	mapstoUsersColumn VARCHAR(75) null,
	displayOrder INTEGER,
	displayType INTEGER,
	validation VARCHAR(75) null,
	externalProcessor VARCHAR(75) null,
	storeValueIn VARCHAR(75) null,
	regex VARCHAR(75) null,
	isServiceIdentifier BOOLEAN,
	packageName VARCHAR(75) null
);

create table accountsswitchfees (
	companyId LONG,
	AccountsSwitchFeesIndex LONG not null primary key,
	OrigAccountIndex INTEGER,
	DestAccountIndex INTEGER,
	Charge DOUBLE,
	AdminImmediate BOOLEAN,
	AdminPeriodEnd BOOLEAN,
	UserImmediate BOOLEAN,
	UserPeriodEnd BOOLEAN,
	ServicesSetupFee BOOLEAN,
	SwitchGLCode INTEGER,
	ResetCycleCountonSwitch BOOLEAN,
	NoRefundOnSwitch BOOLEAN,
	carryOverBank BOOLEAN,
	AccountResetRemainBank INTEGER,
	CustomField1 VARCHAR(75) null,
	customField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	CustomNumField1 INTEGER,
	CustomNumField2 INTEGER,
	CustomNumField3 INTEGER,
	CustomNumField4 INTEGER,
	CustomNumField5 INTEGER
);

create table billingPolicies (
	companyId LONG,
	billingPolicyIndex LONG not null primary key,
	billingPolicyName VARCHAR(75) null,
	description VARCHAR(75) null,
	isWithdrawn BOOLEAN,
	billingThreshold INTEGER,
	cycleDuration INTEGER,
	cyclesBeforeInvoicing INTEGER,
	billingAction INTEGER,
	maxPaymentDebt LONG,
	isActive BOOLEAN,
	cycleDate INTEGER,
	isBillInAdvance BOOLEAN,
	prorateFirstPeriod BOOLEAN,
	billOnAnniversary BOOLEAN,
	isPrepaid BOOLEAN,
	taxPolicyIndex INTEGER,
	startOnFirstConnect BOOLEAN,
	gracePeriodDays INTEGER,
	discountPolicyIndexes VARCHAR(75) null,
	maxBalanceThenBill INTEGER,
	autoDeleteDays INTEGER,
	newAccountIndex INTEGER,
	invoiceTemplate VARCHAR(75) null,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	CustomNumField1 DOUBLE,
	CustomNumField2 DOUBLE,
	CustomNumField3 DOUBLE,
	CustomNumField4 DOUBLE,
	CustomNumField5 DOUBLE,
	CustomNumField6 LONG,
	CustomNumField7 LONG,
	CustomNumField8 LONG,
	CustomNumField9 LONG,
	CustomNumField10 LONG,
	customDate1 DATE null,
	customDate2 DATE null,
	customDate3 DATE null,
	customDate4 DATE null,
	customDate5 DATE null,
	FreezeAccountPolicyIndex LONG,
	RefundRecurringFee INTEGER
);

create table businessrules (
	companyId LONG,
	BusinessRuleIndex LONG not null primary key,
	RuleId VARCHAR(75) null,
	RuleName VARCHAR(75) null,
	RuleDescription VARCHAR(75) null,
	RuleCategory VARCHAR(75) null,
	AttributeName VARCHAR(75) null,
	Operator VARCHAR(75) null,
	Value VARCHAR(75) null,
	ValueType VARCHAR(75) null,
	RuleStatus VARCHAR(75) null,
	CreateDate DATE null,
	ModifiedDate DATE null
);

create table contract (
	companyId LONG,
	ContractIndex LONG not null primary key,
	Name VARCHAR(75) null,
	Description VARCHAR(75) null,
	Tenure INTEGER,
	AvailableFrom DATE null,
	WithdrawOn DATE null,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	CustomNumField1 DOUBLE,
	CustomNumField2 DOUBLE,
	CustomNumField3 DOUBLE,
	CustomNumField4 DOUBLE,
	CustomNumField5 DOUBLE,
	CustomNumField6 LONG,
	CustomNumField7 LONG,
	CustomNumField8 LONG,
	CustomNumField9 LONG,
	CustomNumField10 LONG,
	CustomDate1 DATE null,
	CustomDate2 DATE null,
	CustomDate3 DATE null,
	CustomDate4 DATE null,
	CustomDate5 DATE null
);

create table creditTransferLimits (
	companyId LONG,
	CREDITTRANSFERLIMITINDEX LONG not null primary key,
	CREDITTRANSFERPOLICYINDEX LONG,
	BANKTYPEINDEX LONG,
	LIMITTYPE INTEGER,
	MINIMUMTRANSACTIONVALUE DOUBLE,
	MAXIMUMTRANSACTIONVALUE DOUBLE,
	OFFERID VARCHAR(75) null,
	CUSTOMFIELD1 VARCHAR(75) null,
	CUSTOMFIELD2 VARCHAR(75) null,
	CUSTOMFIELD3 VARCHAR(75) null,
	CUSTOMFIELD4 VARCHAR(75) null,
	CUSTOMFIELD5 VARCHAR(75) null,
	CUSTOMNUMFIELD1 DOUBLE,
	CUSTOMNUMFIELD2 DOUBLE,
	CUSTOMNUMFIELD3 DOUBLE,
	CUSTOMNUMFIELD4 DOUBLE,
	CUSTOMNUMFIELD5 DOUBLE,
	CUSTOMDATE1 DATE null,
	CUSTOMDATE2 DATE null,
	CUSTOMDATE3 DATE null,
	CUSTOMDATE4 DATE null,
	CUSTOMDATE5 DATE null
);

create table creditTransferPolicy (
	companyId LONG,
	CreditTransferPolicyIndex LONG not null primary key,
	PolicyName VARCHAR(75) null,
	AllowedPlanIndex VARCHAR(75) null,
	DestPlanIndex VARCHAR(75) null,
	AllowedTransfer VARCHAR(75) null,
	DataCommissionUnit VARCHAR(75) null,
	chargeAmount DOUBLE,
	dataCommission DOUBLE,
	ChargeAmountType INTEGER,
	DataCommissionType INTEGER,
	startDate DATE null,
	endDate DATE null,
	Description VARCHAR(75) null
);

create table discountpolicies (
	companyId LONG,
	DiscountPolicyIndex LONG not null primary key,
	DiscountPolicyName VARCHAR(75) null,
	Active BOOLEAN,
	Description VARCHAR(75) null,
	ReferralCount INTEGER,
	PercentDiscount DOUBLE,
	FixedDiscount DOUBLE,
	minReferralRevenue INTEGER,
	creditGlCode INTEGER,
	PromotionOfferId VARCHAR(75) null,
	rule VARCHAR(75) null,
	ignoreInvoiceTotal BOOLEAN,
	type INTEGER,
	NoOfRentals INTEGER,
	OfferDetails VARCHAR(75) null,
	PRORATEFLATDISCOUNT BOOLEAN,
	priority INTEGER,
	cap DOUBLE,
	StartDate DATE null,
	EndDate DATE null
);

create table feesType (
	companyId LONG,
	FeeTypeIndex LONG not null primary key,
	Name VARCHAR(75) null,
	Description VARCHAR(75) null,
	GLCode INTEGER,
	FeeCategory INTEGER
);

create table freezeAccountPolicy (
	companyId LONG,
	FreezeAccountPolicyIndex LONG not null primary key,
	FreezeAccountPolicyName VARCHAR(75) null,
	Description VARCHAR(75) null,
	MaxFreezePeriod INTEGER,
	MinInterval INTEGER,
	MaxTimesInYear INTEGER,
	FixedFreezeFee DOUBLE,
	GlCodeForFixedFreezeFee INTEGER,
	Active BOOLEAN,
	FreezeFeePerBillingCycle DOUBLE,
	GlCodePerBillingCycle INTEGER
);

create table internetusageactivity (
	companyId LONG,
	ActivityID LONG not null primary key,
	ActivityGroup VARCHAR(75) null,
	ActivityName VARCHAR(75) null,
	ActivityUnitName VARCHAR(75) null,
	ActivityDescription VARCHAR(75) null,
	UsageCalcFactor INTEGER,
	CalcFactorDataUnit VARCHAR(75) null,
	UsageCalcFactorInBytes LONG,
	isActive BOOLEAN
);

create table locationMapping (
	companyId LONG,
	LocationMappingIndex LONG not null primary key,
	PortalId VARCHAR(75) null,
	StartIP INTEGER,
	EndIP INTEGER,
	AffiliateIndex LONG,
	IdentificationMethod VARCHAR(75) null,
	commision LONG,
	SSID VARCHAR(75) null,
	MacAddress VARCHAR(75) null,
	locationName VARCHAR(75) null,
	locationId VARCHAR(75) null,
	locationDescription VARCHAR(75) null,
	AccessControllerMAC VARCHAR(75) null,
	NASIndex INTEGER
);

create table packageadvisor (
	companyId LONG,
	PackageAdvisorID LONG not null primary key,
	PlanID INTEGER,
	MinUsageIndicator DOUBLE,
	MaxUsageIndicator DOUBLE,
	UsageIndicatorUnit VARCHAR(75) null,
	MinBandwidthIndicator INTEGER,
	MaxBandwidthIndicator INTEGER,
	BandwidthUnit VARCHAR(75) null,
	SuitablePlanPeriod VARCHAR(75) null
);

create table packageadvisoractivitylog (
	companyId LONG,
	PackageAdvisorActivityLogID LONG not null primary key,
	PackageAdvisorLogIndex LONG,
	ActivityName VARCHAR(75) null,
	ActivityUsageValue INTEGER,
	ActivityUsagePeriod VARCHAR(75) null
);

create table packageadvisorlog (
	companyId LONG,
	PackageAdvisorLogIndex LONG not null primary key,
	sessionID VARCHAR(75) null,
	UserID INTEGER,
	TotalUsage INTEGER,
	InputPlanPeriod VARCHAR(75) null,
	InputBillType VARCHAR(75) null,
	Timestamp DATE null,
	SuggestedPlanList VARCHAR(75) null
);

create table paymentPromotionPolicy (
	companyId LONG,
	PromotionIndex LONG not null primary key,
	PaymentMethod LONG,
	Description VARCHAR(75) null,
	AvailableFrom DATE null,
	AvailableUpto DATE null,
	PromotionType INTEGER,
	CreateDate DATE null
);

create table paymentPromotionPolicyDetail (
	companyId LONG,
	PromotionDetailIndex LONG not null primary key,
	PromotionIndex LONG,
	MinAmount DOUBLE,
	MaxAmount DOUBLE,
	Cashback DOUBLE,
	CashbackType INTEGER,
	RewardPoints INTEGER
);

create table planContractMapping (
	companyId LONG,
	PlanContractMappingIndex LONG not null primary key,
	PlanIndex LONG,
	ContractIndex LONG
);

create table planbusinessrulemappings (
	companyId LONG,
	PlanRuleMappingIndex LONG not null primary key,
	PlanIndex LONG,
	BusinessRuleIndex LONG,
	RuleCombinationLogic VARCHAR(75) null,
	Priority INTEGER,
	CreateDate DATE null
);

create table plans (
	companyId LONG,
	planIndex LONG not null primary key,
	planName VARCHAR(75) null,
	description VARCHAR(75) null,
	billingPolicyIndex LONG,
	active BOOLEAN,
	autoApprove BOOLEAN,
	customInfo1 VARCHAR(75) null,
	customInfo2 VARCHAR(75) null,
	customInfo3 VARCHAR(75) null,
	customInfo4 VARCHAR(75) null,
	allowedRoles VARCHAR(75) null,
	startDate DATE null,
	endDate DATE null,
	availableOnDays INTEGER
);

create table planserviceoptions (
	companyId LONG,
	planserviceoptionindex LONG not null primary key,
	serviceindex LONG,
	serviceoptionindex LONG,
	planindex LONG
);

create table productLocation (
	companyId LONG,
	productlocationindex LONG not null primary key,
	PlanIndex LONG,
	locationIndex INTEGER,
	affiliateIndex INTEGER,
	PPCardTemplateIndex LONG
);

create table promotionalOffer (
	companyId LONG,
	PromotionalOfferIndex LONG not null primary key,
	PromotionalOfferName VARCHAR(75) null,
	OfferDescription VARCHAR(75) null,
	OfferStartDate DATE null,
	OfferEndDate DATE null,
	SqlQuery VARCHAR(75) null,
	ImageName VARCHAR(75) null,
	Priority INTEGER,
	Products VARCHAR(75) null,
	PromotionType INTEGER
);

create table promotionalpolicy (
	companyId LONG,
	PromotionalPolicyIndex LONG not null primary key,
	Name VARCHAR(75) null,
	PromotionalRule VARCHAR(75) null,
	Action INTEGER,
	ActionData INTEGER,
	Description VARCHAR(75) null,
	PromotionalGLCode INTEGER
);

create table rewardPointPolicies (
	companyId LONG,
	RewardPointPolicyIndex LONG not null primary key,
	PlanIndex LONG,
	RewardPoints INTEGER,
	Amount DOUBLE
);

create table rolloverpolicies (
	companyId LONG,
	rolloverpolicyindex LONG not null primary key,
	rolloverpolicyname VARCHAR(75) null,
	description VARCHAR(75) null,
	bankcategory LONG,
	rolloveramounttype INTEGER,
	rolloveramount LONG,
	carryforwardrolloveramountinto INTEGER,
	rolloverbank LONG,
	maxbanklimit LONG,
	validfor LONG,
	carryforwardacrosscycles BOOLEAN
);

create table serviceOptionContractFees (
	companyId LONG,
	ServiceOptionContractFeeIndex LONG not null primary key,
	ServiceOptionIndex LONG,
	ContractIndex LONG,
	FeeTypeIndex LONG,
	FeeAmount DOUBLE
);

create table serviceOptionsFees (
	companyId LONG,
	ServiceOptionFeeIndex LONG not null primary key,
	ServiceOptionIndex LONG,
	FeeTypeIndex LONG,
	FeeType BOOLEAN,
	FeeAmount DOUBLE,
	ReferenceColumn VARCHAR(75) null,
	FeeMultiplier DOUBLE,
	FeeCategory INTEGER
);

create table serviceoptions (
	companyId LONG,
	ServiceOptionIndex LONG not null primary key,
	ServiceIndex INTEGER,
	Active BOOLEAN,
	AutoRenew BOOLEAN,
	PurchaseOption INTEGER,
	PurchaseCount INTEGER,
	RecurringFeeCycle INTEGER,
	ServiceOptionName VARCHAR(75) null,
	ServiceOptionDisplayName VARCHAR(75) null,
	ProvidesTokens VARCHAR(75) null,
	RequiredTokens VARCHAR(75) null,
	DisallowedTokens VARCHAR(75) null,
	validityDays INTEGER,
	validityHours INTEGER,
	expiresAfterCycles INTEGER,
	perpetual BOOLEAN,
	ratingTokens VARCHAR(75) null,
	Description VARCHAR(75) null,
	ReactivationAfterDays INTEGER,
	startDate DATE null,
	endDate DATE null,
	cancelAllowed BOOLEAN,
	cancelAllowedAfterDays INTEGER,
	BlockAllowed BOOLEAN,
	rewardPoint LONG,
	SetupFeeInstalmentPeriod INTEGER,
	TaxPolicyIndex INTEGER,
	currency VARCHAR(75) null,
	updateAllowed BOOLEAN,
	driveAccountValidity BOOLEAN,
	autoTopUp BOOLEAN,
	rewardPointsOnRenewal LONG,
	ISPLANLEVELTAXAPPLIED BOOLEAN,
	ISPLANLEVELDISCOUNTAPPLIED BOOLEAN,
	DISCOUNTPOLICYINDEXES VARCHAR(75) null,
	CommitmentPeriod INTEGER
);

create table services (
	companyId LONG,
	ServiceIndex LONG not null primary key,
	ServiceName VARCHAR(75) null,
	Description VARCHAR(75) null,
	ServiceType INTEGER,
	OnAddCommand VARCHAR(75) null,
	OnUpdateCommand VARCHAR(75) null,
	OnRemoveCommand VARCHAR(75) null,
	subscriptionType VARCHAR(75) null,
	ServiceDisplayName VARCHAR(75) null
);

create table tagsandtokens (
	companyId LONG,
	entity VARCHAR(75) not null,
	entityindex LONG not null,
	type INTEGER,
	tag_token VARCHAR(75) not null,
	primary key (entity, entityindex, tag_token)
);

create table taxtypes (
	companyId LONG,
	TaxTypeIndex LONG not null primary key,
	Name VARCHAR(75) null,
	State VARCHAR(75) null,
	Tax1Desc VARCHAR(75) null,
	Tax1Rate DOUBLE,
	Tax1ApplyState BOOLEAN,
	Tax2Desc VARCHAR(75) null,
	Tax2Rate DOUBLE,
	Tax2ApplyState BOOLEAN,
	Tax3Desc VARCHAR(75) null,
	Tax3Rate DOUBLE,
	Tax3ApplyState BOOLEAN,
	Tax1GLCode INTEGER,
	Tax2GLCode INTEGER,
	Tax3GLCode INTEGER,
	inclusive BOOLEAN,
	UseExternalTaxService BOOLEAN
);

create table taxtypesextended (
	companyId LONG,
	TAXTYPEEXTENDEDINDEX LONG not null primary key,
	TAXTYPEINDEX LONG,
	TAX4DESC VARCHAR(75) null,
	TAX4RATE DOUBLE,
	TAX4APPLYSTATE BOOLEAN,
	TAX4GLCODE INTEGER,
	TAX5DESC VARCHAR(75) null,
	TAX5RATE DOUBLE,
	TAX5APPLYSTATE BOOLEAN,
	TAX5GLCODE INTEGER,
	TAX6DESC VARCHAR(75) null,
	TAX6RATE DOUBLE,
	TAX6APPLYSTATE BOOLEAN,
	TAX6GLCODE INTEGER,
	TAX7DESC VARCHAR(75) null,
	TAX7RATE DOUBLE,
	TAX7APPLYSTATE BOOLEAN,
	TAX7GLCODE INTEGER,
	TAX8DESC VARCHAR(75) null,
	TAX8RATE DOUBLE,
	TAX8APPLYSTATE BOOLEAN,
	TAX8GLCODE INTEGER,
	TAX9DESC VARCHAR(75) null,
	TAX9RATE DOUBLE,
	TAX9APPLYSTATE BOOLEAN,
	TAX9GLCODE INTEGER,
	TAX10DESC VARCHAR(75) null,
	TAX10RATE DOUBLE,
	TAX10APPLYSTATE BOOLEAN,
	TAX10GLCODE INTEGER
);

create table usageactivityrange (
	companyId LONG,
	ActivityRangeID LONG not null primary key,
	ActivityID INTEGER,
	ActivityRangePeriod VARCHAR(75) null,
	LowUsageValue INTEGER,
	NormalUsageValue INTEGER,
	HeavyUsageValue INTEGER
);