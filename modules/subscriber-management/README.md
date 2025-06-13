# Subscriber Management Module

![Java](https://img.shields.io/badge/Java-11-orange.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)
![Module Type](https://img.shields.io/badge/Module-Service%20Layer-green.svg)
![Version](https://img.shields.io/badge/Version-12.3.3-red.svg)
[![OSGi](https://img.shields.io/badge/OSGi-Bundle-green.svg)](https://osgi.org/)

## 1. Module Overview

The Subscriber Management Module is a core service layer component of the Alepo Service Enabler (ASE) platform, providing comprehensive subscriber lifecycle management, financial operations, service provisioning, and business workflow capabilities for telecommunications service providers. This service module implements a complete telecommunications CRM system that handles the full subscriber lifecycle from registration to termination. It manages subscriber profiles, service subscriptions, financial accounts, billing operations, and complex business workflows through a robust, multi-tenant architecture.

### 1.1 Problem Solved
The module addresses the complex requirements of telecommunications operators who need to:
- Manage diverse subscriber types and hierarchical relationships
- Handle multi-wallet allowances systems
- Track service subscriptions and provisioning across multiple products
- Support complex billing scenarios including prepaid, postpaid, and hybrid models
- Maintain comprehensive audit trails and compliance requirements
- Integrate with external systems through standardized APIs
- Multiple service subscriptions per customer
- Wallet-based prepaid balance management
- Service state transitions and provisioning
- Number portability between carriers
- Customer self-care and support operations

### 1.2 Business Domain
**Telecommunications Customer Relationship Management** with specialized focus on:
- **Subscriber Lifecycle Management**: Complete customer journey from acquisition to retention
- **Service & Product Management**: Telecommunications service provisioning and lifecycle
- **Financial & Billing Operations**: Multi-currency, multi-wallet billing systems
- **Audit & Compliance**: Comprehensive tracking for regulatory compliance
- **Operational Support**: Tools for customer service and support operations
- **Number Portability Operations**: Mobile number porting between carriers
- **Customer Support Operations**: Self-care, notifications, and document management

## 2. Module Features

### 2.1 Core Capabilities
- **Comprehensive Subscriber Management**: Complete profile management with hierarchical relationships
- **Multi-Wallet Financial System**: Support for multiple payment methods and balance types
- **Service Transaction Management**: Complex service provisioning and lifecycle management
- **Audit Trail System**: Complete transaction and change history tracking
- **Document Management**: KYC compliance and document verification workflows
- **Notification Framework**: Multi-channel communication capabilities
- **Reward Points System**: Customer loyalty and rewards management
- **Security Management**: Password policies, PIN management, and OTP support

### 2.2 Core Subscriber Management
- **Customer Registration & KYC**: Complete subscriber onboarding with document verification
- **Account State Management**: Active, suspended, blocked, expired state transitions
- **Hierarchical Relationships**: Parent-child account structures for family plans
- **Multi-tenant Support**: Company-isolated subscriber management

### 2.3 Service Provisioning & Billing
- **Service Lifecycle Management**: Service activation, modification, cancellation
- **Token-Based Access Control**: Dynamic service access validation
- **Multiple Billing Models**: Prepaid, postpaid, and hybrid billing support
- **Service End Date Calculations**: Complex validity and renewal logic

### 2.4 Financial Operations
- **Multi-Wallet Management**: Main wallet, allowance wallets, and promotional balances
- **Real-time Balance Validation**: Service usage authorization and overage handling
- **Credit Transfer Operations**: Balance sharing between subscribers
- **Financial Transaction Audit**: Comprehensive transaction history and audit trails

### 2.5 Advanced Features
- **Number Portability**: Port request management for mobile number transfers
- **Credit/Airtime Transfers**: Subscriber-to-subscriber transfer capabilities
- **Dunning Management**: Automated debt collection and payment reminders
- **QR Code Integration**: QR code generation for services and payments
- **eSIM Support**: SMDP integration for eSIM profile management
- **Bulk Operations**: Mass processing capabilities for notifications and operations
- **Testing Framework**: Built-in billing test target management

### 2.6 Telecommunications Features
- **Airtime Transfer**: Credit sharing between subscribers
- **SIM & Device Management**: Inventory association and lifecycle tracking

### 2.7 Customer Support & Security
- **OTP Management**: One-time password generation and validation
- **Password & PIN Security**: Credential history and policy enforcement

## 3. Architecture & Components

### 3.1 Module-Level Architecture

```
subscriber-management/
├── subscriber-management-api/           # Public API & Models
│   ├── service/                        # Service interfaces (44 LocalService, 41 RemoteService)
│   ├── model/                          # Entity models and table mappings
│   ├── exception/                      # Custom exceptions and error handling
│   ├── processor/                      # Pipeline workflow processors
│   ├── helper/                         # Business logic helpers
│   ├── enums/                          # State and status enumerations
│   ├── constants/                      # Business constants
│   └── pojo/                          # Data transfer objects
└── subscriber-management-service/       # Service Implementation
    ├── service/impl/                   # Business logic implementations
    ├── model/impl/                     # Entity implementations
    ├── service/persistence/impl/       # Data access layer
    ├── aspect/                         # Cross-cutting concerns (AOP)
    └── service.xml                     # Service Builder configuration
```

### 3.2 Key Components

#### Service Layer Components
- **LocalService Implementations**: Core business logic with transaction management
- **Remote Services**: Secure API endpoints with authentication
- **Persistence Layer**: Generated and custom persistence implementations
- **Model Implementations**: Entity business logic and validation

#### Business Logic Processors
- **Pipeline Integration**: Workflow-based business process execution
- **Request Processors**: Standardized request/response handling
- **Validation Processors**: Input validation and business rule enforcement
- **Notification Processors**: Multi-channel communication handling

#### Cross-Cutting Components
- **Aspects**: Audit trail, provisioning advice, and financial transaction monitoring
- **Processors**: Pipeline workflow integration for complex business operations
- **Helpers**: Utility classes for execution order and business logic support
- **Custom SQL**: Optimized queries for complex business scenarios

#### AOP Aspects
- **ServiceStatusUpdateAdvice**: Automatic service state change auditing
- **Financial Transaction Advice**: Transaction logging and audit trails
- **Cross-cutting Concerns**: Logging, security, and monitoring

#### Data Flow Architecture
```
API Request → Security Layer → Service Layer → Business Logic → Persistence Layer → Database
     ↑              ↓              ↓               ↓              ↓
  Response ← Aspects ← Processors ← Validation ← Transaction ← Entity Management
```

## 4. Development Workflow

### 4.1 Service Development Cycle
1. **Modify service.xml** - Define new entities or modify existing ones, take checkout first if not taken
2. **Run buildService** - Generate updated service layer code ex: cd ase/
./gradlew modules:[module-name]:[module-name]-service:buildService
3. **Customize \*Impl.java files** - Add business logic to service implementations
4. **Create pipeline workflow** - Implement sequential business workflow of the pipeline
5. **Write processor classes** - Implement business workflow processors
6. **Run quality checks** - Execute PMD, Checkstyle, and tests
7. **Deploy to development** - Test functionality in Liferay environment default commands
	./gradlew modules:[module-name]:[module-name]-api:deploy
	./gradlew modules:[module-name]:[module-name]-service:deploy

## 5. Model Entities

The module defines **44 comprehensive entities** organized into logical business domains:

### 5.1 Core Subscriber Entities
- **Subscriber**: Primary subscriber entity with account status, billing info, and service associations
- **SubscriberDetail**: Complete profile information including personal, contact, and financial details
- **SubscriberAccount**: Encrypted financial account information and payment methods
- **SubscriberHierarchy**: Parent-child subscriber relationships for family plans and corporate accounts

### 5.2 Core Entities

#### **Subscriber Management**
```java
// Primary subscriber entity
Subscriber (table: users)
├── Basic Info: subscriberId, msisdn, email, firstName, lastName
├── State Management: subscriberState, lockoutFlag, barringStatus
├── Billing: paymentBalance, currentBalance, creditLimit
├── Dates: activationDate, expirationDate, graceEndDate
└── Relationships: parentId, affiliateId, referredBy

// Extended subscriber details
SubscriberDetail (table: userdetails)
├── Contact Info: addresses, phone numbers, emergency contacts
├── Personal Info: dateOfBirth, gender, nationality, occupation
├── Financial: preferredPaymentMethod, taxDetails, depositAmount
└── Custom Fields: customInfo1-30, customField1-10
```

### 5.3 Service & Transaction Management
- **ServicesTransactions**: Service subscription lifecycle with 30 customizable input fields
- **ServicesTransactionsUpdateHistory**: Historical tracking of service changes
- **ServiceStatusHistory**: Service state change audit trail
- **ServiceTransactionsBankMapping**: Links between services and financial accounts

#### **Service Management**
```java
// Service subscriptions and transactions
ServicesTransactions (table: servicestransactions)
├── Service Info: serviceId, planId, serviceOption
├── State: serviceState, billingState, provisioningFlag
├── Billing: setupFee, monthlyFee, proratedAmount
├── Validity: startDate, endDate, suspensionDate
└── Usage: accumulatedUsage, allowanceBalance

// Service identifiers (phone numbers, SIM cards)
SubscriptionIdentifier (table: subscriptionIdentifier)
├── Identifier Info: identifier, identifierType
├── Associations: subscriberId, serviceTransactionId
└── State: status, activationDate, portingInfo
```

### 5.4 Financial Management
- **BankInstances**: Multi-wallet system with balance types, validity, and credit limits
- **FinancialTransactions**: Comprehensive financial transaction logging
- **CreditTransferHistory**: Credit transfer transactions between subscribers
- **AirtimeTransferHistory**: Airtime/credit sharing transaction history

#### **Financial Management**
```java
// Wallet and balance management
BankInstances (table: bankinstances)
├── Balance Info: balance, originalBalance, creditLimit
├── State: state, isAutomaticallyRecharge, isDormant
├── Validity: validityDate, warningDate, graceEndDate
└── Usage: accumulatedUsage, daysLeft, overage

// Financial transaction history
FinancialTransactions
├── Transaction Info: amount, transactionType, description
├── References: subscriberId, serviceTransactionId
├── Audit: transactionDate, userId, sourceSystem
└── Balance: balanceBefore, balanceAfter
```

### 5.5 Billing & Revenue
- **CreditLineStatement**: Credit line management and statements
- **RewardPointsStatement**: Loyalty points transaction history
- **DunningNotificationLogs**: Debt collection and payment reminder tracking
- **BillingAllowancePromotion**: Promotional billing allowances

### 5.6 Operational Support
- **UserDocuments**: KYC compliance and document verification
- **PasswordHistory** & **PinHistory**: Security credential change tracking
- **SubscriberOTPLog**: One-time password logging for authentication
- **QrCode** & **QrCodeHistory**: QR code generation and usage tracking

### 5.7 Advanced Features
- **PortRequests**: Number portability request management
- **SMDPRequestLogs**: eSIM profile management integration
- **ChatbotLogs**: Customer service chatbot interaction tracking
- **CustomQuery**: Dynamic query management for reporting

### 5.8 Configuration & Testing
- **CustomerViewTab** & **CustomerViewHistoryTab**: UI configuration management
- **BillTestTarget** & **BillTestUsers**: Billing system testing framework
- **CustomerPasswordPolicy**: Password policy configuration

### 5.9 Finder Methods Defined in service.xml

#### **Subscriber Lookups**
- `findByMsisdn`: Find subscriber by mobile number
- `findByEmail`: Find subscriber by email address
- `findBySubscriberId`: Direct subscriber lookup
- `findByParentId`: Find child subscribers for family plans
- `findByAffiliateId`: Find subscribers under affiliate

#### **Service Management**
- `findActiveServicesBySubscriber`: Get active services for billing
- `findServicesByPlanAndState`: Service filtering by plan and state
- `findExpiredServices`: Identify services requiring renewal
- `findServicesByEndDate`: Services expiring in date range

#### **Financial Operations**
- `findActiveBanksBySubscriber`: Get active wallets for charging
- `findNegativeBalanceAccounts`: Identify accounts requiring collection
- `findTransactionsByDateRange`: Financial reporting queries

**Note**: Complete database schema documentation is maintained in the `modules/database/MySQL` directory.

## 6. Service Layer Implementation

### 6.1 LocalService Architecture

The module follows Liferay's dual-service pattern with comprehensive business logic implementation:

#### Core Service Methods

```java
// Subscriber Lifecycle Management
public Subscriber addSubscriber(Subscriber subscriber) throws SystemException;
public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate) throws AlepoRollBackException;
public Subscriber suspendSubscriber(Subscriber subscriber, Date suspendDate) throws SystemException;
public void freezeSubscriber(String subscriberID) throws AlepoRollBackException;

// Financial Operations
public Subscriber debitAccount(Subscriber subscriber, double amount, String reason) throws AlepoRollBackException;
public void giftPaymentBalance(String fromSubscriberID, String toSubscriberID, double amount) throws AlepoRollBackException;
public Subscriber adjustValidity(Subscriber subscriber, Date expireDate) throws AlepoRollBackException;

// Service Management
public List<ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID) throws SystemException;
public void expireSubscriber(Subscriber subscriber) throws AlepoRollBackException;
```

### 6.2 LocalService Methods

#### **SubscriberLocalService Core Methods**

```java
// Lifecycle Management
public Subscriber addSubscriber(DelegateContext context) throws Exception
public DelegateResponse blockSubscriber(DelegateContext context) throws Exception
public DelegateResponse unblockSubscriber(DelegateContext context) throws Exception
public DelegateResponse suspendSubscriber(DelegateContext context) throws Exception
public DelegateResponse freezeSubscriber(DelegateContext context) throws Exception

// Financial Operations
public DelegateResponse updateSubscriberPaymentBalance(DelegateContext context)
public DelegateResponse debitAccount(DelegateContext context) throws Exception
public DelegateResponse giftPaymentBalance(DelegateContext context) throws Exception

// Service Management
public List<ServicesTransactions> getActiveServicesOfSubscriber(long subscriberId)
public DelegateResponse setTokens(DelegateContext context) throws Exception
public DelegateResponse removeSubscriberTokens(DelegateContext context)
```

#### **ServicesTransactionsLocalService Methods**

```java
// Service Lifecycle
public ServicesTransactions addServicesTransactions(DelegateContext context)
public DelegateResponse calculateEndDate(DelegateContext context) throws Exception
public DelegateResponse setEndDate(DelegateContext context) throws Exception

// Token Management
public DelegateResponse validateRequiredTokens(DelegateContext context)
public DelegateResponse removeSubscriptionToken(DelegateContext context)
```

#### **BankInstancesLocalService Methods**

```java
// Wallet Operations
public List<BankInstances> getActiveBanksOfSubscriber(long subscriberId)
public DelegateResponse debitWalletBalance(DelegateContext context) throws Exception
public DelegateResponse adjustBank(DelegateContext context) throws Exception
public BigDecimal getOverageCharge(long subscriberId, long serviceTransactionId)
```

### 6.3 Service Integration Patterns

#### Cross-Module Dependencies
```java
// Product catalog integration
PlanLocalServiceUtil.getPlanName(productIndex);
BillingPolicyLocalServiceUtil.getBillingPolicyName(billingPolicyIndex);

// Inventory management
InventoryRepositoryLocalServiceUtil.getAllSubscriberInventories(subscriberIndex);

// Rating and charging
RatingChargingLocalServiceUtil.processCharging(subscriber, serviceTransaction);
```

## 7. Customizing Service Implementation

### 7.1 Writing/Modifying service.xml

The `service.xml` file defines the core data model and service generation:

```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.crm.subscriber">
    <namespace>subscriber</namespace>

    <!-- Example Entity Definition -->
    <entity name="Subscriber" table="users" local-service="true" cache-enabled="false">
        <column name="subscriberIndex" type="long" primary="true" db-name="SubscriberIndex"/>
        <column name="subscriberID" type="String" db-name="SubscriberID"/>
        <column name="state" type="int" db-name="State"/>

        <!-- Custom Finder Methods -->
        <finder name="SubscriberId" return-type="Subscriber" unique="true">
            <finder-column name="subscriberID"/>
            <finder-column name="companyId"/>
        </finder>

        <finder name="ActiveSubscriber" return-type="Collection">
            <finder-column name="state" comparator="!=" value="6"/>
            <finder-column name="companyId"/>
        </finder>
    </entity>
</service-builder>
```

#### **Adding New Entities**
```xml
<entity name="NewEntity" table="new_entity" local-service="true" remote-service="true">
    <column name="entityId" type="long" primary="true" />
    <column name="subscriberId" type="long" />
    <column name="status" type="String" />
    <column name="createDate" type="Date" />

    <!-- Finder methods -->
    <finder name="SubscriberId" return-type="Collection">
        <finder-column name="subscriberId" />
    </finder>

    <finder name="Status" return-type="Collection">
        <finder-column name="status" />
    </finder>
</entity>
```

#### **Defining Custom Finders**
```xml
<finder name="SubscriberAndStatus" return-type="Collection">
    <finder-column name="subscriberId" />
    <finder-column name="status" />
</finder>

<finder name="ActiveSubscribers" return-type="Collection" where="status = 'ACTIVE'" />
```

#### **Entity Relationships**
```xml
<!-- Reference relationship -->
<reference entity="Subscriber" package-path="com.alepo.se.crm.subscriber" />

<!-- Column relationships -->
<column name="subscriberId" type="long" entity="Subscriber" mapping-key="subscriberId" />
```

#### Key Configuration Options:
- **cache-enabled**: Controls entity-level caching for performance
- **local-service**: Enables LocalService generation for business logic
- **remote-service**: Enables RemoteService for API access
- **finder methods**: Custom query methods for business logic

### 7.2 Customizing *Impl.java Files

#### Customizing LocalServiceImpl Classes
This is where most of your core business logic, validation, and service integrations will go.
```java
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.Subscriber",
           service = AopService.class)
public class SubscriberLocalServiceImpl extends SubscriberLocalServiceBaseImpl {

    @Override
    public Subscriber addSubscriber(Subscriber subscriber) throws SystemException {
        // Pre-processing business logic
        subscriber.enableSelfCareByDefault();
        subscriber.contractPurchaseDate();
        subscriber.setLastModify(new Date());

        try {
            return super.addSubscriber(subscriber);
        } catch (Exception e) {
            // Custom error handling
            if (e instanceof SystemException && e.getMessage().contains("Duplicate entry")) {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DUPLICATE_SUBSCRIBER_ID);
            }
            throw e;
        }
    }

    // Custom business method
    public Subscriber giftPaymentBalance(String fromSubscriberID, String toSubscriberID, double amount)
            throws AlepoRollBackException, PortalException, SystemException {

        // Complex business logic with validation
        Subscriber fromSubscriber = getSubscriber(fromSubscriberID);
        Subscriber toSubscriber = getSubscriber(toSubscriberID);

        // Validate business rules
        if (!fromSubscriber.isActive()) {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_NOT_ACTIVE);
        }

        // Process transfer with bank instances
        List<BankInstances> fromBanks = BankInstancesLocalServiceUtil.getActiveBankOfSubscriber(fromSubscriberID);
        // Implementation continues...

        return fromSubscriber;
    }
}
```

#### **Customizing Model Implementation**
You can add custom behavior of the entity within the model implementation files.
```java
public class SubscriberImpl extends SubscriberBaseImpl {

    // Custom getters with business logic
    public boolean isActiveSubscriber() {
        return getSubscriberState() == SubscriberState.ACTIVE.getValue() &&
               !isLockoutFlag();
    }

    public BigDecimal getAvailableBalance() {
        BigDecimal balance = getPaymentBalance();
        BigDecimal creditLimit = getCreditLimit();
        return balance.add(creditLimit);
    }

    // Custom validation
    @Override
    public void setSubscriberState(int subscriberState) {
        // Custom validation before setting state
        if (isValidStateTransition(getSubscriberState(), subscriberState)) {
            super.setSubscriberState(subscriberState);
        } else {
            throw new IllegalArgumentException("Invalid state transition");
        }
    }
}
```

#### Best Practices for Service Customization:
1. **Override generated methods** for business rule enforcement
2. **Add custom business methods** with descriptive names
3. **Use proper exception handling** with domain-specific error keys
4. **Leverage LocalServiceUtil** for cross-service integration
5. **Implement proper validation** before persistence operations
6. **Consider transaction boundaries** for complex operations

## 8. Pipeline Workflow Documentation

The module integrates with the Alepo Service Enabler pipeline workflow system for complex business process automation.

#### **How Pipeline Workflow Operates**
```java
DelegateContext context = new DelegateContext();
context.setValue("subscriberId", subscriberId);
context.setOperationCode("addSubscriber");

DelegateResponse response = DelegateHandler.getInstance().process(context);
```

### 8.1 Pipeline Components

#### 1. **Processor** - Java Business Logic Execution
**Purpose**: Execute business logic within pipeline workflows
**Implementation**: Extend `RequestProcessorAbstract`

```java
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract {

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) throws Exception {
        String subscriberID = ctx.getString("subscriberID");

        // Business logic implementation
        Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
        subscriber.setSubscriberID(subscriberID);
        subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);

        // Set response context
        ctx.setValue("subscriber", subscriber);
        return new DelegateResponse(true, "Subscriber added successfully");
    }
}
```

#### 2. **Bean Shell** - Script-Based Processing
**Purpose**: Dynamic script execution for flexible business rules
**Usage**: Inline JavaScript or Groovy scripts within pipeline definitions

#### **Bean Shell** - Script-based processing capabilities
```bash
# Example BeanShell processor for dynamic calculations
if (subscriberState == 1) {
    context.setValue("allowSelfcare", true);
} else {
    context.setValue("allowSelfcare", false);
}
```

#### 3. **Error Code** - Conditional Error Handling
**Purpose**: Business rule validation and error condition checking
**Pattern**: `ErrorCondition@|@<errorCode>@|@<condition>`

#### 4. **Operation** - High-Level Business Operations
**Purpose**: Orchestrate complex multi-step business processes
**Integration**: Combines multiple processors and conditions

### 8.2 Pipeline Example Analysis

```
[addSubscriber][This operation add subscriber in crm]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@productName
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.CheckAndValidateValuesProcessor@|@SetupFeeWaiverAmount:long,DepositWaiverAmount:long
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.add.AddSubscriberProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.DeleteSubscriberProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@subscriberId|subscriberIndex|password|Message
```

**Pipeline Flow Explanation:**
1. **MandatoryCheckProcessor**: Validates required parameters (productName)
2. **CheckAndValidateValuesProcessor**: Validates waiver amounts
3. **AddSubscriberProcessor**: Core subscriber creation logic
4. **TransactionCommitProcessor**: Commits database transaction
5. **ErrorCondition**: Checks for specific error condition (900100100)
6. **Error Processors**: Cleanup operations if error occurs (DeleteSubscriberProcessor)
7. **SetResponseProcessor**: Formats final response with subscriber details


## 9. Processor Classes

### 9.1 Writing Custom Processors

#### **Base Processor Structure**
```java
@Component(service = RequestProcessorAbstract.class)
public class CustomSubscriberProcessor extends RequestProcessorAbstract {

    private static final Log _log = LogFactoryUtil.getLog(CustomSubscriberProcessor.class);

    public CustomSubscriberProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomSubscriberProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            // Extract data from context
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            String customParam = (String) ctx.getValue("customParam");

            // Validation
            if (subscriber == null) {
                response.setStatusKey(operation, "SUBSCRIBER_REQUIRED");
                return response;
            }

            // Business logic
            processCustomLogic(subscriber, customParam, ctx);

            // Set success response
            response.setStatusKey(operation, "SUCCESS");
            response.setValue("processedDate", new Date());

        } catch (Exception e) {
            _log.error("Error in CustomSubscriberProcessor", e);
            response.setStatusKey(operation, "ERROR", e.getMessage());
        }

        return response;
    }

    private void processCustomLogic(Subscriber subscriber, String param, DelegateContext ctx) {
        // Implementation specific logic
    }
}
```

#### Error Handling in Processors
```java
// Business rule validation
if (subscriber.getState() != SubscriberState.ACTIVE.getIntValue()) {
    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_NOT_ACTIVE);
}

// Financial validation
if (bankInstance.getBalance() < requiredAmount) {
    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INSUFFICIENT_BALANCE,
                                   String.valueOf(requiredAmount));
}
```

#### **Error Handling Patterns**
```java
// Standard error handling
try {
    // Business logic
} catch (NoSuchSubscriberException e) {
    response.setStatusKey(operation, "SUBSCRIBER_NOT_FOUND");
} catch (AlepoRollBackException e) {
    response.setStatusKey(operation, "BUSINESS_RULE_VIOLATION", e.getMessage());
} catch (Exception e) {
    response.setStatusKey(operation, "SYSTEM_ERROR", e.getMessage());
}

// Using error keys from constants
response.setStatusKey(operation, SubscriberManagementErrorKeys.INVALID_SUBSCRIBER_STATE);
```

#### Context Usage Patterns
```java
// Input extraction
String subscriberID = ctx.getString("subscriberID");
Long amount = ctx.getLong("amount");
Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());

// Output setting
ctx.setValue("transactionID", transactionId);
ctx.setValue("updatedBalance", newBalance);
ctx.setValue(ServicesTransactions.class.getName(), updatedService);
```

## 9. API Documentation

### 9.1 Service Interface Architecture

The module provides comprehensive APIs through **44 LocalService** and **41 RemoteService** interfaces:

#### LocalService Interface Pattern
```java
@ProviderType
@Transactional(isolation = Isolation.PORTAL,
               rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberLocalService extends BaseLocalService, PersistedModelLocalService {

    // Standard CRUD operations
    public Subscriber addSubscriber(Subscriber subscriber) throws SystemException;
    public Subscriber updateSubscriber(Subscriber subscriber) throws SystemException;
    public Subscriber deleteSubscriber(long subscriberIndex) throws PortalException;
    public Subscriber getSubscriber(long subscriberIndex) throws PortalException;

    // Finder methods
    public Subscriber getSubscriber(String subscriberID) throws NoSuchSubscriberException, SystemException;
    public List<Subscriber> getActiveSubscribers() throws SystemException;

    // Custom business methods
    public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate)
        throws AlepoRollBackException, PortalException, SystemException;
    public void giftPaymentBalance(String fromSubscriberID, String toSubscriberID, double amount)
        throws AlepoRollBackException, PortalException, SystemException;
}
```

### 9.2 Service Interfaces

#### **SubscriberLocalService Interface**
Primary interface for subscriber management operations.

**Core CRUD Operations:**
```java
// Create
public Subscriber addSubscriber(DelegateContext context) throws Exception

// Read
public Subscriber getSubscriber(long subscriberId)
public List<Subscriber> getSubscribersByMsisdn(String msisdn)
public List<Subscriber> getSubscribersByEmail(String email)

// Update
public Subscriber updateSubscriber(Subscriber subscriber)
public DelegateResponse updateSubscriberPaymentBalance(DelegateContext context)

// Delete
public DelegateResponse deleteAlepoUsers(DelegateContext context)
```

**State Management:**
```java
public DelegateResponse blockSubscriber(DelegateContext context) throws Exception
public DelegateResponse unblockSubscriber(DelegateContext context) throws Exception
public DelegateResponse suspendSubscriber(DelegateContext context) throws Exception
public DelegateResponse unSuspendSubscriber(DelegateContext context) throws Exception
public DelegateResponse freezeSubscriber(DelegateContext context) throws Exception
public DelegateResponse unfreezeSubscriber(DelegateContext context) throws Exception
```

**Financial Operations:**
```java
public DelegateResponse debitAccount(DelegateContext context) throws Exception
public DelegateResponse giftPaymentBalance(DelegateContext context) throws Exception
public BigDecimal getSubscriberBalance(long subscriberId)
```

#### **ServicesTransactionsLocalService Interface**
Service subscription and transaction management.

**Service Lifecycle:**
```java
public ServicesTransactions addServicesTransactions(DelegateContext context)
public DelegateResponse activateService(DelegateContext context) throws Exception
public DelegateResponse suspendService(DelegateContext context) throws Exception
public DelegateResponse cancelService(DelegateContext context) throws Exception
```

**Service Information:**
```java
public List<ServicesTransactions> getActiveServicesOfSubscriber(long subscriberId)
public List<ServicesTransactions> getServicesByPlan(long subscriberId, long planId)
public ServicesTransactions getServiceByIdentifier(String identifier)
```

### 9.3 Service Utility Classes

#### LocalServiceUtil Access Pattern
```java
public class SubscriberLocalServiceUtil {

    // Static method delegation
    public static Subscriber addSubscriber(Subscriber subscriber) throws SystemException {
        return getService().addSubscriber(subscriber);
    }

    public static Subscriber getSubscriber(String subscriberID)
        throws NoSuchSubscriberException, SystemException {
        return getService().getSubscriber(subscriberID);
    }

    // Service instance management
    public static SubscriberLocalService getService() {
        return _service;
    }

    @Reference(unbind = "-")
    protected void setService(SubscriberLocalService service) {
        _service = service;
    }

    private static volatile SubscriberLocalService _service;
}
```

#### Standard Service Method Signatures
```java
// Entity management
public EntityType createEntityType(long primaryKey);
public EntityType addEntityType(EntityType entity) throws SystemException;
public EntityType updateEntityType(EntityType entity) throws SystemException;
public EntityType deleteEntityType(long primaryKey) throws PortalException;

// Finder methods
public EntityType getEntityType(long primaryKey) throws PortalException;
public EntityType fetchEntityType(long primaryKey); // Returns null if not found
public List<EntityType> getEntityTypes(int start, int end);

// Business operations
public ResultType businessOperation(InputType input, AdditionalParams params)
    throws AlepoRollBackException, PortalException, SystemException;
```

### 9.4 DelegateHandler Usage Examples

#### **Pipeline Operation Execution**
```java
// Example: Add new subscriber operation
DelegateContext context = new DelegateContext();
context.setValue("msisdn", "1234567890");
context.setValue("email", "subscriber@example.com");
context.setValue("firstName", "John");
context.setValue("lastName", "Doe");
context.setValue("productName", "Basic Plan");
context.setOperationCode("addSubscriber");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSuccess()) {
    Long subscriberId = (Long) response.getValue("subscriberId");
    String generatedPassword = (String) response.getValue("password");
} else {
    String errorMessage = response.getStatusMessage();
}
```

#### **Service Activation Example**
```java
// Example: Activate service for existing subscriber
DelegateContext serviceContext = new DelegateContext();
serviceContext.setValue("subscriberId", subscriberId);
serviceContext.setValue("planId", planId);
serviceContext.setValue("serviceOptionId", serviceOptionId);
serviceContext.setValue("activationType", "IMMEDIATE");
serviceContext.setOperationCode("activateSubscriberService");

DelegateResponse serviceResponse = DelegateHandler.getInstance().process(serviceContext);

if (serviceResponse.isSuccess()) {
    Long serviceTransactionId = (Long) serviceResponse.getValue("serviceTransactionId");
    Date endDate = (Date) serviceResponse.getValue("endDate");
} else {
    // Handle activation failure
    handleServiceActivationError(serviceResponse);
}
```

#### **Balance Transfer Example**
```java
// Example: Transfer balance between subscribers
DelegateContext transferContext = new DelegateContext();
transferContext.setValue("fromSubscriberId", fromSubscriberId);
transferContext.setValue("toSubscriberId", toSubscriberId);
transferContext.setValue("amount", transferAmount);
transferContext.setValue("transferType", "AIRTIME_TRANSFER");
transferContext.setOperationCode("transferBalance");

DelegateResponse transferResponse = DelegateHandler.getInstance().process(transferContext);

if (transferResponse.isSuccess()) {
    String transferId = (String) transferResponse.getValue("transferId");
    BigDecimal newBalance = (BigDecimal) transferResponse.getValue("fromSubscriberBalance");
}
```

### 9.5 Direct Service Layer Usage

#### **Subscriber Information Retrieval**
```java
// Comprehensive subscriber information example
public class SubscriberInfoExample {

    public void displaySubscriberDashboard(String msisdn) {
        try {
            // Find subscriber by mobile number
            List<Subscriber> subscribers = SubscriberLocalServiceUtil.getSubscribersByMsisdn(msisdn);

            if (subscribers.isEmpty()) {
                return;
            }

            Subscriber subscriber = subscribers.get(0);

            // Display basic information

            // Display active services
            displayActiveServices(subscriber.getSubscriberId());

            // Display wallet information
            displayWalletInformation(subscriber.getSubscriberId());

            // Display recent transactions
            displayRecentTransactions(subscriber.getSubscriberId());

        } catch (Exception e) {
        }
    }

    private void displayActiveServices(Long subscriberId) {
        List<ServicesTransactions> activeServices =
            ServicesTransactionsLocalServiceUtil.getActiveServicesOfSubscriber(subscriberId);

        if (activeServices.isEmpty()) {
            return;
        }

        for (ServicesTransactions service : activeServices) {
        }
    }

    private void displayWalletInformation(Long subscriberId) {
        List<BankInstances> activeBanks =
            BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriberId);

        BigDecimal totalWalletBalance = BigDecimal.ZERO;

        for (BankInstances bank : activeBanks) {

            totalWalletBalance = totalWalletBalance.add(bank.getBalance());
        }

    }

    private void displayRecentTransactions(Long subscriberId) {
        // Get recent financial transactions
        List<FinancialTransactions> recentTransactions =
            FinancialTransactionsLocalServiceUtil.getRecentTransactionsBySubscriber(
                subscriberId, 10); // Last 10 transactions

        for (FinancialTransactions transaction : recentTransactions) {
        }
    }
}
```

#### **Service Management Operations**
```java
// Service management example
public class ServiceManagementExample {

    public void manageSubscriberServices(Long subscriberId) {
        try {
            // Get current subscriber state
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);

            if (subscriber.getSubscriberState() != SubscriberState.ACTIVE.getValue()) {
                return;
            }

            // List all services
            List<ServicesTransactions> allServices =
                ServicesTransactionsLocalServiceUtil.getServicesBySubscriber(subscriberId);


            for (ServicesTransactions service : allServices) {

                // Check if service is expiring soon
                if (isServiceExpiringSoon(service)) {
                    offerRenewal(subscriberId, service);
                }

                // Check for suspended services
                if (service.getServiceState() == ServiceState.SUSPENDED.getValue()) {
                    checkReactivationEligibility(subscriberId, service);
                }
            }

            // Calculate total monthly commitment
            BigDecimal totalMonthlyFee = allServices.stream()
                .filter(s -> s.getServiceState() == ServiceState.ACTIVE.getValue())
                .map(ServicesTransactions::getMonthlyFee)
                .reduce(BigDecimal.ZERO, BigDecimal::add);


        } catch (Exception e) {
        }
    }

    private boolean isServiceExpiringSoon(ServicesTransactions service) {
        if (service.getEndDate() == null) return false;

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7); // Check if expiring within 7 days

        return service.getEndDate().before(cal.getTime());
    }

    private void offerRenewal(Long subscriberId, ServicesTransactions service) {

        // Check subscriber balance for renewal
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
        BigDecimal availableBalance = subscriber.getPaymentBalance().add(subscriber.getCreditLimit());

        if (availableBalance.compareTo(service.getMonthlyFee()) >= 0) {
            // Automatic renewal can be offered
        } else {
                             ", Available: $" + availableBalance);
            // Offer payment options
        }
    }

    private void checkReactivationEligibility(Long subscriberId, ServicesTransactions service) {
        // Check if suspension is due to insufficient balance
        if (service.getSuspensionReason().equals("INSUFFICIENT_BALANCE")) {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);

            if (subscriber.getPaymentBalance().compareTo(BigDecimal.ZERO) > 0) {
                // Offer reactivation
            } else {
            }
        }
    }
}
```


## 10. Dependencies

### 10.1 Module-Specific Dependencies

#### Core ASE Module Dependencies
```gradle
// Inter-module dependencies within ASE
compileOnly project(":modules:utils")
compileOnly project(":modules:administrator:administrator-api")
compileOnly project(":modules:product-catalog:product-catalog-api")
compileOnly project(":modules:rating-charging:rating-charging-api")
compileOnly project(":modules:inventory-management:inventory-management-api")
compileOnly project(":modules:billing:billing-api")
compileOnly project(":modules:reseller-management:reseller-management-api")
compileOnly project(":modules:notification:notification-api")
compileOnly project(":modules:liferay-extension:liferay-extension-api")
compileOnly project(":modules:import-export:import-export-api")
```

#### **Core Liferay Dependencies**
- `com.liferay.portal.kernel` - Core Liferay platform APIs
- `com.liferay.petra.string` - String utilities and manipulation
- `com.liferay.osgi.util` - OSGi framework utilities
- `javax.servlet.api` - Servlet API for web components

#### **Internal ASE Module Dependencies**
- `administrator-api` - Core ASE workflow and configuration management
- `utils-api` - Common utilities and helper functions
- `product-catalog-api` - Product and plan management integration
- `billing-api` - Billing and rating service integration
- `inventory-management-api` - Device and SIM card management
- `notification-api` - Multi-channel notification services

#### Framework Dependencies
```gradle
// Liferay Portal Framework
compileOnly group: "com.liferay.portal", name: "release.portal.api"

// OSGi Component Annotations
compileOnly group: "org.osgi", name: "org.osgi.service.component.annotations", version: "1.3.0"

// Apache Commons Libraries
compileOnly 'commons-lang:commons-lang:2.6'
compileOnly 'commons-collections:commons-collections:3.2.2'
compileOnly group: 'commons-beanutils', name: 'commons-beanutils', version: '1.9.4'

// JSON Processing
compileOnly group: 'org.json', name: 'json', version: '20210307'
compileOnly group: 'com.google.code.gson', name: 'gson', version: '2.8.5'

// Utility Libraries
compileOnly group: 'com.google.guava', name: 'guava', version: '31.1-jre'
```

#### **Third-Party Libraries**
- `commons-lang3` - Apache Commons language utilities
- `commons-beanutils` - Bean manipulation and introspection
- `json-lib` - JSON processing and serialization
- `aspectj-runtime` - AspectJ runtime for AOP functionality

#### AspectJ Integration (Service Module)
```gradle
// AspectJ for cross-cutting concerns
ajc group: "org.aspectj", name: "aspectjtools", version: "1.9.5"
compileInclude group: "org.aspectj", name: "aspectjrt", version: "1.9.5"
compileInclude group: "org.aspectj", name: "aspectjweaver", version: "1.9.5"
```

### 10.2 Integration Purpose

#### Business Logic Integration
- **product-catalog-api**: Product and plan management integration
- **billing-api**: Billing policy and payment processing
- **rating-charging-api**: Service charging and rating calculations
- **inventory-management-api**: Resource allocation and inventory tracking

#### Operational Integration
- **administrator-api**: Workflow and pipeline processing
- **notification-api**: Multi-channel communication capabilities
- **reseller-management-api**: Partner and reseller operations
- **import-export-api**: Data migration and bulk operations

#### Platform Integration
- **utils**: Common utilities and helper functions
- **liferay-extension-api**: Platform-specific extensions and customizations

## 11. Configuration

### 11.1 OSGi Bundle Configuration

#### **API Module Configuration** (`subscriber-management-api/bnd.bnd`)
```properties
Bundle-Name: Subscriber Management API
Bundle-SymbolicName: com.alepo.se.crm.subscriber.api
Bundle-Version: 12.3.3
Export-Package: \
    com.alepo.se.crm.subscriber.constants,\
    com.alepo.se.crm.subscriber.enums,\
    com.alepo.se.crm.subscriber.exception,\
    com.alepo.se.crm.subscriber.model,\
    com.alepo.se.crm.subscriber.processor,\
    com.alepo.se.crm.subscriber.service
```

#### **Service Module Configuration** (`subscriber-management-service/bnd.bnd`)
```properties
Bundle-Name: Subscriber Management Service
Bundle-SymbolicName: com.alepo.se.crm.subscriber.service
Bundle-Version: 12.3.3
Liferay-Service: true
-dsannotations-options: inherit
```

### 11.2 Liferay Configuration Files

#### **Service Builder Configuration** (`service.xml`)
Key configuration elements:
```xml
<service-builder package-path="com.alepo.se.crm.subscriber">
    <!-- Core subscriber entity with complex relationships -->
    <entity name="Subscriber" table="users" local-service="true" remote-service="true" cache-enabled="false">
        <!-- Primary key and core fields -->
        <column name="subscriberId" type="long" primary="true" />
        <column name="msisdn" type="String" />
        <column name="email" type="String" />

        <!-- Business state fields -->
        <column name="subscriberState" type="int" />
        <column name="paymentBalance" type="BigDecimal" />
        <column name="creditLimit" type="BigDecimal" />

        <!-- Audit fields -->
        <column name="createDate" type="Date" />
        <column name="modifiedDate" type="Date" />
        <column name="companyId" type="long" />

        <!-- Key finder methods -->
        <finder name="Msisdn" return-type="Collection">
            <finder-column name="msisdn" />
        </finder>

        <finder name="Email" return-type="Collection">
            <finder-column name="email" />
        </finder>
    </entity>
</service-builder>
```

## 12. Build & Deployment

### 12.1 Module Build Process

#### **Building Individual Modules**
```bash
# Build API module only
cd ase/
./gradlew modules:subscriber-management:subscriber-management-api:build

# Build Service module only
./gradlew modules:subscriber-management:subscriber-management-service:build

# Build both modules
./gradlew modules:subscriber-management:build
```

#### **Running Service Builder**
```bash
# Generate service layer code from service.xml
cd ase/
./gradlew modules:subscriber-management:subscriber-management-service:buildService
```

### 12.2 Build Commands

#### Development Environment
```bash
# Hot deployment for development
./gradlew modules:subscriber-management:subscriber-management-api:deploy
./gradlew modules:subscriber-management:subscriber-management-service:deploy

# Monitor deployment logs
tail -f $ASE_HOME/logs/ase.log
```

The Subscriber Management Module provides a comprehensive, enterprise-grade telecommunications CRM solution with robust build and deployment capabilities. Its modular architecture, extensive API surface, and sophisticated business logic implementation make it suitable for complex telecom operations while maintaining high performance and reliability standards.

---

**Documentation Version**: 12.3.3
**Last Updated**: May 2025
**Module Type**: Liferay OSGi Service Layer
**License**: Proprietary - Alepo Technologies Inc.