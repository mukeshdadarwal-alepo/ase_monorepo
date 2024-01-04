<%@page import="com.liferay.portal.security.auth.UserObjectThreadLocal"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.alepo.product.ase.model.InventoryType"%>
<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />

<%long timeStamp=new Date().getTime(); 
PortletURL addOrderToCartURL= renderResponse.createActionURL();
addOrderToCartURL.setWindowState(WindowState.NORMAL);
addOrderToCartURL.setParameter("struts_action", "/ase/inventorysale_action");
addOrderToCartURL.setParameter("CMD", "addOrderToCart");
request.setAttribute("addOrderToCartURL",addOrderToCartURL);

PortletURL removeItemFromOrderURL= renderResponse.createActionURL();
removeItemFromOrderURL.setWindowState(WindowState.NORMAL);
removeItemFromOrderURL.setParameter("struts_action", "/ase/inventorysale_action");
removeItemFromOrderURL.setParameter("CMD", "removeItemFromOrder");
request.setAttribute("removeItemFromOrderURL",removeItemFromOrderURL);

PortletURL createDispatchOrderURL = renderResponse.createActionURL();
createDispatchOrderURL.setWindowState(WindowState.NORMAL);
createDispatchOrderURL.setParameter("struts_action", "/ase/inventorysale_action");
createDispatchOrderURL.setParameter("CMD", "createDispatchOrder");
request.setAttribute("createDispatchOrderURL",createDispatchOrderURL.toString());




long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement5231");
String pNameADD = "dispatchorder_WAR_inventorymanagement5231";
PortletURL downloadURL = new PortletURLImpl(request, pNameADD, plidValADD, PortletRequest.RESOURCE_PHASE);
downloadURL.setWindowState(WindowState.NORMAL);
downloadURL.setParameter("struts_action", "/ase/dispatchorder_action");
downloadURL.setParameter("CMD", "downloadFile");


%>
<script type="text/javascript">
	var ctxPath='<%=ctxPath%>';
	var removeItemFromOrderURL='<%=removeItemFromOrderURL.toString()%>';
	var createDispatchOrderURL='<%=createDispatchOrderURL.toString()%>';
	var addOrderToCartURL='<%=addOrderToCartURL.toString()%>'
	
		function downloadReciept1(dispatchOrderIndex){
			var dispatchOrderIndex1=$('#dispatchOrderIndex1').val();
			window.open('<%=downloadURL%>&dispatchOrderIndex='+dispatchOrderIndex1);
		return false;
    }
	
</script>
<link href="<%=ctxPath %>/html/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">
<script src="<%=ctxPath %>/html/inventorysale/js/sales.js?t=<%=timeStamp %>"></script>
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
		<div>
			<div class="col-lg-8 col-md-8 col-xs-8">
				<jsp:directive.include file="inventory_search.jsp" />
				<jsp:directive.include file="inventory_list.jsp" />
			</div>
			<div id="cartDetails" class="col-lg-4 col-md-4 col-xs-4">
				<jsp:directive.include file="cart.jsp" />
			</div>
		</div>
</form>		

<!-- Modal -->
<div id="myModal" class="modal fade" role="dialog">
  <div class="modal-dialog">
    <!-- Modal content-->
    <div class="modal-content">
      <div class="modal-header">
        <button type="button" class="close modalClose" data-dismiss="modal">&times;</button>
        <h4 class="modal-title">Successful Order</h4>
      </div>
      <div class="modal-body">
        <p class="response">Congratulations ! You have successfully placed the order. </p>
        <p> <a id="downloadLink" onclick="downloadReciept1()" >Click here</a> to download the receipt.  </p>
        <input type="hidden" name="dispatchOrderIndex1" id="dispatchOrderIndex1">
      </div>
      <div class="modal-footer">
        <button type="button" onclick="location.reload();"  class="btn btn-default modalClose" data-dismiss="modal">Close</button>
      </div>
    </div>

  </div>
</div>

<div id="responseModal" class="modal fade" role="dialog">
  <div class="modal-dialog">
    <!-- Modal content-->
    <div class="modal-content">
      <div class="modal-header">
        <button type="button" class="close responseModalClose" data-dismiss="modal">&times;</button>
        <h4 class="modal-title"></h4>
      </div>
      <div class="modal-body">
        
      </div>
      <div class="modal-footer">
        <button type="button"  class="btn btn-default responseModalClose" data-dismiss="modal">Close</button>
      </div>
    </div>

  </div>
</div>
<%}catch(Exception e){

%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close">×</a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>
