# Payment Gateway Web Module

![Liferay 7.4.2](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java 11](https://img.shields.io/badge/Java-11-orange)
![Module Type](https://img.shields.io/badge/Module%20Type-Web%20Layer-green)

**Advanced payment gateway administration interface for the Alepo Service Enabler platform**

## Module Overview

The Payment Gateway Web module provides a comprehensive administrative interface for managing payment gateway integrations within the Alepo Service Enabler (ASE) platform. This web layer module serves as the primary frontend tool for configuring multiple payment gateways, monitoring transaction logs, and managing payment processing workflows.

This module bridges the gap between payment service providers and the ASE platform, offering flexible configuration options for both hosted and server-to-server payment integration models. It provides real-time transaction monitoring, automated retry mechanisms, and sophisticated validation frameworks to ensure reliable payment processing.

## Module Features

### Core Capabilities
- **Multi-Gateway Configuration**: Support for multiple payment gateway providers with different integration patterns
- **Dual Integration Models**: Both Hosted (redirect-based) and Server-to-Server payment processing
- **Real-time Transaction Monitoring**: Comprehensive payment logs with detailed request/response tracking
- **Automated Retry Processing**: Configurable retry mechanisms with cron-based scheduling
- **Advanced Security**: Hash calculation, response validation, and secure parameter handling
- **Direct Debit Management**: Specialized handling for direct debit transactions
- **Manual Processing**: Administrative controls for manual payment intervention

### User Interface Features
- **Dynamic Form Management**: JavaScript-driven parameter configuration with add/remove functionality
- **Code Editor Integration**: Built-in CodeMirror editors for BeanShell script configuration
- **Role-Based Access Control**: Field-level permissions integrated with Liferay's security framework
- **AJAX-Powered Interface**: Real-time updates and asynchronous form submissions
- **Advanced Search & Filtering**: Multi-dimensional search across payment logs with date range support

## Architecture & Components

### Module Architecture
The payment-gateway-web module follows the **Model-View-Controller (MVC)** pattern extended with Liferay's portlet framework:

```
┌─────────────────────────────────────────────────────────────┐
│                    Web Layer (Frontend)                     │
├─────────────────────────────────────────────────────────────┤
│ ┌─────────────────┐ ┌─────────────────┐ ┌─────────────────┐ │
│ │  Payment Gateway │ │  Payment Logs   │ │ Direct Debit    │ │
│ │    Portlet      │ │    Portlet      │ │   Logs Portlet  │ │
│ └─────────────────┘ └─────────────────┘ └─────────────────┘ │
├─────────────────────────────────────────────────────────────┤
│                   Controller Layer                          │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │           PaymentGatewayAction.java                     │ │
│ │        (extends GenericCRUDPortlet)                     │ │
│ └─────────────────────────────────────────────────────────┘ │
├─────────────────────────────────────────────────────────────┤
│                    Service Layer                            │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │         Payment Gateway API Module                      │ │
│ │    (Service Layer & Data Access Objects)               │ │
│ └─────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

### Key Components

#### Main Portlet Controller
- **Class**: `PaymentGatewayAction.java`
- **Base Class**: `GenericCRUDPortlet`
- **Purpose**: Handles all payment gateway configuration operations
- **Key Methods**:
  ```java
  public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
  private ActionResponseClass createGateway(ActionRequest req, PortletURL url, Class<?> entity)
  private ActionResponseClass updateGateway(ActionRequest req, PortletURL url, Class<?> entity)
  private ActionResponseClass retryProcess(ActionRequest req, PortletURL url, Class<?> entity)
  private ActionResponseClass postAmount(ActionRequest req, PortletURL url, Class<?> entity)
  ```

#### Frontend JavaScript Engine
- **Main Script**: `payment_form.js`
- **Purpose**: Dynamic form management and UI state control
- **Key Functions**:
  - Dynamic parameter table management
  - CodeMirror editor initialization
  - Form validation and state switching
  - Auto-completion integration

#### View Layer (JSP Templates)
- **Configuration Form**: `/gatewayconfig/gatewayconfig_form.jsp`
- **Configuration List**: `/gatewayconfig/gatewayconfig_view.jsp`
- **Payment Logs**: `/paymentlogs/paymentlogs_view.jsp`
- **Direct Debit Logs**: `/directdebitlogs/directdebitlogs_view.jsp`

## Frontend Components

### Payment Gateway Configuration Interface

#### Dynamic Parameter Management
The configuration form features a sophisticated dynamic table system for managing payment parameters:

```javascript
$('#dynamicRuleTable').dynoTable({
    removeClass: '.row-remover',
    cloneClass: '.row-cloner', 
    addRowButtonId: '#add-row',
    lastRowRemovable: false,
    onRowClone: function (clonedRow, tbod, btn) {
        // Dynamic field name generation and validation setup
    }
});
```

#### Code Editor Integration
Multiple CodeMirror instances provide advanced editing capabilities for BeanShell scripts:

```javascript
editor1 = CodeMirror.fromTextArea(document.getElementById("hashBeanshellField"), {
    lineNumbers: true,
    matchBrackets: true,
    mode: "text/x-java"
});
```

#### Conditional Form Logic
Gateway type selection dynamically shows/hides relevant configuration panels:

```javascript
$("[name=" + namespace + "gatewayType]").change(function () {
    if ($(this).val() == 1) {
        $("#server2serverPanel").hide();
        $("#hostedPanel").show();
    } else {
        $("#server2serverPanel").show();
        $("#hostedPanel").hide();
    }
});
```

### Payment Logs Interface

#### Advanced DataTable Configuration
The payment logs interface utilizes Alepo's custom DataTable taglib with sophisticated filtering:

```jsp
<alepo-datatable:datatable tableIdentifier="obatchpaymentlogs"
    datatableColumns="checkbox,table.WebPaymentLogs.paymentLogIndex,table.PaymentGatewayConfig.gatewayName,..."
    searchColumns="table.PaymentGatewayConfig.gatewayIndex,table.Users.userId,table.WebPaymentLogs.paymentStatus,..."
    hiddenColumnsIndex="1,6,9,10,12,14,16"
    queryId="webpaymentlogs.list">
```

#### Custom Column Rendering
Payment status display with color-coded indicators:

```jsp
<fnrender columnIndex="7">
    if(row['paymentStatus'] == 0) {
        return "Success";    
    }else if(row['paymentStatus'] == 1) {
        return "Declined";    
    }else if(row['paymentStatus'] == 2) {
        return "Failed";    
    }
</fnrender>
```

#### Multi-Select Search Filters
Dynamic gateway and status filtering:

```jsp
<searchColumnValues columnName="table.PaymentGatewayConfig.gatewayIndex">
    [multiselect]<%=gatewayNames %>
</searchColumnValues>
<searchColumnValues columnName="table.WebPaymentLogs.paymentStatus">
    [multiselect]<%=paymentStatusCodes %>
</searchColumnValues>
```

## Portlet Configuration

### Three Main Portlets

#### 1. Payment Gateway Configuration (`paymentgateways`)
```xml
<portlet>
    <portlet-name>paymentgateways</portlet-name>
    <display-name>Payment Gateway</display-name>
    <portlet-class>com.alepo.se.crm.pg.web.portlet.PaymentGatewayAction</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/gatewayconfig/gatewayconfig_view.jsp</value>
    </init-param>
</portlet>
```

#### 2. Payment Logs Monitoring (`paymentlogs`)
```xml
<portlet>
    <portlet-name>paymentlogs</portlet-name>
    <display-name>Payment Logs</display-name>
    <portlet-class>com.alepo.se.administrator.portlet.GenericPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/paymentlogs/paymentlogs_view.jsp</value>
    </init-param>
</portlet>
```

#### 3. Direct Debit Logs (`directdebitlogs`)
```xml
<portlet>
    <portlet-name>directdebitlogs</portlet-name>
    <display-name>Direct Debit Logs</display-name>
    <portlet-class>com.alepo.se.administrator.portlet.GenericCRUDPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/directdebitlogs/directdebitlogs_view.jsp</value>
    </init-param>
</portlet>
```

### Security Configuration
All portlets support standard Liferay security roles:
- `administrator`
- `power-user`
- `user`
- `guest`

## API Documentation

### Payment Gateway Actions

#### Gateway Creation
```java
// URL: actionURL with CMD=createGateway
// Method: POST
// Parameters: All gateway configuration fields + dynamic parameters
ActionResponseClass createGateway(ActionRequest req, PortletURL url, Class<?> entity)
```

#### Gateway Update
```java
// URL: actionURL with CMD=updateGateway  
// Method: POST
// Parameters: gatewayIndex + updated configuration
ActionResponseClass updateGateway(ActionRequest req, PortletURL url, Class<?> entity)
```

#### Payment Retry Processing
```java
// URL: actionURL with CMD=retryProcess
// Method: POST
// Parameters: paymentLogIndex
ActionResponseClass retryProcess(ActionRequest req, PortletURL url, Class<?> entity)
```

#### Manual Payment Processing
```java
// URL: actionURL with CMD=postAmount
// Method: POST  
// Parameters: paymentLogIndex
ActionResponseClass postAmount(ActionRequest req, PortletURL url, Class<?> entity)
```

### AJAX Endpoints

#### System Configuration Auto-complete
```javascript
// URL: sysconfigURL (Resource Phase)
// Parameters: searchColumns, searchConditions, configGroup, configKey
// Response: JSON array of configuration values
```

#### Payment Log Details
```javascript
// URL: resourceURL with BLOCK_MODE=true
// Parameters: paymentLogIndex
// Response: Request/response parameter details
```

## Implementation Details

### PaymentGatewayAction Core Processing

#### Gateway Configuration Workflow
The main controller handles complex gateway setup with transaction management:

```java
private ActionResponseClass createGateway(ActionRequest req, PortletURL url, Class<?> entity) throws Exception {
    ActionResponseClass response = processCreate(req, entity);
    if (response.getStatusCode() == 0) {
        try {
            addRequestParameters(response, req);
            // Scheduler registration for retry processing
            if (ParamUtil.getBoolean(req, "retryProcessingEnabled")) {
                if (!StringUtils.isEmpty(ParamUtil.getString(req, "cronText"))) {
                    registerRequeryScheduler((PaymentGatewayConfig) response.getEntity());
                }
            }
            return new ActionResponseClass(0, "Payment gateway configurations saved successfully");
        } catch (Exception ex) {
            // Rollback on failure
            PaymentGatewayConfigLocalServiceUtil.deletePaymentGatewayConfig(
                ((PaymentGatewayConfig) response.getEntity()).getGatewayIndex());
            throw ex;
        }
    }
}
```

#### Dynamic Parameter Processing
Parameters are processed in a loop with counter-based naming:

```java
private void addRequestParameters(ActionResponseClass response, ActionRequest req) throws Exception {
    int paramCounter = ParamUtil.getInteger(req, "parameterCounter");
    for (int i = 1; i <= paramCounter; i++) {
        String paramName = ParamUtil.getString(req, "parameterName_" + i);
        if (!StringUtils.isEmpty(paramName)) {
            String paramValue = ParamUtil.getString(req, "parameterValue_" + i, StringPool.BLANK);
            PaymentGatewayParameters paramObj = PaymentGatewayParametersLocalServiceUtil
                .createPaymentGatewayParameters(CounterLocalServiceUtil.increment(PaymentGatewayParameters.class.getName()));
            paramObj.setGatewayIndex(((PaymentGatewayConfig) response.getEntity()).getGatewayIndex());
            paramObj.setParameterName(paramName);
            paramObj.setParameterValue(paramValue);
            paramObj.setRequestParam((ParamUtil.getBoolean(req, "requestParam_" + i)));
            PaymentGatewayParametersLocalServiceUtil.addPaymentGatewayParameters(paramObj);
        }
    }
}
```

#### Retry Processing Implementation
The retry mechanism rebuilds request context and processes failed payments:

```java
private ActionResponseClass retryProcess(ActionRequest req, PortletURL url, Class<?> entity) {
    long paymentLogIndex = ParamUtil.getLong(req, "paymentLogIndex");
    try {
        WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(paymentLogIndex);
        Subscriber userObj = SubscriberLocalServiceUtil.getSubscriber(paymentLog.getUserIndex());
        
        // Rebuild request parameters
        Map<String, String> requestMap = new HashMap<String, String>();
        List<WebPaymentRequestParams> requestParma = WebPaymentRequestParamsLocalServiceUtil
            .findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
        for (WebPaymentRequestParams param : requestParma) {
            requestMap.put(param.getParameterName(), param.getParameterValue());
        }
        
        paymentLog.setRetryCount(paymentLog.getRetryCount() + 1);
        PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil
            .getPaymentGatewayConfig(paymentLog.getGatewayIndex());
        PaymentGatewayUtil.getInstance().processRetryPayment(gatewayConfig, responseParams, 
            userObj, SubscriberDetailObj, paymentLog, requestMap);
        
        return new ActionResponseClass(0, "Request processed successfully");
    } catch (Exception ex) {
        return new ActionResponseClass(9999, "Failed to process request");
    }
}
```

### JavaScript Form Management

#### Dynamic Table Management
The dynoTable plugin handles dynamic parameter addition with namespace management:

```javascript
onRowClone: function (clonedRow, tbod, btn) {
    $("[name=" + namespace + "parameterCounter]").val(parseInt($("[name=" + namespace + "parameterCounter]").val()) + 1);
    $("input", $(clonedRow)).each(function () {
        var name = $(this).attr("name");
        if (name.startsWith(namespace + 'parameterName_')) {
            var replaceName = "" + namespace + "parameterName_" + $("[name=" + namespace + "parameterCounter]").val();
            $(this).attr('name', replaceName);
        }
        // Similar logic for parameterValue_ and requestParam_
    });
    addAutoComplete(sysconfigURL, clonedRow);
}
```

#### Auto-completion Integration
System configuration values are populated via AJAX for parameter values:

```javascript
function addAutoComplete(sysconfigURL, context) {
    $("input[name*='parameterValue_']", context).each(function() {
        $(this).autocomplete({
            source: function(request, response) {
                // AJAX call to sysconfigURL for matching configurations
            },
            minLength: 2
        });
    });
}
```

## User Interface & Workflows

### Gateway Configuration Workflow

#### 1. Basic Gateway Setup
- **Gateway Name**: Alphanumeric validation with regex pattern
- **Gateway URL**: Required endpoint for payment processing
- **Gateway Type**: Selection between Hosted (1) and Server-to-Server (2)
- **Status**: Enable/disable gateway operation

#### 2. Parameter Configuration
- **Dynamic Parameter Table**: Add/remove custom parameters
- **Parameter Types**: Name-value pairs with request parameter flags
- **Auto-completion**: Integration with system configuration values

#### 3. Security Configuration
- **Hash Calculation**: Multiple encryption algorithms (MD5, SHA-1, SHA-256, SHA-384, SHA-512)
- **Hash Methods**: Parameter-based or BeanShell script-based
- **Response Validation**: Three validation approaches with script support

#### 4. Notification Setup
- **Success Notifications**: Email/SMS configuration for successful payments
- **Failure Notifications**: Alert configuration for failed transactions
- **Event Integration**: Integration with notification system

#### 5. Retry Processing Configuration
- **Cron Scheduling**: Configurable retry intervals
- **Query Configuration**: Status check endpoints and methods
- **Request/Response Types**: Support for GET/POST, JSON/XML

### Payment Monitoring Workflow

#### 1. Transaction Listing
- **Real-time Data**: Live payment transaction display
- **Multi-dimensional Filtering**: Gateway, status, date range, user ID
- **Sorting Capabilities**: Multiple column sorting with default date descending

#### 2. Transaction Details
- **Expandable Rows**: Detailed request/response parameter view
- **Status Tracking**: Payment progression through different states
- **Error Analysis**: Failure reason and gateway response details

#### 3. Administrative Actions
- **Retry Now**: Manual retry for failed/pending payments
- **Process Manually**: Force processing for initiated payments
- **Bulk Operations**: Multi-select actions for batch processing

## Usage Examples

### Basic Gateway Configuration
```javascript
// Initialize gateway form with namespace and system config URL
makeGatewayForm('_paymentgateways_WAR_paymentgateway_', sysconfigURL);

// Gateway type validation setup
setGatewayTypeValidations();

// Dynamic parameter table initialization
$('#dynamicRuleTable').dynoTable({
    removeClass: '.row-remover',
    cloneClass: '.row-cloner',
    addRowButtonId: '#add-row'
});
```

### Payment Log Actions
```javascript
// Retry payment processing
function retryPayment(paymentLogIndex) {
    makeAjaxSubmit('retryForm', false, function(response) {
        if (response.statusCode === 0) {
            oTableobatchpaymentlogs.draw(true);
            showSuccessMessage('Payment retry initiated successfully');
        }
    });
}

// Manual payment processing  
function processManually(paymentLogIndex) {
    makeAjaxSubmit('postAmountForm', false, function(response) {
        if (response.statusCode === 0) {
            oTableobatchpaymentlogs.draw(true);
            showSuccessMessage('Payment processed manually');
        }
    });
}
```

### Configuration Form Validation
```jsp
<alepo-core:input name="gatewayName" class="required alphanumeric" maxlength="50" />
<alepo-core:input name="gatewayURL" class="required url" />
<alepo-core:select name="gatewayType" class="required">
    <option value="1">Hosted</option>
    <option value="2">Server-to-Server</option>
</alepo-core:select>
```

### DataTable Configuration
```jsp
<alepo-datatable:datatable 
    tableIdentifier="obatchpaymentlogs"
    entityClass="<%=WebPaymentLogs.class.getName() %>"
    queryId="webpaymentlogs.list"
    searchColumns="table.PaymentGatewayConfig.gatewayIndex,table.Users.userId,table.WebPaymentLogs.paymentStatus"
    hiddenColumnsIndex="1,6,9,10,12,14,16"
    aaSorting="[[ 8, 'desc' ]]">
    
    <searchColumnValues columnName="table.PaymentGatewayConfig.gatewayIndex">
        [multiselect]<%=gatewayNames %>
    </searchColumnValues>
</alepo-datatable:datatable>
```

## Dependencies

### Module-Specific Dependencies
```gradle
dependencies {
    // Core Liferay Platform
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    
    // Internal ASE Modules
    compileOnly project(":modules:payment-gateway:payment-gateway-api")
    compileOnly project(":modules:subscriber-management:subscriber-management-api")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:product-catalog:product-catalog-api")
    compileOnly project(":modules:reseller-management:reseller-management-api")
    compileOnly project(":modules:notification:notification-api")
    compileOnly project(":modules:utils")
    
    // Frontend Build Tools
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.0.2"
    portalCommonCSS group: "com.liferay", name: "com.liferay.frontend.css.common"
    
    // Utilities
    compileOnly 'commons-lang:commons-lang:2.6'
}
```

### Frontend Dependencies
- **jQuery**: UI interaction and AJAX operations
- **jQuery DynoTable**: Dynamic table management
- **jQuery Autocomplete**: Parameter value suggestions
- **CodeMirror**: Advanced code editing capabilities
- **Alepo Core Taglib**: Role-based access control
- **Alepo DataTable Taglib**: Advanced data table functionality

### Inter-Module Dependencies
- **Payment Gateway API**: Core payment models and services
- **Administrator Framework**: Generic CRUD operations and security
- **Subscriber Management**: User data integration
- **Notification System**: Event scheduling and alerts
- **Utils Module**: Common utilities and helper functions

## Configuration

### Portlet Display Configuration
```xml
<!-- Liferay Display Categories -->
<category name="alepo.payment">
    <portlet id="paymentgateways" />
    <portlet id="paymentlogs" />
    <portlet id="directdebitlogs" />
</category>
```

### CSS Build Configuration
```gradle
buildCSS {
    // SCSS compilation with Liferay's CSS builder
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.0.2"
}
```

### Code Quality Configuration
```gradle
pmd {
    consoleOutput = false
    toolVersion = "6.47.0"
    ruleSetFiles = files("${rootDir}/codequality/pmd/AlepoCodeConventions_pmd.xml")
    ignoreFailures = true
}

checkstyle {
    configDirectory = file("${rootDir}/codequality/checkstyle")
    configFile = file("${rootDir}/codequality/checkstyle/checkstyle.xml")
    ignoreFailures = true
}
```

## Development & Deployment

### Module Build Process
```bash
# Navigate to ASE root directory
cd ase/

# Build the payment gateway web module
gradlew :modules:payment-gateway-web:build

# Deploy to local Liferay instance
gradlew :modules:payment-gateway-web:deploy

# Build with CSS compilation
gradlew :modules:payment-gateway-web:buildCSS

# Run code quality checks
gradlew :modules:payment-gateway-web:check
```

### Asset Compilation
The module includes SCSS compilation for styling:
```bash
# Compile SCSS files
gradlew :modules:payment-gateway-web:buildCSS

# Watch for CSS changes (development)
gradlew :modules:payment-gateway-web:buildCSS --continuous
```

### Production Deployment
```bash
# Create production-ready build
gradlew :modules:payment-gateway-web:build -Pliferay.workspace.environment=prod

# Include in distribution bundle
gradlew distBundleTar -Pliferay.workspace.environment=prod
```

---

**Module Type**: Web Layer  
**Primary Function**: Payment Gateway Administration Interface  
**Integration Pattern**: Liferay Portlet with Service Layer Integration  
**Security Model**: Role-Based Access Control with Field-Level Permissions