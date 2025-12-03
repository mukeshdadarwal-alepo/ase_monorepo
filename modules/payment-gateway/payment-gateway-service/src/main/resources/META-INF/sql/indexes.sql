create index IX_EAC64642 on PaymentGatewayConfig (companyId);
create unique index IX_B3AB96F9 on PaymentGatewayConfig (gatewayName[$COLUMN_LENGTH:75$]);

create index IX_ACFF779A on PaymentGatewayParameters (companyId);
create index IX_F3D378 on PaymentGatewayParameters (gatewayIndex, companyId);

create index IX_B7F5ED41 on WebPaymentLogs (companyId);

create index IX_AB9AA39F on WebPaymentRequestParams (companyId);
create index IX_3F5602CD on WebPaymentRequestParams (paymentLogIndex, companyId);

create index IX_9CA07F49 on WebPaymentResponseParams (companyId);
create index IX_2E41B063 on WebPaymentResponseParams (paymentLogIndex, companyId);

create index IX_F78FA20B on WebPaymentRetryResponse (companyId);