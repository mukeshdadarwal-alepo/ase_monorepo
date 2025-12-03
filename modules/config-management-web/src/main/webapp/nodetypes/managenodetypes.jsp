<%@ include file="../init.jsp"%>
<%
resourceURL.setParameter("CMD", "managenodetype");

%>
<script type="text/javascript">
	
	 function onSuccessExecute(data){
		 oTableNodeTypes.draw(true);
	 }
	
</script> 
	
<alepo-datatable:datatable tableIdentifier="oTableNodeTypes"	
	datatableColumns="table.ConfNodeTypes.recId,
		table.ConfNodeTypes.typeName,
		table.ConfNodeTypes.params,
		table.ConfNodeTypes.installationPath"
	sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
	sAjaxSource="<%=resourceURL.toString() %>"
	queryId="ConfNodeTypes.list"
	languageKeyPrefix="NODETYPES_MANAGE_NODE_TYPES"
	entityClass="<%=ConfNodeType.class.getName() %>"
	addVisible="false"
	updateMvcPath="/nodetypes/addnodetype.jsp"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="false" showUpdateLink="true" 
	addUpdateWithPopup="true"
	linkColumnIndex="1"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]"
	popupWidthHeight="600,305">
</alepo-datatable:datatable>