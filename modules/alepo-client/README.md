# Alepo Client Module

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green.svg)

## Module Overview

The Alepo Client module is a comprehensive communication library that provides standardized client implementations for interacting with external Alepo services and systems. This module serves as the primary interface layer for making SOAP and REST API calls to various Alepo subsystems including PCRF (Policy and Charging Rules Function), provisioning services, and other network elements.

The module abstracts the complexity of network communication, authentication, and response handling, providing a unified interface for both SOAP and REST-based interactions with telecommunications infrastructure components.

## Module Features

### Core Client Types
- **SOAP Client Implementation** - Full-featured SOAP web service client with authentication and parameter management
- **REST Client Implementation** - Modern HTTP client with OAuth2 and Basic authentication support
- **Factory Pattern Implementation** - Singleton factories for consistent client instantiation
- **Multi-tenancy Support** - Built-in company ID and domain context handling

### Security & Authentication
- **Password Encryption/Decryption** - DESede encryption for securing sensitive credentials
- **Multiple Authentication Methods** - OAuth2 Bearer tokens, Basic authentication, and custom token management
- **Thread-safe Token Management** - ThreadLocal storage for authentication tokens
- **Automatic Token Refresh** - Session-based token retrieval and management

### Provisioning Capabilities
- **Groovy Script Execution** - Dynamic script compilation and execution for provisioning workflows
- **Subscription Management** - CRUD operations for telecommunications subscriptions
- **Service Token Management** - Add, remove, and manage service tokens
- **Accumulator Operations** - Data usage tracking and reset functionality
- **Speed Profile Management** - Dynamic speed control and Turbo Boost features

### Response Handling
- **Structured Response Objects** - Type-safe response wrappers for both SOAP and REST
- **JSON Processing** - Built-in JSON parsing and manipulation
- **Error Handling** - Comprehensive error code mapping and exception handling
- **Logging Integration** - Detailed request/response logging for debugging

## Architecture & Components

### Client Factories

#### AlepoSoapClientFactory
```java
AlepoSoapClientFactory factory = AlepoSoapClientFactory.getInstance();
AlepoSoapClient client = factory.getClient(userId, password);
```

#### AlepoRestClientFactory
```java
AlepoRestClientFactory factory = AlepoRestClientFactory.getInstance();
AlepoRESTClient client = factory.getClient(userId, password, clientName, authType);
```

### Core Client Classes

#### AlepoSoapClient
- **Purpose**: SOAP web service communication
- **Authentication**: Username/password-based authentication
- **Key Methods**: `commit()`, `addParameter()`, `addAllParameter()`
- **Response Type**: `SoapResponse`

#### AlepoRESTClient
- **Purpose**: RESTful API communication
- **Authentication**: OAuth2 Bearer tokens, Basic authentication
- **Key Methods**: `get()`, `post()`, `put()`, `delete()`, `postDocument()`
- **Response Type**: `RestResponse`

### Response Classes

#### SoapResponse
- Thread-safe parameter storage using `ConcurrentHashMap`
- Support for both single values and row-based data arrays
- Status code and message handling

#### RestResponse
- JSON object and array response handling
- HTTP status code mapping
- Subscriber ID extraction from responses

### Security Components

#### PasswordSecurity
- **Algorithm**: DESede (Triple DES) encryption
- **Key Management**: User-defined secondary keys with built-in salt
- **Use Cases**: Credential encryption for CSV files and configuration storage

### Provisioning Framework

#### ProvisioningScriptExecuter
- **Script Engine**: Groovy-based dynamic script execution
- **Caching**: Compiled script caching with file modification tracking
- **Context**: Full access to client factories and authentication context

## Implementation Details

### SOAP Client Implementation

The SOAP client provides comprehensive web service interaction capabilities:

```java
public SoapResponse commit(String url, String command) {
    try {
        Request request = new Request();
        request.setKeyParam(keyparams_.toArray(new KeyParam[]{}));
        request.setSubSystemId(userId_);
        request.setSubSystemPassword(password_);
        
        BusinessDomainServiceSoapServiceLocator serviceSoap = 
            new BusinessDomainServiceSoapServiceLocator();
        BusinessDomainServiceSoap service = 
            serviceSoap.getPortlet_ase_BusinessDomainService(new URL(url));
        Response response = service.ASE_BusinessService(request, command);
        
        return new SoapResponse(response);
    } catch (Exception e) {
        return new SoapResponse(response);
    }
}
```

### REST Client Multi-tenancy

The REST client automatically includes multi-tenancy headers:

```java
private HttpRequest.Builder addOrganizationHeaders(HttpRequest.Builder builder) {
    return builder
        .header(COMPANY_ID_HEADER, Long.toString(companyId))
        .header(COMPANY_DOMAIN_HEADER, domainName);
}
```

### Authentication Context Management

Token management with ThreadLocal storage:

```java
String accessToken = TokenObjectThreadLocal.getObject() != null
    ? TokenObjectThreadLocal.getObject().getAccessTokenResponse()
    : StringPool.BLANK;
```

### Specialized Provisioning Methods

The REST client includes numerous specialized methods for telecommunications operations:

```java
public RestResponse addSubscriptions(String url) {
    String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
    return this.put(modifiedUrl);
}

public RestResponse updateBarringStatus(String url) {
    String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + 
                        "/barringstatus/" + this.getParameter("BARRINGSTATUS");
    return this.put(modifiedUrl);
}
```

## Usage Examples

### Basic SOAP Client Usage

```java
// Get SOAP client instance
AlepoSoapClientFactory factory = AlepoSoapClientFactory.getInstance();
AlepoSoapClient client = factory.getClient("username", "password");

// Add parameters
client.addParameter("subscriberId", "12345");
client.addParameter("operation", "addSubscriber");

// Execute SOAP call
SoapResponse response = client.commit("http://server/soap/endpoint", "addSubscriber");

// Process response
if (response.getStatusCode() == 0) {
    String subscriberId = response.getValue("subscriberId");
}
```

### REST Client with OAuth2

```java
// Get REST client with OAuth2 authentication
AlepoRestClientFactory factory = AlepoRestClientFactory.getInstance();
AlepoRESTClient client = factory.getClient("username", "password", "clientName");

// Add parameters
client.addParameter("SUBSCRIBERID", "12345");
client.addParameter("PACKAGENAME", "BasicPlan");

// Execute REST call
RestResponse response = client.addSubscriptions("http://server/api/");

// Process JSON response
if (response.getStatusCode() == 200) {
    JSONObject responseData = response.getResponseObject();
}
```

### Password Encryption

```java
// Initialize password security
PasswordSecurity security = new PasswordSecurity("Encrypt", "customKey");

// Encrypt password
String encryptedPassword = security.encrypt("plainTextPassword");

// Process CSV file with encrypted passwords
security.start("input.csv", "encrypted_output.csv");
```

### Groovy Script Execution

```java
// Initialize script executor
String[] args = {"subscriberId=12345", "operation=addService"};
ProvisioningScriptExecuter executor = new ProvisioningScriptExecuter(
    "/path/to/script.groovy", args);

// Set context
executor.setTargetServerURL("http://provisioning-server/api");
executor.setTargetServerUser("provUser");
executor.setTargetServerPassword("provPass");

// Execute script
SoapResponse response = executor.execute();
```

### Advanced REST Operations

```java
// Subscription management
client.addParameter("SUBSCRIBERID", "12345");
RestResponse subscriptions = client.getSubscriptions(baseUrl);

// Token management
client.addParameter("TOKENS", "voice,data,sms");
RestResponse tokenResponse = client.addSubscriptionsToken(baseUrl);

// Usage monitoring
RestResponse usage = client.getSubscriptionsUsageDetails(baseUrl);

// Speed management
client.addParameter("PREFERREDSPEED", "100Mbps");
RestResponse speedResponse = client.setPreferedSpeed(baseUrl);
```

## Dependencies

### Required Dependencies
- **Liferay Portal API** - Core framework integration
- **Apache Axis** - SOAP web service support
- **JAX-WS** - Web service standards implementation
- **Groovy** - Dynamic scripting engine
- **JSON** - JSON processing capabilities
- **Apache Commons** - Utility libraries (Lang, Codec, IO)

### Authentication Dependencies
- **Keycloak Core** - OAuth2 and token management
- **Commons Codec** - Encryption and encoding utilities

### Integration Dependencies
- **Liferay Service Context** - Multi-tenancy and session management
- **Portal Properties** - Configuration management

## Configuration

### Authentication Configuration

The module supports multiple authentication mechanisms that can be configured through:

- **OAuth2 Bearer Tokens** - Retrieved from session or service context
- **Basic Authentication** - Username/password Base64 encoding
- **Custom Token Management** - ThreadLocal token storage

### Multi-tenancy Configuration

Company ID and domain configuration is automatically handled through:
- `CompanyThreadLocal.getCompanyId()`
- `CompanyLocalServiceUtil.getCompany(companyId).getVirtualHostname()`

### Timeout Configuration

HTTP timeout configuration through portal properties:
- Default timeout: 10 seconds
- Configurable via `com.liferay.portal.util.HttpImpl.timeout`

### Script Execution Configuration

Groovy script compilation and caching:
- Automatic script recompilation on file modification
- Script instance caching for performance
- Access to client factories and logging context

## Development & Deployment

### Module Build Process

```bash
cd ase/
./gradlew :modules:alepo-client:build
```

### Deployment

```bash
cd ase/
./gradlew :modules:alepo-client:deploy
```

### Testing

```bash
cd ase/
./gradlew :modules:alepo-client:test
```

### Code Quality

The module includes comprehensive quality checks:
- **PMD** - Code analysis and best practices
- **Checkstyle** - Code formatting standards
- **SonarQube** - Code quality metrics
- **JaCoCo** - Test coverage reporting

### JavaDoc Documentation

Complete API documentation is available at:
- `/modules/alepo-client/docs/javadoc/index.html`

Key documented packages:
- `com.alepo.crm.provisioning.client` - SOAP client implementation
- `com.alepo.crm.provisioning.rest.client` - REST client implementation
- `com.alepo.crm.encoder` - Security and encryption utilities
- `com.alepo.se.crm.web.client.api` - Client interfaces
- `com.alepo.websevice.generic` - SOAP service definitions