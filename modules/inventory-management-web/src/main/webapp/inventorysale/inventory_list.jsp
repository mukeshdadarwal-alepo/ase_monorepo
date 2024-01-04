<%
String oldTag="";
for(String tag:allSalableTags)
{
%>
<fieldset class ="alepotag" name="<%=tag%>">
<legend>
	<label><%=tag%></label>
</legend>
<%
	List<InventoryType> inventoryTypeBasedOnTag = InventoryTypeLocalServiceUtil.getAllInventoryBySalableTag(tag);
	for(InventoryType inventoryType:inventoryTypeBasedOnTag){
    long stock=InventoryRepositoryLocalServiceUtil.getAvailableInventoryCount(inventoryType.getInventoryTypeIndex().intValue(), affiliateName);
%>
		<div class="alepopanel" name="<%=inventoryType.getInventoryTypeName().toUpperCase()%>">
		<div class="col-lg-4 col-md-4 col-xs-4">
			<div class="panel">
				<div  class="panel-body">
					<div class="row nowrap ">
						<div class="col-lg-12 col-md-12 col-xs-12 nowrap">						
						<label><%=inventoryType.getInventoryTypeName() %></label>
						<input type="hidden" value="<%=inventoryType.getInventoryTypeName() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_name"/>
						
						</div>
					</div> 
					<div class="row nowrap ">
						<div class="col-lg-12 col-md-12 col-xs-12 nowrap">
						<br>						
						&nbsp;<%=inventoryType.getDescription() %>
						</div>
					</div>
					<div class="row nowrap ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<br>						
							<label>Price :<alepo-core:span currencyFormat="true" > <%=inventoryType.getCost()%></alepo-core:span></label>
							<input type="hidden" value="<%=inventoryType.getCost() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_cost"/>
						</div>
						<%if(inventoryType.getSubcategory() != 5){%>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<br>						
							<label class="<%=stock==0?"error1":"success1" %>">In Stock : <%=stock %></label>
							<input type="hidden" value="<%=stock %>" id="<%=inventoryType.getInventoryTypeIndex()%>_stock"/>
						</div>
						<%}%>
					</div>
				</div>
				<div  class="panel-footer">
					<div class="row nowrap ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<label>Quantity : </label> <input size="1" type="text" min="1" value="1" id="<%=inventoryType.getInventoryTypeIndex() %>_qty"/>
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<button class="_2AkmmA _14O7kc _7UHT_c addbutton" id="<%=inventoryType.getInventoryTypeIndex() %>_addbutton" <%=stock==0?"disabled":"" %>
							onclick="return addOrderToCart('<%=inventoryType.getInventoryTypeIndex() %>',this,'<%=inventoryType.getSaleableTag() %>','','<%=stock%>','<%=inventoryType.getSubcategory() %>')">
							<span><i style="font-size:10pt" class="fa fa-shopping-cart" aria-hidden="true"></i> &nbsp; Add To Cart </span></button>
						</div>	
					</div>	
				</div>
			</div>	
		</div>
		</div>
	
<%
}
%>
</fieldset>
<%
}
%>