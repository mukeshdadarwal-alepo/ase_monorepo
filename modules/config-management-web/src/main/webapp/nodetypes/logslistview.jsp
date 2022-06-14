<%@ include file="../init.jsp"%>
nodeType : <%=request.getParameter("nodeType")%>
<%
PortletURL addLog = renderResponse.createRenderURL();
addLog.setWindowState(LiferayWindowState.POP_UP);
addLog.setParameter("CMD", "addlog");
addLog.setParameter("nodeType", request.getParameter("nodeType"));
addLog.setParameter("mvcPath", "/nodetypes/addlog.jsp");
%>
<alepo-datatable:datatable tableIdentifier="oTableLogsList"	
	datatableColumns="table.LogPaths.recId,
		table.LogPaths.pathName,
		table.LogPaths.path_,
		checkBox"
	sDom="<\\\"alptabletop\\\"lf>r<\\\"alptablewrapper\\\"t>ip<\\\"alptablebottom\\\">"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="LogPaths.list"
	languageKeyPrefix="NODETYPES_LOGFILELIST"
	entityClass="<%=LogPath.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	popupWidthHeight="450,350">
	<actionHTML>
    	<alepo-core:button id="add-button" class="add-button" languageKey="ADD_LOGFILE" onClick="addPopup()"/>
    </actionHTML>
</alepo-datatable:datatable>
<script>
function addPopup(){
	console.log('addPopup');
	modalPopup('ADD_LOGFILE', '<%=addLog.toString()%>',null, 450, 450);
}
</script>