# CRM Artifacts Module

Configuration and resource deployment module for CRM-specific artifacts in the Alepo Service Enabler (ASE) platform.

![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

## Module Overview

The CRM Artifacts module is a specialized deployment module that provides essential configurations, templates, and resources required for the CRM functionality of the Alepo Service Enabler platform. Unlike typical service modules, this module contains no Java source code but serves as a centralized repository for CRM-specific configurations, language resources, pipeline definitions, report templates, and site configurations.

This module plays a critical role in the ASE ecosystem by ensuring all necessary CRM configurations are properly deployed to the runtime environment during the build process. It acts as the configuration backbone for other CRM modules, providing them with business logic definitions, language translations, and infrastructure settings.

## Module Features

- **Centralized Configuration Management**: Single source of truth for all CRM-specific configurations
- **Multi-tenant Support**: Separate configurations for global and tenant-specific operations
- **Internationalization**: Complete language resource files supporting multiple languages (English, French)
- **Business Process Definitions**: Extensive pipeline operation definitions for CRM workflows
- **Report Template Library**: Pre-built BIRT report templates for invoices, receipts, and other documents
- **Portal Configuration**: Comprehensive Liferay portal settings optimized for CRM operations
- **Logging Infrastructure**: Structured logging configuration with module-specific appenders
- **Site Templates**: Pre-configured Liferay site templates for admin and guest portals

## Architecture & Components

### Module Structure

```
crm-artifacts/
├── build.gradle                    # Build configuration with copyArtifacts task
├── bnd.bnd                        # OSGi bundle configuration
└── src/main/resources/
    ├── tomcat/                    # Tomcat deployment artifacts
    │   ├── portal-ext.properties  # Liferay portal configuration
    │   ├── portal-log4j.xml      # Logging configuration
    │   └── webapps/ROOT/WEB-INF/classes/
    │       ├── Language*.properties  # Internationalization resources
    │       └── Error_Messages.properties  # Error code mappings
    └── ase/
        ├── pipeline/mysql/        # Global pipeline operations
        ├── tenant/pipeline/mysql/ # Tenant-specific pipeline operations
        ├── reports/              # BIRT report templates
        └── sites/                # LAR site templates
```

### Key Components

#### 1. Pipeline Operations Framework
The module defines business operations using the Alepo Pipeline Framework:

```
[operationName][Operation Description]
JavaProcessor@|@com.alepo.se.workflow.processor.ProcessorClass@|@parameters
ErrorCondition@|@errorCode@|@condition
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.ErrorHandler@|@
</errorCodeProcessors>
```

#### 2. Language Resource Management
Multi-language support through property files:
- Base keys in `Language.properties`
- Language-specific overrides in `Language_[locale].properties`
- Error messages in `Error_Messages.properties`

#### 3. Portal Configuration
Critical Liferay settings including:
- Database connection pools (read/write separation)
- Authentication mechanisms
- Theme configuration
- Session management
- Multi-tenancy settings

## Implementation Details

### Build Process

The module's `build.gradle` defines a custom `copyArtifacts` task:

```gradle
task copyArtifacts(type: Copy) {
    dependsOn ':modules:administrator-artifacts:generic-artifacts:jar'
    dependsOn ':modules:provisioning:provisioning-api:jar'
    dependsOn ':modules:notification:notification-api:jar'
    
    from 'src/main/resources/tomcat'
    into liferayHome
    exclude 'portal-ext.properties'
    
    doLast {
        copy {
            from 'src/main/resources/tomcat/portal-ext.properties'
            into liferayHome
        }
    }
}
```

### Pipeline Operations

The module defines extensive CRM operations including:

#### Subscriber Management
```
[addSubscriber][This operation add subscriber in crm]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@productName
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.CheckAndValidateValuesProcessor@|@
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.add.AddSubscriberProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
```

#### Payment Processing
```
[postAmount][This operation will post amount in wallet]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@amount
JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ValidateSubscriberProcessor@|@
JavaProcessor@|@com.alepo.se.crm.wallet.activity.processor.PostAmountProcessor@|@
```

### Language Resources

The module provides comprehensive internationalization support:

```properties
# From Language.properties
ADD_SUBSCRIBER=Add Subscriber
SUBSCRIBER_ID=Subscriber ID
PAYMENT_AMOUNT=Payment Amount
SERVICE_STATE=Service State

# From Error_Messages.properties
900100100=Subscriber already exists
900100101=Invalid subscriber ID format
900200100=Insufficient balance
```

### Portal Configuration

Key configurations in `portal-ext.properties`:

```properties
# Database Configuration
jdbc.default.jndi.name=jdbc/LiferayPool
jdbc.read.jndi.name=jdbc/LiferayReadPool

# Theme Settings
company.default.theme.id=winterskytheme_WAR_winterskytheme

# Authentication
auth.verifier.TunneledAuthVerifier.hosts.allowed=0:0:0:0:0:0:0:1,127.0.0.1,SERVER_IP

# Application Type
applicationtype=CRM

# Multi-tenancy
ase.multi.tenant.enabled=true
ase.multi.tenant.modern.mode=true
```

## Usage Examples

### Accessing Language Resources

Language keys are automatically available in JSPs and Java code:

```jsp
<%-- In JSP files --%>
<liferay-ui:message key="ADD_SUBSCRIBER" />
```

```java
// In Java code
String message = LanguageUtil.get(locale, "ADD_SUBSCRIBER");
```

### Using Pipeline Operations

Pipeline operations are invoked through the DelegateHandler:

```java
DelegateContext context = new DelegateContext();
context.setValue("subscriberId", subscriberId);
context.setValue("amount", amount);
context.setOperationCode("postAmount");

DelegateResponse response = DelegateHandler.getInstance().process(context);
```

### Error Code Usage

Error codes from Error_Messages.properties are used in exceptions:

```java
if (subscriberExists) {
    throw new AlepoCustomException(operation, "900100100");
}
```

## Dependencies

### Module Dependencies
- **administrator-artifacts:generic-artifacts**: Base configuration artifacts
- **provisioning:provisioning-api**: Provisioning system integration
- **notification:notification-api**: Notification system integration

### Runtime Dependencies
- **Liferay Portal 7.4.2**: Portal framework
- **MySQL/MariaDB**: Database backend
- **BIRT Runtime**: Report generation

## Configuration

### Environment Variables
The module respects the following environment variables:
- `LIFERAY_HOME`: Target deployment directory
- `WORKSPACE_HOME`: Workspace root directory

### Build Properties
Configure in `gradle.properties`:
```properties
liferay.workspace.home.dir=${WORKSPACE_HOME}
liferay.workspace.modules.dir=modules
```

### Deployment Paths
- Portal configuration: `${LIFERAY_HOME}/portal-ext.properties`
- Language resources: `${LIFERAY_HOME}/tomcat-9.0.43/webapps/ROOT/WEB-INF/classes/`
- Pipeline operations: Bundled within the JAR at `/ase/`

## Development & Deployment

### Copying Artifacts Only
```bash
cd ase/
./gradlew :modules:crm-artifacts:copyArtifacts
```

## Best Practices

1. **Language Keys**: Always add new language keys to all language property files to maintain consistency
2. **Pipeline Operations**: Follow the established processor pattern when adding new operations
3. **Error Codes**: Use sequential error codes and document them in Error_Messages.properties
4. **Portal Configuration**: Test configuration changes thoroughly as they affect the entire portal
5. **Report Templates**: Validate BIRT reports against the expected data model before deployment

## Troubleshooting

### Common Issues

1. **Missing Language Keys**
   - Ensure keys are present in all Language_*.properties files
   - Restart the portal after deployment for changes to take effect

2. **Pipeline Operation Not Found**
   - Verify the operation is defined in the correct pipeline file
   - Check for syntax errors in the operation definition
   - Ensure all referenced processors are available in the classpath

3. **Portal Configuration Not Applied**
   - Confirm portal-ext.properties is copied to ${LIFERAY_HOME}
   - Check for syntax errors in properties file
   - Restart the portal for configuration changes

4. **Report Generation Failures**
   - Verify BIRT runtime is properly installed
   - Check report template compatibility with BIRT version
   - Ensure data source configurations match the report design

## Module Status

This module is actively maintained and is a critical component of the CRM functionality in ASE. It requires no direct code modifications but may need updates when:
- Adding new CRM features requiring pipeline operations
- Expanding language support
- Modifying portal configurations
- Adding new report templates
- Updating site templates