<%@include file="../../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.subscriber.model.SubscriberDetail"%>
<%@page import="com.liferay.portal.kernel.util.HtmlUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.PortletURLFactoryUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="javax.portlet.PortletURL"%>

<%
String subscriberId = request.getParameter("subscriberId");
String email = request.getParameter("email");

if (email == null || email.isEmpty()) {
    try {
        SubscriberDetail details = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(subscriberId));
        email = details != null ? details.getEmail() : "";
    } catch (Exception e) {
        // Handle exception if needed
        email = "";
    }
}

// Clean up values to prevent duplicates
if (subscriberId != null && subscriberId.contains(",")) {
    subscriberId = subscriberId.split(",")[0].trim();
}
if (email != null && email.contains(",")) {
    email = email.split(",")[0].trim();
}

// Remove any URL parameters from email
int paramIndex = -1;
if (email != null) {
    paramIndex = email.indexOf('?');
}
if (paramIndex != -1) {
    email = email.substring(0, paramIndex).trim();
}

// Create action URL with only the necessary action parameter
PortletURL resetPasswordActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
resetPasswordActionURL.setParameter("CMD", "requestPassword");

boolean emailMissing = (email == null || email.trim().isEmpty());
%>

<script type="text/javascript">
    jQuery(document).ready(function() {
        if (document.getElementById('alepo-resetPassword-fm')) {
            makeAjaxSubmit('alepo-resetPassword-fm', true, true);
        }
    });
    function onSuccessExecute(data){
        parent.$('#reload-account-summary').click();
        $('#update-button').css('display','none');
        $('#comment').hide();
    }
</script>

<alepo-core:div class="container-fluid">
<% if (emailMissing) { %>
    <alepo-core:div class="taglib-search-iterator row px-4">
        <alepo-core:div class="col-md-12 pb-2">
            <alepo-core:div class="row">
                <span class="text-danger">Email is not configured for this account.</span>
            </alepo-core:div>
        </alepo-core:div>
    </alepo-core:div>
    <alepo-core:div class="actions alepo-card-footer mx-2">
        <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
        </button>
    </alepo-core:div>
<% } else { %>
    <form id="alepo-resetPassword-fm" name="<portlet:namespace/>fm" action="<%=resetPasswordActionURL.toString()%>" method="POST">
        <input type="hidden" name="<%=renderResponse.getNamespace()%>subscriberId" value="<%=HtmlUtil.escape(subscriberId)%>">
        <input type="hidden" name="<%=renderResponse.getNamespace()%>email" value="<%=HtmlUtil.escape(email)%>">

        <alepo-core:div class="taglib-search-iterator row px-4">
            <alepo-core:div class="col-md-12 pb-2" id="comment">
                <alepo-core:div class="row">
                    Are you sure you want to reset the password for this account?
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-12 pb-2">
                <alepo-core:div class="row">
                    <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
                </alepo-core:div>
                <alepo-core:div class="row">
                    <textarea name="<%=renderResponse.getNamespace()%>comments" class="w-100 required" maxchars="750"></textarea>
                </alepo-core:div>
            </alepo-core:div>
        </alepo-core:div>

        <alepo-core:div class="actions alepo-card-footer mx-2">
            <button id="update-button" type="submit"><i class="fa-solid fa-key btn-icon"></i>
                <liferay-ui:message key="Reset Password" />
            </button>
            <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
            </button>
        </alepo-core:div>
    </form>
<% } %>
</alepo-core:div>
