# Reseller Management Web Module

![Java](https://img.shields.io/badge/Java-11-blue)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green)

**Module Type:** Web Layer

## Module Overview

The Reseller Management Web module provides the frontend user interface for managing resellers, affiliates, and their associated operations within the Alepo Service Enabler (ASE) platform. This module implements a comprehensive web-based management system that allows administrators to oversee the entire reseller/affiliate hierarchy, manage airtime transfers, handle user documents, and configure reversal policies.

The module serves as the presentation layer for the reseller management functionality, providing intuitive portlets that integrate seamlessly with the Liferay portal framework. It consumes services from the reseller-management-service module and provides role-based access control for different administrative functions.

## Module Features

- **Affiliate Management Portal**: Complete lifecycle management of affiliates including creation, modification, and hierarchy visualization
- **Airtime Transfer Management**: Track and manage airtime transactions between affiliates with detailed history
- **User Document Management**: Handle affiliate-related documents with upload, view, and search capabilities
- **Airtime Reversal Policy Configuration**: Define and manage policies for airtime transaction reversals
- **Hierarchical Visualization**: Interactive tree view displaying the complete affiliate hierarchy structure
- **Role-Based Access Control**: Field-level permissions based on user roles and configured access rights
- **Real-time Data Tables**: AJAX-powered data tables with advanced search, sort, and filter capabilities
- **Wizard-Based Affiliate Creation**: Step-by-step guided process for creating new affiliates
- **360-Degree Affiliate View**: Comprehensive view of affiliate information including accounts, transactions, and associated system users

## Architecture & Components

### Module-Level Architecture

The module follows a standard Liferay portlet architecture with JSP-based views and leverages custom Alepo taglibs for enhanced functionality:

```
reseller-management-web/
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── portlet.xml          # Portlet definitions
│   │   ├── liferay-portlet.xml  # Liferay-specific configurations
│   │   └── liferay-display.xml  # Display category configuration
│   ├── affiliates/              # Affiliate management JSPs
│   ├── agentdetails/            # System user management JSPs
│   ├── airtimeReversalPolicy/   # Reversal policy JSPs
│   └── wizard/                  # Wizard components
```

### Key Components

- **GenericPortlet**: Base portlet class (`com.alepo.se.administrator.portlet.GenericPortlet`) used by all portlets
- **RBAConfigurationAction**: Handles role-based access configuration for portlet fields
- **Alepo Taglibs**: Custom tag libraries providing enhanced form controls and data tables
- **DataTableAjaxProcessor**: Backend processor for AJAX-powered data tables

### Data Flow

1. User interacts with JSP views
2. Alepo taglibs apply role-based permissions and render UI components
3. AJAX requests are processed through resource URLs
4. Service layer APIs are invoked for business operations
5. Responses are rendered back through JSP with appropriate formatting

## Frontend Components

### JSP Files and Their Purposes

#### Affiliates Module (`/affiliates/`)
- **view.jsp**: Main entry point displaying affiliate hierarchy and list
- **affiliates_list.jsp**: DataTable implementation for affiliate listing with search and actions
- **affiliates_form.jsp**: Comprehensive form for creating/editing affiliates with tabbed interface
- **affiliate_hierarchy.jsp**: Tree view component for visualizing affiliate relationships
- **affiliates_account.jsp**: Account information display for affiliates
- **airTime_transfer.jsp**: Interface for performing airtime transfers
- **airTime_bulkTransfer.jsp**: Bulk airtime transfer functionality
- **airtimeReversals_list.jsp**: List of airtime reversal transactions
- **serviceorders.jsp**: Service order management for affiliates

#### Agent Details Module (`/agentdetails/`)
- **view.jsp**: Main view combining search and list functionality
- **agentdetails_list.jsp**: System user listing with role-based filtering
- **agentdetails_form.jsp**: Form for creating/editing system users
- **agentdetails_changepassword_form.jsp**: Password change interface
- **setupAdmin.jsp**: Administrative setup interface

#### Airtime Reversal Policy Module (`/airtimeReversalPolicy/`)
- **airtimeReversalPolicy_view.jsp**: Policy listing with management actions
- **airtimeReversalPolicy_form.jsp**: Policy creation/edit form
- **airtimeReversalPolicy_edit.jsp**: Detailed policy editing interface

### JavaScript Components

The module includes several JavaScript libraries and custom scripts:

```javascript
// Custom validation for waiver amounts
jQuery.validator.addMethod("waiverDepositAmount", function(value,element){
    var items = document.getElementsByClassName("waiverDepositAmount");
    // Validation logic for deposit waiver amounts
    return flag;
}, "Amount cannot exceed the actual deposit fee.");
```

### CSS Styling

- **main.scss**: Main stylesheet (compiled to CSS)
- **custom.css**: Module-specific custom styles
- **wizard_custom.css**: Wizard component styling
- **smart_wizard.css**: Smart wizard framework styles

## Portlet Configuration

### Portlet Definitions

The module defines four main portlets in `portlet.xml`:

1. **Affiliates Portlet**
   ```xml
   <portlet>
       <portlet-name>affiliates</portlet-name>
       <display-name>Affiliates</display-name>
       <portlet-class>com.alepo.se.administrator.portlet.GenericPortlet</portlet-class>
       <init-param>
           <name>view-template</name>
           <value>/affiliates/view.jsp</value>
       </init-param>
   </portlet>
   ```

2. **Airtime Transactions Portlet**
3. **User Documents Portlet**
4. **Airtime Reversal Policy Portlet**

### Liferay-Specific Configuration

Each portlet is configured with:
- Role-based access configuration action
- Non-instanceable setting (single instance per page)
- Custom CSS wrapper classes
- Namespace parameter handling

### Display Category

All portlets are grouped under the "Reseller-Management" category for easy discovery in the Liferay portlet catalog.

## API Documentation

### Portlet Actions and Render Methods

The module uses the GenericPortlet base class which handles standard portlet lifecycle:

```java
// Render phase - handled by GenericPortlet
// View template specified in init-param

// Action phase - example from affiliates_form.jsp
<portlet:actionURL var="actionURLajx">
    <portlet:param name="CMD" value="addSubscriptionService"/>
    <portlet:param name="subscriberId" value="<%=subscriber.getSubscriberId() %>"/>
</portlet:actionURL>
```

### AJAX Endpoints

DataTable AJAX requests are handled through resource URLs:

```jsp
PortletURL cleanResourceURL = PortletURLFactoryUtil.create(portletRequest, 
    themeDisplay.getPortletDisplay().getId(), 
    themeDisplay.getPlid(), 
    PortletRequest.RESOURCE_PHASE, Copy.NONE);
```

### Authentication Requirements

All portlets support standard Liferay roles:
- Administrator
- Power User
- User
- Guest

Field-level permissions are controlled through the RBA (Role-Based Access) system.

## Implementation Details

### Affiliate List Implementation

The affiliate listing uses the Alepo DataTable taglib with advanced features:

```jsp
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
    datatableColumns="checkbox,table.affiliates.affiliateIndex,table.affiliates.affiliateName..."
    searchColumns="table.affiliates.affiliateName,table.s.configkey@AFFILIATE_TYPE..."
    queryId="AFFILIATES.LIST" 
    pushVariables="<%=pushVariables%>"
    languageKeyPrefix="AFFILIATES"
    entityClass="<%=Affiliates.class.getName()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName() %>" 
    deleteKeyColumnIndex="2">
    
    <fnrender columnIndex="2"> 
        return '<a href="<%=addURL.toString()%>&recId='+row['affiliateIndex']+'">'+row['affiliateName']+'</a>';
    </fnrender>
</alepo-datatable:datatable>
```

### Role-Based Access Integration

The module integrates with the RBA system through init_RoleBasedAccess.jsp:

```jsp
<%
RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
// Helper methods for field visibility
boolean showField = isShowable("fieldName");
String displayStyle = getDisplay("fieldName");
%>
```

### Hierarchical Data Handling

Affiliate hierarchy is managed through specialized processors:

```jsp
pushVariables += "appFilter=table.affiliates.affiliateIndex:" +
    "com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator" +
    "@extractChilds@"+loggedInAffiliateIndex+":customFilter$in";
```

## User Interface & Workflows

### Affiliate Management Workflow

1. **List View**: Display all affiliates with search and filter options
2. **Create/Edit**: Wizard-based creation or form-based editing
3. **Hierarchy View**: Visual tree representation of affiliate relationships
4. **360° View**: Comprehensive affiliate information dashboard

### Key UI Components

- **Data Tables**: Sortable, searchable tables with pagination
- **Tree View**: Interactive hierarchy visualization using zTree library
- **Smart Wizard**: Step-by-step guided forms for complex operations
- **Modal Popups**: Used for quick actions and detailed views
- **Tab Navigation**: Organized information display in affiliate forms

### Form Handling

Forms use Alepo core taglib for automatic role-based field rendering:

```jsp
<alepo-core:input name="affiliateName" 
    value="<%=affiliate.getAffiliateName()%>"
    class="form-control required" />
```

## Usage Examples

### Creating a New Affiliate

```jsp
// From affiliates_list.jsp
function addAffiliates() {
    var URL = "<%=addURL%>";
    window.location = URL; 
}

// This redirects to the affiliate creation wizard
// The wizard guides through:
// 1. Basic Information
// 2. Contact Details
// 3. Account Configuration
// 4. Service Selection
```

### Viewing Affiliate Hierarchy

```jsp
// From view.jsp
function displayAffiliateHierarchy() {
    displayPage('<%=viewAffiliateHierarchyURL%>');
}

// This loads the hierarchy tree view
// Users can expand/collapse nodes to explore relationships
```

### Configuring Airtime Reversal Policy

```jsp
// From airtimeReversalPolicy_view.jsp
<alepo-datatable:datatable tableIdentifier="oTableAirTimeReversalPolicy" 
    datatableColumns="checkbox,table.airtimereversalpolicy.airtimeReversalPolicyIndex..."
    addMvcPath="/airtimeReversalPolicy/airtimeReversalPolicy_form.jsp">
</alepo-datatable:datatable>
```

## Dependencies

### Module-Specific Dependencies

From `build.gradle`:
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly project(":modules:utils")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:reseller-management:reseller-management-api")
    compileOnly 'commons-lang:commons-lang:2.6'
    compileOnly 'com.liferay.portal:com.liferay.portal.impl'
}
```

### Inter-Module Dependencies

- **reseller-management-api**: Entity models and service interfaces
- **administrator-api**: Base portlet functionality and RBA support
- **utils**: Common utility functions

### Frontend Libraries

- jQuery and jQuery Validator
- zTree for hierarchy visualization
- Smart Wizard for step-by-step forms
- DataTables (through Alepo wrapper)

## Configuration

### Module-Specific Configuration

- Portlet display categories in `liferay-display.xml`
- Role mappings in `liferay-portlet.xml`
- Field permissions stored in database tables

### Environment Settings

The module reads system configurations for features like:
```jsp
String IsServiceOrderShowableworkflow = 
    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue(
        "admin", "ExternalSystems", "IsServiceOrderShowable");
```

## Development & Deployment

### Build and Deploy

```bash
cd ase/
./gradlew :modules:reseller-management-web:build
./gradlew :modules:reseller-management-web:deploy
```