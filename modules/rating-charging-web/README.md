# Rating & Charging Web Module

Web layer implementation for rating, charging, and tariff management in the Alepo Service Enabler platform

![Java](https://img.shields.io/badge/Java-11-blue)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-purple)

**Module Type**: Web Layer

## Module Overview

The Rating & Charging Web module provides a comprehensive web interface for managing telecommunications rating, charging, and tariff configurations. This module serves as the frontend layer for the rating and charging system, enabling operators to define and manage various pricing models, rate plans, chargeable events, and tariff policies through an intuitive user interface.

The module integrates closely with the rating-charging-api and rating-charging-service modules to provide a complete solution for telecom billing and charging operations. It supports complex rating scenarios including tiered tariffs, time-based rates, holiday policies, and closed user groups (CUG) with special charging rules.

## Module Features

- **Chargeable Event Management**: Define and configure events that trigger charging in the telecom network
- **Rate Plan Administration**: Create and manage comprehensive rate plans with various pricing models
- **Tiered Tariff Configuration**: Support for volume-based and time-based tiered pricing structures
- **Voice Rate Management**: Configure call rates with destination-based pricing
- **Holiday Policy Definition**: Special rating rules for public holidays and specific dates
- **CUG Management**: Closed User Group configuration with special charging arrangements
- **Bank Type Configuration**: Define different wallet/bank types for subscriber accounts
- **Session Monitoring**: View and track subscriber sessions and calls
- **AVP Utilities**: Attribute-Value Pair management for flexible charging rules
- **Rate Reference Table Import**: Bulk import and management of rate reference data
- **Lua Script Integration**: Dynamic charging logic through Lua scripting

## Architecture & Components

### Portlet Classes

#### ChargeableEventAction
- **Location**: `com.alepo.se.crm.rc.web.action.ChargeableEventAction`
- **Purpose**: Manages CRUD operations for chargeable events
- **Key Features**:
  - Event priority management
  - Lua script generation and deployment
  - Request type configuration
  - Integration with OCS clusters

#### AVPUtilAction
- **Location**: `com.alepo.se.crm.rc.web.action.AVPUtilAction`
- **Purpose**: Handles AVP (Attribute-Value Pair) utilities
- **Key Features**:
  - Entity column retrieval
  - Lua script management
  - Vendor attribute list handling

#### RateReferenceTableAction
- **Location**: `com.alepo.se.crm.rc.web.action.RateReferenceTableAction`
- **Purpose**: Manages rate reference table operations
- **Key Features**:
  - Bulk import functionality
  - Dynamic table creation
  - Custom query execution
  - Content rate management

#### RateReferenceTableImportHelper
- **Location**: `com.alepo.se.crm.rc.web.action.RateReferenceTableImportHelper`
- **Purpose**: Utility class for importing rate reference data
- **Key Features**:
  - CSV/Excel file processing
  - Data validation
  - Database table creation

### Generic Portlet Usage
Most portlets use `com.alepo.se.administrator.portlet.GenericPortlet` as the base class, providing:
- Standard CRUD operations
- Role-based access control
- Field permission management
- DataTable integration

## Frontend Components

### JSP Structure

#### List Views
- **chargeableevent_list.jsp**: DataTable view for chargeable events
- **rateplan_list.jsp**: Rate plan listing with clone functionality
- **tieredtariff_list.jsp**: Tiered tariff configuration display
- **voicerates_list.jsp**: Voice rate management interface
- **sessions_list.jsp**: Session monitoring dashboard

#### Form Views
- **chargeableevent_form.jsp**: Event configuration form
- **rateplan_form.jsp**: Rate plan creation/editing
- **tieredtariff_form.jsp**: Tier definition interface
- **cug_form.jsp**: CUG configuration form

#### Special Views
- **avplist_gen.jsp**: AVP list generator interface
- **expressionBuilder.jsp**: Expression builder for charging rules
- **ratereferencetable_import.jsp**: Import wizard for rate tables
- **changepriority_form.jsp**: Priority adjustment interface

### JavaScript Components

#### Module-Specific Scripts
- **chargeableevent.js.jsp**: Event management functions
- **ratePlan.js.jsp**: Rate plan operations
- **tieredTariffPolicy.js.jsp**: Tiered tariff logic
- **cug_helper.js**: CUG management utilities
- **bankHelper.js**: Bank type operations

#### Third-Party Libraries
- **CodeMirror**: Lua script editing with syntax highlighting
- **jQuery TreeView**: Hierarchical data display
- **Custom DataTable**: Enhanced table functionality

### CSS Styling
- **main.scss**: Primary stylesheet
- **codemirror.css**: Code editor styling
- **luastyle.css**: Lua syntax highlighting
- **neat.css**: CodeMirror theme

## Portlet Configuration

### Portlet Registry (portlet.xml)
The module defines 18 portlets organized under the "Rating-Charging" category:

1. **sessions**: Subscriber session monitoring
2. **sessioncalls**: Session/Call reporting
3. **plpmember**: PLP member management
4. **banktypes**: Bank type configuration
5. **chargeableevent**: Chargeable event management
6. **cug**: Closed User Group administration
7. **cugmember**: CUG member management
8. **avputil**: AVP utilities
9. **tieredtariff**: Tiered tariff configuration
10. **tieredtariffpolicy**: Tiered tariff policy management
11. **rateplan**: Rate plan administration
12. **rateplanperiod**: Rate plan period configuration
13. **ratereferencetable**: Rate reference table management
14. **voicerates**: Voice rate configuration
15. **voiceratenames**: Voice rate name management
16. **publicholidays**: Public holiday definition
17. **holidaypolicy**: Holiday policy configuration
18. **subscription**: Subscription management

### Display Configuration (liferay-display.xml)
All portlets are grouped under the "Rating-Charging" category for easy access in the Liferay portal.

## API Documentation

### Portlet Actions

#### ChargeableEventAction Methods

```java
@Override
public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
```
Handles specific actions: changepriority, processRequestType, updateRequestType, deleteEvent

```java
private ActionResponseClass changePriority(ActionRequest req, Class<?> entity)
```
Updates event priorities and regenerates Lua scripts

#### AVPUtilAction Methods

```java
@Override
public void processAction(ActionRequest req, ActionResponse res)
```
Processes AVP-related actions: getcolumnnames, getLuaScript

#### RateReferenceTableAction Methods

```java
@Override
public ActionResponseClass processCreate(ActionRequest req, Class<?> entity)
```
Creates rate reference tables and imports data

```java
@Override
public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse)
```
Handles AJAX requests for dynamic content

## Implementation Details

### ChargeableEventAction.java
This class extends GenericCRUDPortlet to provide specialized handling for chargeable events:

- **Priority Management**: Allows reordering of events to control processing sequence
- **Lua Script Generation**: Automatically generates and deploys Lua scripts to OCS clusters
- **Request Type Handling**: Manages different types of charging requests (GX, SOAP, RADIUS)
- **Dependency Validation**: Checks service option dependencies before deletion

### AVPUtilAction.java
Manages Attribute-Value Pairs used in charging rules:

- **Entity Column Discovery**: Dynamically retrieves available columns for different entities
- **Lua Script Access**: Provides interface to view and manage Lua configuration files
- **Vendor Attribute Support**: Handles vendor-specific attributes for charging

### RateReferenceTableAction.java
Handles bulk rate data management:

- **Dynamic Table Creation**: Creates custom tables for rate reference data
- **Import Processing**: Processes CSV/Excel files for bulk rate updates
- **Uniqueness Validation**: Ensures data integrity through composite key checks
- **Custom Query Support**: Allows execution of custom SQL for complex operations

### DataTable Integration
All list views use the alepo-datatable taglib providing:

- **Server-side Processing**: Efficient handling of large datasets
- **Search and Filter**: Column-specific search capabilities
- **Custom Rendering**: JavaScript-based cell formatting
- **Role-based Actions**: Permission-controlled add/edit/delete operations
- **Export Functionality**: Data export capabilities

### Role-Based Access Control
Implemented through init_RoleBasedAccess.jsp:

- **Field-level Permissions**: Control visibility and editability per field
- **Role Mapping**: Integration with Liferay role system
- **Dynamic UI Adjustment**: Fields show/hide based on user permissions
- **Mandatory Field Control**: Role-based requirement validation

## User Interface & Workflows

### Chargeable Event Management Workflow
1. **List View**: Display all configured events with filtering
2. **Add/Edit**: Configure event properties and Lua scripts
3. **Priority Adjustment**: Reorder events through dedicated interface
4. **Lua Deployment**: Automatic script generation and cluster deployment

### Rate Plan Configuration Workflow
1. **Rate Plan Creation**: Define basic plan properties
2. **Period Configuration**: Set up time-based rate periods
3. **Tariff Assignment**: Link tiered tariffs to plans
4. **Clone Functionality**: Duplicate existing plans for modification

### Rate Reference Table Import Workflow
1. **Table Selection**: Choose existing or create new reference table
2. **File Upload**: Upload CSV/Excel with rate data
3. **Validation**: System validates data format and constraints
4. **Import Processing**: Bulk insert with error handling
5. **Review**: View imported data through DataTable interface

### CUG Management Workflow
1. **CUG Definition**: Create closed user groups
2. **Member Assignment**: Add/remove members
3. **Rate Configuration**: Define special rates for group
4. **Policy Application**: Link to rate plans

## Usage Examples

### DataTable Configuration
```jsp
<alepo-datatable:datatable tableIdentifier="oTableChargeableEvent"	
    datatableColumns="checkbox,table.chargeableEvent.chargeableEventIndex,..."
    searchColumns="table.chargeableEvent.EventName"	
    queryId="chargeableevent.list" 	
    languageKeyPrefix="CHARGEABLEEVENT"
    entityClass="<%=ChargeableEvent.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hiddenColumnsIndex="1,3,6,7,10,11,12,16"
    deleteVisible="true"
    deleteCMD="deleteEvent">
    
    <fnrender columnIndex="2">
        return '<a href="javascript:;" onclick="createURL(' + row['chargeableEventIndex'] + ');">' + row['EventName'] + '</a>';
    </fnrender>
</alepo-datatable:datatable>
```

### Form Field with Role-Based Access
```jsp
<alepo-core:input 
    name="eventName" 
    value="<%=chargeableEvent.getEventName()%>"
    class="form-control required"
    maxlength="100" />
```

### JavaScript Integration
```javascript
function changePriority() {
    modalPopup(
        '<liferay-ui:message key="CHANGE_PRIORITY" />',
        '<%=changePriorityURL %>',
        '500',
        '300'
    );
}
```

## Dependencies

### Module Dependencies
- **rating-charging-api**: Entity definitions and service interfaces
- **administrator-api**: Base CRUD functionality and utilities
- **liferay-extension-api**: Custom taglib support
- **utils**: Common utilities and constants

### External Dependencies
- **commons-lang 2.6**: String and general utilities
- **org.json**: JSON processing
- **Liferay Portal API**: Portal services and utilities

### Frontend Libraries
- **jQuery 3.5.1**: DOM manipulation and AJAX
- **jQuery UI**: User interface components
- **CodeMirror**: Code editing functionality
- **jQuery TreeView**: Tree structure display

## Configuration

### Portlet Preferences
Each portlet supports standard Liferay preferences including:
- View permissions per role
- Configuration permissions
- Field-level access control

### System Configuration
- **Lua File Paths**: Configured through system properties
- **OCS Cluster Settings**: Managed via configuration portlet
- **Import File Limits**: Set through portal properties

### Language Support
Internationalization through Language.properties files supporting multiple locales.

## Development & Deployment

### Build Process
```bash
cd ase/
./gradlew :modules:rating-charging-web:build
```

### Deployment
```bash
cd ase/
./gradlew :modules:rating-charging-web:deploy
```

### Development Mode
- Enable developer mode for automatic JSP recompilation
- Use browser developer tools for JavaScript debugging
- Check server logs for backend issues

### Testing Considerations
- Test with different user roles for permission validation
- Verify Lua script generation and deployment
- Test bulk import with large datasets
- Validate rate calculations with test scenarios

## Special Considerations

### Performance Optimization
- DataTables use server-side processing for large datasets
- Lua scripts are cached on OCS clusters
- Rate reference tables support indexing for fast lookups

### Security Features
- Role-based field visibility and editability
- CSRF protection on all forms
- Input validation on client and server side
- SQL injection prevention through prepared statements

### Integration Points
- **OCS Integration**: Direct Lua script deployment to charging clusters
- **Service Layer**: All database operations through service layer
- **Event System**: Integration with platform event handling
- **Audit Trail**: All operations logged for compliance

### Limitations
- Rate reference table size limited by database constraints
- Lua script size restrictions based on OCS capabilities
- Import file size limited by portal upload settings