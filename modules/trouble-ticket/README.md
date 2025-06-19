# Trouble Ticket Service Module

![Liferay Version](https://img.shields.io/badge/Liferay-7.4-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

A comprehensive trouble ticket management service module for the Alepo Service Enabler (ASE) platform that provides full-featured ticketing capabilities with escalation management, hierarchy support, and audit trails.

## Module Overview

The Trouble Ticket service module is a core component of the ASE CRM system that manages customer support tickets, complaints, and service requests. It provides a complete ticketing solution with advanced features like automatic escalation, parent-child ticket relationships, department/affiliate assignment, and comprehensive audit trails. The module integrates seamlessly with the subscriber management, notification, and provisioning modules to provide a unified customer support experience.

This module solves the critical business need of tracking and managing customer issues through their entire lifecycle - from creation through resolution. It ensures SLA compliance through automatic escalation, maintains accountability through audit trails, and improves efficiency through categorization and assignment rules.

## Module Features

- **Complete Ticket Lifecycle Management**: Create, update, assign, escalate, and close tickets
- **Hierarchical Ticket Structure**: Support for parent-child ticket relationships and bulk operations
- **Automatic Escalation**: Rule-based escalation with time-based triggers and notifications
- **Multi-level Categorization**: Categories and subcategories with priority and severity settings
- **Flexible Assignment**: Assign to departments, affiliates, or specific users
- **Attachment Management**: Support for file attachments with ticket associations
- **Standard Replies**: Pre-defined response templates for common issues
- **Audit Trail**: Automatic history tracking for all ticket modifications
- **Entity Locking**: Pessimistic locking to prevent concurrent modifications
- **Custom Fields**: 20 configurable custom fields per ticket for flexibility
- **Multi-tenancy Support**: Complete isolation between different companies/tenants

## Architecture & Components

### Module Structure
```
trouble-ticket/
├── trouble-ticket-api/          # Service interfaces, models, and processors
│   ├── model/                   # Entity interfaces and wrappers
│   ├── service/                 # Service interfaces and utilities
│   ├── processor/               # Business logic processors
│   └── exception/               # Custom exceptions
└── trouble-ticket-service/      # Service implementations
    ├── model/impl/              # Entity implementations
    ├── service/impl/            # Service implementations
    ├── service/persistence/     # Persistence layer
    └── aspect/                  # Cross-cutting concerns (AOP)
```

### Key Components

1. **Service Layer**
   - `TroubleTicketsLocalService`: Core ticket management operations
   - `TroubleTicketCategoryLocalService`: Category management
   - `TroubleTicketEscalationRuleLocalService`: Escalation rule management
   - `TicketHierarchyLocalService`: Parent-child relationship management

2. **Processor Layer**
   - Business logic processors for pipeline workflow integration
   - Validation processors for status transitions and business rules
   - Bulk operation processors for mass updates

3. **Aspect Layer**
   - `AuditTrailAspect`: Automatic audit logging using AspectJ

## Model Entities

### Core Entities

#### TroubleTickets
Main ticket entity with comprehensive ticket information:
- **Identification**: troubleTicketIndex (PK), companyId (multi-tenancy)
- **Content**: problemDescription, resolutionDescription, synopsis, additionalDetails
- **Classification**: ttCategoryIndex, ttSubCategoryIndex, troubleTicketType
- **Status Management**: status, lastStatusUpdateTime, ticketDueDate, ttCloseDate
- **Assignment**: ticketOwner, affiliateIndex, assignedAffiliateIndex, userGroupIndex
- **Priority**: priority, severity
- **Relationships**: masterTicketId, hierarchyType
- **Customer Info**: subscriberIndex, mobile, raisedFor
- **Audit**: createDate, createdBy, lastModify, lastUpdatedFromIP
- **Custom Fields**: customField1-20 (flexible extension fields)
- **Comments**: internalComments, externalComments

#### TroubleTicketsHistory
Complete audit trail for all ticket changes with identical fields to TroubleTickets plus:
- **historyDate**: When the history record was created
- **updatedBy**: Who made the change

### Category Management

#### TroubleTicketCategory
High-level ticket categorization:
- **ttCategoryIndex**: Primary key
- **ttCategoryName**: Category name
- **ttCategoryDescription**: Detailed description
- **ttType**: Type classification
- **ttApplicableFor**: Applicability settings

#### TroubleTicketSubcategory
Detailed categorization with SLA settings:
- **ttSubcategoryIndex**: Primary key
- **ttCategoryIndex**: Parent category reference
- **ttSubcategoryName**: Subcategory name
- **ttSubcategoryPriority**: Default priority
- **ttSubcategorySeverity**: Default severity
- **estimatedHoursToClose**: SLA target
- **assignToAffiliate**: Assignment preference
- **availableFor**: Availability settings

### Escalation Management

#### TroubleTicketEscalationRule
Configurable escalation rules:
- **troubleTicketEscalationRuleIndex**: Primary key
- **categoryIndex/subCategoryIndex**: Rule scope
- **escalationTime**: Minutes before escalation
- **autoAssignTo**: Target for escalation
- **userRoleNames**: Role-based assignment
- **active**: Enable/disable flag
- **assignedTo**: Assignment type flag
- **Custom Fields**: 5 string, 5 numeric, 5 date fields

#### EscalationJob
Active escalation tracking:
- **escalationJobIndex**: Primary key
- **troubleTicketIndex**: Associated ticket
- **escalationDate**: When to escalate
- **troubleTicketEscalationRuleIndex**: Applied rule

### Support Entities

#### TicketAttachments
File attachment management:
- **attachmentIndex**: Primary key
- **ticketIndex**: Associated ticket
- **filename**: Original filename
- **contents**: File data (base64)
- **contentType**: MIME type
- **contentLength**: File size

#### TicketHierarchy
Parent-child relationships:
- **ticketIndex**: Child ticket
- **parentTicketIndex**: Parent ticket
- **rootTicketIndex**: Top-level ticket
- **level**: Hierarchy depth
- **isRoot/isParent**: Relationship flags

#### EntityLocks
Pessimistic locking mechanism:
- **lockIndex**: Primary key
- **entity**: Entity type
- **lockID**: Entity identifier
- **lockTime/unlockTime**: Lock duration
- **lockedBy**: User holding lock

### Finder Methods

Key finder methods defined in service.xml:
- `findByCompanyId`: Multi-tenancy support
- `findByTitleAndCompanyId`: Unique standard reply lookup
- `findByTroubleTicketApplicableFor`: Category filtering
- `findBySubCategoryDepartment`: Department assignment lookup
- `findByParentTicketIndex`: Child ticket retrieval
- `findByEscalationRuleByCategoryAndSubCategory`: Rule lookup

## Service Layer Implementation

### TroubleTicketsLocalService

#### Core Methods
```java
// Ticket creation with auto-assignment and escalation
public TroubleTickets addTroubleTickets(TroubleTickets troubleTickets) {
    // Auto-assign based on subcategory settings
    // Set priority and severity from subcategory
    // Calculate due date based on SLA
    // Create escalation jobs
    // Create history record
}

// Update with status tracking and escalation management
public TroubleTickets updateTroubleTickets(TroubleTickets troubleTickets) {
    // Track status changes
    // Update escalation jobs
    // Clean up entity locks
    // Create history record
}
```

#### Custom Business Methods
```java
// Get ticket counts for subscriber
public int getTroubleTicketCount(long subscriberIndex, int status);
public int getOpenTroubleTicketCountOfSubscriber(long subscriberIndex);

// Hierarchy management
public void updateTicketHierarchyType(long ticketIndex, int hierarchyType);

// History creation
public TroubleTicketsHistory getHistory(TroubleTickets ticket);
```

### TroubleTicketEscalationRuleLocalService

#### Escalation Rule Selection
```java
// Get appropriate rules based on assignment type
public List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(
    long categoryIndex, long subCategoryIndex, long affiliateIndex) {
    
    if (affiliateIndex > 0) {
        // Get affiliate-specific rules
        return getEscalationRuleByCategoryAndSubCategoryForAffiliate(...);
    } else {
        // Get department rules
        return getEscalationRuleByCategoryAndSubCategoryForDepartment(...);
    }
}
```

### Transaction Management

All service methods use Liferay's transaction management:
- Automatic transaction boundaries on LocalService methods
- Rollback on exceptions
- Support for nested transactions

### Error Handling

Consistent error handling pattern:
```java
try {
    // Business logic
} catch (SystemException e) {
    _log.error("Error in service method", e);
    throw e;
} catch (Exception e) {
    _log.error("Unexpected error", e);
    throw new SystemException(e);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

To add new fields or entities:

1. **Add new columns to existing entities**:
```xml
<entity name="TroubleTickets" table="troubletickets">
    <!-- Existing columns -->
    <column name="newField" type="String" db-name="NewField"/>
</entity>
```

2. **Add new finder methods**:
```xml
<finder name="StatusAndPriority" return-type="Collection">
    <finder-column name="status"/>
    <finder-column name="priority"/>
    <finder-column name="companyId"/>
</finder>
```

3. **Create new entities**:
```xml
<entity name="TicketTemplate" table="tickettemplate" local-service="true">
    <column name="templateId" type="long" primary="true"/>
    <column name="templateName" type="String"/>
    <column name="templateContent" type="String"/>
    <column name="companyId" type="long"/>
</entity>
```

### Customizing *Impl.java Files

#### Model Implementation (TroubleTicketsImpl.java)
```java
public class TroubleTicketsImpl extends TroubleTicketsBaseImpl {
    
    private int oldStatus;
    
    // Add business logic to model
    public String getTicketPriority() {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationByConfigKey(
            "trouble.ticket.priorities", String.valueOf(getPriority())
        ).getConfigValue();
    }
    
    // Track status changes
    public void setOldStatus(int oldStatus) {
        this.oldStatus = oldStatus;
    }
    
    // Get related entities
    public TroubleTicketCategory getCategory() {
        try {
            return TroubleTicketCategoryLocalServiceUtil
                .getTroubleTicketCategory(getTtCategoryIndex());
        } catch (Exception e) {
            return null;
        }
    }
}
```

#### Service Implementation (TroubleTicketsLocalServiceImpl.java)
```java
@Component(
    property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTickets",
    service = AopService.class
)
public class TroubleTicketsLocalServiceImpl extends TroubleTicketsLocalServiceBaseImpl {
    
    @Override
    public TroubleTickets addTroubleTickets(TroubleTickets troubleTickets) 
            throws SystemException {
        
        // Custom business logic before save
        processAutoAssignment(troubleTickets);
        calculateDueDate(troubleTickets);
        
        // Call parent to persist
        troubleTickets = super.addTroubleTickets(troubleTickets);
        
        // Post-save operations
        createEscalationJobs(troubleTickets);
        createHistoryRecord(troubleTickets);
        
        return troubleTickets;
    }
    
    // Custom business method
    public List<TroubleTickets> getTicketsBySubscriberAndStatus(
            long subscriberId, int status) throws SystemException {
        
        DynamicQuery query = dynamicQuery()
            .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberId))
            .add(PropertyFactoryUtil.forName("status").eq(status));
            
        return dynamicQuery(query);
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The trouble ticket module integrates with ASE's pipeline workflow system through processors that extend `RequestProcessorAbstract`. The workflow is orchestrated by `DelegateHandler` from the administrator module.

### Pipeline Components

#### Processor
Java processors for business logic execution:
```
JavaProcessor@|@com.alepo.se.crm.tt.processor.ValidateTicketStatusProcessor@|@
```

#### Bean Shell
Script-based processing for dynamic logic:
```
BeanShell@|@if (ctx.getValue("status") == 99) { ctx.setValue("closeTicket", true); }
```

#### Error Code
Conditional error handling:
```
ErrorCondition@|@900100100@|@ctx.getValue("ticketStatus") == null
```

#### Operation
High-level business operation definition:
```
[createTroubleTicket][Creates a new trouble ticket in the system]
```

### Pipeline Example Analysis

Example trouble ticket creation pipeline:
```
[createTroubleTicket][Creates a new trouble ticket]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@ttCategoryIndex,problemDescription,subscriberIndex
JavaProcessor@|@com.alepo.se.crm.tt.processor.ValidateTicketStatusProcessor@|@
JavaProcessor@|@com.alepo.se.crm.tt.processor.TroubleTicketAssignSystemUser@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@troubleTicketIndex|status|ticketOwner
```

**Pipeline Flow**:
1. **MandatoryCheckProcessor**: Validates required fields
2. **ValidateTicketStatusProcessor**: Ensures valid status transition
3. **TroubleTicketAssignSystemUser**: Auto-assigns based on rules
4. **TransactionCommitProcessor**: Commits database transaction
5. **Error handling**: Rollback on error
6. **SetResponseProcessor**: Formats response with ticket details

### Using Pipeline Workflow

```java
// Execute trouble ticket operation through pipeline
DelegateContext context = new DelegateContext();
context.setOperationCode("createTroubleTicket");
context.setValue("ttCategoryIndex", categoryId);
context.setValue("problemDescription", description);
context.setValue("subscriberIndex", subscriberId);

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String ticketIndex = context.getStringValue("troubleTicketIndex");
    String ticketOwner = context.getStringValue("ticketOwner");
}
```

## Processor Classes

### Writing Custom Processors

All processors extend `RequestProcessorAbstract`:

```java
@Component(service = RequestProcessorAbstract.class)
public class CustomTicketProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(CustomTicketProcessor.class);
    
    public CustomTicketProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomTicketProcessor";
        DelegateResponse response = new DelegateResponse();
        
        try {
            // Extract context data
            String ticketIndex = ctx.getStringValue("troubleTicketIndex");
            String action = ctx.getStringValue("action");
            
            // Perform business logic
            TroubleTickets ticket = TroubleTicketsLocalServiceUtil
                .getTroubleTickets(ticketIndex);
            
            // Process ticket
            processTicket(ticket, action);
            
            // Set response
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            ctx.setValue("processedDate", new Date());
            
        } catch (Exception e) {
            _log.error("Error processing ticket", e);
            response.setStatusKey(operation, TroubleTicketErrorKeys.KEY_PROCESSING_ERROR);
        }
        
        return response;
    }
}
```

### Available Processors

1. **ValidateTicketStatusProcessor**
   - Validates status transitions
   - Prevents invalid state changes
   - Sets old ticket object in context

2. **TroubleTicketAssignSystemUser**
   - Auto-assigns tickets based on category/subcategory
   - Sets department and affiliate assignments
   - Populates priority and severity

3. **TicketHierarchyProcessor**
   - Manages parent-child relationships
   - Supports create, update, and bulk operations
   - Returns hierarchy JSON structure

4. **TicketAttachmentProcessor**
   - Handles file uploads and downloads
   - Manages attachment metadata
   - Supports add, read, and delete operations

5. **BulkModifyTicketsProcessor**
   - Processes bulk ticket updates
   - Sends notifications for bulk changes
   - Maintains audit trail for each ticket

6. **EscalateJobsProcessor**
   - Processes pending escalations
   - Updates ticket ownership
   - Sends escalation notifications

### Context Usage Examples

```java
// Reading from context
String subscriberIndex = ctx.getStringValue("subscriberIndex");
String categoryName = ctx.getStringValue("categoryName");
TroubleTickets ticket = (TroubleTickets) ctx.getValue(TroubleTickets.class.getName());

// Writing to context
ctx.setValue("troubleTicketIndex", ticket.getTroubleTicketIndex());
ctx.setValue("assignedTo", ticket.getTicketOwner());
ctx.setValue(TroubleTickets.class.getName(), ticket);

// Checking values
if (ctx.getValue("autoAssign") != null) {
    boolean autoAssign = ctx.getBoolean("autoAssign");
}
```

## API Documentation

### Core Service Methods

#### TroubleTicketsLocalService
```java
// Create new ticket
TroubleTickets addTroubleTickets(TroubleTickets troubleTickets);

// Update existing ticket
TroubleTickets updateTroubleTickets(TroubleTickets troubleTickets);

// Get ticket by ID
TroubleTickets getTroubleTickets(long troubleTicketIndex);

// Delete ticket
TroubleTickets deleteTroubleTickets(long troubleTicketIndex);

// Custom queries
int getTroubleTicketCount(long subscriberIndex, int status);
int getOpenTroubleTicketCountOfSubscriber(long subscriberIndex);
List<TroubleTickets> getTroubleTicketsByCompanyId(long companyId);
```

#### TroubleTicketCategoryLocalService
```java
// Category operations
TroubleTicketCategory addTroubleTicketCategory(TroubleTicketCategory category);
TroubleTicketCategory getTroubleTicketCategory(String categoryName, long companyId);
List<TroubleTicketCategory> getTroubleTicketCategoriesByApplicableFor(String applicableFor);
```

#### TroubleTicketEscalationRuleLocalService
```java
// Escalation rule management
List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(
    long categoryIndex, long subCategoryIndex);
List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(
    long categoryIndex, long subCategoryIndex, long affiliateIndex);
```

## Implementation Details

### AuditTrailAspect
Uses AspectJ to automatically capture all add, update, and delete operations:
```java
@Aspect
public class AuditTrailAspect {
    
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.tt.service.base.*) && execution(* com.alepo.se.crm.tt.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }
}
```

### Status Management
Ticket statuses are configurable through system configurations:
- Status values stored as integers
- Display labels from `trouble.ticket.status` configuration
- Status transitions validated by processors

### Escalation Processing
The `EscalateJobsProcessor` runs periodically to:
1. Query pending escalation jobs
2. Check escalation time against current time
3. Update ticket assignment based on rules
4. Create notification for escalation
5. Update or remove escalation job

### Multi-tenancy Implementation
All entities include `companyId` field:
- Set automatically on entity creation
- All queries filtered by companyId
- Complete data isolation between tenants

## Usage Examples

### Creating a Trouble Ticket
```java
// Direct service call
TroubleTickets ticket = TroubleTicketsLocalServiceUtil.createTroubleTickets(0);
ticket.setCompanyId(companyId);
ticket.setProblemDescription("Customer cannot access service");
ticket.setTtCategoryIndex(categoryId);
ticket.setTtSubCategoryIndex(subCategoryId);
ticket.setSubscriberIndex(subscriberId);
ticket.setCreatedBy(userId);

ticket = TroubleTicketsLocalServiceUtil.addTroubleTickets(ticket);
```

### Using Pipeline Workflow
```java
// Through pipeline workflow
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("createTroubleTicket");
ctx.setValue("problemDescription", "Service outage");
ctx.setValue("ttCategoryIndex", 100L);
ctx.setValue("subscriberIndex", 12345L);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
String ticketId = ctx.getStringValue("troubleTicketIndex");
```

### Bulk Update Tickets
```java
// Update multiple tickets
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("bulkUpdateTickets");
ctx.setValue("ticketIds", "[1001,1002,1003]");
ctx.setValue("status", 99); // Closed
ctx.setValue("resolutionDescription", "Issue resolved");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

## Dependencies

### Module Dependencies
- **administrator-api**: Pipeline framework and delegate handler
- **subscriber-management-api**: Subscriber entity access
- **notification-api**: Notification services
- **reseller-management-api**: Affiliate management
- **inventory-management-api**: Inventory integration
- **liferay-extension-api**: Custom Liferay extensions
- **provisioning-api**: Provisioning workflow integration
- **utils**: Common utilities

### External Dependencies
- **Liferay Portal API**: Core portal services
- **AspectJ**: AOP for audit trails
- **Apache Commons**: Lang, Collections, IO, BeanUtils
- **JSON Libraries**: json-simple, org.json
- **Google Gson**: JSON serialization
- **Spring Core**: Dependency injection support

## Configuration

### OSGi Component Configuration
All services are configured as OSGi Declarative Services:
```java
@Component(
    property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTickets",
    service = AopService.class
)
```

### Build Configuration
- **Service Builder**: Configured in `buildService` task
- **AspectJ Weaving**: Compile-time weaving for audit aspects
- **Code Quality**: PMD and Checkstyle integration

### Liferay Configuration Files

#### bnd.bnd (API Module)
```properties
Bundle-Name: Trouble Ticket API
Bundle-SymbolicName: com.alepo.se.crm.tt.api
Bundle-Version: 1.0.0
Export-Package: \
    com.alepo.se.crm.tt.constants,\
    com.alepo.se.crm.tt.exception,\
    com.alepo.se.crm.tt.model,\
    com.alepo.se.crm.tt.processor,\
    com.alepo.se.crm.tt.service,\
    com.alepo.se.crm.tt.service.persistence
```

#### bnd.bnd (Service Module)
```properties
Bundle-Name: Trouble Ticket Service
Bundle-SymbolicName: com.alepo.se.crm.tt.service
Bundle-Version: 1.0.0
Liferay-Service: true
```

## Development & Deployment

### Building the Module
```bash
cd ase/
# Build API module
./gradlew :modules:trouble-ticket:trouble-ticket-api:build

# Build service module
./gradlew :modules:trouble-ticket:trouble-ticket-service:build

# Build both modules
./gradlew :modules:trouble-ticket:build
```

### Running Service Builder
After modifying service.xml:
```bash
cd ase/
./gradlew :modules:trouble-ticket:trouble-ticket-service:buildService
```

### Deploying the Module
```bash
# Deploy API module
./gradlew :modules:trouble-ticket:trouble-ticket-api:deploy

# Deploy service module
./gradlew :modules:trouble-ticket:trouble-ticket-service:deploy

# Deploy both modules
./gradlew :modules:trouble-ticket:deploy
```

### Running Tests
```bash
# Run unit tests
./gradlew :modules:trouble-ticket:test
```

### Code Quality Checks
```bash
# Run PMD analysis
./gradlew :modules:trouble-ticket:pmdMain

# Run Checkstyle
./gradlew :modules:trouble-ticket:checkstyleMain

# Run all checks
./gradlew :modules:trouble-ticket:check
```

## Notes

- Database schema is maintained separately in the database module
- Pipeline configurations are stored in the systemconfigurations table
- Ticket statuses and priorities are configurable through system configurations
- The module supports both direct service calls and pipeline workflow execution
- All operations maintain comprehensive audit trails through AspectJ
- Multi-tenancy is enforced at the service layer