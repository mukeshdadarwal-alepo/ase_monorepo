# Subscriber Management Test Cases Documentation

This document provides a comprehensive overview of all test cases for adding and updating subscribers in the system. These test cases can be reused during development to ensure proper functionality.

## Table of Contents
1. [Add Subscriber Test Cases](#add-subscriber-test-cases)
2. [Update Subscriber Test Cases](#update-subscriber-test-cases)
3. [Integration Test Cases](#integration-test-cases)
4. [Test Data Requirements](#test-data-requirements)

---

## Add Subscriber Test Cases

### 1. Basic Subscriber Creation Tests

#### TC 1.1: Basic Subscriber Creation
- **Description**: Create a basic subscriber with required fields
- **API Endpoint**: `/o/rest-services/subscriber/addSubscriber`
- **Required Parameters**:
  - SubscriberID
  - Password
  - ConfirmPassword
  - ProductName
  - Service parameters (e.g., IMSI)
- **Expected Result**: HTTP 200, "Customer successfully added"
- **Verification**: Check USERS table for USERACTIVE=1

#### TC 1.2: Individual User with Itemized Bill
- **Description**: Create subscriber with itemized billing enabled
- **Additional Parameters**:
  - itemizedBill=1
  - isMBR=0
- **Expected Result**: Customer added with ITEMIZEDBILL=1 in database
- **Verification**: Check USERDETAILS table for ISMBR=0

#### TC 1.3: Parent User Creation (MBR)
- **Description**: Create a parent user for multi-balance rating hierarchy
- **Additional Parameters**:
  - isMBR=1
- **Expected Result**: Parent user created with MBR enabled
- **Verification**: Check USERDETAILS table for ISMBR=1

#### TC 1.4: Child User Creation
- **Description**: Create a child user under a parent subscriber
- **Additional Parameters**:
  - isMBR=2
  - ParentSubscriberID={valid_parent_id}
- **Expected Result**: Child user created under parent hierarchy
- **Verification**: Check USERDETAILS table for ISMBR=2

#### TC 1.5: Contract Subscription
- **Description**: Create subscriber with contract
- **Additional Parameters**:
  - contractIndex={valid_contract_index}
- **Expected Result**: Subscriber created with contract
- **Verification**: Check USERS table for CONTRACTINDEX value

### 2. Negative Test Cases

#### TC 2.1: Missing Mandatory Parameters
- **Test Cases**:
  - Missing ProductName: HTTP 400, "Mandatory Parameter [productName] missing"
  - Missing Service Parameters: HTTP 400, "MISSING_COMPULSORY_SERVICE_ASSOCIATED_WITH_PLAN"
  - Empty Required Fields: HTTP 400, appropriate error message

#### TC 2.2: Invalid Credentials
- **Description**: Test with invalid authentication
- **Expected Result**: HTTP 401, "Unauthorized Access"

#### TC 2.3: Duplicate SubscriberID
- **Description**: Attempt to create subscriber with existing ID
- **Expected Result**: HTTP 400, "User already present in system"

#### TC 2.4: Non-existent Parent SubscriberID
- **Description**: Create child with invalid parent
- **Expected Result**: HTTP 400, "Add Customer Failed"

#### TC 2.5: Invalid Product-Service Combination
- **Description**: Use service not associated with plan
- **Expected Result**: HTTP 400, "SERVICE_NOT_ASSOCIATED_WITH_PLAN"

### 3. Security Test Cases

#### TC 3.1: SQL Injection Attempt
- **Description**: Test with SQL injection in SubscriberID
- **Expected Result**: HTTP 400, "Invalid character in SubscriberID"

#### TC 3.2: XSS Attack Attempt
- **Description**: Test with script tags in parameters
- **Expected Result**: HTTP 400, "XSS attempt detected. Request rejected"

### 4. WebService/REST API Test Cases

#### TC 4.1: Add Subscriber Account
- **Endpoint**: REST API
- **Test Flow**:
  1. Add subscriber using REST API
  2. Verify in USERS table
  3. Check operation history for "addSubscriberAccount"

#### TC 4.2: Add Subscriber with Hierarchy
- **Description**: Create subscribers in hierarchical structures
- **Test Types**:
  - Parent-child relationships
  - Multi-level hierarchies
  - Affiliate linkages

### 5. Advanced Subscriber Registration

#### TC 5.1: Approved Subscriber Registration
- **Features Tested**:
  - Auto-approved plans
  - Deposit fee charging
  - Setup fee application
  - Recurring fee charging
  - Discount application
  - Invoice generation
  - Bank balance initialization
  - Inventory allocation

#### TC 5.2: Unapproved Subscriber Registration
- **Description**: Create subscriber requiring approval
- **Additional Steps**:
  - Create in pending state
  - Approve using separate API
  - Verify state changes

#### TC 5.3: Different Billing Cycles
- **Test Variations**:
  - Monthly anniversary
  - Quarterly cycle
  - Semi-annual cycle
  - Annual cycle
  - Fixed date billing

#### TC 5.4: Different Billing Policies
- **Types**:
  - Bill in advance
  - Bill in arrears
  - Prepaid
  - Postpaid
  - Hybrid

---

## Update Subscriber Test Cases

### 1. Personal Information Updates

#### TC 1.1: Update Personal Details
- **Updatable Fields**:
  - FirstName, MiddleName, LastName
  - DateOfBirth
  - CompanyName
  - PreferredCurrency
  - Passport
  - User Category and Subcategory
- **Verification**:
  - Database updates in USERDETAILS table
  - Operation history entry
  - Audit trail creation

#### TC 1.2: Category and Subcategory Updates
- **Category Options**:
  - Private (Student, Senior Citizen, Service)
  - Business (Manufacturing, Merchandising, Franchise)
  - Internal (Employee, Partner)
  - Corporate (S corp, C corp, non-profit, LLC)
  - Government (Tax authority, agency, local municipality)
  - Enterprise (School, Hostel, MNC)

### 2. Address Information Updates

#### TC 2.1: Update Address Details
- **Updatable Fields**:
  - Address1, Address2
  - City
  - State
  - Country
  - Zip
- **Expected Result**: "Customer's Address Details Updated Successfully"
- **Verification**: Database updates and audit trail

### 3. Contact Information Updates

#### TC 3.1: Update Contact Details
- **Updatable Fields**:
  - EmailAddress
  - HomeFax, OfficeFax
  - Mobile, HomePhone, OfficePhone
- **Special Features**:
  - Email change notifications to old and new addresses
  - Notification logging

### 4. Account Information Updates

#### TC 4.1: Update Account Details
- **Using REST API**: `updateSubscriberAccount`
- **Updatable Fields**:
  - paymentType (0=Prepaid, 1=Postpaid)
  - accountHoldersName
  - directDebitDays
- **Verification**: Check USERS table updates

### 5. Service-Related Updates

#### TC 5.1: Update Subscriber Service
- **Operations**:
  - Add new services
  - Remove existing services
  - Update service parameters
  - Change service options

#### TC 5.2: Update Max Debt
- **Description**: Modify maximum allowed debt for postpaid subscribers
- **Verification**: Check credit limit updates

### 6. Other Update Operations

#### TC 6.1: Update Password
- **Security Requirements**:
  - Password policy compliance
  - Confirmation password match
  - Notification sending

#### TC 6.2: Update Security Question/Answer
- **Fields**:
  - Security question selection
  - Security answer

#### TC 6.3: Update Shipping Address
- **Separate from billing address**
- **Used for**: Physical deliveries, SIM cards, devices

#### TC 6.4: Update Customer Tags
- **Purpose**: Categorization and segmentation
- **Operations**: Add, remove, update tags

#### TC 6.5: Update Affiliate Linking
- **Methods**:
  - Via API
  - Via GUI
- **Verification**: Hierarchy updates

#### TC 6.6: Update Billing Policy
- **Constraints**: Based on business rules
- **Impact**: Future billing cycles

#### TC 6.7: Update Preferred Language
- **Impact**: Communication language
- **Verification**: Language code updates

---

## Integration Test Cases

### 1. System Integration Tests

#### TC 1.1: OCS (Online Charging System) Integration
- **Verification Points**:
  - SUBSCRIBERID provisioning
  - MSISDN/IMSI mapping
  - BARRINGSTATUS
  - RATINGTOKENS
  - SUBSCRIPTIONTOKENS

#### TC 1.2: PCRF (Policy and Charging Rules Function) Integration
- **Verification Points**:
  - Policy provisioning
  - Package assignments
  - Token synchronization
  - Barring status updates

#### TC 1.3: AAA (Authentication, Authorization, Accounting) Integration
- **Verification Points**:
  - User authentication data
  - Group assignments
  - User tokens
  - Password synchronization

### 2. Billing Integration Tests

#### TC 2.1: Invoice Generation
- **Test Points**:
  - Correct invoice amount calculation
  - Tax application
  - Discount application
  - Period calculation

#### TC 2.2: Payment Processing
- **Operations**:
  - Credit payments
  - Debit transactions
  - Balance updates

### 3. Inventory Integration

#### TC 3.1: Inventory Allocation
- **Resource Types**:
  - IMSI
  - MSISDN
  - Static IP
  - Other inventory items
- **Verification**: Allocation status updates

### 4. Special Scenarios

#### TC 4.1: Start on First Connect
- **For**: Cyclic subscribers
- **Process**:
  1. Create in inactive state
  2. Activate on first connection
  3. Verify provisioning updates

#### TC 4.2: eSIM Operations
- **Special Operations**:
  - Profile download
  - Order confirmation
  - Profile release

#### TC 4.3: Multi-Cycle Billing
- **Complex Scenarios**:
  - Different cycles for different services
  - Proration calculations

---

## Test Data Requirements

### 1. Prerequisites
- Valid product plans configured
- Service options with proper parameters
- Inventory items available (IMSI, MSISDN, etc.)
- Billing policies configured
- Tax policies set up
- Discount policies (if applicable)

### 2. Test User Credentials
- API Username: `external`
- API Password: `password`
- Test subscriber passwords: Usually `a` or `password`

### 3. Common Test Data
```
IMSI Range: 404004770001 - 404004770999
MSISDN Range: 91405321001 - 91405321999
Static IP Range: 172.17.10.1 - 172.17.10.255
```

### 4. Database Tables for Verification
- **USERS**: Basic subscriber information
- **USERDETAILS**: Extended subscriber details
- **OPERATIONSHISTORY**: Operation audit trail
- **SYSTEMAUDITTRAIL**: System-level audit
- **BILLS**: Invoice information
- **INVENTORY**: Resource allocation
- **USERSERVICES**: Service subscriptions

### 5. Error Codes Reference
- 0: Success
- 100000101: Mandatory parameter missing
- 110100006: User already exists
- 110100017: Add customer failed
- 400001005: XSS attempt detected
- 401: Unauthorized access

---

## Best Practices for Test Execution

1. **Setup**:
   - Ensure clean test environment
   - Pre-insert required inventory
   - Configure all dependent systems

2. **Execution**:
   - Run positive tests first
   - Follow with negative tests
   - End with integration tests

3. **Cleanup**:
   - Delete test subscribers
   - Release inventory items
   - Clear test data

4. **Verification**:
   - Always check database
   - Verify audit trails
   - Confirm integration updates

5. **Documentation**:
   - Log all test results
   - Document any deviations
   - Update test cases as needed

---

## Additional Resources

- API Documentation: Check system documentation for detailed API specifications
- Database Schema: Refer to database documentation for table structures
- Integration Guides: Consult integration documentation for external systems
- Business Rules: Review business rule documentation for validation logic

This documentation serves as a comprehensive guide for testing subscriber management functionality. Update as new features or requirements are added to the system.