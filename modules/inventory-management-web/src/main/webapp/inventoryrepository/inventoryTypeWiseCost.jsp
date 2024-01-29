<style>
.stocktransferpolicyTable .results-header th{
	font-size:11px;
}

.stocktransferpolicyTable .results-header input{
	font-size:10px;
	
}

.stocktransferpolicyTable .number{
	height:11px;
	width:100px;
	text-align:center;
}

.stocktransferpolicyTable .inventoryTypeName{
	font-size:11px;
	font-weight:600;		
}
</style>
<span class="transfer" style="display:none;">
	<div class="alepo-card">
		<div class="alepo-card-body">
			<div class="row px-4">
				<div class="taglib-search-iterator" width="30%">
					<alepo-core:div class="col-md-12 pb-2">
						<hr/><a class="seperator" href="javascript: return false;"><label><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label></a>
						<alepo-core:div id="stocktransferpolicyTable" class="display stocktransferpolicyTable">
					
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" />
									</alepo-core:div>
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="INVENTORY_COST" />
									</alepo-core:div>
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="COST_FOR_AFFILIATE" />
									</alepo-core:div>
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="DISCOUNT TYPE" />
									</alepo-core:div>
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="DISCOUNT" />
									</alepo-core:div>
									<alepo-core:div class="col-md-2 pb-2" >
										<alepo-core:message key="TAX_TYPE" />
									</alepo-core:div>
								</alepo-core:div>
							<%
							List<InventoryType> inventoryTypeList=(List) InventoryTypeLocalServiceUtil.dynamicQuery(InventoryTypeLocalServiceUtil.dynamicQuery());
							for(InventoryType inventoryType:inventoryTypeList){
								 if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())){
								%>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-2 pb-2" >
									<label class="inventoryTypeName" ><%=inventoryType.getInventoryTypeName()%> </label>
									<input class="transfer" type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex" />
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2" >
									<alepo-core:span currencyFormat="true"><%=inventoryType.getCost()%></alepo-core:span>
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2" >
									<input type="text" class="number transfer" name="<%=inventoryType.getInventoryTypeIndex() %>_cost" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())?inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getCost():inventoryType.getCost()%>" class="number"  min="0" />
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2" >
									<alepo-core:select name="discountType"  id="discountType" class="transfer" >
										<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==0){%> selected<%}%> value="0" >Flat</option>
										<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) &&  inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
									</alepo-core:select>
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2" >
									<input name="discount" type="text" class="number transfer" min="0" id="discountPolicyIndex" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())? inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscount():0%>" />
								</alepo-core:div>
								<alepo-core:div class="col-md-2 pb-2" >
									<alepo-core:select name="taxTypeIndex" id="TaxTypeIndex" class="transfer" >
										<option value="0">--select--</option>
									<%for (TaxTypes taxType:taxTypesList)
										{
										  if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getTaxTypeIndex()==taxType.getTaxTypeIndex()){
										%>
										<option selected value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
										<%}else{%>
											<option value="<%=taxType.getTaxTypeIndex()%>"><%=taxType.getName()%></option>
										<%}}%>
									</alepo-core:select>
								</alepo-core:div>
							</alepo-core:div>
							<%}}%>
						</alepo-core:div>
					</alepo-core:div>
				</div>
			</div>
			<br />
			<div class="actions alepo-card-footer p-3 mx-2"></div>
		</div>
	</div>
</span>
