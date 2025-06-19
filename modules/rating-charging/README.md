# Rating & Charging Service Module

![Liferay Version](https://img.shields.io/badge/Liferay-7.4-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

A comprehensive telecommunications rating and charging engine that handles real-time billing, rate plan management, and usage-based charging for telecom services.

## Module Overview

The Rating & Charging service module is a core component of the Alepo Service Enabler (ASE) platform that provides sophisticated billing and charging capabilities for telecommunications services. It manages everything from simple flat-rate billing to complex time-based and tiered pricing models, supporting both prepaid and postpaid scenarios.

### Problem It Solves

In telecommunications, operators need to:
- Define complex pricing structures for voice, data, SMS, and other services
- Apply different rates based on time of day, customer segments, or usage volumes
- Handle real-time charging for prepaid customers
- Support promotional rates, holiday pricing, and closed user groups
- Track usage across multiple balance types (monetary, data, voice minutes)
- Integrate with mediation systems for usage processing

This module provides a complete solution for these challenges with support for multi-tenant deployments and distributed caching for high-performance billing operations.

### Business Domain

The module handles:
- **Rate Plan Management**: Define service pricing with time-based or flat rates
- **Tiered Pricing**: Volume-based pricing tiers for usage
- **Multi-Bank Support**: Different bank types for various balance categories
- **Group Billing**: Closed User Groups (CUG) with special rates
- **Holiday Rates**: Special pricing for public holidays
- **Zone-Based Rating**: Geographic or number-prefix based pricing
- **Real-time Session Management**: Track active sessions for online charging

## Module Features

- **Flexible Rate Plans**: Support for time-based, non-time-based, and tiered rating methods
- **Multi-Bank Architecture**: Multiple balance types (main, promotional, data, voice)
- **Distributed Caching**: High-performance caching with cluster-wide synchronization
- **Pipeline Integration**: Complex business workflows through processor chains
- **Real-time Charging**: Online charging for prepaid services
- **Batch Processing**: Bulk operations for rate plan activation/deactivation
- **Unit Conversion**: Automatic conversion between different quota units
- **Dependency Management**: Validates dependencies before entity modifications
- **Holiday & Zone Support**: Special rates for holidays and geographic zones

## Architecture & Components

### Module Structure
```
rating-charging/
├── rating-charging-api/          # Service interfaces and models
│   ├── cachereload/             # Cache refresh mechanisms
│   ├── constants/               # Error keys and constants
│   ├── exception/               # Custom exceptions
│   ├── model/                   # Entity models
│   ├── processor/               # Business processors
│   ├── service/                 # Service interfaces
│   └── utils/                   # Utility classes
└── rating-charging-service/     # Service implementations
    ├── model/impl/              # Model implementations
    └── service/impl/            # Service implementations
```

### Key Components

#### Service Layer
- **LocalService Interfaces**: Define business operations for each entity
- **Service Implementations**: Contains business logic and validations
- **Persistence Layer**: Liferay Service Builder generated persistence

#### Processor Layer
- **Pipeline Processors**: Implement complex business workflows
- **Error Handlers**: Manage business rule violations
- **Post-Processors**: Transform and enrich data

#### Cache Layer
- **Model Listeners**: Detect entity changes for cache refresh
- **Cache Refresh Helper**: Manages delayed cache updates
- **Cache Reload Client**: Synchronizes cache across cluster nodes

## Model Entities

### Core Rating Entities

#### RatePlan
Defines service pricing with various rating methods:
```java
<column name="ratePlanIndex" type="long" primary="true"/>
<column name="name" type="String"/>
<column name="ratingMethod" type="int"/> <!-- 0=None, 1=TimeBased, 2=NonTimeBased -->
<column name="ratingGroupIdentifier" type="Integer"/>
<column name="serviceIdentifier" type="Integer"/>
<column name="quota" type="double"/>
<column name="quotaUnit" type="int"/>
```

#### RatePlanPeriod
Time-based rating configurations:
```java
<column name="ratePlanIndex" type="int" primary="true"/>
<column name="daysInWeek" type="int" primary="true"/>
<column name="startTime" type="int" primary="true"/>
<column name="endTime" type="int"/>
<column name="rate" type="double"/>
```

#### TieredTariff & TieredTariffPolicy
Volume-based pricing tiers:
```java
<column name="tier" type="double"/>
<column name="tierUnit" type="int"/>
<column name="fixedCharge" type="double"/>
```

### Balance Management

#### BankTypes
Different balance categories:
```java
<column name="bankName" type="String"/>
<column name="bankCategory" type="int"/> <!-- 1=Main, 2=Bonus, etc. -->
<column name="serviceUnitType" type="String"/> <!-- MONEY, DATA, TIME -->
```

### Group & Policy Entities

#### CUG (Closed User Group)
Special rating groups:
```java
<column name="cugId" type="String" primary="true"/>
<column name="ratingIdentifier" type="String"/>
```

### Zone Rating

#### ZoneRates & ZoneRateNames
Geographic or prefix-based pricing:
```java
<column name="numberPrefix" type="String"/>
<column name="connectFee" type="float"/>
<column name="perMinFeeFirstUnit" type="float"/>
```

### Finder Methods
- `findByRatingGroupAndServiceIdentifier` - Find rate plans by identifiers
- `findByRatePlanIndex` - Get rate plan periods
- `findByBankCategory` - Get banks by category
- `findByCompanyId` - Multi-tenancy support

## Service Layer Implementation

### LocalService Methods

#### RatePlanLocalService
```java
public class RatePlanLocalServiceImpl extends RatePlanLocalServiceBaseImpl {
    
    // Custom validation before creation
    private void processUniqueChecksOnAdd(String operationName, 
        RatePlan ratePlanUIEntity, Integer serviceIdentifier, 
        Integer ratingGroupIdentifier) throws AlepoRollBackException {
        
        // Check for duplicate names
        RatePlan ratePlanObj = getRatePlan(ratePlanUIEntity.getName());
        if (null != ratePlanObj) {
            throw new AlepoRollBackException(
                RatingErrorKeys.KEY_ALREADY_EXISTS, ratePlanUIEntity.getName());
        }
    }
    
    // Quota conversion logic
    private RatePlan convertQuotaValues(RatePlan ratePlan) {
        double quota = 0;
        int quotaUnit;
        if (ratePlan.getQuota() != 0) {
            quotaUnit = ratePlan.getQuotaUnit();
            quota = ratePlan.getQuota();
            quota = RatingChargingUtils.convertQuota(quota, quotaUnit);
        }
        ratePlan.setQuota(quota);
        return ratePlan;
    }
}
```

#### BankTypesLocalService
```java
public class BankTypesLocalServiceImpl extends BankTypesLocalServiceBaseImpl {
    
    // Dependency check before deactivation
    public boolean deActivateBanks(String bankIndex) throws SystemException {
        boolean flag = true;
        try {
            BankTypes bankObj = BankTypesLocalServiceUtil.getBankTypes(
                Long.valueOf(bankIndex));
            
            if (checkBankDependency(bankObj)) {
                bankObj.setIsActive(0);
                BankTypes newB = BankTypesLocalServiceUtil.updateBankTypes(bankObj);
                flag = true;
            } else {
                flag = false; // Has dependencies
            }
        } catch (Exception e) {
            logger_.error("error in deactivating bank: " + e);
            flag = false;
        }
        return flag;
    }
}
```

### Transaction Management
Services use Liferay's transaction management with automatic rollback on `AlepoRollBackException`.

### Error Handling Pattern
```java
try {
    // Business logic
} catch (AlepoRollBackException e) {
    // Transaction will rollback
    throw new AlepoCustomException(e);
} catch (Exception e) {
    // Handle unexpected errors
    response.setStatusKey(operation, RatingErrorKeys.KEY_UNKNOWN_ERROR);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Entity
```xml
<entity name="NewRatingEntity" table="new_rating_table" 
    local-service="true" cache-enabled="false">
    <column name="entityId" type="long" primary="true"/>
    <column name="name" type="String"/>
    <column name="companyId" type="long"/>
    
    <finder name="CompanyId" return-type="Collection">
        <finder-column name="companyId"/>
    </finder>
</entity>
```

#### Adding Finder Methods
```xml
<finder name="NameAndCompany" return-type="NewRatingEntity" unique="true">
    <finder-column name="name"/>
    <finder-column name="companyId"/>
</finder>
```

### Customizing *Impl.java Files

#### Extending Model Implementation
```java
public class RatePlanImpl extends RatePlanBaseImpl {
    
    // Add custom validation
    @Override
    public void setQuota(double quota) {
        if (quota < 0) {
            throw new IllegalArgumentException("Quota cannot be negative");
        }
        super.setQuota(quota);
    }
    
    // Add business method
    public boolean isTimeBased() {
        return getRatingMethod() == 1;
    }
}
```

#### Customizing LocalServiceImpl
```java
@Component(
    property = "model.class.name=com.alepo.se.crm.rc.model.RatePlan",
    service = AopService.class
)
public class RatePlanLocalServiceImpl extends RatePlanLocalServiceBaseImpl {
    
    @Override
    public RatePlan addRatePlan(RatePlan ratePlan) throws SystemException {
        // Pre-processing validations
        validateRatePlan(ratePlan);
        
        // Convert units before saving
        ratePlan = convertQuataValues(ratePlan);
        
        // Set audit fields
        ratePlan.setCreateDate(new Date());
        
        return super.addRatePlan(ratePlan);
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The pipeline workflow system is implemented in the administrator module and used by rating-charging processors. Pipeline operations are executed through:

```java
DelegateContext context = new DelegateContext();
context.setOperationCode("operationName");
DelegateResponse response = DelegateHandler.getInstance().process(context);
```

### Pipeline Components

#### Processor
Java business logic execution:
```
JavaProcessor@|@com.alepo.se.crm.rc.processor.RatePlanProcessor@|@create
```

#### Bean Shell
Script-based processing:
```
BeanShell@|@if (ctx.getValue("ratingMethod") == 2) { ctx.setValue("createPeriod", true); }
```

#### Error Code
Conditional error handling:
```
ErrorCondition@|@900100100@|@ctx.getValue("status") != "SUCCESS"
```

#### Operation
High-level business operation definition:
```
[addRatePlan][This operation adds a new rate plan]
```

### Pipeline Example Analysis

```
[cloneRatePlan][Clone an existing rate plan]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@ratePlanIndexForClone,name
JavaProcessor@|@com.alepo.se.crm.rc.processor.CloneRatePlanProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@entity
```

**Flow Explanation:**
1. **MandatoryCheckProcessor**: Validates required parameters
2. **CloneRatePlanProcessor**: Executes cloning logic
3. **TransactionCommitProcessor**: Commits database transaction
4. **ErrorCondition**: Checks for errors
5. **Error Processors**: Rollback on error
6. **SetResponseProcessor**: Formats response

### Using Pipeline Workflow

#### Execute Rate Plan Operation
```java
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("addRatePlan");

// Set rate plan data
RatePlan ratePlan = RatePlanLocalServiceUtil.createRatePlan(0L);
ratePlan.setName("Premium Plan");
ratePlan.setRatingMethod(2);
ctx.getKeyparamMap().put(RatePlan.class.getName() + "Impl", ratePlan);

// Execute pipeline
DelegateResponse response = DelegateHandler.getInstance().process(ctx);

if (response.isSucceeded()) {
    RatePlan created = (RatePlan) response.getValue("entity");
}
```

## Processor Classes

### Writing Custom Processors

#### Base Pattern
```java
@Component(service = RequestProcessorAbstract.class)
public class CustomRatingProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(
        CustomRatingProcessor.class);
    
    public CustomRatingProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomRatingProcessor";
        DelegateResponse response = DelegateResponse.createResponse();
        
        try {
            // Extract context data
            String ratePlanName = ctx.getStringValue("ratePlanName");
            
            // Business logic
            RatePlan ratePlan = RatePlanLocalServiceUtil.getRatePlan(ratePlanName);
            
            // Set response
            response.setStatusKey(operation, RatingErrorKeys.KEY_SUCCESS);
            response.setValue("ratePlan", ratePlan);
            
        } catch (Exception e) {
            _log.error("Error in " + operation, e);
            response.setStatusKey(operation, RatingErrorKeys.KEY_UNKNOWN_ERROR);
        }
        
        return response;
    }
}
```

### Key Processors

#### CloneRatePlanProcessor
```java
public class CloneRatePlanProcessor extends RequestProcessorAbstract {
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        // Extract clone parameters
        String ratePlanIndexForClone = ctx.getStringValue("ratePlanIndexForClone");
        String newName = ctx.getStringValue("name");
        
        // Clone logic with validation
        RatePlan existingRatePlan = RatePlanLocalServiceUtil.getRatePlan(
            ratePlanIndexForClone);
        
        // Create new rate plan
        RatePlan clonedRatePlan = RatePlanLocalServiceUtil.createRatePlan(0L);
        // Copy properties...
        
        // Also clone rate plan periods if needed
        if (existingRatePlan.getRatingMethod() != 0) {
            cloneRatePlanPeriods(existingRatePlan, clonedRatePlan);
        }
    }
}
```

#### ActivateDeActivateBankProcessor
```java
public class ActivateDeActivateBankProcessor extends RequestProcessorAbstract {
    
    public ActivateDeActivateBankProcessor(String configurationParam) 
        throws AlepoCustomException {
        super(configurationParam, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String configParam = getConfigurationParamName();
        
        if (configParam.equalsIgnoreCase("activateBank")) {
            return activateBanks(ctx);
        } else if (configParam.equalsIgnoreCase("deActivateBank")) {
            return deActivateBanks(ctx);
        }
    }
}
```

### Context Usage Patterns

```java
// Extract simple values
String subscriberId = ctx.getStringValue("subscriberId");
String amount = ctx.getStringValue("amount");

// Extract entity objects
RatePlan ratePlan = (RatePlan) ctx.getValue(RatePlan.class.getName() + "Impl");

// Extract arrays for batch processing
String[] bankIndexes = UIHelper.getStringValues(
    ctx.getKeyparamMap(), "activateDeActiveBankTypeIndex");

// Set response values
ctx.setValue("processedCount", processedCount);
response.setValue("entity", createdEntity);
```

### Integration with Pipeline Workflow

Processors are integrated through pipeline configuration and handle:
- Input validation
- Business logic execution
- Error handling
- Response formatting
- Transaction management

## API Documentation

### Service Interfaces

#### RatePlanLocalService
- `addRatePlan(RatePlan)` - Create new rate plan with validation
- `updateRatePlan(RatePlan)` - Update with rating method transition handling
- `getRatePlan(String name)` - Find by unique name
- `getRatePlanByIdentifiers(int ratingGroup, int serviceId)` - Find by identifiers
- `deleteRatePlan(long ratePlanIndex)` - Delete with dependency check

#### BankTypesLocalService
- `activateBanks(String bankIndex)` - Activate bank type
- `deActivateBanks(String bankIndex)` - Deactivate with dependency validation
- `getBankTypesByCategory(int category)` - Get banks by category
- `getActiveBanks()` - Get all active banks

#### TieredTariffLocalService
- `addTieredTariff(TieredTariff)` - Create tiered tariff entry
- `getTieredTariffsByPolicy(long policyIndex)` - Get tariffs for policy
- `updateTierValues(long tariffIndex, double tier)` - Update tier thresholds

### Usage Examples

#### Creating a Rate Plan
```java
// Create rate plan via service
RatePlan ratePlan = RatePlanLocalServiceUtil.createRatePlan(0L);
ratePlan.setName("5GB Data Plan");
ratePlan.setRatingMethod(2); // Non-time based
ratePlan.setServiceUnitType("DATA");
ratePlan.setQuota(5000); // 5GB
ratePlan.setQuotaUnit(2); // MB

ratePlan = RatePlanLocalServiceUtil.addRatePlan(ratePlan);

// Create associated rate plan period
RatePlanPeriod period = RatePlanPeriodLocalServiceUtil.createRatePlanPeriod(
    new RatePlanPeriodPK());
period.setRatePlanIndex(ratePlan.getRatePlanIndex());
period.setRate(0.01); // $0.01 per MB
RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(period);
```

#### Pipeline Workflow Execution
```java
// Clone rate plan via pipeline
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("cloneRatePlan");
ctx.setValue("ratePlanIndexForClone", existingPlanId);
ctx.setValue("name", "Cloned Plan");
ctx.setValue("ratingGroupIdentifier", 100);
ctx.setValue("serviceIdentifier", 200);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

#### Batch Bank Activation
```java
// Activate multiple banks
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("activateBank");
String[] bankIds = {"1001", "1002", "1003"};
ctx.getKeyparamMap().put("activateDeActiveBankTypeIndex", bankIds);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
int activatedCount = (Integer) response.getValue("activatedCount");
```

## Implementation Details

### RatingChargingUtils
Provides core utility functions:
```java
public class RatingChargingUtils {
    
    // Convert quota between units
    public static double convertQuota(double quota, int quotaUnit) {
        if(SERVICE_UNIT_TYPE_DATA.equalsIgnoreCase(serviceunit)) {
            if (quotaunit == 1) {
                quota = DataConversionUtil.getInstance().convertKb2Bytes(quota);
            } else if (quotaunit == 2) {
                quota = DataConversionUtil.getInstance().convertMb2Bytes(quota);
            }
        }
        return quota;
    }
}
```

### Cache Refresh Mechanism
```java
@Component(service = ModelListener.class)
public class RatePlanCacheRefreshModelListener 
    extends BaseModelListener<RatePlan> implements CacheRefreshHelperInterface {
    
    @Override
    public void onAfterCreate(RatePlan model) throws ModelListenerException {
        super.onAfterCreate(model);
        sendDelayedRequest("AddRatePlan", String.valueOf(model.getRatePlanIndex()));
    }
}
```

### Dependency Validation
```java
private boolean checkBankDependency(BankTypes bankObj) {
    try {
        DependentCheckUtil.getInstance().validateDependencies(
            "banktypes", bankObj.getBankName(), bankObj);
        return true;
    } catch (AlepoRollBackException e) {
        return false;
    }
}
```

### Unit Conversion Utilities
```java
// Time conversion
TimeConversionUtil.getInstance().convertHours2Seconds(hours);
TimeConversionUtil.getInstance().convertMinutes2Seconds(minutes);

// Data conversion
DataConversionUtil.getInstance().convertKb2Bytes(kilobytes);
DataConversionUtil.getInstance().convertMb2Bytes(megabytes);
```

## Dependencies

### Module Dependencies
- **administrator**: Base exceptions and utilities
- **utils**: Common utilities
- **config-management**: Configuration management
- **workflow**: Pipeline framework

### Liferay Dependencies
- Portal API
- OSGi annotations
- Service Builder runtime

### External Dependencies
- SLF4J for logging
- JSON processing libraries

## Configuration

### Cache Configuration (cache_refresh.properties)
```properties
# Rate Plan cache commands
RatePlan.AddCommand=AddRatePlan
RatePlan.UpdateCommand=UpdateRatePlan
RatePlan.DeleteCommand=DeleteRatePlan
RatePlan.keyColumnName=ratePlanIndex

# Cache refresh timeout
cache.refresh.timeout.millis=30000
CacheRefreshThreads=10
```

### System Configurations
- `KbIs1000`: Use 1000 vs 1024 for KB conversion
- `cache.refresh.timeout.millis`: Delay before cache refresh
- `CacheRefreshThreads`: Thread pool size for cache operations

### OSGi Component Configuration
```java
@Component(
    property = {
        "model.class.name=com.alepo.se.crm.rc.model.RatePlan"
    },
    service = ModelListener.class
)
```

### Liferay Configuration Files

#### bnd.bnd Configuration
- Bundle symbolic names
- Export packages
- Service component runtime

## Development & Deployment

### Build Module
```bash
cd ase/
./gradlew :modules:rating-charging:build
```

### Deploy API Module
```bash
./gradlew :modules:rating-charging:rating-charging-api:deploy
```

### Deploy Service Module
```bash
./gradlew :modules:rating-charging:rating-charging-service:deploy
```


### Generate Service Code
After modifying service.xml:
```bash
./gradlew :modules:rating-charging:rating-charging-service:buildService
```

## Best Practices

1. **Always validate dependencies** before deactivating entities
2. **Use pipeline processors** for complex multi-step operations
3. **Convert units consistently** using utility classes
4. **Handle multi-tenancy** by filtering with companyId
5. **Implement cache listeners** for frequently accessed entities
6. **Use batch operations** for bulk updates
7. **Follow error handling patterns** with AlepoRollBackException
8. **Test rating method transitions** thoroughly
9. **Document complex business rules** in service implementations
10. **Monitor cache refresh performance** in production