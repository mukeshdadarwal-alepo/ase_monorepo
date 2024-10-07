<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@ include file="../init.jsp" %>
<%
Log logger = LogFactoryUtil.getLog("canceladdonserviceseop_form.jsp");
PortletURL cancelEopURL = renderResponse.createActionURL();
cancelEopURL.setParameter("CMD", "ScheduleCancelServiceEOP");
String serviceName = ParamUtil.getString(request, "serviceName");
String serviceOptionName = ParamUtil.getString(request, "serviceOptionName");
String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");
String subscriberIndex = ParamUtil.getString(request, "userIndex");
String cancellationDate = ParamUtil.getString(request, "cancellationDate");
boolean isSwitchProductScheduled = ParamUtil.getBoolean(request, "isSwitchProductScheduled");
boolean isAlreadyScheduled = ParamUtil.getBoolean(request, "isAlreadyScheduled");
%>
<script type="text/javascript">
jQuery(document).ready(function() {
    makeAjaxSubmit('alepo-manageservice-fm', false, true);
});
function onSuccessExecute(data){
    $('.save-button').hide();
    $('#reload-account-summary').click();
    oTableManageAddonServices.fnDraw(true);
    oTableAddonServices.fnDraw(true);
    loadLeftTreePane();
}
</script>
<% if (isSwitchProductScheduled || isAlreadyScheduled) { %>

        <alepo-core:div class="row px-4 taglib-search-iterator">
                <alepo-core:div class="col-md-12 pb-2">
                    <alepo-core:div class="row message-container">
                    <label>
                        <liferay-ui:message key='<%= isSwitchProductScheduled ? "SWITCH_PRODUCT_EOP_CONFLICT" : "CANCEL_SERVICE_EOP_ALREADY_SCHEDULED" %>' />
                    </label>
                    </alepo-core:div>
                </alepo-core:div>
        </alepo-core:div>

        <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
        	<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
		</button>
        </alepo-core:div>
<% } else { %>
        <form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=cancelEopURL%>" method="POST">
            <input type="hidden" name="subscriberIndex" value="<%=subscriberIndex%>"/>
            <input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">
            <div class="note-message px-3">
    			<label style="text-wrap: balance;">
    				<%=LanguageUtil.format(Locale.getDefault(), "ACTIVE_UNTIL_EOP_CANCELLATION_DATE", cancellationDate) %>
    			</label>
    		</div>
    		<br/>
            <alepo-core:div class="taglib-search-iterator">
                <alepo-core:div class="row mx-1">
                    <alepo-core:div class="col-6 pb-2"><label><liferay-ui:message key="SERVICE_NAME" /></label></alepo-core:div>
                    <alepo-core:div class="col-6 pb-2"><b> <%=serviceName%> </b>
                    <input type="hidden" name="serviceName" value="<%=serviceName%>"> </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="row mx-1">
                    <alepo-core:div class="col-6 pb-2"><label><liferay-ui:message key="SERVICE_OPTION_NAME" /></label></alepo-core:div>
                    <alepo-core:div class="col-6 pb-2"><b> <%=serviceOptionName%> </b>
                    <input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>">
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="row mx-1">
                	<alepo-core:div class="col-6 pb-2">
                    	<label><liferay-ui:message key="CANCELLATION_DATE" /></label>
                    </alepo-core:div>
                   <alepo-core:div class="col-6 pb-2"><b> <%=cancellationDate%> </b>
                    <input type="hidden" name="cancellationDate" value="<%=cancellationDate%>">
                    </alepo-core:div>
                 </alepo-core:div>   
                <alepo-core:div class="row px-4">
                <alepo-core:div class="col-12 pb-2">
	                    <alepo-core:div class="row"><label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
	                    </alepo-core:div>
	                    <alepo-core:div class="row">
	                    <textarea name="operationComment" class="required" maxchars="500" ></textarea>
	                    </alepo-core:div>
	               </alepo-core:div>
	            </alepo-core:div>
			</alepo-core:div>
            <div class="actions alepo-card-footer p-3 mx-2">
                <input type="submit" class="save-button" value="<liferay-ui:message key="Cancel at EOP"/>" />
                <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
				</button>
            </div>
        </form>
<% } %>