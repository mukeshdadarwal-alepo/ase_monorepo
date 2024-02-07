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
                    <h4><%=inventoryType.getInventoryTypeName() %></h4>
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
                        <label><liferay-ui:message key="PRICE" /> :<alepo-core:span currencyFormat="true" > <%=inventoryType.getCost()%></alepo-core:span></label>
                        <input type="hidden" value="<%=inventoryType.getCost() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_cost"/>
                    </div>
                    <%if(inventoryType.getSubcategory() != 5){%>
                    <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                        <br>
                        <label class="float-right px-4"><liferay-ui:message key="IN_STOCK" /> : <span class="<%=stock==0?"px-2 badge badge-danger":"px-2 badge badge-success" %>"><%=stock %></span></label>
                        <input type="hidden" value="<%=stock %>" id="<%=inventoryType.getInventoryTypeIndex()%>_stock"/>
                    </div>
                    <%}%>
                </div>
            </div>
            <div  class="panel-footer">
                <div class="row nowrap ">
                    <div class="col-lg-8 col-md-8 col-xs-8 nowrap">
                        <label><liferay-ui:message key="QUANTITY" /> : </label> <input size="1" type="text" min="1" value="1" class="width50" id="<%=inventoryType.getInventoryTypeIndex() %>_qty"/>
                    </div>
                    <div class="col-lg-4 col-md-4 col-xs-4 nowrap pt-4">
                        <button class="btn btn-outline-primary" id="<%=inventoryType.getInventoryTypeIndex() %>_addbutton" <%=stock==0?"disabled":"" %>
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
<%
}
%>