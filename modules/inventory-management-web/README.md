# Inventory Management Web Module

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green.svg)

**Module Type:** Web Layer

## Module Overview

The Inventory Management Web module provides a comprehensive user interface for managing inventory operations within the Alepo Service Enabler (ASE) platform. This module implements multiple Liferay portlets that enable users to manage inventory repositories, process sales transactions, handle returns, configure policies, and track stock movements across different locations.

Built on top of the Liferay 7.4.2 framework, this web module serves as the presentation layer for the inventory management system, providing role-based access control, dynamic data tables, and seamless integration with the underlying service layer for all inventory-related operations.

## Module Features

- **Inventory Repository Management** - Complete CRUD operations for inventory items with bulk transfer capabilities
- **Sales and Order Processing** - Shopping cart functionality with multiple payment method support
- **Stock Transfer Management** - Transfer inventory between warehouses and locations
- **Return Processing** - Handle sales returns and inventory returns with receipt generation
- **Policy Configuration** - Configure inventory sales policies and stock transfer policies
- **Tax and Discount Management** - Set up tax rates and discounts for inventory types
- **Airtime Reversal** - Specialized functionality for reversing airtime transactions
- **Role-Based Access Control** - Field-level permissions based on user roles
- **Bulk Operations** - Import/export inventory data and bulk status updates
- **Real-time Stock Tracking** - Monitor inventory levels and movements
- **Report Generation** - Generate PDFs for stock transfers and sales receipts

## Architecture & Components

### Module-Level Architecture

The module follows a standard Liferay portlet architecture with JSP-based views and action classes:

```
inventory-management-web/
├── src/main/java/                 # Java action classes
│   └── com/alepo/se/crm/inventory/web/
│       ├── InventoryRepositoryAction.java
│       ├── DispatchInvoiceAction.java
│       ├── InventoryReturnAction.java
│       └── ReturnDetail.java
├── src/main/webapp/              # Web resources
│   ├── inventory/                # JSPs organized by portlet
│   ├── css/                      # Stylesheets
│   ├── js/                       # JavaScript files
│   └── init.jsp                  # Common initialization
├── portlet.xml                   # Portlet definitions
└── liferay-portlet.xml          # Liferay-specific config
```

### Key Classes and Responsibilities

#### Action Classes

**InventoryRepositoryAction.java**
- Main controller for inventory repository operations
- Handles inventory viewing, transfers, and bulk operations
- Supports file upload for bulk inventory transfers

```java
public class InventoryRepositoryAction extends GenericPortlet {
    
    @Override
    public ActionResponseClass processSpecific(ActionRequestExt request, String cmd) {
        if ("inventoryTransfer".equals(cmd)) {
            // Process inventory transfer
            DelegateContext ctx = new DelegateContext();
            ctx.setValue("inventoryRepositoryIndex", index);
            ctx.setValue("transferToWarehouse", warehouseIndex);
            return DelegateHandler.getInstance().process(ctx);
        }
    }
}
```

**DispatchInvoiceAction.java**
- Manages sales dispatch and inventory sales
- Integrates recharge functionality for specific inventory types
- Generates sales receipts and handles order processing

**InventoryReturnAction.java**
- Processes inventory returns and dispatch order management
- Generates return receipts using BIRT reporting
- Handles refund calculations and return validations

### MVC Pattern Implementation

The module follows the Liferay MVC pattern:

1. **Controller** - Action classes handle requests and business logic delegation
2. **Model** - Integration with service layer entities (InventoryRepository, DispatchOrder, etc.)
3. **View** - JSP files with Alepo custom taglibs for UI rendering

### Data Flow

1. User interacts with JSP view
2. Form submission/action triggers portlet action method
3. Action class prepares DelegateContext with parameters
4. Pipeline operation executes business logic via DelegateHandler
5. Response updates view with results

## Frontend Components

### JSP Organization

Each portlet has its own directory with standardized JSP files:

```
inventory/
├── inventoryrepository_view.jsp    # Main entry point
├── inventoryrepository_list.jsp    # DataTable listing
├── inventoryrepository_form.jsp    # Add/Edit form
├── transferinventory_popup.jsp     # Transfer popup
└── bulkinventory_transfer.jsp      # Bulk transfer form
```

### JavaScript Components

**inventoryrepository.js**
- Inventory type change handling
- Transfer validation logic
- Bulk selection management
- State-based UI updates

```javascript
function transferInventory(actionURL, resourceURL) {
    var checkedCount = $('#oTableInventory :input[name^="inventoryArray"]:checked').length;
    if (checkedCount < 1) {
        showErrorAlert('', 'Select atleast one inventory');
        return;
    }
    // Transfer logic
}
```

**sales.js**
- Shopping cart management
- Payment processing
- Order placement logic
- Receipt generation

### UI Components and Patterns

**Alepo DataTable Integration**
```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableInventory" 
    entityClass="<%=InventoryRepository.class.getName()%>"
    datatableColumns="checkbox,inventoryitem,serialnumber,msisdn,status"
    queryId="inventoryrepository.list"
    searchColumns="inventoryitem,serialnumber,msisdn,status">
    
    <fnrender columnIndex="1">
        return '<a href="javascript:;" onclick="createLink('+row['inventoryrepositoryindex']+')">' 
            + row['inventoryitem'] + '</a>';
    </fnrender>
</alepo-datatable:datatable>
```

**Role-Based Form Fields**
```jsp
<alepo-core:div class="col-md-6 pb-2" dependson="inventoryItem">
    <label><alepo-core:message key="INVENTORY_ITEM"/> *</label>
    <alepo-core:input name="inventoryItem" class="required" maxlength="50"/>
</alepo-core:div>
```

## Portlet Configuration

### Portlet Definitions (portlet.xml)

The module defines 10 portlets:

1. **inventoryrepository** - Core inventory management
2. **inventorytype** - Inventory type configuration
3. **stocktransfer** - Stock transfer operations
4. **inventorysale** - Sales processing interface
5. **dispatchorder** - Order dispatch management
6. **inventorytypetaxdiscount** - Tax/discount configuration
7. **salesreturn** - Sales return processing
8. **returninventory** - Return inventory management
9. **airtimereversal** - Airtime reversal operations
10. **stocktransferpolicy** - Transfer policy configuration

### Liferay Configuration (liferay-portlet.xml)

Each portlet is configured with:
- Display category: `category.ase`
- Configuration action: `RBAConfigurationAction` for role-based access
- Instance capability: `false` (singleton portlets)

## API Documentation

### Portlet Actions

**Inventory Transfer Action**
```java
// Request parameters
String[] inventoryArray = request.getParameterValues("inventoryArray");
String transferToWarehouse = request.getParameter("transferToWarehouse");
String transferType = request.getParameter("transferType");

// Pipeline operation
DelegateContext ctx = new DelegateContext();
ctx.setValue("inventoryRepositoryIndex", inventoryArray);
ctx.setValue("operationCode", "inventoryTransfer");
```

**Sales Order Processing**
```java
// Create dispatch order
ctx.setValue("operationCode", "createDispatchOrder");
ctx.setValue("affiliateIndex", affiliateIndex);
ctx.setValue("dispatchItems", dispatchItems);
ctx.setValue("paymentMode", paymentMode);
```

### AJAX Endpoints

**Resource Serving for File Downloads**
```java
@Override
public void serveResource(ResourceRequest request, ResourceResponse response) {
    String resourceID = request.getResourceID();
    if ("downloadDispatchOrder".equals(resourceID)) {
        // Generate and serve PDF
    }
}
```

### JavaScript API

**DataTable Refresh**
```javascript
oTableInventory.draw(true);  // Refresh with current page
```

**Modal Popup**
```javascript
modalPopup('Transfer Inventory', url, '800', '450', "transferInventoryPopup");
```

## Implementation Details

### File Processing

The module supports bulk inventory operations through file upload:

```java
private List<InventoryRepository> processBulkInventoryTransferFile(
    ActionRequestExt request, String[] headerArray) {
    
    FileItem fileItem = request.getFileItem("uploadFile");
    List<InventoryRepository> inventoryList = new ArrayList<>();
    
    // Parse CSV/pipe-delimited file
    while ((line = reader.readLine()) != null) {
        String[] values = templateParser(line, delimiter);
        // Process each row
    }
    return inventoryList;
}
```

### Payment Processing Integration

The sales module integrates multiple payment methods:

1. **Cash** - Direct payment recording
2. **Cheque** - With cheque number and bank details
3. **Credit Card** - Card details capture (security considerations apply)
4. **Debit Card** - Similar to credit card processing

### Report Generation

Uses BIRT reporting for PDF generation:
- Stock transfer notes
- Sales receipts
- Return receipts
- Dispatch orders

### State Management

Inventory states are managed through the system:
- **Available** - Ready for sale/transfer
- **Sold** - Already sold
- **Paired** - Associated with another item
- **Blacklisted** - Blocked from operations
- **Whitelisted** - Approved for operations

## User Interface & Workflows

### Key User Workflows

1. **Inventory Addition**
   - Navigate to Inventory Repository
   - Click "Add" button
   - Fill form with inventory details
   - Submit to create inventory item

2. **Stock Transfer**
   - Select inventory items from list
   - Click "Transfer Inventory"
   - Choose destination warehouse
   - Confirm transfer

3. **Sales Process**
   - Browse inventory catalog
   - Add items to cart
   - Proceed to checkout
   - Select payment method
   - Complete order and generate receipt

4. **Return Processing**
   - View dispatch orders
   - Select items for return
   - Enter return reason
   - Process refund
   - Generate return receipt

### Form Validation

Client-side validation using jQuery Validator:
- Required field validation
- Numeric validation for quantities
- Email format validation
- Custom business rule validation

### Navigation Patterns

- List views with clickable rows for detail navigation
- Modal popups for quick actions
- Breadcrumb navigation for multi-step processes
- Tab-based organization for complex forms

## Usage Examples

### Adding Inventory Item

```jsp
<!-- Form submission -->
<form id="alepo-inventory-fm" action="<%=actionURL%>" method="post">
    <alepo-core:input name="inventoryItem" class="required"/>
    <alepo-core:input name="serialNumber" class="required alphanumeric"/>
    <alepo-core:select name="inventoryType">
        <!-- Options loaded dynamically -->
    </alepo-core:select>
    <alepo-core:submit languageKey="SAVE"/>
</form>
```

### Bulk Transfer via File

```javascript
// File upload for bulk transfer
function submitBulkTransfer() {
    var formData = new FormData($('#bulkTransferForm')[0]);
    $.ajax({
        url: actionURL,
        type: 'POST',
        data: formData,
        processData: false,
        contentType: false,
        success: function(response) {
            // Handle response
        }
    });
}
```

### DataTable Configuration

```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableDispatchOrder"
    entityClass="<%=DispatchOrder.class.getName()%>"
    queryId="dispatchorder.list"
    searchColumns="orderId,affiliateName,[d]createDate"
    addVisible="false"
    deleteVisible="false">
    
    <searchColumnValues columnName="status">
        =All,0=Pending,1=Completed,2=Cancelled
    </searchColumnValues>
</alepo-datatable:datatable>
```

## Dependencies

### Module Dependencies

- **inventory-management-api** - Entity definitions and service interfaces
- **administrator-api** - Base portlet functionality (GenericPortlet)
- **reseller-management-api** - Affiliate/reseller integration
- **utils** - Common utility functions

### Liferay Dependencies

- **com.liferay.portal.kernel** - Core portal functionality
- **com.liferay.asset** - Asset framework integration
- **javax.portlet** - Portlet API
- **javax.servlet** - Servlet API

### Frontend Libraries

- **jQuery** - DOM manipulation and AJAX
- **jQuery Validator** - Form validation
- **Alepo Taglibs** - Custom UI components
- **Bootstrap** - CSS framework (via Liferay theme)

## Configuration

### System Configurations

The module reads various system configurations:
- `inventory.auto.accept` - Auto-accept transferred inventory
- `inventory.file.delimiter` - Delimiter for bulk upload files
- `stocknote.email.template` - Email template for stock notes
- `inventory.transfer.types` - Available transfer type mappings

### Display Settings

- Portlet display category: `category.ase`
- Context path: `/inventory-management`
- Role-based field permissions configured in database tables:
  - `PortletFieldsTable`
  - `PortletFieldsPermission`

## Development & Deployment

### Build Process

```bash
cd ase/
./gradlew :modules:inventory-management-web:build
```

### Deployment

```bash
cd ase/
./gradlew :modules:inventory-management-web:deploy
```

The module will be deployed to:
`$LIFERAY_HOME/osgi/modules/inventory-management-web-[version].jar`

### Development Workflow

1. Make changes to JSPs or Java classes
2. Build the module
3. Deploy to running Liferay instance
4. Module auto-refreshes without server restart

### Asset Compilation

CSS is compiled using Liferay CSS Builder during the build process.

## Related Documentation

- Parent module documentation: `modules/inventory-management/README.md`
- Service layer API: `/docs/javadoc/inventory-management-api/`
- Pipeline workflow documentation: See administrator module
- Role-based access configuration: See administrator-web module