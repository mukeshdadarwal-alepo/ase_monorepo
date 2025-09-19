# SBN-947: Billing Legacy Mode Field Display Implementation

## Overview
Implemented conditional display of billing information fields based on the `legacy.application` property setting.

## Changes Made

### 1. File: `modules/subscriber-management-web/src/main/webapp/360customerview/accountsummary/accountsummary_includes/billing.jsp`

#### Added Legacy Mode Check
```jsp
<%
    // Check if legacy mode is enabled
    boolean isLegacyMode = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false);
    // ... existing code ...
%>
```

#### Conditional Field Display

**Legacy Mode Fields (when legacy.application=true):**
- Main Wallet Balance
- Outstanding Balance
- Max Debt Amount (with edit capability)
- Last Invoice Amount

**Non-Legacy Mode Fields (when legacy.application=false):**
- Outstanding Balance
- Last Invoice Amount
- Next Renewal On (Expiry Date)

#### Responsive Layout Implementation
```jsp
<!-- Legacy Mode: 4 fields with responsive classes -->
<alepo-core:div class="col-12 col-md-6 col-xl-3 mb-3 mb-xl-0" id="block2_mainWalletBalance" dependson="mainWalletBalance">
<!-- ... field content ... -->
</alepo-core:div>
```

**Responsive Breakpoints:**
- Large screens (≥1400px): 4 fields in one row
- Medium/Laptop screens (768px-1399px): 2 fields per row
- Small screens (<768px): 1 field per row

#### Added CSS Media Queries
```css
@media (min-width: 768px) and (max-width: 1399px) {
    #block2_mainWalletBalance,
    #block2_outstandingBalance,
    #block2_maxDebtAmount,
    #block2_lastInvoiceAmount {
        flex: 0 0 50% !important;
        max-width: 50% !important;
    }
}
@media (min-width: 1400px) {
    /* ... 25% width for 4 columns ... */
}
```

#### Restored Max Debt Edit Icon
```jsp
<%if(isShowable("maxDebtEdit")) {%>
    <a href="javascript: void(0);" class="changeMaxDebt"
       onclick="modalPopup('<liferay-ui:message key="UPDATE_MAX_DEBT"/>',
       '${openPageUrl}&CMD=maxDebtEdit&mvcPath=/360customerview/accountsummary/accountsummary_includes/maxDebtEdit.jsp',
       400, 300);">
        <i id="block2_maxDebt_edit" class="fa-solid fa-pen-to-square gray-icon ml-1 mt-1"></i>
    </a>
<%} %>
```

#### Restored Show More/Less Toggle
```jsp
<!-- Show More/Less Toggle -->
<div class="row px-4 mt-2 mb-2">
    <div class="col-12">
        <a href="javascript:void(0);" id="billingToggler" onclick="toggleBillingContent();" class="text-primary">
            <span class="toggler-text"><liferay-ui:message key="LESS_DETAILS" /></span>
            <i class="fas fa-chevron-up ml-1"></i>
        </a>
    </div>
</div>
```

### 2. File: `modules/subscriber-management-web/src/main/webapp/360customerview/accountsummary/accountsummary_includes/account.jsp`

#### Removed Non-existent Include
Removed the following line that was causing compilation errors:
```jsp
<%@include file="account_scripts.jsp" %>
```

## Testing Instructions

1. **Legacy Mode Testing:**
   - Set `legacy.application=true` in properties
   - Verify 4 fields display: Main Wallet Balance, Outstanding Balance, Max Debt Amount, Last Invoice Amount
   - Test Max Debt edit icon functionality
   - Verify responsive layout on different screen sizes

2. **Non-Legacy Mode Testing:**
   - Set `legacy.application=false` in properties
   - Verify 3 fields display: Outstanding Balance, Last Invoice Amount, Next Renewal On
   - Verify responsive layout

3. **General Testing:**
   - Test Show More/Less toggle functionality
   - Verify no compilation errors
   - Check field values display correctly
   - Test on various screen resolutions

## Technical Notes

- Used Bootstrap responsive grid classes for layout
- Maintained existing permission checks for edit capabilities
- Preserved currency formatting and display logic
- Ensured backward compatibility with existing functionality

## Jira Reference
SBN-947

🤖 Generated with [Claude Code](https://claude.ai/code)

Co-Authored-By: Claude <noreply@anthropic.com>