<%@ include file="../init.jsp"%>
<alepo-datatable:datatable tableIdentifier="oTableCMLogsList"	
	datatableColumns="table.cn.recId,
		table.c.configId,
		table.c.configurationfile,
		table.n.host,
		table.cn.UPDATEDDATE,
		table.cn.ISPROCESSED,
		table.c.UPDATINGHOST,
		table.cn.SVNVERSION,
		table.c.updatingUser"
	sAjaxSource="<%=resourceURL.toString() %>"	
	queryId="conf.configuration.list"
	languageKeyPrefix="NODETYPES_CONFIG_CHANGE_LOGS"
	entityClass="<%=ConfNode.class.getName() %>"
	hidddenColumnsIndex="0"
	addVisible="false"
	addMvcPath="/nodetypes/addlog.jsp"
	updateMvcPath="/nodetypes/addlog.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	popupWidthHeight="450,450">
	
</alepo-datatable:datatable>