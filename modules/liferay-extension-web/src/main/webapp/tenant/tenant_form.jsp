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

<style>
    .loading-overlay {
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background-color: rgba(0, 0, 0, 0.3); /* Lighter background opacity */
        z-index: 9999;
        display: flex;
        justify-content: center;
        align-items: center;
        display: none;
        backdrop-filter: blur(2px); /* Reduced blur */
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
</style>

<%
    actionURL.setParameter("ENTITY", Company.class.getName());
    long recId = ParamUtil.getLong(request, "recId", 0);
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
    
    if (recId == 0) {
        actionURL.setParameter("CMD", "AddTenant");
        currentCompany = CompanyLocalServiceUtil.createCompany(0);
        currentCompany.setActive(true);
        currentCompany.setMaxUsers(0);
    } else {
        actionURL.setParameter("CMD", "editTenant");
        actionURL.setParameter("OPERATION", "edit");
        actionURL.setParameter("companyId", recId + "");
        try {
            currentCompany = CompanyLocalServiceUtil.getCompany(recId);
            String queryStr = SqlQueriesUtil.getInstance().getQuery("TENANT_FORMAT_SETTINGS");
            queryStr = queryStr.replace("WHERE_CLAUSE", "companyId="+recId);
            List<Object> affObj = CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null);
            request.setAttribute("dateFormat", (String)affObj.get(0));
            request.setAttribute("timeFormat", (String)affObj.get(1));
            request.setAttribute("currencyFormat", (String)affObj.get(2));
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
    
    request.setAttribute("currentCompany", currentCompany);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("ctxPath", ctxPath);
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
    }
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
</script>

<div class="card">
    <div id="tenantForm">    
        <form id="alepo-tenant-fm" name="fm" action="${actionURL}" method="POST">
            <h4 class="alepo-card-header generic-text-color">
                <alepo-core:message key="TENANT_INFORMATION"/>
            </h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">

                   <c:if test="${recordId != 0}">
                        <alepo-core:div dependson="companyId" class="col-md-6 pb-2">
                            <div class="row">
                                <alepo-core:span class="companyId">
                                    <label><alepo-core:message key="INSTANCE_ID" dependson="companyId"/></label>
                                </alepo-core:span>
                            </div>
                            <div class="row">
                                <alepo-core:input name="displayCompanyId" maxchars="20" size="39" value="${currentCompany.companyId}" disabled="true" />
                                <input type="hidden" name="companyId" value="${recordId}" class="required"/>
                            </div>
                        </alepo-core:div>
                    </c:if>
                
                    <alepo-core:div dependson="webId" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="webId">
                                <label><alepo-core:message key="WEB_ID" dependson="webId"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="webId" maxchars="75" size="39" value="${currentCompany.webId}" class="required" disabled="true" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="webId" maxchars="75" size="39" class="required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="virtualHost" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="virtualHost">
                                <label><alepo-core:message key="VIRTUAL_HOST" dependson="virtualHost"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="virtualHost" maxchars="100" size="39" value="${currentCompany.virtualHostname}" class="required" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="virtualHost" maxchars="100" size="39" class="required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="mx" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="mx">
                                <label><alepo-core:message key="MAIL_DOMAIN" dependson="mx"/><font color="red">*</font></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="mx" maxchars="100" size="39" value="${currentCompany.mx}" class="required" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="mx" maxchars="100" size="39" class="required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="maxUsers" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="maxUsers">
                                <label><alepo-core:message key="MAX_USERS" dependson="maxUsers"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${recordId!=0}">
                                    <alepo-core:input name="maxUsers" maxchars="10" size="39" value="${currentCompany.maxUsers}" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="maxUsers" maxchars="10" size="39" value="0" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <c:if test="${recordId==0}">
                        <input type="hidden" value="1" name="active_" />
                    </c:if>
                    
                    <alepo-core:div dependson="active_" class="col-md-6 pt-4">
                        <div class="row">
                            <alepo-core:span class="activeLabel">
                                <alepo-core:check id="active_" dependson="active_" checked="${currentCompany.active}" name="active_" />
                                <label for="active_"><alepo-core:message key="ACTIVE" dependson="active_"/></label>&nbsp;&nbsp;
                            </alepo-core:span>
                        </div>
                    </alepo-core:div>
                    
                    <!-- Format fields that are only visible in edit mode -->
                    <c:if test="${recordId != 0}">
                        <alepo-core:div dependson="dateFormat" class="col-md-6 pb-2">
                            <div class="row">
                                <alepo-core:span class="dateFormat">
                                    <label><alepo-core:message key="DATE_FORMAT" dependson="dateFormat"/><font color="red">*</font></label>
                                </alepo-core:span>
                            </div>
                            <div class="row">
                                <alepo-core:input name="dateFormat" maxchars="20" size="39" value="${dateFormat}" class="required" />
                            </div>
                        </alepo-core:div>
                        
                        <alepo-core:div dependson="timeFormat" class="col-md-6 pb-2">
                            <div class="row">
                                <alepo-core:span class="timeFormat">
                                    <label><alepo-core:message key="TIME_FORMAT" dependson="timeFormat"/><font color="red">*</font></label>
                                </alepo-core:span>
                            </div>
                            <div class="row">
                                <alepo-core:input name="timeFormat" maxchars="20" size="39" value="${timeFormat}" class="required" />
                            </div>
                        </alepo-core:div>
                        
                        <alepo-core:div dependson="currencyFormat" class="col-md-6 pb-2">
                            <div class="row">
                                <alepo-core:span class="currencyFormat">
                                    <label><alepo-core:message key="CURRENCY_FORMAT" dependson="currencyFormat"/><font color="red">*</font></label>
                                </alepo-core:span>
                            </div>
                            <div class="row">
                                <alepo-core:input name="currencyFormat" maxchars="20" size="39" value="${currencyFormat}" class="required" />
                            </div>
                        </alepo-core:div>
                    </c:if>
                </div>
            </div>
            <div class="actions alepo-card-footer mx-2">
                <%if(recId == 0L){ %>
                    <alepo-core:submit id="save-button" languageKey='SAVE' dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                    <button type="button" id="reset-button" onclick="resetForm('alepo-tenant-fm')"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET" /></button>
                <%}else{ %>
                    <alepo-core:submit id="update-button" languageKey='UPDATE' dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                <%} %>                
                <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="navigateToListPage()" iconClass="fa-solid fa-xmark btn-outline-icon"/>
            </div>
        </form>
    </div>
</div>