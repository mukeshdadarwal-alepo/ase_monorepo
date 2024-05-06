<jsp:directive.include file="../init.jsp" />

<alepo-datatable:datatable tableIdentifier="oTableBL"	
	datatableColumns="
		[d]table.CURRENCYEXCHANGERATES.IMPORTDATE,
		table.CURRENCYEXCHANGERATES.FROMCURRENCYNAME,
		table.CURRENCYEXCHANGERATES.TOCURRENCYNAME,
		table.CURRENCYEXCHANGERATES.EXCHANGERATE"
	searchColumns="
		table.CURRENCYEXCHANGERATES.FROMCURRENCYNAME,
		table.CURRENCYEXCHANGERATES.TOCURRENCYNAME,
		table.CURRENCYEXCHANGERATES.EXCHANGERATE,
		[d]table.CURRENCYEXCHANGERATES.IMPORTDATE"
	queryId="CURRENCYEXCHANGERATES.LIST"	
	languageKeyPrefix="CURRENCYEXCHANGERATES"
    addVisible="false"
	entityClass="<%=CurrencyExchangeRates.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	defaultDate="1"
	sortedColumnIndex="1"
    aaSorting="[[1,'asc']]"
    dataColumnToAddDefaultDateSearch="table.CURRENCYEXCHANGERATES.IMPORTDATE">
</alepo-datatable:datatable>