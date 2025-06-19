# Utils Module

![Java](https://img.shields.io/badge/Java-11-orange.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)

A comprehensive utility library providing essential tools, constants, and helper functions for the Alepo Service Enabler (ASE) application.

## Module Overview

The Utils module serves as the foundational library for the entire Alepo Service Enabler application. It provides a centralized collection of utility classes, error codes, constants, and helper functions that are shared across all other modules in the system. This module is designed as an OSGi bundle that exports core functionality to support common operations like billing calculations, string manipulation, compression, logging, and user context management.

### Core Purpose
- **Centralized Utilities**: Provides common functionality used across multiple ASE modules
- **Standardized Error Handling**: Defines consistent error codes and messaging
- **Business Logic Support**: Offers specialized utilities for billing, pipeline operations, and user management  
- **Performance Optimization**: Includes caching, compression, and performance monitoring tools
- **Thread Safety**: Provides thread-local storage and safe multi-threaded operations

## Module Features

### ✅ Error Code Management
- **100+ standardized error codes** for consistent error handling across the application
- Centralized error code definitions in `BasicErrorCodes` interface
- Support for localized error messages and internationalization

### ✅ Pipeline Operations Support  
- **450+ pipeline operation constants** covering all business workflows
- Support for complex multi-step business process orchestration
- Standardized operation naming and identification

### ✅ Billing Engine Utilities
- **Sophisticated billing date calculations** supporting multiple billing cycles
- Anniversary vs fixed date billing support
- End-of-month handling and leap year considerations
- Daily, weekly, monthly, quarterly, semi-annual, and annual billing periods

### ✅ String and Data Manipulation
- **CSV processing and manipulation** utilities
- String formatting, duration calculations, and text operations
- Data compression and decompression using deflate algorithm
- MD5 hashing and random string generation

### ✅ User Context Management
- **Thread-local user storage** for multi-threaded applications
- Safe user context propagation across application layers
- Integration with Liferay's ServiceContext

### ✅ Performance and Logging
- **Performance monitoring** and measurement utilities
- Custom log output streams and logging enhancements
- ASE-specific logging with context information

### ✅ File and I/O Operations
- File system utilities and operations
- SQL script reading and processing
- Resource bundle management for internationalization

## Architecture & Components

### Core Package Structure

```
com.alepo.se.utils/
├── constants/           # Application constants and error codes
├── billing/            # Billing-specific utilities  
├── user/              # User context management
├── logger/            # Logging and performance utilities
├── io/                # File and I/O operations
├── pojo/              # Data transfer objects
└── [root]/            # Core utility classes
```

### Key Components

#### **Error Management Layer**
- `BasicErrorCodes` - Standardized error code definitions
- `AdminConstants` - Administrative operation constants
- Supports over 100 error scenarios including validation, database, and system errors

#### **Pipeline Operations Layer**
- `PipelineOperationsConstants` - 450+ business operation constants
- `PipelineWorkflowCommands` - Workflow command definitions
- Enables complex business process orchestration

#### **Billing Engine Layer**
- `BillingHelper` - Complex billing date calculations
- Supports multiple billing cycles and anniversary handling
- End-of-month processing and leap year considerations

#### **Utility Services Layer**
- `StringHelper` - String and CSV manipulation
- `CompressionUtils` - Data compression/decompression
- `TokenHandler` - Token management utilities
- `MD5` - Cryptographic hashing

## Implementation Details

### Error Code Management

The module provides centralized error code management through the `BasicErrorCodes` interface:

```java
public interface BasicErrorCodes {
    String KEY_SUCCESS = "SUCCESS";
    String KEY_FAILED = "FAILED";
    String KEY_INVALID_OPERATION = "INVALID_OPERATION";
    String KEY_ALREADY_EXISTS = "ALREADY_EXISTS";
    String KEY_RECORD_NOT_FOUND = "RECORD_NOT_FOUND";
    String KEY_DATABASE_ERROR = "DATABASE_ERROR";
    String KEY_SYSTEM_ERROR = "SYSTEM_ERROR";
    // ... 100+ more error codes
}
```

### Pipeline Operations Constants

The module defines constants for all business operations in the system:

```java
public class PipelineOperationsConstants {
    public static final String ADDSUBSCRIBER = "addSubscriber";
    public static final String ACTIVATEACCOUNT = "activateAccount";
    public static final String ADDPLAN = "addPlan";
    public static final String REFILL = "refill";
    public static final String BILLING = "billing";
    // ... 450+ more operation constants
}
```

### Billing Date Calculations

The `BillingHelper` class provides sophisticated billing calculations:

```java
public static Date calculateExpirationDate(Date userStartDate, 
    int accountPeriod, int accountNumPeriods, boolean billAnniversary, 
    int billingDate, Date dateStamp) {
    // Complex billing logic supporting:
    // - Daily (1), Weekly (2), Monthly (3) billing
    // - Quarterly (6), Semi-annual (4), Annual (5) billing
    // - Anniversary vs fixed date billing
    // - End-of-month and leap year handling
}
```

### Thread-Safe User Context

The module provides thread-local user context management:

```java
public class UserObjectThreadLocal {
    public static UserThreadObject getObject() {
        UserThreadObject threadObject = _threadLocal.get();
        if (threadObject == null) {
            // Initialize from ServiceContext
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            User u = UserLocalServiceUtil.getUser(serviceContext.getGuestOrUserId());
            UserThreadObject thObj = new UserThreadObject(u);
            setObject(thObj);
            return thObj;
        }
        return threadObject;
    }
}
```

### String Manipulation Utilities

The `StringHelper` class provides CSV and string manipulation:

```java
public class StringHelper {
    public static String removeFromCSV(String csvString, String toRemove) {
        // Removes elements from comma-separated values
        // Handles deduplication and proper CSV formatting
    }
    
    public static String addToCSV(String csvString, String toAdd) {
        // Adds elements to comma-separated values
        // Prevents duplicates and maintains format
    }
}
```

### Data Compression

The `CompressionUtils` class provides data compression capabilities:

```java
public final class CompressionUtils {
    public static byte[] compress(byte[] data) throws IOException {
        // Uses Deflater for data compression
        Deflater deflater = new Deflater();
        deflater.setInput(data);
        deflater.finish();
        // ... compression logic
    }
    
    public static byte[] decompress(byte[] compressedData) throws IOException, DataFormatException {
        // Uses Inflater for data decompression
        Inflater inflater = new Inflater();
        inflater.setInput(compressedData);
        // ... decompression logic
    }
}
```

## Usage Examples

### Using Error Codes

```java
// In service implementations
import com.alepo.se.utils.constants.BasicErrorCodes;

public DelegateResponse processRequest() {
    DelegateResponse response = new DelegateResponse();
    try {
        // Business logic
        response.setStatusKey(operationCode, BasicErrorCodes.KEY_SUCCESS);
    } catch (Exception e) {
        response.setStatusKey(operationCode, BasicErrorCodes.KEY_DATABASE_ERROR);
    }
    return response;
}
```

### Using Pipeline Constants

```java
// In pipeline processors
import com.alepo.se.utils.PipelineOperationsConstants;

public void executeOperation() {
    String operation = PipelineOperationsConstants.ADDSUBSCRIBER;
    DelegateContext context = new DelegateContext();
    context.setOperationCode(operation);
    // Process pipeline operation
}
```

### Using Billing Calculations

```java
// In billing services
import com.alepo.se.utils.billing.BillingHelper;

public Date calculateAccountExpiration(Subscriber subscriber, BillingPolicy policy) {
    return BillingHelper.calculateExpirationDate(
        subscriber.getStartDate(),
        policy.getAccountPeriod(),
        policy.getNumPeriods(),
        policy.isBillAnniversary(),
        policy.getBillingDate(),
        new Date()
    );
}
```

### Using String Utilities

```java
// In data processing
import com.alepo.se.utils.StringHelper;

public String updateServiceList(String currentServices, String servicesToAdd, String servicesToRemove) {
    String updated = StringHelper.addToCSV(currentServices, servicesToAdd);
    return StringHelper.removeFromCSV(updated, servicesToRemove);
}
```

### Using User Context

```java
// In request processors
import com.alepo.se.utils.user.UserObjectThreadLocal;

public void processUserRequest() {
    UserThreadObject userContext = UserObjectThreadLocal.getObject();
    User currentUser = userContext.getUser();
    String remoteIp = userContext.getRemoteIp();
    // Use user context for processing
}
```

### Using Compression

```java
// In data storage
import com.alepo.se.utils.CompressionUtils;

public void storeCompressedData(String data) throws IOException {
    byte[] compressed = CompressionUtils.compress(data.getBytes());
    // Store compressed data
}

public String retrieveData(byte[] compressedData) throws IOException, DataFormatException {
    byte[] decompressed = CompressionUtils.decompress(compressedData);
    return new String(decompressed);
}
```

## Dependencies

### Runtime Dependencies
- **Liferay Portal API** - Core Liferay framework integration
- **Apache Commons Lang 2.6** - Additional string and object utilities
- **Apache Commons BeanUtils 1.9.4** - Bean manipulation utilities  
- **Apache Commons IO 2.8.0** - Enhanced I/O operations

### Test Dependencies
- **JUnit 5.7.0** - Unit testing framework
- **JUnit 4.13** - Legacy test compatibility
- **Mockito 5.10.0** - Mocking framework for unit tests

### OSGi Dependencies
- **OSGi Framework** - Module system and dependency injection
- **Declarative Services** - OSGi component lifecycle management

## Configuration

### OSGi Bundle Configuration
The module is configured as an OSGi bundle in `bnd.bnd`:

```properties
Bundle-Name: Alepo Utils
Bundle-SymbolicName: com.alepo.se.utils
Bundle-Version: 12.3.3
Export-Package: com.alepo.se.utils.user,\
    com.alepo.se.utils,\
    com.alepo.se.utils.action,\
    com.alepo.se.utils.billing,\
    com.alepo.se.utils.constants,\
    com.alepo.se.utils.io,\
    com.alepo.se.utils.exception,\
    com.alepo.se.utils.logger,\
    com.alepo.se.utils.pojo
```

### Quality Assurance Configuration

The module includes comprehensive quality assurance tools:

- **PMD** - Static code analysis with custom rule sets
- **Checkstyle** - Code formatting and style validation
- **SonarQube** - Code quality and security analysis
- **Jacoco** - Code coverage measurement

### Build Properties

```gradle
pmd {
    toolVersion = "6.47.0"
    ruleSetFiles = files("${rootDir}/codequality/pmd/AlepoCodeConventions_pmd.xml")
}

checkstyle {
    configFile = file("${rootDir}/codequality/checkstyle/checkstyle.xml")
}

sonarqube {
    properties {
        property "sonar.sourceEncoding", "UTF-8"
        property "sonar.exclusions", "**/*UserObjectThreadLocal.java"
    }
}
```

## Development & Deployment

### Building the Module

```bash
cd ase/
./gradlew :modules:utils:build
```

### Running Tests

```bash
# Run all tests
./gradlew :modules:utils:test

# Run tests with coverage
./gradlew :modules:utils:test jacocoTestReport
```

### Code Quality Checks

```bash
# Run PMD analysis
./gradlew :modules:utils:pmdMain

# Run Checkstyle validation  
./gradlew :modules:utils:checkstyleMain

# Run all quality checks
./gradlew :modules:utils:check
```

### Deploying to Liferay

```bash
# Deploy to local Liferay instance
./gradlew :modules:utils:deploy

# Build and deploy in one command
./gradlew :modules:utils:build :modules:utils:deploy
```

### Generating Documentation

```bash
# Generate Javadoc
./gradlew :modules:utils:javadoc

# Documentation available at: modules/utils/docs/javadoc/index.html
```

### Integration with Other Modules

The Utils module exports packages that are imported by other ASE modules:

```java
// In other modules' build.gradle
dependencies {
    compileOnly project(":modules:utils")
}
```

```java
// In other modules' Java code
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.utils.StringHelper;
```

### Performance Monitoring

The module includes performance monitoring capabilities:

```java
// Using PerformanceLogger
PerformanceLogger.startTimer("operationName");
// ... business logic
PerformanceLogger.endTimer("operationName");
```

### Environment-Specific Configuration

The module supports environment-specific configurations through Liferay's configuration framework and can be customized for different deployment environments (dev, uat, prod).

## Testing Framework

The module includes comprehensive unit tests with high coverage:

- **BillingHelperTest** - Tests complex billing calculations
- **FileUtilsTest** - Tests file operation utilities
- **Mock support** - Uses Mockito for dependency mocking
- **JUnit 5** - Modern testing framework with parameterized tests

### Running Specific Tests

```bash
# Run billing tests only
./gradlew :modules:utils:test --tests "*BillingHelper*"

# Run with verbose output
./gradlew :modules:utils:test --info
```

---

**Note**: This module serves as a critical foundation for the entire ASE application. Changes to this module may impact multiple other modules, so thorough testing is recommended before deployment.