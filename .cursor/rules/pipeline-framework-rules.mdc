---
description: Alepo Pipeline Framework Rules
globs:
alwaysApply: false
---

## 1. Pipeline Workflow Architecture

### 1.1 Core Concept

Pipeline workflows operate through a `DelegateHandler` that processes business operations through sequential steps defined in pipeline configurations.

**Basic Pipeline Execution Pattern:**
```java
DelegateContext context = new DelegateContext();
context.setValue("subscriberId", subscriberId);
context.setOperationCode("addSubscriber");

DelegateResponse response = DelegateHandler.getInstance().process(context);
```

### 1.2 Pipeline Components

The pipeline framework consists of four main component types:

#### 1. **Processor** - Java Business Logic Execution
**Purpose**: Execute business logic within pipeline workflows
**Pattern**: `JavaProcessor@|@<fully.qualified.ClassName>@|@<parameters>`
**Implementation**: Extend `RequestProcessorAbstract`

#### 2. **Bean Shell** - Script-Based Processing
**Purpose**: Dynamic script execution for flexible business rules
**Pattern**: `BeanShell@|@<script_content>`
**Usage**: Inline JavaScript or Groovy scripts within pipeline definitions

#### 3. **Error Code** - Conditional Error Handling
**Purpose**: Business rule validation and error condition checking
**Pattern**: `ErrorCondition@|@<errorCode>@|@<condition>`
**Usage**: Conditional branching based on business rules

#### 4. **Operation** - High-Level Business Operations
**Purpose**: Orchestrate complex multi-step business processes
**Pattern**: `[operationName][description]`
**Integration**: Combines multiple processors and conditions

---

## 2. Pipeline Configuration Format

### 2.1 Pipeline Definition Structure

```
[operationName][Operation Description]
JavaProcessor@|@com.package.ProcessorClass@|@param1:type,param2:type
JavaProcessor@|@com.package.SecondProcessor@|@
BeanShell@|@if (condition) { context.setValue("result", value); }
ErrorCondition@|@<errorCode>@|@<condition>
<errorCodeProcessors>
JavaProcessor@|@com.package.ErrorCleanupProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.package.ResponseProcessor@|@responseField1|responseField2
```

### 2.2 Real Pipeline Example Analysis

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
2. **CheckAndValidateValuesProcessor**: Validates waiver amounts with type checking
3. **AddSubscriberProcessor**: Core subscriber creation logic
4. **TransactionCommitProcessor**: Commits database transaction
5. **ErrorCondition**: Checks for specific error condition (900100100)
6. **Error Processors**: Cleanup operations if error occurs (DeleteSubscriberProcessor)
7. **SetResponseProcessor**: Formats final response with subscriber details

---

## 3. Processor Development Rules

### 3.1 Base Processor Structure

**MANDATORY**: All custom processors MUST extend `RequestProcessorAbstract`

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

### 3.2 Processor Development Guidelines

#### **REQUIRED Components:**
1. **@Component annotation** with `service = RequestProcessorAbstract.class`
2. **Constructor** calling `super(null, false)`
3. **processRequest method** override with proper error handling
4. **Static Log instance** for debugging and monitoring

#### **Naming Conventions:**
- Class names MUST end with "Processor"
- Package structure: `com.alepo.se.[module].activity.processor.[category]`
- Operation variable should match processor name for tracing

#### **Response Handling:**
- Always create response using `DelegateResponse.createResponse()`
- Set status using `response.setStatusKey(operation, statusKey)`
- Include meaningful error messages for debugging

### 3.3 Context Usage Patterns

#### **Input Data Extraction:**
```java
// Primitive types
String subscriberID = ctx.getString("subscriberID");
Long amount = ctx.getLong("amount");
Integer serviceState = ctx.getInteger("serviceState");
Boolean isActive = ctx.getBoolean("isActive");

// Complex objects
Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
ServicesTransactions service = (ServicesTransactions) ctx.getValue(ServicesTransactions.class.getName());

// Custom parameters from pipeline definition
String customParam = ctx.getString("customParam");
```

#### **Output Data Setting:**
```java
// Set response values
ctx.setValue("transactionID", transactionId);
ctx.setValue("updatedBalance", newBalance);
ctx.setValue("processedDate", new Date());

// Set complex objects for next processors
ctx.setValue(ServicesTransactions.class.getName(), updatedService);
ctx.setValue(Subscriber.class.getName(), updatedSubscriber);
```

#### **Parameter Type Validation:**
```java
// From pipeline definition: param1:long,param2:String,param3:boolean
Long param1 = ctx.getLong("param1");
String param2 = ctx.getString("param2");
Boolean param3 = ctx.getBoolean("param3");

// Always validate required parameters
if (param1 == null) {
    response.setStatusKey(operation, "PARAM1_REQUIRED");
    return response;
}
```

---

## 4. Error Handling Framework

### 4.1 Exception Handling Patterns

#### **Standard Error Handling Structure:**
```java
try {
    // Business logic implementation
    executeBusinessLogic(ctx);

} catch (NoSuchSubscriberException e) {
    response.setStatusKey(operation, "SUBSCRIBER_NOT_FOUND");
    return response;
} catch (AlepoRollBackException e) {
    response.setStatusKey(operation, "BUSINESS_RULE_VIOLATION", e.getMessage());
    return response;
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    response.setStatusKey(operation, "SYSTEM_ERROR", e.getMessage());
    return response;
}

// Success case
response.setStatusKey(operation, "SUCCESS");
```

#### **Business Rule Validation:**
```java
// State validation
if (subscriber.getState() != SubscriberState.ACTIVE.getIntValue()) {
    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_NOT_ACTIVE);
}

// Financial validation
if (bankInstance.getBalance().compareTo(requiredAmount) < 0) {
    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INSUFFICIENT_BALANCE,
                                   String.valueOf(requiredAmount));
}

// Data validation
if (Validator.isNull(subscriberID) || subscriberID.trim().isEmpty()) {
    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_SUBSCRIBER_ID);
}
```

### 4.2 Error Code Configuration

#### **Error Condition Usage:**
```
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.DeleteSubscriberProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
```

#### **Conditional Error Handling:**
```
ErrorCondition@|@900100200@|@ctx.getValue("subscriberState") == 6
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.HandleExpiredSubscriberProcessor@|@
</errorCodeProcessors>
```

---

## 5. Common Pipeline Patterns

### 5.1 Standard Operation Pipeline Template

```
[operationName][Brief operation description]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@requiredParam1,requiredParam2
JavaProcessor@|@com.alepo.se.[module].activity.processor.ValidateInputProcessor@|@
JavaProcessor@|@com.alepo.se.[module].activity.processor.BusinessLogicProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@[errorCode]@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.[module].activity.processor.CleanupProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@resultField1|resultField2
```

### 5.2 Financial Operation Pipeline

```
[financialOperation][Financial transaction operation]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@subscriberId,amount
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ValidateFinancialTransactionProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.CheckBalanceProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ProcessFinancialTransactionProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.UpdateBalanceProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900200100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ReverseFinancialTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@transactionId|newBalance
```

### 5.3 Service Management Pipeline

```
[serviceOperation][Service lifecycle management operation]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@subscriberId,serviceId
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ValidateServiceEligibilityProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.CheckServiceStateProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ProcessServiceChangeProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.UpdateServiceStateProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900300100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.RevertServiceChangeProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@serviceTransactionId|newServiceState
```

---

## 6. Best Practices

### 6.1 Processor Design Principles

#### **Single Responsibility:**
- Each processor should have ONE clear responsibility
- Avoid mixing validation, business logic, and persistence in single processor
- Use descriptive processor names that clearly indicate purpose

#### **Error Handling:**
- Always handle ALL possible exception types
- Use specific error keys from constants classes
- Log errors with sufficient context for debugging
- Never suppress exceptions without proper handling

#### **Context Management:**
- Extract ALL required data at the beginning of processRequest
- Validate ALL inputs before proceeding with business logic
- Set output values consistently for downstream processors
- Use meaningful variable names in context

#### **Performance Considerations:**
- Avoid heavy database operations in processors when possible
- Use service layer methods for complex operations
- Cache frequently accessed data when appropriate
- Log execution time for performance monitoring

### 6.2 Pipeline Configuration Best Practices

#### **Operation Naming:**
- Use descriptive operation names that clearly indicate business purpose
- Follow consistent naming conventions across modules
- Include brief but meaningful descriptions

#### **Parameter Definition:**
- Always specify parameter types in pipeline configuration
- Use meaningful parameter names
- Document complex parameter structures

#### **Error Handling Configuration:**
- Define specific error conditions for business rules
- Include appropriate cleanup processors for error scenarios
- Use consistent error code ranges for different types of errors

### 6.3 Testing Guidelines

#### **Unit Testing Processors:**
```java
@Test
public void testCustomSubscriberProcessor() throws Exception {
    // Setup test context
    DelegateContext context = new DelegateContext();
    context.setValue("subscriberId", 12345L);
    context.setValue("customParam", "testValue");

    // Create test subscriber
    Subscriber testSubscriber = createTestSubscriber();
    context.setValue(Subscriber.class.getName(), testSubscriber);

    // Execute processor
    CustomSubscriberProcessor processor = new CustomSubscriberProcessor();
    DelegateResponse response = processor.processRequest(context);

    // Verify results
    assertTrue(response.isSuccess());
    assertNotNull(response.getValue("processedDate"));
}
```

#### **Integration Testing Pipelines:**
```java
@Test
public void testAddSubscriberPipeline() throws Exception {
    DelegateContext context = new DelegateContext();
    context.setValue("msisdn", "1234567890");
    context.setValue("email", "test@example.com");
    context.setValue("productName", "Basic Plan");
    context.setOperationCode("addSubscriber");

    DelegateResponse response = DelegateHandler.getInstance().process(context);

    assertTrue(response.isSuccess());
    assertNotNull(response.getValue("subscriberId"));
}
```

---

## 7. Common Processor Examples

### 7.1 Validation Processor

```java
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberDataProcessor extends RequestProcessorAbstract {

    public ValidateSubscriberDataProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "ValidateSubscriberDataProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            String msisdn = ctx.getString("msisdn");
            String email = ctx.getString("email");
            String firstName = ctx.getString("firstName");

            // Validate MSISDN format
            if (!isValidMsisdn(msisdn)) {
                response.setStatusKey(operation, "INVALID_MSISDN_FORMAT");
                return response;
            }

            // Validate email format
            if (!Validator.isEmailAddress(email)) {
                response.setStatusKey(operation, "INVALID_EMAIL_FORMAT");
                return response;
            }

            // Check for duplicate MSISDN
            if (isDuplicateMsisdn(msisdn)) {
                response.setStatusKey(operation, "DUPLICATE_MSISDN");
                return response;
            }

            response.setStatusKey(operation, "SUCCESS");

        } catch (Exception e) {
            _log.error("Error in ValidateSubscriberDataProcessor", e);
            response.setStatusKey(operation, "VALIDATION_ERROR", e.getMessage());
        }

        return response;
    }

    private boolean isValidMsisdn(String msisdn) {
        return msisdn != null && msisdn.matches("\\d{10,15}");
    }

    private boolean isDuplicateMsisdn(String msisdn) throws SystemException {
        List<Subscriber> existing = SubscriberLocalServiceUtil.getSubscribersByMsisdn(msisdn);
        return !existing.isEmpty();
    }
}
```

### 7.2 Business Logic Processor

```java
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract {

    public AddSubscriberProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "AddSubscriberProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            // Extract input data
            String msisdn = ctx.getString("msisdn");
            String email = ctx.getString("email");
            String firstName = ctx.getString("firstName");
            String lastName = ctx.getString("lastName");
            String productName = ctx.getString("productName");

            // Create new subscriber
            Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
            subscriber.setMsisdn(msisdn);
            subscriber.setEmail(email);
            subscriber.setFirstName(firstName);
            subscriber.setLastName(lastName);
            subscriber.setSubscriberState(SubscriberState.ACTIVE.getValue());
            subscriber.setCreateDate(new Date());

            // Add subscriber to database
            subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);

            // Set context for next processors
            ctx.setValue(Subscriber.class.getName(), subscriber);
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());

            response.setStatusKey(operation, "SUCCESS");

        } catch (Exception e) {
            _log.error("Error in AddSubscriberProcessor", e);
            response.setStatusKey(operation, "ADD_SUBSCRIBER_ERROR", e.getMessage());
        }

        return response;
    }
}
```

---

## 8. Integration with Service Layer

### 8.1 Service Layer Integration Patterns

```java
// Use LocalServiceUtil for database operations
Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);

// Use cross-module service integration
Plan plan = PlanLocalServiceUtil.getPlan(planId);
BillingPolicy policy = BillingPolicyLocalServiceUtil.getBillingPolicy(policyId);

// Complex service operations
List<ServicesTransactions> services = ServicesTransactionsLocalServiceUtil
    .getActiveServicesOfSubscriber(subscriberId);
```

### 8.2 Context Data Flow

```java
// Input context from previous processors
Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
Long serviceTransactionId = ctx.getLong("serviceTransactionId");

// Process business logic
ServicesTransactions service = ServicesTransactionsLocalServiceUtil
    .getServicesTransactions(serviceTransactionId);

// Modify and update
service.setServiceState(ServiceState.ACTIVE.getValue());
service = ServicesTransactionsLocalServiceUtil.updateServicesTransactions(service);

// Set output context for next processors
ctx.setValue(ServicesTransactions.class.getName(), service);
ctx.setValue("newServiceState", service.getServiceState());
```

---

## 9. Debugging and Monitoring

### 9.1 Logging Best Practices

```java
// At processor entry
_log.info("Starting " + operation + " for subscriberId: " + subscriberId);

// For key business decisions
_log.debug("Subscriber state validation passed for subscriber: " + subscriberId);

// For errors with context
_log.error("Failed to process subscriber " + subscriberId + " in " + operation, e);

// For performance monitoring
long startTime = System.currentTimeMillis();
// ... business logic ...
long endTime = System.currentTimeMillis();
_log.info(operation + " completed in " + (endTime - startTime) + "ms");
```

### 9.2 Context Debugging

```java
// Log context values for debugging
if (_log.isDebugEnabled()) {
    _log.debug("Context values at start of " + operation + ":");
    for (String key : ctx.getKeySet()) {
        _log.debug("  " + key + " = " + ctx.getValue(key));
    }
}
```


