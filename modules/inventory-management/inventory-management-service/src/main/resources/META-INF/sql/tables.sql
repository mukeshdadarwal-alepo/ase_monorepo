create table DispatchOrder (
	companyId LONG,
	DispatchOrderIndex LONG not null primary key,
	DispatchDate DATE null,
	SalesOrderIndex LONG,
	customerName VARCHAR(75) null,
	customerMobile VARCHAR(75) null,
	AffiliateIndex LONG,
	SystemUserIndex LONG,
	TaxTotal DOUBLE,
	DiscountTotal DOUBLE,
	CostTotal DOUBLE,
	TotalPayable DOUBLE,
	paymentMethod INTEGER,
	downloadFilePath VARCHAR(75) null,
	remark VARCHAR(75) null,
	glCode INTEGER,
	debitedFrom LONG,
	creditedTo LONG,
	rewardPoints VARCHAR(75) null,
	paymentMethodsDetails VARCHAR(75) null
);

create table DispatchOrderDetail (
	companyId LONG,
	DispatchOrderDetailIndex LONG not null primary key,
	DispatchOrderIndex LONG,
	InventoryTypeIndex LONG,
	DeviceType VARCHAR(75) null,
	Quantity LONG,
	Cost DOUBLE,
	SerialNumber VARCHAR(75) null,
	TaxPercent DOUBLE,
	TaxTotal DOUBLE,
	DiscountPercent DOUBLE,
	DiscountTotal DOUBLE,
	ItemTotal DOUBLE,
	isReturned BOOLEAN,
	DiscountFlat DOUBLE,
	taxExclusiveAmount DOUBLE,
	taxTypeIndex LONG
);

create table InventoryDepletionThreshold (
	companyId LONG,
	thresholdIndex LONG not null primary key,
	InventoryTypeIndex LONG,
	affiliateIndex LONG,
	depletionAlertThreshold LONG
);

create table InventoryTypeConfig (
	companyId LONG,
	configIndex LONG not null primary key,
	inventorySalesConfigName VARCHAR(75) null,
	description VARCHAR(75) null,
	InventoryTypeIndex LONG,
	discountPolicyIndex LONG,
	globalTaxPolicyIndex LONG,
	stateTaxPolicyIndex VARCHAR(75) null
);

create table QustomQuery (
	companyId LONG,
	queryId LONG not null primary key
);

create table SalesOrder (
	companyId LONG,
	SalesOrderIndex LONG not null primary key,
	SalesOrderDate DATE null,
	customerName VARCHAR(75) null,
	customerMobile VARCHAR(75) null,
	AffiliateIndex LONG,
	SystemUserIndex LONG,
	dispatched BOOLEAN
);

create table SalesOrderDetail (
	companyId LONG,
	SalesOrderDetailIndex LONG not null primary key,
	SalesOrderIndex LONG,
	InventoryTypeIndex LONG,
	DeviceType VARCHAR(75) null,
	quantity LONG,
	cost DOUBLE,
	taxPercent DOUBLE,
	discountPercent DOUBLE,
	SerialNumber VARCHAR(75) null,
	DiscountFlat DOUBLE,
	taxExclusiveAmount DOUBLE,
	taxTypeIndex LONG
);

create table SalesReturn (
	companyId LONG,
	returnIndex LONG not null primary key,
	DispatchOrderIndex LONG,
	RefundTotal DOUBLE,
	DateOfReturn DATE null,
	PerformedBy LONG,
	downloadFilePath VARCHAR(75) null
);

create table SalesReturnDetail (
	companyId LONG,
	returnDetailIndex LONG not null primary key,
	returnIndex LONG,
	DispatchOrderItemIndex LONG,
	Reason VARCHAR(75) null,
	Remark VARCHAR(75) null,
	Refund DOUBLE
);

create table StockTransferHistory (
	companyId LONG,
	id LONG not null primary key,
	stockTransferId LONG,
	status INTEGER,
	transactionDate DATE null,
	performedBy VARCHAR(75) null
);

create table StockTransferItems (
	companyId LONG,
	TransferItemIndex LONG not null primary key,
	ItemIndex LONG,
	NoteIndex LONG
);

create table StockTransferNoteDetail (
	companyId LONG,
	stockTransferNoteDetailIndex LONG not null primary key,
	NoteIndex LONG,
	InventoryTypeIndex LONG,
	quantity LONG,
	cost DOUBLE,
	tax DOUBLE,
	calculatedTax DOUBLE,
	discount DOUBLE,
	calculatedDiscount DOUBLE,
	taxExclusiveAmount DOUBLE,
	discountType INTEGER,
	total DOUBLE,
	totalWaiverAmount DOUBLE,
	taxTypeIndex LONG
);

create table StockTransferNotes (
	companyId LONG,
	NoteIndex LONG not null primary key,
	TransferType VARCHAR(75) null,
	CreationTime DATE null,
	CreatedBy VARCHAR(75) null,
	IssuedWhen DATE null,
	IssuedBy VARCHAR(75) null,
	Status INTEGER,
	SalesTerm INTEGER,
	TransferFrom VARCHAR(75) null,
	TransferTo VARCHAR(75) null,
	Remark VARCHAR(75) null
);

create table airtimeTransaction (
	companyId LONG,
	airtimeTransactionIndex LONG not null primary key,
	historyIndex LONG,
	afiliateIndex LONG,
	banktypeIndex INTEGER,
	senderMobile VARCHAR(75) null,
	receiverMobile VARCHAR(75) null,
	quantity DOUBLE,
	calculatedTax DOUBLE,
	tax DOUBLE,
	discount DOUBLE,
	discounttype INTEGER,
	calculatedDiscount DOUBLE,
	cost DOUBLE,
	total DOUBLE,
	taxExclusiveAmount DOUBLE,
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
	CustomNumField5 LONG,
	taxTypeIndex LONG
);

create table airtimereversals (
	companyId LONG,
	AIRTIMEREVERSALINDEX LONG not null primary key,
	SALESORDERINDEX LONG,
	DISPATCHORDERDETAILINDEX LONG,
	AFFILIATEINDEX LONG,
	SYSTEMUSERINDEX LONG,
	SERIALNUMBER VARCHAR(75) null,
	TRANSACTIONDATE DATE null,
	COMMENTS VARCHAR(75) null,
	DebitedFrom LONG,
	CreditedTo LONG,
	glCode INTEGER,
	remark VARCHAR(75) null,
	rewardPoints VARCHAR(75) null
);

create table inventoryRepositoryHistory (
	companyId LONG,
	inventoryRepositoryHistoryIndex LONG not null primary key,
	inventoryRepositoryIndex LONG,
	QuarantinePeriod INTEGER,
	ReleaseDate DATE null,
	operation VARCHAR(75) null,
	performedOn DATE null,
	performedBy VARCHAR(75) null,
	performedByType VARCHAR(75) null,
	toLocation VARCHAR(75) null,
	toLocationType VARCHAR(75) null,
	fromLocation VARCHAR(75) null,
	fromLocationType VARCHAR(75) null,
	oldStatus INTEGER,
	newStatus INTEGER,
	oldEsimStatus INTEGER,
	newEsimStatus INTEGER,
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
	customDateField1 DATE null,
	customDateField2 DATE null,
	customDateField3 DATE null,
	customDateField4 DATE null,
	customDateField5 DATE null
);

create table inventoryrepository (
	companyId LONG,
	InventoryRepositoryIndex LONG not null primary key,
	InventoryItem VARCHAR(75) null,
	UserIndex LONG,
	DateOfUse DATE null,
	CreateDate DATE null,
	InventoryTypeIndex INTEGER,
	Status INTEGER,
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
	InputData11 VARCHAR(75) null,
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
	ReleaseDate DATE null,
	InventoryType INTEGER,
	QuarantinePeriod INTEGER,
	BatchNumber VARCHAR(75) null,
	Location VARCHAR(75) null,
	cost DOUBLE,
	serialNumber VARCHAR(75) null,
	totalCapacity INTEGER,
	availableCapacity INTEGER,
	reservedCapacity INTEGER,
	esimStatus INTEGER
);

create table inventorytype (
	companyId LONG,
	InventoryTypeIndex LONG not null primary key,
	InventoryTypeName VARCHAR(75) null,
	Description VARCHAR(75) null,
	InventoryType INTEGER,
	InventorySubType INTEGER,
	QuarantinePeriod INTEGER,
	DepletionalertThreshold INTEGER,
	InputDataLabel1 VARCHAR(75) null,
	InputDataLabel2 VARCHAR(75) null,
	InputDataLabel3 VARCHAR(75) null,
	InputDataLabel4 VARCHAR(75) null,
	InputDataLabel5 VARCHAR(75) null,
	InputDataLabel6 VARCHAR(75) null,
	InputDataLabel7 VARCHAR(75) null,
	InputDataLabel8 VARCHAR(75) null,
	InputDataLabel9 VARCHAR(75) null,
	InputDataLabel10 VARCHAR(75) null,
	InputDataLabel11 VARCHAR(75) null,
	InputDataLabel12 VARCHAR(75) null,
	InputDataLabel13 VARCHAR(75) null,
	InputDataLabel14 VARCHAR(75) null,
	InputDataLabel15 VARCHAR(75) null,
	InputDataLabel16 VARCHAR(75) null,
	InputDataLabel17 VARCHAR(75) null,
	InputDataLabel18 VARCHAR(75) null,
	InputDataLabel19 VARCHAR(75) null,
	InputDataLabel20 VARCHAR(75) null,
	InputDataLabel21 VARCHAR(75) null,
	InputDataLabel22 VARCHAR(75) null,
	InputDataLabel23 VARCHAR(75) null,
	InputDataLabel24 VARCHAR(75) null,
	InputDataLabel25 VARCHAR(75) null,
	InputDataLabel26 VARCHAR(75) null,
	InputDataLabel27 VARCHAR(75) null,
	InputDataLabel28 VARCHAR(75) null,
	InputDataLabel29 VARCHAR(75) null,
	InputDataLabel30 VARCHAR(75) null,
	cost DOUBLE,
	isSaleable BOOLEAN,
	SaleableTag VARCHAR(75) null,
	totalCapacity INTEGER,
	isAutoAccept BOOLEAN
);

create table stockTransferPolicy (
	companyId LONG,
	policyIndex LONG not null primary key,
	affiliateIndex LONG,
	description VARCHAR(75) null,
	tags VARCHAR(75) null,
	stockTransferPolicyname VARCHAR(75) null,
	allowOutsideHierarchy BOOLEAN,
	allowExternalToInternalTransfers BOOLEAN,
	allowTransfersUpwardsInHierarchy BOOLEAN
);

create table stockTransferPolicyDetail (
	companyId LONG,
	policyDetailIndex LONG not null,
	policyIndex LONG,
	taxTypeIndex LONG,
	discountType INTEGER,
	discount DOUBLE,
	InventoryTypeIndex LONG not null,
	cost DOUBLE,
	primary key (policyDetailIndex, InventoryTypeIndex)
);