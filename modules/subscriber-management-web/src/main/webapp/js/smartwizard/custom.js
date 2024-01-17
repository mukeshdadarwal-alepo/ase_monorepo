function onCancel() {
    // Reset wizard
    $('#smartwizard').smartWizard("reset");

    // Reset form
    document.getElementById("releaseId").reset();
    $('#smartwizard').smartWizard("goToStep", 1);
}

function onRefresh(){
    if (performance.navigation.type === 1) {
        $('#smartwizard').smartWizard("goToStep", 0);
    }
}

function onConfirm() {
    let form = document.getElementById('form-5');
    if (form) {
        var isValid = $('#form-5').valid();
        if (!isValid) {
            //form.classList.add('was-validated');
            $('#smartwizard').smartWizard("setState", [4], 'error');
            $("#smartwizard").smartWizard('fixHeight');
            return false;
        }

        $('#smartwizard').smartWizard("unsetState", [4], 'error');
    }
}

function showConfirm() {
    var nameSpaceExtract = "_addcustomerwizard_WAR_subscribermanagement_";
    var date = $('[name=' + nameSpaceExtract + 'dateOfBirth1]').val();
    if (date != "") {
        date = Date.parse(date);
        date = toOnlyDateFormat(date);
    }
    var zip = $('[name=' + nameSpaceExtract + 'zip]').val();
    var city = $('[name=' + nameSpaceExtract + 'city]').val();
    if (zip != "" && city != "") {
        $(".cityzip").html(city + "-" + zip);
    } else {
        $(".cityzip").html(city + " " + zip);
    }

    $('.firstName').html($('[name=' + nameSpaceExtract + 'firstName]').val());
    $('.middleName').html($('[name=' + nameSpaceExtract + 'middleName]').val());
    $('.lastName').html($('[name=' + nameSpaceExtract + 'lastName]').val());
    $('.salutation').html($('[name=' + nameSpaceExtract + 'salutation]').val());
    $('.address1').html($('[name=' + nameSpaceExtract + 'address1]').val());
    $('.address2').html($('[name=' + nameSpaceExtract + 'address2]').val());

    $('.companyName').html($('[name=' + nameSpaceExtract + 'company]').val());
    $('.dateOfBirth').html(date);
    $('.service').html($('[name=' + nameSpaceExtract + 'service]').val());
    $('.option').html($('[name=' + nameSpaceExtract + 'option]').val());
    $('.Parameter').html($('[name=' + nameSpaceExtract + 'Parameter]').val());

    if ($('[name=' + nameSpaceExtract + 'enableSelfCare]').val() == 'true') {
        $('.enableSelfCare').html('<i class="fa-regular fa-circle-check"></i>');
    } else {
        $('.enableSelfCare').html('<i class="fa-regular fa-circle-xmark"></i>');
    }

    $('.isMBR').html($('[name=' + nameSpaceExtract + 'isMBR] option:selected').html());
    if ($('[name=' + nameSpaceExtract + 'isMBR] option:selected').val() == 2) {

        $('.mbrUserIndexlabel').css("display", "block");
        $('.mbrUserIndex').css("display", "block");
        $('.mbrUserIndex').html($('#name').val());
    } else {
        $('.mbrUserIndexlabel').css("display", "none");
        $('.mbrUserIndex').css("display", "none");
        $('.mbrUserIndex').html();
    }

    var textToAppend = "";
    var selMulti = $('[name=' + nameSpaceExtract + 'discountPolicyIndex_Check]').each(function () {
        if ($(this).parent().attr("class") == 'checked') {
            textToAppend += (textToAppend == "") ? "" : ",";
            textToAppend += $(this).attr("optionval");
        }
    });
    $(".discountPolicyIndex").html(textToAppend);
    $('.preferredCurrency').html($('[name=' + nameSpaceExtract + 'preferredCurrency]').val());
    $('.paymentMethod').html($('[name=' + nameSpaceExtract + 'paymentMethod] option:selected').html());
    $('.confirmpassword').html($('[name=confirmPassword]').val());
    $('.gracePeriodDays').html($('[name=' + nameSpaceExtract + 'gracePeriodDays]').val());
    $('.language').html($('[name=' + nameSpaceExtract + 'language]').val());
    $('.referredByUser').html($('[name=' + nameSpaceExtract + 'referredByUserId]').val());

    if ($('#country').val() != 0) {
        $('.country').html($('#country option:selected').html());
        if ($('#state').val() != 0) {
            $('.state').html($('#state option:selected').html());
        }
    }
    $('.userCategory').html($('[name=' + nameSpaceExtract + 'userCategory] option:selected').html());
    $('.mobile').html($('[name=' + nameSpaceExtract + 'mobile]').val());
    $('.phoneHome').html($('[name=' + nameSpaceExtract + 'phoneHome]').val());
    $('.email').html($('[name=' + nameSpaceExtract + 'email]').val());
    $('.phoneWork').html($('[name=' + nameSpaceExtract + 'phoneWork]').val());
    $('.userId').html($('[name=' + nameSpaceExtract + 'subscriberId]').val());
    $('.userIdentificationNo').html($('[name=' + nameSpaceExtract + 'userIdentificationNo]').val());
    $('.password').html($('[name=password]').val());
    $('.productName').html($('[name=' + nameSpaceExtract + 'productName] option:selected').html());
    var customFieldsHtml = '<alepo-core:div class="col-md-6 content-tab"><alepo-core:div  class="card addcustomercard"><div class="alepo-card-header generic-text-color card-header card-header-padding bg-white border-bottom card-border-color"><label>Additional Details</label></div><div class="alepo-card-body card-body card-border-color">';
    $("[name^='CUSTOMINFO']","#step-4").each(function () {
        if ($.trim($(this).val()) != "") {
            console.log("$(this).val() : " + $(this).val());
            $("#customInfo").css("display", "block");
            customFieldsHtml += '<alepo-core:div class="row px-4"><alepo-core:div class="col-md-6 pb-2"><label>' + ($(this).parent().prev().html()) + '</label></alepo-core:div><alepo-core:div class="col-md-6" >' + $(this).val() + '</alepo-core:div></alepo-core:div>';
        }
    });
    customFieldsHtml += '</div></alepo-core:div></alepo-core:div>';

    $("#customInfo").html(customFieldsHtml);

    var serviceHtml = '<div class="taglib-search-iterator">';
    $("#service-renderer [name=services]").each(function () {
        if ($(this).is(":checked")) {
            var serviceName = $(this).attr('optionval').split('>');
            serviceHtml += '<alepo-core:div class="row px-4"><alepo-core:div class="col-md-6 pb-2"><label>Service:</label></alepo-core:div><alepo-core:div class="col-md-6" ><label>' + serviceName[0] + '</label></alepo-core:div></alepo-core:div>';
            var serviceIndex = $(this).val();
            $("#service-renderer [name=serviceOptionIndex" + serviceIndex + "]").each(function () {
                if ($(this).is(":checked")) {

                    var optionIndex = $(this).val().split('-');
                    var optionName = $(this).attr('optionval').split('-');
                    serviceHtml += '<alepo-core:div class="row px-4"><alepo-core:div class="col-md-6 pb-2"><label>Option:</label></alepo-core:div><alepo-core:div class="col-md-6" >' + optionName[1] + '</alepo-core:div></alepo-core:div>';
                    if (typeof $("#service-renderer [name=parameterName_" + serviceIndex + "]").val() != "undefined") {
                        $("#service-renderer [name=parameterName_" + serviceIndex + "]").each(function () {
                            var parameterName = $(this).val();
                            var parameterValue = $('[name=parameterValue_' + serviceIndex + parameterName + ']').val();
                            var parameterAttr = $('[name=parameterValue_' + serviceIndex + parameterName + ']').css("display");
                            if (parameterAttr != "none") {
                                serviceHtml += '<alepo-core:div class="row px-4"><alepo-core:div class="col-md-6 pb-2"><label>' + parameterName + '</label></alepo-core:div><alepo-core:div class="col-md-6" >' + parameterValue + '</alepo-core:div></alepo-core:div>';
                            }
                        });
                    } else {
                        $("#service-renderer [name=parameterName_" + optionIndex[0] + "]").each(function () {
                            var parameterName = $(this).val();
                            var parameterValue = $('[name=parameterValue_' + optionIndex[0] + parameterName + ']').val();
                            var parameterAttr = $('[name=parameterValue_' + optionIndex[0] + parameterName + ']').css("display");
                            if (parameterAttr != "none") {
                                serviceHtml += '<alepo-core:div class="row px-4"><alepo-core:div class="col-md-6 pb-2"><label>' + parameterName + '</label></alepo-core:div><alepo-core:div class="col-md-6" >' + parameterValue + '</alepo-core:div></alepo-core:div>';
                            }
                        });
                    }
                }

            });
        }
    });

    serviceHtml += "</div>";
    $("#serviceview").html(serviceHtml);
    setTimeout(function () {
        $('#smartwizard').smartWizard("fixHeight");
    }, 200);
}

$(document).ready(function () {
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

        if (stepDirection == 'forward') {
            //	
            let form = document.getElementById('releaseId');
            if (form) {
                var isValid = $('#releaseId').valid();
                if (!isValid) {
                    //form.classList.add('was-validated');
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

        if (stepIndex >= 2) {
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
							<button class="btn btn-outline-primary" id="btnCancel" onclick="onCancel()">Cancel</button>`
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
