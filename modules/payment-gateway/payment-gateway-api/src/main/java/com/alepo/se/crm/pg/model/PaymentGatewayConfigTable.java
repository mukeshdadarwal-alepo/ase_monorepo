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
package com.alepo.se.crm.pg.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;


/**
 * The table class for the &quot;PaymentGatewayConfig&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayConfig
 * @generated
 */
public class PaymentGatewayConfigTable extends BaseTable<PaymentGatewayConfigTable>
{

    public static final PaymentGatewayConfigTable INSTANCE = new PaymentGatewayConfigTable();
    public final Column<PaymentGatewayConfigTable, Long> companyId = createColumn("companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Long> gatewayIndex = createColumn("gatewayIndex", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
    public final Column<PaymentGatewayConfigTable, String> gatewayName = createColumn("gatewayName", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> gatewayURL = createColumn("gatewayURL", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> isEnabled = createColumn("isEnabled", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> showCreditCardPanel = createColumn("showCreditCardPanel", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> skipReturedURLValidation = createColumn("skipReturedURLValidation", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> gatewayIdentifier = createColumn("gatewayIdentifier", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Integer> gatewayType = createColumn("gatewayType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> parametersBeanshell = createColumn("parametersBeanshell", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> hashEnabled = createColumn("hashEnabled", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> hashRequestKey = createColumn("hashRequestKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Integer> hashCalculationType = createColumn("hashCalculationType", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Integer> responseValidationType = createColumn("responseValidationType", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> hashMethod = createColumn("hashMethod", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> queryHashMethod = createColumn("queryHashMethod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseHashMethod = createColumn("responseHashMethod", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> hashParamData = createColumn("hashParamData", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> hashBeanShell = createColumn("hashBeanShell", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseHashKey = createColumn("responseHashKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseHashParameters = createColumn("responseHashParameters", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseBeanShell = createColumn("responseBeanShell", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseStatusKey = createColumn("responseStatusKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseCancelCodes = createColumn("responseCancelCodes", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responsePendingCodes = createColumn("responsePendingCodes", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseSuccessCodes = createColumn("responseSuccessCodes", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> hostedPostPaymentOperation = createColumn("hostedPostPaymentOperation", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> retryQueryURL = createColumn("retryQueryURL", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> retryResponseType = createColumn("retryResponseType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> retryRequestType = createColumn("retryRequestType", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseCodeStructure = createColumn("responseCodeStructure", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseMessageStructure = createColumn("responseMessageStructure", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> cronTextDescription = createColumn("cronTextDescription", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> cronText = createColumn("cronText", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> queryHashRequestKey = createColumn("queryHashRequestKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> queryHashParamData = createColumn("queryHashParamData", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> queryHashBeanShell = createColumn("queryHashBeanShell", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> s2sBeanShell = createColumn("s2sBeanShell", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> s2sPostAmountOperation = createColumn("s2sPostAmountOperation", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Integer> queryHashCalculationType = createColumn("queryHashCalculationType", Integer.class,
            Types.INTEGER, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> paymentFailedNotifications = createColumn("paymentFailedNotifications", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> paymentSuccessNotifications = createColumn("paymentSuccessNotifications", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Integer> numberOfRetries = createColumn("numberOfRetries", Integer.class, Types.INTEGER,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> responseValidationEnabled = createColumn("responseValidationEnabled", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> retryProcessingEnabled = createColumn("retryProcessingEnabled", Boolean.class,
            Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> postParameterValidationEnabled = createColumn("postParameterValidationEnabled",
            Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> queryHashEnabled = createColumn("queryHashEnabled", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, Boolean> queryHashInHeader = createColumn("queryHashInHeader", Boolean.class, Types.BOOLEAN,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidationURL = createColumn("ResponseValidationURL", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidURLParameters = createColumn("ResponseValidURLParameters", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidHashKey = createColumn("ResponseValidHashKey", String.class, Types.VARCHAR,
            Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidHashParameters = createColumn("ResponseValidHashParameters", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidHashMethod = createColumn("ResponseValidHashMethod", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> responseValidOtherParameters = createColumn("ResponseValidOtherParameters", String.class,
            Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> clientId = createColumn("ClientId", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
    public final Column<PaymentGatewayConfigTable, String> secretkey = createColumn("Secretkey", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);


    private PaymentGatewayConfigTable()
    {
        super("PaymentGatewayConfig", PaymentGatewayConfigTable::new);
    }
}