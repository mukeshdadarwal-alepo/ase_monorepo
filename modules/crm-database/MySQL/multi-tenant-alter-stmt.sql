set FOREIGN_KEY_CHECKS = 0;

-- A Tables Modifications --

-- 1. accountsswitchfees
ALTER TABLE accountsswitchfees ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ACCOUNTSSWITCHFEES_COMPANYID ON accountsswitchfees(companyId);
ALTER TABLE accountsswitchfees DROP INDEX UQ_ACCOUNTSSWITCHFEES_ACCOUNTINDEX;
ALTER TABLE accountsswitchfees ADD UNIQUE INDEX UQ_ACCOUNTSSWITCHFEES_COMPANY_ACCOUNT (ORIGACCOUNTINDEX, DESTACCOUNTINDEX, companyId);

-- 2. actionlog
ALTER TABLE actionlog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ACTIONLOG_COMPANYID ON actionlog(companyId);

-- 3. affiliateallowances
ALTER TABLE affiliateallowances ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AFFILIATEALLOWANCES_COMPANYID ON affiliateallowances(companyId);

-- 4. affiliatecommission
ALTER TABLE affiliatecommission ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AFFILIATECOMMISSION_COMPANYID ON affiliatecommission(companyId);

-- 5. affiliatehierarchy
ALTER TABLE affiliatehierarchy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AFFILIATEHIERARCHY_COMPANYID ON affiliatehierarchy(companyId);

-- 6. affiliateplans
ALTER TABLE affiliateplans ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AFFILIATEPLANS_COMPANYID ON affiliateplans(companyId);

-- 7. affiliates
ALTER TABLE affiliates ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AFFILIATES_COMPANYID ON affiliates(companyId);
ALTER TABLE affiliates DROP INDEX UQ_affiliates_phone;
ALTER TABLE affiliates ADD UNIQUE INDEX UQ_AFFILIATES_PHONE_COMPANY (PHONE, companyId);

-- 8. airtimereversalpolicy
ALTER TABLE airtimereversalpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AIRTIMEREVERSALPOLICY_COMPANYID ON airtimereversalpolicy(companyId);

-- 9. airtimereversals
ALTER TABLE airtimereversals ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AIRTIMEREVERSALS_COMPANYID ON airtimereversals(companyId);

-- 10. airtimetransaction
ALTER TABLE airtimetransaction ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AIRTIMETRANSACTION_COMPANYID ON airtimetransaction(companyId);

-- 11. airtimetransferhistory
ALTER TABLE airtimetransferhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_AIRTIMETRANSFERHISTORY_COMPANYID ON airtimetransferhistory(companyId);

-- 12. announcement
ALTER TABLE announcement ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ANNOUNCEMENT_COMPANYID ON announcement(companyId);

-- B Tables Modifications --

-- 13. bankinstances
ALTER TABLE bankinstances ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BANKINSTANCES_COMPANYID ON bankinstances(companyId);
CREATE INDEX IX_BANKINSTANCES_COMPOSITE ON bankinstances(companyId, SUBSCRIPTIONINDEX, BANKTYPEINDEX);

-- 14. bankinstanceshistory
ALTER TABLE bankinstanceshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BANKINSTANCESHISTORY_COMPANYID ON bankinstanceshistory(companyId);

-- 15. banktypes
ALTER TABLE banktypes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BANKTYPES_COMPANYID ON banktypes(companyId);
ALTER TABLE banktypes DROP INDEX CREDITLIMITTOKENLABEL_UNIQUE;
ALTER TABLE banktypes ADD UNIQUE INDEX UQ_BANKTYPES_LABEL_COMPANY (CREDITLIMITTOKENLABEL, companyId);


-- 16. batchimportedrecords
ALTER TABLE batchimportedrecords ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BATCHIMPORTEDRECORDS_COMPANYID ON batchimportedrecords(companyId);

-- 17. batchimportfiles
ALTER TABLE batchimportfiles ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BATCHIMPORTFILES_COMPANYID ON batchimportfiles(companyId);

-- 18. batchimportlogs
ALTER TABLE batchimportlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BATCHIMPORTLOGS_COMPANYID ON batchimportlogs(companyId);
CREATE INDEX IX_BATCHIMPORTLOGS_IDENTIFIER_COMPANY ON batchimportlogs(Identifier, companyId);

-- 19. billingallowancepromotion
ALTER TABLE billingallowancepromotion ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLINGALLOWANCEPROMOTION_COMPANYID ON billingallowancepromotion(companyId);

-- 20. billingpolicies
ALTER TABLE billingpolicies ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLINGPOLICIES_COMPANYID ON billingpolicies(companyId);
ALTER TABLE billingpolicies DROP INDEX UQ_BILLINGPOLICIES_NAME;
ALTER TABLE billingpolicies ADD UNIQUE INDEX UQ_BILLINGPOLICIES_NAME_COMPANY (BILLINGPOLICYNAME, companyId);

-- 21. billingstatistics
ALTER TABLE billingstatistics ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLINGSTATISTICS_COMPANYID ON billingstatistics(companyId);

-- 22. billingtransactions
ALTER TABLE billingtransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLINGTRANSACTIONS_COMPANYID ON billingtransactions(companyId);

-- 23. billingtransactionshistory
ALTER TABLE billingtransactionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLINGTRANSACTIONSHISTORY_COMPANYID ON billingtransactionshistory(companyId);

-- 24. bills
ALTER TABLE bills ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLS_COMPANYID ON bills(companyId);
ALTER TABLE bills DROP INDEX UQ_BILLS_USER;
ALTER TABLE bills ADD UNIQUE INDEX UQ_BILLS_USER_COMPANY (BILLTYPE, USERINDEX, BILLSTARTDATE, BILLENDDATE, companyId);

-- 25. billshistory
ALTER TABLE billshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLSHISTORY_COMPANYID ON billshistory(companyId);

-- 26. billssections
ALTER TABLE billssections ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLSSECTIONS_COMPANYID ON billssections(companyId);

-- 27. billssectionshistory
ALTER TABLE billssectionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLSSECTIONSHISTORY_COMPANYID ON billssectionshistory(companyId);

-- 28. billtesttarget
ALTER TABLE billtesttarget ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLTESTTARGET_COMPANYID ON billtesttarget(companyId);
ALTER TABLE billtesttarget DROP INDEX BILLTESTTARGETNAME;
ALTER TABLE billtesttarget ADD UNIQUE INDEX UQ_BILLTESTTARGET_NAME_COMPANY (BILLTESTTARGETNAME, companyId);

-- 29. billtestusers
ALTER TABLE billtestusers ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BILLTESTUSERS_COMPANYID ON billtestusers(companyId);

-- 30. blogs
ALTER TABLE blogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_BLOGS_COMPANYID ON blogs(companyId);

-- C Tables Modifications --

-- 31. cashregister
ALTER TABLE cashregister ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CASHREGISTER_COMPANYID ON cashregister(companyId);

-- 32. cashregisteraudit
ALTER TABLE cashregisteraudit ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CASHREGISTERAUDIT_COMPANYID ON cashregisteraudit(companyId);

-- 33. cashregisterledger
ALTER TABLE cashregisterledger ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CASHREGISTERLEDGER_COMPANYID ON cashregisterledger(companyId);

-- 34. charge
ALTER TABLE charge ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CHARGE_COMPANYID ON charge(companyId);

-- 35. chargeableevent
ALTER TABLE chargeableevent ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CHARGEABLEEVENT_COMPANYID ON chargeableevent(companyId);

-- 36. chargepolicy
ALTER TABLE chargepolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CHARGEPOLICY_COMPANYID ON chargepolicy(companyId);

-- 37. chatbotlogs
ALTER TABLE chatbotlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CHATBOTLOGS_COMPANYID ON chatbotlogs(companyId);

-- 38. conffilepaths
ALTER TABLE conffilepaths ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFFILEPATHS_COMPANYID ON conffilepaths(companyId);

-- 39. configurationlogs
ALTER TABLE configurationlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFIGURATIONLOGS_COMPANYID ON configurationlogs(companyId);

-- 40. configurationnodes
ALTER TABLE configurationnodes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFIGURATIONNODES_COMPANYID ON configurationnodes(companyId);

-- 41. configurations
ALTER TABLE configurations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFIGURATIONS_COMPANYID ON configurations(companyId);

-- 42. confnodes
ALTER TABLE confnodes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFNODES_COMPANYID ON confnodes(companyId);

-- 43. confnodetypes
ALTER TABLE confnodetypes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFNODETYPES_COMPANYID ON confnodetypes(companyId);

-- 44. confoperations
ALTER TABLE confoperations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONFOPERATIONS_COMPANYID ON confoperations(companyId);

-- 45. contract
ALTER TABLE contract ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CONTRACT_COMPANYID ON contract(companyId);
ALTER TABLE contract DROP INDEX CONTRACTNAME_UNIQUE;
ALTER TABLE contract ADD UNIQUE INDEX UQ_CONTRACT_NAME_COMPANY (NAME, companyId);

-- 46. correlationids
ALTER TABLE correlationids ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CORRELATIONIDS_COMPANYID ON correlationids(companyId);

-- 47. creditlinestatements
ALTER TABLE creditlinestatements ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CREDITLINESTATEMENTS_COMPANYID ON creditlinestatements(companyId);

-- 48. credittransferhistory
ALTER TABLE credittransferhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CREDITTRANSFERHISTORY_COMPANYID ON credittransferhistory(companyId);

-- 49. credittransferlimits
ALTER TABLE credittransferlimits ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CREDITTRANSFERLIMITS_COMPANYID ON credittransferlimits(companyId);

-- 50. credittransferpolicy
ALTER TABLE credittransferpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CREDITTRANSFERPOLICY_COMPANYID ON credittransferpolicy(companyId);

-- 51. cug
ALTER TABLE cug ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUG_COMPANYID ON cug(companyId);
ALTER TABLE cug DROP INDEX CUGID;
ALTER TABLE cug ADD UNIQUE INDEX UQ_CUG_ID_COMPANY (CUGID, companyId);

-- 52. cugmembers
ALTER TABLE cugmembers ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUGMEMBERS_COMPANYID ON cugmembers(companyId);

-- 53. currencyexchangerates
ALTER TABLE currencyexchangerates ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CURRENCYEXCHANGERATES_COMPANYID ON currencyexchangerates(companyId);

-- 54. customerpasswordpolicy
ALTER TABLE customerpasswordpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUSTOMERPASSWORDPOLICY_COMPANYID ON customerpasswordpolicy(companyId);

-- 55. customerviewhistorytabs
ALTER TABLE customerviewhistorytabs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUSTOMERVIEWHISTORYTABS_COMPANYID ON customerviewhistorytabs(companyId);

-- 56. customerviewtabs
ALTER TABLE customerviewtabs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUSTOMERVIEWTABS_COMPANYID ON customerviewtabs(companyId);

-- 57. customfieldsentity
ALTER TABLE customfieldsentity ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUSTOMFIELDSENTITY_COMPANYID ON customfieldsentity(companyId);

-- 58. customsessionattributes
ALTER TABLE customsessionattributes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_CUSTOMSESSIONATTRIBUTES_COMPANYID ON customsessionattributes(companyId);
ALTER TABLE customsessionattributes DROP INDEX UQ_CSA_ATTRIBUTENAME;
ALTER TABLE customsessionattributes DROP INDEX UQ_CSA_COLUMNNAME;
ALTER TABLE customsessionattributes ADD UNIQUE INDEX UQ_CSA_ATTR_NAME_COMPANY (ATTRIBUTENAME, companyId);
ALTER TABLE customsessionattributes ADD UNIQUE INDEX UQ_CSA_COLUMN_NAME_COMPANY (COLUMNNAME, companyId);


-- D Tables Modifications --

-- 61. datatableviewpreferences
ALTER TABLE datatableviewpreferences ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DATATABLEVIEWPREFERENCES_COMPANYID ON datatableviewpreferences(companyId);

-- 62. deletedtroubleticketshistory
ALTER TABLE deletedtroubleticketshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DELETEDTROUBLETICKETSHISTORY_COMPANYID ON deletedtroubleticketshistory(companyId);

-- 63. discountcaptransactions
ALTER TABLE discountcaptransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DISCOUNTCAPTRANSACTIONS_COMPANYID ON discountcaptransactions(companyId);

-- 64. discountpolicies
ALTER TABLE discountpolicies ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DISCOUNTPOLICIES_COMPANYID ON discountpolicies(companyId);
ALTER TABLE discountpolicies DROP INDEX UQ_DISCOUNTPOLICIES_NAME;
ALTER TABLE discountpolicies ADD UNIQUE INDEX UQ_DISCOUNTPOLICIES_NAME_COMPANY (DISCOUNTPOLICYNAME, companyId);

-- 65. dscnotifications
ALTER TABLE dscnotifications ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DSCNOTIFICATIONS_COMPANYID ON dscnotifications(companyId);

-- E Tables Modifications --

-- 66. entitylocks
ALTER TABLE entitylocks ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ENTITYLOCKS_COMPANYID ON entitylocks(companyId);

-- 67. event
ALTER TABLE event ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_EVENT_COMPANYID ON event(companyId);
ALTER TABLE event DROP PRIMARY KEY;
ALTER TABLE event ADD COLUMN eventIndex INT AUTO_INCREMENT PRIMARY KEY FIRST,ADD UNIQUE KEY UK_EVENT_NAME_COMPANY (EVENTNAME, companyId);

-- 68. eventtype
ALTER TABLE eventtype ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_EVENTTYPE_COMPANYID ON eventtype(companyId);

-- 69. exporttemplate
ALTER TABLE exporttemplate ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_EXPORTTEMPLATE_COMPANYID ON exporttemplate(companyId);
ALTER TABLE exporttemplate DROP INDEX TEMPLATENAME_UNIQUE;
ALTER TABLE exporttemplate ADD UNIQUE INDEX UQ_EXPORTTEMPLATE_NAME_COMPANY (TEMPLATENAME, companyId);

-- F Tables Modifications --

-- 70. failedaccountinglog
ALTER TABLE failedaccountinglog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FAILEDACCOUNTINGLOG_COMPANYID ON failedaccountinglog(companyId);

-- 71. feestype
ALTER TABLE feestype ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FEESTYPE_COMPANYID ON feestype(companyId);
ALTER TABLE feestype DROP INDEX NAME_UNIQUE;
ALTER TABLE feestype ADD UNIQUE INDEX UQ_FEESTYPE_NAME_COMPANY (NAME, companyId);

-- 72. financialtransactions
ALTER TABLE financialtransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FINANCIALTRANSACTIONS_COMPANYID ON financialtransactions(companyId);
CREATE INDEX IX_FINANCIALTRANSACTIONS_COMPOSITE ON financialtransactions(companyId, USERINDEX);

-- 73. financialtransactionshistory
ALTER TABLE financialtransactionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FINANCIALTRANSACTIONSHISTORY_COMPANYID ON financialtransactionshistory(companyId);

-- 74. freezeaccountpolicy
ALTER TABLE freezeaccountpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FREEZEACCOUNTPOLICY_COMPANYID ON freezeaccountpolicy(companyId);
ALTER TABLE freezeaccountpolicy DROP INDEX FREEZEACCOUNTPOLICYNAME_UNIQUE;
ALTER TABLE freezeaccountpolicy ADD UNIQUE INDEX UQ_FREEZEACCOUNTPOLICY_NAME_COMPANY (FREEZEACCOUNTPOLICYNAME, companyId);

-- 75. freezerequests
ALTER TABLE freezerequests ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_FREEZEREQUESTS_COMPANYID ON freezerequests(companyId);
CREATE INDEX IX_FREEZEREQUESTS_COMPOSITE ON freezerequests(companyId, SUBSCRIBERINDEX);

-- H Tables Modifications --

-- 76. holidaypolicy
ALTER TABLE holidaypolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_HOLIDAYPOLICY_COMPANYID ON holidaypolicy(companyId);
ALTER TABLE holidaypolicy DROP INDEX UQ_HOLIDAYPOLICY;
ALTER TABLE holidaypolicy ADD UNIQUE INDEX UQ_HOLIDAYPOLICY_NAME_COMPANY (HOLIDAYPOLICYNAME, companyId);

-- I Tables Modifications --

-- 77. instalmentcharge
ALTER TABLE instalmentcharge ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INSTALMENTCHARGE_COMPANYID ON instalmentcharge(companyId);
CREATE INDEX IX_INSTALMENTCHARGE_COMPOSITE ON instalmentcharge(companyId, USERINDEX);

-- 78. instalmentchargehistory
ALTER TABLE instalmentchargehistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INSTALMENTCHARGEHISTORY_COMPANYID ON instalmentchargehistory(companyId);

-- 79. intermediatebills
ALTER TABLE intermediatebills ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INTERMEDIATEBILLS_COMPANYID ON intermediatebills(companyId);
ALTER TABLE intermediatebills DROP INDEX UQ_BILLS_USER;
ALTER TABLE intermediatebills ADD UNIQUE INDEX UQ_BILLS_USER_COMPANY (BILLTYPE, USERINDEX, BILLSTARTDATE, BILLENDDATE, companyId);

-- 80. intermediatebillssections
ALTER TABLE intermediatebillssections ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INTERMEDIATEBILLSSECTIONS_COMPANYID ON intermediatebillssections(companyId);

-- 81. internetusageactivity
ALTER TABLE internetusageactivity ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INTERNETUSAGEACTIVITY_COMPANYID ON internetusageactivity(companyId);

-- 82. inventorydepletionthreshold
ALTER TABLE inventorydepletionthreshold ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYDEPLETIONTHRESHOLD_COMPANYID ON inventorydepletionthreshold(companyId);

-- 83. inventorylockrecords
ALTER TABLE inventorylockrecords ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYLOCKRECORDS_COMPANYID ON inventorylockrecords(companyId);

-- 84. inventoryrepository
ALTER TABLE inventoryrepository ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYREPOSITORY_COMPANYID ON inventoryrepository(companyId);
ALTER TABLE inventoryrepository DROP INDEX INVENTORYITEM;
ALTER TABLE inventoryrepository DROP INDEX SERIAL_NUMBER;
ALTER TABLE inventoryrepository ADD UNIQUE INDEX UQ_INVENTORYITEM_COMPANY (INVENTORYITEM, companyId);
ALTER TABLE inventoryrepository ADD UNIQUE INDEX UQ_SERIALNUMBER_COMPANY (SERIALNUMBER, companyId);

-- 85. inventoryrepositoryhistory
ALTER TABLE inventoryrepositoryhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYREPOSITORYHISTORY_COMPANYID ON inventoryrepositoryhistory(companyId);

-- 86. inventorytype
ALTER TABLE inventorytype ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYTYPE_COMPANYID ON inventorytype(companyId);
ALTER TABLE inventorytype DROP INDEX UQ_INVENTORYTYPE_NAME;
ALTER TABLE inventorytype ADD UNIQUE INDEX UQ_INVENTORYTYPE_NAME_COMPANY (INVENTORYTYPENAME, companyId);

-- 87. inventorytypeconfig
ALTER TABLE inventorytypeconfig ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_INVENTORYTYPECONFIG_COMPANYID ON inventorytypeconfig(companyId);

-- L Tables Modifications --

-- 88. languageresources
ALTER TABLE languageresources ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LANGUAGERESOURCES_COMPANYID ON languageresources(companyId);
ALTER TABLE languageresources DROP PRIMARY KEY;
ALTER TABLE languageresources ADD PRIMARY KEY (LANGUAGEKEY, LOCALE, companyId);

-- 89. licensevalidationusercount
ALTER TABLE licensevalidationusercount ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LICENSEVALIDATIONUSERCOUNT_COMPANYID ON licensevalidationusercount(companyId);

-- 90. locationplanmappings
ALTER TABLE locationplanmappings ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LOCATIONPLANMAPPINGS_COMPANYID ON locationplanmappings(companyId);

-- 91. logedintableauclientip
ALTER TABLE logedintableauclientip ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LOGEDINTABLEAUCLIENTIP_COMPANYID ON logedintableauclientip(companyId);
ALTER TABLE logedintableauclientip DROP INDEX clientIp_UNIQUE;
ALTER TABLE logedintableauclientip ADD UNIQUE INDEX UQ_CLIENTIP_COMPANY (clientIp, companyId);

-- 92. logintracker
ALTER TABLE logintracker ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LOGINTRACKER_COMPANYID ON logintracker(companyId);

-- 93. logpaths
ALTER TABLE logpaths ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_LOGPATHS_COMPANYID ON logpaths(companyId);

-- M Tables Modifications --

-- 94. manualbilling
ALTER TABLE manualbilling ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MANUALBILLING_COMPANYID ON manualbilling(companyId);
CREATE INDEX IX_MANUALBILLING_COMPOSITE ON manualbilling(companyId, USERINDEX);

-- 95. manualbillinghistory
ALTER TABLE manualbillinghistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MANUALBILLINGHISTORY_COMPANYID ON manualbillinghistory(companyId);

-- 96. manualpromotion
ALTER TABLE manualpromotion ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MANUALPROMOTION_COMPANYID ON manualpromotion(companyId);

-- 97. mediationedr
ALTER TABLE mediationedr ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MEDIATIONEDR_COMPANYID ON mediationedr(companyId);
CREATE INDEX IX_MEDIATIONEDR_COMPOSITE ON mediationedr(companyId, SubscriberId);

-- 98. mediationedrhistory
ALTER TABLE mediationedrhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MEDIATIONEDRHISTORY_COMPANYID ON mediationedrhistory(companyId);

-- 99. mediationedrusagedetails
ALTER TABLE mediationedrusagedetails ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MEDIATIONEDRUSAGEDETAILS_COMPANYID ON mediationedrusagedetails(companyId);

-- N Tables Modifications --

-- 100. notificationlogs
ALTER TABLE notificationlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_NOTIFICATIONLOGS_COMPANYID ON notificationlogs(companyId);

-- 101. notifications
ALTER TABLE notifications ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_NOTIFICATIONS_COMPANYID ON notifications(companyId);

-- O Tables Modifications --

-- 102. operationactionshistory
ALTER TABLE operationactionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_OPERATIONACTIONSHISTORY_COMPANYID ON operationactionshistory(companyId);

-- 103. operationlimits
ALTER TABLE operationlimits ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_OPERATIONLIMITS_COMPANYID ON operationlimits(companyId);

-- 104. operationserrorhistory
ALTER TABLE operationserrorhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_OPERATIONSERRORHISTORY_COMPANYID ON operationserrorhistory(companyId);

-- 105. operationsevent
ALTER TABLE operationsevent ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_OPERATIONSEVENT_COMPANYID ON operationsevent(companyId);

-- 106. operationshistory
ALTER TABLE operationshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_OPERATIONSHISTORY_COMPANYID ON operationshistory(companyId);

-- P Tables Modifications --

-- 107. packageadvisor
ALTER TABLE packageadvisor ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PACKAGEADVISOR_COMPANYID ON packageadvisor(companyId);

-- 108. parametermapping
ALTER TABLE parametermapping ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PARAMETERMAPPING_COMPANYID ON parametermapping(companyId);

-- 109. passwordhistory
ALTER TABLE passwordhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PASSWORDHISTORY_COMPANYID ON passwordhistory(companyId);

-- 110. paymentallocation
ALTER TABLE paymentallocation ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTALLOCATION_COMPANYID ON paymentallocation(companyId);

-- 111. paymentgatewayconfig
ALTER TABLE paymentgatewayconfig ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTGATEWAYCONFIG_COMPANYID ON paymentgatewayconfig(companyId);
ALTER TABLE paymentgatewayconfig DROP INDEX gatewayName;
ALTER TABLE paymentgatewayconfig DROP INDEX gatewayIdentifier;
ALTER TABLE paymentgatewayconfig ADD UNIQUE INDEX UQ_GATEWAY_NAME_COMPANY (gatewayName, companyId);
ALTER TABLE paymentgatewayconfig ADD UNIQUE INDEX UQ_GATEWAY_IDENTIFIER_COMPANY (gatewayIdentifier, companyId);

-- 112. paymentgatewayparameters
ALTER TABLE paymentgatewayparameters ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTGATEWAYPARAMETERS_COMPANYID ON paymentgatewayparameters(companyId);

-- 113. payments
ALTER TABLE payments ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTS_COMPANYID ON payments(companyId);
CREATE INDEX IX_PAYMENTS_COMPOSITE ON payments(companyId, USERINDEX);

-- 114. paymentshistory
ALTER TABLE paymentshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTSHISTORY_COMPANYID ON paymentshistory(companyId);

-- 115. pinhistory
ALTER TABLE pinhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PINHISTORY_COMPANYID ON pinhistory(companyId);

-- 116. plans
ALTER TABLE plans ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PLANS_COMPANYID ON plans(companyId);
ALTER TABLE plans DROP INDEX UQ_PLANS;
ALTER TABLE plans ADD UNIQUE INDEX UQ_PLANS_NAME_COMPANY (PLANNAME, companyId);

-- 117. planserviceoptions											 
ALTER TABLE planserviceoptions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PLANSERVICEOPTIONS_COMPANYID ON planserviceoptions(companyId);

-- 118. plpmembers
ALTER TABLE plpmembers ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PLPMEMBERS_COMPANYID ON plpmembers(companyId);

-- 119. portletfieldspermission
ALTER TABLE portletfieldspermission ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PORTLETFIELDSPERMISSION_COMPANYID ON portletfieldspermission(companyId);

-- 120. portletfieldstable
ALTER TABLE portletfieldstable ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PORTLETFIELDSTABLE_COMPANYID ON portletfieldstable(companyId);

-- 121. productlocation
ALTER TABLE productlocation ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PRODUCTLOCATION_COMPANYID ON productlocation(companyId);

-- 122. proformabilling
ALTER TABLE proformabilling ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROFORMABILLING_COMPANYID ON proformabilling(companyId);

-- 123. promotionaloffer
ALTER TABLE promotionaloffer ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROMOTIONALOFFER_COMPANYID ON promotionaloffer(companyId);
ALTER TABLE promotionaloffer DROP INDEX UQ_PROMOTIONALOFFERNAME;
ALTER TABLE promotionaloffer ADD UNIQUE INDEX UQ_PROMOTIONALOFFER_NAME_COMPANY (PROMOTIONALOFFERNAME, companyId);

-- 124. promotionalpolicy
ALTER TABLE promotionalpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROMOTIONALPOLICY_COMPANYID ON promotionalpolicy(companyId);
ALTER TABLE promotionalpolicy DROP INDEX UQ_PROMOTIONALPOLICYNAME;
ALTER TABLE promotionalpolicy ADD UNIQUE INDEX UQ_PROMOTIONALPOLICY_NAME_COMPANY (NAME, companyId);

-- 125. promotionhistory
ALTER TABLE promotionhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROMOTIONHISTORY_COMPANYID ON promotionhistory(companyId);

-- 126. provisioninglogs
ALTER TABLE provisioninglogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROVISIONINGLOGS_COMPANYID ON provisioninglogs(companyId);

-- Q Tables Modifications 
--

-- 127. qrcode
ALTER TABLE qrcode ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_QRCODE_COMPANYID ON qrcode(companyId);

-- 128. qrcodehistory
ALTER TABLE qrcodehistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_QRCODEHISTORY_COMPANYID ON qrcodehistory(companyId);

-- R Tables Modifications 
--

-- 129. rateplan
ALTER TABLE rateplan ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_RATEPLAN_COMPANYID ON rateplan(companyId);

-- 130. rateplanperiod
ALTER TABLE rateplanperiod ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_RATEPLANPERIOD_COMPANYID ON rateplanperiod(companyId);

-- 131. ratereferencetables
ALTER TABLE ratereferencetables ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_RATEREFERENCETABLES_COMPANYID ON ratereferencetables(companyId);

-- 132. recurringgifttransfer
ALTER TABLE recurringgifttransfer ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_RECURRINGGIFTTRANSFER_COMPANYID ON recurringgifttransfer(companyId);

-- 133. refillhistoryallowance
ALTER TABLE refillhistoryallowance ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REFILLHISTORYALLOWANCE_COMPANYID ON refillhistoryallowance(companyId);

-- 134. refillhistorylog
ALTER TABLE refillhistorylog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REFILLHISTORYLOG_COMPANYID ON refillhistorylog(companyId);

-- 135. reportrolemapping
ALTER TABLE reportrolemapping ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REPORTROLEMAPPING_COMPANYID ON reportrolemapping(companyId);

-- 136. reports
ALTER TABLE reports ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REPORTS_COMPANYID ON reports(companyId);

-- 137. revenuesharingtransactions
ALTER TABLE revenuesharingtransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REVENUESHARINGTRANSACTIONS_COMPANYID ON revenuesharingtransactions(companyId);

-- 138. revenuesharingtranshist
ALTER TABLE revenuesharingtranshist ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REVENUESHARINGTRANSHIST_COMPANYID ON revenuesharingtranshist(companyId);

-- R Tables Modifications (continued) 
--

-- 139. rewardpointpolicies
ALTER TABLE rewardpointpolicies ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REWARDPOINTPOLICIES_COMPANYID ON rewardpointpolicies(companyId);
ALTER TABLE rewardpointpolicies DROP INDEX UQ_REWARDPOINTPOLICY_PLANINDEX;
ALTER TABLE rewardpointpolicies ADD UNIQUE INDEX UQ_REWARDPOINTPOLICY_PLAN_COMPANY (PLANINDEX, companyId);

-- 140. rolloverpolicies
ALTER TABLE rolloverpolicies ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ROLLOVERPOLICIES_COMPANYID ON rolloverpolicies(companyId);

-- S Tables Modifications 
--

-- 141. salesorder
ALTER TABLE salesorder ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SALESORDER_COMPANYID ON salesorder(companyId);

-- 142. salesorderdetail
ALTER TABLE salesorderdetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SALESORDERDETAIL_COMPANYID ON salesorderdetail(companyId);

-- 143. salesreturn
ALTER TABLE salesreturn ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SALESRETURN_COMPANYID ON salesreturn(companyId);

-- 144. salesreturndetail
ALTER TABLE salesreturndetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SALESRETURNDETAIL_COMPANYID ON salesreturndetail(companyId);

-- 145. servernodes
ALTER TABLE servernodes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVERNODES_COMPANYID ON servernodes(companyId);

-- 146. serviceallowances
ALTER TABLE serviceallowances ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICEALLOWANCES_COMPANYID ON serviceallowances(companyId);

-- 147. serviceparameters
ALTER TABLE serviceparameters ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICEPARAMETERS_COMPANYID ON serviceparameters(companyId);

-- 148. services
ALTER TABLE services ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICES_COMPANYID ON services(companyId);
ALTER TABLE services DROP INDEX UQ_SERVICES_NAME;
ALTER TABLE services ADD UNIQUE INDEX UQ_SERVICES_NAME_COMPANY (SERVICENAME, companyId);

-- 149. servicestatushistory
ALTER TABLE servicestatushistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICESTATUSHISTORY_COMPANYID ON servicestatushistory(companyId);

-- 150. sessions
ALTER TABLE sessions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SESSIONS_COMPANYID ON sessions(companyId);

-- 151. smdprequestlogs
ALTER TABLE smdprequestlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SMDPREQUESTLOGS_COMPANYID ON smdprequestlogs(companyId);

-- 152. smppconfigurations
ALTER TABLE smppconfigurations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SMPPCONFIGURATIONS_COMPANYID ON smppconfigurations(companyId);

-- 153. stocktransferhistory
ALTER TABLE stocktransferhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERHISTORY_COMPANYID ON stocktransferhistory(companyId);

-- 154. stocktransferitems
ALTER TABLE stocktransferitems ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERITEMS_COMPANYID ON stocktransferitems(companyId);

-- 155. stocktransfernotedetail
ALTER TABLE stocktransfernotedetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERNOTEDETAIL_COMPANYID ON stocktransfernotedetail(companyId);

-- 156. stocktransfernotes
ALTER TABLE stocktransfernotes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERNOTES_COMPANYID ON stocktransfernotes(companyId);

-- 157. stocktransferpolicy
ALTER TABLE stocktransferpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERPOLICY_COMPANYID ON stocktransferpolicy(companyId);
ALTER TABLE stocktransferpolicy DROP INDEX UQ_STOCKTRANSFER_NAME_AFFINDEX;
ALTER TABLE stocktransferpolicy ADD UNIQUE INDEX UQ_STOCKTRANSFER_NAME_AFF_COMPANY (STOCKTRANSFERPOLICYNAME, AFFILIATEINDEX, companyId);

-- 158. subscriberotplog
ALTER TABLE subscriberotplog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIBEROTPLOG_COMPANYID ON subscriberotplog(companyId);

-- 159. subscriberrewardpointhistory
ALTER TABLE subscriberrewardpointhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIBERREWARDPOINTHISTORY_COMPANYID ON subscriberrewardpointhistory(companyId);

-- 160. subscriberrewardpoints
ALTER TABLE subscriberrewardpoints ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIBERREWARDPOINTS_COMPANYID ON subscriberrewardpoints(companyId);

-- 161. subscriptionidentifier
ALTER TABLE subscriptionidentifier ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIPTIONIDENTIFIER_COMPANYID ON subscriptionidentifier(companyId);
CREATE INDEX IX_SUBSCRIPTIONIDENTIFIER_COMPOSITE ON subscriptionidentifier(companyId, SUBSCRIBERINDEX);

-- 162. subscriptionidentifierhistory
ALTER TABLE subscriptionidentifierhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIPTIONIDENTIFIERHISTORY_COMPANYID ON subscriptionidentifierhistory(companyId);

-- 163. subscriptions
ALTER TABLE subscriptions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIPTIONS_COMPANYID ON subscriptions(companyId);
ALTER TABLE subscriptions DROP INDEX MSISDN;
ALTER TABLE subscriptions DROP INDEX IMSI;
ALTER TABLE subscriptions ADD UNIQUE INDEX UQ_SUBSCRIPTIONS_MSISDN_COMPANY (MSISDN, companyId);
ALTER TABLE subscriptions ADD UNIQUE INDEX UQ_SUBSCRIPTIONS_IMSI_COMPANY (IMSI, companyId);

-- 164. subscriptionshistory
ALTER TABLE subscriptionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSCRIPTIONSHISTORY_COMPANYID ON subscriptionshistory(companyId);

-- T Tables Modifications --

-- 165. tagsandtokens
ALTER TABLE tagsandtokens ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TAGSANDTOKENS_COMPANYID ON tagsandtokens(companyId);

-- 166. taxtypes
ALTER TABLE taxtypes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TAXTYPES_COMPANYID ON taxtypes(companyId);
ALTER TABLE taxtypes DROP INDEX UQ_TAXTYPES_NAME;
ALTER TABLE taxtypes ADD UNIQUE INDEX UQ_TAXTYPES_NAME_COMPANY (NAME, companyId);

-- 167. troubleticketcategory
ALTER TABLE troubleticketcategory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TROUBLETICKETCATEGORY_COMPANYID ON troubleticketcategory(companyId);

-- 168. troubleticketescalationrule
ALTER TABLE troubleticketescalationrule ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TROUBLETICKETESCALATIONRULE_COMPANYID ON troubleticketescalationrule(companyId);

-- 169. troubletickets
ALTER TABLE troubletickets ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TROUBLETICKETS_COMPANYID ON troubletickets(companyId);
CREATE INDEX IX_TROUBLETICKETS_COMPOSITE ON troubletickets(companyId, USERINDEX);

-- 170. troubleticketshistory
ALTER TABLE troubleticketshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TROUBLETICKETSHISTORY_COMPANYID ON troubleticketshistory(companyId);

-- U Tables Modifications --

-- 171. unbilledtransactions
ALTER TABLE unbilledtransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_UNBILLEDTRANSACTIONS_COMPANYID ON unbilledtransactions(companyId);

-- 172. unbilledtransactionshistory
ALTER TABLE unbilledtransactionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_UNBILLEDTRANSACTIONSHISTORY_COMPANYID ON unbilledtransactionshistory(companyId);

-- 173. usageactivityrange
ALTER TABLE usageactivityrange ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USAGEACTIVITYRANGE_COMPANYID ON usageactivityrange(companyId);

-- 174. useraccumulatedays
ALTER TABLE useraccumulatedays ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERACCUMULATEDAYS_COMPANYID ON useraccumulatedays(companyId);

-- 175. useraccumulatedayshistory
ALTER TABLE useraccumulatedayshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERACCUMULATEDAYSHISTORY_COMPANYID ON useraccumulatedayshistory(companyId);

-- 176. userbanklog
ALTER TABLE userbanklog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERBANKLOG_COMPANYID ON userbanklog(companyId);

-- 177. userbankloghistory
ALTER TABLE userbankloghistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERBANKLOGHISTORY_COMPANYID ON userbankloghistory(companyId);

-- 178. userdetails
ALTER TABLE userdetails ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERDETAILS_COMPANYID ON userdetails(companyId);
CREATE INDEX IX_USERDETAILS_COMPOSITE ON userdetails(companyId, EMAIL);

-- 179. userdetailshistory
ALTER TABLE userdetailshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERDETAILSHISTORY_COMPANYID ON userdetailshistory(companyId);

-- 180. userdocuments
ALTER TABLE userdocuments ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERDOCUMENTS_COMPANYID ON userdocuments(companyId);

-- 181. usergroupextended
ALTER TABLE usergroupextended ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERGROUPEXTENDED_COMPANYID ON usergroupextended(companyId);

-- 182. usergroupowner
ALTER TABLE usergroupowner ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERGROUPOWNER_COMPANYID ON usergroupowner(companyId);

-- 183. userhierarchy
ALTER TABLE userhierarchy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERHIERARCHY_COMPANYID ON userhierarchy(companyId);

-- 184. useroperationlock
ALTER TABLE useroperationlock ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USEROPERATIONLOCK_COMPANYID ON useroperationlock(companyId);

-- 185. userpromotion
ALTER TABLE userpromotion ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERPROMOTION_COMPANYID ON userpromotion(companyId);

-- W, Z Tables Modifications --

-- 186. webpaymentlogs
ALTER TABLE webpaymentlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_WEBPAYMENTLOGS_COMPANYID ON webpaymentlogs(companyId);

-- 187. zoneratenames
ALTER TABLE zoneratenames ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ZONERATENAMES_COMPANYID ON zoneratenames(companyId);
ALTER TABLE zoneratenames DROP INDEX UQ_ZONERATE_NAME;
ALTER TABLE zoneratenames ADD UNIQUE INDEX UQ_ZONERATE_NAME_COMPANY (ZONERATENAME, companyId);

-- 188. zonerates
ALTER TABLE zonerates ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ZONERATES_COMPANYID ON zonerates(companyId);

-- 189. testbills
ALTER TABLE testbills ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTBILLS_COMPANYID ON testbills(companyId);
ALTER TABLE testbills DROP INDEX UQ_BILLS_USER;
ALTER TABLE testbills ADD UNIQUE INDEX UQ_TESTBILLS_USER_COMPANY (BILLTYPE, USERINDEX, BILLSTARTDATE, BILLENDDATE, CREATEDATE, companyId);

-- 190. testbillshistory
ALTER TABLE testbillshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTBILLSHISTORY_COMPANYID ON testbillshistory(companyId);
CREATE INDEX IX_TESTBILLSHISTORY_COMPOSITE ON testbillshistory(companyId, USERINDEX);

-- 191. testbillssections
ALTER TABLE testbillssections ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTBILLSSECTIONS_COMPANYID ON testbillssections(companyId);
CREATE INDEX IX_TESTBILLSSECTIONS_COMPOSITE ON testbillssections(companyId, BILLINDEX);

-- 192. testbillssectionshistory
ALTER TABLE testbillssectionshistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTBILLSSECTIONSHISTORY_COMPANYID ON testbillssectionshistory(companyId);
CREATE INDEX IX_TESTBILLSSECTIONSHISTORY_COMPOSITE ON testbillssectionshistory(companyId, BILLINDEX);

-- 193. testinstalmentcharge
ALTER TABLE testinstalmentcharge ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTINSTALMENTCHARGE_COMPANYID ON testinstalmentcharge(companyId);
CREATE INDEX IX_TESTINSTALMENTCHARGE_COMPOSITE ON testinstalmentcharge(companyId, USERINDEX);

-- 194. testpaymentallocation
ALTER TABLE testpaymentallocation ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TESTPAYMENTALLOCATION_COMPANYID ON testpaymentallocation(companyId);
CREATE INDEX IX_TESTPAYMENTALLOCATION_COMPOSITE ON testpaymentallocation(companyId, USERINDEX);

-- 195. taxtypesextended
ALTER TABLE taxtypesextended ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TAXTYPESEXTENDED_COMPANYID ON taxtypesextended(companyId);

-- 196. serviceoptionfees
-- ALTER TABLE serviceoptionfees ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
-- CREATE INDEX IX_SERVICEOPTIONFEES_COMPANYID ON serviceoptionfees(companyId);
-- ALTER TABLE serviceoptionfees DROP INDEX UQ_SERVICESOPTION_FEETYPE;
-- ALTER TABLE serviceoptionfees ADD UNIQUE INDEX UQ_SERVICESOPTION_FEETYPE_COMPANY (SERVICEOPTIONINDEX, FEETYPEINDEX, companyId);

-- 197. serviceoptioncontractfees
ALTER TABLE serviceoptioncontractfees ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICEOPTIONCONTRACTFEES_COMPANYID ON serviceoptioncontractfees(companyId);

-- 198. servicestransactions
ALTER TABLE servicestransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICESTRANSACTIONS_COMPANYID ON servicestransactions(companyId);
CREATE INDEX IX_SERVICESTRANSACTIONS_COMPOSITE ON servicestransactions(companyId, USERINDEX);

-- 199. servicestransactionshist
ALTER TABLE servicestransactionshist ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICESTRANSACTIONSHIST_COMPANYID ON servicestransactionshist(companyId);

-- 200. servicestransupdatehistory
ALTER TABLE servicestransupdatehistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICESTRANSUPDATEHISTORY_COMPANYID ON servicestransupdatehistory(companyId);

-- 201. servicetransactionbankmapping
ALTER TABLE servicetransactionbankmapping ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICETRANSACTIONBANKMAPPING_COMPANYID ON servicetransactionbankmapping(companyId);

-- 202. systemactionhistory
ALTER TABLE systemactionhistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SYSTEMACTIONHISTORY_COMPANYID ON systemactionhistory(companyId);

-- 203. systemconfigurations
ALTER TABLE systemconfigurations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SYSTEMCONFIGURATIONS_COMPANYID ON systemconfigurations(companyId);
ALTER TABLE systemconfigurations DROP PRIMARY KEY;
ALTER TABLE systemconfigurations ADD PRIMARY KEY (CONFIGKEY, CONFIGGROUP, SUBSYSTEMINDEX, companyId);

-- 204. systemuserextended
ALTER TABLE systemuserextended ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SYSTEMUSEREXTENDED_COMPANYID ON systemuserextended(companyId);
ALTER TABLE systemuserextended DROP INDEX USERID_UNIQUE;
ALTER TABLE systemuserextended ADD UNIQUE INDEX UQ_SYSTEMUSEREXTENDED_USERID_COMPANY (USERID, companyId);
ALTER TABLE systemuserextended DROP INDEX UQ_systemuserextended_mobile;
ALTER TABLE systemuserextended ADD UNIQUE KEY UQ_systemuserextended_mobile_company (MOBILE, companyId);

-- 205. ticketattachments
ALTER TABLE ticketattachments ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TICKETATTACHMENTS_COMPANYID ON ticketattachments(companyId);

-- 206. tickethierarchy
ALTER TABLE tickethierarchy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TICKETHIERARCHY_COMPANYID ON tickethierarchy(companyId);

-- 207. ttreplydept
ALTER TABLE ttreplydept ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TTREPLYDEPT_COMPANYID ON ttreplydept(companyId);

-- 208. ttstandardreply
ALTER TABLE ttstandardreply ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TTSTANDARDREPLY_COMPANYID ON ttstandardreply(companyId);

-- 209. ttappliedescalationrule
ALTER TABLE ttappliedescalationrule ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TTAPPLIEDESCALATIONRULE_COMPANYID ON ttappliedescalationrule(companyId);

-- 210. ttsubcategorydept
ALTER TABLE ttsubcategorydept ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TTSUBCATEGORYDEPT_COMPANYID ON ttsubcategorydept(companyId);

-- 211. ttsubcategory
-- ALTER TABLE ttsubcategory
-- ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
-- CREATE INDEX IX_TTSUBCATEGORY_COMPANYID ON ttsubcategory(companyId);

-- 212. users
ALTER TABLE users ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERS_COMPANYID ON users(companyId);
ALTER TABLE users DROP INDEX UQ_USERS_LOGIN;
ALTER TABLE users ADD UNIQUE INDEX UQ_USERS_LOGIN_COMPANY (USERID, companyId);

-- 213. usershistory
ALTER TABLE usershistory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERSHISTORY_COMPANYID ON usershistory(companyId);

-- 214. usernotificationpreferences
ALTER TABLE usernotificationpreferences ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_USERNOTIFICATIONPREFERENCES_COMPANYID ON usernotificationpreferences(companyId);

-- 215. subsystems
ALTER TABLE subsystems ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SUBSYSTEMS_COMPANYID ON subsystems(companyId);
ALTER TABLE subsystems DROP INDEX UQ_SUBSYSTEMS;
ALTER TABLE subsystems ADD UNIQUE INDEX UQ_SUBSYSTEMS_COMPOSITE (SUBSYSTEMINDEX, SUBSYSTEMID, SUBSYSTEMTYPE, companyId);

-- 216. rolemapping
ALTER TABLE rolemapping ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ROLEMAPPING_COMPANYID ON rolemapping(companyId);

-- 217. pipelinebeanshells
ALTER TABLE pipelinebeanshells ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PIPELINEBEANSHELLS_COMPANYID ON pipelinebeanshells(companyId);

-- 218. pipelineoperations
ALTER TABLE pipelineoperations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PIPELINEOPERATIONS_COMPANYID ON pipelineoperations(companyId);

-- 219. pipelineprocessors
ALTER TABLE pipelineprocessors ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PIPELINEPROCESSORS_COMPANYID ON pipelineprocessors(companyId);

-- 221. messageattributes
ALTER TABLE messageattributes ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_MESSAGEATTRIBUTES_COMPANYID ON messageattributes(companyId);

-- 222. tableauvalidator
ALTER TABLE tableauvalidator ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TABLEAUVALIDATOR_COMPANYID ON tableauvalidator(companyId);

-- 223. traceconfigurations
ALTER TABLE traceconfigurations ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TRACECONFIGURATIONS_COMPANYID ON traceconfigurations(companyId);

-- 224. packageadvisorlog
ALTER TABLE packageadvisorlog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PACKAGEADVISORLOG_COMPANYID ON packageadvisorlog(companyId);
ALTER TABLE packageadvisorlog DROP INDEX sessionID_UNIQUE;
ALTER TABLE packageadvisorlog ADD UNIQUE INDEX UQ_PACKAGEADVISORLOG_SESSION_COMPANY (sessionID, companyId);

-- 225. packageadvisoractivitylog
ALTER TABLE packageadvisoractivitylog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PACKAGEADVISORACTIVITYLOG_COMPANYID ON packageadvisoractivitylog(companyId);

-- 226. dispatchorder
ALTER TABLE dispatchorder ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DISPATCHORDER_COMPANYID ON dispatchorder(companyId);

-- 227. dispatchorderdetail
ALTER TABLE dispatchorderdetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DISPATCHORDERDETAIL_COMPANYID ON dispatchorderdetail(companyId);

-- 228. dunningnotificationlogs
ALTER TABLE dunningnotificationlogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_DUNNINGNOTIFICATIONLOGS_COMPANYID ON dunningnotificationlogs(companyId);

-- 229. escalationjob
ALTER TABLE escalationjob ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_ESCALATIONJOB_COMPANYID ON escalationjob(companyId);

-- 230. externaltransactionlog
ALTER TABLE externaltransactionlog ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_EXTERNALTRANSACTIONLOG_COMPANYID ON externaltransactionlog(companyId);

-- 231. paymentpromotionpolicy
ALTER TABLE paymentpromotionpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTPROMOTIONPOLICY_COMPANYID ON paymentpromotionpolicy(companyId);

-- 232. paymentpromotionpolicydetail
ALTER TABLE paymentpromotionpolicydetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PAYMENTPROMOTIONPOLICYDETAIL_COMPANYID ON paymentpromotionpolicydetail(companyId);

-- 233. plancontractmapping
ALTER TABLE plancontractmapping ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PLANCONTRACTMAPPING_COMPANYID ON plancontractmapping(companyId);

-- 234. provisioningretrylogs
ALTER TABLE provisioningretrylogs ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROVISIONINGRETRYLOGS_COMPANYID ON provisioningretrylogs(companyId);

-- 235. provisioningtargetparameters
ALTER TABLE provisioningtargetparameters ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROVISIONINGTARGETPARAMETERS_COMPANYID ON provisioningtargetparameters(companyId);

-- 236. provisioningtargets
ALTER TABLE provisioningtargets ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROVISIONINGTARGETS_COMPANYID ON provisioningtargets(companyId);

-- 237. provisioningtransactions
ALTER TABLE provisioningtransactions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PROVISIONINGTRANSACTIONS_COMPANYID ON provisioningtransactions(companyId);

-- 238. publicholidays
ALTER TABLE publicholidays ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_PUBLICHOLIDAYS_COMPANYID ON publicholidays(companyId);

-- 239. rewardpointsstatement
ALTER TABLE rewardpointsstatement ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_REWARDPOINTSSTATEMENT_COMPANYID ON rewardpointsstatement(companyId);

-- 240. serviceoptions
ALTER TABLE serviceoptions ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICEOPTIONS_COMPANYID ON serviceoptions(companyId);

-- 241. serviceoptionsfees
ALTER TABLE serviceoptionsfees ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SERVICEOPTIONSFEES_COMPANYID ON serviceoptionsfees(companyId);

-- 242. sqlquery
ALTER TABLE sqlquery ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SQLQUERY_COMPANYID ON sqlquery(companyId);

-- 243. stocktransferpolicydetail
ALTER TABLE stocktransferpolicydetail ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_STOCKTRANSFERPOLICYDETAIL_COMPANYID ON stocktransferpolicydetail(companyId);

-- 244. switchproductconfigeop
ALTER TABLE switchproductconfigeop ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SWITCHPRODUCTCONFIGEOP_COMPANYID ON switchproductconfigeop(companyId);

-- 245. switchproductconfigeopdetails
ALTER TABLE switchproductconfigeopdetails ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_SWITCHPRODUCTCONFIGEOPDETAILS_COMPANYID ON switchproductconfigeopdetails(companyId);

-- 246. tieredtariff
ALTER TABLE tieredtariff ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TIEREDTARIFF_COMPANYID ON tieredtariff(companyId);

-- 247. tieredtariffpolicy
ALTER TABLE tieredtariffpolicy ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TIEREDTARIFFPOLICY_COMPANYID ON tieredtariffpolicy(companyId);

-- 248. troubleticketsubcategory
ALTER TABLE troubleticketsubcategory ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_TROUBLETICKETSUBCATEGORY_COMPANYID ON troubleticketsubcategory(companyId);

-- 249. webpaymentrequestparams
ALTER TABLE webpaymentrequestparams ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_WEBPAYMENTREQUESTPARAMS_COMPANYID ON webpaymentrequestparams(companyId);

-- 250. webpaymentresponseparams
ALTER TABLE webpaymentresponseparams ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_WEBPAYMENTRESPONSEPARAMS_COMPANYID ON webpaymentresponseparams(companyId);

-- 251. webpaymentretryresponse
ALTER TABLE webpaymentretryresponse ADD COLUMN companyId INT NOT NULL DEFAULT 0 COMMENT 'Company ID for multi-tenancy';
CREATE INDEX IX_WEBPAYMENTRETRYRESPONSE_COMPANYID ON webpaymentretryresponse(companyId);

set FOREIGN_KEY_CHECKS = 1;