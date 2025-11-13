create index IX_91963A85 on AffiliatePlans (companyId);
create index IX_93AA3772 on AffiliatePlans (planIndex, companyId);

create index IX_9AD3BDB7 on ChargePolicy (chargePolicyName[$COLUMN_LENGTH:75$], companyId);
create index IX_E67E653C on ChargePolicy (companyId);

create index IX_7CA7A15F on LocationPlanMappings (companyId);
create index IX_1923E458 on LocationPlanMappings (planIndex, companyId);

create index IX_2EAD17BD on ParameterMapping (companyId);
create index IX_8E2728EF on ParameterMapping (provisioningTargetIndex, companyId);
create index IX_716D12D3 on ParameterMapping (provisioningTargetIndex, serviceParameterIndex, companyId);
create index IX_475C5C45 on ParameterMapping (serviceParameterIndex, companyId);

create index IX_9AFB0AD2 on ServiceAllowances (companyId);
create index IX_8CF52C0E on ServiceAllowances (serviceOptionIndex, bankTypeIndex, companyId);
create index IX_97233A76 on ServiceAllowances (serviceOptionIndex, companyId);

create index IX_DC314A3 on ServiceParameters (companyId);
create index IX_791DADF3 on ServiceParameters (inventoryTypeIndex, companyId);
create index IX_BE2B35A9 on ServiceParameters (isServiceIdentifier, companyId);
create index IX_71106EBC on ServiceParameters (parameterName[$COLUMN_LENGTH:75$], serviceIndex, serviceOptionIndex, companyId);
create index IX_F5E78EBA on ServiceParameters (serviceIndex, isServiceIdentifier, companyId);
create index IX_3F28F296 on ServiceParameters (serviceIndex, serviceOptionIndex, companyId);
create index IX_C7A6FA63 on ServiceParameters (serviceIndex, serviceOptionIndex, serviceTransactionColumn[$COLUMN_LENGTH:75$], companyId);

create index IX_FE6EDCBB on accountsswitchfees (companyId);

create unique index IX_DCA535D7 on billingPolicies (billingPolicyName[$COLUMN_LENGTH:75$]);
create index IX_E54CD197 on billingPolicies (companyId);
create index IX_7A9FE9AE on billingPolicies (taxPolicyIndex, companyId);

create index IX_7F74331D on businessrules (RuleCategory[$COLUMN_LENGTH:75$], companyId);
create unique index IX_A29099E0 on businessrules (RuleId[$COLUMN_LENGTH:75$], companyId);
create index IX_169E31E9 on businessrules (RuleStatus[$COLUMN_LENGTH:75$], companyId);
create index IX_598198CB on businessrules (companyId);

create index IX_79BA9991 on contract (Name[$COLUMN_LENGTH:75$], companyId);
create index IX_21B6C4D0 on contract (companyId);

create index IX_BEC10BF7 on creditTransferLimits (CREDITTRANSFERPOLICYINDEX, LIMITTYPE, BANKTYPEINDEX, companyId);
create index IX_5B48841E on creditTransferLimits (CREDITTRANSFERPOLICYINDEX, companyId);
create index IX_8F73E6E6 on creditTransferLimits (companyId);

create index IX_FB1085E2 on creditTransferPolicy (AllowedPlanIndex[$COLUMN_LENGTH:75$], DestPlanIndex[$COLUMN_LENGTH:75$], companyId);
create index IX_647F880C on creditTransferPolicy (companyId);

create unique index IX_CB73E3A9 on discountpolicies (DiscountPolicyName[$COLUMN_LENGTH:75$]);
create unique index IX_D4EBFD0 on discountpolicies (NoOfRentals);
create index IX_8F4CC6B1 on discountpolicies (companyId);

create index IX_A9577F81 on feesType (FeeCategory, companyId);
create index IX_103E5355 on feesType (GLCode, companyId);
create index IX_6D7EB9FC on feesType (Name[$COLUMN_LENGTH:75$], companyId);
create index IX_418A517B on feesType (companyId);

create index IX_BF65E0 on freezeAccountPolicy (Active, companyId);
create unique index IX_F3CD7AF5 on freezeAccountPolicy (FreezeAccountPolicyName[$COLUMN_LENGTH:75$]);
create index IX_9C0C93A on freezeAccountPolicy (companyId);

create index IX_2F40EF3 on internetusageactivity (companyId);

create index IX_66F815E9 on locationMapping (companyId);

create index IX_1E9628 on packageadvisor (companyId);

create index IX_6CB6ABA7 on packageadvisoractivitylog (companyId);

create index IX_41001098 on packageadvisorlog (companyId);

create index IX_B92F9706 on paymentPromotionPolicy (PaymentMethod, companyId);
create index IX_412C5033 on paymentPromotionPolicy (companyId);

create index IX_F7FA994D on paymentPromotionPolicyDetail (PromotionDetailIndex, PromotionIndex, companyId);
create index IX_1C820EFF on paymentPromotionPolicyDetail (PromotionIndex, companyId);
create index IX_75A01AA2 on paymentPromotionPolicyDetail (companyId);

create index IX_6FC42548 on planContractMapping (PlanIndex, companyId);
create index IX_D63CEE8F on planContractMapping (companyId);

create index IX_1C8F1312 on planbusinessrulemappings (BusinessRuleIndex, companyId);
create index IX_D3D82C1F on planbusinessrulemappings (PlanIndex, companyId);
create index IX_5888C818 on planbusinessrulemappings (companyId);

create index IX_FC75FC5F on plans (billingPolicyIndex, companyId);
create index IX_787AEA78 on plans (companyId);
create index IX_6A561630 on plans (planName[$COLUMN_LENGTH:75$], companyId);

create index IX_D506D030 on planserviceoptions (companyId);
create index IX_E5603CC7 on planserviceoptions (planindex, companyId);
create index IX_80B8C55A on planserviceoptions (planindex, serviceindex, serviceoptionindex, companyId);
create index IX_C532C494 on planserviceoptions (serviceoptionindex, companyId);

create index IX_4FEE955E on productLocation (companyId);

create index IX_C4952474 on promotionalOffer (companyId);

create index IX_3401B1E2 on promotionalpolicy (companyId);

create index IX_1B2C8E66 on rewardPointPolicies (PlanIndex, companyId);
create index IX_DE3B0C31 on rewardPointPolicies (companyId);

create index IX_49359F21 on rolloverpolicies (companyId);
create index IX_39A51A1F on rolloverpolicies (rolloverpolicyname[$COLUMN_LENGTH:75$], companyId);

create index IX_6F045329 on serviceOptionContractFees (ServiceOptionIndex, FeeTypeIndex, ContractIndex, companyId);
create index IX_62C656BD on serviceOptionContractFees (ServiceOptionIndex, companyId);
create index IX_8B6228B9 on serviceOptionContractFees (companyId);

create index IX_58BFE7AC on serviceOptionsFees (ServiceOptionIndex, FeeCategory, companyId);
create index IX_48ECB34A on serviceOptionsFees (ServiceOptionIndex, FeeTypeIndex, companyId);
create index IX_9EE4FF70 on serviceOptionsFees (ServiceOptionIndex, companyId);
create index IX_C167E8EC on serviceOptionsFees (companyId);

create index IX_3AA11503 on serviceoptions (ServiceIndex, ServiceOptionName[$COLUMN_LENGTH:75$], companyId);
create index IX_3ACD1CA8 on serviceoptions (ServiceIndex, companyId);
create index IX_6A1CF912 on serviceoptions (ServiceOptionName[$COLUMN_LENGTH:75$], companyId);
create index IX_45400CF9 on serviceoptions (companyId);

create unique index IX_7F8F80CC on services (ServiceName[$COLUMN_LENGTH:75$]);
create index IX_5DC50104 on services (companyId);
create index IX_3CD95BA8 on services (subscriptionType[$COLUMN_LENGTH:75$], ServiceIndex, companyId);
create index IX_1C168BF9 on services (subscriptionType[$COLUMN_LENGTH:75$], companyId);

create index IX_9E07096A on tagsandtokens (companyId);
create index IX_CBF96B2E on tagsandtokens (entity[$COLUMN_LENGTH:75$], entityindex, tag_token[$COLUMN_LENGTH:75$], companyId);
create index IX_19012987 on tagsandtokens (entityindex, companyId);

create unique index IX_C310F0D3 on taxtypes (Name[$COLUMN_LENGTH:75$]);
create index IX_93B747B4 on taxtypes (companyId);

create index IX_228443FA on taxtypesextended (TAXTYPEINDEX, companyId);
create index IX_BFFBAD1B on taxtypesextended (companyId);

create index IX_FC3A2E35 on usageactivityrange (companyId);