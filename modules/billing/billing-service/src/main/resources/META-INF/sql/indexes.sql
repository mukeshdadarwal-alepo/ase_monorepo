create index IX_7D5109B6 on CashRegisterAudit (cashRegisterId[$COLUMN_LENGTH:75$], status);

create index IX_4A3E150A on billingstatistics (status[$COLUMN_LENGTH:75$]);

create index IX_3C49116E on bills (BillIndex, UserIndex);
create index IX_4AA285A on bills (UserIndex, UnpaidAmount, IsActive);

create index IX_B1F94859 on cashRegister (assignedTo[$COLUMN_LENGTH:75$]);

create index IX_8EE97AC3 on instalmentcharge (UserIndex, ProductIndex, ServiceOptionIndex, ChargeType);

create index IX_90E1EDB2 on payments (UserIndex, UnAllocatedAmount);

create index IX_257480F3 on provisioningtransactions (billIndex);

create index IX_C187105C on useraccumulatedays (UserIndex, AdjustedOnDate);