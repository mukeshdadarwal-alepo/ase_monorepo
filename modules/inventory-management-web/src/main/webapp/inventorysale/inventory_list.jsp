<script type="text/javascript">
$(document).ready(function() {
    $('.alepotag').each(function() {
        var tagName = $(this).attr('name');
        if(tagName === null || tagName.trim() === '') {
            $(this).find('.alepotagheader').removeClass('alepo-card-header generic-text-color');
        }
    });
});
</script>
<style>
.aleposewrapper .btn{
	height: 40px !important;
}
</style>
<%
String oldTag="";
for(String tag:allSalableTags)
{
%>
<div class="card">
    <div class="alepotag" name="<%=tag%>">
      <h4 class="card-header generic-text-color  alepotagheader"><%=tag%></h4>
      <div class="row">
      <%
		List<InventoryType> inventoryTypeBasedOnTag = InventoryTypeLocalServiceUtil.getAllInventoryBySalableTag(tag);
		for(InventoryType inventoryType:inventoryTypeBasedOnTag){
	    long stock=InventoryRepositoryLocalServiceUtil.getAvailableInventoryCount((int)inventoryType.getInventoryTypeIndex(), affiliateName);
	  %>
<div class="alepopanel" name="<%=inventoryType.getInventoryTypeName().toUpperCase()%>">
    <div class="col-12 pt-2 pb-1">
        <div class="panel">
            <div  class="panel-body">
                <div class="row nowrap ">
                    <div class="col-12 px-0 nowrap">						
                    <h5><%=inventoryType.getInventoryTypeName() %></h5>
                    <input type="hidden" value="<%=inventoryType.getInventoryTypeName() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_name"/>
                    
                    </div>
                </div> 
                <div class="row nowrap ">
                    <div class="col-12 px-0 nowrap">
                    <br>						
                    &nbsp;<%=inventoryType.getDescription() %>
                    </div>
                </div>
                <div class="row nowrap ">
                    <div class="col-5 px-0 nowrap">
                        <br>						
                        <label><liferay-ui:message key="PRICE" /> :<alepo-core:span currencyFormat="true" > <%=inventoryType.getCost()%></alepo-core:span></label>
                        <input type="hidden" value="<%=inventoryType.getCost() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_cost"/>
                    </div>
                    <%if(inventoryType.getSubcategory() != 5){%>
                    <div class="col-7 nowrap">
                        <br>
                        <label><liferay-ui:message key="IN_STOCK" /> : <span class="<%=stock==0?"px-2 badge badge-danger":"px-2 badge badge-success" %>"><%=stock %></span></label>
                        <input type="hidden" value="<%=stock %>" id="<%=inventoryType.getInventoryTypeIndex()%>_stock"/>
                    </div>
                    <%}%>
                </div>
            </div>
            <div  class="panel-footer">
                <div class="row nowrap ">
                    <div class="col-lg-5 col-md-5 col-xs-5 px-0 nowrap">
                        <label><liferay-ui:message key="QUANTITY" /> : </label> <input size="1" type="text" min="1" value="1" class="width50" id="<%=inventoryType.getInventoryTypeIndex() %>_qty"/>
                    </div>
                    <div class="col-lg-7 col-md-7 col-xs-7 pl-2 mt-1 pt-3 nowrap">
                        <button class="btn btn-primary" id="<%=inventoryType.getInventoryTypeIndex() %>_addbutton" <%=stock==0?"disabled":"" %>
                        onclick="return addOrderToCart('<%=inventoryType.getInventoryTypeIndex() %>',this,'<%=inventoryType.getSaleableTag() %>','','<%=stock%>','<%=inventoryType.getSubcategory() %>')">
                        <span><i style="font-size:10pt" class="fa fa-shopping-cart" aria-hidden="true"></i> &nbsp; <liferay-ui:message key="ADD_TO_CART" /> </span></button>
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
</div>
<%
}
%>