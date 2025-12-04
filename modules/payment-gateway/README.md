# Payment Gateway Service Module

![Liferay](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java](https://img.shields.io/badge/Java-11-orange.svg)

A comprehensive payment processing service module for the Alepo Service Enabler (ASE) platform that provides multi-gateway payment integration, transaction logging, and automated retry mechanisms.

## Module Overview

The Payment Gateway Service Module is a critical component of the ASE platform that handles online payment processing through multiple payment gateways. It provides a unified interface for processing both hosted payments (redirect-based) and server-to-server (S2S) direct API payments, with comprehensive logging, retry mechanisms, and seamless integration with the broader ASE ecosystem.

**Problem it solves**: Enables flexible, multi-gateway payment processing with robust error handling, transaction logging, and automatic retry capabilities for failed payments. The module abstracts payment gateway complexities and provides a standardized interface for payment operations across different gateway providers.

**Business domain**: Financial Transaction Processing, Payment Gateway Management, Online Payment Operations

## Module Features

- **Multi-Gateway Support**: Configure and manage multiple payment gateways simultaneously
- **Dual Payment Modes**: Support for both hosted (redirect) and server-to-server payment processing
- **Comprehensive Logging**: Complete transaction audit trail with request/response parameter tracking
- **Automated Retry Processing**: Configurable retry mechanisms for failed and pending payments
- **Hash Validation**: Multiple hash calculation methods for secure transaction validation
- **BeanShell Scripting**: Dynamic parameter processing and response handling through scripts
- **Notification Integration**: Automated success/failure notifications through the notification service
- **Post-Payment Workflows**: Configurable pipeline operations for post-payment processing
- **Direct Debit Support**: Automated direct debit processing with multi-threading
- **Response Validation**: Advanced response validation with configurable validation URLs
- **Transaction Fee Management**: Support for transaction fee calculation and tracking
- **Multi-Tenant Support**: Full multi-tenancy with company-level isolation

## Architecture & Components

### Module Structure
```
payment-gateway/
├── payment-gateway-api/          # Interface and model definitions
│   ├── processors/              # Business logic processors
│   ├── util/                   # Utility classes and helper methods
│   ├── response/               # Response handling classes
│   ├── model/                  # Entity interfaces (auto-generated)
│   └── service/               # Service interfaces (auto-generated)
└── payment-gateway-service/     # Service implementation
    ├── service.xml             # Entity definitions
    ├── model/impl/            # Entity implementations
    └── service/impl/          # Service implementations
```

### Key Components

#### **Service Layer Components**
- **LocalService Interfaces**: Payment gateway configuration, logs, and parameter management
- **Persistence Layer**: Auto-generated persistence for all entities with finder methods
- **Service Implementations**: Custom business logic in `*LocalServiceImpl` classes

#### **Processor Classes**
- **S2SPaymentProcessor**: Direct API payment processing
- **ProcessHostedPaymentProcessor**: Hosted payment response handling
- **CreatePaymentLogProcessor**: Payment log creation and initialization
- **HostedPaymentParameterProcessor**: Parameter preparation for hosted payments

#### **Utility Classes**
- **PaymentGatewayUtil**: Core payment processing utility
- **EncryptUtil**: Parameter encryption/decryption
- **ResponseParserUtil**: Response parsing and validation

#### **Scheduled Components**
- **PendingPaymentProcessor**: Automated retry processing for failed payments
- **DirectDebitService**: Multi-threaded direct debit processing

## Model Entities

The module defines six core entities in `service.xml` for comprehensive payment management:

### PaymentGatewayConfig
**Purpose**: Central configuration for payment gateways
```java
// Key fields from service.xml
gatewayIndex (Primary Key)
gatewayName, gatewayURL, gatewayIdentifier
isEnabled, gatewayType
parametersBeanshell, hashBeanShell, responseBeanShell
hashEnabled, hashMethod, responseValidationEnabled
hostedPostPaymentOperation, s2sPostAmountOperation
numberOfRetries, retryProcessingEnabled
paymentSuccessNotifications, paymentFailedNotifications
```

**Finder Methods**:
- `findByName(gatewayName, companyId)` - Gateway lookup by name
- `findByCompanyId(companyId)` - All gateways for a company

### PaymentGatewayParameters
**Purpose**: Configurable parameters for each gateway
```java
// Key fields
parameterIndex (Primary Key), gatewayIndex
parameterName, parameterValue, requestParam
```

**Finder Methods**:
- `fetchByGatewayIndex(gatewayIndex, companyId)` - Parameters for specific gateway

### WebPaymentLogs
**Purpose**: Central transaction logging and status tracking
```java
// Key transaction fields
paymentLogIndex (Primary Key), gatewayIndex, userIndex
amount, paymentStatus, paymentDate
txn_ref, retryCount, transactionFee
paymentGatewayCode, paymentGatewayMessage
postAmountStatusCode, postAmountMessage
```

### WebPaymentRequestParams & WebPaymentResponseParams
**Purpose**: Store detailed request/response parameters for each transaction
- Linked to `WebPaymentLogs` via `paymentLogIndex`
- Enable complete transaction audit trail

### WebPaymentRetryResponse
**Purpose**: Log retry attempts and responses
- Tracks retry processing for failed payments
- Stores retry response details and processing dates

## Service Layer Implementation

### LocalService Methods

The module provides comprehensive service methods for payment gateway management:

```java
// Gateway configuration
PaymentGatewayConfig gateway = PaymentGatewayConfigLocalServiceUtil.findByName("PayPal");

// Parameter retrieval
List<PaymentGatewayParameters> params = PaymentGatewayParametersLocalServiceUtil
    .fetchByGatewayIndex(gatewayIndex, companyId);

// Transaction logging
WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(paymentLogIndex);

// Request/Response parameters
List<WebPaymentRequestParams> requestParams = WebPaymentRequestParamsLocalServiceUtil
    .findByPaymentLogIndex(paymentLogIndex, companyId);
```

### Service Implementation Patterns

Custom service implementations follow standard Liferay patterns with multi-tenant support:

```java
// Example from PaymentGatewayConfigLocalServiceImpl
@Override
public PaymentGatewayConfig findByName(String gatewayName, long companyId) 
    throws NoSuchPaymentGatewayConfigException {
    return paymentGatewayConfigPersistence.findByName(gatewayName, companyId);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

The payment gateway entities are defined in `service.xml` with specific patterns:

```xml
<entity name="PaymentGatewayConfig" table="PaymentGatewayConfig" 
        local-service="true" cache-enabled="false" remote-service="false">
    <column name="companyId" type="long"/>
    <column name="gatewayIndex" type="long" primary="true" db-name="gatewayIndex" />
    <column name="gatewayName" type="String" db-name="gatewayName" />
    <!-- Additional configuration columns -->
    
    <finder name="Name" return-type="PaymentGatewayConfig" unique="true">
        <finder-column name="gatewayName" />
        <finder-column name="companyId" />
    </finder>
</entity>
```

### Customizing *Impl.java Files

**Model Implementation Example** (PaymentGatewayConfigImpl.java):
```java
public class PaymentGatewayConfigImpl extends PaymentGatewayConfigBaseImpl {
    // Add custom business methods
    public boolean isRetryEnabled() {
        return isRetryProcessingEnabled() && getNumberOfRetries() > 0;
    }
    
    public boolean requiresHashValidation() {
        return isHashEnabled() && Validator.isNotNull(getHashMethod());
    }
}
```

**Service Implementation Example** (WebPaymentLogsLocalServiceImpl.java):
```java
@Component(property = "model.class.name=com.alepo.se.crm.pg.model.WebPaymentLogs",
           service = AopService.class)
public class WebPaymentLogsLocalServiceImpl extends WebPaymentLogsLocalServiceBaseImpl {
    
    @Override
    public WebPaymentLogs addWebPaymentLogs(WebPaymentLogs webPaymentLogs) throws SystemException {
        // Pre-processing validation
        if (webPaymentLogs.getPaymentDate() == null) {
            webPaymentLogs.setPaymentDate(new Date());
        }
        
        return super.addWebPaymentLogs(webPaymentLogs);
    }
    
    // Custom business method
    public List<WebPaymentLogs> getPendingPaymentsByGateway(long gatewayIndex, long companyId) {
        return webPaymentLogsPersistence.findByGatewayAndStatus(
            gatewayIndex, S2STransactionResponse.PAYMENT_STATUS.PENDING.getValue(), companyId);
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The payment gateway module integrates with the ASE pipeline workflow system through the DelegateHandler framework. Payment processing operations are executed as sequential pipeline steps.

### Pipeline Components

#### **Processor** - Java Business Logic Execution
```java
@Component(service = RequestProcessorAbstract.class)
public class S2SPaymentProcessor extends RequestProcessorAbstract {
    
    public S2SPaymentProcessor() throws Exception {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = new DelegateResponse();
        // Payment processing logic
        return response;
    }
}
```

#### **Bean Shell** - Dynamic Script Processing
Payment gateways support BeanShell scripts for dynamic parameter processing:
- `parametersBeanshell`: Request parameter preparation
- `hashBeanShell`: Hash calculation logic
- `responseBeanShell`: Response processing and validation

#### **Error Code** - Payment Status Validation
```java
// Payment status validation in processors
if (paymentResponse.getPaymentStatus() == S2STransactionResponse.PAYMENT_STATUS.APPROVED) {
    response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
} else {
    response.setStatusKey(operation, PaymentGatewayCodes.CODE_PAYMENT_FAILED);
}
```

#### **Operation** - Post-Payment Workflows
Payment gateways trigger configurable operations after successful payments:
- `hostedPostPaymentOperation`: For hosted payment completions
- `s2sPostAmountOperation`: For S2S payment completions

### Pipeline Example Analysis

**S2S Payment Processing Pipeline**:
```
[processS2SPayment][Server-to-server payment processing]
JavaProcessor@|@com.alepo.se.crm.pg.processors.S2SPaymentProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900200100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.pg.processors.PaymentRollbackProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@paymentId|transactionId|status
```

### Using Pipeline Workflow

**DelegateHandler Usage Example**:
```java
// From S2SPaymentProcessor.java
DelegateContext context = new DelegateContext();
context.setValue("paymentId", paymentLog.getPaymentLogIndex());
context.setValue("amount", paymentLog.getAmount() + "");
context.setValue("transactionFee", paymentLog.getTransactionFee() + "");
context.setOperationCode(gatewayConfig.getS2sPostAmountOperation());
context.setValue(Subscriber.class.getName(), subscriberObj);

DelegateResponse delegateResponse = DelegateHandler.getInstance()
    .process(context, gatewayConfig.getS2sPostAmountOperation());
```

## Processor Classes

### Writing Custom Processors

**Base Processor Structure**:
```java
@Component(service = RequestProcessorAbstract.class)
public class CustomPaymentProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(CustomPaymentProcessor.class);
    
    public CustomPaymentProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomPaymentProcessor";
        DelegateResponse response = DelegateResponse.createResponse();
        
        try {
            // Extract payment data
            WebPaymentLogs paymentLog = (WebPaymentLogs) ctx.getValue(WebPaymentLogs.class.getName());
            
            // Process payment logic
            processPaymentLogic(paymentLog, ctx);
            
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        } catch (Exception e) {
            _log.error("Error in " + operation, e);
            response.setStatusKey(operation, PaymentGatewayCodes.CODE_PAYMENT_FAILED, e.getMessage());
        }
        
        return response;
    }
}
```

**Context Usage Patterns**:
```java
// Extract payment parameters
Map<String, String> processedKeyParams = PaymentGatewayUtil.getInstance()
    .decryptMap(ctx.getKeyparamMap());
long gatewayIndex = GetterUtil.getLong(processedKeyParams.get("gatewayIndex"));
String subscriberId = ctx.getStringValue("subscriberId");

// Set response data
ctx.setValue("transactionId", paymentResponse.getTransactionId());
ctx.setValue("paymentStatus", paymentResponse.getPaymentStatus().getValue());
```

**Error Handling Patterns**:
```java
try {
    // Payment processing logic
    S2STransactionResponse paymentResponse = PaymentGatewayUtil.getInstance()
        .processS2SPayment(paymentLog, gatewayConfig, processedKeyParams, subscriberObj, subscriberDetailObj);
        
} catch (NoSuchSubscriberException e) {
    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_FOUND);
} catch (AlepoCustomException e) {
    response.setStatusKey(operation, e.getErrorKey(), e.getMessage());
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR, e.getMessage());
}
```

## API Documentation

### Core Service Interfaces

#### PaymentGatewayConfigLocalService
- `findByName(String gatewayName, long companyId)` - Find gateway by name
- `addPaymentGatewayConfig(PaymentGatewayConfig config)` - Add new gateway configuration
- `updatePaymentGatewayConfig(PaymentGatewayConfig config)` - Update gateway settings

#### WebPaymentLogsLocalService
- `addWebPaymentLogs(WebPaymentLogs paymentLog)` - Create payment transaction log
- `updateWebPaymentLogs(WebPaymentLogs paymentLog)` - Update payment status
- `getWebPaymentLogs(long paymentLogIndex)` - Retrieve payment log by ID

#### PaymentGatewayParametersLocalService
- `fetchByGatewayIndex(long gatewayIndex, long companyId)` - Get gateway parameters

### Utility API

#### PaymentGatewayUtil
```java
// Core payment processing methods
public S2STransactionResponse processS2SPayment(WebPaymentLogs paymentLog, 
    PaymentGatewayConfig gatewayConfig, Map<String, String> params,
    Subscriber subscriber, SubscriberDetail subscriberDetail);

public Map<String, String> encryptMap(Map<String, String> inputMap);
public Map<String, String> decryptMap(Map<String, String> inputMap);

public void setNotifications(String notificationConfig, WebPaymentLogs paymentLog, 
    Subscriber subscriber);
```

## Implementation Details

### Payment Status Management

The module uses a comprehensive payment status enum:

```java
public enum PAYMENT_STATUS {
    APPROVED(0),          // Payment successful
    DECLINED(1),          // Payment declined by gateway
    FAILED(2),            // Payment processing failed
    NOTPROCESSED(-1),     // Payment not yet processed
    CANCELLED(3),         // Payment cancelled by user
    PROCESSING(4),        // Payment in progress
    PENDING(5),           // Payment pending validation
    POSTPROCESSFAILED(6), // Post-payment processing failed
    MANUALLYPROCESSED(7)  // Manual intervention required
}
```

### Hash Validation System

Multiple hash calculation methods are supported:
- MD5, SHA-1, SHA-256 hash algorithms
- Configurable hash parameter inclusion
- Request and response hash validation
- BeanShell-based custom hash logic

### Retry Processing Mechanism

**Automated Retry Logic** (from PendingPaymentProcessor.java):
```java
public void processScheduledEvent(String entityIndex, String jobName) {
    PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(entityIndex);
    String retryProcessingQuery = ConfUtil.getInstance()
        .getKeyValue("PaymentGatewayConfig", "RetryProcessingQuery", "");
    
    int limit = 10000;
    int offset = 0;
    
    // Process pending payments in batches
    List queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(retryProcessingQuery, offset, limit);
    for (Object obj : queryResultSet) {
        // Retry individual payment
        processRetryPayment(paymentLogIndex, gatewayConfig);
    }
}
```

### BeanShell Integration

Payment gateways support dynamic scripting for:
- **Parameter Processing**: Dynamic request parameter generation
- **Hash Calculation**: Custom hash logic implementation
- **Response Validation**: Dynamic response processing rules

### Notification Integration

```java
// From PaymentGatewayUtil
public void setNotifications(String notificationConfig, WebPaymentLogs paymentLog, Subscriber subscriber) {
    if (Validator.isNotNull(notificationConfig)) {
        TriggerRequest triggerRequest = new TriggerRequest();
        triggerRequest.setSubscriberIndex(subscriber.getSubscriberIndex());
        triggerRequest.setNotificationTemplate(notificationConfig);
        
        // Add payment details to notification data
        List<DataItem> dataItems = new ArrayList<>();
        dataItems.add(new DataItem("amount", String.valueOf(paymentLog.getAmount())));
        dataItems.add(new DataItem("transactionRef", paymentLog.getTxn_ref()));
        
        NotificationServiceUtil.triggerNotification(triggerRequest);
    }
}
```

## Usage Examples

### Basic Payment Gateway Configuration

```java
// Create new payment gateway configuration
PaymentGatewayConfig gateway = PaymentGatewayConfigLocalServiceUtil
    .createPaymentGatewayConfig(CounterLocalServiceUtil.increment());

gateway.setCompanyId(companyId);
gateway.setGatewayName("PayPal");
gateway.setGatewayURL("https://www.paypal.com/cgi-bin/webscr");
gateway.setIsEnabled(true);
gateway.setGatewayType(1); // Hosted gateway
gateway.setHashEnabled(true);
gateway.setHashMethod("MD5");
gateway.setResponseValidationEnabled(true);
gateway.setNumberOfRetries(3);
gateway.setRetryProcessingEnabled(true);

PaymentGatewayConfigLocalServiceUtil.addPaymentGatewayConfig(gateway);
```

### S2S Payment Processing

```java
// Initialize payment context
DelegateContext context = new DelegateContext();
context.setValue("gatewayIndex", gatewayIndex);
context.setValue("subscriberId", subscriberId);
context.setValue("amount", paymentAmount);
context.setValue("currency", "USD");
context.setOperationCode("processS2SPayment");

// Process payment through pipeline
DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String transactionId = context.getStringValue("transactionId");
    String paymentStatus = context.getStringValue("paymentStatus");
    // Handle successful payment
} else {
    String errorMessage = response.getStatusMessage();
    // Handle payment failure
}
```

### Hosted Payment Parameter Generation

```java
// Prepare hosted payment parameters
DelegateContext context = new DelegateContext();
context.setValue("gatewayIndex", gatewayIndex);
context.setValue("subscriberId", subscriberId);
context.setValue("amount", "100.00");
context.setValue("returnURL", "https://mysite.com/payment/success");
context.setValue("cancelURL", "https://mysite.com/payment/cancel");
context.setOperationCode("prepareHostedPayment");

DelegateResponse response = DelegateHandler.getInstance().process(context);
String paymentURL = context.getStringValue("paymentURL");
Map<String, String> formParams = response.getKeyparamMap();
```

### Payment Log Retrieval and Analysis

```java
// Retrieve payment logs for a subscriber
List<WebPaymentLogs> paymentHistory = WebPaymentLogsLocalServiceUtil
    .getPaymentLogsBySubscriber(subscriberIndex, companyId);

for (WebPaymentLogs paymentLog : paymentHistory) {
    System.out.println("Transaction: " + paymentLog.getTxn_ref());
    System.out.println("Amount: " + paymentLog.getAmount());
    System.out.println("Status: " + paymentLog.getPaymentStatus());
    System.out.println("Gateway Code: " + paymentLog.getPaymentGatewayCode());
    
    // Get request parameters
    List<WebPaymentRequestParams> requestParams = WebPaymentRequestParamsLocalServiceUtil
        .findByPaymentLogIndex(paymentLog.getPaymentLogIndex(), companyId);
    
    // Get response parameters
    List<WebPaymentResponseParams> responseParams = WebPaymentResponseParamsLocalServiceUtil
        .findByPaymentLogIndex(paymentLog.getPaymentLogIndex(), companyId);
}
```

## Dependencies

### Module Dependencies
- **subscriber-management-api**: Subscriber entity management and validation
- **administrator-api**: Configuration management and error handling utilities
- **billing-api**: Post-payment amount processing and billing integration
- **notification-api**: Payment success/failure notification services
- **product-catalog-api**: Service activation workflows
- **inventory-management-api**: Inventory updates post-payment
- **rating-charging-api**: Usage rating and charging calculations

### External Dependencies
- **Commons HttpClient**: HTTP communication with payment gateways
- **BeanShell**: Dynamic scripting for parameter processing
- **JSON Libraries**: Response parsing and data exchange
- **AspectJ**: Service layer weaving for transaction management
- **Liferay Portal API**: Core portal services and utilities

### OSGi Service Dependencies
- **CounterLocalService**: Entity ID generation
- **CustomQueryLocalService**: Custom database queries for retry processing
- **NotificationService**: Payment notification delivery

## Configuration

### Module Configuration

**Build Dependencies** (payment-gateway-api/build.gradle):
```gradle
dependencies {
    compileOnly project(":modules:subscriber-management:subscriber-management-api")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:billing:billing-api")
    compileOnly project(":modules:notification:notification-api")
    compileInclude 'commons-httpclient:commons-httpclient:3.1'
    compileOnly group: 'org.beanshell', name: 'bsh', version: '2.0b5'
}
```

**Service Module Configuration** (payment-gateway-service/build.gradle):
```gradle
dependencies {
    compile project(":modules:payment-gateway:payment-gateway-api")
    compile project(":modules:subscriber-management:subscriber-management-api")
    ajc group: "org.aspectj", name: "aspectjtools", version: "1.9.5"
    compileInclude group: "org.aspectj", name: "aspectjrt", version: "1.9.5"
}

buildService {
    apiDir = "../payment-gateway-api/src/main/java"
    buildNumberIncrement = false
}
```

### OSGi Component Configuration

**Processor Registration**:
```java
@Component(service = RequestProcessorAbstract.class)
public class S2SPaymentProcessor extends RequestProcessorAbstract {
    // Implementation
}
```

**Service Implementation Registration**:
```java
@Component(property = "model.class.name=com.alepo.se.crm.pg.model.WebPaymentLogs",
           service = AopService.class)
public class WebPaymentLogsLocalServiceImpl extends WebPaymentLogsLocalServiceBaseImpl {
    // Implementation
}
```

### Liferay Configuration Files

**OSGi Bundle Configuration** (bnd.bnd):
```properties
Bundle-Name: Payment Gateway API
Bundle-SymbolicName: com.alepo.se.crm.pg.api
Bundle-Version: 1.0.0
Export-Package: com.alepo.se.crm.pg.*
Import-Package: com.alepo.se.administrator.*,\
    com.alepo.se.crm.subscriber.*,\
    com.alepo.se.workflow.*
```

## Development & Deployment

### Build Process

**Build Payment Gateway API Module**:
```bash
cd ase/
./gradlew :modules:payment-gateway:payment-gateway-api:build
```

**Build Payment Gateway Service Module**:
```bash
cd ase/
./gradlew :modules:payment-gateway:payment-gateway-service:buildService
./gradlew :modules:payment-gateway:payment-gateway-service:build
```

**Deploy Both Modules**:
```bash
cd ase/
./gradlew :modules:payment-gateway:payment-gateway-api:deploy
./gradlew :modules:payment-gateway:payment-gateway-service:deploy
```

### Service Builder Integration

After modifying `service.xml`, regenerate service layer:
```bash
cd ase/
./gradlew :modules:payment-gateway:payment-gateway-service:buildService
```

This generates:
- Model interfaces and implementations
- Service interfaces and base implementations
- Persistence layer with finder methods
- LocalService utility classes

### Quality Assurance

**Run Code Quality Checks**:
```bash
cd ase/
./gradlew :modules:payment-gateway:check
./gradlew :modules:payment-gateway:pmdMain
./gradlew :modules:payment-gateway:checkstyleMain
```

**Generate Test Coverage**:
```bash
cd ase/
./gradlew :modules:payment-gateway:test
./gradlew :modules:payment-gateway:jacocoTestReport
```

### Development Workflow

1. **Modify service.xml** for entity changes
2. **Run buildService** to regenerate service layer
3. **Customize *Impl.java** files for business logic
4. **Create/modify processor classes** for workflow integration
5. **Run quality checks** (PMD, Checkstyle, tests)
6. **Deploy to development** environment for testing

The Payment Gateway Service Module provides a robust, enterprise-grade payment processing foundation that seamlessly integrates with the ASE platform while offering flexibility for various payment gateway integrations and business requirements.