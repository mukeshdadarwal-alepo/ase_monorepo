# ASE Common Classes Reference Guide

This document provides a comprehensive reference for utility classes, service helpers, and framework classes in the Alepo Service Enabler (ASE) project. For pipeline processor development and framework details, refer to the Pipeline Framework Rules.

## Table of Contents
- [Service Utility Classes](#service-utility-classes)
- [Helper/Utility Classes](#helperutility-classes)
- [Error Constants](#error-constants)
- [Liferay Framework Classes](#liferay-framework-classes)
- [Pipeline Processor Classes](#pipeline-processor-classes)

---

## Service Utility Classes

### 1. CustomQueryLocalServiceUtil
**Package:** `com.alepo.se.administrator.service`  
**Description:** Executes custom SQL queries defined in the system.

**Common Methods:**
```java
// Execute query with max results
String query = "SELECT * FROM subscriber WHERE status = 'ACTIVE'";
List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);

// Execute query with filters
Map<String, Object> filterClause = new HashMap<>();
filterClause.put("companyId", companyId);
filterClause.put("status", "ACTIVE");
List<Object> filteredResults = CustomQueryLocalServiceUtil.queryResultSet(
    query,
    new String[]{"companyId", "status"},  // filter names
    null,                                 // entityMap
    filterClause                          // filter values
);

// Process results
for (Object obj : results) {
    Object[] row = (Object[]) obj;
    String subscriberId = (String) row[0];
    String msisdn = (String) row[1];
    // Process row data
}
```

### 2. SystemConfigurationsLocalServiceUtil
**Package:** `com.alepo.se.administrator.service`  
**Description:** Manages system configuration access and updates.

**Common Methods:**
```java
// Get configuration with default value (recommended approach)
String apiUrl = SystemConfigurationsLocalServiceUtil.get("API_URL", "https://default.api.com");
String maxRetries = SystemConfigurationsLocalServiceUtil.get("MAX_RETRIES", "3");

// Get configuration, throws exception if not found
String criticalConfig = SystemConfigurationsLocalServiceUtil.get("CRITICAL_KEY");

// Get configuration with full path specification
String dbUrl = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue(
    "admin",      // subSystemId
    "Database",   // configGroup
    "DB_URL"      // configKey
);

// Get all configurations in a group (returns Map<String, String>)
Map<String, String> emailConfigs = SystemConfigurationsLocalServiceUtil.getConfiguration(
    "admin",  // subSystemId
    "Email"   // configGroup
);

// Usage example
String smtpHost = emailConfigs.get("SMTP_HOST");
String smtpPort = emailConfigs.get("SMTP_PORT");

// Error handling
try {
    String config = SystemConfigurationsLocalServiceUtil.get("REQUIRED_CONFIG");
} catch (SystemException e) {
    // Handle missing configuration
    logger.error("Configuration not found", e);
}
```

### 3. DynamicQueryUtil
**Package:** `com.alepo.se.administrator.query`  
**Description:** Builds dynamic queries with automatic company ID restrictions for multi-tenancy support.

**Common Usage:**
```java
// Create dynamic query with automatic company restriction
DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(
    SubscriberLocalServiceUtil.dynamicQuery()
        .add(RestrictionsFactoryUtil.eq("subscriberState", 1))
        .add(RestrictionsFactoryUtil.like("msisdn", "123%"))
);

List<Subscriber> results = SubscriberLocalServiceUtil.dynamicQuery(query);

// For count queries
long count = DynamicQueryUtil.addCompanyIdRestriction(
    SubscriberLocalServiceUtil.dynamicQuery()
        .add(RestrictionsFactoryUtil.eq("status", "ACTIVE"))
);
```

---

## Helper/Utility Classes

### 1. ConfUtil
**Package:** `com.alepo.se.administrator.conf`  
**Description:** Configuration utility helper for accessing system and module configurations.

**Common Methods:**
```java
// Static convenience methods (most commonly used)
String dateFormat = ConfUtil.get("admin.date.format");
String states = ConfUtil.get("statesEligibleForRenewal", "0,7,8,6");

// Instance methods for file-based configurations
String vatPercent = ConfUtil.getInstance().getKeyValue("Misc", "VatPercentage", "");

// Get configuration sections
Map<String, String> billingSettings = ConfUtil.getInstance().getKeyValues("[Billing]", "");

// Complex configuration retrieval
Map<String, String> creditLimitConfig = ConfUtil.getConfiguration("admin", "", "CreditLimit");

// Common usage patterns
int maxRetries = GetterUtil.getInteger(ConfUtil.get("max.retry.count"), 3);
boolean enableFeature = GetterUtil.getBoolean(ConfUtil.get("feature.enabled"), false);
```

### 2. UIHelper
**Package:** `com.alepo.se.workflow.utils`  
**Description:** UI and reflection utilities for portlet development and dynamic entity operations.

**Common Methods:**
```java
// 1. Get entity implementation class dynamically 
Class<?> implClass = UIHelper.returnEntityIMPL(Subscriber.class);
// Returns: com.alepo.se.crm.subscriber.model.impl.SubscriberImpl

// 2. Create and populate object from request parameters 
Subscriber subscriber = (Subscriber) UIHelper.getObject(portletRequest, Subscriber.class);

// 3. Get field value from object using reflection 
String msisdn = UIHelper.getValue(subscriber, "msisdn");

// 4. Get entity LocalServiceUtil class dynamically 
Class<?> serviceUtil = UIHelper.returnEntityUTIL(Subscriber.class);
// Returns: com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil

// 5. Copy properties between objects
UIHelper.copyBean(targetObject, sourceObject, new String[]{"field1", "field2"});

// 6. Get typed object from parameter map
Subscriber typedSubscriber = (Subscriber) UIHelper.getObjectByType(
    ctx.getKeyparamMap(), 
    Subscriber.class
);
```

### 3. AjaxHelper
**Package:** `com.alepo.se.workflow.utils`  
**Description:** Utility class for AJAX operations, date formatting, reflection utilities, and type conversion across the application.

**Common Methods:**
```java
// 1. Format dates
String formattedDate = AjaxHelper.formatDate(new Date());

// Used in response attributes
additionalAttributes.put("expirationDate", AjaxHelper.formatDate(expiryDate));

// 2. Get getter methods for reflection
Map<String, Method> methods = AjaxHelper.getGetterMethods(Subscriber.class);

// Used for dynamic property access
Map<String, Method> entityMethods = AjaxHelper.getGetterMethods(entity.getClass());
Method getter = entityMethods.get("getSubscriberId");
Object value = getter.invoke(entity);

// 3. Type conversion
Object primaryKeyValue = AjaxHelper.getValueByType(Long.class, "12345");
Date dateValue = (Date) AjaxHelper.getValueByType(Date.class, "2023-12-31");

// 4. Database date formatting (20 occurrences)
String dbDate = AjaxHelper.getDbDateFormat(new Date());
// Returns: TO_DATE('31-Dec-2023','DD-Mon-YYYY') for Oracle
// Returns: STR_TO_DATE('31-Dec-2023','%d-%b-%Y') for MariaDB

// Used in SQL queries
String query = "SELECT * FROM transactions WHERE date >= " + 
               AjaxHelper.getDbDateFormat(startDate);

// 5. Query execution with dynamic queries
List<Object> results = AjaxHelper.getQueryResult(dynamicQuery, Subscriber.class);
```

---

## Error Constants

### 1. BasicErrorCodes
**Package:** `com.alepo.se.utils.constants`  
**Description:** Common error codes used across all modules.

**Common Constants:**
```java
KEY_SUCCESS = "000000000"
KEY_UNKNOWN_ERROR = "999999999"
KEY_RECORD_NOT_FOUND = "100000004"
KEY_MANDATORY_PARAMETER_MISSING = "100000005"
KEY_INVALID_PARAMETER_DATA_RECEIVED = "100000006"
```

### 2. SubscriberActivityErrorKeys
**Package:** `com.alepo.se.crm.subscriber.activity.constants`  
**Description:** Error codes specific to subscriber operations.

**Common Constants:**
```java
KEY_SUCCESS = "000000000"
KEY_SUBSCRIBER_NOT_FOUND = "200000001"
KEY_SUBSCRIBER_ALREADY_EXISTS = "200000002"
KEY_FAILED_TO_CANCEL_SERVICE = "200000005"
KEY_FAIL_TO_UPDATE_SERVICE = "200000006"
```

### 3. SubscriberManagementErrorKeys
**Package:** `com.alepo.se.crm.subscriber.constants`  
**Description:** Error codes for subscriber management operations.

**Common Constants:**
```java
KEY_FAILED_TO_DELETE = "201000001"
KEY_DEPENDENCY_EXISTS = "201000002"
KEY_STATE_TRANSITION_NOT_ALLOWED = "201000003"
```

### 4. ProductCatalogErrorKeys
**Package:** `com.alepo.se.crm.pc.constants`  
**Description:** Error codes for product catalog operations.

**Common Constants:**
```java
KEY_PRODUCT_NOT_FOUND = "300000001"
KEY_INVALID_PRODUCT_STATE = "300000002"
KEY_PRODUCT_ALREADY_ASSIGNED = "300000003"
```

---

## Liferay Framework Classes

### 1. LogFactoryUtil
**Package:** `com.liferay.portal.kernel.log` 
**Description:** Factory for creating logger instances.

```java
private static final Log _log = LogFactoryUtil.getLog(MyClass.class);

// Common logging patterns
_log.info("Information message");
_log.error("Error message", exception);
_log.debug("Debug message: " + variable);

// In processors
private static final Log logger = LogFactoryUtil.getLog(ProcessorClass.class);
```

### 2. GetterUtil
**Package:** `com.liferay.portal.kernel.util`  
**Usage:** Safe type conversion  
**Description:** Utility for safe type conversions with default values.

```java
// String conversions
String value = GetterUtil.getString(object, "default");
String configValue = GetterUtil.getString(request.getParameter("param"));

// Numeric conversions
int number = GetterUtil.getInteger(value, 0);
long longValue = GetterUtil.getLong(ctx.getValue("subscriberIndex"), 0L);
boolean flag = GetterUtil.getBoolean(value, false);
```

### 3. PortalUtil
**Package:** `com.liferay.portal.kernel.util`  
**Usage:** Portal utilities  
**Description:** Core portal operations and request handling.

```java
HttpServletRequest request = PortalUtil.getHttpServletRequest(portletRequest);
long companyId = PortalUtil.getCompanyId(request);
User user = PortalUtil.getUser(request);

// Common usage in portlets
HttpServletResponse response = PortalUtil.getHttpServletResponse(portletResponse);
```

### 4. CounterLocalServiceUtil
**Package:** `com.liferay.counter.kernel.service`  
**Usage:** Primary key generation  
**Description:** Generates unique IDs for entities.

```java
long newId = CounterLocalServiceUtil.increment(Subscriber.class.getName());

// Used in entity creation
subscriber.setSubscriberIndex(CounterLocalServiceUtil.increment());
```

### 5. StringPool
**Package:** `com.liferay.petra.string`  
**Usage:** String constants  
**Description:** Common string constants to avoid string literals.

```java
StringPool.BLANK // ""
StringPool.COMMA // ","
StringPool.NULL // "null"
StringPool.TRUE // "true"
StringPool.FALSE // "false"
StringPool.SPACE // " "
```

### 6. StringPoolExt
**Package:** `com.alepo.se.utils.constants`  
**Usage:** Extended string constants for ASE  
**Description:** Extended string constants specific to Alepo Service Enabler operations and entities.

```java
StringPoolExt.SOURCE_WSRC // "Selfcare"
StringPoolExt.ADD // "add"
StringPoolExt.IMPORTSEPARATOR // "@|@"
StringPoolExt.EQ // "eq"
```

---

## Pipeline Processor Classes

*For detailed processor development patterns, examples, and best practices, refer to the **Pipeline Framework Rules** in .cursor\rules\pipeline-framework-rules.mdc.*


### Base Framework Processors

#### 1. MandatoryCheckProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Validates required parameters before processing  
**Configuration:** `MandatoryCheckProcessor@|@param1,param2,param3`

#### 2. GenericEntityProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Handles basic CRUD operations for entities  
**Configuration:** `GenericEntityProcessor@|@{"entityClass":"...","command":"add|update|delete"}`

#### 3. ConvertContextKeyProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Converts context values between different formats  
**Configuration:** `ConvertContextKeyProcessor@|@{"entityClass":"...","sourceColumn":"...","destinationColumn":"..."}`

#### 4. SetResponseProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Formats final response data  
**Configuration:** `SetResponseProcessor@|@field1|field2|field3`

#### 5. NumberCheckProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Validates numeric ranges and formats  
**Configuration:** `NumberCheckProcessor@|@amount:POSITIVE`

#### 6. DefaultValueProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Sets default values for optional parameters  
**Configuration:** `DefaultValueProcessor@|@{"field1":"defaultValue1","field2":"defaultValue2"}`

#### 7. TransactionCommitProcessor
**Package:** `com.alepo.se.workflow.processor.base`  
**Usage:** Commits database transactions  
**Configuration:** `TransactionCommitProcessor@|@`

### Notification and Communication Processors

#### 8. NotificationEventProcessor
**Package:** `com.alepo.se.notification.processors`  
**Usage:** Manages SMS, email, and push notifications  
**Configuration:** `NotificationEventProcessor@|@configKey|eventName|ignoreError|sync`

### Data Query and Administration Processors

#### 9. SqlTableConfigProcessor
**Package:** `com.alepo.se.administrator.processor.list`  
**Usage:** Executes SQL queries with configurable parameters  
**Configuration:** Complex JSON with query, request/response mappings

### CRM Subscriber Processors

#### 10. FetchSubscriberProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Retrieves subscriber information from database  
**Sets Context:** `Subscriber.class.getName()`, `subscriberIndex`, `subscriberId`

#### 11. ValidateSubscriberStateProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Validates subscriber state for operations  
**Configuration:** `ValidateSubscriberStateProcessor@|@ACTIVE,SUSPENDED,BLOCKED`

#### 12. UpdateSubscriberProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Updates subscriber information in database  
**Requires Context:** `Subscriber.class.getName()` object

#### 13. FetchSubscriberByAttributeProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Fetches subscriber by specific attributes (email, mobile, etc.)  
**Configuration:** `FetchSubscriberByAttributeProcessor@|@SubscriberDetail:email|Subscriber:subscriberId`

#### 14. GetSubscriberInfoProcessor
**Package:** `com.alepo.se.crm.subscriber.wsrc.processor`  
**Usage:** Retrieves comprehensive subscriber information for web services  
**Sets Context:** Complete subscriber profile data

#### 15. SubscriberHierarchyProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.userhierarchy`  
**Usage:** Manages parent-child relationships between subscribers  
**Operations:** Link/unlink, hierarchy updates

#### 16. SubscriberActivityProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Handles subscriber activity logging and processing  
**Common Operations:** Payment processing, state changes, service operations

### Billing and Payment Processors

#### 17. BillingExecuteProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.billing`  
**Usage:** Executes billing operations  
**Configuration:** `BillingExecuteProcessor@|@newUser|purchaseService`

#### 18. AllocatePaymentProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor`  
**Usage:** Allocates payments to appropriate accounts  
**Operations:** Balance updates, payment distribution

### Activity and History Processors

#### 19. HistoryLogProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.history`  
**Usage:** Logs operational history for audit trails  
**Configuration:** `HistoryLogProcessor@|@operationName`

### Provisioning and External System Processors

#### 20. ExternalSystemCallProcessor
**Package:** `com.alepo.se.crm.provisioning.processor`  
**Usage:** Makes calls to external provisioning systems  
**Configuration:** `ExternalSystemCallProcessor@|@PCRF,Basic`

### Service Management Processors

#### 21. CheckProvisioningStatusProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.service`  
**Usage:** Checks external provisioning system status  
**Configuration:** `CheckProvisioningStatusProcessor@|@Services.onRemoveCommand`

### Dunning and Collection Processors

#### 22. DunningProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.dunning`  
**Usage:** Handles dunning operations for overdue accounts  
**Operations:** Dunning level progression, collection processes

#### 23. ChildDunningProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.dunning`  
**Usage:** Manages child subscriber dunning in hierarchy  
**Operations:** Hierarchical dunning, dependent account collections

### eSIM and Advanced Services

#### 24. EsimActivationProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.esim`  
**Usage:** Handles eSIM activation and provisioning  
**Operations:** eSIM profile download, activation management

### Trouble Ticket System

#### 25. TicketHierarchyProcessor
**Package:** `com.alepo.se.crm.tt.processor`  
**Usage:** Manages trouble ticket hierarchy and escalation  
**Operations:** Ticket escalation, hierarchy management

### QR Code and Digital Services

#### 26. QRCodeProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.qrcode`  
**Usage:** Handles QR code generation and processing for digital services  
**Operations:** QR code creation, validation, digital payment processing

### Affiliate and Reseller Management

#### 27. AffiliateHierarchyProcessor
**Package:** `com.alepo.se.crm.reseller.processor`  
**Usage:** Manages affiliate hierarchy and relationships  
**Operations:** Hierarchy management, affiliate chain operations

#### 28. AffiliatesProcessor
**Package:** `com.alepo.se.crm.reseller.processor`  
**Usage:** General affiliate operations and management  
**Operations:** Affiliate creation, updates, business logic

#### 29. AffiliateAllowedStateProcessor
**Package:** `com.alepo.se.crm.reseller.processor`  
**Usage:** Validates affiliate states for operations  
**Configuration:** `AffiliateAllowedStateProcessor@|@Active`

### Service Purchase and Management

#### 30. PurchaseServiceProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.service`  
**Usage:** Handles service purchase operations  
**Validates:** Subscriber state, service eligibility, balance

### Loyalty and Rewards

#### 31. BonusPointAccrualProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.bonusPoint`  
**Usage:** Manages bonus point accrual for loyalty programs  
**Operations:** Point calculation, accrual rules, loyalty tracking

### Reporting and Analytics

#### 32. ReportGenerateProcessor
**Package:** `com.alepo.report.birt.portlet`  
**Usage:** Generates reports using BIRT reporting engine  
**Operations:** Report generation, data export, analytics

### Voucher and Refill Operations

#### 33. RefillHistoryLogProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.voucher`  
**Usage:** Logs refill transaction history for audit trails  
**Operations:** History logging, transaction tracking

#### 34. RefillAccountByOfferProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.voucher`  
**Usage:** Processes account refills using promotional offers  
**Operations:** Offer-based refills, promotional balance updates

#### 35. ListPCOfferProcessor
**Package:** `com.alepo.se.crm.subscriber.activity.processor.voucher`  
**Usage:** Retrieves available product catalog offers for voucher operations  
**Returns:** List of applicable offers and promotions

---

## Usage Guidelines

### Service Integration
1. Use `SystemConfigurationsLocalServiceUtil` for configuration access
2. Leverage `CustomQueryLocalServiceUtil` for complex queries
3. Apply `DynamicQueryUtil` for multi-tenant queries
4. Utilize helper classes for common operations

### Utility Usage
1. Use `ConfUtil` for file-based configurations
2. Apply `UIHelper` for portlet and reflection operations  
3. Leverage `AjaxHelper` for date formatting and type conversion
4. Use Liferay utilities for portal-specific operations

### Pipeline Development
1. Start with `MandatoryCheckProcessor` for parameter validation
2. Use `FetchSubscriberProcessor` early to load subscriber context
3. Implement business logic in custom processors extending `RequestProcessorAbstract`
4. Use `GenericEntityProcessor` for standard CRUD operations
5. End with `SetResponseProcessor` to format the response

### Best Practices
1. Always use error constants from appropriate classes
2. Leverage `GetterUtil` for safe type conversions
3. Use `LogFactoryUtil` for consistent logging
4. Apply `StringPool` constants to avoid string literals
5. Reference Pipeline Framework Rules for detailed processor development patterns