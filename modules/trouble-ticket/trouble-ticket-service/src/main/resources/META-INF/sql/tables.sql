create table TTSubcategoryDept (
	companyId LONG,
	ttSubcategoryDeptIndex LONG not null primary key,
	ttCategoryIndex LONG,
	ttSubcategoryIndex LONG,
	ttUserGroupIndex LONG
);

create table entitylocks (
	companyId LONG,
	lockIndex LONG not null primary key,
	entity VARCHAR(75) null,
	lockID LONG,
	lockTime DATE null,
	lockedBy VARCHAR(75) null,
	lockMode VARCHAR(75) null,
	unlockTime DATE null
);

create table escalationJob (
	companyId LONG,
	EscalationJobIndex LONG not null primary key,
	TroubleTicketIndex LONG,
	CreateDate DATE null,
	CreatedBy VARCHAR(75) null,
	UpdateDate DATE null,
	EscalationDate DATE null,
	TroubleTicketEscalationRuleIndex LONG
);

create table ticketAttachments (
	companyId LONG,
	attachmentIndex LONG not null primary key,
	Description VARCHAR(75) null,
	Contents VARCHAR(75) null,
	ContentType VARCHAR(75) null,
	ContentLength LONG,
	FileName VARCHAR(75) null,
	ticketIndex LONG,
	CreatedDate DATE null,
	createdBy VARCHAR(75) null
);

create table tickethierarchy (
	companyId LONG,
	ticketIndex LONG not null primary key,
	parentTicketIndex LONG,
	rootTicketIndex LONG,
	isRoot INTEGER,
	isParent INTEGER,
	level INTEGER
);

create table troubleTicketEscalationRule (
	companyId LONG,
	TroubleTicketEscalationRuleIndex LONG not null primary key,
	CategoryIndex LONG,
	SubCategoryIndex LONG,
	EscalationTime INTEGER,
	AutoAssignTo VARCHAR(75) null,
	CreateDate DATE null,
	Active BOOLEAN,
	UserRoleNames VARCHAR(75) null,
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
	customDate5 DATE null,
	AssignedTo BOOLEAN
);

create table troubleTicketcategory (
	companyId LONG,
	ttCategoryIndex LONG not null primary key,
	ttType VARCHAR(75) null,
	ttCategoryName VARCHAR(75) null,
	ttCategoryDescription VARCHAR(75) null,
	ttApplicableFor VARCHAR(75) null
);

create table troubleTicketsubcategory (
	companyId LONG,
	ttSubcategoryIndex LONG not null primary key,
	ttSubcategoryName VARCHAR(75) null,
	ttSubcategoryDescription VARCHAR(75) null,
	ttSubcategoryPriority VARCHAR(75) null,
	ttSubcategorySeverity VARCHAR(75) null,
	estimatedHoursToClose INTEGER,
	ttCategoryIndex LONG,
	availableFor VARCHAR(75) null,
	additionalDetails VARCHAR(75) null,
	assignToAffiliate BOOLEAN,
	ttApplicableFor VARCHAR(75) null
);

create table troubletickets (
	companyId LONG,
	TroubleTicketIndex LONG not null primary key,
	troubleTicketType VARCHAR(75) null,
	ProblemDescription VARCHAR(75) null,
	ResoultionDescription VARCHAR(75) null,
	severity VARCHAR(75) null,
	raisedFor VARCHAR(75) null,
	Status INTEGER,
	LastStatusUpdateTime DATE null,
	LastModify DATE null,
	CreateDate DATE null,
	createdBy VARCHAR(75) null,
	ttCategoryIndex LONG,
	ticketOwner VARCHAR(75) null,
	Priority INTEGER,
	Synopsis VARCHAR(75) null,
	userIndex LONG,
	affiliateIndex LONG,
	mobile LONG,
	MasterTicketId INTEGER,
	IsMbr BOOLEAN,
	hierarchyType INTEGER,
	ttSubCategoryIndex LONG,
	assignedAffiliateIndex LONG,
	userGroupIndex LONG,
	internalComments VARCHAR(75) null,
	externalComments VARCHAR(75) null,
	lastUpdatedFromIP VARCHAR(75) null,
	ticketDueDate DATE null,
	ttCloseDate DATE null,
	additionalDetails VARCHAR(75) null,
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
	CustomField11 VARCHAR(75) null,
	CustomField12 VARCHAR(75) null,
	CustomField13 VARCHAR(75) null,
	CustomField14 VARCHAR(75) null,
	CustomField15 VARCHAR(75) null,
	CustomField16 VARCHAR(75) null,
	CustomField17 VARCHAR(75) null,
	CustomField18 VARCHAR(75) null,
	CustomField19 VARCHAR(75) null,
	CustomField20 VARCHAR(75) null
);

create table troubleticketshistory (
	companyId LONG,
	TroubleTicketIndex LONG not null primary key,
	troubleTicketType VARCHAR(75) null,
	HistoryDate DATE null,
	operator VARCHAR(75) null,
	ProblemDescription VARCHAR(75) null,
	ResoultionDescription VARCHAR(75) null,
	severity VARCHAR(75) null,
	raisedFor VARCHAR(75) null,
	Status INTEGER,
	LastStatusUpdateTime DATE null,
	CreateDate DATE null,
	createdBy VARCHAR(75) null,
	ttCategoryIndex LONG,
	ttSubCategoryIndex LONG,
	ticketOwner VARCHAR(75) null,
	Priority INTEGER,
	Synopsis VARCHAR(75) null,
	userIndex LONG,
	affiliateIndex LONG,
	mobile LONG,
	MasterTicketId INTEGER,
	assignedAffiliateIndex LONG,
	userGroupIndex LONG,
	internalComments VARCHAR(75) null,
	externalComments VARCHAR(75) null,
	lastUpdatedFromIP VARCHAR(75) null,
	ticketDueDate DATE null,
	ttCloseDate DATE null,
	LastModify DATE null,
	additionalDetails VARCHAR(75) null,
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
	CustomField11 VARCHAR(75) null,
	CustomField12 VARCHAR(75) null,
	CustomField13 VARCHAR(75) null,
	CustomField14 VARCHAR(75) null,
	CustomField15 VARCHAR(75) null,
	CustomField16 VARCHAR(75) null,
	CustomField17 VARCHAR(75) null,
	CustomField18 VARCHAR(75) null,
	CustomField19 VARCHAR(75) null,
	CustomField20 VARCHAR(75) null
);

create table ttappliedescalationrule (
	companyId LONG,
	AppliedEscalationRuleIndex LONG not null primary key,
	TroubleTicketIndex LONG,
	EscalationRuleIndex LONG
);

create table ttreplydept (
	companyId LONG,
	ttReplyDeptIndex LONG not null primary key,
	ttStandardReplyIndex LONG,
	userGroupIndex LONG
);

create table ttstandardreply (
	companyId LONG,
	ttStandardReplyIndex LONG not null primary key,
	title VARCHAR(75) null,
	status INTEGER,
	ForAffiliates BOOLEAN,
	replyText VARCHAR(75) null,
	visibility INTEGER
);