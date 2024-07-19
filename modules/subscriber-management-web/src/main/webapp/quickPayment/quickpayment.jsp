<%@ include file="../init.jsp"%>

<%
	
	actionURL.setParameter("CMD","getOutstandingInvoicesOfSubscriber");	
%>
<script type="text/javascript">
var billsArray = {};
jQuery(document).ready(function() {			
		$(".amount").hide();		
		var actionHTML;	
		$('#quickUserSearch').ajaxForm({				
			dataType: 'json',
			beforeSubmit: function(){
				$('#billsSelect').find('option').remove().end().append('<option value="0">None</option>').val('0');
				$('.response').remove();				
				if($('#quickUserSearch').valid()){					
					actionHTML = $('#quickUserSearch').find('.actions').html();
					$('#quickUserSearch').find('.actions').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
					return true;					
				}				
				return false;			
			},
			success:    function(data) {				
		    	if(data.statusCode == 0)
		    	{
					$('.save-button').show();	
					$(".search-button").hide();
					$(".reset-button").hide();
					var dataObject = JSON.parse(data.additional.additionalAttributes);					
					$('.processing').removeClass('processing');
					var msgString='<span class="response portlet-msg-success"> ';					
					showMakePaymentForm(dataObject);					
					$('.response').fadeOut(10000);
				}else{
					$('.search-button').show();
					$(".reset-button").show();
					$('.processing').removeClass('processing');
					var msgString='<span class="response portlet-msg-error"> '+ data.statusText;
					showErrorAlert('quickUserSearch',data.statusText);
				}
			}
		});	
});	
		
function showMakePaymentForm(dataObject){
	billsArray = JSON.parse(dataObject.jsonBillstList);		
	if(billsArray != ''){
		$.each(billsArray, function(index, value) { 		
			var data = billsArray[index];			
			$('#billsSelect').append( new Option(data._billIndex,data._total) );
		});
	}else{
		$(".manualPayment").show();
		$(".payment").hide();
	}	
	$(".subscriberDetails").show();
	$("[name='userId']").val(dataObject.userId);
	$(".subscriberId").val(dataObject.userId);
	$(".mobile").val(dataObject.mobile);	
	$(".serviceIdentifier").val(dataObject.subscriptionIdentifiers);	
	$("[name='userName']").val(dataObject.name);	
	$("#userName").html(dataObject.name);		
	$("#outStandingBalance").html(dataObject.balance);
	$("[name='subscriberIndex']").val(dataObject.userIndex);
	$("[name='outStandingBalance']").val(dataObject.balance);	
}

function appendPayment(){
	if($('#billsSelect').val() == 0){
		$(".manualPayment").val("");
		$(".manualPayment").show();
		$(".manualPayment").addClass("required");
		$(".amount").hide();
		$("#transactionType").show();
		$("#transType").html("");
		$(".invoiceNumber").val('');
	}else{
		$("#transactionType").hide();
		$("#transType").html("Credit");
		$(".manualPayment").val("");
		$(".manualPayment").removeClass("required");
		$(".manualPayment").hide();
		$(".amount").show();
		$(".amount").val($('#billsSelect').val());	
		$("#invoiceAmount").val($('#billsSelect').val());	
		$(".invoiceNumber").val($( "#billsSelect option:selected" ).text());
	}
	
}

function onfailureExecute(){
	$("#quickUserSearch").show();
	$('.reset-button').show();
	$('.processing').removeClass('processing');	
	$("#postquickPayment")[0].reset();
	$("#quickUserSearch")[0].reset();
	$('.save-button').hide();
	$('#billsSelect')
		.find('option')
		.remove()
		.end()
		.append('<option value="0">None</option>')
		.val('0')
	;
	$(".subscriberDetails").hide();		
	$(".search-button").show();		
}
</script>

<div class="card">
    <form id="quickUserSearch" name="<portlet:namespace/>fm" class="crudform" action="<%=actionURL %>" method="POST">
	   	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="SEARCH"/></h4>
	    <div class="alepo-card-body">
				<div class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-4 pb-2">
					<alepo-core:div class="row"><label><alepo-core:message key="USERID" /></label></alepo-core:div>
					<alepo-core:div class="row"><input type="text" class="subscriberId" name="subscriberId" value=""/></alepo-core:div>		
				</alepo-core:div>			
				<alepo-core:div class="col-md-4 pb-2">		
					<alepo-core:div class="row"><label><alepo-core:message key="MSISDN" /></label></alepo-core:div>
					<alepo-core:div class="row"><input type="text" name="identifier" class="serviceIdentifier" /></alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-4 pb-2">		
					<alepo-core:div class="row"><label><alepo-core:message key="ALTERNATE_MOBILE_NUMBER" /></label></alepo-core:div>
					<alepo-core:div class="row"><input type="text" name="mobile" class="mobile" /> 
					</alepo-core:div>
				</alepo-core:div>
				</div>
		</div>	
		<div class="alepo-card-footer p-3 mx-2">
			<button type="submit" class="search-button" onclick="$('.search-button').hide();"><i class="fa-solid fa-magnifying--glass btn-icon"></i> <alepo-core:message key='SEARCH'/></button>
            <button type="reset" class="reset-button" onclick="onfailureExecute();$('.response').remove();"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key='RESET'/></button>
		</div>
       
    </form>
    
</div>	

<jsp:include page="postQuickpayment.jsp"></jsp:include>



	