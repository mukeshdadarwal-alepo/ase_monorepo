var previousrequest;
$(document).ready(function() {
    $("#subscriptionTypeSelect").chosen({
    		width : "92%"
    });
	$("#productName").change(function() {
		$('.productDescription').html('');
		var productName=$("#productName").val();
			getPlanContractList($("#productName").val());
			callServiceList();
	});
	$("#subscriptionTypeSelect").change(function() {
		callServiceList();
	});
	$("#contractIndex").change(function() {
		callServiceList();
	});

	$('.cb-value').click(function() {
		if ($('.cb-value').is(':checked')) {
			//console.log('checked');
			$('.toggle-btn').addClass('active');
			$('.toggle-text').html('Show All Services');
			callServiceList();
		} else {
			$('.toggle-btn').removeClass('active');
			$('.toggle-text').html('Hide Optional Services');
			callServiceList();
		}
	});
	$('.toggle-text').html('Hide Optional Services');
});

function callServiceList() {
	var productName = $("#productName").val();
	var subscriptionType = '';
	var contractIndex = '';
	var optionalServices = $("#purchaseOptionsKeys").val();
	$('.response').remove();
	if ($('#subscriptionTypeSelect').val() != null && $('#subscriptionTypeSelect').val()!='') {
		subscriptionType = $('#subscriptionTypeSelect').val().join() + ",";
	}
	if ($('#contractIndex').val() != '') {
		contractIndex = $('#contractIndex').val();
	}
	if ($('.cb-value').is(':checked')) {
		optionalServices = '0';
	}
	if (productName != "" && productName != undefined) {
		$('.productDescription').html(planMap[productName]);
		$.blockUI({
			message : "<h2><img src='/o/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>"
		});
		$("#avptreepane").html($("#loadingdivcontent").html());
		// call ajax to populate services...
		if (previousrequest != null) {
			previousrequest.abort();
		}
		var renderServiceURL=$('#renderServices').val();
		var renderURL=renderServiceURL+'&product='
						+ encodeURIComponent(productName) + '&subscriptionType='
						+ encodeURIComponent(subscriptionType) + '&optionalServices='
						+ optionalServices + '&contractIndex='
						+ encodeURIComponent(contractIndex);
		$.ajax({
		   url: renderURL,
		   success: function(data){
			   $("#ServiceViewer").html(data);
				$.unblockUI();
		   },
		   error: function(data){
			   $.ajax({
				   url: renderURL,
				   success: function(data){
					   $("#ServiceViewer").html(data);
						$.unblockUI();
				   },
				   error: function(data){
					   
					   $("#ServiceViewer").html('');
					   console.log('Something went wrong');
					   $(".crudform").before('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
						$.unblockUI();
				   },
				   timeout: 3000
				});
		   },
		   timeout: 3000
		});
		
	} else {
		$("#ServiceViewer").html("");
	}
		$('.tab-content').removeAttr('style');
        $('.tab-content').attr('style', 'height: auto');
}