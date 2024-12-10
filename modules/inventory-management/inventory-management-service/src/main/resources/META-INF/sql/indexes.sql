create index IX_CE81824E on DispatchOrder (companyId);

create index IX_84CFD96B on DispatchOrderDetail (DispatchOrderIndex, companyId);
create index IX_7B100C7D on DispatchOrderDetail (companyId);

create index IX_4A55338E on InventoryDepletionThreshold (affiliateIndex, InventoryTypeIndex, companyId);
create index IX_87C98DDE on InventoryDepletionThreshold (affiliateIndex, companyId);
create index IX_EBBD937 on InventoryDepletionThreshold (companyId);

create index IX_AF534DDA on InventoryTypeConfig (InventoryTypeIndex, companyId);
create index IX_B42AC62A on InventoryTypeConfig (companyId);

create index IX_82F4167D on QustomQuery (companyId);

create index IX_456F8CB4 on SalesOrder (AffiliateIndex, SystemUserIndex, dispatched, companyId);
create index IX_5546C2C8 on SalesOrder (SystemUserIndex, companyId);
create index IX_BD748220 on SalesOrder (companyId);

create index IX_A3B3970 on SalesOrderDetail (SalesOrderIndex, SerialNumber[$COLUMN_LENGTH:75$], companyId);
create index IX_406B3301 on SalesOrderDetail (SalesOrderIndex, companyId);
create index IX_A66466CF on SalesOrderDetail (companyId);

create index IX_A159C8E6 on SalesReturn (companyId);

create index IX_9DBA42F6 on SalesReturnDetail (DispatchOrderItemIndex, companyId);
create index IX_28CF0115 on SalesReturnDetail (companyId);

create index IX_6D88AB2F on StockTransferHistory (companyId);
create index IX_9F8CE835 on StockTransferHistory (stockTransferId, companyId);

create index IX_68EB0C1D on StockTransferItems (NoteIndex, companyId);
create index IX_8F8563C3 on StockTransferItems (companyId);

create index IX_CDE2145E on StockTransferNoteDetail (companyId);

create index IX_4BBDD248 on StockTransferNotes (TransferTo[$COLUMN_LENGTH:75$], companyId);
create index IX_3BBE2662 on StockTransferNotes (companyId);

create index IX_D5B92064 on airtimeTransaction (afiliateIndex, companyId);
create index IX_41DF74BB on airtimeTransaction (companyId);

create index IX_E860DA3B on airtimereversals (AFFILIATEINDEX, companyId);
create index IX_1B5446D3 on airtimereversals (DISPATCHORDERDETAILINDEX, companyId);
create index IX_DEE3DFB4 on airtimereversals (companyId);

create index IX_FD339774 on inventoryRepositoryHistory (companyId);

create index IX_D669D455 on inventoryrepository (InventoryItem[$COLUMN_LENGTH:75$], companyId);
create index IX_1226AF7D on inventoryrepository (InventoryTypeIndex, Location[$COLUMN_LENGTH:75$], Status, companyId);
create index IX_F995FF6C on inventoryrepository (InventoryTypeIndex, companyId);
create index IX_B0AF290C on inventoryrepository (InventoryTypeIndex, serialNumber[$COLUMN_LENGTH:75$], Location[$COLUMN_LENGTH:75$], Status, companyId);
create index IX_6E22AE93 on inventoryrepository (Location[$COLUMN_LENGTH:75$], companyId);
create index IX_F1905E0B on inventoryrepository (UserIndex, DateOfUse, Status, InventoryTypeIndex, companyId);
create index IX_4DBDBD4D on inventoryrepository (UserIndex, InventoryTypeIndex, companyId);
create index IX_5CC6C557 on inventoryrepository (UserIndex, Status, companyId);
create index IX_4447D7A7 on inventoryrepository (UserIndex, reservedCapacity, companyId);
create index IX_C6D474BC on inventoryrepository (companyId);
create index IX_80332AF7 on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], Location[$COLUMN_LENGTH:75$], UserIndex, companyId);
create index IX_BD089B22 on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], Location[$COLUMN_LENGTH:75$], companyId);
create index IX_BD97C245 on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], Status, companyId);
create index IX_BD6AD26E on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], UserIndex, companyId);
create index IX_842EF80B on inventoryrepository (serialNumber[$COLUMN_LENGTH:75$], companyId);

create index IX_3DD3D58C on inventorytype (InventoryType, InventorySubType, companyId);
create index IX_5C8FD87E on inventorytype (InventoryType, companyId);
create index IX_F64FB3B3 on inventorytype (InventoryTypeName[$COLUMN_LENGTH:75$], companyId);
create index IX_1D10BADC on inventorytype (SaleableTag[$COLUMN_LENGTH:75$], isSaleable, companyId);
create index IX_EB2BD1CC on inventorytype (companyId);
create index IX_51226197 on inventorytype (isAutoAccept, companyId);
create index IX_8A2DDD4D on inventorytype (isSaleable, companyId);

create index IX_51921676 on stockTransferPolicy (affiliateIndex, companyId);
create index IX_141891CF on stockTransferPolicy (companyId);
create index IX_7DE06933 on stockTransferPolicy (stockTransferPolicyname[$COLUMN_LENGTH:75$], companyId);

create index IX_18E3B73E on stockTransferPolicyDetail (companyId);
create index IX_85167792 on stockTransferPolicyDetail (policyIndex, InventoryTypeIndex, companyId);
create index IX_6A9FBE2 on stockTransferPolicyDetail (policyIndex, companyId);