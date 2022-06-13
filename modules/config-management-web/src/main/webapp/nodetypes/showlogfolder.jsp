<%@ include file="../init.jsp"%>
recId: <%=request.getParameter("recId") %>
nodeId: <%=request.getParameter("nodeId") %>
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
	showlogs.setParameter("recId",request.getParameter("recId"));
	showlogs.setParameter("nodeId",request.getParameter("nodeId"));
	showlogs.setParameter("global","0");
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
	sDom="lfrtip"
	sAjaxSource="<%=serverProcessingPath.toString() %>"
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
