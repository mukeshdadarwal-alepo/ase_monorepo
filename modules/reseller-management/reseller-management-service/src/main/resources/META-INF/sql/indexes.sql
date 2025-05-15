create index IX_4EA5D1AA on AffiliateCommission (companyId);

create index IX_6BCBE363 on affiliateAllowances (affiliateIndex, bankTypeIndex, companyId);
create index IX_D8D163C1 on affiliateAllowances (affiliateIndex, companyId);
create index IX_6679D51A on affiliateAllowances (companyId);

create index IX_ADA8FE3A on affiliateHierarchy (companyId);
create index IX_2D3AA29A on affiliateHierarchy (isRoot, companyId);
create index IX_EC924242 on affiliateHierarchy (noOfChildAllowed, companyId);
create index IX_875B65D7 on affiliateHierarchy (parentAffiliateIndex, companyId);
create index IX_2C96DC9F on affiliateHierarchy (parentAffiliateIndex, noOfChildAllowed, companyId);
create index IX_ECC3D39A on affiliateHierarchy (rootParent, companyId);
create index IX_8567E6C2 on affiliateHierarchy (rootParent, level, companyId);

create index IX_48743919 on affiliates (accountStatus, PartnerType, companyId);
create index IX_C3246B65 on affiliates (accountStatus, companyId);
create index IX_76DC330C on affiliates (affiliateName[$COLUMN_LENGTH:75$], companyId);
create index IX_B695559C on affiliates (companyId);
create index IX_3BF0C8D6 on affiliates (phone[$COLUMN_LENGTH:75$], companyId);

create index IX_81AFBF2B on airtimereversalpolicy (companyId);