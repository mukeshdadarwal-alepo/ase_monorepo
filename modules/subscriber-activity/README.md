# Subscriber Activity Module

Core business logic module for all subscriber-related operations in the Alepo Service Enabler platform.

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green.svg)
![Version](https://img.shields.io/badge/Version-12.3.3-orange.svg)

## Module Overview

The Subscriber Activity module is the central processing engine for subscriber lifecycle management in the Alepo Service Enabler (ASE) architecture. It provides comprehensive business logic for managing subscribers, their services, financial transactions, and state transitions throughout their journey in the telecommunications system.

This module serves as the orchestration layer that:
- Processes subscriber operations through a pipeline-based workflow system
- Manages complex state transitions using a configurable state machine
- Integrates with billing, provisioning, notification, and inventory systems
- Handles financial operations including payments, adjustments, and billing
- Provides event-driven processing for real-time subscriber management

## Module Features

### Core Capabilities
- **Subscriber Lifecycle Management**: Complete CRUD operations for subscriber accounts
- **Service Management**: Purchase, activation, suspension, cancellation, and switching of services
- **Financial Operations**: Payment processing, balance adjustments, billing, and refunds
- **State Machine**: Configurable state transitions for subscriber and service states
- **Hierarchical Accounts**: Parent-child subscriber relationships and group management
- **Authentication & Security**: OTP generation, password management, and security policies
- **Bulk Operations**: Mass updates, bulk service activations, and batch processing
- **Integration Framework**: Seamless integration with external billing and provisioning systems
- **Event-Driven Processing**: Real-time event handling and asynchronous operations
- **Scheduled Tasks**: Automated processes for suspensions, notifications, and maintenance

### Business Operations
- Subscriber onboarding with automated ID generation
- Service purchase with eligibility validation
- Product switching with prorated billing
- Account freeze/unfreeze capabilities
- Payment posting and balance management
- Referral and rewards program support
- eSIM allocation and management
- Promotional allowance handling

## Architecture & Components

### Module Structure
```
subscriber-activity/
├── src/main/java/com/alepo/
│   ├── se/crm/subscriber/activity/
│   │   ├── processor/           # Business logic processors
│   │   ├── listener/           # Event listeners
│   │   ├── service/            # Service layer components
│   │   ├── billing/            # Billing integration
│   │   ├── constants/          # Error keys and constants
│   │   └── util/              # Utility classes
│   └── statemachine/          # State machine framework
├── build.gradle               # Build configuration
└── bnd.bnd                   # OSGi bundle configuration
```

### Key Components

#### 1. **Processors** - Core business logic implementation
The processor package contains over 150+ specialized processors organized by functional areas:

- **Add Operations** (`processor/add/`)
  - `AddSubscriberProcessor`: Handles new subscriber registration
  - `ApprovePendingSubscriberProcessor`: Approves pending registrations
  
- **Service Operations** (`processor/service/`)
  - `PurchaseServiceProcessor`: Service purchase workflow
  - `ActivateServiceProcessor`: Bulk service activation
  - `CancelServiceProcessor`: Service cancellation logic

- **Financial Operations** (`processor/adjustment/`)
  - `PostAmountProcessor`: Payment posting
  - `BankAdjustmentProcessor`: Balance adjustments
  - `RefundProcessor`: Refund processing

- **Account Management** (`processor/freeze/`)
  - `FreezeSubscriberProcessor`: Account suspension
  - `UnfreezeSubscriberProcessor`: Account reactivation

#### 2. **State Machine** - Subscriber state management
```java
// State transition configuration
public class SubscriberStateMachineConfigurations {
    static {
        configuration.initializeConfiguration(SubscriberState.class.getName());
        configuration.setNodeIdentityName("subscriberIndex");
        // Define state transitions
    }
}
```

#### 3. **Service Facades** - Complex operation orchestration
- `ServiceFacade`: Orchestrates service purchase and activation
- `BillingFacade`: Manages billing operations

#### 4. **Listeners** - Event-driven processing
- `SubscriberPostOperationsListener`: Post-operation hooks
- `RollBackListener`: Transaction rollback handling
- `OperationHistoryListener`: Audit trail management

#### 5. **Schedulers** - Automated tasks
- `SuspendPrepaidSubscriberServiceExecuter`: Auto-suspension
- `RecurringGiftTransferScheduler`: Recurring transfers

### Data Flow

1. **Request Initiation**: External request arrives via REST/SOAP/Portal
2. **Pipeline Processing**: DelegateHandler routes to appropriate processors
3. **State Validation**: State machine validates transitions
4. **Business Logic**: Processors execute core logic
5. **Integration**: External systems are called as needed
6. **Event Handling**: Listeners process events
7. **Response**: Results returned through DelegateResponse

## Implementation Details

### Processor Pattern Implementation

All processors follow a standardized pattern extending `RequestProcessorAbstract`:

```java
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract {
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = DelegateResponse.createResponse();
        try {
            // Extract context data
            String msisdn = ctx.getStringValue("msisdn");
            String planId = ctx.getStringValue("planId");
            
            // Business logic
            Subscriber subscriber = createSubscriber(msisdn, planId);
            
            // Set response
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            response.setValue("subscriberId", subscriber.getSubscriberId());
        } catch (AlepoCustomException e) {
            response.setStatus(e);
        }
        return response;
    }
}
```

### State Machine Integration

The state machine manages subscriber lifecycle transitions:

```java
public class PostAmountTransition extends Activity {
    @Override
    public void run(Long subscriberIndex, DelegateContext ctx) {
        // Update subscriber state based on payment
        if (newBalance > 0 && currentState == SubscriberState.SUSPENDED) {
            // Transition to ACTIVE state
            updateSubscriberState(subscriberIndex, SubscriberState.ACTIVE);
        }
    }
}
```

### Service Facade Pattern

Complex operations are orchestrated through facades:

```java
public class ServiceFacade {
    public Map<String, Object> purchaseService(DelegateContext ctx) {
        // Validate eligibility
        validateServiceEligibility(subscriber, service);
        
        // Allocate from bank
        allocateServiceBank(subscriber, service);
        
        // Update inventory
        updateInventory(service);
        
        // Create transaction
        ServicesTransactions transaction = createServiceTransaction(subscriber, service);
        
        return buildResponse(transaction);
    }
}
```

### Pipeline Configuration

Operations are configured in pipeline definitions:

```
[addSubscriber][This operation add subscriber in crm]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@planId,msisdn
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.add.AddSubscriberProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@subscriberId|subscriberIndex
```

## Usage Examples

### Adding a New Subscriber

```java
// Prepare context
DelegateContext context = new DelegateContext();
context.setValue("msisdn", "1234567890");
context.setValue("email", "user@example.com");
context.setValue("planId", "BASIC_PLAN");
context.setValue("firstName", "John");
context.setValue("lastName", "Doe");
context.setOperationCode("addSubscriber");

// Execute through pipeline
DelegateResponse response = DelegateHandler.getInstance().process(context);

// Check response
if (response.isSucceeded()) {
    String subscriberId = context.getStringValue("subscriberId");
    String subscriberIndex = context.getStringValue("subscriberIndex");
}
```

### Purchasing a Service

```java
DelegateContext ctx = new DelegateContext();
ctx.setValue("subscriberId", subscriberId);
ctx.setValue("serviceId", "DATA_PACKAGE_10GB");
ctx.setValue("quantity", 1);
ctx.setOperationCode("purchaseService");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

### Activating Services in Bulk

```java
// From ActivateServiceProcessor
String indexString = ctx.getStringValue("serviceTransactionIndexes");
String[] indexes = indexString.split(",");

for (String index : indexes) {
    ServicesTransactions transaction = ServicesTransactionsLocalServiceUtil
        .getServicesTransactions(Long.parseLong(index.trim()));
    
    if (transaction.getServiceState() != ServiceState.CANCELLED.getIntValue()) {
        serviceFacade.activateService(transaction, ctx);
    }
}
```

### State Machine Transition

```java
// From state machine configuration
ActivityFactory.getSingleton().process(
    SubscriberEvents.POSTAMOUNT, 
    subscriberIndex, 
    context
);
```

### Error Handling Pattern

```java
try {
    // Business logic
    processSubscriberOperation(ctx);
} catch (NoSuchSubscriberException e) {
    throw new AlepoCustomException(
        ctx.getOperationCode(),
        SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_FOUND,
        subscriberId
    );
} catch (AlepoRollBackException e) {
    // Automatic rollback triggered
    throw e;
}
```

## Dependencies

### Inter-module Dependencies
- **subscriber-management**: Core subscriber entities and services
- **product-catalog**: Product and plan definitions
- **billing**: Billing operations and invoice generation
- **inventory-management**: SIM card and device inventory
- **notification**: SMS, email, and push notifications
- **provisioning**: Network provisioning integration
- **rating-charging**: Real-time rating and charging

### External Dependencies
- **Liferay Portal API**: Portal services and OSGi runtime
- **Apache Commons**: Utility libraries
- **SLF4J**: Logging framework
- **CompletableFuture**: Asynchronous processing

### Integration Points
- **Billing System**: SOAP/Command-line integration
- **Notification Gateway**: SMS/Email delivery
- **Provisioning System**: Network element configuration
- **Payment Gateway**: Payment processing
- **Mautic**: Marketing automation

## Configuration

### System Configurations
Key configurations managed through database:

```properties
# Maximum services activation limit
subscriber.service.activation.maxlimit=10

# Auto ID generation
subscriber.auto.id.generation=true

# Password policies
subscriber.password.minlength=8
subscriber.password.history.count=5

# State transition timeouts
subscriber.suspension.grace.days=30
```

### Pipeline Configuration
Operations are configured in pipeline definitions stored in the database:
- Operation codes map to processor sequences
- Error conditions trigger rollback processors
- Response mappings define output fields

### OSGi Configuration (bnd.bnd)
```properties
Bundle-Name: Alepo Subscriber Activity
Bundle-SymbolicName: com.alepo.se.crm.subscriber.activity
Bundle-Version: 12.3.3
Export-Package: com.alepo.se.crm.subscriber.activity.*
```

## Development & Deployment

### Build Process
```bash
# Build the module
cd ase/
./gradlew :modules:subscriber-activity:build

# Run quality checks
./gradlew :modules:subscriber-activity:check

# Deploy to Liferay
./gradlew :modules:subscriber-activity:deploy
```

### Development Guidelines
1. All business logic must be implemented as processors
2. Use DelegateContext for data passing
3. Follow error key naming conventions
4. Implement proper rollback handling
5. Use service facades for complex operations
6. Add appropriate logging for debugging

### Testing
```bash
# Run unit tests
./gradlew :modules:subscriber-activity:test

# Generate test reports
./gradlew :modules:subscriber-activity:jacocoTestReport
```

### Deployment Requirements
- Liferay 7.4.2+ running on Tomcat
- Java 11 runtime environment
- Access to configured external systems
- Database with pipeline configurations
- Proper OSGi bundle deployment order

## Monitoring and Troubleshooting

### Logging
The module uses SLF4J for comprehensive logging:
- Debug level: Detailed operation flow
- Info level: Key business events
- Error level: Exception handling

### Common Issues
1. **State Transition Failures**: Check state machine configuration
2. **Pipeline Errors**: Verify operation code mapping
3. **Integration Timeouts**: Check external system connectivity
4. **Rollback Issues**: Ensure proper transaction boundaries

### Performance Considerations
- Use bulk operations for mass updates
- Implement pagination for large result sets
- Cache frequently accessed configurations
- Monitor thread pool usage for async operations

## Future Enhancements

- Enhanced real-time event streaming
- GraphQL API support
- Improved caching strategies
- Machine learning for fraud detection
- Enhanced analytics and reporting

## References

- JavaDoc Documentation: `/docs/javadoc/`
- Pipeline Framework Guide: See ASE documentation
- State Machine Documentation: Internal wiki
- API Integration Guide: External system documentation