<%@ include file="../init.jsp"%>

<%
	actionURL.setParameter("struts_action","/ase/quickPayment");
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
				$('#billsSelect')
				.find('option')
				.remove()
				.end()
				.append('<option value="0">None</option>')
				.val('0')
			;
				$('.response').remove();				
				if($('#quickUserSearch').valid()){					
					actionHTML = $('#quickUserSearch').find('.actions').html();
					$('#quickUserSearch').find('.actions').html('<span class="processing">&nbsp;</span>');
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
					$('#quickUserSearch').find('.actions').html(msgString);		            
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
<fieldset>
<form id="quickUserSearch" name="<portlet:namespace/>fm" action="<%=actionURL %>" method="POST">
	<div class="actions">
	</div>
	<table width="100%">	
		<tr>
			<td style="background:#efefef;padding:10px">
			<table class="taglib-search-iterator">
			<alepo-core:tr>
				<alepo-core:td width="20%"><label><alepo-core:message key="USERID" /></label></alepo-core:td>
				<alepo-core:td width="80%"><input type="text" style="width: 150px;" class="subscriberId" name="subscriberId" value=""/></alepo-core:td>		
			</alepo-core:tr>			
			<alepo-core:tr>		
				<alepo-core:td width="20%"><label><alepo-core:message key="MSISDN" /></label></alepo-core:td>
				<alepo-core:td width="80%"><input type="text" style="width: 150px;" name="identifier" class="serviceIdentifier" /></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>		
				<alepo-core:td width="20%"><label><alepo-core:message key="ALTERNATE_MOBILE_NUMBER" /></label></alepo-core:td>
				<alepo-core:td width="80%"><input type="text" style="width: 150px;" name="mobile" class="mobile" /> 
				</alepo-core:td>
			</alepo-core:tr>
			</table>
			<br/><hr/><br>
			<div>
				<input type="submit" value="Search" class="search-button" onClick="$('.search-button').hide();"/>
				<input type="reset" class="reset-button" onclick="onfailureExecute();$('.response').remove();" value="<alepo-core:message key="RESET"/>" />
			</div>
			</td>			
		</tr>	
	</table>
	
</form>	


	<jsp:include page="postQuickpayment.jsp"></jsp:include>
</fieldset>

	
