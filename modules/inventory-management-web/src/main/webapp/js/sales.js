function isPositiveInteger(n) {
    return n >>> 0 === parseFloat(n);
}
function addOrderToCart(inventoryTypeIndex,ele,deviceType,serailNumber,stock,subCategory){
	var quantity=$('#'+inventoryTypeIndex+'_qty').val();
	var cost=$('#'+inventoryTypeIndex+'_cost').val();
	var name=$('#'+inventoryTypeIndex+'_name').val();
	var orderIndex=$("#orderIndex").val();
	var downloading;
	$('.error1').remove();
	//
	if(quantity=='' || quantity == null ){
		quantity='';
		return false;
	}
	else if(isNaN(quantity) || !isPositiveInteger(quantity))
	{
		$('#'+inventoryTypeIndex+'_qty').after('<p class="error1">Enter only digits</p>')
		return false;
	}
	if(subCategory!=5 && (parseInt(quantity, 10) > parseInt(stock, 10)))
	{
		$('#'+inventoryTypeIndex+'_qty').after('<p class="error1">Entered value is higher than stock</p>')
		return false;
	}
	//
	$.ajax({
		type: "POST",
		url: addOrderToCartURL,
		dataType: 'json',
		data: {'inventoryTypeIndex':inventoryTypeIndex, 'quantity' : quantity,'cost' : cost,'orderIndex':orderIndex,'name':name,'deviceType':deviceType,'serailNumber':serailNumber},
		beforeSend: function()
		{
		
			downloading = $(ele).html();
			//$('#responselabel').remove();
			//$(ele).html('<span class="processing">&nbsp;</span>');
		},
		success: function(data)
		{
			console.log('success',data);
			if(data.statusCode == 0 && data.additional && data.additional.orderIndex){
				orderIndex=data.additional.orderIndex;
				$('#orderIndex').val(orderIndex);
				fillCartDetailsForm(orderIndex);
			}else{
				console.log('Error ');
				//$('#cartDetails').before('<label id="responselabel"  class="error1">'+data.statusText+'</label>');
				showErrorAlert('#inventory-sales-fm', data.statusText);
			}
			$('#searchresult').html('');
			$(ele).html(downloading);
		},
		error: function(data)
		{
			$(ele).html(downloading);
		}
	});
	return false;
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
			showErrorAlert('#inventory-sales-fm', 'Error occurred!');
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
			//$('#responselabel').remove();
			$(ele).html('<span class="processing">&nbsp;</span>');
		},
		success: function(data)
		{
			if(data.statusCode==0){
				//$('#response').append('<label id="responselabel"  class="success1">'+data.statusText+'</label>');
				showSuccessAlert('#inventory-sales-fm', data.statusText);
				$('#orderIndex').val(0);
				$('#makepaymentbtn').css('disabled','disabled');
				openPopup(data.additional.downloadFilePath);
				$('#dispatchOrderIndex1').val(data.additional.index);
				//downloadReciept(data.additional.downloadFilePath);
				fillCartDetailsForm(0);
			}else{
				//$('#response').append('<label id="responselabel" class="error1">'+data.statusText+'</label>');
				showErrorAlert('#inventory-sales-fm', data.statusText);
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
	
	//$('#responselabel').remove();
	$(".cart").slideUp("slow", function() { $(this).css('display','none') });
	$(".makePayment").slideUp("slow", function() { $(this).css('display','block') });
	return false;
}

function goBackToCart(){
	$('.error1').remove();
	//$('#responselabel').remove();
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
				//$('#responselabel').remove();
				$(ele).html('<span class="processing">&nbsp;</span>');
			},
			success: function(data)
			{
				console.log('success',data);
				if(data.statusCode == 0){
					downloadRecieptForReturn(data.additional.index);
					location.reload();
				}else{
					//$('#returnCart').before('<label id="responselabel"  class="error1">'+data.statusText+'</label>');
					showErrorAlert('#inventory-sales-fm', data.statusText);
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