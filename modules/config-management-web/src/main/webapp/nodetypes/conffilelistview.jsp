<%@ include file="../init.jsp"%>

<<script type="text/javascript">
		function onSuccessExecute(data){
			oTableConfFilePathsList.draw(true);
		}
		function confFileListPushfunction(formId, data){
			data['appFilter']='table.ConfFilePaths.nodeType:<%=request.getParameter("nodeType")%>,table.ConfFilePaths.isGlobal:<%=request.getParameter("global")%>';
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
	addVisible="true"
	addMvcPath="/nodetypes/addconfig.jsp"
	updateMvcPath="/nodetypes/addconfig.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	beforecallbackfunction="confFileListPushfunction"
	linkColumnIndex="1"
	popupWidthHeight="880,750">
	
	<fnrender columnIndex="3"> 
		if (row['isHidden'] == '1' || row['isHidden'] == 'true')
		{ 
			return "Yes"; 
		} 
		return "No"; 
	</fnrender>
</alepo-datatable:datatable>