$().ready(function() {

	$('.buttonCancel').click(function() {
	$('#service-renderer').hide();
		hideMbrUserContainer();

	});

	$(".datePicker").datepicker({
		showButtonPanel : true,
		changeMonth : true,
		changeYear : true,
		dateFormat : "MM dd, yy",
		buttonImageOnly: false,
        yearRange: "1900:2100",
		maxDate: new Date(),
		onSelect : function(selectedDate) {
		$(this).val(getDisplayDateFormat().format(new Date(selectedDate+ " 00:00:00")));
					$('[name=dateOfBirth]').val(getSearchDateFormat().format(new Date(selectedDate+ " 00:00:00")));
				}
	});

	hideMbrUserContainer();
	
	$("#isMBR").change(function() {
	    if ($("option:selected", this).val() == 0) {
				return hideMbrUserContainer();

			} else if ($("option:selected", this).val() == 1) {
				return hideOnlyMbrUserContainer();
			} else if ($("option:selected", this).val() == 2) {
				return showMbrUserContainer();
			}
	});
	 fetchProductsAndUpdateList();
	
});	

// Country and state dropdowns are now handled directly in customer_info.jsp
// using server-side data for tenant-specific countries
/*
jQuery(function() {
	// Commented out - now handled in customer_info.jsp
	// This was causing issues with tenant-specific data
});
*/


function chkPWD() {
	if (isStrongPassword()) {
		var pass = document.getElementById("passwordId").value;
		if (pass.indexOf(' ') >= 0) {
			showErrorAlert('releaseId', 'Password should not contain white space.');
			$("#passwordId").val("");
			$("#confirmPasswordId").val("");
			return false;
		}

		if (document.getElementById("passwordId").value != document
				.getElementById("confirmPasswordId").value) {
			showErrorAlert('releaseId', 'Please ensure that your password & confirm password are the same.');
			//$("#passwordId").val("");
			//$("#confirmPasswordId").val("");
			return false;
		}
		$('.response').remove();
		return true;
	} else {
		return false;
	}

}

function chkvalidations(formId) {
	if (chkPWD()) {
		return true;
	} else {
		return false;
	}
}

function hideMbrUserContainer() {
	$('#mbrUserContainer').hide();
	$('#index').val('');
	$('#name').val('');
	$("#paymentResponsible").val('1');
	$('#name').removeClass('required');
}

function hideOnlyMbrUserContainer() {
	$('#mbrUserContainer').show();
	$('#index').val('');
	$('#name').val('');
	$('#parentBlock').hide();
	$('#paymentResponsibleBlock').show();
	$('#payRes').hide();
	$("#paymentResponsible").val('1');
	$('#name').removeClass('required');
	$("#smartwizard").smartWizard('fixHeight');
}

function showMbrUserContainer() {
	$('#mbrUserContainer').show();
	$('#parentBlock').show();
	$("#paymentResponsible").val('0');
	$('#name').addClass('required');
	$('#payRes').hide();
	$("#smartwizard").smartWizard('fixHeight');
}

function hideView(obj) {
	if (obj.checked) {
		$('#mbrUserContainer').hide();
	} else {
		$('#mbrUserContainer').show();
	}
}

function getUser360User(userIndex, userId) {

	var customerViewBasePortletURL = "/group/admin/360view?p_p_id=customerview_WAR_subscribermanagement";
	var customerViewURL = Liferay.Util.PortletURL.createRenderURL(customerViewBasePortletURL,{
		  portletId: 'customerview_WAR_subscribermanagement',
		  p_p_state: 'normal',
		  recId: userIndex,
		  userId: userId,
		  userIndex: userIndex
		});

	return customerViewURL.toString();
}

function loadProducts(){
	$('#productName').find('option').not(':first').remove();
	$("#productName").change();
	$("#subscriptionTypeSelect").val("").trigger("liszt:updated");
	$('.productDescription').html("");
	var cityValue = $("#cityLocation").val();
	var selectedContractType = $('#contractType').val();
	
	// Pass city name directly as location
	if(selectedContractType=="" && !cityValue){
		fetchProductsAndUpdateList();
	}else if(cityValue && selectedContractType==''){
		fetchProductsAndUpdateList(cityValue);
	}else if(cityValue){ 
		fetchProductsAndUpdateList(cityValue,selectedContractType);	
	} else if(selectedContractType=='') {
		fetchProductsAndUpdateList();
	} else {
		fetchProductsAndUpdateList(undefined, selectedContractType);
	}
}

function findLocationFromCity(cityValue) {
	if(!cityValue) {
		return null;
	}

	for(var key in allowedLocations) {
		if(key.toLowerCase() === cityValue.toLowerCase()) {
			return allowedLocations[key];
		}
	}
	return null;
}

function fetchProductsAndUpdateList(location,contractType,data){
	var affIndex = $("#affiliateIndex").val();

	// Build the request data
	var postData = {
		"CMD": "getProductList"
	};

	// Add location if provided, otherwise default to "All"
	if (typeof location !== "undefined" && location && location.trim() !== "") {
		postData.location = location;
	} else {
		postData.location = "All";
	}

	if (contractType) {
		postData.contractType = contractType;
	}

	if (typeof affIndex != "undefined") {
		postData.affiliateIndex = affIndex + ",0";
	}

	// Merge additional data if provided
	if (data) {
		$.extend(postData, data);
	}

	// Single API call to fetch all plans
	processAjaxPostRequest(postRequest, postData, function(err, responseData){
		if(err){
			alert('Failed to get product list, please try reloading page');
			return;
		}

		// Clear existing options first
		$('#productName').empty();

		// Add default 'Select Plan' option
		$('#productName').append('<option value="" selected>-- Select Plan --</option>');

		// Extract plans from response
		var plans = [];
		// Handle new API format (response array)
		if(responseData.response && Array.isArray(responseData.response)){
			plans = responseData.response;
		}
		// Handle old format (additional.rowMap)
		else if(responseData.additional && responseData.additional.rowMap){
			plans = responseData.additional.rowMap;
		}

		// Separate plans into location-specific and all-location plans
		var locationSpecificPlans = [];
		var allLocationPlans = [];

		$.each(plans, function(index, plan){
			// Check if plan should be added based on affiliate
			if(typeof affIndex == "undefined" || plan.affiliateIndex == affIndex || plan.affiliateIndex == 0 || plan.affiliateIndex == "0"){
				// Use isLocationSpecific flag to separate plans
				// If flag doesn't exist, treat as all-location plan for backward compatibility
				if(plan.isLocationSpecific === "true" || plan.isLocationSpecific === true) {
					locationSpecificPlans.push(plan);
				} else {
					allLocationPlans.push(plan);
				}
			}
		});

		// Add location-specific plans first with header (only if we have a specific location)
		if(locationSpecificPlans.length > 0 && postData.location !== "All") {
			$('#productName').append('<option disabled>--Location Specific Plans--</option>');
			$.each(locationSpecificPlans, function(index, plan){
				planMap[plan.planName] = plan.description || "";
				var option = $('<option />');
				option.attr('value', plan.planName).text(plan.planName);
				$('#productName').append(option);
			});
		}

		// Add all-location plans with header
		if(allLocationPlans.length > 0) {
			// Add header if we have location-specific plans OR if a specific location was requested
			if((locationSpecificPlans.length > 0 || postData.location !== "All") && postData.location !== "All") {
				$('#productName').append('<option disabled>--All Location Plans--</option>');
			}
			$.each(allLocationPlans, function(index, plan){
				planMap[plan.planName] = plan.description || "";
				var option = $('<option />');
				option.attr('value', plan.planName).text(plan.planName);
				$('#productName').append(option);
			});
		}

		// If no plans found, show a message
		if(locationSpecificPlans.length === 0 && allLocationPlans.length === 0) {
			$('#productName').append('<option disabled>No plans available</option>');
		}
	});
}

function getAutoUserId(){
	if($('[name=userGenerateModeAdmin]').is(':checked')){
		var postData = {
				"CMD": "generateSubscriberId"				
		};	
		processAjaxPostRequest(postRequest, postData, function(err,data){
			if(err){
				alert('Failed to generated subscriber id, please try again');
				return;
			}				
			if(data.additional){
				$('#subscriberId').val(data.additional.AUTO_SUBSCRIBER_ID);
				$('#subscriberId').attr('readonly','readonly');	
			}
		});
	}
	else
	{
		$('#subscriberId').val('');
		$('#subscriberId').removeAttr('readonly');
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