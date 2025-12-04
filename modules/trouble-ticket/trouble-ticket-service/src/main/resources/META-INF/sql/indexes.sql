create index IX_7E7A97F on TTSubcategoryDept (companyId);
create index IX_E73F252D on TTSubcategoryDept (ttCategoryIndex, companyId);
create index IX_C9E48B7 on TTSubcategoryDept (ttSubcategoryIndex, companyId);

create index IX_A5E24A1D on entitylocks (companyId);

create index IX_7014FC57 on escalationJob (TroubleTicketIndex, companyId);
create index IX_EFAF8CBA on escalationJob (companyId);

create index IX_F241E61E on ticketAttachments (companyId);
create index IX_AEA1BC5C on ticketAttachments (ticketIndex, companyId);

create index IX_382ECE99 on tickethierarchy (companyId);
create index IX_EE9AE9CB on tickethierarchy (parentTicketIndex, companyId);
create index IX_2F9E3243 on tickethierarchy (rootTicketIndex, companyId);

create index IX_6B8DF536 on troubleTicketEscalationRule (CategoryIndex, SubCategoryIndex, companyId);
create index IX_773EFF2E on troubleTicketEscalationRule (companyId);

create index IX_9873C461 on troubleTicketcategory (companyId);
create index IX_987D3415 on troubleTicketcategory (ttApplicableFor[$COLUMN_LENGTH:75$], companyId);

create index IX_E1FCB907 on troubleTicketsubcategory (companyId);
create index IX_8E60733C on troubleTicketsubcategory (ttSubcategoryName[$COLUMN_LENGTH:75$], ttCategoryIndex, companyId);

create index IX_86F64D92 on troubletickets (companyId);

create index IX_E3DA819E on troubleticketshistory (companyId);

create index IX_AA2833B1 on ttappliedescalationrule (TroubleTicketIndex, companyId);
create index IX_25807514 on ttappliedescalationrule (companyId);

create index IX_C1EC2F53 on ttreplydept (companyId);
create index IX_4CA1D77A on ttreplydept (ttStandardReplyIndex, companyId);

create index IX_9AB039F5 on ttstandardreply (companyId);
create unique index IX_C54DA755 on ttstandardreply (title[$COLUMN_LENGTH:75$]);