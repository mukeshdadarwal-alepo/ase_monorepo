$().ready(function() {

	$('.buttonCancel').click(function() {
		loadColorList();
	    displayColors();
		$('.alert').remove();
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
			$("#passwordId").val("");
			$("#confirmPasswordId").val("");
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
	var encodedUserIndex = btoa(unescape(encodeURIComponent(userIndex)));
	var encodedUserId = btoa(unescape(encodeURIComponent(userId)));
	var customerViewURL = Liferay.Util.PortletURL.createRenderURL(customerViewBasePortletURL,{
		  portletId: 'customerview_WAR_subscribermanagement',
		  p_p_state: 'normal',
		  recId: encodedUserIndex,
		  userId: encodedUserId,
		  userIndex: encodedUserIndex,
		  mvcPath:'/360customerview/customer_view.jsp'
		});

	return customerViewURL.toString();
}

function showSubscriberAddedAlert(formId, statusText,url,userId,password) {
    resetTagsComponent();
	let html = `<div class="alert alert-dismissible alert-success" role="alert">
		  <div class="alert-autofit-row autofit-row">
		    <div class="autofit-col">
		      <div class="autofit-section">
		        <span class="alert-indicator">
		          <svg class="lexicon-icon lexicon-icon-check-circle-full" role="presentation">
		            <use xlink:href="/o/admin-theme/images/clay/icons.svg#check-circle-full"></use>
		          </svg>
		        </span>
		      </div>
		    </div>
		    <div class="autofit-col autofit-col-expand">
		      <div class="autofit-section">
		        <div class="aleposewrapper">
		          <strong class="lead">Success:</strong>  User <a href="${url}">${userId}</a> created and password for selfcare login is emailed to the customer.
		        </div>
		      </div>
		    </div>
		  </div>
		  <button aria-label="Close" class="close" data-dismiss="liferay-alert" type="button" onClick="clearAlert()">
		    <span class="c-inner">
		      <svg aria-hidden="true" class="lexicon-icon lexicon-icon-times" focusable="false">
		        <use href="/o/wintersky-theme/images/clay/icons.svg#times"></use>
		      </svg>
		    </span>
		    <span class="sr-only">Close</span>
		  </button>
		</div>`
		console.log('alert html parsed ',html);
	$(formId).before(html);
	$('html, body').animate({
        scrollTop: 0
    }, 1000);
}
function onSuccessExecute(data) {
	try {
		$('.alert').remove();
        var successText=data.statusText;
		$('#smartwizard').smartWizard("goToStep", 0, false);
		$('#releaseId').trigger("reset");
		var url = getUser360User(data.additional.subscriberIndex,data.additional.subscriberId);
		showSubscriberAddedAlert('#releaseId', data.statusText, url,data.additional.subscriberId, data.additional.password);
		$('#productName').val("");
		$('#ServiceViewer').html("Please select a product!!!");
		$('#forcePassword').attr("checked", "checked");
	} catch (err) {
		console.log('In exception block.... ',err);
		$(".processingdiv", $('#releaseId').find('.actionBar')).remove();
		$("a", $('#releaseId').find('.actionBar')).show();
	}
}


function loadProducts(){
	$('#productName').find('option').not(':first').remove();
	$("#productName").change();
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
			if(allowedLocations[key] === '0') {
				return null;
			}
			return allowedLocations[key];
		}
	}
	return null;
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

function fetchProductsAndUpdateList(location,contractType,data){
	var affIndex = $("#affiliateIndex").val();
	var locationBasedPlans = new Set(); // Track location-specific plans to avoid duplicates

	// Helper function to add plans to dropdown
	function addPlansToDropdown(planData, isLocationSpecific, headerText) {
		var plans = [];
		var addedCount = 0;
		
		// Handle new API format (response array)
		if(planData.response && Array.isArray(planData.response)){
			plans = planData.response;
		}
		// Handle old format (additional.rowMap)
		else if(planData.additional && planData.additional.rowMap){
			plans = planData.additional.rowMap;
		}

		// First check if we have any plans to add
		var plansToAdd = [];
		$.each(plans, function(index,value){
			var planName = value.planName;
			
			// Skip duplicates for non-location specific plans
			if(!isLocationSpecific && locationBasedPlans.has(planName)) {
				return true; // continue to next iteration
			}
			
			// Check if plan should be added based on affiliate
			if(typeof affIndex == "undefined" || value.affiliateIndex == affIndex || value.affiliateIndex == 0 || value.affiliateIndex == "0"){
				plansToAdd.push(value);
				if(isLocationSpecific) {
					locationBasedPlans.add(planName);
				}
			}
		});

		// Only add header if we have plans to show
		if(plansToAdd.length > 0 && headerText) {
			$('#productName').append('<option disabled>' + headerText + '</option>');
		}

		// Now add the plans
		$.each(plansToAdd, function(index,value){
			var planName = value.planName;
			planMap[planName] = value.description || "";
			var option = $('<option />');
			option.attr('value', planName).text(planName);
			$('#productName').append(option);
			addedCount++;
		});
		
		return addedCount;
	}

	// If location is provided, fetch location-specific plans first
	if (typeof location !== "undefined" && location && location.trim() !== "") {
		var locationPostData = {
			"CMD": "getProductList",
			"location": location
		};
		
		if (contractType) {
			locationPostData.contractType = contractType;
		}
		
		if (typeof affIndex != "undefined") {
			locationPostData.affiliateIndex = affIndex + ",0";
		}

		// Merge additional data if provided
		if (data) {
			$.extend(locationPostData, data);
		}

		// Fetch location-specific plans
		processAjaxPostRequest(postRequest, locationPostData, function(err,locationData){
			var locationPlanCount = 0;
			if(!err) {
				// Add location-specific plans with header
				locationPlanCount = addPlansToDropdown(locationData, true, '--Location Specific Plans--');
			} else {
				console.log("Debug - Error fetching location plans:", err);
			}

			// Now fetch "All" plans (plans available for all locations)
			var allPlansPostData = {
				"CMD": "getProductList",
				"location": "All"
			};
			
			if (contractType) {
				allPlansPostData.contractType = contractType;
			}
			
			if (typeof affIndex != "undefined") {
				allPlansPostData.affiliateIndex = affIndex + ",0";
			}

			// Merge additional data if provided
			if (data) {
				$.extend(allPlansPostData, data);
			}

			processAjaxPostRequest(postRequest, allPlansPostData, function(err,allData){
				if(err){
					console.log("Debug - Error fetching all plans:", err);
					return;
				}
				// Add all location plans with header (excluding duplicates)
				addPlansToDropdown(allData, false, '--All Location Plans--');
			});
		});
	} else {
		// No location specified, only fetch "All" plans
		var postData = {
			"CMD": "getProductList",
			"location": "All"
		};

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

		processAjaxPostRequest(postRequest, postData, function(err,data){
			if(err){
				console.log("Debug - Error fetching plans:", err);
				return;
			}
			// Add all plans (no header needed when only showing All plans)
			addPlansToDropdown(data, false, null);
		});
	}
}
