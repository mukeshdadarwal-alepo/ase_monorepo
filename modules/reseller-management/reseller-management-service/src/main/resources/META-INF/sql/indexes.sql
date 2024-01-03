create index IX_93C157A5 on affiliateAllowances (affiliateIndex, bankTypeIndex);

create index IX_9A31F4CE on affiliateHierarchy (isRoot);
create index IX_48618E26 on affiliateHierarchy (noOfChildAllowed);
create index IX_D095CBE9 on affiliateHierarchy (parentAffiliateIndex, noOfChildAllowed);
create index IX_CCA5B9A6 on affiliateHierarchy (rootParent, level);

create index IX_A83577AF on affiliates (accountStatus, PartnerType);
create index IX_5DA6379C on affiliates (affiliateName[$COLUMN_LENGTH:75$]);
create index IX_6C555C12 on affiliates (phone[$COLUMN_LENGTH:75$]);