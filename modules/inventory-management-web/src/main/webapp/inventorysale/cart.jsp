
















<%@page import="java.text.DecimalFormat"%>
<%@page import="com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException"%>
<%@page import="java.text.NumberFormat"%>
<%

	Long orderIndex=0L;
	boolean isFreshOrder=true;
	boolean isMandatory = false;
	List<SalesOrderDetail> orderDetailList=new ArrayList<SalesOrderDetail>();
	String mandatoryInventories = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "InventorySaleMandatoryMSISDN");
	List<String> mandatoryInventoryList = Arrays.asList(mandatoryInventories.split(","));
	try{
		orderIndex=SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(LiferayExtensionHelper.getLoggedInAffiliateIndex(), LiferayExtensionHelper.getLoggedInUserId()).getSalesOrderIndex();
		orderDetailList =  SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(orderIndex);
		isFreshOrder=false;
	}catch(NoSuchSalesOrderException e){
	    orderIndex=ParamUtil.getLong(request, "orderIndex");
	    isFreshOrder=true;
	}
	String currencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	String currencyFormat = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
	NumberFormat nFormat=new DecimalFormat(currencyFormat);
	double itemTotal=0;
	double discountTotal=0;
	double discountItemTotal=0;
	double taxTotal=0;
	double orderTotal=0;
	double taxExclusiveAmount = 0;
%>
<script>
	
	
	jQuery(document).ready(function() {
		var decimalPlaces=("<%=currencyFormat%>".match(new RegExp("0", "g")) || []).length;
		console.log('decimalPlaces :',decimalPlaces);
		$('#responselabel').remove();
		$('.makePayment').css('display','none');
		<%if(isFreshOrder){%>
		    $('.selectpaymentdiv').css('display','none');
		    $('.selectpaymentdiv').html('&nbsp;');
	    <%}%>
	    $('.modalClose').click(function(){
	    	hideModal();
	    });
		// by default display:none
		$("[type=checkbox]").attr("disabled", true);
		$('#paymentMethodCash').attr("disabled", false);
	    $('#PaymentsCheque').css('display','none');
 	    $('#PaymentsCredit').css('display','none');
           $('#PaymentsDebit').css('display','none');
	    var remainingAmount='0';	
           var totalAmount=parseFloat($("#total").val());  
	    $('.responseModalClose').click(function(){
	    	hideResponseModal();
	    });
		 $('#paymentMethodCash').change(function() {
			if(!$(this).is(":checked")) 
			{
				$('#PaymentsCash').css('display','none');
				var setZero=0;				
				$('#CashGiven').val(setZero.toFixed(decimalPlaces));	
			}
			else
			{
				$('#PaymentsCash').css('display','block');	
				$('#CashGiven').val(setZero.toFixed(decimalPlaces));
			}
			calculateRemainingAmount();
		});
        $('#paymentMethodCheque').change(function() {
			if(!$(this).is(":checked")) 
			{
				$('#PaymentsCheque').css('display','none');
				$('#ChequeAmount').val(0);
				$("#ChequeNumber").val('');
			}
			else
			{
				$('#PaymentsCheque').css('display','block');
				 var setZero=0;	
				$('#ChequeAmount').val(setZero.toFixed(decimalPlaces));
			}
			calculateRemainingAmount();
		});
              
        $('#paymentMethodCredit').change(function() {
			if(!$(this).is(":checked")) 
			{
				$('#PaymentsCredit').css('display','none');
					$('#CreditAmount').val(0);
					$("#CreditNumber").val('');
			}
			else
			{
				$('#PaymentsCredit').css('display','block');
                var setZero=0;
				$('#CreditAmount').val(setZero.toFixed(decimalPlaces));             	
			}
			calculateRemainingAmount();
		});
              
        $('#paymentMethodDebit').change(function() {
			if(!$(this).is(":checked")) 
			{
				$('#PaymentsDebit').css('display','none');
                            $('#DebitAmount').val(0);
                            $("#DebitNumber").val('');
			}
			else
			{
				$('#PaymentsDebit').css('display','block');
                var setZero=0;
				$('#DebitAmount').val(setZero.toFixed(decimalPlaces));
			}
		    calculateRemainingAmount();
		});

		$('#ChequeAmount').change(function(){
			$(".error1").remove();
			calculateRemainingAmount();
        })
        $('#CreditAmount').change(function(){
			$(".error1").remove();
			calculateRemainingAmount();
        })
        $('#DebitAmount').change(function(){
			$(".error1").remove();
			calculateRemainingAmount();
        })
		$('#CashGiven').change(function() {
			$("#amt").remove();
			$(".error1").remove();
			calculateRemainingAmount();		
		});
	});
	function isPositiveInteger(n) {
	    return n >>> 0 === parseFloat(n);
	}

	function fillCartDetailsForm(orderIndex){
		
		var ele=$('#cartDetails');
		$.ajax({
			type: "GET",
			url: ctxPath+'/inventorysale/cart.jsp',
			//async:   false,
			dataType: 'html',
			data: {'orderIndex':orderIndex},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$(ele).html('<span class="processing">&nbsp;</span>');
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
	}

	function removeItemFromOrder(salesOrderIndex,salesOrderDetailIndex,orderSize){
		
		if(orderSize==1){
			if(confirm('You are about to delete last item from the cart. Please confirm to start fresh order')){
				removeItem(salesOrderIndex,salesOrderDetailIndex,true);	
			}
		}else{
			removeItem(salesOrderIndex,salesOrderDetailIndex,false);
		}
		return false;
	}
	function removeItem(salesOrderIndex,salesOrderDetailIndex,deleteOrder){
		console.log('salesOrderIndex : ',salesOrderIndex,' salesOrderDetailIndex :',salesOrderDetailIndex,' deleteOrder :',deleteOrder);
		var ele=$('#item_'+salesOrderDetailIndex);
		$.ajax({
			type: "POST",
			url: removeItemFromOrderURL,
			dataType: 'json',
			data: {'salesOrderIndex':salesOrderIndex,'salesOrderDetailIndex':salesOrderDetailIndex,'deleteOrder':deleteOrder},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$(ele).html('<span class="processing">&nbsp;</span>');
			},
			success: function(data)
			{
				if(data.statusCode==0){
					$('#item_'+salesOrderDetailIndex).remove();
					$(ele).html(downloading);
					if(deleteOrder == true){
						fillCartDetailsForm(0);
						openMessagePopup('Order Deleted','Order deleted successfully, you can now start a fresh order!');
					}else{
						fillCartDetailsForm(salesOrderIndex);
						//openMessagePopup('Item Deleted','Item removed!');
					}
				}else{
					fillCartDetailsForm(salesOrderIndex);
				}
				
			},
			error: function(data)
			{
				$(ele).html(downloading);
			}
		});
		return false;
	}
	function placeOrder(){
		var orderIndex=$("#orderIndex").val();
	       $('.error1').remove();  
		var paymentMethodObj = [];
	       if($('#paymentMethodCash').is(":checked")){
	              var amount=parseFloat($('#CashGiven').val());
	              if(amount>0){     
	                var returnAmt=parseFloat($('#CashReturn').val());
			  var obj={'PaymentMethod':0,'Amount':amount,'CashReturn':returnAmt};
	                paymentMethodObj.push(obj);
	            } 	
	        }
	        if($('#paymentMethodCheque').is(":checked")){
	              var amount=parseFloat($('#ChequeAmount').val());
	              if(amount>0){ 
	               	var chequeNumber=$('#ChequeNumber').val();
	                     if($.trim(chequeNumber)==''){
				   $('#ChequeNumberDiv').after('<p class="error1">Please Enter Cheque Number</p>');
	                          return false;
	                     }else{
			 		var obj={'PaymentMethod':4,'Amount':amount,'Number':chequeNumber};
	               		paymentMethodObj.push(obj);
			      }
	             } 	
	        }
	        if($('#paymentMethodCredit').is(":checked")){
	              var amount=parseFloat($('#CreditAmount').val());
	              if(amount>0){ 
	              	var creditNumber=$('#CreditNumber').val();
	                     if($.trim(creditNumber)==''){
				   $('#CreditNumberDiv').after('<p class="error1">Please Enter Credit Card Number</p>');
	                          return false;
	                     }else{
					var obj={'PaymentMethod':1,'Amount':amount,'Number':creditNumber};
	              		paymentMethodObj.push(obj);
				}
	            } 	
	        }
	        if($('#paymentMethodDebit').is(":checked")){
	              var amount=parseFloat($('#DebitAmount').val());
	              if(amount>0){   
	               	var DebitNumber=$('#DebitNumber').val();
	                     if($.trim(DebitNumber)==''){
				     $('#DebitNumberDiv').after('<p class="error1">Please Enter Debit Card Number</p>');
	                          return false;
	                     }else{
				    var obj={'PaymentMethod':2,'Amount':amount,'Number':DebitNumber};
	               	    paymentMethodObj.push(obj);
	                   }
	             } 	
	        }          
	       console.log("Object::::",paymentMethodObj);
		var salesOrderDetailIndexArray = [];
		var serialNumberArray = [];
		var salesOrderDetailElementArr =  document.getElementsByName("salesOrderDetailIndex");
		var serialNumberElementArr =  document.getElementsByName("serialNumber");
		
		var error='<p class="error1">Mandatory Field</p>';
		var customerName=$('#customerName').val();
		var mobileNo=$('#mobileNo').val();
		var remark=$('#remark').val();
		var CashReturn=$('#CashReturn').val();
	       var remainingAmount=parseFloat($('#remainingAmount').html());
	     	if(remainingAmount!=0){
	          $('#remainingAmount').after('<p class="error1">Remaining amount should be zero</p>');
	          return false;
	       }  
		var returnFlag=false;
		var isMSISDNMandatory = $('#isMSISDNMandatory').val();
		if(customerName=='' || customerName == null ){
			customerName='';
		}
		if(isMSISDNMandatory == 'false'){
			$('.error1').remove();
		}
		else if(mobileNo=='' || mobileNo == null ){
			mobileNo='';
			$('#mobileNo').after(error)
			return false;
		}
		else if(isNaN(mobileNo))
		{
			$('#mobileNo').after('<p class="error1">Is Not a Number</p>')
			return false;
		}
		if(isNaN(CashReturn) || CashReturn <0)
		{
			$('#CashGiven').after('<p class="error1">Please Enter Proper Value</p>')
			return false;
		}
		if(remark=='' || remark == null ){
			remark ='';
		}
		
		for(i=0;i<salesOrderDetailElementArr.length;i++){
				salesOrderDetailIndexArray.push(salesOrderDetailElementArr[i].value);
				serialNumberArray.push(serialNumberElementArr[i].value);
		}
		 
		console.log(orderIndex,salesOrderDetailIndexArray,serialNumberArray,paymentMethodObj);
		var ele=$('#makepaymentbtn');
		$.ajax({
			type: "POST",
			url: createDispatchOrderURL,
			dataType: 'json',
			data: {'orderIndex':orderIndex,'salesOrderDetailIndexArray' : salesOrderDetailIndexArray,'serialNumberArray':serialNumberArray,'paymentMethod':JSON.stringify(paymentMethodObj),'customerName':customerName,'mobileNo':mobileNo,'remark':remark,'operationComment':remark},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$('.addbutton').css('display','none');
				$('#responselabel').remove();
				$(ele).html('<span class="processing">&nbsp;</span>');
			},
			success: function(data)
			{
				if(data.statusCode==0){
					$('#response').append('<label id="responselabel"  class="success1">'+data.statusText+'</label>');
					$('#orderIndex').val(0);
					$('#makepaymentbtn').css('disabled','disabled');
					openPopup(data.additional.downloadFilePath);
					$('#dispatchOrderIndex1').val(data.additional.index);
					//downloadReciept(data.additional.downloadFilePath);
					fillCartDetailsForm(0);
				}else{
					$('#response').append('<label id="responselabel" class="error1">'+data.statusText+'</label>');
				}
				$('.addbutton').css('display','');
				$(ele).html(downloading);
			},
			error: function(data)
			{
				$(ele).html(downloading);
				$('.addbutton').css('display','');
			}
		});
		return false;
	}
	function openPopup(downloadFile){
		$('#downloadLink').attr('file',downloadFile);
		showModal();
	}
	function downloadFile(ele){
		var downloadFile=$(ele).attr('file');
		downloadReciept(downloadFile);
	}
	function showModal(){
		$('#myModal.modal').css('display','block');
		$('#myModal.fade').css('opacity','100');
	}
	function hideModal(){
		$('#myModal.modal').css('display','none');
		$('#myModal.fade').css('opacity','0');
	}

	function showResponseModal(){
		$('#responseModal.modal').css('display','block');
		$('#responseModal.fade').css('opacity','100');
	}
	function hideResponseModal(){
		$('#responseModal.modal').css('display','none');
		$('#responseModal.fade').css('opacity','0');
	}

	function goToPayment(){
		$('#responselabel').remove();
		$(".cart").slideUp("slow", function() { $(this).css('display','none') });
		$(".makePayment").slideUp("slow", function() { $(this).css('display','block') });
		return false;
	}

	function goBackToCart(){
		$('.error1').remove();
		$('#responselabel').remove();
	       resetOnBackButton(); 
		$(".makePayment").slideUp("slow", function() { $(this).css('display','none') });
		$(".cart").slideUp("slow", function() { $(this).css('display','block') });
		return false;
	}
	function resetOnBackButton(){
	         $('#remainingAmount').html('0');
	         $('#paymentMethodCheque').attr('checked', false);
	         $('#PaymentsCheque').css("display", "none"); 
	         $("#ChequeNumber").val(''); 
	         $('#paymentMethodCredit').attr('checked', false);
	         $('#PaymentsCredit').css("display", "none");
	         $("#CreditNumber").val('');    
	         $('#paymentMethodDebit').attr('checked', false); 
	         $('#PaymentsDebit').css("display", "none");
	         $("#DebitNumber").val('');   
	}
	function discardOrder(salesOrderIndex){
		removeItem(salesOrderIndex,0,true);
		return false;
	}
	function openMessagePopup(titleMsg,bodyMsg){
		console.log(titleMsg,bodyMsg);
		$('#responseModal .modal-title').html(titleMsg);
		$('#responseModal .modal-body').html(bodyMsg);
		showResponseModal()
		return false;
	}
	function returnOrder(){
		var returnItems=new Array();
		var returnReasons=new Array();
		var returnRemarks=new Array();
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
			
			var ele=$('#returnCart');
			$.ajax({
				type: "POST",
				url: ctxPath+'/html/inventorysale/return.jsp',
				//async:   false,
				dataType: 'html',
				data: {'returnItems':returnItems,'returnReasons':returnReasons,'returnRemarks':returnRemarks},
				beforeSend: function()
				{
					downloading = $(ele).html();
					$(ele).html('<span class="processing">&nbsp;</span>');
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
	function processRefund(ele){
		try{
			
			var dispatchItemIndexArray=new Array();
			var returnReasonsArray=new Array();
			var returnRemarksArray=new Array();
			
			$('[name=dispatchItemIndex]').each(function(index){
				dispatchItemIndexArray.push($(this).val());
			});
			
			$('[name=returnReason]').each(function(index){
				returnReasonsArray.push($(this).val());
			});
			
			$('[name=returnRemark]').each(function(index){
				returnRemarksArray.push($(this).val());
			});
			
			console.log('dispatchItemIndexArray',dispatchItemIndexArray,'returnReasonsArray',returnReasonsArray,'returnRemarksArray',returnRemarksArray);
			$.ajax({
				type: "POST",
				url: processRefundURL,
				dataType: 'json',
				data: {'dispatchItemIndexArray':dispatchItemIndexArray,'returnReasonsArray':returnReasonsArray,'returnRemarksArray':returnRemarksArray},
				beforeSend: function()
				{
					downloading = $(ele).html();
					$('#responselabel').remove();
					$(ele).html('<span class="processing">&nbsp;</span>');
				},
				success: function(data)
				{
					console.log('success',data);
					if(data.statusCode == 0){
						downloadRecieptForReturn(data.additional.index);
						location.reload();
					}else{
						$('#returnCart').before('<label id="responselabel"  class="error1">'+data.statusText+'</label>');
					}
					$(ele).html(downloading);
				},
				error: function(data)
				{
					$(ele).html(downloading);
				}
			});
		}
		catch(e){
			console.log(e);
		}
		return false;
	}
       function calculateRemainingAmount(){
		   var decimalPlaces=("<%=currencyFormat%>".match(new RegExp("0", "g")) || []).length;
		   var setZero=0;
          var totalAmt = parseFloat($("#total").val());
          var returnAmt = parseFloat($("#CashReturn").val()); 
          var chashAmt =  parseFloat($("#CashGiven").val());
          var chqAmt = parseFloat($("#ChequeAmount").val());
          var debitAmt= parseFloat($("#DebitAmount").val());
          var credtAmt= parseFloat($("#CreditAmount").val());  
          console.log("Amount ",totalAmt,returnAmt,chashAmt,chqAmt,debitAmt,credtAmt);
          var  remainingAmt=parseFloat(totalAmt-((chashAmt+chqAmt+debitAmt+credtAmt)));
          //console.log("remainingAmt:::",remainingAmt);
          if(remainingAmt<=0){
               var returnAmount=-remainingAmt; 
				if(returnAmount>=chashAmt)
				{
					returnAmount = chashAmt;
				}
               $("#CashReturn").val(returnAmount);
               $("#return").html('<span >'+'<%=currencyName%>'+returnAmount.toFixed(decimalPlaces)+'</span>');
               remainingAmt=0;
				$("[type=checkbox]").attr("disabled", true);
			}
			else
			{
				$("#CashReturn").val(0);
               $("#return").html('<span >'+'<%=currencyName%>'+0+'</span>');
				$("[type=checkbox]").attr("disabled", false);
			}
          $("#remainingAmount").html(remainingAmt.toFixed(decimalPlaces)+'');   
        }
</script>
<input type="hidden" value="<%=orderIndex %>" id="orderIndex" name="orderIndex"/>
<div style="margin: 1px;">
	<div class="panel cart">
		<div  class="panel-title">
			Cart
		</div>
		<div  class="panel-body " >
				<%if(orderIndex!=0){%>
				<div class='row'  >
				    <div class="col-lg-4 col-md-4 col-xs-4 nowrap">
						<label>Order No :</label>
					</div>
					<div class="col-lg-3 col-md-3 col-xs-3 nowrap">
						&nbsp;<span><%=orderIndex %></span>
					</div>
					<div class="col-lg-5 col-md-5 col-xs-5 nowrap text-right">
						<button class="discardorderbtn" id="discardorderbutton" onclick="return discardOrder('<%=orderIndex %>');"><i style="font-size:13pt" class="fa fa-trash-o" aria-hidden="true"></i>&nbsp;</button>
					</div>
				</div>
				<div class='row topdetail'>
					&nbsp; 
				</div>	
				<%} %>
				<%if(orderDetailList.size()>0){%>
				<div class='row' >
					<div class='col-lg-4 col-md-4 col-xs-4 nowrap '><label>Serial No.</label></div>
					<div class='col-lg-4 col-md-4 col-xs-4 nowrap '><label>Details</label></div>
					<div class='col-lg-3 col-md-3 col-xs-3 nowrap '><label>Price</label></div>
				</div>
				<%}else{%>
					<div class='row' >
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap '><label class="cartEmpty">Cart Is Empty</label></div>
				</div>    
			    <%} %>
				<%
				double percentageDiscount = 0;
				for(SalesOrderDetail salesOrderDetail : orderDetailList){
				    itemTotal=salesOrderDetail.getCost();
					taxExclusiveAmount  = salesOrderDetail.getTaxExclusiveAmount();
				    percentageDiscount=(taxExclusiveAmount*salesOrderDetail.getDiscountPercent()/100);
					discountItemTotal = percentageDiscount + salesOrderDetail.getDiscountFlat();
					discountTotal = discountItemTotal > taxExclusiveAmount ? taxExclusiveAmount : discountItemTotal ;
					 InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(salesOrderDetail.getInventoryTypeIndex());
					taxExclusiveAmount = taxExclusiveAmount - discountTotal;
					taxTotal = (taxExclusiveAmount*salesOrderDetail.getTaxPercent()/100);
					orderTotal = taxTotal + taxExclusiveAmount + orderTotal ;
					%>
					<div class='row' id="item_<%=salesOrderDetail.getSalesOrderDetailIndex() %>">
						<div class='row topdetail'>
							<input type="hidden" name="salesOrderDetailIndex" value="<%=salesOrderDetail.getSalesOrderDetailIndex() %>" > 
						</div>
					  	<div class='row detail' id="<%=salesOrderDetail.getSalesOrderDetailIndex() %>" >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap'>
								<%if(StringUtils.isEmpty(salesOrderDetail.getSerialNumber())){%>
									<input class="serialNumber" name="serialNumber" type="text" size="8" value="<%=salesOrderDetail.getSerialNumber() %>"/>
								<%}else{%>
									<label><%=salesOrderDetail.getSerialNumber() %></label>
								    <input class="serialNumber" name="serialNumber" type="hidden" value="<%=salesOrderDetail.getSerialNumber() %>"/>
							    <%} %>
									
							</div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap '><%=salesOrderDetail.getInventoryTypeName() %></div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap'><%=currencyName%><%=nFormat.format(itemTotal) %></div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'> <i style="font-size:10pt" class="fa fa-minus-circle" aria-hidden="true" onclick="return removeItemFromOrder('<%=salesOrderDetail.getSalesOrderIndex() %>','<%=salesOrderDetail.getSalesOrderDetailIndex() %>','<%=orderDetailList.size()%>')"></i> </div>
						</div>
						<%if(salesOrderDetail.getTaxExclusiveAmount() != itemTotal){%>
						<div class='row detail' >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '></div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '>Tax Exclusive Amount</div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap'><%=currencyName%> <%=nFormat.format(salesOrderDetail.getTaxExclusiveAmount()) %></div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'></div>
						</div>
						<%}%>
						<div class='row detail' >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '><%if(inventoryType.getSubcategory() == 5){%><label>Quantity:</label><%=salesOrderDetail.getQuantity()%><%}%></div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '>Discount <%=salesOrderDetail.getDiscountPercent() %>%</div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap'><%=currencyName%> <%=nFormat.format(percentageDiscount) %></div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'></div>
						</div>
						<div class='row detail' >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '></div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '>Discount Flat </div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap  '><%=currencyName%> <%=nFormat.format(salesOrderDetail.getDiscountFlat()) %> </div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'></div>
						</div>
						<div class='row detail' >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '></div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap  '>Discount Total </div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap  '><%=currencyName%> <%=nFormat.format(discountItemTotal) %> </div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'></div>
						</div>
						<div class='row detail' >
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap '></div>
							<div class='col-lg-4 col-md-4 col-xs-4 nowrap '><%=salesOrderDetail.getTaxPercent() %> % Tax</label></div>
							<div class='col-lg-3 col-md-3 col-xs-3 nowrap'> <%=currencyName%><%=nFormat.format(taxTotal) %></div>
							<div class='col-lg-1 col-md-1 col-xs-1 nowrap'></div>
						</div>
				    </div>
				<%}%>
		</div>
		<div  class="panel-footer">
			<%if(orderDetailList.size()==0){%>
			    <div class="row nowrap ">
					<div class="col-lg-12 col-md-12 col-xs-12 nowrap">
						<label style="margin-top: 6px;"> &nbsp;</label>
					</div>
				</div>
			<%}else{%>
				<div class="row nowrap ">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<label style="margin-top: 6px;" class="selectpaymentdiv">Total : <span id="carttotal"><%=currencyName%><%=nFormat.format(orderTotal) %></span></label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<button class="placeorderbtn selectpaymentdiv" id="selectpaymentbtn" onclick="return goToPayment();"><span>Continue</span></button>
					</div>
					
				</div>    
		    <%}%>
				
		</div>
	</div>	
	
	<div class="panel makePayment">
		<div  class="panel-title">
			Make Payment
		</div>
		<div  class="panel-body" >
				<div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<label>Total :</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
						<span><%=currencyName%><%=nFormat.format(orderTotal) %></span>
					</div>
				</div>
                            <div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<label>Remaining Amount:</label>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
						<div><%=currencyName%><span id="remainingAmount">0</span></div>
					</div>
				</div>

			
				<hr>
				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><label>Payment Options</label> </div>
				</div>	
				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCash" name="paymentMethodCash" value="0" checked> Cash</span> </div>
                                    <div id='PaymentsCash'>
					<div class="row ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Amount Paid:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<span><%=currencyName%></span><input class="textbox number" style="width: 80%;" type="text" name="CashGiven" id="CashGiven" value="<%=nFormat.format(orderTotal) %>">
									<input class="textbox"  type="hidden" name="CashReturn" id="CashReturn" value="0">
									<input class="textbox"  type="hidden" name="total" id="total" value="<%=orderTotal %>">
							
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Change Return:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<div  id="return"><div id="amt"><%=currencyName%>0</div></div>
						</div>
					</div>
				    </div>   
				</div>
                             <hr> 
				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCheque" name="paymentMethodCheque" value="4"> Cheque </span> </div>
                                   <div id='PaymentsCheque'>
					<div class="row ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Amount Paid:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<span><%=currencyName%></span><input class="textbox number" style="width: 80%;" type="text" name="ChequeAmount" id="ChequeAmount" value="0">
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Cheque Number:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<div  id="ChequeNumberDiv"><input class="textbox number" style="width: 80%;margin-left: 8px;" type="text" name="ChequeNumber" id="ChequeNumber"></div>
						</div>
					</div>
				    </div>   
   
				</div>
                             <hr> 
				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodCredit" name="paymentMethodCredit" value="1"> Credit Card </span> </div>
                                   <div id='PaymentsCredit'>
					<div class="row ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Amount Paid:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<span><%=currencyName%></span><input class="textbox number" style="width: 80%;" type="text" name="CreditAmount" id="CreditAmount" value="0">
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Card Number (last 4 digits):
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<div  id="CreditNumberDiv"><input class="textbox number" style="width: 80%;margin-left: 8px;" type="text" name="CreditNumber" id="CreditNumber"></div>
						</div>
					</div>
				    </div>   

				</div>
                             <hr> 

				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><span class="paymentMethod-radio"><input type="checkbox" id="paymentMethodDebit" name="paymentMethodDebit" value="2"> Debit Card </span> </div>
                                         <div id='PaymentsDebit'>
					<div class="row ">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Amount Paid:
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<span><%=currencyName%></span><input class="textbox number" style="width: 80%;" type="text" name="DebitAmount" id="DebitAmount" value="0">
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap text-right">
							Card Number (last 4 digits):
						</div>
						<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
							<div  id="DebitNumberDiv"><input class="textbox number" style="width: 80%;margin-left: 8px;" type="text" name="DebitNumber" id="DebitNumber"></div>
						</div>
					</div>
				    </div> 
				</div>
				<hr>

				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap'><label>Customer Detail</label> </div>
				</div>
				<hr>
				<div class='row'>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap text-right'>Customer Name</div>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap'><input class="textbox" type="text" name="customerName" id="customerName"> </div>
				</div>
				<div class='row'><div class='col-lg-12 col-md-12 col-xs-12 nowrap'></div></div>
				<div class='row'>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap text-right'>Mobile Number / MSISDN</div>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap'>						
						<%		
						for (SalesOrderDetail salesOrderDetail : orderDetailList) {
							String inventoriesType = salesOrderDetail.getInventoryTypeName() ;
							isMandatory = mandatoryInventoryList.contains(inventoriesType);
							if(isMandatory){
								break;
							}
						}%>
						<input class="hidden" id="isMSISDNMandatory" value="<%=isMandatory%>"></input>
						<input class="textbox <%= isMandatory ? "required" : "" %>" type="text" name="mobileNo" id="mobileNo"></div>
				</div>	
				<div class='row'>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap text-right'>Remark</div>
					<div class='col-lg-6 col-md-6 col-xs-6 nowrap'><textarea name="remark" id="remark"></textarea></div>
				</div>
				<div class='row'>
					<div class='col-lg-12 col-md-12 col-xs-12 nowrap' id="response"></div>
				</div>
		</div>
		<div  class="panel-footer">
				<div class="row nowrap ">
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<button class="placeorderbtn" onclick="return goBackToCart();"><span>< Back</span></button>
					</div>
					<div class="col-lg-6 col-md-6 col-xs-6 nowrap">
						<button class="placeorderbtn" id="makepaymentbtn" onclick="return placeOrder();"><span>Make Payment</span></button>
					</div>
				</div>
		</div>
	</div>	
</div>