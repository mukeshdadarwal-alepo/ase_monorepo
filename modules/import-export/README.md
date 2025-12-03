# Import-Export Service Module

![Liferay Version](https://img.shields.io/badge/Liferay-7.4-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

A comprehensive data import and export framework for the Alepo Service Enabler (ASE) platform that handles batch operations, complex entity relationships, and template-based data transformations.

## Module Overview

The Import-Export module provides a robust framework for importing and exporting data within the ASE ecosystem. It addresses the critical need for bulk data operations, data migration, and system integration by offering:

- **Batch Processing**: Multi-threaded import/export operations for handling large datasets efficiently
- **Relationship Management**: Automatic handling of parent-child and many-to-many entity relationships
- **Template System**: Configurable templates for defining import/export structures and mappings
- **Pipeline Integration**: Seamless integration with ASE's workflow pipeline framework
- **Error Tracking**: Comprehensive logging and error reporting for troubleshooting

This module serves as the primary mechanism for data interchange between ASE and external systems, supporting both manual data management tasks and automated integration workflows.

## Module Features

- **Multi-threaded Batch Import**: Configurable thread pools for parallel processing of large import files
- **JSON-based Import/Export**: Standardized JSON format for data interchange with relationship preservation
- **Template-driven Operations**: Reusable templates for consistent import/export configurations
- **Relationship Resolution**: Automatic foreign key mapping and dependency resolution
- **Real-time Status Reporting**: Live progress tracking for long-running operations
- **Error Recovery**: Record-level error tracking with detailed error messages
- **Hook System**: Extensible architecture for custom entity-specific processing
- **Pipeline Workflow Support**: Direct integration with DelegateHandler for workflow automation

## Architecture & Components

### Module Structure

The module follows Liferay's OSGi module pattern with two sub-modules:

```
import-export/
├── import-export-api/       # Public interfaces, processors, and utilities
│   └── src/main/java/com/alepo/se/batchjob/
│       ├── bulkprocess/     # Parallel processing components
│       ├── importutil/      # Import/export utilities
│       ├── processor/       # Core processors
│       └── model/          # Service Builder models
└── import-export-service/   # Service implementations
    └── src/main/java/com/alepo/se/batchjob/
        ├── service/impl/    # LocalService implementations
        └── model/impl/      # Model implementations
```

### Key Components

**Core Processors**:
- `ImportEntityProcessor`: Handles JSON-based entity imports with relationship management
- `ExportEntityProcessor`: Exports entities to JSON format with template support
- `ImportFileProcessor`: Manages batch file imports with multi-threading

**Utility Classes**:
- `FileImporter`: Singleton for managing import job lifecycle
- `ConcurrentProcessorUtil`: Thread pool management for parallel processing
- `TemplateHelper`: Template file operations (read/write/purge)
- `StatusReporter`: Real-time operation status tracking

**Service Components**:
- `ExportTemplateLocalService`: Manages export template configurations
- `BatchImportLogsLocalService`: Tracks import operation history
- `BatchImportFilesLocalService`: Stores imported file contents
- `BatchImportedRecordsLocalService`: Record-level import results

## Model Entities

The module defines four entities through Service Builder:

### ExportTemplate
Stores reusable export configurations:
- `templateId` (primary key)
- `templateName`: Unique template identifier
- `templateDescription`: Template purpose
- `selectedFields`: Fields to export
- `whereClause`: Filter conditions
- `outputFormat`: Export format type
- `queryType`: Query execution type

### BatchImportLogs
Tracks import operations:
- `batchImportLogIndex` (primary key)
- `identifier`: Import job identifier
- `numOfThreads`: Thread count used
- `status`: Current job status
- `importInfo`: Job metadata
- `importedBy`: User who initiated import

### BatchImportFiles
Stores imported file contents:
- `batchImportFileIndex` (primary key)
- `batchImportLogIndex`: Link to import log
- `importFileContents`: File content (Blob)

### BatchImportedRecords
Individual record import results:
- `recordIndex` (primary key)
- `batchImportLogIndex`: Link to import log
- `errorCode`: Error code if failed
- `errorMessage`: Detailed error message
- `recordData`: Original record data

## Service Layer Implementation

### LocalService Methods

The module provides comprehensive service methods for managing import/export operations:

```java
// Export Template Management
ExportTemplate template = ExportTemplateLocalServiceUtil.addExportTemplate(
    templateName, description, selectedFields, whereClause, outputFormat);

// Batch Import Tracking
BatchImportLogs importLog = BatchImportLogsLocalServiceUtil.addBatchImportLogs(
    identifier, numOfThreads, status, importInfo, importDate, importedBy, fileName);

// Record-level Tracking
BatchImportedRecords record = BatchImportedRecordsLocalServiceUtil.addBatchImportedRecords(
    batchImportLogIndex, errorCode, errorMessage, recordData);
```

### Custom Service Methods

```java
public class BatchImportLogsLocalServiceImpl extends BatchImportLogsLocalServiceBaseImpl {
    
    public BatchImportLogs updateImportStatus(long batchImportLogIndex, 
                                             String status, String importInfo) {
        BatchImportLogs log = getBatchImportLogs(batchImportLogIndex);
        log.setStatus(status);
        log.setImportInfo(importInfo);
        return updateBatchImportLogs(log);
    }
    
    public List<BatchImportLogs> getActiveImports(String identifier) {
        return batchImportLogsPersistence.findByIdentifierStatus(
            identifier, "PROCESSING");
    }
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

To add new entities or modify existing ones:

```xml
<entity name="CustomImportConfig" table="custom_import_config" local-service="true">
    <column name="configId" type="long" primary="true"/>
    <column name="configName" type="String"/>
    <column name="mappingRules" type="String"/>
    <column name="validationRules" type="String"/>
    
    <finder name="ConfigName" return-type="Collection">
        <finder-column name="configName"/>
    </finder>
</entity>
```

After modifying service.xml:
```bash
cd ase/
./gradlew :modules:import-export:import-export-service:buildService
```

### Customizing *Impl.java files

Extend generated service classes with custom business logic:

```java
public class BatchImportLogsImpl extends BatchImportLogsBaseImpl {
    
    @Override
    public String getFormattedStatus() {
        String status = getStatus();
        if ("PROCESSING".equals(status)) {
            return "Import in progress...";
        }
        return status;
    }
    
    public boolean isComplete() {
        return "SUCCESS".equals(getStatus()) || "FAILED".equals(getStatus());
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The import-export module integrates with ASE's pipeline workflow system through the DelegateHandler framework.

### Pipeline Components

#### Processor
Java processors for business logic execution:
```java
@Component(service = RequestProcessorAbstract.class)
public class ImportEntityProcessor extends GenericEntityRequest {
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        // Import logic implementation
    }
}
```

#### Bean Shell
Script-based processing for dynamic operations:
```
BeanShell@|@
var data = ctx.getValue("importData");
if (data != null) {
    ctx.setValue("processedCount", data.size());
}
```

#### Error Code
Error handling with conditional processing:
```
ErrorCondition@|@900100100@|@ctx.getValue("status").equals("FAILED")
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.batchjob.processor.RollbackImportProcessor@|@
</errorCodeProcessors>
```

#### Operation
High-level business operations combining multiple processors:
```
[importSubscribers][Bulk import subscriber data]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@fileName,importFormat
JavaProcessor@|@com.alepo.se.batchjob.processor.ValidateImportFileProcessor@|@
JavaProcessor@|@com.alepo.se.batchjob.processor.ImportEntityProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@importLogId|recordsImported
```

### Pipeline Example Analysis

```
[importEntity][Import entities from JSON format]
JavaProcessor@|@com.alepo.se.workflow.processor.base.MandatoryCheckProcessor@|@importObject,ENTITY
JavaProcessor@|@com.alepo.se.batchjob.processor.ValidateImportDataProcessor@|@
JavaProcessor@|@com.alepo.se.batchjob.processor.ImportEntityProcessor@|@
JavaProcessor@|@com.alepo.se.workflow.processor.base.TransactionCommitProcessor@|@
ErrorCondition@|@900100100@|@true
<errorCodeProcessors>
JavaProcessor@|@com.alepo.se.batchjob.processor.RollbackImportProcessor@|@
</errorCodeProcessors>
JavaProcessor@|@com.alepo.se.workflow.processor.base.SetResponseProcessor@|@importedCount|failedCount
```

### Using Pipeline Workflow

Execute import/export operations through DelegateHandler:

```java
// Import Operation
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("importEntity");
ctx.setValue("importObject", jsonData);
ctx.setValue("ENTITY", "com.alepo.model.Subscriber");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);

// Export Operation
ctx = new DelegateContext();
ctx.setOperationCode("exportEntity");
ctx.setValue("ENTITY", "com.alepo.model.Subscriber");
ctx.setValue("indices", "1,2,3");

response = DelegateHandler.getInstance().process(ctx);
String exportedJson = response.getKeyparamMap().get("json").toString();
```

## Processor Classes

### Writing Custom Processors

The module provides base classes for creating custom import/export processors:

```java
@Component(service = RequestProcessorAbstract.class)
public class CustomImportProcessor extends RequestProcessorAbstract {
    
    private static final Log _log = LogFactoryUtil.getLog(CustomImportProcessor.class);
    
    public CustomImportProcessor() throws AlepoCustomException {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = "CustomImportProcessor";
        DelegateResponse response = DelegateResponse.createResponse();
        
        try {
            // Extract import data
            String importData = ctx.getStringValue("importData");
            String entityType = ctx.getStringValue("entityType");
            
            // Process import
            int recordsProcessed = processImportData(importData, entityType);
            
            // Set response
            ctx.setValue("recordsProcessed", recordsProcessed);
            response.setStatusKey(operation, "SUCCESS");
            
        } catch (Exception e) {
            _log.error("Import failed", e);
            response.setStatusKey(operation, "IMPORT_ERROR", e.getMessage());
        }
        
        return response;
    }
}
```

### Code examples showing how delegate context is used

```java
// From ImportEntityProcessor
DelegateContext ctx = new DelegateContext();
// Input parameters
String importObject = ctx.getStringValue("importObject");
String entity = ctx.getStringValue("ENTITY");
IndexMapper indexMapper = (IndexMapper) ctx.getValue("IndexMapper");

// Process and set output
JSONObject result = processImport(importObject, entity);
ctx.setValue("importResult", result);
ctx.setValue("recordCount", result.length());
```

### Integration with pipeline workflow

Import/export processors integrate seamlessly with the pipeline workflow:

```java
// ImportExecutor.java
public void run() {
    DelegateContext ctx = new DelegateContext();
    ctx.setOperationCode(importData.getOperation());
    
    // Set context values from import data
    for (String key : columnDataMap.keySet()) {
        ctx.setValue(key, columnDataMap.get(key));
    }
    
    // Execute through pipeline
    DelegateResponse response = DelegateHandler.getInstance().process(ctx);
    
    // Handle response
    if (response.isSucceeded()) {
        updateRecordStatus(recordIndex, "SUCCESS", null);
    } else {
        updateRecordStatus(recordIndex, "FAILED", response.getStatusMessage());
    }
}
```

## API Documentation

### Import Operations

```java
// Start batch import
BatchImportData importData = new BatchImportData();
importData.setOperation("importSubscribers");
importData.setFileName("subscribers.csv");
importData.setDelimiter(",");
importData.setNumOfThreads(5);

long importLogId = FileImporter.getInstance().startImport(importData);

// Check import status
BatchImportLogs importLog = BatchImportLogsLocalServiceUtil.getBatchImportLogs(importLogId);
String status = importLog.getStatus(); // PROCESSING, SUCCESS, FAILED
```

### Export Operations

```java
// Export entities using template
ExportTemplate template = ExportTemplateLocalServiceUtil.getExportTemplate("subscriberExport");

DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("exportEntity");
ctx.setValue("ENTITY", "com.alepo.model.Subscriber");
ctx.setValue("whereClause", template.getWhereClause());
ctx.setValue("selectedFields", template.getSelectedFields());

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
String exportedData = ctx.getStringValue("exportedData");
```

### Template Management

```java
// Create export template
ExportTemplate template = ExportTemplateLocalServiceUtil.addExportTemplate(
    "monthlySubscriberExport",
    "Export active subscribers monthly",
    "subscriberId,firstName,lastName,email,status",
    "status = 'ACTIVE' AND createDate > ?",
    "CSV"
);

// Use template helper
TemplateHelper helper = new TemplateHelper();
String templateContent = helper.readTemplate("subscriber.tpl");
helper.writeTemplate("customSubscriber.tpl", modifiedContent);
```

## Implementation Details

### FileImporter.java
Singleton class managing import job lifecycle:
```java
public class FileImporter {
    private static FileImporter instance;
    private Map<String, ImportFileProcessor> runningJobs = new ConcurrentHashMap<>();
    
    public long startImport(BatchImportData importData) {
        // Create import log
        BatchImportLogs importLog = createImportLog(importData);
        
        // Start import processor
        ImportFileProcessor processor = new ImportFileProcessor(importData, importLog);
        runningJobs.put(importData.getIdentifier(), processor);
        
        // Execute in thread pool
        ConcurrentProcessorUtil.getService().execute(processor);
        
        return importLog.getBatchImportLogIndex();
    }
}
```

### ImportEntityProcessor.java
Core processor handling JSON imports with relationships:
```java
public class ImportEntityProcessor extends GenericEntityRequest {
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String importObject = ctx.getStringValue("importObject");
        String entity = ctx.getStringValue("ENTITY");
        
        // Parse JSON
        JSONObject jsonData = new JSONObject(importObject);
        
        // Handle relationships
        if (jsonData.has("fk_parent")) {
            processParentRelationship(jsonData, entity, ctx);
        }
        
        // Import entity
        Object entityObj = importEntity(jsonData, entity);
        
        // Handle child relationships
        if (jsonData.has("fk_child")) {
            processChildRelationships(jsonData, entityObj, ctx);
        }
        
        return createSuccessResponse(entityObj);
    }
}
```

### ConcurrentProcessorUtil.java
Manages thread pools for parallel processing:
```java
public class ConcurrentProcessorUtil {
    private static ExecutorService executorService;
    
    static {
        int threadCount = SystemConfigurationsLocalServiceUtil.getIntValue(
            "BulkOperation.BulkOperationThreadCount", 5);
        executorService = Executors.newFixedThreadPool(threadCount);
    }
    
    public static void submitTask(Runnable task) {
        executorService.execute(task);
    }
}
```

### TemplateHelper.java
Template file operations:
```java
public class TemplateHelper {
    private String templateLocation;
    
    public String readTemplate(String templateName) {
        File templateFile = new File(templateLocation, templateName);
        return FileUtils.readFileToString(templateFile, "UTF-8");
    }
    
    public void writeTemplate(String templateName, String content) {
        File templateFile = new File(templateLocation, templateName);
        FileUtils.writeStringToFile(templateFile, content, "UTF-8");
    }
}
```

## Usage Examples

### Basic Import Operation

```java
// From ImportExecutor.java
public void run() {
    try {
        // Prepare delegate context
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode(operation);
        
        // Set values from import row
        for (Map.Entry<String, String> entry : columnDataMap.entrySet()) {
            ctx.setValue(entry.getKey(), entry.getValue());
        }
        
        // Execute through pipeline
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        
        // Update import status
        if (response.getStatusCode() == 0) {
            StatusReporter.updateImportRecordStatus(recordIndex, "SUCCESS", "");
        } else {
            StatusReporter.updateImportRecordStatus(recordIndex, "FAILED", 
                response.getStatusMessage());
        }
    } catch (Exception e) {
        StatusReporter.updateImportRecordStatus(recordIndex, "ERROR", 
            e.getMessage());
    }
}
```

### Export with Template

```java
// From ExportEntityProcessor.java
String entity = (String) ctx.getValue("ENTITY");
String indices = (String) ctx.getValue("indices");

// Read template
TemplateHelper helper = new TemplateHelper();
String templateContent = helper.readTemplate(entity + ".tpl");

// Process export
JSONObject exportData = new JSONObject();
for (String index : indices.split(",")) {
    Object entityObj = getEntity(entity, Long.parseLong(index));
    exportData.put(index, convertToJSON(entityObj, templateContent));
}

// Set response
response.setKeyparamMap("json", exportData.toString());
```

### Batch Import with Progress Tracking

```java
// From ImportFileProcessor.java
public void processImport() {
    // Read file content
    String fileContent = readImportFile();
    String[] rows = fileContent.split("\n");
    
    // Update total count
    importLog.setImportInfo("Total Records: " + rows.length);
    BatchImportLogsLocalServiceUtil.updateBatchImportLogs(importLog);
    
    // Process in batches
    int batchSize = getRecordsPerThread();
    for (int i = 0; i < rows.length; i += batchSize) {
        List<String> batch = Arrays.asList(
            Arrays.copyOfRange(rows, i, Math.min(i + batchSize, rows.length))
        );
        
        // Submit batch to thread pool
        ImportExecutor executor = new ImportExecutor(batch, importData);
        ConcurrentProcessorUtil.submitTask(executor);
    }
}
```

### DelegateHandler usage examples

```java
// Import subscribers with validation
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("importSubscribers");
ctx.setValue("fileName", "subscribers_202501.csv");
ctx.setValue("validateOnly", false);
ctx.setValue("skipDuplicates", true);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);

if (response.isSucceeded()) {
    String importLogId = ctx.getStringValue("importLogId");
    String recordsImported = ctx.getStringValue("recordsImported");
    System.out.println("Import started. Log ID: " + importLogId);
} else {
    System.err.println("Import failed: " + response.getStatusMessage());
}
```

## Dependencies

### Module-specific dependencies
- **Liferay Portal API**: Core Liferay services and utilities
- **Administrator Module API**: System configurations and base processors
- **Config Management Module API**: Configuration services
- **Apache Commons Lang**: Utility functions
- **Apache Commons IO**: File operations
- **Apache Commons BeanUtils**: Bean manipulation
- **JSON Libraries**: JSON parsing and generation

### Inter-module dependencies
- Depends on Administrator module for:
  - `GenericEntityRequest` base class
  - System configuration services
  - Base processor implementations
- Used by other modules for:
  - Data migration operations
  - Bulk data management
  - System integration

### OSGi service dependencies
```java
@Reference
private SystemConfigurationsLocalService systemConfigurationsLocalService;

@Reference
private DelegateHandler delegateHandler;
```

## Configuration

### Module-specific configuration options

Configuration keys in `systemconfigurations` table:

- `tpl.file.location`: Template file directory path (default: `$ASE_HOME/tpl_files`)
- `BulkOperation.BulkOperationThreadCount`: Thread pool size for imports (default: 5)
- `BulkOperation.NumberOfProcessPerThreads`: Records per thread (default: 100)
- `ImportTemplates.Delimiter`: Default delimiter for imports (default: `,`)
- `SkipLimitRestrictionForBatchImport`: Bypass operation limits (default: false)

### Build dependency configuration

In `build.gradle`:
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:config-management:config-management-api")
    
    implementation group: "commons-lang", name: "commons-lang"
    implementation group: "commons-io", name: "commons-io"
    implementation group: "commons-beanutils", name: "commons-beanutils"
}
```

### OSGi component configurations

In `bnd.bnd`:
```
Bundle-Name: Import Export Service
Bundle-SymbolicName: com.alepo.se.batchjob.service
Bundle-Version: 1.0.0
Liferay-Service: true
-dsannotations-options: inherit
```

### Liferay Configuration Files

**service.xml** configuration:
```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.batchjob">
    <namespace>importexport</namespace>
    <entity name="ExportTemplate" local-service="true" remote-service="false">
        <!-- Entity definition -->
    </entity>
</service-builder>
```

## Development & Deployment

### Module build processes and asset compilation

Build the complete module:
```bash
cd ase/
./gradlew :modules:import-export:build
```

Build only the API module:
```bash
cd ase/
./gradlew :modules:import-export:import-export-api:build
```

Build only the service module:
```bash
cd ase/
./gradlew :modules:import-export:import-export-service:build
```

Generate service layer after modifying service.xml:
```bash
cd ase/
./gradlew :modules:import-export:import-export-service:buildService
```


Deploy specific sub-module:
```bash
cd ase/
./gradlew :modules:import-export:import-export-api:deploy
./gradlew :modules:import-export:import-export-service:deploy
```

Clean and rebuild:
```bash
cd ase/
./gradlew :modules:import-export:clean :modules:import-export:build
```

Run tests:
```bash
cd ase/
./gradlew :modules:import-export:test
```