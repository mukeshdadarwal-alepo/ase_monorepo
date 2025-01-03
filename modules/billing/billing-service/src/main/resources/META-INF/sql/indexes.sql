create index IX_4AA4ECB2 on CashRegisterAudit (cashRegisterId[$COLUMN_LENGTH:75$], status, companyId);
create index IX_F5FFAA5D on CashRegisterAudit (companyId);

create index IX_F68D82E3 on CashRegisterLedger (companyId);

create index IX_C872CB84 on billingstatistics (companyId);
create index IX_3FFD44DE on billingstatistics (status[$COLUMN_LENGTH:75$], companyId);

create index IX_63E161FA on bills (BillIndex, UserIndex, companyId);
create index IX_B71D51AC on bills (UserIndex, UnpaidAmount, Status, companyId);
create index IX_4F2E86C3 on bills (UserIndex, companyId);
create index IX_C410A6D6 on bills (companyId);

create index IX_7BDBCF68 on billssections (companyId);

create index IX_9263A2F on cashRegister (assignedTo[$COLUMN_LENGTH:75$], companyId);
create index IX_C1A7DD6C on cashRegister (companyId);

create index IX_7AEE5823 on currencyexchangerates (companyId);

create index IX_98114185 on instalmentcharge (UserIndex, ProductIndex, ServiceOptionIndex, ChargeType, companyId);
create index IX_270F43F on instalmentcharge (companyId);

create index IX_3D924ECD on manualbilling (companyId);

create index IX_6B9C727C on paymentallocation (PaymentIndex, companyId);
create index IX_81750AFC on paymentallocation (companyId);

create index IX_3400C5EA on payments (ReversalPaymentNumber, companyId);
create index IX_7596F336 on payments (UserIndex, UnAllocatedAmount, companyId);
create index IX_272CA95 on payments (companyId);

create index IX_A7D57D55 on provisioningtransactions (billIndex, companyId);
create index IX_9E8B7320 on provisioningtransactions (companyId);

create index IX_76F78133 on systemactionhistory (companyId);

create index IX_8FC0624C on useraccumulatedays (UserIndex, AdjustedOnDate, companyId);
create index IX_D55515DE on useraccumulatedays (companyId);