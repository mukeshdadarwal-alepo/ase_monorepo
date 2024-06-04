 


<%@ include file="../init.jsp"%>

<%
	long timeStamp=new Date().getTime();
	//
	Map<String,String> confMap=SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryReturnReason");
	PortletURL processRefundURL= PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	processRefundURL.setWindowState(WindowState.NORMAL);
	processRefundURL.setParameter("mvcPath", "/inventorysale/inventorysale_view.jsp");
	processRefundURL.setParameter("CMD", "returnInventory");
	request.setAttribute("processRefundURL",processRefundURL);
	request.setAttribute("confMap",confMap);
	
	PortletURL goToReturnURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	goToReturnURL .setWindowState(WindowState.NORMAL);
	goToReturnURL .setParameter("mvcPath", "/inventorysale/inventory_return.jsp");
	goToReturnURL .setParameter("CMD", "return");
	goToReturnURL .setParameter("ENTITY", DispatchOrder.class.getName());
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement");
	String pNameADD = "dispatchorder_WAR_inventorymanagement";
	PortletURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setWindowState(WindowState.NORMAL);
	downloadURL.setParameter("mvcPath", "/dispatchorder/dispatchorder_list.jsp");
	downloadURL.setParameter("CMD", "downloadRefundFile");
	
	renderURL.setParameter("mvcPath", "/inventorysale/return.jsp");
	renderURL.setParameter("CMD", "view");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
	var ctxPath='<%=ctxPath%>';
	var processRefundURL='<%=processRefundURL.toString()%>'
	var goToReturnURL = '<%=goToReturnURL.toString()+"&dispatchOrderIndex=" %>'+${dispatchOrder.dispatchOrderIndex};
	console.log('goToReturnURL:'+goToReturnURL);
</script>
<script>

function downloadRecieptForReturn(returnIndex){
	 window.open('<%=downloadURL%>&returnIndex='+returnIndex);
	return false;
}

function returnOrder(){
	var returnItems=new Array();
	var returnReasons=new Array();
	var returnRemarks=new Array();
	var url = '<%=renderURL%>';
	try{
		if($('input[type=checkbox]:checked').length==0){
			alert('Please check the item to be returned');
			$('.checkmark').css('background-color', '#ff4444');
			return false;
		}
		$('input[type=checkbox]:checked').each(function (index){
			returnItems.push($(this).val());
		});
		
		$('[name=reason]').each(function (index){
			returnReasons.push($(this).val());
		});
		
		$('[name=remark]').each(function (index){
			returnRemarks.push($(this).val());
		});
		console.log(returnItems,returnReasons,returnRemarks);
		var ele=$('#returnCart');
		$.ajax({
			type: "POST",
			url: url,
			//async:   false,
			dataType: 'html',
			data: {'returnItems':returnItems,'returnReasons':returnReasons,'returnRemarks':returnRemarks},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			},
			success: function(data)
			{
				$(ele).html(data);
			},
			error: function(data)
			{
				$(ele).html('Error occurred!');
			}
		});
	}catch(e){
		console.log('Error ',e);
		return false;
	}
	return false;
}
</script>
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">
<script type="text/javascript" src="<%=ctxPath%>/js/sales.js?t=<%=timeStamp%>"></script>

<%
try{
	String affiliateName="";
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
	}else{
	    throw new Exception();
	}
%>
<form id="inventory-return-fm" name="<portlet:namespace/>fm" action='<%=actionURL %>' method="POST">
	
		<div class="row nowrap">
			<div id="returnOrderSummary" class="col-lg-4 col-md-4 col-xs-4">
				<div class="panel cart">
					<div  class="panel-title">
						<liferay-ui:message key="ORDER_SUMMARY" />
					</div>
					<div  class="panel-body " >
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="ORDER_NUMBER" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.dispatchOrderIndex}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="ORDER_DATE" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.dispatchDate}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="CUSTOMER_NAME" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.customerName}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="MOBILE_NUMBER" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.customerMobile}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="ORDER_PROCESSED_BY" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${screenName}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="TOTAL_TAX" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								<alepo-core:span currencyFormat="true" >${dispatchOrder.taxTotal}</alepo-core:span>
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="TOTAL_DISCOUNT" />
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
							<alepo-core:span currencyFormat="true" >${dispatchOrder.discountTotal}</alepo-core:span>
							</div>
						</div>
					</div>
					<div  class="panel-footer">
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								<liferay-ui:message key="TOTAL_AMOUNT" /> :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								<alepo-core:span currencyFormat="true" >${dispatchOrder.totalPayable}</alepo-core:span>
							</div>
						</div>
					</div>	
				</div>	
			</div>
			
			<div id="returnOrderDetail" class="col-lg-4 col-md-4 col-xs-4">
					<div class="panel cart" >
						<div  class="panel-title">
							<liferay-ui:message key="ORDER_DETAIL" />
						</div>
						<div  class="panel-body" style="padding-top: 0;">								
								<c:forEach items="${returnDetailList}" var="returnItem">
									<div class="panel cart" style="box-shadow: none;">
										
											<div class='item <c:if test = "${returnItem.dispatchOrderDetail.isReturned}">returnedItem </c:if>'  >
												<div class="row nowrap" >
													<div  style="float:left; width: 60%;padding: 10px;" class="col-lg-4 col-md-4 col-xs-4 nowrap">						
														<p style="font-weight:bold">${returnItem.inventoryType.inventoryTypeName}</p >
													</div>
													<div  style="float:left;width: 30%;padding: 10px;" class="col-lg-6 col-md-6 col-xs-6 nowrap">						
														<p><liferay-ui:message key="SR_NO" /> :<label>${returnItem.dispatchOrderDetail.serialNumber} </label></p >
													</div>
													<div  style="float:left; width: 10%" class="col-lg-2 col-md-2 col-xs-2 nowrap">
														<label class="container">
														  <input type="checkbox" <c:if test = "${returnItem.dispatchOrderDetail.isReturned}">disabled style='background-color:#ff4444'</c:if> 
																name="returnItem" value="${returnItem.dispatchOrderDetail.dispatchOrderDetailIndex}">
														  <span class="checkmark" <c:if test = "${returnItem.dispatchOrderDetail.isReturned}">style='background-color:#ff4444;cursor:not-allowed;'</c:if>></span>
														</label>
													</div>
												</div> 
												<div class="row nowrap ">
													<div class="col-lg-12 col-md-12 col-xs-12 wrap">
													${returnItem.inventoryType.description}
													</div>
												</div>
												<div class="row nowrap ">
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														<liferay-ui:message key="PRICE" /> : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.cost}</alepo-core:span>
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														<liferay-ui:message key="DISCOUNT" /> : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.discountTotal}</alepo-core:span>				
													</div>
													
												</div>
												<div class="row nowrap ">
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														<liferay-ui:message key="TAX" /> : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.taxTotal}</alepo-core:span>				
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														<liferay-ui:message key="TOTAL" /> : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.itemTotal}</alepo-core:span>				
													</div>
												</div>
												<hr style="margin-bottom: 0px;">
												<div class="row nowrap ">
													<div class="col-lg-4 col-md-4 col-xs-4 nowrap">
														<label><liferay-ui:message key="REASON" /> :</label> 	 
													</div>
													<div class="col-lg-8 col-md-8 col-xs-8 nowrap">
														<label><liferay-ui:message key="REMARK" /> :</label> 				
													</div>
												</div>
												
												<div class="row nowrap ">
													<div class="col-lg-4 col-md-4 col-xs-4 nowrap">
														<select name="reason"  <c:if test = "${returnItem.dispatchOrderDetail.isReturned}"> disabled </c:if>>
														
																	<c:forEach var="entry" items="${confMap}">
																	  <option <c:if test = "${returnItem.salesReturnDetail.reason==entry.key}"> selected </c:if>  value="${entry.key}">${entry.value}</option>
																	</c:forEach>
																</select>	 
													</div>
													<div class="col-lg-8 col-md-8 col-xs-8 nowrap">
														<textarea name="remark" value ="sdf" <c:if test = "${returnItem.dispatchOrderDetail.isReturned}">disabled </c:if> > ${returnItem.salesReturnDetail.remark}</textarea>				
													</div>
												</div>
											</div>
									</div>	
								</c:forEach>
						</div>
						<div  class="modal-footer">
							<div class="col-lg-12 col-md-12 col-xs-12 nowrap text-right">
								<button id="returnorderbtn" class="btn btn-outline-primary" onclick="return returnOrder();"><span><liferay-ui:message key="RETURN" /></span></button>
							</div>	
						</div>	
					</div>	
			</div>
		
			<div id="returnCart" class="col-lg-4 col-md-4 col-xs-4">
				
			</div>
		</div>
		<a id="download" style="visibility: hidden">
</form>

<%}catch(Exception e){%>
    <div class="alert alert-danger">
	    <liferay-ui:message key="ONLY_AFFILIATE_CAN_PERFORM_INVENTORY_SALE" />
	</div>
<%} %>