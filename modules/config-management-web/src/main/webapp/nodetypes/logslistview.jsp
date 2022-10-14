<%@ include file="../init.jsp"%>
<%

PortletURL addLog = renderResponse.createRenderURL();
addLog.setWindowState(LiferayWindowState.POP_UP);
addLog.setParameter("CMD", "processlog");
addLog.setParameter("nodeType", request.getParameter("nodeType"));
addLog.setParameter("mvcPath", "/nodetypes/addlog.jsp");
%>
<script>
function addPopup(){
	modalPopup('ADD_LOGFILE', '<%=addLog.toString()%>', 500,350);
}
function onSuccessExecute(data){
	oTableLogsList.draw(true);
}
function loglistpushfunction(formId, data){
	data['appFilter']='table.LogPaths.nodeType:'+ <%=request.getParameter("nodeType")%>;
}
function showEditPopup(id){
	var url = '<%=addLog%>';
	modalPopup('Update Log File Info',url+"&recId="+id,500,350);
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
	beforecallbackfunction="loglistpushfunction"
	linkColumnIndex="1"
	popupWidthHeight="500,350">
	<fnrender columnIndex="1">
		var a =  '<a href="#" onclick="return showEditPopup('+row['recId']+')">'+row['pathName']+' </a>';
	              						return a;
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="add-button" class="add-button" languageKey="NODETYPES_LOGFILELIST_ADD" onClick="addPopup();"/>
    </actionHTML>
</alepo-datatable:datatable>
Fix the Log update here