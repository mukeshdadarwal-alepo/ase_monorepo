<%@ include file="../init.jsp"%>
<%
try{
 	int recId = Integer.parseInt(request.getParameter("recId"));
	LogPath record = LogPathLocalServiceUtil.getLogPath(recId);	
/* 	int nodeId = Integer.parseInt(request.getParameter("nodeId"));
	ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);	
 */
 
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	//actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("mvcPath", "/nodetypes/showlog.jsp");
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "showlogs");
	actionURL.setParameter("recId",request.getParameter("recId"));
	actionURL.setParameter("nodeId",request.getParameter("nodeId"));
	
	ResourceURL serverProcessingPath = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	//serverProcessingPath.setParameter("struts_action", strutsActionPath);
	serverProcessingPath.setParameter("mvcPath", "/nodetypes/showTracelogs.jsp");
	serverProcessingPath.setParameter("CMD", "showTracelogs");	
	serverProcessingPath.setParameter("recId",request.getParameter("recId"));
	serverProcessingPath.setParameter("nodeId",request.getParameter("nodeId"));
	serverProcessingPath.setParameter("traceInstace",request.getParameter("traceInstace"));
	
	String traceInstance = request.getParameter("traceInstace").toString()+"/";
	
	PortletURL showlogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	showlogs.setParameter("CMD", "showlog");
	showlogs.setParameter("mvcPath", "/nodetypes/showlog.jsp");
	showlogs.setParameter("recId",request.getParameter("recId"));
	showlogs.setParameter("nodeId",request.getParameter("nodeId"));
	showlogs.setParameter("global", request.getParameter("global"));
	showlogs.setWindowState(LiferayWindowState.POP_UP);
	
	String dirname=request.getParameter("traceInstace");
	
	
 %>
 
 <div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_PATH_IDENTIFIER" /></label><%= record.getPathName()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FOLDERPATH" /></label><%= record.getPath()%>/<%=traceInstance%></p>
</div>	

<script>
function loadShowTraceLogs(path){
 	return parent.loadContents('<%=showlogs%>&IsTraceLog=1&directoryname=<%=dirname%>&filePath='+"<%=traceInstance%>"+path); 
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableTraceConfigurationsList"
	datatableColumns="filename,
	length,
	path,
	view"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=serverProcessingPath.toString() %>"
	queryId="TraceConfigurations.list"
	languageKeyPrefix="NODETYPES_PATH_IDENTIFIER"
	entityClass="<%=TraceConfigurations.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	deleteVisible="false" showUpdateLink="false" 
	addUpdateWithPopup="false"
	linkColumnIndex="1"
	popupWidthHeight="600,550"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	
	<fnrender columnIndex="3">
		var checkboxHtml =  '<button type="button" class="btn btn-outline-primary btn-sm" id="showtrace" onClick='return loadShowTraceLogs("'+row['filename']+'")'>
			<i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_FILE"/>
		</button>';
	    return checkboxHtml;
	</fnrender>
	
	</alepo-datatable:datatable>
<%}catch(Exception e){%>
    <liferay-ui:error key="error" message="The Logs are not available" />
<%}%>