create index IX_5DA12C1A on SystemUserExtended (DeviceToken[$COLUMN_LENGTH:75$]);
create index IX_A4510FCF on SystemUserExtended (Mobile);

create index IX_86AE53A2 on portletfieldspermission (PortletName[$COLUMN_LENGTH:75$], RoleName[$COLUMN_LENGTH:75$]);

create index IX_9DCC5894 on portletfieldstable (PortletName[$COLUMN_LENGTH:75$]);