<%@ include file="../../init.jsp"%>


<%	
%>

<script type="text/javascript" language="javascript"
	src="<%=ctxPath%>/js/custom.js"></script>
<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />	
<alepo-core:div class="card">	
<form id="event-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<alepo-core:div class="taglib-search-iterator">
	<alepo-core:div class="row">
		<alepo-core:div class="col-md-6 pb-2">
			Send SMS?
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="row">
		<alepo-core:div class="col-md-6 pb-2">
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="row">
		<alepo-core:div class="col-md-6 pb-2">
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
			<input type="submit" class="cancel-button" value="<liferay-ui:message key="OK"/>" />
			<input type="submit" onClick="Liferay.Popup.close(this);" id="cancel-button" value="<liferay-ui:message key="CANCEL"/>" />
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>
</form>
</alepo-core:div>