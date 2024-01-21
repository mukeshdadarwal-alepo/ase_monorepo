 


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
	goToReturnURL .setParameter("mvcPath", "/ase/inventoryreturn_action");
	goToReturnURL .setParameter("CMD", "return");
	goToReturnURL .setParameter("ENTITY", DispatchOrder.class.getName());
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement5231");
	String pNameADD = "dispatchorder_WAR_inventorymanagement5231";
	PortletURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setWindowState(WindowState.NORMAL);
	downloadURL.setParameter("mvcPath", "/dispatchorder/dispatchorder_list.jsp");
	downloadURL.setParameter("CMD", "downloadRefundFile");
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
</script>
<link href="<%=ctxPath %>/inventorysale/bower_components/bootstrap/dist/css/bootstrap.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/font-awesome/css/font-awesome.min.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/bower_components/alepo/css/accountsummary.css?t=<%=timeStamp %>" rel="stylesheet">
<link href="<%=ctxPath %>/inventorysale/css/sales.css?t=<%=timeStamp %>" rel="stylesheet">
<script src="<%=ctxPath %>/inventorysale/js/sales.js?t=<%=timeStamp %>"></script>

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
						Order Summary
					</div>
					<div  class="panel-body " >
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Order Number :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.dispatchOrderIndex}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Order Date :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.dispatchDate}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Customer Name :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.customerName}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Mobile Number :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${dispatchOrder.customerMobile}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Order Processed By :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								${screenName}
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Total Tax :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
								<alepo-core:span currencyFormat="true" >${dispatchOrder.taxTotal}</alepo-core:span>
							</div>
						</div>
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Total Discount :
							</div>
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap ">
							<alepo-core:span currencyFormat="true" >${dispatchOrder.discountTotal}</alepo-core:span>
							</div>
						</div>
					</div>
					<div  class="panel-footer">
						<div class="row nowrap">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
								Total Amount :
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
							Order Detail
						</div>
						<div  class="panel-body" style="padding-top: 0;">
								<div class="row nowrap">
									<div class="col-lg-12 col-md-12 col-xs-12 nowrap text-right">
										<button id="returnorderbtn" onclick="return returnOrder();"><span>Return</span></button>
									</div>	
								</div>
								
								<c:forEach items="${returnDetailList}" var="returnItem">
									<div class="panel cart" style="box-shadow: none;margin-top: -5px;">
										<div  class="panel-body"  >
											<div class='item <c:if test = "${returnItem.dispatchOrderDetail.isReturned}">returnedItem </c:if>'  >
												<div class="row nowrap" >
													<div  style="float:left; width: 60%;padding: 10px;" class="col-lg-4 col-md-4 col-xs-4 nowrap">						
														<p style="font-weight:bold">${returnItem.inventoryType.inventoryTypeName}</p >
													</div>
													<div  style="float:left;width: 30%;padding: 10px;" class="col-lg-6 col-md-6 col-xs-6 nowrap">						
														<p> Sr. No. : <label>${returnItem.dispatchOrderDetail.serialNumber} </label></p >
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
														Price : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.cost}</alepo-core:span>
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														Discount : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.discountTotal}</alepo-core:span>				
													</div>
													
												</div>
												<div class="row nowrap ">
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														Tax : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.taxTotal}</alepo-core:span>				
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
														Total : 
													</div>
													<div class="col-lg-3 col-md-3 col-xs-3 nowrap text-right">
														<alepo-core:span currencyFormat="true" >${returnItem.dispatchOrderDetail.itemTotal}</alepo-core:span>				
													</div>
												</div>
												<hr style="margin-bottom: 0px;">
												<div class="row nowrap ">
													<div class="col-lg-4 col-md-4 col-xs-4 nowrap">
														<label>Reason :</label> 	 
													</div>
													<div class="col-lg-8 col-md-8 col-xs-8 nowrap">
														<label>Remark :</label> 				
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
										<div  class="panel-footer">
										</div>	
									</div>	
								</c:forEach>
						</div>
					</div>	
			</div>
		
			<div id="returnCart" class="col-lg-4 col-md-4 col-xs-4">
				
			</div>
		</div>
		<a id="download" style="visibility: hidden">
</form>

<%}catch(Exception e){%>
    <div class="alert alert-danger fade in alert-dismissable">
	    <a href="#" class="close" data-dismiss="alert" aria-label="close" title="close">×</a>
	    Only affiliate can perform the inventory sale.
	</div>
<%} %>