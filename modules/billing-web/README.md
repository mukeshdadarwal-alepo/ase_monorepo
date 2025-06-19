# Billing Web Module

![Liferay 7.4.2](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java 11](https://img.shields.io/badge/Java-11-orange)

**Module Type:** Web Layer

## Module Overview

The `billing-web` module is a comprehensive web interface that provides the complete billing and financial management functionality for the Alepo Service Enabler (ASE) platform. This module implements 16 distinct portlets that handle everything from invoice generation and payment processing to cash register management and financial reporting.

As a core component of the ASE billing subsystem, this module serves as the user-facing layer that integrates with the billing service modules to provide a complete billing lifecycle management solution. It addresses the critical business needs of telecom operators for managing customer billing, payments, financial adjustments, and revenue tracking.

The module provides an intuitive interface for customer service representatives, billing administrators, and financial managers to handle day-to-day billing operations, view financial statements, and manage payment transactions in a multi-tenant environment.

## Module Features

- **Invoice Management**: View, download, email, and manage customer invoices with support for multiple formats
- **Payment Processing**: Track payments, generate receipts, allocate payments to invoices, and reverse transactions
- **Balance Adjustments**: Perform manual credit/debit adjustments with proper authorization and audit trails
- **Cash Register System**: Complete point-of-sale functionality with cash management and tracking
- **Financial Reporting**: Generate comprehensive financial statements and billing statistics
- **Currency Management**: Handle multiple currencies with configurable exchange rates
- **Billing Logs and Audit**: Comprehensive logging of all billing operations for compliance and troubleshooting
- **Role-Based Access Control**: Field-level security for all billing operations based on user roles
- **Multi-tenant Support**: Complete isolation of billing data across different tenants
- **Real-time Updates**: AJAX-based interfaces for seamless user experience
- **Document Generation**: PDF generation for invoices, receipts, and statements using BIRT reporting
- **Email Integration**: Automated email delivery of invoices and payment receipts

## Architecture & Components

### Module-level Architecture

The billing-web module follows a standard Liferay OSGi web module architecture with clear separation between presentation and business logic:

```
billing-web/
├── src/main/java/
│   └── com/alepo/se/billing/web/
│       └── portlet/
│           └── ViewInvoicePortlet.java    # Custom portlet implementation
├── src/main/resources/
│   ├── META-INF/resources/
│   │   ├── init.jsp                       # Common includes and taglib declarations
│   │   ├── payments/                      # Payment portlet JSPs
│   │   ├── viewInvoice/                   # Invoice viewing JSPs
│   │   ├── manualBilling/                 # Balance adjustment JSPs
│   │   ├── cashRegister/                  # Cash register JSPs
│   │   └── [other portlet directories]/
│   ├── content/
│   │   └── Language.properties            # i18n resources
│   └── portlet.xml                        # Portlet definitions
├── bnd.bnd                                # OSGi bundle configuration
└── build.gradle                           # Build configuration
```

### Key Classes and Interfaces

1. **ViewInvoicePortlet.java**
   - Custom implementation extending GenericPortlet
   - Handles invoice viewing, downloading, and email functionality
   - Integrates with BIRT reporting engine for PDF generation
   - Manages payment allocation viewing

2. **GenericPortlet** (from administrator module)
   - Base portlet class used by most billing portlets
   - Provides standard CRUD operations
   - Handles role-based access control
   - Integrates with pipeline framework

### Data Flow

1. **User Interaction** → JSP Views → Portlet Actions
2. **Portlet Actions** → DelegateHandler → Pipeline Framework
3. **Pipeline Framework** → Service Layer → Database
4. **Response** → JSON/HTML → AJAX Update → UI Refresh

### Component Interaction Patterns

- **Portlets** communicate with backend services through the DelegateHandler
- **JSP Views** use Alepo custom taglibs for automatic role-based field rendering
- **JavaScript** handles client-side validation and AJAX communications
- **Service Integration** occurs through OSGi service references

## Frontend Components

### JSP Files and Their Purposes

#### Common Patterns Across Portlets

1. **List Views** (`_list.jsp`)
   - Display data in searchable, sortable datatables
   - Include action buttons for add/edit/delete operations
   - Implement column-specific search filters

2. **Form Views** (`_form.jsp`)
   - Handle entity creation and updates
   - Include client-side validation
   - Support AJAX submission

3. **Detail Views** (`_view.jsp`)
   - Display read-only detailed information
   - Include related data and actions

4. **Popup Views** (`_popup.jsp`)
   - Modal dialogs for quick actions
   - Lightweight forms for specific operations

### Portlet Classes and Configurations

Each portlet is configured in `portlet.xml` with:
- Unique portlet name and display name
- Resource bundle reference
- View mode support
- Security role references

### JavaScript Components

```javascript
// Common JavaScript patterns from the module

// DataTable initialization with custom rendering
$(document).ready(function() {
    oTablePayments = $('#paymentsTable').DataTable({
        "processing": true,
        "serverSide": true,
        "ajax": {
            "url": "<%=resourceURL%>",
            "type": "POST"
        }
    });
});

// AJAX form submission
function savePayment() {
    makeAjaxSubmit('payment-form', true, function(result) {
        if(result.status == 'success') {
            oTablePayments.draw(false);
            closeModal();
        }
    });
}

// Custom validation
jQuery.validator.addMethod("validAmount", function(value, element) {
    return this.optional(element) || /^\d+(\.\d{1,2})?$/.test(value);
}, "Please enter a valid amount");
```

### CSS Styling and Theming

- Uses Bootstrap framework for responsive design
- Custom CSS for billing-specific components
- Font Awesome icons for actions
- Consistent color scheme for financial indicators

### User Interface Patterns

1. **Search and Filter Pattern**
   - Multi-criteria search boxes
   - Date range pickers
   - Dropdown filters for status/type

2. **Action Button Pattern**
   - Consistent placement of action buttons
   - Role-based visibility
   - Confirmation dialogs for critical actions

3. **Status Indicators**
   - Color-coded status badges
   - Visual indicators for payment status
   - Progress bars for partial payments

## Portlet Configuration

### portlet.xml Configuration

```xml
<portlet>
    <portlet-name>Payments</portlet-name>
    <display-name>Payments</display-name>
    <portlet-class>com.alepo.se.administrator.portlet.GenericPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/payments/payments_list.jsp</value>
    </init-param>
    <supports>
        <mime-type>text/html</mime-type>
        <portlet-mode>view</portlet-mode>
    </supports>
    <resource-bundle>content.Language</resource-bundle>
    <security-role-ref>
        <role-name>administrator</role-name>
    </security-role-ref>
</portlet>
```

### liferay-portlet.xml Settings

```xml
<portlet>
    <portlet-name>Payments</portlet-name>
    <icon>/icon.png</icon>
    <configuration-action-class>
        com.alepo.se.administrator.rba.RBAConfigurationAction
    </configuration-action-class>
    <header-portlet-css>/css/main.css</header-portlet-css>
    <header-portlet-javascript>/js/main.js</header-portlet-javascript>
    <css-class-wrapper>payments-portlet</css-class-wrapper>
</portlet>
```

### Display Category

All billing portlets are grouped under the "BILLING" category in the Liferay Add Panel for easy discovery and organization.

## API Documentation

### Portlet Actions and Render Methods

#### ViewInvoicePortlet Actions

```java
public void downloadInvoice(ResourceRequest resourceRequest, ResourceResponse resourceResponse) {
    // Extracts invoice ID from request
    // Generates PDF using BIRT reporting
    // Streams PDF to response
}

public void emailInvoice(ActionRequest request, ActionResponse response) {
    // Validates email address
    // Generates invoice PDF
    // Sends email with attachment
}

public void viewPaymentAllocation(RenderRequest request, RenderResponse response) {
    // Loads payment allocations for invoice
    // Displays allocation details
}
```

### AJAX Endpoints

#### Payment Processing
```javascript
// Create payment
$.ajax({
    url: "<%=createPaymentURL%>",
    type: "POST",
    data: {
        "subscriberId": subscriberId,
        "amount": amount,
        "paymentMethod": method,
        "referenceNumber": reference
    }
});
```

#### Invoice Operations
```javascript
// Download invoice
window.location.href = "<%=downloadURL%>&invoiceId=" + invoiceId;

// Email invoice
$.post("<%=emailURL%>", {
    "invoiceId": invoiceId,
    "emailAddress": email
});
```

### Request/Response Patterns

All AJAX requests follow a standard pattern:
- Request: Form data or JSON payload
- Response: JSON with status and message
- Success: `{"status": "success", "message": "Operation completed"}`
- Error: `{"status": "error", "message": "Error description"}`

## Implementation Details

### ViewInvoicePortlet.java

This custom portlet implementation handles invoice-related operations:

```java
@Override
public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) 
        throws IOException, PortletException {
    
    String cmd = ParamUtil.getString(resourceRequest, "cmd");
    
    if ("downloadInvoice".equals(cmd)) {
        // Generate invoice PDF using BIRT
        String invoiceNumber = ParamUtil.getString(resourceRequest, "invoiceNumber");
        DelegateContext context = new DelegateContext();
        context.setValue("operationCode", "downloadInvoice");
        context.setValue("invoiceNumber", invoiceNumber);
        
        DelegateResponse response = DelegateHandler.getInstance().process(context);
        
        if (response.isSucceeded()) {
            byte[] pdfContent = (byte[]) response.getValue("pdfContent");
            // Stream PDF to response
        }
    }
}
```

### Payment List Implementation (payments_list.jsp)

```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTablePayments"
    entityClass="<%=Payment.class.getName()%>"
    languageKeyPrefix="PAYMENT"
    datatableColumns="paymentIndex,paymentId,subscriberId,amount,paymentMethod,paymentDate,status"
    searchColumns="paymentId,subscriberId,[d]paymentDate,paymentMethod,status"
    hiddenColumnsIndex="0"
    queryId="payments.list"
    sAjaxSource="<%=paymentsResourceURL.toString()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    addVisible="true"
    deleteVisible="false">
    
    <searchColumnValues columnName="paymentMethod">
        =All,<%=paymentMethods%>
    </searchColumnValues>
    
    <fnrender columnIndex="3">
        return formatCurrency(row['amount']);
    </fnrender>
    
    <fnrender columnIndex="6">
        if(row['status'] == 'COMPLETED') {
            return '<span class="badge badge-success">Completed</span>';
        } else if(row['status'] == 'REVERSED') {
            return '<span class="badge badge-danger">Reversed</span>';
        }
        return row['status'];
    </fnrender>
</alepo-datatable:datatable>
```

### Cash Register Implementation

The cash register functionality includes real-time balance tracking:

```jsp
<script>
function updateCashRegisterStatus(registerId, status) {
    $.ajax({
        url: "<%=updateStatusURL%>",
        type: "POST",
        data: {
            "registerId": registerId,
            "status": status
        },
        success: function(result) {
            if(result.status == 'success') {
                oTableCashRegister.draw(false);
                showSuccessMessage(result.message);
            }
        }
    });
}
</script>
```

### Role-Based Field Access

All form fields automatically apply role-based permissions:

```jsp
<alepo-core:div class="row">
    <alepo-core:div class="col-md-6">
        <label><alepo-core:message key="AMOUNT"/></label>
        <alepo-core:input name="amount" class="required number" />
    </alepo-core:div>
    <alepo-core:div class="col-md-6" dependson="showPaymentMethod">
        <label><alepo-core:message key="PAYMENT_METHOD"/></label>
        <alepo-core:select name="paymentMethod" class="required">
            <!-- Options populated from system configurations -->
        </alepo-core:select>
    </alepo-core:div>
</alepo-core:div>
```

## User Interface & Workflows

### Invoice Management Workflow

1. **View Invoices**
   - User searches for invoices using multiple criteria
   - Results displayed in paginated datatable
   - Click on invoice number for details

2. **Download Invoice**
   - Click download icon
   - System generates PDF using BIRT
   - Browser downloads PDF file

3. **Email Invoice**
   - Click email icon
   - Enter/confirm email address
   - System sends invoice as attachment

### Payment Processing Workflow

1. **Record Payment**
   - Click "Add Payment" button
   - Fill payment details form
   - Select payment method
   - Submit for processing

2. **Allocate Payment**
   - System automatically allocates to oldest invoices
   - Manual allocation available for specific invoices
   - View allocation details

3. **Reverse Payment** (Admin only)
   - Select payment from list
   - Click reverse action
   - Confirm reversal
   - System updates balances

### Cash Register Workflow

1. **Clock In**
   - Select cash register
   - Enter opening balance
   - System records clock-in time

2. **Process Transactions**
   - Add money for customer payments
   - Withdraw for refunds/expenses
   - System tracks running balance

3. **Clock Out**
   - Review day's transactions
   - Confirm closing balance
   - System generates daily report

## Usage Examples

### Creating a Payment

```jsp
<!-- From payments_form.jsp -->
<form id="payment-form" action="${createPaymentURL}" method="POST">
    <alepo-core:input type="hidden" name="subscriberId" value="<%=subscriberId%>" />
    
    <alepo-core:div class="form-group">
        <label><alepo-core:message key="AMOUNT"/></label>
        <alepo-core:input name="amount" class="required number" />
    </alepo-core:div>
    
    <alepo-core:div class="form-group">
        <label><alepo-core:message key="PAYMENT_METHOD"/></label>
        <alepo-core:configselect name="paymentMethod" 
            configGroup="PAYMENT" 
            configKey="PAYMENT_METHODS" />
    </alepo-core:div>
    
    <alepo-core:submit languageKey="SAVE_PAYMENT" />
</form>
```

### Viewing Invoice with Payment Allocation

```java
// From ViewInvoicePortlet.java
DelegateContext ctx = new DelegateContext();
ctx.setValue("operationCode", "getInvoiceWithAllocations");
ctx.setValue("invoiceId", invoiceId);

DelegateResponse response = DelegateHandler.getInstance().process(ctx);

if (response.isSucceeded()) {
    Invoice invoice = (Invoice) response.getValue("invoice");
    List<PaymentAllocation> allocations = 
        (List<PaymentAllocation>) response.getValue("allocations");
    
    request.setAttribute("invoice", invoice);
    request.setAttribute("allocations", allocations);
}
```

### Manual Balance Adjustment

```jsp
<!-- From manualBilling_form.jsp -->
<script>
function performAdjustment() {
    var adjustmentData = {
        "subscriberId": $("#subscriberId").val(),
        "adjustmentType": $("input[name='adjustmentType']:checked").val(),
        "amount": $("#amount").val(),
        "reason": $("#reason").val()
    };
    
    $.ajax({
        url: "<%=adjustmentURL%>",
        type: "POST",
        data: adjustmentData,
        success: function(result) {
            if(result.status == 'success') {
                showSuccessMessage("Adjustment completed successfully");
                oTableAdjustments.draw(false);
            }
        }
    });
}
</script>
```

## Dependencies

### Module-specific Dependencies

```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly project(":modules:billing:billing-api")
    compileOnly project(":modules:subscriber-management:subscriber-management-api")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly project(":modules:utils")
    compileOnly group: "commons-lang", name: "commons-lang"
    
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder"
}
```

### Inter-module Dependencies

1. **billing-api**: Core billing entities and services
2. **subscriber-management-api**: Customer data access
3. **administrator-api**: Base portlet functionality and RBA
4. **utils**: Common utilities and helpers

### Required Liferay Services

- PortalUtil for request/response handling
- ThemeDisplay for context information
- LanguageUtil for internationalization
- UserLocalService for user information

### Frontend Libraries

- jQuery 3.x for DOM manipulation
- jQuery Validator for form validation
- jQuery UI for date pickers
- DataTables for grid functionality
- Bootstrap 4.x for UI framework
- Font Awesome 5.x for icons

## Configuration

### Module-specific Configuration

1. **System Configurations Required**
   ```
   PAYMENT.PAYMENT_METHODS = Cash,CreditCard,BankTransfer,Cheque
   BILLING.CURRENCY_SYMBOL = $
   BILLING.VAT_PERCENTAGE = 15
   BILLING.INVOICE_PATH = /opt/alepo/invoices/
   ```

2. **Portlet Preferences**
   - Items per page in datatables
   - Default search criteria
   - Email templates

### Environment-specific Settings

- **Development**: Enable detailed logging
- **Production**: Optimize caching, disable debug

### Theme and Styling Configurations

- Custom CSS variables for branding
- Configurable color schemes
- Responsive breakpoints

## Development & Deployment

### Module Build Process

```bash
# Build the module
cd ase/
./gradlew :modules:billing-web:build

# Deploy to Liferay
./gradlew :modules:billing-web:deploy

# Build with CSS compilation
./gradlew :modules:billing-web:buildCSS

# Clean and rebuild
./gradlew :modules:billing-web:clean :modules:billing-web:build
```

### Asset Compilation

CSS files are automatically compiled from SCSS sources during the build process using Liferay's CSS Builder.

### Deployment Requirements

1. Ensure billing-api and dependent modules are deployed
2. Configure system settings before first use
3. Set up role permissions in database
4. Deploy BIRT report templates
5. Configure email server settings

### Development Tips

1. Use Liferay's Developer Mode for faster JSP updates
2. Enable browser console for JavaScript debugging
3. Check server logs for backend errors
4. Use Chrome DevTools for AJAX debugging
5. Test with different user roles for RBA validation

## Best Practices

1. **Always use Alepo taglibs** for form fields to ensure role-based access control
2. **Implement proper error handling** with user-friendly messages
3. **Use AJAX for better UX** but provide fallbacks
4. **Validate on both client and server** sides
5. **Follow established patterns** for consistency
6. **Log financial operations** for audit trails
7. **Test with multiple currencies** if multi-currency is enabled
8. **Ensure proper decimal handling** for financial calculations
9. **Use transactions** for financial operations
10. **Implement proper security** for sensitive operations

## Troubleshooting

### Common Issues

1. **DataTable not loading**: Check AJAX URL and query ID
2. **Fields not visible**: Verify role permissions in database
3. **PDF generation fails**: Check BIRT configuration and templates
4. **Email not sending**: Verify SMTP settings
5. **Currency display issues**: Check system configurations

### Debug Tips

- Enable SQL logging to see generated queries
- Use browser network tab for AJAX debugging
- Check `portletMapClass` in console for RBA issues
- Verify pipeline execution in server logs
- Test operations with different user roles

## Module Status

This module is production-ready and actively maintained as part of the ASE platform. It provides comprehensive billing functionality that has been tested in multi-tenant production environments handling millions of transactions.

Future enhancements may include:
- Enhanced reporting capabilities
- Mobile-responsive improvements
- Real-time payment gateway integrations
- Advanced billing analytics
- Blockchain payment support

For additional information, refer to the ASE platform documentation or contact the development team.