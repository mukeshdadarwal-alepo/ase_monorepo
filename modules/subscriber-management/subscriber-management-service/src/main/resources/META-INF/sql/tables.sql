create table BillingAllowancePromotion (
	PromotionIndex LONG not null primary key,
	SubscriberIndex LONG,
	OfferId VARCHAR(75) null,
	PromotionDate DATE null,
	promotionApplied BOOLEAN,
	promotionappliedDate DATE null,
	retryCount INTEGER
);

create table QustomQuery (
	queryId LONG not null primary key
);

create table ServiceStatusHistory (
	serviceStatusHistoryIndex LONG not null primary key,
	subscriberIndex LONG,
	serviceTransactionIndex LONG,
	oldStatus INTEGER,
	newStatus INTEGER,
	eventDate DATE null,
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

create table SubscriberOTPLog (
	logIndex LONG not null primary key,
	subscriberIndex LONG,
	emailOrMobile VARCHAR(75) null,
	eventDate DATE null,
	expiryDate DATE null,
	resendAttempts INTEGER,
	invalidAttempts INTEGER
);

create table airtimeTransferHistory (
	historyIndex LONG not null primary key,
	transferFrom VARCHAR(75) null,
	transferTo VARCHAR(75) null,
	banktypeIndex LONG,
	balanceTransferred DOUBLE,
	transactionDate DATE null,
	remark VARCHAR(75) null,
	comments VARCHAR(75) null,
	performedBy VARCHAR(75) null,
	transferfee DOUBLE,
	transfertype INTEGER,
	senderOldBalance VARCHAR(75) null,
	senderNewBalance VARCHAR(75) null,
	receiverOldBalance VARCHAR(75) null,
	receiverNewBalance VARCHAR(75) null,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	CustomDateField1 DATE null,
	CustomDateField2 DATE null,
	CustomDateField3 DATE null,
	CustomDateField4 DATE null,
	CustomDateField5 DATE null,
	CustomNumField1 LONG,
	CustomNumField2 LONG,
	CustomNumField3 LONG,
	CustomNumField4 LONG,
	CustomNumField5 LONG
);

create table bankinstances (
	bankInstanceIndex LONG not null primary key,
	subscriptionIndex LONG,
	BankTypeIndex LONG,
	crmSystemId VARCHAR(75) null,
	balance DOUBLE,
	accumulatedUsage DOUBLE,
	startDate DATE null,
	validityDate DATE null,
	AssociatedServices VARCHAR(75) null,
	CreditLimit DOUBLE,
	creditLine DOUBLE,
	isUnlimitedBank INTEGER,
	subscriptionIdentifierIndex LONG,
	features VARCHAR(75) null,
	previousBalance DOUBLE,
	recurringBalance DOUBLE,
	reservedUnits DOUBLE
);

create table billTestTarget (
	billTestTargetIndex LONG not null primary key,
	billTestTargetName VARCHAR(75) null,
	billTestTargetDescription VARCHAR(75) null,
	createdDate DATE null,
	createdBy VARCHAR(75) null,
	updatedDate DATE null,
	updatedBy VARCHAR(75) null,
	customfield1 VARCHAR(75) null,
	customfield2 VARCHAR(75) null,
	customfield3 VARCHAR(75) null,
	customfield4 VARCHAR(75) null,
	customfield5 VARCHAR(75) null,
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

create table billtestusers (
	id LONG not null primary key,
	billTestTargetIndex LONG,
	userIndex LONG,
	customfield1 VARCHAR(75) null,
	customfield2 VARCHAR(75) null,
	customfield3 VARCHAR(75) null,
	customfield4 VARCHAR(75) null,
	customfield5 VARCHAR(75) null,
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

create table blogs (
	BlogIndex LONG not null primary key,
	CNF1 LONG,
	CNF2 INTEGER,
	CNF3 LONG,
	CNF4 INTEGER,
	CNF5 LONG,
	DF1 DATE null,
	DF2 DATE null,
	DF3 DATE null,
	DF4 DATE null,
	DF5 DATE null,
	CF1 VARCHAR(75) null,
	CF2 VARCHAR(75) null,
	CF3 VARCHAR(75) null,
	CF4 VARCHAR(75) null,
	CF5 VARCHAR(75) null,
	CF6 VARCHAR(75) null,
	CF7 VARCHAR(75) null,
	CF8 VARCHAR(75) null,
	CF9 VARCHAR(75) null,
	CF10 VARCHAR(75) null,
	CF11 VARCHAR(75) null,
	CF12 VARCHAR(75) null,
	CF13 VARCHAR(75) null,
	CF14 VARCHAR(75) null,
	CF15 VARCHAR(75) null
);

create table chatbotlogs (
	chatbotlogindex LONG not null primary key,
	subscriberid VARCHAR(75) null,
	subscriberindex LONG,
	operationname VARCHAR(75) null,
	timestamp DATE null,
	transactionid VARCHAR(75) null,
	status INTEGER
);

create table creditLineStatements (
	StatementIndex LONG not null primary key,
	BankInstanceIndex LONG,
	SubscriberIndex LONG,
	creditLine DOUBLE,
	performedBy VARCHAR(75) null,
	TransactionDate DATE null,
	ExpiryDate DATE null,
	TransactionId VARCHAR(75) null,
	Charge DOUBLE,
	Reset BOOLEAN,
	ResetBy VARCHAR(75) null,
	feeRecovered BOOLEAN,
	ChargeToRecover DOUBLE
);

create table creditTransferHistory (
	historyIndex LONG not null primary key,
	sourceSubscriberIndex LONG,
	destSubscriberIndex LONG,
	transferFee DOUBLE,
	dataAllowance DOUBLE,
	bankTypeIndex LONG,
	balanceTransferred DOUBLE,
	transactionDate DATE null,
	remark VARCHAR(75) null,
	comments VARCHAR(75) null,
	gifterSubscriptionIdentifier VARCHAR(75) null,
	gifteeSubscriptionIdentifier VARCHAR(75) null
);

create table customerpasswordpolicy (
	policyindex LONG not null primary key,
	pattern VARCHAR(75) null,
	uniquepasswordcount INTEGER,
	validity INTEGER,
	validityunit INTEGER,
	lockout BOOLEAN,
	retryattempts INTEGER,
	lockoutduration INTEGER,
	lockoutdurationunit INTEGER,
	notificationenabled BOOLEAN,
	notificationperiod INTEGER,
	notificationperiodunit INTEGER
);

create table customerviewhistorytabs (
	tabIndex LONG not null primary key,
	tabName VARCHAR(75) null,
	portletId VARCHAR(75) null,
	cmd VARCHAR(75) null
);

create table customerviewtabs (
	tabIndex LONG not null primary key,
	tabName VARCHAR(75) null,
	portletId VARCHAR(75) null,
	cmd VARCHAR(75) null
);

create table dunningnotificationlogs (
	notificationLogIndex LONG not null primary key,
	userIndex INTEGER,
	hotLineStatus INTEGER,
	timeStamp DATE null,
	isAcknowledged INTEGER
);

create table financialTransactions (
	financialTransactionIndex LONG not null primary key,
	createDate DATE null,
	userIndex LONG,
	operationEventIndex LONG,
	balance DOUBLE,
	totalinpreferredcurrency DOUBLE,
	transType LONG,
	reference LONG,
	total DOUBLE,
	remark VARCHAR(75) null,
	performedBy VARCHAR(75) null,
	customInfo1 VARCHAR(75) null,
	customInfo2 VARCHAR(75) null,
	customInfo3 VARCHAR(75) null,
	customInfo4 VARCHAR(75) null,
	customInfo5 VARCHAR(75) null,
	customNumField1 LONG,
	customNumField2 LONG,
	customNumField3 LONG,
	customNumField4 LONG,
	customNumField5 LONG,
	customDate1 DATE null,
	customDate2 DATE null,
	customDate3 DATE null,
	customDate4 DATE null,
	customDate5 DATE null,
	Status INTEGER,
	LastUpdateDate DATE null
);

create table freezeRequests (
	FreezeRequestIndex LONG not null primary key,
	SubscriberIndex LONG,
	FreezeRequestDate DATE null,
	StartFreezeDate DATE null,
	EndFreezeDate DATE null,
	UnFreezeRequestDate DATE null,
	Status INTEGER,
	ProcessingFee DOUBLE,
	operationComments VARCHAR(75) null,
	unFreezeComments VARCHAR(75) null,
	ResponseCode VARCHAR(75) null,
	ResponseMessage VARCHAR(75) null
);

create table manualPromotion (
	ManualPromotionIndex LONG not null primary key,
	UserIndex INTEGER,
	PromotionalOfferIndex INTEGER,
	OfferGivenBy INTEGER,
	OfferGivenDate DATE null
);

create table passwordhistory (
	passwordHistoryIndex LONG not null primary key,
	subscriberIndex LONG,
	password VARCHAR(75) null,
	updatedTimeStamp DATE null
);

create table pinhistory (
	pinhistoryindex LONG not null primary key,
	subscriberindex LONG,
	pin VARCHAR(75) null,
	updatedtimestamp DATE null
);

create table qrcode (
	QrCodeIndex LONG not null primary key,
	GenerateDate DATE null,
	ExpiryDate DATE null,
	SentTime DATE null,
	Status INTEGER,
	QrCodeString VARCHAR(75) null,
	SubscriberIndex LONG,
	Entity VARCHAR(75) null,
	EntityIndex LONG
);

create table qrcodehistory (
	QrCodeHistoryIndex LONG not null primary key,
	HistoryDate DATE null,
	QrCodeIndex LONG,
	GenerateDate DATE null,
	ExpiryDate DATE null,
	SentTime DATE null,
	Status INTEGER,
	QrCodeString VARCHAR(75) null,
	SubscriberIndex LONG,
	Entity VARCHAR(75) null,
	EntityIndex LONG
);

create table recurringgifttransfer (
	recurringGiftTransferIndex LONG not null primary key,
	GifterSubscriptionIdentifier VARCHAR(75) null,
	gifterSubscriberIndex LONG,
	gifteeSubscriptionIdentifier VARCHAR(75) null,
	gifteeSubscriberIndex LONG,
	bankTypeIndex LONG,
	amountToTransfer LONG,
	unit VARCHAR(75) null,
	transactionDate DATE null,
	Custominfo1 VARCHAR(75) null,
	Custominfo2 VARCHAR(75) null,
	accType VARCHAR(75) null,
	comments VARCHAR(75) null
);

create table refillhistoryallowance (
	refillhistoryallowanceindex LONG not null primary key,
	refillhistoryindex LONG,
	allowances VARCHAR(75) null,
	validity DATE null,
	banktypeindex LONG
);

create table refillhistorylog (
	refillhistoryindex LONG not null primary key,
	pcofferid VARCHAR(75) null,
	offercost DOUBLE,
	eventlogIndex LONG,
	refilldate DATE null,
	userindex LONG,
	userid VARCHAR(75) null,
	subscriptionidentifier VARCHAR(75) null,
	affiliateindex LONG,
	dispatchorderdetailindex LONG,
	performedby VARCHAR(75) null,
	sources VARCHAR(75) null,
	remark VARCHAR(75) null
);

create table rewardPointsStatement (
	historyIndex LONG not null primary key,
	subscriberIndex LONG,
	transactionValue LONG,
	transactionType VARCHAR(75) null,
	operationsEventIndex LONG,
	offerName VARCHAR(75) null,
	transactionDate DATE null,
	expiryDate DATE null,
	performedBy VARCHAR(75) null,
	comments VARCHAR(75) null,
	PaymentNumber LONG
);

create table serviceTransactionBankMapping (
	serviceTransactionBankIndex LONG not null primary key,
	serviceTransactionIndex LONG,
	bankInstanceIndex LONG
);

create table servicestransactions (
	ServiceTransactionIndex LONG not null primary key,
	ServiceIndex INTEGER,
	userIndex LONG,
	ServicePurchaseDate DATE null,
	ServiceActivationDate DATE null,
	StartDate DATE null,
	EndDate DATE null,
	InputData1 VARCHAR(75) null,
	InputData2 VARCHAR(75) null,
	InputData3 VARCHAR(75) null,
	InputData4 VARCHAR(75) null,
	InputData5 VARCHAR(75) null,
	InputData6 VARCHAR(75) null,
	InputData7 VARCHAR(75) null,
	InputData8 VARCHAR(75) null,
	InputData9 VARCHAR(75) null,
	InputData10 VARCHAR(75) null,
	ProvisioningStatus INTEGER,
	State INTEGER,
	ServiceBillState INTEGER,
	ServiceCycleCount INTEGER,
	AlertsCount INTEGER,
	ServiceOptionIndex INTEGER,
	inputData11 VARCHAR(75) null,
	InputData12 VARCHAR(75) null,
	InputData13 VARCHAR(75) null,
	InputData14 VARCHAR(75) null,
	InputData15 VARCHAR(75) null,
	InputData16 VARCHAR(75) null,
	InputData17 VARCHAR(75) null,
	InputData18 VARCHAR(75) null,
	InputData19 VARCHAR(75) null,
	InputData20 VARCHAR(75) null,
	InputData21 VARCHAR(75) null,
	InputData22 VARCHAR(75) null,
	InputData23 VARCHAR(75) null,
	InputData24 VARCHAR(75) null,
	InputData25 VARCHAR(75) null,
	InputData26 VARCHAR(75) null,
	InputData27 VARCHAR(75) null,
	InputData28 VARCHAR(75) null,
	InputData29 VARCHAR(75) null,
	InputData30 VARCHAR(75) null,
	PlanIndex LONG,
	ServiceTokens VARCHAR(75) null,
	RatingTokens VARCHAR(75) null,
	PriorityTokens VARCHAR(75) null,
	SuspendDate DATE null,
	barringStatus INTEGER,
	lastHistoryIndex LONG,
	Deposit VARCHAR(75) null,
	DepositWaiverAmount VARCHAR(75) null,
	subscriptionIdentifierIndex LONG,
	SetupFeeWaiverAmount VARCHAR(75) null,
	Item VARCHAR(75) null,
	renewalOptions INTEGER,
	billingActionPerformed INTEGER,
	LastModify DATE null,
	SubscriptionIndex INTEGER,
	ProrateCoefficient DOUBLE
);

create table servicestransupdatehistory (
	historyIndex LONG not null primary key,
	ServiceTransactionIndex LONG,
	ServiceIndex INTEGER,
	userIndex LONG,
	ServicePurchaseDate DATE null,
	ServiceActivationDate DATE null,
	StartDate DATE null,
	EndDate DATE null,
	InputData1 VARCHAR(75) null,
	InputData2 VARCHAR(75) null,
	InputData3 VARCHAR(75) null,
	InputData4 VARCHAR(75) null,
	InputData5 VARCHAR(75) null,
	InputData6 VARCHAR(75) null,
	InputData7 VARCHAR(75) null,
	InputData8 VARCHAR(75) null,
	InputData9 VARCHAR(75) null,
	InputData10 VARCHAR(75) null,
	ProvisioningStatus INTEGER,
	State INTEGER,
	ServiceCycleCount INTEGER,
	AlertsCount INTEGER,
	ServiceOptionIndex INTEGER,
	inputData11 VARCHAR(75) null,
	InputData12 VARCHAR(75) null,
	InputData13 VARCHAR(75) null,
	InputData14 VARCHAR(75) null,
	InputData15 VARCHAR(75) null,
	InputData16 VARCHAR(75) null,
	InputData17 VARCHAR(75) null,
	InputData18 VARCHAR(75) null,
	InputData19 VARCHAR(75) null,
	InputData20 VARCHAR(75) null,
	InputData21 VARCHAR(75) null,
	InputData22 VARCHAR(75) null,
	InputData23 VARCHAR(75) null,
	InputData24 VARCHAR(75) null,
	InputData25 VARCHAR(75) null,
	InputData26 VARCHAR(75) null,
	InputData27 VARCHAR(75) null,
	InputData28 VARCHAR(75) null,
	InputData29 VARCHAR(75) null,
	InputData30 VARCHAR(75) null,
	PlanIndex LONG,
	ServiceTokens VARCHAR(75) null,
	RatingTokens VARCHAR(75) null,
	PriorityTokens VARCHAR(75) null,
	SuspendDate DATE null,
	barringStatus INTEGER,
	Deposit VARCHAR(75) null,
	DepositWaiverAmount VARCHAR(75) null,
	subscriptionIdentifierIndex LONG,
	SetupFeeWaiverAmount VARCHAR(75) null,
	billingActionPerformed INTEGER,
	LastModify DATE null,
	SubscriptionIndex INTEGER,
	LasthistoryIndex INTEGER
);

create table smdprequestlogs (
	smdpRequestLogIndex LONG not null primary key,
	subscriberid VARCHAR(75) null,
	subscriberindex LONG,
	operationname VARCHAR(75) null,
	apiName VARCHAR(75) null,
	timestamp DATE null,
	transactionid VARCHAR(75) null,
	status INTEGER,
	request VARCHAR(75) null,
	response VARCHAR(75) null,
	retryCount INTEGER
);

create table subscriberRewardPoints (
	rewardPointIndex LONG not null primary key,
	userIndex LONG,
	earnedDate DATE null,
	expiryDate DATE null,
	rewardPoint LONG,
	expired BOOLEAN
);

create table subscriberrewardpointhistory (
	rewardpointhistoryindex LONG not null primary key,
	userindex LONG,
	serviceoptionindex LONG,
	pcoffername VARCHAR(75) null,
	operationcode VARCHAR(75) null,
	rewardpoints LONG
);

create table subscriptionIdentifier (
	subscriptionIdentifierIndex LONG not null primary key,
	subscriberIndex LONG,
	identifierKey VARCHAR(75) null,
	identifierValue VARCHAR(75) null,
	subscriptionType VARCHAR(75) null
);

create table userNotificationPreferences (
	eventName VARCHAR(75) not null,
	USERINDEX LONG not null,
	primary key (eventName, USERINDEX)
);

create table userPromotion (
	UserPromotionIndex LONG not null primary key,
	UserIndex INTEGER,
	PromotionOfferedDate DATE null,
	PromotionalOfferIndex INTEGER,
	Priority INTEGER,
	Purchased INTEGER
);

create table userbanklog (
	UserBanklogIndex LONG not null primary key,
	CreateDate DATE null,
	UserIndex INTEGER,
	Type INTEGER,
	Creator INTEGER,
	Remark VARCHAR(75) null,
	BankTypeIndex INTEGER,
	TransactionValue DOUBLE,
	OperationsEventIndex DOUBLE
);

create table userdetails (
	UserIndex LONG not null primary key,
	Firstname VARCHAR(75) null,
	MiddleName VARCHAR(75) null,
	LastName VARCHAR(75) null,
	Company VARCHAR(75) null,
	Address1 VARCHAR(75) null,
	Address2 VARCHAR(75) null,
	City VARCHAR(75) null,
	State VARCHAR(75) null,
	Country LONG,
	Zip VARCHAR(75) null,
	ShippingAddress1 VARCHAR(75) null,
	ShippingAddress2 VARCHAR(75) null,
	ShippingCity VARCHAR(75) null,
	ShippingState VARCHAR(75) null,
	ShippingCountry VARCHAR(75) null,
	ShippingZip VARCHAR(75) null,
	PhoneHome VARCHAR(75) null,
	PhoneWork VARCHAR(75) null,
	PhoneFax VARCHAR(75) null,
	Email VARCHAR(75) null,
	CreateDate DATE null,
	LastModify DATE null,
	NewUser INTEGER,
	TaxType INTEGER,
	CreditCardType INTEGER,
	CreditCardNumber VARCHAR(75) null,
	CCEncryptionMethod INTEGER,
	CreditExpiration INTEGER,
	CreditHolderName VARCHAR(75) null,
	CreditHolderAddress VARCHAR(75) null,
	CreditHolderCity VARCHAR(75) null,
	CreditHolderState VARCHAR(75) null,
	CreditHolderCountry VARCHAR(75) null,
	CreditHolderCityZip VARCHAR(75) null,
	CustomInfo1 VARCHAR(75) null,
	CustomInfo2 VARCHAR(75) null,
	CustomInfo3 VARCHAR(75) null,
	CustomInfo4 VARCHAR(75) null,
	CustomInfo5 VARCHAR(75) null,
	CustomInfo6 VARCHAR(75) null,
	CustomInfo7 VARCHAR(75) null,
	CustomInfo8 VARCHAR(75) null,
	CustomInfo9 VARCHAR(75) null,
	CustomInfo10 VARCHAR(75) null,
	CustomInfo11 VARCHAR(75) null,
	CustomInfo12 VARCHAR(75) null,
	CustomInfo13 VARCHAR(75) null,
	CustomInfo14 VARCHAR(75) null,
	CustomInfo15 VARCHAR(75) null,
	CustomInfo16 VARCHAR(75) null,
	CustomInfo17 VARCHAR(75) null,
	CustomInfo18 VARCHAR(75) null,
	CustomInfo19 VARCHAR(75) null,
	CustomInfo20 VARCHAR(75) null,
	CustomInfo21 VARCHAR(75) null,
	CustomInfo22 VARCHAR(75) null,
	CustomInfo23 VARCHAR(75) null,
	CustomInfo24 VARCHAR(75) null,
	CustomInfo25 VARCHAR(75) null,
	CustomInfo26 VARCHAR(75) null,
	CustomInfo27 VARCHAR(75) null,
	CustomInfo28 VARCHAR(75) null,
	CustomInfo29 VARCHAR(75) null,
	CustomInfo30 VARCHAR(75) null,
	Comments VARCHAR(75) null,
	OnExpireAction INTEGER,
	NewUserBill INTEGER,
	MbrUserindex INTEGER,
	IsMbr BOOLEAN,
	AffiliateIndex INTEGER,
	PaymentMethod INTEGER,
	BankName VARCHAR(75) null,
	BankAddress VARCHAR(75) null,
	BankAccountName VARCHAR(75) null,
	BankAccountNumber VARCHAR(75) null,
	TransferCurrencyType VARCHAR(75) null,
	NewPlanIndex INTEGER,
	Language VARCHAR(75) null,
	PreferredCurrency VARCHAR(75) null,
	UserCategory VARCHAR(75) null,
	UserIdentificationNo VARCHAR(75) null,
	Mobile VARCHAR(75) null,
	SecurityQuestion VARCHAR(75) null,
	SecurityAnswer VARCHAR(75) null,
	FaxHome VARCHAR(75) null,
	Salutation VARCHAR(75) null,
	DateOfBirth DATE null,
	Gender INTEGER,
	userFieldsUpdateFor VARCHAR(75) null,
	lastselfcarelogin DATE null,
	paymentResponsible BOOLEAN,
	lastRenewalDate DATE null,
	customDate1 DATE null,
	customDate2 DATE null,
	customDate3 DATE null,
	customDate4 DATE null,
	customDate5 DATE null,
	InvoicePreference LONG,
	tags VARCHAR(75) null,
	UserSubCategory VARCHAR(75) null
);

create table userdocuments (
	DocumentIndex LONG not null primary key,
	Document VARCHAR(75) null,
	DocumentType VARCHAR(75) null,
	Description VARCHAR(75) null,
	VerifiedBy VARCHAR(75) null,
	FilePath VARCHAR(75) null,
	ContentType VARCHAR(75) null,
	ContentLength LONG,
	VerificationStatus VARCHAR(75) null,
	FileName VARCHAR(75) null,
	SubscriberIndex LONG,
	CreatedDate DATE null,
	LastModifiedDate DATE null,
	createdBy LONG,
	lastUpdatedBy LONG,
	isAffiliateDocument BOOLEAN
);

create table userhierarchy (
	subscriberindex LONG not null primary key,
	subscriberid VARCHAR(75) null,
	subscribername VARCHAR(75) null,
	parentsubscriberindex LONG,
	rootuserindex LONG,
	isroot INTEGER,
	isparent INTEGER,
	level INTEGER
);

create table users (
	UserIndex LONG not null primary key,
	UserId VARCHAR(75) null,
	Location VARCHAR(75) null,
	Password VARCHAR(75) null,
	ExpiryDate DATE null,
	StartDate DATE null,
	SuspendDate DATE null,
	UserActive BOOLEAN,
	BillingPolicyIndex LONG,
	UserPaymentBalance DOUBLE,
	Lockout BOOLEAN,
	LockoutTime DATE null,
	LockoutCount INTEGER,
	GracePeriodExpiration DATE null,
	GracePeriodDays INTEGER,
	ReferralCount INTEGER,
	ReferredByUserIndex INTEGER,
	BillingCycle INTEGER,
	PlanIndex LONG,
	DepositPaid DOUBLE,
	OldPlanIndex LONG,
	PasswordEncryptionMethod INTEGER,
	enableSelfCare BOOLEAN,
	forceChangePassword BOOLEAN,
	itemizedBill BOOLEAN,
	BarringStatus INTEGER,
	SuspensionEndDate DATE null,
	Usertokens VARCHAR(75) null,
	HotLineStatus INTEGER,
	DunningActionStatus INTEGER,
	BalanceTriggerThresholdsDn VARCHAR(75) null,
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
	CustomNumField1 DOUBLE,
	CustomNumField2 DOUBLE,
	CustomNumField3 DOUBLE,
	CustomNumField4 DOUBLE,
	CustomNumField5 DOUBLE,
	LastModify DATE null,
	FirstLogon DATE null,
	LastLoginTime DATE null,
	RatingTokens VARCHAR(75) null,
	DiscountPolicyIndex VARCHAR(75) null,
	AccountStatus INTEGER,
	AccountStatusDate DATE null,
	FirstActivationDate DATE null,
	ProrateCoefficient DOUBLE,
	MaxDebt LONG,
	PaymentType INTEGER,
	LockOutReason VARCHAR(75) null,
	ContractIndex LONG,
	PurchaseContractDate DATE null,
	pin VARCHAR(75) null,
	deviceToken VARCHAR(75) null,
	PushNotificationToken VARCHAR(75) null,
	MauticId LONG,
	ReferralBonusNotification INTEGER,
	AutoTopup INTEGER,
	AutoTopAssociatedServiceOption VARCHAR(75) null,
	FrequencyPeriod INTEGER,
	Frequency INTEGER,
	NextUpcomingTopupDate DATE null,
	isAffiliate BOOLEAN,
	CustomDate1 DATE null,
	CustomDate2 DATE null,
	ReferralDiscountProcessed INTEGER
);