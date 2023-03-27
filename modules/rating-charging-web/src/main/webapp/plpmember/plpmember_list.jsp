
<jsp:directive.include file="../init.jsp"/>


<alepo-core:help name="plp-guide"></alepo-core:help>
<alepo-datatable:datatable tableIdentifier="oTablePlpMember"	
	datatableColumns="
	    table.plpmember.plpmember,
		table.plpmember.subscriptionIndex,
		table.plpmember.ExpiryDate,
		checkbox"	
	searchColumns="
		table.plpmember.plpmember,
		table.plpmember.subscriptionIndex"
	queryId="plpmember.list" 	
	languageKeyPrefix="PLPMEMBER"
	entityClass="<%=PLPMembers.class.getName()%>"
	addVisible="false" 
	deleteVisible="false" deleteCMD="deletePLPMember" showUpdateLink="false" addUpdateWithPopup="false" >
</alepo-datatable:datatable>