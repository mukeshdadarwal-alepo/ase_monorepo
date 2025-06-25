---
description: Alepo Service Builder Rules
globs:
alwaysApply: false
---


## 1. Service Development Workflow

### 1.1 Standard Service Development Cycle

The service development follows this mandatory sequence:

1. **Modify service.xml** - Define new entities or modify existing ones
2. **Run buildService** - Generate updated service layer code
3. **Customize \*Impl.java files** - Add business logic to service implementations
4. **Create pipeline workflow** - Implement sequential business workflow of the pipeline
5. **Write processor classes** - Implement business workflow processors
6. **Run quality checks** - Execute PMD, Checkstyle, and tests
7. **Deploy to development** - Test functionality in Liferay environment

### 1.2 Key Commands

```bash
# 1. Generate service layer code after modifying service.xml
./gradlew :modules:subscriber-management:subscriber-management-service:buildService

# 2. Build the module with new generated code
./gradlew :modules:subscriber-management:build

# 3. Deploy updated module
./gradlew :modules:subscriber-management:deploy
```

---

## 2. service.xml Structure and Configuration

### 2.1 Basic service.xml Structure

```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.crm.subscriber">
    <namespace>subscriber</namespace>

    <!-- Entity definitions go here -->
    <entity name="EntityName" table="table_name" local-service="true" remote-service="true">
        <!-- Column definitions -->
        <!-- Finder methods -->
        <!-- References -->
    </entity>
</service-builder>
```

### 2.2 Key Configuration Options

#### **dependency-injector**: Controls dependency injection mechanism
- `"ds"` - Declarative Services (OSGi standard)
- `"spring"` - Spring Framework injection

#### **package-path**: Base package for generated classes
- Pattern: `com.alepo.se.[module].[submodule]`
- Example: `com.alepo.se.crm.subscriber`

#### **namespace**: Service namespace for LocalService and RemoteService
- Used in service utility class names
- Example: `subscriber` → `SubscriberLocalServiceUtil`

---

## 3. Entity Definition Rules

### 3.1 Complete Subscriber Entity Example

```xml
<entity name="Subscriber" table="users" local-service="true" cache-enabled="false">
    <!-- Primary Key -->
    <column name="subscriberIndex" type="long" primary="true" db-name="SubscriberIndex"/>
    
    <!-- Core Identity Fields -->
    <column name="subscriberID" type="String" db-name="SubscriberID"/>
    <column name="msisdn" type="String" db-name="MSISDN"/>
    <column name="email" type="String" db-name="Email"/>
    
    <!-- Personal Information -->
    <column name="firstName" type="String" db-name="FirstName"/>
    <column name="lastName" type="String" db-name="LastName"/>
    <column name="dateOfBirth" type="Date" db-name="DateOfBirth"/>
    
    <!-- State Management -->
    <column name="subscriberState" type="int" db-name="State"/>
    <column name="lockoutFlag" type="boolean" db-name="LockoutFlag"/>
    <column name="barringStatus" type="String" db-name="BarringStatus"/>
    
    <!-- Financial Information -->
    <column name="paymentBalance" type="BigDecimal" db-name="PaymentBalance"/>
    <column name="currentBalance" type="BigDecimal" db-name="CurrentBalance"/>
    <column name="creditLimit" type="BigDecimal" db-name="CreditLimit"/>
    
    <!-- Lifecycle Dates -->
    <column name="activationDate" type="Date" db-name="ActivationDate"/>
    <column name="expirationDate" type="Date" db-name="ExpirationDate"/>
    <column name="graceEndDate" type="Date" db-name="GraceEndDate"/>
    <column name="createDate" type="Date" db-name="CreateDate"/>
    <column name="modifiedDate" type="Date" db-name="ModifiedDate"/>
    
    <!-- Relationships -->
    <column name="parentId" type="String" db-name="ParentId"/>
    <column name="affiliateId" type="String" db-name="AffiliateId"/>
    <column name="referredBy" type="String" db-name="ReferredBy"/>
    
    <!-- Multi-tenancy -->
    <column name="companyId" type="long" db-name="CompanyId"/>

    <!-- Custom Finder Methods -->
    <finder name="SubscriberId" return-type="Subscriber" unique="true">
        <finder-column name="subscriberID"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="Msisdn" return-type="Collection">
        <finder-column name="msisdn"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="Email" return-type="Collection">
        <finder-column name="email"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="ParentId" return-type="Collection">
        <finder-column name="parentId"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="ActiveSubscriber" return-type="Collection">
        <finder-column name="subscriberState" comparator="!=" value="6"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="SubscriberAndState" return-type="Collection">
        <finder-column name="subscriberID"/>
        <finder-column name="subscriberState"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

### 3.2 Entity Configuration Rules

#### **Entity Attributes:**
- **name**: Java class name (PascalCase)
- **table**: Database table name (usually snake_case or existing table)
- **local-service**: Generate LocalService interface (always `true` for business logic)
- **remote-service**: Generate RemoteService interface (`true` for API access)
- **cache-enabled**: Enable entity-level caching (`false` for frequently updated entities)

#### **Column Attributes:**
- **name**: Java property name (camelCase)
- **type**: Java data type (`String`, `long`, `int`, `boolean`, `Date`, `BigDecimal`)
- **db-name**: Database column name (matches existing schema)
- **primary**: Mark as primary key (`true`/`false`)

---

## 4. Adding New Entities

### 4.1 Step-by-Step Process

#### **Step 1: Define Entity in service.xml**
```xml
<entity name="NewEntity" table="new_entity" local-service="true" remote-service="true">
    <column name="entityId" type="long" primary="true" db-name="EntityId"/>
    <column name="subscriberId" type="long" db-name="SubscriberId"/>
    <column name="name" type="String" db-name="Name"/>
    <column name="status" type="String" db-name="Status"/>
    <column name="createDate" type="Date" db-name="CreateDate"/>
    <column name="modifiedDate" type="Date" db-name="ModifiedDate"/>
    <column name="companyId" type="long" db-name="CompanyId"/>

    <!-- Standard finder methods -->
    <finder name="SubscriberId" return-type="Collection">
        <finder-column name="subscriberId"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="Status" return-type="Collection">
        <finder-column name="status"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

#### **Step 2: Run buildService**
```bash
./gradlew :modules:subscriber-management:subscriber-management-service:buildService
```

#### **Step 3: Verify Generated Files**
The buildService command generates:
```
subscriber-management-api/src/main/java/com/alepo/se/crm/subscriber/
├── model/
│   ├── NewEntity.java                    # Model interface
│   ├── NewEntityModel.java               # Base model interface
│   └── NewEntitySoap.java                # SOAP wrapper
├── service/
│   ├── NewEntityLocalService.java        # Local service interface
│   ├── NewEntityLocalServiceUtil.java    # Service utility
│   └── NewEntityService.java             # Remote service interface

subscriber-management-service/src/main/java/com/alepo/se/crm/subscriber/
├── model/impl/
│   ├── NewEntityBaseImpl.java            # Generated base implementation
│   ├── NewEntityCacheModel.java          # Cache model
│   ├── NewEntityImpl.java                # Custom implementation (modify this)
│   └── NewEntityModelImpl.java           # Model implementation
├── service/impl/
│   ├── NewEntityLocalServiceBaseImpl.java # Generated base service
│   ├── NewEntityLocalServiceImpl.java     # Custom service (modify this)
│   └── NewEntityServiceBaseImpl.java      # Generated remote service base
└── service/persistence/impl/
    ├── NewEntityPersistenceImpl.java      # Persistence implementation
    └── NewEntityFinderImpl.java           # Custom finder implementation
```

### 4.2 Required Customizations After Generation

#### **Customize Model Implementation (NewEntityImpl.java)**
```java
public class NewEntityImpl extends NewEntityBaseImpl {

    // Add custom business methods
    public boolean isActive() {
        return "ACTIVE".equals(getStatus());
    }

    // Custom validation
    @Override
    public void setStatus(String status) {
        if (isValidStatus(status)) {
            super.setStatus(status);
        } else {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }

    private boolean isValidStatus(String status) {
        return Arrays.asList("ACTIVE", "INACTIVE", "SUSPENDED").contains(status);
    }
}
```

#### **Customize Service Implementation (NewEntityLocalServiceImpl.java)**
```java
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.NewEntity",
           service = AopService.class)
public class NewEntityLocalServiceImpl extends NewEntityLocalServiceBaseImpl {

    @Override
    public NewEntity addNewEntity(NewEntity newEntity) throws SystemException {
        // Pre-processing business logic
        newEntity.setCreateDate(new Date());
        newEntity.setModifiedDate(new Date());
        
        // Validation
        if (Validator.isNull(newEntity.getName())) {
            throw new AlepoRollBackException("Entity name is required");
        }

        return super.addNewEntity(newEntity);
    }

    // Custom business method
    public List<NewEntity> getActiveEntitiesForSubscriber(long subscriberId) 
            throws SystemException {
        
        return newEntityPersistence.findBySubscriberId_Status(
            subscriberId, "ACTIVE");
    }
}
```

---

## 5. Modifying Existing Entities

### 5.1 Adding New Columns

#### **Step 1: Add Column to service.xml**
```xml
<entity name="Subscriber" table="users" local-service="true" cache-enabled="false">
    <!-- Existing columns... -->
    
    <!-- New column addition -->
    <column name="newField" type="String" db-name="NewField"/>
    <column name="additionalInfo" type="String" db-name="AdditionalInfo"/>
    
    <!-- Existing finders... -->
</entity>
```

#### **Step 2: Run buildService**
```bash
./gradlew :modules:subscriber-management:subscriber-management-service:buildService
```

#### **Step 3: Update Custom Implementation**
```java
// In SubscriberImpl.java - add custom logic for new fields
public class SubscriberImpl extends SubscriberBaseImpl {

    // Custom getter with business logic
    public String getFormattedNewField() {
        String newField = getNewField();
        return newField != null ? newField.toUpperCase() : "";
    }

    // Custom validation for new field
    @Override
    public void setNewField(String newField) {
        if (newField != null && newField.length() > 100) {
            throw new IllegalArgumentException("New field cannot exceed 100 characters");
        }
        super.setNewField(newField);
    }
}
```

### 5.2 Adding New Finder Methods

#### **Add Finder to service.xml**
```xml
<entity name="Subscriber" table="users" local-service="true" cache-enabled="false">
    <!-- Existing columns... -->

    <!-- New finder methods -->
    <finder name="NewField" return-type="Collection">
        <finder-column name="newField"/>
        <finder-column name="companyId"/>
    </finder>

    <finder name="SubscriberAndNewField" return-type="Collection">
        <finder-column name="subscriberID"/>
        <finder-column name="newField"/>
        <finder-column name="companyId"/>
    </finder>

    <!-- Complex finder with comparator -->
    <finder name="ActiveWithNewField" return-type="Collection">
        <finder-column name="subscriberState" comparator="!=" value="6"/>
        <finder-column name="newField" comparator="!=" value="null"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

#### **Generated Finder Methods**
After buildService, these methods are automatically generated:
```java
// In SubscriberPersistence.java
public List<Subscriber> findByNewField(String newField, long companyId);
public List<Subscriber> findBySubscriberAndNewField(String subscriberId, String newField, long companyId);
public List<Subscriber> findByActiveWithNewField(long companyId);

// In SubscriberLocalService.java
public List<Subscriber> getSubscribersByNewField(String newField, long companyId);
```

---

## 6. Finder Method Patterns

### 6.1 Basic Finder Types

#### **Single Result Finder**
```xml
<finder name="SubscriberId" return-type="Subscriber" unique="true">
    <finder-column name="subscriberID"/>
    <finder-column name="companyId"/>
</finder>
```
**Generates**: `findBySubscriberId(String subscriberId, long companyId)` returns single `Subscriber`

#### **Collection Finder**
```xml
<finder name="State" return-type="Collection">
    <finder-column name="subscriberState"/>
    <finder-column name="companyId"/>
</finder>
```
**Generates**: `findByState(int subscriberState, long companyId)` returns `List<Subscriber>`

#### **Comparator Finder**
```xml
<finder name="ActiveSubscriber" return-type="Collection">
    <finder-column name="subscriberState" comparator="!=" value="6"/>
    <finder-column name="companyId"/>
</finder>
```
**Generates**: `findByActiveSubscriber(long companyId)` returns `List<Subscriber>`

### 6.2 Advanced Finder Patterns

#### **Multiple Column Finder**
```xml
<finder name="StateAndParent" return-type="Collection">
    <finder-column name="subscriberState"/>
    <finder-column name="parentId"/>
    <finder-column name="companyId"/>
</finder>
```

#### **WHERE Clause Finder**
```xml
<finder name="ExpiredSubscribers" return-type="Collection" 
        where="expirationDate &lt; NOW() AND subscriberState = 1">
    <finder-column name="companyId"/>
</finder>
```

#### **Null Value Finder**
```xml
<finder name="WithoutParent" return-type="Collection">
    <finder-column name="parentId" comparator="=" value="null"/>
    <finder-column name="companyId"/>
</finder>
```

---

## 7. Entity Relationships

### 7.1 Reference Relationships

#### **Cross-Module Reference**
```xml
<!-- In subscriber service.xml -->
<reference entity="Plan" package-path="com.alepo.se.product.catalog" />
<reference entity="BillingPolicy" package-path="com.alepo.se.billing" />
```

#### **Column Relationships**
```xml
<entity name="ServicesTransactions" table="servicestransactions" local-service="true">
    <!-- Foreign key to Subscriber -->
    <column name="subscriberId" type="long" entity="Subscriber" mapping-key="subscriberId"/>
    
    <!-- Other columns... -->
</entity>
```

### 7.2 Best Practices for Relationships

#### **Always Include companyId**
```xml
<finder name="SubscriberId" return-type="Collection">
    <finder-column name="subscriberId"/>
    <finder-column name="companyId"/>  <!-- Multi-tenancy support -->
</finder>
```

#### **Use Meaningful Names**
```xml
<!-- Good: Descriptive finder name -->
<finder name="ActiveServicesBySubscriber" return-type="Collection">
    <finder-column name="subscriberId"/>
    <finder-column name="serviceState" comparator="=" value="1"/>
    <finder-column name="companyId"/>
</finder>

<!-- Avoid: Generic finder name -->
<finder name="FindSome" return-type="Collection">
    <finder-column name="subscriberId"/>
    <finder-column name="serviceState"/>
</finder>
```

---

## 8. Data Types and Validation

### 8.1 Supported Column Types

#### **Primitive Types**
```xml
<column name="id" type="long" primary="true"/>
<column name="count" type="int"/>
<column name="active" type="boolean"/>
<column name="rate" type="double"/>
<column name="amount" type="float"/>
```

#### **Object Types**
```xml
<column name="name" type="String"/>
<column name="balance" type="BigDecimal"/>    <!-- For monetary values -->
<column name="createDate" type="Date"/>
<column name="description" type="Clob"/>      <!-- For large text -->
<column name="data" type="Blob"/>             <!-- For binary data -->
```

### 8.2 Column Validation Rules

#### **Required Fields**
```java
// In ModelImpl.java custom implementation
@Override
public void setSubscriberID(String subscriberID) {
    if (Validator.isNull(subscriberID)) {
        throw new AlepoRollBackException("Subscriber ID is required");
    }
    super.setSubscriberID(subscriberID);
}
```

#### **Format Validation**
```java
@Override
public void setEmail(String email) {
    if (!Validator.isEmailAddress(email)) {
        throw new AlepoRollBackException("Invalid email format");
    }
    super.setEmail(email);
}
```

---

## 9. Performance Considerations

### 9.1 Caching Configuration

#### **Entity-Level Caching**
```xml
<!-- For frequently read, rarely updated entities -->
<entity name="Configuration" table="config" cache-enabled="true">

<!-- For frequently updated entities -->
<entity name="Subscriber" table="users" cache-enabled="false">
```

### 9.2 Index Optimization

#### **Database Index Hints**
```xml
<!-- Finder methods automatically create database indexes -->
<finder name="MsisdnIndex" return-type="Collection">
    <finder-column name="msisdn"/>      <!-- Creates index on msisdn -->
    <finder-column name="companyId"/>   <!-- Composite index -->
</finder>
```

#### **Custom SQL for Complex Queries**
```java
// In CustomFinderImpl.java for complex queries
public List<Subscriber> findByComplexCriteria(SearchCriteria criteria) {
    String sql = CustomSQLUtil.get(getClass(), "findByComplexCriteria");
    // Implementation with custom SQL
}
```

---

## 10. Common Patterns and Best Practices

### 10.1 Standard Entity Structure

Every entity should include these standard columns:
```xml
<entity name="EntityName" table="table_name" local-service="true">
    <!-- Primary key -->
    <column name="entityId" type="long" primary="true"/>
    
    <!-- Business key -->
    <column name="entityCode" type="String"/>
    
    <!-- Audit fields -->
    <column name="createDate" type="Date"/>
    <column name="modifiedDate" type="Date"/>
    <column name="userId" type="long"/>
    
    <!-- Multi-tenancy -->
    <column name="companyId" type="long"/>
    
    <!-- Standard finders -->
    <finder name="CompanyId" return-type="Collection">
        <finder-column name="companyId"/>
    </finder>
</entity>
```

### 10.2 Naming Conventions

#### **Entity Names**: PascalCase
- `Subscriber`, `ServicesTransactions`, `BankInstances`

#### **Column Names**: camelCase for Java, matching database schema
```xml
<column name="subscriberID" type="String" db-name="SubscriberID"/>
<column name="firstName" type="String" db-name="FirstName"/>
```

#### **Finder Names**: Descriptive and specific
```xml
<finder name="ActiveSubscribersByState" return-type="Collection">
<finder name="ExpiredServicesForBilling" return-type="Collection">
```

### 10.3 Error Handling in Service Layer

```java
@Override
public Subscriber addSubscriber(Subscriber subscriber) throws SystemException {
    try {
        // Validation
        validateSubscriber(subscriber);
        
        // Business logic
        subscriber.setCreateDate(new Date());
        
        return super.addSubscriber(subscriber);
        
    } catch (Exception e) {
        if (e instanceof SystemException && e.getMessage().contains("Duplicate entry")) {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DUPLICATE_SUBSCRIBER_ID);
        }
        throw e;
    }
}
```

---

## 11. Testing Service Builder Entities

### 11.1 Unit Testing Generated Services

```java
@Test
public void testAddSubscriber() throws Exception {
    // Create test subscriber
    Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
    subscriber.setSubscriberID("TEST_001");
    subscriber.setFirstName("Test");
    subscriber.setLastName("User");
    subscriber.setCompanyId(1L);
    
    // Add subscriber
    Subscriber addedSubscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);
    
    // Verify
    assertNotNull(addedSubscriber);
    assertTrue(addedSubscriber.getSubscriberIndex() > 0);
    assertEquals("TEST_001", addedSubscriber.getSubscriberID());
}
```

### 11.2 Testing Finder Methods

```java
@Test
public void testFindBySubscriberID() throws Exception {
    // Setup test data
    String testSubscriberID = "FINDER_TEST_001";
    long companyId = 1L;
    
    // Use finder method
    Subscriber found = SubscriberLocalServiceUtil.getSubscriber(testSubscriberID, companyId);
    
    // Verify
    assertNotNull(found);
    assertEquals(testSubscriberID, found.getSubscriberID());
}
```

---