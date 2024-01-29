<<script type="text/javascript">
function addOrderToCart(inventoryTypeIndex,ele,deviceType,serailNumber,stock,subCategory){
	var quantity=$('#'+inventoryTypeIndex+'_qty').val();
	var cost=$('#'+inventoryTypeIndex+'_cost').val();
	var name=$('#'+inventoryTypeIndex+'_name').val();
	var orderIndex=$("#orderIndex").val();
	var downloading;
	$('.error1').remove();
	//
	if(quantity=='' || quantity == null ){
		quantity='';
		return false;
	}
	else if(isNaN(quantity) || !isPositiveInteger(quantity))
	{
		$('#'+inventoryTypeIndex+'_qty').after('<p class="error1">Enter only digits</p>')
		return false;
	}
	if(subCategory!=5 && (parseInt(quantity, 10) > parseInt(stock, 10)))
	{
		$('#'+inventoryTypeIndex+'_qty').after('<p class="error1">Entered value is higher than stock</p>')
		return false;
	}
	//
	$.ajax({
		type: "POST",
		url: addOrderToCartURL,
		dataType: 'json',
		data: {'inventoryTypeIndex':inventoryTypeIndex, 'quantity' : quantity,'cost' : cost,'orderIndex':orderIndex,'name':name,'deviceType':deviceType,'serailNumber':serailNumber},
		beforeSend: function()
		{
		
			downloading = $(ele).html();
			$('#responselabel').remove();
			$(ele).html('<span class="processing">&nbsp;</span>');
		},
		success: function(data)
		{
			console.log('success',data);
			if(data.statusCode == 0 && data.additional && data.additional.orderIndex){
				orderIndex=data.additional.orderIndex;
				$('#orderIndex').val(orderIndex);
				fillCartDetailsForm(orderIndex);
			}else{
				console.log('Error ');
				$('#cartDetails').before('<label id="responselabel"  class="error1">'+data.statusText+'</label>');
			}
			$('#searchresult').html('');
			$(ele).html(downloading);
		},
		error: function(data)
		{
			$(ele).html(downloading);
		}
	});
	return false;
}
</script>
<%
String oldTag="";
for(String tag:allSalableTags)
{
%>
<div class="alepotag card" name="<%=tag%>">
        <h4 class="alepo-card-header generic-text-color"><label><%=tag%></label></h4>
		<div class="alepo-card-body border-bottom card-border-color">
<%
	List<InventoryType> inventoryTypeBasedOnTag = InventoryTypeLocalServiceUtil.getAllInventoryBySalableTag(tag);
	for(InventoryType inventoryType:inventoryTypeBasedOnTag){
    long stock=InventoryRepositoryLocalServiceUtil.getAvailableInventoryCount((int)inventoryType.getInventoryTypeIndex(), affiliateName);
%>
		<div class="alepopanel" name="<%=inventoryType.getInventoryTypeName().toUpperCase()%>">
		<div class="col-lg col-md col-xs">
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
	</div>
</div>
<%
}
%>