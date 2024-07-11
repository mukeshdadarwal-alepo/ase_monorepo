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
	modalPopup('<liferay-ui:message key="ADD_LOGFILE"/>', '<%=addLog.toString()%>', 500,320);
}
function onSuccessExecute(data){
	oTableLogsList.draw(true);
}
function loglistpushfunction(formId, data){
	data['appFilter']='table.LogPaths.nodeType:'+ <%=request.getParameter("nodeType")%>;
}
function showEditPopup(id){
	var url = '<%=addLog%>';
	modalPopup('Update Log File Info',url+"&recId="+id,500,300);
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableLogsList"	
	datatableColumns="
		checkBox,
		table.LogPaths.recId,
		table.LogPaths.pathName,
		table.LogPaths.path_"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="LogPaths.list"
	languageKeyPrefix="NODETYPES_LOGFILELIST"
	entityClass="<%=LogPath.class.getName() %>"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	addUpdateWithPopup="true"
	beforecallbackfunction="loglistpushfunction"
	linkColumnIndex="2"
	deleteKeyColumnIndex="1"
	popupWidthHeight="500,350">
	<fnrender columnIndex="2">
		var a =  '<a href="#" onclick="return showEditPopup('+row['recId']+')">'+row['pathName']+' </a>';
	        return a;
	</fnrender>
	<actionHTML>
    	<alepo-core:button id="add-button" class="add-button float-right" iconClass="fa-solid fa-plus btn-icon" languageKey="NODETYPES_LOGFILELIST_ADD" onClick="addPopup();"/>
    </actionHTML>
</alepo-datatable:datatable>