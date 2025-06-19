# REST Services Module

RESTful API gateway providing HTTP endpoints for the Alepo Service Enabler (ASE) platform operations and integrations.

[![Liferay 7.4.2](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)](https://dev.liferay.com/)
[![Java 11](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html)

## Module Overview

The REST Services module serves as the primary RESTful API gateway for the Alepo Service Enabler platform. It provides a standardized HTTP interface for external systems and applications to interact with ASE's business operations through a unified REST API layer. The module leverages JAX-RS (Jersey implementation) and integrates seamlessly with Liferay's portal framework while maintaining the ASE pipeline architecture for operation processing.

This module acts as a bridge between HTTP clients and the internal DelegateHandler service, converting REST requests into DelegateContext objects that can be processed by the pipeline framework. It supports multiple content types, implements comprehensive security filters, and provides consistent error handling across all endpoints.

## Module Features

- **Unified REST API Gateway**: Single entry point for all REST-based operations
- **Multi-format Support**: JSON, XML, form-urlencoded, and multipart/form-data
- **Operation-based Routing**: Maps REST endpoints to pipeline operations
- **Comprehensive Security**: Basic Auth, Bearer Token, XSS protection, and session management
- **File Upload/Download**: Support for document operations with Base64 encoding
- **Consistent Error Handling**: Standardized error responses with proper HTTP status codes
- **API Versioning**: Header-based version processing
- **OSGi Integration**: Full OSGi service component with configuration support
- **Liferay Integration**: Seamless integration with Liferay's security and service framework

## Architecture & Components

### Module-level Architecture

```
┌─────────────────────┐     ┌──────────────────┐     ┌────────────────────┐
│   HTTP Client       │────▶│  REST Resources  │────▶│  RestService       │
│  (External System)  │     │  (JAX-RS)        │     │  Implementation    │
└─────────────────────┘     └──────────────────┘     └────────────────────┘
                                     │                          │
                                     ▼                          ▼
                            ┌──────────────────┐     ┌────────────────────┐
                            │ Security Filters │     │ DelegateHandler    │
                            │ (Auth, XSS)      │     │ Service            │
                            └──────────────────┘     └────────────────────┘
```

### Key Classes and Interfaces

#### Core Components

- **`RestApplication`**: JAX-RS application configuration and resource registration
- **`RestService`/`RestImpl`**: Core service interface and implementation for REST operations
- **`RestResource`**: Base class for all REST resource endpoints
- **`RestResponse`**: Standardized response wrapper with HTTP status code mapping

#### Resource Endpoints

- **`GenericResource`**: Generic operations endpoint (`/generic/{operationName}`)
- **`SubscriberResource`**: Subscriber-specific operations (`/subscriber/{subscriberId}/{operationName}`)
- **`SubscriptionResource`**: Subscription management endpoints
- **`ResellerResource`**: Affiliate/reseller authentication and operations
- **`WhatsAppSubscriberResource`**: WhatsApp integration endpoints
- **`ApplicationResource`**: Application health and status checks

#### Security Components

- **`SecurityFilter`**: Main authentication filter implementing ContainerRequestFilter
- **`AuthFilter`**: Interface defining authentication schemes (Basic, Bearer)
- **`XSSSecurityFilter`**: Cross-site scripting protection filter
- **`SessionClearingFilter`**: Session cleanup and management

#### Utilities

- **`RestConverter`**: Converts between REST requests/responses and DelegateContext/Response
- **`Base64FileHandler`**: Handles file encoding/decoding for upload/download operations
- **`RestUtil`**: Common REST utilities and helper methods

## Implementation Details

### JAX-RS Application Configuration

The REST application is configured as an OSGi component using the JAX-RS whiteboard pattern:

```java
@Component(
    property = {
        JaxrsWhiteboardConstants.JAX_RS_APPLICATION_BASE + "=/rest-services",
        JaxrsWhiteboardConstants.JAX_RS_NAME + "=RestServices",
        JaxrsWhiteboardConstants.JAX_RS_MEDIA_TYPE + "=application/xml," + 
            "application/json, " + "application/x-www-form-urlencoded," + 
            MediaType.MULTIPART_FORM_DATA
    },
    service = Application.class
)
public class RestApplication extends Application {
    
    public Set<Object> getSingletons() {
        Set<Object> singletons = new HashSet<Object>();
        singletons.add(new SecurityFilter());
        singletons.add(new SubscriberResource(this._restLocalService));
        singletons.add(new GenericResource(this._restLocalService));
        // ... other resources
        return singletons;
    }
}
```

### REST Endpoint Implementation Pattern

All REST resources follow a consistent pattern for endpoint implementation:

```java
@Path("/subscriber")
@Produces({"application/xml", "application/json"})
@Consumes({"multipart/form-data", "application/xml", "application/json", "application/x-www-form-urlencoded"})
public class SubscriberResource extends RestResource {
    
    @GET
    @Path("{subscriberId}/{operationName}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response querySubscriberInfo(
            @PathParam("subscriberId") String subscriberId,
            @PathParam("operationName") String operationName, 
            @Context UriInfo ui) {
        
        MultivaluedMap<String, String> queryParams = ui.getQueryParameters();
        queryParams.add("subscriberId", subscriberId);
        RestResponse restResponse = this.getRestLocalService().get(operationName, queryParams);
        return restResponse.createResponse(false);
    }
}
```

### Request Processing Flow

The RestImpl class acts as a bridge between REST endpoints and the DelegateHandler:

```java
@Override
public RestResponse get(String operationName, MultivaluedMap<String, String> queryParams) {
    DelegateResponse delegateResponse = new DelegateResponse();
    try {
        DelegateContext context = RestConverter.convertRequestToDelegateContext(operationName, queryParams);
        delegateResponse = _delegateHandlerService.process(context);
    } catch (AlepoCustomException ae) {
        delegateResponse.setStatus(ae);
    }
    return RestConverter.createRestResponse(delegateResponse);
}
```

### Authentication and Security

Security is enforced through a filter chain:

```java
public class SecurityFilter implements ContainerRequestFilter {
    
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        final MultivaluedMap<String, String> headers = requestContext.getHeaders();
        final List<String> authorization = headers.get(AuthConstants.AUTHORIZATION_PROPERTY);
        
        if (authorization == null || authorization.isEmpty()) {
            requestContext.abortWith(AuthFilter.getAuthError(BasicErrorCodes.KEY_AUTHENTICATION_FAILURE));
            return;
        }
    }
}
```

### Error Handling

Global exception handling through JAX-RS ExceptionMapper:

```java
public class CustomExceptionMapper implements ExceptionMapper<Throwable> {
    
    @Override
    public Response toResponse(Throwable arg0) {
        logger_.error(" Error occurred while calling rest api " + arg0.getMessage());
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(StringPool.BLANK, 
                BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
        RestResponse restResponse = RestConverter.createRestResponse(delegateResponse);
        return restResponse.createResponse(true);
    }
}
```

### Response Creation

Standardized response creation with proper HTTP status codes:

```java
public Response createResponse(boolean withErrorCode) {
    if (successStatusCodes.contains(GetterUtil.getLong(getErrorCode(), -1))) {
        return httpResponse(200, withErrorCode);
    } else if (getErrorCode().equals(String.valueOf(StatusCodeUtil.getInstance()
            .getStatusCode(StringPool.BLANK, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE)))) {
        return httpResponseWithMessage(401);
    } else {
        return httpResponseWithMessage(400);
    }
}
```

## Usage Examples

### Basic GET Request

```bash
# Query subscriber information
curl -X GET \
  'http://localhost:8080/o/rest-services/subscriber/12345/getSubscriberInfo' \
  -H 'Authorization: Basic dXNlcjpwYXNzd29yZA==' \
  -H 'Accept: application/json'
```

### POST Request with Form Data

```bash
# Perform subscriber operation
curl -X POST \
  'http://localhost:8080/o/rest-services/subscriber/12345/updateBalance' \
  -H 'Authorization: Bearer your-token-here' \
  -H 'Content-Type: application/x-www-form-urlencoded' \
  -d 'amount=100.00&reason=topup'
```

### File Upload

```bash
# Upload document for subscriber
curl -X POST \
  'http://localhost:8080/o/rest-services/subscriber/12345/uploadDocument' \
  -H 'Authorization: Basic dXNlcjpwYXNzd29yZA==' \
  -F 'file=@/path/to/document.pdf'
```

### Generic Operation

```bash
# Execute generic operation
curl -X POST \
  'http://localhost:8080/o/rest-services/generic/addProduct' \
  -H 'Authorization: Basic dXNlcjpwYXNzd29yZA==' \
  -H 'Content-Type: application/json' \
  -d '{"productName":"Premium Plan","price":99.99}'
```

### Integration with Service Modules

The REST module delegates all business logic to the DelegateHandler service:

```java
// From RestImpl.java
@Reference
private DelegateHandlerService _delegateHandlerService;

// All operations are processed through the pipeline
delegateResponse = _delegateHandlerService.process(context);
```

## Dependencies

### Module-specific Dependencies

- **JAX-RS API**: RESTful web services specification
- **Jersey**: JAX-RS reference implementation with multipart support
- **Jackson**: JSON processing
- **Apache Commons**: Utilities for encoding/decoding

### Inter-module Dependencies

- **utils**: Common utilities and helper classes
- **administrator-api**: Core API definitions and interfaces
- **rest-util**: REST-specific utilities and constants
- **liferay-extension-api**: Custom Liferay extensions

### Liferay Services

- **Portal Utilities**: Request handling and upload processing
- **Service Context**: Thread-local service context management
- **User Management**: Authentication and authorization

## Configuration

### OSGi Configuration

The module supports OSGi configuration through `RESTConfiguration`:

```java
@ObjectClassDefinition(
    name = "REST API Configuration"
)
@Meta.OCD(
    id = "com.alepo.se.rest.api.config.RESTConfiguration"
)
public interface RESTConfiguration {
    // Configuration properties defined here
}
```

### Application Properties

- **Base Path**: `/rest-services`
- **Supported Media Types**: JSON, XML, form-urlencoded, multipart/form-data
- **Authentication**: Basic and Bearer token authentication
- **Version**: Configured through bundle headers

### Security Configuration

- Authentication required for all endpoints
- XSS protection enabled
- Session management for security context
- Role-based access control through Liferay integration

## Development & Deployment

### Building the Module

```bash
cd ase/
./gradlew :modules:rest-services:build
```

### Running Tests

```bash
cd ase/
./gradlew :modules:rest-services:test
```

### Deploying to Liferay

```bash
cd ase/
./gradlew :modules:rest-services:deploy
```

### Hot Deployment

The module supports hot deployment in development:

```bash
# Clean, build and deploy in one command
./gradlew :modules:rest-services:clean :modules:rest-services:build :modules:rest-services:deploy
```

### Code Quality Checks

```bash
# Run PMD static analysis
./gradlew :modules:rest-services:pmdMain

# Run Checkstyle
./gradlew :modules:rest-services:checkstyleMain

# Generate code coverage report
./gradlew :modules:rest-services:jacocoTestReport
```

## API Endpoints Reference

### Generic Resource
- `GET /generic/{operationName}` - Execute query operation
- `POST /generic/{operationName}` - Execute command operation
- `PUT /generic/{operationName}` - Update operation
- `DELETE /generic/{operationName}` - Delete operation

### Subscriber Resource
- `GET /subscriber/{subscriberId}/{operationName}` - Query subscriber data
- `POST /subscriber/{subscriberId}/{operationName}` - Perform subscriber operation
- `POST /subscriber/{subscriberId}/uploadDocument` - Upload subscriber document
- `POST /subscriber/{subscriberId}/downloadDocument` - Download subscriber document

### Application Resource
- `GET /crm` - Get application status
- `GET /application/crm` - Application health check

### Reseller Resource
- `POST /affiliate/authenticate` - Authenticate reseller

### Subscription Resource
- `POST /subscription` - Create new subscription
- `GET /subscription/{subscriptionId}` - Get subscription details

### WhatsApp Resource
- `POST /whatsapp` - WhatsApp subscriber operations

## Security Considerations

1. **Authentication**: All endpoints require authentication via Authorization header
2. **Input Validation**: XSS protection filter validates all input
3. **Session Management**: Sessions are cleared after request processing
4. **Error Handling**: Sensitive information is not exposed in error messages
5. **HTTPS**: Should be deployed with HTTPS in production
6. **Rate Limiting**: Consider implementing rate limiting for production use

## Troubleshooting

### Common Issues

1. **401 Unauthorized**
   - Check Authorization header format
   - Verify credentials are correct
   - Ensure user has necessary permissions

2. **400 Bad Request**
   - Verify operation name exists in pipeline
   - Check request payload format
   - Validate required parameters

3. **500 Internal Server Error**
   - Check server logs for detailed error
   - Verify DelegateHandler service is available
   - Check database connectivity

### Debug Tips

1. Enable debug logging:
   ```properties
   log4j.logger.com.alepo.se.rest.api=DEBUG
   ```

2. Check OSGi service status:
   ```
   g! scr:list | grep RestServices
   ```

3. Verify JAX-RS application registration:
   ```
   g! jaxrs:list
   ```

## Extension Guidelines

### Adding New Resources

1. Create new resource class extending `RestResource`
2. Define JAX-RS annotations (@Path, @GET, @POST, etc.)
3. Implement endpoint methods delegating to RestService
4. Register resource in RestApplication.getSingletons()

### Adding New Operations

1. Define operation in pipeline configuration
2. Create corresponding processor in service module
3. Access via appropriate REST endpoint

### Custom Security Filters

1. Implement `ContainerRequestFilter` or `ContainerResponseFilter`
2. Add to filter chain in RestApplication
3. Maintain filter ordering for proper security

## Version History

- **12.3.3** - Current version with full REST API support
- Bundle Symbolic Name: `com.alepo.se.rest.api`
- Bundle Name: `Alepo Rest Services`