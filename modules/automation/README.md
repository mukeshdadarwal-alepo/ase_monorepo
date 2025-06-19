# Automation Module

![Java](https://img.shields.io/badge/java-11-orange.svg)
![Liferay](https://img.shields.io/badge/liferay-7.4.2-blue.svg)

## Module Overview

The Automation module (`com.alepo.se.automation`) provides automated OpenID Connect Single Sign-On (SSO) configuration capabilities for the Alepo Service Enabler platform. This module eliminates the need for manual SSO configuration by automatically creating, updating, and managing OpenID Connect provider configurations during application startup and runtime operations.

The module serves as a critical infrastructure component that enables seamless SSO integration across different deployment environments, supporting multi-tenant deployments with company-specific configurations and providing standardized SSO setup procedures.

## Module Features

### Core Capabilities
- **Automated SSO Configuration**: Automatically configures OpenID Connect providers during application startup
- **Multi-Provider Support**: Supports Keycloak, Okta, and generic OpenID Connect providers
- **Multi-Tenant Awareness**: Company-specific SSO configurations for multi-tenant deployments
- **Dynamic Realm Management**: Automatic realm-based URL generation for Keycloak deployments
- **Configuration Lifecycle Management**: Create, update, and delete SSO configurations programmatically
- **Property-Driven Configuration**: SSO behavior controlled through portal properties

### Supported SSO Providers
- **Keycloak**: Full endpoint configuration with realm-based URL generation
- **Okta**: OAuth2 v1 endpoint configuration
- **Generic OpenID Connect**: Configurable through discovery endpoints

### Key Workflows
1. **Application Startup**: Automatic SSO configuration based on portal properties
2. **Company-Specific Configuration**: Per-tenant SSO setup for multi-tenant environments
3. **Configuration Updates**: Dynamic reconfiguration without application restart
4. **Configuration Cleanup**: Automatic removal of SSO configurations when disabled

## Architecture & Components

### Module Architecture
```
automation/
├── OpenIDConfigAction.java     # System-wide lifecycle configuration
└── OpenIdConfigHelper.java     # Company-specific configuration utility
```

### Key Components

#### OpenIDConfigAction
**Purpose**: System-wide OpenID Connect configuration management during application lifecycle events

**Responsibilities**:
- Responds to `application.startup.events` with service ranking 10
- Reads SSO configuration from portal properties
- Creates or deletes system-wide OpenID Connect provider configurations
- Supports multiple provider types (Keycloak, Okta)

#### OpenIdConfigHelper  
**Purpose**: Company-scoped OpenID Connect configuration management for multi-tenant deployments

**Responsibilities**:
- Manages company-specific SSO configurations
- Generates realm-based URLs for Keycloak integration
- Provides company-scoped configuration lifecycle management
- Supports dynamic realm configuration based on company web ID

### Data Flow
1. **Configuration Source**: Portal properties (`portal-ext.properties`)
2. **Processing Layer**: OSGi Configuration Admin and Liferay Configuration API
3. **Target**: Liferay OpenID Connect Provider Configuration
4. **Scope**: System-wide or company-specific configurations

## Implementation Details

### File Structure and Responsibilities

#### OpenIDConfigAction.java (`/src/main/java/com/alepo/se/automation/api/`)
**Core Functionality**:
- **Lifecycle Management**: Implements `LifecycleAction` for startup event processing
- **Configuration Creation**: System-wide OpenID Connect provider setup
- **Property Validation**: Validates required SSO configuration properties
- **Provider-Specific Endpoints**: Configures endpoints based on provider type

**Key Methods**:
```java
public void processLifecycleEvent(LifecycleEvent lifecycleEvent)
public void createOpenIDConnectConfiguration()
public void deleteOpenIDConnectConfiguration()
public Dictionary<String, Object> getConfigurationDictionary()
```

#### OpenIdConfigHelper.java (`/src/main/java/com/alepo/se/automation/api/`)
**Core Functionality**:
- **Company-Scoped Configuration**: Per-company SSO configuration management
- **Realm-Based URL Generation**: Dynamic URL construction for multi-tenant Keycloak
- **Configuration Scope Management**: Company-specific configuration context handling

**Key Methods**:
```java
public void createOpenIDConnectConfiguration(Company company, String secret)
public void deleteOpenIDConnectConfiguration(Company company)
public Dictionary<String, Object> getConfigurationDictionary(Company company, String secret)
```

### Key Integration Points

#### OSGi Configuration Admin Integration
```java
@Reference
private ConfigurationAdmin _configurationAdmin;

Configuration configuration = _configurationAdmin.createFactoryConfiguration(factoryPid, StringPool.QUESTION);
```

#### Liferay Configuration Model Integration
```java
@Reference(target = "(!(filter.visibility=*))")
private ConfigurationModelRetriever _configurationModelRetriever;

Map<String, ConfigurationModel> configurationModels = _configurationModelRetriever.getConfigurationModels(
    languageId, configurationScopeDisplayContext.getScope(), configurationScopeDisplayContext.getScopePK());
```

## Usage Examples

### Configuration Properties Setup
Configure the following properties in `portal-ext.properties`:

```properties
# Enable/disable SSO automation
alepo.sso.enabled=true

# Provider configuration
alepo.sso.provider=keycloak
alepo.sso.providerName=Keycloak SSO
alepo.sso.issuerURL=https://keycloak.example.com/auth/realms/alepo
alepo.sso.openIdConnectClientId=alepo-client
alepo.sso.openIdConnectClientSecret=your-client-secret
```

### System-Wide Configuration Usage
The `OpenIDConfigAction` automatically processes during application startup:

```java
@Component(immediate = true, 
    property = {"key=application.startup.events", "service.ranking:Integer=10"}, 
    service = LifecycleAction.class)
public class OpenIDConfigAction implements LifecycleAction {
    
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
        if (GetterUtil.getBoolean(PropsUtil.get("alepo.sso.enabled"), false)) {
            createOpenIDConnectConfiguration();
        } else {
            deleteOpenIDConnectConfiguration();
        }
    }
}
```

### Company-Specific Configuration Usage
For multi-tenant deployments using `OpenIdConfigHelper`:

```java
@Reference
private OpenIdConfigHelper openIdConfigHelper;

// Create company-specific SSO configuration
Company company = CompanyLocalServiceUtil.getCompany(companyId);
String clientSecret = "company-specific-secret";
openIdConfigHelper.createOpenIDConnectConfiguration(company, clientSecret);
```

### Provider-Specific Endpoint Configuration

#### Keycloak Configuration
```java
if (PROVIDER_KEYCLOAK.equals(provider.toLowerCase())) {
    dictionary.put("authorizationEndPoint", issuerURL + "/protocol/openid-connect/auth");
    dictionary.put("jwksURI", issuerURL + "/protocol/openid-connect/certs");
    dictionary.put("tokenEndPoint", issuerURL + "/protocol/openid-connect/token");
    dictionary.put("userInfoEndPoint", issuerURL + "/protocol/openid-connect/userinfo");
    dictionary.put("discoveryEndPoint", "");
}
```

#### Okta Configuration
```java
else if (PROVIDER_OKTA.equals(provider.toLowerCase())) {
    dictionary.put("authorizationEndPoint", issuerURL + "/oauth2/v1/authorize");
    dictionary.put("jwksURI", issuerURL + "/oauth2/v1/keys");
    dictionary.put("tokenEndPoint", issuerURL + "/oauth2/v1/token");
    dictionary.put("userInfoEndPoint", issuerURL + "/oauth2/v1/userinfo");
    dictionary.put("discoveryEndPoint", issuerURL + "/.well-known/openid-configuration");
}
```

### Realm-Based URL Generation (Keycloak)
```java
String realm = company.getWebId().toLowerCase();
String issuerURL = (realm.equalsIgnoreCase("localhost"))
    ? (GetterUtil.getString(PropsUtil.get("alepo.sso.issuerURL"), StringPool.BLANK))
    : GetterUtil.getString(PropsUtil.get("alepo.sso.issuerURL"), StringPool.BLANK).replace("alepo", realm);
```

## Dependencies

### Core Dependencies
- **Liferay Portal API**: Core portal functionality and services
- **Liferay OpenID Connect API**: SSO integration capabilities
- **Liferay Configuration Admin**: OSGi configuration management
- **Nimbus OAuth2 OIDC SDK v6.16.2**: OAuth2/OpenID Connect protocol implementation

### OSGi Dependencies
```java
@Reference(target = "(!(filter.visibility=*))")
private ConfigurationModelRetriever _configurationModelRetriever;

@Reference
private ConfigurationAdmin _configurationAdmin;
```

### Inter-Module Dependencies
- **Portal Services**: Company and locale management
- **Configuration Services**: OSGi configuration administration
- **Liferay SSO Framework**: OpenID Connect provider configuration

## Configuration

### Required Portal Properties
Configure these properties in `portal-ext.properties`:

```properties
# SSO Control
alepo.sso.enabled=true|false

# Provider Information
alepo.sso.provider=keycloak|okta
alepo.sso.providerName=Display Name for SSO Provider
alepo.sso.issuerURL=https://your-sso-provider.com/realm
alepo.sso.openIdConnectClientId=your-client-id
alepo.sso.openIdConnectClientSecret=your-client-secret
```

### OpenID Connect Configuration Parameters
The module configures the following OpenID Connect parameters:

```java
dictionary.put("scopes", "openid email profile");
dictionary.put("subjectTypes", new String[]{"public"});
dictionary.put("tokenConnectionTimeout", 1000);
dictionary.put("idTokenSigningAlgValues", new String[]{"RS256"});
dictionary.put("discoveryEndPointCacheInMillis", 360000);
```

### Multi-Tenant Configuration
For company-specific configurations, the module:
- Uses company web ID as the realm identifier
- Generates realm-specific URLs for Keycloak
- Applies company-scoped configuration context
- Supports per-company client secrets

### Environment-Specific Settings
- **Development**: Use `localhost` realm for local testing
- **Production**: Automatic realm substitution based on company web ID
- **Multi-Tenant**: Dynamic realm-based URL generation

## Development & Deployment

### Build and Deploy
```bash
cd ase/
./gradlew :modules:automation:build
./gradlew :modules:automation:deploy
```

### OSGi Bundle Information
- **Bundle Name**: Alepo Configuration Automation
- **Bundle Symbolic Name**: com.alepo.se.automation  
- **Bundle Version**: 12.3.1
- **Export Package**: com.alepo.se.automation.api

### Logging and Monitoring
The module provides comprehensive logging at multiple levels:

```java
_logger.info("'alepo.sso.enabled' is set to be true, will configure openID connect configuration !");
_logger.error("Please check the following configuration properties in portal-ext.properties");
_logger.trace("Created new configuration : " + configuration);
```

### Integration Testing
Test SSO configuration by:
1. Setting required portal properties
2. Restarting the application server
3. Verifying configuration creation in Liferay admin console
4. Testing SSO authentication flow

### Troubleshooting
Common issues and solutions:
- **Missing Properties**: Check portal-ext.properties for all required SSO properties
- **Configuration Not Created**: Verify OSGi bundle activation and service registration
- **Multi-Tenant Issues**: Ensure company web ID matches expected realm configuration
- **Provider-Specific Problems**: Verify endpoint URLs match provider documentation

## Security Considerations

### Client Secret Management
- Client secrets are handled securely without logging sensitive values
- Company-specific secrets supported for multi-tenant deployments
- Configuration properties should be secured in production environments

### OAuth2 Scopes
The module requests standard OpenID Connect scopes:
```java
dictionary.put("scopes", "openid email profile");
```

### Token Management
- Configurable token connection timeout (1000ms default)
- RS256 signing algorithm for ID tokens
- Discovery endpoint caching for performance (360000ms default)

## API Documentation

Detailed API documentation is available in the generated JavaDocs at:
- `/docs/javadoc/index.html` - Complete module API documentation
- Focus on `OpenIDConfigAction` and `OpenIdConfigHelper` classes for primary interfaces

The module provides a clean API for automated SSO configuration management, supporting both system-wide and company-specific use cases with comprehensive error handling and logging capabilities.