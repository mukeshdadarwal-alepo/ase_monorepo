# Generic Webservice Module

![Liferay 7.4](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java 11](https://img.shields.io/badge/Java-11-orange.svg)

A comprehensive SOAP-based web service module that provides a unified interface for exposing Alepo Service Enabler functionality through web services with authentication, request processing, and response handling capabilities.

## Module Overview

The Generic Webservice module serves as a critical integration layer in the Alepo Service Enabler (ASE) architecture, enabling external systems to interact with ASE's business operations through standardized SOAP web services. This module abstracts the complexity of the underlying pipeline workflow system and provides a clean, authenticated API interface for external consumers.

### Problem it Solves

This module addresses the need for:
- **External System Integration**: Provides a standardized way for external systems to interact with ASE operations
- **Security and Authentication**: Implements multi-layered authentication (Basic, Salt-based, Bearer/Keycloak)
- **Protocol Abstraction**: Shields external systems from internal ASE pipeline complexity
- **Unified Request/Response Format**: Standardizes communication through KeyParam-based request/response structures

### Business Domain

The service module handles generic web service operations across all ASE functional domains including:
- User management operations
- Session management
- Account operations
- Service provisioning
- Configuration retrieval
- Authentication and authorization

## Module Features

- **Multi-Authentication Support**: Basic, Salt-based, and Keycloak bearer token authentication
- **Unified Request/Response Model**: Standardized KeyParam-based data structures
- **Pipeline Integration**: Seamless integration with ASE's DelegateHandler workflow system
- **Role-Based Access Control**: API access restricted to users with specific roles
- **Operation Routing**: Dynamic operation routing based on request parameters
- **Error Handling**: Comprehensive error handling with localized error messages
- **Transaction Management**: Configurable transaction boundaries for operations
- **Affiliate Support**: Special handling for affiliate-based operations

## Architecture & Components

### API Layer Components

#### Request/Response Model
- **Request**: Core request object containing authentication and operation parameters
- **Response**: Standardized response with error codes and KeyParam arrays
- **KeyParam**: Key-value pair structure for flexible data passing
- **KeyParamArray**: Array structure for returning multiple result sets

#### Authentication Components
- **WSAuthProvider**: Multi-mode authentication provider supporting:
  - Basic authentication with Liferay user validation
  - Salt-based authentication with subsystem configuration
  - Bearer token authentication with Keycloak integration

#### Conversion Layer
- **WSConverter**: Handles conversion between web service requests and internal DelegateContext
  - Request object to DelegateContext transformation
  - DelegateResponse to web service Response conversion
  - Context enrichment with user and affiliate information

### Service Layer Components

#### Business Domain Services
- **BusinessDomainService**: Primary SOAP endpoint for business operations
- **BusinessDomainLocalService**: Local service interface (currently minimal implementation)

#### Functional Domain Services
- **FunctionalDomainService**: Core service implementation handling all operations
- **FunctionalDomainLocalService**: Local service interface

#### Notification Services
- **NotificationService**: Notification-related operations
- **NotificationLocalService**: Local notification service interface

### Persistence Layer
While the service.xml defines entities (BusinessDomain, FunctionalDomain, Notification), they all map to the same table "webserivce" and appear to be placeholder implementations. The actual data operations are delegated to the pipeline workflow system.

## Model Entities

The module defines three entities in service.xml, all mapping to the "webserivce" table:

```xml
<entity name="BusinessDomain" table="webserivce" local-service="true" remote-service="true">
    <column name="companyId" type="long" primary="true" />
    <column name="webserivceIndex" type="long" primary="true" db-name="WebserivceIndex" />
</entity>
```

Note: These entities appear to be placeholders as the actual business logic is implemented through the pipeline workflow system rather than direct database operations.

## Service Layer Implementation

### FunctionalDomainService Implementation

The core service implementation that processes all web service requests:

```java
@Transactional(enabled = false)
public Response process(Request request, String operation) throws AlepoRollBackException
{
    Response response = new Response();
    response.setErrorCode("999999999");
    response.setErrorMessage("Unknown Error, Please contact Administrator");
    try
    {
        if (StringUtils.isEmpty(operation))
        {
            response.setErrorCode("100000101");
            response.setErrorMessage("Missing Mandatory Parameter [ " + operation + "]");
        }
        else
        {
            response = WSConverter.process(request, operation);
        }
    }
    catch (Throwable th)
    {
        response.setErrorCode("99999");
        response.setErrorMessage("Unknown Error, Please contact Administrator");
    }
    return response;
}
```

### Operation-Specific Methods

The service provides convenience methods that internally call the process method:

```java
public Response addUserExt(Request argVO) throws AlepoRollBackException
{
    return process(argVO, "addUser");
}

public Response getOnlineSessions(Request argVO) throws AlepoRollBackException
{
    return process(argVO, "listSession");
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

Currently, the service.xml contains minimal entity definitions. To extend:

1. **Add new entities**: Define business entities with proper columns and relationships
2. **Add finder methods**: Create custom finders for data retrieval
3. **Run buildService**: Generate service layer code after modifications

### Customizing *Impl.java files

The current implementation files are mostly empty stubs. To add custom business logic:

1. **LocalServiceImpl**: Add data access and business logic methods
2. **ServiceImpl**: Add web service endpoint methods that delegate to LocalService or pipeline

Example pattern for adding custom logic:
```java
@Component(property = "model.class.name=com.alepo.product.ase.model.BusinessDomain", 
           service = AopService.class)
public class BusinessDomainLocalServiceImpl extends BusinessDomainLocalServiceBaseImpl
{
    // Add custom business methods here
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The module integrates with ASE's pipeline workflow system through WSConverter:

```java
response = DelegateHandler.getInstance().process(request);
```

### Pipeline Components

The module supports all standard pipeline component types:

#### Processor
Java processors for business logic execution. Example from WSConverter context creation:
```java
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode(operation);
ctx.setValue("affiliateIndex", affiliateIndex);
```

#### Bean Shell
Script-based processing capabilities (supported through pipeline configuration)

#### Error Code
Error handling through AlepoCustomException and error code mapping:
```java
response.setStatusKey(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
```

#### Operation
High-level business operations mapped through the operation parameter

### Using Pipeline Workflow

The web service module acts as an entry point to pipeline operations:

1. **Request Reception**: SOAP request received with operation name
2. **Authentication**: WSAuthProvider validates credentials
3. **Context Creation**: WSConverter creates DelegateContext from Request
4. **Pipeline Execution**: DelegateHandler processes the operation
5. **Response Conversion**: DelegateResponse converted back to SOAP Response

## Processor Classes

While this module doesn't contain processor classes directly, it integrates with processors through the pipeline workflow system. The module sets up the context for processor execution:

```java
private static DelegateContext setKeyParamInContext(Request request, DelegateContext ctx)
{
    KeyParam[] keyParams = request.getKeyParam();
    for (KeyParam keyParam : keyParams)
    {
        if (!keyParam.getKey().equalsIgnoreCase("commandName"))
        {
            ctx.setValue(keyParam.getKey(), value);
        }
    }
    return ctx;
}
```

## API Documentation

### Core Service Methods

#### FunctionalDomainService

- **process(Request request, String operation)**: Core processing method for all operations
- **getEnum(Request argVO)**: Retrieves enumeration values
- **terminateSession(Request argVO)**: Terminates user sessions
- **getFailedLogins(Request argVO)**: Retrieves failed login attempts
- **listAccountLog(Request argVO)**: Lists account activity logs
- **getOnlineSessions(Request argVO)**: Gets active sessions
- **addUserExt(Request argVO)**: Adds new users
- **readUserDetailsExt(Request argVO)**: Reads user information
- **updateUserDetailsExt(Request argVO)**: Updates user details
- **deleteUser(Request argVO)**: Deletes users

#### BusinessDomainService

- **ASE_BusinessService(Request request, String operation)**: Alternative entry point with ALEPOSOAPSALT
- **getConfigByGroup(String groupName)**: Retrieves configuration by group name

## Implementation Details

### Request Object Structure
```java
public class Request
{
    private String salt;
    private String sessionId;
    private String subSystemId;
    private String subSystemPassword;
    private KeyParam[] keyParam;
}
```

### Response Object Structure
```java
public class Response
{
    private String errorCode;
    private String errorMessage;
    private KeyParamArray[] keyParamArray;
    private KeyParam[] keyParam;
}
```

### Authentication Flow

1. **Salt-based Authentication**: Used when salt is provided and not "ALEPOSOAPSALT"
   ```java
   if (salt != null && !salt.isEmpty() && !salt.equalsIgnoreCase("ALEPOSOAPSALT"))
   {
       user = authenticateForBasicWithSalt(subsystemId, subsystemPassword, salt);
   }
   ```

2. **Keycloak Authentication**: When Keycloak is enabled
   ```java
   else if (keycloakEnabled)
   {
       user = authenticateForBearer(subsystemId, subsystemPassword);
   }
   ```

3. **Basic Authentication**: Default authentication method
   ```java
   else
   {
       user = authenticateForBasic(subsystemId, subsystemPassword);
   }
   ```

### Role Validation
```java
boolean isUserHasAllowedApiRoles = RoleBasedAccessUtility.hasAllowedApiRole(
    user.getCompanyId(), user.getUserId());
```

## Usage Examples

### Basic Web Service Call

Making a web service call to add a user:
```java
// From FunctionalDomainServiceImpl
public Response addUserExt(Request argVO) throws AlepoRollBackException
{
    return process(argVO, "addUser");
}
```

### Dynamic Operation Handling

The updateUserDetailsExt method shows dynamic operation routing:
```java
String operationCode = null;
KeyParam[] keyParams = argVO.getKeyParam();
if (keyParams != null)
{
    for (KeyParam keyParam : keyParams)
    {
        if (keyParam.getKey().equalsIgnoreCase("commandName"))
        {
            operationCode = keyParam.getValue();
        }
    }
}
return process(argVO, operationCode);
```

### Configuration Retrieval

```java
public Map<String, String> getConfigByGroup(String groupName)
{
    Map<String, String> configuration = ConfUtil.getConfiguration("admin", "", groupName);
    configuration.put("serverDateTime", AjaxHelper.formatDate(new Date()));
    return configuration;
}
```

## Dependencies

### Module Dependencies
- **administrator-api**: For configuration utilities and custom exceptions
- **notification-api**: For notification functionality
- **liferay-extension-api**: For extended Liferay functionality
- **sso-connect**: For Keycloak integration
- **utils**: Common utilities

### External Dependencies
- **commons-lang**: Apache Commons Lang utilities
- **axis**: Apache Axis for SOAP support
- **jakarta.xml.ws-api**: Jakarta XML Web Services
- **jaxws-rt**: JAX-WS runtime
- **jaxrpc-api**: Java API for XML-based RPC

## Configuration

### OSGi Component Configuration

BusinessDomainService configuration:
```java
@Component(
    property = {
        "json.web.service.context.name=ase", 
        "json.web.service.context.path=BusinessDomain"
    }, 
    service = AopService.class
)
```

FunctionalDomainService configuration:
```java
@Component(
    property = {
        "json.web.service.context.name=ase", 
        "json.web.service.context.path=FunctionalDomain"
    }, 
    service = AopService.class
)
```

### Liferay Configuration Files

#### OSGi Bundle Configuration

**generic-webservice-api/bnd.bnd**:
```properties
Bundle-Name: Alepo Generic Webservice API
Bundle-SymbolicName: com.alepo.product.ase.api
Bundle-Version: 12.3.2
Export-Package:\
    com.alepo.product.ase.exception,\
    com.alepo.product.ase.model,\
    com.alepo.product.ase.service,\
    com.alepo.product.ase.generic,\
    com.alepo.product.ase.util
```

**generic-webservice-service/bnd.bnd**:
```properties
Bundle-Name: Alepo Generic Webservice Service
Bundle-SymbolicName: com.alepo.product.ase.service
Bundle-Version: 12.3.2
Liferay-Service: true
```

## Development & Deployment

### Module Build Process

Build the entire module:
```bash
cd ase/
./gradlew :modules:generic-webservice:build
```

Build specific components:
```bash
# Build API module only
./gradlew :modules:generic-webservice:generic-webservice-api:build

# Build Service module only
./gradlew :modules:generic-webservice:generic-webservice-service:build
```

### Deployment

Deploy specific components:
```bash
# Deploy API module
./gradlew :modules:generic-webservice:generic-webservice-api:deploy

# Deploy Service module
./gradlew :modules:generic-webservice:generic-webservice-service:deploy
```

### Service Builder

After modifying service.xml:
```bash
cd ase/
./gradlew :modules:generic-webservice:generic-webservice-service:buildService
```