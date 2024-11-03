<%@ include file="../init.jsp"%>
<%
 	int recId = Integer.parseInt(request.getParameter("recId"));
	LogPath record = LogPathLocalServiceUtil.getLogPath(recId);	
	
	actionURL.setParameter("CMD", "showlogs");
	actionURL.setParameter("recId",request.getParameter("recId"));
	actionURL.setParameter("nodeId",request.getParameter("nodeId"));
	
	ResourceURL serverProcessingPath = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	serverProcessingPath.setResourceID("/config/render");
	serverProcessingPath.setParameter("CMD", "showlogfolder");	
	serverProcessingPath.setParameter("recId",request.getParameter("recId"));
	serverProcessingPath.setParameter("nodeId",request.getParameter("nodeId"));
	
	
	PortletURL showlogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	showlogs.setParameter("CMD", "showlog");
	showlogs.setParameter("mvcPath", "/nodetypes/showlog.jsp");
	showlogs.setParameter("recId",request.getParameter("recId"));
	showlogs.setParameter("nodeId",request.getParameter("nodeId"));
	showlogs.setParameter("global","0");
	showlogs.setWindowState(LiferayWindowState.POP_UP);
%>
<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_PATH_IDENTIFIER" /></label><%= record.getPathName()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FOLDERPATH" /></label><%= record.getPath()%></p>
</div>

<alepo-datatable:datatable tableIdentifier="oTableLogFolderList"	
	datatableColumns="filename,
		length,
		path,
		view"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=serverProcessingPath.toString() %>"
	queryId="LogPaths.list"
	languageKeyPrefix="NODETYPES_LOGFILELIST"
	entityClass="<%=LogPath.class.getName() %>"
	hiddenColumnsIndex="0"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	linkColumnIndex="1"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="3">
		var checkboxHtml =  '<button type="button" class="btn btn-outline-primary btn-sm" onClick='return loadLogs("'+row['filename']+'")'>
			<i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_FILE"/>
		</button>';
        return checkboxHtml;
	</fnrender>
</alepo-datatable:datatable>
<script>
jQuery(document).ready(function(){
	createAccordian();
});
function loadLogs(path){
	return loadContents('<%=showlogs%>&filePath='+path);
}
</script>
