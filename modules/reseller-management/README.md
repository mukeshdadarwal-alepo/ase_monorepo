# Reseller Management Service Module

**Service module for managing affiliate relationships, hierarchies, commissions, and allowances within the Alepo Service Enabler (ASE) platform**

![Liferay Version](https://img.shields.io/badge/Liferay-7.4-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

## Module Overview

The Reseller Management Service Module is a comprehensive business service layer that handles all aspects of affiliate and reseller management within the ASE ecosystem. This module serves as the backbone for partner relationship management, enabling hierarchical affiliate structures, commission tracking, allowance management, and integration with subscriber services.

### Problem Solved
This module addresses the need for telecom operators to manage complex reseller networks, including:
- Multi-level affiliate hierarchies with parent-child relationships
- Commission structures and tracking
- Financial allowances and credit limits
- Integration between affiliates and subscriber accounts
- Airtime reversal policies for resellers

### Business Domain
The module handles core reseller management operations including:
- Partner onboarding and lifecycle management
- Hierarchical distribution network management
- Financial relationship tracking
- Policy enforcement for airtime and services
- Integration with subscriber management for reseller-owned accounts

## Module Features

- **Hierarchical Affiliate Management**: Support for multi-level parent-child affiliate relationships with configurable depth and branching
- **Dynamic Commission Tracking**: Track and manage commission structures for different affiliate levels
- **Allowance Management**: Handle financial allowances, credit limits, and bank relationships for affiliates
- **Airtime Reversal Policies**: Configure and enforce policies for airtime reversal operations
- **System User Integration**: Link affiliates with system users for authentication and access control
- **Multi-tenancy Support**: Complete isolation of data between different companies/tenants
- **Audit Trail**: Comprehensive logging of all affiliate operations
- **State Management**: Track affiliate states (Active, Inactive, Suspended, etc.)

## Architecture & Components

### Service Layer Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    External Systems/UI                       │
└─────────────────────────────────┬───────────────────────────┘
                                  │
┌─────────────────────────────────▼───────────────────────────┐
│                    Processor Layer                           │
│  (Business Logic Orchestration via Pipeline Framework)       │
└─────────────────────────────────┬───────────────────────────┘
                                  │
┌─────────────────────────────────▼───────────────────────────┐
│                    Service Layer                             │
│        (LocalService & Service Implementations)              │
└─────────────────────────────────┬───────────────────────────┘
                                  │
┌─────────────────────────────────▼───────────────────────────┐
│                  Persistence Layer                           │
│              (Service Builder Generated)                     │
└─────────────────────────────────┬───────────────────────────┘
                                  │
┌─────────────────────────────────▼───────────────────────────┐
│                    Database Layer                            │
└─────────────────────────────────────────────────────────────┘
```

### Key Components

#### Service Components
- **AffiliatesLocalService**: Core service for affiliate CRUD operations and business logic
- **AffiliateHierarchyLocalService**: Manages hierarchical relationships between affiliates
- **AffiliateCommissionLocalService**: Handles commission-related operations
- **AffiliateAllowancesLocalService**: Manages financial allowances and limits
- **AirTimeReversalPolicyLocalService**: Handles airtime reversal policy configurations

#### Processor Components
- **AffiliatesProcessor**: Main processor for affiliate operations
- **AffiliateHierarchyProcessor**: Handles hierarchy management operations
- **AffiliateAllowanceTransferProcessor**: Manages allowance transfers
- **SystemUserProcessor**: Integrates affiliate operations with system users

#### Cross-cutting Aspects
- **AuditTrailAspect**: Logs all service operations for audit purposes
- **AffiliateSubscriberAdvice**: Manages affiliate-subscriber relationships

## Model Entities

### Affiliates
Primary entity representing reseller/affiliate partners.

**Key Fields:**
- `affiliateIndex` (primary key)
- `affiliateName` - Unique identifier name
- `partnerType` - Type of partner (1=Internal, 3=External)
- `accountStatus` - Current status of affiliate
- `userPaymentBalance` - Current balance
- `creditLimit` - Maximum credit allowed

**Finder Methods:**
- `findByAffiliateName` - Find by unique name
- `findByAccountStatus` - Find by status
- `findByMobileNumber` - Find by phone number

### AffiliateHierarchy
Manages parent-child relationships between affiliates in a tree structure.

**Key Fields:**
- `affiliateIndex` (primary key)
- `parentAffiliateIndex` - Parent affiliate reference
- `rootParent` - Root of the hierarchy tree
- `level` - Depth in hierarchy
- `childHierarchyData` - JSON structure of children
- `noOfChildAllowed` - Maximum children allowed

**Finder Methods:**
- `findByParentAffiliateIndex` - Find children of a parent
- `findByRootParent` - Find all in a hierarchy tree
- `findByIsRoot` - Find root affiliates

### AffiliateCommission
Tracks commission transactions for affiliates.

**Key Fields:**
- `affiliateCommissionIndex` (primary key)
- `affiliateUserIndex` - Affiliate reference
- `commissionAmount` - Commission value
- `createDate` - Transaction date

### AffiliateAllowances
Manages financial allowances and bank relationships.

**Key Fields:**
- `bankInstanceIndex` (primary key)
- `affiliateIndex` - Affiliate reference
- `balance` - Current balance
- `creditLimit` - Credit limit
- `isUnlimitedBank` - Unlimited allowance flag

### AirTimeReversalPolicy
Defines policies for airtime reversal operations.

**Key Fields:**
- `airtimeReversalPolicyIndex` (primary key)
- `policyName` - Policy identifier
- `reversalTimeLimit` - Time limit for reversals
- `limitPerDay` - Daily reversal limit
- `limitPerMonth` - Monthly reversal limit

## Service Layer Implementation

### LocalService Methods

#### AffiliatesLocalServiceImpl

```java
public Affiliates createAffiliates(Affiliates affiliates, AffiliateSubscriber subscriber, 
                                 AffiliateSubscriberDetail subscriberDetail)
        throws PortalException, SystemException, AlepoRollBackException
{
    return AffiliatesLocalServiceUtil.addAffiliates(affiliates);
}

public Affiliates fetchByMobileNumber(String mobileNumber)
{
    try
    {
        return affiliatesPersistence.fetchByMobileNumber(mobileNumber, 
                                                       CompanyThreadLocal.getCompanyId());
    }
    catch (SystemException e)
    {
        logger.info("Couldn't find the record for the provided mobile number:" + mobileNumber);
        return null;
    }
}
```

#### AffiliateHierarchyLocalServiceImpl

```java
@Override
public AffiliateHierarchy addAffiliateHierarchy(AffiliateHierarchy affiliateHierarchy) 
        throws AlepoRollBackException
{
    try
    {
        affiliateHierarchy.setChildHierarchyData(setJsonData(affiliateHierarchy));
        // Level of child affiliate will be incremental (+1) that of parent affiliate.
        affiliateHierarchy.setLevel(getLevel(affiliateHierarchy));
        affiliateHierarchy = super.addAffiliateHierarchy(affiliateHierarchy);
        createOrUpdateHierarchy(affiliateHierarchy.getAffiliateIndex(), 
                              affiliateHierarchy.getParentAffiliateIndex(),
                              affiliateHierarchy.getLevel());
    }
    catch (SystemException | PortalException e)
    {
        throw new AlepoRollBackException(ResellerErrorCode.KEY_FAIL_TO_ADD_AFFILIATE);
    }
    return affiliateHierarchy;
}
```

### Business Logic Patterns

1. **Hierarchy Management**: Uses JSON to store tree structure in database
2. **Multi-tenancy**: All operations filtered by CompanyThreadLocal.getCompanyId()
3. **Transaction Management**: Uses AlepoRollBackException for transaction control
4. **Validation**: Extensive validation in processor layer before service calls

## Customizing Service Implementation

### Writing/Modifying service.xml

To add new fields or entities:

1. Edit `service.xml` to add new columns:
```xml
<entity name="Affiliates" table="affiliates" local-service="true">
    <!-- Add new field -->
    <column name="newField" type="String" db-name="NewField" />
    
    <!-- Add new finder -->
    <finder return-type="Collection" name="NewField">
        <finder-column name="newField" />
        <finder-column name="companyId" />
    </finder>
</entity>
```

2. Run service builder:
```bash
cd ase/
./gradlew :modules:reseller-management:reseller-management-service:buildService
```

### Customizing *Impl.java files

#### Customizing Model Implementation (AffiliatesImpl.java)

```java
public class AffiliatesImpl extends AffiliatesBaseImpl
{
    /**
     * Fetches all wallet-type banks for this affiliate
     */
    public List<AffiliateAllowances> fetchAllWalletBanks()
    {
        // Custom business logic for wallet banks
        return AffiliateAllowancesLocalServiceUtil
            .findByAffiliateIndex(getAffiliateIndex())
            .stream()
            .filter(bank -> bank.isWalletBank())
            .collect(Collectors.toList());
    }
}
```

#### Customizing LocalServiceImpl

Add custom business methods to service implementations:

```java
public class AffiliatesLocalServiceImpl extends AffiliatesLocalServiceBaseImpl
{
    public Map<String, List<Affiliates>> getAllAffiliateMapByPartnerCategory()
    {
        // Custom method for partner-based grouping
        Map<String, List<Affiliates>> affiliateMap = new HashMap<>();
        // Implementation details...
        return affiliateMap;
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The pipeline workflow system operates through DelegateHandler which processes business operations sequentially.

### Pipeline Components

#### Processor
Java-based business logic execution:
```
JavaProcessor@|@com.alepo.se.crm.reseller.processor.AffiliatesProcessor@|@
```

#### Bean Shell
Dynamic script execution:
```
BeanShell@|@ctx.setValue("status", "ACTIVE");
```

#### Error Code
Conditional error handling:
```
ErrorCondition@|@900100100@|@ctx.getValue("status") == "ERROR"
```

#### Operation
High-level business operation definition:
```
[addAffiliate][This operation adds new affiliate to the system]
```

### Pipeline Example Analysis

```
[addAffiliate][This operation adds new affiliate to reseller system]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@affiliateName,partnerType
JavaProcessor@|@com.alepo.se.crm.reseller.processor.ValidateAffiliatePartnerTypeProcessor@|@
JavaProcessor@|@com.alepo.se.crm.reseller.processor.AffiliatesProcessor@|@
JavaProcessor@|@com.alepo.se.crm.reseller.processor.AffiliateHierarchyProcessor@|@ADD
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.RollbackTransactionProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@affiliateIndex|affiliateName
```

### Using Pipeline Workflow

Execute pipeline operations using DelegateHandler:

```java
DelegateContext context = new DelegateContext();
context.setValue("affiliateName", "NewReseller");
context.setValue("partnerType", 1);
context.setOperationCode("addAffiliate");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    Long affiliateIndex = (Long) response.getValue("affiliateIndex");
    // Process successful response
}
```

## Processor Classes

### Writing Custom Processors

All processors must extend `RequestProcessorAbstract`:

```java
@Component(service = RequestProcessorAbstract.class)
public class AffiliatesProcessor extends GenericEntityProcessor
{
    public AffiliatesProcessor(String configurationParam) throws Exception
    {
        super(configurationParam);
    }

    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) 
            throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            // Validate input
            if (ctx.containsKey("affiliateName"))
            {
                String affiliateName = ctx.getStringValue("affiliateName");
                if (affiliateName != null && affiliateName.contains(" "))
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), 
                        BasicErrorCodes.KEY_INVALID_VALUE, 
                        ctx.getStringValue("affiliateName"),
                        "affilateName" + ": Affilite name cannot contains spaces. ");
                }
            }
            
            // Create affiliate
            Affiliates affiliates = (Affiliates) UIHelper.getObject(
                ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            affiliates = AffiliatesLocalServiceUtil.createAffiliates(affiliates, 
                                                                   usersImpl, 
                                                                   userDetailsImpl);
            
            // Set response
            response.setValue("entity", affiliates);
            ctx.setValue("affiliateIndex", affiliates.getAffiliateIndex());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            throw ae;
        }
        return response;
    }
}
```

### Context Usage

```java
// Extract data from context
String affiliateName = ctx.getStringValue("affiliateName");
String affiliateIndex = ctx.getStringValue("affiliateIndex");
String partnerType = ctx.getStringValue("partnerType");

// Set data in context for next processors
ctx.setValue("affiliateIndex", affiliates.getAffiliateIndex());
ctx.setValue("status", "CREATED");
```

## API Documentation

### Service Interfaces

#### AffiliatesLocalService
- `addAffiliates(Affiliates affiliates)` - Create new affiliate
- `updateAffiliates(Affiliates affiliates)` - Update existing affiliate
- `deleteAffiliates(long affiliateIndex)` - Delete affiliate
- `getAffiliates(String affiliateName)` - Get by name
- `fetchByMobileNumber(String mobile)` - Find by mobile

#### AffiliateHierarchyLocalService
- `addAffiliateHierarchy(AffiliateHierarchy hierarchy)` - Add hierarchy node
- `hasChild(long affiliateIndex)` - Check for children
- `getImmediateChildAffiliate(long parentIndex)` - Get direct children
- `getAllActiveChildAffiliates(long parentIndex)` - Get all active descendants

## Usage Examples

### Creating an Affiliate

```java
// Using service directly
Affiliates affiliate = AffiliatesLocalServiceUtil.createAffiliates(0);
affiliate.setAffiliateName("ResellersRUs");
affiliate.setPartnerType(1); // Internal
affiliate.setAccountStatus(AffiliateState.Active.getIntValue());
affiliate.setCreditLimit(10000.0);

Affiliates created = AffiliatesLocalServiceUtil.addAffiliates(affiliate);
```

### Using Pipeline Workflow

```java
// Create affiliate via pipeline
DelegateContext ctx = new DelegateContext();
ctx.setValue("affiliateName", "NewReseller");
ctx.setValue("partnerType", 1);
ctx.setValue("email", "reseller@example.com");
ctx.setValue("phone", "1234567890");
ctx.setValue("creditLimit", 5000.0);
ctx.setOperationCode("addAffiliate");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

### Managing Hierarchy

```java
// Add child affiliate
AffiliateHierarchy hierarchy = AffiliateHierarchyLocalServiceUtil
    .createAffiliateHierarchy(childAffiliateIndex);
hierarchy.setParentAffiliateIndex(parentAffiliateIndex);
hierarchy.setNoOfChildAllowed(10);

AffiliateHierarchyLocalServiceUtil.addAffiliateHierarchy(hierarchy);
```

## Dependencies

### Module Dependencies
- **administrator-api**: Core framework components and utilities
- **extension-api**: System user integration
- **workflow-api**: Pipeline framework
- **liferay-portal**: Liferay framework services

### Key Libraries
- Liferay Service Builder 7.4
- OSGi Declarative Services
- JSON Simple for hierarchy data
- Apache Commons Lang

## Configuration

### OSGi Component Configuration

Components are configured using OSGi annotations:

```java
@Component(
    property = "model.class.name=com.alepo.se.crm.reseller.model.Affiliates",
    service = AopService.class
)
```

### System Configurations

The module uses system configurations for:
- `associateAffiliateWithPlan` - Link affiliates with subscription plans
- `IsAffiliateAutoApprove` - Auto-approve new affiliates
- Partner sub-type mappings

### Liferay Configuration Files

#### bnd.bnd
```
Bundle-Name: reseller-management-service
Bundle-SymbolicName: com.alepo.se.crm.reseller.service
Bundle-Version: 1.0.0
Liferay-Require-SchemaVersion: 1.0.0
Liferay-Service: true
```

## Development & Deployment

### Building the Module

```bash
# Build API module
cd ase/
./gradlew :modules:reseller-management:reseller-management-api:build

# Build Service module
./gradlew :modules:reseller-management:reseller-management-service:build

# Build entire module
./gradlew :modules:reseller-management:build
```

### Deployment

```bash
# Deploy API module
./gradlew :modules:reseller-management:reseller-management-api:deploy

# Deploy Service module
./gradlew :modules:reseller-management:reseller-management-service:deploy

```

### Running Service Builder

After modifying `service.xml`:

```bash
./gradlew :modules:reseller-management:reseller-management-service:buildService
```

This generates/updates:
- Model interfaces and implementations
- Service interfaces and base implementations
- Persistence layer code
- SQL scripts for database schema

## Best Practices

1. **Always use CompanyThreadLocal** for multi-tenancy
2. **Validate input in processors** before service calls
3. **Use AlepoRollBackException** for transaction control
4. **Implement custom logic in *Impl classes**, not generated code
5. **Document finder methods** in service.xml
6. **Use pipeline workflow** for complex business operations
7. **Log operations** for debugging and audit trails