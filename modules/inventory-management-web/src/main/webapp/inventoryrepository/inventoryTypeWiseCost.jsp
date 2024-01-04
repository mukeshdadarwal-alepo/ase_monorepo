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
			<table class="taglib-search-iterator" width="30%">
				<alepo-core:tr>
				<alepo-core:td style="">
						<hr/><a class="seperator"  href="javascript: return false;"  ><label><alepo-core:message key="INVENTORY_PRICE_FOR_AFFILIATE" /></label></a>
						<table  id="stocktransferpolicyTable" class="display stocktransferpolicyTable" >
						   <thead>
							   <tr class="portlet-section-header results-header">
							   <th  style="text-align: center;" >
									   <alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" />
								   </th>
								   <th  style="text-align: center;" >
									   <alepo-core:message key="INVENTORY_COST" />
								   </th>
								   <th  style="text-align: center;" >
									   <alepo-core:message key="COST_FOR_AFFILIATE" />
								   </th>
								   <th  style="text-align: center;" >
									   <alepo-core:message key="DISCOUNT TYPE" />
								   </th>
								   <th  style="text-align: center;" >
									   <alepo-core:message key="DISCOUNT" />
								   </th>
								   <th  style="text-align: center;" >
									   <alepo-core:message key="TAX_TYPE" />
								   </th>
							   </tr>
						   </thead>
						<%
							List<InventoryType> inventoryTypeList=InventoryTypeServiceUtil.getAllInventoryType();
							for(InventoryType inventoryType:inventoryTypeList){
								 if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())){
								%>
							<tr>
								<td align="center" >
									<label class="inventoryTypeName" ><%=inventoryType.getInventoryTypeName()%> </label>
									<input class="transfer" type="hidden" value="<%=inventoryType.getInventoryTypeIndex() %>" name="inventoryTypeIndex"/>
								</td>
								<td align="center" >
									<alepo-core:span currencyFormat="true" ><%=inventoryType.getCost()%></alepo-core:span>
								</td>
								<td align="center" >
									<input type="text" class="number transfer" name="<%=inventoryType.getInventoryTypeIndex() %>_cost"  value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())?inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getCost():inventoryType.getCost()%>" class="number"  min="0"/>
								</td>
								<td align="center" >
									<alepo-core:select name="discountType"  id="discountType" class="transfer" >
										<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) && inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==0){%> selected<%}%> value="0" >Flat</option>
										<option <%if(inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex()) &&  inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscountType()==1){%> selected<%}%> value="1">Percentage</option>
									</alepo-core:select>
								</td>
								<td align="center" >
									<input name="discount" type="text" class="number transfer"  min="0" id="discountPolicyIndex" value="<%=inventoryTypeWiseCostMap.containsKey(inventoryType.getInventoryTypeIndex())? inventoryTypeWiseCostMap.get(inventoryType.getInventoryTypeIndex()).getDiscount():0%>" />
										
								</td>
								<td align="center" >
									<alepo-core:select name="taxTypeIndex"  id="TaxTypeIndex" class="transfer" >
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
								</td>
							</tr>
							<%}}%>
						</table> 
				</alepo-core:td>
			</alepo-core:tr>
		</table>
			<br />
	</span>