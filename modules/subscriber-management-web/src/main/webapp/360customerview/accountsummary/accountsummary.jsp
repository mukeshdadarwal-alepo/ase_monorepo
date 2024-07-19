<jsp:directive.include file= "360CustomerView.js.jsp"/>
<jsp:directive.include file= "accountSummaryScriptlet.jsp"/>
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


	<alepo-core:div class="row" style="padding:5px">
		
  		<c:if test="${quickLinksEnabled}">
			<alepo-core:div class="col-auto quicklink px-0 mx-2">
					<%@ include file="accountsummary_includes/quickLink.jsp"%>
			</alepo-core:div>
  		</c:if>
  		<alepo-core:div class="col-auto px-0 mx-2">
                <%@ include file="accountsummary_includes/account.jsp"%>
        </alepo-core:div>
		<alepo-core:div class="col-lg  col-md col-sm">
		        <alepo-core:div class="col-lg  col-md col-sm">
                    <%@ include file="accountsummary_includes/billing.jsp"%>
                </alepo-core:div>
				<%@ include file="accountsummary_includes/subscription.jsp"%>
<%-- 				<%@ include file="accountsummary_includes/offers_and_reports.jsp"%> --%>
		</alepo-core:div>		
	</alepo-core:div>	 
</form>
