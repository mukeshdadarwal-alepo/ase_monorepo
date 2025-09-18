create index IX_B18D413C on BillingAllowancePromotion (companyId);

create index IX_82F4167D on QustomQuery (companyId);

create index IX_69900615 on ServiceStatusHistory (companyId);
create index IX_815C05A1 on ServiceStatusHistory (subscriberIndex, companyId);

create index IX_7D700F81 on SubscriberOTPLog (companyId);
create index IX_3D308A7E on SubscriberOTPLog (emailOrMobile[$COLUMN_LENGTH:75$], companyId);

create index IX_463B2FD0 on airtimeTransferHistory (companyId);
create index IX_F2766747 on airtimeTransferHistory (transferFrom[$COLUMN_LENGTH:75$], companyId);

create index IX_1C0F7820 on bankinstances (companyId);
create index IX_4B6DA594 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], AssociatedServices[$COLUMN_LENGTH:75$], subscriptionIdentifierIndex, companyId);
create index IX_F9F78FF4 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, AssociatedServices[$COLUMN_LENGTH:75$], companyId);
create index IX_C585E00C on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, companyId);
create index IX_459D1D48 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, subscriptionIdentifierIndex, companyId);
create index IX_8D59C8D4 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], BankTypeIndex, subscriptionIdentifierIndex, validityDate, companyId);
create index IX_3B67E56C on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], balance, companyId);
create index IX_BB832258 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], companyId);
create index IX_C4420E7C on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], subscriptionIdentifierIndex, companyId);
create index IX_6C968F08 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], subscriptionIdentifierIndex, validityDate, companyId);
create index IX_6B74C700 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], validityDate, BankTypeIndex, companyId);
create index IX_9F89B1E4 on bankinstances (crmSystemId[$COLUMN_LENGTH:75$], validityDate, companyId);

create index IX_EFE4CC0F on billTestTarget (billTestTargetName[$COLUMN_LENGTH:75$], companyId);
create index IX_27ACCCB8 on billTestTarget (companyId);

create index IX_B0F246C5 on billtestusers (billTestTargetIndex, companyId);
create index IX_90F43F54 on billtestusers (billTestTargetIndex, userIndex, companyId);
create index IX_281DE073 on billtestusers (companyId);

create index IX_1F976967 on blogs (CNF1, companyId);
create index IX_997AC731 on blogs (companyId);

create index IX_8B4C97C4 on chatbotlogs (companyId);
create index IX_857ED9AD on chatbotlogs (subscriberid[$COLUMN_LENGTH:75$], companyId);
create index IX_22296BB2 on chatbotlogs (subscriberindex, companyId);

create index IX_4B1FB4F1 on creditLineStatements (companyId);

create index IX_E4F7FCB2 on creditTransferHistory (companyId);

create index IX_46883B97 on customerpasswordpolicy (companyId);

create index IX_66194A53 on customerviewhistorytabs (companyId);

create index IX_AFD774F on customerviewtabs (companyId, tabName[$COLUMN_LENGTH:75$]);

create index IX_28D74337 on dunningnotificationlogs (companyId);

create index IX_59C490E4 on financialTransactions (companyId);

create index IX_52B8510F on freezeRequests (SubscriberIndex, companyId);
create index IX_F147D107 on freezeRequests (companyId);

create index IX_1C9CC845 on manualPromotion (companyId);

create index IX_35C093A9 on passwordhistory (companyId);
create index IX_990DD28D on passwordhistory (subscriberIndex, companyId);

create index IX_D50149A3 on pinhistory (companyId);
create index IX_F60D3B3 on pinhistory (subscriberindex, companyId);

create index IX_F66B39A4 on portrequests (NumberToPort[$COLUMN_LENGTH:75$]);
create index IX_FF6FE382 on portrequests (SubscriberId[$COLUMN_LENGTH:75$]);

create index IX_733102E2 on qrcode (SubscriberIndex, Entity[$COLUMN_LENGTH:75$], EntityIndex);
create index IX_1E0979E2 on qrcode (SubscriberIndex, companyId);
create index IX_6D21FBD4 on qrcode (companyId);

create index IX_91DD899A on qrcodehistory (SubscriberIndex, companyId);
create index IX_9BDCA51C on qrcodehistory (companyId);

create index IX_A9EBFE13 on recurringgifttransfer (GifterSubscriptionIdentifier[$COLUMN_LENGTH:75$], companyId);
create index IX_49678F2A on recurringgifttransfer (companyId);
create index IX_218F6F1C on recurringgifttransfer (gifteeSubscriberIndex, companyId);
create index IX_56BB8160 on recurringgifttransfer (gifteeSubscriptionIdentifier[$COLUMN_LENGTH:75$], companyId);
create index IX_3A9E09A9 on recurringgifttransfer (gifterSubscriberIndex, companyId);

create index IX_916296A8 on refillhistoryallowance (companyId);

create index IX_C069417C on refillhistorylog (companyId);

create index IX_BF8DAF25 on rewardPointsStatement (companyId);

create index IX_E79F4946 on serviceTransactionBankMapping (bankInstanceIndex, companyId);
create index IX_1A229CD1 on serviceTransactionBankMapping (bankInstanceIndex, serviceTransactionIndex, companyId);
create index IX_97DE0CF9 on serviceTransactionBankMapping (companyId);
create index IX_60EA587E on serviceTransactionBankMapping (serviceTransactionIndex, companyId);

create index IX_7D038182 on servicestransactions (ServiceIndex, ServiceOptionIndex, companyId);
create index IX_2A9AA7FE on servicestransactions (ServiceIndex, companyId);
create index IX_53EA86CF on servicestransactions (companyId);
create index IX_1D2F2ECA on servicestransactions (subscriptionIdentifierIndex, State, companyId);
create index IX_DF37EC6A on servicestransactions (userIndex, PlanIndex, EndDate, companyId);
create index IX_1101B9E8 on servicestransactions (userIndex, PlanIndex, ServiceIndex, ServiceOptionIndex, State, EndDate, companyId);
create index IX_60BEC0AF on servicestransactions (userIndex, PlanIndex, ServiceIndex, ServiceOptionIndex, State, companyId);
create index IX_4EE44CB5 on servicestransactions (userIndex, PlanIndex, State, EndDate, companyId);
create index IX_497E6342 on servicestransactions (userIndex, PlanIndex, State, companyId);
create index IX_F1AB8371 on servicestransactions (userIndex, ServiceIndex, PlanIndex, State, companyId);
create index IX_625620FD on servicestransactions (userIndex, ServiceIndex, ServiceOptionIndex, companyId);
create index IX_528D92F9 on servicestransactions (userIndex, ServiceIndex, companyId);
create index IX_C99F1F81 on servicestransactions (userIndex, ServiceOptionIndex, State, companyId);
create index IX_9944750A on servicestransactions (userIndex, companyId);

create index IX_44490361 on servicestransupdatehistory (companyId);

create index IX_F6C36F0A on smdprequestlogs (companyId);
create index IX_48739D68 on smdprequestlogs (subscriberid[$COLUMN_LENGTH:75$], apiName[$COLUMN_LENGTH:75$], companyId);
create index IX_82B07E73 on smdprequestlogs (subscriberid[$COLUMN_LENGTH:75$], companyId);
create index IX_963F492C on smdprequestlogs (subscriberindex, companyId);
create index IX_D8095E7D on smdprequestlogs (transactionid[$COLUMN_LENGTH:75$], companyId);

create index IX_59774168 on subscriberRewardPoints (companyId);
create index IX_72B357E8 on subscriberRewardPoints (expiryDate, expired, companyId);
create index IX_3F646223 on subscriberRewardPoints (userIndex, expiryDate, rewardPoint, companyId);

create index IX_FF999C67 on subscriberrewardpointhistory (companyId);
create index IX_8B444F4B on subscriberrewardpointhistory (serviceoptionindex, companyId);

create index IX_1DB884BC on subscriptionIdentifier (companyId);
create index IX_61D5CF6A on subscriptionIdentifier (identifierKey[$COLUMN_LENGTH:75$], identifierValue[$COLUMN_LENGTH:75$], companyId);
create index IX_93494D9C on subscriptionIdentifier (identifierValue[$COLUMN_LENGTH:75$], companyId);
create index IX_AAA9C9DA on subscriptionIdentifier (subscriberIndex, companyId);
create index IX_3F5CD050 on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], companyId);
create index IX_CFBB1C88 on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], identifierValue[$COLUMN_LENGTH:75$], companyId);
create index IX_40B64E7D on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], identifierValue[$COLUMN_LENGTH:75$], subscriptionType[$COLUMN_LENGTH:75$], companyId);
create index IX_398DA045 on subscriptionIdentifier (subscriberIndex, identifierKey[$COLUMN_LENGTH:75$], subscriptionType[$COLUMN_LENGTH:75$], companyId);
create index IX_80C70B4F on subscriptionIdentifier (subscriberIndex, subscriptionType[$COLUMN_LENGTH:75$], companyId);

create index IX_1B5D2432 on switchproductconfigeop (EffectiveDate, companyId);
create index IX_BCF42BFE on switchproductconfigeop (PlanIndex, companyId);
create index IX_3632CAFF on switchproductconfigeop (UserIndex, OperationType[$COLUMN_LENGTH:75$], companyId);
create index IX_8AF06820 on switchproductconfigeop (UserIndex, companyId);
create index IX_620DFD99 on switchproductconfigeop (companyId);

create index IX_705988BE on switchproductconfigeopdetails (PlanChangeRequestIndex, ServiceTransactionIndex, companyId);
create index IX_B6E96CD9 on switchproductconfigeopdetails (PlanChangeRequestIndex, companyId);
create index IX_C2911ACE on switchproductconfigeopdetails (ServiceTransactionIndex, companyId);
create index IX_F75013A4 on switchproductconfigeopdetails (SubscriptionIdentifierIndex, State, companyId);
create index IX_5D0A4416 on switchproductconfigeopdetails (UserIndex, CommandState, companyId);
create index IX_59B14E87 on switchproductconfigeopdetails (UserIndex, ServiceTransactionIndex, companyId);
create index IX_EEC5EF0 on switchproductconfigeopdetails (UserIndex, companyId);
create index IX_99E828C9 on switchproductconfigeopdetails (companyId);

create index IX_B764A019 on userNotificationPreferences (USERINDEX, companyId);
create index IX_AE3BAF20 on userNotificationPreferences (companyId);
create index IX_8722FFFE on userNotificationPreferences (eventName[$COLUMN_LENGTH:75$], USERINDEX, companyId);
create index IX_601A4C5B on userNotificationPreferences (eventName[$COLUMN_LENGTH:75$], companyId);

create index IX_8DA5CA8A on userPromotion (companyId);

create index IX_DCC8FA65 on userbanklog (companyId);

create index IX_ED81E72 on userdetails (AffiliateIndex, companyId);
create index IX_9BA5B659 on userdetails (Email[$COLUMN_LENGTH:75$], companyId);
create index IX_987FDF6D on userdetails (MbrUserindex, companyId);
create index IX_1C9B3175 on userdetails (Mobile[$COLUMN_LENGTH:75$], companyId);
create index IX_3B9C69EB on userdetails (companyId);

create index IX_24608D52 on userdocuments (SubscriberIndex, Document[$COLUMN_LENGTH:75$], companyId);
create index IX_CB6A1275 on userdocuments (companyId);

create index IX_459EA618 on userhierarchy (companyId);
create index IX_414F5008 on userhierarchy (parentsubscriberindex, companyId);
create index IX_441F4501 on userhierarchy (subscriberid[$COLUMN_LENGTH:75$], companyId);
create index IX_90534FDE on userhierarchy (subscriberindex, companyId);

create index IX_742B075D on users (PlanIndex, companyId);
create index IX_FCC15675 on users (UserActive, companyId);
create index IX_70E3DD00 on users (UserId[$COLUMN_LENGTH:75$], companyId);
create index IX_71AE879A on users (companyId);
create index IX_BACE5F63 on users (deviceToken[$COLUMN_LENGTH:75$], companyId);