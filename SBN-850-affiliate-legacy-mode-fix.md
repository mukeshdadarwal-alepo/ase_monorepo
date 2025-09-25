# SBN-850: Conditional Display of Affiliate Fields Based on Legacy Mode

## Overview
This fix implements conditional display of affiliate-related fields in the autoapprove_view.jsp based on the `legacy.application` configuration property.

## Business Requirement
- When `legacy.application=true`: Show affiliate column and search fields
- When `legacy.application=false`: Hide affiliate column and search fields

## Technical Implementation

### File Modified
`modules/subscriber-management-web/src/main/webapp/autoapprove/autoapprove_view.jsp`

### Changes Made

1. **Added Legacy Mode Check** (Line 28-29):
```jsp
// Check if legacy application mode is enabled
boolean isLegacyApplication = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), false);
```

2. **Dynamic Search Columns Construction** (Lines 31-45):
```jsp
// Build search columns dynamically based on legacy mode
String searchColumnsStr = "table.users.userId," +
                         "table.userdetails.firstName," +
                         "table.userdetails.lastName," +
                         "table.plans.planName," +
                         "table.billingPolicies.billingPolicyName," +
                         "table.users.accountStatus," +
                         "table.billingPolicies.isPrepaid,";

// Only add affiliateIndex search field if in legacy mode
if (isLegacyApplication) {
    searchColumnsStr += "table.affiliates.affiliateIndex@affiliates_affiliateName,";
}

searchColumnsStr += "[d]table.userdetails.createDate";
```

3. **Dynamic DataTable Columns Construction** (Lines 47-62):
```jsp
// Build datatable columns dynamically based on legacy mode
String datatableColumnsStr = "checkbox," +
                             "table.users.userIndex," +
                             "table.users.userId," +
                             "table.userDetails.firstName," +
                             "table.userdetails.lastName," +
                             "[d]table.userdetails.createDate," +
                             "table.plans.planName," +
                             "table.billingPolicies.billingPolicyName,";

// Only add affiliateName column if in legacy mode
if (isLegacyApplication) {
    datatableColumnsStr += "table.affiliates.affiliateName,";
}

datatableColumnsStr += "table.users.accountStatus";
```

4. **Updated DataTable Tag Attributes** (Lines 105-106):
```jsp
<alepo-datatable:datatable tableIdentifier="oTableAutoApprove"
    datatableColumns="<%=datatableColumnsStr%>"
    searchColumns="<%=searchColumnsStr%>"
```

5. **Conditional Search Criteria and Values** (Lines 116-145):
```jsp
<% if (isLegacyApplication) { %>
<searchColumnCriterias columnName="table.affiliates.affiliateIndex">
        in=IN
</searchColumnCriterias>
<% } %>

...

<% if (isLegacyApplication) { %>
<searchColumnCriterias columnName="table.affiliates.affiliateIndex">
</searchColumnCriterias>
<searchColumnValues columnName="table.affiliates.affiliateIndex">
    <%if(!isExternalAffiliate){%>
    [multiselect]=All,<% for (Object obj : affiliatesList)
    {%><%=((Object[])obj)[0]%>=<%=((Object[])obj)[1]%>,<%}}
    else{%><%=loggedInAffiliateIndex%>=<%=loggedInAffiliateName%><%}%>
</searchColumnValues>
<% } %>
```

6. **Dynamic Column Index for Account Status** (Line 156):
```jsp
<% // Account status column index changes based on legacy mode %>
<fnrender columnIndex="<%= isLegacyApplication ? 9 : 8 %>">
    return row['accountStatus']==7?"Payment Pending":"Un-Approved";
</fnrender>
```

## Impact Analysis
- The `hiddenColumnsIndex="1,4"` attribute remains unchanged as the hidden columns (userIndex and lastName) maintain their positions in both modes
- Column index adjustments are handled dynamically for the account status rendering
- No database changes required
- No service layer changes required

## Testing Instructions
1. Set `legacy.application=true` in portal-ext.properties
   - Verify affiliate column appears in the data table
   - Verify affiliate search field is visible and functional

2. Set `legacy.application=false` in portal-ext.properties
   - Verify affiliate column is hidden from the data table
   - Verify affiliate search field is not displayed
   - Verify account status column still renders correctly

## Rollback Plan
To rollback this change, restore the original autoapprove_view.jsp file which had hardcoded column definitions without the conditional logic based on legacy mode.