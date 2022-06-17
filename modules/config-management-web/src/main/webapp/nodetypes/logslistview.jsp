<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.config.management.model.ConfNode" %>

nodeType : <%=request.getParameter("nodeType")%>
<%

PortletURL addLog = renderResponse.createRenderURL();
addLog.setWindowState(LiferayWindowState.POP_UP);
addLog.setParameter("CMD", "addlog");
addLog.setParameter("nodeType", request.getParameter("nodeType"));
addLog.setParameter("mvcPath", "/nodetypes/addlog.jsp");
%>
<script>
function addPopup(){
	console.log('addPopup');
	modalPopup('ADD_LOGFILE', '<%=addLog.toString()%>',null, 450, 450);
}
function onSuccessExecute(data){
	oTableLogsList.draw(true);
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableLogsList"	
	datatableColumns="table.LogPaths.recId,
		table.LogPaths.pathName,
		table.LogPaths.path_,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="LogPaths.list"
	languageKeyPrefix="NODETYPES_LOGFILELIST"
	entityClass="<%=LogPath.class.getName() %>"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1">
	<actionHTML>
    	<alepo-core:button id="add-button" class="add-button" languageKey="ADD_LOGFILE" onClick="addPopup()"/>
    </actionHTML>
</alepo-datatable:datatable>
