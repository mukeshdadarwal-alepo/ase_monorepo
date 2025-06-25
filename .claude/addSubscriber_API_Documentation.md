# AddSubscriber API - Complete Documentation

## Table of Contents
1. [API Overview](#api-overview)
2. [Authentication](#authentication)
3. [Request Parameters](#request-parameters)
4. [Response Format](#response-format)
5. [Example API Calls](#example-api-calls)
6. [Error Codes](#error-codes)
7. [Prerequisites - Dependent Data](#prerequisites---dependent-data)

## API Overview

The `addSubscriber` API is used to create new subscriber accounts in the BSS system. It supports creating individual accounts, parent-child hierarchical accounts, and accounts with various service configurations.

### Endpoint Details
- **URL**: `http://${ADMIN_SERVER_IP}:${ADMIN_SERVER_PORT}/o/rest-services/subscriber/addSubscriber`
- **Method**: POST
- **Content-Type**: application/json
- **Authentication**: Basic Authentication

## Authentication

```
Username: external
Password: password
```

## Request Parameters

### Required Parameters

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| SubscriberId | String | Unique identifier for the subscriber | "Ron123" |
| Password | String | Account password | "password" |
| ConfirmPassword | String | Must match Password field | "password" |
| ProductName | String | The plan/product to assign to the subscriber | "AnnualPlan" |

### Optional Parameters

#### Account Information

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| isMBR | Integer | Account type: 0=Individual, 1=Parent, 2=Child | 0 |
| ParentSubscriberID | String | Required if isMBR=2 (for child accounts) | "ParentUser123" |
| itemizedBill | Integer | Boolean flag for itemized billing (0 or 1) | 1 |
| contractIndex | String | For contract subscriptions | "CONTRACT001" |
| referredByUserId | String | For referral tracking | "REF12345" |
| Tags | String | Customer tags (comma-separated for multiple) | "VIP,Premium" |
| userCategory | String | User category ID | "1" |
| userSubCategory | String | User subcategory name | "Gold" |

#### Personal Information

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| FirstName | String | Subscriber's first name | "John" |
| LastName | String | Subscriber's last name | "Doe" |
| Mobile | String | Mobile number | "123456789" |
| EmailAddress | String | Email address | "john.doe@example.com" |
| DateOfBirth | String | Format: "DD-Mon-YYYY HH:MM:SS" | "01-Jan-1990 00:00:00" |
| Language | String | Preferred language | "English" |
| CompanyName | String | Company name | "Alepo Inc." |
| Passport | String | Passport number | "AB123456" |
| IdentificationNo | String | Identification number | "12345" |

#### Address Information

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| Address1 | String | Primary address | "123 Main Street" |
| Country | String | Country name | "Canada" |
| State | String | State/Province | "Alberta" |
| City | String | City name | "Calgary" |
| Zip | String | Postal code | "411111" |

#### Custom Fields

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| CUSTOMINFO1 | String | Custom field 1 | "Area1" |
| CUSTOMINFO2 | String | Custom field 2 | "Value2" |
| ... | ... | ... | ... |
| CUSTOMINFOX | String | Custom field X | "ValueX" |

#### Service Configuration

| Parameter | Type | Description | Example |
|-----------|------|-------------|---------|
| service_[ServiceName] | String | Service option selection | "service_RNCompService$100MWB=RNCompService$100MWBoption1" |
| [ServiceName]_Parameters | String | Service parameters | "RNCompService$100MWB_Parameters=IMSI=404004770001" |

## Response Format

### Success Response

```json
{
  "errorCode": "0",
  "errorMessage": "Customer successfully added.",
  "subscriberId": "Ron"
}
```

### Error Response

```json
{
  "errorCode": "ERROR_CODE",
  "errorMessage": "Error description"
}
```

## Example API Calls

### 1. Basic Subscriber Creation

```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberID=Ron&Password=password&ConfirmPassword=password&ProductName=AnnualPlan&service_RNCompService$100MWB=RNCompService$100MWBoption1&RNCompService$100MWB_Parameters=IMSI=404004770001'
```

### 2. Individual User with Itemized Bill

```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberID=Ron&Password=password&ConfirmPassword=password&ProductName=Postpaidmonthlyplan&service_RNCompService$100MWB=RNCompService$200MWBoption1&RNCompService$100MWB_Parameters=IMSI=404004770001&isMBR=0&itemizedBill=1'
```

### 3. Parent Account Creation

```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberID=ParentUser&Password=password&ConfirmPassword=password&ProductName=Postpaidmonthlyplan&service_aaaaService=aaaaServiceoption1&aaaaService_Parameters=IMSI=404004770001&isMBR=1'
```

### 4. Child Account Creation

```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberID=ChildUser&Password=password&ConfirmPassword=password&ProductName=Postpaidmonthlyplan&service_aaaaService=aaaaServiceoption1&aaaaService_Parameters=IMSI=404004770003&isMBR=2&ParentSubscriberID=ParentUser'
```

### 5. Complete User Profile

```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberId=WebserviceUser&Password=password&ConfirmPassword=password&FirstName=John&LastName=Doe&Mobile=123456789&Language=English&CompanyName=Alepo&EmailAddress=john.doe@alepo.com&Address1=123 Main St&Country=Canada&State=Alberta&City=Calgary&Zip=411111&DateOfBirth=01-Jan-1990 00:00:00&Passport=AB123456&CUSTOMINFO1=Area1&IdentificationNo=12345&ProductName=Postpaidmonthlyplan&service_aaaaService=aaaaServiceoption1&aaaaService_Parameters=IMSI=404004770001'
```

## Error Codes

| Error Code | Error Message | Description |
|------------|---------------|-------------|
| 0 | Customer successfully added | Success |
| 100000101 | Mandatory Parameter [parameterName] missing | Required parameter not provided |
| 110100006 | User already present in system | Duplicate subscriber ID |
| 110100017 | Add Customer Failed | Invalid parent subscriber or other validation failure |
| 99999999 | SERVICE_NOT_ASSOCIATED_WITH_PLAN | Service not linked to selected plan |
| 99999999 | MISSING_COMPULSORY_SERVICE_ASSOCIATED_WITH_PLAN | Required service not included |
| 401 | Unauthorized Access | Authentication failed |
| 400001005 | XSS attempt detected. Request rejected | Security validation failure |

## Prerequisites - Dependent Data

Before creating a subscriber, the following data must exist in the system:

### 1. Plans/Products
- Must be created and active in the system
- Must have associated services configured
- Must have appropriate billing policies

### 2. Services
- Must be created and associated with plans
- Service options must be defined
- Service parameters (like IMSI) must be available

### 3. Inventory Items
- SIM cards (IMSI/ICCID) must be available in inventory
- Must be in "Available" status
- Must be assigned to appropriate inventory repository

### 4. System Configurations
- Language options must be configured
- Country/State/City master data must exist
- User categories must be defined (if using categories)

---

## Dependent APIs - Creating Prerequisites

### 1. Business Plan Management APIs

#### Create Plan
- **Endpoint**: `/rest-services/generic/addPlan`
- **Method**: POST
- **Authentication**: Basic Auth (external:password)
- **Required Parameters**:
  - `PlanName`: Name of the plan
  - `BillingPolicyName`: Associated billing policy
  - `Description`: Plan description
- **Optional Parameters**:
  - `tagToken`: Tags for the plan
  - `AutoApprove`: Boolean (True/False)
  - `Active`: Boolean (True/False)
  - `AllowedAffiliates`: e.g., "All"
  - `AllowedRoles`: Roles that can access

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/addPlan \
  -d 'PlanName=Postpaid10GB&Description=10GB monthly plan&BillingPolicyName=MonthlyBilling&Active=True&AutoApprove=True'
```

#### Get Product List
- **Endpoint**: `/rest-services/generic/getProductList`
- **Method**: GET
- **Optional Parameter**: `affiliateName`

### 2. Service Management APIs

#### Create Service Definition
- **Endpoint**: `/rest-services/generic/createServiceDefinition`
- **Method**: POST
- **Required Parameters**:
  - `ServiceName`: Name of the service
  - `ServiceDescription`: Description
  - `ServiceType`: Type of service
  - `SubscriptionType`: Subscription type

#### Create Service Option
- **Endpoint**: `/rest-services/generic/createServiceOption`
- **Method**: POST
- **Required Parameters**:
  - `ServiceName`: Parent service name
  - `ServiceOptionName`: Option name
  - `SubscriptionTokens`: Token
  - `Description`: Description
  - `Active`: Boolean
  - `PurchaseOption`: e.g., "Compulsory with Plan"

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/createServiceOption \
  -d 'ServiceName=DataService&ServiceOptionName=Data100MB&SubscriptionTokens=DATA&Description=100MB Data&Active=True&PurchaseOption=Compulsory with Plan'
```

#### Create Service Parameter
- **Endpoint**: `/rest-services/generic/createServiceParameter`
- **Method**: POST
- **Required Parameters**:
  - `ServiceName`: Service name
  - `ParameterName`: e.g., "IMSI"
  - `DisplayOrder`: Numeric order
  - `AccessMode`: e.g., "Agent Only"
  - `StoreValueEntity`: e.g., "ServicesTransactions"
  - `StoreValueColumn`: e.g., "INPUTDATA1"
  - `ParameterInputControlValue`: e.g., "Select from Popup List"

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/createServiceParameter \
  -d 'ServiceName=DataService&ParameterName=IMSI&DisplayOrder=1&AccessMode=Agent Only&StoreValueEntity=ServicesTransactions&StoreValueColumn=INPUTDATA1&ParameterInputControlValue=Select from Popup List&InventoryType=IMSI'
```

#### Associate Service with Plan
- **Endpoint**: `/rest-services/generic/assoicateService`
- **Method**: POST
- **Parameters**:
  - `serviceOptionIndex`: Service option index
  - `primaryKey`: Plan index

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/assoicateService \
  -d 'serviceOptionIndex=101&primaryKey=201'
```

### 3. Inventory Management APIs

#### Create Inventory Type Definition
- **Endpoint**: `/rest-services/generic/addInventoryTypes`
- **Method**: POST
- **Required Parameters**:
  - `inventoryTypeName`: Name of the inventory type (e.g., IMSI, MSISDN, ICCID)
  - `Category`: Category code (3=IMSI, 4=MSISDN, 6=Others)
  - `subCategory`: Sub-category (usually 0)
  - `Description`: Description of the inventory type
  - `TotalCapacity`: Capacity (usually 1)

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/addInventoryTypes \
  -d 'inventoryTypeName=IMSI&Category=3&subCategory=0&Description=International Mobile Subscriber Identity&TotalCapacity=1&inputDataLabel1=MSISDN'
```

#### Add Inventory Item
- **Endpoint**: `/rest-services/generic/addInventoryItem`
- **Method**: POST
- **Required Parameters**:
  - `inventoryItem`: Item identifier (e.g., IMSI)
  - `inventoryTypeName`: Type (e.g., IMSI, MSISDN, ICCID)
  - `location`: Warehouse/location

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/addInventoryItem \
  -d 'inventoryItem=404004770001&inventoryTypeName=IMSI&location=MainWarehouse'
```

#### Get Inventory List
- **Endpoint**: `/rest-services/generic/getInventoryList`
- **Method**: POST
- **Parameters**:
  - `inventoryTypeName`: Type to search
  - `location`: Optional location filter

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/getInventoryList \
  -d 'inventoryTypeName=IMSI&location=MainWarehouse'
```

#### Update Inventory Item
- **Endpoint**: `/rest-services/generic/updateInventoryItem`
- **Method**: POST
- **Parameters**:
  - `inventoryItem`: Item to update
  - `status`: 0=Available, 1=Assigned, 2=Faulty, 3=Quarantine
  - `inputData1` through `inputData30`: Optional custom data fields

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/updateInventoryItem \
  -d 'inventoryItem=404004770001&status=0&inputData1=9876543210'
```

### 4. Bank Management APIs

#### Create Bank Definition
- **Endpoint**: `/rest-services/generic/addBankTypes`
- **Method**: POST
- **Required Parameters**:
  - `BankName`: Name of the bank
  - `BankDescription`: Description of the bank
  - `BankCategory`: 1=Money, 2=Time, 3=Data Volume, 5=SMS, 6=MMS
  - `serviceUnitType`: Money, Time, Total Volume, Event
  - `CreditLimitTokenLabel`: Token label (e.g., UBP for money banks)
  - `usageMonitorKey`: Optional monitoring key
  - `GLCodeForOverageUsage`: General Ledger code

**Examples**:
```bash
# Create Main Wallet Bank (Money)
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=MainWalletBank&BankDescription=Main wallet for monetary transactions&BankCategory=1&serviceUnitType=Money&usageMonitorKey=900&CreditLimitTokenLabel=UBP&GLCodeForOverageUsage=529'

# Create Data Volume Bank
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=DataVolumeBank&BankDescription=Bank for data volume allocation&BankCategory=3&serviceUnitType=Total Volume&usageMonitorKey=800&CreditLimitTokenLabel=&GLCodeForOverageUsage=529'

# Create Time Bank (for voice minutes)
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=TimeBank&BankDescription=Bank for voice minutes&BankCategory=2&serviceUnitType=Time&usageMonitorKey=700&CreditLimitTokenLabel=&GLCodeForOverageUsage=529'

# Create SMS Bank
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=SMSBank&BankDescription=Bank for SMS messages&BankCategory=5&serviceUnitType=Event&usageMonitorKey=600&CreditLimitTokenLabel=&GLCodeForOverageUsage=529'

# Create MMS Bank
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=MMSBank&BankDescription=Bank for MMS messages&BankCategory=6&serviceUnitType=Event&usageMonitorKey=500&CreditLimitTokenLabel=&GLCodeForOverageUsage=529'
```

### 5. Additional Prerequisites

#### Create Billing Policy
- **Endpoint**: `/rest-services/generic/addBillingPolicy`
- **Method**: POST
- **Required Parameters**:
  - `BillingPolicyName`: Name of the billing policy
  - `Description`: Policy description
  - `BillingCycle`: 1=Monthly, 2=Quarterly, 3=Half-Yearly, 4=Yearly
  - `CycleDate`: Date of the month (1-31) or -1 for anniversary
  - `IsBillInAdvance`: true/false
  - `IsPrepaid`: true/false
  - `ProRateFirstPeriod`: true/false
  - `BillOnAnniversary`: true/false

**Example**:
```bash
curl -u "external:password" -i -H "Accept:application/json" -X POST \
  http://server:port/o/rest-services/generic/addBillingPolicy \
  -d 'BillingPolicyName=MonthlyPostpaid&Description=Monthly postpaid billing&BillingCycle=1&CycleDate=1&IsBillInAdvance=false&IsPrepaid=false&ProRateFirstPeriod=true&BillOnAnniversary=false&StartOnFirstConnect=false&GracePeriodDays=5'
```

#### Create User Categories
- Configure through system parameters or admin UI

#### Configure Languages
- System configuration for available languages

---

## Complete Workflow Example

### Step 0: Create Banks (One-time setup)
```bash
# Create Main Wallet Bank
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=MainWalletBank&BankDescription=Main wallet for monetary transactions&BankCategory=1&serviceUnitType=Money&usageMonitorKey=900&CreditLimitTokenLabel=UBP&GLCodeForOverageUsage=529'

# Create Data Volume Bank
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBankTypes \
  -d 'BankName=DataVolumeBank&BankDescription=Bank for data volume allocation&BankCategory=3&serviceUnitType=Total Volume&usageMonitorKey=800&GLCodeForOverageUsage=529'
```

### Step 1: Create Billing Policy
```bash
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addBillingPolicy \
  -d 'BillingPolicyName=MonthlyBilling&Description=Monthly billing cycle&BillingCycle=1&CycleDate=1&IsBillInAdvance=true&IsPrepaid=false&ProRateFirstPeriod=true&BillOnAnniversary=false&StartOnFirstConnect=false&GracePeriodDays=5'
```

### Step 2: Create Plan
```bash
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addPlan \
  -d 'PlanName=Basic10GB&Description=Basic 10GB monthly data plan&BillingPolicyName=MonthlyBilling&tagToken=BASIC&AutoApprove=True&Active=True&AllowedAffiliates=All&AllowedRoles=Agent,Customer Service'
```

### Step 3: Create Service & Options
```bash
# Create service definition
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/createServiceDefinition \
  -d 'ServiceName=MobileData&ServiceType=0&ServiceDescription=Mobile Data Service for 4G/5G&SubscriptionType=DATA&ONADDCOMMAND=AAA: #PCRF: #OCS:&ONUPDATECOMMAND=AAA: #PCRF: #OCS:&ONREMOVECOMMAND=AAA: #PCRF: #OCS:'

# Create service option (Note: BankType1=3 refers to Data Volume Bank category)
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/createServiceOption \
  -d 'ServiceName=MobileData&ServiceOptionName=Data10GB&SubscriptionTokens=DATA10GB&Description=10GB Monthly Data Package&Active=True&PurchaseOption=Compulsory with Plan&BankType1=3&BankType1ValueToCredit=10737418240&OneTimeFees=0&RecurringFee=50&PerPeriodFees=50&AutoRenew=True&AutoRenewAfterCycle=1'
```

### Step 3a: Create Service Parameters
```bash
# Create IMSI parameter for the service
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/createServiceParameter \
  -d 'ServiceName=MobileData&ParameterName=IMSI&DisplayOrder=1&AccessMode=Agent Only&StoreValueEntity=ServicesTransactions&StoreValueColumn=INPUTDATA1&ParameterInputControlValue=Select from Popup List&InventoryType=IMSI&MappingFieldSet=IMSI&MapsToOCS=true'
```

### Step 4: Associate Service with Plan
```bash
# Note: You need to get serviceOptionIndex and planIndex from the database or previous API responses
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/assoicateService \
  -d 'serviceOptionIndex=123&primaryKey=456'
```

### Step 5: Add Inventory
```bash
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addInventoryItem \
  -d 'inventoryItem=404004770001&inventoryTypeName=IMSI&location=MainWarehouse'
```

### Step 5a: Create Inventory Types (One-time setup)
```bash
# Create IMSI inventory type
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addInventoryTypes \
  -d 'inventoryTypeName=IMSI&Category=3&subCategory=0&Description=International Mobile Subscriber Identity&TotalCapacity=1'

# Create MSISDN inventory type
curl -u "external:password" -X POST http://server:port/o/rest-services/generic/addInventoryTypes \
  -d 'inventoryTypeName=MSISDN&Category=4&subCategory=0&Description=Mobile Station International Subscriber Directory Number&TotalCapacity=1'
```

### Step 6: Create Subscriber
```bash
curl -u "external:password" -X POST http://server:port/o/rest-services/subscriber/addSubscriber \
  -d 'SubscriberId=User123&Password=pass123&ConfirmPassword=pass123&FirstName=John&LastName=Doe&Mobile=9876543210&EmailAddress=john.doe@example.com&Language=English&Address1=123 Main Street&Country=United States&State=California&City=San Francisco&Zip=94102&ProductName=Basic10GB&service_MobileData=Data10GB&MobileData_Parameters=IMSI=404004770001&isMBR=0&itemizedBill=1'
```

### Complete Response Example
```json
{
  "errorCode": "0",
  "errorMessage": "Customer successfully added.",
  "subscriberId": "User123"
}
```

---

## Test File Locations

- **Main Test File**: `/API_Testing_Using_Curl/addSubscriber/addSubscriber.robot`
- **Resource File**: `/global/resources/RESTAPI_Keywords/RESTAPI_Subscriber_Resource.txt`
- **WebService Tests**: `/WebService/Subscriber_Management/add_subscriber_operations.robot`

## Important Notes

1. Services must be associated with the selected plan/product
2. Service parameters (like IMSI) are often required for service activation
3. The API validates against SQL injection and XSS attacks
4. Child accounts require a valid parent subscriber ID
5. The API supports bulk operations through multiple service additions
6. All dates must follow the format: "DD-Mon-YYYY HH:MM:SS"
7. Password policies may apply based on system configuration