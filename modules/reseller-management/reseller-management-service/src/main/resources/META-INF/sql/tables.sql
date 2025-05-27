create table AffiliateCommission (
	companyId LONG,
	AffiliateCommissionIndex LONG not null primary key,
	AffiliateUserIndex INTEGER,
	BillIndex INTEGER,
	UserIndex INTEGER,
	CommissionAmount DOUBLE,
	CreateDate DATE null,
	CommissionPer INTEGER,
	locationId INTEGER
);

create table affiliateAllowances (
	companyId LONG,
	bankInstanceIndex LONG not null primary key,
	affiliateIndex LONG,
	bankTypeIndex LONG,
	balance DOUBLE,
	startDate DATE null,
	validityDate DATE null,
	creditLimit DOUBLE,
	isUnlimitedBank BOOLEAN,
	customInfo1 VARCHAR(75) null,
	customInfo2 VARCHAR(75) null,
	customInfo3 VARCHAR(75) null,
	customInfo4 VARCHAR(75) null,
	customNumField1 LONG,
	customNumField2 LONG
);

create table affiliateHierarchy (
	companyId LONG,
	affiliateIndex LONG not null primary key,
	affiliateName VARCHAR(75) null,
	parentAffiliateIndex LONG,
	rootParent LONG,
	isRoot BOOLEAN,
	noOfChildAllowed INTEGER,
	level INTEGER,
	childHierarchyData VARCHAR(75) null
);

create table affiliates (
	companyId LONG,
	affiliateIndex LONG not null primary key,
	affiliateName VARCHAR(75) null,
	address VARCHAR(75) null,
	city VARCHAR(75) null,
	phone VARCHAR(75) null,
	affiliateCommission DOUBLE,
	userIndex LONG,
	PartnerType INTEGER,
	PartnerSubType VARCHAR(75) null,
	Zip VARCHAR(75) null,
	State VARCHAR(75) null,
	Country LONG,
	Email VARCHAR(75) null,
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
	customDate5 DATE null,
	policyIndex LONG,
	accountStatus INTEGER,
	ServiceIdentifier VARCHAR(75) null,
	airtimereversalpolicyindex LONG,
	UserPaymentBalance DOUBLE,
	CreditLimit DOUBLE,
	CreationDate DATE null,
	LastUpdateDate DATE null,
	AssignTicketOnEscalationTo LONG
);

create table airtimereversalpolicy (
	companyId LONG,
	airtimereversalpolicyindex LONG not null primary key,
	policyname VARCHAR(75) null,
	description VARCHAR(75) null,
	reversaltimelimit LONG,
	reversaltimeunit INTEGER,
	limitperday LONG,
	limitpermonth LONG,
	affiliateindex LONG
);