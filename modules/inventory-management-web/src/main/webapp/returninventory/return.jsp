<%@page import="java.util.List"%>
<%@page import="com.alepo.product.ase.model.DispatchOrderDetail"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<%
	long timeStamp=new Date().getTime();
	//
	Map<String,String> confMap=SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryReturnReason");
	PortletURL processRefundURL= renderResponse.createActionURL();
	processRefundURL.setParameter("struts_action", "/ase/returninventory_view");
	processRefundURL.setParameter("CMD", "returnInventory");
	request.setAttribute("processRefundURL",processRefundURL);
	request.setAttribute("confMap",confMap);
	

%>

<script type="text/javascript">
	var ctxPath='<%=ctxPath%>';
	var processRefundURL='<%=processRefundURL.toString()%>'
	
</script>
<script>

function processRefund(){

	try{
		var dispatchItemIndexArray=new Array();
		var remarks = "";
		
		$('[name=returnItem]').each(function(index){
			dispatchItemIndexArray.push($(this).val());
		});
		remarks = $('[name=remark]').val();
		
		console.log('dispatchItemIndexArray',dispatchItemIndexArray,'returnRemarks',remarks);
		$.ajax({
			type: "POST",
			url: processRefundURL,
			dataType: 'json',
			data: {'dispatchItemIndexArray':dispatchItemIndexArray,'returnRemarks':remarks},
			beforeSend: function()
			{
				
			},
			success: function(data)
			{
				if(data.statusCode == 0){												
			            oTableDispatchOrder.fnDraw(true);
						
						$('#oTableDispatchOrder-list').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');						
						$('#return-inventory-fm').find('#cancel-button').click();
				}
				else{
					$('#return-inventory-fm').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
				}
				
			},
			error: function(data)
			{
				$('#return-inventory-fm').before('<span class="response portlet-msg-error"> Unknown Error </span>');
			}
		});
	}
	catch(e){
		console.log(e);
	}
	return false;
}

function validateTheForm() {
	if ($('textarea[name="remark"]').val() != "") {
			$('input[type="submit"]').hide();
			return processRefund();
		} else{
			$('#remarkError').show();
			return false;
		}
	}
function clearTheError(){
		$('#remarkError').hide();
	}
	
</script>
<link href="<%=ctxPath %>/html/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/html/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

<style>
.taglib-search-iterator th{
	padding: 5px
}
.flipbox{
	padding:0px 0px 20px 20px;
}
</style>
<%
try{
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
	}else{
	    throw new Exception();
	}
%>

<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >	
	<fieldset style="display: block !important;">
		<div class="flipbox">
			<div   style="resize: vertical; height=150px; max-height:350px; overflow-y: auto; width: 400px">
				<table  class="taglib-search-iterator"  border="2" style="width:70%">
					<tr>
						<th><label>Inventory Item</label></th>
						<th><label>Serial Number</label></th>
						<th><label>Cost</label></th>
						<th><label>Tax</label></th>
						<th><label>Discount</label></th>
						<th><label>Item Total</label></th>
					</tr>
						<c:forEach items="${returnDetailList}" var="returnItem">
							<tr>
								<td>${returnItem.inventoryType.inventoryTypeName}</td>
								<td>${returnItem.dispatchOrderDetail.serialNumber}</td>
								<td><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.cost}</alepo-core:span></td>
								<td><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.taxTotal}</alepo-core:span></td>
								<td><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.discountTotal}</alepo-core:span></td>
								<td><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.itemTotal}</alepo-core:span></td>
								<input type="hidden" name="returnItem" value="${returnItem.dispatchOrderDetail.dispatchOrderDetailIndex}" checked/>
							</tr>
						</c:forEach>
					<tr>
						
						<td  colspan="5"><label>Total: </td>
						<td><label style="text-align: left" ><alepo-core:span currencyFormat="true" >${total}</alepo-core:span></td>
						
					<tr>
				</table>			
				<br>
			<div>
		</div>
		</fieldset>
		
		<fieldset>
		
			<hr>
			<table width="90%" class="taglib-search-iterator">
				<tr>
					<td><label>Remark<font color="red">*</font></label></td>
					<td><textarea name="remark" id="remark"  maxchars="750" style="text-align: left" oninput="clearTheError(); "required></textarea>
					<b id="remarkError" class="error" style="display: none;"><br>Field is required.</b></td>
				</tr>
			</table>
			
			<hr>

			<div class="actions">
				<alepo-core:submit class="return-button" languageKey="PROCESS_REFUND" onClick="return validateTheForm();" />
				<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" />
			</div>
		</fieldset>		
			
		
</form>

<%}catch(Exception e){%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close"></a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>

<script >

</script>

