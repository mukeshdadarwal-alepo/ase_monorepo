# Inventory Management Service Module

![Liferay](https://img.shields.io/badge/liferay-7.4-blue)
![Java](https://img.shields.io/badge/java-11-orange)

Service layer module for comprehensive inventory management within the Alepo Service Enabler (ASE) ecosystem.

## Module Overview

The Inventory Management service module provides a robust framework for managing various types of inventory items, tracking their movement across affiliates, handling sales and returns, and maintaining detailed audit trails. This module serves as the backbone for all inventory-related operations in the ASE platform, supporting multi-tenant environments and complex business workflows.

**Problem it solves**: Enterprises need to manage diverse inventory types (SIM cards, devices, eSIM profiles, airtime) across multiple locations/affiliates with proper tracking, transfer policies, and integration with sales, billing, and subscriber management systems.

## Module Features

- **Multi-Type Inventory Support**: Manage different inventory categories with configurable attributes
- **Stock Transfer Management**: Transfer inventory between affiliates with approval workflows
- **Sales Order Processing**: Cart management, dispatch order generation, and returns
- **Inventory State Tracking**: 14 distinct states from Available to Quarantine
- **Capacity Management**: Track total, available, and reserved capacity for eSIM/profile inventories
- **Airtime Transaction Management**: Handle airtime transfers and reversals
- **Depletion Threshold Monitoring**: Automated alerts for low inventory levels
- **Comprehensive Audit Trail**: Track all inventory movements and state changes

## Architecture & Components

### Service Layer Components

```
inventory-management/
├── inventory-management-api/          # Service interfaces and models
│   ├── model/                        # Entity interfaces
│   ├── service/                      # Service layer interfaces
│   ├── processor/                    # Pipeline processors
│   └── constants/                    # Error keys and constants
└── inventory-management-service/     # Service implementations
    ├── model/impl/                   # Model implementations
    ├── service/impl/                 # Custom service logic
    └── persistence/impl/             # Persistence layer
```

### Key Service Components

- **LocalService Interfaces**: Business logic layer for each entity
- **Service Interfaces**: Remote service layer for API access
- **Persistence Layer**: Database access and custom finders
- **Processor Classes**: Pipeline workflow integration
- **Utility Classes**: Helper methods for calculations

## Model Entities

### Core Inventory Entities

#### InventoryRepository
Central entity tracking individual inventory items with 30 configurable data fields:
```java
// Key fields from service.xml
inventoryRepositoryIndex (PK)
inventoryItem
userIndex
inventoryTypeIndex
status (InventoryState enum)
location
serialNumber
totalCapacity / availableCapacity / reservedCapacity
inputData1-30 (flexible attributes)
```

#### InventoryType
Defines inventory categories and their metadata:
```java
inventoryTypeIndex (PK)
inventoryTypeName
category / subcategory
quarantinePeriod
threshold (depletion alert)
inputDataLabel1-30 (field labels)
isSaleable / saleableTag
totalCapacity
isAutoAccept
```

### Transfer Management Entities

- **StockTransferNotes**: Transfer requests between affiliates
- **StockTransferItems**: Individual items in transfers
- **StockTransferPolicy**: Transfer rules and permissions
- **StockTransferHistory**: Audit trail for transfers

### Sales Entities

- **SalesOrder**: Shopping cart functionality
- **SalesOrderDetail**: Line items in cart
- **DispatchOrder**: Finalized sales transactions
- **DispatchOrderDetail**: Dispatched items
- **SalesReturn**: Return transactions
- **SalesReturnDetail**: Returned items

## Service Layer Implementation

### Key LocalService Methods

#### InventoryRepositoryLocalServiceImpl
```java
// Inventory allocation and management
public List<InventoryRepository> getAllSubscriberInventories(long subscriberIndex);
public boolean isInventoryAvailable(long inventoryRepositoryIndex);
public void allocateInventory(long inventoryRepositoryIndex, long subscriberIndex);
public void releaseInventory(long inventoryRepositoryIndex);
public void blockInventory(long inventoryRepositoryIndex);
public void unblockInventory(long inventoryRepositoryIndex);

// Capacity management for eSIM
public void reserveInventory(String serialNumber, int capacity, long subscriberIndex);
public void releaseReservedInventory(String serialNumber, int capacity, long subscriberIndex);
```

### Transaction Management
```java
// Service methods handle transactions internally
@Transactional(propagation = Propagation.REQUIRED)
public InventoryRepository updateInventoryStatus(long inventoryId, int newStatus) {
    // Validation and business logic
    // Automatic history tracking via AspectJ
}
```

### Error Handling Pattern
```java
try {
    // Business logic
} catch (NoSuchInventoryRepositoryException e) {
    throw new AlepoCustomException(operation, 
        InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Entity Fields
```xml
<entity name="InventoryRepository" table="inventoryrepository">
    <!-- Add new field -->
    <column name="customField" type="String" db-name="CustomField" />
    
    <!-- Add finder for new field -->
    <finder return-type="Collection" name="CustomField">
        <finder-column name="customField" />
        <finder-column name="companyId" />
    </finder>
</entity>
```

#### Defining Relationships
```xml
<!-- Reference to user entity -->
<column name="userIndex" type="long" db-name="UserIndex" />

<!-- Finder for relationship queries -->
<finder return-type="Collection" name="UserInventory">
    <finder-column name="userIndex" />
    <finder-column name="status" />
    <finder-column name="companyId" />
</finder>
```

### Customizing *Impl.java Files

#### Extending Model Implementation
```java
// In InventoryRepositoryImpl.java
public class InventoryRepositoryImpl extends InventoryRepositoryBaseImpl {
    
    // Custom validation
    @Override
    public void setStatus(int status) {
        if (!InventoryState.isValidState(status)) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        super.setStatus(status);
    }
    
    // Business logic methods
    public boolean isAvailable() {
        return getStatus() == InventoryState.AVAILABLE.getIntValue();
    }
}
```

#### Extending LocalServiceImpl
```java
// In InventoryRepositoryLocalServiceImpl.java
@Component(
    property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryRepository",
    service = AopService.class
)
public class InventoryRepositoryLocalServiceImpl 
    extends InventoryRepositoryLocalServiceBaseImpl {
    
    // Custom business method
    public void transferInventory(long inventoryId, String fromLocation, 
                                 String toLocation) throws SystemException {
        InventoryRepository inventory = getInventoryRepository(inventoryId);
        
        // Validate transfer
        if (!canTransfer(inventory, fromLocation, toLocation)) {
            throw new AlepoRollBackException(
                InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
        }
        
        // Update inventory
        inventory.setLocation(toLocation);
        inventory.setStatus(InventoryState.IN_TRANSIT.getIntValue());
        updateInventoryRepository(inventory);
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation
The pipeline workflow system in ASE is implemented through `DelegateHandler` located in the administrator module. It processes business operations through sequential steps defined in pipeline configurations.

### Pipeline Components

#### Processor
Java processors for business logic execution:
```
JavaProcessor@|@com.alepo.se.crm.inventory.processor.AddInventoryProcessor@|@
```

#### Bean Shell
Script-based processing for dynamic logic:
```
BeanShell@|@if (ctx.getValue("inventoryType") == 1) { ctx.setValue("autoAccept", true); }
```

#### Error Code
Conditional error handling:
```
ErrorCondition@|@900100100@|@ctx.getValue("status") != 0
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.inventory.processor.RollbackProcessor@|@
</errorCodeProcessors>
```

#### Operation
High-level business operations combining multiple processors:
```
[addInventory][Add new inventory item to system]
```

### Pipeline Example Analysis

```
[bulkInventoryTransfer][Transfer multiple inventory items between affiliates]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@fromAffiliate,toAffiliate,inventoryItems
JavaProcessor@|@com.alepo.se.crm.inventory.processor.FetchPolicyForTransferProcessor@|@
JavaProcessor@|@com.alepo.se.crm.inventory.processor.GenerateTransferNotePreProcessor@|@
JavaProcessor@|@com.alepo.se.crm.inventory.processor.BulkInventoryTransferProcessor@|@
JavaProcessor@|@com.alepo.se.crm.inventory.processor.GenerateTransferNotePostProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100200@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.inventory.processor.RejectInventoryTransferProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@transferNoteId|itemCount|status
```

### Using Pipeline Workflow

#### Executing Operations
```java
// In InventoryDepletionThread.java
DelegateContext ctx = new DelegateContext();
ctx.setValue("inventoryTypeIndex", inventoryType.getInventoryTypeIndex());
ctx.setValue("affiliateIndex", inventoryRepository.getLocation());
ctx.setValue("threshold", inventoryType.getThreshold());
ctx.setOperationCode("checkInventoryDepletion");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

## Processor Classes

### Writing Custom Processors

All processors extend `RequestProcessorAbstract` and follow this pattern:

```java
// From AddInventoryProcessor.java
@Component(service = RequestProcessorAbstract.class)
public class AddInventoryProcessor extends GenericEntityProcessor {
    
    public AddInventoryProcessor(String configurationParam) 
        throws AlepoCustomException {
        super(configurationParam);
    }
    
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) 
        throws AlepoCustomException {
        
        long inventoryTypeIndex = GetterUtil.getLong(
            String.valueOf(ctx.getValue("inventoryTypeIndex", "0")));
        DelegateResponse response = DelegateResponse.createResponse();
        
        try {
            InventoryType inventoryType = 
                InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeIndex);
            
            // Set default values from inventory type
            if (!ctx.containsKey("cost")) {
                ctx.setValue("cost", inventoryType.getCost());
            }
            
            response = super.processCreate(ctx, entity);
            
        } catch (PortalException | SystemException e) {
            throw new AlepoCustomException(operation, 
                InventoryErrorKeys.KEY_NO_INVENTORY_TYPE_EXIST);
        }
        
        return response;
    }
}
```

### Context Usage Examples

```java
// From AcceptInventoryTransferProcessor.java
// Extracting data from context
Map<String, String[]> parameterMap = ctx.getHTTPParameterMap();
String[] transferIndexArray = parameterMap.get("transferIndex");

// Setting values in context
ctx.setValue("transactionDate", new Date());
ctx.setValue("performedBy", ctx.getUser().getScreenName());

// Using context for response
response.setStatusKey(operation, 
    InventoryErrorKeys.KEY_INVENTORY_ACCEPTED_SUCCESSFULLY, responseMessage);
```

## API Documentation

### InventoryRepositoryLocalService

```java
// Inventory state management
InventoryRepository blockInventory(long inventoryRepositoryIndex);
InventoryRepository unblockInventory(long inventoryRepositoryIndex);
boolean isInventoryAvailable(long inventoryRepositoryIndex);

// Allocation methods
void allocateInventory(long inventoryRepositoryIndex, long subscriberIndex);
void releaseInventory(long inventoryRepositoryIndex);
void releaseUserInventories(long subscriberIndex, int inventoryType);

// Capacity management for eSIM
void reserveInventory(String serialNumber, int capacity, long subscriberIndex, 
                     String location);
void releaseReservedInventory(String serialNumber, int capacity, 
                             long subscriberIndex, String location);

// Bulk operations
void updateAndAcceptInventoryRepository(StockTransferNotes stockTransferNotes, 
                                      int destInventoryStatus);
```

### StockTransferPolicyLocalService

```java
// Policy management
StockTransferPolicy createUpdateStockTransferPolicy(String policyName, 
    long affiliateIndex, boolean allowOutsideHierarchy);

// Policy validation
boolean canTransferInventory(long fromAffiliateIndex, long toAffiliateIndex, 
                           long inventoryTypeIndex);
```

## Implementation Details

### InventoryRepositoryLocalServiceImpl
Handles core inventory operations with comprehensive state management and multi-tenancy support. Key features include:
- Dynamic query building for complex searches
- Automatic history tracking via AspectJ advice
- Capacity management for eSIM profiles
- Integration with subscriber management

### StockTransferHistory Tracking
The module uses AspectJ (`InventoryRepoHistoryAdvice`) to automatically track:
- State changes
- Location transfers
- User associations
- Capacity modifications

### Custom SQL Queries
Located in `/META-INF/custom-sql/default.xml`, used for:
- Complex inventory searches
- Aggregate calculations
- Performance-optimized bulk operations

## Usage Examples

### Adding Inventory via Service
```java
// From test implementations
InventoryRepository inventory = 
    InventoryRepositoryLocalServiceUtil.createInventoryRepository(0);
inventory.setInventoryItem("SIM123456");
inventory.setInventoryTypeIndex(simTypeIndex);
inventory.setStatus(InventoryState.AVAILABLE.getIntValue());
inventory.setLocation(affiliateId);
inventory.setSerialNumber("8991234567890");

InventoryRepository added = 
    InventoryRepositoryLocalServiceUtil.addInventoryRepository(inventory);
```

### Processing Sales Order
```java
// Using pipeline for sales order
DelegateContext ctx = new DelegateContext();
ctx.setValue("salesOrderIndex", salesOrderIndex);
ctx.setValue("customerName", customerName);
ctx.setValue("customerMobile", customerMobile);
ctx.setOperationCode("dispatchSalesOrder");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

### Bulk Transfer Operation
```java
// Prepare transfer data
InventoryTransferData transferData = new InventoryTransferData();
transferData.setFromAffiliate(sourceAffiliate);
transferData.setToAffiliate(destinationAffiliate);
transferData.setInventoryItems(Arrays.asList(itemIds));

// Execute via pipeline
DelegateContext ctx = new DelegateContext();
ctx.setValue(InventoryTransferData.class.getName(), transferData);
ctx.setOperationCode("bulkInventoryTransfer");

DelegateHandler.getInstance().process(ctx);
```

## Dependencies

### Module Dependencies
- **administrator**: Core framework, pipeline infrastructure
- **rating-and-charging**: Pricing and tax calculations
- **product-catalog**: Product definitions for inventory types
- **reseller-management**: Affiliate hierarchy and permissions

### Liferay Dependencies
- Portal API 7.4
- OSGi Declarative Services
- Counter Service for ID generation

## Configuration

### OSGi Component Configuration
```java
// bnd.bnd
Bundle-Version: 12.3.2
Liferay-Service: true
-dsannotations-options: inherit
```

### Service Builder Configuration
```xml
<!-- service.xml header -->
<service-builder dependency-injector="ds" 
                package-path="com.alepo.se.crm.inventory">
    <namespace>FOO</namespace>
    <!-- Entity definitions -->
</service-builder>
```

### System Configurations
The module relies on system configurations for:
- File storage paths for transfer notes
- Depletion threshold monitoring intervals
- Transfer policy defaults

## Development & Deployment

### Build Commands
```bash
# Build the entire module
cd ase/
./gradlew :modules:inventory-management:build

# Build and deploy API module
./gradlew :modules:inventory-management:inventory-management-api:deploy

# Build and deploy service module
./gradlew :modules:inventory-management:inventory-management-service:deploy

# Generate service layer after service.xml changes
./gradlew :modules:inventory-management:inventory-management-service:buildService
```

### Development Workflow
1. Modify `service.xml` for entity changes
2. Run `buildService` to regenerate code
3. Customize `*Impl.java` files for business logic
4. Create/update processor classes for pipeline integration
5. Build and deploy modules
6. Test via pipeline operations or direct service calls