# Liferay Extension Service Module

![Liferay](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java](https://img.shields.io/badge/Java-11-orange.svg)

A comprehensive Liferay extension module providing user management, authentication, role-based access control, and UI components for the Alepo Service Enabler (ASE) platform.

## Module Overview

The Liferay Extension module enhances Liferay portal functionality with enterprise-grade features specifically designed for telecommunications and service management systems. It provides extended user management capabilities, role-based UI controls, SSO integration, and comprehensive audit mechanisms.

### Problem it Solves

This module addresses the gap between standard Liferay portal capabilities and telecommunications industry requirements by providing:

- **Extended User Management**: Additional user attributes and authentication methods (OTP, IP binding)
- **Role-Based Access Control**: Dynamic field-level permissions and UI component visibility
- **Enterprise Authentication**: SSO integration with Keycloak and Okta
- **Audit and Compliance**: Comprehensive audit trails and login tracking
- **UI Enhancement**: Specialized taglibs for consistent UI development with role-based controls

### Business Domain

The module operates within the **Enterprise User Management and Portal Enhancement** domain, specifically targeting telecommunications service providers and enterprise organizations requiring:

- Multi-tenant user management
- Advanced security and authentication controls
- Role-based UI customization
- SSO integration and identity federation
- Comprehensive audit and compliance tracking

## Module Features

### Core Features

- **Extended User Management**: Additional user attributes, custom fields, and enhanced user lifecycle management
- **Role-Based Access Control**: Dynamic UI component visibility based on user roles and permissions
- **Multi-Factor Authentication**: OTP support and IP binding restrictions
- **Single Sign-On Integration**: Support for Keycloak, Okta, and OpenID Connect
- **Audit Trail Management**: Comprehensive audit logging and login tracking
- **Announcement System**: Role-based announcement and notification management
- **Custom Taglib Components**: Specialized JSP tags for role-aware UI development
- **DataTable Components**: Advanced data table with search, pagination, and role-based column visibility

### Unique Functionalities

- **Pipeline Workflow Integration**: Seamless integration with ASE pipeline workflow system
- **Multi-Tenancy Support**: Company-aware data isolation and tenant-specific configurations
- **Dynamic Field Permissions**: Runtime field visibility control based on user roles
- **SSO Provider Abstraction**: Pluggable authentication provider architecture
- **Audit Asynchronous Processing**: Non-blocking audit trail processing for performance

## Architecture & Components

### Module Structure

```
liferay-extension/
├── liferay-extension-api/          # API interfaces and model definitions
├── liferay-extension-service/      # Service layer implementation (Service Builder)
├── extension-hooks/                # Liferay hooks and event listeners
├── core-taglib/                   # Role-based UI components taglib
├── datatable-taglib/              # Advanced data table components
├── customfields-taglib/           # Custom fields management taglib
└── sso-connect/                   # SSO integration and authentication providers
```

### High-Level Architecture

The module follows a layered architecture pattern:

```
┌─────────────────────────────────────────────────┐
│             Presentation Layer                  │
│  (JSP Tags, Portlets, Web Components)          │
├─────────────────────────────────────────────────┤
│             Service Wrapper Layer              │
│  (Enhanced Liferay Services, SSO Integration)  │
├─────────────────────────────────────────────────┤
│             Business Logic Layer               │
│  (Processors, Hooks, Event Listeners)          │
├─────────────────────────────────────────────────┤
│             Data Access Layer                  │
│  (Service Builder, Extended Models)             │
├─────────────────────────────────────────────────┤
│             Infrastructure Layer               │
│  (Pipeline Integration, Audit, Multi-tenancy)  │
└─────────────────────────────────────────────────┘
```

### Key Components

#### Service Layer Components
- **LocalService Implementations**: Enhanced CRUD operations with multi-tenancy support
- **Service Wrappers**: Liferay service extensions with additional business logic
- **Persistence Layer**: Multi-tenant aware data access with company-based filtering

#### Business Logic Components
- **Authentication Hooks**: Custom login/logout processing and validation
- **Event Listeners**: Model lifecycle event handling for audit and synchronization
- **Processors**: Pipeline workflow integration for business operations
- **Filters**: Security and session management filters

#### Presentation Components
- **Taglib Handlers**: Role-based UI component rendering
- **Portlet Integration**: Enhanced portlet capabilities with custom services
- **Resource Management**: Dynamic resource loading and configuration

## Model Entities

The module defines several key entities through Service Builder configuration:

### Core Entities

#### SystemUserExtended
Extended user attributes and authentication settings:
```xml
<entity name="SystemUserExtended" table="SystemUserExtended" local-service="true">
    <column name="userId" type="long" primary="true"/>
    <column name="otpEnabled" type="boolean"/>
    <column name="otpMethod" type="String"/>
    <column name="ipBindingType" type="String"/>
    <column name="staticIps" type="String"/>
    <column name="customField1" type="String"/>
    <!-- Additional custom fields and configuration -->
</entity>
```

#### RoleMapping
Role hierarchy and authentication configuration:
```xml
<entity name="RoleMapping" table="rolemapping" local-service="true">
    <column name="mappingIndex" type="long" primary="true"/>
    <column name="parentRole" type="String"/>
    <column name="childRole" type="String"/>
    <column name="otpEnabled" type="boolean"/>
    <column name="ipBindingType" type="String"/>
</entity>
```

#### PortletFieldsTable
Dynamic field configuration for role-based access:
```xml
<entity name="PortletFieldsTable" table="portletfieldstable" local-service="true">
    <column name="portletName" type="String"/>
    <column name="controllName" type="String"/>
    <column name="controllType" type="String"/>
    <column name="mandatory" type="boolean"/>
    <column name="hidden" type="boolean"/>
</entity>
```

#### PortletFieldsPermission
Role-based field permissions:
```xml
<entity name="PortletFieldsPermission" table="portletfieldspermission" local-service="true">
    <column name="portletFieldId" type="long"/>
    <column name="roleName" type="String"/>
    <column name="permission" type="String"/>
</entity>
```

### Finder Methods

Common finder patterns for multi-tenant access:
```xml
<finder name="CompanyId" return-type="Collection">
    <finder-column name="companyId"/>
</finder>

<finder name="DeviceToken" return-type="SystemUserExtended">
    <finder-column name="deviceToken"/>
    <finder-column name="companyId"/>
</finder>
```

**Note**: Actual database schema files are maintained separately in the `modules/database/MySQL` directory.

## Service Layer Implementation

### LocalService Methods

#### SystemUserExtendedLocalService
Extended user management operations:
```java
// Get user by device token
SystemUserExtended user = SystemUserExtendedLocalServiceUtil
    .getSystemUserExtendedByDeviceToken(deviceToken, companyId);

// Add user with extended attributes
SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil
    .createSystemUserExtended(userId);
extendedUser.setOtpEnabled(true);
extendedUser.setOtpMethod("SMS");
SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
```

#### PortletFieldsPermissionLocalService
Dynamic permission management:
```java
// Get permissions for role and portlet
List<PortletFieldsPermission> permissions = PortletFieldsPermissionLocalServiceUtil
    .getPortletFieldsPermissionsByPortletNameAndRoleName(portletName, roleName, companyId);
```

### Service Wrapper Integration

#### Multi-Tenancy Support
All service wrappers automatically enforce company-based isolation:
```java
@Override
public DynamicQuery dynamicQuery() {
    return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
}

@Override
public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended) {
    systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
    return super.addSystemUserExtended(systemUserExtended);
}
```

### Transaction Management

Service implementations follow standard Liferay transaction patterns with enhanced error handling:
```java
@Transactional(isolation = Isolation.PORTAL, rollbackFor = Exception.class)
public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended) {
    // Implementation with automatic transaction management
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Entities
1. Define entity structure with multi-tenancy support:
```xml
<entity name="CustomEntity" table="custom_entity" local-service="true">
    <column name="companyId" type="long"/>
    <column name="entityId" type="long" primary="true"/>
    <column name="name" type="String"/>
    
    <finder name="CompanyId" return-type="Collection">
        <finder-column name="companyId"/>
    </finder>
</entity>
```

2. Run Service Builder:
```bash
cd ase/
./gradlew modules:liferay-extension:liferay-extension-service:buildService
```

#### Adding Finder Methods
```xml
<finder name="CustomFinder" return-type="Collection">
    <finder-column name="customField"/>
    <finder-column name="companyId"/>
</finder>
```

### Customizing *Impl.java Files

#### Model Implementation (SystemUserExtendedImpl.java)
```java
public class SystemUserExtendedImpl extends SystemUserExtendedBaseImpl {

    // Custom business methods
    public boolean isOtpRequired() {
        return getOtpEnabled() && StringUtils.isNotEmpty(getOtpMethod());
    }

    public boolean isIpAllowed(String clientIp) {
        if (StringUtils.isNotEmpty(getStaticIps())) {
            return Arrays.asList(getStaticIps().split(",")).contains(clientIp);
        }
        return true;
    }
}
```

#### LocalService Implementation (SystemUserExtendedLocalServiceImpl.java)
```java
@Component(
    property = "model.class.name=com.alepo.se.extension.model.SystemUserExtended",
    service = AopService.class
)
public class SystemUserExtendedLocalServiceImpl extends SystemUserExtendedLocalServiceBaseImpl {

    @Override
    public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended) {
        // Validation
        if (systemUserExtended.getCompanyId() == 0) {
            systemUserExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        
        return super.addSystemUserExtended(systemUserExtended);
    }

    // Custom business method
    public SystemUserExtended getByDeviceToken(String deviceToken) 
            throws SystemException {
        return systemUserExtendedPersistence.findByDeviceToken(
            deviceToken, CompanyThreadLocal.getCompanyId());
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The pipeline workflow system operates through a centralized `DelegateHandler` located in:
`$LIFERAY_WORKSPACE/ase/modules/administrator/administrator-api/src/main/java/com/alepo/se/workflow/handler`

#### Basic Pipeline Execution
```java
DelegateContext context = new DelegateContext();
context.setValue("userId", userId);
context.setValue("password", newPassword);
context.setOperationCode("changePassword");

DelegateResponse response = DelegateHandler.getInstance().process(context);
if (response.isSucceeded()) {
    // Process successful response
}
```

### Pipeline Components

#### Processor - Java Business Logic Execution
**Pattern**: `JavaProcessor@|@<fully.qualified.ClassName>@|@<parameters>`

**Example Implementation**:
```java
@Component(service = RequestProcessorAbstract.class)
public class UpdateSystemUserPasswordProcessor extends RequestProcessorAbstract {

    public UpdateSystemUserPasswordProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        User user;
        DelegateResponse response = new DelegateResponse();
        try {
            user = UserLocalServiceUtil.getUserByScreenName(
                CompanyThreadLocal.getCompanyId(), 
                ctx.getStringValue("screenName"));
            processChangePassword(ctx, user, response);
        } catch (Exception e) {
            logger_.error(e.getStackTrace());
        }
        return response;
    }
}
```

#### Bean Shell - Script-Based Processing
**Pattern**: `BeanShell@|@<script_content>`

**Example**:
```
BeanShell@|@if (ctx.getValue("userRole").equals("ADMIN")) { ctx.setValue("allowAccess", true); }
```

#### Error Code - Conditional Error Handling
**Pattern**: `ErrorCondition@|@<errorCode>@|@<condition>`

**Example**:
```
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.extension.processor.CleanupProcessor@|@
</errorCodeProcessors>
```

#### Operation - High-Level Business Operations
**Pattern**: `[operationName][description]`

**Real Pipeline Example**:
```
[changePassword][Change user password with validation]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@screenName,password
JavaProcessor@|@com.alepo.se.extension.processor.UpdateSystemUserPasswordProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.extension.processor.PasswordResetProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@userId|message
```

### Using Pipeline Workflow

#### Context Management
```java
// Set input data
DelegateContext ctx = new DelegateContext();
ctx.setValue("screenName", user.getScreenName());
ctx.setValue("password", newPassword);
ctx.setValue("oldPassword", currentPassword);

// Execute pipeline
DelegateResponse response = DelegateHandler.getInstance().process(ctx);

// Extract results
String message = response.getValue("message");
boolean success = response.isSucceeded();
```

#### Error Handling
```java
if (!response.isSucceeded()) {
    String errorCode = response.getStatusKey();
    String errorMessage = response.getStatusMessage();
    // Handle error appropriately
}
```

## Processor Classes

### Writing Custom Processors

#### Base Processor Implementation
```java
@Component(service = RequestProcessorAbstract.class)
public class CustomProcessor extends RequestProcessorAbstract {

    private static final Log _log = LogFactoryUtil.getLog(CustomProcessor.class);

    public CustomProcessor() throws AlepoCustomException {
        super(null, false);
    }

    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomProcessor";
        DelegateResponse response = DelegateResponse.createResponse();

        try {
            // Extract input data
            String userId = ctx.getStringValue("userId");
            SystemUserExtended userExtended = (SystemUserExtended) 
                ctx.getValue(SystemUserExtended.class.getName());

            // Business logic
            processCustomLogic(userId, userExtended);

            // Set response
            response.setStatusKey(operation, LiferayExtensionErrorKeys.KEY_SUCCESS);
            response.setValue("processedDate", new Date());

        } catch (Exception e) {
            _log.error("Error in CustomProcessor", e);
            response.setStatusKey(operation, LiferayExtensionErrorKeys.KEY_UNKNOWN_ERROR);
        }

        return response;
    }

    private void processCustomLogic(String userId, SystemUserExtended userExtended) {
        // Implementation
    }
}
```

#### Context Usage Patterns
```java
// Extract primitive types
String screenName = ctx.getStringValue("screenName");
String userId = ctx.getStringValue("userId");

// Extract complex objects
User user = (User) ctx.getValue(User.class.getName());
SystemUserExtended extended = (SystemUserExtended) 
    ctx.getValue(SystemUserExtended.class.getName());

// Set output values
ctx.setValue("newUserId", user.getUserId());
ctx.setValue("lastLoginDate", new Date());
```

#### Error Handling Patterns
```java
try {
    // Business logic
} catch (PortalException e) {
    response.setStatusKey(operation, LiferayExtensionErrorKeys.KEY_USER_NOT_FOUND);
    return response;
} catch (Exception e) {
    _log.error("Unexpected error in " + operation, e);
    response.setStatusKey(operation, LiferayExtensionErrorKeys.KEY_UNKNOWN_ERROR);
    return response;
}
```

## API Documentation

### Service Interfaces

#### SystemUserExtendedLocalService
```java
// Create extended user
SystemUserExtended createSystemUserExtended(long userId);

// Add extended user
SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended);

// Get by device token
SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken, long companyId);

// Get by mobile number
SystemUserExtended getSystemUserExtendedByMobileNumber(Long mobile, long companyId);
```

#### PortletFieldsPermissionLocalService
```java
// Get permissions for portlet and role
List<PortletFieldsPermission> getPortletFieldsPermissionsByPortletNameAndRoleName(
    String portletName, String roleName, long companyId);

// Add new permission
PortletFieldsPermission addPortletFieldsPermission(PortletFieldsPermission permission);
```

#### LoginTrackerLocalService
```java
// Track login event
LoginTracker addLoginTracker(LoginTracker loginTracker);

// Get login history
List<LoginTracker> getLoginTrackersByCompanyId(long companyId);
```

### Usage Examples

#### User Management with Extended Attributes
```java
// Create user with extended attributes
User user = UserLocalServiceUtil.addUser(/* standard parameters */);

SystemUserExtended extended = SystemUserExtendedLocalServiceUtil
    .createSystemUserExtended(user.getUserId());
extended.setOtpEnabled(true);
extended.setOtpMethod("SMS");
extended.setMobile(1234567890L);

SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extended);
```

#### Role-Based Permission Check
```java
List<PortletFieldsPermission> permissions = PortletFieldsPermissionLocalServiceUtil
    .getPortletFieldsPermissionsByPortletNameAndRoleName(
        "userManagement", "ADMIN", CompanyThreadLocal.getCompanyId());

boolean hasEditPermission = permissions.stream()
    .anyMatch(p -> "E".equals(p.getPermission()));
```

#### Login Tracking
```java
LoginTracker tracker = LoginTrackerLocalServiceUtil.createLoginTracker(0L);
tracker.setUserId(user.getScreenName());
tracker.setHost(request.getRemoteAddr());
tracker.setStatus(1); // Success
tracker.setEventDate(new Date());

LoginTrackerLocalServiceUtil.addLoginTracker(tracker);
```

## Implementation Details

### Service Wrapper Architecture

Service wrappers extend Liferay's base services to add enterprise features:

#### Multi-Tenancy Enforcement
```java
@Override
public SystemUserExtended fetchSystemUserExtended(long userId) {
    SystemUserExtended systemUserExtended = super.fetchSystemUserExtended(userId);
    if (systemUserExtended != null && 
        systemUserExtended.getCompanyId() != CompanyThreadLocal.getCompanyId()) {
        return null;
    }
    return systemUserExtended;
}
```

#### SSO Integration
```java
@Override
public User addUser(/* parameters */) throws PortalException {
    User user = super.addUser(/* parameters */);
    
    // Create extended user
    SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil
        .createSystemUserExtended(user.getUserId());
    SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
    
    // SSO integration
    KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
    
    return user;
}
```

#### Audit Trail Integration
```java
@Override
public User updateUser(User user) {
    user = super.updateUser(user);
    
    // Async audit trail
    AuditTrailThreadObject threadObject = AuditTrailThreadLocal.getThreadObject();
    threadObject.add(Map.of(2, user));
    
    Runnable auditThread = new AuditTrailAsyncDBWriterThread(
        threadObject.getList(), "updateUser", MDCHelper.get("RequestId"), 
        new HashMap<>(), UserObjectThreadLocal.getObject(), 
        new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), 
        CompanyThreadLocal.getCompanyId());
    executor.execute(auditThread);
    
    return user;
}
```

### Hook Implementation

#### Startup Actions
```java
@Component(immediate = true, property = {"key=application.startup.events"}, 
           service = LifecycleAction.class)
public class PipelineWorkflowImportAction implements LifecycleAction {

    @Activate
    public void activate() {
        _logger.info("PipelineWorkflowImportAction activated");
        PipelineImportHelper helper = new PipelineImportHelper();
        helper.processStartUpPipelineImport();
    }
}
```

#### User Lifecycle Events
```java
@Component(immediate = true, service = ModelListener.class)
public class UserModelListener extends BaseModelListener<User> {

    @Override
    public void onAfterCreate(User user) {
        // Create extended user record
        SystemUserExtended extended = SystemUserExtendedLocalServiceUtil
            .createSystemUserExtended(user.getUserId());
        SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extended);
    }
}
```

### Taglib Implementation

#### Role-Based Input Tag
```java
public class InputTagHandler extends AlepoTagSupport {

    @Override
    public int doStartTag() throws JspException {
        String permission = RoleBasedAccess.getPermission(getName());
        
        if ("H".equals(permission)) {
            return SKIP_BODY; // Hidden
        }
        
        boolean readonly = "R".equals(permission);
        
        // Render input with appropriate attributes
        renderInput(readonly);
        
        return EVAL_BODY_INCLUDE;
    }
}
```

## Usage Examples

### DelegateHandler Pipeline Execution
```java
// Password change operation
DelegateContext context = new DelegateContext();
context.setValue("screenName", user.getScreenName());
context.setValue("oldPassword", currentPassword);
context.setValue("password", newPassword);
context.setOperationCode("changePassword");

DelegateResponse response = DelegateHandler.getInstance().process(context);

if (response.isSucceeded()) {
    String message = response.getValue("message");
    // Handle success
} else {
    String errorCode = response.getStatusKey();
    // Handle error
}
```

### Role-Based UI Component Usage
```jsp
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core" %>

<alepo-core:input name="firstName" value="<%=user.getFirstName()%>" 
                  class="form-control required" />

<alepo-core:button languageKey="SAVE_USER" 
                   iconClass="fa-solid fa-save" 
                   onClick="saveUser();" />

<alepo-core:div dependson="showAdvanced">
    <alepo-core:input name="customField1" />
</alepo-core:div>
```

### SSO Authentication Flow
```java
// Keycloak integration
if (KeycloakUtil.getInstance().isSSOEnabled()) {
    try {
        KeycloakUtil.getInstance().authenticateUser(username, password);
    } catch (Exception e) {
        throw new AuthException("SSO authentication failed");
    }
}
```

## Dependencies

### Module Dependencies
- **administrator-api**: Pipeline workflow framework and delegate handler
- **administrator-service**: Core ASE service layer and utilities  
- **liferay-portal-api**: Liferay platform services and interfaces
- **liferay-portal-kernel**: Core Liferay kernel utilities

### Inter-Module Dependencies
```java
// Pipeline workflow integration
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

// Core ASE utilities
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
```

### OSGi Service Dependencies
```java
@Reference
private SystemUserExtendedLocalService systemUserExtendedLocalService;

@Reference
private UserLocalService userLocalService;
```

### Required Liferay Services
- **UserLocalService**: Core user management
- **RoleLocalService**: Role and permission management
- **CompanyLocalService**: Multi-tenancy support
- **ServiceContext**: Transaction and context management

## Configuration

### OSGi Bundle Configuration

#### bnd.bnd Configuration (liferay-extension-service)
```properties
Bundle-Name: Liferay Extension Service
Bundle-SymbolicName: com.alepo.se.extension.service
Bundle-Version: 1.0.0
Liferay-Service: true
```

#### bnd.bnd Configuration (core-taglib)
```properties
Bundle-Name: Alepo Core Taglib
Bundle-SymbolicName: com.alepo.se.taglib.core
Web-ContextPath: /alepo-core-taglib
Provide-Capability: osgi.extender;osgi.extender="jsp.taglib"
```

### Service Builder Configuration

#### service.xml Key Settings
```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.extension">
    <namespace>liferayextension</namespace>
    <!-- Entity definitions with multi-tenancy support -->
</service-builder>
```

### Liferay Configuration Files

#### portlet.properties
```properties
include-and-override=portlet-ext.properties
```

#### portal-ext.properties Integration
```properties
# Custom authentication pipeline
auth.pipeline.pre=com.alepo.se.hooks.login.PreAuthLicenseValidation
auth.pipeline.post=com.alepo.se.hooks.login.LoginEventTracker

# Custom logout events
logout.events.post=com.alepo.se.hooks.logout.LogoutEventTracker
```

## Development & Deployment

### Module Build Process

#### Individual Module Build
```bash
cd ase/
./gradlew modules:liferay-extension:liferay-extension-api:build
./gradlew modules:liferay-extension:liferay-extension-service:build
./gradlew modules:liferay-extension:extension-hooks:build
```

#### Service Builder Regeneration
```bash
cd ase/
./gradlew modules:liferay-extension:liferay-extension-service:buildService
```

#### Complete Module Build
```bash
cd ase/
./gradlew modules:liferay-extension:build
```

### Deployment Commands

#### Development Deployment
```bash
cd ase/
./gradlew modules:liferay-extension:deploy
```

#### Individual Component Deployment
```bash
cd ase/
./gradlew modules:liferay-extension:core-taglib:deploy
./gradlew modules:liferay-extension:datatable-taglib:deploy
./gradlew modules:liferay-extension:sso-connect:deploy
```

#### Production Deployment
```bash
cd ase/
./gradlew modules:liferay-extension:build
./gradlew distBundleTar -Pliferay.workspace.environment=prod
```

### Asset Compilation

#### Taglib Resources
```bash
# Core taglib compilation
./gradlew modules:liferay-extension:core-taglib:compileJava

# DataTable taglib compilation  
./gradlew modules:liferay-extension:datatable-taglib:compileJava
```

#### Service Layer Compilation
```bash
# Service layer with generated classes
./gradlew modules:liferay-extension:liferay-extension-service:compileJava
```

**Note**: The module integrates with the main ASE build process. Database schema files are maintained in the dedicated `modules/database/MySQL` directory and managed separately from the service module build process.

---

## References

- **JavaDoc Documentation**: `/docs/javadoc/index.html`
- **Service Builder Documentation**: [Liferay Service Builder](https://learn.liferay.com/dxp/latest/en/building-applications/data-frameworks/service-builder.html)
- **OSGi Services**: [Liferay OSGi Development](https://learn.liferay.com/dxp/latest/en/liferay-development/fundamentals/module-projects.html)
- **Pipeline Framework**: `modules/administrator/administrator-api/src/main/java/com/alepo/se/workflow/`
- **Role-Based Access Configuration**: Database tables `PortletFieldsTable` and `PortletFieldsPermission`

---

**Generated with Claude Code** | [View on GitHub](https://github.com/anthropics/claude-code)