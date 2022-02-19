<%@include file="../init.jsp"%>

<alepo-datatable:datatable tableIdentifier="oTableEventType"	
	datatableColumns="table.eventtype.EVENTTYPEID,
	table.eventtype.CLASSNAME,
	table.eventtype.TYPENAME,
	checkbox"
	searchColumns="
		table.eventtype.EVENTTYPEID,
	table.eventtype.TYPENAME"
	queryId="EventType.list"
	languageKeyPrefix="EVENTTYPE"
	sortedColumnIndex="1"
	aaSorting="[[ 1, 'asc']]"
	processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
	deleteVisible="false"
	addVisible="true"
	entityClass="<%=EventType.class.getName()%>"
	hidddenColumnsIndex="0">
</alepo-datatable:datatable>


	
