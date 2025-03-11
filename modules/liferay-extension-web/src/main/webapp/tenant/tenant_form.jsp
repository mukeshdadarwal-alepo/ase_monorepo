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
    // Initialize variables
    actionURL.setParameter("ENTITY", Company.class.getName());
    long recId = ParamUtil.getLong(request, "recId", 0);
    request.setAttribute("recordId", recId);
    
    // Setup URLs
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
    
    // Company and custom field variables
    Company currentCompany = null;
    boolean companyExists = true;
    
    // Contact fields
    String contactName = "";
    String primaryEmail = "";
    String phone = "";
    String fax = "";
    
    // Address fields
    String street = "";
    String city = "";
    String zipCode = "";
    String regionId = ""; // Changed from state to regionId
    String countryId = ""; // Changed from country to countryId
    
    // Format settings
    String dateFormat = "";
    String timeFormat = "";
    String currencyFormat = "";
    
    String queryStr = SqlQueriesUtil.getInstance().getQuery("TENANT_FORMAT_SETTINGS");
    queryStr = queryStr.replace("WHERE_CLAUSE", "companyId=" + recId);
    
    try {
        List<Object> formatSettings = CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null);
        if (formatSettings != null && !formatSettings.isEmpty()) {
            dateFormat = (String)formatSettings.get(0);
            timeFormat = (String)formatSettings.get(1);
            currencyFormat = (String)formatSettings.get(2);
            
            request.setAttribute("dateFormat", dateFormat);
            request.setAttribute("timeFormat", timeFormat);
            request.setAttribute("currencyFormat", currencyFormat);
        }
    } catch (Exception ex) {
        System.out.println("Could not retrieve format settings: " + ex.getMessage());
    }
    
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
            
            try {
                Organization organization = OrganizationLocalServiceUtil.getOrganization(
                    currentCompany.getCompanyId(), currentCompany.getWebId());
                    
                if (organization != null) {
                    contactName = GetterUtil.getString(organization.getExpandoBridge().getAttribute("contactName", false), "");
                    primaryEmail = GetterUtil.getString(organization.getExpandoBridge().getAttribute("primaryEmail", false), "");
                    phone = GetterUtil.getString(organization.getExpandoBridge().getAttribute("phone", false), "");
                    fax = GetterUtil.getString(organization.getExpandoBridge().getAttribute("fax", false), "");
                    street = GetterUtil.getString(organization.getExpandoBridge().getAttribute("street", false), "");
                    city = GetterUtil.getString(organization.getExpandoBridge().getAttribute("city", false), "");
                    zipCode = GetterUtil.getString(organization.getExpandoBridge().getAttribute("zipCode", false), "");
                    regionId = GetterUtil.getString(organization.getExpandoBridge().getAttribute("regionId", false), "");
                    countryId = GetterUtil.getString(organization.getExpandoBridge().getAttribute("countryId", false), "");
                }
            } catch (Exception ex) {
                System.out.println("Could not retrieve custom fields: " + ex.getMessage());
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
    
    // Set all attributes
    request.setAttribute("currentCompany", currentCompany);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("ctxPath", ctxPath);
    
    // Set contact attributes
    request.setAttribute("contactName", contactName);
    request.setAttribute("primaryEmail", primaryEmail);
    request.setAttribute("phone", phone);
    request.setAttribute("fax", fax);
    
    // Set address attributes
    request.setAttribute("street", street);
    request.setAttribute("city", city);
    request.setAttribute("zipCode", zipCode);
    request.setAttribute("regionId", regionId);
    request.setAttribute("countryId", countryId);
%>

<%-- Loading overlay HTML with Alepo elements --%>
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
            <h4 class="alepo-card-header generic-text-color">
                <alepo-core:message key="TENANT_INFORMATION"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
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
                    
                    <alepo-core:div dependson="maxUsers" class="col-md-6 pb-2">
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
                </div>
            </div>
            
            <!-- Default Format Settings Section -->
            <h4 class="alepo-card-header generic-text-color mt-4">
                <alepo-core:message key="DEFAULT_FORMAT_SETTINGS"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                    <!-- Date Format field -->
                    <alepo-core:div dependson="dateFormat" class="col-md-4 pb-2">
                        <div class="row">
                            <alepo-core:span class="dateFormat">
                                <label class="field-label"><alepo-core:message key="DATE_FORMAT" dependson="dateFormat"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="dateFormat" maxchars="20" class="form-control required" value="${dateFormat}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Time Format field -->
                    <alepo-core:div dependson="timeFormat" class="col-md-4 pb-2">
                        <div class="row">
                            <alepo-core:span class="timeFormat">
                                <label class="field-label"><alepo-core:message key="TIME_FORMAT" dependson="timeFormat"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="timeFormat" maxchars="20" class="form-control required" value="${timeFormat}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Currency Format field -->
                    <alepo-core:div dependson="currencyFormat" class="col-md-4 pb-2">
                        <div class="row">
                            <alepo-core:span class="currencyFormat">
                                <label class="field-label"><alepo-core:message key="CURRENCY_FORMAT" dependson="currencyFormat"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="currencyFormat" maxchars="20" class="form-control required" value="${currencyFormat}" />
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            

            <!-- Contact Information Section -->
            <h4 class="alepo-card-header generic-text-color mt-4">
                <alepo-core:message key="CONTACT_INFORMATION"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                    <!-- Primary Contact Name field -->
                    <alepo-core:div dependson="contactName" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="contactName">
                                <label class="field-label"><alepo-core:message key="PRIMARY_CONTACT_NAME" dependson="contactName"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="contactName" maxchars="100" class="form-control" value="${contactName}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Primary Email field -->
                    <alepo-core:div dependson="primaryEmail" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="primaryEmail">
                                <label class="field-label"><alepo-core:message key="PRIMARY_EMAIL" dependson="primaryEmail"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="primaryEmail" maxchars="100" class="form-control required" value="${primaryEmail}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Phone field -->
                    <alepo-core:div dependson="phone" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="phone">
                                <label class="field-label"><alepo-core:message key="PHONE" dependson="phone"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="phone" maxchars="20" class="form-control" value="${phone}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Fax field -->
                    <alepo-core:div dependson="fax" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="fax">
                                <label class="field-label"><alepo-core:message key="FAX" dependson="fax"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="fax" maxchars="20" class="form-control" value="${fax}" />
                        </div>
                    </alepo-core:div>
                    
                    <!-- Street field -->
                    <alepo-core:div dependson="street" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="street">
                                <label class="field-label"><alepo-core:message key="STREET" dependson="street"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="street" rows="2" class="form-control">${street}</alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                    
                    <!-- City field -->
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
                    
                    <!-- Zip/Postal Code field -->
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
                    
                    <!-- Country field -->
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
                    
                    <!-- State field -->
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
            
            <!-- Form Actions -->
            <div class="actions alepo-card-footer mx-2">
                <%if(recId == 0L){ %>
                    <alepo-core:submit id="save-button" languageKey='SAVE' dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                    <button type="button" id="reset-button" onclick="resetForm('alepo-tenant-fm')">
                        <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> 
                        <alepo-core:message key="RESET" />
                    </button>
                <%}else{ %>
                    <alepo-core:submit id="update-button" languageKey='UPDATE' dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                <%} %>                
                <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="navigateToListPage()" iconClass="fa-solid fa-xmark btn-outline-icon"/>
            </div>
        </form>
    </div>
</div>

<script type="text/javascript">    
jQuery(document).ready(function() {
    var recordId = "${recordId}";
    if (recordId != 0) {
        makeAjaxSubmit('alepo-tenant-fm', false, true);
    } else {
        makeAjaxSubmit('alepo-tenant-fm', true, true);
        
        // Only add loading overlay for save button
        jQuery('#save-button').on('click', function() {
            showLoadingOverlay();
        });
        
        // Auto-populate fields based on Web ID
        jQuery('#webId').on('input', function() {
            var webId = jQuery(this).val();
            if(webId) {
                jQuery('#virtualHost').val(webId + '.alepo.com');
                jQuery('#mx').val(webId + '.com');
            } else {
                jQuery('#virtualHost').val('');
                jQuery('#mx').val('');
            }
        });
    }
    
    // Initialize country and state dynamic select
    new Liferay.DynamicSelect(
        [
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
        ]
    );
    
    // Update hidden field values when dropdowns change
    $('#<portlet:namespace/>country').change(function() {
        var countryId = $(this).val();
        $('#hiddenCountryId').val(countryId);
        
        if(countryId) {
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
});

function showLoadingOverlay() {
    document.getElementById('loadingOverlay').style.display = 'flex';
}

function hideLoadingOverlay() {
    document.getElementById('loadingOverlay').style.display = 'none';
}

function getEditUrl(pKey) {
    var url = "<%=editURL%>";
    url = url.replace('recId_value', pKey);
    return url;
}

function onSuccessExecute(data) {
    // Hide loading overlay if it's visible
    hideLoadingOverlay();
    
    if (data.entity == null) {
    } else {
        var entityId = data.entity.companyId;
        var cmd = '${param.CMD}';
        if (cmd === 'form' || cmd === 'edit') {
        } else {
            window.location = getEditUrl(entityId);
        }
    }
}

function navigateToListPage() {
    location.href='<%=cancelURL.toString()%>';
}

function resetForm(formId) {
    document.getElementById(formId).reset();
    // Re-trigger the Web ID handler to clear dependent fields
    jQuery('#webId').trigger('input');
    // Reset country and region fields
    $('#hiddenCountryId').val('');
    $('#hiddenRegionId').val('');
}

// Function to set state options based on selected country
function setState(countryId) {
    Liferay.Address.getRegions(
        function(stateTable) {
            var $stateSelect = $('#<portlet:namespace/>state');

            // Clear existing options
            $stateSelect.empty();

            // Add the default empty option
            $stateSelect.append('<option value=""></option>');

            // Add each state as an option
            stateTable.forEach(function(state) {
                $stateSelect.append(
                    $('<option></option>')
                    .val(state.regionId)
                    .text(state.name)
                );
            });
            
            // If we have a regionId value saved, select it
            var savedRegionId = $('#hiddenRegionId').val();
            if (savedRegionId) {
                $stateSelect.val(savedRegionId);
            }
        },
        countryId);
}
</script>