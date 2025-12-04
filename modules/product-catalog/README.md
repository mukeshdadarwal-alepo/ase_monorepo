# Product Catalog Service Module

![Java](https://img.shields.io/badge/java-11-blue.svg)
![Liferay](https://img.shields.io/badge/liferay-7.4.2-green.svg)

A comprehensive service catalog management system within the Alepo Service Enabler (ASE) platform for managing telecom/BSS products, services, billing policies, and related business entities.

## Module Overview

The **product-catalog** service module serves as the foundation for telecom service management within the ASE platform. It provides a complete product catalog system that manages the entire lifecycle of telecom products, from plan definition to service retirement, including complex billing policies, financial configurations, and geographic deployment strategies.

### Problem It Solves

In telecom environments, managing product catalogs involves complex relationships between plans, services, billing policies, fees, contracts, and promotional offers. This module addresses the challenge of:

- **Complex Product Hierarchies**: Managing services with multiple options and parameters
- **Financial Complexity**: Handling diverse fee structures, tax configurations, and discount policies  
- **Geographic Deployment**: Managing location-based service availability
- **Multi-tenant Operations**: Supporting multiple companies/tenants in a single system

### Business Domain

The module handles the **Product & Service Catalog** domain within telecom operations, encompassing:

- Product/Plan definitions and lifecycle management
- Service configurations with options and parameters
- Billing policy management and fee structures
- Contract management with tenure tracking
- Location-based service deployment
- Promotional and discount policy management
- Package recommendation engine

## Module Features

### Core Capabilities

- **37+ Business Entities**: Comprehensive coverage of product catalog domain
- **Multi-level Service Hierarchy**: Services → Service Options → Service Parameters
- **Financial Management**: Complex billing policies, fee structures, and tax configurations
- **Geographic Flexibility**: Location-based plan deployment and network mapping
- **Contract Management**: Service contracts with tenure and lifecycle tracking
- **Multi-tenancy Support**: Company-based data isolation throughout the system
- **Pipeline Integration**: Full workflow processor support for business operations

### Unique Functionalities

- **Dependency Validation**: Automatic validation prevents orphaned records
- **Service Caching**: Performance optimization for frequently accessed services
- **Tag System**: Flexible entity tagging for categorization and search
- **Multi-level Taxation**: Support for up to 10 different tax types per entity

## Architecture & Components

### Module Structure

```
product-catalog/
├── product-catalog-api/          # Service interfaces and model definitions
│   ├── src/main/java/com/alepo/se/crm/pc/
│   │   ├── constants/            # Business constants and error keys
│   │   ├── exception/            # Custom exception definitions (37+ exceptions)
│   │   ├── model/                # Entity interfaces and SOAP wrappers
│   │   ├── processor/            # Pipeline processor interfaces
│   │   └── service/              # Service interfaces (Local/Remote)
│   └── bnd.bnd                   # OSGi bundle configuration
└── product-catalog-service/      # Service implementations
    ├── src/main/java/com/alepo/se/crm/pc/
    │   ├── model/impl/           # Entity implementations
    │   ├── service/impl/         # Service implementations (37+ services)
    │   └── service/persistence/impl/ # Data access layer
    ├── src/main/resources/
    │   └── META-INF/
    │       ├── module-hbm.xml    # Hibernate mappings
    │       ├── portlet-model-hints.xml
    │       └── sql/              # Database schema files
    ├── service.xml               # Service Builder configuration
    └── bnd.bnd                   # OSGi service bundle configuration
```

### Key Components

#### Service Layer Components

- **LocalService Implementations**: 37+ service classes for business logic
- **Service Interfaces**: Remote service access for external integration
- **Persistence Layer**: Generated finder methods and custom queries
- **Model Implementations**: Entity behavior and business logic

#### Pipeline Components

- **Processor Classes**: 15+ specialized workflow processors
- **Error Handling**: Comprehensive error codes and exception management
- **Business Validators**: Dependency validation and business rule enforcement

## Model Entities

The module defines 37+ entities organized around core business areas:

### Core Product Entities

```java
// Plan - Main product offerings
public interface Plan extends PlanModel, PersistedModel {
    // Core plan management entity with billing policy associations
}

// Services - Service definitions with lifecycle commands  
public interface Services extends ServicesModel, PersistedModel {
    // Service definition entity with caching support
}

// ServiceOptions - Configurable service options with pricing
public interface ServiceOptions extends ServiceOptionsModel, PersistedModel {
    // Service option configuration with fee associations
}

// BillingPolicy - Billing rules and cycles
public interface BillingPolicy extends BillingPolicyModel, PersistedModel {
    // Complex billing policy management
}
```

### Financial Management Entities

```java
// DiscountPolicies - Discount rules and promotions
// TaxTypes/TaxTypesExtended - Tax configuration (up to 10 tax types)
// FeesType - Fee categories (setup, period, deposit, reactivation)
// ServiceOptionsFees - Service-specific fee structures
// ChargePolicy - General charging policies
```

### Key Finder Methods (service.xml)

```xml
<!-- Plan entity finders -->
<finder name="PlanName" return-type="Plan" unique="true">
    <finder-column name="planName"/>
    <finder-column name="companyId"/>
</finder>

<finder name="PlanState" return-type="Collection">
    <finder-column name="planState"/>
    <finder-column name="companyId"/>
</finder>

<!-- Services entity finders -->
<finder name="ServiceName" return-type="Services" unique="true">
    <finder-column name="serviceName"/>
    <finder-column name="companyId"/>
</finder>

<finder name="ServiceClass" return-type="Collection">
    <finder-column name="serviceClass"/>
    <finder-column name="companyId"/>
</finder>
```

**Database Schema Note**: Actual database schema files are located in the `modules/database/MySQL` directory. This service module manages the business logic and entity relationships defined above.

## Service Layer Implementation

### LocalService Implementation Patterns

#### Core Service Operations

```java
// Plan management with dependency validation
public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException {
    // Validate dependencies before deletion
    DependentCheckUtil.getInstance().validateDependencies("plan", plan.getPlanName(), plan);
    Plan plan1 = planPersistence.remove(plan);
    // Clean up associated tags
    TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, plan.getPlanIndex());
    return plan1;
}

// Service caching for performance optimization
private static Map<String, Services> allServiceMap = new ConcurrentHashMap<>();

public Services getServices(String serviceName) throws SystemException {
    long companyId = CompanyThreadLocal.getCompanyId();
    String cacheKey = companyId + "_" + serviceName;
    
    if (!allServiceMap.containsKey(cacheKey)) {
        synchronized (allServiceMap) {
            if (!allServiceMap.containsKey(cacheKey)) {
                Services service = servicesPersistence.findByServiceName(serviceName, companyId);
                allServiceMap.put(cacheKey, service);
            }
        }
    }
    return allServiceMap.get(cacheKey);
}
```

#### Transaction Management

```java
// Service method with proper transaction handling
@Override
public BillingPolicy addBillingPolicy(BillingPolicy billingPolicy) 
        throws SystemException, AlepoCustomException {
    try {
        // Validation logic
        if (Validator.isNull(billingPolicy.getPolicyName())) {
            throw new AlepoCustomException(operation, 
                ProductCatalogErrorKeys.KEY_POLICY_NAME_REQUIRED);
        }
        
        // Business logic
        billingPolicy.setCreateDate(new Date());
        billingPolicy.setModifiedDate(new Date());
        
        return super.addBillingPolicy(billingPolicy);
        
    } catch (Exception e) {
        if (e instanceof AlepoCustomException) {
            throw e;
        }
        throw new AlepoCustomException(operation, 
            ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, e.getMessage());
    }
}
```

### Error Handling Patterns

```java
// Standard exception handling with specific error keys
try {
    // Business logic implementation
} catch (NoSuchPlanException e) {
    throw new AlepoCustomException(operation, ProductCatalogErrorKeys.KEY_PLAN_NOT_FOUND);
} catch (AlepoRollBackException e) {
    throw e; // Re-throw rollback exceptions
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    throw new AlepoCustomException(operation, ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Entities

```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.crm.pc">
    <namespace>productcatalog</namespace>
    
    <!-- New entity definition -->
    <entity name="NewCatalogEntity" table="new_catalog_entity" local-service="true">
        <!-- Primary key -->
        <column name="entityId" type="long" primary="true" db-name="EntityId"/>
        
        <!-- Business fields -->
        <column name="entityName" type="String" db-name="EntityName"/>
        <column name="entityType" type="String" db-name="EntityType"/>
        <column name="status" type="int" db-name="Status"/>
        
        <!-- Audit fields -->
        <column name="createDate" type="Date" db-name="CreateDate"/>
        <column name="modifiedDate" type="Date" db-name="ModifiedDate"/>
        
        <!-- Multi-tenancy -->
        <column name="companyId" type="long" db-name="CompanyId"/>

        <!-- Finder methods -->
        <finder name="EntityName" return-type="NewCatalogEntity" unique="true">
            <finder-column name="entityName"/>
            <finder-column name="companyId"/>
        </finder>

        <finder name="Status" return-type="Collection">
            <finder-column name="status"/>
            <finder-column name="companyId"/>
        </finder>
    </entity>
</service-builder>
```

#### Adding Finder Methods

```xml
<!-- Complex finder with multiple conditions -->
<finder name="ActivePlansWithBilling" return-type="Collection">
    <finder-column name="planState" comparator="=" value="1"/>
    <finder-column name="billingPolicyIndex" comparator="!=" value="null"/>
    <finder-column name="companyId"/>
</finder>

<!-- Finder with WHERE clause -->
<finder name="ExpiredContracts" return-type="Collection" 
        where="contractEndDate &lt; NOW() AND contractState = 1">
    <finder-column name="companyId"/>
</finder>
```

### Customizing *Impl.java Files

#### Modifying BaseModelImpl Classes

```java
// In PlanImpl.java - Add custom business logic
public class PlanImpl extends PlanBaseImpl {

    // Custom business method
    public boolean isActive() {
        return getPlanState() == 1;
    }

    // Custom validation
    @Override
    public void setPlanName(String planName) {
        if (Validator.isNull(planName) || planName.trim().isEmpty()) {
            throw new IllegalArgumentException("Plan name cannot be empty");
        }
        super.setPlanName(planName.trim().toUpperCase());
    }

    // Custom computed property
    public String getDisplayName() {
        return getPlanName() + " (" + getPlanCode() + ")";
    }
}
```

#### Customizing LocalServiceImpl Classes

```java
// In PlanLocalServiceImpl.java - Add business logic
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Plan",
           service = AopService.class)
public class PlanLocalServiceImpl extends PlanLocalServiceBaseImpl {

    @Override
    public Plan addPlan(Plan plan) throws SystemException {
        // Pre-processing
        plan.setCreateDate(new Date());
        plan.setModifiedDate(new Date());
        
        // Validation
        validatePlan(plan);
        
        return super.addPlan(plan);
    }

    // Custom business method
    public List<Plan> getActivePlansForLocation(String locationCode) 
            throws SystemException {
        // Custom business logic combining multiple entities
        List<LocationPlanMapping> mappings = 
            LocationPlanMappingLocalServiceUtil.getMappingsByLocation(locationCode);
        
        List<Plan> activePlans = new ArrayList<>();
        for (LocationPlanMapping mapping : mappings) {
            Plan plan = getPlan(mapping.getPlanIndex());
            if (plan.isActive()) {
                activePlans.add(plan);
            }
        }
        return activePlans;
    }

    private void validatePlan(Plan plan) throws AlepoRollBackException {
        if (Validator.isNull(plan.getPlanName())) {
            throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_PLAN_NAME_REQUIRED);
        }
        
        // Check for duplicate plan names
        try {
            Plan existing = planPersistence.findByPlanName(plan.getPlanName(), plan.getCompanyId());
            if (existing != null && existing.getPlanIndex() != plan.getPlanIndex()) {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_DUPLICATE_PLAN_NAME);
            }
        } catch (NoSuchPlanException e) {
            // Plan name is unique, which is what we want
        }
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The product catalog module integrates with the ASE pipeline workflow system through the `DelegateHandler` framework located in `modules/administrator/administrator-api/src/main/java/com/alepo/se/workflow/handler`.

#### Basic Pipeline Execution Pattern

```java
// Execute pipeline workflow
DelegateContext context = new DelegateContext();
context.setValue("planName", planName);
context.setValue("billingPolicyIndex", billingPolicyIndex);
context.setOperationCode("createPlan");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    Long planIndex = (Long) response.getValue("planIndex");
    // Handle success
} else {
    // Handle error
    String errorMessage = response.getStatusMessage();
}
```

### Pipeline Components

#### 1. Processor - Java Business Logic Execution

```java
@Component(service = RequestProcessorAbstract.class)
public class PlanProcessor extends GenericEntityProcessor {

    private static final Log _log = LogFactoryUtil.getLog(PlanProcessor.class);

    public PlanProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) 
            throws AlepoCustomException {
        String operation = "PlanProcessor.processCreate";
        DelegateResponse response = getNewResponseObject();

        try {
            // 1. Create plan entity
            DelegateResponse entityResponse = addEntityData(ctx, entity, true);
            if (!entityresponse.isSucceeded()) {
                return entityResponse;
            }

            // 2. Get created plan
            String planName = ctx.getValue("planName").toString();
            Plan planObj = PlanLocalServiceUtil.getPlan(planName);

            // 3. Associate tags and tokens
            String tagToken = (String) ctx.getValue("tagToken");
            if (Validator.isNotNull(tagToken)) {
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(
                    planObj.getPlanIndex(), Plan.class, tagToken);
            }

            // 4. Create location mappings
            Object productLocations = ctx.getValue("productLocations");
            if (productLocations != null) {
                LocationPlanMappingLocalServiceUtil.createPlanLocationMapping(
                    planObj.getPlanIndex(), productLocations);
            }

            // 5. Set response values
            response.setValue("planIndex", planObj.getPlanIndex());
            response.setValue("planName", planObj.getPlanName());
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);

        } catch (Exception e) {
            _log.error("Error in PlanProcessor.processCreate", e);
            response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_PLAN_CREATION_FAILED, 
                e.getMessage());
        }

        return response;
    }
}
```

#### 2. Bean Shell - Script-Based Processing

```java
// Example BeanShell usage in pipeline
BeanShell@|@
if (ctx.getValue("planType").equals("PREPAID")) {
    ctx.setValue("billingCycle", 30);
    ctx.setValue("creditLimit", 0);
} else {
    ctx.setValue("billingCycle", 30);
    ctx.setValue("creditLimit", 1000);
}
```

#### 3. Error Code - Conditional Error Handling

```java
// Error condition checking in pipeline
ErrorCondition@|@900100100@|@ctx.getValue("planIndex") == null
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.pc.processor.DeletePlanProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
```

#### 4. Operation - High-Level Business Operations

```java
// High-level operation combining multiple processors
[createPlanWithServices][Create plan with associated services and billing]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@planName,billingPolicyIndex
JavaProcessor@|@com.alepo.se.crm.pc.processor.ValidatePlanDataProcessor@|@
JavaProcessor@|@com.alepo.se.crm.pc.processor.PlanProcessor@|@
JavaProcessor@|@com.alepo.se.crm.pc.processor.AssociateServicesProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.pc.processor.CleanupPlanProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@planIndex|planName
```

### Pipeline Example Analysis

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
6. **Error Processors**: Cleanup operations if error occurs
7. **SetResponseProcessor**: Formats final response with subscriber details

### Using Pipeline Workflow

#### Context Management and Data Passing

```java
// Setting up context for plan creation pipeline
DelegateContext context = new DelegateContext();

// Required parameters
context.setValue("planName", "Premium Plan");
context.setValue("planCode", "PREM001");
context.setValue("billingPolicyIndex", 123L);

// Optional parameters
context.setValue("tagToken", "premium,unlimited,postpaid");
context.setValue("productLocations", locationIds);
context.setValue("serviceOptionIndex", serviceOptionIds);

// Type-specific parameters for processors
context.setValue("SetupFeeWaiverAmount", 100L);  // long type
context.setValue("DepositWaiverAmount", 50L);    // long type

// Execute pipeline
context.setOperationCode("createPlanWithServices");
DelegateResponse response = DelegateHandler.getInstance().process(context);

// Process response
if (response.isSucceeded()) {
    String planIndex = context.getStringValue("planIndex");
    String planName = context.getStringValue("planName");
    
    // Additional processing
    Plan createdPlan = PlanLocalServiceUtil.getPlan(planIndex);
} else {
    String errorKey = response.getStatusKey();
    String errorMessage = response.getStatusMessage();
    // Handle error
}
```

## Processor Classes

### Writing Custom Processors

#### Base Processor Implementation

```java
@Component(service = RequestProcessorAbstract.class)
public class ValidatePlanDataProcessor extends RequestProcessorAbstract {

    private static final Log _log = LogFactoryUtil.getLog(ValidatePlanDataProcessor.class);

    public ValidatePlanDataProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "ValidatePlanDataProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            // Extract parameters from context
            String planName = ctx.getStringValue("planName");
            String planCode = ctx.getStringValue("planCode");
            String billingPolicyIndex = ctx.getStringValue("billingPolicyIndex");

            // Validation logic
            if (Validator.isNull(planName)) {
                response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_PLAN_NAME_REQUIRED);
                return response;
            }

            if (Validator.isNull(planCode)) {
                response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_PLAN_CODE_REQUIRED);
                return response;
            }

            // Check for duplicate plan name
            try {
                Plan existingPlan = PlanLocalServiceUtil.getPlan(planName);
                if (existingPlan != null) {
                    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_DUPLICATE_PLAN_NAME);
                    return response;
                }
            } catch (NoSuchPlanException e) {
                // Plan name is unique, which is what we want
            }

            // Validate billing policy exists
            if (billingPolicyIndex != null) {
                try {
                    BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex);
                } catch (NoSuchBillingPolicyException e) {
                    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_BILLING_POLICY_NOT_FOUND);
                    return response;
                }
            }

            // Set validated data back to context
            ctx.setValue("validatedPlanName", planName.trim().toUpperCase());
            ctx.setValue("validatedPlanCode", planCode.trim().toUpperCase());

            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);

        } catch (Exception e) {
            _log.error("Error in ValidatePlanDataProcessor", e);
            response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_VALIDATION_ERROR, 
                e.getMessage());
        }

        return response;
    }
}
```

#### Context Usage and Data Manipulation

```java
// Processor for associating services with plans
@Component(service = RequestProcessorAbstract.class)
public class AssociateServicesProcessor extends RequestProcessorAbstract {

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "AssociateServicesProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            // Extract data from context
            String planIndex = ctx.getStringValue("planIndex");
            String serviceNames = ctx.getStringValue("serviceNames");

            if (planIndex == null || Validator.isNull(serviceNames)) {
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
                return response;
            }

            // Process service associations
            String[] serviceNameArray = serviceNames.split(",");
            List<Long> associatedServiceIds = new ArrayList<>();

            for (String serviceName : serviceNameArray) {
                serviceName = serviceName.trim();
                
                try {
                    Services service = ServicesLocalServiceUtil.getServices(serviceName);
                    
                    // Create plan-service association
                    PlanServiceOptions planServiceOption = PlanServiceOptionsLocalServiceUtil.createPlanServiceOptions(0L);
                    planServiceOption.setPlanIndex(planIndex);
                    planServiceOption.setServiceIndex(service.getServiceIndex());
                    planServiceOption.setCreateDate(new Date());
                    
                    planServiceOption = PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(planServiceOption);
                    
                    associatedServiceIds.add(service.getServiceIndex());
                    
                } catch (NoSuchServicesException e) {
                    _log.warn("Service not found: " + serviceName);
                }
            }

            // Set results in context for next processors
            ctx.setValue("associatedServiceIds", associatedServiceIds);
            ctx.setValue("serviceAssociationCount", associatedServiceIds.size());

            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);

        } catch (Exception e) {
            _log.error("Error in AssociateServicesProcessor", e);
            response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SERVICE_ASSOCIATION_FAILED, 
                e.getMessage());
        }

        return response;
    }
}
```

### Error Handling in Processors

```java
// Standard error handling pattern in processors
try {
    // Business logic implementation
    processBusinessLogic(ctx);

} catch (NoSuchPlanException e) {
    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_PLAN_NOT_FOUND);
    return response;
} catch (AlepoRollBackException e) {
    response.setStatusKey(operation, e.getErrorKey(), e.getErrorParameters());
    return response;
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, e.getMessage());
    return response;
}

// Success case
response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
```

### Integration with Pipeline Workflow

#### Processor Configuration in Pipeline

```
[createProductWithOptions][Create product with service options and billing]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@productName,productType
JavaProcessor@|@com.alepo.se.crm.pc.processor.ValidatePlanDataProcessor@|@
JavaProcessor@|@com.alepo.se.crm.pc.processor.PlanProcessor@|@
JavaProcessor@|@com.alepo.se.crm.pc.processor.AssociateServicesProcessor@|@
JavaProcessor@|@com.alepo.se.crm.pc.processor.CreateServiceOptionProcessor@|@optionName:String,optionType:String
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.crm.pc.processor.CleanupPlanProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@planIndex|planName|serviceCount
```

## API Documentation

### Core Service Interfaces

#### PlanLocalService

```java
// Primary plan management operations
public interface PlanLocalService extends BaseLocalService, PersistedModelLocalService {
    
    /**
     * Adds a new plan to the system with validation
     */
    public Plan addPlan(Plan plan) throws SystemException;
    
    /**
     * Creates a new plan instance
     */
    public Plan createPlan(long planIndex);
    
    /**
     * Deletes a plan with dependency validation
     */
    public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException;
    
    /**
     * Gets plan by primary key
     */
    public Plan getPlan(long planIndex) throws SystemException, NoSuchPlanException;
    
    /**
     * Gets plan by unique business key
     */
    public Plan getPlan(String planName, long companyId) throws SystemException, NoSuchPlanException;
    
    /**
     * Gets all active plans for a company
     */
    public List<Plan> getActivePlans(long companyId) throws SystemException;
    
    /**
     * Gets plans by state
     */
    public List<Plan> getPlansByState(int planState, long companyId) throws SystemException;
}
```

#### ServicesLocalService

```java
// Service management operations with caching
public interface ServicesLocalService extends BaseLocalService, PersistedModelLocalService {
    
    /**
     * Gets service by name with caching
     */
    public Services getServices(String serviceName, long companyId) throws SystemException;
    
    /**
     * Gets services by class
     */
    public List<Services> getServicesByClass(String serviceClass, long companyId) throws SystemException;
    
    /**
     * Gets all active services
     */
    public List<Services> getActiveServices(long companyId) throws SystemException;
    
    /**
     * Clears service cache
     */
    public void clearServiceCache();
}
```

#### BillingPolicyLocalService

```java
// Billing policy management
public interface BillingPolicyLocalService extends BaseLocalService, PersistedModelLocalService {
    
    /**
     * Gets billing policy by name
     */
    public BillingPolicy getBillingPolicy(String policyName, long companyId) 
        throws SystemException, NoSuchBillingPolicyException;
    
    /**
     * Gets policies by billing cycle
     */
    public List<BillingPolicy> getPoliciesByBillingCycle(int billingCycle, long companyId) 
        throws SystemException;
    
    /**
     * Validates billing policy configuration
     */
    public boolean validateBillingPolicy(BillingPolicy policy) throws SystemException;
}
```

### Usage Examples

#### Basic Service Usage

```java
// Get plan by name
try {
    Plan plan = PlanLocalServiceUtil.getPlan("Premium Plan", companyId);
    System.out.println("Plan found: " + plan.getPlanName());
} catch (NoSuchPlanException e) {
    System.out.println("Plan not found");
}

// Get all active plans
List<Plan> activePlans = PlanLocalServiceUtil.getActivePlans(companyId);
for (Plan plan : activePlans) {
    System.out.println("Active Plan: " + plan.getPlanName());
}

// Create new plan
Plan newPlan = PlanLocalServiceUtil.createPlan(0L);
newPlan.setPlanName("New Premium Plan");
newPlan.setPlanCode("NPP001");
newPlan.setPlanState(1); // Active
newPlan.setCompanyId(companyId);
newPlan = PlanLocalServiceUtil.addPlan(newPlan);
```

#### Service with Caching

```java
// Service lookup with automatic caching
Services service = ServicesLocalServiceUtil.getServices("Voice Service", companyId);

// Get service options for a service
List<ServiceOptions> options = ServiceOptionsLocalServiceUtil.getServiceOptionsByService(
    service.getServiceIndex(), companyId);

// Clear cache when needed
ServicesLocalServiceUtil.clearServiceCache();
```

#### Complex Entity Relationships

```java
// Get plan with all associated entities
Plan plan = PlanLocalServiceUtil.getPlan("Premium Plan", companyId);

// Get billing policy for the plan
BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(
    plan.getBillingPolicyIndex());

// Get plan service options
List<PlanServiceOptions> planServiceOptions = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptions(
    plan.getPlanIndex(), companyId);

// Get associated services
for (PlanServiceOptions pso : planServiceOptions) {
    Services service = ServicesLocalServiceUtil.getServices(pso.getServiceIndex());
    
    // Get service options
    List<ServiceOptions> serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptionsByService(
        service.getServiceIndex(), companyId);
    
    for (ServiceOptions option : serviceOptions) {
        // Get option fees
        List<ServiceOptionsFees> fees = ServiceOptionsFeesLocalServiceUtil.getFeesByServiceOption(
            option.getServiceOptionIndex(), companyId);
    }
}
```

## Implementation Details

### Core Service Implementations

#### PlanLocalServiceImpl

**Purpose**: Manages the complete lifecycle of telecom plans including creation, modification, validation, and deletion with dependency checking.

**Key Methods**:
- `deletePlan()`: Validates dependencies before deletion and cleans up associated tags
- `getPlan()`: Retrieves plans by name or index with multi-tenant support
- Custom validation and business rule enforcement

**Location**: `product-catalog-service/src/main/java/com/alepo/se/crm/pc/service/impl/PlanLocalServiceImpl.java`

```java
public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException {
    // Dependency validation using DependentCheckUtil
    DependentCheckUtil.getInstance().validateDependencies("plan", plan.getPlanName(), plan);
    Plan plan1 = planPersistence.remove(plan);
    // Clean up associated tags and tokens
    TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, plan.getPlanIndex());
    return plan1;
}
```

#### ServicesLocalServiceImpl

**Purpose**: Provides high-performance service management with caching capabilities and lifecycle management.

**Key Features**:
- Implements service caching using `ConcurrentHashMap` for performance
- Multi-tenant service lookups
- Cache invalidation strategies

**Location**: `product-catalog-service/src/main/java/com/alepo/se/crm/pc/service/impl/ServicesLocalServiceImpl.java`

```java
private static Map<String, Services> allServiceMap = new ConcurrentHashMap<>();

public Services getServices(String serviceName) throws SystemException {
    long companyId = CompanyThreadLocal.getCompanyId();
    String cacheKey = companyId + "_" + serviceName;
    
    if (!allServiceMap.containsKey(cacheKey)) {
        synchronized (allServiceMap) {
            if (!allServiceMap.containsKey(cacheKey)) {
                Services service = servicesPersistence.findByServiceName(serviceName, companyId);
                allServiceMap.put(cacheKey, service);
            }
        }
    }
    return allServiceMap.get(cacheKey);
}
```

### Processor Implementation Details

#### PlanProcessor

**Purpose**: Handles plan creation within pipeline workflows including tag association and location mapping.

**Key Operations**:
- Plan entity creation with validation
- Tag and token association
- Location mapping creation
- Service option associations

**Location**: `product-catalog-service/src/main/java/com/alepo/se/crm/pc/processor/PlanProcessor.java`

**Business Logic**:
1. Creates plan entity using GenericEntityProcessor
2. Associates tags using TagsAndTokensLocalServiceUtil  
3. Creates location mappings via LocationPlanMappingLocalServiceUtil
4. Handles service option associations

#### CreateServiceProcessor

**Purpose**: Manages service creation with tag management and parameter configuration.

**Integration Points**:
- Tag system integration for categorization
- Service parameter configuration
- Cache invalidation after creation

### Database Interaction Patterns

#### Multi-Tenancy Support

Every entity includes `companyId` for tenant isolation:

```java
// All finder methods include companyId
public List<Plan> findByPlanState(int planState, long companyId) throws SystemException {
    return planPersistence.findByPlanState(planState, companyId);
}

// Service lookups are company-scoped
public Services getServices(String serviceName, long companyId) throws SystemException {
    return servicesPersistence.findByServiceName(serviceName, companyId);
}
```

#### Dependency Validation

The module uses `DependentCheckUtil` for referential integrity:

```java
// Before deleting any entity, validate dependencies
DependentCheckUtil.getInstance().validateDependencies(
    "systemConfigurationKey", "entityIdentifier", entityObject);
```

#### Caching Strategies

**Service-Level Caching**: Services are cached using compound keys (companyId + serviceName) for performance optimization in frequently accessed lookups.

**Cache Invalidation**: Manual cache clearing methods are provided for data consistency after updates.

### Error Handling Architecture

#### ProductCatalogErrorKeys Interface

**Purpose**: Defines 50+ specific error codes for different failure scenarios.

**Key Error Categories**:
- Plan validation errors (`KEY_PLAN_NAME_REQUIRED`, `KEY_DUPLICATE_PLAN_NAME`)
- Service association failures (`KEY_SERVICE_NOT_FOUND`, `KEY_SERVICE_ASSOCIATION_FAILED`)
- Billing policy constraints (`KEY_BILLING_POLICY_NOT_FOUND`)
- Tax configuration issues (`KEY_INVALID_TAX_CONFIGURATION`)

**Location**: `product-catalog-api/src/main/java/com/alepo/se/crm/pc/constants/ProductCatalogErrorKeys.java`

### Business Constants

#### FeeCategoryConstants

**Purpose**: Manages fee category definitions and utility methods.

**Fee Categories**:
- Setup fees, periodic fees, deposit fees, reactivation fees
- GL code mappings for accounting integration
- Fee type validation utilities

#### ServiceOptionType

**Purpose**: Provides service option classification system for different types of configurable service options.

### JavaDoc References

Comprehensive JavaDoc documentation is available at:
- **API Documentation**: `product-catalog-api/docs/javadoc/index.html`
- **Service Documentation**: `product-catalog-service/docs/javadoc/index.html`

**Key Documented Classes**:
- All service interfaces with method descriptions
- Model entities with field explanations
- Processor classes with business logic documentation
- Exception classes with usage scenarios

## Usage Examples

### DelegateHandler Usage Examples

#### Plan Creation Pipeline

```java
// Create plan using pipeline workflow
DelegateContext context = new DelegateContext();
context.setValue("planName", "Premium Unlimited Plan");
context.setValue("planCode", "PUP001");
context.setValue("planDescription", "Unlimited calls and data");
context.setValue("billingPolicyIndex", 123L);
context.setValue("tagToken", "premium,unlimited,postpaid");
context.setValue("productLocations", Arrays.asList(1L, 2L, 3L));

context.setOperationCode("createPlanWithServices");
DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String planIndex = context.getStringValue("planIndex");
    String planName = context.getStringValue("planName");
    System.out.println("Plan created successfully: " + planName + " (ID: " + planIndex + ")");
} else {
    System.err.println("Plan creation failed: " + response.getStatusMessage());
}
```

#### Service Configuration Pipeline

```java
// Configure service with options using pipeline
DelegateContext context = new DelegateContext();
context.setValue("serviceName", "Data Service");
context.setValue("serviceClass", "DATA");
context.setValue("serviceType", "VOLUME");
context.setValue("defaultOptions", "speed:100Mbps,volume:50GB");

context.setOperationCode("configureServiceWithOptions");
DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String serviceIndex = context.getStringValue("serviceIndex");
    String optionCount = context.getStringValue("optionCount");
    System.out.println("Service configured with " + optionCount + " options");
}
```

### Service Layer Usage

#### Complex Business Operations

```java
// Business scenario: Create a complete product offering
public class ProductCatalogManager {
    
    public void createCompleteProductOffering(String planName, String[] serviceNames, 
            Long billingPolicyIndex, String[] locations) {
        
        try {
            // 1. Create the plan
            Plan plan = PlanLocalServiceUtil.createPlan(0L);
            plan.setPlanName(planName);
            plan.setPlanCode(generatePlanCode(planName));
            plan.setBillingPolicyIndex(billingPolicyIndex);
            plan.setPlanState(1); // Active
            plan.setCompanyId(CompanyThreadLocal.getCompanyId());
            
            plan = PlanLocalServiceUtil.addPlan(plan);
            
            // 2. Associate services
            for (String serviceName : serviceNames) {
                Services service = ServicesLocalServiceUtil.getServices(serviceName, 
                    CompanyThreadLocal.getCompanyId());
                
                PlanServiceOptions planServiceOption = PlanServiceOptionsLocalServiceUtil.createPlanServiceOptions(0L);
                planServiceOption.setPlanIndex(plan.getPlanIndex());
                planServiceOption.setServiceIndex(service.getServiceIndex());
                planServiceOption.setCreateDate(new Date());
                
                PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(planServiceOption);
            }
            
            // 3. Create location mappings
            for (String locationCode : locations) {
                LocationPlanMapping mapping = LocationPlanMappingLocalServiceUtil.createLocationPlanMapping(0L);
                mapping.setPlanIndex(plan.getPlanIndex());
                mapping.setLocationCode(locationCode);
                mapping.setCreateDate(new Date());
                
                LocationPlanMappingLocalServiceUtil.addLocationPlanMapping(mapping);
            }
            
            // 4. Add tags for categorization
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(plan.getPlanIndex(), 
                Plan.class, "complete,offering,auto-generated");
            
            System.out.println("Complete product offering created successfully");
            
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to create product offering", e);
        }
    }
    
    private String generatePlanCode(String planName) {
        return planName.replaceAll("[^A-Za-z0-9]", "").toUpperCase().substring(0, 
            Math.min(planName.length(), 10)) + System.currentTimeMillis() % 1000;
    }
}
```

#### Service Option Management

```java
// Service option configuration example
public void configureServiceOptions(Long serviceIndex, Map<String, Object> optionConfig) {
    try {
        Services service = ServicesLocalServiceUtil.getServices(serviceIndex);
        
        for (Map.Entry<String, Object> config : optionConfig.entrySet()) {
            String optionName = config.getKey();
            Object optionValue = config.getValue();
            
            // Create service option
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.createServiceOptions(0L);
            serviceOption.setServiceIndex(serviceIndex);
            serviceOption.setServiceOptionName(optionName);
            serviceOption.setServiceOptionValue(optionValue.toString());
            serviceOption.setServiceOptionType(ServiceOptionType.CONFIGURABLE);
            serviceOption.setCreateDate(new Date());
            serviceOption.setCompanyId(CompanyThreadLocal.getCompanyId());
            
            serviceOption = ServiceOptionsLocalServiceUtil.addServiceOptions(serviceOption);
            
            // Create associated fees if specified
            if (optionValue instanceof Map) {
                Map<String, Object> feeConfig = (Map<String, Object>) optionValue;
                if (feeConfig.containsKey("setupFee") || feeConfig.containsKey("periodicFee")) {
                    createServiceOptionFees(serviceOption.getServiceOptionIndex(), feeConfig);
                }
            }
        }
        
        // Clear cache after configuration
        ServicesLocalServiceUtil.clearServiceCache();
        
    } catch (Exception e) {
        throw new RuntimeException("Failed to configure service options", e);
    }
}

private void createServiceOptionFees(Long serviceOptionIndex, Map<String, Object> feeConfig) {
    // Implementation for creating service option fees
    for (Map.Entry<String, Object> fee : feeConfig.entrySet()) {
        if (fee.getKey().endsWith("Fee")) {
            ServiceOptionsFees optionFee = ServiceOptionsFeesLocalServiceUtil.createServiceOptionsFees(0L);
            optionFee.setServiceOptionIndex(serviceOptionIndex);
            optionFee.setFeeType(fee.getKey());
            optionFee.setFeeAmount(new BigDecimal(fee.getValue().toString()));
            optionFee.setCreateDate(new Date());
            
            ServiceOptionsFeesLocalServiceUtil.addServiceOptionsFees(optionFee);
        }
    }
}
```

### Integration Examples

#### Cross-Module Integration

```java
// Integration with subscriber management module
public Plan recommendPlanForSubscriber(Long subscriberIndex) {
    try {
        // Get subscriber usage patterns (from subscriber module)
        // This would typically use cross-module service calls
        
        // Use package advisor for recommendation
        List<PackageAdvisor> recommendations = PackageAdvisorLocalServiceUtil.getRecommendationsForSubscriber(subscriberIndex);
        
        if (!recommendations.isEmpty()) {
            PackageAdvisor topRecommendation = recommendations.get(0);
            
            // Log the recommendation activity
            PackageAdvisorActivityLog activityLog = PackageAdvisorActivityLogLocalServiceUtil.createPackageAdvisorActivityLog(0L);
            activityLog.setPackageAdvisorIndex(topRecommendation.getPackageAdvisorIndex());
            activityLog.setSubscriberIndex(subscriberIndex);
            activityLog.setRecommendationDate(new Date());
            activityLog.setActivityType("RECOMMENDATION_GENERATED");
            
            PackageAdvisorActivityLogLocalServiceUtil.addPackageAdvisorActivityLog(activityLog);
            
            // Return recommended plan
            return PlanLocalServiceUtil.getPlan(topRecommendation.getPlanIndex());
        }
        
        return null;
        
    } catch (Exception e) {
        throw new RuntimeException("Failed to generate plan recommendation", e);
    }
}
```

## Dependencies

### Module-Specific Dependencies

#### Core Liferay Dependencies
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "com.liferay.portal.kernel", version: "default"
    compileOnly group: "com.liferay", name: "com.liferay.petra.lang", version: "5.0.0"
    compileOnly group: "com.liferay", name: "com.liferay.petra.string", version: "5.0.0"
    compileOnly group: "org.osgi", name: "org.osgi.annotation.versioning", version: "1.1.2"
    compileOnly group: "org.osgi", name: "org.osgi.core", version: "8.0.0"
    compileOnly group: "org.osgi", name: "org.osgi.service.component.annotations", version: "1.4.0"
}
```

#### ASE Module Dependencies
```gradle
dependencies {
    // Administrator module for pipeline framework
    compileOnly project(":modules:administrator:administrator-api")
    
    // Utils module for common utilities
    compileOnly project(":modules:utils:utils-api")
    
    // Rating-charging module integration
    compileOnly project(":modules:rating-charging:rating-charging-api")
}
```

### Inter-Module Dependencies

#### Administrator Module
- **DelegateHandler**: Pipeline workflow execution
- **GenericEntityProcessor**: Base processor functionality
- **RequestProcessorAbstract**: Processor interface
- **AlepoCustomException**: Error handling
- **AlepoRollBackException**: Transaction rollback

#### Utils Module  
- **DependentCheckUtil**: Dependency validation
- **TagsAndTokensLocalServiceUtil**: Entity tagging system
- **StatusCodeUtil**: Status code management

### OSGi Service Dependencies

#### Service Builder Generated Services
```java
@Reference
protected PlanLocalService planLocalService;

@Reference  
protected ServicesLocalService servicesLocalService;

@Reference
protected BillingPolicyLocalService billingPolicyLocalService;
```

#### Cross-Module Service References
```java
@Reference
protected TagsAndTokensLocalService tagsAndTokensLocalService;

@Reference
protected LocationPlanMappingLocalService locationPlanMappingLocalService;
```

## Configuration

### Module-Specific Configuration

#### Build Configuration (build.gradle)
```gradle
dependencies {
    // Service Builder dependency
    compileOnly group: "com.liferay", name: "com.liferay.portal.spring.extender.api", version: "default"
    
    // AspectJ for AOP support
    compileOnly group: "org.aspectj", name: "aspectjrt", version: "1.9.7"
    
    // Quality analysis
    checkstyle {
        toolVersion = "8.29"
        configFile = file("../../../checkstyle.xml")
    }
    
    pmd {
        toolVersion = "6.21.0"
        ruleSetFiles = files("../../../pmd-ruleset.xml")
    }
}
```

### OSGi Component Configurations

#### Service Component Configuration (bnd.bnd)
```properties
# product-catalog-api/bnd.bnd
Bundle-Name: Product Catalog API
Bundle-SymbolicName: com.alepo.se.crm.pc.api
Bundle-Version: 1.0.0
Export-Package: \
    com.alepo.se.crm.pc.constants,\
    com.alepo.se.crm.pc.exception,\
    com.alepo.se.crm.pc.model,\
    com.alepo.se.crm.pc.processor,\
    com.alepo.se.crm.pc.service
```

```properties
# product-catalog-service/bnd.bnd  
Bundle-Name: Product Catalog Service
Bundle-SymbolicName: com.alepo.se.crm.pc.service
Bundle-Version: 1.0.0
Liferay-Require-SchemaVersion: 1.0.0
Liferay-Service: true
```

#### Service Builder Configuration (service.xml)
```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.crm.pc">
    <namespace>productcatalog</namespace>
    
    <!-- Auto-import OSGi services -->
    <auto-import-default-references>true</auto-import-default-references>
    
    <!-- Enable multi-company support -->
    <author>Alepo Software</author>
</service-builder>
```

### Liferay Configuration Files

#### OSGi Bundle Configuration
The module uses Declarative Services (DS) for OSGi component management:

```java
@Component(
    property = "model.class.name=com.alepo.se.crm.pc.model.Plan",
    service = AopService.class
)
public class PlanLocalServiceImpl extends PlanLocalServiceBaseImpl {
    // Service implementation
}
```

#### Database Configuration
Database schema generation is handled by Service Builder:
- **Tables**: Generated in `src/main/resources/META-INF/sql/tables.sql`
- **Indexes**: Generated in `src/main/resources/META-INF/sql/indexes.sql`  
- **Sequences**: Generated in `src/main/resources/META-INF/sql/sequences.sql`

## Development & Deployment

### Module Build Process

#### API Module Build
```bash
cd ase/
./gradlew :modules:product-catalog:product-catalog-api:build
```

#### Service Module Build  
```bash
cd ase/
./gradlew :modules:product-catalog:product-catalog-service:build
```

#### Complete Module Build
```bash
cd ase/
./gradlew :modules:product-catalog:build
```

### Service Builder Regeneration

When modifying `service.xml`, regenerate service layer:

```bash
cd ase/
./gradlew :modules:product-catalog:product-catalog-service:buildService
```

This regenerates:
- Model interfaces and implementations  
- Service interfaces and base implementations
- Persistence layer and finder methods
- SQL schema files

### Asset Compilation

The module includes front-end assets that need compilation:

```bash
cd ase/
./gradlew :modules:product-catalog:product-catalog-web:build
```

### Deployment Commands

#### Development Deployment
```bash
cd ase/
./gradlew :modules:product-catalog:product-catalog-api:deploy
./gradlew :modules:product-catalog:product-catalog-service:deploy
```

#### Production Build
```bash
cd ase/
./gradlew :modules:product-catalog:build -Pliferay.workspace.environment=prod
```

The deployment process:
1. Builds JAR files for API and service modules
2. Copies JAR files to `$LIFERAY_HOME/osgi/modules/`
3. OSGi framework automatically installs and starts bundles
4. Service Builder services become available via OSGi registry

### Quality Assurance

#### Code Quality Checks
```bash
cd ase/
./gradlew :modules:product-catalog:check
```

This runs:
- **PMD**: Static code analysis for code quality
- **Checkstyle**: Code formatting and style verification  
- **Unit Tests**: Automated test execution
- **Integration Tests**: Cross-module integration verification

#### SonarQube Analysis
```bash
cd ase/
./gradlew :modules:product-catalog:sonarqube
```

---
For additional information, refer to the comprehensive JavaDoc documentation located in the `docs/javadoc` directory of each module component.