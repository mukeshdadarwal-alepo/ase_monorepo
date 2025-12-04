/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.billing.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;


/**
 * The table class for the &quot;currencyexchangerates&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see CurrencyExchangeRates
 * @generated
 */
public class CurrencyExchangeRatesTable extends BaseTable<CurrencyExchangeRatesTable>
{

    public static final CurrencyExchangeRatesTable INSTANCE = new CurrencyExchangeRatesTable();
    public final Column<CurrencyExchangeRatesTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<CurrencyExchangeRatesTable, Long> currencyRatesIndex = createColumn("CurrencyRatesIndex", Long.class, Types.BIGINT,
            Column.FLAG_PRIMARY);
    public final Column<CurrencyExchangeRatesTable, String> fromCurrencyName = createColumn("FromCurrencyName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CurrencyExchangeRatesTable, String> toCurrencyName = createColumn("ToCurrencyName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<CurrencyExchangeRatesTable, Double> exchangeRate = createColumn("ExchangeRate", Double.class, Types.DOUBLE,
            Column.FLAG_DEFAULT);
    public final Column<CurrencyExchangeRatesTable, Date> importDate = createColumn("ImportDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);


    private CurrencyExchangeRatesTable()
    {
        super("currencyexchangerates", CurrencyExchangeRatesTable::new);
    }
}