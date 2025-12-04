# Alepo Billing Service Module

![Liferay](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java](https://img.shields.io/badge/Java-11-orange.svg)

A comprehensive service layer module for billing operations in the Alepo Service Enabler (ASE) telecommunications platform.

## Module Overview

The Billing Service Module is a critical component of the ASE that manages all financial transactions, invoicing, payment processing, and billing-related operations for telecommunications subscribers. This module provides a robust, multi-tenant billing system with support for multiple currencies, payment methods, and complex billing scenarios.

### Problem Domain

This module addresses the complex billing requirements of telecommunications service providers:

- **Multi-currency billing** with real-time exchange rate conversion
- **Complex payment processing** including partial payments, reversals, and allocations
- **Invoice generation** with template-based PDF creation
- **Cash register management** for retail operations
- **Instalment charges** for service setup fees and equipment
- **Manual billing adjustments** and corrections
- **Comprehensive audit trails** for financial compliance
- **Statistics tracking** for billing performance monitoring

### Business Domain

The billing module handles the financial lifecycle of telecommunications services:
- Payment collection and processing
- Invoice generation and delivery
- Currency conversion for international customers
- Cash management for retail outlets
- Financial reporting and statistics
- Regulatory compliance and audit trails

## Module Features

### Core Billing Operations
- **Payment Processing**: Support for multiple payment methods, partial payments, and payment reversals
- **Invoice Management**: Automated bill generation, PDF creation, and delivery
- **Currency Exchange**: Real-time currency conversion with configurable exchange rates
- **Cash Register Operations**: Point-of-sale functionality for retail environments
- **Payment Allocation**: Automatic and manual allocation of payments to outstanding bills

### Financial Management
- **Multi-currency Support**: Handle billing in different currencies with automatic conversion
- **Instalment Processing**: Support for setup fees and equipment charges paid in instalments
- **Manual Billing**: Administrative tools for billing adjustments and corrections
- **Outstanding Balance Tracking**: Monitor unpaid invoices and payment histories

### Compliance and Auditing
- **Comprehensive Audit Trails**: Track all financial transactions and changes
- **Statistics and Reporting**: Real-time billing performance monitoring
- **Regulatory Compliance**: Maintain detailed records for financial auditing

## Architecture & Components

### Module Structure
```
billing/
├── billing-api/           # Public interfaces and models
├── billing-service/       # Service implementations
├── service.xml           # Entity definitions
└── README.md            # This file
```

### Key Components

#### Service Layer Components
- **LocalService interfaces**: Business logic and data access
- **Service interfaces**: Remote API access for external integration
- **Persistence layer**: Database operations and custom queries
- **Model entities**: Domain objects representing billing data

#### Pipeline Integration
- **Processor classes**: Business workflow execution
- **DelegateHandler integration**: Support for complex operational workflows
- **Context management**: Data passing between workflow steps

#### Invoice Generation
- **BatchInvoiceGenerator**: Multi-threaded invoice processing
- **InvoiceTemplateInf**: Template-based PDF generation
- **InvoicePathUtil**: File system management for invoice storage

### Data Flow Architecture
```
External Request → DelegateHandler → Pipeline Processors → Service Layer → Database
                ↑                                              ↓
            Response ←——————————————————————————————— Business Logic
```

## Model Entities

The billing module defines 16 core entities in service.xml:

### Financial Transactions
- **Bills**: Invoice records with billing periods, amounts, and status
- **Payments**: Payment transactions with methods, amounts, and currency
- **PaymentAllocation**: Links payments to specific bills
- **BillsSections**: Detailed line items within bills

### Currency Management
- **CurrencyExchangeRates**: Exchange rates between currencies
- **InstalmentCharge**: Setup fees and equipment charges

### Cash Management
- **CashRegister**: Cash drawer management for retail operations
- **CashRegisterLedger**: Transaction history for cash operations
- **CashRegisterAudit**: Daily reconciliation records

### System Operations
- **ProvisioningTransaction**: Service activation billing records
- **ManualBilling**: Administrative billing adjustments
- **UserAccumulateDays**: Usage accumulation for billing
- **SystemActionHistory**: Billing system operation logs
- **BillingStatistics**: Performance and execution statistics

### Key Finder Methods

```xml
<!-- Payment-related finders -->
<finder name="UnAllocatedAmount" return-type="Collection">
    <finder-column name="userIndex" />
    <finder-column name="unAllocatedAmount" comparator="&gt;"/>
    <finder-column name="companyId" />
</finder>

<!-- Bill-related finders -->
<finder name="UnPaidAmount" return-type="Collection">
    <finder-column name="userIndex" />
    <finder-column name="unpaidAmount" comparator="&gt;"/>
    <finder-column name="status" />
    <finder-column name="companyId" />
</finder>
```

**Note**: Actual database schema files are maintained in the `modules/database/MySQL` directory.

## Service Layer Implementation

### LocalService Methods

#### Payment Operations
```java
// Post payment against specific invoice
Payments postPaymentByInvoice(Payments payment, long invoiceNumber, 
    String loginUserScreenName, String description, String transactionType,
    String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount);

// Reverse existing payment
DelegateResponse reversePayment(long paymentNumber, String comments, String userId);
```

#### Bill Management
```java
// Retrieve bills for subscriber
List<Bills> getOutstandingInvociesOfSubscriber(long userIndex);

// Get bill amount
float getBillAmount(Long billIndex, long userIndex);
```

#### Currency Conversion
```java
// Convert currency amounts
JSONObject convertCurrency(double amount, String foreignCurrency);

// Convert currency for specific bill
JSONObject convertCurrencyForBill(int subscriberIndex, long billIndex, String foreignCurrency);
```

### Service Implementation Patterns

#### Transaction Management
```java
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.Payments", 
           service = AopService.class)
public class PaymentsLocalServiceImpl extends PaymentsLocalServiceBaseImpl {
    
    public Payments addPayment(Payments payment) throws SystemException {
        // Pre-processing validation
        validatePayment(payment);
        
        // Business logic
        payment.setCreateDate(new Date());
        payment = super.addPayment(payment);
        
        // Post-processing
        updateSubscriberBalance(payment);
        
        return payment;
    }
}
```

#### Error Handling Strategy
```java
try {
    // Payment processing logic
    processPayment(payment);
} catch (AlepoRollBackException are) {
    logger_.error(are.getErrorMessage());
    throw are; // Rollback transaction
} catch (SystemException se) {
    throw new AlepoRollBackException(BillingErrorKeys.KEY_SYSTEM_ERROR, se.getMessage());
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Billing Entity
```xml
<entity name="PaymentMethod" table="paymentmethods" local-service="true">
    <column name="methodId" type="long" primary="true"/>
    <column name="methodName" type="String"/>
    <column name="isActive" type="boolean"/>
    <column name="processingFee" type="double"/>
    <column name="companyId" type="long"/>
    
    <finder name="ActiveMethods" return-type="Collection">
        <finder-column name="isActive" comparator="=" value="true"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

#### Adding Complex Finder Methods
```xml
<finder name="PendingPayments" return-type="Collection">
    <finder-column name="paymentMethod"/>
    <finder-column name="createDate" comparator="&gt;="/>
    <finder-column name="amount" comparator="&gt;"/>
    <finder-column name="companyId"/>
</finder>
```

### Customizing *Impl.java Files

#### Extending Model Implementation (PaymentsImpl.java)
```java
public class PaymentsImpl extends PaymentsBaseImpl {
    
    // Custom business methods
    public boolean isReversible() {
        Date cutoffDate = new Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000);
        return getCreateDate().after(cutoffDate) && getReversalPaymentNumber() == 0;
    }
    
    // Custom validation
    @Override
    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        super.setAmount(amount);
    }
}
```

#### Customizing LocalServiceImpl Classes
```java
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.Bills", 
           service = AopService.class)
public class BillsLocalServiceImpl extends BillsLocalServiceBaseImpl {
    
    // Custom business method
    public List<Bills> getOverdueBills(int daysPastDue) throws SystemException {
        Date cutoffDate = new Date(System.currentTimeMillis() - daysPastDue * 24 * 60 * 60 * 1000);
        
        DynamicQuery query = dynamicQuery()
            .add(PropertyFactoryUtil.forName("dueDate").lt(cutoffDate))
            .add(PropertyFactoryUtil.forName("unpaidAmount").gt(0.0));
            
        return dynamicQuery(query);
    }
    
    // Override standard methods
    @Override
    public Bills addBills(Bills bills) throws SystemException {
        // Validation
        if (bills.getTotal() <= 0) {
            throw new AlepoRollBackException(BillingErrorKeys.KEY_INVALID_BILL_AMOUNT);
        }
        
        // Set default values
        bills.setCreateDate(new Date());
        bills.setStatus(1); // Active
        
        return super.addBills(bills);
    }
}
```

## Pipeline Workflow Documentation

### DelegateHandler Implementation

The billing module integrates with the ASE pipeline workflow system through the DelegateHandler:

```java
// Located in: modules/administrator/administrator-api/src/main/java/com/alepo/se/workflow/handler/DelegateHandler.java
```

#### How Pipeline Workflow Operates
- **Singleton Pattern**: Centralized operation management
- **Multi-tenancy**: Operations keyed by `companyId + "_" + operationName`
- **Sequential Processing**: Processors execute in defined order
- **Context Management**: Data passed between processors via DelegateContext
- **Error Handling**: Automatic rollback on exceptions

### Pipeline Components

#### 1. **Processor** - Java Business Logic Execution
```java
@Component(service = RequestProcessorAbstract.class)
public class CurrencyConverterProcessor extends RequestProcessorAbstract {
    
    public CurrencyConverterProcessor() throws Exception {
        super(null, false);
    }

    @Override
    public DelegateResponse processRequest(DelegateContext ctx) {
        // Extract parameters
        float amount = GetterUtil.getFloat((String) ctx.getValue("amount"));
        String foreignCurrency = GetterUtil.getString((String) ctx.getValue("exchangeCurrency"));
        
        // Business logic
        JSONObject result = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(amount, foreignCurrency);
        
        // Set response
        DelegateResponse response = getNewResponseObject();
        response.setValue("convertedAmount", result.getString("totalAmountToPost"));
        response.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        
        return response;
    }
}
```

#### 2. **Bean Shell** - Script-Based Processing
```javascript
// Dynamic validation logic
if (ctx.getValue("amount") > 1000) {
    ctx.setValue("requiresApproval", true);
    ctx.setValue("approvalLevel", "manager");
}
```

#### 3. **Error Code** - Conditional Error Handling
```
ErrorCondition@|@900100100@|@ctx.getValue("paymentMethod") == 1
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.billing.processor.ValidateCashPaymentProcessor@|@
</errorCodeProcessors>
```

#### 4. **Operation** - High-Level Business Operations
Complex multi-step business processes combining processors and conditions.

### Pipeline Example Analysis

**Invoice Generation Pipeline:**
```
[generateBatchInvoice][Generate PDF invoice for billing]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@billIndex
JavaProcessor@|@com.alepo.se.crm.billing.processor.ValidateBillProcessor@|@
JavaProcessor@|@com.alepo.se.reports.processor.GenerateInvoicePDFProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900200100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@invoicePath|pdfSize
```

### Using Pipeline Workflow

#### DelegateHandler Usage Pattern
```java
// From InvoiceGeneratorThread.java
DelegateContext reportContext = new DelegateContext();
reportContext.setOperationCode("generateBatchInvoice");
reportContext.setValue("billIndex", bills.getBillIndex());
reportContext.setValue("design-file", "fetchFromSubscriberBillingPolicy");
reportContext.setValue("billSubscriberIndex", bills.getUserIndex());
reportContext.setValue("vatPercentage", ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "Message.properties"));

DelegateResponse response = DelegateHandler.getInstance().process(reportContext);

if (response.getStatusCode() == 0) {
    bills.setInvoicePath(response.getValue("invoicePath").toString());
    BillsLocalServiceUtil.updateBills(bills);
} else {
    logger.error("Invoice generation failed: " + response.getStatusMessage());
}
```

#### Context Management Patterns
```java
// Setting context values for downstream processors
ctx.setValue("subscriberId", payment.getUserIndex());
ctx.setValue("paymentAmount", payment.getAmount());
ctx.setValue(Payments.class.getName(), payment);

// Extracting context values in processors
long subscriberIndex = GetterUtil.getLong((String) ctx.getValue("subscriberId"));
Payments payment = (Payments) ctx.getValue(Payments.class.getName());
String operation = ctx.getOperationCode();
```

## Processor Classes

### Writing Custom Processors

#### Base Processor Implementation
```java
@Component(service = RequestProcessorAbstract.class)
public class PaymentValidationProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(PaymentValidationProcessor.class);
    
    public PaymentValidationProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "PaymentValidationProcessor";
        DelegateResponse response = DelegateResponse.createResponse();
        
        try {
            // Extract payment data
            Payments payment = (Payments) ctx.getValue(Payments.class.getName());
            double amount = GetterUtil.getDouble(ctx.getValue("amount"));
            
            // Validation logic
            if (payment == null || amount <= 0) {
                response.setStatusKey(operation, BillingErrorKeys.KEY_INVALID_PAYMENT_AMOUNT);
                return response;
            }
            
            // Business validation
            validatePaymentLimits(payment, amount);
            validatePaymentMethod(payment.getPaymentMethod());
            
            // Success response
            response.setStatusKey(operation, BillingErrorKeys.KEY_SUCCESS);
            
        } catch (AlepoRollBackException are) {
            response.setStatus(ctx.getOperationCode(), are);
        } catch (Exception e) {
            _log.error("Error in PaymentValidationProcessor", e);
            response.setStatusKey(operation, BillingErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }
        
        return response;
    }
    
    private void validatePaymentLimits(Payments payment, double amount) throws AlepoRollBackException {
        // Implementation specific validation
        if (amount > 10000 && payment.getPaymentMethod() == 1) { // Cash payment
            throw new AlepoRollBackException(BillingErrorKeys.KEY_PAYMENT_LIMIT_EXCEEDED);
        }
    }
}
```

#### Error Handling Patterns
```java
// Standard error handling in processors
try {
    // Business logic execution
    processPaymentValidation(ctx);
} catch (NoSuchPaymentsException e) {
    response.setStatusKey(operation, BillingErrorKeys.KEY_INVALID_PAYMENTNO);
    return response;
} catch (AlepoRollBackException e) {
    response.setStatus(ctx.getOperationCode(), e);
    return response;
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    response.setStatusKey(operation, BillingErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
    return response;
}
```

#### DelegateContext Usage Examples
```java
// From CashRegisterProcessor.java - Context extraction pattern
Long cashRegisterIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("primaryKey")));
CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);

// Security validation using context
if (!ctx.getUser().getScreenName().equalsIgnoreCase(cashRegister.getAssignedTo())) {
    delegateResponse.setStatusKey(ctx.getOperationCode(), BillingErrorKeys.KEY_OPERATION_NOT_ALLOWED);
    return delegateResponse;
}
```

## API Documentation

### Service Interface Methods

#### PaymentsLocalService
```java
// Core payment operations
public Payments addPayments(Payments payments) throws SystemException;
public Payments updatePayments(Payments payments) throws SystemException;
public Payments deletePayments(long paymentNumber) throws PortalException, SystemException;

// Business methods
public Payments postPaymentByInvoice(Payments payment, long invoiceNumber, 
    String loginUserScreenName, String description, String transactionType,
    String paymentCurrency, boolean partialInvoicePayment, double partialPaymentAmount) 
    throws AlepoRollBackException, SystemException;

public DelegateResponse reversePayment(long paymentNumber, String comments, String userId) 
    throws AlepoRollBackException, SystemException;

// Query methods
public List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId);
public List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId);
```

#### BillsLocalService
```java
// Bill management
public Bills addBills(Bills bills) throws SystemException;
public Bills updateBills(Bills bills) throws SystemException;

// Business queries
public Bills getBills(Long billIndex, long userIndex) throws PortalException, SystemException;
public List<Bills> getOutstandingInvociesOfSubscriber(long userIndex) throws PortalException, SystemException;
public float getBillAmount(Long billIndex, long userIndex) throws PortalException, SystemException;

// Finder methods
public List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId);
public List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId);
```

#### CurrencyExchangeRatesLocalService
```java
// Currency operations
public JSONObject convertCurrency(double amount, String foreignCurrency) throws AlepoRollBackException;
public JSONObject convertCurrencyForBill(int subscriberIndex, long billIndex, String foreignCurrency) 
    throws AlepoRollBackException, SystemException;

// Exchange rate management
public CurrencyExchangeRates addCurrencyExchangeRates(CurrencyExchangeRates currencyExchangeRates) throws SystemException;
public List<CurrencyExchangeRates> findByCompanyId(long companyId);
```

### Usage Examples

#### Processing Payment
```java
try {
    // Create payment
    Payments payment = PaymentsLocalServiceUtil.createPayments(0L);
    payment.setUserIndex(subscriberIndex);
    payment.setAmount(paymentAmount);
    payment.setPaymentMethod(1); // Cash
    payment.setPaymentCurrency("USD");
    
    // Post payment against invoice
    Payments processedPayment = PaymentsLocalServiceUtil.postPaymentByInvoice(
        payment, invoiceNumber, "admin", "Customer payment", "PAYMENT", "USD", false, 0.0);
        
    logger.info("Payment processed: " + processedPayment.getPaymentNumber());
    
} catch (AlepoRollBackException are) {
    logger.error("Payment failed: " + are.getErrorMessage());
} catch (SystemException se) {
    logger.error("System error during payment", se);
}
```

#### Currency Conversion
```java
try {
    // Convert amount to foreign currency
    JSONObject conversion = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(100.0, "EUR");
    
    double convertedAmount = conversion.getDouble("totalAmountToPost");
    double exchangeRate = conversion.getDouble("exchangeRate");
    String appliedDate = conversion.getString("appiledExchangeRateDate");
    
    logger.info("Converted: $100 = €" + convertedAmount + " (Rate: " + exchangeRate + ")");
    
} catch (AlepoRollBackException are) {
    logger.error("Currency conversion failed: " + are.getErrorMessage());
}
```

#### Generating Invoice via Pipeline
```java
DelegateContext context = new DelegateContext();
context.setOperationCode("generateBatchInvoice");
context.setValue("billIndex", billIndex);
context.setValue("billSubscriberIndex", subscriberIndex);
context.setValue("design-file", "defaultInvoiceTemplate");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String invoicePath = response.getValue("invoicePath").toString();
    logger.info("Invoice generated: " + invoicePath);
} else {
    logger.error("Invoice generation failed: " + response.getStatusMessage());
}
```

## Implementation Details

### Audit Trail Integration

The billing module implements comprehensive audit trails using AspectJ:

```java
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AuditTrailAspect {
    
    @AfterReturning(
        pointcut = "within(com.alepo.se.crm.billing.service.base.*) && execution(* com.alepo.se.crm.billing.service.base.*ServiceBaseImpl.add*(..))",
        returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }
}
```

### Multi-tenancy Support

All entities include `companyId` for tenant isolation:

```java
// Automatic tenant filtering in finders
public List<Payments> findByCompanyId(long companyId) {
    return billsPersistence.findByCompanyId(CompanyThreadLocal.getCompanyId());
}
```

### Caching Strategy

Entities are configured with caching disabled for real-time consistency:

```xml
<entity name="Payments" table="payments" local-service="true" cache-enabled="false">
```

### Database Interaction Patterns

#### Dynamic Queries
```java
DynamicQuery query = PaymentsLocalServiceUtil.dynamicQuery()
    .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
    .add(PropertyFactoryUtil.forName("unAllocatedAmount").gt(0.0))
    .addOrder(OrderFactoryUtil.desc("createDate"));

List<Payments> unallocatedPayments = (List<Payments>) PaymentsLocalServiceUtil.dynamicQuery(query);
```

#### Custom SQL Queries
```xml
<!-- In custom-sql/default.xml -->
<sql id="com.alepo.se.crm.billing.service.persistence.impl.CustomQueryFinder.queryResultSet">
    <![CDATA[
        SELECT * FROM systemconfigurations where configKey = ?
    ]]>
</sql>
```

## Dependencies

### Module-Specific Dependencies

#### Core ASE Dependencies
```gradle
// Administrator API for workflow integration
compileOnly project(":modules:administrator:administrator-api")

// Rating and charging integration
compile project(":modules:rating-charging:rating-charging-api")

// Product catalog for billing policies
compile project(":modules:product-catalog:product-catalog-api")

// Utility classes
compileOnly project(":modules:utils")
```

#### Liferay Platform Dependencies
```gradle
compileOnly group: "com.liferay.portal", name: "release.portal.api"
compileOnly group: "com.liferay.portal", name: "com.liferay.portal.kernel"
```

#### Third-Party Libraries
```gradle
compileOnly 'commons-lang:commons-lang:2.6'
compileOnly 'commons-collections:commons-collections:3.2.2'
compileOnly group: 'org.json', name: 'json', version: '20210307'
compileOnly group: 'com.google.code.gson', name: 'gson', version: '2.8.5'
```

#### AspectJ Support
```gradle
ajc group: "org.aspectj", name: "aspectjtools", version: "1.9.5"
compileInclude group: "org.aspectj", name: "aspectjrt", version: "1.9.5"
compileInclude group: "org.aspectj", name: "aspectjweaver", version: "1.9.5"
```

### Inter-Module Dependencies

- **Administrator Module**: Workflow handling, error management, configuration
- **Rating-Charging Module**: Service charging and rating calculations
- **Product-Catalog Module**: Billing policies and service definitions
- **Utils Module**: Common utilities and helper classes

### OSGi Service Dependencies

```java
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.Payments", 
           service = AopService.class)
```

## Configuration

### Build Configuration

#### API Module (billing-api/build.gradle)
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:utils")
    compile project(":modules:rating-charging:rating-charging-api")
}
```

#### Service Module (billing-service/build.gradle)
```gradle
buildService {
    apiDir = "../billing-api/src/main/java"
    buildNumberIncrement = false
}

// AspectJ compilation
compileJava {
    doLast {
        ant.taskdef classpath: configurations.ajc.asPath, 
                   resource: "org/aspectj/tools/ant/taskdefs/aspectjTaskdefs.properties"
        ant.iajc(classpath: compileJava.classpath.asPath, 
                destDir: compileJava.destinationDir, 
                source: compileJava.sourceCompatibility, 
                target: compileJava.targetCompatibility,
                XlintFile: "src/main/resources/com/alepo/se/crm/billing/aspectj/Xlint.properties")
    }
}
```

### Liferay Configuration Files

#### OSGi Bundle Configuration (billing-api/bnd.bnd)
```properties
Bundle-Name: Alepo Billing API
Bundle-SymbolicName: com.alepo.se.crm.billing.api
Bundle-Version: 12.3.2
Export-Package:\
    com.alepo.se.crm.billing.exception,\
    com.alepo.se.crm.billing.model,\
    com.alepo.se.crm.billing.service,\
    com.alepo.se.crm.billing.service.persistence,\
    com.alepo.se.crm.billing.invoice,\
    com.alepo.se.crm.billing.processor
```

#### Service Bundle Configuration (billing-service/bnd.bnd)
```properties
Bundle-Name: Alepo Billing Service
Bundle-SymbolicName: com.alepo.se.crm.billing.service
Liferay-Require-SchemaVersion: 1.0.0
Liferay-Service: true
Export-Package:\
    com.alepo.se.crm.billing.model.impl*
Import-Package:\
    !org.aspectj.runtime.internal,\
    com.alepo.se.administrator.utils*,\
    *
DynamicImport-Package: *
```

### Service Builder Configuration

The service.xml file defines:
- **Namespace**: `billing`
- **Package Path**: `com.alepo.se.crm.billing`
- **Dependency Injector**: `ds` (Declarative Services)
- **Cache Settings**: Disabled for real-time consistency

## Development & Deployment

### Module Build Process

#### Standard Development Workflow
```bash
# Navigate to ASE workspace
cd ase/

# Build billing API module
./gradlew :modules:billing:billing-api:build

# Build billing service module  
./gradlew :modules:billing:billing-service:build

# Generate service layer after service.xml changes
./gradlew :modules:billing:billing-service:buildService

# Deploy both modules
./gradlew :modules:billing:billing-api:deploy
./gradlew :modules:billing:billing-service:deploy
```

#### Service Builder Workflow
```bash
# After modifying service.xml
./gradlew :modules:billing:billing-service:buildService

# Verify generated files
ls modules/billing/billing-api/src/main/java/com/alepo/se/crm/billing/model/
ls modules/billing/billing-service/src/main/java/com/alepo/se/crm/billing/service/impl/

# Build and deploy updated services
./gradlew :modules:billing:build :modules:billing:deploy
```

#### Quality Assurance
```bash
# Run code quality checks
./gradlew :modules:billing:check

# Generate test reports
./gradlew :modules:billing:test

# Create JavaDoc documentation
./gradlew :modules:billing:javadoc
```

### Deployment Configurations

#### Development Environment
```bash
./gradlew :modules:billing:deploy -Pliferay.workspace.environment=dev
```

#### Production Environment
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL
```

#### Hot Deployment for Development
```bash
# Quick module update during development
./gradlew :modules:billing:billing-service:clean :modules:billing:billing-service:build :modules:billing:billing-service:deploy
```

### Asset Compilation

The module includes:
- **Service interfaces** generation from service.xml
- **Model classes** with persistence support
- **AspectJ weaving** for audit trail functionality
- **Multi-database support** (MySQL, Oracle)
- **OSGi bundle** creation with proper dependencies

### Environment Variables

Required environment variables:
- `LIFERAY_HOME`: Liferay portal installation directory
- `JAVA_HOME`: Java development kit location

### Module Testing

#### Unit Testing Approach
```java
@Test
public void testPaymentProcessing() throws Exception {
    // Create test payment
    Payments payment = PaymentsLocalServiceUtil.createPayments(0L);
    payment.setUserIndex(12345L);
    payment.setAmount(100.0);
    payment.setPaymentMethod(1);
    
    // Process payment
    Payments processedPayment = PaymentsLocalServiceUtil.addPayments(payment);
    
    // Verify results
    assertNotNull(processedPayment);
    assertTrue(processedPayment.getPaymentNumber() > 0);
    assertEquals(100.0, processedPayment.getAmount(), 0.01);
}
```

#### Integration Testing
```java
@Test
public void testInvoiceGeneration() throws Exception {
    DelegateContext context = new DelegateContext();
    context.setOperationCode("generateBatchInvoice");
    context.setValue("billIndex", 12345L);
    
    DelegateResponse response = DelegateHandler.getInstance().process(context);
    
    assertTrue(response.isSucceeded());
    assertNotNull(response.getValue("invoicePath"));
}
```

**JavaDoc Reference**: Detailed API documentation is available in `/docs/javadocs/` directory after running the javadoc task.

---

## Summary

The Billing Service Module provides a comprehensive, enterprise-grade billing solution for telecommunications service providers. With its robust service layer architecture, pipeline workflow integration, and extensive customization capabilities, it serves as the financial backbone of the ASE platform.

Key strengths include:
- **Comprehensive billing operations** with multi-currency support
- **Scalable architecture** with OSGi and Liferay integration  
- **Extensive customization** through service.xml and implementation classes
- **Pipeline workflow** support for complex business processes
- **Audit trails and compliance** features for financial operations
- **Performance optimization** with caching and batch processing

For novice developers, this module demonstrates best practices in:
- Service layer design patterns
- Pipeline processor development
- Error handling strategies
- Multi-tenant architecture
- Database interaction patterns
- OSGi component development