# Administrator Web Module

![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

Web module providing comprehensive administrative portlets and user interfaces for the Alepo Service Enabler platform.

**Module Type:** Web Layer

## Module Overview

The administrator-web module serves as the primary administrative interface for the Alepo Service Enabler (ASE) platform. It provides a comprehensive suite of portlets that enable system administrators to manage configurations, monitor system health, track audit trails, and control various aspects of the multi-tenant telecom service enablement platform.

This module implements the presentation layer for administrative functions, integrating seamlessly with the administrator-api service layer to provide:
- System-wide configuration management with role-based access control
- Real-time audit trail tracking and comparison capabilities
- Pipeline workflow visualization and management
- Multi-tenant administration and monitoring
- License and version management
- Custom field definitions for extensibility

The module leverages Liferay's portlet architecture while adding custom tag libraries and UI components specifically designed for telecom operations management.

## Module Features

- **System Configuration Management**
  - Hierarchical configuration groups with subsystem categorization
  - Dynamic menu visibility controls (AAA, OCS, PCRF)
  - Batch configuration updates
  - Configuration cloning and import/export capabilities

- **Audit Trail System**
  - Comprehensive operation tracking with before/after comparisons
  - Support for JSON and legacy data formats
  - Visual diff highlighting for configuration changes
  - Filterable audit history with date range selection

- **Pipeline Workflow Management**
  - Visual drag-and-drop workflow designer
  - Import/export pipeline definitions
  - Real-time pipeline testing capabilities
  - Code editor integration with syntax highlighting

- **Multi-Tenant Support**
  - Tenant-specific information display
  - Usage statistics and charting
  - Tenant isolation with company-based segregation

- **Server and License Management**
  - Server node configuration and monitoring
  - License validation and expiry tracking
  - Module version information display

- **Field-Level Security**
  - Role-based field visibility and editability
  - Dynamic permission configuration
  - Integration with Liferay's role system

- **Custom Fields Framework**
  - Dynamic field definition for entities
  - Flexible data type support
  - UI generation from field definitions

## Architecture & Components

### Module-Level Architecture

The administrator-web module follows a layered architecture pattern:

```
┌─────────────────────────────────────────────────┐
│           JSP Views (Presentation)              │
├─────────────────────────────────────────────────┤
│         Portlet Classes (Controller)            │
├─────────────────────────────────────────────────┤
│        Custom Tag Libraries (UI Layer)          │
├─────────────────────────────────────────────────┤
│    Administrator API (Service Integration)      │
└─────────────────────────────────────────────────┘
```

### Key Classes and Responsibilities

#### Portlet Classes

- **GenericPortlet** - Base class providing common functionality for all administrative portlets
  - Standardized action processing with JSON responses
  - Automatic audit trail integration
  - Exception handling framework
  - Bulk operation support

- **SystemConfigurationPortlet** - Manages system-wide configuration settings
  - CRUD operations for configuration entries
  - Special handling for menu visibility settings
  - Batch update capabilities

- **PipelineWorkflowPortlet** - Visual workflow management interface
  - Pipeline import/export functionality
  - Drag-and-drop workflow designer integration
  - Pipeline testing and validation

- **AuditTrailPortlet** - Comprehensive audit logging viewer
  - Historical change tracking
  - Side-by-side comparison views
  - Operation type categorization

- **VersionInfoPortlet** - Module version information display
  - OSGi bundle version extraction
  - Git commit information display
  - Build timestamp tracking

### Data Flow Pattern

1. **User Interaction** → JSP form submission or AJAX request
2. **Portlet Processing** → Action/Resource methods handle requests
3. **Service Integration** → Delegate to administrator-api services
4. **Response Generation** → JSON response or JSP rendering
5. **UI Update** → DataTable refresh or form feedback

## Frontend Components

### JSP Structure

The module organizes JSPs by functional area:

```
/webapp/
├── account_history/          # Operations history views
├── administration/          # General admin functions
├── audittrail/             # Audit trail management
├── customfields/           # Dynamic field configuration
├── fieldpermission/        # Role-based permissions
├── groupedconfiguration/   # Grouped config management
├── systemconfiguration/    # System settings
├── workflow/               # Pipeline workflow designer
└── init.jsp               # Common initialization
```

### Portlet Configurations

Each portlet is configured with:
- Display name and category placement
- View/Config template paths
- Security role references
- Instance settings (all non-instanceable)

Example from portlet.xml:
```xml
<portlet>
    <portlet-name>systemconfiguration</portlet-name>
    <display-name>System Configuration</display-name>
    <portlet-class>com.alepo.se.administrator.web.portlet.SystemConfigurationPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/systemconfiguration/systemconfiguration_list.jsp</value>
    </init-param>
    <init-param>
        <name>config-template</name>
        <value>/fieldpermission/fieldpermission_list.jsp</value>
    </init-param>
    <!-- Security roles -->
</portlet>
```

### JavaScript Components

- **tagsinput.js** - Enhanced tag input functionality
- **Workflow-specific scripts:**
  - codemirror.js - Syntax highlighting editor
  - dynotable.js - Dynamic table generation
  - jquery.pageslide.js - Sliding panel UI

### Custom Tag Libraries

- **alepo-core** - Form controls with role-based visibility
- **alepo-datatable** - Advanced data grid with search/sort/filter
- **customfields** - Dynamic field rendering

## Portlet Configuration

### Permission Model

All portlets implement role-based access with:
- Field-level visibility control
- Operation-level permissions
- Integration with Liferay roles (administrator, power-user, user, guest)

### Initialization Parameters

Common parameters across portlets:
- `view-template` - Main view JSP path
- `config-template` - Configuration JSP (usually field permissions)
- `add-process-action-success-action` - Success handling flag

## API Documentation

### Portlet Actions

#### SystemConfigurationPortlet

```java
// Clone configuration action
public void cloneConfig(ActionRequest actionRequest, ActionResponse actionResponse) {
    String configGroup = ParamUtil.getString(actionRequest, "configGroup");
    String currentConfigKey = ParamUtil.getString(actionRequest, "configKey");
    String newConfigKey = ParamUtil.getString(actionRequest, "newConfigKey");
    // Implementation details...
}
```

#### Resource Serving

All portlets support AJAX operations through resource serving:

```java
@Override
public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) {
    String mode = ParamUtil.getString(resourceRequest, "MODE", "");
    
    if ("loadPipeline".equals(mode)) {
        // Handle pipeline loading
    } else if ("testPipeline".equals(mode)) {
        // Handle pipeline testing
    }
    // Generic DataTable processing...
}
```

### Request/Response Patterns

Standard AJAX response format:
```json
{
    "statusCode": 0,
    "statusText": "Operation successful",
    "statusKey": "SUCCESS",
    "values": {
        "configKey": "NEW_CONFIG_001",
        "configValue": "value"
    }
}
```

## Implementation Details

### GenericPortlet Base Class

The foundation for all administrative portlets, providing:

```java
public abstract class GenericPortlet extends MVCPortlet {
    
    @Override
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) {
        // 1. Extract common parameters
        // 2. Create DelegateContext
        // 3. Process through DelegateHandler
        // 4. Generate ActionResponseClass
        // 5. Handle audit trail
        // 6. Return JSON response
    }
    
    protected abstract DelegateResponse processSpecific(
        DelegateContext delegateContext, 
        ActionRequest actionRequest
    ) throws Exception;
}
```

### DataTable Integration

The alepo-datatable taglib provides comprehensive data grid functionality:

```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableSystemConfiguration"
    entityClass="<%=SystemConfigurations.class.getName()%>"
    datatableColumns="configGroup,configKey,configValue,disabled"
    searchColumns="configGroup,configKey,[s]disabled"
    queryId="systemConfiguration.list"
    languageKeyPrefix="SYSTEM_CONFIGURATION"
    addVisible="true"
    deleteVisible="false">
    
    <fnrender columnIndex="3">
        return data == '1' ? 'Disabled' : 'Enabled';
    </fnrender>
</alepo-datatable:datatable>
```

### Role-Based Field Control

Field permissions are implemented through database configuration:

```java
// From init.jsp
RoleBasedAccessclass roleBasedAccessclass = new RoleBasedAccessclass(
    entityClass,
    viewName,
    portletFieldMap
);

// Usage in JSP
<alepo-core:input 
    name="configKey" 
    value="<%=configKey%>" 
    class="<%=getRequiredClass('configKey')%>"
    <%=getReadonly('configKey')%> />
```

### Audit Trail Implementation

```java
// From AuditTrailPortlet
private List<List<AuditTrailDetailVO>> processJsonData(String jsonData) {
    ObjectMapper mapper = new ObjectMapper();
    Map<String, Object> dataMap = mapper.readValue(jsonData, Map.class);
    
    List<AuditTrailDetailVO> details = new ArrayList<>();
    for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
        AuditTrailDetailVO detail = new AuditTrailDetailVO();
        detail.setColumnDisplayName(entry.getKey());
        detail.setColumnValue(String.valueOf(entry.getValue()));
        details.add(detail);
    }
    return Collections.singletonList(details);
}
```

## User Interface & Workflows

### Common UI Patterns

1. **List → Detail Navigation**
   - DataTable listing with search/filter
   - Click to open modal popup for edit
   - AJAX save with automatic table refresh

2. **Bulk Operations**
   - Multi-select checkboxes in DataTable
   - Batch action buttons
   - Progress indication for long operations

3. **Form Validation**
   - Client-side validation with jQuery Validator
   - Server-side validation with meaningful error messages
   - Field-level error display

4. **Modal Dialogs**
   ```javascript
   modalPopup('Update Configuration', editURL, 650, 560, 'configPopup');
   ```

### Workflow Designer Interface

The pipeline workflow portlet provides a visual designer:
- Drag-and-drop processor components
- Connection lines between processors
- Property panels for configuration
- Import/export functionality

### Responsive Design

All portlets use Bootstrap-based responsive layouts:
- Fluid grids for different screen sizes
- Collapsible sections for mobile
- Touch-friendly controls

## Usage Examples

### Adding a New Configuration

```java
// From SystemConfigurationPortlet
DelegateContext delegateContext = new DelegateContext();
delegateContext.setValue("SystemConfigurations", systemConfiguration);
delegateContext.setValue("operation", "add");
delegateContext.setOperationCode("addConfiguration");

DelegateResponse response = DelegateHandler.getInstance().process(delegateContext);
```

### Viewing Audit Trail

```jsp
<!-- From audittrail_list.jsp -->
<portlet:renderURL var="viewAuditTrailURL">
    <portlet:param name="mvcPath" value="/audittrail/audittrail_view.jsp"/>
    <portlet:param name="entityId" value="<%=String.valueOf(entityId)%>"/>
    <portlet:param name="entityClass" value="<%=entityClass%>"/>
</portlet:renderURL>
```

### Configuring Field Permissions

```jsp
<!-- Field permission configuration -->
<alepo-datatable:datatable 
    tableIdentifier="oTableFieldPermission"
    entityClass="<%=PortletFieldsPermission.class.getName()%>"
    datatableColumns="portletFieldId,roleName,fieldPermission"
    addVisible="false"
    deleteVisible="false">
</alepo-datatable:datatable>
```

### Pipeline Workflow Testing

```javascript
// From workflow JavaScript
function testPipeline() {
    var pipelineData = getPipelineConfiguration();
    makeAjaxCall('<%=testPipelineURL%>', {
        pipelineData: JSON.stringify(pipelineData)
    }, function(response) {
        showTestResults(response);
    });
}
```

## Dependencies

### Module Dependencies
- **administrator-api** - Service layer for administrative operations
- **utils** - Common utility functions

### Liferay Dependencies
- **com.liferay.portal:release.portal.api** - Core Liferay APIs
- **javax.portlet:portlet-api** - Portlet 3.0 specification

### Third-Party Libraries
- **commons-lang:2.6** - String and object utilities
- **commons-io:2.8.0** - File and stream operations
- **org.json:20210307** - JSON parsing
- **gson:2.8.5** - Advanced JSON serialization
- **reflections:0.9.11** - Runtime class scanning
- **spring-context:5.2.10** - Dependency injection

### Frontend Libraries
- **jQuery** - DOM manipulation and AJAX
- **DataTables** - Advanced table plugin
- **Bootstrap** - Responsive UI framework
- **FontAwesome** - Icon library
- **CodeMirror** - Code editor (workflow module)

## Configuration

### Portlet Preferences

Configured through Liferay's standard preferences:
```xml
<portlet-preferences>
    <preference>
        <name>displayStyle</name>
        <value>list</value>
    </preference>
</portlet-preferences>
```

### System Configurations

Managed through SystemConfigurations entity:
- Menu visibility settings (AAA_TAB_VISIBLE, OCS_TAB_VISIBLE)
- Feature toggles
- System-wide parameters

### Field Permission Configuration

Database-driven configuration:
1. Add field entries to `PortletFieldsTable`
2. Configure role permissions in `PortletFieldsPermission`
3. Fields automatically respect permissions

### Environment Settings

No specific environment variables required. Configuration managed through:
- Liferay portal properties
- Database configurations
- OSGi configurations

## Development & Deployment

### Building the Module

```bash
cd ase/
./gradlew :modules:administrator-web:build
```

### Deploying to Liferay

```bash
cd ase/
./gradlew :modules:administrator-web:deploy
```

### Hot Deployment

The module supports hot deployment:
1. Build the module
2. Copy JAR to `$LIFERAY_HOME/deploy`
3. Liferay auto-deploys and activates

### Development Workflow

1. Make changes to JSPs or Java classes
2. Run build command
3. Deploy to running Liferay instance
4. Refresh browser to see changes

### Testing Considerations

- Test with different user roles for permission validation
- Verify audit trail entries for all operations
- Check responsive design on various devices
- Validate form submissions with edge cases
- Test bulk operations with large datasets

## Notes

- All portlets are non-instanceable (singleton per portal)
- Field permissions are cached per session for performance
- Audit trail uses optimistic locking for consistency
- DataTable server-side processing handles large datasets efficiently
- Custom taglibs provide consistent UI/UX across all portlets