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

<script type="text/javascript">    
jQuery(document).ready(function() {
    var recordId = "${recordId}";
    if (recordId != 0) {
        makeAjaxSubmit('alepo-tenant-fm', false, true);
    } else {
        makeAjaxSubmit('alepo-tenant-fm', true, true);
    }
});

function getEditUrl(pKey) {
    var url = "<%=editURL%>";
    url = url.replace('recId_value', pKey);
    return url;
}

function onSuccessExecute(data) {
    if (data.entity == null) {
    } else {
        var entityId = data.entity.companyId;
        var cmd = '${param.CMD}';
        
        if (cmd === 'form' || cmd === 'edit') {
            showSuccessMessage(data.message);
        } else {
            window.location = getEditUrl(entityId);
        }
    }
}

function showSuccessMessage(message) {
    var successDiv = jQuery('<div class="alert alert-success" role="alert" style="position: fixed; top: 80px; right: 20px; z-index: 9999; padding: 15px; border-radius: 4px; box-shadow: 0 4px 8px rgba(0,0,0,0.2);">' + 
                           '<i class="fa fa-check-circle" style="margin-right: 10px;"></i>' + 
                           message +
                           '</div>');
    jQuery('body').append(successDiv);
    setTimeout(function() {
        successDiv.fadeOut(500, function() {
            successDiv.remove();
        });
    }, 3000);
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
                        <div class="col-12">
                            <hr class="mt-3 mb-3">
                            <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="TENANT_FORMAT_SETTING"/></h4>
                        </div>
                        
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
                    <alepo-core:submit id="save-button" class="submitbutton" languageKey='SAVE' dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                    <button type="button" id="reset-button" onclick="resetForm('alepo-tenant-fm')"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET" /></button>
                <%}else{ %>
                    <alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                <%} %>                
                <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="navigateToListPage()" iconClass="fa-solid fa-xmark btn-outline-icon"/>
            </div>
        </form>
    </div>
</div>