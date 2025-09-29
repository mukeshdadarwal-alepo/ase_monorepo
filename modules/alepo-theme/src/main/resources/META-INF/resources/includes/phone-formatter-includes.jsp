<%--
 * Phone Formatter Includes
 * This file provides the necessary includes for phone number formatting functionality
 * across the entire application. It includes country detection and formatting scripts.
--%>

<%@ page import="com.liferay.portal.kernel.model.Organization" %>
<%@ page import="com.liferay.portal.kernel.service.OrganizationLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Company" %>
<%@ page import="com.liferay.portal.kernel.service.CompanyLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Country" %>
<%@ page import="com.liferay.portal.kernel.service.CountryLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.theme.ThemeDisplay" %>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>

<%
// Get the current company (tenant) from the request
ThemeDisplay tenantThemeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
if (tenantThemeDisplay == null) {
    // Fallback to get from pageContext if not in request
    tenantThemeDisplay = (ThemeDisplay) pageContext.getAttribute(WebKeys.THEME_DISPLAY);
}

long tenantCompanyId = tenantThemeDisplay != null ? tenantThemeDisplay.getCompanyId() : 0;
String tenantCountryId = "";
String tenantCountryISOCode = "US"; // Default to US

if (tenantCompanyId > 0) {
    try {
        // Get the company
        Company tenantCompany = CompanyLocalServiceUtil.getCompany(tenantCompanyId);

        // Get the organization associated with this company
        Organization tenantOrganization = OrganizationLocalServiceUtil.getOrganization(tenantCompanyId, tenantCompany.getWebId());

        if (tenantOrganization != null) {
            // Get the countryId from the organization's expando attributes
            tenantCountryId = GetterUtil.getString(
                tenantOrganization.getExpandoBridge().getAttribute("countryId", false), "");

            // If we have a country ID, get the ISO code
            if (tenantCountryId != null && !tenantCountryId.isEmpty()) {
                try {
                    long countryIdLong = Long.parseLong(tenantCountryId);
                    Country tenantCountry = CountryLocalServiceUtil.getCountry(countryIdLong);
                    if (tenantCountry != null) {
                        // Use A2 code (2-letter ISO code like US, CA, GB)
                        tenantCountryISOCode = tenantCountry.getA2();
                    }
                } catch (Exception ex) {
                    // If we can't get the country, keep default
                }
            }
        }
    } catch (Exception e) {
        // Log error or handle gracefully
        // Default to US if we can't get the country
    }
}

// If no country ISO code found, it's already defaulted to US
%>

<!-- Phone Formatter CSS -->
<link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/o/alepo-theme/css/phone-formatter.css">

<!-- Phone Formatter JavaScript Configuration and Scripts -->
<script type="text/javascript">
    // Set the tenant country ISO code as a global variable
    window.tenantCountryISO = '<%= tenantCountryISOCode %>';
    window.tenantCountryId = '<%= tenantCountryId %>'; // Keep for backward compatibility

    // Debug logging (can be removed in production)
    if (typeof console !== 'undefined' && console.log) {
        console.log('Phone Formatter - Tenant Country ISO Code: ' + window.tenantCountryISO);
        console.log('Phone Formatter - Tenant Country ID: ' + window.tenantCountryId);
        console.log('Phone Formatter - Company ID: <%= tenantCompanyId %>');
    }
</script>

<!-- Phone Formatter Scripts -->
<script src="<%= request.getContextPath() %>/o/alepo-theme/js/phone-formats-config.js"></script>
<script src="<%= request.getContextPath() %>/o/alepo-theme/js/phone-formatter-generic.js"></script>

<!-- Also set it as meta tags for alternative access -->
<meta name="tenant-country-iso" content="<%= tenantCountryISOCode %>" />
<meta name="tenant-country-id" content="<%= tenantCountryId %>" />

<!-- Hidden inputs for backup access -->
<input type="hidden" id="tenantCountryISO" value="<%= tenantCountryISOCode %>" />
<input type="hidden" id="tenantCountryId" value="<%= tenantCountryId %>" />