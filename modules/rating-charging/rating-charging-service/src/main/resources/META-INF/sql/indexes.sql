create index IX_8894D5D1 on banktypes (bankCategory);
create index IX_10F11C9E on banktypes (bankName[$COLUMN_LENGTH:75$]);
create index IX_83494047 on banktypes (isActive);

create index IX_69D68D42 on rateplan (RatingGroupIdentifier, ServiceIdentifier);

create index IX_FE4712D on zoneratenames (ZoneRateName[$COLUMN_LENGTH:75$]);