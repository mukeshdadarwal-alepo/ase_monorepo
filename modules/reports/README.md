# Reports Module

![Liferay 7.4](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java 11](https://img.shields.io/badge/Java-11-orange.svg)

**Module Type:** Composite Module (API, Service, Web)

## Module Overview

The Reports module is a comprehensive reporting solution for the Alepo Service Enabler (ASE) platform that integrates Eclipse BIRT (Business Intelligence and Reporting Tools) Runtime 4.13.0. It provides enterprise-grade report generation capabilities with support for multiple output formats (PDF, HTML, Excel) and database platforms.

This composite module enables the creation, management, and generation of business reports within the ASE ecosystem. It supports multi-tenancy, role-based access control, and dynamic template selection based on business policies. The module is designed to handle various reporting scenarios including invoice generation, payment receipts, and custom business reports.

## Features

- **BIRT Integration**: Full integration with Eclipse BIRT Runtime 4.13.0 for professional report generation
- **Multi-Format Support**: Generate reports in PDF, HTML, Excel, and other formats
- **Multi-Database Support**: Compatible with MySQL/MariaDB, Oracle, PostgreSQL, SQL Server, and more
- **Role-Based Access**: Reports can be restricted to specific user roles
- **Multi-Tenancy**: Company-specific report templates and data isolation
- **Pipeline Integration**: Seamlessly integrates with ASE's pipeline workflow framework
- **Internationalization**: Locale-based report generation with language support
- **Dynamic Templates**: Template selection based on billing policies and business rules
- **Chart Support**: Extensive charting capabilities including bar, pie, line, and advanced chart types

## Architecture & Components

The Reports module follows a three-tier architecture aligned with Liferay's OSGi modular design:

### API Layer (`reports-api`)

The API layer defines the public contracts for the reporting service:

**Service Interfaces:**
```java
public interface ReportsLocalService extends BaseLocalService, 
    PersistedModelLocalService {
    // Core report management methods
    Reports addReports(Reports reports);
    Reports fetchReportsByReportLanguageKey(String reportLanguageKey, long companyId);
}
```

**Model Entities:**
```java
public interface Reports extends ReportsModel, PersistedModel {
    // Report metadata: language key, file name, enabled status
}

public interface ReportRoleMapping extends ReportRoleMappingModel, PersistedModel {
    // Maps reports to user roles for access control
}
```

### Service Layer (`reports-service`)

The service layer implements the business logic and persistence:

**Entity Configuration (service.xml):**
```xml
<entity name="Reports" local-service="true" cache-enabled="false">
    <column name="reportIndex" type="long" primary="true" />
    <column name="reportLanguageKey" type="String" />
    <column name="rptFileName" type="String" />
    <column name="enabled" type="boolean" />
    <column name="companyId" type="long" />
    
    <finder name="ReportLanguageKey" return-type="Reports" unique="true">
        <finder-column name="reportLanguageKey" />
        <finder-column name="companyId" />
    </finder>
</entity>
```

### Web Layer (`reports-web`)

The web layer provides the user interface and report generation engine:

**Portlet Configuration:**
```java
@Component(
    property = {
        "com.liferay.portlet.display-category=Reports",
        "com.liferay.portlet.instanceable=true",
        "javax.portlet.display-name=Reports",
        "javax.portlet.name=" + ReportsPortletKeys.REPORTS
    },
    service = Portlet.class
)
public class ReportsPortlet extends MVCPortlet {
    // Main portlet implementation
}
```

## Service Layer Implementation

### BIRT Engine Initialization

The BIRT engine is managed as a singleton:

```java
public class ReportBirtEngine {
    private static IReportEngine birtEngine = null;
    
    public static synchronized IReportEngine getBirtEngine() {
        EngineConfig config = new EngineConfig();
        config.setLogConfig(PropsUtil.get("catalina.home") + 
            "/logs", Level.WARNING);
        
        // Configure data source from Liferay properties
        config.getAppContext().put("OdaJDBCDriverPassInConnection", conn);
        config.getAppContext().put("OdaJDBCDriverClassPath", 
            ReportBirtEngine.class.getResource("/").getPath());
    }
}
```

### Report Generation Pipeline

The report generation is handled through the pipeline framework:

```java
public class ReportGenerateProcessor extends RequestProcessorAbstract {
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        String operation = ctx.getOperationCode();
        
        if (operation.equalsIgnoreCase("downloadPayment")) {
            ctx.setValue("birt.rptdesign", "paymentreceipt.rptdesign");
        } else {
            // Dynamic template selection based on billing policy
            String rptTemplate = BillingPolicyLocalServiceUtil
                .getBillingPolicy(billingPolicyIndex)
                .getInvoiceDesignFile();
        }
        
        ReportUtil.generateReportFile(ctx, ctx.getStringValue("outputfilePath"));
    }
}
```

## Web Layer Implementation

### Report Generation Utility

The core report generation logic:

```java
public class ReportUtil {
    public static String generateReportFile(DelegateContext delegateContext, 
            String outputFilePath) {
        
        IReportRunnable design = ReportBirtEngine.getBirtEngine()
            .openReportDesign(rptPath);
        IRunAndRenderTask task = ReportBirtEngine.getBirtEngine()
            .createRunAndRenderTask(design);
        
        // Set parameters from context
        for (String key : delegateContext.getKeySet()) {
            task.setParameterValue(key, delegateContext.getValue(key));
        }
        
        // Configure output options
        PDFRenderOption options = new PDFRenderOption();
        options.setOutputFileName(outputFilePath);
        options.setOutputFormat("pdf");
        
        task.setRenderOption(options);
        task.run();
    }
}
```

### Template Organization

Report templates are organized by company:
```
{ASE_FOLDER}/
├── {companyId}/
│   └── templates/
│       ├── invoice.rptdesign
│       ├── paymentreceipt.rptdesign
│       └── custom_reports/
```

## Usage & Integration Examples

### 1. Generating a Payment Receipt

**Pipeline Configuration:**
```
[downloadPayment][Generate Payment Receipt]
JavaProcessor@|@com.alepo.ase.reports.processor.ReportGenerateProcessor@|@
```

**Context Setup:**
```java
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("downloadPayment");
ctx.setValue("paymentId", paymentId);
ctx.setValue("outputfilePath", "/path/to/receipt.pdf");
ctx.setValue("outputFileFormat", "pdf");

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

### 2. Custom Report Generation

**Service Usage:**
```java
// In a portlet action method
public void generateReport(ActionRequest request, ActionResponse response) {
    String reportKey = ParamUtil.getString(request, "reportKey");
    
    // Fetch report configuration
    Reports report = ReportsLocalServiceUtil
        .fetchReportsByReportLanguageKey(reportKey, companyId);
    
    // Generate report
    DelegateContext ctx = new DelegateContext();
    ctx.setValue("birt.rptdesign", report.getRptFileName());
    ctx.setValue("outputFileFormat", "pdf");
    
    String filePath = ReportUtil.generateReportFile(ctx, outputPath);
}
```

## Dependencies

### API Module
- `com.liferay.portal:com.liferay.portal.kernel`
- `com.alepo.ase.administrator:ase-administrator-api`

### Service Module
- `reports-api`
- Liferay Service Builder runtime

### Web Module
- `reports-api`
- BIRT Runtime 4.13.0 and dependencies
- Eclipse DataTools connectivity
- Database drivers (MariaDB, Oracle, etc.)
- Apache POI for Excel generation
- Multiple ASE modules (subscriber-management, product-catalog)

## Configuration

### OSGi Component Configuration
Reports service components are automatically registered through OSGi declarative services.

### Database Configuration
The module uses database connection properties from `portal-ext.properties`:
```properties
jdbc.read.driverClassName=org.mariadb.jdbc.Driver
jdbc.read.url=jdbc:mariadb://localhost:3306/ase_db
jdbc.read.username=dbuser
jdbc.read.password=dbpass
```

### Report Templates
Place BIRT report design files (.rptdesign) in:
`{ASE_FOLDER}/{companyId}/templates/`

## Development & Deployment

To build and deploy the complete Reports feature:

```bash
cd ase/

# Build all sub-modules
./gradlew :modules:reports:reports-api:build
./gradlew :modules:reports:reports-service:buildService
./gradlew :modules:reports:reports-service:build
./gradlew :modules:reports:reports-web:build

# Deploy in order
./gradlew :modules:reports:reports-api:deploy
./gradlew :modules:reports:reports-service:deploy
./gradlew :modules:reports:reports-web:deploy
```

### Service Builder Regeneration
After modifying `service.xml`:
```bash
./gradlew :modules:reports:reports-service:buildService
```

### Adding New Reports
1. Create a BIRT report design file (.rptdesign) using Eclipse BIRT Designer
2. Place the file in the appropriate template directory
3. Add report metadata to the database:
```java
Reports report = ReportsLocalServiceUtil.createReports(0);
report.setReportLanguageKey("MY_CUSTOM_REPORT");
report.setRptFileName("custom_report.rptdesign");
report.setEnabled(true);
report.setCompanyId(companyId);
ReportsLocalServiceUtil.addReports(report);
```

### Role-Based Access
Map reports to roles:
```java
ReportRoleMapping mapping = ReportRoleMappingLocalServiceUtil
    .createReportRoleMapping(0);
mapping.setReportIndex(report.getReportIndex());
mapping.setRoleId(roleId);
mapping.setCompanyId(companyId);
ReportRoleMappingLocalServiceUtil.addReportRoleMapping(mapping);
```