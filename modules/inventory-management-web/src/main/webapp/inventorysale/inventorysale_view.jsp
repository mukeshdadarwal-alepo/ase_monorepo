<%@ include file="../init.jsp"%>


    <%long timeStamp=new Date().getTime(); 
PortletURL addOrderToCartURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
addOrderToCartURL.setWindowState(WindowState.NORMAL);
addOrderToCartURL.setParameter("mvcPath", "/inventorysale/inventorysale_view.jsp");
addOrderToCartURL.setParameter("CMD", "addOrderToCart");
request.setAttribute("addOrderToCartURL",addOrderToCartURL);

PortletURL removeItemFromOrderURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
removeItemFromOrderURL.setWindowState(WindowState.NORMAL);
removeItemFromOrderURL.setParameter("mvcPath", "/inventorysale/inventorysale_view.jsp");
removeItemFromOrderURL.setParameter("CMD", "removeItemFromOrder");
request.setAttribute("removeItemFromOrderURL",removeItemFromOrderURL);

PortletURL createDispatchOrderURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
createDispatchOrderURL.setWindowState(WindowState.NORMAL);
createDispatchOrderURL.setParameter("mvcPath", "/inventorysale/inventorysale_view.jsp");
createDispatchOrderURL.setParameter("CMD", "createDispatchOrder");
request.setAttribute("createDispatchOrderURL",createDispatchOrderURL.toString());




long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement5231");
String pNameADD = "dispatchorder_WAR_inventorymanagement5231";
ResourceURL downloadURL = PortletURLFactoryUtil.create(request, pNameADD, plidValADD, PortletRequest.RESOURCE_PHASE);
downloadURL.setParameter("mvcPath", "/dispatchorder/dispatchorder_list.jsp");
downloadURL.setParameter("CMD", "downloadFile");


%>
        <script type="text/javascript">
            var ctxPath = '<%=ctxPath%>';
            var removeItemFromOrderURL = '<%=removeItemFromOrderURL.toString()%>';
            var createDispatchOrderURL = '<%=createDispatchOrderURL.toString()%>';
            var addOrderToCartURL = '<%=addOrderToCartURL.toString()%>'

            function downloadReciept1(dispatchOrderIndex) {
                var dispatchOrderIndex1 = $('#dispatchOrderIndex1').val();
                window.open('<%=downloadURL%>&dispatchOrderIndex=' + dispatchOrderIndex1);
                return false;
            }
        </script>
        <%-- <link href="<%=ctxPath %>/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
                <link href="<%=ctxPath %>/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
                <link href="<%=ctxPath %>/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet"> --%>
                <script type="text/javascript" src="<%=ctxPath%>/js/sales.js?t=<%=timeStamp%>"></script>
                <link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">
                    <%
try{
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
	}else{
	    throw new Exception();
	}
	List<InventoryType> inventoryTypeList=InventoryTypeLocalServiceUtil.getAllSaleableInventory();
	Set<String> allSalableTags=InventoryTypeLocalServiceUtil.getAllSaleableTags();
%>


<form id="inventory-sales-fm" name="<portlet:namespace/>fm" action='<%=actionURL %>' method="POST">
		<div class="row px-4">
			<div class="col-lg-7 col-md-7 col-xs-7">
				<jsp:directive.include file="inventory_search.jsp" />
				<jsp:directive.include file="inventory_list.jsp" />
			</div>
			<div id="cartDetails" class="col-lg-5 col-md-5 col-xs-5">
				<jsp:directive.include file="cart.jsp" />
			</div>
		</div>
		<!-- Modal -->
		<div id="myModal" class="modal fade d-none" role="dialog">
		  <div class="modal-dialog">
		    <!-- Modal content-->
		    <div class="modal-content">
		      <div class="modal-header">
		        <h4 class="modal-title"><liferay-ui:message key="SUCCESSFUL_ORDER" /></h4>
		        <button type="button" class="close modalClose" data-dismiss="modal">&times;</button>
		      </div>
		      <div class="modal-body">
		        <p class="response"><liferay-ui:message key="CONGRATULATIONS_ORDER_PLACED_SUCCESSFULLY" /></p>
		        <p> <a id="downloadLink" onclick="downloadReciept1()" ><liferay-ui:message key="CLICK_HERE" /></a> <liferay-ui:message key="TO_DOWNLOAD_RECEIPT" />  </p>
		        <input type="hidden" name="dispatchOrderIndex1" id="dispatchOrderIndex1">
		      </div>
		      <div class="flex flex-row-reverse modal-footer">
		        <button type="button" onclick="location.reload();"  class="btn btn-outline-primary modalClose" data-dismiss="modal"><liferay-ui:message key="CLOSE" /></button>
		      </div>
		    </div>
		
		  </div>
		</div>
		</form>	
		
		<div id="responseModal" class="modal fade d-none" role="dialog">
		  <div class="modal-dialog">
		    <!-- Modal content-->
		    <div class="modal-content">
		      <div class="modal-header">
		        <h4 class="modal-title"></h4>
		        <button type="button" class="close responseModalClose" data-dismiss="modal">&times;</button>
		      </div>
		      <div class="modal-body">
		        
		      </div>
		      <div class="flex flex-row-reverse modal-footer">
		        <button type="button"  class="btn btn-outline-primary responseModalClose" data-dismiss="modal"><liferay-ui:message key="CLOSE" /></button>
		      </div>
		    </div>
		
		  </div>
		</div>
</form>	

<%}catch(Exception e){%>    
 <div class="alert alert-danger">
	<liferay-ui:message key="ONLY_AFFILIATE_CAN_PERFORM_INVENTORY_SALE" />
</div>
                        <%} %>