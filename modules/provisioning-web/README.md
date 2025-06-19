# Provisioning Web Module

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green.svg)

**Module Type:** Web Layer

## Module Overview

The **provisioning-web** module serves as the administrative web interface for the Alepo Service Enabler (ASE) provisioning system. It provides comprehensive web-based management capabilities for provisioning operations, external system integrations, webhook configurations, and monitoring provisioning activities through interactive portlets.

This module transforms the backend provisioning functionality into user-friendly web interfaces, enabling administrators to configure external provisioning targets, monitor operations, manage scripts, and handle webhook integrations without requiring direct API calls or database access.

## Module Features

### Core Functionality
- **Provisioning Log Management** - View, filter, and retry failed provisioning operations with detailed error analysis
- **Provisioning Target Configuration** - Manage external systems and their connection parameters
- **Script Management** - Handle custom provisioning scripts and workflows
- **Webhook Integration** - Configure event-driven provisioning with external systems
- **Real-time Monitoring** - Monitor provisioning activities with expandable detail views

### Advanced Features
- **Interactive Data Tables** - Server-side processing with AJAX-based data loading
- **Expandable Row Details** - Detailed retry information and nested data views
- **Multi-column Search** - Advanced filtering with date pickers and dropdown filters
- **Role-based Access Control** - Field-level permissions integrated with Liferay security
- **Dynamic Parameter Management** - Runtime configuration of target system parameters

## Architecture & Components

### Module Architecture
The module follows Alepo's established web development patterns with clear separation between presentation, control, and data access layers:

```
provisioning-web/
├── Java Action Classes (Controller Layer)
├── JSP Views (Presentation Layer)  
├── JavaScript/CSS (Client-side Logic)
└── Configuration Files (Deployment)
```

### Key Components

#### Portlet Action Classes
- **`ProvisioningTargetAction`** - Handles CRUD operations for provisioning targets and their parameters
- **`ProvisioningLogAction`** - Manages provisioning log operations and retry functionality

#### Core Java Files
- **`BuildException`** - Custom exception handling for build process errors
- **`Commandline`** - Command line parsing utility with support for quoted arguments and escape characters

#### Frontend Components
- **Data Tables** - Advanced tables with server-side processing, expandable rows, and custom rendering
- **Form Handling** - Dynamic form validation with AJAX submission and real-time feedback
- **Parameter Management** - Dynamic addition/removal of target system parameters

## Frontend Components

### JSP Structure
The module implements a comprehensive JSP-based user interface:

**Provisioning Logs Interface:**
```jsp
<alepo-datatable:datatable tableIdentifier="oTableProvisioningLogs"
    datatableColumns="table.ProvisioningLogs.provisioningLogIndex,
                     table.USERS.userId,
                     table.ProvisioningLogs.operationName,
                     [d]table.ProvisioningLogs.dateOfProvisioning"
    searchColumns="table.userId,table.ProvisioningLogs.errorCode,[d]table.ProvisioningLogs.dateOfProvisioning"
    queryId="PROVISIONINGLOG.LIST">
```

**Provisioning Targets Form:**
```jsp
<alepo-core:input type="text" name="provisioningTargetName" 
                  class="required" value="${provisioningTargets.provisioningTargetName}" />
<alepo-core:check checked="${provisioningTargets.active eq true}" name="active" />
<alepo-core:textarea name="webServiceEndPoint" 
                     class="webServiceEndPoint required">${provisioningTargets.webServiceEndPoint}</alepo-core:textarea>
```

### Advanced Data Table Features

#### Expandable Rows with Nested Data
```javascript
$('#oTableProvisioningLogs-table').on('click', 'td.dt-control', function() {
    var row = oTableProvisioningLogs.row(tr);
    if (row.child.isShown()) {
        row.child.hide();
    } else {
        row.child(getTable(row.data())).show();
        loadDataTable(row.data());
    }
});
```

#### Custom Column Rendering
```javascript
<fnrender columnIndex="2"> 
    return '<a href="<%=addURL.toString()%>&recId='+row['provisioningTargetIndex']+'">'+row['provisioningTargetName']+'</a>';
</fnrender>
<fnrender columnIndex="6">
    if(data == '1') {
        return 'Asynchronous';
    } else {
        return 'Synchronous';
    }
</fnrender>
```

### Dynamic Parameter Management
```javascript
function addParameterRow() {
    var rowTemplate = "<tr class='new' id='" + rowId + "'>" +
                      "<td><input type='text' name='targetparametername' class='noRepeatValue form-control'/></td>" +
                      "<td><input type='text' name='parameterdescription' class='form-control'/></td>" +
                      "<td><button onclick='deleteParameterRow(" + rowNumber + ");'>Delete</button></td>" +
                      "</tr>";
    $("#targetParameterTableBody").append(rowTemplate);
}
```

## Portlet Configuration

### Portlet Definitions
The module defines five distinct portlets in `portlet.xml`:

1. **provisioninglogs** - Provisioning Logs management
2. **provisioningtargets** - Provisioning Targets configuration  
3. **provisioningscript** - Provisioning Scripts management
4. **webhooks** - Webhook configuration
5. **webhooklogs** - Webhook Logs viewing

### Security Configuration
All portlets include comprehensive role-based access control:

```xml
<security-role-ref>
    <role-name>administrator</role-name>
</security-role-ref>
<security-role-ref>
    <role-name>power-user</role-name>
</security-role-ref>
<security-role-ref>
    <role-name>user</role-name>
</security-role-ref>
```

### Display Configuration
Portlets are categorized under "PROVISIONING" in `liferay-display.xml`:

```xml
<category name="PROVISIONING">
    <portlet id="provisioninglogs"/>
    <portlet id="provisioningtargets"/>
    <portlet id="provisioningscript"/>
    <portlet id="webhooks"/>
    <portlet id="webhooklogs"/>
</category>
```

## API Documentation

### Portlet Actions

#### ProvisioningTargetAction Methods

**processSpecific() - Main Action Dispatcher**
```java
public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
```
Handles different commands: `addProcess`, `updateProcess`, `deleteParameter`, `deleteProvisioningTarget`

**processCreate() - Entity Creation**
```java
public ActionResponseClass processCreate(ActionRequest req, Class<?> entity)
```
Creates new provisioning targets with automatic primary key generation and uniqueness validation.

**processUpdate() - Entity Updates**
```java
public ActionResponseClass processUpdate(ActionRequest req, Class<?> entity)
```
Updates existing entities with dependency validation and parameter management.

**processDelete() - Entity Deletion**
```java
public ActionResponseClass processDelete(ActionRequest req, Class<?> entity)
```
Handles entity deletion with dependency checking and cascade operations.

#### Parameter Management Methods

**addProvisioningTargetParameter() - Add Parameters**
```java
private ProvisioningTargetParameters addProvisioningTargetParameter(
    String targetParameterName, String parameterDescription, long provisioningTargetIndex)
```

**updateProvisioningTargetParameter() - Update Parameters**
```java
private ProvisioningTargetParameters updateProvisioningTargetParameter(
    ProvisioningTargetParameters provisioningTargetParameters, String targetParameterName, 
    String parameterDescription, long ProvisioningTargetIndex)
```

### AJAX Endpoints

#### Parameter Deletion
```javascript
$.ajax({
    type: "POST",
    url: '<%=actionURL2%>',
    data: {'targetParameterIndex':rowNumber},
    success: function(data) {
        if(data.statusCode==0) {
            $("#rowNumber"+rowNumber).remove();
        }
    }
});
```

## Implementation Details

### Portlet Action Processing Flow

1. **Request Reception** - `processSpecific()` receives action requests and dispatches based on CMD parameter
2. **Validation** - `processUniqueCheck()` validates entity uniqueness constraints
3. **Entity Operations** - CRUD operations using reflection and dynamic queries
4. **Parameter Management** - Dynamic handling of target system parameters
5. **Response Generation** - `ActionResponseClass` encapsulates operation results

### Data Access Patterns

**Dynamic Query Construction:**
```java
DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityUtilClass, this.getClass().getClassLoader());
String[] columns = columnPKeys.split(",");
for (String column : columns) {
    Object columnValue = methods.get(columnName).invoke(entityImplObj);
    query.add(PropertyFactoryUtil.forName("primaryKey." + columnName).eq(columnValue));
}
```

**Service Layer Integration:**
```java
Method method = entityUtilClass.getMethod("add" + entity.getSimpleName(), entity);
method.invoke(null, entityImplObj);
```

### Frontend Data Binding

**Form to Entity Mapping:**
```java
Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
UIHelper.copyBean(actualImplObj, entityImplObj, req);
```

**Custom Field Handling:**
```javascript
function updateCheckboxHidden(checkbox) {
    if ($(checkbox).is(":checked")) {
        $("[name=" + $(checkbox).attr('id') + "]").val(1);
    } else {
        $("[name=" + $(checkbox).attr('id') + "]").val(0);
    }
}
```

## User Interface & Workflows

### Provisioning Logs Workflow
1. **View Logs** - Display provisioning operations with filtering and search
2. **Expand Details** - Click to view retry logs and detailed information
3. **Retry Operations** - Execute failed operations directly from the interface
4. **Filter Results** - Use multi-column search with date ranges and error codes

### Provisioning Targets Management
1. **List Targets** - View all configured external systems
2. **Add/Edit Target** - Configure connection parameters and settings
3. **Manage Parameters** - Dynamically add/remove system-specific parameters
4. **Test Connectivity** - Validate target system configurations

### Webhook Configuration
1. **Configure Endpoints** - Set up webhook URLs and event types
2. **Event Mapping** - Define which events trigger webhook calls
3. **Monitor Logs** - View webhook execution history and results

## Usage Examples

### Adding a New Provisioning Target

**Form Configuration:**
```jsp
<form id="target-system-fm" action="${actionURL}" method="POST">
    <alepo-core:input name="provisioningTargetName" class="required" />
    <alepo-core:input name="executionOrder" class="digits required" />
    <alepo-core:textarea name="webServiceEndPoint" class="required" />
    <alepo-core:check name="active" />
    <alepo-core:submit languageKey="SAVE" onclick="return validate();" />
</form>
```

**Parameter Table Management:**
```javascript
function addParameterRow() {
    $("#targetParameterTableBody").append(rowTemplate);
    makeAjaxSubmit('target-system-fm', false, true);
}
```

### Provisioning Log Monitoring

**Data Table with Expandable Rows:**
```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableProvisioningLogs"
    searchColumns="table.userId,table.ProvisioningLogs.errorCode,[d]table.ProvisioningLogs.dateOfProvisioning"
    beforecallbackfunction="pushFunctionSubscriberProvisioningLogs">
    
    <fnrender columnIndex="5">
        return '<a href="#" onclick="return editURL(\''+row['provisioningLogIndex']+'\')">'+row['command']+'</a>';
    </fnrender>
</alepo-datatable:datatable>
```

### Webhook Configuration

**Event Type Selection:**
```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableWebhook"
    datatableColumns="table.p.name,table.p.eventType,table.p.url,table.p.active"
    queryId="WEBHOOKS.LIST">
    
    <fnrender columnIndex="2"> 
        return '<a href="<%=addURL.toString()%>&webhookConfigId='+row['webhookConfigId']+'">'+row['name']+'</a>';
    </fnrender>
</alepo-datatable:datatable>
```

## Dependencies

### Module Dependencies
- **provisioning-api** - Core provisioning service interfaces and models
- **administrator-api** - Generic portlet framework and utilities
- **utils** - Common utility classes and helpers

### External Dependencies
- **Liferay Portal API** - Core portal functionality and portlet framework
- **Commons Lang 2.6** - String utilities and common operations
- **Log4j 1.2 API** - Logging framework integration

### Frontend Dependencies
- **Alepo Core Taglib** - Custom form controls with role-based access
- **Alepo DataTable Taglib** - Advanced data table functionality
- **jQuery/jQuery UI** - Client-side interactions and UI components
- **DataTables** - Advanced table features and AJAX processing

## Configuration

### Portlet Configuration
Each portlet supports field-level permission configuration through the generic field permission interface:

```xml
<init-param>
    <name>config-template</name>
    <value>/fieldpermission/fieldpermission_list.jsp</value>
</init-param>
```

### Resource Bundle Configuration
Internationalization support through resource bundles:

```xml
<resource-bundle>content.Language</resource-bundle>
```

### CSS Builder Configuration
SCSS compilation and CSS optimization:

```gradle
buildscript {
    dependencies {
        classpath group: "com.liferay", name: "com.liferay.css.builder", version: "3.0.2"
    }
}
```

## Development & Deployment

### Build Commands

**Build the Module:**
```bash
cd ase/
./gradlew :modules:provisioning-web:build
```

**Deploy to Development:**
```bash
./gradlew :modules:provisioning-web:deploy
```

**Run Quality Checks:**
```bash
./gradlew :modules:provisioning-web:check
```

**CSS Compilation:**
```bash
./gradlew :modules:provisioning-web:buildCSS
```

### Development Workflow

1. **Frontend Changes** - Modify JSP files and refresh browser
2. **Java Changes** - Rebuild and redeploy module
3. **CSS Changes** - Run CSS builder for SCSS compilation
4. **Testing** - Use quality checks and integration testing

### Code Quality
The module includes comprehensive code quality tools:

- **PMD** - Static code analysis with custom Alepo rules
- **Checkstyle** - Code formatting and style verification
- **SonarQube** - Code quality and security analysis
- **JaCoCo** - Test coverage reporting

### Asset Management
- **SCSS Compilation** - Automatic compilation of SCSS to CSS
- **Resource Optimization** - CSS and JavaScript minification
- **Cache Management** - Proper cache headers and versioning