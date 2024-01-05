$().ready(function() {

	$('.buttonCancel').click(function() {
	$('#service-renderer').hide();
		hideMbrUserContainer();

	});

	$(".datePicker").datepicker({
		showButtonPanel : true,
		showOn : "both",
		changeMonth : true,
		changeYear : true,
		buttonImage : "/wintersky-theme/images/ase/calendar.png",
		dateFormat : "MM dd, yy",
		buttonImageOnly : true,
		onSelect : function(selectedDate) {
		$(this).val(displayDateFormat.format(new Date(selectedDate+ " 00:00:00")));
					$('[name=dateOfBirth]').val(searchDateFormat.format(new Date(selectedDate+ " 00:00:00")));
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

jQuery(function() {
	new Liferay.DynamicSelect([ {
		select : "country",
		selectId : "countryId",
		selectDesc : "name",
		selectVal : "",
		selectData : Liferay.Address.getCountries
	}, {
		select : "state",
		selectId : "regionId",
		selectDesc : "name",
		selectVal : "",
		selectData : Liferay.Address.getRegions
	} ]);
});


function chkPWD() {
	if (isStrongPassword()) {
		var pass = document.getElementById("passwordId").value;
		if (pass.indexOf(' ') >= 0) {
			$('#passwordAlert').html('<div class="response portlet-msg-error">Password should not contain white space.</div>');
			$("#passwordId").val("");
			$("#confirmPasswordId").val("");
			return false;
		}

		if (document.getElementById("passwordId").value != document
				.getElementById("confirmPasswordId").value) {
			$('#passwordAlert').html('<div class="response portlet-msg-error">Please ensure that your password & confirm password are the same.</div>');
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
}

function showMbrUserContainer() {
	$('#mbrUserContainer').show();
	$('#parentBlock').show();
	$("#paymentResponsible").val('0');
	$('#name').addClass('required');
	$('#payRes').hide();
}

function hideView(obj) {
	if (obj.checked) {
		$('#mbrUserContainer').hide();
	} else {
		$('#mbrUserContainer').show();
	}
}

function getUser360User(userIndex, userId) {

	var urledit = Liferay.PortletURL.createRenderURL();
	urledit.setWindowState("NORMAL");
	urledit.setPlid(plidVal);
	urledit.setPortletId('customerview_WAR_subscribermanagement5231');
	urledit.setParameter("CMD", "view");
	urledit.setPortletMode("view");
	urledit.setParameter("struts_action", "/ase/customerview_action");
	urledit.setParameter("recId", userIndex);
	urledit.setParameter("userId", userId);
	return urledit;
}

function onSuccessExecute(data) {
	try {
        var successText=data.statusText;
        $(".portlet-msg-success").html(successText + '<a id="userIdLink"></a> Password : <span id="userPassword"></span> <span id="error-message"></span>');
		$(".processingdiv", $('#releaseId').find('.actionBar')).remove();
		$("a", $('#releaseId').find('.actionBar')).show();
		$(".buttonCancel").click();
		var url = getUser360User(data.additional.subscriberIndex,data.additional.subscriberId);
		url = url +"&userId="+data.additional.subscriberId+"&userIndex="+data.additional.subscriberIndex;
		$('#userIdLink').attr('href', url);
		$('#userIdLink').html(data.additional.subscriberId);
		$('#userPassword').html(data.additional.password);
		if(data.additional.Message){	
			$("#error-message").html(","+data.additional.Message)
		}
		$("select[name=<portlet:namespace/>productName]").val("");
		$('#ServiceViewer').html("Please select a product!!!");
		$('#forcePassword').attr("checked", "checked");
		$("#subscriptionTypeSelect").val("").trigger("liszt:updated");
	} catch (err) {
		$(".processingdiv", $('#releaseId').find('.actionBar')).remove();
		$("a", $('#releaseId').find('.actionBar')).show();
	}
}


function loadProducts(){
	$('#productName').find('option').not(':first').remove();
	$("#productName").change();
	$("#subscriptionTypeSelect").val("").trigger("liszt:updated");
	$('.productDescription').html("");
	var selectedLocation=$("#location").val();
	var selectedContractType=$('#contractType').val();
	if(selectedContractType=="" && selectedLocation=='All'){
		fetchProductsAndUpdateList();
	}else if(selectedLocation!='All' && selectedContractType==''){
		fetchProductsAndUpdateList(selectedLocation);
	}else{ 
		fetchProductsAndUpdateList(selectedLocation,selectedContractType);	
	}
	
}


function fetchProductsAndUpdateList(locationIndex,contractType,data){
	var affIndex = $("#affiliateIndex").val();	
     var postData ={};
	if (typeof locationIndex=="undefined" && typeof contractType=="undefined" && typeof affIndex != "undefined"){
     				postData = {
     						"CMD": "getProductList",
     						"affiliateIndex": affIndex + ",0"
     				};  
    }else if(typeof locationIndex=="undefined" && typeof contractType=="undefined"){
		 postData = {
					"CMD": "getProductList"
					};
	}else if (typeof contractType=="undefined"){
		postData = {
				"CMD": "getProductList",
				"locationIndex":locationIndex
				};
	}else if(locationIndex=='All' && contractType !=''){
		postData = {
				"CMD": "getProductList",
				"contractType":contractType
				};
	}else{
	 postData = {
			"CMD": "getProductList",	
			"locationIndex":locationIndex,	
			"contractType":contractType
			};
	 }
	// Merge object2 into object1
	$.extend( postData, data );
	processAjaxPostRequest(postRequest,postData, function(err,data){
		if(err){
			alert('Failed to get product list, please try reloading page');
			return;
		}
		if(data.additional && data.additional.rowMap){
			var productMap = data.additional.rowMap;				
			$.each( productMap, function(index,value){					
					var planName=value.planName;
					planMap[planName] = value.description;
					if(typeof affIndex == "undefined"){
						var option = $('<option />');
						option.attr('value',planName).text(planName);
						$('#productName').append(option);	
					}else{
						if(value.affiliateIndex == affIndex || value.affiliateIndex == 0){
							var option = $('<option />');
							option.attr('value',planName).text(planName);
							$('#productName').append(option);	
						}else{
						}
					}				
						 
		    });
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