# Subscriber Management Web Module

![Java](https://img.shields.io/badge/Java-11-orange)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Module Type](https://img.shields.io/badge/Module-Web-green)

A comprehensive **Liferay portlet-based web interface** for the Alepo Service Enabler (ASE) system that provides complete subscriber/customer management functionality for telecommunications service providers. This module serves as the primary user interface for Customer Service Representatives (CSRs) and administrators to manage subscribers, their services, billing operations, and related telecommunications workflows.

## Module Overview

The Subscriber Management Web module transforms complex backend ASE services into an intuitive, role-based web interface optimized for telecommunications operations. It provides a unified dashboard for complete customer lifecycle management, from initial onboarding through service termination, with comprehensive support for billing, service provisioning, and customer communication.

### Core Business Value

- **360° Customer Management** - Complete subscriber lifecycle from onboarding to termination
- **Real-time Service Provisioning** - Instant service activation and configuration
- **Financial Operations Hub** - Payment processing, billing, and credit management
- **Multi-channel Communication** - SMS, Email, and notification management
- **Operational Efficiency** - Streamlined workflows and bulk operations
- **Role-based Security** - Granular access control and field-level permissions

## Module Features

### 🔹 Customer/Subscriber Management
- **Add Customer Wizard** - Multi-step guided subscriber onboarding
- **360° Customer View** - Comprehensive customer dashboard with real-time data
- **Advanced Search** - Multi-criteria subscriber search and filtering
- **Customer Tags** - Flexible tagging and categorization system
- **Hierarchical Management** - Family/group account relationships

### 🔹 Service Management
- **Addon Services** - Purchase and manage supplementary services
- **Product Switching** - Immediate and end-of-period plan changes
- **Service Lifecycle** - Complete service state management
- **Service Orders** - Track provisioning and activation status
- **Bulk Operations** - Mass service updates and changes

### 🔹 Financial Operations
- **Quick Payment** - Fast payment processing interface
- **Bank Account Management** - Payment method configuration
- **Credit Transfer** - Balance transfers and gifting
- **Voucher Refill** - Prepaid top-up functionality
- **Reward Points** - Loyalty program management

### 🔹 Communication Tools
- **SMS Portal** - Bulk and individual SMS messaging
- **Email Portal** - Template-based email communication
- **Notification Preferences** - Channel preference management
- **Communication History** - Message tracking and logging

### 🔹 Billing & Invoice Management
- **Test Bill Run** - Billing simulation and testing
- **Invoice Preview** - Pre-bill invoice generation
- **Dunning Management** - Collection activity tracking
- **Payment Processing** - Real-time payment handling

### 🔹 Administrative Functions
- **Document Management** - Customer document storage
- **Auto Approval** - Automated workflow approvals
- **Port-In Management** - Number portability processing
- **Security Policies** - Password and access control

## Architecture & Components

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    Web Layer (Portlets)                     │
├─────────────────────────────────────────────────────────────┤
│  • 30+ Individual Portlets                                 │
│  • Role-Based Access Control                               │
│  • Custom Action Classes                                   │
│  • JSP View Templates                                      │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   Pipeline Framework                        │
├─────────────────────────────────────────────────────────────┤
│  • DelegateHandler Orchestration                          │
│  • Workflow Processing                                     │
│  • Transaction Management                                  │
│  • Error Handling                                          │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   Service Layer APIs                        │
├─────────────────────────────────────────────────────────────┤
│  • Subscriber Management API                              │
│  • Product Catalog API                                    │
│  • Billing API                                            │
│  • Rating & Charging API                                  │
└─────────────────────────────────────────────────────────────┘
```

### Key Components

#### **Action Classes**
```java
// Core subscriber operations
CustomerViewAction.java         // 360° customer dashboard controller
SubscriberAction.java          // Main subscriber operations handler
ServiceListAction.java         // Service management operations
SubscriberRenderAction.java    // UI rendering and data preparation

// Communication modules
ProcessEmailAction.java        // Email communication handler
ProcessSmsAction.java          // SMS communication handler

// Specialized features
ManageSharingAction.java       // Data sharing functionality
UserDocumentsAction.java       // Document management
```

#### **Portlet Configurations**
The module defines **30+ individual portlets** each serving specific business functions:

```xml
<!-- Example portlet configuration -->
<portlet>
    <portlet-name>addcustomerwizard</portlet-name>
    <portlet-class>com.alepo.se.crm.subscriber.web.SubscriberRenderAction</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/addcustomerwizard/addcustomerwizard_list.jsp</value>
    </init-param>
    <init-param>
        <name>config-template</name>
        <value>/fieldpermission/fieldpermission_list.jsp</value>
    </init-param>
</portlet>
```

## Frontend Components

### Technology Stack

- **Liferay Portal 7.4.2** - Enterprise portal framework
- **JSP** - Server-side view templating
- **Custom Alepo Taglibs** - Role-based UI components (`alepo-core`, `alepo-datatable`)
- **jQuery/JavaScript** - Client-side interactions and AJAX
- **SmartWizard** - Multi-step form navigation
- **Bootstrap CSS** - Responsive UI framework
- **CKEditor** - Rich text editing capabilities
- **DataTables** - Advanced table functionality with search/sort

### UI Pattern Examples

#### **Alepo Core Taglib Usage**
```jsp
<!-- Role-based input fields -->
<alepo-core:input 
    name="subscriberId" 
    value="<%=subscriber.getSubscriberId()%>"
    class="form-control required" />

<!-- Configuration-driven select dropdown -->
<alepo-core:configselect 
    name="subscriberState" 
    configGroup="SubscriberStates"
    configKey="STATE_OPTIONS" />

<!-- Dynamic button with role permissions -->
<alepo-core:button 
    id="add-subscriber" 
    languageKey="ADD_SUBSCRIBER" 
    iconClass="fa-solid fa-plus btn-icon" 
    onClick="openAddSubscriberWizard();" />
```

#### **DataTable Implementation**
```jsp
<!-- Advanced data table with search and filtering -->
<alepo-datatable:datatable
    tableIdentifier="oTableCustomerDetails"
    entityClass="<%=Subscriber.class.getName()%>"
    languageKeyPrefix="SUBSCRIBER"
    datatableColumns="checkbox,subscriberId,firstName,lastName,email,state,createDate"
    searchColumns="subscriberId,firstName,email,[d]createDate"
    queryId="subscriber.list"
    addVisible="true"
    deleteVisible="true">
    
    <!-- Custom column rendering -->
    <fnrender columnIndex="1">
        return '<a href="javascript:;" onclick="view360('+row['subscriberIndex']+')">'+row['subscriberId']+'</a>';
    </fnrender>
    
    <!-- Status column with conditional styling -->
    <fnrender columnIndex="5">
        if(row['state'] == 1) return '<span class="badge badge-success">Active</span>';
        else return '<span class="badge badge-danger">Inactive</span>';
    </fnrender>
</alepo-datatable:datatable>
```

### Key JSP Templates

#### **360° Customer View Structure**
```
360customerview/
├── customer_view.jsp           // Main customer dashboard
├── 360head.jsp                // Customer header information
├── accountsummary/
│   ├── accountsummary.jsp     // Financial summary
│   ├── account.jsp            // Account details
│   ├── billing.jsp            // Billing information
│   ├── subscription.jsp       // Service subscriptions
│   └── usersServices.jsp      // Active services list
```

#### **Add Customer Wizard Flow**
```
addcustomerwizard/
├── addcustomerwizard_list.jsp  // Main wizard container
├── customer_info.jsp           // Step 1: Customer information
├── product_details.jsp         // Step 2: Product selection
├── subscription_info.jsp       // Step 3: Subscription details
└── confirmDetails.jsp          // Step 4: Confirmation
```

## Portlet Configuration

### Core Portlet Definitions

The module provides **30+ specialized portlets** for different business functions:

| Portlet Name | Function | Action Class |
|--------------|----------|--------------|
| `addcustomerwizard` | Multi-step subscriber onboarding | `SubscriberRenderAction` |
| `customerview` | 360° customer dashboard | `ServiceListAction` |
| `subscriberdetails` | Customer search and listing | `GenericPortlet` |
| `addonservices` | Service management interface | `ServiceListAction` |
| `quickPayment` | Payment processing portal | `GenericPortlet` |
| `smsportlet` | SMS communication interface | `ProcessSmsAction` |
| `emailportlet` | Email communication interface | `ProcessEmailAction` |
| `changeproductnow` | Immediate product switching | `SubscriberAction` |
| `changeproducteop` | End-of-period product changes | `SubscriberAction` |
| `userdocuments` | Document management | `UserDocumentsAction` |

### Liferay Configuration Features

```xml
<!-- Role-based configuration support -->
<configuration-action-class>com.alepo.se.administrator.rba.config.RBAConfigurationAction</configuration-action-class>

<!-- CSS styling and theming -->
<header-portal-css>/css/main.css</header-portal-css>
<css-class-wrapper>customerview aleposewrapper</css-class-wrapper>

<!-- Security role definitions -->
<security-role-ref>
    <role-name>administrator</role-name>
</security-role-ref>
```

## API Documentation

### Action Method Patterns

#### **Pipeline Integration**
```java
public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception {
    DelegateContext ctx = createContext(actionRequest);
    
    if ("addSubscriber".equalsIgnoreCase(ctx.getOperationCode())) {
        ServiceUtil.convertServiceParametersForAddSubscriber(ctx);
        return processOperation(ctx);
    }
    
    return super.processSpecific(actionRequest, url, entity);
}
```

#### **AJAX Response Handling**
```java
public ActionResponseClass getBanksBySubscriberIdentiferAndCategory(ActionRequest actionRequest) {
    ActionResponseClass actionResponseClass = new ActionResponseClass();
    JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
    
    try {
        String subscriberIndex = actionRequest.getParameter("subscriberIndex");
        List<BankInstances> bankInstances = BankInstancesLocalServiceUtil
            .fetchSubscriberAllBankUsingIndetifier(subscriptionIdentifier, subscriptionIdentifierValue, 
                GetterUtil.getLong(subscriberIndex, 0));
        
        String jsonBanksList = gson.toJson(bankCategoryList);
        jsonObject.put("jsonBanksList", jsonBanksList);
        actionResponseClass.setAdditionalAttributes(jsonObject);
        actionResponseClass.setStatusCode(0);
        actionResponseClass.setStatusText("Request Processed Successfully");
        
    } catch (Exception e) {
        actionResponseClass.setStatusCode(9999);
        actionResponseClass.setStatusText("Error");
        logger.error(e);
    }
    
    return actionResponseClass;
}
```

### Request/Response Patterns

#### **Context Creation for Pipeline Operations**
```java
DelegateContext ctx = createContext(actionRequest);
ctx.setOperationCode("addSubscriber");
ctx.setValue("subscriberId", subscriberId);
ctx.setValue("productName", productName);
```

#### **Render Method Implementation**
```java
public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) 
        throws IOException, PortletException {
    
    String recId = renderRequest.getParameter("recId");
    CustomerViewPojo customerPojo = new CustomerViewPojo(Long.parseLong(recId));
    
    renderRequest.setAttribute("cusPojo", customerPojo);
    super.renderSpecific(renderRequest, renderResponse);
}
```

## Implementation Details

### Role-Based Access Control (RBA)

The module implements comprehensive field-level security through the Alepo RBA framework:

#### **Configuration-Driven Permissions**
```java
// Permission checking helper methods
boolean showField = isShowable("fieldName");
String displayStyle = getDisplay("fieldName");
boolean isReadonly = getReadonly("fieldName");
String requiredClass = getRequiredClass("fieldName");
```

#### **Dynamic Field Rendering**
```jsp
<!-- Fields automatically adapt based on user roles -->
<alepo-core:input name="creditLimit" value="<%=subscriber.getCreditLimit()%>" />
<!-- Field will be hidden, readonly, or editable based on user permissions -->
```

### Service Layer Integration

#### **Pipeline Operations**
```java
// Standard pipeline execution pattern
DelegateContext ctx = new DelegateContext();
ctx.setOperationCode("addSubscriber");
ctx.setValue("subscriberId", subscriberId);
ctx.setValue("productName", productName);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);
```

#### **Service Utility Integration**
```java
// Service parameter conversion for complex operations
ServiceUtil.convertServiceParametersForAddSubscriber(ctx);
ServiceUtil.convertServiceParametersForUpdateOrPurchase(ctx);
```

### Error Handling and Validation

#### **Exception Management**
```java
try {
    // Business logic
    CustomerViewPojo customerPojo = new CustomerViewPojo(Long.parseLong(userIndex));
    renderRequest.setAttribute("cusPojo", customerPojo);
    
} catch (NoSuchSubscriberException | SystemException e) {
    logger.debug("User id not found: " + e.getMessage());
    // Graceful degradation
}
```

#### **Client-Side Validation**
```javascript
// jQuery validation integration
$('#subscriberForm').validate({
    rules: {
        subscriberId: { required: true, minlength: 3 },
        email: { required: true, email: true },
        msisdn: { required: true, phoneNumbers: true }
    }
});
```

## User Interface & Workflows

### Primary User Workflows

#### **1. Add Subscriber Workflow**
```
Step 1: Customer Information Entry
   ├── Personal Details (Name, Email, Phone)
   ├── Address Information
   └── Identity Verification

Step 2: Product Selection
   ├── Available Plans Display
   ├── Service Add-ons
   └── Pricing Calculation

Step 3: Subscription Configuration
   ├── Service Parameters
   ├── Billing Preferences
   └── Payment Method Setup

Step 4: Confirmation & Activation
   ├── Review All Details
   ├── Terms Acceptance
   └── Account Activation
```

#### **2. 360° Customer View Navigation**
```
Header Panel: Customer Overview
   ├── Quick Actions (Edit, Suspend, Terminate)
   ├── Communication Tools (SMS, Email)
   └── Service Status Indicators

Tabbed Interface:
   ├── Account Summary
   ├── Service Details
   ├── Billing Information
   ├── Transaction History
   ├── Communication Log
   └── Hierarchy View
```

### Responsive Design Features

- **Mobile-Optimized Views** - Responsive layouts for tablet/mobile access
- **Progressive Enhancement** - Core functionality works without JavaScript
- **Accessibility Support** - WCAG-compliant form controls and navigation
- **Performance Optimization** - Lazy loading and AJAX-powered updates

## Usage Examples

### Basic Portlet Integration

#### **Adding a Portlet to a Page**
```java
// Portlet can be added to any Liferay page through the admin interface
// Each portlet automatically inherits role-based permissions
```

#### **Customer Search and Navigation**
```javascript
// Search functionality with real-time filtering
function callSearch() {
    if(document.getElementById('country').value > 0) {
        document.getElementById('countryValue').value = document.getElementById('country').value;
    }
    oTableCustomerDetails.draw(true);  // Refresh data table
}
```

### Advanced Integration Examples

#### **Custom Action Processing**
```java
// Example: Processing bulk operations
if ("processMultiple".equalsIgnoreCase(operationIdentifer)) {
    return processMultiple(actionRequest, url, entity);
} else {
    DelegateContext ctx = createContext(actionRequest);
    return processOperation(ctx);
}
```

#### **AJAX Data Retrieval**
```javascript
// Dynamic bank information loading
$.ajax({
    url: resourceURL,
    data: {
        cmd: 'getBanksBySubscriberIdentiferAndCategory',
        subscriberIndex: subscriberIndex,
        bankCategory: category
    },
    success: function(response) {
        updateBankDisplay(response.jsonBanksList);
    }
});
```

## Dependencies

### Module Dependencies
```gradle
// Core ASE module dependencies
compileOnly project(":modules:subscriber-management:subscriber-management-api")
compileOnly project(":modules:product-catalog:product-catalog-api")
compileOnly project(":modules:billing:billing-api")
compileOnly project(":modules:rating-charging:rating-charging-api")
compileOnly project(":modules:inventory-management:inventory-management-api")
compileOnly project(":modules:liferay-extension:liferay-extension-api")

// Utility modules
compileOnly project(":modules:utils")
compileOnly project(":modules:alepo-client")
compileOnly project(":modules:administrator:administrator-api")
```

### External Dependencies
```gradle
// Liferay portal framework
compileOnly group: "com.liferay.portal", name: "release.portal.api"

// Web and communication libraries
compileOnly group: "javax.servlet", name: "javax.servlet-api", version: "3.0.1"
compileOnly group: 'com.google.code.gson', name: 'gson', version: '2.8.5'
compile group: 'net.lingala.zip4j', name: 'zip4j', version: '1.3.2'

// Utility libraries
compileOnly 'commons-lang:commons-lang:2.6'
compileOnly 'commons-collections:commons-collections:3.2.2'
```

### Frontend Dependencies
- **jQuery** - DOM manipulation and AJAX operations
- **SmartWizard** - Multi-step form navigation
- **DataTables** - Advanced table functionality
- **Bootstrap** - Responsive CSS framework
- **Font Awesome** - Icon library
- **CKEditor** - Rich text editing

## Configuration

### Portlet Display Configuration

Each portlet supports comprehensive configuration through Liferay's standard mechanisms:

```xml
<!-- Standard portlet configuration -->
<init-param>
    <name>config-template</name>
    <value>/fieldpermission/fieldpermission_list.jsp</value>
</init-param>
```

### Role-Based Access Configuration

Field-level permissions are configured through database tables:
- `PortletFieldsTable` - Field definitions
- `PortletFieldsPermission` - Role-based access rules

### System Configuration Integration

```java
// Configuration retrieval pattern
boolean isViewEnabled = GetterUtil.getBoolean(
    ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
```

## Development & Deployment

### Build Commands

```bash
# Build the web module
cd ase/
./gradlew :modules:subscriber-management-web:build

# Deploy to Liferay
./gradlew :modules:subscriber-management-web:deploy

# Build with CSS compilation
./gradlew :modules:subscriber-management-web:buildCSS

# Run quality checks
./gradlew :modules:subscriber-management-web:check
```

### Deployment Considerations

- **OSGi Bundle** - Module deploys as OSGi bundle to Liferay
- **Hot Deployment** - Supports hot deployment for rapid development
- **Resource Caching** - Static resources include timestamp parameters
- **Role Configuration** - Requires database configuration for role-based access

### Testing Integration

The module integrates with the overall ASE testing framework:
- **Unit Tests** - Action class and utility method testing
- **Integration Tests** - Portlet lifecycle and service integration
- **UI Tests** - Selenium-based workflow testing
- **Performance Tests** - Load testing for high-volume operations

---

## Summary

The Subscriber Management Web module serves as the comprehensive frontend interface for telecommunications customer management within the Alepo Service Enabler platform. It provides CSRs and administrators with powerful, role-based tools for managing the complete customer lifecycle, from onboarding through service delivery and support operations.

**Key Strengths:**
- **Comprehensive Functionality** - Complete customer lifecycle management
- **Role-Based Security** - Granular field-level access control
- **Scalable Architecture** - Modular portlet design for flexibility
- **Rich User Experience** - Modern web interface with responsive design
- **Integration Ready** - Seamless backend service integration

This module is essential for telecommunications operators requiring a sophisticated, user-friendly interface for customer operations while maintaining the security and scalability demands of enterprise-grade systems.