



<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.inventory.model.DispatchOrderDetail"%>
<% 

String[] returnItems=request.getParameterValues("returnItems[]");
String[] returnReasons=request.getParameterValues("returnReasons[]");
String[] returnRemarks=request.getParameterValues("returnRemarks[]");
%>

	<div class="panel cart">
		<div class="panel-title">
			Cart
		</div>
		<div class="panel-body ">
				<div class="row">
					<div class="col-lg-4 col-md-4 col-xs-4 nowrap "><label><liferay-ui:message key="SERIAL_NO" /></label></div>
					<div class="col-lg-5 col-md-5 col-xs-5 nowrap "><label><liferay-ui:message key="DETAILS" /></label></div>
					<div class="col-lg-2 col-md-2 col-xs-2 nowrap "><label><liferay-ui:message key="PRICE" /></label></div>
				</div>
				<div class="row topdetail">
					&nbsp; 
				</div>		
				<%
				double totalRefund=0;
				for(int i=0;i<returnItems.length;i++){
				    DispatchOrderDetail dispatchOrderDetail=DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetail(GetterUtil.getLong(returnItems[i]));
				    String returnReason=GetterUtil.getString(returnReasons[i]);
				    String returnRemark=GetterUtil.getString(returnRemarks[i]);
				%>
					<div id="item_<%=i%>" class="row">
					 		<div class="col-lg-4 col-md-4 col-xs-4 nowrap">
									<input type="hidden" value="201" name="salesOrderDetailIndex"> 
									<label class="serialNumberLabel"><%=dispatchOrderDetail.getSerialNumber()%></label>
									<input type="hidden" name="dispatchItemIndex" value="<%=dispatchOrderDetail.getDispatchOrderDetailIndex()%>"/>	
									<input type="hidden" name="returnReason" value="<%=returnReason%>"/>
									<input type="hidden" name="returnRemark" value="<%=returnRemark%>"/>									
							</div>
							<div class="col-lg-5 col-md-5 col-xs-5 nowrap "><%=dispatchOrderDetail.getInventoryTypeName()%></div>
							<div class="col-lg-2 col-md-2 col-xs-2 nowrap price"><alepo-core:span currencyFormat="true" ><%=dispatchOrderDetail.getCost()%> </alepo-core:span></div>
							<div class="col-lg-1 col-md-1 col-xs-1 nowrap">&nbsp;</div>
							<div class="col-lg-4 col-md-4 col-xs-4 nowrap "></div>
							<div class="col-lg-5 col-md-5 col-xs-5 nowrap "><%=dispatchOrderDetail.getDiscountPercent() %> <liferay-ui:message key="PERCENT_DISCOUNT" /></div>
							<div class="col-lg-2 col-md-2 col-xs-2 nowrap price"><alepo-core:span currencyFormat="true" ><%=dispatchOrderDetail.getDiscountTotal()%></alepo-core:span></div>
							<div class="col-lg-4 col-md-4 col-xs-4 nowrap "></div>
							<div class="col-lg-5 col-md-5 col-xs-5 nowrap "><%=dispatchOrderDetail.getTaxPercent()%> <liferay-ui:message key="PERCENT_TAX" /></div>
							<div class="col-lg-2 col-md-2 col-xs-2 nowrap price"><alepo-core:span currencyFormat="true" ><%=dispatchOrderDetail.getTaxTotal()%></alepo-core:span></div>
				    </div>
				    
				<%
				totalRefund+=dispatchOrderDetail.getCost()+dispatchOrderDetail.getTaxTotal() - dispatchOrderDetail.getDiscountTotal() ;
				} %>
		</div>
		<div class="panel-footer">
			
				<div class="row nowrap ">
					<div class="col-lg-4 col-md-4 col-xs-4 nowrap">
						<label class="selectpaymentdiv" style="margin-top: 6px;"><liferay-ui:message key="TOTAL" /> :<alepo-core:span id="carttotal" currencyFormat="true" ><%=totalRefund %></alepo-core:span> </label>
					</div>
					<div class="col-lg-8 col-md-8 col-xs-8 nowrap">
						<button onclick="return processRefund(this);" id="selectpaymentbtn" class="btn btn-primary float-right selectpaymentdiv"><span><liferay-ui:message key="REFUND" /></span></button>
					</div>
					
				</div>    
		    
				
		</div>
	</div>	
	
	<div class="panel makePayment" style="display: none;">
		<div class="panel-title">
			<liferay-ui:message key="MAKE_PAYMENT" />
		</div>
		<div class="panel-body">
				<div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<label><liferay-ui:message key="TOTAL" /> :</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
						<span>1100.0</span>
					</div>
				</div>
				<hr>
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><label><liferay-ui:message key="PAYMENT_OPTIONS" /></label> </div>
				</div>	
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><span class="paymentMethod-radio"><input type="radio" checked="" value="0" name="paymentMethod"> <liferay-ui:message key="CASH" /></span> </div>
				</div>
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><span class="paymentMethod-radio"><input type="radio" value="4" name="paymentMethod"> <liferay-ui:message key="CHEQUE" /> </span> </div>
				</div>
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><span class="paymentMethod-radio"><input type="radio" value="1" name="paymentMethod"> <liferay-ui:message key="CREDIT_CARD" /> </span> </div>
				</div>
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><span class="paymentMethod-radio"><input type="radio" value="2" name="paymentMethod"> <liferay-ui:message key="DEBIT_CARD" /> </span> </div>
				</div>	
				
				<hr>
				<div class="row">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap"><label><liferay-ui:message key="CUSTOMER_DETAIL" /></label> </div>
				</div>
				<hr>
				<div class="row">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right"><liferay-ui:message key="CUSTOMER_NAME" /><label style="color:red">*</label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap"><input type="text" id="customerName" name="customerName" class="textbox"> </div>
				</div>
				<div class="row"><div class="col-lg-12 col-md-12 col-xs-12 nowrap"></div></div>
				<div class="row">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right"><liferay-ui:message key="MOBILE_NUMBER" /><label style="color:red">*</label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap"><input type="text" id="mobileNo" name="mobileNo" class="textbox"> </div>
				</div>	
				<div class="row">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right"><liferay-ui:message key="REMARK" /><label style="color:red">*</label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap"><textarea id="remark" name="remark"></textarea></div>
				</div>
				<div class="row">
					<div id="response" class="col-lg-12 col-md-12 col-xs-12 nowrap"></div>
				</div>
		</div>
		<div class="panel-footer">
				<div class="row nowrap ">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<button onclick="return goBackToCart();" class="placeorderbtn"><span><liferay-ui:message key="ARROW_BACK" /></span></button>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<button onclick="return placeOrder();" id="makepaymentbtn" class="placeorderbtn"><span><liferay-ui:message key="MAKE_PAYMENT" /></span></button>
					</div>
				</div>
		</div>
	</div>	