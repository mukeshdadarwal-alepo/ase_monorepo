<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Company"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.service.CompanyLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.security.auth.CompanyThreadLocal"%>
<%@page import="java.util.*"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.Organization"%>
<%@page import="com.liferay.portal.kernel.service.OrganizationLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.liferay.portal.kernel.model.User"%>
<%@page import="com.liferay.portal.kernel.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.PropsUtil"%>
<%@page import="com.alepo.se.administrator.model.SystemConfigurations"%>
<%@page import="com.alepo.se.administrator.service.persistence.SystemConfigurationsPK"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>

<style>
    /* Loading overlay styles */
    .loading-overlay {
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background-color: rgba(0, 0, 0, 0.3);
        z-index: 9999;
        display: none;
        justify-content: center;
        align-items: center;
        backdrop-filter: blur(2px);
    }
    
    .loading-message {
        background-color: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 0 20px rgba(0, 0, 0, 0.4);
        text-align: center;
        min-width: 300px;
        animation: fade-in 0.3s ease-out;
    }
    
    @keyframes fade-in {
        from { opacity: 0; transform: translateY(-20px); }
        to { opacity: 1; transform: translateY(0); }
    }
    
    .loading-spinner {
        display: inline-block;
        position: relative;
        width: 60px;
        height: 60px;
        margin-bottom: 15px;
    }
    
    .loading-spinner div {
        position: absolute;
        top: 27px;
        width: 11px;
        height: 11px;
        border-radius: 50%;
        background: #007bff;
        animation-timing-function: cubic-bezier(0, 1, 1, 0);
    }
    
    .loading-spinner div:nth-child(1) {
        left: 6px;
        animation: loading-spinner1 0.6s infinite;
    }
    
    .loading-spinner div:nth-child(2) {
        left: 6px;
        animation: loading-spinner2 0.6s infinite;
    }
    
    .loading-spinner div:nth-child(3) {
        left: 26px;
        animation: loading-spinner2 0.6s infinite;
    }
    
    .loading-spinner div:nth-child(4) {
        left: 45px;
        animation: loading-spinner3 0.6s infinite;
    }
    
    @keyframes loading-spinner1 {
        0% { transform: scale(0); }
        100% { transform: scale(1); }
    }
    
    @keyframes loading-spinner2 {
        0% { transform: translate(0, 0); }
        100% { transform: translate(19px, 0); }
    }
    
    @keyframes loading-spinner3 {
        0% { transform: scale(1); }
        100% { transform: scale(0); }
    }
    
    .loading-text {
        font-size: 16px;
        font-weight: 500;
        color: #333;
        margin-bottom: 0;
    }
    
    .loading-subtext {
        font-size: 14px;
        color: #666;
        margin-top: 8px;
    }
    
    .field-label {
        font-weight: 500;
        font-size: 14px;
        color: #333;
        padding: 6px 0;
        margin-bottom: 0;
    }
    
    .field-value {
        padding: 6px 12px;
        border: 1px solid #e0e0e0;
        border-radius: 4px;
        background-color: #f8f9fa;
        min-height: 34px;
        display: flex;
        align-items: center;
        font-size: 14px;
        color: #333;
        width: 100%;
    }
</style>

<%
	Log logger=LogFactoryUtil.getLog("TenantForm");
    actionURL.setParameter("ENTITY", Company.class.getName());
    boolean formTenantConfiguration = request.getAttribute("formTenantConfiguration") != null ? (Boolean) request.getAttribute("formTenantConfiguration") : false;
    long recId=0;
    if (formTenantConfiguration) {
         recId = CompanyThreadLocal.getCompanyId();
    }else{
         recId = ParamUtil.getLong(request, "recId", 0);
    }
    logger.info("recId: " + recId);
    request.setAttribute("recordId", recId);
    
    PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cancelURL.setParameter("mvcPath", "/tenant/tenant_list.jsp");
    cancelURL.setWindowState(LiferayWindowState.NORMAL);
    cancelURL.setParameter("CMD", "view");
    
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/tenant/tenant_form.jsp");
    editURL.setParameter("CMD", "form");
    editURL.setParameter("recId", "recId_value");
    
    Company currentCompany = null;
    boolean companyExists = true;
    
    Map<String, String> contactInfo = new HashMap<>();
    contactInfo.put("contactName", "");
    contactInfo.put("primaryEmail", "");
    contactInfo.put("phone", "");
    contactInfo.put("addressLine1", "");
    contactInfo.put("addressLine2", "");
    contactInfo.put("city", "");
    contactInfo.put("zipCode", "");
    contactInfo.put("regionId", "");
    contactInfo.put("countryId", "");
    
    Map<String, String> formatSettings = new HashMap<>();
    formatSettings.put("dateFormat", "");
    formatSettings.put("timeFormat", "");
    formatSettings.put("currencyFormat", "");
    formatSettings.put("selectedLanguage", "en_US");
    formatSettings.put("selectedCurrency", "");
    formatSettings.put("selectedTimeZone", "");

    
    try {
        String queryStr = SqlQueriesUtil.getInstance().getQuery("TENANT_FORMAT_SETTINGS");
        queryStr = queryStr.replace("WHERE_CLAUSE", "companyId=" + recId);
        List<Object> dbFormatSettings = CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null);
        if (dbFormatSettings != null && !dbFormatSettings.isEmpty()) {
            formatSettings.put("dateFormat", (String)dbFormatSettings.get(0));
            formatSettings.put("timeFormat", (String)dbFormatSettings.get(1));
            if (recId == 0 && ! Boolean.parseBoolean(PropsUtil.get("legacy.application"))) {
                formatSettings.put("dateFormat", "dd-MM-yyyy");
                formatSettings.put("timeFormat", "");
            }
            formatSettings.put("currencyFormat", (String)dbFormatSettings.get(2));
            formatSettings.put("selectedCurrency", (String)dbFormatSettings.get(3));
        }
        

    } catch (Exception ex) {
    	logger.info("Could not retrieve format settings: " + ex.getMessage());
    }
    
    Set<Locale> supportedLocales = LanguageUtil.getSupportedLocales();
    request.setAttribute("supportedLocales", supportedLocales);
    Map<String, String> availableCurrenciesMap = ConfUtil.getInstance().getKeyValues("[AvailableCurrencies]", "admin.conf");
    request.setAttribute("availableCurrenciesMap", availableCurrenciesMap);
    
    if (recId == 0) {
        actionURL.setParameter("CMD", "addTenant");
        currentCompany = CompanyLocalServiceUtil.createCompany(0);
        currentCompany.setActive(true);
        currentCompany.setMaxUsers(0);
    } else {
        actionURL.setParameter("CMD", "editTenant");
        actionURL.setParameter("OPERATION", "edit");
        actionURL.setParameter("companyId", String.valueOf(recId));
        
        try {
            currentCompany = CompanyLocalServiceUtil.getCompany(recId);
            User defaultuser = UserLocalServiceUtil.getUserByScreenName(recId, GetterUtil.getString(PropsUtil.get("default.admin.screen.name"), "master"));
            formatSettings.put("selectedLanguage", defaultuser.getLanguageId());
            formatSettings.put("selectedTimeZone", defaultuser.getTimeZoneId());
           try {
	            Organization organization = OrganizationLocalServiceUtil.getOrganization(currentCompany.getCompanyId(), currentCompany.getWebId());
	            if (organization != null) {
	            	for (String field : contactInfo.keySet()) {
	            		String value = GetterUtil.getString(
	                    organization.getExpandoBridge().getAttribute(field, false), "");
	                    contactInfo.put(field, value);
	                 }
	             }
           } catch (Exception ex) {
        	   logger.info("Error occured while retrieve organization : " + ex.getMessage());
           }
            
        } catch (Exception ex) {
            companyExists = false;
            currentCompany = CompanyLocalServiceUtil.createCompany(0);
            %>
            <script>
                alert("Tenant not found!");
                window.location = '<%=cancelURL%>';
            </script>
            <%
        }
    }
    
    // Get color scheme from system configuration
    String brandingColorScheme = "";
    if (recId != 0) {
        try {
            long originalCompanyId = CompanyThreadLocal.getCompanyId();
            try {
                CompanyThreadLocal.setCompanyId(recId);
                brandingColorScheme = SystemConfigurationsLocalServiceUtil.get("ColorScheme", "");
                logger.info("Color scheme retrieved successfully: " + brandingColorScheme);
            } finally {
                CompanyThreadLocal.setCompanyId(originalCompanyId);
            }
        } catch (Exception e) {
            logger.warn("Failed to retrieve color scheme for company ID " + recId + ": " + e.getMessage());
            brandingColorScheme = "";
        }
    } else {
        logger.info("No company ID provided (recId=0), skipping color scheme retrieval");
    }

    // Create separate action URLs for logo operations
    PortletURL logoUploadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    logoUploadURL.setParameter("CMD", "uploadLogo");
    logoUploadURL.setParameter("ENTITY", Company.class.getName());

    PortletURL logoRemoveURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    logoRemoveURL.setParameter("CMD", "removeLogo");
    logoRemoveURL.setParameter("ENTITY", Company.class.getName());

    PortletURL logoCheckURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    logoCheckURL.setParameter("CMD", "checkLogo");
    logoCheckURL.setParameter("ENTITY", Company.class.getName());

    request.setAttribute("currentCompany", currentCompany);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("ctxPath", ctxPath);
    request.setAttribute("colorScheme", brandingColorScheme);
    request.setAttribute("logoUploadURL", logoUploadURL);
    request.setAttribute("logoRemoveURL", logoRemoveURL);
    request.setAttribute("logoCheckURL", logoCheckURL);
    
    for (Map.Entry<String, String> entry : formatSettings.entrySet()) {
        request.setAttribute(entry.getKey(), entry.getValue());
    }
    
    for (Map.Entry<String, String> entry : contactInfo.entrySet()) {
        request.setAttribute(entry.getKey(), entry.getValue());
    }

    // Get country ISO code for phone formatter
    String tenantCountryISO = "US"; // Default to US for new tenants
    String savedCountryId = contactInfo.get("countryId");
    if (savedCountryId != null && !savedCountryId.isEmpty()) {
        try {
            long countryIdLong = Long.parseLong(savedCountryId);
            com.liferay.portal.kernel.model.Country country = com.liferay.portal.kernel.service.CountryLocalServiceUtil.getCountry(countryIdLong);
            if (country != null) {
                tenantCountryISO = country.getA2(); // Get 2-letter ISO code (IN, US, etc.)
            }
        } catch (Exception e) {
            // Keep default US if error
        }
    }
%>

<!-- Set phone formatter country for tenant form -->
<script type="text/javascript">
    // Set tenant country ISO for phone formatter (from saved country or default US)
    window.tenantCountryISO = '<%= tenantCountryISO %>';
</script>

<alepo-core:div id="loadingOverlay" class="loading-overlay">
    <alepo-core:div class="loading-message">
        <alepo-core:div class="loading-spinner">
            <div></div>
            <div></div>
            <div></div>
            <div></div>
        </alepo-core:div>
        <p class="loading-text">Please wait while your company data is being generated</p>
        <p class="loading-subtext">This may take a few moments...</p>
    </alepo-core:div>
</alepo-core:div>

<div class="card">
    <div id="tenantForm">    
        <form id="alepo-tenant-fm" name="fm" action="${actionURL}" method="POST">
            <!-- Tenant Information Section -->
             
            <h4 class="alepo-card-header generic-text-color <c:if test="${formTenantConfiguration}">d-none</c:if>">
                <alepo-core:message key="TENANT_INFORMATION"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color <c:if test="${formTenantConfiguration}">d-none</c:if>">
                <div class="row px-4 taglib-search-iterator">

                   <c:if test="${recordId != 0}">
                        <alepo-core:div dependson="companyId" class="col-md-6 pb-2">
                            <div class="row">
                                <alepo-core:span class="companyId field-label">
                                    <alepo-core:message key="INSTANCE_ID" dependson="companyId"/>: ${currentCompany.companyId}
                                </alepo-core:span>
                                <input type="hidden" name="companyId" value="${recordId}" class="required"/>
                            </div>
                        </alepo-core:div>
                    </c:if>
                
                    <alepo-core:div dependson="webId" class="col-md-6 pb-2">
                        <c:choose>
                            <c:when test="${recordId!=0}">
                                <div class="row">
                                    <alepo-core:span class="webId field-label">
                                        <alepo-core:message key="WEB_ID" dependson="webId"/>: ${currentCompany.webId}
                                    </alepo-core:span>
                                    <input type="hidden" name="webId" value="${currentCompany.webId}" />
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="row">
                                    <alepo-core:span class="webId">
                                        <label class="field-label"><alepo-core:message key="WEB_ID" dependson="webId"/><font color="red">*</font></label>
                                    </alepo-core:span>
                                </div>
                                <div class="row">
                                    <alepo-core:input id="webId" name="webId" maxchars="75" class="form-control required" />
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="virtualHost" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="virtualHost">
                                <label class="field-label"><alepo-core:message key="VIRTUAL_HOST" dependson="virtualHost"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="virtualHost" maxchars="100" class="form-control required" value="${currentCompany.virtualHostname}" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input id="virtualHost" name="virtualHost" maxchars="100" class="form-control required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="mx" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="mx">
                                <label class="field-label"><alepo-core:message key="MAIL_DOMAIN" dependson="mx"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="mx" maxchars="100" class="form-control required" value="${currentCompany.mx}" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input id="mx" name="mx" maxchars="100" class="form-control required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                     <c:if test="${recordId==0}">
                        <input type="hidden" value="1" name="active_" />
                    </c:if>
                    
                    <alepo-core:div dependson="active_" class="col-md-6 pt-3">
                        <div class="row">
                            <alepo-core:span class="activeLabel">
                                <alepo-core:check id="active_" dependson="active_" checked="${currentCompany.active}" name="active_" />
                                <label for="active_" class="ml-2"><alepo-core:message key="ACTIVE" dependson="active_"/></label>&nbsp;&nbsp;
                            </alepo-core:span>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="maxUsers" class="col-md-6 pb-2" style="display:none;">
                        <div class="row">
                            <alepo-core:span class="maxUsers">
                                <label class="field-label"><alepo-core:message key="MAX_USERS" dependson="maxUsers"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="maxUsers" maxchars="10" class="form-control" value="${currentCompany.maxUsers}" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="maxUsers" maxchars="10" class="form-control" value="0" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            
            <h4 class="alepo-card-header generic-text-color mt-4">
                <alepo-core:message key="DEFAULT_FORMAT_SETTINGS"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                    <alepo-core:div dependson="dateFormat" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="dateFormat">
                                <label class="field-label"><alepo-core:message key="DATE_FORMAT" dependson="dateFormat"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <select name="dateFormat" class="form-control required">
                                <option value="dd-MM-yyyy" <c:if test="${dateFormat eq 'dd-MM-yyyy'}">selected</c:if>>dd-MM-yyyy</option>
                                <option value="dd-MMM-yyyy" <c:if test="${dateFormat eq 'dd-MMM-yyyy'}">selected</c:if>>dd-MMM-yyyy</option>
                            </select>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="timeFormat" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="timeFormat">
                                <label class="field-label"><alepo-core:message key="TIME_FORMAT" dependson="timeFormat"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <select name="timeFormat" class="form-control">
                                <option value="" <c:if test="${timeFormat eq ''}">selected</c:if>></option>
                                <option value="HH:mm:ss" <c:if test="${timeFormat eq 'HH:mm:ss'}">selected</c:if>>HH:mm:ss</option>
                            </select>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="timeZone" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="timeZone">
                                <label class="field-label"><alepo-core:message key="TIME_ZONE" dependson="timeZone"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
					        <liferay-ui:input-time-zone name="timeZone" cssClass="form-control required" value="${selectedTimeZone}"/>
					    </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="selectedLanguage" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="selectedLanguage">
                                <label class="field-label"><alepo-core:message key="LANGUAGE" dependson="selectedLanguage"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <select name="selectedLanguage" id="selectedLanguage" class="form-control required">
                                <c:forEach items="${supportedLocales}" var="locale">
                                    <option value="${locale}" <c:if test="${locale.toString() eq selectedLanguage}">selected</c:if>>
                                        ${locale.getDisplayName(themeDisplay.getLocale())}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="selectedCurrency" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="selectedCurrency">
                                <label class="field-label"><alepo-core:message key="CURRENCY" dependson="selectedCurrency"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <select name="selectedCurrency" id="selectedCurrency" class="form-control required" disabled>
                                        <c:forEach items="${availableCurrenciesMap}" var="currency">
                                            <option value="${currency.key}" <c:if test="${selectedCurrency eq currency.key}">selected</c:if>>
                                                ${currency.key}
                                            </option>
                                        </c:forEach>
                                    </select>
                                </c:when>
                                <c:otherwise>
                                    <select name="selectedCurrency" id="selectedCurrency" class="form-control required">
                                        <c:forEach items="${availableCurrenciesMap}" var="currency">
                                            <option value="${currency.key}" <c:if test="${selectedCurrency eq currency.key}">selected</c:if>>
                                                ${currency.key}
                                            </option>
                                        </c:forEach>
                                    </select>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="currencyFormat" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="currencyFormat">
                                <label class="field-label"><alepo-core:message key="CURRENCY_FORMAT" dependson="currencyFormat"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <select name="currencyFormat" class="form-control required">
                                <option value="#0.00" <c:if test="${currencyFormat eq '#0.00'}">selected</c:if>>#0.00</option>
                                <option value="#0.0000" <c:if test="${currencyFormat eq '#0.0000'}">selected</c:if>>#0.0000</option>
                            </select>
                        </div>
                    </alepo-core:div>
                    
                </div>
            </div>
            
            <h4 class="alepo-card-header generic-text-color mt-4">
                <alepo-core:message key="CONTACT_INFORMATION"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                    <alepo-core:div dependson="contactName" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="contactName">
                                <label class="field-label"><alepo-core:message key="PRIMARY_CONTACT_NAME" dependson="contactName"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="contactName" maxchars="100" class="form-control required" value="${contactName}" />
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="primaryEmail" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="primaryEmail">
                                <label class="field-label"><alepo-core:message key="PRIMARY_EMAIL" dependson="primaryEmail"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="primaryEmail" maxchars="100" type="email" class="form-control required" value="${primaryEmail}" />
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="phone" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="phone">
                                <label class="field-label"><alepo-core:message key="PHONE" dependson="phone"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="phone" id="phoneInput" maxchars="14" class="form-control phoneTenant phone-format" value="${phone}" />
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="addressLine1" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="addressLine1">
                                <label class="field-label"><alepo-core:message key="ADDRESS_LINE_1" dependson="addressLine1"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="addressLine1" rows="2" class="form-control">${addressLine1}</alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="addressLine2" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="addressLine2">
                                <label class="field-label"><alepo-core:message key="ADDRESS_LINE_2" dependson="addressLine2"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="addressLine2" rows="2" class="form-control">${addressLine2}</alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="city" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="city">
                                <label class="field-label"><alepo-core:message key="CITY" dependson="city"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="city" maxchars="50" class="form-control" value="${city}" />
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="zipCode" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="zipCode">
                                <label class="field-label"><alepo-core:message key="ZIP_POSTAL_CODE" dependson="zipCode"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="zipCode" maxchars="20" class="form-control" value="${zipCode}" />
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="countryId" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="countryId">
                                <label class="field-label"><alepo-core:message key="COUNTRY" dependson="countryId"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <input type="hidden" name="countryId" id="hiddenCountryId" value="${countryId}" />
                            <select name="countryDropdown" id="<portlet:namespace/>country" class="form-control">
                                <option value=""></option>
                            </select>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="regionId" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="regionId">
                                <label class="field-label"><alepo-core:message key="STATE_PROVINCE" dependson="regionId"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <input type="hidden" name="regionId" id="hiddenRegionId" value="${regionId}" />
                            <select id="<portlet:namespace/>state" name="stateDropdown" class="form-control">
                                <option value=""></option>
                            </select>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            
            <%@ include file="branding.jsp" %>
            
            <div class="actions alepo-card-footer mx-2">
                <c:choose>
                    <c:when test="${recordId == 0}">
                        <alepo-core:submit id="save-button" languageKey='CREATE_TENANT' dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                        <button type="button" id="reset-button" onclick="resetForm('alepo-tenant-fm')">
                            <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> 
                            <alepo-core:message key="RESET" />
                        </button>
                    </c:when>
                    <c:otherwise>
                        <alepo-core:submit id="update-button" languageKey='UPDATE' dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                    </c:otherwise>
                </c:choose>
                <%
                    if (!formTenantConfiguration) {
                %>
                    <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="navigateToListPage()" iconClass="fa-solid fa-xmark btn-outline-icon"/>
                <%
                    }
                %>
            </div>
        </form>
    </div>
</div>

<script type="text/javascript">
(function($) {
    $(document).ready(function() {
        initFormBehavior();
        initCountryRegionSelects();
        bindEventListeners();
        hideLoadingOverlay();
    });
    
    function initFormBehavior() {
        var recordId = "${recordId}";
        if (recordId != 0) {
            makeAjaxSubmit('alepo-tenant-fm', false, true, null, null, null, null, true);
        } else {
            makeAjaxSubmit('alepo-tenant-fm', true, true, null, null, null, null, true);

            // Add custom validation rules after form is initialized
            setTimeout(function() {
                if ($.validator) {
                    // Add custom validation method for alphanumeric
                    $.validator.addMethod("alphanumeric", function(value, element) {
                        return this.optional(element) || /^[a-zA-Z0-9]+$/.test(value);
                    }, "Invalid format: Only alphanumeric values are allowed.");

                    // Add alphanumeric validation rule to webId field
                    $('#webId').rules('add', {
                        alphanumeric: true
                    });
                }
            }, 100);
        }
    }
   
    function initCountryRegionSelects() {
        new Liferay.DynamicSelect([
            {
                select: "<portlet:namespace/>country",
                selectId: "countryId",
                selectDesc: "nameCurrentValue",
                selectVal: "${countryId}",
                selectData: Liferay.Address.getCountries
            },
            {
                select: "<portlet:namespace/>state",
                selectId: "regionId",
                selectDesc: "name",
                selectVal: "${regionId}",
                selectData: Liferay.Address.getRegions
            }
        ]);
    }
    
    function bindEventListeners() {
        if ("${recordId}" == "0") {
            $('#webId').on('input', function() {
                var webId = $(this).val();
                if(webId) {
                    $('#virtualHost').val(webId + '.bss.alepo.com');
                    $('#mx').val(webId + '.com');
                } else {
                    $('#virtualHost').val('');
                    $('#mx').val('');
                }
            });
        }
        
        $('#<portlet:namespace/>country').change(function() {
            var countryId = $(this).val();
            $('#hiddenCountryId').val(countryId);

            if(countryId) {
                // SBN-1222: Update phone formatter when country changes
                Liferay.Service(
                    '/country/get-country',
                    {
                        countryId: parseInt(countryId)
                    },
                    function(country) {
                        if (country && country.a2) {
                            // Update tenant country ISO for phone formatter
                            window.tenantCountryISO = country.a2;

                            // Reinitialize phone formatter with new country
                            $('.phone-format').each(function() {
                                // Remove old validation rules
                                if ($.validator && $(this).rules) {
                                    $(this).rules('remove');
                                }
                                // Clear formatter data
                                $(this).removeData('phone-formatter-initialized');
                                $(this).removeData('phone-config');
                            });

                            // Reinitialize phone formatter with new country
                            if (typeof PhoneFormatter !== 'undefined' && PhoneFormatter.init) {
                                PhoneFormatter.init('.phone-format');
                            }
                        }
                    }
                );

                setState(countryId);
            } else {
                $('#<portlet:namespace/>state').empty().append('<option value=""></option>');
                $('#hiddenRegionId').val('');
            }
        });
        
        $('#<portlet:namespace/>state').change(function() {
            var regionId = $(this).val();
            $('#hiddenRegionId').val(regionId);
        });
        
        jQuery('#save-button').on('click', function(e) {
            if (jQuery('#alepo-tenant-fm').valid()) {
                showLoadingOverlay();
            }
        });
    }
})(jQuery);

function getEditUrl(pKey) {
    var url = "<%=editURL%>";
    return url.replace('recId_value', pKey);
}

function navigateToListPage() {
    location.href='<%=cancelURL.toString()%>';
}

function resetForm(formId) {
    document.getElementById(formId).reset();
    jQuery('#webId').trigger('input');
    $('#hiddenCountryId').val('');
    $('#hiddenRegionId').val('');
}

function setState(countryId) {
    Liferay.Address.getRegions(
        function(stateTable) {
            var $stateSelect = $('#<portlet:namespace/>state');
            $stateSelect.empty().append('<option value=""></option>');

            stateTable.forEach(function(state) {
                $stateSelect.append(
                    $('<option></option>')
                    .val(state.regionId)
                    .text(state.name)
                );
            });
            
            var savedRegionId = $('#hiddenRegionId').val();
            if (savedRegionId) {
                $stateSelect.val(savedRegionId);
            }
        },
        countryId);
}

function onSuccessExecute(data) {
    hideLoadingOverlay();
    
    if (data && data.statusText && data.statusText.includes("Added") && data.entity) {
        var companyId = data.entity.CompanyId;
        
        if (companyId) {
        	setTimeout(function() {
                window.location = getEditUrl(companyId);
            }, 3000); 
        }
    }
}

function onErrorExecute(data) {
    hideLoadingOverlay();
    showErrorAlert('', data.statusText);
}

function showLoadingOverlay() {
    jQuery('#loadingOverlay').css('display', 'flex');
}

function hideLoadingOverlay() {
    jQuery('#loadingOverlay').css('display', 'none');
}

</script>