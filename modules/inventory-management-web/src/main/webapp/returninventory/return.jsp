


<%@ include file="../init.jsp"%>

<%
	long timeStamp=new Date().getTime();
	//
	Map<String,String> confMap=SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryReturnReason");
	PortletURL processRefundURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	processRefundURL.setParameter("mvcPath", "/returninventory/returninventory_list.jsp");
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
			            oTableDispatchOrder.draw(true);
						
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
<link href="<%=ctxPath %>/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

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

 

<div class="card">
<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >	
	<div class="alepo-card-body">
		<div class="flipbox">
			<div class="row px-4">
				<div class="col-md-6 pb-2">
					<div class="row">Inventory Item</div>
					<div class="row">Serial Number</div>
					<div class="row">Cost</div>
					<div class="row">Tax</div>
					<div class="row">Discount</div>
					<div class="row">Item Total</div>
				</div>
				<c:forEach items="${returnDetailList}" var="returnItem">
					<div class="col-md-6 pb-2">
						<div class="row">${returnItem.inventoryType.inventoryTypeName}</div>
						<div class="row">${returnItem.dispatchOrderDetail.serialNumber}</div>
						<div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.cost}</alepo-core:span></div>
						<div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.taxTotal}</alepo-core:span></div>
						<div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.discountTotal}</alepo-core:span></div>
						<div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.itemTotal}</alepo-core:span></div>
						<input type="hidden" name="returnItem" value="${returnItem.dispatchOrderDetail.dispatchOrderDetailIndex}" checked/>
					</div>
				</c:forEach>
				<div class="col-md-6 pb-2">
					<div class="row">Total: </div>
					<div class="row"><label><alepo-core:span currencyFormat="true" >${total}</alepo-core:span></div>
				<div>
			</div>			
			<br>
		<div>
	</div>
	<div class="col-md-6 pb-2">
		<div class="row"><label>Remark<font color="red">*</font></label></div>
		<div class="row"><textarea name="remark" id="remark"  maxchars="750" oninput="clearTheError(); "required></textarea>
		<b id="remarkError" class="error" style="display: none;"><br>Field is required.</b></div>
	</div>
	<hr>
	<div class="actions alepo-card-footer p-3 mx-2">
		<alepo-core:submit class="return-button" languageKey="PROCESS_REFUND" onClick="return validateTheForm();" />
		<alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" onclick="Liferay.Popup.close(this);" />
	</div>
</div>		
</form>
</div>

<%}catch(Exception e){%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close"></a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>

<script >

</script>