var previousrequest;
$(document).ready(function() {
    $("#subscriptionTypeSelect").chosen({
    		width : "92%"
    });
	$("#productName").change(function() {
		$('.productDescription').html('');
		var productName=$("#productName").val();
			getPlanContractList($("#productName").val());
			$('.description-div').removeClass('d-none');
			callServiceList();
	});
	$("#subscriptionTypeSelect").change(function() {
	    $('.description-div').removeClass('d-none');
		callServiceList();
	});
	$("#contractIndex").change(function() {
	    $('.description-div').removeClass('d-none');
		callServiceList();
	});
    $('.cb-value').click(function() {
        if ($('.cb-value').is(':checked')) {
            //console.log('checked');
            callServiceList();
        } else {
            callServiceList();
        }
    });
});

function callServiceList() {
    var productName = $("#productName").val();
    var subscriptionType = '';
    var contractIndex = '';
    var optionalServices = $("#purchaseOptionsKeys").val();
    $('.response').remove();

    if ($('#subscriptionTypeSelect').val() != null && $('#subscriptionTypeSelect').val() != '') {
        subscriptionType = $('#subscriptionTypeSelect').val().join() + ",";
    }
    if ($('#contractIndex').val() != '') {
        contractIndex = $('#contractIndex').val();
    }
    if ($('.cb-value').is(':checked')) {
        optionalServices = '0';
    }

    // Update product description with trimming and popover
    if (productName != "" && productName != undefined) {
        if (planMap && planMap[productName]) {
            var fullDescription = planMap[productName];
            var trimmedDescription = fullDescription.length > 150 ? fullDescription.substr(0, 150) + "..." : fullDescription;

            $('.productDescription').text(trimmedDescription);

            // Remove existing popover
            $('.productDescription').popover('dispose');

            // Add new popover if description is trimmed
            if (fullDescription.length > 150) {
                $('.productDescription').popover({
                    trigger: 'hover',
                    content: fullDescription,
                    placement: 'bottom',
                    container: 'body',
                    template: '<div class="popover" role="tooltip" style="max-width: 500px;"><div class="arrow"></div><h3 class="popover-header"></h3><div class="popover-body"></div></div>'
                });
            }
        } else {
            $('.productDescription').text('Description not available');
            $('.productDescription').popover('dispose');
        }

        $("#avptreepane").html($("#loadingdivcontent").html());

        // call ajax to populate services...
        if (previousrequest != null) {
            previousrequest.abort();
        }
        var renderServiceURL = $('#renderServices').val();
        var renderURL = renderServiceURL + '&product='
                      + encodeURIComponent(productName) + '&subscriptionType='
                      + encodeURIComponent(subscriptionType) + '&optionalServices='
                      + optionalServices + '&contractIndex='
                      + encodeURIComponent(contractIndex);

        $.ajax({
            url: renderURL,
            success: function(data) {
                $("#ServiceViewer").html(data);
            },
            error: function(data) {
                $.ajax({
                    url: renderURL,
                    success: function(data) {
                        $("#ServiceViewer").html(data);
                    },
                    error: function(data) {
                        $("#ServiceViewer").html('');
                        console.log('Something went wrong');
                        $(".crudform").before('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
                    },
                    timeout: 3000
                });
            },
            timeout: 3000
        });
    } else {
        $("#ServiceViewer").html("");
        $('.productDescription').text(''); // Clear description if no product is selected
        $('.productDescription').popover('dispose'); // Remove popover if no product is selected
    }

    $('.tab-content').removeAttr('style');
    $('.tab-content').attr('style', 'height: auto');
}