<%@ include file="../init.jsp"%>

<script type="text/javascript">

		function onSuccessExecute(data){
			 oTableNodeList.draw(true);
		}

</script>
<alepo-datatable:datatable tableIdentifier="oTableNodeList"
	datatableColumns="table.ConfOperations.recId,
		table.ConfOperations.operationName,
		table.ConfOperations.operationType,
		checkBox"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfOperations.list"
	languageKeyPrefix="NODETYPES_MANAGE_OPERATIONS"
	entityClass="<%=ConfOperations.class.getName() %>"
	addVisible="true"
	addMvcPath="/nodetypes/addoperation.jsp"
	updateMvcPath="/nodetypes/addoperation.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	deleteCMD="opsdelete"
	popupWidthHeight="600,550">
	
	
</alepo-datatable:datatable>