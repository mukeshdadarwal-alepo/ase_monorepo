<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.OperationsHistory"/>
<jsp:directive.include file="../init.jsp" />
<alepo-datatable:datatable tableIdentifier="oTableOperationsHistory"	
	datatableColumns="
		table.OperationsHistory.operationsEventIndex,
		table.users.userId,
		[d]table.OperationsHistory.EVENTDATE,
		table.operationshistory.UPDATESUMMARY,
		table.operationshistory.SOURCE,
		[ip]table.OperationsHistory.SOURCEIP"
	searchColumns="
		table.users.userId,
		[d]table.OperationsHistory.eventDate"
	queryId="REFILL.LIST" 	
	languageKeyPrefix="OPERATIONSHISTORY"
	entityClass="<%=OperationsHistory.class.getName()%>"
	hidddenColumnsIndex="0" 
	addVisible="true" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="3">
		return oObj.aData[3].substring(oObj.aData[3].indexOf('{') + 1,oObj.aData[3].indexOf('}') -1);
	</fnrender>	
</alepo-datatable:datatable>


















