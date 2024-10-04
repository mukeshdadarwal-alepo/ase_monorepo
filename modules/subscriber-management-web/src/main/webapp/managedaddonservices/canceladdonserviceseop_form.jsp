<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@ include file="../init.jsp" %>
<%
Log logger = LogFactoryUtil.getLog("canceladdonserviceseop_form.jsp");
PortletURL cancelEopURL = renderResponse.createActionURL();
cancelEopURL.setParameter("CMD", "ScheduleCancelServiceEOP");
cancelEopURL.setParameter("struts_action", "/ase/cancelService_action");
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
    <fieldset>
        <br/>
        <br/>
        <table class="taglib-search-iterator">
            <alepo-core:tr>
                <alepo-core:td colspan="2">
                    <div class="message-container">
                    <label>
                        <liferay-ui:message key='<%= isSwitchProductScheduled ? "SWITCH_PRODUCT_EOP_CONFLICT" : "CANCEL_SERVICE_EOP_ALREADY_SCHEDULED" %>' />
                    </label>
                    </div>
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <br/>
        <hr/>
        <br/>
        <alepo-core:div class="actions">
            <alepo-core:button class="cancel-button" languageKey="CLOSE" onclick="Liferay.Popup.close(this);"/>
        </alepo-core:div>
    </fieldset>
<% } else { %>
    <fieldset>
        <form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=cancelEopURL%>" method="POST">
            <input type="hidden" name="subscriberIndex" value="<%=subscriberIndex%>"/>
            <input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">
            <div class="note-message">
    			<label>
    				<%=LanguageUtil.format(Locale.getDefault(), "ACTIVE_UNTIL_EOP_CANCELLATION_DATE", cancellationDate) %>
    			</label>
    		</div>
    		<br/>
            <table class="taglib-search-iterator">
                <tr>
                    <td><label><liferay-ui:message key="SERVICE_NAME" /></label></td>
                    <td><b> <%=serviceName%> </b>
                    <input type="hidden" name="serviceName" value="<%=serviceName%>"> </td>
                </tr>
                <tr>
                    <td><label><liferay-ui:message key="SERVICE_OPTION_NAME" /></label></td>
                    <td><b> <%=serviceOptionName%> </b>
                    <input type="hidden" name="serviceOptionName" value="<%=serviceOptionName%>">
                    </td>
                </tr>
                <tr>
                    <td><label><liferay-ui:message key="CANCELLATION_DATE" /></label></td>
                    <td><b> <%=cancellationDate%> </b>
                    <input type="hidden" name="cancellationDate" value="<%=cancellationDate%>">
                    </td>
                </tr>
                <tr>
                    <td><label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
                    </td>
                    <td>
                    <textarea name="operationComment" class="required" maxchars="500" ></textarea>
                    </td>
                </tr>
            </table>
            <br/>
            <hr/>
            <br/>
            <div class="actions">
                <input type="submit" class="save-button" value="<liferay-ui:message key="Cancel at EOP"/>" />
                <input type="button" class="cancel-button" value="<liferay-ui:message key="CLOSE"/>" onclick="Liferay.Popup.close(this);"/>
            </div>
        </form>
    </fieldset>
<% } %>