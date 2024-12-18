create index IX_39303027 on ServiceStatusHistory (subscriberIndex);

create index IX_B85E136A on SubscriberOTPLog (emailOrMobile[$COLUMN_LENGTH:75$]);

create index IX_DE025A41 on airtimeTransferHistory (transferFrom[$COLUMN_LENGTH:75$]);

create index IX_3C830A14 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], AssociatedServices[$COLUMN_LENGTH:75$], subscriptionIdentifierIndex);
create index IX_1503DBB4 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, AssociatedServices[$COLUMN_LENGTH:75$]);
create index IX_4CCC6ED4 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, subscriptionIdentifierIndex, validityDate);
create index IX_CF72413C on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], balance);
create index IX_94D8120 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], subscriptionIdentifierIndex, validityDate);
create index IX_50229428 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], validityDate, BankTypeIndex);

create index IX_F4A32279 on billTestTarget (billTestTargetName[$COLUMN_LENGTH:75$]);

create index IX_311B0854 on billtestusers (billTestTargetIndex, userIndex);

create index IX_B76D6C21 on blogs (CNF1);

create index IX_71096B9B on chatbotlogs (subscriberid[$COLUMN_LENGTH:75$]);
create index IX_4BA5EAB6 on chatbotlogs (subscriberindex);

create index IX_72D0BD79 on freezeRequests (SubscriberIndex);

create index IX_851D3EBB on passwordhistory (subscriberIndex);

create index IX_C1DF7955 on pinhistory (subscriberindex);

create index IX_F290D584 on portrequests (NumbertoPort[$COLUMN_LENGTH:75$]);
create index IX_FF6FE382 on portrequests (SubscriberId[$COLUMN_LENGTH:75$]);

create index IX_733102E2 on qrcode (SubscriberIndex, Entity[$COLUMN_LENGTH:75$], EntityIndex);

create index IX_DE596DCE on qrcodehistory (SubscriberIndex);

create index IX_22A70AF5 on recurringgifttransfer (GifterSubscriptionIdentifier[$COLUMN_LENGTH:75$]);
create index IX_909FE58C on recurringgifttransfer (gifteeSubscriberIndex);
create index IX_81C895C8 on recurringgifttransfer (gifteeSubscriptionIdentifier[$COLUMN_LENGTH:75$]);
create index IX_8C08611F on recurringgifttransfer (gifterSubscriberIndex);

create index IX_84A036F7 on serviceTransactionBankMapping (bankInstanceIndex, serviceTransactionIndex);
create index IX_E6B9056A on serviceTransactionBankMapping (serviceTransactionIndex);

create index IX_6A3F56E6 on servicestransactions (ServiceIndex, ServiceOptionIndex);
create index IX_9F9B269E on servicestransactions (subscriptionIdentifierIndex, State);
create index IX_F7A0ACFE on servicestransactions (userIndex, PlanIndex, EndDate);
create index IX_3C306240 on servicestransactions (userIndex, PlanIndex, ServiceIndex, ServiceOptionIndex, State, EndDate);
create index IX_878D8D93 on servicestransactions (userIndex, PlanIndex, State, EndDate);
create index IX_15A53457 on servicestransactions (userIndex, ServiceIndex, PlanIndex, State);
create index IX_B7F5964B on servicestransactions (userIndex, ServiceIndex, ServiceOptionIndex);
create index IX_DFDA8247 on servicestransactions (userIndex, ServiceOptionIndex, State);

create index IX_4909AEC0 on smdprequestlogs (subscriberid[$COLUMN_LENGTH:75$], apiName[$COLUMN_LENGTH:75$]);
create index IX_9953B57C on smdprequestlogs (subscriberindex);
create index IX_A1E1C8CB on smdprequestlogs (transactionid[$COLUMN_LENGTH:75$]);

create index IX_39558440 on subscriberRewardPoints (expiryDate, expired);
create index IX_728490E5 on subscriberRewardPoints (userIndex, expiryDate, rewardPoint);

create index IX_E6554CBD on subscriberrewardpointhistory (serviceoptionindex);

create index IX_8CD2A9FE on subscriptionIdentifier (identifierKey[$COLUMN_LENGTH:75$], identifierValue[$COLUMN_LENGTH:75$]);
create index IX_A060170C on subscriptionIdentifier (identifierValue[$COLUMN_LENGTH:75$]);
create index IX_E3EAD8CB on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], identifierValue[$COLUMN_LENGTH:75$], subscriptionType[$COLUMN_LENGTH:75$]);
create index IX_6774D403 on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], subscriptionType[$COLUMN_LENGTH:75$]);
create index IX_F2AFEB39 on subscriptionIdentifier (subscriberIndex, subscriptionType[$COLUMN_LENGTH:75$]);

create index IX_7D908236 on switchproductconfigeop (EffectiveDate);
create index IX_BE9061EA on switchproductconfigeop (PlanIndex);
create index IX_51F1989 on switchproductconfigeop (UserIndex, OperationType[$COLUMN_LENGTH:75$]);

create index IX_DCE57D2A on switchproductconfigeopdetails (PlanChangeRequestIndex, ServiceTransactionIndex);
create index IX_2FB4951A on switchproductconfigeopdetails (ServiceTransactionIndex);
create index IX_13D8C604 on switchproductconfigeopdetails (SubscriptionIdentifierIndex, State);
create index IX_545868D2 on switchproductconfigeopdetails (UserIndex, CommandState);
create index IX_868F7B01 on switchproductconfigeopdetails (UserIndex, ServiceTransactionIndex);

create index IX_4B7F70AF on userNotificationPreferences (USERINDEX);

create index IX_612B6FF6 on userdetails (AffiliateIndex);
create index IX_7D0DC26F on userdetails (Email[$COLUMN_LENGTH:75$]);
create index IX_BC727DDB on userdetails (MbrUserindex);
create index IX_CF3620D3 on userdetails (Mobile[$COLUMN_LENGTH:75$]);

create index IX_30938D16 on userdocuments (SubscriberIndex, Document[$COLUMN_LENGTH:75$]);

create index IX_D0836020 on userhierarchy (parentsubscriberindex);
create index IX_C3FACCC7 on userhierarchy (subscriberid[$COLUMN_LENGTH:75$]);

create index IX_CE30EBEB on users (PlanIndex);
create index IX_E9751BD3 on users (UserActive);
create index IX_99453E28 on users (UserId[$COLUMN_LENGTH:75$]);
create index IX_D745BA5 on users (deviceToken[$COLUMN_LENGTH:75$]);