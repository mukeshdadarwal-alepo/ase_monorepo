
<%@ include file="../init.jsp"%>






<%
Log logger = LogFactoryUtil.getLog(InventoryRepository.class);
logger.info("search result");
PortletURL addOrderToCartURL=(PortletURL)request.getAttribute("addOrderToCartURL");
String serialNumber=ParamUtil.getString(request, "serialNumber").trim();
String affiliateName=ParamUtil.getString(request, "affiliateName");
InventoryRepository inventoryRepository=null;
String inventoryTypes="";
try{
    inventoryRepository=InventoryRepositoryLocalServiceUtil.getAvailableInventoryBySerialNumberAndLocation(serialNumber, affiliateName);
    InventoryType inventoryType=InventoryTypeLocalServiceUtil.getInventoryType((long)inventoryRepository.getInventoryTypeIndex());
    if(inventoryType.getSubcategory()==3){
        inventoryTypes="Device";    
    }else if(inventoryType.getSubcategory()==4){
        inventoryTypes="Voucher";    
    }
%>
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
<div class="row nowrap a-collapse">
			<div class="col-lg-12 col-md-12 col-xs-12">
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
									<span><%=inventoryRepository.getSerialNumber() %></span>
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
									<label>Price : <alepo-core:span currencyFormat="true" ><%=inventoryRepository.getCost()%></alepo-core:span></label>
									<input type="hidden" value="<%=inventoryRepository.getCost() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_cost"/>
								</div>
								<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
									<br>						
								</div>
							</div>
						</div>
						<div  class="panel-footer">
							<div class="row nowrap ">
								<div class="col-lg-5 col-md-5 col-xs-5 nowrap">
									<br><input type="hidden" value="1" id="<%=inventoryType.getInventoryTypeIndex() %>_qty"/>
								</div>
								<div class="col-lg-7 col-md-7 col-xs-7 nowrap">
									<button class="_2AkmmA _14O7kc _7UHT_c addbutton" id="<%=inventoryType.getInventoryTypeIndex() %>_addbutton"
									onclick="return addOrderToCart('<%=inventoryType.getInventoryTypeIndex() %>',this, '<%=inventoryTypes %>','<%=inventoryRepository.getSerialNumber()%>')">
									<span><i style="font-size:10pt" class="fa fa-shopping-cart" aria-hidden="true"></i> &nbsp; Add To Cart </span></button>
								</div>	
							</div>	
						</div>
					</div>	
			</div>
		</div>  
<%}catch(Exception e){%>
	<div class="row nowrap a-collapse">
		<div class="col-lg-12 col-md-12 col-xs-12">
			<div class="panel">
				<div  class="panel-body">
					<span class="error1">Inventory Not Available.</span>
				</div>	
			</div>
		</div> 
	</div>
<%}%>