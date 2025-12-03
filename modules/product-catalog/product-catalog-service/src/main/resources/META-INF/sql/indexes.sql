create index IX_8AAEF6F6 on AffiliatePlans (planIndex);

create index IX_CC9AA9D1 on ChargePolicy (chargePolicyName[$COLUMN_LENGTH:75$]);

create index IX_75C05DD0 on LocationPlanMappings (planIndex);

create index IX_A9036E35 on ParameterMapping (provisioningTargetIndex, serviceParameterIndex);
create index IX_67839803 on ParameterMapping (serviceParameterIndex);

create index IX_932ECBDA on ServiceAllowances (serviceOptionIndex, bankTypeIndex);

create index IX_85A48715 on ServiceParameters (inventoryTypeIndex);
create index IX_3CFEB51F on ServiceParameters (isServiceIdentifier);
create index IX_D3C269EC on ServiceParameters (parameterName[$COLUMN_LENGTH:75$], serviceIndex, serviceOptionIndex);
create index IX_585F5CAE on ServiceParameters (serviceIndex, isServiceIdentifier);
create index IX_31EEA0A5 on ServiceParameters (serviceIndex, serviceOptionIndex, serviceTransactionColumn[$COLUMN_LENGTH:75$]);

create unique index IX_DCA535D7 on billingPolicies (billingPolicyName[$COLUMN_LENGTH:75$]);
create index IX_B0D2523A on billingPolicies (taxPolicyIndex);

create index IX_9C26B237 on contract (Name[$COLUMN_LENGTH:75$]);

create index IX_CFEFC391 on creditTransferLimits (CREDITTRANSFERPOLICYINDEX, LIMITTYPE, BANKTYPEINDEX);

create index IX_C6294E86 on creditTransferPolicy (AllowedPlanIndex[$COLUMN_LENGTH:75$], DestPlanIndex[$COLUMN_LENGTH:75$]);

create unique index IX_CB73E3A9 on discountpolicies (DiscountPolicyName[$COLUMN_LENGTH:75$]);
create unique index IX_D4EBFD0 on discountpolicies (NoOfRentals);

create index IX_9F9E2247 on feesType (FeeCategory);
create index IX_26356AF3 on feesType (GLCode);
create index IX_A552A6AC on feesType (Name[$COLUMN_LENGTH:75$]);

create index IX_E3468148 on freezeAccountPolicy (Active);
create unique index IX_F3CD7AF5 on freezeAccountPolicy (FreezeAccountPolicyName[$COLUMN_LENGTH:75$]);

create index IX_C498BE2 on paymentPromotionPolicy (PaymentMethod);

create index IX_A2692FFB on paymentPromotionPolicyDetail (PromotionDetailIndex, PromotionIndex);
create index IX_77B25589 on paymentPromotionPolicyDetail (PromotionIndex);

create index IX_32BF52E0 on planContractMapping (PlanIndex);

create index IX_7CED0429 on plans (billingPolicyIndex);
create index IX_FAFAE2F8 on plans (planName[$COLUMN_LENGTH:75$]);

create index IX_702E0A0E on planserviceoptions (planindex, serviceindex, serviceoptionindex);
create index IX_4ABB4B14 on planserviceoptions (serviceoptionindex);

create index IX_3ABD7082 on rewardPointPolicies (PlanIndex);

create index IX_2E06FE69 on rolloverpolicies (rolloverpolicyname[$COLUMN_LENGTH:75$]);

create index IX_68B1079F on serviceOptionContractFees (ServiceOptionIndex, FeeTypeIndex, ContractIndex);

create index IX_110526FC on serviceOptionsFees (ServiceOptionIndex, FeeCategory);
create index IX_5323721E on serviceOptionsFees (ServiceOptionIndex, FeeTypeIndex);

create index IX_623AEA05 on serviceoptions (ServiceIndex, ServiceOptionName[$COLUMN_LENGTH:75$]);
create index IX_EC64F956 on serviceoptions (ServiceOptionName[$COLUMN_LENGTH:75$]);

create unique index IX_7F8F80CC on services (ServiceName[$COLUMN_LENGTH:75$]);
create index IX_12CC5880 on services (subscriptionType[$COLUMN_LENGTH:75$], ServiceIndex);

create index IX_DA9A8001 on tagsandtokens (entityindex);

create unique index IX_C310F0D3 on taxtypes (Name[$COLUMN_LENGTH:75$]);

create index IX_69F6F6E on taxtypesextended (TAXTYPEINDEX);