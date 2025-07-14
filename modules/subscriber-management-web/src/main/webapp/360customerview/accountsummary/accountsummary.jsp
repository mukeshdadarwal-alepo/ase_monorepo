<jsp:directive.include file= "360CustomerView.js.jsp"/>
<jsp:directive.include file= "accountSummaryScriptlet_refactored.jsp"/>
<%@page import="com.alepo.se.crm.pc.model.FreezeAccountPolicy"%>
<%@page import="com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException"%>
<%@page import="com.alepo.se.crm.billing.service.*"%>
<%@page import="com.alepo.se.crm.billing.model.Payments"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@include file="accountsummary_includes/banktypes.js.jsp" %>

<%
	request.setAttribute("_currentState", currentState.name());
	long timeStamp=new Date().getTime();
%>

<script type="text/javascript">
(function() {
	  // Add CSS override with high specificity to avoid lexicon menu to overflow
	  document.head.insertAdjacentHTML('beforeend', 
	    '<style>' +
	    '.yui3-widget.overlay, .lfr-icon-menu-open { z-index: 900 !important; }' +
	    '</style>'
	  );
	  
	  // Create observer to watch for YUI overlays being added to DOM
	  new MutationObserver(function(mutations) {
	    document.querySelectorAll('.yui3-widget.overlay').forEach(function(el) {
	      el.style.setProperty('z-index', '900', 'important');
	    });
	  }).observe(document.body, { childList: true, subtree: true });
	  
	  // force z-index on page load events
	  ['DOMContentLoaded', 'load'].forEach(function(event) {
	    window.addEventListener(event, function() {
	      document.querySelectorAll('.yui3-widget.overlay').forEach(function(el) {
	        el.style.setProperty('z-index', '900', 'important');
	      });
	    });
	  });
})();
function openDeletePopupLink() {
	modalPopup('Delete User', '<%=openDeletePopup.toString() %>','440','310');
}
</script>

<style type="text/css">
.aleposewrapper .fa-solid.fa-pen-to-square{
    font-size: 13px !important;
}
</style>
<form id="alepo-acountSummary-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">


<alepo-core:div class="container-fluid">
    <alepo-core:div class="row">
        <!-- Quick Actions -->
        <alepo-core:div class="col-12 col-md-3 col-lg-2 quicklink px-0 mb-3">
                <%@ include file="accountsummary_includes/quickLink.jsp"%>
        </alepo-core:div>

        <!-- Account Information -->
        <alepo-core:div class="col-12 col-md-4 col-lg-3 pl-md-3 px-0 mb-3">
            <%@ include file="accountsummary_includes/account.jsp"%>
        </alepo-core:div>

        <!-- Billing and Subscription -->
        <alepo-core:div class="col-12 col-md col-lg order-md-1 order-last pl-md-3 px-0">
            <alepo-core:div class="mb-3">
                <%@ include file="accountsummary_includes/billing.jsp"%>
            </alepo-core:div>
            <%@ include file="accountsummary_includes/subscription.jsp"%>
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>
</form>
