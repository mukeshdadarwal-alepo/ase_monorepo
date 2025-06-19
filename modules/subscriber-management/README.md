# Subscriber Management Module

![Java](https://img.shields.io/badge/Java-11-orange.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Module Type](https://img.shields.io/badge/Module-Service%20Layer-green.svg)

## Module Overview

The Subscriber Management Module is a core service layer component of the Alepo Service Enabler (ASE) platform that provides comprehensive subscriber lifecycle management capabilities for telecommunications service providers. This module handles everything from customer registration and KYC compliance to service provisioning, financial transactions, and customer support operations.

### Problem It Solves

Telecommunications operators face complex challenges in managing millions of subscribers with diverse needs:
- **Multi-service Management**: Subscribers often have multiple services (voice, data, SMS packages) that need coordinated lifecycle management
- **Financial Complexity**: Supporting prepaid, postpaid, and hybrid billing models with multi-wallet systems
- **Regulatory Compliance**: Managing KYC documentation, audit trails, and number portability requirements
- **Operational Efficiency**: Automating subscriber lifecycle processes while maintaining flexibility for custom business rules
- **Customer Experience**: Providing self-service capabilities and real-time service management

### Business Domain

This service module operates in the **Telecommunications Customer Relationship Management (CRM)** domain, specifically handling:
- Subscriber profile and identity management
- Service subscription lifecycle (activation, suspension, cancellation)
- Financial account and wallet management
- Mobile number portability operations
- Customer document verification and KYC compliance
- Reward points and loyalty programs
- Security credential management (passwords, PINs, OTP)

## Module Features

### Core Capabilities

1. **Subscriber Lifecycle Management**
   - Registration with KYC document verification
   - State transitions (Active, Suspended, Blocked, Expired)
   - Hierarchical account structures for family/corporate plans
   - Profile management with 30+ custom fields

2. **Service Provisioning**
   - Multi-service subscription management
   - Token-based service access control
   - Service validity and renewal management
   - Bulk service operations

3. **Financial Operations**
   - Multi-wallet balance management
   - Real-time balance validation
   - Credit/airtime transfers between subscribers
   - Financial transaction audit trails

4. **Advanced Features**
   - Mobile number portability (MNP) support
   - eSIM profile management (SMDP integration)
   - QR code generation for payments and services
   - Automated dunning for debt collection
   - Chatbot integration logging

## Architecture & Components

### Module Structure

```
subscriber-management/
├── subscriber-management-api/           # Public APIs and interfaces
│   ├── model/                          # 44 entity models
│   ├── service/                        # 44 LocalService, 41 RemoteService interfaces
│   ├── exception/                      # Domain-specific exceptions
│   ├── enums/                          # State and type enumerations
│   ├── constants/                      # Error keys and constants
│   ├── processor/                      # Pipeline workflow processors
│   └── helper/                         # Utility and helper classes
└── subscriber-management-service/       # Service implementation
    ├── model/impl/                     # Entity implementations
    ├── service/impl/                   # Business logic implementation
    ├── service/persistence/impl/       # Data access layer
    ├── aspect/                         # Cross-cutting concerns (AOP)
    └── service.xml                     # Service Builder configuration
```

### Key Components

- **Service Layer**: 44 LocalService implementations with transactional business logic
- **Model Layer**: 44 entity models mapping to database tables
- **Persistence Layer**: Generated and custom finders for data access
- **Aspect Layer**: Cross-cutting concerns for auditing and provisioning
- **Processor Layer**: Pipeline workflow integration components

### Data Flow

```
External Request → API Layer → Service Layer → Business Logic → Persistence → Database
                      ↓             ↓              ↓              ↓
                   Security    Validation     Transaction    Audit Trail
```

## Model Entities

The module defines 44 comprehensive entities organized into functional domains:

### Core Subscriber Entities

- **Subscriber** (table: `users`): Primary subscriber account with state management
- **SubscriberDetail** (table: `userdetails`): Extended profile information
- **SubscriberAccount**: Encrypted payment information
- **SubscriberHierarchy**: Parent-child relationships

### Service Management

- **ServicesTransactions** (table: `servicestransactions`): Service subscriptions
- **ServiceStatusHistory**: Service state change audit
- **ServiceTransactionsBankMapping**: Service-wallet associations
- **SubscriptionIdentifier**: Phone numbers, SIM cards, device IDs

### Financial Management

- **BankInstances** (table: `bankinstances`): Multi-wallet system
- **FinancialTransactions**: Transaction history
- **CreditTransferHistory**: P2P transfer records
- **AirtimeTransferHistory**: Airtime sharing logs

### Operational Support

- **UserDocuments**: KYC document management
- **PasswordHistory** & **PinHistory**: Security credential tracking
- **SubscriberOTPLog**: One-time password logs
- **PortRequests**: Number portability requests

### Key Finder Methods

```java
// Subscriber lookups
findByMsisdn(String msisdn)
findByEmail(String email)
findBySubscriberId(String subscriberId)
findByParentId(Long parentId)

// Service queries
findActiveServicesBySubscriber(Long subscriberId)
findServicesByPlanAndState(Long planId, int state)
findExpiredServices()

// Financial queries
findActiveBanksBySubscriber(Long subscriberId)
findNegativeBalanceAccounts()
```

## Service Layer Implementation

### LocalService Methods

#### SubscriberLocalService Core Methods

```java
// Lifecycle Management
public Subscriber addSubscriber(Subscriber subscriber) throws SystemException {
    // Pre-processing business logic
    subscriber.enableSelfCareByDefault();
    subscriber.contractPurchaseDate();
    subscriber.setLastModify(new Date());
    
    return super.addSubscriber(subscriber);
}

// State Management
public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate) 
        throws AlepoRollBackException, PortalException, SystemException {
    
    // Validate state transition
    if (!subscriber.isActive()) {
        throw new AlepoRollBackException(
            SubscriberManagementErrorKeys.KEY_SUBSCRIBER_NOT_ACTIVE);
    }
    
    subscriber.setSubscriberState(SubscriberState.BLOCKED.getIntValue());
    subscriber.setBarringDate(blockDate);
    
    return updateSubscriber(subscriber);
}

// Financial Operations
public void giftPaymentBalance(String fromSubscriberID, String toSubscriberID, 
        double amount) throws AlepoRollBackException {
    
    Subscriber fromSubscriber = getSubscriber(fromSubscriberID);
    Subscriber toSubscriber = getSubscriber(toSubscriberID);
    
    // Validate business rules
    if (fromSubscriber.getPaymentBalance().compareTo(BigDecimal.valueOf(amount)) < 0) {
        throw new AlepoRollBackException(
            SubscriberManagementErrorKeys.KEY_INSUFFICIENT_BALANCE);
    }
    
    // Process transfer
    fromSubscriber.debitAccount(amount);
    toSubscriber.creditAccount(amount);
    
    // Create audit trail
    CreditTransferHistoryLocalServiceUtil.createTransferRecord(
        fromSubscriberID, toSubscriberID, amount);
}
```

#### ServicesTransactionsLocalService Methods

```java
// Service Activation
public ServicesTransactions addServicesTransactions(DelegateContext context) {
    String subscriberId = context.getStringValue("subscriberId");
    String planId = context.getStringValue("planId");
    
    // Create service transaction
    ServicesTransactions service = createServicesTransactions(0L);
    service.setSubscriberId(subscriberId);
    service.setPlanId(planId);
    service.setServiceState(ServiceState.ACTIVE.getValue());
    service.setStartDate(new Date());
    
    // Calculate end date based on billing policy
    Plan plan = PlanLocalServiceUtil.getPlan(planId);
    service.setEndDate(calculateEndDate(plan.getBillingPolicy()));
    
    return super.addServicesTransactions(service);
}
```

### Transaction Management

All service methods are transactional with proper rollback support:

```java
@Transactional(
    isolation = Isolation.PORTAL,
    rollbackFor = {PortalException.class, SystemException.class, 
                   AlepoRollBackException.class}
)
```

### Error Handling

The module uses domain-specific error keys for consistent error handling:

```java
public static final String KEY_DUPLICATE_SUBSCRIBER_ID = "DUPLICATE_SUBSCRIBER_ID";
public static final String KEY_INSUFFICIENT_BALANCE = "INSUFFICIENT_BALANCE";
public static final String KEY_SUBSCRIBER_NOT_ACTIVE = "SUBSCRIBER_NOT_ACTIVE";
public static final String KEY_SERVICE_NOT_ALLOWED_TO_CANCEL = "SERVICE_NOT_ALLOWED_TO_CANCEL";
```

## Customizing Service Implementation

### Writing/Modifying service.xml

```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.crm.subscriber">
    <namespace>subscriber</namespace>
    
    <entity name="Subscriber" table="users" local-service="true" cache-enabled="false">
        <column name="subscriberIndex" type="long" primary="true" db-name="SubscriberIndex"/>
        <column name="subscriberID" type="String" db-name="SubscriberID"/>
        <column name="subscriberState" type="int" db-name="State"/>
        <column name="paymentBalance" type="BigDecimal" db-name="PaymentBalance"/>
        
        <!-- Custom finder methods -->
        <finder name="SubscriberId" return-type="Subscriber" unique="true">
            <finder-column name="subscriberID"/>
            <finder-column name="companyId"/>
        </finder>
        
        <finder name="ActiveSubscriber" return-type="Collection">
            <finder-column name="subscriberState" comparator="!=" value="6"/>
            <finder-column name="companyId"/>
        </finder>
    </entity>
</service-builder>
```

### Customizing *Impl.java Files

#### Model Implementation (SubscriberImpl.java)

```java
public class SubscriberImpl extends SubscriberBaseImpl {
    
    // Custom business logic in getter
    public boolean isActiveSubscriber() {
        return getSubscriberState() == SubscriberState.ACTIVE.getValue() && 
               !isLockoutFlag();
    }
    
    // Validation in setter
    @Override
    public void setSubscriberState(int subscriberState) {
        if (isValidStateTransition(getSubscriberState(), subscriberState)) {
            super.setSubscriberState(subscriberState);
        } else {
            throw new IllegalArgumentException("Invalid state transition");
        }
    }
    
    // Business method
    public BigDecimal getAvailableBalance() {
        BigDecimal balance = getPaymentBalance();
        BigDecimal creditLimit = getCreditLimit();
        return balance.add(creditLimit);
    }
}
```

#### LocalService Implementation (SubscriberLocalServiceImpl.java)

```java
@Component(
    property = "model.class.name=com.alepo.se.crm.subscriber.model.Subscriber",
    service = AopService.class
)
public class SubscriberLocalServiceImpl extends SubscriberLocalServiceBaseImpl {
    
    @Override
    public Subscriber addSubscriber(Subscriber subscriber) throws SystemException {
        // Pre-processing validation
        validateSubscriberData(subscriber);
        
        // Set defaults
        subscriber.setCreateDate(new Date());
        subscriber.setSubscriberState(SubscriberState.ACTIVE.getValue());
        
        try {
            return super.addSubscriber(subscriber);
        } catch (Exception e) {
            if (e.getMessage().contains("Duplicate entry")) {
                throw new AlepoRollBackException(
                    SubscriberManagementErrorKeys.KEY_DUPLICATE_SUBSCRIBER_ID);
            }
            throw e;
        }
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The module integrates with ASE's pipeline workflow system for complex business processes:

```java
// Execute pipeline operation
DelegateContext context = new DelegateContext();
context.setValue("subscriberId", subscriberId);
context.setValue("productName", "Basic Plan");
context.setOperationCode("addSubscriber");

DelegateResponse response = DelegateHandler.getInstance().process(context);
```

### Pipeline Components

#### 1. Processor - Java Business Logic

```
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.add.AddSubscriberProcessor@|@
```

#### 2. Bean Shell - Dynamic Scripts

```
BeanShell@|@if (subscriberState == 1) { context.setValue("allowSelfcare", true); }
```

#### 3. Error Code - Conditional Handling

```
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.DeleteSubscriberProcessor@|@
</errorCodeProcessors>
```

#### 4. Operation - Business Process

```
[addSubscriber][This operation add subscriber in crm]
```

### Pipeline Example Analysis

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

**Flow Explanation:**
1. **MandatoryCheckProcessor**: Validates required parameter (productName)
2. **CheckAndValidateValuesProcessor**: Validates waiver amounts with type checking
3. **AddSubscriberProcessor**: Core subscriber creation logic
4. **TransactionCommitProcessor**: Commits database transaction
5. **ErrorCondition**: Checks for error (900100100)
6. **DeleteSubscriberProcessor**: Cleanup on error
7. **SetResponseProcessor**: Formats response

## Processor Classes

### Writing Custom Processors

```java
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract {
    
    public AddSubscriberProcessor() throws Exception {
        super(null, false);
    }
    
    @Override
    public DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = getNewResponseObject();
        
        try {
            // Extract parameters
            Plan plan = PlanLocalServiceUtil.getPlan(
                (String) ctx.getKeyparamMap().get("productName"));
            
            if (plan == null) {
                throw new NoSuchPlanException();
            }
            
            // Validate plan
            plan.validatePlanForPurchase();
            plan.checkIfBillingPolicyIsWithdrawn();
            
            // Create subscriber
            Subscriber subscriber = (Subscriber) UIHelper.getObject(
                ctx.getKeyparamMap(), SubscriberImpl.class);
            
            // Set primary key
            subscriber.setSubscriberIndex(
                CounterLocalServiceUtil.increment(Subscriber.class.getName(), 1));
            
            // Process creation
            subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);
            
            // Set response
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            response.setStatusKey("addSubscriber", BasicErrorCodes.KEY_SUCCESS);
            
        } catch (NoSuchPlanException e) {
            response.setStatusKey("addSubscriber", 
                SubscriberActivityErrorKeys.KEY_PRODUCT_NOT_FOUND);
        } catch (Exception e) {
            response.setStatusKey("addSubscriber", BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        
        return response;
    }
}
```

### Context Usage Examples

```java
// Input extraction
String subscriberId = ctx.getString("subscriberId");
String amount = ctx.getStringValue("amount");
Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());

// Output setting
ctx.setValue("transactionId", transactionId);
ctx.setValue("newBalance", newBalance);
ctx.setValue(Subscriber.class.getName(), updatedSubscriber);
```

### Integration with Pipeline Workflow

```java
@Component(service = Notification.class)
public class InAppNotificationProcessor extends Notification {
    
    @Override
    protected TriggerResponse process() throws TriggerProcessException {
        TriggerResponse response = new TriggerResponse();
        
        try {
            // Extract notification data
            Map<String, Object> dataMap = getDataItemsMap();
            String subscriberId = (String) dataMap.get("SUBSCRIBERID");
            
            // Get subscriber
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            
            // Prepare notification
            Map<String, String> notificationData = new HashMap<>();
            notificationData.put("subscriberId", subscriberId);
            notificationData.put("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
            notificationData.put("title", parseContents(event.getSentfrom()));
            notificationData.put("body", parseContents(event.getContents()));
            
            // Send notification
            postNotification(event.getCustom1(), notificationData);
            
        } catch (Exception e) {
            throw new TriggerProcessException(e.getMessage(), e);
        }
        
        return response;
    }
}
```

## API Documentation

### Service Interfaces

The module provides 44 LocalService and 41 RemoteService interfaces:

#### SubscriberLocalService

```java
// CRUD Operations
public Subscriber addSubscriber(Subscriber subscriber) throws SystemException;
public Subscriber updateSubscriber(Subscriber subscriber) throws SystemException;
public Subscriber deleteSubscriber(long subscriberIndex) throws PortalException;
public Subscriber getSubscriber(long subscriberIndex) throws PortalException;

// Finder Methods
public Subscriber getSubscriber(String subscriberId) throws NoSuchSubscriberException;
public List<Subscriber> getSubscribersByMsisdn(String msisdn);
public List<Subscriber> getActiveSubscribers();

// Business Operations
public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate);
public void giftPaymentBalance(String fromId, String toId, double amount);
public Subscriber adjustValidity(Subscriber subscriber, Date expireDate);
```

#### ServicesTransactionsLocalService

```java
// Service Management
public ServicesTransactions activateService(long subscriberId, long planId);
public ServicesTransactions suspendService(long serviceTransactionId);
public ServicesTransactions cancelService(long serviceTransactionId);

// Queries
public List<ServicesTransactions> getActiveServicesOfSubscriber(long subscriberId);
public List<ServicesTransactions> getServicesByEndDate(Date startDate, Date endDate);
```

### LocalServiceUtil Usage

```java
// Direct service access
Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber("SUB123456");

// State management
SubscriberLocalServiceUtil.blockSubscriber(subscriber, new Date());

// Financial operations
SubscriberLocalServiceUtil.giftPaymentBalance("SUB123456", "SUB789012", 100.00);

// Service queries
List<ServicesTransactions> services = 
    ServicesTransactionsLocalServiceUtil.getActiveServicesOfSubscriber(
        subscriber.getSubscriberIndex());
```

## Implementation Details

### Key Implementation Files

#### Model Implementation
- `SubscriberImpl.java`: Core subscriber entity with state validation
- `ServicesTransactionsImpl.java`: Service subscription logic
- `BankInstancesImpl.java`: Wallet management implementation

#### Service Implementation
- `SubscriberLocalServiceImpl.java`: Subscriber business logic
- `ServicesTransactionsLocalServiceImpl.java`: Service lifecycle management
- `BankInstancesLocalServiceImpl.java`: Financial operations

#### Aspects (AOP)
- `SubscriberProvisioningAspect.java`: Automatic provisioning triggers
- `FinancialTransactionsAdvice.java`: Transaction audit logging
- `ServiceStatusUpdateAdvice.java`: Service state change tracking

### Database Interaction Patterns

```java
// Dynamic query example
public List<Subscriber> findExpiredSubscribers(Date expirationDate) {
    Session session = null;
    try {
        session = subscriberPersistence.openSession();
        
        String sql = CustomSQLUtil.get(getClass(), "findExpiredSubscribers");
        SQLQuery query = session.createSQLQuery(sql);
        query.addEntity("Subscriber", SubscriberImpl.class);
        
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(expirationDate);
        
        return query.list();
    } finally {
        subscriberPersistence.closeSession(session);
    }
}
```

### Caching Strategies

Most entities have caching disabled due to frequent updates:
```xml
<entity name="Subscriber" cache-enabled="false">
```

Static configuration entities use caching:
```xml
<entity name="CustomerViewTab" cache-enabled="true">
```

## Usage Examples

### DelegateHandler Usage Examples

#### Add Subscriber Operation

```java
// Create new subscriber
DelegateContext context = new DelegateContext();
context.setValue("msisdn", "1234567890");
context.setValue("email", "john.doe@example.com");
context.setValue("firstName", "John");
context.setValue("lastName", "Doe");
context.setValue("productName", "Basic Plan");
context.setOperationCode("addSubscriber");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    Long subscriberId = (Long) response.getValue("subscriberId");
    String password = (String) response.getValue("password");
    System.out.println("Subscriber created: " + subscriberId);
}
```

#### Service Activation

```java
// Activate service for subscriber
DelegateContext serviceContext = new DelegateContext();
serviceContext.setValue("subscriberId", subscriberId);
serviceContext.setValue("planId", planId);
serviceContext.setValue("serviceOptionId", serviceOptionId);
serviceContext.setOperationCode("activateSubscriberService");

DelegateResponse serviceResponse = DelegateHandler.getInstance().process(serviceContext);

if (serviceresponse.isSucceeded()) {
    Long serviceTransactionId = (Long) serviceResponse.getValue("serviceTransactionId");
    Date endDate = (Date) serviceResponse.getValue("endDate");
}
```

#### Balance Transfer

```java
// Transfer balance between subscribers
DelegateContext transferContext = new DelegateContext();
transferContext.setValue("fromSubscriberId", "SUB123456");
transferContext.setValue("toSubscriberId", "SUB789012");
transferContext.setValue("amount", 50.00);
transferContext.setValue("transferType", "AIRTIME_TRANSFER");
transferContext.setOperationCode("transferBalance");

DelegateResponse transferResponse = DelegateHandler.getInstance().process(transferContext);

if (transferresponse.isSucceeded()) {
    String transferId = (String) transferResponse.getValue("transferId");
    BigDecimal newBalance = (BigDecimal) transferResponse.getValue("fromSubscriberBalance");
}
```

### Direct Service Layer Usage

```java
// Comprehensive subscriber operations
public void manageSubscriber(String msisdn) throws Exception {
    // Find subscriber
    List<Subscriber> subscribers = SubscriberLocalServiceUtil.getSubscribersByMsisdn(msisdn);
    if (subscribers.isEmpty()) {
        return;
    }
    
    Subscriber subscriber = subscribers.get(0);
    
    // Check state
    if (!subscriber.isActiveSubscriber()) {
        throw new AlepoRollBackException(
            SubscriberManagementErrorKeys.KEY_SUBSCRIBER_NOT_ACTIVE);
    }
    
    // Get active services
    List<ServicesTransactions> services = 
        ServicesTransactionsLocalServiceUtil.getActiveServicesOfSubscriber(
            subscriber.getSubscriberIndex());
    
    // Get wallets
    List<BankInstances> wallets = 
        BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(
            subscriber.getSubscriberIndex());
    
    // Calculate total balance
    BigDecimal totalBalance = wallets.stream()
        .map(BankInstances::getBalance)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    
    // Process services
    for (ServicesTransactions service : services) {
        if (isExpiringSoon(service.getEndDate())) {
            // Offer renewal
            renewService(service, subscriber);
        }
    }
}
```

## Dependencies

### Module-Specific Dependencies

```gradle
dependencies {
    // Core ASE modules
    compileOnly project(":modules:utils")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:rating-charging:rating-charging-api")
    compileOnly project(":modules:product-catalog:product-catalog-api")
    compileOnly project(":modules:billing:billing-api")
    compileOnly project(":modules:inventory-management:inventory-management-api")
    compileOnly project(":modules:reseller-management:reseller-management-api")
    compileOnly project(":modules:liferay-extension:liferay-extension-api")
    compileOnly project(":modules:provisioning:provisioning-api")
    
    // Service API
    compile project(":modules:subscriber-management:subscriber-management-api")
    
    // Liferay Portal
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    
    // Third-party libraries
    compileOnly 'commons-lang:commons-lang:2.6'
    compileOnly 'commons-collections:commons-collections:3.2.2'
    compileOnly group: 'org.json', name: 'json', version: '20210307'
    compileOnly group: 'com.google.code.gson', name: 'gson', version: '2.8.5'
    
    // AspectJ for AOP
    ajc group: "org.aspectj", name: "aspectjtools", version: "1.9.5"
    compileInclude group: "org.aspectj", name: "aspectjrt", version: "1.9.5"
}
```

### Inter-Module Dependencies

- **administrator-api**: Pipeline workflow and system configuration
- **product-catalog-api**: Plans and service options
- **billing-api**: Billing policies and payment processing
- **rating-charging-api**: Real-time charging and rating
- **inventory-management-api**: Device and SIM management
- **provisioning-api**: External system provisioning

## Configuration

### OSGi Bundle Configuration

#### API Module (bnd.bnd)
```properties
Bundle-Name: Subscriber Management API
Bundle-SymbolicName: com.alepo.se.crm.subscriber.api
Bundle-Version: 1.0.0
Export-Package: \
    com.alepo.se.crm.subscriber.constants,\
    com.alepo.se.crm.subscriber.enums,\
    com.alepo.se.crm.subscriber.exception,\
    com.alepo.se.crm.subscriber.model,\
    com.alepo.se.crm.subscriber.service
```

#### Service Module (bnd.bnd)
```properties
Bundle-Name: Subscriber Management Service
Bundle-SymbolicName: com.alepo.se.crm.subscriber.service
Bundle-Version: 1.0.0
Liferay-Service: true
-dsannotations-options: inherit
```

### Build Configuration

```gradle
buildService {
    apiDir = "../subscriber-management-api/src/main/java"
    buildNumberIncrement = false
}

compileJava {
    // AspectJ compilation for AOP
    ant.iajc(
        classpath: compileJava.classpath.asPath,
        destDir: compileJava.destinationDir,
        source: compileJava.sourceCompatibility,
        target: compileJava.targetCompatibility
    )
}
```

## Development & Deployment

### Build Commands

```bash
# Navigate to ASE root
cd ase/

# Build service after modifying service.xml
./gradlew modules:subscriber-management:subscriber-management-service:buildService

# Build API module
./gradlew modules:subscriber-management:subscriber-management-api:build

# Build service module
./gradlew modules:subscriber-management:subscriber-management-service:build

# Build entire module
./gradlew modules:subscriber-management:build
```

### Deployment

```bash
# Deploy API module
./gradlew modules:subscriber-management:subscriber-management-api:deploy

# Deploy service module
./gradlew modules:subscriber-management:subscriber-management-service:deploy
```

### Asset Compilation

The module includes AspectJ compilation for cross-cutting concerns:
- Automatic provisioning triggers
- Transaction audit logging
- State change tracking

### Development Workflow

1. Modify `service.xml` for entity changes
2. Run `buildService` to generate code
3. Customize `*Impl.java` files for business logic
4. Create/modify processors for pipeline integration
5. Run quality checks (PMD, Checkstyle)
6. Deploy and test in development environment