create index IX_8C9AD69D on DispatchOrderDetail (DispatchOrderIndex);

create index IX_188745A on InventoryDepletionThreshold (affiliateIndex, InventoryTypeIndex);

create index IX_C8D3D18E on InventoryTypeConfig (InventoryTypeIndex);

create index IX_ECAA56F4 on SalesOrder (AffiliateIndex, SystemUserIndex, dispatched);
create index IX_74B82560 on SalesOrder (SystemUserIndex);

create index IX_AEEB47B8 on SalesOrderDetail (SalesOrderIndex, SerialNumber[$COLUMN_LENGTH:75$]);

create index IX_65B2F5F2 on SalesReturnDetail (DispatchOrderItemIndex);

create index IX_1A332213 on StockTransferHistory (stockTransferId);

create index IX_F9445F2B on StockTransferItems (NoteIndex);

create index IX_720FC5E0 on StockTransferNotes (TransferTo[$COLUMN_LENGTH:75$]);

create index IX_C4983144 on airtimeTransaction (afiliateIndex);

create index IX_8FA237CD on airtimereversals (AFFILIATEINDEX);
create index IX_A794BA35 on airtimereversals (DISPATCHORDERDETAILINDEX);

create index IX_683089F3 on inventoryrepository (InventoryItem[$COLUMN_LENGTH:75$]);
create index IX_74ED17CB on inventoryrepository (InventoryTypeIndex, Location[$COLUMN_LENGTH:75$], Status);
create index IX_4A11019C on inventoryrepository (InventoryTypeIndex, serialNumber[$COLUMN_LENGTH:75$], Location[$COLUMN_LENGTH:75$], Status);
create index IX_4DB9AA75 on inventoryrepository (Location[$COLUMN_LENGTH:75$]);
create index IX_DEFEF5FD on inventoryrepository (UserIndex, DateOfUse, Status, InventoryTypeIndex);
create index IX_C7348BFB on inventoryrepository (UserIndex, InventoryTypeIndex);
create index IX_B0402631 on inventoryrepository (UserIndex, Status);
create index IX_94B365E1 on inventoryrepository (UserIndex, reservedCapacity);
create index IX_A09B0491 on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], Location[$COLUMN_LENGTH:75$], UserIndex);
create index IX_C46BF203 on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], Status);
create index IX_67C1617A on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], UserIndex);

create index IX_751B251C on inventorytype (InventoryType, InventorySubType);
create index IX_DB7C9955 on inventorytype (InventoryTypeName[$COLUMN_LENGTH:75$]);
create index IX_80F871CC on inventorytype (SaleableTag[$COLUMN_LENGTH:75$], isSaleable);
create index IX_190BB1F1 on inventorytype (isAutoAccept);
create index IX_EF986BFB on inventorytype (isSaleable);

create index IX_BA7C5272 on stockTransferPolicy (affiliateIndex);
create index IX_374653D5 on stockTransferPolicy (stockTransferPolicyname[$COLUMN_LENGTH:75$]);

create index IX_9E698AD6 on stockTransferPolicyDetail (policyIndex, InventoryTypeIndex);