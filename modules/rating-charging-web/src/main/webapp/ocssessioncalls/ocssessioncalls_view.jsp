<%@ include file="../init.jsp"%>
<script type="text/javascript"
	src="/wintersky-theme/javascript/ase/onload.js?t=<%=request.getSession().getCreationTime()%>"></script>

<fieldset style="display: none;">
	<legend>
		<liferay-ui:message key="SEARCH" />
	</legend>
	<jsp:include page="ocssessioncalls_search.jsp"></jsp:include>
</fieldset>
<jsp:include page="ocssessioncalls_list.jsp"></jsp:include>
<alepo-core:help name="viewEDRs-guide"/>
