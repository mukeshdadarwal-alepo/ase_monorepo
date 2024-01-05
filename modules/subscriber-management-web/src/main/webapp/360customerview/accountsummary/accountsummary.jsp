<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file= "360CustomerView.js.jsp"/>
<jsp:directive.page import="com.liferay.portal.theme.ThemeDisplay"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.StringUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.service.UserLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.delegate.handler.*"/>
<jsp:directive.page import="com.alepo.constants.SubscriberState"/>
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
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	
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
