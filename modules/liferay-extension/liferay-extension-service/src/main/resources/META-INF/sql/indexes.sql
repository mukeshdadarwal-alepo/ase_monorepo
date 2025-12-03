create index IX_B1B023CE on SystemUserExtended (DeviceToken[$COLUMN_LENGTH:75$], companyId);
create index IX_ADDE4CF9 on SystemUserExtended (Mobile, companyId);
create index IX_84E5496F on SystemUserExtended (companyId);

create index IX_CB40EB15 on UserGroupExtended (companyId);

create index IX_83AC143 on UserGroupOwner (companyId);

create index IX_259FC6BB on announcement (companyId);

create index IX_E7DDCD53 on logintracker (companyId);

create index IX_75147746 on portletfieldspermission (PortletName[$COLUMN_LENGTH:75$], RoleName[$COLUMN_LENGTH:75$], companyId);
create index IX_430F78A0 on portletfieldspermission (companyId);

create index IX_6BBA4714 on portletfieldstable (PortletName[$COLUMN_LENGTH:75$], companyId);
create index IX_C4076E07 on portletfieldstable (companyId);

create index IX_DBB9D80A on rolemapping (companyId);