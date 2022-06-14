<%@ include file="../init.jsp"%>
<alepo-datatable:datatable tableIdentifier="oTableConfFilePathsList"	
	datatableColumns="table.ConfFilePaths.recId,
		table.ConfFilePaths.pathName,
		table.ConfFilePaths.path_,
		checkBox"
	sDom="<\\\"alptabletop\\\"lf>r<\\\"alptablewrapper\\\"t>ip<\\\"alptablebottom\\\">"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfFilePaths.list"
	languageKeyPrefix="NODETYPES_CONFIGURATION_FILELIST"
	entityClass="<%=LogPath.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="true"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	popupWidthHeight="450,350">
</alepo-datatable:datatable>