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

function resetTagsComponent() {
    // Get the tags container
    var tagsContainer = document.querySelector('#myTags');
    if (tagsContainer) {
        // Clear the tags list
        var tagsList = tagsContainer.querySelector('ul');
        if (tagsList) {
            tagsList.innerHTML = '';
        }

        // Reset the hidden input value
        document.getElementById('tags').value = '';

        // Recreate the tags component
        if (typeof availableGlobalTagsArray !== 'undefined') {
            new Tags('#myTags', [], availableGlobalTagsArray, 'tags');
        }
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

    if ($('[name=enableSelfCare]').val() == 'true') {
        $('.enableSelfCare').html('<i class="fa-regular fa-circle-check gray-icon"></i>');
    } else {
        $('.enableSelfCare').html('<i class="fa-regular fa-circle-xmark gray-icon"></i>');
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
     if($('[name='+nameSpaceExtract+'promotionalCode]').val()!=null){
    		        $('.promotionalCodeValue').html($('[name='+nameSpaceExtract+'promotionalCode]').val());
     }
    if ($('#country').val() != 0) {
        $('.country').html($('#country option:selected').html());
        if ($('#state').val() != 0) {
            $('.state').html($('#state option:selected').html());
        }
    }
    $('.userCategory').html($('[name=' + nameSpaceExtract + 'userCategory] option:selected').html());
    $('.userSubCategory').html(function() {
        var selectedText = $('[name=' + nameSpaceExtract + 'userSubCategory] option:selected').html();
        return selectedText === '--None--' ? '' : selectedText;
    });
    $('.mobile').html($('[name=' + nameSpaceExtract + 'mobile]').val());
    $('.phoneHome').html($('[name=' + nameSpaceExtract + 'phoneHome]').val());
    $('.email').html($('[name=' + nameSpaceExtract + 'email]').val());
    $('.phoneWork').html($('[name=' + nameSpaceExtract + 'phoneWork]').val());
    $('.userId').html($('[name=' + nameSpaceExtract + 'subscriberId]').val());
    $('.userIdentificationNo').html($('[name=' + nameSpaceExtract + 'userIdentificationNo]').val());
    $('.password').html($('[name=password]').val());
    var productNameElement = document.getElementById("productName");
    var productName = productNameElement.value;
    $('.productName').html(productName);

var customFieldsHtml = '<div class="accordion" id="additionalDetailsAccordion">' +
    '<div class="card">' +
    '<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color" data-toggle="collapse" data-target="#collapseAdditionalDetails" aria-expanded="true">' +
    '<a class="accordion-toggle font-weight-bold generic-text-color" data-toggle="collapse" data-parent="#additionalDetailsAccordion" href="#collapseAdditionalDetails">' +
    'Additional Details' +
    '</a>' +
    '</div>' +
    '<div id="collapseAdditionalDetails" class="collapse show" data-parent="#additionalDetailsAccordion">' +
    '<div class="card-body">';

var rowCount = 0;
var hasCustomInfo = false;
var hasCustomField = false;
var hasCustomNumField = false;

function addFieldPair(label, value) {
    if (rowCount % 2 === 0) {
        customFieldsHtml += '<div class="row px-4">';
    }
    customFieldsHtml += '<div class="col-md-3 pb-2"><label>' + label + '</label></div><div class="col-md-3 pb-2">' + value + '</div>';
    if (rowCount % 2 === 1) {
        customFieldsHtml += '</div>';
    }
    rowCount++;
}

function closeOpenRow() {
    if (rowCount % 2 !== 0) {
        customFieldsHtml += '</div>';
        rowCount = 0;
    }
}

function addDivider() {
    customFieldsHtml += '<div class="row h-line"></div>';
}

// Process CUSTOMINFO
$("[name^='CUSTOMINFO']", "#step-4").each(function () {
    if ($.trim($(this).val()) !== "") {
        $("#customInfo").css("display", "block");
        addFieldPair($(this).parent().prev().html(), $(this).val());
        hasCustomInfo = true;
    }
});

closeOpenRow();

// Process CUSTOMFIELD
$("[name^='CUSTOMFIELD']", "#step-4").each(function () {
    if ($.trim($(this).val()) !== "") {
        if (hasCustomInfo) {
            addDivider();
            hasCustomInfo = false; // Reset to avoid adding multiple dividers
        }
        $("#customInfo").css("display", "block");
        addFieldPair($(this).parent().prev().html(), $(this).val());
        hasCustomField = true;
    }
});

closeOpenRow();

// Process CUSTOMNUMFIELD
$("[name^='CUSTOMNUMFIELD']", "#step-4").each(function () {
    if ($.trim($(this).val()) !== "0.0") {
        if (hasCustomField || hasCustomInfo) {
            addDivider();
            hasCustomField = false; // Reset to avoid adding multiple dividers
            hasCustomInfo = false;
        }
        $("#customInfo").css("display", "block");
        addFieldPair($(this).parent().prev().html(), $(this).val());
        hasCustomNumField = true;
    }
});

closeOpenRow();

customFieldsHtml += '</div></div></div></div>';

// Only append the HTML if there's any content
if (hasCustomInfo || hasCustomField || hasCustomNumField) {
    $("#customInfo").html(customFieldsHtml);
} else {
    $("#customInfo").html(''); // Clear the content if no data
}

    $("#customInfo").html(customFieldsHtml);
    var currency = $("#currency").val();
    var totalPeriodFees = 0.0;
    var totalSetupFees = 0.0;
   	var totalDepositFees = 0.0;
   	var decimalPlaces =$("#decimalPlaces").val();
    var serviceHtml='<style>.note ul li, .note ol ul li {list-style: disc;}</style>'+
    							'<div class=""><table class="subscriptioninfo" style="width:100%;border-collapse: collapse;" name="subscriptionInfoTable">'+
    							'<caption class="px-5 py-4"><b>Plan : </b><p id="productName" class="productName" style="display:inline;">'+productName+'</p></caption>'+
                                '<tr class="bg-thead"><th class="py-2"><label  class="color-white pl-5 ml-0">Sr. No</label></th><th><label  class="color-white">Service</label></th><th><label class="color-white" >Service Option</label></th><th style="width:12%;"><label class="color-white">Period Fees ('+currency+')</label></th><th style="width:12%;"><label class="color-white">Setup Fees ('+currency+')'+
                                '</label></th><th style="width:12%;"><label  class="color-black">Deposit Fees ('+currency+')</label></th></tr>';

                var counter = 1;

                $('#service-renderer [type=radio]').each(function(){
                    if($(this).is(":checked")){

                    var serviceName=$(this).attr('optionname').split('@')[0];
                    var optionName=$(this).attr('optionname').split('@')[1];
                    var serviceoptionindex=$(this).attr('counterval');
                    var periodfeeName=document.getElementsByClassName("PeriodFee_"+serviceoptionindex);
                    var actual_periodfeeAmount=document.getElementsByClassName("Actual_PeriodFee_"+serviceoptionindex);
                    var setupfeeName=document.getElementsByClassName("SetupFee_"+serviceoptionindex);
                    var actual_setupfeeAmount=document.getElementsByClassName("Actual_SetupFee_"+serviceoptionindex);
                    var depositfeeName=document.getElementsByClassName("DepositFee_"+serviceoptionindex);
                    var actual_depositfeeAmount=document.getElementsByClassName("Actual_DepositFee_"+serviceoptionindex);

                    serviceHtml+='<tr><td class="pl-5 b-btm" width="7%" >'+counter+'</td><td class="b-btm" width="12%"><p id="serviceName_SOIndex_'+serviceoptionindex+'" style="display:inline;">'+serviceName+'</p></td>';

                    serviceHtml+='<td id="optionName_'+serviceoptionindex+'" width="12%" class="b-btm">'+optionName+'</td><td class="b-btm px-0" id="periodFee_' + serviceoptionindex + '">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';

                    var maxLength = Math.max(periodfeeName.length, actual_periodfeeAmount.length);
                        for (var i = 0; i < maxLength; i++) {

                            if (i < periodfeeName.length) {

                                serviceHtml += '<tr><td style="text-align: left">'+periodfeeName[i].value+'</td>';
                            }

                            if (i < actual_periodfeeAmount.length) {

                              serviceHtml += '<td style ="vertical-align: top">'+ currencyFormater(actual_periodfeeAmount[i].value, decimalPlaces) +'</td></tr>';
                              totalPeriodFees+=parseFloat(currencyFormater(actual_periodfeeAmount[i].value, decimalPlaces));
                            }
                        }

                    serviceHtml+='</table></td><td class="b-btm" id="setupFee_'+serviceoptionindex+'">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';

                         maxLength=Math.max(setupfeeName.length,  actual_setupfeeAmount.length);
                            for (var i = 0; i < maxLength; i++) {

                                if (i < setupfeeName.length) {
                                        serviceHtml += '<tr class="b-btm"><td style="text-align: left" class="pl-0">'+setupfeeName[i].value+'</td>';
                                 }
                                if (i < actual_setupfeeAmount.length) {
                                        var actual_setupwaiveramount = document.getElementById(serviceName+"_SetupFeeWaiverAmount_"+setupfeeName[i].value)?.value ?? 0;
                                        var totalSetupAfterWaiverDeduction = actual_setupfeeAmount[i].value - actual_setupwaiveramount;
                                        serviceHtml += '<td style ="vertical-align: top">'+ currencyFormater(totalSetupAfterWaiverDeduction, decimalPlaces) + '</td></tr>';
                                        totalSetupFees+=parseFloat(currencyFormater(totalSetupAfterWaiverDeduction, decimalPlaces));
                                 }
                            }
                    serviceHtml+='</table></td><td class="b-btm" id="depositFee_'+serviceoptionindex+'">'+'<style>.fee_border tr td {border:hidden;}</style>'+'<table class="fee_border">';

                        maxLength=Math.max(depositfeeName.length,  actual_depositfeeAmount.length);
                            for (var i = 0; i < maxLength; i++) {

                                if (i < depositfeeName.length) {
                                        serviceHtml += '<tr class="b-btm"><td style="text-align: left" class="pl-0">'+depositfeeName[i].value+ '</td>';
                                }

                                 if (i < actual_depositfeeAmount.length) {
                                        var actual_depositwaiveramount = document.getElementById(serviceName+"_DepositWaiverAmount_"+depositfeeName[i].value) ?.value ?? 0;
                                        var totalDepositAfterWaiverDeduction = actual_depositfeeAmount[i].value - actual_depositwaiveramount;
                                        serviceHtml += '<td style ="vertical-align: top">' + currencyFormater(totalDepositAfterWaiverDeduction, decimalPlaces)+'</td></tr>';
                                        totalDepositFees+=parseFloat(currencyFormater(totalDepositAfterWaiverDeduction, decimalPlaces));
                                     }
                                }
                    serviceHtml+='</table></td></tr>';

                    // Add a new row for parameters
                    serviceHtml += '<tr><td colspan="6" class="parameters-row"><div class="service-divider"><span>Parameters</span></div>';
                    serviceHtml += '<div class="parameters-container pl-5" style="display: flex; flex-wrap: wrap;">';

                    var optionElementName=$(this).attr('name');
                    $('#service-renderer [name=parameterName_'+optionElementName+']').each(function(){
                        if($(this).attr('displayType')!=4){
                            serviceHtml +=
                                '<div class="parameter-pair" style="width: 25%; margin-bottom: 5px;">' +
                                    '<span id="parameterName_SOIndex_'+serviceoptionindex+'_'+$(this).val()+'">'+$(this).val()+'</span>: ' +
                                    '<span id="parameterValue_SOIndex_'+serviceoptionindex+'_'+$(this).val()+'">' +
                                        (function() {
                                            var element = $('[name=parameterValue_'+optionElementName+'_'+$(this).val()+']');
                                            // Check if the element is a select/dropdown
                                            if (element.is('select')) {
                                                return element.find('option:selected').text();
                                            } else {
                                                return element.val();
                                            }
                                        }.call(this)) +
                                    '</span>' +
                                '</div>';
                        }
                    });

                    serviceHtml += '</div></td></tr>';

                    counter++;
                    }
                });

    			totalPeriodFees = currencyFormater(totalPeriodFees,decimalPlaces);
    			totalSetupFees = currencyFormater(totalSetupFees,decimalPlaces);
    			totalDepositFees = currencyFormater(totalDepositFees,decimalPlaces);
    			serviceHtml+='<tr><td></td><td ><label style="text-align:center;">Total</label></td><td></td><td  id="totalPeriodFee">'+totalPeriodFees+'</td>'+
    			'<td  id="totalSetupFee">'+totalSetupFees+'</td><td  id="totalDepositFee">'+totalDepositFees+'</td></tr></table></div>';
    			serviceHtml+='<br><div class="my-0 px-4">'+
                             '<label style="text-align: left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Note :</label>'+
                             '<ul><li>Displayed payable amount is exclusive of discounts, taxes and proration.</li>'+
                             '<li>One time charges will be invoiced only for first period.</li></ul> </div>'+
                             '<div class="col my-2 px-5 pt-1 pb-4">'+
                             '<table style="width:100%;"><tr><td style="width:75%;text-align:right;">Monthly Recurring charges ('+currency+') :</td><td style="text-align:center;" id="monthlyRecurringCharges">'+totalPeriodFees+'</td></tr>'+
                             '<tr><td style="text-align:right;">One Time Charges ('+currency+') :</td><td style="text-align:center;" id="totalOneTimeCharges">'+currencyFormater(parseFloat(totalSetupFees)+parseFloat(totalDepositFees),decimalPlaces)+'</td></tr>'+
                             '<tr><td colspan="2"><div class="qk-line"></div></td></tr>'+
                             '<tr><td class="float-right"><label>Total Payable ('+currency+') :</label></td><td  id="totalPayableCharges"><label class="text-center">'+currencyFormater(parseFloat(totalPeriodFees)+parseFloat(totalSetupFees)+parseFloat(totalDepositFees),decimalPlaces)+'</label></td></tr>'+
                             '</table>'+
                             '</div>';
    			$("#serviceview").html(serviceHtml);
    setTimeout(function () {
        $('#smartwizard').smartWizard("fixHeight");
    }, 200);
}

$(document).ready(function () {


    //Adding validation for all form 
    $('#releaseId').validate();
    var totalSteps = $('#smartwizard').smartWizard('getTotalSteps');
    var currentStepIndex = 0;
    $(".buttonFinish").click(function () {
        if (validator.valid()) {
            $("a", $('#releaseId').find('.toolbar')).hide();
            $('#releaseId').find('.toolbar').append($("<div class='processingdiv'>" + '<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>' + "</div>"));
        }
    });

   // Leave step event is used for validating the forms
   $("#smartwizard").on("leaveStep", function (e, anchorObject, currentStepIdx, nextStepIdx, stepDirection) {

       // Only validate when moving forward
       if (stepDirection === 'forward') {
           let form = document.getElementById('releaseId');
           if (form) {
               var isValid = $('#releaseId').valid();

               if (!isValid) {
                   $('#smartwizard').smartWizard("setState", [currentStepIdx], 'error');
                   $("#smartwizard").smartWizard('fixHeight');
                   return false;
               }

               $('#smartwizard').smartWizard("unsetState", [currentStepIdx], 'error');
           }
       } else if (stepDirection === 'backward') {
           // Clear validation errors when going back from product details page (step 1)
           if (currentStepIdx === 1) {
               // Clear productName validation error
               $('#productName').removeClass('error');
               $('#productName-error').remove();
               $('#msg_product').empty();
           }
           // Clear error state for the current step
           $('#smartwizard').smartWizard("unsetState", [currentStepIdx], 'error');
       }

       // Update current step index
       currentStepIndex = nextStepIdx;
       return true;
   });

    // Step show event
    var enableAdd = false;
    $("#smartwizard").on("showStep", function (e, anchorObject, stepIndex, stepDirection, stepPosition) {

        // Log additional wizard state
        let stepInfo = $('#smartwizard').smartWizard("getStepInfo");

        $(".sw-btn-prev").removeClass('d-none');
        $(".sw-btn-next").removeClass('d-none');
        $(".finishbtn").addClass('d-none'); // Hide by default

        if (stepPosition === 'first') {
            $(".sw-btn-prev").addClass('d-none');
        } else if (stepPosition === 'last') {
            $(".sw-btn-next").addClass('d-none');
        } else {
            $(".sw-btn-prev").removeClass('d-none');
            $(".sw-btn-next").removeClass('d-none');
        }

        // Get step info from Smart Wizard
        $("#sw-current-step").text(stepInfo.currentStep + 1);
        $("#sw-total-step").text(stepInfo.totalSteps);

        // Only show Add button on step 3 and above
        if (stepIndex >= 2) {
            $(".finishbtn").removeClass('d-none');
            showConfirm();
            enableAdd = true;
        }

        // Focus first name on step 1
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
            showPreviousButton: true, // show/hide a Previous button$('.sw-btn-next')
            position: 'bottom', // none/ top/ both bottom
            extraHtml: `<button class="btn btn-primary finishbtn" type="submit" id="btnFinish" onclick="onConfirm()" ><i class="fa-regular fa-address-card btn-icon"></i> Add</button>
							<button class="btn btn-outline-secondary" id="btnCancel" onclick="onCancel()"><i class="fa-solid fa-xmark btn-outline-icon"></i> Cancel</button>`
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
