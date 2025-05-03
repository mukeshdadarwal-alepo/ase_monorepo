<%-- Schema Table Viewer JSP for Webhook Configuration --%>
<%-- This file should NOT include init.jsp or init_RoleBasedAccess.jsp to avoid duplicate definitions --%>

<style>
/* Only keeping minimal custom styles needed for schema table functionality */
.schema-table-overlay {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.5);
    z-index: 9999;
    display: none;
    overflow-y: auto;
}

.schema-table-container {
    position: relative;
    width: 90%;
    max-width: 1200px;
    margin: 50px auto;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.2);
}

.schema-table-close {
    font-size: 24px;
    font-weight: bold;
    cursor: pointer;
    position: absolute;
    right: 20px;
    top: 15px;
}

.schema-table-content {
    padding: 0 20px 20px 20px;
    max-height: 70vh;
    overflow-y: auto;
}

.schema-tabs {
    display: flex;
    border-bottom: 1px solid #ddd;
    margin-bottom: 20px;
    overflow-x: auto;
    white-space: nowrap;
}

.schema-tab-button {
    background: none;
    border: none;
    padding: 12px 18px;
    cursor: pointer;
    font-size: 14px;
    border-bottom: 2px solid transparent;
    transition: all 0.3s;
}

.schema-tab-button.active {
    border-bottom: 2px solid var(--alepo-color400);
    font-weight: bold;
}

.schema-tab-content {
    display: none;
}

/* Fix table styles to match screenshot */
.schema-table-content table {
    width: 100%;
    border-collapse: collapse;
}

.schema-table-content table th {
    text-align: left;
    padding: 10px 15px;
    font-weight: 600;
    background-color: #f5f5f5;
    border: 1px solid #ddd;
}

.schema-table-content table td {
    padding: 10px 15px;
    border: 1px solid #ddd;
    vertical-align: top;
}

/* Override any default row styles */
.schema-table-content table tr {
    background: transparent;
}

.schema-table-content .schema-close-btn {
    margin-top: 20px;
    text-align: right;
}
  
.moon .schema-table-content table th {
background-color: var(--alepo-background) !important;
} 
.moon .schema-tab-button { 
 	color: var(--nav-text-color) !important;
}
.moon .schema-tab-button .active{ 
	color: var(--nav-text-color) !important;
}
</style>

<script type="text/javascript">
//Schema data - variable definitions and descriptions
var schemaData = {
    subscriber: [
        { property: "subscriberIndex", param: "{{subscriber.subscriberIndex}}", desc: "Index of the user." },
        { property: "subscriberId", param: "{{subscriber.subscriberId}}", desc: "Unique identifier for the user." },
        { property: "location", param: "{{subscriber.location}}", desc: "Location of the user." },
        { property: "encryptedPassword", param: "{{subscriber.encryptedPassword}}", desc: "Password of the user (encrypted)." },
        { property: "expiryDate", param: "{{subscriber.expiryDate}}", desc: "User expiry date." },
        { property: "startDate", param: "{{subscriber.startDate}}", desc: "Users Start Date." },
        { property: "userActive", param: "{{subscriber.userActive}}", desc: "Current status of the user." },
        { property: "referralDiscountProcessed", param: "{{subscriber.referralDiscountProcessed}}", desc: "1 if referral discount has been processed for that user." },
        { property: "billingPolicyIndex", param: "{{subscriber.billingPolicyIndex}}", desc: "Index of the account type used by this user." },
        { property: "userPaymentBalance", param: "{{subscriber.userPaymentBalance}}", desc: "Current payment balance of the user." },
        { property: "lockout", param: "{{subscriber.lockout}}", desc: "If set to 1, User Lockout is enabled." },
        { property: "lockoutTime", param: "{{subscriber.lockoutTime}}", desc: "The Lockout Duration in minutes." },
        { property: "lockoutCount", param: "{{subscriber.lockoutCount}}", desc: "The number of rejects needed for user to get Lockout." },
        { property: "gracePeriodExpiration", param: "{{subscriber.gracePeriodExpiration}}", desc: "Date when the User account will expire if it has debts exceeding the Max Debt settings." },
        { property: "gracePeriodDays", param: "{{subscriber.gracePeriodDays}}", desc: "Days after a rejected/pending payment a customer is allowed to stay active." },
        { property: "referralCount", param: "{{subscriber.referralCount}}", desc: "Count of the users referred by this user." },
        { property: "referredByUserIndex", param: "{{subscriber.referredByUserIndex}}", desc: "Index of the user that this user was referred by." },
        { property: "billingCycle", param: "{{subscriber.billingCycle}}", desc: "The count of the billing cycle that the user is in currently." },
        { property: "planIndex", param: "{{subscriber.planIndex}}", desc: "Index of the plan used by the user." },
        { property: "depositPaid", param: "{{subscriber.depositPaid}}", desc: "The deposit paid by the user." },
        { property: "oldPlanIndex", param: "{{subscriber.oldPlanIndex}}", desc: "Index of the plan that was used by the user in case he was switched." },
        { property: "passwordEncryptionMethod", param: "{{subscriber.passwordEncryptionMethod}}", desc: "Algorithm used to encrypt the password." },
        { property: "userTokens", param: "{{subscriber.userTokens}}", desc: "Tokens associated with the user." },
        { property: "enableSelfCare", param: "{{subscriber.enableSelfCare}}", desc: "Flag to allow selfcare access to the user." },
        { property: "forceChangePassword", param: "{{subscriber.forceChangePassword}}", desc: "Flag to force the user to change the password on the next logon to selfcare." },
        { property: "suspensionEndDate", param: "{{subscriber.suspensionEndDate}}", desc: "The date on which the user unfreezed account." },
        { property: "hotlineStatus", param: "{{subscriber.hotlineStatus}}", desc: "Value indicating that the user has to be re-directed to a notification portal." },
        { property: "barringStatus", param: "{{subscriber.barringStatus}}", desc: "Flag to indicate if the users service is blocked or unblocked by AAA." },
        { property: "customField1", param: "{{subscriber.customField1}}", desc: "PRIMARYPRICEPLAN field." },
        { property: "customField2", param: "{{subscriber.customField2}}", desc: "DEALERCODE field." },
        { property: "customField3", param: "{{subscriber.customField3}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField4", param: "{{subscriber.customField4}}", desc: "Disruptive Flag. Called as WatchedUserStatus in Alepo SE." },
        { property: "customField5", param: "{{subscriber.customField5}}", desc: "Generic custom field for project specific implementation." },
        { property: "lastModify", param: "{{subscriber.lastModify}}", desc: "When any updates happen to the user profile, this field is updated." },
        { property: "lastLoginTime", param: "{{subscriber.lastLoginTime}}", desc: "Last login time of user." },
        { property: "firstLogon", param: "{{subscriber.firstLogon}}", desc: "FIRSTLOGON DATE." },
        { property: "accountStatus", param: "{{subscriber.accountStatus}}", desc: "The status of user account." },
        { property: "firstActivationDate", param: "{{subscriber.firstActivationDate}}", desc: "The date when user was first time activated." },
        { property: "companyId", param: "{{subscriber.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    subscriberDetail: [
        { property: "userIndex", param: "{{subscriberDetail.userIndex}}", desc: "Index of the user." },
        { property: "firstName", param: "{{subscriberDetail.firstName}}", desc: "First name of the user." },
        { property: "middleName", param: "{{subscriberDetail.middleName}}", desc: "Middle name of the user." },
        { property: "lastName", param: "{{subscriberDetail.lastName}}", desc: "Last name of the user." },
        { property: "company", param: "{{subscriberDetail.company}}", desc: "Company name of the user." },
        { property: "address1", param: "{{subscriberDetail.address1}}", desc: "Address line 1 (stores Address1+Address2 for first address)." },
        { property: "address2", param: "{{subscriberDetail.address2}}", desc: "Address line 2 (stores Address3+Address4 for first address)." },
        { property: "city", param: "{{subscriberDetail.city}}", desc: "City of the user." },
        { property: "state", param: "{{subscriberDetail.state}}", desc: "State of the user." },
        { property: "country", param: "{{subscriberDetail.country}}", desc: "Country of the user." },
        { property: "zip", param: "{{subscriberDetail.zip}}", desc: "Zip code of the user." },
        { property: "phoneHome", param: "{{subscriberDetail.phoneHome}}", desc: "Home phone number of the user." },
        { property: "phoneWork", param: "{{subscriberDetail.phoneWork}}", desc: "Work phone number of the user." },
        { property: "phoneFax", param: "{{subscriberDetail.phoneFax}}", desc: "Fax number of the user." },
        { property: "email", param: "{{subscriberDetail.email}}", desc: "Email address of the user." },
        { property: "createDate", param: "{{subscriberDetail.createDate}}", desc: "Date on which the user was created in the system." },
        { property: "lastModify", param: "{{subscriberDetail.lastModify}}", desc: "Date and time at which the user account was last modified." },
        { property: "newUser", param: "{{subscriberDetail.newUser}}", desc: "If set to 1 or -1, the user is new and not approved yet; if 0, user is approved." },
        { property: "taxType", param: "{{subscriberDetail.taxType}}", desc: "Index of tax type associated with this user." },
        { property: "creditCardType", param: "{{subscriberDetail.creditCardType}}", desc: "Index of the users credit card type." },
        { property: "mobile", param: "{{subscriberDetail.mobile}}", desc: "Users mobile number." },
        { property: "dateOfBirth", param: "{{subscriberDetail.dateOfBirth}}", desc: "Date of Birth of user." },
        { property: "gender", param: "{{subscriberDetail.gender}}", desc: "Gender of user." },
        { property: "userCategory", param: "{{subscriberDetail.userCategory}}", desc: "User category (e.g., Home, Commercial)." },
        { property: "userIdentificationNo", param: "{{subscriberDetail.userIdentificationNo}}", desc: "A user identification like SSN number or passport number." },
        { property: "language", param: "{{subscriberDetail.language}}", desc: "The language used by the user." },
        { property: "preferredCurrency", param: "{{subscriberDetail.preferredCurrency}}", desc: "Users preferred currency for invoice and payments." },
        { property: "companyId", param: "{{subscriberDetail.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    service: [
        { property: "serviceTransactionIndex", param: "{{service.serviceTransactionIndex}}", desc: "Index of the Add-On Service Transaction." },
        { property: "serviceOptionIndex", param: "{{service.serviceOptionIndex}}", desc: "Index of the Service option." },
        { property: "serviceIndex", param: "{{service.serviceIndex}}", desc: "Index of the Add-On Service used by the user." },
        { property: "userIndex", param: "{{service.userIndex}}", desc: "Index of the user associated with the service transaction." },
        { property: "servicePurchaseDate", param: "{{service.servicePurchaseDate}}", desc: "Date on which the service is purchased." },
        { property: "serviceActivationDate", param: "{{service.serviceActivationDate}}", desc: "Date on which the service is activated." },
        { property: "startDate", param: "{{service.startDate}}", desc: "Date on which the user has purchased the Add-On Service." },
        { property: "endDate", param: "{{service.endDate}}", desc: "Date on which the user has cancelled the Add-On Service." },
        { property: "inputData1", param: "{{service.inputData1}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData2", param: "{{service.inputData2}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData3", param: "{{service.inputData3}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "provisioningStatus", param: "{{service.provisioningStatus}}", desc: "If set to 1 or -1, purchase was successful; if 0, not successfully purchased." },
        { property: "state", param: "{{service.state}}", desc: "State of the Service." },
        { property: "serviceCycleCount", param: "{{service.serviceCycleCount}}", desc: "Count of the billing cycle for the Add-On Service." },
        { property: "alertsCount", param: "{{service.alertsCount}}", desc: "Count of the email alert for the Add-On Service." },
        { property: "lastModify", param: "{{service.lastModify}}", desc: "Last modification date/time." },
        { property: "planIndex", param: "{{service.planIndex}}", desc: "Index of the plan." },
        { property: "subscriptionIndex", param: "{{service.subscriptionIndex}}", desc: "Index of Subscription Record." },
        { property: "suspendDate", param: "{{service.suspendDate}}", desc: "The date of suspension of services transaction." },
        { property: "barringStatus", param: "{{service.barringStatus}}", desc: "BARRING STATUS OF SERVICE." },
        { property: "item", param: "{{service.item}}", desc: "Purchased Item name." },
        { property: "companyId", param: "{{service.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    bill: [
        { property: "billIndex", param: "{{bill.billIndex}}", desc: "Unique index of the bill." },
        { property: "billType", param: "{{bill.billType}}", desc: "Entity type for which the bill was raised: user/group/proxy." },
        { property: "userIndex", param: "{{bill.userIndex}}", desc: "Index of the entity for which the bill was raised." },
        { property: "billStartDate", param: "{{bill.billStartDate}}", desc: "Start date of the invoice that was generated." },
        { property: "billEndDate", param: "{{bill.billEndDate}}", desc: "End date of the invoice that was generated." },
        { property: "createDate", param: "{{bill.createDate}}", desc: "Date on which the invoice was generated." },
        { property: "emailed", param: "{{bill.emailed}}", desc: "If set to 1, email the invoice to the user." },
        { property: "emailedSessions", param: "{{bill.emailedSessions}}", desc: "If set to 1, email the Session Report." },
        { property: "paymentNumber", param: "{{bill.paymentNumber}}", desc: "The payment ID for post amount." },
        { property: "total", param: "{{bill.total}}", desc: "Total Bill amount." },
        { property: "subTotal", param: "{{bill.subTotal}}", desc: "Subtotal amount." },
        { property: "dueDate", param: "{{bill.dueDate}}", desc: "Bill payment due date." },
        { property: "unpaidAmount", param: "{{bill.unpaidAmount}}", desc: "Amount unpaid by the user." },
        { property: "status", param: "{{bill.status}}", desc: "Flag used to decide whether invoice is cancelled, transferred or active." },
        { property: "companyId", param: "{{bill.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    payment: [
        { property: "paymentNumber", param: "{{payment.paymentNumber}}", desc: "Number of the Payment that was made." },
        { property: "paymentMethod", param: "{{payment.paymentMethod}}", desc: "The Payment Method referred from PaymentMethod Table." },
        { property: "createDate", param: "{{payment.createDate}}", desc: "The Date on which the payment was made." },
        { property: "userIndex", param: "{{payment.userIndex}}", desc: "The UserIndex of the user who made the payment." },
        { property: "amount", param: "{{payment.amount}}", desc: "The Amount of Payment." },
        { property: "remark", param: "{{payment.remark}}", desc: "The Remark or description of payment." },
        { property: "exported1", param: "{{payment.exported1}}", desc: "If set to 1, the payment is exported." },
        { property: "prepayCardId", param: "{{payment.prepayCardId}}", desc: "The Prepay Card ID used to make the payment transaction." },
        { property: "paymentId", param: "{{payment.paymentId}}", desc: "External identifier for the payment." },
        { property: "paymentReceiver", param: "{{payment.paymentReceiver}}", desc: "ID of the agent/person receiving the payment." },
        { property: "paymentCurrency", param: "{{payment.paymentCurrency}}", desc: "Currency in which the payment is made." },
        { property: "paymentAmount", param: "{{payment.paymentAmount}}", desc: "The Amount of Payment in foreign currency." },
        { property: "paymentCurrencyRate", param: "{{payment.paymentCurrencyRate}}", desc: "The currency exchange rate." },
        { property: "transactionFee", param: "{{payment.transactionFee}}", desc: "The Transaction fee for processing online Payment." },
        { property: "unallocatedAmount", param: "{{payment.unallocatedAmount}}", desc: "The surplus amount paid by the customer against an invoice amount." },
        { property: "companyId", param: "{{payment.companyId}}", desc: "Company ID for multi-tenancy." }
    ]
};

// Function to open the schema table
function openSchemaTable() {
    // Populate tables if not already populated
    populateSchemaTable();
    
    // Show the first tab by default
    showSchemaTab('subscriberTab');
    
    // Filter tabs based on event type
    filterTabsByEventType();
    
    // Show the schema table viewer
    document.getElementById('schemaTableViewer').style.display = 'block';
}

// Function to filter tabs based on selected event type
function filterTabsByEventType() {
    var eventType = document.getElementById('eventType') ? document.getElementById('eventType').value : '';
    var schemaContent = document.querySelector('.schema-table-content');
    var schemaTabs = document.querySelector('.schema-tabs');
    var noEventMessage = document.getElementById('noEventTypeMessage');
    
    // Check if event type is selected
    if (!eventType) {
        // Hide tabs and show message
        schemaTabs.style.display = 'none';
        
        // Create message if it doesn't exist
        if (!noEventMessage) {
            noEventMessage = document.createElement('div');
            noEventMessage.id = 'noEventTypeMessage';
            noEventMessage.className = 'alert alert-info text-center';
            noEventMessage.innerHTML = '<i class="fa fa-info-circle mr-2"></i> Please select an Event Type to view available fields.';
            schemaContent.insertBefore(noEventMessage, schemaTabs.nextSibling);
        } else {
            noEventMessage.style.display = 'block';
        }
        
        // Hide all tab contents
        document.querySelectorAll('.schema-tab-content').forEach(function(tab) {
            tab.style.display = 'none';
        });
        
        return;
    }
    
    // Event type is selected, hide message and show tabs
    if (noEventMessage) {
        noEventMessage.style.display = 'none';
    }
    schemaTabs.style.display = 'flex';
    
    // Default - show all tabs
    document.querySelectorAll('.schema-tab-button').forEach(function(button) {
        button.style.display = '';
    });
    
    // Hide all tabs first
    document.querySelectorAll('.schema-tab-button').forEach(function(button) {
        button.style.display = 'none';
    });
    
    // Show relevant tabs based on event type prefix
    if (eventType.indexOf('subscriber.') === 0) {
        // Show subscriber and subscriber detail tabs
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'subscriberTab\')"]').style.display = '';
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'subscriberDetailTab\')"]').style.display = '';
        showSchemaTab('subscriberTab'); // Select subscriber tab by default
    } 
    else if (eventType.indexOf('servicetransaction.') === 0) {
        // Show service tab
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'serviceTab\')"]').style.display = '';
        showSchemaTab('serviceTab'); // Select service tab by default
    }
    else if (eventType.indexOf('payment.') === 0) {
        // Show payment tab
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'paymentTab\')"]').style.display = '';
        showSchemaTab('paymentTab'); // Select payment tab by default
    }
    else if (eventType.indexOf('bill.') === 0) {
        // Show bill tab
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'billTab\')"]').style.display = '';
        showSchemaTab('billTab'); // Select bill tab by default
    }
    else {
        // If event type doesn't match any category, show all tabs
        document.querySelectorAll('.schema-tab-button').forEach(function(button) {
            button.style.display = '';
        });
        showSchemaTab('subscriberTab'); // Select first tab by default
    }
}

// Function to populate the schema tables
function populateSchemaTable() {
    // Populate subscriber table
    var subscriberTableBody = document.getElementById('subscriberTableBody');
    if (subscriberTableBody && subscriberTableBody.children.length === 0) {
        populateTableBody(subscriberTableBody, schemaData.subscriber);
    }
    
    // Populate subscriber detail table
    var subscriberDetailTableBody = document.getElementById('subscriberDetailTableBody');
    if (subscriberDetailTableBody && subscriberDetailTableBody.children.length === 0) {
        populateTableBody(subscriberDetailTableBody, schemaData.subscriberDetail);
    }
    
    // Populate service table
    var serviceTableBody = document.getElementById('serviceTableBody');
    if (serviceTableBody && serviceTableBody.children.length === 0) {
        populateTableBody(serviceTableBody, schemaData.service);
    }
    
    // Populate bill table
    var billTableBody = document.getElementById('billTableBody');
    if (billTableBody && billTableBody.children.length === 0) {
        populateTableBody(billTableBody, schemaData.bill);
    }
    
    // Populate payment table
    var paymentTableBody = document.getElementById('paymentTableBody');
    if (paymentTableBody && paymentTableBody.children.length === 0) {
        populateTableBody(paymentTableBody, schemaData.payment);
    }
}

// Helper function to populate a table body with schema data
function populateTableBody(tableBody, data) {
    data.forEach(function(item) {
        var row = document.createElement('tr');
        
        // Property cell - first column
        var propertyCell = document.createElement('td');
        propertyCell.textContent = item.property;
        
        // Key cell (previously parameter)
        var keyCell = document.createElement('td');
        keyCell.textContent = item.param;
        
        // Description cell
        var descCell = document.createElement('td');
        descCell.textContent = item.desc;
        
        row.appendChild(propertyCell);
        row.appendChild(keyCell);
        row.appendChild(descCell);
        tableBody.appendChild(row);
    });
}

// Function to switch between schema tabs
function showSchemaTab(tabId) {
    // Hide all tabs
    var tabContents = document.querySelectorAll('.schema-tab-content');
    tabContents.forEach(function(tab) {
        tab.style.display = 'none';
    });
    
    // Remove active class from all tab buttons
    var tabButtons = document.querySelectorAll('.schema-tab-button');
    tabButtons.forEach(function(button) {
        button.classList.remove('active');
    });
    
    // Show the selected tab
    document.getElementById(tabId).style.display = 'block';
    
    // Add active class to the clicked button
    var activeButton = document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'' + tabId + '\')"]');
    if (activeButton) {
        activeButton.classList.add('active');
    }
}

// Initialize the schema table controls
function initSchemaTableViewer() {
    // Close button in the header
    var closeBtn = document.querySelector('.schema-table-close');
    if (closeBtn) {
        closeBtn.addEventListener('click', function() {
            document.getElementById('schemaTableViewer').style.display = 'none';
        });
    }
    
    // Close button in the footer
    var closeSchemaBtn = document.getElementById('closeSchemaBtn');
    if (closeSchemaBtn) {
        closeSchemaBtn.addEventListener('click', function() {
            document.getElementById('schemaTableViewer').style.display = 'none';
        });
    }
    
    // Add event listener to event type dropdown to update schema tabs when changed
    var eventTypeSelect = document.getElementById('eventType');
    if (eventTypeSelect) {
        eventTypeSelect.addEventListener('change', function() {
            // If the schema table is currently visible, update the tabs
            if (document.getElementById('schemaTableViewer').style.display === 'block') {
                filterTabsByEventType();
            }
        });
    }
}
</script>

<!-- Schema Table Viewer Modal -->
<alepo-core:div id="schemaTableViewer" class="schema-table-overlay" style="display:none;">
    <alepo-core:div class="schema-table-container card">
        <alepo-core:div class="card-body">
            <h4 class="card-header"><liferay-ui:message key="FIELD_REFERENCE" /></h4>
            <span class="schema-table-close">&times;</span>
        </alepo-core:div>
        
        <alepo-core:div class="schema-table-content card-body">
            <alepo-core:div class="schema-tabs">
                <button class="schema-tab-button active" onclick="showSchemaTab('subscriberTab')">Subscriber</button>
                <button class="schema-tab-button" onclick="showSchemaTab('subscriberDetailTab')">Subscriber Details</button>
                <button class="schema-tab-button" onclick="showSchemaTab('serviceTab')">Service</button>
                <button class="schema-tab-button" onclick="showSchemaTab('billTab')">Bill</button>
                <button class="schema-tab-button" onclick="showSchemaTab('paymentTab')">Payment</button>
            </alepo-core:div>
            
            <alepo-core:div id="subscriberTab" class="schema-tab-content">
                <table>
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Key</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="subscriberTableBody">
                        <!-- Content populated dynamically -->
                    </tbody>
                </table>
            </alepo-core:div>
            
            <alepo-core:div id="subscriberDetailTab" class="schema-tab-content" style="display:none;">
                <table>
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Key</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="subscriberDetailTableBody">
                        <!-- Content populated dynamically -->
                    </tbody>
                </table>
            </alepo-core:div>
            
            <alepo-core:div id="serviceTab" class="schema-tab-content" style="display:none;">
                <table>
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Key</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="serviceTableBody">
                        <!-- Content populated dynamically -->
                    </tbody>
                </table>
            </alepo-core:div>
            
            <alepo-core:div id="billTab" class="schema-tab-content" style="display:none;">
                <table>
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Key</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="billTableBody">
                        <!-- Content populated dynamically -->
                    </tbody>
                </table>
            </alepo-core:div>
            
            <alepo-core:div id="paymentTab" class="schema-tab-content" style="display:none;">
                <table>
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Key</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="paymentTableBody">
                        <!-- Content populated dynamically -->
                    </tbody>
                </table>
            </alepo-core:div>
            
            <alepo-core:div class="schema-close-btn">
                <button class="cancel-button" type="button" id="closeSchemaBtn">Close</button>
            </alepo-core:div>
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>