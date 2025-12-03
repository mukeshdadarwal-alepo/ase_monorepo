create unique index IX_B3AB96F9 on PaymentGatewayConfig (gatewayName[$COLUMN_LENGTH:75$]);

create index IX_CC8EA2B0 on PaymentGatewayParameters (gatewayIndex);

create index IX_B210B67B on WebPaymentRequestParams (paymentLogIndex);

create index IX_20E9AAA5 on WebPaymentResponseParams (paymentLogIndex);