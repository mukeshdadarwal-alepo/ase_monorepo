<%@ include file="../init.jsp"%>

<%
PortletURL addConfig = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
addConfig.setWindowState(LiferayWindowState.POP_UP);
addConfig.setParameter("CMD", "addconfig");
addConfig.setParameter("nodeType", request.getParameter("nodeType"));
addConfig.setParameter("global", request.getParameter("global"));
addConfig.setParameter("mvcPath", "/nodetypes/addconfig.jsp");
%>

<script type="text/javascript">
		function updateURL(recordId){
			var url = '<%=addConfig%>' + '&' + '<%=plns%>' + 'recId='+ recordId;
			modalPopup('Details', url,730,540,null);

		}
		function onSuccessExecute(data){
			oTableConfFilePathsList.draw(true);
		}
		function confFileListPushfunction(formId, data){
			data['appFilter']='table.ConfFilePaths.nodeType:<%=request.getParameter("nodeType")%>,table.ConfFilePaths.isGlobal:<%=request.getParameter("global")%>';
		}
		function openAddButton(){
		    modalPopup('Add Configuration File', '<%=addConfig.toString()%>',730,540);
		}
</script>

<alepo-datatable:datatable tableIdentifier="oTableConfFilePathsList"	
	datatableColumns="
		checkBox,
		table.ConfFilePaths.recId,
		table.ConfFilePaths.pathName,
		table.ConfFilePaths.path_,
		table.ConfFilePaths.isHidden"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfFilePaths.list"
	languageKeyPrefix="NODETYPES_CONFIGURATION_FILELIST"
	entityClass="<%=ConfFilePath.class.getName() %>"
	addVisible="false"
	addMvcPath="/nodetypes/addconfig.jsp"
	updateMvcPath="/nodetypes/addconfig.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="false" 
	addUpdateWithPopup="false"
	deleteKeyColumnIndex="1"
	beforecallbackfunction="confFileListPushfunction"
	linkColumnIndex="2"
	popupWidthHeight="880,750"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	<fnrender columnIndex="2">
			return '<a href="javascript: ;;" onclick="updateURL(' + row['recId'] + ');">' + row['pathName'] + '</a>';
	</fnrender>
	<fnrender columnIndex="4"> 
		if (row['isHidden'] == '1' || row['isHidden'] == 'true')
		{ 
			return "Yes"; 
		} 
		return "No"; 
	</fnrender>
	<actionHTML>
        <alepo-core:button id="add-button" class="add-button float-right" iconClass="fa-solid fa-plus btn-icon" languageKey="Add Configuration File" onClick="openAddButton();"/>
    </actionHTML>
</alepo-datatable:datatable>