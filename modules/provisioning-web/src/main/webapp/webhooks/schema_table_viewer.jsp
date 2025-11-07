<%-- Schema Table Viewer JSP for Webhook Configuration --%>
<%@ include file="../init.jsp" %>
<%
    String eventType = request.getParameter("eventType");
%>

<style>
.schema-table-container {
    position: relative;
    width: 100%;
    max-width: 1200px;
    margin: 0 auto;
    border-radius: 8px;
}

.schema-table-close {
    font-size: 24px;
    font-weight: bold;
    cursor: pointer;
    position: absolute;
    right: 20px;
    top: 15px;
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

.copy-btn {
    padding: 2px 8px;
    font-size: 12px;
    background-color: #f0f0f0;
    border: 1px solid #ddd;
    border-radius: 3px;
    cursor: pointer;
    margin-left: 8px;
}

.copy-btn:hover {
    background-color: #e0e0e0;
}

.copy-btn.copied {
    background-color: #4CAF50;
    color: white;
    width: 60px;
    border: 1px solid #4CAF50;
}

.copy-icon {
    cursor: pointer;
    margin-left: 8px;
    color: #6c757d;
    font-size: 14px;
    padding: 4px;
}

.copy-icon:hover {
    color: #495057;
}

.copy-icon.copied {
    color: #4CAF50;
}

.key-container {
    display: flex;
    align-items: center;
}

.key-text {
    flex-grow: 1;
    word-break: break-all;
}

.alert-info {
    color: #31708f;
    background-color: #d9edf7;
    border-color: #bce8f1;
    padding: 15px;
    margin-bottom: 20px;
    border: 1px solid transparent;
    border-radius: 4px;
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
var schemaData = {
    subscriber: [
        { property: "subscriberIndex", param: "{{subscriber.subscriberIndex}}", desc: "Index of the user." },
        { property: "subscriberId", param: "{{subscriber.subscriberId}}", desc: "Unique identifier for the user." },
        { property: "location", param: "{{subscriber.location}}", desc: "Location of the user." },
        { property: "encryptedPassword", param: "{{subscriber.encryptedPassword}}", desc: "Password of the user (encrypted)." },
        { property: "expiryDate", param: "{{subscriber.expiryDate}}", desc: "User expiry date." },
        { property: "startDate", param: "{{subscriber.startDate}}", desc: "Users Start Date." },
        { property: "suspendDate", param: "{{subscriber.suspendDate}}", desc: "Date of suspension of this user." },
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
        { property: "balanceTriggerThresholdsDn", param: "{{subscriber.balanceTriggerThresholdsDn}}", desc: "A comma separated list of KVPs in the format <bytes>=<EventName>." },
        { property: "customField1", param: "{{subscriber.customField1}}", desc: "PRIMARYPRICEPLAN field." },
        { property: "customField2", param: "{{subscriber.customField2}}", desc: "DEALERCODE field." },
        { property: "customField3", param: "{{subscriber.customField3}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField4", param: "{{subscriber.customField4}}", desc: "Disruptive Flag. Called as WatchedUserStatus in Alepo SE." },
        { property: "customField5", param: "{{subscriber.customField5}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField6", param: "{{subscriber.customField6}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField7", param: "{{subscriber.customField7}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField8", param: "{{subscriber.customField8}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField9", param: "{{subscriber.customField9}}", desc: "Generic custom field for project specific implementation." },
        { property: "customField10", param: "{{subscriber.customField10}}", desc: "Generic custom field for project specific implementation." },
        { property: "customNumField1", param: "{{subscriber.customNumField1}}", desc: "Max attempt for failures." },
        { property: "customNumField2", param: "{{subscriber.customNumField2}}", desc: "CREDITLIMIT field." },
        { property: "customNumField3", param: "{{subscriber.customNumField3}}", desc: "DEPOSIT field." },
        { property: "customNumField4", param: "{{subscriber.customNumField4}}", desc: "Value contains 0 or 1 and if delete from CAI is failure then flag is set to 1." },
        { property: "customNumField5", param: "{{subscriber.customNumField5}}", desc: "Generic number field for project specific implementation." },
        { property: "lastModify", param: "{{subscriber.lastModify}}", desc: "When any updates happen to the user profile, this field is updated." },
        { property: "lastLoginTime", param: "{{subscriber.lastLoginTime}}", desc: "Last login time of user." },
        { property: "firstLogon", param: "{{subscriber.firstLogon}}", desc: "FIRSTLOGON DATE." },
        { property: "ratingTokens", param: "{{subscriber.ratingTokens}}", desc: "Rating tokens for the user." },
        { property: "discountPolicyIndex", param: "{{subscriber.discountPolicyIndex}}", desc: "The Index of the Discount Policy that will be applied to all invoices." },
        { property: "accountStatus", param: "{{subscriber.accountStatus}}", desc: "The status of user account." },
        { property: "accountStatusDate", param: "{{subscriber.accountStatusDate}}", desc: "The date of user account." },
        { property: "firstActivationDate", param: "{{subscriber.firstActivationDate}}", desc: "The date when user was first time activated." },
        { property: "prorateCoefficient", param: "{{subscriber.prorateCoefficient}}", desc: "Value stored by the Billing when prorate first period is true." },
        { property: "maxDebt", param: "{{subscriber.maxDebt}}", desc: "The default value of debt a customer may accumulate." },
        { property: "paymentType", param: "{{subscriber.paymentType}}", desc: "PAYMENT TYPE FOR DIRECT DEBIT. 0 FOR MANUAL AND 1 FOR DIRECT DEBIT." },
        { property: "lockOutReason", param: "{{subscriber.lockOutReason}}", desc: "Reason of the lockout." },
        { property: "contractIndex", param: "{{subscriber.contractIndex}}", desc: "Contract index which is associated with plan." },
        { property: "purchaseContractDate", param: "{{subscriber.purchaseContractDate}}", desc: "Contract purchase date." },
        { property: "dunningActionStatus", param: "{{subscriber.dunningActionStatus}}", desc: "Indicates whether subscriber will be moved to dunning or not." },
        { property: "pin", param: "{{subscriber.pin}}", desc: "PIN for the user." },
        { property: "deviceToken", param: "{{subscriber.deviceToken}}", desc: "Device token for the user." },
        { property: "pushNotificationToken", param: "{{subscriber.pushNotificationToken}}", desc: "Push notification token for the user." },
        { property: "itemizedBill", param: "{{subscriber.itemizedBill}}", desc: "Flag to enable the itemized bill option." },
        { property: "mauticId", param: "{{subscriber.mauticId}}", desc: "Mautic id of subscriber." },
        { property: "referralBonusNotification", param: "{{subscriber.referralBonusNotification}}", desc: "Referral bonus notification status." },
        { property: "autoTopup", param: "{{subscriber.autoTopup}}", desc: "Auto topup setting." },
        { property: "autoTopAssociatedServiceOption", param: "{{subscriber.autoTopAssociatedServiceOption}}", desc: "Auto top associated service option." },
        { property: "frequencyPeriod", param: "{{subscriber.frequencyPeriod}}", desc: "Frequency period setting." },
        { property: "frequency", param: "{{subscriber.frequency}}", desc: "Frequency setting." },
        { property: "nextUpcomingTopupDate", param: "{{subscriber.nextUpcomingTopupDate}}", desc: "Next upcoming topup date." },
        { property: "isAffiliate", param: "{{subscriber.isAffiliate}}", desc: "Indicates if the user is an affiliate." },
        { property: "customDate1", param: "{{subscriber.customDate1}}", desc: "Generic Date field for project specific implementation." },
        { property: "customDate2", param: "{{subscriber.customDate2}}", desc: "Generic Date field for project specific implementation." },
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
        { property: "shippingAddress1", param: "{{subscriberDetail.shippingAddress1}}", desc: "Shipping address line 1 (stores Address1+Address2 for shipping address)." },
        { property: "shippingAddress2", param: "{{subscriberDetail.shippingAddress2}}", desc: "Shipping address line 2 (stores Address3+Address4 for shipping address)." },
        { property: "shippingCity", param: "{{subscriberDetail.shippingCity}}", desc: "Shipping city of the user." },
        { property: "shippingState", param: "{{subscriberDetail.shippingState}}", desc: "Shipping state of the user." },
        { property: "shippingCountry", param: "{{subscriberDetail.shippingCountry}}", desc: "Shipping country of the user." },
        { property: "shippingZip", param: "{{subscriberDetail.shippingZip}}", desc: "Shipping zip code of the user." },
        { property: "phoneHome", param: "{{subscriberDetail.phoneHome}}", desc: "Home phone number of the user." },
        { property: "phoneWork", param: "{{subscriberDetail.phoneWork}}", desc: "Work phone number of the user." },
        { property: "phoneFax", param: "{{subscriberDetail.phoneFax}}", desc: "Fax number of the user." },
        { property: "email", param: "{{subscriberDetail.email}}", desc: "Email address of the user." },
        { property: "createDate", param: "{{subscriberDetail.createDate}}", desc: "Date on which the user was created in the system." },
        { property: "lastModify", param: "{{subscriberDetail.lastModify}}", desc: "Date and time at which the user account was last modified." },
        { property: "newUser", param: "{{subscriberDetail.newUser}}", desc: "If set to 1 or -1, the user is new and not approved yet; if 0, user is approved." },
        { property: "taxType", param: "{{subscriberDetail.taxType}}", desc: "Index of tax type associated with this user." },
        { property: "creditCardType", param: "{{subscriberDetail.creditCardType}}", desc: "Index of the users credit card type." },
        { property: "encryptedCreditCardNumber", param: "{{subscriberDetail.encryptedCreditCardNumber}}", desc: "Users credit card number (encrypted)." },
        { property: "ccEncryptionMethod", param: "{{subscriberDetail.ccEncryptionMethod}}", desc: "Credit card number encryption method." },
        { property: "creditExpiration", param: "{{subscriberDetail.creditExpiration}}", desc: "Expiration date of the credit card, in MMYY format." },
        { property: "creditHolderName", param: "{{subscriberDetail.creditHolderName}}", desc: "The credit cards owner name." },
        { property: "creditHolderAddress", param: "{{subscriberDetail.creditHolderAddress}}", desc: "The credit cards owner address." },
        { property: "creditHolderCity", param: "{{subscriberDetail.creditHolderCity}}", desc: "The credit cards owner city." },
        { property: "creditHolderState", param: "{{subscriberDetail.creditHolderState}}", desc: "The credit cards owner state." },
        { property: "creditHolderCountry", param: "{{subscriberDetail.creditHolderCountry}}", desc: "The credit cards owner country." },
        { property: "creditHolderCityZip", param: "{{subscriberDetail.creditHolderCityZip}}", desc: "The credit cards owner zip code." },
        { property: "customInfo1", param: "{{subscriberDetail.customInfo1}}", desc: "Date of anniversary." },
        { property: "customInfo2", param: "{{subscriberDetail.customInfo2}}", desc: "Memorable Date." },
        { property: "customInfo3", param: "{{subscriberDetail.customInfo3}}", desc: "Alternate mobile number." },
        { property: "customInfo4", param: "{{subscriberDetail.customInfo4}}", desc: "Alternate email address." },
        { property: "customInfo5", param: "{{subscriberDetail.customInfo5}}", desc: "Location for first (base) address." },
        { property: "customInfo6", param: "{{subscriberDetail.customInfo6}}", desc: "Address1+Address2 for second address." },
        { property: "customInfo7", param: "{{subscriberDetail.customInfo7}}", desc: "Address3+Address4 for second address." },
        { property: "customInfo8", param: "{{subscriberDetail.customInfo8}}", desc: "Location for second address." },
        { property: "customInfo9", param: "{{subscriberDetail.customInfo9}}", desc: "City for second address." },
        { property: "customInfo10", param: "{{subscriberDetail.customInfo10}}", desc: "Post code for second address." },
        { property: "customInfo11", param: "{{subscriberDetail.customInfo11}}", desc: "Subs_Last BTS Latched." },
        { property: "customInfo12", param: "{{subscriberDetail.customInfo12}}", desc: "Last payment index." },
        { property: "customInfo13", param: "{{subscriberDetail.customInfo13}}", desc: "Occupation." },
        { property: "customInfo14", param: "{{subscriberDetail.customInfo14}}", desc: "Sex." },
        { property: "customInfo15", param: "{{subscriberDetail.customInfo15}}", desc: "State for second address." },
        { property: "customInfo16", param: "{{subscriberDetail.customInfo16}}", desc: "DSE-ID." },
        { property: "customInfo17", param: "{{subscriberDetail.customInfo17}}", desc: "ASE-ID." },
        { property: "customInfo18", param: "{{subscriberDetail.customInfo18}}", desc: "WiMAX MAC-ID." },
        { property: "customInfo19", param: "{{subscriberDetail.customInfo19}}", desc: "Wimax Info." },
        { property: "customInfo20", param: "{{subscriberDetail.customInfo20}}", desc: "WiMAX Data Plan." },
        { property: "customInfo21", param: "{{subscriberDetail.customInfo21}}", desc: "Customizable information field." },
        { property: "customInfo22", param: "{{subscriberDetail.customInfo22}}", desc: "Customizable information field." },
        { property: "customInfo23", param: "{{subscriberDetail.customInfo23}}", desc: "Customizable information field." },
        { property: "customInfo24", param: "{{subscriberDetail.customInfo24}}", desc: "Customizable information field." },
        { property: "customInfo25", param: "{{subscriberDetail.customInfo25}}", desc: "Customizable information field." },
        { property: "customInfo26", param: "{{subscriberDetail.customInfo26}}", desc: "Customizable information field." },
        { property: "customInfo27", param: "{{subscriberDetail.customInfo27}}", desc: "Customizable information field." },
        { property: "customInfo28", param: "{{subscriberDetail.customInfo28}}", desc: "Customizable information field." },
        { property: "customInfo29", param: "{{subscriberDetail.customInfo29}}", desc: "Customizable information field." },
        { property: "customInfo30", param: "{{subscriberDetail.customInfo30}}", desc: "Customizable information field." },
        { property: "comments", param: "{{subscriberDetail.comments}}", desc: "Comments added for the user." },
        { property: "onExpireAction", param: "{{subscriberDetail.onExpireAction}}", desc: "Action to be taken on users account expiration." },
        { property: "newUserBill", param: "{{subscriberDetail.newUserBill}}", desc: "If set to 1, the new user is not billed." },
        { property: "mbrUserIndex", param: "{{subscriberDetail.mbrUserIndex}}", desc: "Index of the Master Billing Record of this user." },
        { property: "isMbr", param: "{{subscriberDetail.isMbr}}", desc: "Is set to 1, the user is a MBR of another user." },
        { property: "affiliateIndex", param: "{{subscriberDetail.affiliateIndex}}", desc: "Index of the affiliate associated with the user." },
        { property: "paymentMethod", param: "{{subscriberDetail.paymentMethod}}", desc: "Method used by users for payments." },
        { property: "bankName", param: "{{subscriberDetail.bankName}}", desc: "Name of the users bank." },
        { property: "bankAddress", param: "{{subscriberDetail.bankAddress}}", desc: "Address of the users bank." },
        { property: "bankAccountName", param: "{{subscriberDetail.bankAccountName}}", desc: "Account name in the users bank." },
        { property: "bankAccountNumber", param: "{{subscriberDetail.bankAccountNumber}}", desc: "Account number in the users bank." },
        { property: "transferCurrencyType", param: "{{subscriberDetail.transferCurrencyType}}", desc: "The transfer currency type used by the user." },
        { property: "newPlanIndex", param: "{{subscriberDetail.newPlanIndex}}", desc: "The Product index for switching users account." },
        { property: "language", param: "{{subscriberDetail.language}}", desc: "The language used by the user." },
        { property: "preferredCurrency", param: "{{subscriberDetail.preferredCurrency}}", desc: "Users preferred currency for invoice and payments." },
        { property: "userCategory", param: "{{subscriberDetail.userCategory}}", desc: "User category (e.g., Home, Commercial)." },
        { property: "userSubCategory", param: "{{subscriberDetail.userSubCategory}}", desc: "User sub-category." },
        { property: "userIdentificationNo", param: "{{subscriberDetail.userIdentificationNo}}", desc: "A user identification like SSN number or passport number." },
        { property: "mobile", param: "{{subscriberDetail.mobile}}", desc: "Users mobile number." },
        { property: "securityQuestion", param: "{{subscriberDetail.securityQuestion}}", desc: "Security question of the user." },
        { property: "securityAnswer", param: "{{subscriberDetail.securityAnswer}}", desc: "Security answer of the user." },
        { property: "faxHome", param: "{{subscriberDetail.faxHome}}", desc: "Home Fax number of the user." },
        { property: "salutation", param: "{{subscriberDetail.salutation}}", desc: "Title of the user - Mr. Mrs. Ms, Eng etc." },
        { property: "dateOfBirth", param: "{{subscriberDetail.dateOfBirth}}", desc: "Date of Birth of user." },
        { property: "gender", param: "{{subscriberDetail.gender}}", desc: "Gender of user." },
        { property: "userFieldsUpdateFor", param: "{{subscriberDetail.userFieldsUpdateFor}}", desc: "Contain Fields of Users for update. Not in use." },
        { property: "lastSelfcareLogin", param: "{{subscriberDetail.lastSelfcareLogin}}", desc: "Last login of user from selfcare." },
        { property: "paymentResponsible", param: "{{subscriberDetail.paymentResponsible}}", desc: "Indicates if user will pay himself for the generated invoice." },
        { property: "lastRenewalDate", param: "{{subscriberDetail.lastRenewalDate}}", desc: "Date on which last auto/manual renewal or switch happened." },
        { property: "customDate1", param: "{{subscriberDetail.customDate1}}", desc: "Generic Date field for project specific implementation." },
        { property: "customDate2", param: "{{subscriberDetail.customDate2}}", desc: "Generic Date field for project specific implementation." },
        { property: "customDate3", param: "{{subscriberDetail.customDate3}}", desc: "Generic Date field for project specific implementation." },
        { property: "customDate4", param: "{{subscriberDetail.customDate4}}", desc: "Generic Date field for project specific implementation." },
        { property: "customDate5", param: "{{subscriberDetail.customDate5}}", desc: "Generic Date field for project specific implementation." },
        { property: "invoicePreference", param: "{{subscriberDetail.invoicePreference}}", desc: "Invoice mode for the subscriber." },
        { property: "tags", param: "{{subscriberDetail.tags}}", desc: "Subscriber tags." },
        { property: "companyId", param: "{{subscriberDetail.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    service: [
        { property: "serviceTransactionIndex", param: "{{service1.serviceTransactionIndex}}", desc: "Index of the Add-On Service Transaction." },
        { property: "serviceOptionIndex", param: "{{service1.serviceOptionIndex}}", desc: "Index of the Service option." },
        { property: "serviceIndex", param: "{{service1.serviceIndex}}", desc: "Index of the Add-On Service used by the user." },
        { property: "userIndex", param: "{{service1.userIndex}}", desc: "Index of the user associated with the service transaction." },
        { property: "servicePurchaseDate", param: "{{service1.servicePurchaseDate}}", desc: "Date on which the service is purchased." },
        { property: "serviceActivationDate", param: "{{service1.serviceActivationDate}}", desc: "Date on which the service is activated." },
        { property: "startDate", param: "{{service1.startDate}}", desc: "Date on which the user has purchased the Add-On Service." },
        { property: "endDate", param: "{{service1.endDate}}", desc: "Date on which the user has cancelled the Add-On Service." },
        { property: "inputData1", param: "{{service1.inputData1}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData2", param: "{{service1.inputData2}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData3", param: "{{service1.inputData3}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData4", param: "{{service1.inputData4}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData5", param: "{{service1.inputData5}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData6", param: "{{service1.inputData6}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData7", param: "{{service1.inputData7}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData8", param: "{{service1.inputData8}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData9", param: "{{service1.inputData9}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData10", param: "{{service1.inputData10}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData11", param: "{{service1.inputData11}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData12", param: "{{service1.inputData12}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData13", param: "{{service1.inputData13}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData14", param: "{{service1.inputData14}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData15", param: "{{service1.inputData15}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData16", param: "{{service1.inputData16}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData17", param: "{{service1.inputData17}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData18", param: "{{service1.inputData18}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData19", param: "{{service1.inputData19}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData20", param: "{{service1.inputData20}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData21", param: "{{service1.inputData21}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData22", param: "{{service1.inputData22}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData23", param: "{{service1.inputData23}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData24", param: "{{service1.inputData24}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData25", param: "{{service1.inputData25}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData26", param: "{{service1.inputData26}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData27", param: "{{service1.inputData27}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData28", param: "{{service1.inputData28}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData29", param: "{{service1.inputData29}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "inputData30", param: "{{service1.inputData30}}", desc: "A Parameter associated with the Add-On Service." },
        { property: "provisioningStatus", param: "{{service1.provisioningStatus}}", desc: "If set to 1 or -1, purchase was successful; if 0, not successfully purchased." },
        { property: "state", param: "{{service1.state}}", desc: "State of the Service." },
        { property: "serviceBillState", param: "{{service1.serviceBillState}}", desc: "Value is 1 when service state is cancelled and service has been charged by billing." },
        { property: "serviceCycleCount", param: "{{service1.serviceCycleCount}}", desc: "Count of the billing cycle for the Add-On Service." },
        { property: "alertsCount", param: "{{service1.alertsCount}}", desc: "Count of the email alert for the Add-On Service." },
        { property: "lastModify", param: "{{service1.lastModify}}", desc: "Last modification date/time." },
        { property: "planIndex", param: "{{service1.planIndex}}", desc: "Index of the plan." },
        { property: "subscriptionIndex", param: "{{service1.subscriptionIndex}}", desc: "Index of Subscription Record." },
        { property: "suspendDate", param: "{{service1.suspendDate}}", desc: "The date of suspension of services transaction." },
        { property: "serviceTokens", param: "{{service1.serviceTokens}}", desc: "Service tokens." },
        { property: "ratingTokens", param: "{{service1.ratingTokens}}", desc: "Rating tokens." },
        { property: "priorityTokens", param: "{{service1.priorityTokens}}", desc: "Priority tokens." },
        { property: "barringStatus", param: "{{service1.barringStatus}}", desc: "BARRING STATUS OF SERVICE." },
        { property: "lastHistoryIndex", param: "{{service1.lastHistoryIndex}}", desc: "Last update history index." },
        { property: "deposit", param: "{{service1.deposit}}", desc: "Represents the deposit amount required during service registration." },
        { property: "depositWaiverAmount", param: "{{service1.depositWaiverAmount}}", desc: "Stores the amount waived for the service deposit fee." },
        { property: "prorateCoefficient", param: "{{service1.prorateCoefficient}}", desc: "Value stored by the Billing when prorate first period is true." },
        { property: "subscriptionIdentifierIndex", param: "{{service1.subscriptionIdentifierIndex}}", desc: "SERVICE IDENTIFIER." },
        { property: "setupFeeWaiverAmount", param: "{{service1.setupFeeWaiverAmount}}", desc: "Stores the amount waived for the service setup fee." },
        { property: "item", param: "{{service1.item}}", desc: "Purchased Item name." },
        { property: "renewalOptions", param: "{{service1.renewalOptions}}", desc: "Renewal options for the service." },
        { property: "billingActionCode", param: "{{service1.billingActionCode}}", desc: "Billing action performed code." },
        { property: "companyId", param: "{{service1.companyId}}", desc: "Company ID for multi-tenancy." }
    ],
    bill: [
        { property: "billIndex", param: "{{bill.billIndex}}", desc: "Unique index of the bill." },
        { property: "billType", param: "{{bill.billType}}", desc: "Entity type for which the bill was raised: user/group/proxy." },
        { property: "userIndex", param: "{{bill.userIndex}}", desc: "Index of the entity for which the bill was raised." },
        { property: "billStartDate", param: "{{bill.billStartDate}}", desc: "Start date of the invoice that was generated." },
        { property: "billEndDate", param: "{{bill.billEndDate}}", desc: "End date of the invoice that was generated." },
        { property: "createDate", param: "{{bill.createDate}}", desc: "Date on which the invoice was generated." },
        { property: "emailed", param: "{{bill.emailed}}", desc: "If set to 1, email the invoice to the user." },
        { property: "charged", param: "{{bill.charged}}", desc: "Not in use." },
        { property: "emailedSessions", param: "{{bill.emailedSessions}}", desc: "If set to 1, email the Session Report." },
        { property: "paymentNumber", param: "{{bill.paymentNumber}}", desc: "The payment ID for post amount." },
        { property: "exported1", param: "{{bill.exported1}}", desc: "If set to 1, the Invoice is exported." },
        { property: "exported2", param: "{{bill.exported2}}", desc: "If set to 1, indicates that the bill is exported for online payment processing." },
        { property: "paymentBalance", param: "{{bill.paymentBalance}}", desc: "Payment Balance." },
        { property: "total", param: "{{bill.total}}", desc: "Total Bill amount." },
        { property: "subTotal", param: "{{bill.subTotal}}", desc: "Subtotal amount." },
        { property: "exported3", param: "{{bill.exported3}}", desc: "Exported field." },
        { property: "dueDate", param: "{{bill.dueDate}}", desc: "Bill payment due date." },
        { property: "invoicePath", param: "{{bill.invoicePath}}", desc: "Path for the generated invoice html file." },
        { property: "preferredCurrency", param: "{{bill.preferredCurrency}}", desc: "For multi-currency support - preferred currency of the user." },
        { property: "totalForeignCurrencyCharge", param: "{{bill.totalForeignCurrencyCharge}}", desc: "Total Foreign currency charged." },
        { property: "toForeignCurrencyExchRate", param: "{{bill.toForeignCurrencyExchRate}}", desc: "The applied currency exchange rate at the time the bill was generated." },
        { property: "fromForeignCurrencyExchRate", param: "{{bill.fromForeignCurrencyExchRate}}", desc: "The applied currency exchange rate at the time the bill was generated." },
        { property: "foreignCurrencyTotal", param: "{{bill.foreignCurrencyTotal}}", desc: "Invoice amount total in foreign currency." },
        { property: "foreignCurrencySubTotal", param: "{{bill.foreignCurrencySubTotal}}", desc: "Invoice amount subtotal in foreign currency." },
        { property: "externalRefNo", param: "{{bill.externalRefNo}}", desc: "External reference number for the invoice." },
        { property: "usagePeriodStartDate", param: "{{bill.usagePeriodStartDate}}", desc: "Usage period start date." },
        { property: "usagePeriodEndDate", param: "{{bill.usagePeriodEndDate}}", desc: "Usage period end date." },
        { property: "srcAcctIndex", param: "{{bill.srcAcctIndex}}", desc: "Source Account index of user." },
        { property: "descAcctIndex", param: "{{bill.descAcctIndex}}", desc: "Destination Account index of user." },
        { property: "unpaidAmount", param: "{{bill.unpaidAmount}}", desc: "Amount unpaid by the user." },
        { property: "payByDate", param: "{{bill.payByDate}}", desc: "Date till when the payment must be done." },
        { property: "sendForAllocation", param: "{{bill.sendForAllocation}}", desc: "Not in use." },
        { property: "billingFunctionalCode", param: "{{bill.billingFunctionalCode}}", desc: "The code for the billing function." },
        { property: "billTestTargetIndex", param: "{{bill.billTestTargetIndex}}", desc: "The index of targetname in BillTestTarget." },
        { property: "status", param: "{{bill.status}}", desc: "Flag used to decide whether invoice is cancelled, transferred or active." },
        { property: "referenceBillIndex", param: "{{bill.referenceBillIndex}}", desc: "BillIndex of the cancel invoice for which this invoice is generated." },
        { property: "customField1", param: "{{bill.customField1}}", desc: "Custom field 1 for bill." },
        { property: "customField2", param: "{{bill.customField2}}", desc: "Custom field 2 for bill." },
        { property: "customField3", param: "{{bill.customField3}}", desc: "Custom field 3 for bill." },
        { property: "customField4", param: "{{bill.customField4}}", desc: "Custom field 4 for bill." },
        { property: "customField5", param: "{{bill.customField5}}", desc: "Custom field 5 for bill." },
        { property: "lastUpdateDate", param: "{{bill.lastUpdateDate}}", desc: "Last update date for the bill." },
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
        { property: "paymentInfo1", param: "{{payment.paymentInfo1}}", desc: "This field stores Invoice Number." },
        { property: "paymentInfo2", param: "{{payment.paymentInfo2}}", desc: "This field stores Shop Name." },
        { property: "paymentInfo3", param: "{{payment.paymentInfo3}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo4", param: "{{payment.paymentInfo4}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo5", param: "{{payment.paymentInfo5}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo6", param: "{{payment.paymentInfo6}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo7", param: "{{payment.paymentInfo7}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo8", param: "{{payment.paymentInfo8}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo9", param: "{{payment.paymentInfo9}}", desc: "Generic field for project specific implementation." },
        { property: "paymentInfo10", param: "{{payment.paymentInfo10}}", desc: "Generic field for project specific implementation." },
        { property: "customDate1", param: "{{payment.customDate1}}", desc: "Generic field for project specific implementation to store date." },
        { property: "customDate2", param: "{{payment.customDate2}}", desc: "Generic field for project specific implementation to store date." },
        { property: "transactionFee", param: "{{payment.transactionFee}}", desc: "The Transaction fee for processing online Payment." },
        { property: "unallocatedAmount", param: "{{payment.unallocatedAmount}}", desc: "The surplus amount paid by the customer against an invoice amount." },
        { property: "reversalPaymentNumber", param: "{{payment.reversalPaymentNumber}}", desc: "Reversal payment number reference." },
        { property: "companyId", param: "{{payment.companyId}}", desc: "Company ID for multi-tenancy." }
    ]
};


function addCopyEventListeners() {
    document.querySelectorAll('.copy-icon').forEach(function(icon) {
        icon.addEventListener('click', function() {
            var textToCopy = this.getAttribute('data-copy');
            var icon = this;
            
            if (navigator.clipboard && navigator.clipboard.writeText) {
                navigator.clipboard.writeText(textToCopy)
                    .then(function() {
                        icon.className = 'fa fa-check copy-icon copied';
                        setTimeout(function() {
                            icon.className = 'fa fa-copy copy-icon';
                        }, 2000);
                    })
                    .catch(function() {
                        var success = fallbackCopyTextToClipboard(textToCopy);
                        if (success) {
                            icon.className = 'fa fa-check copy-icon copied';
                            setTimeout(function() {
                                icon.className = 'fa fa-copy copy-icon';
                            }, 2000);
                        }
                    });
            } else {
                var success = fallbackCopyTextToClipboard(textToCopy);
                if (success) {
                    icon.className = 'fa fa-check copy-icon copied';
                    setTimeout(function() {
                        icon.className = 'fa fa-copy copy-icon';
                    }, 2000);
                }
            }
        });
    });
}

function fallbackCopyTextToClipboard(text) {
    var textArea = document.createElement("textarea");
    textArea.value = text;
    
    textArea.style.position = "fixed";
    textArea.style.left = "-999999px";
    textArea.style.top = "-999999px";
    document.body.appendChild(textArea);
    textArea.focus();
    textArea.select();
    
    var successful = false;
    try {
        successful = document.execCommand('copy');
        if (!successful) {
            console.error('Failed to copy text');
        }
    } catch (err) {
        console.error('Failed to copy: ', err);
    }
    
    document.body.removeChild(textArea);
    return successful;
}

function populateTableBody(tableBody, data) {
    data.forEach(function(item) {
        var row = document.createElement('tr');
        
        var propertyCell = document.createElement('td');
        propertyCell.textContent = item.property;
        
        var keyCell = document.createElement('td');
        var keyContainer = document.createElement('div');
        keyContainer.className = 'key-container';
        
        var keyText = document.createElement('span');
        keyText.className = 'key-text';
        keyText.textContent = item.param;
        
        // Replace button with icon
        var copyIcon = document.createElement('i');
        copyIcon.className = 'fa fa-copy copy-icon';
        copyIcon.setAttribute('data-copy', item.param);
        copyIcon.title = "Copy to clipboard";
        
        keyContainer.appendChild(keyText);
        keyContainer.appendChild(copyIcon);
        keyCell.appendChild(keyContainer);
        
        var descCell = document.createElement('td');
        descCell.textContent = item.desc;
        
        row.appendChild(propertyCell);
        row.appendChild(keyCell);
        row.appendChild(descCell);
        tableBody.appendChild(row);
    });
    
    addCopyEventListeners();
}

function showSchemaTab(tabId) {
    var tabContents = document.querySelectorAll('.schema-tab-content');
    tabContents.forEach(function(tab) {
        tab.style.display = 'none';
    });
    
    var tabButtons = document.querySelectorAll('.schema-tab-button');
    tabButtons.forEach(function(button) {
        button.classList.remove('active');
    });
    
    document.getElementById(tabId).style.display = 'block';
    
    var activeButton = document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'' + tabId + '\')"]');
    if (activeButton) {
        activeButton.classList.add('active');
    }
}

function filterTabsByEventType(eventType) {
    console.log("Filtering tabs for event type: " + eventType);
    var schemaContent = document.querySelector('.schema-table-content');
    var schemaTabs = document.querySelector('.schema-tabs');
    var noEventMessage = document.getElementById('noEventTypeMessage');
    
    if (!eventType || eventType === "null" || eventType.trim() === '')  {
        schemaTabs.style.display = 'none';
        document.querySelectorAll('.schema-tab-content').forEach(function(tab) {
            tab.style.display = 'none';
        });
        if (!noEventMessage) {
            noEventMessage = document.createElement('div');
            noEventMessage.id = 'noEventTypeMessage';
            noEventMessage.className = 'alert alert-info text-center';
            noEventMessage.innerHTML = '<i class="fa fa-info-circle mr-2"></i> Please select an Event Type to view available fields.';
            schemaContent.insertBefore(noEventMessage, schemaTabs.nextSibling);
        } else {
            noEventMessage.style.display = 'block';
        }
        return;
    }
    if (noEventMessage) {
        noEventMessage.style.display = 'none';
    }
    schemaTabs.style.display = 'flex';
    document.querySelectorAll('.schema-tab-button').forEach(function(button) {
        button.style.display = '';
    });
    
    document.querySelectorAll('.schema-tab-button').forEach(function(button) {
        button.style.display = 'none';
    });
    
    if (eventType.indexOf('subscriber.') === 0) {
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'subscriberTab\')"]').style.display = '';
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'subscriberDetailTab\')"]').style.display = '';
        showSchemaTab('subscriberTab');
    } 
    else if (eventType.indexOf('servicetransaction.') === 0) {
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'serviceTab\')"]').style.display = '';
        showSchemaTab('serviceTab'); 
    }
    else if (eventType.indexOf('payment.') === 0) {
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'paymentTab\')"]').style.display = '';
        showSchemaTab('paymentTab'); 
    }
    else if (eventType.indexOf('bill.') === 0) {
        document.querySelector('.schema-tab-button[onclick="showSchemaTab(\'billTab\')"]').style.display = '';
        showSchemaTab('billTab'); 
    }
    else {
        document.querySelectorAll('.schema-tab-button').forEach(function(button) {
            button.style.display = '';
        });
        showSchemaTab('subscriberTab'); 
    }
}

function populateSchemaTable() {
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

jQuery(document).ready(function() {
    populateSchemaTable();
    
    showSchemaTab('subscriberTab');
    
    filterTabsByEventType('<%= eventType %>');
    
    var closeSchemaBtn = document.getElementById('closeSchemaBtn');
    if (closeSchemaBtn) {
        closeSchemaBtn.addEventListener('click', function() {
            var popup = parent.Liferay.Util.getWindow(window.name);
            if (popup) {
                popup.hide();
            }
        });
    }
});
</script>

<alepo-core:div class="schema-table-container card">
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
            <div class="alert alert-info">
                Note: There can be multiple services. Please use <code>service1.*</code>, <code>service2.*</code>, etc. to access them.
            </div>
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
