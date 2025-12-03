create table SystemUserExtended (
	companyId LONG,
	userId LONG not null primary key,
	otpEnabled BOOLEAN,
	otpMethod VARCHAR(75) null,
	ipBindingOverrideGroup BOOLEAN,
	otpOverrideGroup BOOLEAN,
	ipBindingType VARCHAR(75) null,
	ipBindingFrom LONG,
	ipBindingTo LONG,
	staticIps VARCHAR(75) null,
	otp VARCHAR(75) null,
	OTPExpirationDate DATE null,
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
	CustomNumField1 INTEGER,
	CustomNumField2 INTEGER,
	CustomNumField3 INTEGER,
	CustomNumField4 INTEGER,
	CustomNumField5 INTEGER,
	AffiliateIndex LONG,
	PushNotificationToken VARCHAR(75) null,
	Pin VARCHAR(75) null,
	Mobile LONG,
	DeviceToken VARCHAR(75) null,
	keycloakId VARCHAR(75) null
);

create table UserGroupExtended (
	companyId LONG,
	UserGroupId LONG not null primary key,
	Email VARCHAR(75) null
);

create table UserGroupOwner (
	companyId LONG,
	UserGroupOwnerIndex LONG not null primary key,
	UserGroupId LONG,
	UserId LONG
);

create table announcement (
	companyId LONG,
	AnnouncementId LONG not null primary key,
	CreateDate DATE null,
	ModifyDate DATE null,
	DisplayStartDate DATE null,
	DisplayExpirationDate DATE null,
	LiferayRoleId VARCHAR(75) null,
	CreatorId VARCHAR(75) null,
	Content VARCHAR(75) null,
	Category VARCHAR(75) null,
	Priority VARCHAR(75) null,
	IsDeleted BOOLEAN
);

create table logintracker (
	companyId LONG,
	LoginTrackerIndex LONG not null primary key,
	EventDate DATE null,
	UserId VARCHAR(75) null,
	Host VARCHAR(75) null,
	Status INTEGER,
	Comments VARCHAR(75) null
);

create table portletfieldspermission (
	companyId LONG,
	id LONG not null primary key,
	PortletFieldId LONG,
	RoleName VARCHAR(75) null,
	Permission VARCHAR(75) null,
	PortletName VARCHAR(75) null
);

create table portletfieldstable (
	companyId LONG,
	id LONG not null primary key,
	PortletName VARCHAR(75) null,
	ControllName VARCHAR(75) null,
	ControllType VARCHAR(75) null,
	ControllKey VARCHAR(75) null,
	Mandatory BOOLEAN,
	SystemMandatory BOOLEAN,
	Hidden BOOLEAN,
	DeployedOn VARCHAR(75) null
);

create table rolemapping (
	companyId LONG,
	mappingIndex LONG not null primary key,
	parentRole VARCHAR(75) null,
	childRole VARCHAR(75) null,
	otpEnabled BOOLEAN,
	otpMethod VARCHAR(75) null,
	ipBindingType VARCHAR(75) null,
	ipBindingFrom LONG,
	ipBindingTo LONG,
	staticIps VARCHAR(75) null
);