create table CashRegisterAudit (
	auditIndex LONG not null primary key,
	cashRegisterId VARCHAR(75) null,
	remarks VARCHAR(75) null,
	openBalance DOUBLE,
	closeBalance DOUBLE,
	balanceDifference DOUBLE,
	updatedBy VARCHAR(75) null,
	closeTime DATE null,
	startDate DATE null,
	status INTEGER,
	isVerified BOOLEAN
);

create table CashRegisterLedger (
	ledgerIndex LONG not null primary key,
	cashRegisterIndex LONG,
	cashTendered DOUBLE,
	transactionValue DOUBLE,
	changeReturned DOUBLE,
	balance DOUBLE,
	transactionType VARCHAR(75) null,
	transactionBy VARCHAR(75) null,
	transactionDate DATE null,
	remarks VARCHAR(75) null,
	subscriberId VARCHAR(75) null,
	paymentMethod INTEGER,
	operation VARCHAR(75) null,
	reference INTEGER,
	adjustmentType VARCHAR(75) null,
	number VARCHAR(75) null
);

create table billingstatistics (
	billingstatisticsindex LONG not null primary key,
	actiondate DATE null,
	starttime DATE null,
	endtime DATE null,
	status VARCHAR(75) null,
	totalnoofuserspicked LONG,
	totalnoofusersprocessed LONG,
	noofusersbilledsuccessfully LONG,
	noofusersfailed LONG,
	noofinvoices LONG,
	duration LONG
);

create table bills (
	BillIndex LONG not null primary key,
	BillType INTEGER,
	UserIndex LONG,
	PaymentNumber INTEGER,
	BillStartDate DATE null,
	BillEndDate DATE null,
	CreateDate DATE null,
	Emailed BOOLEAN,
	Charged BOOLEAN,
	EmailedSessions BOOLEAN,
	Exported1 BOOLEAN,
	Exported2 BOOLEAN,
	PaymentBalance DOUBLE,
	Total DOUBLE,
	SubTotal DOUBLE,
	Exported3 INTEGER,
	DueDate DATE null,
	InvoicePath VARCHAR(75) null,
	PreferredCurrency VARCHAR(75) null,
	TotalForeignCurrencyCharge DOUBLE,
	ToForeignCurrencyExchRate DOUBLE,
	FromForeignCurrencyExchRate DOUBLE,
	ForeignCurrencyTotal DOUBLE,
	ForeignCurrencySubTotal DOUBLE,
	UnpaidAmount DOUBLE,
	PayBydate DATE null,
	SendForAllocation BOOLEAN,
	IsActive BOOLEAN,
	ReferenceBillIndex INTEGER,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	LastUpdateDate DATE null
);

create table billssections (
	BillSectionIndex LONG not null,
	BillIndex INTEGER not null,
	Type INTEGER,
	Charge DOUBLE,
	Info1 INTEGER,
	Info2 INTEGER,
	Info3 INTEGER,
	Remark VARCHAR(75) null,
	GLCode INTEGER,
	ForeignCurrencyCharge DOUBLE,
	CustomField1 VARCHAR(75) null,
	CustomField2 VARCHAR(75) null,
	CustomField3 VARCHAR(75) null,
	CustomField4 VARCHAR(75) null,
	CustomField5 VARCHAR(75) null,
	ServiceTransactionIndex LONG,
	primary key (BillSectionIndex, BillIndex)
);

create table cashRegister (
	cashRegisterIndex LONG not null primary key,
	cashRegisterId VARCHAR(75) null,
	description VARCHAR(75) null,
	currentBalance DOUBLE,
	affiliateIndex LONG,
	assignedTo VARCHAR(75) null,
	updatedBy VARCHAR(75) null,
	updatedDate DATE null,
	clockInOutTime DATE null,
	status INTEGER
);

create table currencyexchangerates (
	CurrencyRatesIndex LONG not null primary key,
	FromCurrencyName VARCHAR(75) null,
	ToCurrencyName VARCHAR(75) null,
	ExchangeRate DOUBLE,
	ImportDate DATE null
);

create table instalmentcharge (
	InstalmentChargeIndex LONG not null primary key,
	ServiceOptionIndex LONG,
	ServiceIndex LONG,
	Billed INTEGER,
	Charge DOUBLE,
	UserIndex LONG,
	ChargeDate DATE null,
	BillDate DATE null,
	ProductIndex LONG,
	ChargeType INTEGER
);

create table manualbilling (
	ManualBillingIndex LONG not null primary key,
	CreateDate DATE null,
	Type INTEGER,
	UserIndex LONG,
	Creator LONG,
	Charge DOUBLE,
	Remark VARCHAR(75) null,
	ChargeGLCode INTEGER,
	ChargePolicyIndex INTEGER,
	Status INTEGER,
	Info1 VARCHAR(75) null,
	Info2 VARCHAR(75) null
);

create table paymentallocation (
	PaymentAllocationIndex LONG not null primary key,
	UserIndex LONG,
	PaymentIndex LONG,
	BillIndex LONG,
	debitPaymentIndex LONG,
	AllocatedAmount DOUBLE,
	BillDueDate DATE null,
	paymentDate DATE null,
	DiscrepancyAdjusted INTEGER,
	AdjustedGLCode INTEGER,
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
	customDate1 DATE null,
	customDate2 DATE null,
	customDate3 DATE null,
	customDate4 DATE null,
	customDate5 DATE null
);

create table payments (
	PaymentNumber LONG not null primary key,
	PaymentMethod INTEGER,
	CreateDate DATE null,
	UserIndex LONG,
	Amount DOUBLE,
	Remark VARCHAR(75) null,
	Exported1 INTEGER,
	PrepayCardId VARCHAR(75) null,
	PaymentId VARCHAR(75) null,
	PaymentReceiver VARCHAR(75) null,
	PaymentCurrency VARCHAR(75) null,
	PaymentAmount DOUBLE,
	PaymentCurrencyRate DOUBLE,
	PaymentInfo1 VARCHAR(75) null,
	PaymentInfo2 VARCHAR(75) null,
	PaymentInfo3 VARCHAR(75) null,
	PaymentInfo4 VARCHAR(75) null,
	PaymentInfo5 VARCHAR(75) null,
	PaymentInfo6 VARCHAR(75) null,
	PaymentInfo7 VARCHAR(75) null,
	PaymentInfo8 VARCHAR(75) null,
	PaymentInfo9 VARCHAR(75) null,
	PaymentInfo10 VARCHAR(75) null,
	customDate1 DATE null,
	customDate2 DATE null,
	Transactionfee DOUBLE,
	UnAllocatedAmount DOUBLE
);

create table provisioningtransactions (
	provisioningTransactionIndex LONG not null primary key,
	createDate DATE null,
	billIndex LONG,
	OperationName VARCHAR(75) null,
	serviceTransactionIndex LONG,
	SubscriberIndex LONG,
	serviceOptionIndex LONG,
	serviceOptionName VARCHAR(75) null,
	serviceIndex VARCHAR(75) null
);

create table systemactionhistory (
	ActionType INTEGER not null primary key,
	ActionDate DATE null,
	StartTime DATE null,
	EndTime DATE null,
	Status VARCHAR(75) null
);

create table useraccumulatedays (
	AccumulateDaysIndex LONG not null primary key,
	UserIndex LONG,
	AdjustedOnDate DATE null,
	Days INTEGER,
	Months INTEGER,
	Minutes INTEGER,
	TransactionType INTEGER,
	Comments VARCHAR(75) null,
	AdminUser VARCHAR(75) null,
	OperationEventIndex LONG,
	BankName VARCHAR(75) null,
	BankCategory INTEGER,
	ServiceIndices VARCHAR(75) null,
	ServiceIdentifier VARCHAR(75) null
);