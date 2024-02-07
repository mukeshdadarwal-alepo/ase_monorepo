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
        <div class="row nowrap a-collapse">
            <div class="col-lg-12 col-md-12 col-xs-12">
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
                                <label><liferay-ui:message key="PRICE" /> : <alepo-core:span currencyFormat="true" ><%=inventoryRepository.getCost()%></alepo-core:span></label>
                                <input type="hidden" value="<%=inventoryRepository.getCost() %>" id="<%=inventoryType.getInventoryTypeIndex()%>_cost"/>
                            </div>
                            <div class="col-lg-6 col-md-6 col-xs-6 nowrap">
                                <br>
                            </div>
                        </div>
                    </div>
                    <div class="panel-footer">
                        <div class="row nowrap ">
                            <div class="col-lg-5 col-md-5 col-xs-5 nowrap">
                                <br><input type="hidden" value="1" id="<%=inventoryType.getInventoryTypeIndex() %>_qty"/>
                            </div>
                            <div class="col-lg-7 col-md-7 col-xs-7 nowrap">
                                <button class="btn btn-outline-primary" id="<%=inventoryType.getInventoryTypeIndex() %>_addbutton" onclick="return addOrderToCart('<%=inventoryType.getInventoryTypeIndex() %>',this, '<%=inventoryTypes %>','<%=inventoryRepository.getSerialNumber()%>')">
									<span><i style="font-size:10pt" class="fa fa-shopping-cart" aria-hidden="true"></i> &nbsp; <liferay-ui:message key="ADD_TO_CART" /> </span></button>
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
                            <span class="error1"><liferay-ui:message key="RESULT_INVENTORY_NOT_AVAILABLE" /></span>
                        </div>
                    </div>
                </div>
            </div>
            <%}%>