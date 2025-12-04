<%@ include file="../init.jsp" %>

<%
    actionURL.setParameter("CMD", ParamUtil.getString(request, "CMD", "addProvisioningScript"));
    String backURL = ParamUtil.getString(request, "backURL", renderURL.toString());
    
    ProvisioningScripts provisioningScript = null;
    long scriptIndex = ParamUtil.getLong(request, "recId", 0);
    
    if (scriptIndex > 0) {
        actionURL.setParameter("CMD", "updateProvisioningScript");
        provisioningScript = ProvisioningScriptsLocalServiceUtil.getProvisioningScripts(scriptIndex);
    } else {
        actionURL.setParameter("CMD", "addProvisioningScript");
        provisioningScript = ProvisioningScriptsLocalServiceUtil.createProvisioningScripts(0);
    }
    
    long provisioningTargetIdx=GetterUtil.getLong(request.getAttribute("provisioningTargetIndex"),0);
    
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("provisioningScript", provisioningScript);
    request.setAttribute("scriptIndex", scriptIndex);
%>

<script type="text/javascript">
    jQuery(document).ready(function() {
        makeAjaxSubmit('provisioningScript-form', false, true);
        
        // Auto-resize the textarea based on content
        $('#scriptContent').on('input', function() {
            this.style.height = 'auto';
            this.style.height = (this.scrollHeight) + 'px';
        });
    });
    
    function navigateToListPage() {
        location.href = '<%=backURL%>';
    }
</script>

<div class="card">
    <div id="provisioningScript">
        <form id="provisioningScript-form" name="fm" action="${actionURL}" method="POST">
            <h4 class="alepo-card-header generic-text-color">
                <alepo-core:message key="PROVISIONINGSCRIPT_FORM"/>
            </h4>
            <%=provisioningTargetIdx %>
            <div class="alepo-card-body border-bottom card-border-color taglib-search-iterator">
                <div class="row">
                    <alepo-core:div dependson="scriptName" class="col-md-6 pb-2">
                        <div class="row">
                            <alepo-core:span class="scriptName">
                                <label><alepo-core:message key="PROVISIONINGSCRIPT_scriptName" dependson="scriptName"/><span class="text-danger">*</span></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <c:choose>
                                <c:when test="${scriptIndex > 0}">
                                    <alepo-core:input name="scriptName" maxchars="255" value="${provisioningScript.scriptName}" class="required" />
                                    <input type="hidden" name="scriptIndex" value="${scriptIndex}" />
                                </c:when>
                                <c:otherwise>
                                    <alepo-core:input name="scriptName" maxchars="255" class="required" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    
                    <alepo-core:div dependson="provisioningTargetIndex" class="col-md-6 pb-2" >
                        <div class="row">
                            <alepo-core:span class="provisioningTargetIndex">
                                <label><alepo-core:message key="PROVISIONINGSCRIPT_provisioningTargetIndex" dependson="provisioningTargetIndex"/></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:input name="provisioningTargetIndex" value="<%=provisioningTargetIdx%>" />
                        </div>
                    </alepo-core:div>
                    
                   </div>
                   
                   <div class="row">
                    <alepo-core:div dependson="scriptContent" class="col-md-8 pb-2">
                        <div class="row">
                            <alepo-core:span class="scriptContent">
                                <label><alepo-core:message key="PROVISIONINGSCRIPT_CONTENT" dependson="scriptContent"/><span class="text-danger">*</span></label>
                            </alepo-core:span>
                        </div>
                        <div class="row">
                            <alepo-core:textarea id="scriptContent" name="scriptContent" class="required" style="width: 100%; min-height: 150px; font-family: monospace;" rows="15" cols="80"><c:out value="${provisioningScript.scriptContent}" /></alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            
            <div class="actions alepo-card-footer mx-2">
                <c:choose>
                    <c:when test="${scriptIndex == 0}">
                        <alepo-core:submit id="save-button" class="submitbutton" languageKey="SAVE" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                        <button type="button" id="reset-button" onclick="resetForm('provisioningScript-form')">
                            <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i>
                            <liferay-ui:message key="RESET" />
                        </button>
                    </c:when>
                    <c:otherwise>
                        <alepo-core:submit id="update-button" class="submitbutton" languageKey="UPDATE" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                    </c:otherwise>
                </c:choose>
                <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="navigateToListPage()" iconClass="fa-solid fa-xmark btn-outline-icon"/>
            </div>
        </form>
    </div>
</div>