# Provisioning Module

![Liferay 7.4](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java 11](https://img.shields.io/badge/Java-11-orange.svg)

Module type: Service Module (API & Service)

## Module Overview

The Provisioning module is a comprehensive asynchronous integration framework that automates the lifecycle management of telecommunication services across multiple external systems. It bridges the gap between the CRM platform and various network elements (AAA, PCRF, HSS, OCS, etc.) by orchestrating complex provisioning workflows whenever subscriber or service data changes.

The module solves the critical business problem of keeping external systems synchronized with CRM data changes. When a subscriber is created, modified, or when services are purchased, suspended, or terminated, the provisioning module ensures these changes are propagated to all relevant network elements through configurable Groovy scripts, maintaining consistency across the entire service delivery platform.

## The Provisioning Workflow

Based on the system's provisioning architecture, the workflow follows these key stages:

### Core Operations
- **Activation**: Provision new services to network elements when purchased
- **Modification**: Update service parameters on external systems
- **Suspension**: Temporarily disable services while maintaining configurations
- **Resumption**: Re-enable previously suspended services
- **Termination**: Remove services and clean up external system configurations

### Workflow Stages

1. **AOP Trigger Detection**: Aspect-oriented programming intercepts CRM operations
2. **Provisioning Decision**: System determines which external systems need updates
3. **Command Queuing**: Provisioning commands are queued for execution
4. **Post-Operation Processing**: After successful CRM operation, provisioning executes
5. **Script Execution**: Groovy scripts run against target systems
6. **Result Processing**: Responses are logged and processed

### Key States and Transitions
```
CRM Operation → AOP Detection → Command Queue → Script Execution → External System Update
     ↓                                                    ↓
   Failure → Retry Queue → Retry Execution ←─────────────┘
```

## Architecture & Components

### API Layer (`provisioning-api`)

The API layer defines the public contract for all provisioning operations through interfaces and data transfer objects.

**Key Interfaces:**
```java
// Core executor interface
public interface IExecutor {
    SoapResponse execute(ProvisioningCommandVO provisioningCommand);
}

// Script executor for Groovy scripts
public class ScriptExecutor {
    public SoapResponse execute(String scriptPath, ProvisioningCommandVO commandVO);
}
```

**Core DTOs:**
```java
public class ProvisioningCommandVO {
    private String operationName;
    private String provisioningTargetName;
    private Map<String, String> provisioningParam;
    private boolean async;
    // ... additional fields
}
```

### Service Layer (`provisioning-service`)

The service layer implements the provisioning workflow through Service Builder entities and custom business logic.

**Entity Model** (from service.xml):
- `ProvisioningTargets`: External system configurations
- `ProvisioningLogs`: Audit trail of all provisioning attempts
- `ProvisioningScripts`: Groovy script storage
- `CorrelationIds`: Maps CRM entities to external system IDs
- `WebhookConfig`: Event-driven provisioning configurations

## Service Layer Implementation

### Core Logic

The provisioning workflow is orchestrated through several key components:

**1. AOP Aspects** (Intercept CRM Operations):
```java
@Component(service = RequestProcessorAbstract.class)
public class ServicesTransactionsProvisioningAspect extends RequestProcessorAbstract {
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        // Detect service transaction changes
        ServicesTransactions service = (ServicesTransactions) ctx.getValue(
            ServicesTransactions.class.getName());
        
        // Trigger provisioning advice
        ProvisioningAdviceUtil.serviceTransactionProvisioningAdviceWrapper(
            ctx, service);
    }
}
```

**2. Provisioning Advice Util** (Decision Engine):
```java
public static void commonHelper(DelegateContext ctx, 
    Map<String, Map<String, String>> entityMap,
    List<ServiceParameterDetails> serviceParams,
    ProvisioningTargets target) {
    
    // Filter parameters requiring provisioning
    List<ServiceParameterDetails> filteredParams = serviceParams.stream()
        .filter(param -> "required".equals(param.getValidation()))
        .collect(Collectors.toList());
    
    // Queue provisioning command
    if (!filteredParams.isEmpty()) {
        ProvisioningCommandProducer producer = new ProvisioningCommandProducer();
        producer.produce(entityMap, filteredParams, target);
    }
}
```

**3. Command Executor** (Execution Engine):
```java
public class ProvisioningCommandExecutor {
    public void executeProvisioning(ProvisioningCommandThreadObject threadObject) {
        List<ProvisioningCommandVO> commands = threadObject.getProvisioningCommandVOList();
        
        // Separate async and sync commands
        List<ProvisioningCommandVO> asyncCommands = commands.stream()
            .filter(ProvisioningCommandVO::isAsync)
            .collect(Collectors.toList());
        
        // Execute through appropriate executors
        IExecutor asyncExecutor = ExecutorFactory.getExecutor(true);
        asyncExecutor.execute(asyncCommands);
    }
}
```

### Pipeline Workflow & Processors

The module integrates with the pipeline framework through specialized processors:

**Retry Processor Example**:
```java
@Component(service = RequestProcessorAbstract.class)
public class ProvisioningExecuteProcessor extends RequestProcessorAbstract {
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String provisioningLogIndex = ctx.getStringValue("provisioningLogIndex");
        Date provisioningDate = ctx.getDate("provisioningDate");
        
        // Retrieve failed provisioning log
        ProvisioningLogs log = ProvisioningLogsLocalServiceUtil
            .getProvisioningLogs(provisioningLogIndex, provisioningDate);
        
        // Retry provisioning
        retryProvisioningLog(log);
        
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
```

### External System Integration

The module communicates with external systems through:

1. **REST API Facades**: For HTTP-based integrations
2. **SOAP Clients**: For legacy SOAP services
3. **Groovy Scripts**: For flexible, configurable integrations

**Example Groovy Script Pattern**:
```groovy
def execute(SoapResponse response, String targetServerURL, 
           String targetServerUser, String targetServerPassword,
           String operationName, Boolean basicAuth, 
           Long subscriberIndex, String[] arguments, 
           Map<String, String> provisioningParam) {
    
    // Initialize REST client
    def aaaclient = restFactory.getClient(targetServerUser, 
        targetServerPassword, "AAA");
    
    // Set parameters
    aaaclient.addAllParameter(provisioningParam);
    
    // Execute based on operation
    if (provisioningParam.get("PROVISIONING_HOOK") == "Services.onAddCommand") {
        restResponse = aaaclient.addUser(targetServerURL);
    }
    
    // Set response
    response.setStatusCode(restResponse.getStatusCode() == 200 ? 0 : 
        restResponse.getStatusCode());
}
```

## Usage & API Invocation Example

### Consumer Module Invocation

From a service management module triggering provisioning:

```java
// In a subscriber management processor
public class UpdateSubscriberProcessor extends RequestProcessorAbstract {
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        // Update subscriber
        Subscriber subscriber = SubscriberLocalServiceUtil
            .updateSubscriber(subscriberData);
        
        // Provisioning is triggered automatically via AOP
        // The SubscriberProvisioningAspect intercepts the update
        
        return response;
    }
}
```

### Service Implementation Flow

```java
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningTargets")
public class ProvisioningTargetsLocalServiceImpl extends ProvisioningTargetsLocalServiceBaseImpl {
    
    private static Map<String, ProvisioningTargets> provisioningTargetsMap = 
        new ConcurrentHashMap<>();
    
    public ProvisioningTargets getProvisioningTargets(String provisioningTargetsName) 
            throws SystemException {
        long companyId = CompanyThreadLocal.getCompanyId();
        String key = companyId + "_" + provisioningTargetsName;
        
        // Check cache first
        if (provisioningTargetsMap.containsKey(key)) {
            return provisioningTargetsMap.get(key);
        }
        
        // Load from database
        ProvisioningTargets target = provisioningTargetsPersistence
            .findByprovisioningTargetName(provisioningTargetsName, companyId);
            
        // Cache for future use
        provisioningTargetsMap.put(key, target);
        return target;
    }
}
```

## Dependencies & Configuration

### Module Dependencies
- Liferay Portal 7.4
- AspectJ for AOP support
- Groovy runtime for script execution
- Apache CXF for SOAP services
- Jackson for JSON processing

### OSGi Configuration

Key configuration properties:
```properties
# Provisioning retry configuration
provisioning.retry.count=3
provisioning.retry.interval=60000

# Script execution timeout
provisioning.script.timeout=30000

# Async executor pool size
provisioning.async.pool.size=10
```

### Database Configuration

Provisioning targets are configured in the database:
```sql
INSERT INTO ProvisioningTargets (
    provisioningTargetName, 
    webServiceEndPoint,
    async,
    active
) VALUES (
    'AAA_SYSTEM',
    'https://aaa.example.com/api',
    true,
    true
);
```

## Development & Deployment

To deploy the entire Provisioning feature:

```bash
cd /home/alepo/WORKSPACE/ase/

# Build the API module
./gradlew :modules:provisioning:provisioning-api:build

# Build the service module with AspectJ
./gradlew :modules:provisioning:provisioning-service:build

# Deploy to Liferay
./gradlew :modules:provisioning:provisioning-api:deploy
./gradlew :modules:provisioning:provisioning-service:deploy
```

For development with Service Builder changes:
```bash
# After modifying service.xml
./gradlew :modules:provisioning:provisioning-service:buildService

# Then rebuild and deploy
./gradlew :modules:provisioning:provisioning-service:build
./gradlew :modules:provisioning:provisioning-service:deploy
```

## Key Features Summary

1. **Asynchronous Processing**: Non-blocking provisioning for better performance
2. **Retry Mechanism**: Automatic retry with configurable intervals
3. **Script-Based Integration**: Flexible Groovy scripts for external systems
4. **Multi-Tenancy**: Company-based data isolation
5. **Audit Trail**: Comprehensive logging of all provisioning attempts
6. **Webhook Support**: Event-driven provisioning capabilities
7. **Cache Management**: Performance optimization for frequently accessed data
8. **Pipeline Integration**: Seamless integration with the workflow pipeline framework