<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<alepo-core:help name="currencyExchangeRate-guide"/>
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
	defaultDate="1" dataColumnToAddDefaultDateSerach="table.CURRENCYEXCHANGERATES.IMPORTDATE">
</alepo-datatable:datatable>
