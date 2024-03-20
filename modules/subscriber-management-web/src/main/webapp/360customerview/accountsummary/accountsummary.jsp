<jsp:directive.include file= "360CustomerView.js.jsp"/>
<jsp:directive.include file= "accountSummaryScriptlet.jsp"/> 

<%
	request.setAttribute("_currentState", currentState.name());
	long timeStamp=new Date().getTime();
%>

<script type="text/javascript">
function openDeletePopupLink() {
	modalPopup('Delete User', '<%=openDeletePopup.toString() %>','450','340');
}
</script>
<form id="alepo-acountSummary-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">


	<alepo-core:div class="row" style="padding:5px">
		
  		<c:if test="${quickLinksEnabled}"> 
			<alepo-core:div class="col-lg-2  col-md-2 col-sm-2">
					<%@ include file="accountsummary_includes/quickLink.jsp"%>
			</alepo-core:div>
  		</c:if> 
		<alepo-core:div class="col-lg-5  col-md-5 col-sm-5">
			<%@ include file="accountsummary_includes/account_and_billing.jsp"%>
		</alepo-core:div>
		<alepo-core:div class="col-lg-5  col-md-5 col-sm-5">
			<%@ include file="accountsummary_includes/subscription.jsp"%>
		</alepo-core:div>
		<c:if test="${not quickLinksEnabled}">
			<alepo-core:div class="col-lg-4  col-md-4">
			<%@ include file="accountsummary_includes/offers_and_reports.jsp"%>
			</alepo-core:div>
		</c:if>	
	</alepo-core:div>	 
</form>
