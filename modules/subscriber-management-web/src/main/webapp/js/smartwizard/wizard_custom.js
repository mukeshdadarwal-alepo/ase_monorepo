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

jQuery(function() {
	new Liferay.DynamicSelect([ {
		select : "country",
		selectId : "countryId",
		selectDesc : "nameCurrentValue",
		selectVal : "0",
		selectData : Liferay.Address.getCountries
	}, {
		select : "state",
		selectId : "regionId",
		selectDesc : "name",
		selectVal : "0",
		selectData : Liferay.Address.getRegions
	} ]);
});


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
	var selectedLocation = findLocationFromCity(cityValue);
	
	// If no location or location is '0', show all plans
	if(selectedContractType=="" && (!selectedLocation || selectedLocation === '0')){
		fetchProductsAndUpdateList();
	}else if(selectedLocation && selectedLocation !== '0' && selectedContractType==''){
		fetchProductsAndUpdateList(selectedLocation);
	}else if(selectedLocation && selectedLocation !== '0'){
		fetchProductsAndUpdateList(selectedLocation,selectedContractType);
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

function fetchProductsAndUpdateList(locationIndex,contractType,data){
	var affIndex = $("#affiliateIndex").val();
    var postData = {};
	var locationBasedPlans = new Set(); // To track location-specific plans

	// First fetch location-specific plans if a location is specified
	if (typeof locationIndex !== "undefined") {
		var locationPostData = {
			"CMD": "getProductList",
			"locationIndex": locationIndex
		};
		if (contractType) {
			locationPostData.contractType = contractType;
		}
		processAjaxPostRequest(postRequest, locationPostData, function(err,data){
			if(err){
				console.log("Debug - Error fetching location plans:", err);
				return;
			}
			if(data.additional && data.additional.rowMap){
				// Add location-based plans group header
				$('#productName').append('<option disabled>--Location based Plans--</option>');

				var productMap = data.additional.rowMap;
				$.each(productMap, function(index,value){
					var planName = value.planName;
					locationBasedPlans.add(planName); // Track these plans
					planMap[planName] = value.description;
					if(typeof affIndex == "undefined"){
						var option = $('<option />');
						option.attr('value', planName).text(planName);
						$('#productName').append(option);
					} else if(value.affiliateIndex == affIndex || value.affiliateIndex == 0){
						var option = $('<option />');
						option.attr('value', planName).text(planName);
						$('#productName').append(option);
					}
				});

				// Now fetch plans for Location 0
				var allPlansPostData = {
					"CMD": "getProductList",
					"locationIndex": "0"
				};
				if (contractType) {
					allPlansPostData.contractType = contractType;
				}

				// Add separator for all plans
				$('#productName').append('<option disabled>--All Available Plans--</option>');

				processAjaxPostRequest(postRequest, allPlansPostData, function(err,data){
					if(err){
						console.log("Debug - Error fetching all plans:", err);
						return;
					}
					if(data.additional && data.additional.rowMap){
						var productMap = data.additional.rowMap;
						$.each(productMap, function(index,value){
							var planName = value.planName;
							// Only add if not already in location-based plans
							if(!locationBasedPlans.has(planName)) {
								planMap[planName] = value.description;
								if(typeof affIndex == "undefined"){
									var option = $('<option />');
									option.attr('value', planName).text(planName);
									$('#productName').append(option);
								} else if(value.affiliateIndex == affIndex || value.affiliateIndex == 0){
									var option = $('<option />');
									option.attr('value', planName).text(planName);
									$('#productName').append(option);
								}
							}
						});
					}
				});
			}
		});
	} else {
		// If no location specified, show all plans from locationIndex 0
		var postData = {
			"CMD": "getProductList",
			"locationIndex": "0"
		};
		if (contractType) {
			postData.contractType = contractType;
		}
		if (typeof affIndex != "undefined") {
			postData.affiliateIndex = affIndex + ",0";
		}
		
		$('#productName').append('<option disabled>--All Available Plans--</option>');
		
		processAjaxPostRequest(postRequest, postData, function(err,data){
			if(err){
				console.log("Debug - Error fetching all plans:", err);
				return;
			}
			if(data.additional && data.additional.rowMap){
				var productMap = data.additional.rowMap;				
				$.each(productMap, function(index,value){					
					var planName = value.planName;
					planMap[planName] = value.description;
					if(typeof affIndex == "undefined"){
						var option = $('<option />');
						option.attr('value', planName).text(planName);
						$('#productName').append(option);	
					} else if(value.affiliateIndex == affIndex || value.affiliateIndex == 0){
						var option = $('<option />');
						option.attr('value', planName).text(planName);
						$('#productName').append(option);	
					}
				});
			}
		});
	}
}
