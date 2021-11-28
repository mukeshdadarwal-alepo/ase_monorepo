--liquibase formatted sql

--changeset Liquibase:createTables stripComments="true"
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
set FOREIGN_KEY_CHECKS = 0;
CREATE TABLE accountinglog (
  ALEPOEDRID varchar(253) NOT NULL COMMENT 'Unique ID associated with each EDR',
  PARENTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Unique ID associated with each Parent Session',
  NASIDENTIFIER varchar(16) DEFAULT NULL COMMENT 'NAS client identifier (NAS IP address).',
  NASPORT int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Client-Port-ID. The port number of the NAS client.',
  ACCTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute Acct-Session-ID',
  ACCTSTATUSTYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute Account-Status-Type (START/STOP).',
  ACCTTIMEMARK int(11) NOT NULL COMMENT 'Round Time to hour when stop was received.',
  ACCTDATE datetime DEFAULT NULL COMMENT 'The actual time when Accounting request was received. ',
  USERID varchar(253) DEFAULT NULL COMMENT 'User ID of the user making the session/call.',
  ACCTAUTHENTIC smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute Acct-Authentic.',
  ISPSERVICE smallint(6) DEFAULT '0' COMMENT 'ISP Service type values are 1/PPP/SLIP/CSLIP/TELNET/RLOGIN/SHELL/EXEC.',
  SERVICETYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Service Type',
  FRAMEDPROTOCOL smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Protocol',
  FRAMEDCOMPRESSION smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Compression',
  FRAMEDADDRESS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Address',
  LOGINSERVICE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Login-Service',
  LOGINHOST int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Login-Host',
  ACCTDELAYTIME int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Delay-Time ( 1 = N/A).',
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Session-Time. Session length in seconds.',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Input-Octets. Number of output words.',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Output-Octets. Number of input words.',
  NASPORTTYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - NAS-Port-Type',
  ACCTTERMINATECAUSE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Terminate-Cause',
  CALLERID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute - Calling-Station-ID',
  CALLLEG smallint(6) DEFAULT NULL COMMENT 'Value of the Radius Attribute - CALL LEG',
  CALLEDSTATIONID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute - Called-Station-ID.',
  ORIGINALUSERID varchar(253) DEFAULT NULL COMMENT 'The Original User ID for Accounting.',
  ACCTCHARGE double DEFAULT NULL COMMENT 'The account charged',
  TIMECHARGED bigint(20) DEFAULT NULL COMMENT 'The time charged',
  BYTESCHARGED bigint(20) DEFAULT NULL COMMENT 'The bytes charged',
  DOLLARBANKDEDUCTED double DEFAULT NULL COMMENT 'The dollar bank deducted',
  TIMEBANKDEDUCTED int(11) DEFAULT NULL COMMENT 'The time bank deducted',
  KBBANKDEDUCTED bigint(20) DEFAULT NULL COMMENT 'The KB bank deducted',
  USERNAME varchar(253) DEFAULT NULL COMMENT 'Name of the user making the session/call.',
  USAGESECTIONCODE smallint(6) DEFAULT NULL COMMENT 'The usage section code',
  SUPPLIERID varchar(50) DEFAULT NULL COMMENT 'The supplier ID',
  BUYNUMBERPREFIX varchar(250) DEFAULT NULL COMMENT 'Buy number prefix',
  SELLNUMBERPREFIX varchar(250) DEFAULT NULL COMMENT 'Sell number prefix',
  CALLSUCCESS smallint(6) DEFAULT '1' COMMENT 'Call success',
  BUYCHARGE double DEFAULT NULL COMMENT 'buy charge',
  EVENTTIMESTAMP int(11) DEFAULT NULL COMMENT 'Value of the Radius Attribute - EventTimeStamp received in Accounting request.',
  RATED smallint(6) DEFAULT '0' COMMENT 'RATED',
  TIEREDTARIFFNAME varchar(50) DEFAULT NULL COMMENT 'Name of the tiered tariff',
  LOGGEDBYINTERIMPACKET smallint(6) DEFAULT '0' COMMENT 'Logged by interim packet',
  NASPORTID varchar(253) DEFAULT NULL COMMENT 'Port ID of the NAS.',
  AUTHORITATIVE smallint(6) NOT NULL COMMENT 'Specifies if the record logged in the table was authoritative or not.',
  PDFID varchar(253) DEFAULT NULL COMMENT 'Value of PDF ID',
  SDFID varchar(253) DEFAULT NULL COMMENT 'Value of SDF ID',
  CUGID varchar(28) DEFAULT NULL COMMENT 'The CUG ID',
  VOLUMEQUOTALOG smallint(6) DEFAULT '0' COMMENT 'Volume quota log',
  CLASS varchar(253) DEFAULT NULL COMMENT 'This is used to store the location information for affiliate',
  AFFCOMMISSIONINSERTED smallint(6) DEFAULT '0' COMMENT 'This is used to store affiliate commission inserted',
  NASLOCATION varchar(20) DEFAULT NULL COMMENT 'This is used to store the location of NAS',
  ACCTPACKETSIN double DEFAULT NULL COMMENT 'This is used to store input Packets',
  ACCTPACKETSOUT double DEFAULT NULL COMMENT 'This is used to store the output Packets',
  ACCTMULTISESSIONID varchar(253) DEFAULT NULL COMMENT 'This is used to store parent-child session',
  RADIUSSERVERNAME varchar(120) DEFAULT NULL COMMENT 'This is used to store name of AAA server',
  CUSTOMFIELD1 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD2 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD3 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD4 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD5 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD6 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD7 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD8 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD9 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD10 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  FRAMEDINTERFACEID varchar(25) DEFAULT NULL COMMENT 'This Attribute indicates the IPv6 interface identifier to be configured for the user',
  FRAMEDIPV6PREFIX varchar(64) DEFAULT NULL COMMENT 'This Attribute indicates an IPv6 prefix (and corresponding route) to be configured for the user',
  BANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'The bank deducted',
  SHAREDBANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'The shared bank deducted',
  SERVICEIDENTIFIER int(11) NOT NULL COMMENT 'The service identifier',
  RATINGGROUPIDENTIFIER int(11) NOT NULL COMMENT 'The rating group identifier',
  RERATED int(1) DEFAULT NULL COMMENT 'Rerate indicator',
  POLICYNAME varchar(52) DEFAULT NULL COMMENT 'The policy name',
  SUBSCRIPTIONINDEX int(20) DEFAULT '0' COMMENT 'The subscription index',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'The application ID',
  CONNECTFEE int(11) DEFAULT '0' COMMENT 'The connect fee',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'The identifier is in international E.164 format (e.g., MSISDN)',
  IMSI varchar(16) DEFAULT NULL COMMENT 'The identifier is in international IMSI format. ',
  ECI varchar(16) DEFAULT NULL COMMENT 'This identifier is ECI',
  ACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'Acct-Input-Octets + Acct-Output-Octets',
  DESTINATIONHOST varchar(52) DEFAULT NULL COMMENT 'The destination host',
  DESTINATIONREALM varchar(52) DEFAULT NULL COMMENT 'The destination realm',
  ORIGINHOST varchar(52) DEFAULT NULL COMMENT 'The Origin host',
  ORIGINREALM varchar(52) DEFAULT NULL COMMENT 'The Origin realm',
  DURATION int(11) DEFAULT '0' COMMENT 'Duration of the call or session',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a SIP URI.',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a Network Access Identifier ( NAI).',
  ORIGINATINGPARTYADDRESS varchar(255) DEFAULT NULL COMMENT 'Used for IMS call and this column is the address of calling party',
  DESTINATIONPARTYADDRESS varchar(255) DEFAULT NULL COMMENT 'Used for IMS call and this column is the address of called party',
  NUMBERPREFIX varchar(255) DEFAULT NULL COMMENT 'this column is called party prefix which is configured in Zonerate',
  EVENTSCHARGED varchar(128) DEFAULT NULL COMMENT 'Events Charged',
  CHARGELABEL varchar(255) DEFAULT NULL COMMENT 'column is use to store chargelabel at initial request',
  OperatorName varchar(128) DEFAULT NULL COMMENT 'Operator Name',
  PRIMARY KEY (ALEPOEDRID,ACCTTIMEMARK),
  KEY ACCOUNTINGLOG_USER (USERID,ACCTDATE),
  KEY ACCOUNTINGLOG_USAGESECTION (USAGESECTIONCODE),
  KEY FRAMEDADDRESS_IDX (FRAMEDADDRESS),
  KEY ACCTDATE_IDX (ACCTDATE),
  KEY ACCOUNTINGLOG_USERINDEX (USERID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of sessions/calls of all the customers.'
PARTITION BY RANGE  COLUMNS(ACCTTIMEMARK)
(PARTITION P_403218_061 VALUES LESS THAN (403218) ENGINE = InnoDB,
 PARTITION P_403962_062 VALUES LESS THAN (403962) ENGINE = InnoDB,
 PARTITION P_404658_063 VALUES LESS THAN (404658) ENGINE = InnoDB,
 PARTITION P_405402_064 VALUES LESS THAN (405402) ENGINE = InnoDB,
 PARTITION P_406122_065 VALUES LESS THAN (406122) ENGINE = InnoDB,
 PARTITION P_406866_066 VALUES LESS THAN (406866) ENGINE = InnoDB,
 PARTITION P_407586_067 VALUES LESS THAN (407586) ENGINE = InnoDB,
 PARTITION P_408330_068 VALUES LESS THAN (408330) ENGINE = InnoDB,
 PARTITION P_409074_069 VALUES LESS THAN (409074) ENGINE = InnoDB,
 PARTITION P_409794_070 VALUES LESS THAN (409794) ENGINE = InnoDB,
 PARTITION P_410538_071 VALUES LESS THAN (410538) ENGINE = InnoDB,
 PARTITION P_411258_072 VALUES LESS THAN (411258) ENGINE = InnoDB,
 PARTITION P_412002_073 VALUES LESS THAN (412002) ENGINE = InnoDB,
 PARTITION P_412746_074 VALUES LESS THAN (412746) ENGINE = InnoDB,
 PARTITION P_413418_075 VALUES LESS THAN (413418) ENGINE = InnoDB,
 PARTITION P_414162_076 VALUES LESS THAN (414162) ENGINE = InnoDB,
 PARTITION P_414882_077 VALUES LESS THAN (414882) ENGINE = InnoDB,
 PARTITION P_415626_078 VALUES LESS THAN (415626) ENGINE = InnoDB,
 PARTITION P_416346_079 VALUES LESS THAN (416346) ENGINE = InnoDB,
 PARTITION P_417090_080 VALUES LESS THAN (417090) ENGINE = InnoDB,
 PARTITION P_417834_081 VALUES LESS THAN (417834) ENGINE = InnoDB,
 PARTITION P_418554_082 VALUES LESS THAN (418554) ENGINE = InnoDB,
 PARTITION P_419298_083 VALUES LESS THAN (419298) ENGINE = InnoDB,
 PARTITION P_420018_084 VALUES LESS THAN (420018) ENGINE = InnoDB,
 PARTITION P_420762_085 VALUES LESS THAN (420762) ENGINE = InnoDB,
 PARTITION P_421506_086 VALUES LESS THAN (421506) ENGINE = InnoDB,
 PARTITION P_422178_087 VALUES LESS THAN (422178) ENGINE = InnoDB,
 PARTITION P_422922_088 VALUES LESS THAN (422922) ENGINE = InnoDB,
 PARTITION P_423642_089 VALUES LESS THAN (423642) ENGINE = InnoDB,
 PARTITION P_424386_090 VALUES LESS THAN (424386) ENGINE = InnoDB,
 PARTITION P_425106_091 VALUES LESS THAN (425106) ENGINE = InnoDB,
 PARTITION P_425850_092 VALUES LESS THAN (425850) ENGINE = InnoDB,
 PARTITION P_426594_093 VALUES LESS THAN (426594) ENGINE = InnoDB,
 PARTITION P_427314_094 VALUES LESS THAN (427314) ENGINE = InnoDB,
 PARTITION P_428058_095 VALUES LESS THAN (428058) ENGINE = InnoDB,
 PARTITION P_428778_096 VALUES LESS THAN (428778) ENGINE = InnoDB,
 PARTITION P_429522_097 VALUES LESS THAN (429522) ENGINE = InnoDB,
 PARTITION P_430266_098 VALUES LESS THAN (430266) ENGINE = InnoDB,
 PARTITION P_430938_099 VALUES LESS THAN (430938) ENGINE = InnoDB,
 PARTITION P_431682_100 VALUES LESS THAN (431682) ENGINE = InnoDB,
 PARTITION P_432402_101 VALUES LESS THAN (432402) ENGINE = InnoDB,
 PARTITION P_433146_102 VALUES LESS THAN (433146) ENGINE = InnoDB,
 PARTITION P_433866_103 VALUES LESS THAN (433866) ENGINE = InnoDB,
 PARTITION P_434610_104 VALUES LESS THAN (434610) ENGINE = InnoDB,
 PARTITION P_435354_105 VALUES LESS THAN (435354) ENGINE = InnoDB,
 PARTITION P_436074_106 VALUES LESS THAN (436074) ENGINE = InnoDB,
 PARTITION P_436818_107 VALUES LESS THAN (436818) ENGINE = InnoDB,
 PARTITION P_437538_108 VALUES LESS THAN (437538) ENGINE = InnoDB,
 PARTITION P_438282_109 VALUES LESS THAN (438282) ENGINE = InnoDB,
 PARTITION P_439026_110 VALUES LESS THAN (439026) ENGINE = InnoDB,
 PARTITION P_439722_111 VALUES LESS THAN (439722) ENGINE = InnoDB,
 PARTITION P_440466_112 VALUES LESS THAN (440466) ENGINE = InnoDB,
 PARTITION P_441186_113 VALUES LESS THAN (441186) ENGINE = InnoDB,
 PARTITION P_441930_114 VALUES LESS THAN (441930) ENGINE = InnoDB,
 PARTITION P_442650_115 VALUES LESS THAN (442650) ENGINE = InnoDB,
 PARTITION P_443394_116 VALUES LESS THAN (443394) ENGINE = InnoDB,
 PARTITION P_444138_117 VALUES LESS THAN (444138) ENGINE = InnoDB,
 PARTITION P_444858_118 VALUES LESS THAN (444858) ENGINE = InnoDB,
 PARTITION P_445602_119 VALUES LESS THAN (445602) ENGINE = InnoDB,
 PARTITION P_446322_120 VALUES LESS THAN (446322) ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE accountingloghistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The Date on which AccountingLog records was deleted.',
  ALEPOEDRID varchar(253) NOT NULL COMMENT 'Unique ID associated with each EDR',
  PARENTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Unique ID associated with each Parent Session',
  NASIDENTIFIER varchar(16) DEFAULT NULL COMMENT 'NAS client identifier (NAS IP address).',
  NASPORT int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Client-Port-ID. The port number of the NAS client.',
  ACCTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute Acct-Session-ID',
  ACCTSTATUSTYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute Account-Status-Type (START/STOP).',
  ACCTTIMEMARK int(11) NOT NULL COMMENT 'Round Time to hour when stop was received.',
  ACCTDATE datetime DEFAULT NULL COMMENT 'The actual time when Accounting request was received. ',
  USERID varchar(253) DEFAULT NULL COMMENT 'User ID of the user making the session/call.',
  ACCTAUTHENTIC smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute Acct-Authentic.',
  ISPSERVICE smallint(6) DEFAULT '0' COMMENT 'ISP Service type values are 1/PPP/SLIP/CSLIP/TELNET/RLOGIN/SHELL/EXEC.',
  SERVICETYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Service Type',
  FRAMEDPROTOCOL smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Protocol',
  FRAMEDCOMPRESSION smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Compression',
  FRAMEDADDRESS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Framed-Address',
  LOGINSERVICE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Login-Service',
  LOGINHOST int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Login-Host',
  ACCTDELAYTIME int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Delay-Time ( 1 = N/A).',
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Session-Time. Session length in seconds.',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Input-Octets. Number of output words.',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Output-Octets. Number of input words.',
  NASPORTTYPE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - NAS-Port-Type',
  ACCTTERMINATECAUSE smallint(6) DEFAULT '0' COMMENT 'Value of the Radius Attribute - Acct-Terminate-Cause',
  CALLERID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute - Calling-Station-ID',
  CALLLEG smallint(6) DEFAULT NULL COMMENT 'Value of Call Leg',
  CALLEDSTATIONID varchar(253) DEFAULT NULL COMMENT 'Value of the Radius Attribute - Called-Station-ID.',
  ORIGINALUSERID varchar(253) DEFAULT NULL COMMENT 'The Original User ID for Accounting.',
  ACCTCHARGE double DEFAULT NULL COMMENT 'The account charged',
  TIMECHARGED bigint(20) DEFAULT NULL COMMENT 'The time charged',
  BYTESCHARGED bigint(20) DEFAULT NULL COMMENT 'The bytes charged',
  DOLLARBANKDEDUCTED double DEFAULT NULL COMMENT 'The dollar bank deducted',
  TIMEBANKDEDUCTED int(11) DEFAULT NULL COMMENT 'The time bank deducted',
  KBBANKDEDUCTED bigint(20) DEFAULT NULL COMMENT 'The KB bank deducted',
  USERNAME varchar(253) DEFAULT NULL COMMENT 'Name of the user making the session/call.',
  USAGESECTIONCODE smallint(6) DEFAULT NULL COMMENT 'The usage section code',
  SUPPLIERID varchar(50) DEFAULT NULL COMMENT 'The supplier ID',
  BUYNUMBERPREFIX varchar(250) DEFAULT NULL COMMENT 'Buy number prefix',
  SELLNUMBERPREFIX varchar(250) DEFAULT NULL COMMENT 'Sell number prefix',
  CALLSUCCESS smallint(6) DEFAULT '1' COMMENT 'Call success',
  BUYCHARGE double DEFAULT NULL COMMENT 'Buy charge',
  EVENTTIMESTAMP int(11) DEFAULT NULL COMMENT 'Value of the Radius Attribute - EventTimeStamp received in Accounting request.',
  RATED smallint(6) DEFAULT '0' COMMENT 'Defines EDR is rated or not',
  TIEREDTARIFFNAME varchar(50) DEFAULT NULL COMMENT 'The name of the tiered tariff',
  LOGGEDBYINTERIMPACKET smallint(6) DEFAULT '0' COMMENT 'Logged by interim packet',
  NASPORTID varchar(253) DEFAULT NULL COMMENT 'Port ID of the NAS.',
  AUTHORITATIVE smallint(6) DEFAULT '1' COMMENT 'Specifies if the record logged in the table was authoritative or not.',
  PDFID varchar(253) DEFAULT NULL COMMENT 'Value of PDF ID',
  SDFID varchar(253) DEFAULT NULL COMMENT 'Value of SDF ID',
  CUGID varchar(28) DEFAULT NULL COMMENT 'The CUG ID',
  VOLUMEQUOTALOG smallint(6) DEFAULT '0' COMMENT 'The volume quota log',
  CLASS varchar(253) DEFAULT NULL COMMENT 'This is used to store the location information for affiliate',
  AFFCOMMISSIONINSERTED smallint(6) DEFAULT '0' COMMENT 'This is used to store affiliate commission inserted',
  NASLOCATION varchar(20) DEFAULT NULL COMMENT 'This is used to store the location of NAS',
  ACCTPACKETSIN double DEFAULT NULL COMMENT 'This is used to store input Packets',
  ACCTPACKETSOUT double DEFAULT NULL COMMENT 'This is used to store the output Packets',
  ACCTMULTISESSIONID varchar(253) DEFAULT NULL COMMENT 'This is used to store parent-child session',
  RADIUSSERVERNAME varchar(120) DEFAULT NULL COMMENT 'This is used to store name of AAA server',
  CUSTOMFIELD1 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD2 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD3 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD4 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD5 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD6 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD7 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD8 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD9 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  CUSTOMFIELD10 varchar(253) DEFAULT NULL COMMENT 'This is customizable information field',
  FRAMEDINTERFACEID varchar(25) DEFAULT NULL COMMENT 'This Attribute indicates the IPv6 interface identifier to be configured for the user',
  FRAMEDIPV6PREFIX varchar(64) DEFAULT NULL COMMENT 'This Attribute indicates an IPv6 prefix (and corresponding route) to be configured for the user',
  BANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'The bank deducted',
  SHAREDBANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'The shared bank deducted',
  SERVICEIDENTIFIER int(11) NOT NULL COMMENT 'The service identifier',
  RATINGGROUPIDENTIFIER int(11) NOT NULL COMMENT 'The rating group identifier',
  RERATED int(1) DEFAULT NULL COMMENT 'Rerated indicator',
  POLICYNAME varchar(52) DEFAULT NULL COMMENT 'The policy name',
  SUBSCRIPTIONINDEX int(20) DEFAULT '0' COMMENT 'The subscription index',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'The application ID',
  CONNECTFEE int(11) DEFAULT '0' COMMENT 'The connect fee',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'The identifier is in international E.164 format (e.g., MSISDN)',
  IMSI varchar(16) DEFAULT NULL COMMENT 'The identifier is in international IMSI format. ',
  ECI varchar(16) DEFAULT NULL COMMENT 'This is identifier for ECI',
  ACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'Acct-Input-Octets + Acct-Output-Octets',
  DESTINATIONHOST varchar(52) DEFAULT NULL COMMENT 'The destination host',
  DESTINATIONREALM varchar(52) DEFAULT NULL COMMENT 'The destination realm',
  ORIGINHOST varchar(52) DEFAULT NULL COMMENT 'The Origin host',
  ORIGINREALM varchar(52) DEFAULT NULL COMMENT 'The Origin realm',
  DURATION int(11) DEFAULT '0' COMMENT 'Duration of the call or session',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a SIP URI.',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a Network Access Identifier ( NAI).',
  ORIGINATINGPARTYADDRESS varchar(255) DEFAULT NULL COMMENT 'Used for IMS call and this column is the address of calling party',
  DESTINATIONPARTYADDRESS varchar(255) DEFAULT NULL COMMENT 'Used for IMS call and this column is the address of called party',
  NUMBERPREFIX varchar(255) DEFAULT NULL COMMENT 'This column is called party prefix which is configured in Zonerate',
  EVENTSCHARGED varchar(128) DEFAULT NULL COMMENT 'Events Charged',
  CHARGELABEL varchar(255) DEFAULT NULL COMMENT 'column is use to store chargelabel at initial request',
  OperatorName varchar(128) DEFAULT NULL COMMENT 'Operator Name',
  PRIMARY KEY (HISTORYDATE,ALEPOEDRID,ACCTTIMEMARK)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of sessions/calls of all the customers that are deleted.'
PARTITION BY RANGE  COLUMNS(ACCTTIMEMARK)
(PARTITION P_403218_061 VALUES LESS THAN (403218) ENGINE = InnoDB,
 PARTITION P_403962_062 VALUES LESS THAN (403962) ENGINE = InnoDB,
 PARTITION P_404658_063 VALUES LESS THAN (404658) ENGINE = InnoDB,
 PARTITION P_405402_064 VALUES LESS THAN (405402) ENGINE = InnoDB,
 PARTITION P_406122_065 VALUES LESS THAN (406122) ENGINE = InnoDB,
 PARTITION P_406866_066 VALUES LESS THAN (406866) ENGINE = InnoDB,
 PARTITION P_407586_067 VALUES LESS THAN (407586) ENGINE = InnoDB,
 PARTITION P_408330_068 VALUES LESS THAN (408330) ENGINE = InnoDB,
 PARTITION P_409074_069 VALUES LESS THAN (409074) ENGINE = InnoDB,
 PARTITION P_409794_070 VALUES LESS THAN (409794) ENGINE = InnoDB,
 PARTITION P_410538_071 VALUES LESS THAN (410538) ENGINE = InnoDB,
 PARTITION P_411258_072 VALUES LESS THAN (411258) ENGINE = InnoDB,
 PARTITION P_412002_073 VALUES LESS THAN (412002) ENGINE = InnoDB,
 PARTITION P_412746_074 VALUES LESS THAN (412746) ENGINE = InnoDB,
 PARTITION P_413418_075 VALUES LESS THAN (413418) ENGINE = InnoDB,
 PARTITION P_414162_076 VALUES LESS THAN (414162) ENGINE = InnoDB,
 PARTITION P_414882_077 VALUES LESS THAN (414882) ENGINE = InnoDB,
 PARTITION P_415626_078 VALUES LESS THAN (415626) ENGINE = InnoDB,
 PARTITION P_416346_079 VALUES LESS THAN (416346) ENGINE = InnoDB,
 PARTITION P_417090_080 VALUES LESS THAN (417090) ENGINE = InnoDB,
 PARTITION P_417834_081 VALUES LESS THAN (417834) ENGINE = InnoDB,
 PARTITION P_418554_082 VALUES LESS THAN (418554) ENGINE = InnoDB,
 PARTITION P_419298_083 VALUES LESS THAN (419298) ENGINE = InnoDB,
 PARTITION P_420018_084 VALUES LESS THAN (420018) ENGINE = InnoDB,
 PARTITION P_420762_085 VALUES LESS THAN (420762) ENGINE = InnoDB,
 PARTITION P_421506_086 VALUES LESS THAN (421506) ENGINE = InnoDB,
 PARTITION P_422178_087 VALUES LESS THAN (422178) ENGINE = InnoDB,
 PARTITION P_422922_088 VALUES LESS THAN (422922) ENGINE = InnoDB,
 PARTITION P_423642_089 VALUES LESS THAN (423642) ENGINE = InnoDB,
 PARTITION P_424386_090 VALUES LESS THAN (424386) ENGINE = InnoDB,
 PARTITION P_425106_091 VALUES LESS THAN (425106) ENGINE = InnoDB,
 PARTITION P_425850_092 VALUES LESS THAN (425850) ENGINE = InnoDB,
 PARTITION P_426594_093 VALUES LESS THAN (426594) ENGINE = InnoDB,
 PARTITION P_427314_094 VALUES LESS THAN (427314) ENGINE = InnoDB,
 PARTITION P_428058_095 VALUES LESS THAN (428058) ENGINE = InnoDB,
 PARTITION P_428778_096 VALUES LESS THAN (428778) ENGINE = InnoDB,
 PARTITION P_429522_097 VALUES LESS THAN (429522) ENGINE = InnoDB,
 PARTITION P_430266_098 VALUES LESS THAN (430266) ENGINE = InnoDB,
 PARTITION P_430938_099 VALUES LESS THAN (430938) ENGINE = InnoDB,
 PARTITION P_431682_100 VALUES LESS THAN (431682) ENGINE = InnoDB,
 PARTITION P_432402_101 VALUES LESS THAN (432402) ENGINE = InnoDB,
 PARTITION P_433146_102 VALUES LESS THAN (433146) ENGINE = InnoDB,
 PARTITION P_433866_103 VALUES LESS THAN (433866) ENGINE = InnoDB,
 PARTITION P_434610_104 VALUES LESS THAN (434610) ENGINE = InnoDB,
 PARTITION P_435354_105 VALUES LESS THAN (435354) ENGINE = InnoDB,
 PARTITION P_436074_106 VALUES LESS THAN (436074) ENGINE = InnoDB,
 PARTITION P_436818_107 VALUES LESS THAN (436818) ENGINE = InnoDB,
 PARTITION P_437538_108 VALUES LESS THAN (437538) ENGINE = InnoDB,
 PARTITION P_438282_109 VALUES LESS THAN (438282) ENGINE = InnoDB,
 PARTITION P_439026_110 VALUES LESS THAN (439026) ENGINE = InnoDB,
 PARTITION P_439722_111 VALUES LESS THAN (439722) ENGINE = InnoDB,
 PARTITION P_440466_112 VALUES LESS THAN (440466) ENGINE = InnoDB,
 PARTITION P_441186_113 VALUES LESS THAN (441186) ENGINE = InnoDB,
 PARTITION P_441930_114 VALUES LESS THAN (441930) ENGINE = InnoDB,
 PARTITION P_442650_115 VALUES LESS THAN (442650) ENGINE = InnoDB,
 PARTITION P_443394_116 VALUES LESS THAN (443394) ENGINE = InnoDB,
 PARTITION P_444138_117 VALUES LESS THAN (444138) ENGINE = InnoDB,
 PARTITION P_444858_118 VALUES LESS THAN (444858) ENGINE = InnoDB,
 PARTITION P_445602_119 VALUES LESS THAN (445602) ENGINE = InnoDB,
 PARTITION P_446322_120 VALUES LESS THAN (446322) ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE accountsswitchfees (
  ACCOUNTSSWITCHFEESINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Plan Switching Policy.',
  ORIGACCOUNTINDEX int(11) DEFAULT '0' COMMENT 'The source plan index.',
  DESTACCOUNTINDEX int(11) DEFAULT '0' COMMENT 'The destination plan index to which the user will be moved.',
  CHARGE double DEFAULT '0' COMMENT 'The Switching Charge. The amount that will be charged when a user is moved between the source and destination Product.',
  SERVICESSETUPFEE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, Charge Setup fee of the Add On Service associated with the destination Product.',
  SWITCHGLCODE int(11) DEFAULT '508' COMMENT 'The General Ledger Code or section code to associate with the Plan Switching.',
  ADMINIMMEDIATE smallint(6) DEFAULT NULL COMMENT 'If set to 1,  Admin can change Plan immediately.',
  ADMINPERIODEND smallint(6) DEFAULT NULL COMMENT 'If set to 1, Admin can change Plan at end of billing period.',
  USERIMMEDIATE smallint(6) DEFAULT NULL COMMENT 'If set to 1, User can change his Plan immediately.',
  USERPERIODEND smallint(6) DEFAULT NULL COMMENT 'If set to 1, Plan changed at the end of billing period.',
  RESETCYCLECOUNTONSWITCH smallint(6) NOT NULL DEFAULT '1' COMMENT 'If set to 1, the cycle count for charging services is reset to 1, if set to 0, the count continues.',
  NOREFUNDONSWITCH smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, if the destination plan charges are lesser than the source plan, the customer is refunded the excess amount while switching, if set to 0, the excess amount is not refunded.',
  ACCOUNTRESETREMAINBANK smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the banks associated with customer are reset according to the destination plan, if set to 0, the customer continues to use the banks that were associated with him while switching.',
  CARRYOVERBANK smallint(6) DEFAULT '0' COMMENT 'If set to 1, the banks will be carried over on the switched plan',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD1 int(11) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD2 int(11) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD3 int(11) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD4 int(11) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD5 int(11) DEFAULT NULL COMMENT 'Customizable field',
  PRIMARY KEY (ACCOUNTSSWITCHFEESINDEX),
  UNIQUE KEY UQ_ACCOUNTSSWITCHFEES_ACCOUNTINDEX (ORIGACCOUNTINDEX,DESTACCOUNTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains charges and related configurations associated with Plan Switching Policies.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE actionlog (
  ACTIONLOGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Action log',
  ACTIONTIME datetime NOT NULL COMMENT 'Time when action was performed',
  USERID varchar(253) DEFAULT NULL COMMENT 'ID of system user who performed the operation',
  OPERATION smallint(6) DEFAULT '0' COMMENT 'The activity performed under operation add, update or delete',
  TABLENAME varchar(64) DEFAULT NULL COMMENT 'Table name on which operation was performed',
  RECORDID varchar(512) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  ACTIONLOGDATA varchar(4000) DEFAULT NULL COMMENT 'The complete data of operation',
  IPAddress bigint(10) DEFAULT NULL COMMENT 'Store IP of performer',
  PRIMARY KEY (ACTIONLOGINDEX,ACTIONTIME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level'
PARTITION BY RANGE  COLUMNS(ACTIONTIME)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE affiliatecommission (
  AFFILIATECOMMISSIONINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index number',
  AFFILIATEUSERINDEX int(11) DEFAULT NULL COMMENT 'Index number of Affiliate from affilatetable',
  BILLINDEX int(11) DEFAULT NULL COMMENT 'Bill index number',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user used to denote the affiliate.It is one of the UserId from the users present in the system.',
  COMMISSIONAMOUNT double DEFAULT NULL COMMENT 'Commission Amt',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date of Creation of Affiliate',
  COMMISSIONPER int(11) DEFAULT NULL COMMENT 'Commission percentage',
  LOCATIONID bigint(20) NOT NULL COMMENT 'Location ID number',
  PRIMARY KEY (AFFILIATECOMMISSIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations associated with affiliates.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE affiliatehierarchy (
  AFFILIATEINDEX int(11) NOT NULL,
  AFFILIATENAME varchar(45) DEFAULT NULL,
  PARENTAFFILIATEINDEX int(11) NOT NULL,
  ROOTPARENT int(11) NOT NULL,
  ISROOT smallint(6) DEFAULT '0',
  NOOFCHILDALLOWED int(6) DEFAULT '0',
  LEVEL int(11) DEFAULT '0',
  CHILDHIERARCHYDATA varchar(4000) DEFAULT '',
  PRIMARY KEY (AFFILIATEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE affiliateplans (
  AFFILIATEPLANINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key for this table',
  AFFILIATEINDEX bigint(20) DEFAULT NULL COMMENT 'store the role index of affiliate',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'store the plan index of plans table',
  PRIMARY KEY (AFFILIATEPLANINDEX),
  KEY PLANINDEX (PLANINDEX),
  CONSTRAINT affiliateplans_ibfk_1 FOREIGN KEY (PLANINDEX) REFERENCES plans (PLANINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain plan and affiliate type role mapping';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE affiliates (
  AFFILIATEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the affiliate.',
  AFFILIATENAME varchar(50) DEFAULT NULL COMMENT 'Name denoting the affiliate.',
  ADDRESS varchar(255) DEFAULT NULL COMMENT 'Address of the Affiliate',
  CITY varchar(50) DEFAULT NULL,
  PHONE varchar(15) DEFAULT NULL COMMENT ' The affiliate''s contact phone number.',
  AFFILIATECOMMISSION double DEFAULT '0' COMMENT 'The affiliate''s commission',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user used to denote the affiliate.It is one of the User ID from the users present in the system.',
  PARTNERTYPE int(1) DEFAULT NULL COMMENT 'partnertype',
  EMAIL varchar(300) DEFAULT NULL COMMENT 'The affiliate''s email address.',
  ZIP varchar(20) DEFAULT NULL COMMENT 'This is zip code for the affilate',
  STATE int(11) NOT NULL COMMENT 'This is State for the affilate',
  COUNTRY int(11) NOT NULL COMMENT 'This is Country for the affilate',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  POLICYINDEX int(11) NOT NULL COMMENT 'Index of the policy will be used to get inventory cost',
  ACCOUNTSTATUS smallint(6) DEFAULT '0' COMMENT '0-Active,1-Inactive,2-Unapproved,3-Rejected',
  PRIMARY KEY (AFFILIATEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations associated with affiliates.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE airtimetransaction (
  AIRTIMETRANSACTIONINDEX int(11) NOT NULL COMMENT 'primary key',
  HISTORYINDEX int(11) NOT NULL COMMENT 'affiliate Index',
  AFILIATEINDEX int(11) NOT NULL COMMENT 'affiliate Index',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'BanktypeIndex of the transferred bank. If transfer operation for payment balance then value will be 0',
  QUANTITY double(10,4) DEFAULT '0.0000' COMMENT 'number of quantity',
  CALCULATEDTAX double(10,4) DEFAULT '0.0000' COMMENT 'total calculated tax',
  TAX double(10,4) DEFAULT '0.0000' COMMENT 'total tax',
  DISCOUNT double(10,4) DEFAULT '0.0000' COMMENT 'total discount',
  DISCOUNTTYPE smallint(6) DEFAULT '0' COMMENT '0-flat,1-percentage',
  CALCULATEDDISCOUNT double(10,4) DEFAULT '0.0000' COMMENT 'total discount',
  COST double(10,4) DEFAULT '0.0000' COMMENT 'cost per ',
  TOTAL double(10,4) DEFAULT '0.0000' COMMENT 'total cost including tax and discount',
  taxExclusiveAmount double(10,4) DEFAULT '0.0000' COMMENT 'taxExclusiveAmount',
  PRIMARY KEY (AIRTIMETRANSACTIONINDEX),
  KEY AIRTIMETRANSFACTION_SOURCE_AFFILIATEBANK (AFILIATEINDEX,BANKTYPEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Holds the history of the Air Time transfer transactions';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE airtimetransferhistory (
  HISTORYINDEX int(11) NOT NULL COMMENT 'Index number',
  transferFrom varchar(50) NOT NULL COMMENT 'Source to transfer airtime ',
  transferTo varchar(50) NOT NULL COMMENT 'destination to transfer airtime',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'BanktypeIndex of the transferred bank.',
  BALANCETRANSFERRED double NOT NULL COMMENT 'Value of the balance transferred',
  TRANSACTIONDATE datetime DEFAULT NULL COMMENT 'Transfer date and time',
  REMARK varchar(650) DEFAULT NULL COMMENT 'To log previous and updated balance of both source & destination subscriber ID',
  COMMENTS varchar(650) DEFAULT NULL COMMENT 'To log the comments put by subscriber',
  TRANSFERFEE double DEFAULT '0' COMMENT 'Value of the balance transferred',
  TRANSFERTYPE smallint(6) DEFAULT '0' COMMENT '0-Airtime',
  PERFORMEDBY varchar(150) DEFAULT NULL COMMENT 'Captures who performed the Transaction on Stock Transfer Note',
  PRIMARY KEY (HISTORYINDEX),
  KEY CREDITTRANSFERHISTORY_SOURCE_DEST (transferFrom,transferTo),
  KEY CREDITTRANSFERHISTORY_SOURCE_BANKTYPE (transferFrom,BANKTYPEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Holds the history of the Air Time transfer operations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE announcement (
  ANNOUNCEMENTID int(11) NOT NULL AUTO_INCREMENT COMMENT 'Announcement ID',
  CREATEDATE date DEFAULT NULL COMMENT 'Date of creation of announcement',
  MODIFYDATE date DEFAULT NULL COMMENT 'Modification date of announcement',
  DISPLAYSTARTDATE date DEFAULT NULL COMMENT 'Displays start date',
  DISPLAYEXPIRATIONDATE date DEFAULT NULL COMMENT 'Displays expiration date',
  LIFERAYROLEID varchar(1024) DEFAULT NULL COMMENT 'List of Role IDs to whom the announcement should be displayed',
  CREATORID varchar(45) DEFAULT NULL COMMENT 'ID of the creator',
  CONTENT varchar(4000) DEFAULT NULL COMMENT 'Description',
  CATEGORY varchar(45) DEFAULT NULL COMMENT 'The category in which announcement falls',
  PRIORITY varchar(45) DEFAULT NULL COMMENT 'Priority of announcement',
  ISDELETED smallint(6) DEFAULT NULL COMMENT 'to check whether announcement is deleted or not',
  PRIMARY KEY (ANNOUNCEMENTID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain announcement information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE bankinstances (
  BANKINSTANCEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Bank Instance Index',
  SUBSCRIPTIONINDEX int(11) NOT NULL COMMENT 'SubscriptionIndex + BankTypeIndex is a unique index. \nIn case of a shared bank, this will the subscriptionindex of the MBR user. It will be stored with a negative sign',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'Index from Banktype table ',
  CRMSYSTEMID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier in CRM/ Charging / Billing system. Unique constraints. User index of SE Admin. In case of a shared bank, it will be the userindex of the MBR user.',
  BALANCE decimal(65,2) NOT NULL DEFAULT '0.00' COMMENT 'User Bank balance',
  STARTDATE datetime DEFAULT CURRENT_TIMESTAMP,
  VALIDITYDATE datetime DEFAULT NULL COMMENT 'User bank validity date',
  ACCUMULATEDUSAGE decimal(65,2) NOT NULL DEFAULT '0.00' COMMENT 'User total usage',
  CREDITLIMIT double DEFAULT NULL COMMENT 'Limit upto which user is allowed to use after bank balance expires',
  CREDITLINE double DEFAULT NULL COMMENT 'This use for SOS service, used when subscriber exhaust complete balance',
  ASSOCIATEDSERVICES varchar(128) DEFAULT NULL COMMENT 'Comma separated list of services which are associated with this bank.',
  ISUNLIMITEDBANK smallint(6) DEFAULT '0' COMMENT 'To check whether the bank is unlimited or not',
  RESERVEDUNITS decimal(65,2) NOT NULL DEFAULT '0.00' COMMENT 'Last quota get allocated to user',
  SUBSCRIPTIONIDENTIFIERINDEX int(11) DEFAULT '0' COMMENT 'SERVICE IDENTIFIER',
  FEATURES varchar(512) DEFAULT NULL COMMENT 'FEATURES OF Bank Instance',
  PRIMARY KEY (BANKINSTANCEINDEX),
  KEY VALIDITYDATE_IDX (VALIDITYDATE),
  KEY BANKTYPEINDEX_IDX (BANKTYPEINDEX),
  KEY ID_SUBSCRIPTIONIDENTIFIERINDEX (SUBSCRIPTIONIDENTIFIERINDEX),
  KEY crmsystemid_subscriptionindex (CRMSYSTEMID,SUBSCRIPTIONIDENTIFIERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the information of subscriber bank';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE bankinstanceshistory (
  BANKINSTANCEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Auto genrated index',
  SUBSCRIPTIONINDEX int(11) NOT NULL COMMENT 'Subscription table index which represent subscriber holder of banks  ',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'Bank type table index which use to identify the bank type ',
  CRMSYSTEMID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier in CRM/ Charging / Billing system. Unique constraints. User index of SE Admin. In case of a shared bank, it will be the userindex of the MBR user.',
  BALANCE double NOT NULL COMMENT 'Total balance in bank',
  STARTDATE datetime DEFAULT CURRENT_TIMESTAMP,
  VALIDITYDATE datetime DEFAULT NULL COMMENT 'Validity of bank',
  ACCUMULATEDUSAGE double DEFAULT '0' COMMENT 'Accumulated data usage by user',
  CREDITLIMIT double DEFAULT NULL COMMENT 'Limit upto which user is allowed to use after bank balance expires',
  CREDITLINE double DEFAULT NULL COMMENT 'This use for SOS service,used when subscriber exhaust complete balance',
  ASSOCIATEDSERVICES varchar(128) DEFAULT NULL COMMENT 'Used to identify, bank is associated which service',
  ISUNLIMITEDBANK smallint(6) DEFAULT '0' COMMENT 'Boolean value, if true means banks is unlimited banks',
  RESERVEDUNITS double NOT NULL DEFAULT '0' COMMENT 'Last quota get allocated to user',
  SUBSCRIPTIONIDENTIFIERINDEX int(11) DEFAULT '0' COMMENT 'SERVICE IDENTIFIER',
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which user get deleted ',
  FEATURES varchar(512) DEFAULT NULL COMMENT 'FEATURES OF Bank Instance',
  PRIMARY KEY (BANKINSTANCEINDEX,HISTORYDATE),
  KEY BANKINSTANCESSUBSCRIPTIONIDX (SUBSCRIPTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Table hold the delete user bank';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE banktypes (
  BANKTYPEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Bank Type Index',
  BANKNAME varchar(255) NOT NULL COMMENT 'Name of Bank',
  BANKDESCRIPTION varchar(512) DEFAULT NULL COMMENT 'Bank Description',
  BANKCATEGORY int(11) NOT NULL COMMENT 'Drop down options will be configurable. Examples are Wallet, Time, Datavolume, Ringtones, SMS,MMS etc',
  SERVICEUNITTYPE varchar(25) NOT NULL COMMENT 'Unit type is a dropdown. The values depend on the bank category. This will also be configurable. Example, for Wallet, the Unit will be a currency. For time, the units will be Hour, Minute and seconds. For Datavolume, it will be MB, KB, bytes',
  ISACTIVE int(1) NOT NULL COMMENT 'Flag to Check Bank is Active or not',
  ISSHAREDBANK int(11) DEFAULT '0' COMMENT 'Bank is shared bank or individual bank',
  CREDITLIMITTOKENLABEL varchar(255) DEFAULT NULL COMMENT 'Bank credit limit',
  USAGEMONITORKEY varchar(16) DEFAULT NULL COMMENT 'Usage monitor key',
  GLCodeForOverageUsage int(11) DEFAULT '0' COMMENT 'GL Code',
  ISEXTERNALBANK smallint(1) DEFAULT '0' COMMENT 'External Bank Indicator',
  PRIMARY KEY (BANKTYPEINDEX),
  UNIQUE KEY CREDITLIMITTOKENLABEL_UNIQUE (CREDITLIMITTOKENLABEL),
  KEY BANKTYPE_NAME (BANKNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the bank types';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE batchimportedrecords (
  RECORDINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of batch import log',
  BATCHIMPORTLOGINDEX bigint(20) NOT NULL COMMENT 'Reference batch import log index',
  ERRORCODE varchar(45) NOT NULL COMMENT 'Error Code',
  ERRORMESSAGE text COMMENT 'Error Message',
  RECORDDATA text COMMENT 'Row Data',
  PRIMARY KEY (RECORDINDEX),
  KEY BATCHIMPORTFAILEDRECORDS_ERRORCODE (ERRORCODE),
  KEY FK_BATCHIMPORTFAILEDRECORDS (BATCHIMPORTLOGINDEX),
  CONSTRAINT FK_BATCHIMPORTFAILEDRECORDS FOREIGN KEY (BATCHIMPORTLOGINDEX) REFERENCES batchimportlogs (BatchImportLogIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table has records imported';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE batchimportfiles (
  BatchImportLogIndex bigint(20) NOT NULL COMMENT 'Reference batch import log index',
  ImportFileContents longblob COMMENT 'Import file contents',
  KEY FK_BatchImportFile (BatchImportLogIndex),
  CONSTRAINT FK_BatchImportFile FOREIGN KEY (BatchImportLogIndex) REFERENCES batchimportlogs (BatchImportLogIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table has files required for import';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE batchimportlogs (
  BatchImportLogIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of batch import log',
  Identifier varchar(100) NOT NULL COMMENT 'Unique identifier to identify this log',
  ImportFileName varchar(200) NOT NULL COMMENT 'Imported file name',
  Status varchar(45) NOT NULL COMMENT 'Import status',
  NumberOfThreads int(5) NOT NULL COMMENT 'Number of threads',
  ImportDate datetime DEFAULT NULL COMMENT 'Date of import',
  ImportedBy varchar(45) DEFAULT NULL COMMENT 'Agent ID who initiated this import',
  ImportInfo text COMMENT 'Import information (json object)',
  PRIMARY KEY (BatchImportLogIndex),
  KEY BATCHIMPORTLOGS_IDENTIFIER (Identifier),
  KEY BATCHIMPORTLOGS_IMPORTDATE (ImportDate),
  KEY BATCHIMPORTLOGS_STATUS (Status)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table will log the batch import happened through system';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billingallowancepromotion (
  PROMOTIONINDEX bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'INDEX NUMBER',
  SUBSCRIBERINDEX bigint(11) NOT NULL COMMENT 'USER TABLE USER INDEX',
  OFFERID varchar(250) NOT NULL COMMENT 'DISCOUNT TABLE PROMOTION OFFER ID',
  PROMOTIONDATE datetime NOT NULL COMMENT 'DATE TIME WHEN PROMOTION GIVEN TO SUBSCRIBER',
  PROMOTIONAPPLIED int(11) DEFAULT '0' COMMENT 'IS PRMOTION GIVEN TO SUBSCRIBER',
  PROMOTIONAPPLIEDDATE datetime DEFAULT NULL COMMENT 'WHEN PROMOTION APPLIED TO SUBSCRIBER',
  RETRYCOUNT int(11) DEFAULT '0' COMMENT 'NUMBER OF  RETRY TO GIVE SUBSCRIBER PROMOTION',
  PRIMARY KEY (PROMOTIONINDEX),
  KEY SUBSCRIBERINDEX (SUBSCRIBERINDEX),
  CONSTRAINT billingallowancepromotion_ibfk_1 FOREIGN KEY (SUBSCRIBERINDEX) REFERENCES users (USERINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='THIS TABLE MAINTAIN USER PROMOTION OF ALLOWANCE GIVEN BY BILLING ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billingpolicies (
  BILLINGPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Billing Policy.',
  BILLINGPOLICYNAME varchar(64) DEFAULT NULL COMMENT 'Name of the billing policy.',
  DESCRIPTION varchar(255) DEFAULT NULL COMMENT 'Description of the billing policy.',
  ISWITHDRAWN smallint(6) NOT NULL DEFAULT '0' COMMENT 'Billing policy withdrawal date. ',
  BILLINGTHRESHOLD smallint(6) DEFAULT '0' COMMENT 'The minimal billing amount to perform billing transactions (i.e. Invoicing and Credit Card debiting). If the user has not used the amount specified by this field, the users current balance will be added to the next billing period instead of the current one. The maximum amount for Billing Threshold is 9999.',
  CYCLEDURATION smallint(6) NOT NULL DEFAULT '0' COMMENT 'The Billing period cycle. The Values are : 1. Daily  2. Weekly  3. Monthly  4. Semi-Annually on Anniversary  5. Annually on Anniversary  6. Quarterly on Anniversary ',
  CYCLESBEFOREINVOICING smallint(6) DEFAULT '0' COMMENT 'The number of periods that will pass before the user is invoiced.',
  BILLINGACTION smallint(6) NOT NULL DEFAULT '0' COMMENT 'Action to be performed at the end of the Billing cycle.  0- Renew  1- Expire  2- delete  3- Switch Account Type.',
  MAXPAYMENTDEBT bigint(11) DEFAULT '0' COMMENT 'The amount of debt a user in this Billing policy may accumulate in a Period. Once the user will reach this amount, he will not be able to login until billed.',
  ISACTIVE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the billing policy is Active, if set to 0, it is inactive.',
  CYCLEDATE smallint(6) DEFAULT '0' COMMENT 'The date when billing is performed.',
  ISBILLINADVANCE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the user is charged in advance ie. at the start of his billing period.',
  PRORATEFIRSTPERIOD smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, users will be charged only for the remaining time until the period ends. For example: in an billing policy with a Period Unit of Weekly and a Number of Units in Period of 1, a user added to this billing policy in the middle of the week will be charged only for the remaining time of the week.',
  BILLONANNIVERSARY smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the Bill cycle is Bill on Anniversary.',
  ISPREPAID smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, then Prepaid suspension mode is on. That is the User is a PrePaid User.',
  TAXPOLICYINDEX int(11) DEFAULT '0' COMMENT 'The ID of the Tax Type that will be applied to all invoices generated for users in this Account Type',
  STARTONFIRSTCONNECT smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the users added to this Account Type will be charged only from their first connection and not from their creation date.',
  GRACEPERIODDAYS smallint(6) DEFAULT '0' COMMENT 'The period of time (in days) to be granted to users whose debt exceeds the Max Debt settings. User will have this period of time to clear his debt, prior to being disconnected.',
  DISCOUNTPOLICYINDEXES varchar(250) DEFAULT NULL COMMENT 'The Index of the Discount Policy that will be applied to all invoices generated for users in this Billing policy.',
  AUTODELETEDAYS smallint(6) DEFAULT NULL COMMENT 'The number of days after which the users is automatically deleted.',
  MAXBALANCETHENBILL int(11) DEFAULT '0' COMMENT 'The amount of balance that, when reached, automatically bills (i.e. generate an invoice) the user, even before the billing period ends. This billing function is performed daily for all the users that have reached the amount set. To disable Maximum Balance Then Bill, use a value of 0 (zero) (default).',
  NEWACCOUNTINDEX int(11) DEFAULT '0' COMMENT 'The amount of balance that, when reached, automatically bills (i.e. generate an invoice) the user, even before the billing period ends. This billing function is performed daily for all the users that have reached the amount set. To disable Maximum Balance Then Bill, use a value of 0 (zero) (default).',
  INVOICETEMPLATE varchar(200) DEFAULT NULL COMMENT 'The template used for printing invoice for this billing policy',
  CUSTOMFIELD1 varchar(128) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(128) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(128) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(128) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(128) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT '0.0000' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT '0.0000' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT '0.0000' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT '0.0000' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT '0.0000' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD6 int(11) DEFAULT '0' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD7 int(11) DEFAULT '0' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD8 int(11) DEFAULT '0' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD9 int(11) DEFAULT '0' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD10 int(11) DEFAULT '0' COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  FREEZEACCOUNTPOLICYINDEX int(11) DEFAULT '0' COMMENT 'This field store freeze account policy index',
  REFUNDRECURRINGFEE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the customer is refunded the excess amount while terminating of a subscription or event, if set to 0, the excess amount is not refunded.',
  PRIMARY KEY (BILLINGPOLICYINDEX),
  UNIQUE KEY UQ_BILLINGPOLICIES_NAME (BILLINGPOLICYNAME),
  KEY AT_BILLINGPOLICYACTIVE (ISACTIVE),
  KEY BILLINGPOLICY_CYCLEDURATION (CYCLEDURATION),
  KEY BILLINGPOLICY_ISPREPAID (ISPREPAID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains Billing Policies for implementing various business scenarios.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billingtransactions (
  BILLINGTRANSACTIONINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Billing Transaction.',
  CREATEDATE datetime NOT NULL COMMENT 'The date on which the transaction has taken place.',
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user/group/proxy for which the invoice is being generated.',
  TRANSTYPE smallint(6) NOT NULL DEFAULT '0' COMMENT 'Type of the transaction: Invoice/Payment',
  REFERENCE int(11) DEFAULT '0' COMMENT 'If Trans Type is set to 1 then Reference contains the Bill Index for the User from Bills Sections table And If Trans Type is set to 2 then Reference contains the Payment Number for the User from Payments table.',
  TOTAL double DEFAULT '0' COMMENT 'The total amount to be charged.',
  PAYMENTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index of the payment associated with this invoice.',
  PAYMENTAMOUNT double NOT NULL DEFAULT '0' COMMENT 'Amount of the payment associated with this invoice.',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For Multi-currency support - the preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Transaction amount in the preferred currency',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the transaction was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the transaction was generated',
  TRANSACTIONTYPE int(11) DEFAULT '0' COMMENT 'Type of the transaction: Invoice/Payment',
  REMARK varchar(400) DEFAULT NULL COMMENT 'Remark for payment post or invoice related info',
  TRANSFOR int(11) DEFAULT '0' COMMENT 'This field is used to differentiate between transactions that are done by credit transfer feature',
  PRIMARY KEY (BILLINGTRANSACTIONINDEX,USERINDEX,TRANSTYPE,CREATEDATE),
  KEY BILLINGTRANSACTIONS_REFERENCE (TRANSTYPE,REFERENCE),
  KEY BILLINGTRANSACTIONS_USER (USERINDEX),
  KEY BT_reference (REFERENCE),
  KEY BT_CREATEDATE (CREATEDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains a record of all the billing transactions of users.'
PARTITION BY RANGE  COLUMNS(CREATEDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billingtransactionshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which Billing Transaction was deleted.',
  BILLINGTRANSACTIONINDEX int(11) NOT NULL COMMENT 'Index of the Billing Transaction.',
  CREATEDATE datetime NOT NULL COMMENT 'The date on which the transaction has taken place.',
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user/group/proxy for which the invoice is being generated.',
  TRANSTYPE smallint(6) NOT NULL DEFAULT '0' COMMENT 'Type of the transaction: Invoice/Payment',
  REFERENCE int(11) DEFAULT '0' COMMENT 'If Trans Type is set to 1 then Reference contains the Bill Index for the User from Bills Sections table And If Trans Type is set to 2 then Reference contains the Payment Number for the User from Payments table.',
  TOTAL double DEFAULT '0' COMMENT 'The total amount to be charged.',
  PAYMENTINDEX int(11) DEFAULT NULL COMMENT 'Index of the payment associated with this invoice.',
  PAYMENTAMOUNT double DEFAULT NULL COMMENT 'Amount of the payment associated with this invoice.',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For Multi-currency support - the preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Transaction amount in the preferred currency',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the transaction was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the transaction was generated',
  TRANSACTIONTYPE int(11) DEFAULT '0' COMMENT 'Type of the transaction: Invoice/Payment',
  REMARK varchar(400) DEFAULT NULL COMMENT 'Remark for payment post or invoice related info',
  TRANSFOR int(11) DEFAULT '0' COMMENT 'This field is used to differentiate between transactions that are done by credit transfer feature',
  PRIMARY KEY (HISTORYDATE,BILLINGTRANSACTIONINDEX,USERINDEX,TRANSTYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains a record of all the billing transactions of users that were deleted.'
PARTITION BY RANGE  COLUMNS(HISTORYDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE bills (
  BILLINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the bill.',
  BILLTYPE smallint(6) DEFAULT '0' COMMENT 'Entity for which the bill was raised: user/group/proxy.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the entity for which the bill was raised user/group/proxy.',
  BILLSTARTDATE datetime DEFAULT NULL COMMENT 'Start date of the invoice that was generated.',
  BILLENDDATE datetime DEFAULT NULL COMMENT 'End date of the invoice that was generated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the invoice that was generated.',
  EMAILED smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the invoice to the user.',
  CHARGED smallint(6) NOT NULL DEFAULT '0' COMMENT 'Not in use.',
  EMAILEDSESSIONS smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the Session Report.',
  paymentnumber int(11) NOT NULL DEFAULT '0' COMMENT 'the payment ID for post amount',
  EXPORTED1 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the Invoice is exported and if set to 0, Invoice is not exported.',
  EXPORTED2 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to  1, it indicates that the bill is exported for online payment processing.',
  PAYMENTBALANCE double DEFAULT '0' COMMENT 'Payment Balance',
  TOTAL double DEFAULT '0' COMMENT 'Total Bill amount',
  SUBTOTAL double DEFAULT '0' COMMENT 'Subtotal ',
  EXPORTED3 smallint(6) DEFAULT '0' COMMENT 'Exported',
  DUEDATE datetime DEFAULT NULL COMMENT 'Bill payment due date',
  INVOICEPATH varchar(1024) DEFAULT NULL COMMENT 'Path for the generated invoice html file',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For multi-currency support - preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Total Foreign currency charged',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FOREIGNCURRENCYTOTAL double DEFAULT '0' COMMENT 'Invoice amount total in foreign currency',
  FOREIGNCURRENCYSUBTOTAL double DEFAULT '0' COMMENT 'Invoice amount subtotal in foreign currency',
  EXTERNALREFNO varchar(128) DEFAULT NULL COMMENT 'External reference number for the invoice',
  USAGEPERIODSTARTDATE datetime DEFAULT NULL COMMENT 'Usage period start date',
  USAGEPERIODENDDATE datetime DEFAULT NULL COMMENT 'Usage period end date',
  SRCACCTINDEX int(11) DEFAULT '0' COMMENT 'Source Account index of user',
  DESTACCTINDEX int(11) DEFAULT '0' COMMENT 'Destination Account index of user',
  UNPAIDAMOUNT double DEFAULT '0' COMMENT 'Amount unpaid by the user',
  PAYBYDATE datetime DEFAULT NULL COMMENT 'Date till when the payment must be done.',
  SENDFORALLOCATION smallint(6) DEFAULT '1' COMMENT 'Not in use',
  BILLINGFUNCTIONCODE int(11) NOT NULL DEFAULT '0' COMMENT 'The code for the billing function',
  BILLTESTTARGETINDEX int(11) NOT NULL DEFAULT '-1' COMMENT 'The index of targetname in BillTestTarget. As of now not being used by Bills.',
  PRIMARY KEY (BILLINDEX),
  UNIQUE KEY UQ_BILLS_USER (BILLTYPE,USERINDEX,BILLSTARTDATE,BILLENDDATE),
  KEY BILLS_CREATEDATE (CREATEDATE),
  KEY BILLS_USERINDEX (USERINDEX),
  KEY BILLS_TOTAL (TOTAL),
  KEY BILLS_BILLTYPE (BILLTYPE),
  KEY BILLS_EMAILEDSESSIONS (EMAILEDSESSIONS),
  KEY BILLS_EMAILED (EMAILED)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all the bills or invoices raised for the user.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which the bills was deleted.',
  BILLINDEX int(11) NOT NULL COMMENT 'Index of the bill.',
  BILLTYPE smallint(6) DEFAULT '0' COMMENT 'The entity for which the bill was raised: user/group/proxy.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the entity for which the bill was raised user/group/proxy.',
  BILLSTARTDATE datetime DEFAULT NULL COMMENT 'Start date of the invoice that was generated.',
  BILLENDDATE datetime DEFAULT NULL COMMENT 'End date of the invoice that was generated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the invoice that was generated.',
  EMAILED smallint(6) DEFAULT '0' COMMENT 'If set to 1, email the invoice to the user.',
  CHARGED smallint(6) DEFAULT '0' COMMENT 'Not in use.',
  EMAILEDSESSIONS smallint(6) DEFAULT '0' COMMENT 'If set to 1, email the Session Report.',
  PAYMENTNUMBER int(11) NOT NULL DEFAULT '0' COMMENT 'the payment ID for post amount',
  EXPORTED1 smallint(6) DEFAULT '0' COMMENT 'If set to 1, the Invoice is exported and if set to 0, Invoice is not exported.',
  EXPORTED2 smallint(6) DEFAULT '0' COMMENT 'If set to  1, it indicates that the bill is exported for online payment processing.',
  PAYMENTBALANCE double DEFAULT '0' COMMENT 'payment balance',
  TOTAL double DEFAULT '0' COMMENT 'Total Bill amount',
  SUBTOTAL double DEFAULT '0' COMMENT 'subtotal',
  EXPORTED3 smallint(6) DEFAULT '0' COMMENT 'exported',
  DUEDATE datetime DEFAULT NULL COMMENT 'Bill payment due date',
  INVOICEPATH varchar(1024) DEFAULT NULL COMMENT 'Path for the generated invoice html file',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For multi currency support - preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'total foreign currency charged',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FOREIGNCURRENCYTOTAL double DEFAULT '0' COMMENT 'Invoice amount total in foreign currency',
  FOREIGNCURRENCYSUBTOTAL double DEFAULT '0' COMMENT 'Invoice amount sub total in foreign currency',
  EXTERNALREFNO varchar(128) DEFAULT NULL COMMENT 'External reference number for the invoice',
  USAGEPERIODSTARTDATE datetime DEFAULT NULL COMMENT 'Usage period start date',
  USAGEPERIODENDDATE datetime DEFAULT NULL COMMENT 'Usage period end date',
  SRCACCTINDEX int(11) DEFAULT '0' COMMENT 'Source Account index of user',
  DESTACCTINDEX int(11) DEFAULT '0' COMMENT 'Destination Account index of user',
  UNPAIDAMOUNT double DEFAULT '0' COMMENT 'Amount unpaid by the user.',
  PAYBYDATE datetime DEFAULT NULL COMMENT 'Date till when the payment must be done.',
  SENDFORALLOCATION smallint(6) DEFAULT '1' COMMENT 'Not in use',
  BILLINGFUNCTIONCODE int(11) NOT NULL DEFAULT '0' COMMENT 'The code for the billing function',
  BILLTESTTARGETINDEX int(11) DEFAULT '-1',
  PRIMARY KEY (HISTORYDATE,BILLINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This tables maintains Bills of Deleted Users';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billssections (
  BILLINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the bill to which this particular bill section belongs.',
  BILLSECTIONINDEX smallint(6) NOT NULL DEFAULT '0' COMMENT 'The index of this bill section.',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the ServiceOption to which this particular bill section belongs.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the bill section.',
  INFO1 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO2 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO3 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The remark corresponding to the bill section.',
  GLCODE int(11) DEFAULT '500' COMMENT 'The General Ledger Code or section code to associate with the bill section.',
  FOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Equivalent charge in the users preferred currency (if different from the base currency)',
  PRODUCTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The product index against which the charges have been applied.',
  PRIMARY KEY (BILLINDEX,BILLSECTIONINDEX),
  KEY BILLSSECTIONS_BILLINDEX (BILLINDEX),
  KEY BILLSSECTIONS_TYPE (TYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all sections (Bill Items) for a bill or invoice raised for customers.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billssectionshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which the bill section record was deleted.',
  BILLINDEX int(11) NOT NULL COMMENT 'The index of the bill to which this particular bill section belongs.',
  BILLSECTIONINDEX int(11) NOT NULL COMMENT 'The index of this bill section.',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the ServiceOption to which this particular bill section belongs.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type.',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the bill section.',
  INFO1 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default the Info columns are unused.',
  INFO2 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default the Info columns are unused.',
  INFO3 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default the Info columns are unused.',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The remark corresponding to the bill section.',
  GLCODE int(11) DEFAULT '500' COMMENT 'The General Ledger Code or section code to associate with the bill section.',
  FOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Equivalent charge in the users preferred currency (if different from the base currency)',
  PRODUCTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The product index against which the charges have been applied.',
  PRIMARY KEY (HISTORYDATE,BILLINDEX,BILLSECTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all sections (Bill Items) of a bill or invoice raised for deleted customers.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billtesttarget (
  BILLTESTTARGETINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Id of TestTarget',
  BILLTESTTARGETNAME varchar(100) NOT NULL COMMENT 'Name of TestTarget',
  BILLTESTTARGETDESCRIPTION text COMMENT 'Description of TestTarget',
  CREATEDBY varchar(100) NOT NULL COMMENT 'Name of the creator of TestTarget',
  CREATEDDATE datetime NOT NULL COMMENT 'Hold the date and time on which template is created',
  UPDATEDBY varchar(100) NOT NULL COMMENT 'Hold the data name which updated the BillTestTarget',
  UPDATEDDATE datetime NOT NULL COMMENT 'Hold the date and time on which template is updated',
  CUSTOMFIELD1 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Customizable field',
  PRIMARY KEY (BILLTESTTARGETINDEX),
  UNIQUE KEY BILLTESTTARGETNAME (BILLTESTTARGETNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE billtestusers (
  ID int(11) NOT NULL AUTO_INCREMENT COMMENT 'Primary key of TestTarget',
  BILLTESTTARGETINDEX int(11) DEFAULT NULL COMMENT 'Index of TestTarget',
  USERINDEX int(11) DEFAULT NULL COMMENT 'Index of User',
  CUSTOMFIELD1 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(128) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Customizable field',
  PRIMARY KEY (ID),
  UNIQUE KEY BILLTESTTARGETINDEX (BILLTESTTARGETINDEX,USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE blogs (
  BLOGINDEX int(11) NOT NULL AUTO_INCREMENT,
  CNF1 bigint(20) NOT NULL,
  CNF2 smallint(6) DEFAULT '0',
  CNF3 bigint(20) DEFAULT NULL,
  CNF4 bigint(20) DEFAULT NULL,
  CNF5 bigint(20) DEFAULT NULL,
  DF1 datetime DEFAULT NULL,
  DF2 datetime DEFAULT NULL,
  DF3 datetime DEFAULT NULL,
  DF4 datetime DEFAULT NULL,
  DF5 datetime DEFAULT NULL,
  CF1 varchar(253) DEFAULT NULL,
  CF2 varchar(253) DEFAULT NULL,
  CF3 varchar(253) DEFAULT NULL,
  CF4 varchar(253) DEFAULT NULL,
  CF5 varchar(253) DEFAULT NULL,
  CF6 varchar(253) DEFAULT NULL,
  CF7 varchar(253) DEFAULT NULL,
  CF8 varchar(253) DEFAULT NULL,
  CF9 varchar(253) DEFAULT NULL,
  CF10 varchar(253) DEFAULT NULL,
  CF11 varchar(253) DEFAULT NULL,
  CF12 varchar(253) DEFAULT NULL,
  CF13 varchar(253) DEFAULT NULL,
  CF14 varchar(253) DEFAULT NULL,
  CF15 varchar(253) DEFAULT NULL,
  PRIMARY KEY (BLOGINDEX),
  UNIQUE KEY CNF1 (CNF1)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='BLOGS';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE cashregister (
  CASHREGISTERINDEX int(11) NOT NULL AUTO_INCREMENT,
  CASHREGISTERID varchar(253) DEFAULT NULL,
  DESCRIPTION varchar(253) DEFAULT NULL,
  CURRENTBALANCE decimal(20,4) DEFAULT NULL,
  ASSIGNEDTO varchar(253) DEFAULT NULL,
  UPDATEDBY varchar(253) DEFAULT NULL,
  UPDATEDDATE datetime DEFAULT NULL,
  AFFILIATEINDEX int(11) NOT NULL,
  CLOCKINOUTTIME datetime DEFAULT NULL,
  STATUS int(11) NOT NULL,
  PRIMARY KEY (CASHREGISTERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains cash register and its allocation to system users ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE cashregisteraudit (
  AUDITINDEX int(11) NOT NULL AUTO_INCREMENT,
  CASHREGISTERID varchar(253) DEFAULT NULL,
  REMARKS varchar(253) DEFAULT NULL,
  OPENBALANCE decimal(10,4) DEFAULT '0.0000',
  CLOSEBALANCE decimal(10,4) DEFAULT '0.0000',
  BALANCEDIFFERENCE decimal(10,4) DEFAULT '0.0000',
  UPDATEDBY varchar(253) DEFAULT NULL,
  STARTDATE datetime DEFAULT NULL,
  CLOSETIME datetime DEFAULT NULL,
  STATUS int(11) NOT NULL,
  ISVERIFIED tinyint(4) DEFAULT '0',
  PRIMARY KEY (AUDITINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains cash register verification and its allocation to system users ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE cashregisterledger (
  LEDGERINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Action log',
  CASHREGISTERINDEX int(11) DEFAULT NULL COMMENT 'ID of system user who performed the operation',
  CASHTENDERED decimal(10,4) DEFAULT '0.0000' COMMENT 'The activity performed under operation add, update or delete',
  TRANSACTIONVALUE decimal(10,4) DEFAULT '0.0000' COMMENT 'The activity performed under operation add, update or delete',
  CHANGERETURNED decimal(10,4) DEFAULT '0.0000' COMMENT 'The activity performed under operation add, update or delete',
  BALANCE decimal(10,4) DEFAULT '0.0000' COMMENT 'The activity performed under operation add, update or delete',
  TRANSACTIONTYPE varchar(256) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  TRANSACTIONBY varchar(256) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  TRANSACTIONDATE datetime DEFAULT NULL COMMENT 'The date of user account',
  REMARKS varchar(256) DEFAULT NULL COMMENT 'The date of user account',
  SUBSCRIBERID varchar(256) DEFAULT NULL COMMENT 'The date of user account',
  PAYMENTMETHOD int(11) DEFAULT '0',
  adjustmentType varchar(256) DEFAULT NULL,
  operation varchar(512) DEFAULT NULL,
  reference int(11) DEFAULT NULL,
  number varchar(512) DEFAULT NULL,
  PRIMARY KEY (LEDGERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the transaction done in the cash register';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE charge (
  CHARGEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'INDEX OF CHARGE',
  CHARGETYPE int(11) NOT NULL COMMENT 'TYPE OF THE CHARGE POLICY, e.g for ONE TIME FEE CHARGE TYPE WILL BE =1',
  CHARGENAME varchar(45) NOT NULL COMMENT 'NAME OF THE CHARGE POLICY',
  CHARGEDESCRIPTION varchar(256) DEFAULT NULL COMMENT 'DESCRIPTION OF THE ONE TIME CHARGE POLICY',
  ACTIVE int(6) DEFAULT '1',
  GLCODE int(11) DEFAULT NULL COMMENT 'GLCODE OF THE CHARGE',
  CHARGE double(11,4) NOT NULL COMMENT 'AMOUNT TO BE CHARGED',
  TAXPOLICY int(11) DEFAULT NULL COMMENT 'TAX POLICY ATTACHED WITH CHARGE POLICY',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (CHARGEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains all the policies related to charge';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE chargeableevent (
  CHARGEABLEEVENTINDEX int(11) NOT NULL COMMENT 'ChargeableeventIndex Primary key',
  EVENTNAME varchar(56) NOT NULL COMMENT 'Name of Event',
  APPLICATIONINTERFACE int(11) NOT NULL COMMENT '1=3gpp-ro , 2=Text File\n	Default Value : 3gpp-ro\n	Options will be configure in systemconfigurations table Under [ApplicationInterface] Group',
  EVENTDESCRIPTION varchar(256) NOT NULL COMMENT 'Description of Event',
  ISACTIVE int(6) NOT NULL COMMENT 'To check whether the chargeable event is active or not',
  COMMAND int(11) DEFAULT '1' COMMENT '1 = Credit control request.',
  PRIORITY varchar(56) NOT NULL COMMENT 'The priority of Chargeable Event',
  SERVICE int(11) NOT NULL COMMENT '1=IMS Call,2=IMS Message,3=MMS, 4=SMS, 5=GPRS Data',
  MESSAGETYPE int(11) DEFAULT NULL COMMENT '1=Message Retrieval, 2=Send Request',
  MESSAGECLASS int(11) DEFAULT NULL COMMENT '1=Personal,2=Advertisement, 3=Informational',
  DIRECTION int(11) DEFAULT NULL COMMENT '0=Incoming, 1=Outgoing',
  DESTCATEGORY int(11) NOT NULL COMMENT '1=On-net, 2=Off-net,3-Local, 4-National, 5-International, 6-Special numbers',
  SUBSCRIBERLOCATION int(11) NOT NULL COMMENT '1-Home, 2-Roaming',
  CHARGINGEVENTLABEL varchar(256) DEFAULT NULL COMMENT 'Comma separated list of chargeable event label.\n	e.g. GPRSData,ICH',
  CONFIGUREDREQUEST text NOT NULL COMMENT 'This field is used to store Event configuration rule',
  GENERATEDREQUESTSCRIPT text COMMENT 'The field is being used to store generated LUA script.',
  GENERATEDSCRIPTHASH int(11) NOT NULL COMMENT 'Unique identification HASH to compare the script changes',
  MODIFIEDREQUESTSCRIPT text COMMENT 'The field is being used to store updated LUA script',
  REQUESTLUAUPDATEDON datetime DEFAULT NULL COMMENT 'Date time at which Script updated',
  REQUESTLUAUPDATEDBY int(11) DEFAULT NULL COMMENT 'Modified script updated by',
  CREATEDON datetime NOT NULL COMMENT 'Date Time at which chargeable event is created',
  CREATEDBY int(11) NOT NULL COMMENT 'User ID of login user who is created chargeable event.',
  LASTUPDATEDON datetime DEFAULT NULL COMMENT 'Date Time at which chargeable event is updated.',
  LASTUPDATEDBY int(11) DEFAULT NULL COMMENT 'User ID of login user who is updated chargeable event',
  PRIMARY KEY (CHARGEABLEEVENTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the information of Chargable event';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE chargepolicy (
  CHARGEPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'INDEX OF CHARGE POLICY',
  CHARGETYPE int(11) NOT NULL COMMENT 'TYPE OF THE CHARGE , e.g for ONE TIME FEE CHARGE TYPE WILL BE =1',
  CHARGEPOLICYNAME varchar(45) NOT NULL COMMENT 'NAME OF THE CHARGE POLICY',
  CHARGEPOLICYDESCRIPTION varchar(256) DEFAULT NULL COMMENT 'DESCRIPTION OF CHARGE POLICY',
  ACTIVE int(6) DEFAULT '1',
  GLCODE int(11) DEFAULT NULL COMMENT 'GLCODE OF THE CHARGE',
  CHARGE double(11,4) NOT NULL COMMENT 'AMOUNT TO BE CHARGED',
  TAXPOLICY int(11) DEFAULT NULL COMMENT 'TAX POLICY ATTACHED WITH CHARGE POLICY',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (CHARGEPOLICYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains all the policies related to charge';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE conffilepaths (
  recid bigint(20) NOT NULL,
  nodeType bigint(20) DEFAULT NULL,
  pathName varchar(75) DEFAULT NULL,
  path_ varchar(512) DEFAULT NULL,
  isGlobal int(11) DEFAULT NULL,
  operationIds varchar(75) DEFAULT NULL,
  isHidden int(11) DEFAULT NULL,
  isSpecial int(11) DEFAULT NULL,
  PRIMARY KEY (recid)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Config File Paths';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE configurationlogs (
  LOGID bigint(20) NOT NULL COMMENT 'Login ID of the user',
  NODEID bigint(20) NOT NULL COMMENT 'Node ID where the user has logged in from',
  CONFIGID bigint(20) NOT NULL COMMENT 'Configuration ID',
  UPDATEDDATE date DEFAULT NULL COMMENT 'When the update happened',
  RESPONSESTRING varchar(400) DEFAULT NULL COMMENT 'Response message',
  ISUPDATED int(1) DEFAULT NULL COMMENT 'Flag to say whether update us successfully or not'
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the log of the configurations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE configurationnodes (
  RECID bigint(20) NOT NULL COMMENT 'Index for the configuration request',
  NODEID bigint(20) NOT NULL COMMENT 'Node Identifier',
  CONFIGID bigint(20) NOT NULL COMMENT 'Configuration ID',
  ISPROCESSED int(1) DEFAULT NULL COMMENT 'Flag for successful process of the request',
  SVNVERSION bigint(20) DEFAULT NULL COMMENT 'SVN version of the change',
  UPDATEDDATE date DEFAULT NULL COMMENT 'Timestamp of the change'
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the log of the configuration done on the nodes';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE configurations (
  CONFIGID decimal(10,0) NOT NULL COMMENT 'Index for configuration activity',
  UPDATINGHOST varchar(75) DEFAULT NULL COMMENT 'Host name where the update is being done from',
  OPERATIONIDS varchar(75) DEFAULT NULL COMMENT 'Type of operation',
  CONFPATHID bigint(20) DEFAULT NULL COMMENT 'Path ID',
  CONFIGURATIONFILE varchar(75) DEFAULT NULL COMMENT 'Configuration file name',
  DATEADDED datetime DEFAULT NULL COMMENT 'Date on which the update is done',
  CONFIGTYPE varchar(75) DEFAULT NULL COMMENT 'Type of configuration',
  CLUSTEROPERATION int(11) DEFAULT NULL COMMENT 'Cluster operation number',
  NODETYPEID bigint(20) DEFAULT NULL COMMENT 'Type of node ID',
  UPDATINGUSER varchar(75) DEFAULT NULL COMMENT 'User who is updating',
  PRIMARY KEY (CONFIGID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the configuration request record';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE confnodes (
  RECID bigint(20) NOT NULL COMMENT 'Unique ID',
  NODETYPE bigint(20) DEFAULT NULL COMMENT 'Type of node',
  HOST varchar(75) DEFAULT NULL COMMENT 'Hostname ',
  HOSTADDRESS varchar(75) DEFAULT NULL COMMENT 'Host address',
  JMXURI varchar(256) DEFAULT NULL COMMENT 'Service Location Protocol URL',
  JMXUSER varchar(75) DEFAULT NULL COMMENT 'Username for JMX URL',
  JMXPASSWORD varchar(75) DEFAULT NULL COMMENT 'Password for JMX URL',
  ISMASTER int(11) DEFAULT NULL COMMENT 'Is the node master node',
  PORT int(11) DEFAULT NULL COMMENT 'Port ID',
  PRIMARY KEY (RECID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the node configuration information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE confnodetypes (
  RECID bigint(20) NOT NULL COMMENT 'Unique ID',
  TYPENAME varchar(75) DEFAULT NULL COMMENT 'Type of node',
  DESCRIPTION varchar(1024) DEFAULT NULL COMMENT 'Description of the type',
  PARAMS varchar(75) DEFAULT NULL COMMENT 'Parameters',
  INSTALLATIONPATH varchar(512) DEFAULT NULL COMMENT 'Path of the installation',
  PRIMARY KEY (RECID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the configuration node type records';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE confoperations (
  RECID int(11) NOT NULL COMMENT 'Unique ID',
  OPERATIONNAME varchar(75) DEFAULT NULL COMMENT 'Name of the operation',
  OPERATIONTYPE varchar(75) DEFAULT NULL COMMENT 'Type of the operation',
  OPERATIONDESCRIPTION varchar(1024) DEFAULT NULL COMMENT 'Operation description',
  FILEPATH varchar(512) DEFAULT NULL COMMENT 'File path',
  NODETYPE bigint(20) DEFAULT NULL COMMENT 'Type of node',
  ISGLOBAL int(11) DEFAULT NULL COMMENT 'Is it global operation',
  ISASYNC int(11) DEFAULT NULL COMMENT 'Is this asynchronous operation',
  PRIMARY KEY (RECID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps the operation details of the configuration';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE contract (
  CONTRACTINDEX int(11) NOT NULL COMMENT 'Index of contract.',
  NAME varchar(128) NOT NULL COMMENT 'Name of contract.',
  DESCRIPTION varchar(512) DEFAULT NULL COMMENT 'contract description.',
  TENURE int(11) NOT NULL COMMENT 'Contract Tenure in Months. Subscriber is bound to be associated with the contract period.',
  AVAILABLEFROM datetime DEFAULT NULL COMMENT 'contract available from Date.',
  WITHDRAWON datetime DEFAULT NULL COMMENT 'contract withdraw on Date.',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD6 int(11) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD7 int(11) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD8 int(11) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD9 int(11) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD10 int(11) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (CONTRACTINDEX),
  UNIQUE KEY CONTRACTNAME_UNIQUE (NAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='The contract is a time-bound consent between an operator and a subscriber.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE correlationids (
  SERVICETRANSACTIONINDEX int(11) NOT NULL COMMENT 'Index of service transaction',
  EXTERNALSYSTEMNAME varchar(512) NOT NULL COMMENT 'Name of external system',
  EXTERNALSYSTEMID varchar(512) NOT NULL COMMENT 'ID of external system',
  PRIMARY KEY (SERVICETRANSACTIONINDEX,EXTERNALSYSTEMNAME,EXTERNALSYSTEMID),
  KEY CORRELATIONID_SERVICE_TX_ID (SERVICETRANSACTIONINDEX),
  KEY EXTERNALSYSTEMID_idx (EXTERNALSYSTEMID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table keeps relationship between service transaction and external system';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE creditlinestatements (
  STATEMENTINDEX bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'Unique Identifier',
  BANKINSTANCEINDEX bigint(11) NOT NULL COMMENT 'primary key of bankInstances table',
  CREDITLINE double NOT NULL COMMENT 'value credited in bankInstances credit limit column',
  SUBSCRIBERINDEX bigint(11) NOT NULL COMMENT 'primary key of users table',
  PERFORMEDBY varchar(254) NOT NULL COMMENT 'store the screen name of operation performer',
  TRANSACTIONDATE datetime NOT NULL COMMENT 'date when value credited in bankInstances creditLimitLine column',
  EXPIRYDATE datetime NOT NULL COMMENT 'date when value credited in bankInstances creditLimitLine column is going to expire',
  CHARGE double NOT NULL COMMENT 'amount charge for credit line',
  TRANSACTIONID varchar(254) NOT NULL COMMENT 'used to identify single transaction to calculated single transaction fee',
  RESET int(4) DEFAULT '0' COMMENT 'Used to check this filed is reset or not 0: not reset 1: reset',
  RESETBY varchar(254) DEFAULT NULL COMMENT 'Store the ID through creditLine get reset',
  PRIMARY KEY (STATEMENTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains statement of credit line purchase.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE credittransferhistory (
  HISTORYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index number',
  SOURCESUBSCRIBERINDEX int(11) NOT NULL COMMENT 'Source subscriberid of credit transfer ',
  DESTSUBSCRIBERINDEX int(11) NOT NULL COMMENT 'Source subscriberid of credit transfer',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'BanktypeIndex of the transferred bank. If transfer operation for payment balance then value will be 0',
  BALANCETRANSFERRED double NOT NULL COMMENT 'Value of the balance transferred',
  TRANSACTIONDATE datetime DEFAULT NULL COMMENT 'Transfer date and time',
  REMARK varchar(650) DEFAULT NULL COMMENT 'To log previous and updated balance of both source & destination subscriber ID',
  COMMENTS varchar(650) DEFAULT NULL COMMENT 'To log the comments put by subscriber',
  transferFee double NOT NULL COMMENT 'Value of the balance transferred',
  dataAllowance double NOT NULL COMMENT 'Value of the balance transferred',
  GifterSubscriptionIdentifier varchar(50) DEFAULT NULL COMMENT 'SubscriptionIdentifier value of gifter',
  GifteeSubscriptionIdentifier varchar(50) DEFAULT NULL COMMENT 'SubscriptionIdentifier value of giftee',
  PRIMARY KEY (HISTORYINDEX),
  KEY CREDITTRANSFERHISTORY_SOURCE_DEST (SOURCESUBSCRIBERINDEX,DESTSUBSCRIBERINDEX),
  KEY CREDITTRANSFERHISTORY_SOURCE_BANKTYPE (SOURCESUBSCRIBERINDEX,BANKTYPEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Holds the history of the credit transfer operations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE credittransferpolicy (
  CREDITTRANSFERPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index number',
  POLICYNAME varchar(255) DEFAULT NULL COMMENT 'Credittransferpolicy name',
  ALLOWEDPLANINDEX varchar(256) NOT NULL COMMENT 'comma seperated plan indices',
  ALLOWEDTRANSFER varchar(256) DEFAULT NULL COMMENT 'Allowed to Transfer Banks',
  CHARGEAMOUNT double DEFAULT NULL COMMENT 'Charge for Credit Transfer',
  CHARGEAMOUNTTYPE int(11) NOT NULL DEFAULT '0' COMMENT 'Type of chargeamount, Value will be as below.\n	0= Flat,\n	1= PERCENT',
  DATACOMMISSION double DEFAULT NULL COMMENT 'Data charge for Credit Transfer',
  DATACOMMISSIONUNIT varchar(255) NOT NULL COMMENT 'Data Commission unit (kb/MB)',
  DATACOMMISSIONTYPE int(11) NOT NULL DEFAULT '0' COMMENT 'Type of dataCommission, Value will be as below.\n	0= Flat,\n	1= PERCENT',
  STARTDATE datetime DEFAULT NULL COMMENT 'Credittransferpolicy activation date. ',
  ENDDATE datetime DEFAULT NULL COMMENT 'Credittransferpolicy withdrawal  date. ',
  DESCRIPTION varchar(720) DEFAULT NULL COMMENT 'Description for  the Credittransferpolicy.',
  DESTPLANINDEX varchar(256) NOT NULL COMMENT 'This column will store index of destination plan',
  PRIMARY KEY (CREDITTRANSFERPOLICYINDEX),
  UNIQUE KEY UQ_GIFTPOLICY_NAME (POLICYNAME)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT=' It maintain information about credit transfer policy';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE cug (
  CUGINDEX int(11) DEFAULT NULL COMMENT 'Index of the CUG.',
  CUGID varchar(28) NOT NULL COMMENT 'Name of the CUG.',
  BILLINGGROUPID int(11) DEFAULT '0' COMMENT 'The rate group Index to be applied for rating calls within the CUG.',
  CUGDESCRIPTION varchar(128) DEFAULT NULL COMMENT 'Description for the CUG.',
  RATINGIDENTIFIER varchar(56) DEFAULT NULL COMMENT 'This column contains RatePlan and Tiered Tariff Policy Names',
  PRIMARY KEY (CUGID),
  UNIQUE KEY CUGID (CUGID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations and details related to CUG (Closed User Group).';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE cugmembers (
  CUGID varchar(28) NOT NULL COMMENT 'The name for the CUG',
  MSISDNNUMBER varchar(16) NOT NULL COMMENT 'The users MSISDN number',
  PRIMARY KEY (CUGID,MSISDNNUMBER),
  CONSTRAINT cugmembers_ibfk_1 FOREIGN KEY (CUGID) REFERENCES cug (CUGID) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all details associated with the members a CUG.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE currencyexchangerates (
  CURRENCYRATESINDEX int(10) NOT NULL AUTO_INCREMENT COMMENT 'Index of the exchange rate record.',
  FROMCURRENCYNAME varchar(20) DEFAULT NULL COMMENT 'Code of the from currency.',
  TOCURRENCYNAME varchar(20) DEFAULT NULL COMMENT 'Code of the to currency.',
  EXCHANGERATE double DEFAULT '0' COMMENT 'Rate of conversion between the 2 currencies.',
  IMPORTDATE datetime DEFAULT NULL COMMENT 'Date on which the conversion rate was imported into the DB',
  PRIMARY KEY (CURRENCYRATESINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of currency exchange rates in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE customerviewhistorytabs (
  TABINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index of the tab',
  TABNAME varchar(50) DEFAULT NULL COMMENT 'Name of the tab',
  PORTLETID varchar(200) DEFAULT NULL COMMENT 'ID of portlet',
  CMD varchar(200) DEFAULT NULL COMMENT 'Command passed for action',
  PRIMARY KEY (TABINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Customer view tabs history information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE customerviewtabs (
  TABINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index of the tab',
  TABNAME varchar(50) DEFAULT NULL COMMENT 'Name of the tab',
  PORTLETID varchar(200) DEFAULT NULL COMMENT 'ID of portlet',
  CMD varchar(200) DEFAULT NULL COMMENT 'Command passed for action',
  PRIMARY KEY (TABINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Customer view tabs information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE customfieldsentity (
  ENTITYNAME varchar(200) NOT NULL COMMENT 'Name of the entity class or table',
  FIELDNAME varchar(200) NOT NULL COMMENT 'Name of the variable or column ',
  FIELDLABEL varchar(200) NOT NULL COMMENT 'Name of that particular column on form page',
  FIELDVALUES varchar(1000) DEFAULT NULL COMMENT 'Value of that field ',
  REQUIRED int(1) DEFAULT '0' COMMENT 'If we want to make filed mandatory',
  VALIDATION varchar(200) DEFAULT NULL COMMENT 'For any specific restriction',
  EXPRESSION varchar(200) DEFAULT NULL COMMENT 'For any specific expression',
  FIELDTYPE varchar(200) DEFAULT NULL COMMENT 'Specify the data type',
  ISNUMERIC int(1) DEFAULT '0' COMMENT 'Specify for number only',
  ENABLED tinyint(1) DEFAULT '1' COMMENT 'If we want to make field enabled',
  READONLY tinyint(1) DEFAULT '0' COMMENT 'To toggle the read only attribute of the text field',
  FIELDLENGTH int(4) DEFAULT '250' COMMENT 'Size of the field',
  PRIMARY KEY (ENTITYNAME,FIELDNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to define Custom fields for an entity.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE customsessionattributes (
  CUSTOMSESSIONATTRIBUTESINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of custom session attribute',
  ATTRIBUTENAME varchar(255) DEFAULT NULL COMMENT 'Session attribute name',
  COLUMNNAME varchar(255) DEFAULT NULL COMMENT 'Name of the column',
  ACTION int(11) DEFAULT '0' COMMENT 'The action to be performed',
  PRIMARY KEY (CUSTOMSESSIONATTRIBUTESINDEX),
  UNIQUE KEY UQ_CSA_ATTRIBUTENAME (ATTRIBUTENAME),
  UNIQUE KEY UQ_CSA_COLUMNNAME (COLUMNNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Used to maintain custom session attributes';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE datatableviewpreferences (
  PLID bigint(20) NOT NULL,
  USERID bigint(20) NOT NULL COMMENT 'ID of user',
  TABLEID varchar(200) NOT NULL COMMENT 'Table ID',
  HIDDENCOLUMNS text NOT NULL COMMENT 'Hidden columns',
  SEARCHCOLUMNS text NOT NULL COMMENT 'Columns to be searched',
  COLUMNORDER text NOT NULL COMMENT 'Order in which column is to be displayed',
  PRIMARY KEY (PLID,USERID,TABLEID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores the table view of the front end';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE deletedtroubleticketshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which the trouble ticket was deleted.',
  OPERATOR varchar(253) DEFAULT NULL COMMENT 'Operator name',
  TROUBLETICKETINDEX int(11) NOT NULL COMMENT 'Index of the trouble ticket.',
  PROBLEMDESCRIPTION varchar(3900) DEFAULT NULL COMMENT 'Description of the problem for which the trouble ticket is reported.',
  RESOULTIONDESCRIPTION varchar(255) DEFAULT NULL COMMENT 'The proposed resolution for the reported problem.',
  SEVERITY varchar(50) DEFAULT NULL COMMENT 'Severity of the Problem (Low, Medium, High or Critical). ',
  STATUS varchar(50) DEFAULT NULL COMMENT 'Status of Trouble Ticket \n	1= Open,\n	2= Resolved,\n	3= In Progress,\n	4= verified or \n	99= Closed',
  LASTSTATUSUPDATETIME datetime DEFAULT NULL COMMENT 'Last date and time when the trouble ticket was updated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket was created.',
  CREATEDBY varchar(253) DEFAULT NULL COMMENT 'Person who created the ticket',
  TICKETOWNER varchar(32) DEFAULT NULL COMMENT 'Owner of the ticket.',
  PRIORITY varchar(50) DEFAULT NULL COMMENT 'Priority of the ticket.',
  SYNOPSIS varchar(255) DEFAULT NULL COMMENT 'Synopsis of the ticket',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user for whom the ticket has been raised',
  MASTERTICKETID int(11) DEFAULT NULL COMMENT 'Index of the ticket which is the master of this ticket.',
  USERGROUPINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user group',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  CUSTOMFIELD1 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD6 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD7 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD8 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD9 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD10 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  ITEM varchar(45) DEFAULT NULL COMMENT 'Not in use',
  TTCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket category',
  TTSUBCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket sub category',
  CUSTOMFIELD11 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD12 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD13 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD14 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD15 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD16 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD17 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD18 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD19 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD20 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  INTERNALCOMMENTS text COMMENT 'Text of the comments not visible to user',
  EXTERNALCOMMENTS text COMMENT 'Text of the comment visible to user',
  LASTUPDATEDFROMIP varchar(56) DEFAULT NULL COMMENT 'IP from where the ticket is last updated ',
  TICKETDUEDATE datetime DEFAULT NULL COMMENT 'Due date of the ticket when it will be resolved',
  TTCLOSEDATE datetime DEFAULT NULL COMMENT 'Closed date of the ticket',
  PRIMARY KEY (HISTORYDATE,TROUBLETICKETINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of all the deleted trouble tickets and trouble tickets history associated with deleted users.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE discountpolicies (
  DISCOUNTPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'The Discount Policy Index.',
  DISCOUNTPOLICYNAME varchar(255) DEFAULT NULL COMMENT 'The Discount Policy Name.',
  DESCRIPTION varchar(100) DEFAULT NULL COMMENT 'The Discount Policy Description.',
  ACTIVE int(11) DEFAULT '0' COMMENT 'flag is used to decide wither service option is ready to use or not',
  REFERRALCOUNT int(11) DEFAULT NULL COMMENT 'Minimum number of referrals to be checked for each customer to offer discount to that particular customer',
  CREDITGLCODE int(11) NOT NULL DEFAULT '515' COMMENT 'The General Ledger Code or section code to associate with the discounts given in a bill. Default 515',
  PERCENTDISCOUNT double DEFAULT NULL COMMENT 'The percentage of customers bill for the respective billing cycle as discount.',
  FIXEDDISCOUNT double DEFAULT NULL COMMENT 'The number of fixed dollars to be given as credit to the customer. This value is given to the customer irrespective of his referrals.',
  MINREFERRALREVENUE bigint(20) NOT NULL DEFAULT '0' COMMENT 'Minimum revenue amount to give referral discount.',
  PROMOTIONOFFERID varchar(255) DEFAULT NULL,
  RULE varchar(4096) DEFAULT NULL COMMENT 'In case of query based discount configured query rule will be stored in this column.',
  IGNOREINVOICETOTAL int(11) NOT NULL DEFAULT '0' COMMENT 'To ignore the total invoice of the user',
  TYPE int(11) NOT NULL DEFAULT '0' COMMENT 'Type of discounts, Value will be as below.\n	0= Flat Discount\n	1= Referral Discount\n	2= Query Based\n	3= Advance Payment',
  NOOFRENTALS int(11) NOT NULL DEFAULT '0' COMMENT 'No of rentals, If type is advance payment.',
  PRIMARY KEY (DISCOUNTPOLICYINDEX),
  UNIQUE KEY UQ_DISCOUNTPOLICIES_NAME (DISCOUNTPOLICYNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations and details associated with Discount Policies.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE dispatchorder (
  DISPATCHORDERINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  DISPATCHDATE datetime NOT NULL COMMENT 'Time when action was performed',
  SALESORDERINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  CUSTOMERNAME varchar(253) DEFAULT NULL COMMENT 'ID of system user who performed the operation',
  CUSTOMERMOBILE varchar(64) DEFAULT '0' COMMENT 'The activity performed under operation add, update or delete',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Table name on which operation was performed',
  SYSTEMUSERINDEX int(11) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  TAXTOTAL double(10,4) DEFAULT NULL COMMENT 'The complete data of operation',
  DISCOUNTTOTAL double(10,4) DEFAULT NULL COMMENT 'The complete data of operation',
  COSTTOTAL double(10,4) DEFAULT NULL COMMENT 'The complete data of operation',
  TOTALPAYABLE double(10,4) DEFAULT NULL COMMENT 'The complete data of operation',
  DOWNLOADFILEPATH varchar(253) DEFAULT NULL COMMENT 'ID of system user who performed the operation',
  paymentMethod int(4) DEFAULT NULL,
  PRIMARY KEY (DISPATCHORDERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE dispatchorderdetail (
  DISPATCHORDERDETAILINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  DISPATCHORDERINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  INVENTORYTYPEINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  DEVICETYPE varchar(64) NOT NULL COMMENT 'Index of Action log',
  QUANTITY int(11) NOT NULL COMMENT 'Index of Action log',
  SERIALNUMBER varchar(128) NOT NULL COMMENT 'Index of Action log',
  COST double(10,4) NOT NULL COMMENT 'Index of Action log',
  CATEGORY varchar(64) DEFAULT '0' COMMENT 'Index of Action log',
  TAXPERCENT double(10,4) NOT NULL COMMENT 'Index of Action log',
  TAXTOTAL double(10,4) NOT NULL COMMENT 'Index of Action log',
  DISCOUNTPERCENT double(10,4) NOT NULL COMMENT 'Index of Action log',
  DISCOUNTTOTAL double(10,4) NOT NULL COMMENT 'Index of Action log',
  ITEMTOTAL double(10,4) NOT NULL COMMENT 'Index of Action log',
  isReturned int(4) DEFAULT NULL,
  discountFlat double(10,4) DEFAULT '0.0000' COMMENT 'Flat Discount amount',
  taxExclusiveAmount double(10,4) DEFAULT '0.0000' COMMENT 'taxExclusiveAmount',
  PRIMARY KEY (DISPATCHORDERDETAILINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE dscnotifications (
  recid bigint(20) NOT NULL,
  configurationId bigint(20) DEFAULT NULL,
  nodeId bigint(20) DEFAULT NULL,
  notifyPort varchar(75) DEFAULT NULL,
  modifiedData varchar(75) DEFAULT NULL,
  PRIMARY KEY (recid)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain DSC notifications';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE dunningnotificationlogs (
  NOTIFICATIONLOGINDEX int(11) NOT NULL COMMENT 'Notification log index',
  USERINDEX bigint(20) NOT NULL COMMENT 'User index',
  HOTLINESTATUS int(11) NOT NULL COMMENT 'Status of user whether he is online or not',
  TIMESTAMP datetime NOT NULL COMMENT 'Date when user was online',
  ISACKNOWLEDGED smallint(6) NOT NULL COMMENT 'To check whether dunning notification logs are acknowledged or not',
  PRIMARY KEY (NOTIFICATIONLOGINDEX,TIMESTAMP),
  KEY TIMESTAMP_DUNNINGNOTLOGS (TIMESTAMP),
  KEY ISACKNOWLEDGED_DUNNINGNOTLOGS (ISACKNOWLEDGED),
  KEY USERINDEX_DUNNINGNOTLOGS (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table logs the dunning messages to the user'
PARTITION BY RANGE  COLUMNS(TIMESTAMP)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE entitylocks (
  LOCKINDEX bigint(20) NOT NULL COMMENT 'Index of Entity Locks',
  LOCKID bigint(20) NOT NULL COMMENT 'ID of Entity Locks',
  ENTITY varchar(56) DEFAULT NULL COMMENT 'Name of Entity or class',
  LOCKTIME datetime NOT NULL COMMENT 'Date and time when locked',
  UNLOCKTIME datetime DEFAULT NULL COMMENT 'Unlock time',
  LOCKEDBY varchar(56) DEFAULT NULL COMMENT 'Name of person who acquired entity lock',
  LOCKMODE varchar(56) DEFAULT NULL COMMENT 'Mode of lock',
  PRIMARY KEY (LOCKINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores the entity locked status and who has done it';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE escalationjob (
  ESCALATIONJOBINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of escalation job.',
  TROUBLETICKETINDEX int(11) NOT NULL COMMENT 'Index of the trouble ticket',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket was created.',
  CREATEDBY varchar(128) DEFAULT NULL COMMENT 'User who created trouble ticket',
  UPDATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket was updated.',
  ESCALATIONDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket will escalate.',
  TROUBLETICKETESCALATIONRULEINDEX int(11) DEFAULT NULL COMMENT 'Index of Trouble ticket escalation rule.',
  PRIMARY KEY (ESCALATIONJOBINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE event (
  EVENTNAME varchar(150) NOT NULL DEFAULT '' COMMENT 'Name of the event that took place.',
  EVENTTYPE int(11) DEFAULT NULL COMMENT 'Type of the event that took place.',
  SENTFROM varchar(150) DEFAULT NULL COMMENT 'ID of sender',
  SUBJECT varchar(150) CHARACTER SET utf8 DEFAULT NULL COMMENT 'Subject',
  CUSTOM1 varchar(200) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOM2 varchar(200) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOM3 varchar(200) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CONTENTS text CHARACTER SET utf8 COMMENT 'Contents of the message',
  BEFORESC text COMMENT 'The events which are to be performed before sending',
  AFTERSC text COMMENT 'The events which are to be performed after sending',
  CUSTOM4 varchar(200) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  PRIMARY KEY (EVENTNAME),
  KEY ID_eventname (EVENTNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Event information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE eventtype (
  EVENTTYPEID bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID of the event type that took place.',
  CLASSNAME varchar(150) DEFAULT NULL COMMENT 'Class name for the event type',
  TYPENAME varchar(150) DEFAULT NULL COMMENT 'Name of the event type',
  HTMLCONTENTS varchar(1) DEFAULT NULL COMMENT 'Flag to notify HTML support for contents.',
  FIELDCONFIG text COMMENT 'Content of the Event',
  PRIMARY KEY (EVENTTYPEID)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=latin1 COMMENT='This table maintain Event type information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE exporttemplate (
  TEMPLATEINDEX int(11) NOT NULL COMMENT 'Index of template',
  TEMPLATENAME varchar(45) DEFAULT NULL COMMENT 'Name of template',
  TEMPLATEDESCRIPTION varchar(450) DEFAULT NULL COMMENT 'Description regarding template',
  CREATEDBY varchar(45) DEFAULT NULL COMMENT 'Name of the creator of template',
  LASTUPDATEDBY varchar(45) DEFAULT NULL COMMENT 'Hold the data name which update or create the template',
  LASTUPDATEDON datetime DEFAULT NULL COMMENT 'Hold the date and time on which template is updated',
  TPLTABLES varchar(450) DEFAULT NULL COMMENT 'Table used to create template',
  SELECTEDFIELDS varchar(9999) DEFAULT NULL COMMENT 'Columns of the table used to create template',
  WHERECLAUSE varchar(450) DEFAULT NULL COMMENT 'Conditions apply in the template',
  PRIMARY KEY (TEMPLATEINDEX),
  UNIQUE KEY TEMPLATENAME_UNIQUE (TEMPLATENAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Table hold the data regarding export template';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE externaltransactionlog (
  TRANSACTIONLOGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the transaction log.',
  TRANSACTIONTIME datetime NOT NULL COMMENT 'Time of the transaction.',
  USERID varchar(253) DEFAULT NULL COMMENT 'User ID who has performed the transaction.',
  TRANSACTIONTYPE int(11) DEFAULT NULL COMMENT 'Type of the transaction that has been performed: Credit, Debit, Get Balance, Voucher Refill, Suspend/Unsuspend for a user.',
  TRANSACTIONDATA varchar(1024) DEFAULT NULL COMMENT 'Description of the transaction.',
  EXTERNALSYSTEM int(11) DEFAULT NULL COMMENT 'External System for which the transaction has been performed: Charging Gateway, CAI',
  TRANSACTIONRESULT int(11) DEFAULT NULL COMMENT 'If set to 1, the result of the transaction is success. If set to 0, the result of the transaction is failure.',
  RESPONSECODE int(11) DEFAULT NULL COMMENT 'Response code from external systems.',
  REQUESTTYPE int(11) DEFAULT NULL COMMENT 'The type of the request.',
  PRIMARY KEY (TRANSACTIONLOGINDEX,TRANSACTIONTIME),
  KEY EXTXL_TXTIME_INDEX (TRANSACTIONTIME),
  KEY EXTXL_USERID_INDEX (USERID),
  KEY EXTXL_EXTERNALSYSTEM_INDEX (EXTERNALSYSTEM),
  KEY EXTXL_TRANSACTIONRESULT_INDEX (TRANSACTIONRESULT),
  KEY EXTXL_REQUESTTYPE_INDEX (REQUESTTYPE),
  KEY EXTXL_COMPOSITE1_INDEX (TRANSACTIONTIME,USERID,EXTERNALSYSTEM,REQUESTTYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains a log of all the transactions with the External Systems such as MINSAT CAI, Charging Gateway.'
PARTITION BY RANGE  COLUMNS(TRANSACTIONTIME)
(PARTITION P0201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P0201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P0201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P0201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P0201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P0201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P0201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P0201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P0201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P0201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P0201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P0201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P0201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P0201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P0201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P0201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P0201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P0201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P0201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P0201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P0201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P0201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P0201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P0201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P0201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P0202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P0202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P0202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P0202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P0202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P0202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P0202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P0202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P0202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P0202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P0202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P0202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P0202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P0202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P0202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P0202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P0202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P0202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P0202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P0202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P0202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P0202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P0202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE failedaccountinglog (
  SESSIONID varchar(256) NOT NULL COMMENT 'Session Identifier',
  ORIGINHOST varchar(52) NOT NULL COMMENT 'Origin Host',
  ORIGINREALM varchar(52) NOT NULL COMMENT 'Origin Realm',
  DESTINATIONHOST varchar(52) NOT NULL COMMENT 'Destination Host',
  DESTINATIONREALM varchar(52) NOT NULL COMMENT 'Destination Realm',
  FRAMEDIPADDRESS int(11) DEFAULT NULL COMMENT 'Session IP',
  STARTDATETIME datetime NOT NULL COMMENT 'Date and Time when session is added',
  SUBSCRIPTIONINDEX int(11) NOT NULL COMMENT 'The subscription identifier',
  FAILURECODE varchar(52) NOT NULL COMMENT 'Failure Code',
  RERATE int(1) NOT NULL DEFAULT '0' COMMENT 'Default 0, Flag to set request to rate CDR',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'Subscriber MSISDN',
  IMSI varchar(16) DEFAULT NULL COMMENT 'Subscriber IMSI',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'Subscriber SIP_URI',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'Subscriber NAI',
  SUBSCRIBERID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier in Charging / Billing system. Unique constraints',
  CALLEDSTATIONID varchar(253) DEFAULT NULL COMMENT 'The station to which call was made',
  CALLINGSTATIONID varchar(253) DEFAULT NULL COMMENT 'The station which made the call',
  QUOTA bigint(20) DEFAULT '0' COMMENT 'Quota to be allocated as per rate plan',
  SERVICECONTEXTID varchar(64) DEFAULT NULL COMMENT 'Service Context Identifier received in CC-Request',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'Application Identifier received in CC-Request',
  TOTALVOLUME bigint(20) DEFAULT '0' COMMENT 'Total usage done in bytes by subscriber',
  UPLINKVOLUME bigint(20) DEFAULT '0' COMMENT 'Downloaded usage in bytes by subscriber',
  DOWNLINKVOLUME bigint(20) DEFAULT '0' COMMENT 'Uploaded usage in bytes by subscriber',
  EVENT int(11) DEFAULT '0' COMMENT 'Event usage received in CC-Service-Specific-Units',
  ERRORMESSAGE varchar(256) DEFAULT NULL COMMENT 'Reason for failure'
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the failed request accounting Log';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE feestype (
  FEETYPEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Fees type Index',
  NAME varchar(128) NOT NULL COMMENT 'Name of fee.',
  DESCRIPTION varchar(256) DEFAULT NULL COMMENT 'fee description.',
  GLCODE smallint(6) NOT NULL COMMENT 'Fee type GLCode',
  PRIMARY KEY (FEETYPEINDEX),
  UNIQUE KEY NAME_UNIQUE (NAME)
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE financialtransactions (
  FINANCIALTRANSACTIONINDEX int(10) NOT NULL AUTO_INCREMENT COMMENT 'INDEX OF THE FINANCIAL TRANSACTION',
  CREATEDATE datetime NOT NULL COMMENT 'THE DATE ON WHICH THE TRANSACTION HAS TAKEN PLACE',
  USERINDEX bigint(19) NOT NULL COMMENT 'INDEX OF THE USER FOR WHICH THE TRANSACTION HAS TAKEN PLACE',
  OPERATIONEVENTINDEX int(10) NOT NULL COMMENT 'INDEX OF THE OPERATION FOR WHICH THIS FINANCIAL TRANSACTION HAPPEN',
  TRANSTYPE bigint(19) NOT NULL COMMENT 'TYPE OF THE TRANSACTION: INVOICE/PAYMENT. 1= CREDIT AND 2 = DEBIT',
  REFERENCE bigint(19) DEFAULT NULL COMMENT 'IF TRANSACTION TYPE IS SET TO 2 THEN REFERENCE CONTAINS THE PAYMENT NUMBER FOR THE USER FROM PAYMENTS TABLE. IF TRANS TYPE IS SET TO 1 THEN REFERENCE CONTAINS THE BILL INDEX FOR THE USER FROM BILLS TABLE. CAN BE NULL IN CASE OF NO INVOICE GENERATION FOR ANY DEBIT TRANSACTION.',
  TOTAL double NOT NULL COMMENT 'THE TOTAL AMOUNT WHICH IS CREDITED / DEDUCTED.',
  REMARK varchar(400) DEFAULT NULL COMMENT 'REMARK',
  PERFORMEDBY varchar(150) DEFAULT NULL COMMENT 'IF OPERATION IS PERFORMED BY SYSTEM USER THEN PERFORMEDBY CONTAINS SYSTEM USER ID AND IF OPERATION IS PERFORMED BY SYSTEM USER THEN PERFORMEDBY CONTAINS SUBSCRIBERID',
  CUSTOMINFO1 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 1',
  CUSTOMINFO2 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 2',
  CUSTOMINFO3 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 3',
  CUSTOMINFO4 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 4',
  CUSTOMINFO5 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 5',
  CUSTOMNUMFIELD1 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 1',
  CUSTOMNUMFIELD2 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 2',
  CUSTOMNUMFIELD3 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 3',
  CUSTOMNUMFIELD4 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 4',
  CUSTOMNUMFIELD5 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 5',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 1',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 2',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 3',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 4',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 5',
  Balance double DEFAULT '0' COMMENT 'To hold subscriber balance at the time of transaction. This will have periodic detail of the balance',
  TOTALINPREFERREDCURRENCY double DEFAULT '0' COMMENT 'To hold transaction in preferred currency',
  PRIMARY KEY (FINANCIALTRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='MAINTAINS DETAILS FOR ALL THE FINANCIAL TRANSACTIONS FOR EVERY EVENT';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE financialtransactionshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which Billing Transaction was deleted.',
  FINANCIALTRANSACTIONINDEX int(10) NOT NULL COMMENT 'INDEX OF THE FINANCIAL TRANSACTION',
  CREATEDATE datetime NOT NULL COMMENT 'THE DATE ON WHICH THE TRANSACTION HAS TAKEN PLACE',
  USERINDEX bigint(19) NOT NULL COMMENT 'INDEX OF THE USER FOR WHICH THE TRANSACTION HAS TAKEN PLACE',
  OPERATIONEVENTINDEX int(10) NOT NULL COMMENT 'INDEX OF THE OPERATION FOR WHICH THIS FINANCIAL TRANSACTION HAPPEN',
  TRANSTYPE bigint(19) NOT NULL COMMENT 'TYPE OF THE TRANSACTION: INVOICE/PAYMENT. 1= CREDIT AND 2 = DEBIT',
  REFERENCE bigint(19) DEFAULT NULL COMMENT 'IF TRANSACTION TYPE IS SET TO 2 THEN REFERENCE CONTAINS THE PAYMENT NUMBER FOR THE USER FROM PAYMENTS TABLE. IF TRANS TYPE IS SET TO 1 THEN REFERENCE CONTAINS THE BILL INDEX FOR THE USER FROM BILLS TABLE. CAN BE NULL IN CASE OF NO INVOICE GENERATION FOR ANY DEBIT TRANSACTION.',
  TOTAL double NOT NULL COMMENT 'THE TOTAL AMOUNT WHICH IS CREDITED / DEDUCTED.',
  REMARK varchar(400) DEFAULT NULL COMMENT 'REMARK',
  PERFORMEDBY varchar(150) DEFAULT NULL COMMENT 'IF OPERATION IS PERFORMED BY SYSTEM USER THEN PERFORMEDBY CONTAINS SYSTEM USER ID AND IF OPERATION IS PERFORMED BY SYSTEM USER THEN PERFORMEDBY CONTAINS SUBSCRIBERID',
  CUSTOMINFO1 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 1',
  CUSTOMINFO2 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 2',
  CUSTOMINFO3 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 3',
  CUSTOMINFO4 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 4',
  CUSTOMINFO5 varchar(150) DEFAULT NULL COMMENT 'CUSTOM INFO FIELD 5',
  CUSTOMNUMFIELD1 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 1',
  CUSTOMNUMFIELD2 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 2',
  CUSTOMNUMFIELD3 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 3',
  CUSTOMNUMFIELD4 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 4',
  CUSTOMNUMFIELD5 int(11) DEFAULT NULL COMMENT 'CUSTOM NUM FIELD 5',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 1',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 2',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 3',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 4',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'CUSTOM DATE FIELD 5',
  Balance double DEFAULT '0' COMMENT 'To hold subscriber balance at the time of transaction. This will have periodic detail of the balance',
  TOTALINPREFERREDCURRENCY double DEFAULT '0' COMMENT 'To hold transaction in preferred currency',
  PRIMARY KEY (HISTORYDATE,FINANCIALTRANSACTIONINDEX,USERINDEX,TRANSTYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='MAINTAINS DETAILS FOR ALL THE FINANCIAL TRANSACTIONS FOR EVERY EVENT'
PARTITION BY RANGE  COLUMNS(HISTORYDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE freezeaccountpolicy (
  FREEZEACCOUNTPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the freeze account policy',
  FREEZEACCOUNTPOLICYNAME varchar(128) NOT NULL COMMENT 'Name of the freeze account policy',
  DESCRIPTION varchar(512) DEFAULT NULL COMMENT 'Description of the freeze account policy',
  MAXFREEZEPERIOD int(3) DEFAULT '0' COMMENT 'Maximum Freeze period duration is x days',
  MININTERVAL int(3) DEFAULT '0' COMMENT 'Interval between two Freeze should be min x days',
  MAXTIMESINYEAR int(3) DEFAULT '0' COMMENT 'Freeze account not allowed for more than x no of times in a year',
  FIXEDFREEZEFEE double DEFAULT '0' COMMENT 'This field store Fixed Freeze Fee for freeze account policy',
  GLCODEFORFIXEDFREEZEFEE int(5) DEFAULT '511' COMMENT 'This field store GL code for fixed freeze fee.',
  ACTIVE int(6) DEFAULT '1',
  FREEZEFEEPERBILLINGCYCLE double DEFAULT '0' COMMENT 'This field store freeze fee per billing cycle',
  GLCODEPERBILLINGCYCLE int(5) DEFAULT '536' COMMENT 'This field store GL code for per billing cycle fee.',
  PRIMARY KEY (FREEZEACCOUNTPOLICYINDEX),
  UNIQUE KEY FREEZEACCOUNTPOLICYNAME_UNIQUE (FREEZEACCOUNTPOLICYNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the FREEZE ACCOUNT POLICY';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE freezerequests (
  FREEZEREQUESTINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the freeze request',
  SUBSCRIBERINDEX int(11) NOT NULL COMMENT 'User Index of the freeze request',
  FREEZEREQUESTDATE datetime NOT NULL COMMENT 'Freeze request actual date',
  STARTFREEZEDATE datetime NOT NULL COMMENT 'Freeze request start date',
  ENDFREEZEDATE datetime NOT NULL COMMENT 'Freeze request end date',
  UNFREEZEREQUESTDATE datetime DEFAULT NULL COMMENT 'Actual unfreeze request date',
  STATUS smallint(6) NOT NULL DEFAULT '0' COMMENT 'Freeze request state 0=Pending, 1=Freese, 2=Unfreeze',
  PROCESSINGFEE double DEFAULT '0' COMMENT 'Processing fee charge',
  OPERATIONCOMMENTS text COMMENT 'Freeze operation comments',
  UNFREEZECOMMENTS text COMMENT 'Unfreeze operation comments',
  RESPONSECODE varchar(128) DEFAULT NULL COMMENT 'Freeze request response code',
  RESPONSEMESSAGE varchar(512) DEFAULT NULL COMMENT 'Freeze request response message',
  PRIMARY KEY (FREEZEREQUESTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the Freeze / Unfreeze request of users';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE helpdoc (
  helpdocid int(11) NOT NULL AUTO_INCREMENT,
  pointer varchar(145) DEFAULT NULL,
  link varchar(998) DEFAULT NULL,
  description varchar(998) DEFAULT NULL,
  helpdocconfigurationid int(11) NOT NULL,
  PRIMARY KEY (helpdocid),
  UNIQUE KEY pointer_UNIQUE (pointer),
  KEY helpdocconfigurationid_idx (helpdocconfigurationid),
  CONSTRAINT helpdocconfigurationid FOREIGN KEY (helpdocconfigurationid) REFERENCES helpdocconfiguration (helpdocconfigurationid) ON UPDATE NO ACTION
) ENGINE=InnoDB AUTO_INCREMENT=89 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE helpdocconfiguration (
  helpdocconfigurationid int(11) NOT NULL AUTO_INCREMENT,
  pagename varchar(200) DEFAULT NULL,
  url varchar(200) DEFAULT NULL,
  suffix varchar(200) DEFAULT NULL,
  urlparameters varchar(200) DEFAULT NULL,
  PRIMARY KEY (helpdocconfigurationid)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE holidaypolicy (
  HOLIDAYPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the holiday policy.',
  HOLIDAYPOLICYNAME varchar(32) NOT NULL COMMENT 'Name of the holiday policy.',
  DESCRIPTION varchar(64) DEFAULT NULL COMMENT 'Description of the holiday policy.',
  PRIMARY KEY (HOLIDAYPOLICYINDEX),
  UNIQUE KEY UQ_HOLIDAYPOLICY (HOLIDAYPOLICYNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details related to holiday policies for rating special days.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE instalmentcharge (
  INSTALMENTCHARGEINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the instalement charge.',
  SERVICEOPTIONINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  BILLINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index from the bills table.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Service Index',
  BILLED int(11) DEFAULT '0' COMMENT 'flag is used to decide whether charge has been billed or not.',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the Service option.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the charge.',
  CHARGEDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  BILLDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  PRODUCTINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  CHARGETYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  INSTALMENTNUMBER int(11) DEFAULT '1' COMMENT 'Instalment number of charge being processed.',
  PRIMARY KEY (INSTALMENTCHARGEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain charges which are to be paid in instalments';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE instalmentchargehistory (
  HISTORYDATE datetime DEFAULT NULL COMMENT 'Date when the user got deleted.',
  INSTALMENTCHARGEINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the instalement charge.',
  SERVICEOPTIONINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  BILLINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index from the bills table.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Service Index',
  BILLED int(11) DEFAULT '0' COMMENT 'flag is used to decide whether charge has been billed or not.',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the Service option.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the charge.',
  CHARGEDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  BILLDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  PRODUCTINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  CHARGETYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  INSTALMENTNUMBER int(11) DEFAULT '1',
  PRIMARY KEY (INSTALMENTCHARGEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain history of charges which have been paid/to be paid in instalments but the user has been deleted.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE intermediatebills (
  BILLINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the intermediatebill.',
  BILLTYPE smallint(6) DEFAULT '0' COMMENT 'Entity for which the intermediatebill was raised: user/group/proxy.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the entity for which the intermediatebill was raised user/group/proxy.',
  BILLSTARTDATE datetime DEFAULT NULL COMMENT 'Start date of the invoice that was generated.',
  BILLENDDATE datetime DEFAULT NULL COMMENT 'End date of the invoice that was generated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the invoice that was generated.',
  EMAILED smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the invoice to the user.',
  CHARGED smallint(6) NOT NULL DEFAULT '0' COMMENT 'Not in use.',
  EMAILEDSESSIONS smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the Session Report.',
  paymentnumber int(11) NOT NULL DEFAULT '0' COMMENT 'the payment ID for post amount',
  EXPORTED1 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the Invoice is exported and if set to 0, Invoice is not exported.',
  EXPORTED2 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to  1, it indicates that the intermediatebill is exported for online 	 payment processing.',
  PAYMENTBALANCE double DEFAULT '0' COMMENT 'Payment Balance',
  TOTAL double DEFAULT '0' COMMENT 'Total intermediatebill amount',
  SUBTOTAL double DEFAULT '0' COMMENT 'Subtotal ',
  EXPORTED3 smallint(6) DEFAULT '0' COMMENT 'Exported',
  DUEDATE datetime DEFAULT NULL COMMENT 'Bill payment due date',
  INVOICEPATH varchar(1024) DEFAULT NULL COMMENT 'Path for the generated invoice html file',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For multi-currency support - preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Total Foreign currency charged',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the intermediatebill was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the intermediatebill was generated',
  FOREIGNCURRENCYTOTAL double DEFAULT '0' COMMENT 'Invoice amount total in foreign currency',
  FOREIGNCURRENCYSUBTOTAL double DEFAULT '0' COMMENT 'Invoice amount subtotal in foreign currency',
  EXTERNALREFNO varchar(128) DEFAULT NULL COMMENT 'External reference number for the invoice',
  USAGEPERIODSTARTDATE datetime DEFAULT NULL COMMENT 'Usage period start date',
  USAGEPERIODENDDATE datetime DEFAULT NULL COMMENT 'Usage period end date',
  SRCACCTINDEX int(11) DEFAULT '0' COMMENT 'Source Account index of user',
  DESTACCTINDEX int(11) DEFAULT '0' COMMENT 'Destination Account index of user',
  UNPAIDAMOUNT double DEFAULT '0' COMMENT 'Amount unpaid by the user',
  PAYBYDATE datetime DEFAULT NULL COMMENT 'Date till when the payment must be done.',
  SENDFORALLOCATION smallint(6) DEFAULT '1' COMMENT 'Not in use',
  BILLINGFUNCTIONCODE int(11) NOT NULL DEFAULT '0' COMMENT 'The code for the billing function',
  BILLTESTTARGETINDEX int(11) NOT NULL DEFAULT '-1' COMMENT 'The index of targetname in BillTestTarget. As of now not being used by Bills.',
  PRIMARY KEY (BILLINDEX),
  UNIQUE KEY UQ_BILLS_USER (BILLTYPE,USERINDEX,BILLSTARTDATE,BILLENDDATE),
  KEY BILLS_CREATEDATE (CREATEDATE),
  KEY BILLS_USERINDEX (USERINDEX),
  KEY BILLS_TOTAL (TOTAL),
  KEY BILLS_BILLTYPE (BILLTYPE),
  KEY BILLS_EMAILEDSESSIONS (EMAILEDSESSIONS),
  KEY BILLS_EMAILED (EMAILED)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all the bills or invoices raised for the user.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE intermediatebillssections (
  BILLINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the intermediate bill to which this particular intermediate bill 	section belongs.',
  BILLSECTIONINDEX smallint(6) NOT NULL DEFAULT '0' COMMENT 'The index of this intermediate bill section.',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the ServiceOption to which this particular intermediate bill section belongs.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The intermediate bill section type',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the intermediate bill section.',
  INFO1 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO2 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO3 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The remark corresponding to the intermediate bill section.',
  GLCODE int(11) DEFAULT '500' COMMENT 'The General Ledger Code or section code to associate with the intermediate bill section.',
  FOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Equivalent charge in the users preferred currency (if different from the base currency)',
  PRODUCTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The product index against which the charges have been applied.',
  PRIMARY KEY (BILLINDEX,BILLSECTIONINDEX),
  KEY BILLSSECTIONS_BILLINDEX (BILLINDEX),
  KEY BILLSSECTIONS_TYPE (TYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all sections (Intermediate Bill Items) for a bill or invoice raised for customers.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE internetusageactivity (
  ActivityID int(11) NOT NULL COMMENT 'Index of the activity',
  ActivityGroup varchar(50) NOT NULL COMMENT 'Activity group like Browsing,Emailing,Downloading',
  ActivityName varchar(200) CHARACTER SET utf8 NOT NULL COMMENT 'Name of the activity like Streaming Music, chat etc',
  ActivityUnitName varchar(50) NOT NULL COMMENT 'Unit of measurement, eg Hours, Email, Songs etc',
  ActivityDescription varchar(500) CHARACTER SET utf8 DEFAULT NULL COMMENT 'Short description of the activity, to be shown as help text to user',
  UsageCalcFactor int(11) NOT NULL COMMENT 'Calculation factor, eg 200 (would mean 200KB/Hour)',
  CalcFactorDataUnit varchar(15) NOT NULL COMMENT 'Calculation factor unit, eg KB, MB, GB',
  UsageCalcFactorInBytes bigint(20) NOT NULL COMMENT 'Byte conversion of calculation factor for easy calculation',
  isActive int(1) DEFAULT NULL COMMENT 'Flag to make the activity visible/invisible in self-care.1=Enabled,0=Disabled',
  PRIMARY KEY (ActivityID),
  UNIQUE KEY ActivityID_UNIQUE (ActivityID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table stores the browsing activity data which will be used for plan advisor';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE inventorydepletionthreshold (
  THRESHOLDINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of inventory depletion threshold',
  INVENTORYTYPEINDEX int(11) NOT NULL COMMENT 'Index of the inventory type to which this item belongs.',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Index Of Affiliate',
  DEPLETIONALERTTHRESHOLD int(11) DEFAULT '0' COMMENT 'Depletion Alert Threshold',
  PRIMARY KEY (THRESHOLDINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains depletion threshold of inventory at the affiliate level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE inventoryrepository (
  INVENTORYREPOSITORYINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the inventory item.',
  INVENTORYITEM varchar(50) NOT NULL COMMENT 'Name/ID of the inventory item.',
  INVENTORYTYPEINDEX int(11) DEFAULT '0' COMMENT 'Index of the inventory type to which this item belongs.',
  STATUS int(11) DEFAULT '0' COMMENT 'Current status of the inventory item.(Available, Not Working, Blacklist)',
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user to which this inventory item is allocated.',
  DATEOFUSE datetime DEFAULT NULL COMMENT 'The date on which the item was used first.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the item was created.',
  INPUTDATA1 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA2 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA3 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA4 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA5 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA6 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA7 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA8 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA9 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA10 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA11 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA12 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA13 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA14 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA15 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA16 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA17 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA18 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA19 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA20 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA21 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA22 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA23 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA24 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA25 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA26 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA27 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA28 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA29 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INPUTDATA30 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory item.',
  INVENTORYTYPE int(11) NOT NULL DEFAULT '0' COMMENT 'Type of this inventory item.',
  QUARANTINEPERIOD int(11) DEFAULT '0' COMMENT 'The period for which this inventory type from this inventory type are kept unused after deallocating it from a user.',
  RELEASEDATE datetime DEFAULT NULL COMMENT 'The date on which the item is released.',
  BATCHNUMBER varchar(32) DEFAULT NULL COMMENT 'Batch Number',
  LOCATION varchar(50) DEFAULT NULL COMMENT 'Location associated with repository.',
  COST double(14,4) DEFAULT NULL,
  SERIALNUMBER varchar(128) DEFAULT NULL,
  TOTALCAPACITY int(11) DEFAULT '1',
  AVAILABLECAPACITY int(11) DEFAULT '1',
  RESERVEDCAPACITY int(11) DEFAULT '0',
  PRIMARY KEY (INVENTORYREPOSITORYINDEX),
  UNIQUE KEY INVENTORYITEM (INVENTORYITEM),
  UNIQUE KEY SERIAL_NUMBER (SERIALNUMBER),
  KEY inventoryrepository_userIndex (USERINDEX),
  KEY inventoryrepository_INVENTORYTYPEINDEXstatus (INVENTORYTYPEINDEX,STATUS)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all details related to inventory items.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE inventorytype (
  INVENTORYTYPEINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the inventory type.',
  DESCRIPTION varchar(256) DEFAULT NULL COMMENT 'Description for the inventory type.',
  INVENTORYTYPENAME varchar(32) NOT NULL COMMENT 'Name of the inventory type.',
  INVENTORYTYPE int(11) NOT NULL DEFAULT '0' COMMENT 'Type of inventory:\n0 (WBB MAC) or  1 (VoIP MAC) or  2 (MSISDN Number) or  3 (DID Number) or  4 (Other)',
  QUARANTINEPERIOD int(11) DEFAULT NULL COMMENT 'The period for which all the inventory items under this inventory type from this inventory type are kept unused after deallocating it from a user.',
  DEPLETIONALERTTHRESHOLD int(11) DEFAULT NULL COMMENT 'Depletion Alert Threshold',
  INVENTORYSUBTYPE int(11) DEFAULT NULL COMMENT 'Inventory Sub type',
  INPUTDATALABEL1 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL2 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL3 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL4 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL5 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL6 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL7 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL8 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL9 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL10 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL11 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL12 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL13 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL14 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL15 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL16 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL17 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL18 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL19 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL20 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL21 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL22 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL23 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL24 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL25 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL26 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL27 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL28 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL29 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  INPUTDATALABEL30 varchar(50) DEFAULT NULL COMMENT 'Data associated with the inventory Type.',
  COST double(14,4) DEFAULT NULL,
  ISSALEABLE tinyint(1) DEFAULT NULL,
  SALEABLETAG varchar(50) DEFAULT NULL,
  TOTALCAPACITY int(11) DEFAULT '1',
  PRIMARY KEY (INVENTORYTYPEINDEX),
  UNIQUE KEY UQ_INVENTORYTYPE_NAME (INVENTORYTYPENAME),
  KEY ID_quarantineperiod (QUARANTINEPERIOD)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all details related to inventory types.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE inventorytypeconfig (
  configIndex int(11) NOT NULL,
  inventoryTypeIndex varchar(50) DEFAULT NULL,
  discountPolicyIndex varchar(50) DEFAULT NULL,
  inventorySalesConfigName varchar(50) DEFAULT NULL,
  description varchar(300) DEFAULT NULL,
  globalTaxPolicyIndex varchar(50) DEFAULT NULL,
  stateTaxPolicyIndex varchar(350) DEFAULT NULL,
  PRIMARY KEY (configIndex)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE languageresources (
  LANGUAGEKEY varchar(700) NOT NULL COMMENT 'Language key',
  CONTENT varchar(2048) CHARACTER SET utf8 DEFAULT NULL COMMENT 'Content or value for language key',
  LOCALE varchar(75) NOT NULL COMMENT 'Locale',
  PRIMARY KEY (LANGUAGEKEY,LOCALE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the information related to Language key and value';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE licensevalidationusercount (
  licenseValidationIndex int(11) NOT NULL COMMENT 'primary key',
  userCount bigint(20) NOT NULL COMMENT 'user count',
  activeUserCount bigint(20) NOT NULL COMMENT 'active user count',
  PRIMARY KEY (licenseValidationIndex)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE locationplanmappings (
  LOCATIONPLANMAPPINGINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key for this table',
  LOCATIONINDEX bigint(20) DEFAULT NULL COMMENT 'Store location index from system configurations table',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'Store the plan index of plans table',
  PRIMARY KEY (LOCATIONPLANMAPPINGINDEX),
  KEY PLANINDEX (PLANINDEX),
  CONSTRAINT locationplanmappings_ibfk_1 FOREIGN KEY (PLANINDEX) REFERENCES plans (PLANINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain plan and location  mapping';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE logedintableauclientip (
  clientIp varchar(32) NOT NULL,
  tableauTicket varchar(45) DEFAULT '-1',
  accessCount int(11) DEFAULT '0',
  PRIMARY KEY (clientIp),
  UNIQUE KEY clientIp_UNIQUE (clientIp)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Logged in client IP to access Tableau reeport and its authenticated access ticket.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE logintracker (
  LOGINTRACKERINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Login Tracker',
  EVENTDATE datetime NOT NULL COMMENT 'Date of event',
  USERID varchar(253) DEFAULT NULL COMMENT 'ID of user',
  HOST varchar(20) DEFAULT NULL COMMENT 'Host Name',
  STATUS int(11) DEFAULT NULL COMMENT 'Action performed Status',
  COMMENTS varchar(2048) DEFAULT NULL COMMENT 'Stores details of the request performed server like server IP, etc',
  PRIMARY KEY (LOGINTRACKERINDEX,EVENTDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain login tracker information'
PARTITION BY RANGE  COLUMNS(EVENTDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE logpaths (
  recid bigint(20) NOT NULL,
  nodeType bigint(20) DEFAULT NULL,
  pathName varchar(75) DEFAULT NULL,
  path_ varchar(512) DEFAULT NULL,
  PRIMARY KEY (recid)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain log paths';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE manualbilling (
  MANUALBILLINGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the manual billing process.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the process was executed.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The transaction type that took place during the billing process:\n	1 (Credit)    2 (UnchargedDebt: charge transferred in next billing due to max threshold value)    3 (ChargedAccountLog: charge due to Maximum periodic balance outstanding before invoicing)   4 (UserChargeDebt: Child invoice charges transferred to MBRs account)',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'The User ID of the user for which manual billing was performed.',
  CREATOR int(11) DEFAULT '0' COMMENT 'The User ID of the user who performed the transaction.',
  CHARGE double DEFAULT '0' COMMENT 'The charges for this particular billing process.',
  REMARK varchar(1024) DEFAULT NULL COMMENT 'The remark or comment for this transaction.',
  CHARGEGLCODE int(11) NOT NULL DEFAULT '503' COMMENT 'The General Ledger Code or section code to associate with the charges of this manual billing process.',
  ChargePolicyIndex int(11) DEFAULT NULL COMMENT 'INDEX OF Charge Policy',
  Status int(11) DEFAULT NULL COMMENT 'Current status of the charge as applied=1 or cancelled=0',
  PRIMARY KEY (MANUALBILLINGINDEX),
  KEY MANUALBILLING_DATE (CREATEDATE),
  KEY MANUAL_USERTYPE (TYPE),
  KEY MANUALBILLING_USERINDEX (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of all the manual billing process that were executed.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE manualbillinghistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which manual billing record was deleted.',
  MANUALBILLINGINDEX int(11) NOT NULL COMMENT 'Index of the manual billing record',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the manual billing process was executed.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The transaction type that took place during the billing process:\n1 (Credit)   2 (UnchargedDebt: charge transferred in next billing due to max threshold value)  3 (ChargedAccountLog: charge due to Maximum periodic balance outstanding before invoicing)   4 (UserChargeDebt: Child invoice charges transferred to MBRs account)',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'The User ID of the user for which manual billing was performed.',
  CREATOR int(11) DEFAULT '0' COMMENT 'The User ID of the user who performed the transaction.',
  CHARGE double DEFAULT '0' COMMENT 'The charges for this particular billing process.',
  REMARK varchar(1024) DEFAULT NULL COMMENT 'The remark or comment for this transaction.',
  CHARGEGLCODE int(11) DEFAULT NULL COMMENT 'The General Ledger Code or section code to associate with the charges of this manual billing process.',
  ChargePolicyIndex int(11) DEFAULT NULL,
  Status int(11) DEFAULT NULL,
  PRIMARY KEY (HISTORYDATE,MANUALBILLINGINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of all the manual billing process that were executed for deleted users.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE manualpromotion (
  MANUALPROMOTIONINDEX int(11) NOT NULL COMMENT 'Manual promotion Index',
  USERINDEX bigint(20) NOT NULL COMMENT 'Index of the user who has been given the promotion',
  PROMOTIONALOFFERINDEX int(11) NOT NULL COMMENT 'Index of the promotion that has been offered',
  OFFERGIVENBY int(11) NOT NULL COMMENT 'Index of the system user who gave the manual promotion',
  OFFERGIVENDATE datetime NOT NULL COMMENT 'The date on which the promotion was given'
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is part of the segmented offers feature. It stores all the promotions that customer care manually opt to push to select customers';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE mediationedr (
  ALEPOEDRID bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'unique id associated with each edr',
  PARENTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Unique ID associated with each Parent Session',
  SubscriberId varchar(253) DEFAULT NULL COMMENT 'susbcriber id of the susbcriber making the session/call.',
  SubscriptionIdentifier varchar(256) NOT NULL COMMENT 'The identifier is in international IMSI format. ',
  SubscriptionType varchar(32) NOT NULL COMMENT 'The SubscriptionType of EDR . ',
  EventType varchar(32) NOT NULL COMMENT 'The Event Type of EDR . ',
  CalledStationId varchar(253) DEFAULT NULL COMMENT 'CalledStationId . ',
  SessionDuration bigint(20) DEFAULT NULL COMMENT 'SessionDuration . ',
  StartTime datetime NOT NULL DEFAULT '0000-00-00 00:00:00' COMMENT 'This store the  start date of subscription. ',
  EndTime datetime DEFAULT NULL COMMENT 'This store the  end date of subscription . ',
  CallDuration bigint(20) DEFAULT '0' COMMENT 'This store the call duration of subscription . ',
  TotalUsage bigint(20) DEFAULT '0' COMMENT 'This store the TotalUsage of subscription. ',
  BankDeducted varchar(255) DEFAULT NULL COMMENT 'This store the BankDeducted of subscription . ',
  UnitCharges varchar(32) DEFAULT NULL COMMENT 'This store the  unit charges of subscription . ',
  ChargeLabel varchar(255) DEFAULT NULL COMMENT 'Used for IMS call and this column is use to store chargelabel at initial request',
  CustomField1 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField2 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField3 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField4 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField5 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField6 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField7 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField8 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField9 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomField10 varchar(253) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CustomNumField1 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField2 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField3 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField4 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField5 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField6 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField7 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField8 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField9 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomNumField10 int(11) DEFAULT NULL COMMENT 'Generic Custom Num field for project specific implementation',
  CustomDate1 datetime DEFAULT NULL COMMENT 'Generic Custom Date field for project specific implementation',
  CustomDate2 datetime DEFAULT NULL COMMENT 'Generic Custom Date field for project specific implementation',
  CustomDate3 datetime DEFAULT NULL COMMENT 'Generic Custom Date field for project specific implementation',
  CustomDate4 datetime DEFAULT NULL COMMENT 'Generic Custom Date field for project specific implementation',
  CustomDate5 datetime DEFAULT NULL COMMENT 'Generic Custom Date field for project specific implementation',
  PRIMARY KEY (ALEPOEDRID,StartTime),
  KEY mediationedr_SubscriberIdIndex (SubscriberId,StartTime,EndTime),
  KEY mediationedr_startTimeIndex (StartTime,EndTime),
  KEY mediationedr_SubscriptionIdentifierIndex (SubscriptionIdentifier),
  KEY mediationedr_SubscriptionTypeIndex (SubscriptionType),
  KEY mediationedr_EventTypeIndex (EventType)
) ENGINE=InnoDB DEFAULT CHARSET=latin1
PARTITION BY RANGE  COLUMNS(StartTime)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202312 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE messageattributes (
  MESSAGEATTRIBUTEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of message attribute',
  ATTRIBUTENAME varchar(100) DEFAULT NULL COMMENT 'Name of the attribute',
  APPLICATIONINTERFACE varchar(256) DEFAULT NULL COMMENT '1=3gpp-ro , 2=Text File\n	Default Value : 3gpp-ro\n	Options will be configure in systemconfigurations table Under [ApplicationInterface] Group',
  ATTRIBUTECODE varchar(52) DEFAULT NULL COMMENT 'Code for each attribute',
  ATTRIBUTETYPE varchar(52) DEFAULT NULL COMMENT 'Type of attribute',
  VENDORID varchar(30) DEFAULT NULL COMMENT 'Vendor ID',
  ISPARENT int(1) DEFAULT NULL COMMENT 'To check whether it is parent or not',
  PARENTATTRIBUTEID int(11) DEFAULT NULL COMMENT 'Parent attribute ID',
  FORMID varchar(15) DEFAULT NULL COMMENT 'Form ID',
  VALUEINPUTCONTROL int(11) NOT NULL COMMENT 'System parameter',
  PRIMARY KEY (MESSAGEATTRIBUTEINDEX)
) ENGINE=InnoDB AUTO_INCREMENT=72 DEFAULT CHARSET=latin1 COMMENT='This table maintain the message attribute table information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE notificationlogs (
  NOTIFICATIONID bigint(20) NOT NULL DEFAULT '0' COMMENT 'ID of notification',
  CREATEDDATE datetime DEFAULT NULL COMMENT 'Date of creation of notification',
  LASTPROCESSDATE datetime DEFAULT NULL COMMENT 'Date of last process',
  RESPONSECODE bigint(20) DEFAULT NULL COMMENT 'Response code shows failure or success',
  RESPONSESTRING varchar(1000) DEFAULT NULL COMMENT 'Response string shows result message',
  EVENTNAME varchar(250) DEFAULT NULL COMMENT 'event name of notification',
  EVENTTYPEINDEX bigint(10) DEFAULT NULL COMMENT 'Event type index',
  RETRYCOUNT bigint(20) DEFAULT NULL COMMENT 'count to send the notification',
  TIMETOLIVE bigint(20) DEFAULT NULL COMMENT 'configuration to keep or discard the notification in system',
  SYNC int(11) DEFAULT NULL COMMENT 'Flag to sync or queue notification',
  SERIALIZEDOBJ text COMMENT 'Serialized Object',
  CONTENTS text COMMENT 'contents of the notification',
  PRIMARY KEY (NOTIFICATIONID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Notification information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE notifications (
  NOTIFICATIONID bigint(20) NOT NULL DEFAULT '0' COMMENT 'ID of notification',
  CREATEDDATE datetime NOT NULL COMMENT 'Date of creation of notification',
  LASTPROCESSDATE datetime DEFAULT NULL COMMENT 'Date of last process',
  RESPONSECODE bigint(20) DEFAULT NULL COMMENT 'Response code shows failure or success',
  RESPONSESTRING varchar(1000) DEFAULT NULL COMMENT 'Response string shows result message',
  EVENTNAME varchar(250) DEFAULT NULL COMMENT 'event name of notification',
  EVENTTYPEINDEX bigint(10) DEFAULT NULL COMMENT 'Event type index',
  RETRYCOUNT bigint(20) DEFAULT NULL COMMENT 'Configuration to Retry in case of failed requests',
  TIMETOLIVE bigint(20) DEFAULT NULL COMMENT 'time configuration to keep or discard the notification',
  SYNC int(11) DEFAULT NULL COMMENT 'Flag to sync or queue notification',
  SERIALIZEDOBJ text COMMENT 'contains serialized object',
  CONTENTS text COMMENT 'contents of the notification',
  PRIMARY KEY (NOTIFICATIONID,CREATEDDATE),
  KEY NOTIFICATIONS_CREATEDDATE (CREATEDDATE),
  KEY NOTIFICATIONS_RESPONSECODE (RESPONSECODE),
  KEY NOTIFICATIONS_EVENTNAME (EVENTNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Notification information'
PARTITION BY RANGE  COLUMNS(CREATEDDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE operationserrorhistory (
  EVENTLOGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index',
  USERID varchar(255) NOT NULL COMMENT 'user ID of users table',
  OPERATIONSEVENTINDEX int(11) NOT NULL COMMENT 'Index of operations event table',
  EVENTDATE datetime NOT NULL COMMENT 'Date when operation performed',
  OPERATIONERRORCODE varchar(255) DEFAULT NULL COMMENT 'operation failure error code',
  OPERATIONERRORMESSAGE varchar(1024) DEFAULT NULL COMMENT 'operation failure error message',
  COMMENTS varchar(1024) DEFAULT NULL COMMENT 'any specified comment pass by performer',
  SOURCE varchar(255) DEFAULT NULL COMMENT 'To store IP of the server from which request initiated.',
  OPERATORID varchar(255) DEFAULT NULL COMMENT 'ID of system user or in case of self-care (subscriber ID) who performed the operation',
  TRANSACTIONID varchar(100) DEFAULT NULL COMMENT 'The transaction ID sent from caller to identify the transaction',
  PRIMARY KEY (EVENTLOGINDEX,EVENTDATE),
  KEY OPERATORID_IDX_OPERHIST (OPERATORID),
  KEY USERID_IDX (USERID),
  KEY OPERATIONSEVENTINDEX_IDX (OPERATIONSEVENTINDEX),
  KEY ERROR_OPERATIONERRORCODE_IDX (OPERATIONERRORCODE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain failure history of operation performed at subscriber account.'
PARTITION BY RANGE  COLUMNS(EVENTDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE operationsevent (
  OPERATIONSEVENTINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Operation event Index',
  COMMANDNAME varchar(50) NOT NULL COMMENT 'Name of the operation',
  DISPLAYEVENTNAME varchar(200) NOT NULL COMMENT 'Description about operation',
  FIELDSUPDATED varchar(1024) DEFAULT NULL COMMENT 'The fields which are updated while the operation is performed',
  ENTITYCLASS varchar(255) DEFAULT NULL COMMENT 'Name of the entity class which attribute get changed',
  ALLOWINSERT smallint(6) DEFAULT '1' COMMENT 'To check whether insert must be allowed or not',
  ROLESLIMIT text COMMENT 'No. of times this role is allowed to perform operation',
  ROLLBACKSUPPORTED smallint(6) DEFAULT '0' COMMENT 'Flag to toggle rollback functionality on particular operation',
  FIELDPERMISSIONKEY varchar(255) DEFAULT NULL COMMENT 'To associate role permission according portlet field permission',
  OPERATIONHISTORYSUPPORTED smallint(6) DEFAULT '0' COMMENT 'Flag to toggle writing operation history on particular operation',
  RELATIVE int(11) DEFAULT '0',
  PRIMARY KEY (OPERATIONSEVENTINDEX),
  KEY ID_CommandName (COMMANDNAME)
) ENGINE=InnoDB AUTO_INCREMENT=214 DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain the operation event information.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE operationshistory (
  EVENTLOGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index',
  USERINDEX bigint(20) NOT NULL COMMENT 'Index of users table',
  OPERATIONSEVENTINDEX int(11) NOT NULL COMMENT 'Index of operations event table',
  EVENTDATE datetime NOT NULL COMMENT 'Date when operation performed',
  UPDATESUMMARY varchar(4000) DEFAULT NULL COMMENT 'field change/Object changed',
  COMMENTS varchar(1024) DEFAULT NULL COMMENT 'any specified comment pass by performer',
  SOURCE varchar(255) DEFAULT NULL COMMENT 'The server from where operation was performed',
  OPERATORID varchar(255) DEFAULT NULL COMMENT 'ID of system user or in case of self-care (subscriber ID) who performed the operation',
  SOURCEIP int(11) DEFAULT NULL COMMENT 'To store IP of the server from which request initiated.',
  TRANSACTIONID varchar(100) DEFAULT NULL COMMENT 'The transaction ID sent from caller to identify the transaction',
  PRIMARY KEY (EVENTLOGINDEX,EVENTDATE),
  KEY OPERATORID_IDX_OPERHIST (OPERATORID),
  KEY USERINDEX_IDX (USERINDEX),
  KEY OPERATIONSEVENTINDEX_IDX (OPERATIONSEVENTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain history information changed in subscriber account.'
PARTITION BY RANGE  COLUMNS(EVENTDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE packageadvisor (
  PackageAdvisorID int(11) NOT NULL COMMENT 'Index for package advisor parameters entry',
  PlanID int(11) NOT NULL COMMENT 'Foreign reference to the Plan table',
  MinUsageIndicator double NOT NULL COMMENT 'Min usage indicator, eg 1.5 GB to 2 GB. Column will hold value 1.5',
  MaxUsageIndicator double NOT NULL COMMENT 'Min usage indicator, eg 1.5 GB to 2.0 GB. Column will hold value 2.0',
  UsageIndicatorUnit varchar(45) NOT NULL DEFAULT 'GB' COMMENT 'Will always hold value as GB, may have other values in future',
  MinBandwidthIndicator int(11) DEFAULT NULL COMMENT 'Min bandwidth this plan can support',
  MaxBandwidthIndicator int(11) DEFAULT NULL COMMENT 'Min bandwidth this plan can support',
  BandwidthUnit varchar(45) DEFAULT NULL COMMENT 'Bandwidth unit in per second, eg KB per Second',
  SuitablePlanPeriod varchar(15) NOT NULL COMMENT 'Period for which the plan is applicable, eg. Daily, Weekly, Monthly',
  PRIMARY KEY (PackageAdvisorID),
  UNIQUE KEY PackageAdvisorID_UNIQUE (PackageAdvisorID),
  UNIQUE KEY PlanID_UNIQUE (PlanID),
  KEY FK_PLAN_ID (PlanID),
  CONSTRAINT FK_PLAN_ID FOREIGN KEY (PlanID) REFERENCES plans (PLANINDEX) ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is for storing plan level package advisor indicators';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE packageadvisoractivitylog (
  PackageAdvisorActivityLogID int(11) NOT NULL COMMENT 'Index for Activity log',
  PackageAdvisorLogIndex int(11) NOT NULL COMMENT 'foreign key to PackageAdvisorLogging Table',
  ActivityName varchar(45) NOT NULL COMMENT 'If user has used usage calculator, then every activity name',
  ActivityUsageValue int(11) DEFAULT NULL COMMENT 'Activity Usage value in GB',
  ActivityUsagePeriod varchar(45) DEFAULT NULL COMMENT 'Activity usage period like Day, week or month',
  PRIMARY KEY (PackageAdvisorActivityLogID),
  UNIQUE KEY iPackageAdvisorActivityLogID_UNIQUE (PackageAdvisorActivityLogID),
  KEY FK_PALogging (PackageAdvisorLogIndex),
  CONSTRAINT FK_PALogging FOREIGN KEY (PackageAdvisorLogIndex) REFERENCES packageadvisorlog (PackageAdvisorLogIndex) ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table will log the individual activity data used in plan advisor if any';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE packageadvisorlog (
  PackageAdvisorLogIndex int(11) NOT NULL COMMENT 'Index for package advisor log',
  sessionID varchar(100) NOT NULL COMMENT 'Session ID for which the logging was done',
  UserID varchar(45) NOT NULL COMMENT 'User ID of the subscriber',
  TotalUsage int(11) DEFAULT NULL COMMENT 'Total usage which was given as input for searching plans(in GB)',
  InputPlanPeriod varchar(45) DEFAULT NULL COMMENT 'Package Plan period provided by user, eg Daily, weekly, monthly',
  InputBillType varchar(45) DEFAULT NULL COMMENT 'Package Bill Type provided by user, eg. Prepaid, Postpaid or Any',
  Timestamp datetime DEFAULT NULL COMMENT 'Timestamp while the logging was done',
  SuggestedPlanList varchar(2000) DEFAULT NULL COMMENT 'suggested plan list as comma separated string',
  PRIMARY KEY (PackageAdvisorLogIndex),
  UNIQUE KEY PackageAdvisorLogIndex_UNIQUE (PackageAdvisorLogIndex),
  UNIQUE KEY sessionID_UNIQUE (sessionID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table will log the usage of plan advisor page in self care';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE parametermapping (
  PARAMETERMAPPINGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
  PROVISIONINGTARGETINDEX int(11) NOT NULL COMMENT 'Index of the provisioning target Index',
  SERVICEPARAMETERINDEX bigint(20) NOT NULL COMMENT 'To store the service parameter index with which it is associated.',
  TARGETPARAMETERINDEX int(11) NOT NULL COMMENT 'To store exact name of the column to which this parameter will be mapped.',
  PRIMARY KEY (PARAMETERMAPPINGINDEX),
  KEY FK_SERVICEPARAMETERINDEX_idx (SERVICEPARAMETERINDEX),
  KEY IDX_PROVINDEX_SERVINDEX (PROVISIONINGTARGETINDEX,SERVICEPARAMETERINDEX),
  CONSTRAINT FK_SERVICEPARAMETERINDEX FOREIGN KEY (SERVICEPARAMETERINDEX) REFERENCES serviceparameters (SERVICEPARAMETERINDEX) ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table keeps the mapping of the CRM service parameters to Target system parametes';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentallocation (
  PAYMENTALLOCATIONINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'index of payment allocation',
  PAYMENTINDEX int(11) NOT NULL COMMENT 'index of the payment associated with this invoice.',
  BILLINDEX int(11) NOT NULL COMMENT 'index of the bill.',
  ALLOCATEDAMOUNT double(11,4) NOT NULL DEFAULT '0.0000' COMMENT 'allocated amount',
  BILLDUEDATE datetime DEFAULT NULL,
  PAYMENTDATE datetime DEFAULT NULL COMMENT 'date of payment',
  DISCREPANCYADJUSTED smallint(6) DEFAULT '0',
  ADJUSTEDGLCODE int(11) DEFAULT NULL COMMENT 'The general ledger code or section code to associate to adjusted amount.',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Generic Date field for project specific implementation',
  DEBITPAYMENTINDEX int(11) DEFAULT '0' COMMENT 'index of the payments done for debit.',
  PRIMARY KEY (PAYMENTALLOCATIONINDEX),
  KEY ID_USERINDEX (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains payment allocation of subscriber invoice';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentgatewayconfig (
  gatewayIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  gatewayName varchar(255) NOT NULL COMMENT 'Gateway Name',
  gatewayURL varchar(255) NOT NULL COMMENT 'Gateway URL',
  isEnabled smallint(1) DEFAULT '1' COMMENT 'is enabled/disabled',
  showCreditCardPanel smallint(1) DEFAULT '0' COMMENT 'show credit card panel on payment page',
  gatewayIdentifier varchar(255) DEFAULT NULL COMMENT 'unique identifier',
  gatewayType smallint(1) DEFAULT NULL COMMENT 'Gateway type hosted/server-to-server',
  skipReturedURLValidation smallint(1) DEFAULT NULL COMMENT 'skip validation of returned url',
  hashEnabled smallint(1) DEFAULT '0' COMMENT 'is hash enabled for this gateway',
  retryProcessingEnabled smallint(1) DEFAULT '0' COMMENT 'retry processing enabled for gateway',
  queryHashEnabled smallint(1) DEFAULT '0' COMMENT 'is hash enabled for this gateway',
  queryHashInHeader smallint(1) DEFAULT '0' COMMENT 'add query hash param in header',
  responseValidationEnabled smallint(1) DEFAULT '1' COMMENT 'response validation enabled',
  postParameterValidationEnabled smallint(1) DEFAULT '1' COMMENT 'response validation enabled',
  queryHashCalculationType smallint(1) DEFAULT '1' COMMENT 'hash calculation with beanshell or parameters',
  responseValidationType smallint(1) DEFAULT '1' COMMENT 'response validation type',
  responseHashMethod varchar(150) DEFAULT NULL COMMENT 'hash encryption method',
  queryHashMethod varchar(150) DEFAULT NULL COMMENT 'retry hash method',
  numberOfRetries int(10) DEFAULT NULL COMMENT 'number of retries',
  hashRequestKey varchar(150) DEFAULT NULL COMMENT 'Request parameter for hash',
  hashCalculationType smallint(5) DEFAULT NULL COMMENT 'By beanshell/request params',
  hashMethod varchar(150) DEFAULT NULL COMMENT 'hash encryption type MD5/SHA',
  responseHashKey varchar(150) DEFAULT NULL COMMENT 'hash encryption type MD5/SHA',
  responseStatusKey varchar(150) DEFAULT NULL COMMENT 'status key in response',
  responseCancelCodes varchar(150) DEFAULT NULL COMMENT 'payment cancel codes',
  responsePendingCodes varchar(150) DEFAULT NULL COMMENT 'Payment pending codes',
  responseSuccessCodes varchar(150) DEFAULT NULL COMMENT 'Payment success codes',
  hostedPostPaymentOperation varchar(150) DEFAULT NULL COMMENT 'post payment operation',
  retryQueryURL varchar(150) DEFAULT NULL COMMENT 'retry url',
  retryResponseType varchar(150) DEFAULT NULL COMMENT 'response type',
  retryRequestType varchar(150) DEFAULT NULL COMMENT 'request type for retry',
  responseCodeStructure varchar(255) DEFAULT NULL COMMENT 'Structure for response code in retry',
  responseMessageStructure varchar(255) DEFAULT NULL COMMENT 'Structure for response message in retry',
  cronTextDescription varchar(150) DEFAULT NULL COMMENT 'cron text description',
  cronText varchar(150) DEFAULT NULL COMMENT 'Cron text for retry',
  queryHashRequestKey varchar(150) DEFAULT NULL COMMENT 'Query hash request key',
  s2sPostAmountOperation varchar(150) DEFAULT NULL COMMENT 'server to server post amount operation',
  hashParamData text COMMENT 'Hash Data',
  hashBeanShell text COMMENT 'Hash bean shell',
  responseHashParameters text COMMENT 'Hash response parameter',
  responseBeanShell text COMMENT 'Hash bean shell',
  queryHashParamData text COMMENT 'retry hash params',
  queryHashBeanShell text COMMENT 'retry hash bean shell',
  paymentFailedNotifications text COMMENT 'Notification of failed payments',
  paymentSuccessNotifications text COMMENT 'Notification for successful payments',
  s2sBeanShell text COMMENT 'Server to server payment beanshell',
  parametersBeanshell text COMMENT 'additional parameter processing beanshell',
  PRIMARY KEY (gatewayIndex),
  UNIQUE KEY gatewayName (gatewayName),
  UNIQUE KEY gatewayIdentifier (gatewayIdentifier),
  KEY PaymentGatewayConfig_gatewayIdentifier (gatewayIdentifier),
  KEY PaymentGatewayConfig_gatewayName (gatewayName),
  KEY PaymentGatewayConfig_isEnabled (isEnabled),
  KEY PaymentGatewayConfig_gatewayType (gatewayType)
) ENGINE=InnoDB AUTO_INCREMENT=2102 DEFAULT CHARSET=latin1 COMMENT='This table has files required for payment gateway configuration';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentgatewayparameters (
  parameterIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  gatewayIndex bigint(20) NOT NULL COMMENT 'foreign key',
  parameterName varchar(255) DEFAULT NULL COMMENT 'Gateway Name',
  parameterValue varchar(255) DEFAULT NULL COMMENT 'Gateway URL',
  requestParam smallint(1) DEFAULT '0' COMMENT 'is request parameter',
  PRIMARY KEY (parameterIndex),
  KEY FK_PaymentGatewayParameters (gatewayIndex),
  CONSTRAINT FK_PaymentGatewayParameters FOREIGN KEY (gatewayIndex) REFERENCES paymentgatewayconfig (gatewayIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4641 DEFAULT CHARSET=latin1 COMMENT='This table has the names for parameters required for Payment Gateway';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentpromotionpolicy (
  promotionindex int(11) NOT NULL COMMENT 'Index for payment promotion policy',
  paymentmethod int(11) NOT NULL COMMENT 'The Payment Method referred from Payment Method Table.',
  description varchar(256) DEFAULT NULL COMMENT 'The description of payment promotion policy.',
  availablefrom datetime DEFAULT NULL COMMENT 'Policy activation date.',
  availableupto datetime DEFAULT NULL COMMENT 'Policy withdrawal  date.',
  promotiontype int(11) DEFAULT NULL COMMENT 'The type of promotion like : Cashback, Reward points',
  createdate datetime DEFAULT NULL COMMENT 'The date on which policy was created.',
  PRIMARY KEY (promotionindex),
  UNIQUE KEY paymentmethod_UNIQUE (paymentmethod)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains Payment Promotion Policies';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentpromotionpolicydetail (
  promotiondetailindex int(11) NOT NULL COMMENT 'Index for payment promotion policy detail',
  promotionindex int(11) NOT NULL COMMENT 'Index of payment promotion policy',
  minamount double(11,4) DEFAULT '0.0000' COMMENT 'When promotion type is Cashback then set Minimum promotion value and for promotion type is Reward Points set amount ',
  maxamount double(11,4) DEFAULT '0.0000' COMMENT 'When promotion type is Cashback then set Maximum promotion value.',
  cashback double(11,4) DEFAULT '0.0000' COMMENT 'Cashback value depends upon cashback type either Flat or Percentage.',
  cashbacktype int(11) DEFAULT NULL COMMENT 'Cashback type is Flat or Percentage.',
  rewardpoints int(11) DEFAULT NULL COMMENT 'When promotion type is Reward Points then set reward point value.',
  PRIMARY KEY (promotiondetailindex)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains Payment Promotion Policies Details';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE payments (
  PAYMENTNUMBER int(11) NOT NULL AUTO_INCREMENT COMMENT 'Number of the Payment that was made.',
  PAYMENTMETHOD smallint(6) NOT NULL DEFAULT '0' COMMENT 'The Payment Method referred from PaymentMethod Table.',
  CREATEDATE datetime NOT NULL COMMENT 'The Date on which the payment was made.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'The UserIndex of the user who made the payment.',
  AMOUNT double DEFAULT '0' COMMENT 'The Amount of Payment ',
  REMARK varchar(1024) DEFAULT NULL COMMENT 'The Remark or description of payment.',
  EXPORTED1 int(11) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the payment is exported.',
  PREPAYCARDID varchar(64) DEFAULT NULL COMMENT 'The Prepay Card ID that was used to make the payment transaction.',
  PAYMENTID varchar(50) DEFAULT NULL COMMENT 'External identifier for the payment',
  PAYMENTRECEIVER varchar(100) DEFAULT NULL COMMENT 'ID of the agent/person receiving the payment',
  PAYMENTCURRENCY varchar(500) DEFAULT NULL COMMENT 'Currency in which the payment is made',
  PAYMENTAMOUNT double DEFAULT '0' COMMENT 'The Amount of Payment in foreign currency',
  PAYMENTCURRENCYRATE double DEFAULT '0' COMMENT 'The currency exchange rate',
  PAYMENTINFO1 varchar(128) DEFAULT NULL COMMENT 'This field stores Invoice Number.',
  PAYMENTINFO2 varchar(128) DEFAULT NULL COMMENT 'This field stores Shop Name.',
  PAYMENTINFO3 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO4 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO5 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO6 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO7 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO8 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO9 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO10 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic field for project specific implementation to store date',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic field for project specific implementation to store date',
  TRANSACTIONFEE double DEFAULT '0' COMMENT 'The Transaction fee for processing online Payment',
  UNALLOCATEDAMOUNT double DEFAULT '0' COMMENT 'The unallocatedamount includes the surplus amount paid by the customer against an invoice amount.',
  PRIMARY KEY (PAYMENTNUMBER,CREATEDATE),
  KEY PAYMENTS_USER (USERINDEX),
  KEY ID_AMOUNT (AMOUNT),
  KEY PAYMENTS_CREATEDATE (CREATEDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all the payments made by users.'
PARTITION BY RANGE  COLUMNS(CREATEDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE paymentshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which Payment was deleted. ',
  PAYMENTNUMBER int(11) NOT NULL COMMENT 'Number of the Payment that was made.',
  PAYMENTMETHOD smallint(6) DEFAULT '0' COMMENT 'The Payment Method referred from PaymentMethod Table.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The Date on which the payment was made.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'The UserIndex of the user who made the payment.',
  AMOUNT double DEFAULT '0' COMMENT 'The Amount of Payment ',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The Remark or description of payment.',
  EXPORTED1 int(11) DEFAULT '0' COMMENT 'If set to 1, the payment is exported.',
  PREPAYCARDID varchar(64) DEFAULT NULL COMMENT 'The Prepay Card ID that was used to make the payment transaction.',
  PAYMENTID varchar(50) DEFAULT NULL COMMENT 'External identifier for the payment',
  PAYMENTRECEIVER varchar(100) DEFAULT NULL COMMENT 'ID of the agent/person receiving the payment',
  PAYMENTCURRENCY varchar(20) DEFAULT NULL COMMENT 'Currency in which the payment is made',
  PAYMENTAMOUNT double DEFAULT '0' COMMENT 'The Amount of Payment in foreign currency',
  PAYMENTCURRENCYRATE double DEFAULT '0' COMMENT 'The currency exchange rate',
  PAYMENTINFO1 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO2 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO3 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO4 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO5 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO6 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO7 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO8 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO9 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  PAYMENTINFO10 varchar(128) DEFAULT NULL COMMENT 'Generic field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic field for project specific implementation to store date',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic field for project specific implementation to store date',
  TRANSACTIONFEE double DEFAULT '0' COMMENT 'The Transaction fee for processing online Payment ',
  UNALLOCATEDAMOUNT double DEFAULT '0' COMMENT 'The unallocatedamount includes the surplus amount paid by the customer against an invoice amount.',
  PRIMARY KEY (HISTORYDATE,PAYMENTNUMBER)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all payments made by deleted users.'
PARTITION BY RANGE  COLUMNS(HISTORYDATE)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE pcrfaccountinglogs (
  ALEPOEDRID varchar(253) NOT NULL DEFAULT '' COMMENT 'unique id associated with each edr',
  PCRFHOSTNAME varchar(52) DEFAULT NULL COMMENT 'server host name',
  PARENTSESSIONID varchar(253) DEFAULT NULL COMMENT 'unique id associated with each parent session',
  ACCTTIMEMARK int(11) NOT NULL DEFAULT '0' COMMENT 'round time to hour when stop was recevied.',
  ACCTDATE datetime NOT NULL COMMENT 'the actual time when accounting request was received. ',
  SUBSCRIPTIONINDEX int(20) DEFAULT '0' COMMENT 'the subscription index',
  SUBSCRIBERID varchar(253) DEFAULT NULL COMMENT 'susbcriber id of the susbcriber making the session/call.',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'the identifier is in international e.164 format (e.g., msisdn )',
  IMSI varchar(16) DEFAULT NULL COMMENT 'the identifier is in international imsi format. ',
  SIPURI varchar(52) DEFAULT NULL COMMENT 'the identifier is in the form of a sip uri.',
  USERNAI varchar(52) DEFAULT NULL COMMENT 'the identifier is in the form of a network access identifier( nai).',
  FRAMEDADDRESS varchar(32) DEFAULT NULL,
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'value of the radius attribute - acct-session-time. session length in seconds.',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'value of the radius attribute - acct-input-octets. number of output dwords.',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'value of the radius attribute - acct-output-octets. number of input dwords.',
  ACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'acct-input-octets + acct-output-octets',
  DISCOUNTEDACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'value of DisCounted acct-input-octets.number of nput dwords.',
  DISCOUNTEDACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'value of DisCounted acct-output-octets.number of output dwords.',
  DISCOUNTEDACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'value of DisCounted Total-octets.number of total dwords.',
  ACCTTERMINATECAUSE smallint(6) DEFAULT '0' COMMENT 'value of the radius attribute - acct-terminate-cause',
  POLICYNAME varchar(52) DEFAULT NULL COMMENT 'the policy name',
  ASSETNAME varchar(256) DEFAULT NULL COMMENT 'Stores Asset Name-Asset Id matched',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'the application id',
  RAT_TYPE varchar(16) DEFAULT NULL COMMENT 'Radio Access TypeÂ to which the subscriber connected',
  IP_CAN_TYPE varchar(16) DEFAULT NULL COMMENT 'Connectivity Access NetworkÂ to which the subscriber connected',
  CC_REQUEST_TYPE varchar(16) DEFAULT NULL COMMENT 'Request Type on which EDR was logged',
  CC_REQUEST_NUMBER varchar(16) DEFAULT NULL COMMENT 'DiameterÂ request numberÂ on which EDR was logged',
  ECI varchar(16) DEFAULT NULL COMMENT 'Cell Identifier or BTS IDÂ for LTE network',
  CGI varchar(16) DEFAULT NULL COMMENT 'Cell Identifier or BTS ID',
  EQUIPMENTTYPE varchar(16) DEFAULT NULL COMMENT 'Equipment Type subscriber used to connect',
  IMEI varchar(52) DEFAULT NULL COMMENT 'Hardware address of User Equipment',
  DESTINATIONHOST varchar(52) DEFAULT NULL COMMENT 'the destination host',
  DESTINATIONREALM varchar(52) DEFAULT NULL COMMENT 'logs the realm of destination peer',
  ORIGINHOST varchar(52) DEFAULT NULL COMMENT 'logs the hostname of origin peer',
  ORIGINREALM varchar(52) DEFAULT NULL COMMENT 'logs the realm of origin peer',
  PACKAGENAME varchar(52) DEFAULT NULL COMMENT 'PackageÂ Name of the subscriber in PCRF',
  POLICYMAPNAME varchar(52) DEFAULT NULL COMMENT 'PCRF Policy Map Name that was applied for the session',
  MONITORINGKEY varchar(52) DEFAULT NULL COMMENT 'Monitoring Key used to monitor session usage',
  RECORDTYPE varchar(52) DEFAULT NULL COMMENT 'Type of record whether it isÂ internetÂ session EDR or application session EDR',
  CUSTOMFIELD1 varchar(32) DEFAULT NULL COMMENT 'Custome  Field to store customer values',
  CUSTOMFIELD2 varchar(32) DEFAULT NULL COMMENT 'Custome  Field to store custome values',
  CUSTOMFIELD3 varchar(32) DEFAULT NULL COMMENT 'Custome  Field to store custome values',
  CUSTOMFIELD4 varchar(32) DEFAULT NULL COMMENT 'Custome  Field to store custome values',
  CUSTOMFIELD5 varchar(32) DEFAULT NULL COMMENT 'Custome  Field to store custom values',
  SIP_URI varchar(256) DEFAULT NULL,
  USER_NAI varchar(256) DEFAULT NULL,
  Request_Type varchar(128) DEFAULT NULL,
  Request_Number varchar(128) DEFAULT NULL,
  AccumulatorType varchar(32) DEFAULT NULL,
  ChargingAssetName varchar(256) DEFAULT NULL,
  PRIMARY KEY (ALEPOEDRID,ACCTDATE),
  KEY ACCOUNTINGLOG_USER (SUBSCRIBERID,ACCTDATE),
  KEY FRAMEDADDRESS_IDX (FRAMEDADDRESS),
  KEY ACCTDATE_IDX (ACCTDATE),
  KEY ACCOUNTINGLOG_USERINDEX (SUBSCRIBERID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1
 PARTITION BY RANGE ( TO_DAYS(ACCTDATE))
(PARTITION p20180223 VALUES LESS THAN (737113) ENGINE = InnoDB,
 PARTITION p20180224 VALUES LESS THAN (737114) ENGINE = InnoDB,
 PARTITION p20180225 VALUES LESS THAN (737115) ENGINE = InnoDB,
 PARTITION p20180226 VALUES LESS THAN (737116) ENGINE = InnoDB,
 PARTITION p20180227 VALUES LESS THAN (737117) ENGINE = InnoDB,
 PARTITION p20180228 VALUES LESS THAN (737118) ENGINE = InnoDB,
 PARTITION p20180301 VALUES LESS THAN (737119) ENGINE = InnoDB,
 PARTITION p20180302 VALUES LESS THAN (737120) ENGINE = InnoDB,
 PARTITION p20180303 VALUES LESS THAN (737121) ENGINE = InnoDB,
 PARTITION p20180304 VALUES LESS THAN (737122) ENGINE = InnoDB,
 PARTITION p20180305 VALUES LESS THAN (737123) ENGINE = InnoDB,
 PARTITION p20180306 VALUES LESS THAN (737124) ENGINE = InnoDB,
 PARTITION p20180307 VALUES LESS THAN (737125) ENGINE = InnoDB,
 PARTITION p20180308 VALUES LESS THAN (737126) ENGINE = InnoDB,
 PARTITION p20180309 VALUES LESS THAN (737127) ENGINE = InnoDB,
 PARTITION p20180310 VALUES LESS THAN (737128) ENGINE = InnoDB,
 PARTITION p20180311 VALUES LESS THAN (737129) ENGINE = InnoDB,
 PARTITION p20180312 VALUES LESS THAN (737130) ENGINE = InnoDB,
 PARTITION p20180313 VALUES LESS THAN (737131) ENGINE = InnoDB,
 PARTITION p20180314 VALUES LESS THAN (737132) ENGINE = InnoDB,
 PARTITION p20180315 VALUES LESS THAN (737133) ENGINE = InnoDB,
 PARTITION p20180316 VALUES LESS THAN (737134) ENGINE = InnoDB,
 PARTITION p20180317 VALUES LESS THAN (737135) ENGINE = InnoDB,
 PARTITION p20180318 VALUES LESS THAN (737136) ENGINE = InnoDB,
 PARTITION p20180319 VALUES LESS THAN (737137) ENGINE = InnoDB,
 PARTITION p20180320 VALUES LESS THAN (737138) ENGINE = InnoDB,
 PARTITION p20180321 VALUES LESS THAN (737139) ENGINE = InnoDB,
 PARTITION p20180322 VALUES LESS THAN (737140) ENGINE = InnoDB,
 PARTITION p20180323 VALUES LESS THAN (737141) ENGINE = InnoDB,
 PARTITION p20180324 VALUES LESS THAN (737142) ENGINE = InnoDB,
 PARTITION p20180325 VALUES LESS THAN (737143) ENGINE = InnoDB,
 PARTITION p20180326 VALUES LESS THAN (737144) ENGINE = InnoDB,
 PARTITION p20180327 VALUES LESS THAN (737145) ENGINE = InnoDB,
 PARTITION p20180328 VALUES LESS THAN (737146) ENGINE = InnoDB,
 PARTITION p20180329 VALUES LESS THAN (737147) ENGINE = InnoDB,
 PARTITION p20180330 VALUES LESS THAN (737148) ENGINE = InnoDB,
 PARTITION p20180331 VALUES LESS THAN (737149) ENGINE = InnoDB,
 PARTITION p20180401 VALUES LESS THAN (737150) ENGINE = InnoDB,
 PARTITION p20180402 VALUES LESS THAN (737151) ENGINE = InnoDB,
 PARTITION p20180403 VALUES LESS THAN (737152) ENGINE = InnoDB,
 PARTITION p20180404 VALUES LESS THAN (737153) ENGINE = InnoDB,
 PARTITION p20180405 VALUES LESS THAN (737154) ENGINE = InnoDB,
 PARTITION p20180406 VALUES LESS THAN (737155) ENGINE = InnoDB,
 PARTITION p20180407 VALUES LESS THAN (737156) ENGINE = InnoDB,
 PARTITION p20180408 VALUES LESS THAN (737157) ENGINE = InnoDB,
 PARTITION p20180409 VALUES LESS THAN (737158) ENGINE = InnoDB,
 PARTITION p20180410 VALUES LESS THAN (737159) ENGINE = InnoDB,
 PARTITION p20180411 VALUES LESS THAN (737160) ENGINE = InnoDB,
 PARTITION p20180412 VALUES LESS THAN (737161) ENGINE = InnoDB,
 PARTITION p20180413 VALUES LESS THAN (737162) ENGINE = InnoDB,
 PARTITION p20180414 VALUES LESS THAN (737163) ENGINE = InnoDB,
 PARTITION p20180415 VALUES LESS THAN (737164) ENGINE = InnoDB,
 PARTITION p20180416 VALUES LESS THAN (737165) ENGINE = InnoDB,
 PARTITION p20180417 VALUES LESS THAN (737166) ENGINE = InnoDB,
 PARTITION p20180418 VALUES LESS THAN (737167) ENGINE = InnoDB,
 PARTITION p20180419 VALUES LESS THAN (737168) ENGINE = InnoDB,
 PARTITION p20180420 VALUES LESS THAN (737169) ENGINE = InnoDB,
 PARTITION p20180421 VALUES LESS THAN (737170) ENGINE = InnoDB,
 PARTITION p20180422 VALUES LESS THAN (737171) ENGINE = InnoDB,
 PARTITION p20180423 VALUES LESS THAN (737172) ENGINE = InnoDB,
 PARTITION p20180424 VALUES LESS THAN (737173) ENGINE = InnoDB,
 PARTITION p20180425 VALUES LESS THAN (737174) ENGINE = InnoDB,
 PARTITION p20180426 VALUES LESS THAN (737175) ENGINE = InnoDB,
 PARTITION p20180427 VALUES LESS THAN (737176) ENGINE = InnoDB,
 PARTITION p20180428 VALUES LESS THAN (737177) ENGINE = InnoDB,
 PARTITION p20180429 VALUES LESS THAN (737178) ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE pcrfaccountinglogshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The Date on which PCRFAccountingLog records was deleted.',
  ALEPOEDRID varchar(253) NOT NULL COMMENT 'Unique Identifier of the policy session.',
  PARENTSESSIONID varchar(253) DEFAULT NULL COMMENT 'Diameter Session ID in the Gx message sent by PCEF/GGSN/DPI to PCRF	',
  ACCTTIMEMARK int(11) NOT NULL COMMENT 'Time when EDR was logged by PCRF',
  ACCTDATE datetime DEFAULT NULL COMMENT 'Date when EDR was logged by PCRF',
  FRAMEDADDRESS bigint(20) DEFAULT '0' COMMENT 'IP Address specified in the Gx message sent by PCEF/GGSN/DPI to PCRF for the subscriber session.',
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'Duration of session (seconds)',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Bytes downloaded by the subscriber',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Bytes uploaded by the subscriber',
  ACCTTERMINATECAUSE smallint(6) DEFAULT '0' COMMENT 'Reason for Session Termination.',
  POLICYNAME varchar(52) DEFAULT NULL COMMENT 'Speed Policy that is applied for the session',
  SUBSCRIPTIONINDEX int(20) DEFAULT '0' COMMENT 'Subscription Index subscriber in PCRF',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'Application ID in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'MSISDN in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  IMSI varchar(16) DEFAULT NULL COMMENT 'IMSI in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  ECI varchar(16) DEFAULT NULL COMMENT 'Cell Identifier or BTS ID for LTE network',
  ACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'Total bytes uploaded or downloaded by the subscriber',
  DESTINATIONHOST varchar(52) DEFAULT NULL COMMENT 'Destination Host Address in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  DESTINATIONREALM varchar(52) DEFAULT NULL COMMENT 'Destination Realm in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  ORIGINHOST varchar(52) DEFAULT NULL COMMENT 'Origin Host Address in the Gx message sent by PCEF/GGSN/DPI to PCRF	',
  ORIGINREALM varchar(52) DEFAULT NULL COMMENT 'Origin Realm in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'SIP URI in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'USER NAI in the Gx message sent by PCEF/GGSN/DPI to PCRF',
  PCRFHostName varchar(128) DEFAULT NULL COMMENT 'PCRF Host Name',
  RAT_Type varchar(128) DEFAULT NULL COMMENT 'Radio Access Type to which the subscriber connected',
  IP_CAN_Type varchar(128) DEFAULT NULL COMMENT 'Connectivity Access Network to which the subscriber connected',
  Request_Type varchar(128) DEFAULT NULL COMMENT 'Request Type on which EDR was logged.',
  Request_Number varchar(128) DEFAULT NULL COMMENT 'Diameter request number on which EDR was logged',
  CGI varchar(128) DEFAULT NULL COMMENT 'Cell Identifier or BTS ID',
  EquipmentType varchar(128) DEFAULT NULL COMMENT 'Equipment Type subscriber used to connect',
  IMEI varchar(128) DEFAULT NULL COMMENT 'Hardware address of User Equipment',
  PACKAGENAME varchar(128) DEFAULT NULL COMMENT 'Package Name of the subscriber in PCRF',
  POLICYMAPNAME varchar(128) DEFAULT NULL COMMENT 'PCRF Policy Map Name that was applied for the session.',
  MONITORINGKEY varchar(128) DEFAULT NULL COMMENT 'Monitoring Key used to monitor session usage',
  RECORDTYPE varchar(128) DEFAULT NULL COMMENT 'Type of record whether it is internet session EDR or application session EDR',
  SUBSCRIBERID varchar(128) DEFAULT NULL COMMENT 'Subscriber ID of the subscriber specified in PCRF',
  ASSETNAME varchar(128) DEFAULT NULL COMMENT 'Accumulator or Usage Transaction Type used in the quota allocation.',
  DISCOUNTEDACCTINPUTOCTETS varchar(128) DEFAULT NULL COMMENT 'Discounted bytes downloaded by the subscriber',
  DISCOUNTEDACCTOUTPUTOCTETS varchar(128) DEFAULT NULL COMMENT 'Discounted bytes uploaded by the subscriber',
  DISCOUNTEDACCTTOTALOCTETS varchar(128) DEFAULT NULL COMMENT 'Total discounted bytes uploaded or downloaded by the subscriber',
  PRIMARY KEY (HISTORYDATE,ALEPOEDRID,ACCTTIMEMARK)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of CDR of all the customers that are deleted.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE pipelinebeanshells (
  PROCESSORINDEX bigint(20) NOT NULL COMMENT 'Index of processor',
  BEANSHELLSCRIPT varchar(10000) DEFAULT NULL COMMENT 'Bean shell script',
  UNIQUE KEY PROCESSORINDEX (PROCESSORINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Pipeline bean shell';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE pipelineoperations (
  OPERATIONINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Operation index',
  OPERATIONNAME varchar(150) NOT NULL COMMENT 'Operation name',
  OPERATIONDESCRIPTION text COMMENT 'Operation description',
  PRIMARY KEY (OPERATIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Pipeline operations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE pipelineprocessors (
  PROCESSORINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Processor index',
  OPERATIONINDEX bigint(20) DEFAULT NULL COMMENT 'Operation index',
  PROCESSORTYPE varchar(150) DEFAULT NULL COMMENT 'Type of processor',
  PROCESSORDATA varchar(250) DEFAULT NULL COMMENT 'Processor data',
  PROCESSORARGUMENTS text COMMENT 'Arguments of processor',
  PARENTPROCESSORINDEX bigint(20) DEFAULT NULL COMMENT 'Parent processor index',
  RETURNEXECUTION tinyint(4) DEFAULT '0' COMMENT 'Flag to return based on Error Condition',
  PRIMARY KEY (PROCESSORINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Pipeline processor';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE plancontractmapping (
  PLANCONTRACTMAPPINGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Plan Contract Index',
  PLANINDEX int(11) NOT NULL COMMENT 'Index of plan',
  CONTRACTINDEX int(11) NOT NULL COMMENT 'Index of contract',
  PRIMARY KEY (PLANCONTRACTMAPPINGINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of plan and contract mapping.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE plans (
  PLANINDEX int(11) NOT NULL COMMENT 'Index of the Plan.',
  PLANNAME varchar(240) DEFAULT NULL COMMENT 'Index of the Plan.',
  DESCRIPTION varchar(720) DEFAULT NULL COMMENT 'Description for  the Plan.',
  BILLINGPOLICYINDEX int(11) DEFAULT '0' COMMENT 'Index of the billing policy  that should be applied to users signing up to this Auto Registration Account.',
  ACTIVE int(11) DEFAULT '0' COMMENT 'flag is used to decide wither plan is ready to use or not',
  AVAILABLEONDAYS int(11) DEFAULT '-1' COMMENT 'Bitwise value of days to store availability of plan to purchase',
  AUTOAPPROVE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, users signing via this Plan are automatically approved.',
  CUSTOMINFO1 varchar(256) DEFAULT NULL COMMENT 'Generic custom field to be used as required as per client specific requirements.',
  CUSTOMINFO2 varchar(256) DEFAULT NULL COMMENT 'Generic custom field to be used as required as per client specific requirements.',
  CUSTOMINFO3 varchar(256) DEFAULT NULL COMMENT 'Generic custom field to be used as required as per client specific requirements.',
  CUSTOMINFO4 varchar(256) DEFAULT NULL COMMENT 'Generic custom field to be used as required as per client specific requirements.',
  STARTDATE datetime DEFAULT NULL COMMENT 'Product / Plan activation date. ',
  ENDDATE datetime DEFAULT NULL COMMENT 'Product / Plan withdrawal  date. ',
  ALLOWEDROLES varchar(256) DEFAULT NULL COMMENT 'Configuration of Roles to which plan will will be available',
  PRIMARY KEY (PLANINDEX),
  UNIQUE KEY UQ_PLANS (PLANNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all configurations related to plans.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE planserviceoptions (
  PLANSERVICEOPTIONINDEX int(11) NOT NULL COMMENT 'Plan service option Index',
  SERVICEINDEX bigint(20) DEFAULT NULL COMMENT 'Service index',
  SERVICEOPTIONINDEX bigint(20) DEFAULT NULL COMMENT 'Service option index',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'Index of plan',
  PRIMARY KEY (PLANSERVICEOPTIONINDEX),
  KEY planserviceoptions_SERPLAN (SERVICEOPTIONINDEX,PLANINDEX),
  CONSTRAINT planserviceoptions_ibfk_1 FOREIGN KEY (SERVICEOPTIONINDEX) REFERENCES serviceoptions (SERVICEOPTIONINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of plan service options.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE plpmembers (
  SUBSCRIPTIONINDEX int(11) NOT NULL COMMENT 'The subscription index of SUBSCRIPTIONS table',
  PLPMEMBER varchar(150) NOT NULL COMMENT 'The users MSISDN number',
  EXPIRYDATE datetime DEFAULT NULL COMMENT ' PLP member expire date',
  SERVICETRANSACTIONINDEX int(11) NOT NULL COMMENT 'Store the primary key of servicesTransactions Table',
  PRIMARY KEY (SUBSCRIPTIONINDEX,SERVICETRANSACTIONINDEX),
  CONSTRAINT plpmembers_ibfk_1 FOREIGN KEY (SUBSCRIPTIONINDEX) REFERENCES subscriptions (SUBSCRIPTIONINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all details associated with the members a PLP.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE portletfieldspermission (
  ID bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID of portlet field permission',
  PORTLETFIELDID bigint(20) DEFAULT NULL COMMENT 'ID of portlet field',
  ROLENAME varchar(75) DEFAULT NULL COMMENT 'Name of the role',
  PERMISSION varchar(75) DEFAULT NULL COMMENT 'Permission type. ReadOnly, Hidden, Updatable',
  PORTLETNAME varchar(75) DEFAULT NULL COMMENT 'Name of the portlet',
  PRIMARY KEY (ID)
) ENGINE=InnoDB AUTO_INCREMENT=110 DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain portlet field permission information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE portletfieldstable (
  ID bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID of the portlet field',
  PORTLETNAME varchar(75) DEFAULT NULL COMMENT 'Name of the portlet',
  CONTROLLNAME varchar(75) DEFAULT NULL COMMENT 'Combination of Portlet ID and column Name',
  CONTROLLTYPE varchar(75) DEFAULT NULL COMMENT 'Type of input field. Button,Text,Select,etc.',
  CONTROLLKEY varchar(75) DEFAULT NULL COMMENT 'Label Name of the Control',
  MANDATORY smallint(6) DEFAULT NULL COMMENT 'To check whether it is mandatory or not',
  SYSTEMMANDATORY smallint(6) DEFAULT NULL COMMENT 'To check whether it is mandatory or not for system',
  PRIMARY KEY (ID),
  KEY PORTLETNAME_IDX_PORFTABLE (PORTLETNAME)
) ENGINE=InnoDB AUTO_INCREMENT=1026 DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain portlet field information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE productlocation (
  PRODUCTLOCATIONINDEX int(11) NOT NULL COMMENT 'Index of product location',
  PLANINDEX int(11) NOT NULL COMMENT 'Index of plan',
  LOCATIONINDEX bigint(20) NOT NULL COMMENT 'Location index',
  AFFILIATEINDEX int(11) NOT NULL COMMENT 'Affiliate index',
  PPCARDTEMPLATEINDEX int(11) DEFAULT '0' COMMENT 'Index of prepaid card template',
  PRIMARY KEY (PRODUCTLOCATIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain product location information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE proformabilling (
  PROFORMABILLINGINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the manual billing process.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the process was executed.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The transaction type that took place during the billing process:\\\\n	1 (Credit)    2 (UnchargedDebt: charge transferred in next billing due to max threshold value)    3 (ChargedAccountLog: charge due to Maximum periodic balance outstanding before invoicing)',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'The User ID of the user for which manual billing was performed.',
  CREATOR int(11) DEFAULT '0' COMMENT 'The User ID of the user who performed the transaction.',
  CHARGE double DEFAULT '0' COMMENT 'The charges for this particular billing process.',
  REMARK varchar(1024) DEFAULT NULL COMMENT 'The remark or comment for this transaction.',
  CHARGEGLCODE int(11) NOT NULL DEFAULT '503' COMMENT 'The General Ledger Code or section code to associate with the charges of this manual billing process.',
  PRIMARY KEY (PROFORMABILLINGINDEX),
  KEY MANUALBILLING_DATE (CREATEDATE),
  KEY MANUAL_USERTYPE (TYPE),
  KEY MANUALBILLING_USERINDEX (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 ROW_FORMAT=COMPACT COMMENT='Maintains details of all the manual billing process that wer';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE promotionaloffer (
  PROMOTIONALOFFERINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Promotion Offer Index',
  PROMOTIONALOFFERNAME varchar(255) DEFAULT NULL COMMENT 'Name of the promotional offer',
  OFFERDESCRIPTION varchar(1024) DEFAULT NULL COMMENT 'Offer description',
  OFFERSTARTDATE datetime DEFAULT NULL COMMENT 'Date from which the offer is activated',
  OFFERENDDATE datetime DEFAULT NULL COMMENT 'Date on which the offer ends',
  SQLQUERY varchar(1024) DEFAULT NULL COMMENT 'The SQL statement with the criteria which determine which users qualify for the offer',
  IMAGENAME varchar(128) DEFAULT NULL COMMENT 'The image that will be displayed to the qualified users when they log in to self care',
  PRIORITY int(11) NOT NULL DEFAULT '0' COMMENT 'Priority of the offer. When a user qualifies for more than one offers, the one with a higher priority gets pushed to the user',
  PRODUCTS varchar(512) DEFAULT NULL COMMENT 'list of indexes of products included in the offer',
  PROMOTIONTYPE int(11) NOT NULL DEFAULT '0' COMMENT 'The type of promotion - example : Product Switch, Product Switch with Additional Validity',
  PRIMARY KEY (PROMOTIONALOFFERINDEX),
  UNIQUE KEY UQ_PROMOTIONALOFFERNAME (PROMOTIONALOFFERNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' This table is part of the Segmented Offers feature. All the promotional offers made in this feature are stored here';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE promotionalpolicy (
  PROMOTIONALPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the promotional policy.',
  NAME varchar(20) NOT NULL COMMENT 'Name of the promotional policy.',
  PROMOTIONALRULE varchar(256) NOT NULL COMMENT 'The rule after which the promotional policy is applied to a customers account.',
  ACTION int(11) NOT NULL COMMENT 'The action to be performed if a user is eligible to get the promotional policy.',
  ACTIONDATA varchar(20) NOT NULL COMMENT 'The data associated with the action to be performed.',
  DESCRIPTION varchar(255) NOT NULL COMMENT 'The description of the promotional policy',
  PROMOTIONALGLCODE int(11) NOT NULL DEFAULT '517' COMMENT 'The General Ledger Code or section code to associate with the transactions of the promotional policy.',
  PRIMARY KEY (PROMOTIONALPOLICYINDEX),
  UNIQUE KEY UQ_PROMOTIONALPOLICYNAME (NAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details of all the promotional policies in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE promotionhistory (
  PROMOTIONHISTORYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Promotion History Index.',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user to whom the promotion was offered',
  PROMOTIONALOFFERINDEX int(11) DEFAULT NULL COMMENT 'Index of the promotional offer',
  PRIORITY int(11) NOT NULL DEFAULT '0' COMMENT 'Priority of the offer',
  PURCHASED int(11) NOT NULL DEFAULT '0' COMMENT 'Whether or not the user opted for the offer',
  PROMOTIONOFFEREDDATE datetime NOT NULL COMMENT 'Date on which the offer was made',
  PRIMARY KEY (PROMOTIONHISTORYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='History of all the promotional offers made';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE provisioninglogs (
  PROVISIONINGLOGINDEX bigint(20) NOT NULL COMMENT 'Index to uniquely identify the records',
  USERINDEX bigint(20) NOT NULL COMMENT 'To identify which users PROVISIONING record',
  COMMAND varchar(3000) NOT NULL COMMENT 'Specify the type of PROVISIONING',
  ERRORCODE int(10) DEFAULT NULL COMMENT 'Result of PROVISIONING command',
  ERRORMESSAGE varchar(500) DEFAULT NULL COMMENT 'Error message of PROVISIONING command',
  RETRYCOUNT int(10) DEFAULT '0' COMMENT 'Number of attempted  to run provisioning command',
  COMMANDNAME varchar(300) NOT NULL COMMENT 'Name of provisioning command',
  DATEOFPROVISIONING datetime NOT NULL COMMENT 'Date on which first command run',
  LASTPROVISIONEDDATE datetime DEFAULT NULL COMMENT 'Date on which last command  run ',
  PROVISIONINGTARGETINDEX int(10) NOT NULL COMMENT 'Index of target provisioning system',
  PROVISIONINGLOGIDENTIFIER varchar(75) DEFAULT NULL COMMENT 'Unique identifier used to identify common request among different systems.',
  SERVICETRANSACTIONINDEX bigint(20) DEFAULT NULL COMMENT 'Unique index of serviceTransaction table which get provisioned',
  operationName varchar(100) DEFAULT NULL,
  jobName varchar(100) DEFAULT NULL,
  PROVISIONINGTRANSACTIONID varchar(175) DEFAULT NULL,
  PRIMARY KEY (PROVISIONINGLOGINDEX,DATEOFPROVISIONING),
  KEY PROVISIONINGUSERINDEX_IDX (USERINDEX),
  KEY ERRORCODE_IDX (ERRORCODE),
  KEY retrycount_idx (ERRORCODE,RETRYCOUNT),
  KEY PROVISIONINGLOGS_USERINDEX (USERINDEX,SERVICETRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table logs the provisioning activities'
PARTITION BY RANGE  COLUMNS(DATEOFPROVISIONING)
(PARTITION P201712 VALUES LESS THAN ('2018-01-01') ENGINE = InnoDB,
 PARTITION P201801 VALUES LESS THAN ('2018-02-01') ENGINE = InnoDB,
 PARTITION P201802 VALUES LESS THAN ('2018-03-01') ENGINE = InnoDB,
 PARTITION P201803 VALUES LESS THAN ('2018-04-01') ENGINE = InnoDB,
 PARTITION P201804 VALUES LESS THAN ('2018-05-01') ENGINE = InnoDB,
 PARTITION P201805 VALUES LESS THAN ('2018-06-01') ENGINE = InnoDB,
 PARTITION P201806 VALUES LESS THAN ('2018-07-01') ENGINE = InnoDB,
 PARTITION P201807 VALUES LESS THAN ('2018-08-01') ENGINE = InnoDB,
 PARTITION P201808 VALUES LESS THAN ('2018-09-01') ENGINE = InnoDB,
 PARTITION P201809 VALUES LESS THAN ('2018-10-01') ENGINE = InnoDB,
 PARTITION P201810 VALUES LESS THAN ('2018-11-01') ENGINE = InnoDB,
 PARTITION P201811 VALUES LESS THAN ('2018-12-01') ENGINE = InnoDB,
 PARTITION P201812 VALUES LESS THAN ('2019-01-01') ENGINE = InnoDB,
 PARTITION P201901 VALUES LESS THAN ('2019-02-01') ENGINE = InnoDB,
 PARTITION P201902 VALUES LESS THAN ('2019-03-01') ENGINE = InnoDB,
 PARTITION P201903 VALUES LESS THAN ('2019-04-01') ENGINE = InnoDB,
 PARTITION P201904 VALUES LESS THAN ('2019-05-01') ENGINE = InnoDB,
 PARTITION P201905 VALUES LESS THAN ('2019-06-01') ENGINE = InnoDB,
 PARTITION P201906 VALUES LESS THAN ('2019-07-01') ENGINE = InnoDB,
 PARTITION P201907 VALUES LESS THAN ('2019-08-01') ENGINE = InnoDB,
 PARTITION P201908 VALUES LESS THAN ('2019-09-01') ENGINE = InnoDB,
 PARTITION P201909 VALUES LESS THAN ('2019-10-01') ENGINE = InnoDB,
 PARTITION P201910 VALUES LESS THAN ('2019-11-01') ENGINE = InnoDB,
 PARTITION P201911 VALUES LESS THAN ('2019-12-01') ENGINE = InnoDB,
 PARTITION P201912 VALUES LESS THAN ('2020-01-01') ENGINE = InnoDB,
 PARTITION P202001 VALUES LESS THAN ('2020-02-01') ENGINE = InnoDB,
 PARTITION P202002 VALUES LESS THAN ('2020-03-01') ENGINE = InnoDB,
 PARTITION P202003 VALUES LESS THAN ('2020-04-01') ENGINE = InnoDB,
 PARTITION P202004 VALUES LESS THAN ('2020-05-01') ENGINE = InnoDB,
 PARTITION P202005 VALUES LESS THAN ('2020-06-01') ENGINE = InnoDB,
 PARTITION P202006 VALUES LESS THAN ('2020-07-01') ENGINE = InnoDB,
 PARTITION P202007 VALUES LESS THAN ('2020-08-01') ENGINE = InnoDB,
 PARTITION P202008 VALUES LESS THAN ('2020-09-01') ENGINE = InnoDB,
 PARTITION P202009 VALUES LESS THAN ('2020-10-01') ENGINE = InnoDB,
 PARTITION P202010 VALUES LESS THAN ('2020-11-01') ENGINE = InnoDB,
 PARTITION P202011 VALUES LESS THAN ('2020-12-01') ENGINE = InnoDB,
 PARTITION P202012 VALUES LESS THAN ('2021-01-01') ENGINE = InnoDB,
 PARTITION P202101 VALUES LESS THAN ('2021-02-01') ENGINE = InnoDB,
 PARTITION P202102 VALUES LESS THAN ('2021-03-01') ENGINE = InnoDB,
 PARTITION P202103 VALUES LESS THAN ('2021-04-01') ENGINE = InnoDB,
 PARTITION P202104 VALUES LESS THAN ('2021-05-01') ENGINE = InnoDB,
 PARTITION P202105 VALUES LESS THAN ('2021-06-01') ENGINE = InnoDB,
 PARTITION P202106 VALUES LESS THAN ('2021-07-01') ENGINE = InnoDB,
 PARTITION P202107 VALUES LESS THAN ('2021-08-01') ENGINE = InnoDB,
 PARTITION P202108 VALUES LESS THAN ('2021-09-01') ENGINE = InnoDB,
 PARTITION P202109 VALUES LESS THAN ('2021-10-01') ENGINE = InnoDB,
 PARTITION P202110 VALUES LESS THAN ('2021-11-01') ENGINE = InnoDB,
 PARTITION P202111 VALUES LESS THAN ('2021-12-01') ENGINE = InnoDB,
 PARTITION P202112 VALUES LESS THAN ('2022-01-01') ENGINE = InnoDB,
 PARTITION P202201 VALUES LESS THAN ('2022-02-01') ENGINE = InnoDB,
 PARTITION P202202 VALUES LESS THAN ('2022-03-01') ENGINE = InnoDB,
 PARTITION P202203 VALUES LESS THAN ('2022-04-01') ENGINE = InnoDB,
 PARTITION P202204 VALUES LESS THAN ('2022-05-01') ENGINE = InnoDB,
 PARTITION P202205 VALUES LESS THAN ('2022-06-01') ENGINE = InnoDB,
 PARTITION P202206 VALUES LESS THAN ('2022-07-01') ENGINE = InnoDB,
 PARTITION P202207 VALUES LESS THAN ('2022-08-01') ENGINE = InnoDB,
 PARTITION P202208 VALUES LESS THAN ('2022-09-01') ENGINE = InnoDB,
 PARTITION P202209 VALUES LESS THAN ('2022-10-01') ENGINE = InnoDB,
 PARTITION P202210 VALUES LESS THAN ('2022-11-01') ENGINE = InnoDB,
 PARTITION P202211 VALUES LESS THAN ('2022-12-01') ENGINE = InnoDB,
 PARTITION P202212 VALUES LESS THAN ('2023-01-01') ENGINE = InnoDB,
 PARTITION P202301 VALUES LESS THAN ('2023-02-01') ENGINE = InnoDB,
 PARTITION P202302 VALUES LESS THAN ('2023-03-01') ENGINE = InnoDB,
 PARTITION P202303 VALUES LESS THAN ('2023-04-01') ENGINE = InnoDB,
 PARTITION P202304 VALUES LESS THAN ('2023-05-01') ENGINE = InnoDB,
 PARTITION P202305 VALUES LESS THAN ('2023-06-01') ENGINE = InnoDB,
 PARTITION P202306 VALUES LESS THAN ('2023-07-01') ENGINE = InnoDB,
 PARTITION P202307 VALUES LESS THAN ('2023-08-01') ENGINE = InnoDB,
 PARTITION P202308 VALUES LESS THAN ('2023-09-01') ENGINE = InnoDB,
 PARTITION P202309 VALUES LESS THAN ('2023-10-01') ENGINE = InnoDB,
 PARTITION P202310 VALUES LESS THAN ('2023-11-01') ENGINE = InnoDB,
 PARTITION P202311 VALUES LESS THAN ('2023-12-01') ENGINE = InnoDB);
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE provisioningretrylogs (
  PROVISIONINGRETRYLOGINDEX bigint(20) NOT NULL COMMENT 'Index of provisioning retry log',
  PROVISIONINGLOGINDEX bigint(20) NOT NULL COMMENT 'Index of provisioning log',
  COMMAND text COMMENT 'Specify the type of PROVISIONING',
  ERRORCODE varchar(20) DEFAULT NULL COMMENT 'Result of PROVISIONING command',
  ERRORMESSAGE varchar(500) DEFAULT NULL COMMENT 'Error message of PROVISIONING command',
  DATEOFPROVISIONING datetime DEFAULT NULL COMMENT 'Date on which first command run',
  RETRIEDBYUSER bigint(20) NOT NULL COMMENT 'to check whether it is retried by user',
  PRIMARY KEY (PROVISIONINGRETRYLOGINDEX),
  KEY PROVISIONINGLOGINDEX_IDX (PROVISIONINGLOGINDEX),
  KEY DATEOFRETRYPROVISIONING_IDX (DATEOFPROVISIONING)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table logs the retry attempt of the provisioning';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE provisioningtargetparameters (
  TARGETPARAMETERINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the target system parameter',
  TARGETPARAMETERNAME varchar(512) NOT NULL COMMENT 'Name of the target system parameter',
  PROVISIONINGTARGETINDEX int(11) NOT NULL COMMENT 'Name of the target system',
  DESCRIPTION varchar(512) DEFAULT NULL COMMENT 'Web service URL of the target provisioning system',
  PRIMARY KEY (TARGETPARAMETERINDEX)
) ENGINE=InnoDB AUTO_INCREMENT=83 DEFAULT CHARSET=latin1 COMMENT='This table keeps information about the target systems field name';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE provisioningtargets (
  PROVISIONINGTARGETINDEX int(11) NOT NULL COMMENT 'Index of target provisioning system',
  PROVISIONINGTARGETNAME varchar(512) NOT NULL COMMENT 'Identifier of target provisioning system',
  PROVISIONINGTARGETLABEL varchar(512) NOT NULL COMMENT 'Label of target provisioning system',
  DESCRIPTION varchar(512) DEFAULT NULL COMMENT 'Description about target provisioning system',
  EXECUTIONORDER int(11) NOT NULL COMMENT 'To store the execution order of the provisioning execution order of target system',
  WEBSERVICEENDPOINT varchar(512) NOT NULL COMMENT 'Web service URL of the target provisioning system',
  WEBSERVICEENDPOINTUSER varchar(100) DEFAULT NULL COMMENT 'UserId of endpoint being used for web service authentication',
  WEBSERVICEENDPOINTPASSWORD varchar(100) DEFAULT NULL COMMENT 'Password of endpoint being used for web service authentication',
  PASSWORDENCRYPTIONMETHOD int(11) DEFAULT NULL COMMENT 'UserId of endpoint being used for web service authentication',
  ASYNC smallint(6) DEFAULT '1' COMMENT 'Synchronous / Asynchronous execution of Provisioning target',
  ACTIVE smallint(6) DEFAULT '1' COMMENT 'Activate / Deactivate Provisioning target',
  DATEFORMAT varchar(20) DEFAULT NULL,
  PRIMARY KEY (PROVISIONINGTARGETINDEX),
  UNIQUE KEY PROVISIONINGTARGETNAME_UNIQUE (PROVISIONINGTARGETNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table keeps information about the target provisioning system';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE provisioningtransactions (
  PROVISIONINGTRANSACTIONINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Provisioning Transactions',
  CREATEDATE datetime NOT NULL COMMENT 'Creation Date',
  BILLINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Bill Index',
  OPERATIONNAME varchar(240) DEFAULT NULL COMMENT 'store operation name requested by billing to be invoke in batch billing',
  SERVICETRANSACTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index from Service transaction',
  SUBSCRIBERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'subscriber index as it is user Index from User table',
  SERVICEINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Service Index from Services table',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Service Option Index',
  SERVICEOPTIONNAME varchar(50) NOT NULL COMMENT 'Service Option Name',
  PRIMARY KEY (PROVISIONINGTRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the information related to Provisioning Transactions';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE publicholidays (
  PUBLICHOLIDAYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Public Holiday Index.',
  HOLIDAYTITLE varchar(32) NOT NULL COMMENT 'Title of the holiday.',
  HOLIDAYDATE datetime NOT NULL COMMENT 'Date of the holiday.',
  HOLIDAYPOLICYINDEX int(11) NOT NULL COMMENT 'Index of the holiday policy to which this holiday is under.',
  PRIMARY KEY (PUBLICHOLIDAYINDEX),
  UNIQUE KEY UQ_PUBLICHOLIDAYS_HOLIDAYTITLE (HOLIDAYTITLE),
  UNIQUE KEY UQ_PUBLICHOLIDAYS (HOLIDAYDATE),
  KEY HOLIDAYPOLICYINDEX (HOLIDAYPOLICYINDEX),
  CONSTRAINT publicholidays_ibfk_1 FOREIGN KEY (HOLIDAYPOLICYINDEX) REFERENCES holidaypolicy (HOLIDAYPOLICYINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains details related to holidays in a holiday policy for rating special days.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE rateplan (
  RATEPLANINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Rate Plan',
  NAME varchar(56) NOT NULL COMMENT 'Name of Rate Plan',
  DESCRIPTION varchar(255) DEFAULT NULL COMMENT 'Description of Rate Plan',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Index of Affiliate associated with Rate Plan',
  CHARGECHILD int(6) DEFAULT NULL COMMENT 'If set to 1, child sessions are charged in case of wimax scenarios.',
  CHARGEPARENT int(6) DEFAULT NULL COMMENT 'If set to 1, parent sessions are charged in case of wimax scenarios.',
  QUOTA int(20) DEFAULT '0' COMMENT 'Quota associated with the rate Plan.',
  QUOTATHRESHOLD int(20) DEFAULT '0' COMMENT 'Threshold value for  quota.',
  TIMEQUOTA int(20) DEFAULT '0' COMMENT 'Time quota associated with the rate Plan.',
  VOLUMEQUOTA int(20) DEFAULT '0' COMMENT 'Volume quota associated with the rate Plan.',
  TIMEQUOTATHRESHOLD int(20) DEFAULT '0' COMMENT 'Threshold value for Time quota.',
  VOLUMEQUOTATHRESHOLD int(20) DEFAULT '0' COMMENT 'Threshold value for volume quota.',
  SERVICEIDENTIFIER int(11) DEFAULT NULL COMMENT 'Diameter Service identifier',
  RATINGGROUPIDENTIFIER int(11) DEFAULT NULL COMMENT 'Diameter RatingGroup identifier',
  ISACTIVE int(11) NOT NULL COMMENT 'Rate Group is active or not',
  RATINGMETHOD int(11) NOT NULL COMMENT '0=None, 1=Timeband rate 2=Non timeband based Rate Portal only',
  BALANCEEXPIRYACTION int(11) NOT NULL COMMENT '1=Terminate session, 2=Redirect, 3=Restricted access',
  REDIRECTADDRESS varchar(255) DEFAULT NULL COMMENT 'Redirect address on final unit indication',
  REDIRECTADDRESSTYPE varchar(255) DEFAULT NULL COMMENT 'Redirect address type on final unit indication ',
  RESTRICTIONFILTERRULE varchar(4000) DEFAULT NULL COMMENT 'Restriction filter rule on final unit indication',
  RESTRICTIONFILTERID varchar(255) DEFAULT NULL COMMENT 'Restriction filter ID on final unit indication',
  SERVICEUNITTYPE varchar(25) NOT NULL DEFAULT '0' COMMENT 'Unit type - Time, Volume , Events',
  QUOTAUNIT varchar(25) DEFAULT NULL COMMENT 'Quota unit e.g. KB, MB, Hour, Min, Sec, Event (count).',
  QUOTATHRESHOLDUNIT varchar(25) DEFAULT NULL COMMENT 'Quota threshold unit e.g. KB, MB, Hour, Min, Sec, Event ',
  ISPCRF int(11) DEFAULT '0' COMMENT 'ISPCRF',
  PRIMARY KEY (RATEPLANINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations related to Rate plans in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE rateplanperiod (
  RATEPLANINDEX int(11) NOT NULL,
  DAYSINWEEK smallint(6) NOT NULL DEFAULT '0' COMMENT 'The Total number of days in week for particular time period.',
  STARTTIME smallint(6) NOT NULL COMMENT 'The time of the day after which user can make session. ',
  ENDTIME smallint(6) NOT NULL COMMENT 'The time of the day before which user can make sessions.',
  MINUTERATIO double DEFAULT '0' COMMENT 'The call rate deduction charges per hour. ',
  TIMEDEDUCT smallint(6) DEFAULT '0' COMMENT 'The Call rate deduction method.\n	1 (Bank than Balance) or\n	2 (Bank Only) or\n	3 (Balance Only) or\n	4 (None)',
  TRANSFERRATIO double DEFAULT '0' COMMENT 'The MB deduction charges per hour.',
  TRANSFERDEDUCT smallint(6) DEFAULT '0' COMMENT 'The MB deduction method.\n	1 (Bank than Balance) or\n	2 (Bank Only) or\n	3 (Balance Only) or\n	4 (None)',
  MAXSESSLENGTH smallint(6) DEFAULT '0' COMMENT 'The maximum length of a session.',
  ZONERATEID int(11) DEFAULT NULL COMMENT 'Index of the Call Rate associated the time period.',
  USAGESECTIONCODE smallint(6) DEFAULT '0' COMMENT 'The section code to associate with the usage charges of this period.',
  HOLIDAYPOLICYINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index of the Holiday Policy associated with this time period.',
  CHECKFORCREDIT smallint(6) DEFAULT '0' COMMENT 'If set to 1, user is disallowed access if his account does not have sufficient balance.',
  MINUTERATIOQUERY varchar(4000) DEFAULT NULL COMMENT 'define a query to select the rates to charge for time',
  TRANSFERRATIOQUERY varchar(4000) DEFAULT NULL COMMENT 'define a query to select the rates to charge for volume',
  BANKSTODEDUCT varchar(255) DEFAULT NULL COMMENT 'comma separated bankindexes associated with rate plan period',
  RATEDISPLAYUNIT int(11) DEFAULT NULL COMMENT 'This field is used to store rate unit for flat rate e.g. hour, KB etc.',
  RATE double DEFAULT NULL COMMENT 'Rate',
  RATEQUERY varchar(1000) DEFAULT NULL COMMENT 'Query to get rate from rate  tables.',
  BANKDEDUCTION varchar(255) DEFAULT NULL COMMENT 'Multiple bank type deductions separated by comma. \nEach bank deduction will be maintained with bank type index.',
  POLICYINDEX int(11) DEFAULT NULL COMMENT 'Policy associated with rate plan period',
  RATESPECIFIEDAS int(11) DEFAULT NULL COMMENT 'This field is used by interface only to store rate type such as Flat Rate, Call Rate Name, Rate Query for non-time based rating method.',
  PULSEUNIT int(11) DEFAULT NULL COMMENT 'This field is used to store pulse unit e.g. 900 seconds etc.',
  ENABLEPULSERATING smallint(6) DEFAULT '0' COMMENT 'If set to 1, then allowed pulse rating using pulse unit value and flat rate.',
  RATEPLANPERIODINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Unique index for that rate plan period.',
  PRIMARY KEY (RATEPLANINDEX,DAYSINWEEK,STARTTIME,HOLIDAYPOLICYINDEX),
  UNIQUE KEY RATEPLANPERIODINDEX (RATEPLANPERIODINDEX),
  CONSTRAINT rateplanperiod_ibfk_1 FOREIGN KEY (RATEPLANINDEX) REFERENCES rateplan (RATEPLANINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains rates and configurations for specific time periods (Time of the day and/or Time of the week).';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ratereferencetables (
  RATEREFERENCETABLEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Unique Index, Primary Key',
  REFERENCETABLENAME varchar(250) NOT NULL COMMENT 'This field store rate reference table name. e.g Ref_VoiceRates',
  DESCRIPTION varchar(400) DEFAULT NULL COMMENT 'This filed is being used to store Rate reference table description',
  PRIMARY KEY (RATEREFERENCETABLEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the info about Ratereference table';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE reportrolemapping (
  MAPPINGINDEX int(11) NOT NULL COMMENT 'Index of mapping',
  REPORTINDEX varchar(75) DEFAULT NULL COMMENT 'Index of Report',
  ROLEID int(11) DEFAULT NULL COMMENT 'Role id',
  PRIMARY KEY (MAPPINGINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this tables stores the relationship between role and reports';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE reports (
  REPORTINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Reports',
  REPORTLANGUAGEKEY varchar(255) NOT NULL COMMENT 'Language key of Reports',
  RPTFILENAME varchar(255) NOT NULL,
  TABLANGUAGEKEY varchar(255) NOT NULL,
  ENABLED smallint(6) DEFAULT NULL,
  ICONPATH varchar(255) DEFAULT NULL COMMENT 'Path of icon',
  LASTUPDATEDBY varchar(255) DEFAULT NULL COMMENT 'Name of person who last updated the Report',
  LASTUPDATEDON datetime DEFAULT NULL COMMENT 'Date when the Report was last updated',
  PRIMARY KEY (REPORTINDEX),
  UNIQUE KEY reportnName_UNIQUE (REPORTLANGUAGEKEY),
  UNIQUE KEY reportindex_UNIQUE (REPORTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores the details of the report';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE revenuesharingtransactions (
  REVENUESHARINGTRANSACTIONINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Auto incremented number',
  DATETIME datetime DEFAULT NULL COMMENT 'date/time stamp of transaction',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Affiliate Index where the transaction takes place',
  USERID varchar(253) DEFAULT NULL COMMENT 'User ID generating the source transaction',
  SOURCEBILLINDEX int(11) DEFAULT NULL COMMENT 'Bill index on which commission has to be calculated',
  SOURCEBILLSECTIONINDEX int(11) DEFAULT NULL COMMENT 'Bill section index on which commission has to be calculated',
  BASEREVENUE double DEFAULT NULL COMMENT 'Base revenue',
  SHAREDREVENUE double DEFAULT NULL COMMENT 'Base revenue multiplied by the commission',
  INCOMEGLCODE int(11) DEFAULT '0' COMMENT 'For Future Use',
  EXPENSEGLCODE int(11) DEFAULT '0' COMMENT 'For Future Use',
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'Time duration for which User was online for session',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Number of Bytes user has uploaded',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Number of Bytes user has downloaded',
  LOCATION varchar(75) DEFAULT NULL COMMENT 'Location from which session has been done',
  PRIMARY KEY (REVENUESHARINGTRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='@Deprecated Used to maintain transaction details about revenue sharing.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE revenuesharingtranshist (
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which the user was deleted',
  REVENUESHARINGTRANSACTIONINDEX int(11) NOT NULL COMMENT 'Auto incremented number',
  DATETIME datetime DEFAULT NULL COMMENT 'date/time stamp of transaction',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Affiliate Index where the transaction takes place',
  USERID varchar(253) DEFAULT NULL COMMENT 'User ID generating the source transaction',
  SOURCEBILLINDEX int(11) DEFAULT NULL COMMENT 'Bill index on which commission has to be calculated',
  SOURCEBILLSECTIONINDEX int(11) DEFAULT NULL COMMENT 'Bill section index on which commission has to be calculated',
  BASEREVENUE double DEFAULT NULL COMMENT 'Base revenue',
  SHAREDREVENUE double DEFAULT NULL COMMENT 'Base revenue multiplied by the commission',
  INCOMEGLCODE int(11) DEFAULT '0' COMMENT 'For Future Use',
  EXPENSEGLCODE int(11) DEFAULT '0' COMMENT 'For Future Use',
  ACCTSESSIONTIME int(11) DEFAULT '0' COMMENT 'Time duration for which User was online for session',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Number of Bytes user has uploaded',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Number of Bytes user has downloaded',
  LOCATION varchar(75) DEFAULT NULL COMMENT 'Location from which session has been done',
  PRIMARY KEY (HISTORYDATE,REVENUESHARINGTRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='@Deprecated Used to maintain transaction details about revenue sharing of deleted users.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE rewardpointpolicies (
  REWARDPOINTPOLICYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index number',
  PLANINDEX int(11) NOT NULL COMMENT 'Plan index number',
  REWARDPOINTS int(11) NOT NULL COMMENT 'Reward points',
  AMOUNT double DEFAULT '0' COMMENT 'Amount',
  PRIMARY KEY (REWARDPOINTPOLICYINDEX),
  UNIQUE KEY UQ_REWARDPOINTPOLICY_PLANINDEX (PLANINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the bonus point of Prepaid Users';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE rewardpointsstatement (
  HISTORYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of event log',
  SUBSCRIBERINDEX bigint(20) NOT NULL COMMENT 'Index of subscriber',
  TRANSACTIONVALUE int(11) NOT NULL COMMENT 'points offered/redeemed in this transaction',
  TRANSACTIONTYPE varchar(10) NOT NULL COMMENT 'For Accrual it is Credit, For Redemption it will be Debit',
  OPERATIONSEVENTINDEX int(11) DEFAULT NULL COMMENT 'In case of Accrual it will be updated with Index of operation event else can be null or zero',
  OFFERNAME varchar(256) DEFAULT NULL COMMENT 'In case of Redemption the value will be Offer Index else can be null or zero',
  TRANSACTIONDATE datetime NOT NULL COMMENT 'Date when event occurred',
  EXPIRYDATE datetime DEFAULT NULL COMMENT 'Reward point expire which get log to accural only.',
  PERFORMEDBY varchar(255) DEFAULT NULL COMMENT 'If agent is performing operation for subscriber then Operator ID, if operation is initiated from selfcare then subscriberId',
  COMMENTS varchar(1024) DEFAULT NULL COMMENT 'Comments',
  PAYMENTNUMBER int(11) DEFAULT '0' COMMENT 'When payment promotion type is Reward Points then corresponding payment number is logged',
  PRIMARY KEY (HISTORYINDEX,TRANSACTIONDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain the rewards points redemption history information.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE rolemapping (
  MAPPINGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Mapping index',
  PARENTROLE varchar(50) DEFAULT NULL COMMENT 'Role of parent',
  CHILDROLE varchar(50) DEFAULT NULL COMMENT 'Role of child',
  OTPENABLED smallint(6) DEFAULT '0' COMMENT 'Flag for One time password',
  OTPMETHOD varchar(50) DEFAULT NULL COMMENT 'Method Type. SMS,Email,Both',
  IPBINDINGTYPE varchar(50) DEFAULT NULL COMMENT 'Type of Ip Binding.',
  IPBINDINGFROM bigint(20) DEFAULT NULL COMMENT 'Server Ip From range',
  STATICIPS varchar(500) DEFAULT NULL COMMENT 'List of Ips',
  IPBINDINGTO bigint(20) DEFAULT NULL COMMENT 'Server Ip range To',
  PRIMARY KEY (MAPPINGINDEX)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=latin1 COMMENT='This table maintain Role Mapping information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE salesorder (
  SALESORDERINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  SALESORDERDATE datetime NOT NULL COMMENT 'Time when action was performed',
  CUSTOMERNAME varchar(253) DEFAULT NULL COMMENT 'ID of system user who performed the operation',
  CUSTOMERMOBILE varchar(64) DEFAULT '0' COMMENT 'The activity performed under operation add, update or delete',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Table name on which operation was performed',
  SYSTEMUSERINDEX int(11) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  DISPATCHED smallint(6) DEFAULT NULL COMMENT 'This column store unique key of logged record',
  PRIMARY KEY (SALESORDERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE salesorderdetail (
  SALESORDERDETAILINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  SALESORDERINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  INVENTORYTYPEINDEX int(11) NOT NULL COMMENT 'Index of Action log',
  DEVICETYPE varchar(64) NOT NULL COMMENT 'Index of Action log',
  QUANTITY int(11) NOT NULL COMMENT 'Index of Action log',
  TAXPERCENT double(10,4) NOT NULL COMMENT 'Index of Action log',
  DISCOUNTPERCENT double(10,4) NOT NULL COMMENT 'Index of Action log',
  COST double(10,4) NOT NULL COMMENT 'Index of Action log',
  SERIALNUMBER varchar(150) DEFAULT NULL COMMENT 'Column stores the serail number if it searhed by serialNumber',
  discountFlat double(10,4) DEFAULT '0.0000' COMMENT 'Flat Discount amount',
  taxExclusiveAmount double(10,4) DEFAULT '0.0000' COMMENT 'taxExclusiveAmount',
  PRIMARY KEY (SALESORDERDETAILINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE salesreturn (
  RETURNINDEX int(11) NOT NULL COMMENT 'Index of sales return',
  DISPATCHORDERINDEX int(11) NOT NULL COMMENT 'Index of dispatch order',
  REFUNDTOTAL double(10,4) NOT NULL COMMENT 'Value of total refund',
  DATEOFRETURN datetime DEFAULT NULL COMMENT 'Date of return of the item',
  PERFORMEDBY int(11) DEFAULT NULL COMMENT 'Request performed by',
  DOWNLOADFILEPATH varchar(254) NOT NULL COMMENT 'Refund invoice path',
  PRIMARY KEY (RETURNINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level on sales return table';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE salesreturndetail (
  RETURNDETAILINDEX int(11) NOT NULL COMMENT 'Index of sales return details',
  RETURNINDEX int(11) NOT NULL COMMENT 'Index of sales return',
  DISPATCHORDERITEMINDEX int(11) NOT NULL COMMENT 'Index of dispatch order item',
  REFUND double(10,4) NOT NULL COMMENT 'Value of refund',
  REMARK varchar(254) NOT NULL COMMENT 'Any remark',
  REASON varchar(254) NOT NULL COMMENT 'Reason for return',
  PRIMARY KEY (RETURNDETAILINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level on sales return table';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servernodes (
  IP bigint(20) NOT NULL,
  SERVERNAME varchar(32) NOT NULL,
  PORT int(11) NOT NULL,
  SECRET varchar(64) NOT NULL,
  PRIMARY KEY (IP)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Server nodes';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE serviceallowances (
  ServiceAllowanceIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  serviceOptionIndex bigint(20) NOT NULL COMMENT 'primary key of service Option ',
  bankTypeIndex bigint(20) NOT NULL COMMENT 'primary key of bankType table',
  isUnlimited smallint(6) DEFAULT '0' COMMENT '1=true when bank is unlimentd 0=false when not',
  creditValue bigint(20) DEFAULT NULL COMMENT 'value of bank, value will be null if bank is unlimentd',
  creditLimit bigint(20) DEFAULT NULL COMMENT 'creditLimit of bank',
  validity bigint(20) DEFAULT NULL COMMENT 'validity of bank',
  rollOverRule varchar(256) DEFAULT NULL COMMENT 'Rule For RollOver',
  PRIMARY KEY (ServiceAllowanceIndex),
  UNIQUE KEY serviceOption_bankType (serviceOptionIndex,bankTypeIndex),
  KEY serviceoptionindex_IDX (serviceOptionIndex),
  KEY banktypeindex_IDX (bankTypeIndex),
  CONSTRAINT serviceallowances_ibfk_1 FOREIGN KEY (serviceOptionIndex) REFERENCES serviceoptions (SERVICEOPTIONINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain banks associated with each service Option';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE serviceoptioncontractfees (
  SERVICEOPTIONCONTRACTFEEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Service option contract fee.',
  SERVICEOPTIONINDEX int(11) NOT NULL COMMENT 'Index of the Service option.',
  CONTRACTINDEX int(11) NOT NULL COMMENT 'Index of the contract type.',
  FEETYPEINDEX int(11) DEFAULT NULL COMMENT 'Index of the Fee type.',
  FEEAMOUNT double(11,4) DEFAULT NULL COMMENT 'It contains fee value',
  PRIMARY KEY (SERVICEOPTIONCONTRACTFEEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain contract base Service option fees.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE serviceoptions (
  SERVICEOPTIONINDEX bigint(20) NOT NULL COMMENT 'Index of the Service option.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Service Index',
  ACTIVE int(11) DEFAULT '0' COMMENT 'flag is used to decide wither service option is ready to use or not',
  AUTORENEW smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to  1, then the service is  Automatically renewed in next Billing cycle.',
  PURCHASEOPTION smallint(6) DEFAULT '0' COMMENT 'Specifies all possible purchase options for the user: \n	0 (Compulsory with Account) or   1 (Admin Manual Subscription) or   2 (Admin and/or User Manual Subscription)',
  PURCHASECOUNT int(11) NOT NULL DEFAULT '1' COMMENT 'Total number of times user can purchase the Add-On Service.',
  RECURRINGFEECYCLE int(11) NOT NULL DEFAULT '1' COMMENT 'Used to store value to renew subscriber after n number of Billing cycles.',
  SERVICEOPTIONNAME varchar(50) DEFAULT NULL COMMENT 'Service Option Name',
  DESCRIPTION varchar(720) DEFAULT NULL COMMENT 'Description for this service option',
  PROVIDESTOKENS varchar(50) DEFAULT NULL COMMENT 'List of service tokens available with this service option',
  REQUIREDTOKENS varchar(50) DEFAULT NULL COMMENT 'List of service tokens, specifying the need for purchasing those service before this service option',
  DISALLOWEDTOKENS varchar(50) DEFAULT NULL COMMENT 'List of service tokens, specifying the services that cannot be purchased with this service option',
  VALIDITYDAYS smallint(6) DEFAULT NULL COMMENT 'The no. of days of validity',
  VALIDITYHOURS smallint(6) DEFAULT NULL COMMENT 'The no. of hours of validity',
  EXPIRESAFTERCYCLES smallint(6) DEFAULT NULL COMMENT 'The no. of cycles after which this service option will expire',
  PERPETUAL smallint(6) NOT NULL DEFAULT '0' COMMENT 'Use to defined perpetual service 0 mean non perpetual 1 means perpetual service',
  RATINGTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  COMMITMENTPERIOD int(11) DEFAULT '0' COMMENT 'The period till which if the user is deleted or finalized, he will not be liable to get a refund of the deposit. If the user is deleted or finalized after this period, he is liable to get refund of the deposit that he has paid.',
  REACTIVATIONAFTERDAYS bigint(20) DEFAULT '0' COMMENT 'The period after which renewal fees are charged to customer. If customer renews his account before this period, renewal fees will not be charged.',
  STARTDATE datetime DEFAULT NULL COMMENT 'ServiceOptions activation date. ',
  ENDDATE datetime DEFAULT NULL COMMENT 'ServiceOptions withdrawal  date. ',
  CANCELALLOWED smallint(6) DEFAULT '0' COMMENT 'This filed decide whether this services is allow to cancel from any API calls.',
  CANCELALLOWEDAFTERDAYS int(11) DEFAULT NULL COMMENT 'This filed decide that service is allowed to cancel after how many days.',
  REWARDPOINT bigint(11) DEFAULT NULL COMMENT 'filed store the rewardPoint associate with service options',
  SETUPFEEINSTALMENTPERIOD int(11) NOT NULL DEFAULT '1' COMMENT 'number of instalments for Setup fee',
  TAXPOLICYINDEX int(11) DEFAULT '0' COMMENT 'tax applied at service level',
  CURRENCY varchar(150) NOT NULL DEFAULT 'USD',
  PRIMARY KEY (SERVICEOPTIONINDEX),
  UNIQUE KEY UQ_SERVICESOPTION_SERVICEPERACCOUNT (SERVICEINDEX,SERVICEOPTIONNAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Service option information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE serviceoptionsfees (
  SERVICEOPTIONFEEINDEX bigint(20) NOT NULL COMMENT 'Index of the Service option fee.',
  SERVICEOPTIONINDEX bigint(20) NOT NULL COMMENT 'Index of the Service option.',
  FEETYPEINDEX int(11) NOT NULL COMMENT 'Index of the Fee type.',
  FEEAMOUNT double(11,4) DEFAULT '0.0000' COMMENT 'It contains fee value',
  FEETYPE smallint(6) DEFAULT '0' COMMENT 'It contains fee type like Flat=0, Formula=1',
  PRIMARY KEY (SERVICEOPTIONFEEINDEX),
  UNIQUE KEY UQ_SERVICESOPTION_FEETYPE (SERVICEOPTIONINDEX,FEETYPEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Service option fees information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE serviceparameters (
  SERVICEPARAMETERINDEX bigint(20) NOT NULL COMMENT 'Service Parameter Index',
  SERVICEINDEX bigint(20) DEFAULT NULL COMMENT 'Service Index',
  SERVICEOPTIONINDEX bigint(15) DEFAULT NULL COMMENT 'Service option Index',
  EVENTTYPE varchar(75) DEFAULT NULL COMMENT 'Add data template or update data template or both.\n	0=Add\n	1=Update\n	2=Both',
  PARAMETERNAME varchar(75) DEFAULT NULL COMMENT 'Name of the service parameter.\n	e.g. SIM, MSISDN etc.',
  ACCESSMODE varchar(10) DEFAULT NULL COMMENT 'This field is used to define service parameter accessibility.\n	1. Admin Only\n	 0r\n	2. Admin and subscriber',
  DEFAULTVALUE varchar(75) DEFAULT NULL COMMENT 'This filed is being used to store parameter default value.',
  INVENTORYTYPEINDEX int(11) DEFAULT NULL COMMENT 'This filed is being used to store InventoryTypeIndex if service parameter is of inventory type',
  ACTIONLINK varchar(75) DEFAULT NULL COMMENT 'This field is being used to store actionlink and respective operation.\n	e.g. \n	Replace:Update Service(Keep transaction history)',
  SUBSCRIPTIONCOLUMN varchar(75) DEFAULT NULL COMMENT 'This field store Subscriptions table column name, which is being used to provision service parameter value in this specified Subscriptions table column',
  SERVICETRANSACTIONCOLUMN varchar(15) DEFAULT NULL COMMENT 'This column is being used to map a service parameter value with ServiceTransactions.InputData (1-30) columns. ',
  STOREVALUEIN varchar(75) NOT NULL COMMENT 'It contains the table name of admin and column value to me mapped',
  VALUEINPUTCONTROL int(11) NOT NULL COMMENT '0=Value from dropdown, 1=Text box input, 2=Multiselect control Text box input encrypted, select from popup, select from dropdown, text area input, auto generated read only text box  ',
  MAPSTOUSERSCOLUMN varchar(75) DEFAULT NULL COMMENT 'This field store Users table column name, which is being used to provision service parameter value in this specified Users table column.',
  DISPLAYORDER int(11) DEFAULT '0' COMMENT 'It contains the order of the fields to be displayed in the GUI',
  DISPLAYTYPE varchar(16) DEFAULT NULL COMMENT 'It shows the type of display like readonly etc.',
  VALIDATION varchar(75) DEFAULT NULL COMMENT 'This stores the kind of validation to be applied',
  EXTERNALPROCESSOR varchar(75) DEFAULT NULL COMMENT 'Read External API configurations',
  REGEX varchar(75) DEFAULT NULL COMMENT 'Read External API configurations',
  ISSERVICEIDENTIFIER int(1) DEFAULT NULL,
  PRIMARY KEY (SERVICEPARAMETERINDEX),
  KEY SERVICEPARAMETERS_IDX (SERVICEINDEX,SERVICEOPTIONINDEX),
  CONSTRAINT FK_SERVICEINDEX FOREIGN KEY (SERVICEINDEX) REFERENCES services (SERVICEINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain the information related to Service Parameter';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE services (
  SERVICEINDEX bigint(20) NOT NULL COMMENT 'Index of the Add-On Service.',
  SERVICENAME varchar(240) DEFAULT NULL COMMENT 'Name of the Add-On Service.',
  DESCRIPTION varchar(720) DEFAULT NULL COMMENT 'Description of the Add-On Service.',
  SERVICETYPE int(11) DEFAULT '0' COMMENT 'Service type for special service ex ',
  ONADDCOMMAND varchar(1000) DEFAULT NULL COMMENT 'Specifies the program to be executed when the Add-On Service is purchased.',
  ONUPDATECOMMAND varchar(1000) DEFAULT NULL COMMENT 'Specifies the program to be executed when updating the Add-On Services parameters.',
  ONREMOVECOMMAND varchar(1000) DEFAULT NULL COMMENT 'Specifies the program to be executed when canceling the Add-On Service.',
  SUBSCRIPTIONTYPE varchar(100) DEFAULT ' ' COMMENT 'This field store key for SUBSCRIPTIONTYPES defined in the system parameter',
  PRIMARY KEY (SERVICEINDEX),
  UNIQUE KEY UQ_SERVICES_NAME (SERVICENAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations related to Add-On Services.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servicestatushistory (
  ServiceStatusHistoryIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'INDEX OF ServiceStatusHistory',
  Subscriberindex bigint(20) NOT NULL COMMENT 'Subscriber Index',
  ServiceTransactionIndex bigint(20) NOT NULL COMMENT 'ServiceTransaction Index',
  OldStatus smallint(2) DEFAULT NULL COMMENT 'old status key of the service',
  NewStatus smallint(2) DEFAULT NULL COMMENT 'Current status key of the service',
  EventDate datetime DEFAULT NULL,
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (ServiceStatusHistoryIndex)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains records when the status of of a service is changed';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servicestransactions (
  SERVICETRANSACTIONINDEX int(11) NOT NULL COMMENT 'Index of the Add-On Service Transaction.',
  SERVICEOPTIONINDEX int(11) DEFAULT NULL COMMENT 'Index of the Service option.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Index of the Add-On Service used by the user.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the service transaction.',
  STARTDATE datetime DEFAULT NULL COMMENT 'Date on which the user has purchased the Add-On Service.',
  ENDDATE datetime DEFAULT NULL COMMENT 'Date on which the user has cancelled the Add-On Service.',
  INPUTDATA1 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA2 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA3 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA4 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA5 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA6 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA7 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA8 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA9 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA10 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PROVISIONINGSTATUS int(11) NOT NULL DEFAULT '0' COMMENT 'If set to 1 or -1, purchase of the Add-On Service was successful, if set to 0, Add-On Service was not successfully purchased.',
  STATE smallint(6) DEFAULT '-1' COMMENT 'State of the Service.',
  SERVICECYCLECOUNT int(11) NOT NULL DEFAULT '0' COMMENT 'Count of the billing cycle for the Add-On Service.',
  ALERTSCOUNT int(11) DEFAULT '0' COMMENT 'Count of the email alert for the Add-On Service.',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  INPUTDATA11 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA12 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA13 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA14 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA15 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA16 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA17 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA18 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA19 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA20 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA21 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA22 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA23 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA24 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA25 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA26 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA27 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA28 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA29 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA30 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'Index of the plan',
  SUBSCRIPTIONINDEX int(11) DEFAULT NULL COMMENT 'Index of Subscription Record',
  SuspendDate datetime DEFAULT NULL COMMENT 'The date of suspension of services transaction',
  RATINGTOKENS varchar(1024) DEFAULT NULL,
  SERVICETOKENS varchar(1024) DEFAULT NULL,
  PRIORITYTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  BARRINGSTATUS tinyint(4) DEFAULT '0' COMMENT 'BARRING STATUS OF SERVICE',
  LASTHISTORYINDEX int(11) DEFAULT NULL COMMENT 'last update history index',
  DEPOSIT double DEFAULT '0' COMMENT 'Amount that the user has to deposit at the time of registration.',
  DEPOSITWAIVERAMOUNT double DEFAULT '0' COMMENT 'Waiver Amount that the user has to deposit at the time of registration.',
  ProrateCoefficient decimal(10,6) DEFAULT '1.000000' COMMENT 'Value store by the Billing when prorate first period is true in accounttype i.e billing policy associate with users',
  SERVICEBILLSTATE smallint(6) NOT NULL DEFAULT '0' COMMENT '  Value is 1 when service state is 2 (cancelled) and service has been charged by billing. Value will be 0 service is cancelled but not billed.',
  SUBSCRIPTIONIDENTIFIERINDEX int(11) DEFAULT NULL,
  SETUPFEEWAIVERAMOUNT double DEFAULT '0' COMMENT 'It 	stores the waived amount on service setup fee',
  PRIMARY KEY (SERVICETRANSACTIONINDEX),
  KEY UQ_SERVICESTRANSACTIONS_USER (SERVICEINDEX,USERINDEX,ENDDATE),
  KEY USERINDEX_IDX_SERTRANS (USERINDEX),
  KEY SERVICEINDEX_IDX_SERTRANS (SERVICEINDEX),
  KEY STARTDATE_IDX_SERTRANS (STARTDATE),
  KEY ENDDATE_IDX_SERTRANS (ENDDATE),
  KEY ID_SUBSCRIPTIONIDENTIFIERINDEX (SUBSCRIPTIONIDENTIFIERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains record of all the transactions related to Add-On Services made by users. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servicestransactionshist (
  HISTORYDATE datetime NOT NULL COMMENT 'The Date on which Service Transaction record was deleted.',
  SERVICETRANSACTIONINDEX int(11) NOT NULL COMMENT 'Index of the Add-On Service Transaction.',
  SERVICEOPTIONINDEX int(11) DEFAULT NULL,
  SERVICEINDEX smallint(6) DEFAULT '0' COMMENT 'Index of the Add-On Service used by the user.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the service transaction.',
  STARTDATE datetime DEFAULT NULL COMMENT 'Date on which the user has purchased the Add-On Service.',
  ENDDATE datetime DEFAULT NULL COMMENT 'Date on which the user has cancelled the Add-On Service.',
  INPUTDATA1 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA2 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA3 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA4 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA5 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA6 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA7 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA8 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA9 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA10 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PROVISIONINGSTATUS smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1 or -1, purchase of the Add-On Service was successful, if set to 0, Add-On Service was not successfully purchased.',
  STATE smallint(6) DEFAULT '-1' COMMENT 'State of the Service.',
  SERVICECYCLECOUNT int(11) NOT NULL DEFAULT '0' COMMENT 'Count of the billing cycle for the Add-On Service.',
  ALERTSCOUNT int(11) DEFAULT '0' COMMENT 'Count of the email alert for the Add-On Service.',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  INPUTDATA11 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA12 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA13 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA14 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA15 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA16 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA17 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA18 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA19 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA20 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA21 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA22 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA23 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA24 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA25 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA26 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA27 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA28 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA29 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA30 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'Index of the plan',
  SUBSCRIPTIONINDEX int(11) DEFAULT NULL COMMENT 'Index of subscription',
  SuspendDate datetime DEFAULT NULL COMMENT 'The date when services transaction was suspended',
  RATINGTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  SERVICETOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  PRIORITYTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  BARRINGSTATUS tinyint(4) DEFAULT '0' COMMENT 'BARRING STATUS OF SERVICE',
  LASTHISTORYINDEX int(11) DEFAULT NULL COMMENT 'last update history index',
  DEPOSIT double DEFAULT '0',
  DEPOSITWAIVERAMOUNT double DEFAULT '0',
  ProrateCoefficient decimal(10,6) DEFAULT '1.000000',
  SERVICEBILLSTATE smallint(6) NOT NULL DEFAULT '0',
  SUBSCRIPTIONIDENTIFIERINDEX int(11) DEFAULT NULL,
  PRIMARY KEY (HISTORYDATE,SERVICETRANSACTIONINDEX),
  KEY UQ_SERVICETRANSACTIONHIST_USER (SERVICEINDEX,USERINDEX,ENDDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains record of all the transactions related to Add-On Services made by users that were deleted from the system. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servicestransupdatehistory (
  HISTORYINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Add-On Service Transaction.',
  SERVICETRANSACTIONINDEX int(11) NOT NULL COMMENT 'Index of the Add-On Service Transaction.',
  SERVICEOPTIONINDEX int(11) DEFAULT NULL COMMENT 'Index of the Service option.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Index of the Add-On Service used by the user.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the service transaction.',
  STARTDATE datetime DEFAULT NULL COMMENT 'Date on which the user has purchased the Add-On Service.',
  ENDDATE datetime DEFAULT NULL COMMENT 'Date on which the user has cancelled the Add-On Service.',
  INPUTDATA1 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA2 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA3 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA4 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA5 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA6 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA7 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA8 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA9 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA10 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PROVISIONINGSTATUS int(11) NOT NULL DEFAULT '0' COMMENT 'If set to 1 or -1, purchase of the Add-On Service was successful, if set to 0, Add-On Service was not successfully purchased.',
  STATE smallint(6) DEFAULT '-1' COMMENT 'State of the Service.',
  SERVICECYCLECOUNT int(11) NOT NULL DEFAULT '0' COMMENT 'Count of the billing cycle for the Add-On Service.',
  ALERTSCOUNT int(11) DEFAULT '0' COMMENT 'Count of the email alert for the Add-On Service.',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  INPUTDATA11 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service',
  INPUTDATA12 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA13 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA14 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA15 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA16 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA17 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA18 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA19 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA20 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA21 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA22 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA23 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA24 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA25 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA26 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA27 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA28 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA29 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  INPUTDATA30 varchar(512) DEFAULT NULL COMMENT 'A Parameter associated with the Add-On Service.',
  PLANINDEX int(11) DEFAULT NULL COMMENT 'Index of the plan',
  SUBSCRIPTIONINDEX int(11) DEFAULT NULL COMMENT 'Index of Subscription Record',
  SuspendDate datetime DEFAULT NULL COMMENT 'The date of suspension of services transaction',
  RATINGTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  SERVICETOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  PRIORITYTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  BARRINGSTATUS tinyint(4) DEFAULT '0' COMMENT 'BARRING STATUS OF SERVICE',
  LASTHISTORYINDEX int(11) DEFAULT NULL COMMENT 'last update history index',
  DEPOSIT double DEFAULT '0' COMMENT 'Amount that the user has to deposit at the time of registration.',
  DEPOSITWAIVERAMOUNT double DEFAULT '0' COMMENT 'Waiver Amount that the user has to deposit at the time of registration.',
  SUBSCRIPTIONIDENTIFIERINDEX int(11) DEFAULT NULL,
  SETUPFEEWAIVERAMOUNT double DEFAULT '0' COMMENT 'It stores the waived amount on service setup fee',
  PRIMARY KEY (HISTORYINDEX),
  KEY SERVICEINDEX_IDX_SERTRANSUPHIST (SERVICETRANSACTIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains record of all the transactions related to Add-On Services made by users. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE servicetransactionbankmapping (
  SERVICETRANSACTIONBANKINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key for this table',
  SERVICETRANSACTIONINDEX int(11) DEFAULT NULL COMMENT 'Store the primary key of servicesTransactions Table',
  BANKINSTANCEINDEX bigint(20) DEFAULT NULL COMMENT 'Store the primary key of BANKINSTANCES Table',
  PRIMARY KEY (SERVICETRANSACTIONBANKINDEX),
  KEY SERVICETRANSACTIONBANKMAPPING_SER_BK_IDX (SERVICETRANSACTIONINDEX,BANKINSTANCEINDEX),
  CONSTRAINT servicetransactionbankmapping_ibfk_1 FOREIGN KEY (SERVICETRANSACTIONINDEX) REFERENCES servicestransactions (SERVICETRANSACTIONINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain service transactions and subscriber bank mapping';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE sessions (
  SESSIONID varchar(256) NOT NULL COMMENT 'ID of Session',
  ORIGINHOST varchar(52) NOT NULL COMMENT 'Origin Host',
  DESTINATIONHOST varchar(52) NOT NULL COMMENT 'Destination host',
  ORIGINREALM varchar(52) NOT NULL COMMENT 'Origin Realm',
  FRAMEDIPADDRESS bigint(20) DEFAULT NULL COMMENT 'Session IP',
  STARTDATETIME datetime NOT NULL COMMENT 'Date and Time when session is started',
  LASTUPDATETIME datetime NOT NULL COMMENT 'Date and Time when session is last updated',
  POLICYNAME varchar(255) DEFAULT NULL COMMENT 'Policy assigned to this session',
  SUBSCRIPTIONINDEX int(11) DEFAULT NULL COMMENT 'The subscription identifier',
  DESTINATIONREALM varchar(52) NOT NULL COMMENT 'Destination realm',
  TIMERATEPERIODINDEX int(11) DEFAULT NULL COMMENT 'Timerateperiod Index',
  PARENTSESSIONID varchar(256) DEFAULT NULL COMMENT 'Parentsession ID',
  BANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'Multiple bank type deductions separated by comma. Each bank deduction will be maintained with bank type index and corresponding balance deducted separated by colon.',
  SHAREDBANKDEDUCTED varchar(255) DEFAULT NULL COMMENT 'Multiple shared bank deductions separated by comma. Each shared bank deduction will be maintained with bank type index and corresponding balance deducted separated by colon',
  SERVICEIDENTIFIER int(11) NOT NULL COMMENT 'Diameter Service identifier',
  RATINGGROUPIDENTIFIER int(11) NOT NULL COMMENT 'Diameter RATINGGROUP IDENTIFIER',
  LASTQUOTAALLOCATED bigint(20) DEFAULT '0' COMMENT 'Last quota allocated to user in session',
  QUOTAALLOCATED bigint(20) DEFAULT '0' COMMENT 'Total Quota allocated to user in session',
  SESSIONSTATUS int(11) DEFAULT NULL COMMENT 'Session is active or inactive',
  APPLICATIONID int(11) NOT NULL DEFAULT '0' COMMENT 'Diameter application ID',
  LASTQUOTAALLOCATEDFROMBANKS varchar(255) DEFAULT NULL COMMENT 'Req to stored banks from which last quota get allocated',
  CONNECTFEE int(11) DEFAULT '0' COMMENT 'The connection fee',
  ECI varchar(16) DEFAULT NULL COMMENT 'Contains location information',
  USAGEMONITORKEY varchar(16) DEFAULT NULL COMMENT 'Key used for usage monitoring within session',
  ACCTINPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Downloaded usage in bytes by subscriber',
  ACCTOUTPUTOCTETS bigint(20) DEFAULT '0' COMMENT 'Uploaded usage in bytes by subscriber',
  ACCTTOTALOCTETS bigint(20) DEFAULT '0' COMMENT 'Total usage done in bytes by subscriber',
  REQUESTNUMBER int(11) NOT NULL DEFAULT '0' COMMENT 'Request Number',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'Subscriber MSISDN',
  IMSI varchar(16) DEFAULT NULL COMMENT 'Subscriber IMSI',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'Subscriber SIP_URI',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'Subscriber NAI',
  SUBSCRIBERID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier',
  DURATION int(11) DEFAULT NULL COMMENT 'The time for which the session was there',
  USAGEACCUMULATOR varchar(255) DEFAULT NULL COMMENT 'The amount of usage of data',
  CUSTOMFIELD1 varchar(16) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD2 varchar(16) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD3 varchar(16) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD4 varchar(16) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD5 varchar(16) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  ORIGINATINGPARTYADDRESS varchar(128) DEFAULT NULL COMMENT 'Contains Calling party address in IMS call sessions',
  DESTINATIONPARTYADDRESS varchar(128) DEFAULT NULL COMMENT 'Contains Called party address in IMS call sessions',
  RESERVATIONAMOUNT bigint(20) DEFAULT '0' COMMENT 'Reservation Amount',
  SESSIONEXPIRYTIME datetime NOT NULL COMMENT 'Session Expiry Time',
  CHARGELABEL varchar(128) DEFAULT NULL COMMENT 'Used for IMS call and this column is use to store chargelabel at initial request',
  ACCULUMULATEDBANKS varchar(255) DEFAULT NULL COMMENT 'This field is used to store usage in session for accumulated banks configured in tiered tariff.',
  EVENTSCHARGED varchar(128) DEFAULT NULL COMMENT 'Events Charged',
  CUGID varchar(28) DEFAULT NULL COMMENT 'The CUG ID',
  PRIMARY KEY (SESSIONID),
  UNIQUE KEY UQ_FRAMEDIPADDRESS (FRAMEDIPADDRESS),
  KEY SESSIONPARENTSESSIONID (PARENTSESSIONID),
  KEY SESSIONEXPIRYTIME (SESSIONEXPIRYTIME),
  KEY SESSION_SUBSCRIPTIONINDEX (SUBSCRIPTIONINDEX),
  KEY SESSIONAPPLICATIONID (APPLICATIONID),
  KEY SESSIONLASTUPDATETIME (LASTUPDATETIME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' These table stores ongoing Gx sessions in the database with the IP assigned to Session';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE smppconfigurations (
  RECID bigint(20) NOT NULL COMMENT 'Unique ID',
  HOST varchar(150) DEFAULT NULL COMMENT 'Host Name',
  PORT varchar(150) DEFAULT NULL COMMENT 'Port ID',
  SYSTEMTYPE varchar(150) DEFAULT NULL COMMENT 'The system_type parameter is used to categorize the type of ESME that is binding to the SMSC. Examples include ?VMS? (voice mail system) and ?OTA? (over-the-air activation system). Specification of the system_type is optional - some SMSCs may not require ESMEs to provide this detail. In this case, the ESME can set the system_type to NULL.',
  TYPEOFNUMBERBIND varchar(150) DEFAULT NULL COMMENT 'Indicates Type of Number of the ESME address. If not known set to Unknown.',
  PLANINDICATORBIND varchar(150) DEFAULT NULL COMMENT 'Numbering Plan Indicator for ESME address. If not known set to Unknown.',
  SERVICETYPE varchar(150) DEFAULT NULL COMMENT 'The service_type parameter can be used to indicate the SMS Application service associated with the message. ?? (NULL) Default, ?CMT? Cellular Messaging, ?CPT? Cellular Paging, ?VMN? Voice Mail Notification, ?VMA? Voice Mail Alerting, ?WAP? Wireless Application Protocol, ?USSD? Unstructured Supplementary Services Data',
  TYPEOFNUMBERDEST varchar(150) DEFAULT NULL COMMENT 'Destination Address TON. Type of Number for destination',
  PLANINDICATORDEST varchar(150) DEFAULT NULL COMMENT 'Destination Address NPI. Numbering Plan Indicator for destination.',
  ESMCLASS varchar(150) DEFAULT NULL COMMENT 'The esm_class parameter is used to indicate special message attributes associated with the short message.',
  TYPEOFNUMBERSOURCE varchar(150) DEFAULT NULL COMMENT 'Source Address TON. Type of Number for Source',
  PLANINDICATORSOURCE varchar(150) DEFAULT NULL COMMENT 'Source Address NPI. Numbering Plan Indicator for Source',
  SOURCEADDRESS varchar(150) DEFAULT NULL COMMENT 'Specifies the address of SME which originated this message. An ESME which is implemented as a single SME address, may set this field to NULL to allow the SMSC to default the source address of the submitted message.',
  SYSTEMID varchar(150) DEFAULT NULL COMMENT 'Username',
  PASSWORD_ varchar(150) DEFAULT NULL COMMENT 'Password',
  PRIMARY KEY (RECID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='SMPP configurations are used to configure SMS Sending server configurations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE sqlquery (
  SQLID int(11) NOT NULL AUTO_INCREMENT COMMENT 'It is the index of the sqlquery',
  QUERYID varchar(255) NOT NULL COMMENT 'Unique text identifier given to the query ',
  SQLQUERY text NOT NULL COMMENT 'SQL QUERY To Be EXECUTED ',
  DATABASETYPE varchar(255) DEFAULT 'ALL' COMMENT 'Type Of Database ORACLE,MYSQL .All',
  DESCRIPTION varchar(650) DEFAULT NULL COMMENT 'The purpose of the query',
  PRIMARY KEY (SQLID),
  UNIQUE KEY UQ_QUERYID_DBTYPE (QUERYID,DATABASETYPE)
) ENGINE=InnoDB AUTO_INCREMENT=297 DEFAULT CHARSET=latin1 COMMENT='Holds the information of Externalized queries of the application (CRM, Self care)';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransferhistory (
  ID bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Id of StockTransferHistory',
  STOCKTRANSFERID bigint(20) DEFAULT NULL COMMENT 'Name of Stock Transfer Note',
  STATUS int(2) DEFAULT NULL COMMENT 'Status of Stock Transfer Note',
  TRANSACTIONDATE datetime DEFAULT NULL COMMENT 'Time of Transaction on Stock Transfer Note',
  PERFORMEDBY varchar(150) DEFAULT NULL COMMENT 'Captures who performed the Transaction on Stock Transfer Note',
  PRIMARY KEY (ID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransferitems (
  TRANSFERITEMINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of transfer item',
  ITEMINDEX bigint(20) NOT NULL COMMENT 'Item index',
  NOTEINDEX bigint(20) NOT NULL COMMENT 'Note index',
  PRIMARY KEY (TRANSFERITEMINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains the info regarding stock transfer items';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransfernotedetail (
  STOCKTRANSFERNOTEDETAILINDEX int(11) NOT NULL COMMENT 'primary key',
  NOTEINDEX int(11) NOT NULL COMMENT 'TransferNote ',
  INVENTORYTYPEINDEX int(11) NOT NULL COMMENT 'type of inventory',
  QUANTITY int(11) NOT NULL COMMENT 'number of quantity',
  CALCULATEDTAX double(10,4) NOT NULL COMMENT 'total tax',
  TAX double(10,4) NOT NULL COMMENT 'total tax',
  DISCOUNT double(10,4) NOT NULL COMMENT 'total discount',
  DISCOUNTTYPE double(10,4) NOT NULL COMMENT 'total discount',
  CALCULATEDDISCOUNT double(10,4) NOT NULL COMMENT 'total discount',
  COST double(10,4) NOT NULL COMMENT 'cost per inventory',
  total double(10,4) NOT NULL COMMENT 'total cost including tax and discount',
  taxExclusiveAmount double(10,4) DEFAULT '0.0000' COMMENT 'taxExclusiveAmount',
  PRIMARY KEY (STOCKTRANSFERNOTEDETAILINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='maintains log of the activities done at database level';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransfernotes (
  NOTEINDEX bigint(20) NOT NULL COMMENT 'Index of stock transfer notes',
  TRANSFERTYPE varchar(150) DEFAULT NULL COMMENT 'Transfer type',
  CREATIONTIME datetime DEFAULT NULL COMMENT 'Time of creation of stock transfer note',
  CREATEDBY varchar(150) DEFAULT NULL COMMENT 'Name of person who created the stock transfer note',
  ISSUEDWHEN datetime DEFAULT NULL COMMENT 'Date when stock transfer note was issued',
  ISSUEDBY varchar(150) DEFAULT NULL COMMENT 'Name of person who issued the stock transfer note',
  STATUS int(10) DEFAULT NULL COMMENT 'Status of stock transfer note',
  SALESTERM int(10) DEFAULT NULL COMMENT 'Not in use',
  TRANSFERFROM varchar(150) DEFAULT NULL COMMENT 'Source from where stock transfer note is transferred',
  TRANSFERTO varchar(150) DEFAULT NULL COMMENT 'Destination where stock transfer note ID is to be transferred',
  REMARK varchar(1024) DEFAULT NULL COMMENT 'Remark',
  PRIMARY KEY (NOTEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains the info related to stock transfer notes';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransferpolicy (
  POLICYINDEX int(11) NOT NULL,
  AFFILIATEINDEX int(11) NOT NULL,
  DESCRIPTION varchar(256) NOT NULL,
  ALLOWOUTSIDEHIERARCHY smallint(6) DEFAULT '0',
  STOCKTRANSFERPOLICYNAME varchar(64) NOT NULL COMMENT 'Name of the stock transfer policy.',
  tags varchar(256) DEFAULT NULL COMMENT 'tag name for stock transfer policy',
  PRIMARY KEY (POLICYINDEX),
  UNIQUE KEY UQ_STOCKTRANSFER_NAME_AFFINDEX (STOCKTRANSFERPOLICYNAME,AFFILIATEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE stocktransferpolicydetail (
  POLICYDETAILINDEX int(11) NOT NULL,
  POLICYINDEX int(11) NOT NULL,
  INVENTORYTYPEINDEX int(11) NOT NULL,
  COST double(11,4) NOT NULL,
  TAXTYPEINDEX int(11) NOT NULL COMMENT 'Index of the tax policy will be used to get inventory cost',
  discount double(10,4) DEFAULT '0.0000' COMMENT 'Flat/Percentage discount',
  discountType int(11) NOT NULL COMMENT '0-flat/1-percentage',
  PRIMARY KEY (POLICYDETAILINDEX),
  UNIQUE KEY UQ_INVENTORY_PRICE (POLICYINDEX,INVENTORYTYPEINDEX),
  CONSTRAINT stocktransferpolicydetail_ibfk_1 FOREIGN KEY (POLICYINDEX) REFERENCES stocktransferpolicy (POLICYINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subscriberrewardpoints (
  REWARDPOINTINDEX bigint(10) NOT NULL COMMENT 'Unique Identifier',
  USERINDEX bigint(10) NOT NULL COMMENT 'primary key of users table',
  EARNEDDATE date NOT NULL COMMENT 'date on which subscriber get reward point',
  EXPIRYDATE date NOT NULL COMMENT 'validity of subscriber reward point',
  REWARDPOINT bigint(10) NOT NULL COMMENT 'Subscriber Reward Point',
  EXPIRED int(10) DEFAULT '0' COMMENT 'Used to mark is reward Point is epxire by script or not ',
  PRIMARY KEY (REWARDPOINTINDEX),
  KEY USERINDEX (USERINDEX,EXPIRYDATE),
  CONSTRAINT subscriberrewardpoints_ibfk_1 FOREIGN KEY (USERINDEX) REFERENCES users (USERINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains subscribr reward points';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subscriptionidentifier (
  SUBSCRIPTIONIDENTIFIERINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'INDEX OF CHARGE POLICY',
  SUBSCRIBERINDEX int(11) NOT NULL COMMENT 'Subscriber Index',
  IDENTIFIERKEY varchar(45) NOT NULL COMMENT 'Name of the service parameter from system configuration. e.g. DNNumber, MSISDN',
  IDENTIFIERVALUE varchar(256) NOT NULL COMMENT 'Value of the service transaction column for specified service parameter. E.g. 020411231, 12345678',
  SUBSCRIPTIONTYPE varchar(256) NOT NULL COMMENT 'Subscription Type Name as configured in the service. E.g. MHTV, PSTN',
  PRIMARY KEY (SUBSCRIPTIONIDENTIFIERINDEX),
  UNIQUE KEY UQ_SUBSCRIPTIONIDENTIFIER (SUBSCRIPTIONIDENTIFIERINDEX,SUBSCRIBERINDEX,IDENTIFIERKEY,IDENTIFIERVALUE,SUBSCRIPTIONTYPE),
  KEY ID_IDENTIFIERKEYVALUE (IDENTIFIERKEY,IDENTIFIERVALUE),
  KEY ID_IDENTIFIERVALUE (IDENTIFIERVALUE),
  KEY ID_SUBSCRIBERINDEX (SUBSCRIBERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains the subscription instances of the subscriber';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subscriptionidentifierhistory (
  SUBSCRIPTIONIDENTIFIERINDEX int(11) NOT NULL COMMENT 'INDEX OF CHARGE POLICY',
  SUBSCRIBERINDEX int(11) NOT NULL COMMENT 'Subscriber Index',
  IDENTIFIERKEY varchar(45) NOT NULL COMMENT 'Name of the service parameter from system configuration. e.g. DNNumber, MSISDN',
  IDENTIFIERVALUE varchar(256) NOT NULL COMMENT 'Value of the service transaction column for specified service parameter. E.g. 020411231, 12345678',
  SUBSCRIPTIONTYPE varchar(256) NOT NULL COMMENT 'Subscription Type Name as configured in the service. E.g. MHTV, PSTN',
  HISTORYDATE datetime NOT NULL COMMENT 'History Date',
  PRIMARY KEY (SUBSCRIPTIONIDENTIFIERINDEX,HISTORYDATE),
  UNIQUE KEY UQ_SUBSCRIPTIONIDENTIFIER (SUBSCRIPTIONIDENTIFIERINDEX,SUBSCRIBERINDEX,IDENTIFIERKEY,IDENTIFIERVALUE,SUBSCRIPTIONTYPE,HISTORYDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains the subscription instances of the subscriber';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subscriptions (
  SUBSCRIPTIONINDEX int(20) NOT NULL AUTO_INCREMENT COMMENT 'Index Number',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'The identifier is in international E.164 format (e.g., MSISDN)',
  IMSI varchar(16) DEFAULT NULL COMMENT 'The identifier is in international IMSI format. ',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a SIP URI.',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a Network Access Identifier ( NAI). ',
  SUBSCRIBERID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier in Charging / Billing system. ',
  PARENTACCOUNTID int(11) DEFAULT '0' COMMENT 'Parent account number',
  SUBSCRIPTIONCATEGORY varchar(32) DEFAULT NULL COMMENT 'The Subscription category',
  SUBSCRIPTIONACTIVE smallint(6) NOT NULL DEFAULT '1' COMMENT 'This store the value for subscription is Active or not. Default is  1',
  SUBSCRIPTIONTOKENS varchar(1024) DEFAULT NULL COMMENT 'One or more tokens separated by comma',
  RATINGTOKENS varchar(1024) DEFAULT NULL,
  PRIORITYTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  EMAILADDRESS varchar(300) DEFAULT NULL COMMENT 'email address',
  MOBILE varchar(30) DEFAULT NULL COMMENT 'Mobile number',
  CUSTOMFIELD1 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD2 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD3 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD4 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD5 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD6 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD7 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD8 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD9 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD10 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD1 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD2 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD3 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD4 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD5 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD6 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD7 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD8 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD9 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD10 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  EXPIRYDATE datetime DEFAULT NULL COMMENT 'This store the  Date of expiration',
  GRACEPERIODEXPIRATION datetime DEFAULT NULL COMMENT 'This store the  Date of Grace period expiration',
  STARTDATE datetime DEFAULT NULL COMMENT 'This store the  start date of subscription',
  BARRINGSTATUS smallint(6) DEFAULT '0' COMMENT 'field is used to set barring value in EMS',
  UPBCHARGE smallint(6) DEFAULT NULL COMMENT 'Boolean value, If true, user chosen payment balance charging after bank exhaustion, false means no charging of UPB after bank exhaustion.',
  PRIMARY KEY (SUBSCRIPTIONINDEX),
  UNIQUE KEY MSISDN (MSISDN),
  UNIQUE KEY IMSI (IMSI),
  UNIQUE KEY SIP_URI (SIP_URI),
  UNIQUE KEY USER_NAI (USER_NAI)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain subscription data including subscriber identities and corresponding service token';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subscriptionshistory (
  SUBSCRIPTIONINDEX int(20) NOT NULL COMMENT 'Index Number',
  MSISDN varchar(16) DEFAULT NULL COMMENT 'The identifier is in international E.164 format (e.g., MSISDN)',
  IMSI varchar(16) DEFAULT NULL COMMENT 'The identifier is in international IMSI format. ',
  SIP_URI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a SIP URI.',
  USER_NAI varchar(256) DEFAULT NULL COMMENT 'The identifier is in the form of a Network Access Identifier ( NAI). ',
  SUBSCRIBERID varchar(128) DEFAULT NULL COMMENT 'Subscriber identifier in Charging / Billing system. ',
  PARENTACCOUNTID int(11) DEFAULT '0' COMMENT 'Parent account number',
  SUBSCRIPTIONCATEGORY varchar(32) DEFAULT NULL COMMENT 'The Subscription category',
  SUBSCRIPTIONACTIVE smallint(6) NOT NULL DEFAULT '1' COMMENT 'This store the value for subscription is Active or not. Default is 1',
  SUBSCRIPTIONTOKENS varchar(1024) DEFAULT NULL COMMENT 'One or more tokens separated by comma',
  RATINGTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP',
  PRIORITYTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  EMAILADDRESS varchar(300) DEFAULT NULL COMMENT 'email address',
  MOBILE varchar(30) DEFAULT NULL COMMENT 'Mobile number',
  CUSTOMFIELD1 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD2 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD3 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD4 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD5 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD6 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD7 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD8 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD9 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMFIELD10 varchar(512) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD1 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD2 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD3 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD4 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD5 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD6 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD7 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD8 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD9 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD10 int(11) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  EXPIRYDATE datetime DEFAULT NULL COMMENT 'This store the  Date of expiration',
  GRACEPERIODEXPIRATION datetime DEFAULT NULL COMMENT 'This store the  Date of Grace period expiration',
  STARTDATE datetime DEFAULT NULL COMMENT 'This store the  start date of subscription',
  BARRINGSTATUS smallint(6) DEFAULT '0' COMMENT 'Field is used to map barring value to EMS.',
  UPBCHARGE smallint(6) DEFAULT NULL COMMENT 'Boolean value, If true, user chosen payment balance charging after bank exhaustion, false means no charging of UPB after bank exhaustion.',
  HISTORYDATE datetime NOT NULL COMMENT 'History date',
  PRIMARY KEY (SUBSCRIPTIONINDEX,HISTORYDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Subscription history information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE subsystems (
  SUBSYSTEMINDEX int(11) NOT NULL,
  SUBSYSTEMID varchar(75) DEFAULT NULL,
  SUBSYSTEMTYPE varchar(75) DEFAULT NULL,
  PRIMARY KEY (SUBSYSTEMINDEX),
  UNIQUE KEY UQ_SUBSYSTEMS (SUBSYSTEMINDEX,SUBSYSTEMID,SUBSYSTEMTYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE systemactionhistory (
  ACTIONTYPE smallint(6) NOT NULL DEFAULT '0' COMMENT 'Type of the system action that has taken place: 1 (Bill)',
  ACTIONDATE datetime NOT NULL COMMENT 'The date on which the action has taken place.',
  STARTTIME datetime NOT NULL COMMENT 'The time when action was started.',
  ENDTIME datetime DEFAULT NULL COMMENT 'The time when action was ended.',
  STATUS varchar(24) DEFAULT NULL COMMENT 'Status of the action that took place.',
  MaxBillingErrorAllowed smallint(6) DEFAULT '16' COMMENT 'The tolerable limit of billing error',
  PRIMARY KEY (ACTIONTYPE,ACTIONDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains a record of all billing actions performed in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE systemconfigurations (
  CONFIGKEY varchar(75) NOT NULL DEFAULT '' COMMENT 'It is the key of the parameter',
  CONFIGVALUE mediumtext COMMENT 'Respective value of the key',
  VALUETYPE varchar(75) DEFAULT NULL COMMENT 'Specify the type of value i.e text',
  SUBSYSTEMINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'specify the use of configuration for subsystem. 1-Admin, 2-WSRC,3-Dunning,4-Billing',
  CONFIGGROUP varchar(75) NOT NULL DEFAULT '' COMMENT 'Specify group of key-value',
  DESCRIPTION varchar(1000) DEFAULT NULL COMMENT 'Description about parameter or key-value pair',
  LISTVALUE mediumtext COMMENT 'Values in list',
  DISABLED int(8) DEFAULT NULL COMMENT 'To Enable/Disable Configuration',
  WhoCanUpdate varchar(100) DEFAULT NULL COMMENT 'Specify who are allowed to change system configuration value',
  PRIMARY KEY (CONFIGKEY,CONFIGGROUP,SUBSYSTEMINDEX),
  KEY ID_ConfigGroupKeySubsystem (CONFIGKEY,CONFIGGROUP,SUBSYSTEMINDEX),
  KEY ID_ConfigGroupSubsystem (CONFIGGROUP,SUBSYSTEMINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='Table hold the group of parameter i.e key and value, which required by system';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE systemuserextended (
  USERID bigint(20) NOT NULL COMMENT 'ID of user',
  OTPENABLED smallint(6) DEFAULT NULL COMMENT 'Flag for One TIme Password method',
  OTPMETHOD varchar(50) DEFAULT NULL COMMENT 'Type of One Time Password. SMS/Email/Both',
  IPBINDINGTYPE varchar(50) DEFAULT NULL COMMENT 'Type of Binding. STATICIP or IP Range',
  IPBINDINGFROM bigint(20) DEFAULT NULL COMMENT 'Range of server from',
  IPBINDINGTO bigint(20) DEFAULT NULL COMMENT 'Range of Server to',
  STATICIPS varchar(500) DEFAULT NULL COMMENT 'List of Static Ips for Binding',
  CUSTOMFIELD1 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD6 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD7 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD8 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD9 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD10 varchar(150) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMNUMFIELD1 bigint(20) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD2 bigint(20) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD3 bigint(20) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD4 bigint(20) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  CUSTOMNUMFIELD5 bigint(20) DEFAULT NULL COMMENT 'Generic Custom field for project specific implementation',
  OTP varchar(100) DEFAULT NULL COMMENT 'Password used for use of OTP feature',
  IPBINDINGOVERRIDEGROUP smallint(6) DEFAULT NULL COMMENT 'Group to override IP Binding',
  OTPOVERRIDEGROUP smallint(6) DEFAULT NULL COMMENT 'group to override OTP',
  OTPEXPIRATIONDATE datetime DEFAULT NULL COMMENT 'Date of Expiration of OTP',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Index Of Affiliate',
  UNIQUE KEY USERID_UNIQUE (USERID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used to maintain system user extended information';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE tableauvalidator (
  LICENSEDFOR varchar(150) DEFAULT NULL COMMENT 'ALEPO'
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table is used by Tableau to validate the license';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE tagsandtokens (
  ENTITY varchar(400) NOT NULL COMMENT 'Name of entity',
  ENTITYINDEX int(11) NOT NULL COMMENT 'Entity index',
  TYPE int(11) NOT NULL COMMENT 'To identify whether it is tag or token i.e. 0 for tag and 1 for token',
  TAG_TOKEN varchar(45) NOT NULL COMMENT 'Stores the comma separated value of tags and tokens',
  PRIMARY KEY (ENTITYINDEX,ENTITY,TYPE,TAG_TOKEN)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of all tags and tokens.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE taxtypes (
  TAXTYPEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the Tax Type.',
  NAME varchar(32) NOT NULL COMMENT 'Name of the Tax Type. ',
  STATE varchar(32) DEFAULT NULL COMMENT 'A state name for implementing a state-dependent Tax Rate.',
  TAX1DESC varchar(512) DEFAULT NULL COMMENT 'Description of the First Tax.',
  TAX1RATE double DEFAULT '0' COMMENT 'Rate of the First Tax.',
  TAX1APPLYSTATE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, then the first Tax is a  State-dependent Tax Rate.',
  TAX2DESC varchar(512) DEFAULT NULL COMMENT 'Description of the Second Tax.',
  TAX2RATE double DEFAULT '0' COMMENT 'Rate of the First Tax.',
  TAX2APPLYSTATE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to  1, then the second Tax is a  State-dependent Tax Rate.',
  TAX3DESC varchar(512) DEFAULT NULL COMMENT 'Description of the Third Tax.',
  TAX3RATE double DEFAULT '0' COMMENT 'Rate of the First Tax.',
  TAX3APPLYSTATE smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, then the third Tax is a  State-dependent Tax Rate.',
  TAX1GLCODE int(11) NOT NULL DEFAULT '522' COMMENT 'The General Ledger Code or section code to associate with the first tax.',
  TAX2GLCODE int(11) NOT NULL DEFAULT '523' COMMENT 'The General Ledger Code or section code to associate with the second tax.',
  TAX3GLCODE int(11) NOT NULL DEFAULT '524' COMMENT 'The General Ledger Code or section code to associate with the third tax.',
  INCLUSIVE int(11) DEFAULT '0' COMMENT 'Flag to Check TAX TYPE IS INCLUSIVE OR NOT',
  PRIMARY KEY (TAXTYPEINDEX),
  UNIQUE KEY UQ_TAXTYPES_NAME (NAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations related to tax types present in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE test_connection (
  A char(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This is test connection table';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testbills (
  BILLINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the bill.',
  BILLTYPE smallint(6) DEFAULT '0' COMMENT 'Entity for which the bill was raised: user/group/proxy.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the entity for which the bill was raised user/group/proxy.',
  BILLSTARTDATE datetime DEFAULT NULL COMMENT 'Start date of the invoice that was generated.',
  BILLENDDATE datetime DEFAULT NULL COMMENT 'End date of the invoice that was generated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the invoice that was generated.',
  EMAILED smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the invoice to the user.',
  CHARGED smallint(6) NOT NULL DEFAULT '0' COMMENT 'Not in use.',
  EMAILEDSESSIONS smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, email the Session Report.',
  paymentnumber int(11) NOT NULL DEFAULT '0' COMMENT 'the payment ID for post amount',
  EXPORTED1 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the Invoice is exported and if set to 0, Invoice is not exported.',
  EXPORTED2 smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to  1, it indicates that the bill is exported for online payment processing.',
  PAYMENTBALANCE double DEFAULT '0' COMMENT 'Payment Balance',
  TOTAL double DEFAULT '0' COMMENT 'Total Bill amount',
  SUBTOTAL double DEFAULT '0' COMMENT 'Subtotal ',
  EXPORTED3 smallint(6) DEFAULT '0' COMMENT 'Exported',
  DUEDATE datetime DEFAULT NULL COMMENT 'Bill payment due date',
  INVOICEPATH varchar(1024) DEFAULT NULL COMMENT 'Path for the generated invoice html file',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For multi-currency support - preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Total Foreign currency charged',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FOREIGNCURRENCYTOTAL double DEFAULT '0' COMMENT 'Invoice amount total in foreign currency',
  FOREIGNCURRENCYSUBTOTAL double DEFAULT '0' COMMENT 'Invoice amount subtotal in foreign currency',
  EXTERNALREFNO varchar(128) DEFAULT NULL COMMENT 'External reference number for the invoice',
  USAGEPERIODSTARTDATE datetime DEFAULT NULL COMMENT 'Usage period start date',
  USAGEPERIODENDDATE datetime DEFAULT NULL COMMENT 'Usage period end date',
  SRCACCTINDEX int(11) DEFAULT '0' COMMENT 'Source Account index of user',
  DESTACCTINDEX int(11) DEFAULT '0' COMMENT 'Destination Account index of user',
  UNPAIDAMOUNT double DEFAULT '0' COMMENT 'Amount unpaid by the user',
  PAYBYDATE datetime DEFAULT NULL COMMENT 'Date till when the payment must be done.',
  SENDFORALLOCATION smallint(6) DEFAULT '1' COMMENT 'Not in use',
  BILLINGFUNCTIONCODE int(11) NOT NULL DEFAULT '0' COMMENT 'The code for the billing function',
  BILLTESTTARGETINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of targetname in BillTestTarget.',
  PRIMARY KEY (BILLINDEX),
  UNIQUE KEY UQ_BILLS_USER (BILLTYPE,USERINDEX,BILLSTARTDATE,BILLENDDATE,CREATEDATE),
  KEY BILLS_CREATEDATE (CREATEDATE),
  KEY BILLS_USERINDEX (USERINDEX),
  KEY BILLS_TOTAL (TOTAL),
  KEY BILLS_BILLTYPE (BILLTYPE),
  KEY BILLS_EMAILEDSESSIONS (EMAILEDSESSIONS),
  KEY BILLS_EMAILED (EMAILED)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all the bills or invoices raised for the user.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testbillshistory (
  HISTORYDATE timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'The date on which the bills was deleted.',
  BILLINDEX int(11) NOT NULL COMMENT 'Index of the bill.',
  BILLTYPE smallint(6) DEFAULT '0' COMMENT 'The entity for which the bill was raised: user/group/proxy.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the entity for which the bill was raised user/group/proxy.',
  BILLSTARTDATE datetime DEFAULT NULL COMMENT 'Start date of the invoice that was generated.',
  BILLENDDATE datetime DEFAULT NULL COMMENT 'End date of the invoice that was generated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the invoice that was generated.',
  EMAILED smallint(6) DEFAULT '0' COMMENT 'If set to 1, email the invoice to the user.',
  CHARGED smallint(6) DEFAULT '0' COMMENT 'Not in use.',
  EMAILEDSESSIONS smallint(6) DEFAULT '0' COMMENT 'If set to 1, email the Session Report.',
  PAYMENTNUMBER int(11) NOT NULL DEFAULT '0' COMMENT 'the payment ID for post amount',
  EXPORTED1 smallint(6) DEFAULT '0' COMMENT 'If set to 1, the Invoice is exported and if set to 0, Invoice is not exported.',
  EXPORTED2 smallint(6) DEFAULT '0' COMMENT 'If set to  1, it indicates that the bill is exported for online payment processing.',
  PAYMENTBALANCE double DEFAULT '0' COMMENT 'payment balance',
  TOTAL double DEFAULT '0' COMMENT 'Total Bill amount',
  SUBTOTAL double DEFAULT '0' COMMENT 'subtotal',
  EXPORTED3 smallint(6) DEFAULT '0' COMMENT 'exported',
  DUEDATE datetime DEFAULT NULL COMMENT 'Bill payment due date',
  INVOICEPATH varchar(1024) DEFAULT NULL COMMENT 'Path for the generated invoice html file',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'For multi currency support - preferred currency of the user',
  TOTALFOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'total foreign currency charged',
  TOFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FROMFOREIGNCURRENCYEXCHRATE double DEFAULT '0' COMMENT 'The applied currency exchange rate at the time the bill was generated',
  FOREIGNCURRENCYTOTAL double DEFAULT '0' COMMENT 'Invoice amount total in foreign currency',
  FOREIGNCURRENCYSUBTOTAL double DEFAULT '0' COMMENT 'Invoice amount sub total in foreign currency',
  EXTERNALREFNO varchar(128) DEFAULT NULL COMMENT 'External reference number for the invoice',
  USAGEPERIODSTARTDATE datetime DEFAULT NULL COMMENT 'Usage period start date',
  USAGEPERIODENDDATE datetime DEFAULT NULL COMMENT 'Usage period end date',
  SRCACCTINDEX int(11) DEFAULT '0' COMMENT 'Source Account index of user',
  DESTACCTINDEX int(11) DEFAULT '0' COMMENT 'Destination Account index of user',
  UNPAIDAMOUNT double DEFAULT '0' COMMENT 'Amount unpaid by the user.',
  PAYBYDATE datetime DEFAULT NULL COMMENT 'Date till when the payment must be done.',
  SENDFORALLOCATION smallint(6) DEFAULT '1' COMMENT 'Not in use',
  BILLINGFUNCTIONCODE int(11) NOT NULL DEFAULT '0' COMMENT 'The code for the billing function',
  PRIMARY KEY (HISTORYDATE,BILLINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 ROW_FORMAT=COMPACT COMMENT='This tables maintains Bills of Deleted Users';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testbillssections (
  BILLINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the bill to which this particular bill section belongs.',
  BILLSECTIONINDEX smallint(6) NOT NULL DEFAULT '0' COMMENT 'The index of this bill section.',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the ServiceOption to which this particular bill section belongs.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the bill section.',
  INFO1 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO2 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO3 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The remark corresponding to the bill section.',
  GLCODE int(11) DEFAULT '500' COMMENT 'The General Ledger Code or section code to associate with the bill section.',
  FOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Equivalent charge in the users preferred currency (if different from the base currency)',
  PRODUCTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The product index against which the charges have been applied.',
  PRIMARY KEY (BILLINDEX,BILLSECTIONINDEX),
  KEY BILLSSECTIONS_BILLINDEX (BILLINDEX),
  KEY BILLSSECTIONS_TYPE (TYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all sections (Bill Items) for a bill or invoice raised for customers.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testbillssectionshistory (
  BILLINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the bill to which this particular bill section belongs.',
  BILLSECTIONINDEX smallint(6) NOT NULL DEFAULT '0' COMMENT 'The index of this bill section.',
  SERVICEOPTIONINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The index of the ServiceOption to which this particular bill section belongs.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the bill section.',
  INFO1 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO2 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  INFO3 int(11) DEFAULT '0' COMMENT 'Used to maintain Information, by default  the Info columns are unused.',
  REMARK varchar(128) DEFAULT NULL COMMENT 'The remark corresponding to the bill section.',
  GLCODE int(11) DEFAULT '500' COMMENT 'The General Ledger Code or section code to associate with the bill section.',
  FOREIGNCURRENCYCHARGE double DEFAULT '0' COMMENT 'Equivalent charge in the users preferred currency (if different from the base currency)',
  PRODUCTINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The product index against which the charges have been applied.',
  PRIMARY KEY (BILLINDEX,BILLSECTIONINDEX),
  KEY BILLSSECTIONS_BILLINDEX (BILLINDEX),
  KEY BILLSSECTIONS_TYPE (TYPE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 ROW_FORMAT=COMPACT COMMENT=' Maintains all sections (Bill Items) for a bill or invoice r';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testinstalmentcharge (
  INSTALMENTCHARGEINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the instalement charge.',
  SERVICEOPTIONINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  BILLINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index from the bills table.',
  SERVICEINDEX int(11) DEFAULT '0' COMMENT 'Service Index',
  BILLED int(11) DEFAULT '0' COMMENT 'flag is used to decide whether charge has been billed or not.',
  CHARGE double DEFAULT '0' COMMENT 'Charge of the Service option.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user associated with the charge.',
  CHARGEDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  BILLDATE datetime DEFAULT NULL COMMENT 'ServiceOptions charging date. ',
  PRODUCTINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the Service option.',
  CHARGETYPE smallint(6) DEFAULT '0' COMMENT 'The bill section type',
  INSTALMENTNUMBER int(11) DEFAULT '1' COMMENT 'Instalment number of charge being processed.',
  PRIMARY KEY (INSTALMENTCHARGEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain charges which are to be paid in instalments';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE testpaymentallocation (
  PAYMENTALLOCATIONINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'index of payment allocation',
  PAYMENTINDEX int(11) NOT NULL COMMENT 'index of the payment associated with this invoice.',
  BILLINDEX int(11) NOT NULL COMMENT 'index of the bill.',
  ALLOCATEDAMOUNT double(11,4) NOT NULL DEFAULT '0.0000' COMMENT 'allocated amount',
  BILLDUEDATE datetime DEFAULT NULL,
  PAYMENTDATE datetime DEFAULT NULL COMMENT 'date of payment',
  DISCREPANCYADJUSTED smallint(6) DEFAULT '0',
  ADJUSTEDGLCODE int(11) DEFAULT NULL COMMENT 'The general ledger code or section code to associate to adjusted amount.',
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (PAYMENTALLOCATIONINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains payment allocation of subscriber invoice';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ticketattachments (
  ATTACHMENTINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of Ticket attachment',
  DESCRIPTION varchar(250) DEFAULT NULL COMMENT 'description of attachment',
  TICKETINDEX bigint(20) DEFAULT NULL COMMENT 'Index of ticket',
  CONTENTS longblob COMMENT 'Contents',
  CONTENTTYPE varchar(150) DEFAULT NULL COMMENT 'Type of content',
  CONTENTLENGTH bigint(20) DEFAULT NULL COMMENT 'Length of content',
  FILENAME varchar(150) DEFAULT NULL COMMENT 'Name of file',
  CREATEDDATE datetime DEFAULT NULL COMMENT 'Date of creation of ticket attachment',
  CREATEDBY varchar(253) DEFAULT NULL COMMENT 'Attachment created by',
  PRIMARY KEY (ATTACHMENTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of all the trouble tickets attachments.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE tieredtariff (
  TIEREDTARIFFINDEX int(20) NOT NULL AUTO_INCREMENT COMMENT 'Index Tieredtariff',
  TIEREDTARIFFPOLICYINDEX int(20) NOT NULL COMMENT 'Index TieredtariffPolicy',
  TIER double NOT NULL COMMENT 'Tier',
  TIERUNIT int(11) NOT NULL COMMENT 'Tier Unit',
  RATEPLANINDEX int(11) NOT NULL COMMENT 'Index from Rateplan table',
  FIXEDCHARGE double DEFAULT NULL COMMENT 'The amount of money that should be charged or deducted when this tariff section is reached for the first time.',
  TIMEONLINE int(11) DEFAULT NULL COMMENT 'The number of hours, when reached, causes the tariff section to be activated.',
  BANKFORFIXEDCHARGE int(11) DEFAULT NULL COMMENT 'Bank that should be charged or deducted when this tariff section is reached for the first time.',
  PRIMARY KEY (TIEREDTARIFFINDEX),
  KEY TIEREDTARIFFPOLICYINDEX (TIEREDTARIFFPOLICYINDEX),
  CONSTRAINT tieredtariff_ibfk_1 FOREIGN KEY (TIEREDTARIFFPOLICYINDEX) REFERENCES tieredtariffpolicy (TIEREDTARIFFPOLICYINDEX) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains tariff configurations per tier. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE tieredtariffpolicy (
  TIEREDTARIFFPOLICYINDEX int(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the tiered tariff.',
  NAME varchar(56) NOT NULL COMMENT 'Name of the tiered tariff.',
  DESCRIPTION varchar(256) DEFAULT NULL COMMENT 'Description of the tiered tariff.',
  COUNTFREETIME int(6) DEFAULT NULL COMMENT 'If set to 1, free time is counted by the Tiered Tariff. ',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Index of the affiliate associated with the Rate Group.',
  ACCUMULATION int(11) DEFAULT NULL COMMENT '1=Session Based, 0=Period based',
  NONACCUMULATED smallint(6) DEFAULT '0' COMMENT 'If set to 1, the tiered tariff policy is call based (non accumulated) else it is periodic. ',
  SERVICEIDENTIFIER int(11) DEFAULT NULL COMMENT 'Diameter Service identifier',
  RATINGGROUPIDENTIFIER int(11) DEFAULT NULL COMMENT 'Diameter RatingGroup identifier',
  ISACTIVE int(1) NOT NULL COMMENT 'Rate Group is active or not',
  USAGEACCUMULATOR varchar(255) DEFAULT NULL COMMENT 'Comma separated list of banks (BankTypeIndex) for which the usage has to be considered.',
  SERVICEUNITTYPE varchar(25) NOT NULL COMMENT 'Unit type - Time, Volume , Events',
  ISPCRF int(11) DEFAULT '0' COMMENT 'Not in use',
  PRIMARY KEY (TIEREDTARIFFPOLICYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations related to Tiered Tariffs in the system';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE traceconfigurations (
  recid bigint(20) NOT NULL,
  attributeName varchar(75) DEFAULT NULL,
  attributeValue varchar(75) DEFAULT NULL,
  fileName varchar(75) DEFAULT NULL,
  isGlobal int(11) DEFAULT NULL,
  nodeType bigint(20) DEFAULT NULL,
  hostAddress varchar(75) DEFAULT NULL,
  TraceFlag tinyint(1) DEFAULT NULL,
  PRIMARY KEY (recid)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Trace Configurations';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE troubleticketcategory (
  TTCATEGORYINDEX bigint(20) NOT NULL COMMENT 'Index of the category',
  TTCATEGORYNAME varchar(56) NOT NULL COMMENT 'Trouble ticket category name',
  TTCATEGORYDESCRIPTION varchar(56) DEFAULT NULL COMMENT 'Category description',
  PRIMARY KEY (TTCATEGORYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores master data for ticket category';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE troubleticketescalationrule (
  TROUBLETICKETESCALATIONRULEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of Trouble ticket escalation rule.',
  CATEGORYINDEX int(11) NOT NULL COMMENT 'Index of the ticket category',
  SUBCATEGORYINDEX int(11) NOT NULL COMMENT 'Index of the ticket subcategory',
  ESCALATIONTIME int(11) NOT NULL COMMENT 'Escalation time in hours',
  AUTOASSIGNTO int(11) NOT NULL COMMENT 'Owner of the ticket.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble escalation rule was created.',
  ACTIVE int(6) DEFAULT '1',
  USERROLENAMES varchar(256) DEFAULT NULL,
  CUSTOMFIELD1 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD2 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD3 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD4 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic String field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic Numeric field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  PRIMARY KEY (TROUBLETICKETESCALATIONRULEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table stores master data for ticket escalation rule.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE troubletickets (
  OPERATOR varchar(253) DEFAULT NULL COMMENT 'Operator name',
  TROUBLETICKETINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the trouble ticket',
  PROBLEMDESCRIPTION varchar(3900) DEFAULT NULL COMMENT 'Description of the problem for which the trouble ticket is reported.',
  RESOULTIONDESCRIPTION varchar(255) DEFAULT NULL COMMENT 'The proposed resolution for the reported problem.',
  SEVERITY varchar(50) DEFAULT NULL COMMENT 'Severity of the Problem (Low, Medium, High or Critical). ',
  STATUS varchar(50) DEFAULT NULL COMMENT 'Status of Trouble Ticket \n	1= (Open ,\n	2= Resolved,\n	3= In Progress,\n	4= verified or \n	99= Closed).',
  LASTSTATUSUPDATETIME datetime DEFAULT NULL COMMENT 'Last date and time when the trouble ticket was updated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket was created.',
  CREATEDBY varchar(253) DEFAULT NULL COMMENT 'User who created trouble ticket',
  TICKETOWNER varchar(32) DEFAULT NULL COMMENT 'Owner of the ticket.',
  PRIORITY varchar(50) DEFAULT NULL COMMENT 'Priority of the ticket.',
  SYNOPSIS varchar(255) DEFAULT NULL COMMENT 'Synopsis of the ticket',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user for whom the ticket is raised',
  MASTERTICKETID int(11) DEFAULT NULL COMMENT 'Index of the ticket which is the master of this ticket.',
  USERGROUPINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user group',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  CUSTOMFIELD1 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD6 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD7 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD8 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD9 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD10 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  ITEM varchar(45) DEFAULT NULL COMMENT 'Not in use',
  TTCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket category',
  TTSUBCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket subcategory',
  CUSTOMFIELD11 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD12 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD13 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD14 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD15 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD16 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD17 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD18 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD19 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD20 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  INTERNALCOMMENTS text COMMENT 'Text of the comments not visible to user',
  EXTERNALCOMMENTS text COMMENT 'Text of the comment visible to user',
  LASTUPDATEDFROMIP varchar(56) DEFAULT NULL COMMENT 'IP from where the ticket is last updated ',
  TICKETDUEDATE datetime DEFAULT NULL COMMENT 'Due date of the ticket when it will be resolved',
  TTCLOSEDATE datetime DEFAULT NULL COMMENT 'Closed date of the ticket',
  PRIMARY KEY (TROUBLETICKETINDEX),
  KEY TT_CREATEDBY (CREATEDBY),
  KEY TT_USERINDEX (USERINDEX),
  KEY TT_CREATEDATE_IDX (CREATEDATE),
  KEY TT_LASTSTATUSUPDATETIME_IDX (LASTSTATUSUPDATETIME),
  KEY TT_LASTMODIFY_IDX (LASTMODIFY)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of all the trouble tickets created in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE troubleticketshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which the trouble ticket was deleted.',
  OPERATOR varchar(253) DEFAULT NULL COMMENT 'Operator name',
  TROUBLETICKETINDEX int(11) NOT NULL COMMENT 'Index of the trouble ticket.',
  PROBLEMDESCRIPTION varchar(3900) DEFAULT NULL COMMENT 'Description of the problem for which the trouble ticket is reported.',
  RESOULTIONDESCRIPTION varchar(255) DEFAULT NULL COMMENT 'The proposed resolution for the reported problem.',
  SEVERITY varchar(50) DEFAULT NULL COMMENT 'Severity of the Problem (Low, Medium, High or Critical). ',
  STATUS varchar(50) DEFAULT NULL COMMENT 'Status of Trouble Ticket \n	1= Open,\n	2= Resolved,\n	3= In Progress,\n	4= verified or \n	99= Closed',
  LASTSTATUSUPDATETIME datetime DEFAULT NULL COMMENT 'Last date and time when the trouble ticket was updated.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'The date on which the trouble ticket was created.',
  CREATEDBY varchar(253) DEFAULT NULL COMMENT 'Person who created the ticket',
  TICKETOWNER varchar(32) DEFAULT NULL COMMENT 'Owner of the ticket.',
  PRIORITY varchar(50) DEFAULT NULL COMMENT 'Priority of the ticket.',
  SYNOPSIS varchar(255) DEFAULT NULL COMMENT 'Synopsis of the ticket',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user for whom the ticket has been raised',
  MASTERTICKETID int(11) DEFAULT NULL COMMENT 'Index of the ticket which is the master of this ticket.',
  USERGROUPINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user group',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Default SYSDATE',
  CUSTOMFIELD1 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD2 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD3 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD4 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD5 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD6 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD7 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD8 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD9 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD10 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  ITEM varchar(45) DEFAULT NULL COMMENT 'Not in use',
  TTCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket category',
  TTSUBCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket sub category',
  CUSTOMFIELD11 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD12 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD13 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD14 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD15 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD16 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD17 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD18 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD19 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  CUSTOMFIELD20 varchar(45) DEFAULT NULL COMMENT 'Customizable field',
  INTERNALCOMMENTS text COMMENT 'Text of the comments not visible to user',
  EXTERNALCOMMENTS text COMMENT 'Text of the comment visible to user',
  LASTUPDATEDFROMIP varchar(56) DEFAULT NULL COMMENT 'IP from where the ticket is last updated ',
  TICKETDUEDATE datetime DEFAULT NULL COMMENT 'Due date of the ticket when it will be resolved',
  TTCLOSEDATE datetime DEFAULT NULL COMMENT 'Closed date of the ticket',
  PRIMARY KEY (HISTORYDATE,TROUBLETICKETINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintain the details of all the trouble tickets associated with deleted users.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE troubleticketsubcategory (
  TTSUBCATEGORYINDEX bigint(20) NOT NULL COMMENT 'Index of subcategory',
  TTSUBCATEGORYNAME varchar(56) NOT NULL COMMENT 'Subcategory name',
  TTSUBCATEGORYDESCRIPTION varchar(256) DEFAULT NULL COMMENT 'Subcategory description',
  TTSUBCATEGORYPRIORITY varchar(45) DEFAULT NULL COMMENT 'Priority of the subcategory',
  TTSUBCATEGORYSEVERITY varchar(45) DEFAULT NULL COMMENT 'Severity of the subcategory',
  ESTIMATEDHOURSTOCLOSE int(10) DEFAULT NULL COMMENT 'ETA of the resolution in hours',
  TTCATEGORYINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the ticket category',
  PRIMARY KEY (TTSUBCATEGORYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores information about the subcategory of the ticket';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ttappliedescalationrule (
  APPLIEDESCALATIONRULEINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of trouble ticket applied escalation rule.',
  TROUBLETICKETINDEX int(11) DEFAULT NULL COMMENT 'Index of the trouble ticket',
  ESCALATIONRULEINDEX int(11) DEFAULT NULL COMMENT 'Index of Trouble ticket escalation rule.',
  PRIMARY KEY (APPLIEDESCALATIONRULEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ttreplydept (
  TTREPLYDEPTINDEX bigint(20) NOT NULL COMMENT 'Index of department reply',
  TTSTANDARDREPLYINDEX bigint(20) NOT NULL COMMENT 'Index of standard reply',
  USERGROUPINDEX bigint(20) NOT NULL COMMENT 'Index of user group',
  PRIMARY KEY (TTREPLYDEPTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores relationship of the reply and department';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ttstandardreply (
  TTSTANDARDREPLYINDEX bigint(20) NOT NULL COMMENT 'Index of standard reply ',
  TITLE varchar(56) NOT NULL COMMENT 'Title of the message',
  STATUS smallint(1) DEFAULT NULL COMMENT 'Status of the ticket',
  VISIBILITY int(1) DEFAULT NULL COMMENT 'Visibility of the ticket',
  REPLYTEXT text COMMENT 'Text of the reply',
  PRIMARY KEY (TTSTANDARDREPLYINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores the standard reply information of the ticket';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE ttsubcategorydept (
  TTSUBCATEGORYDEPTINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of subcategory department',
  TTSUBCATEGORYINDEX bigint(20) NOT NULL COMMENT 'Index of subcategory',
  TTUSERGROUPINDEX bigint(20) NOT NULL COMMENT 'Index of user group',
  TTCATEGORYINDEX bigint(20) DEFAULT NULL,
  PRIMARY KEY (TTSUBCATEGORYDEPTINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table links subcategory to department';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE unbilledtransactions (
  UnBilledTransactionsIndex bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  Type smallint(5) unsigned NOT NULL DEFAULT '0' COMMENT 'This will be billssection type if creator is billing.',
  UserIndex bigint(20) unsigned NOT NULL DEFAULT '0',
  Creator int(10) unsigned NOT NULL DEFAULT '0' COMMENT 'Creator can be billing(0)\\\\CRM(1).',
  Charge double NOT NULL DEFAULT '0',
  GLCode smallint(5) unsigned NOT NULL DEFAULT '0',
  Remark varchar(1024) DEFAULT '0',
  ForeignCurrencyCharge double NOT NULL DEFAULT '0',
  StartDate datetime DEFAULT NULL,
  PlanIndex int(11) DEFAULT '0',
  ChargedEntityIndex int(11) DEFAULT '0' COMMENT 'This can be service option/freeze policy/any other entity index which defines charge.',
  EndDate datetime DEFAULT NULL,
  CreateDate datetime NOT NULL,
  PRIMARY KEY (UnBilledTransactionsIndex),
  KEY UNBILLEDTRANSACTIONS_DATE (CreateDate),
  KEY UNBILLEDTRANSACTIONS_TYPE (Type),
  KEY UNBILLEDTRANSACTIONS_USERINDEX (UserIndex)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Table for storing charges generated by mid-cycle actions like';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE unbilledtransactionshistory (
  HistoryDate datetime NOT NULL,
  UnBilledTransactionsIndex bigint(20) unsigned NOT NULL,
  Type smallint(5) unsigned NOT NULL DEFAULT '0' COMMENT 'This will be billssection type if creator is billing.',
  UserIndex bigint(20) unsigned NOT NULL DEFAULT '0',
  Creator int(10) unsigned NOT NULL DEFAULT '0' COMMENT 'Creator can be billing(0)\\\\CRM(1).',
  Charge double NOT NULL DEFAULT '0',
  GLCode smallint(5) unsigned NOT NULL DEFAULT '0',
  Remark varchar(1024) DEFAULT '0',
  ForeignCurrencyCharge double NOT NULL DEFAULT '0',
  StartDate datetime DEFAULT NULL,
  PlanIndex int(11) DEFAULT '0',
  ChargedEntityIndex int(11) DEFAULT '0' COMMENT 'This can be service option or freeze policy or any other entity which defines charge.',
  EndDate datetime DEFAULT NULL,
  PRIMARY KEY (UnBilledTransactionsIndex,HistoryDate)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='History table for UnBilledTransactions.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE usageactivityrange (
  ActivityRangeID int(11) NOT NULL COMMENT 'Index of usageactivityrange',
  ActivityID int(11) NOT NULL COMMENT 'Foreign reference to activity ID of InternetUsageActivity table',
  ActivityRangePeriod varchar(45) DEFAULT NULL COMMENT 'Range Unit like Day, week or month',
  LowUsageValue int(11) DEFAULT NULL COMMENT 'Lowest value of the selected period',
  NormalUsageValue int(11) DEFAULT NULL COMMENT 'Normal value of the selected period',
  HeavyUsageValue int(11) DEFAULT NULL COMMENT 'Heavy value of the selected period',
  PRIMARY KEY (ActivityRangeID),
  UNIQUE KEY ActivityRangeID_UNIQUE (ActivityRangeID),
  KEY FK_ActivityID (ActivityID),
  CONSTRAINT FK_ActivityID FOREIGN KEY (ActivityID) REFERENCES internetusageactivity (ActivityID) ON DELETE CASCADE ON UPDATE NO ACTION
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table stores the usage range for an activity';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE useraccumulatedays (
  ACCUMULATEDAYSINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the record storing the accumulated days.',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the prepaid user.',
  ADJUSTEDONDATE datetime DEFAULT NULL COMMENT 'Date on which the prepaid user was created.',
  DAYS mediumint(9) DEFAULT NULL COMMENT 'The number of days of usage that the prepaid card provides or the number of days manually posted to a users account.',
  MONTHS mediumint(9) DEFAULT NULL COMMENT 'The number of months of usage that the prepaid card provides or the number of months manually posted to a users account.',
  MINUTES smallint(6) DEFAULT NULL COMMENT 'The number of minutes of usage that the prepaid card provides or the number of minutes manually posted to a users account.',
  TRANSACTIONTYPE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Type of the transaction for the manual expiration date:1 (Credit) or 2 (Debit)',
  COMMENTS varchar(128) DEFAULT NULL COMMENT 'Remark for the transaction.',
  ADMINUSER varchar(253) DEFAULT NULL COMMENT 'Screen Name of the admin user.',
  BANKNAME varchar(253) DEFAULT NULL COMMENT 'bank name which validity get adjust',
  BANKCATEGORY int(11) DEFAULT NULL COMMENT 'bank name category',
  OPERATIONEVENTINDEX bigint(11) NOT NULL COMMENT 'operation event table index',
  SERVICEINDICES varchar(253) DEFAULT NULL COMMENT 'store the service index which get adjust',
  SERVICEIDENTIFIER varchar(253) DEFAULT NULL COMMENT 'store the service identifier on which adjustment perform',
  PRIMARY KEY (ACCUMULATEDAYSINDEX),
  KEY UAD_USERINDEX (USERINDEX),
  KEY UAD_CREATEDATE (ADJUSTEDONDATE)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains values related to accumulated days (Voucher Usage Duration) in a user''s account. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE useraccumulatedayshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'The date on which the prepaid user was deleted.',
  ACCUMULATEDAYSINDEX int(11) NOT NULL COMMENT 'Index of the record storing the accumulated days.',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the prepaid user.',
  ADJUSTEDONDATE datetime DEFAULT NULL COMMENT 'Date on which the prepaid user was created.',
  DAYS mediumint(9) DEFAULT NULL COMMENT 'The number of days of usage that the prepaid card provides or the number of days manually posted to a users account.',
  MONTHS mediumint(9) DEFAULT NULL COMMENT 'The number of months of usage that the prepaid card provides or the number of months manually posted to a users account.',
  MINUTES smallint(6) DEFAULT NULL COMMENT 'The number of minutes of usage that the prepaid card provides or the number of minutes manually posted to a users account.',
  TRANSACTIONTYPE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Type of the transaction for the manual expiration date:1 (Credit) or 2 (Debit)',
  COMMENTS varchar(128) DEFAULT NULL COMMENT 'Remark for the transaction.',
  ADMINUSER varchar(253) DEFAULT NULL COMMENT 'User ID of the admin user.',
  BANKNAME varchar(253) DEFAULT NULL COMMENT 'bank name which validity get adjust',
  BANKCATEGORY int(11) DEFAULT NULL COMMENT 'bank name category',
  OPERATIONEVENTINDEX bigint(11) NOT NULL COMMENT 'operation event table index',
  SERVICEINDICES varchar(253) DEFAULT NULL COMMENT 'store the service index which get adjust',
  SERVICEIDENTIFIER varchar(253) DEFAULT NULL COMMENT 'store the service identifier on which adjustment perform',
  PRIMARY KEY (HISTORYDATE,ACCUMULATEDAYSINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains values related to accumulated days (Voucher Usage Duration) in a deleted users account. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userbanklog (
  USERBANKLOGINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Primary Key, Auto increment',
  CREATEDATE datetime NOT NULL COMMENT 'Date on which the user was created.',
  USERINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'Index of the user of these time/MB banks.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'Operation Type, for which bank record logged.  e.g. Bank Adjustment, Manual Renew, Plan switch, Refill etc.',
  CREATOR int(11) DEFAULT '0' COMMENT 'Index of admin user who has created this user.',
  REMARK varchar(400) DEFAULT NULL COMMENT 'Remark if any.',
  BANKTYPEINDEX int(11) NOT NULL COMMENT 'Bank Type Index primary key of bank Types table.',
  TRANSACTIONVALUE double NOT NULL COMMENT 'Value of the Bank stored as per bank type. If bank is debited it will be stored with VE sign. \n	If volume bank value will be stored in bites.\n	If time bank value will be stored in seconds.\n	If WALLET, SMS, or any other event bank value will be stored in count e.g. 100 $.',
  OPERATIONSEVENTINDEX int(11) NOT NULL COMMENT 'Index of operation event',
  PRIMARY KEY (USERBANKLOGINDEX),
  KEY USERBANKLOG_USERINDEX (USERINDEX),
  KEY USERBANKLOG_BANKTYPEINDEX (BANKTYPEINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains record of changes in subscriber allowances. ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userbankloghistory (
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which the Bank Logs record was deleted.',
  USERBANKLOGINDEX int(11) NOT NULL COMMENT 'primary key of userbanklog table.',
  CREATEDATE datetime NOT NULL COMMENT 'Date on which the user was created.',
  USERINDEX bigint(20) DEFAULT '0' COMMENT 'Index of the user of these time/MB banks.',
  TYPE smallint(6) DEFAULT '0' COMMENT 'Type of the bank logs.',
  CREATOR int(11) DEFAULT '0' COMMENT 'Index of admin user who has created this user.',
  REMARK varchar(400) DEFAULT NULL COMMENT 'Remark about the Bank',
  BANKTYPEINDEX int(11) DEFAULT NULL COMMENT 'Bank Type Index',
  TRANSACTIONVALUE double DEFAULT NULL COMMENT 'Value of the Bank stored as per bank type.\n	If volume bank value will be stored in bytes\n	If time bank value will be stored in seconds.\n	If WALLET, SMS, or any other event bank value will be stored in count e.g. 100 $.',
  OPERATIONSEVENTINDEX int(11) NOT NULL COMMENT 'Index of operation event',
  PRIMARY KEY (HISTORYDATE,USERBANKLOGINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains record of changes in deleted subscriber allowances.  ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userdetails (
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user.',
  FIRSTNAME varchar(384) DEFAULT NULL COMMENT 'First name of the user.',
  MIDDLENAME varchar(120) DEFAULT NULL COMMENT 'Middle name of the user.',
  LASTNAME varchar(120) DEFAULT NULL COMMENT 'Last name of the user.',
  COMPANY varchar(180) DEFAULT NULL COMMENT 'Company name of the user.',
  ADDRESS1 varchar(255) DEFAULT NULL COMMENT 'This field stores (Address1+Address2) for first address.',
  ADDRESS2 varchar(255) DEFAULT NULL COMMENT 'This field stores (Address3+Address4) for first address.',
  CITY varchar(180) DEFAULT NULL COMMENT 'City of the user.',
  STATE varchar(180) DEFAULT NULL COMMENT 'State of the user.',
  COUNTRY varchar(600) DEFAULT NULL COMMENT 'Country of the user.',
  ZIP varchar(30) DEFAULT NULL COMMENT 'Zip code of the user.',
  PHONEHOME varchar(30) DEFAULT NULL COMMENT 'Home phone number of the user.',
  PHONEWORK varchar(30) DEFAULT NULL COMMENT 'Work phone number of the user.',
  PHONEFAX varchar(30) DEFAULT NULL COMMENT 'Fax number of the user.',
  EMAIL varchar(300) DEFAULT NULL COMMENT 'Email address of the user.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the user was created in the system.',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Date and time at which the user account was last modified',
  NEWUSER smallint(6) NOT NULL DEFAULT '1' COMMENT 'If set to 1 or -1, the user is new, and has not been approved yet, if set to 0, the user has been approved. Note that the number returned for a true value (Active) is subject to the database interpretation of true (either 1 or 1).',
  TAXTYPE int(11) DEFAULT '0' COMMENT 'Index of tax type associated with this user.',
  CREDITCARDTYPE smallint(6) DEFAULT '0' COMMENT 'Index of the users credit card type.',
  CREDITCARDNUMBER varchar(64) DEFAULT NULL COMMENT 'Users credit card number.',
  CCENCRYPTIONMETHOD int(11) DEFAULT NULL COMMENT 'Credit card number encryption method',
  CREDITEXPIRATION int(11) DEFAULT '0' COMMENT 'Expiration date of the credit card, in MMYY format (e.g. 0801 is August 2001).',
  CREDITHOLDERNAME varchar(35) DEFAULT NULL COMMENT 'The credit cards owner name.',
  CREDITHOLDERADDRESS varchar(255) DEFAULT NULL COMMENT 'The credit cards owner address.',
  CREDITHOLDERCITY varchar(25) DEFAULT NULL COMMENT 'The credit cards owner city.',
  CREDITHOLDERSTATE varchar(25) DEFAULT NULL COMMENT 'The credit cards owner state.',
  CREDITHOLDERCOUNTRY varchar(25) DEFAULT NULL COMMENT 'The credit cards owner country.',
  CREDITHOLDERCITYZIP varchar(12) DEFAULT NULL COMMENT 'The credit cards owner zip code.',
  CUSTOMINFO1 varchar(150) DEFAULT NULL COMMENT 'This field stores Date of anniversary.',
  CUSTOMINFO2 varchar(150) DEFAULT NULL COMMENT 'This field stores memorable Date.',
  CUSTOMINFO3 varchar(150) DEFAULT NULL COMMENT 'This field stores alternate mobile number.',
  CUSTOMINFO4 varchar(150) DEFAULT NULL COMMENT 'This field stores alternate email address.',
  CUSTOMINFO5 varchar(150) DEFAULT NULL COMMENT 'This field stores Location for first (base) address.',
  CUSTOMINFO6 varchar(150) DEFAULT NULL COMMENT 'This field stores (Address1+Address2) for second address.',
  CUSTOMINFO7 varchar(150) DEFAULT NULL COMMENT 'This field stores (Address3+Address4) for second address.',
  CUSTOMINFO8 varchar(150) DEFAULT NULL COMMENT 'This field stores Location for second address.',
  CUSTOMINFO9 varchar(150) DEFAULT NULL COMMENT 'This field stores city for second address.',
  CUSTOMINFO10 varchar(150) DEFAULT NULL COMMENT 'This field stores post code for second address. ',
  CUSTOMINFO11 varchar(150) DEFAULT NULL COMMENT 'This field stores Subs_Last BTS Latched . ',
  CUSTOMINFO12 varchar(150) DEFAULT NULL COMMENT 'This field stores last payment index. ',
  CUSTOMINFO13 varchar(150) DEFAULT NULL COMMENT 'This field stores Occupation. ',
  CUSTOMINFO14 varchar(150) DEFAULT NULL COMMENT 'This field stores Sex.',
  CUSTOMINFO15 varchar(150) DEFAULT NULL COMMENT 'This field stores state for second address.',
  CUSTOMINFO16 varchar(150) DEFAULT NULL COMMENT 'This field stores DSE-ID.',
  CUSTOMINFO17 varchar(150) DEFAULT NULL COMMENT 'This field stores ASE-ID.',
  CUSTOMINFO18 varchar(150) DEFAULT NULL COMMENT 'This field stores WiMAX MAC-ID.',
  CUSTOMINFO19 varchar(150) DEFAULT NULL COMMENT 'This field stores Wimax Info.',
  CUSTOMINFO20 varchar(150) DEFAULT NULL COMMENT ' This field stores WiMAX Data Plan.',
  CUSTOMINFO21 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO22 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO23 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO24 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO25 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO26 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO27 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO28 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO29 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO30 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  COMMENTS text COMMENT 'Comments added for the user.',
  ONEXPIREACTION smallint(6) DEFAULT '0' COMMENT 'Action to be taken on users account expiration.',
  NEWUSERBILL smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the new user is not billed.',
  MBRUSERINDEX int(11) DEFAULT NULL COMMENT 'Index of the Master Billing Record(also a user) of this user. All the billing information will be transferred to the defined MBR.',
  ISMBR smallint(6) NOT NULL DEFAULT '0' COMMENT 'Is set to 1, the user is a MBR of another user, if set to 0, the user is not a MBR.',
  AFFILIATEINDEX int(11) DEFAULT '0' COMMENT 'Index of the affiliate associated with the user.',
  PAYMENTMETHOD int(11) NOT NULL DEFAULT '0' COMMENT 'Method used by users for payments:\n0 (NoneUnknown) or   1 (Credit Card) or  2 (ACH) or   3 (Cash) or    4 (Cheque) or    5(Bank Transfer) or   6 (Pre Paid Card)',
  TOKEN varchar(512) DEFAULT NULL COMMENT 'Class of the prepay card ID through which the user was created.',
  BANKNAME varchar(50) DEFAULT NULL COMMENT 'Name of the users bank.',
  BANKADDRESS varchar(255) DEFAULT NULL COMMENT 'Address of the users bank.',
  BANKACCOUNTNAME varchar(35) DEFAULT NULL COMMENT 'Account name in the users bank.',
  BANKACCOUNTNUMBER varchar(24) DEFAULT NULL COMMENT 'Account number in the users bank.',
  TRANSFERCURRENCYTYPE varchar(16) DEFAULT NULL COMMENT 'The transfer currency type used by the user.',
  NEWPLANINDEX int(11) NOT NULL DEFAULT '0' COMMENT 'The Product index for switching users account.',
  LANGUAGE varchar(32) DEFAULT NULL COMMENT 'The language used by the user.',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'Users preferred currency for invoice and payments',
  USERCATEGORY varchar(50) DEFAULT '0' COMMENT 'Like Home, Commercial etc..',
  USERIDENTIFICATIONNO varchar(50) DEFAULT NULL COMMENT 'A user identification like the SSN number or a passport number',
  MOBILE varchar(30) DEFAULT NULL COMMENT 'Users mobile number',
  SECURITYQUESTION varchar(150) DEFAULT NULL COMMENT 'Security question of the user.',
  SECURITYANSWER varchar(150) DEFAULT NULL COMMENT 'Security answer of the user.',
  FAXHOME varchar(50) DEFAULT NULL COMMENT 'Home Fax number of the user',
  SALUTATION varchar(20) DEFAULT NULL COMMENT 'Title of the user - Mr. Mrs. Ms, Eng etc.. Configurable',
  DATEOFBIRTH datetime DEFAULT NULL COMMENT 'Date of Birth of user',
  USERFIELDSUPDATEFOR varchar(1000) DEFAULT NULL COMMENT 'Contain Fields of Users for update. Not in use',
  LASTSELFCARELOGIN datetime DEFAULT NULL COMMENT 'Last login of user from selfcare',
  PAYMENTRESPONSIBLE int(11) NOT NULL DEFAULT '1' COMMENT 'A flag indicating if user will pay himself for the generated invoice or invoice will be transferred to his MBR',
  LASTRENEWALDATE datetime DEFAULT NULL COMMENT 'Date on which last auto/manual  renewal or switch happened',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  INVOICEPREFERENCE smallint(6) DEFAULT '0' COMMENT 'Invoice mode for the subscriber',
  PRIMARY KEY (USERINDEX),
  KEY USD_NEWUSER (NEWUSER),
  KEY MBRUSERINDEX_IDX (MBRUSERINDEX),
  KEY USERDETAILS_EMAIL_IDX (EMAIL),
  KEY FIRSTNAME_IDX (FIRSTNAME),
  KEY LASTNAME_IDX (LASTNAME),
  KEY CUSTOMERTYPE_IDX (USERCATEGORY)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all the details of a user present in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userdetailshistory (
  HISTORYDATE datetime NOT NULL COMMENT 'Date on which the user was deleted.',
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user.',
  FIRSTNAME varchar(384) DEFAULT NULL COMMENT 'First name of the user.',
  MIDDLENAME varchar(120) DEFAULT NULL COMMENT 'Middle name of the user.',
  LASTNAME varchar(120) DEFAULT NULL COMMENT 'Last name of the user.',
  COMPANY varchar(180) DEFAULT NULL COMMENT 'Company name of the user.',
  ADDRESS1 varchar(255) DEFAULT NULL COMMENT 'First address line of the user.',
  ADDRESS2 varchar(255) DEFAULT NULL COMMENT 'Second address line of the user.',
  CITY varchar(180) DEFAULT NULL COMMENT 'City of the user.',
  STATE varchar(180) DEFAULT NULL COMMENT 'State of the user.',
  COUNTRY varchar(600) DEFAULT NULL COMMENT 'Country of the user.',
  ZIP varchar(30) DEFAULT NULL COMMENT 'Zip code of the user.',
  PHONEHOME varchar(30) DEFAULT NULL COMMENT 'Home phone number of the user.',
  PHONEWORK varchar(30) DEFAULT NULL COMMENT 'Work phone number of the user.',
  PHONEFAX varchar(30) DEFAULT NULL COMMENT 'Fax number of the user.',
  EMAIL varchar(300) DEFAULT NULL COMMENT 'Email address of the user.',
  CREATEDATE datetime DEFAULT NULL COMMENT 'Date on which the user was created in the system.',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'Date and time at which the user account was last modified',
  NEWUSER smallint(6) NOT NULL DEFAULT '1' COMMENT 'If set to 1 or -1, the user is new, and has not been approved yet, if set to 0, the user has been approved. Note that the number returned for a true value (Active) is subject to the database interpretation of true (either 1 or 1).',
  TAXTYPE int(11) DEFAULT '0' COMMENT 'Index of tax type associated with this user.',
  CREDITCARDTYPE smallint(6) DEFAULT '0' COMMENT 'Index of the users credit card type.',
  CREDITCARDNUMBER varchar(64) DEFAULT NULL COMMENT 'Users credit card number.',
  CCENCRYPTIONMETHOD int(11) DEFAULT NULL COMMENT 'Credit card number encryption method',
  CREDITEXPIRATION int(11) DEFAULT '0' COMMENT 'Expiration date of the credit card, in MMYY format (e.g. 0801 is August 2001).',
  CREDITHOLDERNAME varchar(35) DEFAULT NULL COMMENT 'The credit cards owner name.',
  CREDITHOLDERADDRESS varchar(255) DEFAULT NULL COMMENT 'The credit cards owner address.',
  CREDITHOLDERCITY varchar(25) DEFAULT NULL COMMENT 'The credit cards owner city.',
  CREDITHOLDERSTATE varchar(25) DEFAULT NULL COMMENT 'The credit cards owner state.',
  CREDITHOLDERCOUNTRY varchar(25) DEFAULT NULL COMMENT 'The credit cards owner country.',
  CREDITHOLDERCITYZIP varchar(12) DEFAULT NULL COMMENT 'The credit cards owner zip code.',
  CUSTOMINFO1 varchar(150) DEFAULT NULL COMMENT 'REGION  field',
  CUSTOMINFO2 varchar(150) DEFAULT NULL COMMENT 'IDTYPE    field',
  CUSTOMINFO3 varchar(150) DEFAULT NULL COMMENT 'IDNUMBER  field',
  CUSTOMINFO4 varchar(150) DEFAULT NULL COMMENT 'IDTYPE2    field ',
  CUSTOMINFO5 varchar(150) DEFAULT NULL COMMENT 'IDNUMBER2     field',
  CUSTOMINFO6 varchar(150) DEFAULT NULL COMMENT 'OCCUPATION     field',
  CUSTOMINFO7 varchar(150) DEFAULT NULL COMMENT 'CREDITCATEGORY    field',
  CUSTOMINFO8 varchar(150) DEFAULT NULL COMMENT 'ACCOUNTTYPE    field',
  CUSTOMINFO9 varchar(150) DEFAULT NULL COMMENT 'BILLCYCLE   field',
  CUSTOMINFO10 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO11 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO12 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO13 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO14 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO15 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO16 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO17 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO18 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO19 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO20 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO21 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO22 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO23 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO24 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO25 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO26 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO27 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO28 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO29 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  CUSTOMINFO30 varchar(150) DEFAULT NULL COMMENT 'Customizable information field.',
  COMMENTS text COMMENT 'Comments added for the user.',
  ONEXPIREACTION smallint(6) DEFAULT '0' COMMENT 'Action to be taken on users account expiration.',
  NEWUSERBILL smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, the new user is not billed.',
  MBRUSERINDEX int(11) DEFAULT '0' COMMENT 'Index of the Master Billing Record(also a user) of this user. All the billing information will be transferred to the defined MBR.',
  ISMBR smallint(6) NOT NULL DEFAULT '0' COMMENT 'Is set to 1, the user is a MBR of another user, if set to 0, the user is not a MBR.',
  AFFILIATEINDEX int(11) DEFAULT '0' COMMENT 'Index of the affiliate associated with the user.',
  PAYMENTMETHOD int(11) DEFAULT '0' COMMENT 'Method used by users for payments:\n	0 (NoneUnknown) or  1 (Credit Card) or   2 (ACH) or   3 (Cash) or  4 (Cheque) or   5 (Bank Transfer) or  6 (Pre Paid Card)',
  TOKEN varchar(512) DEFAULT NULL COMMENT 'Class of the prepay card ID through which the user was created.',
  BANKNAME varchar(50) DEFAULT NULL COMMENT 'Name of the users bank.',
  BANKADDRESS varchar(255) DEFAULT NULL COMMENT 'Address of the users bank.',
  BANKACCOUNTNAME varchar(35) DEFAULT NULL COMMENT 'Account name in the users bank.',
  BANKACCOUNTNUMBER varchar(24) DEFAULT NULL COMMENT 'Account number in the users bank.',
  TRANSFERCURRENCYTYPE varchar(16) DEFAULT NULL COMMENT 'The transfer currency type used by the user.',
  NEWPLANINDEX int(11) NOT NULL COMMENT 'The Product index for switching users account.',
  LANGUAGE varchar(32) DEFAULT NULL COMMENT 'The language used by the user.',
  PREFERREDCURRENCY varchar(20) DEFAULT NULL COMMENT 'Users preferred currency for invoice and payments',
  USERCATEGORY varchar(50) DEFAULT NULL COMMENT 'Like Home, Commercial etc..',
  USERIDENTIFICATIONNO varchar(50) DEFAULT NULL COMMENT 'A user identification like the SSN number or a passport number',
  MOBILE varchar(30) DEFAULT NULL COMMENT 'Users mobile number',
  SECURITYQUESTION varchar(150) DEFAULT NULL COMMENT 'Security question of the user.',
  SECURITYANSWER varchar(150) DEFAULT NULL COMMENT 'Security answer of the user.',
  FAXHOME varchar(50) DEFAULT NULL COMMENT 'Home Fax number of the user',
  SALUTATION varchar(20) DEFAULT NULL COMMENT 'Title of the user - Mr. Mrs. Ms, Eng etc.. Configurable',
  DATEOFBIRTH datetime DEFAULT NULL COMMENT 'Date of Birth of User',
  USERFIELDSUPDATEFOR varchar(1000) DEFAULT NULL COMMENT 'contain Fields of Users for update, Not in use',
  LASTSELFCARELOGIN datetime DEFAULT NULL COMMENT 'Last login of user from selfcare',
  PAYMENTRESPONSIBLE int(11) NOT NULL DEFAULT '1' COMMENT 'A flag indicating if user will pay himself for the generated invoice or invoice will be transferred to his MBR',
  LASTRENEWALDATE datetime DEFAULT NULL COMMENT 'Date on which last auto/manual  renewal or switch happened',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE3 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE4 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE5 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  INVOICEPREFERENCE smallint(6) DEFAULT '0' COMMENT 'Invoice mode for the subscriber',
  PRIMARY KEY (HISTORYDATE,USERINDEX),
  KEY FIRSTNAME_HISTORY_IDX (FIRSTNAME),
  KEY LASTNAME_HISTORY_IDX (LASTNAME),
  KEY PHONEHOME_HISTORY_IDX (PHONEHOME),
  KEY DSLSUBNO_HISTORY_IDX (CUSTOMINFO4),
  KEY ACCOUNTNO_HISTORY_IDX (CUSTOMINFO1),
  KEY STCID_HISTORY_IDX (CUSTOMINFO2),
  KEY ICMSNO_HISTORY_IDX (CUSTOMINFO3),
  KEY CUSTOMERTYPE_HISTORY_IDX (USERCATEGORY),
  KEY MOBILE_HISTORY_IDX (MOBILE),
  KEY USERDETAILSHISTORY_EMAIL_IDX (EMAIL)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all the details of a user deleted from the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userdocuments (
  DOCUMENTINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the document',
  DOCUMENT varchar(150) DEFAULT NULL COMMENT 'Document name',
  DOCUMENTTYPE varchar(150) DEFAULT NULL COMMENT 'Type of document',
  VERIFIEDBY varchar(150) DEFAULT NULL COMMENT 'Name of user who verified the document',
  VERIFICATIONSTATUS varchar(150) DEFAULT NULL COMMENT 'Status of verification',
  DESCRIPTION varchar(250) DEFAULT NULL COMMENT 'Description of document',
  SUBSCRIBERINDEX bigint(20) DEFAULT NULL COMMENT 'User index',
  FILEPATH varchar(150) DEFAULT NULL COMMENT 'FILEPATH',
  CONTENTTYPE varchar(150) DEFAULT NULL COMMENT 'Type of content',
  CONTENTLENGTH bigint(20) DEFAULT NULL COMMENT 'Length of content',
  FILENAME varchar(150) DEFAULT NULL COMMENT 'Name of file',
  CREATEDDATE datetime DEFAULT NULL COMMENT 'Date when document was created',
  LASTMODIFIEDDATE datetime DEFAULT NULL COMMENT 'date when document was last modified',
  CREATEDBY bigint(20) DEFAULT NULL COMMENT 'Name of person who created the document',
  LASTUPDATEDBY bigint(20) DEFAULT NULL COMMENT 'Document was last updated by',
  isAffiliateDocument tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (DOCUMENTINDEX),
  KEY SUBSCRIBERINDEX_IDX (SUBSCRIBERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains the info related to user documents';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE usergroupextended (
  USERGROUPID bigint(20) NOT NULL COMMENT 'User group ID',
  EMAIL varchar(150) DEFAULT NULL COMMENT 'email',
  UNIQUE KEY USERGROUPID_UNIQUE (USERGROUPID)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table stores the user group emails';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE usergroupowner (
  USERGROUPOWNERINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of user group',
  USERGROUPID bigint(20) DEFAULT NULL COMMENT 'User group ID',
  USERID bigint(20) DEFAULT NULL COMMENT 'owner',
  PRIMARY KEY (USERGROUPOWNERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='this table specifies the owner of the user group';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE useroperationlock (
  userIndex bigint(20) NOT NULL COMMENT 'UserIndex to lock on performing concurrent operations.',
  PRIMARY KEY (userIndex),
  CONSTRAINT FK_UserOperationLock_UsersIndex FOREIGN KEY (userIndex) REFERENCES users (USERINDEX) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='User Locking Service table';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE userpromotion (
  USERPROMOTIONINDEX int(11) NOT NULL AUTO_INCREMENT COMMENT 'Index of the user promotions',
  USERINDEX bigint(20) DEFAULT NULL COMMENT 'Index of the user who qualified',
  PROMOTIONALOFFERINDEX int(11) DEFAULT NULL COMMENT 'Index of the promotional offer',
  PRIORITY int(11) NOT NULL DEFAULT '0' COMMENT 'Priority of the offer',
  PURCHASED int(11) NOT NULL DEFAULT '0' COMMENT 'Whether or not the user purchased the offer',
  PROMOTIONOFFEREDDATE datetime NOT NULL COMMENT 'The date on which the offer was made',
  PRIMARY KEY (USERPROMOTIONINDEX),
  KEY PromotionalOfferIndex_idx (PROMOTIONALOFFERINDEX),
  KEY Userindexpromo_idx (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' This table is part of the Segmented Offers feature. This table holds the qualified user promotions when the batch process is run. The table is initialized before the next run. Before initialization, the offers are move to the history table.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE users (
  USERINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Index of the user.',
  USERID varchar(253) NOT NULL COMMENT 'Unique identifier for the user.',
  PASSWORD varchar(129) DEFAULT NULL COMMENT 'Password of the user. ',
  STARTDATE datetime DEFAULT NULL COMMENT 'Users Start Date.',
  EXPIRYDATE datetime DEFAULT NULL COMMENT 'User expiry date.',
  SUSPENDDATE datetime DEFAULT NULL COMMENT 'Date of suspension of this user.',
  USERACTIVE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Current status of the user.',
  REFERRALDISCOUNTPROCESSED smallint(6) NOT NULL DEFAULT '0' COMMENT '1 if referral discount has been processed for that user.',
  BILLINGPOLICYINDEX int(11) DEFAULT '0' COMMENT 'Index of the account type used by this user.',
  USERPAYMENTBALANCE double(11,4) DEFAULT '0.0000' COMMENT 'Total amount of money the user has in his account or owes the service provider.',
  LOCKOUT smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, User Lockout is enabled.',
  LOCKOUTTIME datetime DEFAULT NULL COMMENT 'The Lockout Duration in minutes.',
  LOCKOUTCOUNT smallint(6) DEFAULT '0' COMMENT 'The number of rejects needed for user to get Lockout.',
  GRACEPERIODEXPIRATION datetime DEFAULT NULL COMMENT 'This date specifies when the User account will expire if it has debts exceeding the Max Debt settings in the Account Type it belongs to.',
  GRACEPERIODDAYS smallint(6) DEFAULT '0' COMMENT 'The number of days after a rejected/pending payment, a customer is allowed to stay active.',
  REFERRALCOUNT int(11) DEFAULT NULL COMMENT 'Count of the users referred by this user.',
  REFERREDBYUSERINDEX int(11) DEFAULT NULL COMMENT 'Index of the user that this user was referred by.',
  BILLINGCYCLE int(11) NOT NULL DEFAULT '0' COMMENT 'The count of the billing cycle that the user is in currently.',
  PLANINDEX int(11) NOT NULL COMMENT 'Index of the plan used by the user.',
  DEPOSITPAID double DEFAULT '0' COMMENT 'The deposit paid by the user.',
  OLDPLANINDEX int(11) DEFAULT '0' COMMENT 'Index of the plan that was used by the user in case he was switched.',
  PASSWORDENCRYPTIONMETHOD int(11) DEFAULT '0' COMMENT 'Algorithm used to encrypt the password. The list is defined as a KVP in rbs conf. The key is stored here',
  USERTOKENS varchar(1024) DEFAULT NULL,
  ENABLESELFCARE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Flag to allow selfcare access to the user. If set to 1, user can login to self care. ',
  FORCECHANGEPASSWORD smallint(6) NOT NULL DEFAULT '0' COMMENT 'Flag to force the user to change the password on the next logon to selfcare',
  SUSPENSIONENDDATE datetime DEFAULT NULL COMMENT 'The date on which the user unfreezed account',
  HOTLINESTATUS int(11) DEFAULT '0' COMMENT 'A binary value to indicate that the user has to be re-directed to a notification portal to inform him about payment over dues or volume usage. There can be different hotline status and the message/notification will be based on the status value. ',
  BARRINGSTATUS smallint(6) NOT NULL DEFAULT '0' COMMENT 'Flag to indicate if the users service is blocked or unblocked by AAA. The blocking can be due to failed login attempts or exceeding max allowed sessions. ',
  BALANCETRIGGERTHRESHOLDSDN varchar(1024) DEFAULT NULL COMMENT 'A comma separated list of KVPs in the format <bytes>=<EventName>. When the remaining volume in the bank is equal to or less than the specified bytes, AAA raises the configured Event notification',
  CUSTOMFIELD1 varchar(128) DEFAULT NULL COMMENT 'PRIMARYPRICEPLAN  Redkee field',
  CUSTOMFIELD2 varchar(128) DEFAULT NULL COMMENT 'DEALERCODE  field',
  CUSTOMFIELD3 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD4 varchar(128) DEFAULT NULL COMMENT 'Disruptive Flag. Called as WatchedUserStatus in Alepo SE',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMNUMFIELD1 double(11,4) DEFAULT NULL COMMENT 'Max attempt for failures',
  CUSTOMNUMFIELD2 double(11,4) DEFAULT NULL COMMENT 'CREDITLIMIT  field',
  CUSTOMNUMFIELD3 double(11,4) DEFAULT NULL COMMENT 'DEPOSIT  field',
  CUSTOMNUMFIELD4 double(11,4) DEFAULT NULL COMMENT 'Value contains 0 or 1 and if delete from CAI is failure then flag is set to 1 so that next time delete command is not send to CAI.',
  CUSTOMNUMFIELD5 double(11,4) DEFAULT NULL COMMENT 'Generic number field for project specific implementation',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'When any updates happen to the user profile, this field is updated',
  LASTLOGINTIME datetime DEFAULT NULL COMMENT 'Last login time of user',
  FIRSTLOGON datetime DEFAULT NULL COMMENT 'FIRSTLOGON DATE',
  CUSTOMFIELD6 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD7 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD8 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD9 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD10 varchar(256) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  RATINGTOKENS varchar(1024) DEFAULT NULL,
  DISCOUNTPOLICYINDEX varchar(250) DEFAULT NULL COMMENT 'The Index of the Discount Policy that will be applied to all invoices generated for users in this Account Type.',
  AccountStatus smallint(6) DEFAULT '0' COMMENT 'The status of user account',
  AccountStatusDate datetime DEFAULT NULL COMMENT 'The date of user account',
  FIRSTACTIVATIONDATE datetime DEFAULT NULL COMMENT 'The date when user was first time activated',
  Location varchar(445) DEFAULT NULL COMMENT 'Location of the user',
  prorateCoefficient decimal(10,6) DEFAULT '1.000000' COMMENT 'Value store by the Billing when prorate first period is true in accounttype i.e billing policy associate with users',
  paymentType int(11) DEFAULT '0' COMMENT 'PAYMENT TYPE FOR DIRECT DEBIT. 0 FOR MANUAL AND 1 FOR DIRECT DEBIT',
  MAXDEBT bigint(11) DEFAULT '0' COMMENT 'The default value of debt a customer may accumulate. This default value is associated with billing policy',
  LOCKOUTREASON varchar(512) DEFAULT NULL COMMENT 'Reason of the lockout',
  CONTRACTINDEX int(11) DEFAULT '0' COMMENT 'Contract index which is associated with plan',
  PURCHASECONTRACTDATE datetime DEFAULT NULL COMMENT 'Contract purchase date',
  DunningActionStatus int(11) DEFAULT '0' COMMENT 'A binary value to indicate whether subscriber will be movied to dunning or not',
  PRIMARY KEY (USERINDEX),
  UNIQUE KEY UQ_USERS_LOGIN (USERID),
  KEY USERS_ACCOUNTSTATUS (AccountStatus),
  KEY SuspendDate_idx (SUSPENDDATE),
  KEY STARTDATE_IDX (STARTDATE),
  KEY EXPIRYDATE_IDX (EXPIRYDATE),
  KEY PLAN_IDX (PLANINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT=' Maintains all the details of a user present in the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE usershistory (
  HISTORYDATE datetime NOT NULL DEFAULT '0000-00-00 00:00:00',
  USERINDEX bigint(20) NOT NULL DEFAULT '0' COMMENT 'Index of the user.',
  USERID varchar(253) NOT NULL COMMENT 'Unique identifier for the user.',
  PASSWORD varchar(129) DEFAULT NULL COMMENT 'Password of the user. ',
  STARTDATE datetime DEFAULT NULL COMMENT 'Users Start Date.',
  EXPIRYDATE datetime DEFAULT NULL COMMENT 'User expiry date.',
  SUSPENDDATE datetime DEFAULT NULL COMMENT 'Date of suspension of this user.',
  USERACTIVE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Current status of the user.',
  REFERRALDISCOUNTPROCESSED smallint(6) NOT NULL DEFAULT '0' COMMENT '1 if referral discount has been processed for that user.',
  BILLINGPOLICYINDEX int(11) DEFAULT '0' COMMENT 'Index of the account type used by this user.',
  USERPAYMENTBALANCE double DEFAULT '0' COMMENT 'Total amount of money the user has in his account or owes the service provider.',
  LOCKOUT smallint(6) NOT NULL DEFAULT '0' COMMENT 'If set to 1, User Lockout is enabled.',
  LOCKOUTTIME datetime DEFAULT NULL COMMENT 'The Lockout Duration in minutes.',
  LOCKOUTCOUNT smallint(6) DEFAULT '0' COMMENT 'The number of rejects needed for user to get Lockout.',
  GRACEPERIODEXPIRATION datetime DEFAULT NULL COMMENT 'This date specifies when the User account will expire if it has debts exceeding the Max Debt settings in the Account Type it belongs to.',
  GRACEPERIODDAYS smallint(6) DEFAULT '0' COMMENT 'The number of days after a rejected/pending payment, a customer is allowed to stay active.',
  REFERRALCOUNT int(11) DEFAULT NULL COMMENT 'Count of the users referred by this user.',
  REFERREDBYUSERINDEX int(11) DEFAULT NULL COMMENT 'Index of the user that this user was referred by.',
  BILLINGCYCLE int(11) NOT NULL DEFAULT '0' COMMENT 'The count of the billing cycle that the user is in currently.',
  PLANINDEX int(11) NOT NULL COMMENT 'Index of the plan used by the user.',
  DEPOSITPAID double DEFAULT '0' COMMENT 'The deposit paid by the user.',
  OLDPLANINDEX int(11) DEFAULT '0' COMMENT 'Index of the plan that was used by the user in case he was switched.',
  PASSWORDENCRYPTIONMETHOD int(11) DEFAULT '0' COMMENT 'Algorithm used to encrypt the password. The list is defined as a KVP in rbs conf. The key is stored here',
  USERTOKENS varchar(200) DEFAULT NULL COMMENT 'Comma separated list of tokens acquired while purchasing services',
  ENABLESELFCARE smallint(6) NOT NULL DEFAULT '1' COMMENT 'Flag to allow selfcare access to the user. If set to 1, user can login to self care. ',
  FORCECHANGEPASSWORD smallint(6) NOT NULL DEFAULT '0' COMMENT 'Flag to force the user to change the password on the next logon to selfcare',
  SUSPENSIONENDDATE datetime DEFAULT NULL COMMENT 'The date on which the user unfreezed account',
  HOTLINESTATUS int(11) DEFAULT '0' COMMENT 'A binary value to indicate that the user has to be re-directed to a notification portal to inform him about payment over dues or volume usage. There can be different hotline status and the message/notification will be based on the status value. ',
  BARRINGSTATUS smallint(6) NOT NULL DEFAULT '0' COMMENT 'Flag to indicate if the users service is blocked or unblocked by AAA. The blocking can be due to failed login attempts or exceedeing max allowed sessions. ',
  BALANCETRIGGERTHRESHOLDSDN varchar(1024) DEFAULT NULL COMMENT 'A comma separated list of KVPs in the format <bytes>=<EventName>. When the remaining volume in the bank is equal to or less than the specified bytes, AAA raises the configured Event notification',
  CUSTOMFIELD1 varchar(128) DEFAULT NULL COMMENT 'PRIMARYPRICEPLAN  Redkee field',
  CUSTOMFIELD2 varchar(128) DEFAULT NULL COMMENT 'DEALERCODE  field',
  CUSTOMFIELD3 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD4 varchar(128) DEFAULT NULL COMMENT 'Disruptive Flag. Called as WatchedUserStatus in Alepo SE',
  CUSTOMFIELD5 varchar(256) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMNUMFIELD1 double DEFAULT NULL COMMENT 'Max attempt for failures',
  CUSTOMNUMFIELD2 double DEFAULT NULL COMMENT 'CREDITLIMIT  field',
  CUSTOMNUMFIELD3 double DEFAULT NULL COMMENT 'DEPOSIT  field',
  CUSTOMNUMFIELD4 double DEFAULT NULL COMMENT 'Value contains 0 or 1 and if delete from CAI is failure then flag is set to 1 so that next time delete command is not send to CAI.',
  CUSTOMNUMFIELD5 double DEFAULT NULL COMMENT 'Generic number field for project specific implementation',
  LASTMODIFY datetime DEFAULT NULL COMMENT 'When any updates happen to the user profile, this field is updated',
  LASTLOGINTIME datetime DEFAULT NULL COMMENT 'Last login time of user',
  FIRSTLOGON datetime DEFAULT NULL COMMENT 'FIRSTLOGON DATE',
  CUSTOMFIELD6 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD7 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD8 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD9 varchar(128) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMFIELD10 varchar(256) DEFAULT NULL COMMENT 'Generic custom field for project specific implementation',
  CUSTOMDATE1 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  CUSTOMDATE2 datetime DEFAULT NULL COMMENT 'Generic Date field for project specific implementation',
  RATINGTOKENS varchar(512) DEFAULT NULL COMMENT 'Comma separated string of multiple tokens. Each token is a KVP.',
  DISCOUNTPOLICYINDEX varchar(250) DEFAULT NULL COMMENT 'The Index of the Discount Policy that will be applied to all invoices generated for users in this Account Type.',
  AccountStatus smallint(6) DEFAULT '0' COMMENT 'The status of user account',
  AccountStatusDate datetime DEFAULT NULL COMMENT 'The date of user account',
  FIRSTACTIVATIONDATE datetime DEFAULT NULL COMMENT 'The date when user was first time activated',
  Location varchar(445) DEFAULT NULL COMMENT 'Location of the user',
  prorateCoefficient decimal(10,6) DEFAULT '1.000000' COMMENT 'Value store by the Billing when prorate first period is true in accounttype i.e billing policy associate with users',
  paymentType int(11) DEFAULT '0' COMMENT 'PAYMENT TYPE FOR DIRECT DEBIT. 0 FOR MANUAL AND 1 FOR DIRECT DEBIT',
  MAXDEBT bigint(11) DEFAULT '0' COMMENT 'The default value of debt a customer may accumulate. This default value is associated with billing policy',
  LOCKOUTREASON varchar(512) DEFAULT NULL COMMENT 'Reason of the lockout',
  CONTRACTINDEX int(11) DEFAULT '0' COMMENT 'Contract index which is associated with plan',
  PURCHASECONTRACTDATE datetime DEFAULT NULL COMMENT 'Contract purchase date',
  DunningActionStatus int(11) DEFAULT NULL,
  PRIMARY KEY (HISTORYDATE,USERINDEX),
  KEY HISTORYDATE_IDX (HISTORYDATE),
  KEY USERINDEXHIS_IDX (USERINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all the details of a user deleted from the system.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE webpaymentlogs (
  paymentLogIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  gatewayIndex bigint(20) NOT NULL COMMENT 'gatewayIndex foreign key',
  version bigint(20) NOT NULL COMMENT 'version concurrency control',
  userindex bigint(20) NOT NULL COMMENT 'userindex',
  amount double DEFAULT NULL COMMENT 'amount',
  retryCount int(5) DEFAULT NULL COMMENT 'Retry Count',
  paymentStatus int(5) DEFAULT NULL COMMENT 'Payment status',
  paymentDate datetime DEFAULT NULL COMMENT 'Date of payment',
  lastProcessingDate datetime DEFAULT NULL COMMENT 'Last processing Date',
  paymentGatewayCode varchar(100) DEFAULT NULL COMMENT 'Gateway response code',
  paymentGatewayMessage varchar(500) DEFAULT NULL COMMENT 'Gateway Response Message',
  postAmountStatusCode varchar(100) DEFAULT NULL COMMENT 'Post processing status code',
  postAmountMessage varchar(500) DEFAULT NULL COMMENT 'Post processing Message',
  failureReason varchar(500) DEFAULT NULL COMMENT 'Failure reason',
  txn_ref varchar(250) DEFAULT NULL COMMENT 'Transaction reference',
  userIpAddress varchar(100) DEFAULT NULL COMMENT 'User IP address',
  transactionFee double DEFAULT '0' COMMENT 'The Transaction fee for processing online Payment ',
  invoiceNumber varchar(45) DEFAULT NULL COMMENT 'Invoice number i.e Bill index number ',
  PRIMARY KEY (paymentLogIndex),
  KEY WebPaymentLogs_txn_ref (txn_ref),
  KEY WebPaymentLogs_lastProcessingDate (lastProcessingDate),
  KEY WebPaymentLogs_paymentDate (paymentDate),
  KEY WebPaymentLogs_userindex (userindex),
  KEY WebPaymentLogs_paymentStatus (paymentStatus)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains list of Web Payments.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE webpaymentrequestparams (
  paymentLogIndex bigint(20) NOT NULL COMMENT 'primary key',
  parameterIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'foreign key',
  parameterName varchar(255) DEFAULT NULL COMMENT 'Parameter Name',
  parameterValue text COMMENT 'Parameter Value',
  PRIMARY KEY (parameterIndex),
  KEY FK_WebPaymentRequestParams (paymentLogIndex),
  CONSTRAINT FK_WebPaymentRequestParams FOREIGN KEY (paymentLogIndex) REFERENCES webpaymentlogs (paymentLogIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains list of Requests received for Web Payment';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE webpaymentresponseparams (
  paymentLogIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  parameterIndex bigint(20) NOT NULL COMMENT 'foreign key',
  parameterName varchar(255) DEFAULT NULL COMMENT 'Parameter Name',
  parameterValue text COMMENT 'Parameter Value',
  PRIMARY KEY (parameterIndex),
  KEY FK_WebPaymentResponseParams (paymentLogIndex),
  CONSTRAINT FK_WebPaymentResponseParams FOREIGN KEY (paymentLogIndex) REFERENCES webpaymentlogs (paymentLogIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains list of Responses received from Web Payment';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE webpaymentretryresponse (
  responseLogIndex bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'primary key',
  paymentLogIndex bigint(20) NOT NULL COMMENT 'foreign key',
  responseString text COMMENT 'response String',
  processingDate datetime DEFAULT NULL COMMENT 'processing Date',
  PRIMARY KEY (responseLogIndex),
  KEY WebPaymentRetryResponse_processingDate (processingDate),
  KEY FK_WebPaymentRetryResponse (paymentLogIndex),
  CONSTRAINT FK_WebPaymentRetryResponse FOREIGN KEY (paymentLogIndex) REFERENCES webpaymentlogs (paymentLogIndex) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintains count of Web payment tries for particular request';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE zoneratenames (
  ZONERATEID int(11) NOT NULL AUTO_INCREMENT COMMENT 'The Zone Rate ID in table.',
  ZONERATENAME varchar(20) NOT NULL COMMENT 'The Name of Zone Rate',
  ZONERATEDESCRIPTION varchar(255) DEFAULT NULL COMMENT 'The Description of Zone Rate.',
  ISROUTE smallint(6) DEFAULT '0' COMMENT 'Not in use',
  AFFILIATEINDEX int(11) DEFAULT NULL COMMENT 'Index of the affiliate associated with the Call Rate.',
  PRIMARY KEY (ZONERATEID),
  UNIQUE KEY UQ_ZONERATE_NAME (ZONERATENAME)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all configurations related to Call Rates.';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE zonerates (
  ZONERATEID int(11) NOT NULL COMMENT 'ID of the Call Rate.',
  NUMBERPREFIX varchar(50) NOT NULL COMMENT 'The actual dialed number prefix that has to be charged.',
  CONNECTFEE double DEFAULT NULL COMMENT 'The connection fee to be charged for calls made with the number prefix in this record.',
  FIRSTUNITSEC int(18) NOT NULL COMMENT 'The length, in seconds, of the first unit to be rated.',
  NEXTUNITSEC int(18) NOT NULL COMMENT 'The length, in seconds, of each subsequent unit to be rated. A user will be charged for the full unit if entering into it.',
  PERMINFEEFIRSTUNIT double DEFAULT NULL COMMENT 'Charges for the first unit.',
  PERMINFEENEXTUNIT double DEFAULT NULL COMMENT 'Charges for the subsequent units.',
  COUNTRYCODE char(2) DEFAULT NULL COMMENT 'Code of the country to which the prefix refers.',
  AREA varchar(52) DEFAULT NULL COMMENT 'Area (state, province or city) to which the prefix refers',
  ROUTEHINTS varchar(250) DEFAULT NULL COMMENT 'Route hints in case of suppliers.',
  DESTINATIONBANKS varchar(255) DEFAULT NULL COMMENT 'The destination of the banks',
  BLOCKNUMBERPREFIX smallint(6) DEFAULT '0' COMMENT 'The number prefix of the call to be blocked.',
  TIMEBILLINGMETAGROUPINDEX int(11) DEFAULT NULL COMMENT 'Index of the tiered tariff associated with this Call Rate.',
  PRIMARY KEY (ZONERATEID,NUMBERPREFIX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='Maintains all call rates per Number Prefix (Destination Prefix).';
/*!40101 SET character_set_client = @saved_cs_client */;
set FOREIGN_KEY_CHECKS = 1;