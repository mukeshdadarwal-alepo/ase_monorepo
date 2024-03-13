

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
    var serviceHtml='<table class="taglib-search-iterator" width="100%" style="white-space: nowrap;">'+
    '<tr><td width="25%" style="width:25%">&nbsp;</td>'+
    '<td width="25%" style="padding-left: 8px;width=25%"><label>Plan</label></td>'+
    '<td width="25%" style="width:25%"><span class="productName">'+$('#productName').val()+'</span></td>'+
    '<td width="25%" style="width:25%">&nbsp;</td></tr>';

    $('#service-renderer [type=radio]').each(function(){
        if($(this).is(":checked")){
            //console.log('Selected Service Option ',$(this).attr('optionname'));
            var serviceName=$(this).attr('optionname').split('@')[0];
            var optionName=$(this).attr('optionname').split('@')[1];
            serviceHtml+='<tr><td colspan="4"><hr></td></tr><tr style="border-bottom: 1px solid #aaa;">'+
                            '<td><label>Service</label></td>'+
                            '<td>'+serviceName+'</td>'+
                            '<td><label>Option</label></td>'+
                            '<td>'+optionName+'</td>'+
                            '</tr>';
            var optionElementName=$(this).attr('name');
            
            $('#service-renderer [name=parameterName_'+optionElementName+']').each(function(){
                
                //console.log('parameterName name',$(this).val() , ' displayType : ',$(this).attr('displayType'));
                if($(this).attr('displayType')!=4){
                    serviceHtml+='<tr><td>&nbsp;</td>'+
                                    '<td style="text-align:right;">'+$(this).val()+' </td>'+
                                    '<td>'+$('[name=parameterValue_'+optionElementName+'_'+$(this).val()+']').val() +'</td>'+
                                    '<td>&nbsp;</td></tr>';
                }
            });
        }
    });
    serviceHtml +="<tr><td colspan='4'><hr></td></tr></table>";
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
            $('#releaseId').find('.toolbar').append($("<div class='processingdiv'>" + '<span class="processing">&nbsp;</span>' + "</div>"));
        }
    });

    // Leave step event is used for validating the forms
    $("#smartwizard").on("leaveStep", function (e, anchorObject, currentStepIdx, nextStepIdx, stepDirection) {
		// Validate only on forward movement
         console.log(" leaveStep stepDirection : ",stepDirection);
         console.log(" currentStepIdx : ",currentStepIdx);
         console.log(" nextStepIdx : ",nextStepIdx);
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
                    console.log(" serviceSelected : ",serviceSelected);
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
		$("#prev-btn").removeClass('disabled').prop('disabled', false);
        $("#next-btn").removeClass('disabled').prop('disabled', false);
        console.log("stepPosition : ",stepPosition);
        console.log("stepDirection : ",stepDirection);
        if (stepPosition === 'first') {
            $("#prev-btn").addClass('disabled').prop('disabled', true);
        } else if (stepPosition === 'last') {
            $("#next-btn").addClass('disabled').prop('disabled', true);
        } else {
            $("#prev-btn").removeClass('disabled').prop('disabled', false);
            $("#next-btn").removeClass('disabled').prop('disabled', false);
        }

        // Get step info from Smart Wizard
        let stepInfo = $('#smartwizard').smartWizard("getStepInfo");
        $("#sw-current-step").text(stepInfo.currentStep + 1);
        $("#sw-total-step").text(stepInfo.totalSteps);
        console.log("stepInfo : ",stepInfo);
        console.log("stepIndex : ",stepIndex);
        if (stepIndex >= 0) {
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
            extraHtml: `<button class="btn btn-primary" type="submit" id="btnFinish" disabled onclick="onConfirm()" >Register</button>
							<button type="button" class="btn btn-outline-primary" id="buttonCancel" onclick="onCancel()">Cancel</button>`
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

});
