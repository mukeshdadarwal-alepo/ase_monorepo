
<jsp:directive.include file= "360CustomerView.js.jsp"/>














<script type="text/javascript" src="/wintersky-theme/javascript/ase/common.ajax.js?t=' + <%=request.getSession().getCreationTime()%> + '"></script>
<%@include file="accountSummaryScriptlet.jsp" %>
<%
	request.setAttribute("_currentState", currentState.name()); 
%>

<script>
function openDeletePopupLink() {
	modalPopup('Delete User', '<%=openDeletePopup.toString() %>');
}
</script>
<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />	
<form id="alepo-acountSummary-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">


	<div class="row" style="padding:5px">
		<%	int columnSize2 = 4;
			int columnSize3 = 5;
			if(!(Boolean)request.getAttribute("quickLinksEnabled"))
			{
			    columnSize2 = 4;
			    columnSize3 = 5;
			}
		%>
	
		<c:if test="${quickLinksEnabled}">
			<div class="col-lg-2  col-md-2 col-sm-2" style="padding-left: 0px;padding-right: 0px;">
				<%@ include file="accountsummary_includes/quickLink.jsp"%>
			</div>
		</c:if>
			<div class="col-lg-<%=columnSize2%>  col-md-<%=columnSize2%> col-sm-<%=columnSize2%>" style="padding-left: 10px;padding-right: 10px;">
					<%@ include file="accountsummary_includes/account_and_billing.jsp"%>
			</div>
			<div class="col-lg-<%=columnSize3%>  col-md-<%=columnSize3%> col-sm-<%=columnSize3%>" style="padding-left: 10px;padding-right: 10px;">
					<%@ include file="accountsummary_includes/subscription.jsp"%>
			</div>
		<c:if test="${not quickLinksEnabled}">	
			<div class="col-lg-3  col-md-3" style="padding-left: 10px;padding-right: 10px;">
				<%@ include file="accountsummary_includes/offers_and_reports.jsp"%>
			</div>
		</c:if>	
	</div>	 
	<br/>
	<hr/>
	<br/>
</form>