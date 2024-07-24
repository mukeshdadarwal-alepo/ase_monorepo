

function onRefresh(){
    if (performance.navigation.type === 1) {
        $('#smartwizard').smartWizard("goToStep", 0);
    }
}

function onConfirm() {
    let form = document.getElementById('form-2');
    if (form) {
        var isValid = $('#form-2').valid();
        if (!isValid) {
            //form.classList.add('was-validated');
            $('#smartwizard').smartWizard("setState", [2], 'error');
            $("#smartwizard").smartWizard('fixHeight');
            return false;
        }

        $('#smartwizard').smartWizard("unsetState", [2], 'error');
    }
}

function getPlanContractList(planName){

	if (planName != ""){
		var postData = {
				"CMD": "getPlanContractList",
				"planName":planName
		};
		processAjaxPostRequest(postRequest, postData, function(err,data){
			if(err){
				alert('Failed to get contract list, please try again');
				return;
			}
			$('#contractIndex').html('<option value="">None</option>');
			if(data.statusCode==0 && data.additional && data.additional.rowMap){
				var rowMap = data.additional.rowMap;
				for(var i=0;i<rowMap.length;i++){
					$('#contractIndex').append('<option value='+rowMap[i].contractIndex+'>'+rowMap[i].contractname+'</option>');
				}
			}
		});
	}
}

function showConfirm() {
    var planName = $('#productName').val();
    var serviceHtml = `
    <div class="card bg-card-shadow">
        <h4 class="alepo-card-header generic-text-color card-header card-header-padding border-bottom card-border-color">Plan: ${planName}</h4>
        <div class="alepo-card-body card-body card-border-color">`;

    $('#service-renderer [type=radio]').each(function(){
        if($(this).is(":checked")){
            var serviceName = $(this).attr('optionname').split('@')[0];
            var optionName = $(this).attr('optionname').split('@')[1];
            serviceHtml += `
            <div class="row mb-3 bg-thead bdr-rad py-2">
                <div class="col-md-3"><strong>Service:</strong></div>
                <div class="col-md-3">${serviceName}</div>
                <div class="col-md-3"><strong>Option:</strong></div>
                <div class="col-md-3">${optionName}</div>
            </div>`;

            var optionElementName = $(this).attr('name');

            serviceHtml += '<div class="row">';
            var parameterCount = 0;

            $('#service-renderer [name=parameterName_'+optionElementName+']').each(function(){
                if($(this).attr('displayType') != 4){
                    if (parameterCount % 3 == 0 && parameterCount != 0) {
                        serviceHtml += '</div><div class="row">';
                    }
                    serviceHtml += `
                    <div class="col-md-4 mb-2">
                        <strong>${$(this).val()}:</strong>
                        ${$('[name=parameterValue_'+optionElementName+'_'+$(this).val()+']').val()}
                    </div>`;
                    parameterCount++;
                }
            });

            serviceHtml += '</div>';
        }
    });

    serviceHtml += `
        </div>
    </div>`;

    $("#serviceview").html(serviceHtml);
    setTimeout(function () {
        $('#smartwizard').smartWizard("fixHeight");
    }, 200);
}

$(document).ready(function () {
    $("#subscriptionTypeSelect").chosen({
        		width : "92%"
    });
    $("#subscriptionTypeSelect").change(function() {
    		callServiceList();
    });
    //Adding validation for all form 
    $('#releaseId').validate();
    var totalSteps = $('#smartwizard').smartWizard('getTotalSteps');
    $(".buttonFinish").click(function () {
        if (validator.valid()) {
            $("a", $('#releaseId').find('.toolbar')).hide();
            $('#releaseId').find('.toolbar').append($("<div class='processingdiv'>" + '<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>' + "</div>"));
        }
    });

    // Leave step event is used for validating the forms
    $("#smartwizard").on("leaveStep", function (e, anchorObject, currentStepIdx, nextStepIdx, stepDirection) {
		// Validate only on forward movement
        if (stepDirection == 'forward') {
            //	
            let form = document.getElementById('releaseId');
            if (form) {
                var isValid = true;
                if (currentStepIdx == '1') {
                	isValid = $('#releaseId').valid();
                    var serviceSelected = false;
                    var count = 0;

                    var serviceSelected = $('#form-2').find('input[type=checkbox]:visible:checked').length > 0;
                    if ($('#form-2').find('input[type=checkbox]:visible').length > 0 && !serviceSelected) {
                        isValid = false;
                    }
                }else{
                	isValid = $('#releaseId').valid();
                }
                
                
                if (!isValid) {
                    $('#smartwizard').smartWizard("setState", [currentStepIdx], 'error');
                    $("#smartwizard").smartWizard('fixHeight');
                    return false;
                }
                $('#smartwizard').smartWizard("unsetState", [currentStepIdx], 'error');
            }
        }
    });

    // Step show event
    $("#smartwizard").on("showStep", function (e, anchorObject, stepIndex, stepDirection, stepPosition) {
	        $(".sw-btn-prev").removeClass('d-none');
            $(".sw-btn-next").removeClass('d-none');
        if (stepPosition === 'first') {
            $(".sw-btn-prev").addClass('d-none');
        } else if (stepPosition === 'last') {
            $(".sw-btn-next").addClass('d-none');
        } else {
           $(".sw-btn-prev").removeClass('d-none');
           $(".sw-btn-next").removeClass('d-none');
        }

        // Get step info from Smart Wizard
        let stepInfo = $('#smartwizard').smartWizard("getStepInfo");
        $("#sw-current-step").text(stepInfo.currentStep + 1);
        $("#sw-total-step").text(stepInfo.totalSteps);
        if (stepIndex > 1) {
            showConfirm();
            $("#btnFinish").removeClass('disabled').prop('disabled', false);
        } else {
            $("#btnFinish").addClass('disabled').prop('disabled', true);
        }

        // Focus first name
        if (stepIndex == 1) {
            setTimeout(() => {
                $('#first-name').focus();
            }, 0);
        }
    });

    // Smart Wizard
    $('#smartwizard').smartWizard({
        selected: 0,
        // autoAdjustHeight: false,
        theme: 'arrows', // basic, arrows, square, round, dots
        autoAdjustHeight: true,
        transition: {
            animation: 'none'
        },
        toolbar: {
            showNextButton: true, // show/hide a Next button
            showPreviousButton: true, // show/hide a Previous button
            position: 'bottom', // none/ top/ both bottom
            extraHtml: `<button class="btn btn-primary" type="submit" id="btnFinish" disabled onclick="onConfirm()" ><i class="fa-solid fa-cart-shopping btn-icon"></i> Purchase</button>
							<button type="button" class="btn btn-outline-secondary" id="buttonCancel" onclick="onCancel()"><i class="fa-solid fa-xmark btn-outline-icon"></i> Cancel</button>`
        },
        anchor: {
            enableNavigation: true, // Enable/Disable anchor navigation
            enableNavigationAlways: false, // Activates all anchors clickable always
            enableDoneState: true, // Add done state on visited steps
            markPreviousStepsAsDone: true, // When a step selected by url hash, all previous steps are marked done
            unDoneOnBackNavigation: true, // While navigate back, done state will be cleared
            enableDoneStateNavigation: true // Enable/Disable the done state navigation
        },
        keyboard: {
            keyNavigation: false, // Enable/Disable keyboard navigation(left and right keys are used if enabled)
        },
    });
    setTimeout(function() {
        $('#smartwizard').smartWizard("fixHeight");
    }, 300);
});
