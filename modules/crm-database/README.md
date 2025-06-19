# Database Module

![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)
![Java](https://img.shields.io/badge/Java-11-orange.svg)
![Liquibase](https://img.shields.io/badge/Liquibase-4.x-green.svg)

**Module Type:** Database Schema & Migrations

## Overview

The Database module is the foundational data layer for the Alepo Service Enabler (ASE) Telecom CRM application. It manages the complete database schema, migrations, and initial data setup for a comprehensive telecommunications customer relationship management system built on Liferay 7.4.

This module covers critical business domains including:
- **Subscriber Management**: Customer profiles, authentication, and lifecycle management
- **Service Provisioning**: Service subscriptions, transactions, and activations
- **Billing & Financial**: Billing policies, transactions, payment processing, and invoice generation
- **Product Catalog**: Plans, services, tariffs, and pricing configurations
- **Accounting & Rating**: Usage tracking, CDR processing, and real-time rating
- **Network Integration**: RADIUS accounting, diameter sessions, and network element configurations
- **Affiliate Management**: Reseller hierarchies, commissions, and partner relationships

The database schema is designed to support multi-tenancy, high-volume transaction processing, and complex telecommunications business rules while maintaining data integrity and performance at scale.

## Key Data Domains

### Core Customer Data
- **Subscriber Information**: User profiles, credentials, contact details, and account status
- **Service Subscriptions**: Active services, add-ons, and subscription lifecycle
- **Account Balances**: Prepaid balances, credit limits, and financial transactions

### Billing & Revenue
- **Billing Transactions**: Charges, adjustments, payments, and refunds
- **Invoice Management**: Bill generation, sections, and payment history
- **Payment Processing**: Gateway configurations and transaction logs

### Network & Usage
- **Session Management**: RADIUS accounting logs, session details, and usage metrics
- **CDR Processing**: Call detail records, mediation, and rating results
- **Network Elements**: NAS configurations, access points, and service zones

### Product & Pricing
- **Service Catalog**: Plans, products, tariffs, and promotional offers
- **Pricing Rules**: Rate tables, zone definitions, and discount configurations
- **Bundle Management**: Package definitions and component relationships

## Architecture & Components

### Database Management Strategy

The ASE database module employs a versioned migration strategy using Liquibase, ensuring:
- **Version Control**: All schema changes are tracked and versioned
- **Environment Independence**: Same migrations work across development, staging, and production
- **Rollback Capability**: Every change includes rollback instructions
- **Audit Trail**: Complete history of all database modifications

### The Role of Liquibase

Liquibase serves as the database change management system, providing:
- **Declarative Schema Management**: XML-based changeset definitions
- **Database Abstraction**: Support for multiple database vendors (primarily MySQL/MariaDB)
- **Precondition Validation**: Ensures changes are applied only when safe
- **Tag-based Releases**: Version tagging for release management

### Changelog Structure

The migration files follow a hierarchical organization:

```
MySQL/
├── MySqlRandD.xml                 # Master changelog file
├── MySql.sql                      # Base schema creation
├── Triggers.xml                   # Database triggers
├── SEED_DATA.sql                  # Initial data population
├── MySqlPatch.xml                 # Feature-specific patches
├── MySqlPartitioning.xml          # Table partitioning definitions
├── MySqlPatchBilling.xml          # Billing-specific enhancements
└── UPGRADE_PATCH_FOR_12.0.0.xml   # New changesets go here

```

## Database Schema Details

### Subscriber Management Tables

#### **users** - Core Subscriber Information
Stores fundamental subscriber account data including credentials and lifecycle dates.
- **USERINDEX**: Primary key, auto-incrementing subscriber identifier
- **USERID**: Unique business identifier (username/account number)
- **PASSWORD**: Encrypted authentication credential
- **STATE**: Account status (0=Active, 5=Inactive, 6=Expired, etc.)
- **MSISDN**: Mobile number in E.164 format
- **EMAIL**: Primary contact email address

#### **userdetails** - Extended Subscriber Profile
Contains detailed subscriber information and preferences.
- **FIRSTNAME/LASTNAME**: Subscriber name components
- **ADDRESS/CITY/COUNTRY**: Physical location details
- **NATIONALID**: Government-issued identification
- **CREDITLIMIT**: Maximum allowed credit for postpaid accounts

### Service Management Tables

#### **servicestransactions** - Active Service Subscriptions
Tracks all active and historical service subscriptions for subscribers.
- **SERVICETRANSACTIONINDEX**: Unique transaction identifier
- **USERINDEX**: Foreign key to subscriber
- **SERVICEINDEX**: Reference to service catalog
- **STARTDATE/EXPIRYDATE**: Service validity period
- **STATE**: Service status (1=Active, 3=Suspended, 6=Expired)

#### **bankinstances** - Prepaid Balance Management
Manages multiple balance buckets for prepaid accounts.
- **BANKINDEX**: Unique balance identifier
- **USERINDEX**: Subscriber reference
- **BANKTYPEINDEX**: Type of balance (main, bonus, promotional)
- **BALANCE**: Current available balance
- **EXPIRY**: Balance expiration date

### Billing & Financial Tables

#### **billingtransactions** - Financial Transaction Log
Records all monetary transactions affecting subscriber accounts.
- **BILLINGTRANSACTIONINDEX**: Transaction identifier
- **USERINDEX**: Affected subscriber
- **CHARGE**: Transaction amount
- **TRANSACTIONTYPE**: Type of transaction (payment, charge, adjustment)
- **POLICYNAME**: Applied billing policy

#### **billssections** - Invoice Line Items
Stores itemized charges for invoice generation.
- **BILLSECTIONINDEX**: Line item identifier
- **BILLINDEX**: Parent invoice reference
- **CHARGE**: Line item amount
- **SERVICENAME**: Description of charged service

### Network Integration Tables

#### **accountinglog** - RADIUS Accounting Records
Captures all network session data from RADIUS servers. This table uses time-based partitioning for performance.
- **ALEPOEDRID**: Unique event data record identifier
- **USERID**: Authenticated user identifier
- **ACCTSESSIONID**: RADIUS session identifier
- **ACCTINPUTOCTETS/ACCTOUTPUTOCTETS**: Data usage metrics
- **ACCTTIMEMARK**: Partition key based on session time

## Liquibase Migration Management

### The Master Changelog

The `MySqlRandD.xml` file serves as the master changelog, orchestrating all database changes:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<databaseChangeLog xmlns="http://www.liquibase.org/xml/ns/dbchangelog">
    <include file="MySql.sql" relativeToChangelogFile="true"/> 
    <changeSet author='Liquibase' id='10.4-base-mysql'>
        <tagDatabase tag='10.4-base-mysql' />
    </changeSet>
    <include file="Triggers.xml" relativeToChangelogFile="true"/>
    <include file="SEED_DATA.sql" relativeToChangelogFile="true"/>
    <include file="MySqlPatch.xml" relativeToChangelogFile="true"/>
    <include file="UPGRADE_PATCH_FOR_12.0.0.xml" relativeToChangelogFile="true"/>
</databaseChangeLog>
```

### Creating Changesets

To add a new schema change:

1. **Create a new changeset in the UPGRADE_PATCH_FOR_12.0.0.xml file**:

```xml
<changeSet author='john.doe' id='14Jun2025_10:30:00'>
    <comment>SER-12345 : Adding email verification flag to users table</comment>
    <sql>
        <![CDATA[
            ALTER TABLE users ADD COLUMN EmailVerified TINYINT(1) DEFAULT 0 
            COMMENT 'Email verification status';
        ]]>
    </sql>
    <rollback>
        <sql>
            <![CDATA[
                ALTER TABLE users DROP COLUMN EmailVerified;
            ]]>
        </sql>
    </rollback>
</changeSet>
<changeSet author='john.doe' id='14Jun2025_10:30:00_tag'>
    <tagDatabase tag='12.3.4_14Jun2025_10:30:00' />
</changeSet>
```

2. **Ensure proper formatting**:
   - Use `author='firstname.lastname'` format
   - Set `id` as `DDMmmYYYY_HH:MM:SS`
   - Include JIRA ticket in comment
   - Wrap SQL in CDATA blocks
   - Always provide rollback logic

### Best Practices

- **Use Preconditions**: Verify state before applying changes
- **Atomic Changes**: One logical change per changeset
- **Meaningful Comments**: Include JIRA ticket and description
- **Test Rollbacks**: Ensure rollback logic is correct
- **Avoid Raw SQL**: Use Liquibase refactoring tags when possible

## Initial Data Setup

The database is populated with essential configuration and reference data through `SEED_DATA.sql`. This includes:

### System Configurations
```sql
INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, CONFIGGROUP) 
VALUES ('EnableAutoProvisioning', 'true', 'text', 'Provisioning');
```

### SQL Query Templates
```sql
INSERT INTO sqlquery (QUERYID, SQLQUERY, DATABASETYPE) 
VALUES ('USER.SEARCH', 'SELECT * FROM users WHERE userid LIKE ?', 'ALL');
```

### Portal Field Permissions
```sql
INSERT INTO portletfieldstable (PORTLETNAME, CONTROLLNAME, CONTROLLTYPE) 
VALUES ('subscriber_WAR_subscribermanagement', 'SUBSCRIBER_firstName', 'text');
```

## Working with the Database: Development Guidelines

### Applying Migrations

To apply database migrations in your local environment:

```bash
cd modules/database/MySQL
java -jar liquibase.jar --changeLogFile=MySqlRandD.xml update
```

### Example: Adding a New Column

To add a `LastLoginDate` column to the `users` table:

1. **Create the changeset** in `UPGRADE_PATCH_FOR_12.0.0.xml`:
```xml
<changeSet author='jane.smith' id='15Jun2025_14:20:00'>
    <comment>SER-12346 : Track user last login timestamp</comment>
    <sql>
        <![CDATA[
            ALTER TABLE users ADD COLUMN LastLoginDate DATETIME DEFAULT NULL 
            COMMENT 'Timestamp of last successful login';
        ]]>
    </sql>
    <rollback>
        <sql>
            <![CDATA[
                ALTER TABLE users DROP COLUMN LastLoginDate;
            ]]>
        </sql>
    </rollback>
</changeSet>
<changeSet author='jane.smith' id='15Jun2025_14:20:00_tag'>
    <tagDatabase tag='12.3.5_15Jun2025_14:20:00' />
</changeSet>
```

2. **Run the migration**:
```bash
java -jar liquibase.jar --changeLogFile=MySqlRandD.xml update
```

### Rolling Back Changes

To rollback to a specific tag:
```bash
java -jar liquibase.jar --changeLogFile=MySqlRandD.xml rollback 12.3.4_14Jun2025_10:30:00
```

## Dependencies

### Database Driver
- **MariaDB Java Client**: `mariadb-java-client-2.2.5.jar`
- Supports both MySQL and MariaDB databases

### Liquibase Core
- **Liquibase JAR**: Included in the module for standalone execution
- Version compatible with changelog format 2.0

### Module Dependencies
- Database schema supports all ASE modules
- No compile-time dependencies on other modules
- Runtime integration through JDBC connections

## Configuration

Database connection properties are configured in the Liferay environment:

### Portal Extension Properties
Location: `$LIFERAY_HOME/portal-ext.properties`

```properties
# Database Configuration
jdbc.default.driverClassName=org.mariadb.jdbc.Driver
jdbc.default.url=jdbc:mariadb://localhost:3306/alepo_ase?useUnicode=true&characterEncoding=UTF-8&useFastDateParsing=false
jdbc.default.username=aseuser
jdbc.default.password=asepassword

# Connection Pool Settings
jdbc.default.maxPoolSize=100
jdbc.default.minPoolSize=10
```

### Liquibase Properties
For standalone migrations: `MySQL/liquibase.properties`
```properties
driver:org.mariadb.jdbc.Driver
classpath:mariadb-java-client-2.2.5.jar
changeLogFile:MySqlRandD.xml
url:jdbc:mariadb://<DB_HOST_IP>/<DB_NAME>?createDatabaseIfNotExist=true
username:<DB_USERNAME>
password:<DB_PASSWORD>
```

The database module ensures data integrity and consistency across all ASE components, providing a robust foundation for the telecommunications CRM platform.