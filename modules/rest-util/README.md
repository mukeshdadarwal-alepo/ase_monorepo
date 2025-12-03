# REST Util Module

A comprehensive utility library for building standardized RESTful web services integrated with Alepo Service Enabler's workflow pipeline system.

![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java](https://img.shields.io/badge/Java-11-orange)

## Module Overview

The REST Util module provides a unified abstraction layer for developing REST APIs within the Alepo Service Enabler platform. It seamlessly bridges JAX-RS REST endpoints with Alepo's internal DelegateHandler workflow system, ensuring all REST operations follow consistent processing patterns, error handling, and response formatting.

This module solves the challenge of integrating modern REST APIs with Alepo's pipeline-based architecture, allowing developers to leverage existing business logic processors while exposing them through standard RESTful interfaces.

## Module Features

- **Standardized REST Operations**: Default implementations for GET, POST, PUT, and DELETE HTTP methods
- **Pipeline Integration**: All REST operations are processed through the DelegateHandler workflow system
- **Unified Response Format**: Consistent JSON response structure with error codes and messages
- **Multi-format Request Support**: Handles both JSON and form-encoded request bodies
- **Error Code Mapping**: Automatic translation of business errors to appropriate HTTP status codes
- **Session Management**: Utilities for session cleanup and invalidation
- **Response Filtering**: Servlet filter for intercepting and formatting REST responses
- **Authentication Integration**: Seamless integration with Liferay's user authentication
- **Multi-tenancy Support**: Built-in support for affiliate-based multi-tenancy

## Architecture & Components

### Package Structure

```
com.alepo.se.rest.api
├── pojo                 # Data transfer objects
│   └── RestResponse     # Main response wrapper
├── service              # Service interfaces
│   ├── RestService      # Core REST service interface
│   └── RestResource     # Base resource class
└── util                 # Utility classes
    ├── RestConverter    # Request/Response conversion
    ├── RestUtil         # General utilities
    └── GenericRestResponseHandler  # Response filter
```

### Key Components

#### RestResponse (POJO)
The central response object that handles:
- Error code and message management
- HTTP status code mapping based on business errors
- JSON response formatting with version support
- Success status code validation

#### RestService (Service Interface)
Core interface providing:
- Default HTTP method implementations (GET, POST, PUT, DELETE)
- Integration with DelegateHandler for business logic processing
- Pipeline import and initialization utilities
- Query cache clearing functionality
- Support for multiple request formats (MultivaluedMap, Map, JSON)

#### RestConverter (Utility)
Conversion utilities handling:
- Request to DelegateContext transformation
- DelegateResponse to RestResponse conversion
- JSON payload processing
- User context and authentication setup
- Multi-tenancy affiliate handling

#### RestUtil (Utility)
General utilities providing:
- Query parameter validation
- Session management and cleanup
- Request body processing (JSON and form-encoded)
- Content type detection and handling

#### GenericRestResponseHandler (Servlet Filter)
Response interceptor that:
- Captures all REST API responses
- Ensures consistent JSON formatting for errors
- Maps HTTP status codes to standard error messages
- Handles response validation and transformation

## Implementation Details

### RestResponse Class
Manages REST API responses with intelligent error handling:

```java
public Response createResponse(boolean withErrorCode) {
    if (successStatusCodes.contains(GetterUtil.getLong(getErrorCode(), -1))) {
        return httpResponse(200, withErrorCode);
    }
    else if (getErrorCode().equals(String.valueOf(StatusCodeUtil.getInstance()
            .getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE)))) {
        return httpResponseWithMessage(401);
    }
    // Additional status code mappings...
}
```

### RestService Interface
Provides default implementations for REST operations:

```java
public default RestResponse post(String operation, String jsonInput) {
    DelegateResponse delegateResponse = new DelegateResponse();
    try {
        JSONObject jsonObject = new JSONObject(jsonInput);
        DelegateContext context = RestConverter.convertJsonToDelegateContext(operation, jsonObject);
        delegateResponse = this.getDelegateHandlerService().process(context);
    } catch (AlepoCustomException ae) {
        delegateResponse.setStatus(ae);
    }
    return RestConverter.createRestResponse(delegateResponse);
}
```

### RestConverter Utility
Handles request-to-context conversion with user authentication:

```java
private static DelegateContext convertContextToDelegateContextFromMap(String operation, 
        Map<String, Object> keyparamMap) throws AlepoCustomException {
    DelegateContext context = new DelegateContext();
    ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
    User user = UserLocalServiceUtil.getUser(serviceContext.getUserId());
    
    context.setOperationCode(operation);
    context.getKeyparamMap().putAll(keyparamMap);
    context.setUser(user);
    // Additional context setup...
}
```

### GenericRestResponseHandler Filter
Intercepts and processes REST responses:

```java
@Component(
    immediate = true, 
    property = {
        "url-pattern=/o/rest-services/*", 
        "url-pattern=/o/aaa-ems/*"
    },
    service = Filter.class)
public class GenericRestResponseHandler implements Filter {
    // Response interception and formatting logic
}
```

## Usage Examples

### Creating a REST Service Implementation

```java
@Component(service = RestService.class)
public class MyRestServiceImpl implements RestService {
    
    @Reference
    private DelegateHandlerService delegateHandlerService;
    
    @Override
    public DelegateHandlerService getDelegateHandlerService() {
        return delegateHandlerService;
    }
}
```

### Using REST Service in a Resource Class

```java
@Component(service = Application.class)
public class MyRestApplication extends Application {
    
    @Reference
    private RestService restService;
    
    @GET
    @Path("/users/{userId}")
    @Produces("application/json")
    public Response getUser(@PathParam("userId") String userId, 
                           @Context HttpHeaders headers) {
        MultivaluedMap<String, String> params = new MultivaluedHashMap<>();
        params.add("userId", userId);
        
        RestResponse response = restService.get("getUser", params);
        return response.createResponse(true);
    }
}
```

### Processing JSON Requests

```java
@POST
@Path("/subscribers")
@Consumes("application/json")
@Produces("application/json")
public Response createSubscriber(String jsonInput) {
    RestResponse response = restService.post("addSubscriber", jsonInput);
    return response.createResponse(true);
}
```

### Custom Error Handling

```java
RestResponse response = new RestResponse();
response.setErrorCode("400001");
response.setErrorMessage("Invalid subscriber data");
return response.createResponse(true); // Returns 400 Bad Request
```

## Dependencies

### Module Dependencies
- **utils**: Core utility functions and constants
- **administrator-api**: Administrative services and exceptions
- **liferay-extension-api**: Extended Liferay functionality

### External Dependencies
- **Liferay Portal API**: Core portal services and utilities
- **JAX-RS API**: REST web service annotations and interfaces
- **OSGi Annotations**: Service component annotations
- **Commons Lang 2.6**: Common utilities
- **JSON Library**: JSON parsing and manipulation

## Configuration

### OSGi Bundle Configuration
- **Bundle Name**: Alepo Rest Util
- **Bundle Symbolic Name**: com.alepo.se.rest.util
- **Bundle Version**: 12.3.2

### Exported Packages
- `com.alepo.se.rest.api.pojo`
- `com.alepo.se.rest.api.service`
- `com.alepo.se.rest.api.util`

### Filter URL Patterns
The GenericRestResponseHandler filter is configured to intercept:
- `/o/rest-services/*`
- `/o/aaa-ems/*`

## Development & Deployment

### Build the Module
```bash
cd ase/
./gradlew modules:rest-util:build
```

### Deploy to Liferay
```bash
cd ase/
./gradlew modules:rest-util:deploy
```

### Code Quality Checks
```bash
# Run PMD analysis
./gradlew modules:rest-util:pmdMain

# Run Checkstyle
./gradlew modules:rest-util:checkstyleMain

# Run all checks
./gradlew modules:rest-util:check
```

### Generate JavaDoc
```bash
./gradlew modules:rest-util:javadoc
```

The generated documentation will be available at `/docs/javadoc/index.html`

## Best Practices

1. **Always use RestService interface** for consistency across all REST endpoints
2. **Map business operations** to appropriate HTTP methods (GET for queries, POST for creation, etc.)
3. **Handle errors gracefully** using AlepoCustomException for proper error code mapping
4. **Validate input parameters** using RestUtil.validateQueryParam() method
5. **Follow RESTful conventions** for resource naming and URL patterns
6. **Leverage pipeline workflows** for complex business logic instead of implementing in REST layer
7. **Use appropriate HTTP status codes** by relying on the automatic error code mapping

## Error Code Mapping

The module automatically maps business error codes to HTTP status codes:

| Business Error | HTTP Status | Description |
|---------------|-------------|-------------|
| KEY_SUCCESS | 200 | Successful operation |
| KEY_CONTENT_NOT_FOUND | 204 | No content found |
| KEY_AUTHENTICATION_FAILURE | 401 | Authentication failed |
| KEY_INSUFFICIENT_ROLE | 403 | Insufficient permissions |
| KEY_RESOURCE_NOT_FOUND | 404 | Resource not found |
| KEY_UNKNOWN_ERROR | 500 | Internal server error |
| Default | 400 | Bad request |

## Integration Points

This module integrates with:
- **DelegateHandler**: For business logic processing
- **Liferay ServiceContext**: For user authentication and context
- **Pipeline Framework**: For workflow execution
- **Error Code System**: For standardized error handling
- **Multi-tenancy Framework**: For affiliate-based segregation