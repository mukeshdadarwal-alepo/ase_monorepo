create index IX_352B0716 on ChargeableEvent (companyId);

create index IX_766E5A1D on TieredTariff (companyId);

create index IX_D9F7B5CB on TieredTariffPolicy (companyId);

create index IX_70611B7 on banktypes (bankCategory, companyId);
create index IX_A9A378CA on banktypes (bankName[$COLUMN_LENGTH:75$], companyId);
create index IX_636BCA9F on banktypes (bankTypeIndex, companyId);
create index IX_751F6C05 on banktypes (companyId);
create index IX_2E2DA181 on banktypes (isActive, companyId);

create index IX_12BC848D on cug (companyId);

create index IX_F3CFE5DE on cugmembers (companyId);

create index IX_C7B36D58 on holidaypolicy (companyId);

create index IX_3DFC6CC4 on messageattributes (companyId);

create index IX_6F01C01D on plpmembers (companyId);

create index IX_BCC629E on publicholidays (companyId);

create index IX_E5C5F9A6 on rateplan (RatingGroupIdentifier, ServiceIdentifier, companyId);
create index IX_924CB739 on rateplan (companyId);

create index IX_30202E5F on rateplanperiod (RatePlanIndex, companyId);
create index IX_1EB6D5D8 on rateplanperiod (companyId);

create index IX_FEF18212 on ratereferencetables (companyId);

create index IX_9946DF25 on sessions (companyId);

create index IX_98133D6C on subscriptions (companyId);

create index IX_7B4F04DB on zoneratenames (ZoneRateName[$COLUMN_LENGTH:75$], companyId);
create index IX_69F9F5E6 on zoneratenames (companyId);

create index IX_5D3EF09B on zonerates (companyId);