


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
			data: {'dispatchItemIndexArray':dispatchItemIndexArray,'returnRemarks':remarks , 'returnReasons':remarks },
			beforeSend: function()
			{
				
			},
			success: function(data)
			{
				if(data.statusCode == 0){												
			            parent.oTableDispatchOrder.draw(true);
						showSuccessAlert('#return-inventory-fm', data.statusText);
						setTimeout(function() {
                           parent.window.location.reload();
                        }, 1000);
				}
				else{
					showErrorAlert('#return-inventory-fm', data.statusText);
				}
				
			},
			error: function(data)
			{
				showErrorAlert('#return-inventory-fm', "Unknown Error");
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
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">

<style>
.taglib-search-iterator th{
	padding: 5px
}
.flipbox{
	padding:0px 0px 20px 20px;
}
.col-sm-2
{
  border-bottom : 1px solid #000000;
  border-right: 1px solid #000000;
  border-collapse : collapse;
}
.bordered-row
{
border-top : 1px solid #000000;
border-left: 1px solid #000000;
}
.col-sm-4
{
 border-right: 1px solid #000000;
}
.total-row{
 border:1px solid #000000;
 border-top:none;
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

 

<div class="container-fluid">
<form id="return-inventory-fm" name="<portlet:namespace/>fm" class="crudform" action='<%=actionURL %>' method="POST" >
			<div class="row mx-4 bordered-row">
				<div class="col-sm-2 pb-2">
					<div class="row"><b>Inventory Item</b></div>
				</div>
				<div class="col-sm-2 pb-2">
				    <div class="row"><b>Serial Number</b></div>
				</div>
				<div class="col-sm-2 pb-2">
				    <div class="row"><b>Cost</b></div>
                </div>
                <div class="col-sm-2 pb-2">
                    <div class="row"><b>Tax</b></div>
                </div>
                <div class="col-sm-2 pb-2">
                    <div class="row"><b>Discount</b></div>
                </div>
                <div class="col-sm-2 pb-2">
                    <div class="row"><b>Item Total</b></div>
                </div>
				<c:forEach items="${returnDetailList}" var="returnItem">
					<div class="col-sm-2 pb-2">
					    <div class="row">${returnItem.inventoryType.inventoryTypeName}</div>
					</div>
					<div class="col-sm-2 pb-2">
					    <div class="row">${returnItem.dispatchOrderDetail.serialNumber}</div>
                    </div>
                    <div class="col-sm-2 pb-2">
                        <div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.cost}</alepo-core:span></div>
                    </div>
                    <div class="col-sm-2 pb-2">
                        <div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.taxTotal}</alepo-core:span></div>
                    </div>
                    <div class="col-sm-2 pb-2">
                        <div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.discountTotal}</alepo-core:span></div>
                    </div>
                    <div class="col-sm-2 pb-2">
                        <div class="row"><alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.itemTotal}</alepo-core:span></div>
                        <input type="hidden" name="returnItem" value="${returnItem.dispatchOrderDetail.dispatchOrderDetailIndex}" checked/>
                    </div>
				</c:forEach>
			</div>
			<div class="row mx-4 total-row">
                        <div class="col-sm-4 pb-2">
                            <label style= "text-align:center">Total:</label></div>
                            <div class="col-sm-8 pb-2">
                              <alepo-core:span currencyFormat="true" class="pl-2">${total}</alepo-core:span>
                            </div>
            </div>
			<div class="row pt-3 mx-2">
				<div class="col-sm-12 pb-2">
                	<div class="row"><label>Remark<font color="red">*</font></label></div>
                	<div class="row"><textarea name="remark" id="remark"  maxchars="750" oninput="clearTheError(); " class =" w-100 mr-1"required></textarea>
                	<b id="remarkError" class="error" style="display: none;"><br>This field is required.</b></div>
                </div>
			</div>
            <div class="actions alepo-card-footer mx-2">
                <alepo-core:submit class="return-button btn btn-primary" languageKey="PROCESS_REFUND" onClick="return validateTheForm();" />
                <alepo-core:button id="cancel-button" languageKey="Cancel" dependson="cancel" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);" />
            </div>
    </form>
</div>

<%}catch(Exception e){%>
<div class="alert alert-danger">
	<liferay-ui:message key="ONLY_AFFILIATE_CAN_PERFORM_INVENTORY_SALE" />
</div>
<%} %>

<script >

</script>