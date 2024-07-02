<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.config.management.model.LogPath" %>
<%
String strutsPath = "/ase/confmanage_action";
String FileName= request.getParameter("filePath");


//PortletURL showlogs =renderResponse.createRenderURL();
PortletURL showlogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
showlogs.setParameter("mvcPath", "/nodetypes/showlog.jsp");
showlogs.setParameter("CMD", "showlog");
showlogs.setParameter("nodeType", request.getParameter("nodeType"));
showlogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp

//Added for new requ on 25-11-14
//PortletURL showTracelogs =renderResponse.createRenderURL();
PortletURL showTracelogs = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
showTracelogs.setWindowState(LiferayWindowState.POP_UP);
showTracelogs.setParameter("mvcPath", "/nodetypes/showTracelogs.jsp");
showTracelogs.setParameter("CMD", "showTracelogs");
showTracelogs.setParameter("nodeType", request.getParameter("nodeType"));
showTracelogs.setParameter("global", request.getParameter("global"));//added so we can get it on showlog.jsp

/// Dynamic Query to get log's folder recid.
String OCS_HOME = "";
OCS_HOME=System.getenv("OCS_HOME");
OCS_HOME=OCS_HOME+"/Logs/Trace";
LogPath logpath=null;

DynamicQuery query = LogPathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("path").eq(OCS_HOME));

                         
                            
List<LogPath> listLogPath = (List) LogPathLocalServiceUtil.dynamicQuery(query);

if (listLogPath != null && listLogPath.size() > 0)
 {
   logpath = listLogPath.get(0);
   showlogs.setParameter("recId",Long.toString(logpath.getRecId()));
   showTracelogs.setParameter("recId",Long.toString(logpath.getRecId()));
}                            

%>
	   
<script>


function loadLogs(id){
	parent.loadContents('<%=showTracelogs%>&IsTraceLog=1&traceInstace=<%=FileName%>&nodeId='+id);	
}
function confNodesListPushfunction(formId, data){
	data['appFilter']='table.confnodes.nodeType:<%=request.getParameter("nodeType")%>';
}

</script>
<alepo-datatable:datatable tableIdentifier="oTableConfnodes"
	datatableColumns="table.confnodes.RECID,
	table.confnodes.HOST,
	view"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodes.list"
	languageKeyPrefix="NODETYPES_FOLDERPATH"
	entityClass="<%=ConfNode.class.getName() %>"
	hiddenColumnsIndex="0"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	deleteVisible="false" showUpdateLink="false" 
	addUpdateWithPopup="false"
	linkColumnIndex="1"
	beforecallbackfunction="confNodesListPushfunction"
	popupWidthHeight="600,550"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	
	<fnrender columnIndex="2">
		var checkboxHtml =  '<button type="button" id="confnodelist" class="btn btn-outline-primary btn-sm" onClick='loadLogs('+row['RECID']+');Liferay.Popup.close(this);'>
			<i class="fa-solid fa-eye btn-icon"></i><liferay-ui:message key="VIEW_LOG"/>
		</button>';	
	    return checkboxHtml;
	</fnrender>
	
	</alepo-datatable:datatable>
