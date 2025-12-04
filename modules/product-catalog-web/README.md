# Product Catalog Web Module

![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)
![Java](https://img.shields.io/badge/Java-11-red.svg)

**Module Type**: Web Layer

## Module Overview

The Product Catalog Web Module is a comprehensive Liferay portlet-based web interface that provides administrative capabilities for managing telecom product catalogs in the Alepo Service Enabler (ASE) ecosystem. This module serves as the frontend layer for product catalog management, offering intuitive user interfaces for configuring and managing billing policies, services, plans, taxes, promotions, and various other product-related entities.

The module acts as the primary administrative interface for telecom operators to manage their product offerings, billing policies, service configurations, and promotional campaigns. It integrates with the product-catalog API module to provide a seamless user experience for complex telecom product management workflows.

## Module Features

- **Comprehensive Product Management**: Complete lifecycle management of telecom plans and services
- **Billing Policy Administration**: Configuration and management of billing policies and account types
- **Service Parameters Configuration**: Dynamic service parameter setup with external system integration
- **Tax Management**: Tax type configuration and management
- **Promotional Campaigns**: Discount policies, payment promotions, and gifting policies
- **Service Options Management**: Service cost configuration and fee management
- **Contract Management**: Contract lifecycle and terms management
- **One-time Charges**: Setup and management of one-time billing charges
- **Rollover Policies**: Balance and service rollover configuration
- **Usage Activity Monitoring**: Service usage tracking and reporting
- **Reward Point Systems**: Reward point policy configuration
- **Account Management**: Freeze account policies and product switching fees
- **Role-Based Access Control**: Comprehensive field-level permissions
- **Multi-language Support**: Internationalization capabilities
- **Advanced Search and Filtering**: DataTable-based search and filtering
- **Responsive UI Components**: Modern web interface with jQuery integration

## Architecture & Components

### Module-Level Architecture

The module follows a traditional Liferay MVC portlet architecture with custom extensions:

```
product-catalog-web/
├── src/main/java/
│   └── com/alepo/se/crm/pc/web/portlet/
│       └── ServiceParameterAction.java          # Custom portlet action handler
├── src/main/webapp/
│   ├── WEB-INF/                                 # Portlet configuration
│   ├── {feature-folders}/                       # Feature-specific JSP files
│   ├── js/                                      # JavaScript resources
│   ├── css/                                     # Styling resources
│   └── init.jsp                                 # Common initialization
```

### Key Components

#### Portlet Classes and Responsibilities
- **ServiceParameterAction**: Custom portlet extending GenericPortlet for service parameter management
- **GenericPortlet**: Base portlet class providing common functionality for other portlets
- **RBAConfigurationAction**: Role-based access configuration handler

#### Web Layer Components
- **JSP Views**: Feature-specific view templates organized by functionality
- **JavaScript Modules**: Dynamic UI behavior and AJAX interactions
- **CSS Styling**: SCSS-based styling with Liferay integration
- **Alepo Custom Tags**: Role-based access control and data table components

#### MVC Pattern Implementation
- **Model**: Integration with product-catalog-api entities
- **View**: JSP templates with Alepo custom taglibs
- **Controller**: Portlet action handlers and URL routing

### Data Flow Architecture

```
User Interface (JSP) → Portlet Actions → Service Layer (API) → Database
                   ←                  ←                     ←
```

## Frontend Components

### JSP File Organization

The module organizes JSP files by functional areas:

#### Core Product Management
- **products/**: Plan management interfaces
  - `products_list.jsp`: Main plans listing with search and filter
  - `products_form.jsp`: Plan creation and editing forms
  - `products_360.jsp`: Comprehensive plan view
  - `products_edit_360.jsp`: Advanced plan editing

#### Service Management
- **services/**: Service configuration interfaces
  - `services_list.jsp`: Service listing and management
  - `services_form.jsp`: Service creation and editing
  - `service_form360.jsp`: Advanced service configuration

#### Billing and Financial
- **billingPolicy/**: Billing policy management
- **taxtypes/**: Tax configuration
- **onetimecharge/**: One-time charge management
- **rollover/**: Rollover policy configuration

#### Promotional and Reward Systems
- **discountpolicies/**: Discount and promotion management
- **paymentpromotion/**: Payment promotion configuration
- **giftingpolicy/**: Gifting policy setup
- **rewardpointpolicies/**: Reward point system configuration

### JavaScript Components

#### Service Parameter Management (`service_parameter.js`)
```javascript
function updateServiceNameListInColumn(callBack){
    processAjaxPostRequest(getServiceNameURL,'',function(error,data){
        // Service list population logic
    });
}
```

#### Dynamic UI Controls
- **Value Input Control Management**: Dynamic form field visibility
- **External Processor Integration**: Integration with external systems
- **Service List Population**: Dynamic service parameter configuration

### CSS and Styling
- **main.scss**: Primary stylesheet (currently minimal)
- **portlet_css.jsp**: Dynamic CSS generation
- **Liferay Integration**: Uses Liferay's CSS framework and theming

## Portlet Configuration

### Core Portlet Definitions (portlet.xml)

The module defines 13 distinct portlets for different functional areas:

#### Primary Portlets
```xml
<portlet>
    <portlet-name>Products</portlet-name>
    <display-name>Plans</display-name>
    <portlet-class>com.alepo.se.administrator.portlet.GenericPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/products/products_list.jsp</value>
    </init-param>
</portlet>
```

#### Service Management Portlet
```xml
<portlet>
    <portlet-name>services</portlet-name>
    <display-name>Services</display-name>
    <portlet-class>com.alepo.se.crm.pc.web.portlet.ServiceParameterAction</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/services/services_list.jsp</value>
    </init-param>
</portlet>
```

### Liferay-Specific Configuration

#### Role-Based Access (liferay-portlet.xml)
```xml
<portlet>
    <portlet-name>Products</portlet-name>
    <configuration-action-class>com.alepo.se.administrator.rba.config.RBAConfigurationAction</configuration-action-class>
    <instanceable>false</instanceable>
    <requires-namespaced-parameters>false</requires-namespaced-parameters>
    <header-portal-css>/css/main.css</header-portal-css>
    <css-class-wrapper>Products aleposewrapper</css-class-wrapper>
</portlet>
```

#### Display Categories (liferay-display.xml)
All portlets are organized under the "Product-Catalog" category in Liferay's Add menu.

## API Documentation

### ServiceParameterAction Methods

#### processSpecific Method
```java
public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
```
**Purpose**: Handles custom action processing for service parameters
**Parameters**:
- `actionRequest`: Portlet action request containing form data
- `url`: PortletURL for redirection
- `entity`: Entity class being processed
**Returns**: ActionResponseClass with operation status and data

**Supported Operations**:
- `getServiceList`: Retrieves all available services
- `getServiceParamList`: Gets parameters for a specific service

#### renderSpecific Method
```java
public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException, IOException
```
**Purpose**: Handles custom rendering logic for specific views
**Special Command**: `selectchannellist` - Configures channel selection interface

### Data Processing Methods

#### Service Fee Management
```java
private List<String[]> getFeesColumns(List<String> additionalfeesHeaderColumns, long serviceOptionIndex)
```
**Purpose**: Retrieves fee configuration for service options
**Returns**: Fee column arrays with multiplier and reference information

#### External System Integration
```java
private Map<String, String> getTagsMap(String referenceTableName)
```
**Purpose**: Retrieves category tags from reference tables for dynamic UI population

## Implementation Details

### Role-Based Access Control Implementation

The module implements comprehensive role-based access control through:

#### Custom Tag Libraries
```jsp
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ taglib uri="http://www.alepo.com/alepodatatable" prefix="alepo-datatable"%>
```

#### Field-Level Permissions
```jsp
<alepo-core:input name="fieldName" value="<%=variable%>" />
```
Each form field automatically applies role-based visibility and access control.

#### Session Management
```jsp
CustomSession sessionInstance = SessionManager.getInstance().getSession();
if(sessionInstance == null) {
    sessionInstance = LiferayExtensionHelper.restoreSession();  
}
```

### DataTable Implementation

#### Advanced Product Listing
```jsp
<alepo-datatable:datatable tableIdentifier="oTableAutoRegAccounts"
    datatableColumns="checkBox,table.plans.planIndex,table.plans.planName,..."
    searchColumns="table.plans.planName,table.billingPolicies.billingPolicyIndex,..."
    queryId="PLANS.LIST"
    deleteVisible="true"
    entityClass="<%=Plan.class.getName() %>"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>">
```

#### Custom Rendering Functions
```javascript
<fnrender columnIndex="2"> 
    return '<a href="javascript: ;;" onclick=getEditUrl("'+row['planIndex']+'") >'+(row['planName'])+'</a>';
</fnrender>
```

### AJAX Integration

#### Service Parameter Management
```javascript
function showValueSelectionForService(serviceIndex,callback){
    var postData={'serviceIndex':serviceIndex};
    processAjaxPostRequest(getServiceParamURL,postData,function(error,data){
        // Parameter list population
    });
}
```

#### Dynamic Form Controls
```javascript
function valueInputControlChange(thisVal){
    selectDefaultDisplayTypeAndValidation();
    $('#defaultValue').val('');
    if(thisVal==1){
        hidePopupList();
        $('#validationRadioGroup').css('display','');
        // Additional UI state management
    }
}
```

## User Interface & Workflows

### Primary User Workflows

#### Plan Management Workflow
1. **Plan Listing**: View all available plans with filtering and search capabilities
2. **Plan Creation**: Step-by-step plan configuration with validation
3. **Plan Editing**: Comprehensive plan modification with 360-degree view
4. **Plan Cloning**: Duplicate existing plans for quick setup

#### Service Configuration Workflow
1. **Service Parameter Setup**: Dynamic parameter configuration
2. **External System Integration**: Connection to inventory and package systems
3. **Validation Rules**: Business rule configuration
4. **Service Association**: Link services to plans and billing policies

#### Billing Policy Management
1. **Policy Configuration**: Set up billing cycles and rules
2. **Account Type Management**: Define customer account categories
3. **Tax Integration**: Configure tax types and calculations
4. **Promotional Setup**: Create discount and promotion policies

### Navigation Patterns

#### Consistent URL Patterns
```java
PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
    themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
addURL.setParameter("mvcPath", "/products/products_form.jsp");
addURL.setParameter("CMD", "form");
```

#### Modal and Popup Integration
- Form-based modals for quick edits
- Popup windows for complex configurations
- AJAX-based dynamic content loading

## Usage Examples

### Basic Portlet Integration

#### Adding Product Catalog Portlet to Page
```java
// Portlet can be added to Liferay pages through:
// 1. Liferay Control Panel → Site Administration → Pages
// 2. Add Widget → Product-Catalog category
// 3. Select desired portlet (Plans, Services, etc.)
```

#### Custom JSP Integration
```jsp
<%@ include file="/init.jsp" %>

<alepo-datatable:datatable 
    tableIdentifier="customTable"
    entityClass="<%=CustomEntity.class.getName() %>"
    datatableColumns="column1,column2,column3"
    queryId="CUSTOM.QUERY">
</alepo-datatable:datatable>
```

### Service Parameter Configuration

#### Dynamic Parameter Setup
```jsp
<script type="text/javascript">
function configureServiceParam() {
    updateServiceNameListInColumn(function(){
        showValueSelectionForService(serviceIndex, function(){
            // Configuration callback
        });
    });
}
</script>
```

#### External System Integration
```java
// ServiceParameterAction integration
ActionResponseClass response = processSpecific(actionRequest, url, ServiceParameters.class);
if ("getServiceList".equalsIgnoreCase(operationIdentifer)) {
    List<Services> serviceses = ServicesLocalServiceUtil.getServiceses(0, 
        ServicesLocalServiceUtil.getServicesesCount());
    response.setAdditionalAttributes(UIHelper.getJSONObject(serviceses));
}
```

### Role-Based Field Configuration

#### Implementing Field Permissions
```jsp
<%@ include file="init_RoleBasedAccess.jsp" %>

<alepo-core:input name="sensitiveField" 
    value="<%=entity.getSensitiveField()%>"
    class="<%=getRequiredClass('sensitiveField')%>"
    style="<%=getDisplay('sensitiveField')%>" />
```

## Dependencies

### Module-Specific Dependencies

#### Product Catalog Integration
```gradle
compileOnly project(":modules:product-catalog:product-catalog-api")
```
**Purpose**: Access to product catalog entities and services

#### Administrator Module Integration  
```gradle
compileOnly project(":modules:administrator:administrator-api")
```
**Purpose**: Common administrative functionality and utilities

#### Utilities Integration
```gradle
compileOnly project(":modules:utils")
```
**Purpose**: Common utility functions and helpers

### Liferay Framework Dependencies

#### Portal API
```gradle
compileOnly group: "com.liferay.portal", name: "release.portal.api"
```
**Purpose**: Core Liferay portal functionality

#### CSS Builder
```gradle
cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.1.0"
portalCommonCSS group: "com.liferay", name: "com.liferay.frontend.css.common"
```
**Purpose**: CSS compilation and styling framework

### Third-Party Dependencies

#### Apache Commons
```gradle
compileOnly 'commons-lang:commons-lang:2.6'
```
**Purpose**: Common utility functions for string and object manipulation

## Configuration

### Build Configuration

#### CSS Builder Integration
```gradle
buildscript {
    dependencies {
        classpath group: "com.liferay", name: "com.liferay.css.builder", version: "3.1.0"
        classpath group: "com.liferay", name: "com.liferay.gradle.plugins.css.builder", version: "5.0.4"
    }
}
apply plugin: "com.liferay.css.builder"
```

#### Code Quality Configuration
```gradle
plugins {
    id 'pmd'
    id 'checkstyle'
    id "org.sonarqube" version "3.4.0.2513"
    id 'jacoco'
}
```

### Portlet Environment Configuration

#### Development Environment
- **LIFERAY_HOME**: Must be configured for deployment
- **Database**: Product catalog entities must be available
- **Role Configuration**: Field permissions must be configured in database

#### Production Environment  
- **CSS Compilation**: Automatic SCSS to CSS compilation
- **Resource Optimization**: Minified JavaScript and CSS
- **Caching**: Liferay-based caching for improved performance

## Development & Deployment

### Module Build Process

#### Build Single Module
```bash
cd ase/
./gradlew :modules:product-catalog-web:build
```

#### Deploy to Development Environment
```bash
cd ase/
./gradlew :modules:product-catalog-web:deploy
```

#### Build with Quality Checks
```bash
cd ase/
./gradlew :modules:product-catalog-web:check
```

### CSS Compilation

#### SCSS Processing
```bash
# Automatic compilation during build
./gradlew :modules:product-catalog-web:buildCSS
```

#### Manual CSS Build
```bash
# For development CSS changes
./gradlew :modules:product-catalog-web:compileSCSS
```

### Testing and Quality Assurance

#### PMD Analysis
```bash
./gradlew :modules:product-catalog-web:pmdMain
```

#### Checkstyle Validation
```bash
./gradlew :modules:product-catalog-web:checkstyleMain
```

#### Test Coverage
```bash
./gradlew :modules:product-catalog-web:jacocoTestReport
```

### Development Workflow

#### Hot Deployment for Development
```bash
# Watch for changes and auto-deploy
./gradlew :modules:product-catalog-web:deploy --continuous
```

#### JavaDoc Generation
```bash
./gradlew :modules:product-catalog-web:javadoc
# Output: build/docs/javadoc/index.html
```

### Production Deployment

#### Distribution Bundle Creation
```bash
# Include in full distribution
./gradlew distBundleTar -Pliferay.workspace.environment=prod
```

#### Module Verification
- Verify all 13 portlets are properly deployed
- Check role-based access control configuration
- Validate CSS compilation and resource loading
- Test AJAX endpoints and JavaScript functionality