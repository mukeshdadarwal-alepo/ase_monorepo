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
			modalPopup('Details', url,880,750,null);

		}
		function onSuccessExecute(data){
			oTableConfFilePathsList.draw(true);
		}
		function confFileListPushfunction(formId, data){
			data['appFilter']='table.ConfFilePaths.nodeType:<%=request.getParameter("nodeType")%>,table.ConfFilePaths.isGlobal:<%=request.getParameter("global")%>';
		}
		function openAddButton(){
		    modalPopup('Add Configuration File', '<%=addConfig.toString()%>',880,750);
		}
</script>

<alepo-datatable:datatable tableIdentifier="oTableConfFilePathsList"	
	datatableColumns="table.ConfFilePaths.recId,
		table.ConfFilePaths.pathName,
		table.ConfFilePaths.path_,
		table.ConfFilePaths.isHidden,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfFilePaths.list"
	languageKeyPrefix="NODETYPES_CONFIGURATION_FILELIST"
	entityClass="<%=ConfFilePath.class.getName() %>"
	addVisible="false"
	addMvcPath="/nodetypes/addconfig.jsp"
	updateMvcPath="/nodetypes/addconfig.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="false"
	beforecallbackfunction="confFileListPushfunction"
	linkColumnIndex="1"
	popupWidthHeight="880,750">
	<fnrender columnIndex="1">
			return '<a href="javascript: ;;" onclick="updateURL(' + row['recId'] + ');">' + row['pathName'] + '</a>';
	</fnrender>
	<fnrender columnIndex="3"> 
		if (row['isHidden'] == '1' || row['isHidden'] == 'true')
		{ 
			return "Yes"; 
		} 
		return "No"; 
	</fnrender>
	<actionHTML>
        <alepo-core:button id="add-button" class="add-button update-button" languageKey="Add Configuration File" onClick="openAddButton();"/>
    </actionHTML>
</alepo-datatable:datatable>