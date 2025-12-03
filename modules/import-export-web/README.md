# Import Export Web Module

[![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)](https://liferay.com)
[![Java Version](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)

A comprehensive Liferay web portlet module providing data import/export utilities and data maintenance capabilities for the Alepo Service Enabler (ASE) platform.

**Module Type:** Web Layer

## Module Overview

The Import Export Web module is a critical administrative component of the ASE platform that provides three primary functionalities:

1. **Import Utility** - Enables bulk data import operations with real-time progress tracking and comprehensive logging
2. **Generic Export (Query Builder)** - Provides flexible data export capabilities with custom query building and multiple format support
3. **Purge Data** - Offers systematic data cleanup and maintenance functions for system optimization

This module seamlessly integrates with the ASE architecture, providing a user-friendly web interface for data management operations while leveraging the underlying service modules for business logic execution. It addresses the critical need for efficient data handling in large-scale telecommunications service management systems.

## Module Features

### Import Utility
- **Bulk Data Import**: Process large volumes of data with configurable batch sizes
- **Real-time Progress Tracking**: Monitor import status with live updates
- **Import Status Management**: Track imports through various states (Queued, Running, Finished, Cancelled, Failed)
- **Comprehensive Logging**: Detailed import logs with downloadable reports
- **Template Management**: Save and reuse import configurations
- **File Format Support**: Handle various data formats through configurable processors
- **Cancellation Support**: Ability to cancel long-running import operations

### Export Utility (Query Builder)
- **Dynamic Query Building**: Interactive table and column selection
- **Custom SQL Support**: Write and execute custom SQL queries
- **Template System**: Save frequently used queries as templates
- **Multiple Export Formats**: Support for CSV and TXT formats
- **Large Dataset Handling**: Pagination support for efficient memory usage
- **Security**: Role-based access to tables and data

### Data Purge Utility
- **Selective Table Purging**: Target specific system tables for cleanup
- **Date-based Filtering**: Clean up data based on date ranges
- **Supported Tables**:
  - ActionLog
  - AccountingLog  
  - AuthenticationLog
  - CommandQueue
  - BalanceLog
- **Statistics Reset**: Reset system statistics for fresh reporting
- **Audit Trail**: Maintain records of purge operations

## Architecture & Components

### Module-level Architecture

The module follows Liferay's MVC portlet pattern with clear separation of concerns:

```
import-export-web/
├── src/main/java/
│   └── com/alepo/se/importexport/web/actions/
│       ├── ImportUtilityAction.java      # Import operations controller
│       ├── QueryBuilderAction.java       # Export operations controller
│       └── PurgeDataAction.java          # Data maintenance controller
├── src/main/resources/
│   ├── META-INF/
│   │   └── resources/
│   │       ├── importutility/           # Import UI components
│   │       ├── querybuilder/            # Export UI components
│   │       └── purgedata/               # Purge UI components
│   └── Language.properties              # Internationalization
└── bnd.bnd                              # OSGi configuration
```

### Key Classes and Responsibilities

#### ImportUtilityAction.java
Primary controller for import operations:
- Handles file uploads and validation
- Manages import queue processing
- Tracks import progress and status
- Provides import cancellation functionality
- Generates downloadable import reports

Key methods:
```java
public void process(ResourceRequest resourceRequest, ResourceResponse resourceResponse) 
    throws IOException, PortletException {
    // Handles AJAX requests for import operations
}

public void updateStatusAction(ActionRequest actionRequest, ActionResponse actionResponse) {
    // Updates import status and manages state transitions
}

public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) 
    throws IOException, PortletException {
    // Serves import result files for download
}
```

#### QueryBuilderAction.java
Controller for export and query building operations:
- Manages query template CRUD operations
- Handles dynamic query building interface
- Processes export requests with format selection
- Implements table/column access control

Key methods:
```java
public void saveRecord(ActionRequest actionRequest, ActionResponse actionResponse) {
    // Saves query templates for reuse
}

public void downloadExportData(ResourceRequest resourceRequest, ResourceResponse resourceResponse) 
    throws IOException, PortletException {
    // Processes and downloads export data
}
```

#### PurgeDataAction.java
Controller for data maintenance operations:
- Processes purge requests with date filtering
- Handles statistics reset operations
- Manages table-specific cleanup logic

### Data Flow

1. **Import Flow**:
   - User uploads file → ImportUtilityAction validates → Creates import request → Queues for processing → Background service processes → Updates status → User downloads results

2. **Export Flow**:
   - User builds query → QueryBuilderAction validates → Executes query → Formats results → Streams to user as download

3. **Purge Flow**:
   - User selects tables/dates → PurgeDataAction validates → Executes purge operations → Returns summary

## Frontend Components

### JSP Files and Their Purposes

#### Import Utility JSPs
- **view.jsp**: Main import interface with file upload form
- **importForm.jsp**: Detailed import configuration form
- **uploadProgressForm.jsp**: Real-time progress tracking interface
- **importUtilityStatus.jsp**: Import status dashboard
- **importUtilityTemplate.jsp**: Template management interface

#### Query Builder JSPs
- **view.jsp**: Query builder dashboard with template list
- **queryBuilderForm.jsp**: Interactive query building interface
- **edit.jsp**: Template editing form
- **queryBuilderList.jsp**: DataTable-based template listing

#### Purge Data JSPs
- **view.jsp**: Data purge configuration interface

### JavaScript Components

#### ajaxupload.3.5.js
Handles asynchronous file uploads with progress tracking:
```javascript
createUploadIframe: function(id, uri) {
    // Creates hidden iframe for file upload
}

createUploadForm: function(id, fileElementId, data) {
    // Builds form for file submission
}
```

#### Custom JavaScript (in JSPs)
Import progress monitoring:
```javascript
function checkUnLoadedPageStatus(time) {
    jQuery.ajax({
        url: "${importStatusURL}",
        success: function(data) {
            if (data.status == 'running') {
                setTimeout("checkUnLoadedPageStatus(10000)", 10000);
            }
        }
    });
}
```

### CSS Styling
- Custom styling in `/css/main.css`
- Bootstrap integration for responsive design
- FontAwesome icons for UI elements

## Portlet Configuration

### portlet.xml Configuration
```xml
<portlet>
    <portlet-name>importutility</portlet-name>
    <display-name>Import Utility</display-name>
    <portlet-class>com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet</portlet-class>
    <init-param>
        <name>template-path</name>
        <value>/</value>
    </init-param>
    <init-param>
        <name>view-template</name>
        <value>/importutility/view.jsp</value>
    </init-param>
    <expiration-cache>0</expiration-cache>
    <supports>
        <mime-type>text/html</mime-type>
        <portlet-mode>view</portlet-mode>
    </supports>
    <resource-bundle>content.Language</resource-bundle>
    <portlet-info>
        <title>Import Utility</title>
        <short-title>Import Utility</short-title>
        <keywords></keywords>
    </portlet-info>
</portlet>
```

### liferay-portlet.xml Settings
```xml
<portlet>
    <portlet-name>importutility</portlet-name>
    <icon>/icon.png</icon>
    <header-portlet-css>/css/main.css</header-portlet-css>
    <footer-portlet-javascript>/js/main.js</footer-portlet-javascript>
    <css-class-wrapper>importutility-portlet</css-class-wrapper>
</portlet>
```

### Display Categories
- Import Utility → ASE Import Export
- Query Builder → ASE Import Export  
- Purge Data → ASE Import Export

## API Documentation

### Import Utility Actions

#### Process Import Request
**Endpoint**: Resource URL with `cmd=process`
**Method**: POST (multipart/form-data)
**Parameters**:
- `file`: Import file
- `commandName`: Import operation identifier
- `chunkValue`: Batch size for processing

**Response**: JSON with import ID and status

#### Check Import Status
**Endpoint**: Resource URL with `cmd=checkUnLoadStatus`
**Method**: GET
**Parameters**:
- `importId`: Import operation ID

**Response**: JSON with current status and progress

### Query Builder Actions

#### Execute Export
**Endpoint**: Resource URL with `action=downloadExportData`
**Method**: POST
**Parameters**:
- `queryId`: Template ID or "custom"
- `selectQuery`: SQL query (for custom)
- `outputType`: CSV or TXT
- `includeHeader`: true/false

**Response**: File download stream

### Authentication Requirements
All endpoints require authenticated Liferay user session with appropriate role permissions.

## Implementation Details

### Import Processing

The import utility leverages ASE's pipeline framework for processing:

```java
private void processImportRequest(DelegateContext ctx, String filePath, String commandName) {
    String importId = IdGeneratorUtil.getStringId();
    
    ImportDetails details = new ImportDetails();
    details.setId(importId);
    details.setCommandName(commandName);
    details.setFilePath(filePath);
    details.setStatus(ImportStatusType.QUEUED);
    
    ctx.setValue(ImportDetails.class.getName(), details);
    ctx.setOperationCode("processImport");
    
    DelegateHandler.getInstance().process(ctx);
}
```

### Query Building

Dynamic query construction with security validation:

```java
public String buildQuery(String[] selectedTables, String[] selectedColumns) {
    StringBuilder query = new StringBuilder("SELECT ");
    
    // Add columns with proper escaping
    for (String column : selectedColumns) {
        query.append(StringUtil.quote(column, "\"")).append(", ");
    }
    
    query.setLength(query.length() - 2); // Remove trailing comma
    query.append(" FROM ");
    
    // Add tables with joins if needed
    for (String table : selectedTables) {
        query.append(table).append(", ");
    }
    
    return query.toString();
}
```

### Data Purging

Table-specific purge implementation:

```java
private void executePurge(String tableName, Date startDate, Date endDate) {
    DelegateContext ctx = new DelegateContext();
    ctx.setValue("tableName", tableName);
    ctx.setValue("startDate", startDate);
    ctx.setValue("endDate", endDate);
    ctx.setOperationCode("purgeTableData");
    
    DelegateResponse response = DelegateHandler.getInstance().process(ctx);
    
    if (response.isSucceeded()) {
        long recordsDeleted = (Long) response.getValue("recordsDeleted");
        // Log success
    }
}
```

## User Interface & Workflows

### Import Workflow
1. User navigates to Import Utility portlet
2. Selects import operation from dropdown
3. Uploads data file
4. Configures import parameters (batch size, etc.)
5. Submits import request
6. Monitor progress on status page
7. Download results when complete

### Export Workflow
1. User accesses Query Builder portlet
2. Either:
   - Selects existing template
   - Creates custom query using table/column selector
3. Configures export format and options
4. Executes export
5. Downloads generated file

### Purge Workflow
1. User opens Purge Data portlet
2. Selects target tables
3. Sets date range for deletion
4. Reviews purge summary
5. Confirms and executes purge
6. Views operation results

## Usage Examples

### Import Usage

Creating an import request:
```java
@ProcessAction(name = "uploadFile")
public void uploadFile(ActionRequest actionRequest, ActionResponse actionResponse) {
    UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(actionRequest);
    File file = uploadRequest.getFile("file");
    String commandName = ParamUtil.getString(uploadRequest, "commandName");
    
    // Process import
    ImportDetails importDetails = ImportUtilityLocalServiceUtil.createImport(
        file, commandName, themeDisplay.getUserId()
    );
    
    actionResponse.setRenderParameter("importId", importDetails.getId());
}
```

### Export Usage

Building a custom query:
```jsp
<script>
function buildCustomQuery() {
    var tables = jQuery("#tableSelect").val();
    var columns = jQuery("#columnSelect").val();
    
    jQuery.ajax({
        url: "${buildQueryURL}",
        data: {
            tables: tables,
            columns: columns
        },
        success: function(query) {
            jQuery("#queryTextarea").val(query);
        }
    });
}
</script>
```

### Integration with Service Modules

The web module integrates with service modules for business logic:

```java
// Uses ImportExportLocalService for operations
ImportExportLocalServiceUtil.processImportFile(
    importId, filePath, commandName, userId
);

// Uses QueryBuilderLocalService for query management
QueryBuilderLocalServiceUtil.saveQueryTemplate(
    queryName, queryText, outputFormat, userId
);
```

## Dependencies

### Module-specific Dependencies
```gradle
compileOnly group: "com.alepo.ase.modules", name: "com.alepo.se.administrator.api"
compileOnly group: "com.alepo.ase.modules", name: "com.alepo.se.extension.api"
compileOnly group: "com.alepo.ase.modules", name: "com.alepo.se.configmanagement.api"
compileOnly group: "com.alepo.ase.modules", name: "com.alepo.se.importexport.api"
compileOnly group: "com.alepo.ase.modules", name: "com.alepo.se.administrator.web"
```

### Inter-module Dependencies
- **administrator-api**: Core administrative services
- **import-export-api**: Import/export service interfaces
- **config-management-api**: Configuration management
- **liferay-extension-api**: Custom Liferay extensions

### Required Liferay Services
- Portal service for user management
- Document library for file handling
- Permission checker for access control

### Frontend Libraries
- jQuery 3.x for AJAX operations
- Bootstrap for responsive UI
- FontAwesome for icons
- CodeMirror for SQL editing
- DataTables for list displays

## Configuration

### Module-specific Configuration

#### Import Configuration
System configurations control import behavior:
- `import.batch.size`: Default batch size for imports
- `import.timeout.minutes`: Maximum import execution time
- `import.file.maxsize`: Maximum upload file size

#### Export Configuration
- `export.max.records`: Maximum records per export
- `export.timeout.seconds`: Query execution timeout
- `export.allowed.tables`: Whitelist of exportable tables

#### Purge Configuration
- `purge.batch.size`: Records deleted per batch
- `purge.allowed.tables`: Tables available for purging
- `purge.retention.days`: Default retention period

### Environment-specific Settings
Configuration files in `/configs/[environment]/`:
- `portal-ext.properties`: Portal-specific settings
- `system-ext.properties`: System-wide configurations

## Development & Deployment

### Module Build and Deployment

```bash
# Build the module
cd ase/
./gradlew :modules:import-export-web:build

# Deploy to running Liferay instance
./gradlew :modules:import-export-web:deploy

# Build with tests
./gradlew :modules:import-export-web:check

# Clean and rebuild
./gradlew :modules:import-export-web:clean :modules:import-export-web:build
```

### Development Tips

1. **Hot Deployment**: Module supports hot deployment for rapid development
2. **Debug Mode**: Enable Liferay debug mode for detailed logging
3. **Browser DevTools**: Use for debugging AJAX calls and JavaScript
4. **Liferay Gogo Shell**: Check module status with `lb | grep import-export`

### Testing

Run module-specific tests:
```bash
./gradlew :modules:import-export-web:test
```

## Troubleshooting

### Common Issues

1. **Import Failures**
   - Check file format matches expected structure
   - Verify user has required permissions
   - Check server logs for detailed errors
   - Ensure sufficient memory for large files

2. **Export Timeouts**
   - Reduce dataset size with filters
   - Optimize query performance
   - Increase timeout configuration
   - Use pagination for large exports

3. **Purge Permission Errors**
   - Verify user has administrator role
   - Check table-specific permissions
   - Ensure database user has DELETE privileges

### Debug Tips

Enable debug logging:
```properties
# In portal-log4j-ext.xml
<category name="com.alepo.se.importexport.web">
    <priority value="DEBUG" />
</category>
```

## Security Considerations

1. **File Upload Security**
   - File type validation
   - Size restrictions
   - Virus scanning integration
   - Temporary file cleanup

2. **Query Execution Security**
   - SQL injection prevention
   - Table/column whitelisting
   - Read-only query enforcement
   - Result size limitations

3. **Data Access Control**
   - Role-based permissions
   - Field-level security
   - Audit logging
   - Session validation

## Performance Optimization

1. **Import Performance**
   - Batch processing for large files
   - Asynchronous processing
   - Progress tracking without blocking
   - Efficient memory usage

2. **Export Performance**
   - Query optimization
   - Streaming response for large datasets
   - Caching for frequently used queries
   - Connection pooling

3. **UI Performance**
   - AJAX for non-blocking operations
   - Lazy loading for large lists
   - Client-side caching
   - Minified resources

## Future Enhancements

Potential improvements identified in the codebase:
- Support for additional import/export formats (XML, JSON)
- Scheduled import/export operations
- Advanced query builder with visual interface
- Real-time data validation during import
- Integration with external data sources