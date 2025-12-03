# Administrator Service Module

![Liferay Version](https://img.shields.io/badge/Liferay-7.4-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

Core framework module providing essential services for the Alepo Service Enabler (ASE) platform.

## Module Overview

The Administrator module serves as the foundational framework for the ASE platform, providing critical infrastructure services that all other modules depend on. It implements the pipeline execution framework, configuration management, audit logging, security services, and multi-tenant support across the entire application ecosystem.

This module solves the fundamental challenge of managing complex business workflows in a telecommunications service enablement platform. It provides a configurable, extensible framework for executing business operations through a pipeline pattern, while ensuring proper transaction management, error handling, and audit trails.

The module operates within a Liferay portal environment and leverages OSGi for modular deployment and service management. It serves as the backbone for all business operations, providing reusable components and services that ensure consistency, maintainability, and scalability across the platform.

## Module Features

- **Pipeline Framework**: Configurable workflow execution system with support for sequential processing, error handling, and transaction management
- **Configuration Management**: Centralized system configuration with caching, multi-tenancy, and cluster support
- **Audit & History Tracking**: Comprehensive logging of all operations, user actions, and system events
- **SQL Query Management**: Database-agnostic query management with support for multiple database vendors
- **Security Services**: Multiple encryption algorithms, SSL/TLS support, and secure key management
- **Custom Fields**: Dynamic field management for extending entities without code changes
- **Cache Management**: Distributed caching with cluster synchronization
- **Multi-tenancy**: Company-based data segregation throughout all services
- **Transaction Management**: Automatic rollback and error recovery mechanisms
- **Extensible Processor Framework**: Base classes for creating custom business logic processors

## Architecture & Components

### Module Structure
```
administrator/
├── administrator-api/          # Service interfaces, models, and utilities
├── administrator-service/      # Service implementations and persistence
├── generic-artifacts/         # Configuration files and pipeline definitions
└── language/                  # Internationalization resources
```

### Key Components

#### Pipeline Framework Components
- **DelegateHandler**: Central orchestrator for pipeline execution
- **PipelineOperationExecutor**: Executes individual pipeline operations
- **RequestProcessorAbstract**: Base class for all pipeline processors
- **DelegateContext**: Input/output container for pipeline data
- **DelegateResponse**: Standardized response structure

#### Service Layer Components
- **SystemConfigurationsLocalService**: Configuration management service
- **SqlQueryLocalService**: SQL query management service
- **TransactionHandlerLocalService**: Transaction management for pipeline operations
- **OperationsHistoryLocalService**: Audit trail and history tracking

#### Utility Components
- **CommonUtils**: General utility functions (IP conversions, formatting, etc.)
- **StatusCodeUtil**: Error code and localization management
- **CustomQueryHelper**: Dynamic query execution helper
- **ClusteredCacheManager**: Distributed cache management

## Model Entities

The administrator module defines 19 entities in `service.xml`:

### Core Configuration Entities
- **SystemConfigurations**: System-wide configuration settings
  - Primary key: (subSystemIndex, configGroup, configKey)
  - Finder: ConfigGroupAndSubSystemIndex
- **SubSystems**: Subsystem definitions for configuration grouping
  - Finder: SubSystemId

### Pipeline Framework Entities
- **PipelineOperations**: Pipeline operation definitions
  - Finder: OperationName (unique)
- **PipelineProcessors**: Individual processor configurations
- **PipelineBeanShells**: BeanShell script storage

### Audit & History Entities
- **ActionLog**: Low-level action logging
- **OperationsEvent**: Operation event definitions
  - Finder: CommandName
- **OperationsHistory**: User operation history tracking
  - Finder: UserAndEventIndex
- **OperationsErrorHistory**: Error tracking for failed operations
- **OperationLimits**: Operation-based access restrictions
  - Finder: OperationsEvent

### Query Management
- **SqlQuery**: Database-specific SQL queries
  - Finders: DatabaseType
- **CustomQuery**: Custom query definitions
- **TransactionHandler**: Transaction management metadata

### Other Entities
- **CustomFieldsEntity**: Dynamic field definitions
  - Finder: EntityName
- **DataTableViewPreferences**: User-specific table view preferences
- **ServerNode**: Cluster node information
- **LanguageResources**: Language localization entries
- **LogedInTableauClientIp**: Tableau integration tracking

Note: Database schema files are maintained in the dedicated database module at `modules/database/MySQL`.

## Service Layer Implementation

### SystemConfigurationsLocalService

Manages system configuration with advanced features:

```java
// Retrieve configuration value
String value = SystemConfigurationsLocalServiceUtil.getValue(
    companyId, subSystemIndex, configGroup, configKey);

// Get configuration with default value
String value = SystemConfigurationsLocalServiceUtil.getValue(
    companyId, subSystemIndex, configGroup, configKey, defaultValue);

// Update configuration value
SystemConfigurations config = SystemConfigurationsLocalServiceUtil
    .updateSystemConfigurations(systemConfigurations);
```

Key features:
- Cached access for performance
- Environment variable resolution
- Multi-tenant support
- Cluster-aware cache invalidation

### SqlQueryLocalService

Manages database-specific queries:

```java
// Get query for specific database type
SqlQuery query = SqlQueryLocalServiceUtil.getSqlQuery(
    companyId, queryId, databaseType);

// Get all queries for a database type
Map<String, String> queries = SqlQueryLocalServiceUtil
    .getSqlQueryMapByDatabaseType(companyId, databaseType);
```

### TransactionHandlerLocalService

Executes pipeline operations with transaction management:

```java
public DelegateResponse process(DelegateContext ctx) 
        throws AlepoCustomException {
    
    TransactionConfig config = TransactionConfig.Factory
        .create(Propagation.REQUIRED, Isolation.DEFAULT);
    
    return TransactionUtil.invoke(config, new Callable<DelegateResponse>() {
        @Override
        public DelegateResponse call() throws Exception {
            return executeInTransaction(ctx);
        }
    });
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

To add new entities or modify existing ones:

1. Edit `administrator-service/service.xml`
2. Add entity definition:
```xml
<entity name="NewEntity" table="new_entity" local-service="true">
    <column name="entityId" type="long" primary="true"/>
    <column name="name" type="String"/>
    <column name="companyId" type="long"/>
    
    <finder name="Name" return-type="Collection">
        <finder-column name="name"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

3. Run service builder:
```bash
./gradlew :modules:administrator:administrator-service:buildService
```

### Customizing *Impl.java files

#### Customizing Model Implementation (e.g., SystemConfigurationsImpl.java)

```java
public class SystemConfigurationsImpl extends SystemConfigurationsBaseImpl {
    
    // Custom business logic
    public boolean isEncrypted() {
        return "encrypted".equals(getValueType());
    }
    
    // Value resolution with environment variables
    public String getResolvedValue() {
        String value = getConfigValue();
        if (value != null && value.startsWith("${") && value.endsWith("}")) {
            String envVar = value.substring(2, value.length() - 1);
            return System.getenv(envVar);
        }
        return value;
    }
}
```

#### Customizing LocalServiceImpl (e.g., SystemConfigurationsLocalServiceImpl.java)

```java
@Component(
    property = "model.class.name=com.alepo.se.administrator.model.SystemConfigurations",
    service = AopService.class
)
public class SystemConfigurationsLocalServiceImpl 
        extends SystemConfigurationsLocalServiceBaseImpl {
    
    // Custom service method with caching
    public String getValue(long companyId, long subSystemIndex, 
            String configGroup, String configKey) {
        
        String cacheKey = createCacheKey(companyId, subSystemIndex, 
            configGroup, configKey);
        
        // Check cache first
        String cachedValue = (String) cacheManager.get(cacheKey);
        if (cachedValue != null) {
            return cachedValue;
        }
        
        // Fetch from database
        SystemConfigurations config = systemConfigurationsPersistence
            .fetchByPrimaryKey(subSystemIndex, configGroup, configKey);
        
        if (config != null) {
            String value = config.getResolvedValue();
            cacheManager.put(cacheKey, value);
            return value;
        }
        
        return null;
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The pipeline workflow system is implemented in `com.alepo.se.workflow.handler.DelegateHandler`:

```java
// Basic pipeline execution
DelegateContext context = new DelegateContext();
context.setValue("paramName", paramValue);
context.setOperationCode("operationName");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    // Handle success
    Object result = response.getValue("resultKey");
} else {
    // Handle error
    String errorMessage = response.getStatusMessage();
}
```

### Pipeline Components

#### Processor
Java processors for business logic execution:
```
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@param1,param2
```

Example from MandatoryCheckProcessor:
```java
String mandatoryFields = getInputParams();
String[] fields = mandatoryFields.split(StringPool.COMMA);
for (String field : fields) {
    if (Validator.isNull(ctx.getValue(field))) {
        throw new AlepoCustomException(operation, 
            BasicErrorCodes.KEY_MANDATORY_CHECK_FAILED, field);
    }
}
```

#### Bean Shell
Script-based processing capabilities:
```
BeanShell@|@if (ctx.getValue("amount") > 1000) { ctx.setValue("approval", "required"); }
```

#### Error Code
Error handling and condition checking:
```
ErrorCondition@|@900100100@|@ctx.getValue("status") == "ERROR"
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackProcessor@|@
</errorCodeProcessors>
```

#### Operation
High-level business operations that combine multiple processors:
```
Operation@|@validateAndProcess
```

### Pipeline Example Analysis

Example pipeline configuration from `generic-operations.txt`:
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

This pipeline:
1. Validates mandatory parameter (productName)
2. Validates waiver amounts with type checking
3. Executes subscriber creation logic
4. Commits the transaction
5. On error (900100100), executes cleanup processor
6. Sets response fields for output

### Using Pipeline Workflow

Configure and execute pipeline operations:

```java
// In a portlet or service class
public void processSubscriberOperation(ActionRequest request) {
    DelegateContext ctx = new DelegateContext();
    
    // Set operation parameters
    ctx.setValue("subscriberId", request.getParameter("subscriberId"));
    ctx.setValue("action", request.getParameter("action"));
    ctx.setOperationCode("updateSubscriber");
    
    // Execute pipeline
    DelegateResponse response = DelegateHandler.getInstance().process(ctx);
    
    // Handle response
    if (response.getStatusCode() == 0) {
        // Success
        String updatedId = (String) response.getValue("subscriberId");
    } else {
        // Error
        throw new PortletException(response.getStatusMessage());
    }
}
```

## Processor Classes

### Writing Custom Processors

All custom processors must extend `RequestProcessorAbstract`:

```java
@Component(service = RequestProcessorAbstract.class)
public class CustomValidationProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(
        CustomValidationProcessor.class);
    
    public CustomValidationProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomValidationProcessor";
        DelegateResponse response = getNewResponseObject();
        
        try {
            // Extract parameters
            String email = ctx.getStringValue("email");
            String amount = ctx.getStringValue("amount");
            
            // Validation logic
            if (!Validator.isEmailAddress(email)) {
                throw new AlepoCustomException(operation, 
                    "INVALID_EMAIL", email);
            }
            
            if (amount != null && amount > 10000) {
                ctx.setValue("requiresApproval", true);
            }
            
            // Set success response
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            
        } catch (AlepoCustomException ae) {
            _log.error(ae.getErrorMessage());
            response.setStatus(ae);
        } catch (Exception e) {
            _log.error("Error in " + operation, e);
            response.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        
        return response;
    }
}
```

### Code examples showing how delegate context is used

From GenericEntityProcessor:
```java
// Reading entity data from context
Object entityObject = ctx.getValue(entityClass.getName());

// Reading configuration parameters
String command = CommonUtils.getJSONValue(inputParams, "command");
boolean generatePrimaryKey = Boolean.parseBoolean(
    CommonUtils.getJSONValue(inputParams, "generatePrimaryKey"));

// Setting output data
ctx.setValue(entityClass.getName(), savedEntity);
ctx.setValue("primaryKey", entity.getPrimaryKey());
```

### Integration with pipeline workflow

Processors are integrated into pipelines through configuration:

```
[updateConfiguration][Update system configuration]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@configKey,configValue
JavaProcessor@|@com.alepo.se.administrator.processor.ValidateConfigProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.GenericEntityProcessor@|@{"entityClass":"com.alepo.se.administrator.model.SystemConfigurations","command":"update"}
JavaProcessor@|@com.alepo.se.administrator.processor.ClearConfigCacheProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@configKey|configValue
```

## API Documentation

### Service Interfaces

#### SystemConfigurationsLocalService
```java
// Configuration retrieval
String getValue(long companyId, long subSystemIndex, 
    String configGroup, String configKey);

// Configuration update
SystemConfigurations updateSystemConfigurations(
    SystemConfigurations systemConfigurations) throws SystemException;

// Bulk retrieval
List<SystemConfigurations> getConfigurationsByGroup(
    long companyId, String configGroup);
```

#### SqlQueryLocalService
```java
// Query retrieval
SqlQuery getSqlQuery(long companyId, String queryId, String databaseType);

// Query map by database
Map<String, String> getSqlQueryMapByDatabaseType(
    long companyId, String databaseType);
```

#### TransactionHandlerLocalService
```java
// Execute operation with transaction management
DelegateResponse process(DelegateContext delegateContext) 
    throws AlepoCustomException;
```

### Usage Examples

#### Configuration Management
```java
// Get configuration value with caching
String smtpHost = SystemConfigurationsLocalServiceUtil.getValue(
    companyId, 1L, "EMAIL", "SMTP_HOST", "localhost");

// Update configuration
SystemConfigurations config = SystemConfigurationsLocalServiceUtil
    .fetchSystemConfigurations(1L, "EMAIL", "SMTP_HOST");
config.setConfigValue("mail.example.com");
SystemConfigurationsLocalServiceUtil.updateSystemConfigurations(config);
```

#### Query Execution
```java
// Get and execute custom query
String queryId = "subscriber.search";
SqlQuery sqlQuery = SqlQueryLocalServiceUtil.getSqlQuery(
    companyId, queryId, "MySQL");

// Execute with CustomQueryHelper
List<Map<String, Object>> results = CustomQueryHelper.getInstance()
    .executeQuery(sqlQuery.getSqlquery(), params);
```

## Implementation Details

### Key Classes and Their Purposes

#### DelegateHandler
- Singleton pattern implementation
- Manages pipeline initialization and caching
- Coordinates processor execution
- Handles pre/post operation listeners

#### RequestProcessorAbstract
- Base class for all processors
- Provides lifecycle management
- Handles error logging and performance monitoring
- Manages configuration parameters

#### GenericEntityProcessor
Located in `com.alepo.se.workflow.processor.base`, handles CRUD operations:
- Supports add, update, delete commands
- Automatic primary key generation
- Entity validation
- Transaction participation

#### TransactionHandlerLocalServiceImpl
- Wraps pipeline execution in database transactions
- Automatic rollback on errors
- Supports nested transactions
- Performance logging

#### CommonUtils
Utility class providing:
- IP address conversion (IPv4/IPv6)
- Data formatting (bytes, time)
- Map operations
- Random generation
- Locale management

### Integration Patterns

#### With Other Service Modules
```java
// From subscriber module using administrator services
String maxRetries = SystemConfigurationsLocalServiceUtil.getValue(
    companyId, 1L, "SUBSCRIBER", "MAX_RETRY_ATTEMPTS", "3");

// Audit logging from other modules
ActionLog log = ActionLogLocalServiceUtil.createActionLog(0L);
log.setOperation(operation);
log.setTableName("subscriber");
log.setRecordId(subscriberId);
ActionLogLocalServiceUtil.addActionLog(log);
```

#### Database Interaction Patterns
- Uses Liferay's Service Builder for persistence
- Custom queries through CustomQueryHelper
- Transaction management via Liferay's TransactionUtil

#### Caching Strategies
- ClusteredCacheManager for distributed caching
- Configuration values cached with automatic invalidation
- Pipeline definitions cached per company

## Usage Examples

### Basic Pipeline Execution
```java
// Simple operation execution
DelegateContext ctx = new DelegateContext();
ctx.setValue("configKey", "SMTP_HOST");
ctx.setOperationCode("getConfiguration");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
String configValue = (String) response.getValue("configValue");
```

### Complex Pipeline with Error Handling
```java
public void updateSubscriberStatus(long subscriberId, int newStatus) {
    DelegateContext ctx = new DelegateContext();
    ctx.setValue("subscriberId", subscriberId);
    ctx.setValue("newStatus", newStatus);
    ctx.setValue("reason", "Manual update");
    ctx.setOperationCode("updateSubscriberStatus");
    
    try {
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        
        if (!response.isSucceeded()) {
            // Handle specific error codes
            if (response.getStatusCode() == 900100100) {
                throw new InvalidStatusException(response.getStatusMessage());
            }
            throw new ProcessingException(response.getStatusMessage());
        }
        
        // Process success response
        Long historyId = (Long) response.getValue("historyId");
        
    } catch (AlepoCustomException e) {
        _log.error("Failed to update subscriber status", e);
        throw new PortletException(e);
    }
}
```

### DelegateHandler Usage Examples

From GenericPortlet base class:
```java
public void processAction(ActionRequest actionRequest, 
        ActionResponse actionResponse) {
    
    DelegateContext ctx = createContext(actionRequest);
    
    // Add entity data to context
    Object entity = createEntityFromRequest(actionRequest);
    ctx.setValue(entity.getClass().getName(), entity);
    
    // Execute operation
    ActionResponseClass response = processOperation(ctx);
    
    // Handle response
    if (response.isSucceeded()) {
        SessionMessages.add(actionRequest, "request-processed-successfully");
    } else {
        SessionErrors.add(actionRequest, response.getStatusKey());
    }
}
```

## Dependencies

### Module-specific Dependencies
- **Liferay Portal API**: Core portal services and utilities
- **Liferay Service Builder**: Entity generation and persistence
- **Spring Framework**: Dependency injection and AOP
- **AspectJ**: Aspect-oriented programming support
- **Groovy**: Dynamic scripting for BeanShell processors
- **Apache Commons**: Lang, Collections, IO utilities
- **BouncyCastle**: Cryptographic provider for encryption

### Inter-module Dependencies
- All ASE modules depend on administrator for:
  - Pipeline execution framework
  - Configuration management
  - Audit logging
  - Common utilities

### OSGi Service Dependencies
- Requires Liferay's MultiVMPool service for clustering
- Depends on Liferay's transaction management
- Uses OSGi component runtime for service registration

## Configuration

### Module Configuration

#### build.gradle Dependencies
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly group: "org.osgi", name: "osgi.core"
    compileOnly group: "org.osgi", name: "org.osgi.service.component.annotations"
    
    compile project(":modules:fsm-library")
    compile project(":modules:alepo-client")
    compile project(":modules:utils")
}
```

#### OSGi Bundle Configuration

In `bnd.bnd`:
```
Bundle-Name: Administrator API
Bundle-SymbolicName: com.alepo.se.administrator.api
Bundle-Version: 1.0.0
Export-Package:\
    com.alepo.se.administrator.exception,\
    com.alepo.se.administrator.model,\
    com.alepo.se.administrator.service,\
    com.alepo.se.administrator.service.persistence,\
    com.alepo.se.administrator.utils,\
    com.alepo.se.workflow.handler,\
    com.alepo.se.workflow.processor.base
```

### Liferay Configuration Files

#### System Configuration
Stored in SystemConfigurations table with structure:
- ConfigGroup: Logical grouping (e.g., "EMAIL", "SECURITY")
- ConfigKey: Unique key within group
- ConfigValue: Configuration value (supports environment variables)
- ValueType: Type hint (text, number, boolean, encrypted)

#### Pipeline Configuration
Located in `generic-artifacts/tomcat/conf/ase/tenant/pipeline/[database]/`:
- `generic-operations.txt`: Common operations
- `administrator-operations.txt`: Module-specific operations
- Database-specific versions for MySQL and Oracle

## Development & Deployment

### Module Build Process

```bash
# Build administrator module
cd ase/
./gradlew :modules:administrator:build

# Build and deploy API module
./gradlew :modules:administrator:administrator-api:deploy

# Build and deploy service module  
./gradlew :modules:administrator:administrator-service:deploy
```

### Development Workflow

1. **Service Development**:
   - Modify service.xml for entity changes
   - Run buildService to generate code
   - Customize *Impl classes for business logic
   - Build and deploy module

2. **Processor Development**:
   - Create processor extending RequestProcessorAbstract
   - Add @Component annotation
   - Implement processRequest method
   - Register in pipeline configuration

3. **Pipeline Configuration**:
   - Edit pipeline text files
   - Import through administrator UI
   - Test with DelegateHandler

### Asset Compilation

The module includes:
- Java source compilation
- Service Builder code generation
- Resource bundle processing
- OSGi metadata generation

Build outputs:
- `administrator-api/build/libs/com.alepo.se.administrator.api-1.0.0.jar`
- `administrator-service/build/libs/com.alepo.se.administrator.service-1.0.0.jar`