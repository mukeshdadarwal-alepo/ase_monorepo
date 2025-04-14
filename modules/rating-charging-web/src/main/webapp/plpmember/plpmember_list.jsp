<jsp:directive.include file="../init.jsp"/>

<alepo-datatable:datatable tableIdentifier="oTablePlpMember"	
	datatableColumns="
		checkbox,
	    table.plpmember.plpmember,
		table.plpmember.subscriptionIndex,
		[d]table.plpmember.ExpiryDate"	
	searchColumns="
		table.plpmember.plpmember,
		table.plpmember.subscriptionIndex"
	queryId="plpmember.list" 	
	languageKeyPrefix="PLPMEMBER"
	entityClass="<%=PLPMembers.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false" 
	aaSorting="[[ 2, 'asc']]"
	deleteVisible="false" deleteCMD="deletePLPMember" showUpdateLink="false" addUpdateWithPopup="false" >
</alepo-datatable:datatable>