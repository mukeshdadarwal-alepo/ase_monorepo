//This method is used to fetch the bank value and convert it into its unit format.
function fetchbankValues()
{
	var categoryKey = "";
	var categoryValue = "";
	var selectedBAnk = "";
	var dbBankValue = "";
	var convertedDbBankValue = "";
	for(var i = 1; i <= 4; i++) 
	{
		selectedBAnk = parseFloat($("#bankTypeIndex"+i, '#alepo-discountpolicies-updatefm').val());
		dbBankValue = parseFloat($("#ConvertedbankValue"+i, '#alepo-discountpolicies-updatefm').val());
		categoryKey = getCategoryKey(selectedBAnk);
		categoryValue = getCategoryValue(categoryKey);
		convertedDbBankValue = convertSmallUnitToBigUnit(categoryValue, dbBankValue);
		$("#bankValue"+i,'#alepo-discountpolicies-updatefm').val(convertedDbBankValue);
	}
}


//This function shows or hides the Prorate Check Box
function showHideProrateCheckBox()
{
	if(document.getElementById('type').value != 1)
	{
		$("#PRORATEFLATDISCOUNT").show();
		$("#PRORATEFLATDISCOUNT").val("0");
	}
	else if(document.getElementById('type').value == 1)
	{
		$("#PRORATEFLATDISCOUNT").hide();
	}
}

//This function is used to set the value for flat discount flag
function checkProrateFlatDiscount()
{
	if($('#PRORATEFLATDISCOUNT').is(':checked'))
	{
		$("#PRORATEFLATDISCOUNT").val("1");
	}
	else if($('#PRORATEFLATDISCOUNT').is(':unchecked'))
	{
		$("#PRORATEFLATDISCOUNT").val("0");
	}
}


//This function load the banks labels with unit.
function loadBankLabelsWithUnit()
{
	var bankTypeNewLabel = "";
	for(var i = 1; i <= 4; i++) 
	{
		$("#bankTypeIndex"+i+">option").each(function() 
		{
			bankTypeNewLabel = "";
			bankTypeNewLabel = getBankTypeLabelIWithUnit($(this).val(), $(this).text())
			$(this).text(bankTypeNewLabel);
		});
	}
}


//This function enables/disables the controls on  change of discount type.
function onChangeDiscountType(obj) 
{
    if (obj == 1) {
  
        $('#referralCount').addClass('required');
        $('.ignoreInvoiceTotal').addClass('pt-3');
        $('.referralCount').show();
        $('.minReferralRevenue').show();
        $(".dollarPercentDiscount").show();

    }else if(obj == 0){
    	$('.ignoreInvoiceTotal').removeClass('pt-3');
    	$('#referralCount').removeClass('required');
        $('.referralCount').hide();
        $('.minReferralRevenue').hide();
        $('#referralCount').val("");
        $("input[name=_Discountpolicies_WAR_productcatalog_minReferralRevenue]").val("");
    }
    else {
        $('#referralCount').removeClass('required');
        $('.ignoreInvoiceTotal').removeClass('pt-3');
        $('.referralCount').hide();
        $('.minReferralRevenue').hide();
        $('#referralCount').val("");
        $("input[name=_Discountpolicies_WAR_productcatalog_minReferralRevenue]").val("");
        $(".dollarPercentDiscount").show();
    }
    
    if (obj == 1 || obj == 0) {
        $('.queryrule').hide();
        $("#rule").val("");
        $('#rule').removeClass('required');
    } else {
        $('.queryrule').show();
        $('#rule').addClass('required');
    }
    
}

//This function validates the discount policy form before  submission
function validateDiscountPolicy(value) 
{
	if(!($('#percentDiscount').val() != '' || $('#dollarFixedDiscount').val() != ''))
	{
		alert("Please Enter Either Fixed Discount or Percent Discount");
		return false;
    }
    if (!validateTheDates()) {
        return false;
    }
    var discountType = $('#type').val();
    if (discountType == 1) 
    {
        var numberofReferal = $('#referralCount').val();
        if (numberofReferal == 0 || numberofReferal == null) 
        {
            $('#referralCount').val('');
            $('#referralCount').addClass("required");
        }
    }
    else 
    {
        $('#referralCount').removeClass('required');
    }
    var selectedValue = "";
    var categoryKey = "";
    var categoryValue = "";
    var chkUnlimited = "";
    var bankCreditValue = 0;
    var bankCreditLimitValue = 0;
    var valueSec = "";
    var creditBank = "";
    var bankValue = "";
    var bankValidityValue = "";
    var bankValidity = "";

    for (var i = 1; i <= 4; i++)
    {
        selectedValue = "";
        categoryKey = "";
        categoryValue = "";
        bankCreditValue = 0;
        bankCreditLimitValue = 0;
        valueSec = "";
        creditBank = "";
        bankValue = "";
        bankValidity = "";
        bankValidityValue = "";

        selectedValue = parseFloat($("#bankTypeIndex" + i).val());
        creditBank = $("#bankValue" + i).val();
        if (typeof creditBank  !== "undefined" && creditBank.length == 0) 
        {
            creditBank = 0;
        }
        if (!isNaN(selectedValue) && (selectedValue != 0) && (creditBank != null))
        {
            categoryKey = getCategoryKey(selectedValue);
            categoryValue = getCategoryValue(categoryKey);

            valueSec = $("#bankValue" + i).val();

            if ((valueSec == "") || (valueSec == null)) {
                valueSec = 0;
            }
            if (valueSec == 0) {
                bankCreditValue = 0;
            } else {
                bankCreditValue = convertBigUnitToSmallUnit(categoryValue, valueSec);
            }

            bankValue = bankCreditValue;
        }
        $("#ConvertedbankValue" + i).val(bankValue);
    }
    if (isNaN(selectedValue) && selectedValue == 0) 
    {
        $("#ConvertedbankValue" + i).val("0");
    }
    if ($("#type").val() == 2) 
    {
        // regex to validate
        var sqlrule = $('#rule').val();
        var szPattern = /select\s+(.*)\s+from\s+(.*)/i;
        var regExp = new RegExp(szPattern);
        var validPattern = regExp.test(sqlrule);
        if (!validPattern) 
        {
            alert("Please specify valid SQL query for rule configuration.");
            return false;
        }
    }
    return true;
}

function validateTheDates()
	{
		console.log("validating The Discount policy Dates");
		var availableFromDate=$("#startDate").val();
		var availableToDate=$("#endDate").val();
		var currentDate= new Date();
        currentDate.setHours(0, 0, 0, 0);
		if(availableFromDate!=null && availableFromDate!= '')
		{
			var fromDate = new Date(availableFromDate);
			if(fromDate < currentDate)
			{
				alert("The 'Available From' date cannot be in the past. Please select today’s date or a future date");
				return false;
			}
        }
		if(availableToDate!=null && availableToDate!= '')
		{
			var toDate = new Date(availableToDate);
			if(toDate < currentDate)
			{
				alert("The 'Available Until' date cannot be in the past. Please select today’s date or a future date");
				return false;
			}
        }
		if(availableFromDate!=null && availableFromDate!= '' && availableToDate!=null && availableToDate!='')
		{
			var fromDate = new Date(availableFromDate);
			var toDate = new Date(availableToDate);
			if (toDate < fromDate) {
                alert("The 'Available Until' date cannot be earlier than the 'Available From' date, Please adjust the dates.");
                return false;
			}
        }
        return true;
	}

var offerDescription = new Map();
var offerDetails = new Map();
function getPromotionOffers(selectedOfferId)
{   
	if(typeof selectedOfferId=="undefined"){
		selectedOfferId="";
	}
	var postData = {"CMD": "getPCPromotionOffers"};
	
	processAjaxPostRequest(postRequest, postData, function(err, data) {
		if(err)
		{
			alert('Failed to get PC offers, please try again');
			return;
		}
		if(data.additional)
		{
			var offerMap = data.additional.rowMap;
			$.each(offerMap, function(index, value){
				var offerName=value.name;
				var offerId=value.id;
				offerDescription.set(offerId, value.description);
				offerDetails.set(offerId, JSON.stringify(value));
				var option = $('<option></option>').val(offerId).text(offerName);
			    if(selectedOfferId != '' && selectedOfferId == offerId)
			    {
			    	option.attr("selected", "selected");
			    }
			    $('#promotionOfferId').append(option);
			});
			loadDescription();
		}
	});	
}


function loadDescription()
{
	var offerId=$("#promotionOfferId").val();
	if(offerId != "")
	{
		var message = offerDescription.get(offerId);
		if(message == '')
		{
			message = 'No description for selected promotional offer.'
		}
		$('#offerDescription').attr('title', message);
        $('#offerdetails').val(offerDetails.get(offerId));
	} else {
		$('#offerDescription').attr('title', 'This shows the description of promotional offer.');
		$('#offerdetails').val(' ');
   }
}