create index IX_B485501B on TTSubcategoryDept (ttCategoryIndex);
create index IX_2FF8FED1 on TTSubcategoryDept (ttSubcategoryIndex);

create index IX_BFAE4F31 on escalationJob (TroubleTicketIndex);

create index IX_8FF9604C on ticketAttachments (ticketIndex);

create index IX_6716423D on tickethierarchy (parentTicketIndex);
create index IX_C04B94C5 on tickethierarchy (rootTicketIndex);

create index IX_6F382BB2 on troubleTicketEscalationRule (CategoryIndex, SubCategoryIndex);

create index IX_787B8233 on troubleTicketcategory (ttApplicableFor[$COLUMN_LENGTH:75$]);

create index IX_D848356C on troubleTicketsubcategory (ttSubcategoryName[$COLUMN_LENGTH:75$], ttCategoryIndex);

create index IX_84342C17 on ttappliedescalationrule (TroubleTicketIndex);

create index IX_173B0BEE on ttreplydept (ttStandardReplyIndex);

create unique index IX_C54DA755 on ttstandardreply (title[$COLUMN_LENGTH:75$]);