# Admin Config Web Fragment Module

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-orange.svg)
![OSGi](https://img.shields.io/badge/OSGi-Fragment-green.svg)
![Version](https://img.shields.io/badge/Version-12.3.1-brightgreen.svg)

A Liferay OSGi fragment bundle that extends the Configuration Admin Web module to provide enhanced configuration management capabilities for the Alepo Service Enabler (ASE) platform.

## Module Overview

The `admin-config-web-fragement` module is a specialized OSGi fragment bundle that attaches to Liferay's Configuration Admin Web module (`com.liferay.configuration.admin.web`). As a fragment bundle, it extends the host bundle's functionality and exports internal Liferay packages for use by other ASE modules.

This module serves as a bridge between ASE's custom configuration management requirements and Liferay's built-in configuration framework, enabling seamless integration of ASE-specific configuration features within the Liferay portal environment.

### Purpose and Problem Solved

- **Access to Internal APIs**: Provides controlled access to Liferay's internal configuration management APIs that are not normally exposed
- **Configuration UI Extension**: Enables customization of Liferay's configuration administration interface
- **Multi-tenant Support**: Facilitates configuration management in ASE's multi-tenant architecture
- **Framework Integration**: Acts as an adapter layer between ASE and Liferay's OSGi configuration admin service

## Module Features

- **OSGi Fragment Architecture**: Leverages OSGi fragment pattern to extend host bundle capabilities
- **Internal API Export**: Exposes Liferay's internal configuration packages for ASE modules
- **Transparent Integration**: Works at the framework level without requiring explicit imports
- **Version Compatibility**: Maintains compatibility with Liferay 7.4.2 configuration framework

## Architecture & Components

### Fragment Bundle Configuration

The module is configured through the `bnd.bnd` file:

```properties
Bundle-Name: Alepo Admin Config Web Fragement
Bundle-SymbolicName: com.alepo.se.admin.config.web.fragement
Bundle-Version: 12.3.1
Fragment-Host: com.liferay.configuration.admin.web;bundle-version="5.0.9"
Liferay-Portal-Bundle-Version: 7.4.1
```

### Exported Packages

The fragment exports the following internal Liferay packages:

```properties
Export-Package:\
    com.liferay.configuration.admin.web.internal.display.context,\
    com.liferay.configuration.admin.web.internal.model,\
    com.liferay.configuration.admin.web.internal.portlet.action,\
    com.liferay.configuration.admin.web.internal.util
```

These packages provide access to:
- **Display Context**: Configuration UI display context management
- **Model**: Configuration model representations
- **Portlet Actions**: Configuration management actions and handlers
- **Utilities**: Helper utilities for configuration operations

### Module Structure

```
admin-config-web-fragement/
├── bnd.bnd                 # OSGi bundle configuration
├── build.gradle            # Gradle build configuration
└── src/
    └── main/
        └── resources/
            └── .gitkeep    # Placeholder for resources
```

## Implementation Details

### Fragment Bundle Behavior

As an OSGi fragment bundle, this module:

1. **Shares Classloader**: Uses the host bundle's classloader rather than having its own
2. **Runtime Attachment**: Attaches to the host bundle at runtime
3. **Package Export**: Can export packages from the host bundle that were originally private
4. **No Active Code**: Contains no executable code; serves purely as a configuration extension

### Integration with ASE Architecture

The module is included in both ASE product configurations:

- **CRM Product**: Listed in `CRM.module` as a required module
- **AAA-EMS Product**: Listed in `AAAEMS.module` as a required module

This indicates its role as a core infrastructure component for configuration management across all ASE products.

## Usage Examples

While this fragment bundle doesn't contain executable code, it enables other ASE modules to access Liferay's internal configuration APIs. Here's how other modules might use the exported packages:

### Accessing Configuration Models

```java
// Example usage in other ASE modules (hypothetical)
import com.liferay.configuration.admin.web.internal.model.ConfigurationModel;
import com.liferay.configuration.admin.web.internal.util.ConfigurationModelRetriever;

// Access configuration models through the exported APIs
ConfigurationModelRetriever retriever = getConfigurationModelRetriever();
ConfigurationModel model = retriever.getConfigurationModel(configurationPid);
```

### Configuration Display Context

```java
// Example usage for configuration UI customization (hypothetical)
import com.liferay.configuration.admin.web.internal.display.context.ConfigurationScopeDisplayContext;

// Customize configuration display based on scope
ConfigurationScopeDisplayContext displayContext = new ConfigurationScopeDisplayContext(request);
```

## Dependencies

### OSGi Dependencies

- **Fragment Host**: `com.liferay.configuration.admin.web` (version 5.0.9)
- **Liferay Portal**: Version 7.4.1 or compatible

### Module Dependencies

This module is a dependency for:
- All ASE modules requiring access to Liferay's internal configuration APIs
- Configuration management extensions in ASE
- Multi-tenant configuration features

## Configuration

As a fragment bundle, this module requires no additional configuration. It automatically attaches to its host bundle when deployed to the OSGi container.

### Deployment Requirements

- Liferay 7.4.2 DXP/CE installation
- OSGi container with fragment support
- Host bundle `com.liferay.configuration.admin.web` must be present

## Development & Deployment

### Building the Module

```bash
cd ase/
./gradlew :modules:admin-config-web-fragement:build
```

### Deploying the Module

```bash
cd ase/
./gradlew :modules:admin-config-web-fragement:deploy
```

### Verifying Deployment

Check the module status in Liferay's Gogo shell:

```
g! lb | grep admin-config
```

The fragment should appear as "Resolved" and attached to its host bundle.

## Technical Considerations

### Fragment vs. Bundle

This module uses the fragment pattern because:
- It needs to access private/internal packages from Liferay
- It doesn't require its own classloader or lifecycle
- It serves as a pure API bridge without implementation logic

### Version Compatibility

- **Liferay Compatibility**: Tested with Liferay 7.4.2
- **Host Bundle Version**: Locked to version 5.0.9 for stability
- **ASE Version**: Aligned with ASE 12.3.x release line

### Known Issues

- Module name contains a typo ("fragement" instead of "fragment") which is preserved for backward compatibility
- Empty implementation awaiting future customizations

## Future Enhancements

This fragment bundle provides the foundation for:
- Custom configuration UI components
- Enhanced configuration validation
- Multi-tenant configuration isolation
- Configuration migration utilities
- Automated configuration management

## Related Modules

- **administrator**: Contains SystemConfigurations entity for ASE configuration storage
- **config-management**: Provides configuration management services
- **automation**: May use exported APIs for automated configuration setup

## Support and Maintenance

This module is maintained as part of the ASE platform. For issues or enhancements:
- Follow ASE development guidelines
- Ensure compatibility with Liferay updates
- Test with both CRM and AAA-EMS products
- Maintain backward compatibility due to the module name typo